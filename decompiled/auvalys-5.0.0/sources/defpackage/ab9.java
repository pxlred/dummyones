package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.lang.Character;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ab9 {
    public static final Map a = q65.i0(new g76('(', ')'), new g76('[', ']'), new g76('{', '}'), new g76((char) 65288, (char) 65289), new g76((char) 12304, (char) 12305), new g76((char) 12300, (char) 12301), new g76((char) 12302, (char) 12303), new g76('<', '>'), new g76((char) 12298, (char) 12299), new g76((char) 12296, (char) 12297), new g76((char) 65308, (char) 65310), new g76((char) 65339, (char) 65341), new g76((char) 12308, (char) 12309));
    public static final Set b = rt.i1(new String[]{"remaster", "remastered", "remasterizado", "explicit", "clean", "deluxe", "edition", "bonus", "official", "audio", "video", "music", "lyric", "lyrics", "lirik", "letra", "letras", "paroles", "visualizer", "visualiser", "mv", "m/v", "hd", "hq", "4k", "8k", "uhd", "1080p", "720p", "mono", "stereo", "album", "single", "ep", "anniversary", "ost", "soundtrack", "track", "full", "the", "of", "and", "with", "from", "version", "ver", "color", "coded", "official", "subtitle", "subtitles", "sub", "subs", "romanized", "romanization", "eng", "english", "indo", "terjemahan", "video", "clip", "videoclip", "audio", "topic", "th", "st", "nd", "rd", "year", "years", "special", "expanded", "reissue"});
    public static final List c = r55.Z("original mix", "original version", "album mix", "main mix", "album version", "original");
    public static final List d = r55.Z("from ", "prod", "taken from", "dari ");
    public static final Set e = rt.i1(new String[]{"live", "remix", "rmx", "mix", "acoustic", "unplugged", "instrumental", "karaoke", "acapella", "a cappella", "acappella", "demo", "edit", "cover", "sped", "sped up", "slowed", "reverb", "nightcore", "lofi", "lo fi", "orchestral", "extended", "session", "sessions", "stripped", "piano", "alternate", "rework", "reprise", "chopped", "screwed", "mashup", "bootleg", "akustik", "8d", "boosted", "remake"});
    public static final List f = r55.Z("伴奏", "现场", "現場", "翻唱", "伴唱");
    public static final List g = r55.Z("feat.", "feat", "ft.", "ft", "featuring", "with", "w/", "bersama");

    public static String a(String str) {
        str.getClass();
        String strJ = j(str, new e59((byte) 15), new e59((byte) 16));
        return strJ.length() == 0 ? rp8.D0(str).toString() : strJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static va9 b(yc8 yc8Var, String str, String str2) {
        List list;
        Iterable iterableF0;
        yc8Var.getClass();
        List list2 = yc8Var.b;
        str.getClass();
        String str3 = yc8Var.a;
        xa9 xa9VarL = l(a(str3));
        xa9 xa9VarL2 = l(a(str));
        ya9 ya9Var = ya9.Y;
        xa9 xa9Var = xa9.o0;
        int i = 0;
        if (xa9VarL == xa9VarL2 || xa9VarL == xa9Var || xa9VarL2 == xa9Var) {
            Set setI = i(str3);
            Set setI2 = i(str);
            if (!setI.isEmpty() && !setI2.isEmpty() && i81.N0(setI, setI2).isEmpty()) {
                return new va9(ya9Var, false);
            }
        }
        boolean zEquals = r(str3).equals(r(str));
        ya9 ya9Var2 = ya9.Z;
        if (!zEquals) {
            return new va9(ya9Var2, false);
        }
        if (str2 != null) {
            String strH = h(str2);
            if (strH.length() == 0) {
                list = list2;
            } else {
                list = list2;
                String strQ0 = i81.Q0(list, ", ", null, null, null, 62);
                if (h(strQ0).length() != 0) {
                    ArrayList arrayListO = o(str2);
                    ArrayList arrayList = new ArrayList(j81.r0(arrayListO, 10));
                    int size = arrayListO.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayListO.get(i2);
                        i2++;
                        arrayList.add(h((String) obj));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        if (((String) obj2).length() > 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayListA1 = i81.a1(strH, arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        n81.v0(arrayList3, o(rp8.n0((String) it.next(), " - Topic")));
                    }
                    ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        arrayList4.add(h((String) obj3));
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size4 = arrayList4.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj4 = arrayList4.get(i5);
                        i5++;
                        if (((String) obj4).length() > 0) {
                            arrayList5.add(obj4);
                        }
                    }
                    ArrayList arrayListA12 = i81.a1(h(strQ0), arrayList5);
                    int size5 = arrayListA12.size();
                    int i6 = 0;
                    loop5: while (true) {
                        if (i6 < size5) {
                            Object obj5 = arrayListA12.get(i6);
                            i6++;
                            String str4 = (String) obj5;
                            int size6 = arrayListA1.size();
                            int i7 = i;
                            while (i7 < size6) {
                                Object obj6 = arrayListA1.get(i7);
                                i7++;
                                String str5 = (String) obj6;
                                if (str4.length() >= 2 && str5.length() >= 2 && (rp8.R(str4, str5, false) || rp8.R(str5, str4, false))) {
                                    break loop5;
                                }
                                i = 0;
                            }
                        } else {
                            xa9 xa9VarL3 = l(strQ0);
                            xa9 xa9VarL4 = l(str2);
                            if ((xa9VarL3 == xa9VarL4 || xa9VarL3 == xa9Var || xa9VarL4 == xa9Var) && i81.N0(g(strQ0), g(str2)).isEmpty()) {
                                return new va9(ya9Var, false);
                            }
                        }
                    }
                }
            }
        }
        String strH2 = h(i81.Q0(list, " ", null, null, null, 62) + " " + str3);
        boolean z = true;
        if (str2 == null || l(str2) != l(i81.Q0(list, " ", null, null, null, 62))) {
            iterableF0 = ge2.X;
        } else {
            ArrayList arrayListO2 = o(str2);
            ArrayList arrayList6 = new ArrayList(j81.r0(arrayListO2, 10));
            int size7 = arrayListO2.size();
            int i8 = 0;
            while (i8 < size7) {
                Object obj7 = arrayListO2.get(i8);
                i8++;
                arrayList6.add(h((String) obj7));
            }
            ArrayList arrayList7 = new ArrayList();
            int size8 = arrayList6.size();
            int i9 = 0;
            while (i9 < size8) {
                Object obj8 = arrayList6.get(i9);
                i9++;
                if (((String) obj8).length() > 0) {
                    arrayList7.add(obj8);
                }
            }
            iterableF0 = i81.F0(arrayList7, 1);
        }
        ArrayList arrayListB1 = i81.b1(c(str), iterableF0);
        if (!arrayListB1.isEmpty()) {
            int size9 = arrayListB1.size();
            int i10 = 0;
            while (i10 < size9) {
                Object obj9 = arrayListB1.get(i10);
                i10++;
                String str6 = (String) obj9;
                if (str6.length() >= 2 && !rp8.R(strH2, str6, false)) {
                    return new va9(ya9Var2, false);
                }
            }
        }
        ArrayList arrayListC = c(str3);
        List listF0 = i81.F0(list, 1);
        ArrayList arrayList8 = new ArrayList(j81.r0(listF0, 10));
        Iterator it2 = listF0.iterator();
        while (it2.hasNext()) {
            arrayList8.add(h((String) it2.next()));
        }
        ArrayList arrayListB12 = i81.b1(arrayListC, arrayList8);
        String strH3 = h(str + " " + (str2 == null ? "" : str2));
        if (str2 == null || arrayListB12.isEmpty()) {
            z = false;
        } else {
            int size10 = arrayListB12.size();
            int i11 = 0;
            while (i11 < size10) {
                Object obj10 = arrayListB12.get(i11);
                i11++;
                String str7 = (String) obj10;
                if (str7.length() >= 2 && !rp8.R(strH3, str7, false)) {
                    break;
                }
            }
            z = false;
        }
        return new va9(ya9.X, z);
    }

    public static ArrayList c(String str) {
        int i;
        str.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) m(k(str, arrayList)).Y).iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            wa9 wa9Var = (wa9) it.next();
            if (e(wa9Var.a)) {
                String string = rp8.D0(wa9Var.a).toString();
                n81.v0(arrayList, o(string.substring(rp8.b0(string, ' ', 0, 6) + 1)));
            }
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(h((String) obj));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (((String) obj2).length() > 0) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(String str) {
        String strN;
        Set set;
        Iterator it;
        Iterator it2;
        int i;
        List list = f;
        if (list == null || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                if (rp8.R(str, (String) it3.next(), false)) {
                    break;
                }
            }
            strN = u06.n(" ", s(str), " ");
            set = e;
            if ((set instanceof Collection) || !set.isEmpty()) {
                it = set.iterator();
                while (it.hasNext()) {
                    if (rp8.R(strN, " " + ((String) it.next()) + " ", false)) {
                        break;
                    }
                }
                List listR0 = rp8.r0(rp8.D0(strN).toString(), new char[]{' '});
                it2 = listR0.iterator();
                i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    String str2 = (String) it2.next();
                    if (tt3.o0(str2, "version") || tt3.o0(str2, "ver") || tt3.o0(str2, "versi")) {
                        break;
                    }
                    i++;
                }
                if (i > 0) {
                    int i2 = i - 1;
                    if (tt3.o0(listR0.get(i2), "original") || tt3.o0(listR0.get(i2), "album")) {
                        if (i != 0 || listR0.size() <= 1) {
                            return false;
                        }
                    }
                }
            } else {
                List listR02 = rp8.r0(rp8.D0(strN).toString(), new char[]{' '});
                it2 = listR02.iterator();
                i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                    }
                    i++;
                }
                if (i > 0) {
                }
            }
        } else {
            strN = u06.n(" ", s(str), " ");
            set = e;
            if (set instanceof Collection) {
                it = set.iterator();
                while (it.hasNext()) {
                }
                List listR022 = rp8.r0(rp8.D0(strN).toString(), new char[]{' '});
                it2 = listR022.iterator();
                i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                    }
                    i++;
                }
                if (i > 0) {
                }
            }
        }
        return true;
    }

    public static boolean e(String str) {
        String lowerCase = rp8.D0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List list = g;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (zp8.N(lowerCase, ((String) it.next()) + " ", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0070, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f(String str) {
        List list;
        Iterator it;
        String strS = s(str);
        if (strS.length() != 0) {
            List list2 = c;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (tt3.o0((String) it2.next(), strS)) {
                        break;
                    }
                }
                list = d;
                if (list == null && list.isEmpty()) {
                    if (!d(str)) {
                    }
                    return false;
                }
                it = list.iterator();
                while (it.hasNext()) {
                    if (zp8.N(strS, (String) it.next(), false)) {
                        break;
                    }
                }
                if (!d(str)) {
                    List<String> listR0 = rp8.r0(strS, new char[]{' '});
                    if (!listR0.isEmpty()) {
                        loop0: for (String str2 : listR0) {
                            if (!b.contains(str2)) {
                                int i = 0;
                                while (true) {
                                    if (i >= str2.length()) {
                                        break;
                                    }
                                    if (Character.isDigit(str2.charAt(i))) {
                                        i++;
                                    } else {
                                        String strU = rp8.U(2, str2);
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < strU.length()) {
                                                if (!Character.isDigit(strU.charAt(i2))) {
                                                    break loop0;
                                                }
                                                i2++;
                                            } else if (str2.length() > 2) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }
            list = d;
            if (list == null) {
                it = list.iterator();
                while (it.hasNext()) {
                }
                if (!d(str)) {
                }
                return false;
            }
        }
        return true;
    }

    public static Set g(String str) {
        List listR0 = rp8.r0(s(str), new char[]{' '});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            String str2 = (String) obj;
            if (str2.length() >= 3) {
                int i = 0;
                while (true) {
                    if (i >= str2.length()) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= str2.length()) {
                                break;
                            }
                            char cCharAt = str2.charAt(i2);
                            if ('a' <= cCharAt && cCharAt < '{') {
                                arrayList.add(obj);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        char cCharAt2 = str2.charAt(i);
                        if (('a' > cCharAt2 || cCharAt2 >= '{') && ('0' > cCharAt2 || cCharAt2 >= ':')) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return i81.x1(arrayList);
    }

    public static String h(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strNormalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFD);
        StringBuilder sb = new StringBuilder(strNormalize.length());
        int length = strNormalize.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strNormalize.charAt(i);
            if (Character.getType(cCharAt) != 6 && Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static Set i(String str) {
        int iB0;
        String strK = k(str, null);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < strK.length()) {
            Character ch = (Character) a.get(Character.valueOf(strK.charAt(i)));
            if (ch == null || (iB0 = rp8.b0(strK, ch.charValue(), i + 1, 4)) <= i) {
                sb.append(strK.charAt(i));
                i++;
            } else {
                sb.append(' ');
                i = iB0 + 1;
            }
        }
        List listN = n(sb.toString());
        HashSet hashSet = new HashSet();
        hashSet.add(h((String) i81.J0(listN)));
        if (listN.size() >= 2) {
            hashSet.add(h(i81.Q0(listN, " ", null, null, null, 62)));
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                hashSet.add(h((String) it.next()));
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList.add(next);
            }
        }
        return i81.x1(arrayList);
    }

    public static String j(String str, h13 h13Var, h13 h13Var2) {
        String strK = k(str, null);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i >= strK.length()) {
                break;
            }
            char cCharAt = strK.charAt(i);
            Character ch = (Character) a.get(Character.valueOf(cCharAt));
            if (ch != null) {
                int i3 = i + 1;
                int i4 = i3;
                while (i4 < strK.length() && i2 > 0) {
                    if (strK.charAt(i4) == cCharAt && cCharAt != ch.charValue()) {
                        i2++;
                    } else if (strK.charAt(i4) == ch.charValue()) {
                        i2--;
                    }
                    i4++;
                }
                if (i2 == 0) {
                    if (((Boolean) h13Var.b(rp8.D0(strK.substring(i3, i4 - 1)).toString())).booleanValue()) {
                        sb.append((CharSequence) strK, i, i4);
                    } else {
                        sb.append(' ');
                    }
                    i = i4;
                }
            }
            sb.append(cCharAt);
            i++;
        }
        List listN = n(sb.toString());
        List listY = r55.Y(i81.J0(listN));
        List listF0 = i81.F0(listN, 1);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF0) {
            if (((Boolean) h13Var2.b(rp8.D0((String) obj).toString())).booleanValue()) {
                arrayList.add(obj);
            }
        }
        String strQ0 = i81.Q0(i81.b1(listY, arrayList), " - ", null, null, new e59((byte) 19), 30);
        StringBuilder sb2 = new StringBuilder(strQ0.length());
        int length = strQ0.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt2 = strQ0.charAt(i5);
            if (cCharAt2 != ' ' || (sb2.length() != 0 && rp8.f0(sb2) != ' ')) {
                sb2.append(cCharAt2);
            }
        }
        return rp8.D0(sb2.toString()).toString();
    }

    public static String k(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        for (String str2 : r55.Z(" feat. ", " feat ", " ft. ", " ft ", " featuring ")) {
            int iC0 = rp8.c0(lowerCase, str2, 0, false, 6);
            if (iC0 >= 0) {
                int length = str.length();
                Iterator it = r55.Z(" - ", " – ", "(", "[", "（").iterator();
                while (it.hasNext()) {
                    int iC02 = rp8.c0(str, (String) it.next(), str2.length() + iC0, false, 4);
                    if (iC02 >= 0 && iC02 < length) {
                        length = iC02;
                    }
                }
                if (arrayList != null) {
                    arrayList.addAll(o(str.substring(str2.length() + iC0, length)));
                }
                return rp8.D0(str.substring(0, iC0) + " " + str.substring(length)).toString();
            }
        }
        return str;
    }

    public static xa9 l(String str) {
        Object obj;
        xa9 xa9Var;
        str.getClass();
        dg2 dg2Var = xa9.q0;
        int[] iArr = new int[dg2Var.a()];
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (Character.isLetter(iCodePointAt)) {
                Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(iCodePointAt);
                switch (unicodeScriptOf == null ? -1 : za9.a[unicodeScriptOf.ordinal()]) {
                    case 1:
                        xa9Var = xa9.X;
                        break;
                    case 2:
                    case 3:
                    case 4:
                        xa9Var = xa9.Y;
                        break;
                    case 5:
                        xa9Var = xa9.Z;
                        break;
                    case 6:
                        xa9Var = xa9.h0;
                        break;
                    case 7:
                        xa9Var = xa9.i0;
                        break;
                    case 8:
                        xa9Var = xa9.j0;
                        break;
                    case 9:
                    case DictionaryEntry.BASE_FORM /* 10 */:
                    case DictionaryEntry.READING /* 11 */:
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        xa9Var = xa9.k0;
                        break;
                    case 19:
                        xa9Var = xa9.l0;
                        break;
                    case 20:
                        xa9Var = xa9.m0;
                        break;
                    default:
                        xa9Var = xa9.n0;
                        break;
                }
                int iOrdinal = xa9Var.ordinal();
                iArr[iOrdinal] = iArr[iOrdinal] + 1;
            }
        }
        os3 os3Var = (os3) rt.M0(iArr).iterator();
        if (os3Var.Z) {
            Object next = os3Var.next();
            if (os3Var.Z) {
                int i = iArr[((Number) next).intValue()];
                do {
                    Object next2 = os3Var.next();
                    int i2 = iArr[((Number) next2).intValue()];
                    if (i < i2) {
                        next = next2;
                        i = i2;
                    }
                } while (os3Var.Z);
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        xa9 xa9Var2 = xa9.o0;
        if (num == null) {
            return xa9Var2;
        }
        int iIntValue = num.intValue();
        return iArr[iIntValue] == 0 ? xa9Var2 : (xa9) dg2Var.get(iIntValue);
    }

    public static g76 m(String str) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            Character ch = (Character) a.get(Character.valueOf(cCharAt));
            if (ch != null) {
                int i2 = i + 1;
                int i3 = 1;
                int i4 = i2;
                while (i4 < str.length() && i3 > 0) {
                    if (str.charAt(i4) == cCharAt && cCharAt != ch.charValue()) {
                        i3++;
                    } else if (str.charAt(i4) == ch.charValue()) {
                        i3--;
                    }
                    i4++;
                }
                if (i3 == 0) {
                    arrayList.add(new wa9(rp8.D0(str.substring(i2, i4 - 1)).toString(), true, false));
                    sb.append(' ');
                    i = i4;
                }
            }
            sb.append(cCharAt);
            i++;
        }
        List listN = n(sb.toString());
        String str2 = (String) i81.J0(listN);
        Iterator it = i81.F0(listN, 1).iterator();
        while (it.hasNext()) {
            arrayList.add(new wa9(rp8.D0((String) it.next()).toString(), false, true));
        }
        return new g76(rp8.D0(str2).toString(), arrayList);
    }

    public static List n(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if ((cCharAt == '-' || cCharAt == 8211 || cCharAt == 8212 || cCharAt == '|') && i3 > 0 && i3 < str.length() - 1 && str.charAt(i3 - 1) == ' ') {
                int i4 = i3 + 1;
                if (str.charAt(i4) == ' ') {
                    arrayList.add(str.substring(i2, i3));
                    i2 = i4;
                }
            }
        }
        arrayList.add(str.substring(i2));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!rp8.e0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2.isEmpty() ? r55.Y(str) : arrayList2;
    }

    public static ArrayList o(String str) {
        Object next;
        str.getClass();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int length = 0;
        while (length < str.length()) {
            char cCharAt = str.charAt(length);
            if (cCharAt == '&' || cCharAt == '/' || cCharAt == ';' || cCharAt == 215 || cCharAt == 12289 || cCharAt == '+' || cCharAt == ',') {
                p(sb, arrayList);
                length++;
            } else {
                Iterator it = r55.Z(" x ", " and ", " dan ", " feat. ", " ft. ", " with ", " vs ", " vs. ").iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (zp8.M(length, lowerCase, (String) next, false)) {
                        break;
                    }
                }
                String str2 = (String) next;
                if (str2 != null) {
                    p(sb, arrayList);
                    length += str2.length();
                } else {
                    sb.append(cCharAt);
                    length++;
                }
            }
        }
        p(sb, arrayList);
        return arrayList;
    }

    public static final void p(StringBuilder sb, ArrayList arrayList) {
        String string = rp8.D0(sb.toString()).toString();
        if (string.length() > 0) {
            arrayList.add(string);
        }
        sb.setLength(0);
    }

    public static String q(String str) {
        String strJ = j(str, new e59((byte) 17), new e59((byte) 18));
        return strJ.length() == 0 ? rp8.D0(str).toString() : strJ;
    }

    public static HashSet r(String str) {
        str.getClass();
        g76 g76VarM = m(k(str, null));
        String str2 = (String) g76VarM.X;
        List list = (List) g76VarM.Y;
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = ((wa9) it.next()).a;
            if (!e(str3) && !f(str3) && d(str3)) {
                hashSet.add(s(str3));
            }
        }
        String strN = u06.n(" ", s(str2), " ");
        for (String str4 : e) {
            if (str4.length() > 2) {
                if (rp8.R(strN, " " + str4 + " ", false)) {
                    hashSet.add(str4);
                }
            }
        }
        for (String str5 : f) {
            if (rp8.R(str2, str5, false)) {
                hashSet.add(str5);
            }
        }
        return hashSet;
    }

    public static String s(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strNormalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFD);
        StringBuilder sb = new StringBuilder(strNormalize.length());
        int length = strNormalize.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = strNormalize.charAt(i);
            if (Character.getType(cCharAt) != 6) {
                if (Character.isLetterOrDigit(cCharAt)) {
                    if (z && sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(cCharAt);
                    z = false;
                } else {
                    z = true;
                }
            }
        }
        return sb.toString();
    }
}
