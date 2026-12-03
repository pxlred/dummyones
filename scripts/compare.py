#!/usr/bin/env python3
"""
Regenerates every number and data file published in evidence/data/.

Inputs (set by reproduce.sh, or export them yourself):
  METRO_OLD      Metrolist pre-v14 snapshot   (git archive e6fea3b36 of MetrolistGroup/Metrolist)
  METRO_V14      Metrolist current checkout   (MetrolistGroup/Metrolist, main)
  INNERTUBEX     MetrolistGroup/innertubex checkout
  AURALYS        zouvaa040/Auralys checkout (with Metrolist history fetched, see reproduce.sh)
  AUVALYS_JADX   jadx output of Auvalys-5.0.0.apk
  OUT            output folder (default: evidence/data)
"""
import collections
import csv
import difflib
import glob
import json
import os
import re
import subprocess
import xml.etree.ElementTree as ET

ENV = os.environ
METRO_OLD = ENV["METRO_OLD"]
METRO_V14 = ENV["METRO_V14"]
INNERTUBEX = ENV["INNERTUBEX"]
AURALYS = ENV["AURALYS"]
AUV = ENV["AUVALYS_JADX"]
OUT = ENV.get("OUT", "evidence/data")
os.makedirs(OUT, exist_ok=True)
summary = {}

# ---------------------------------------------------------------- helpers
KT_RX = re.compile(r'"""(.*?)"""|"((?:[^"\\\n]|\\.)*)"', re.S)
JAVA_RX = re.compile(r'"((?:[^"\\\n]|\\.)*)"')
TEMPLATE = re.compile(r"\$\{[^}]*\}|\$[A-Za-z_][A-Za-z0-9_]*")


def kotlin_literals(root):
    """String literals in .kt/.java sources, split at Kotlin string templates."""
    out = collections.defaultdict(set)
    for dp, _, fs in os.walk(root):
        if "/build/" in dp or "/.git" in dp or "/test" in dp.lower():
            continue
        for f in fs:
            if f.endswith((".kt", ".java")):
                p = os.path.join(dp, f)
                for a, b in KT_RX.findall(open(p, errors="ignore").read()):
                    for frag in TEMPLATE.split(a or b):
                        if frag:
                            out[frag].add(os.path.relpath(p, root))
    return out


def jadx_literals(dirs):
    out = collections.defaultdict(set)
    for d in dirs:
        for dp, _, fs in os.walk(d):
            for f in fs:
                p = os.path.join(dp, f)
                for s in JAVA_RX.findall(open(p, errors="ignore").read()):
                    out[s].add(os.path.relpath(p, AUV))
    return out


def strings_xml(paths):
    d = {}
    for p in paths:
        try:
            for e in ET.parse(p).getroot().iter("string"):
                d[e.get("name")] = "".join(e.itertext()).strip().replace("\\'", "'").replace('\\"', '"')
        except Exception:
            pass
    return d


def git(*args):
    return subprocess.run(["git", "-C", AURALYS, *args], capture_output=True, text=True).stdout


# ---------------------------------------------------------------- 1. Auralys source vs Metrolist base
BASE = "e6fea3b36"


def tree(rev):
    d = {}
    for line in git("ls-tree", "-r", rev).splitlines():
        meta, path = line.split("\t", 1)
        if path.startswith(("app/", "innertube/")) and path.endswith((".kt", ".java")):
            d[path] = meta.split()[2]
    return d


def blob(h):
    return subprocess.run(["git", "-C", AURALYS, "cat-file", "-p", h], capture_output=True).stdout.decode("utf-8", "ignore")


au_tree, base_tree = tree("HEAD"), tree(BASE)
rows, counts = [], collections.Counter()
for path in sorted(au_tree):
    if path not in base_tree:
        rows.append((path, "new", ""))
        counts["new"] += 1
    elif au_tree[path] == base_tree[path]:
        rows.append((path, "identical", "1.000"))
        counts["identical"] += 1
    else:
        r = difflib.SequenceMatcher(None, blob(base_tree[path]).splitlines(), blob(au_tree[path]).splitlines(), autojunk=False).ratio()
        rows.append((path, "modified", f"{r:.3f}"))
        counts["modified"] += 1
        counts["modified_ge_0.90"] += r >= 0.9
with open(f"{OUT}/auralys_vs_metrolist_files.csv", "w", newline="") as fh:
    w = csv.writer(fh)
    w.writerow(["path", "status_vs_metrolist_" + BASE, "line_similarity"])
    w.writerows(rows)
summary["auralys_source_files"] = {"total": len(au_tree), **counts}

# ---------------------------------------------------------------- 2. String literals carried into Auvalys
met = kotlin_literals(METRO_OLD)
for k, v in kotlin_literals(INNERTUBEX).items():
    met[k] |= v
v14 = kotlin_literals(METRO_V14)
aur = kotlin_literals(AURALYS)
auv = jadx_literals([f"{AUV}/sources/defpackage", f"{AUV}/sources/com/auvalys"])

