#!/usr/bin/env bash
# Reproduce every result in evidence/data from scratch.
#
# Usage:  scripts/reproduce.sh /path/to/Auvalys-5.0.0.apk [/path/to/auralys.4.1.0.final.apk]
#
# Needs: git, java 17+, python3, curl, unzip. Optional: Android build-tools (aapt, apksigner)
# for apk_identities.txt. The analyzed APKs are in apk/; if you use another copy, compare
# its SHA-256 with evidence/data/apk_identities.txt before running.
set -euo pipefail

AUVALYS_APK="${1:?path to Auvalys-5.0.0.apk}"
AURALYS_APK="${2:-}"
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
WORK="${WORK:-$ROOT/work}"
mkdir -p "$WORK"
cd "$WORK"

echo "== checking APK hash"
shasum -a 256 "$AUVALYS_APK"
[ -n "$AURALYS_APK" ] && shasum -a 256 "$AURALYS_APK"

echo "== tools"
if [ ! -x jadx/bin/jadx ]; then
  curl -sL -o jadx.zip https://github.com/skylot/jadx/releases/download/v1.5.3/jadx-1.5.3.zip
  unzip -q -o jadx.zip -d jadx && rm jadx.zip
fi

echo "== sources"
[ -d metrolist ]  || git clone -q https://github.com/MetrolistGroup/Metrolist.git metrolist
[ -d innertubex ] || git clone -q https://github.com/MetrolistGroup/innertubex.git innertubex
[ -d auralys ]    || git clone -q https://github.com/zouvaa040/Auralys.git auralys
# Metrolist's pre-v14 history lives outside main; fetch every ref so the
# Auralys clone can diff against Metrolist commit e6fea3b36 (2026-11-03).
git -C auralys remote add metro "$WORK/metrolist" 2>/dev/null || true
git -C auralys fetch -q metro '+refs/*:refs/metro/*'
if [ ! -d metro_old ]; then
  mkdir metro_old
  git -C metrolist archive e6fea3b36c68841bad21daa6252e1d69ecd3afbe | tar -x -C metro_old
fi

echo "== decompile"
[ -d auvalys_jadx ] || jadx/bin/jadx -d auvalys_jadx --show-bad-code -j 4 "$AUVALYS_APK" || true
if [ -n "$AURALYS_APK" ] && [ ! -d auralys_jadx ]; then
  jadx/bin/jadx -d auralys_jadx --show-bad-code -j 4 "$AURALYS_APK" || true
fi

echo "== compare"
METRO_OLD="$WORK/metro_old" METRO_V14="$WORK/metrolist" INNERTUBEX="$WORK/innertubex" \
AURALYS="$WORK/auralys" AUVALYS_JADX="$WORK/auvalys_jadx" OUT="$WORK/data" \
  python3 "$ROOT/scripts/compare.py"

echo "== done: compare $WORK/data with $ROOT/evidence/data"
