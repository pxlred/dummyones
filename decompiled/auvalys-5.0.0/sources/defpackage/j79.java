package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class j79 {
    public static final Map a = q65.i0(new g76("remix", "remix"), new g76("remixed", "remix"), new g76("rmx", "remix"), new g76("live", "live"), new g76("acoustic", "acoustic"), new g76("unplugged", "acoustic"), new g76("instrumental", "instrumental"), new g76("inst", "instrumental"), new g76("offvocal", "instrumental"), new g76("karaoke", "karaoke"), new g76("cover", "cover"), new g76("demo", "demo"), new g76("extended", "extended"), new g76("edit", "edit"), new g76("version", "version"), new g76("ver", "version"), new g76("mix", "mix"), new g76("sped", "sped"), new g76("speed", "sped"), new g76("nightcore", "nightcore"), new g76("slowed", "slowed"), new g76("reverb", "reverb"), new g76("lofi", "lofi"), new g76("orchestral", "orchestral"), new g76("orchestra", "orchestral"), new g76("part", "part"), new g76("pt", "part"));
    public static final List b = r55.Z(new g76("リミックス", "remix"), new g76("混音", "remix"), new g76("리믹스", "remix"), new g76("ライブ", "live"), new g76("现场", "live"), new g76("現場", "live"), new g76("라이브", "live"), new g76("アコースティック", "acoustic"), new g76("어쿠스틱", "acoustic"), new g76("インストゥルメンタル", "instrumental"), new g76("インスト", "instrumental"), new g76("伴奏", "instrumental"), new g76("纯音乐", "instrumental"), new g76("純音樂", "instrumental"), new g76("반주", "instrumental"), new g76("カラオケ", "karaoke"), new g76("卡拉ok", "karaoke"), new g76("カバー", "cover"), new g76("翻唱", "cover"), new g76("커버", "cover"), new g76("デモ", "demo"));
    public static final Set c = rt.i1(new String[]{"remaster", "remastered", "remasterizado", "remasterisé", "remasterizada", "digitally", "digital", "official", "video", "audio", "music", "lyric", "lyrics", "visualizer", "visualiser", "mv", "m", "v", "hd", "hq", "4k", "uhd", "deluxe", "edition", "expanded", "anniversary", "bonus", "track", "explicit", "clean", "single", "album", "original", "stereo", "mono", "radio", "dirty", "uncensored", "censored", "color", "coded", "full", "lirik", "remastering", "performance", "spatial", "dolby", "atmos", "mixed", "theme"});
    public static final List d = r55.Z("feat", "ft", "featuring", "with", "prod", "produced", "from", "starring", "duet");
    public static final Set e = rt.i1(new String[]{"feat", "ft", "featuring", "with", "prod", "remaster", "remastered", "version", "edit", "explicit", "clean", "deluxe", "bonus", "mono", "stereo", "from", "anniversary", "live", "demo", "single", "radio", "original", "soundtrack", "ost", "theme"});

    public static String a(String str) {
        str.getClass();
        String string = rp8.D0(rp8.n0(rp8.n0(rp8.D0(e(str)).toString(), " - topic"), "- topic")).toString();
        if (zp8.F(string, "vevo", false) && string.length() > 4) {
            string = rp8.n0(string, "vevo");
        }
        String string2 = rp8.D0(string).toString();
        if (zp8.N(string2, "the ", false)) {
            string2 = string2.substring(4);
        }
        StringBuilder sb = new StringBuilder();
        int length = string2.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = string2.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        Set set;
        char c2;
        Character chValueOf;
        int i;
        int iB0;
        str.getClass();
        String string = rp8.D0(str).toString();
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int length = string.length();
            set = e;
            if (i2 >= length) {
                break;
            }
            char cCharAt = string.charAt(i2);
            if (cCharAt == '(') {
                c2 = ')';
            } else if (cCharAt == '[') {
                c2 = ']';
            } else if (cCharAt == 12304) {
                c2 = 12305;
            } else if (cCharAt != 65288) {
                chValueOf = null;
                if (chValueOf == null && (iB0 = rp8.b0(string, chValueOf.charValue(), (i = i2 + 1), 4)) > i2) {
                    ArrayList arrayListN = n(e(string.substring(i, iB0)));
                    if (!arrayListN.isEmpty()) {
                        int size = arrayListN.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayListN.get(i3);
                            i3++;
                            if (set.contains((String) obj)) {
                                i2 = iB0 + 1;
                                break;
                            }
                        }
                    }
                }
                sb.append(cCharAt);
                i2++;
            } else {
                c2 = 65289;
            }
            chValueOf = Character.valueOf(c2);
            if (chValueOf == null) {
            }
            sb.append(cCharAt);
            i2++;
        }
        String string2 = sb.toString();
        for (String str2 : r55.Z(" - ", " – ", " — ")) {
            int iC0 = rp8.c0(string2, str2, 0, false, 6);
            if (iC0 > 0) {
                ArrayList arrayListN2 = n(e(string2.substring(str2.length() + iC0)));
                if (!arrayListN2.isEmpty()) {
                    int size2 = arrayListN2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj2 = arrayListN2.get(i4);
                            i4++;
                            if (set.contains((String) obj2)) {
                                string2 = string2.substring(0, iC0);
                                break;
                            }
                        }
                    }
                }
            }
        }
        String lowerCase = string2.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Iterator it = r55.Z(" feat. ", " feat ", " ft. ", " ft ", " featuring ").iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int iC02 = rp8.c0(lowerCase, (String) it.next(), 0, false, 6);
            if (iC02 > 0) {
                string2 = string2.substring(0, iC02);
                break;
            }
        }
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(string2).replaceAll(" ");
        strReplaceAll.getClass();
        String string3 = rp8.D0(strReplaceAll).toString();
        return string3.length() == 0 ? rp8.D0(str).toString() : string3;
    }

    public static boolean c(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str2.length() == 0) {
            return false;
        }
        return rp8.R(u06.n(" ", str, " "), " " + str2 + " ", false);
    }

    public static HashSet d(String str) {
        str.getClass();
        HashSet hashSet = new HashSet();
        String strA = a(str);
        if (strA.length() <= 0) {
            strA = null;
        }
        if (strA != null) {
            hashSet.add(strA);
        }
        ArrayList arrayListM = m(str);
        int size = arrayListM.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM.get(i);
            i++;
            String strA2 = a((String) obj);
            if (strA2.length() <= 0) {
                strA2 = null;
            }
            if (strA2 != null) {
                hashSet.add(strA2);
            }
        }
        return hashSet;
    }

    public static String e(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFKC);
        strNormalize.getClass();
        String lowerCase = strNormalize.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strNormalize2 = Normalizer.normalize(lowerCase, Normalizer.Form.NFD);
        StringBuilder sb = new StringBuilder(strNormalize2.length());
        int length = strNormalize2.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = strNormalize2.charAt(i);
            if (Character.getType(cCharAt) != 6 || !z) {
                sb.append(cCharAt);
                z = ('a' <= cCharAt && cCharAt < '{') || cCharAt == 248 || cCharAt == 230 || cCharAt == 223;
            }
        }
        String strNormalize3 = Normalizer.normalize(sb.toString(), Normalizer.Form.NFC);
        strNormalize3.getClass();
        StringBuilder sb2 = new StringBuilder(strNormalize3.length());
        int length2 = strNormalize3.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char cCharAt2 = strNormalize3.charAt(i2);
            int iB0 = rp8.b0("([{（［｛【「『〈《〔〖〘〚", cCharAt2, 0, 6);
            int iB02 = rp8.b0(")]}）］｝】」』〉》〕〗〙〛", cCharAt2, 0, 6);
            if (cCharAt2 == 8216 || cCharAt2 == 8217 || cCharAt2 == 8220 || cCharAt2 == 8221) {
                sb2.append('\'');
            } else if (iB0 >= 0) {
                sb2.append('(');
            } else if (iB02 >= 0) {
                sb2.append(')');
            } else if (cCharAt2 == '&' || cCharAt2 == 65286) {
                sb2.append(" and ");
            } else if (cCharAt2 == 248) {
                sb2.append('o');
            } else if (cCharAt2 == 230) {
                sb2.append("ae");
            } else if (cCharAt2 == 223) {
                sb2.append("ss");
            } else {
                sb2.append(cCharAt2);
            }
        }
        return sb2.toString();
    }

    public static boolean f(String str, String str2) {
        g76 g76Var = str.length() <= str2.length() ? new g76(str, str2) : new g76(str2, str);
        String str3 = (String) g76Var.X;
        String str4 = (String) g76Var.Y;
        if (str3.length() < 4 || str3.equals(str4)) {
            return false;
        }
        return zp8.N(str4, str3.concat(" "), false);
    }

    public static double g(String str, String str2) {
        List listI = i(zp8.L(str, " ", ""));
        List<String> listI2 = i(zp8.L(str2, " ", ""));
        if (listI.isEmpty() || listI2.isEmpty()) {
            return (!zp8.L(str, " ", "").equals(zp8.L(str2, " ", "")) || rp8.e0(str)) ? 0.0d : 1.0d;
        }
        HashMap map = new HashMap();
        Iterator it = listI.iterator();
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            Integer num = (Integer) map.get(str3);
            if (num != null) {
                iIntValue = num.intValue();
            }
            map.put(str3, Integer.valueOf(iIntValue + 1));
        }
        int i = 0;
        for (String str4 : listI2) {
            Integer num2 = (Integer) map.get(str4);
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            if (iIntValue2 > 0) {
                i++;
                map.put(str4, Integer.valueOf(iIntValue2 - 1));
            }
        }
        return (i * 2.0d) / (listI2.size() + listI.size());
    }

    public static String h(String str) {
        str.getClass();
        return i81.Q0(n(e(str)), " ", null, null, null, 62);
    }

    public static List i(String str) {
        if (str.length() < 2) {
            return ge2.X;
        }
        ps3 ps3VarN0 = v62.n0(0, str.length() - 1);
        ArrayList arrayList = new ArrayList(j81.r0(ps3VarN0, 10));
        Iterator it = ps3VarN0.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                return arrayList;
            }
            int iNextInt = os3Var.nextInt();
            arrayList.add(str.substring(iNextInt, iNextInt + 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i79 j(String str, List list) {
        Set set;
        str.getClass();
        list.getClass();
        String string = rp8.D0(e(str)).toString();
        int iC0 = rp8.c0(string, " - ", 0, false, 6);
        if (iC0 > 0 && !list.isEmpty()) {
            String strA = a(string.substring(0, iC0));
            if (strA.length() > 0 && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (d((String) it.next()).contains(strA)) {
                        string = rp8.D0(string.substring(iC0 + 3)).toString();
                        break;
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int length = string.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = string.charAt(i2);
            if (cCharAt == '(') {
                if (i == 0) {
                    sb2.setLength(0);
                } else {
                    sb2.append(cCharAt);
                }
                i++;
            } else if (cCharAt == ')' && i > 0) {
                i--;
                if (i == 0) {
                    arrayList.add(sb2.toString());
                } else {
                    sb2.append(cCharAt);
                }
            } else if (i > 0) {
                sb2.append(cCharAt);
            } else {
                sb.append(cCharAt);
            }
        }
        if (i > 0 && sb2.length() > 0) {
            arrayList.add(sb2.toString());
        }
        String string2 = sb.toString();
        int iC02 = rp8.c0(string2, " - ", 0, false, 6);
        if (iC02 > 0) {
            arrayList.add(string2.substring(iC02 + 3));
            string2 = string2.substring(0, iC02);
        }
        List listR0 = rp8.r0(string2, new char[]{' '});
        int size = listR0.size();
        for (int i3 = 1; i3 < size; i3++) {
            String strG0 = rp8.G0((String) listR0.get(i3), '.');
            int iHashCode = strG0.hashCode();
            if (iHashCode == -420498893) {
                if (strG0.equals("featuring")) {
                    string2 = i81.Q0(listR0.subList(0, i3), " ", null, null, null, 62);
                    break;
                }
            } else if (iHashCode == 3278) {
                if (strG0.equals("ft")) {
                    string2 = i81.Q0(listR0.subList(0, i3), " ", null, null, null, 62);
                    break;
                }
            } else if (iHashCode == 3138866) {
                if (strG0.equals("feat")) {
                    string2 = i81.Q0(listR0.subList(0, i3), " ", null, null, null, 62);
                    break;
                }
            } else {
                if (iHashCode == 3449687 && strG0.equals("prod")) {
                    string2 = i81.Q0(listR0.subList(0, i3), " ", null, null, null, 62);
                    break;
                }
            }
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next = it2.next();
            next.getClass();
            String strL = (String) next;
            HashSet hashSet3 = new HashSet();
            for (g76 g76Var : b) {
                String str2 = (String) g76Var.X;
                String str3 = (String) g76Var.Y;
                if (rp8.R(strL, str2, false)) {
                    hashSet3.add(str3);
                    strL = zp8.L(strL, str2, " ");
                }
            }
            ?? N = n(strL);
            int size2 = N.size();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i5 >= size2) {
                    i4 = -1;
                    break;
                }
                Object obj = N.get(i5);
                i5++;
                if (d.contains((String) obj)) {
                    break;
                }
                i4++;
            }
            if (i4 >= 0) {
                N = N.subList(0, i4);
            }
            if (!N.isEmpty() || !hashSet3.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (true) {
                    int size3 = N.size();
                    set = c;
                    if (i6 >= size3) {
                        break;
                    }
                    String str4 = (String) N.get(i6);
                    String str5 = (String) a.get(str4);
                    if (tt3.o0(str5, "part")) {
                        int i7 = i6 + 1;
                        String str6 = (String) i81.M0(i7, N);
                        if (str6 != null) {
                            for (int i8 = 0; i8 < str6.length(); i8++) {
                                if (!Character.isDigit(str6.charAt(i8))) {
                                    str6 = null;
                                    break;
                                }
                            }
                            hashSet3.add(str6 != null ? "part".concat(str6) : "part");
                            if (str6 == null) {
                                i6 = i7;
                            }
                        } else {
                            str6 = null;
                            hashSet3.add(str6 != null ? "part".concat(str6) : "part");
                            if (str6 == null) {
                            }
                        }
                    } else if (str5 != null) {
                        hashSet3.add(str5);
                    } else if (!set.contains(str4)) {
                        if (str4.length() == 4) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < str4.length()) {
                                    if (!Character.isDigit(str4.charAt(i9))) {
                                        break;
                                    }
                                    i9++;
                                } else if (zp8.N(str4, "19", false) || zp8.N(str4, "20", false)) {
                                }
                            }
                            if (str4.equals("up") || !hashSet3.contains("sped")) {
                                if (!str4.equals("fi") && tt3.o0(i81.M0(i6 - 1, N), "lo")) {
                                    hashSet3.add("lofi");
                                } else if (str4.equals("lo") || !tt3.o0(i81.M0(i6 + 1, N), "fi")) {
                                    arrayList2.add(str4);
                                }
                            }
                        } else if (str4.equals("up")) {
                            if (!str4.equals("fi")) {
                                if (str4.equals("lo")) {
                                    arrayList2.add(str4);
                                }
                            }
                        }
                    }
                    i6++;
                }
                Set setO0 = kz7.o0(hashSet3, rt.i1(new String[]{"edit", "version", "mix"}));
                if (!setO0.isEmpty()) {
                    n81.v0(hashSet, setO0);
                } else if (!hashSet3.isEmpty()) {
                    if (!arrayList2.isEmpty() || N.isEmpty()) {
                        n81.v0(hashSet, hashSet3);
                    } else {
                        Iterator it3 = N.iterator();
                        while (it3.hasNext()) {
                            if (set.contains((String) it3.next())) {
                                break;
                            }
                        }
                        n81.v0(hashSet, hashSet3);
                    }
                }
                n81.v0(hashSet2, arrayList2);
            }
        }
        return new i79(i81.Q0(n(string2), " ", null, null, null, 62), hashSet, hashSet2);
    }

    public static String k(String str) {
        str.getClass();
        return rp8.D0((String) i81.J0(rp8.s0(str, new String[]{", ", " & ", " feat. ", " ft. ", " x ", " X "}, 6))).toString();
    }

    public static boolean l(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n81.v0(arrayList, d((String) it.next()));
        }
        Set setX1 = i81.x1(arrayList);
        if (setX1.isEmpty() || list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            HashSet hashSetD = d((String) it2.next());
            if (!hashSetD.isEmpty()) {
                Iterator it3 = hashSetD.iterator();
                while (it3.hasNext()) {
                    if (setX1.contains((String) it3.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static ArrayList m(String str) {
        str.getClass();
        String strN = u06.n(" ", e(str), " ");
        Iterator it = r55.Z(",", ";", "/", " and ", " x ", " feat. ", " feat ", " ft. ", " ft ", " featuring ", " with ", " vs. ", " vs ", "、").iterator();
        while (it.hasNext()) {
            strN = zp8.L(strN, (String) it.next(), "\u0000");
        }
        int i = 0;
        List listR0 = rp8.r0(strN, new char[]{0});
        ArrayList arrayList = new ArrayList(j81.r0(listR0, 10));
        Iterator it2 = listR0.iterator();
        while (it2.hasNext()) {
            um2.u((String) it2.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static ArrayList n(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            } else if ((cCharAt != '\'' || sb.length() <= 0) && sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }
}