MIN = 10
met_in_auv = sorted((s for s in auv if s in met and len(s) >= MIN), key=len, reverse=True)
dapz = {s for s in aur if s not in met}
via_v14 = sorted((s for s in auv if s in dapz and s in v14 and len(s) >= MIN), key=len, reverse=True)
dapz_only = sorted((s for s in auv if s in dapz and s not in v14 and len(s) >= MIN), key=len, reverse=True)


def dump(name, items, origin):
    with open(f"{OUT}/{name}", "w") as fh:
        fh.write("# literal\tfirst source file it comes from\n")
        for s in items:
            fh.write(f"{json.dumps(s, ensure_ascii=False)}\t{sorted(origin.get(s, []))[0] if origin.get(s) else ''}\n")


dump("literals_metrolist_in_auvalys.tsv", met_in_auv, met)
dump("literals_metrolist_v14_via_auralys_in_auvalys.tsv", via_v14, aur)
dump("literals_dapz_auralys_only_in_auvalys.tsv", dapz_only, aur)
summary["literals_min_length"] = MIN
summary["literals_metrolist_pre_v14_in_auvalys"] = len(met_in_auv)
summary["literals_metrolist_v14_via_auralys_in_auvalys"] = len(via_v14)
summary["literals_auralys_only_in_auvalys"] = len(dapz_only)

# ---------------------------------------------------------------- 3. UI text
R = lambda base, pat: glob.glob(os.path.join(base, pat))
met_en = strings_xml(R(METRO_OLD, "app/src/main/res/values/*.xml"))
met_id = strings_xml(R(METRO_OLD, "app/src/main/res/values-in*/*.xml"))
aur_en = strings_xml(R(AURALYS, "app/src/main/res/values/*.xml"))
aur_id = strings_xml(R(AURALYS, "app/src/main/res/values-in*/*.xml"))
auv_en = strings_xml([f"{AUV}/resources/res/values-en/strings.xml"])
auv_id = strings_xml([f"{AUV}/resources/res/values/strings.xml"])


def index(d):
    m = collections.defaultdict(list)
    for k, v in d.items():
        m[v.lower()].append(k)
    return m

# 3a. Metrolist's own Indonesian translations reproduced in Auvalys
idx = index(auv_id)
tr = sorted(((k, idx[v.lower()][0], v) for k, v in met_id.items() if len(v) >= 20 and v.lower() in idx), key=lambda r: -len(r[2]))
with open(f"{OUT}/translations_metrolist_id_in_auvalys.csv", "w", newline="") as fh:
    w = csv.writer(fh)
    w.writerow(["metrolist_key", "auvalys_key", "indonesian_text"])
    w.writerows(tr)
summary["metrolist_indonesian_translations_in_auvalys"] = len(tr)

# 3b. Auralys <-> Auvalys identical UI texts
ui = []
for lang, src, dst in (("en", aur_en, auv_en), ("id", aur_id, auv_id)):
    di = index(dst)
    for k, v in src.items():
        if len(v) >= 25 and v.lower() in di:
            ui.append((lang, k, di[v.lower()][0], "metrolist" if k in met_en else "auralys", v))
with open(f"{OUT}/ui_text_auralys_in_auvalys.csv", "w", newline="") as fh:
    w = csv.writer(fh)
    w.writerow(["lang", "auralys_key", "auvalys_key", "key_origin", "text"])
    w.writerows(sorted(ui))
summary["ui_texts_identical_auralys_auvalys"] = {"en": sum(r[0] == "en" for r in ui), "id": sum(r[0] == "id" for r in ui)}
summary["ui_key_names_shared_auralys_auvalys"] = len(set(aur_en) & set(auv_en))

# ---------------------------------------------------------------- 4. Screenshot text attribution
probes = ["Re-sync", "Sync again", "AutoEQ Wizard", "Choose from AutoEQ", "Use equalizer", "Fine tune by frequency",
          "Save as preset", "No equalizer profiles", "Search for your headphone or earphone model",
          "Search models, e.g. Sennheiser HD 600", "Select profiles", "Save profiles", "Video mode", "Stream client",
          "Top result", "Top songs", "Tap to recognize", "No songs identified yet", "Subscribe", "Follow"]
sets = {"metrolist_pre_v14": {v.lower() for v in met_en.values()},
        "auralys_4.3.6": {v.lower() for v in aur_en.values()},
        "auvalys_5.0.0": {v.lower() for v in auv_en.values()}}
with open(f"{OUT}/screenshot_text_attribution.csv", "w", newline="") as fh:
    w = csv.writer(fh)
    w.writerow(["on_screen_text", *sets])
    for p in probes:
        w.writerow([p, *("yes" if p.lower() in s else "" for s in sets.values())])

json.dump(summary, open(f"{OUT}/summary.json", "w"), indent=2)
print(json.dumps(summary, indent=2))
