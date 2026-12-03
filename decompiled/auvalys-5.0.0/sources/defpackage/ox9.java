package defpackage;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ox9 {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");
    public static final Pattern b = Pattern.compile("(\\S+?):(\\S+)");
    public static final Map c;
    public static final Map d;

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        d = Collections.unmodifiableMap(map2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, lx9 lx9Var, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i;
        int length;
        int i2;
        int i3;
        int i4;
        int i5;
        i = lx9Var.b;
        length = spannableStringBuilder.length();
        String str2 = lx9Var.a;
        str2.getClass();
        i2 = -1;
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case "c":
                for (String str3 : lx9Var.d) {
                    Map map = c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i, length, 33);
                    } else {
                        Map map2 = d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i, length, 33);
                        }
                    }
                }
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case "v":
                spannableStringBuilder.setSpan(new zv9(lx9Var.c), i, length, 33);
                break;
            case "ruby":
                int iC = c(list2, str, lx9Var);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, kx9.c);
                int i6 = lx9Var.b;
                int i7 = 0;
                int length2 = 0;
                while (i7 < arrayList.size()) {
                    if ("rt".equals(((kx9) arrayList.get(i7)).a.a)) {
                        kx9 kx9Var = (kx9) arrayList.get(i7);
                        int iC2 = c(list2, str, kx9Var.a);
                        if (iC2 == i2) {
                            iC2 = iC != i2 ? iC : 1;
                        }
                        int i8 = kx9Var.a.b - length2;
                        int i9 = kx9Var.b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i8, i9);
                        spannableStringBuilder.delete(i8, i9);
                        spannableStringBuilder.setSpan(new mm7(charSequenceSubSequence.toString(), iC2), i6, i8, 33);
                        length2 = charSequenceSubSequence.length() + length2;
                        i6 = i8;
                    }
                    i7++;
                    i2 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList arrayListB = b(list2, str, lx9Var);
        for (int i10 = 0; i10 < arrayListB.size(); i10++) {
            ix9 ix9Var = ((mx9) arrayListB.get(i10)).Y;
            int i11 = ix9Var.l;
            if (i11 == -1 && ix9Var.m == -1) {
                i3 = -1;
            } else {
                i3 = (ix9Var.m == 1 ? (char) 2 : (char) 0) | (i11 == 1 ? (char) 1 : (char) 0);
            }
            if (i3 != -1) {
                int i12 = ix9Var.l;
                if (i12 == -1 && ix9Var.m == -1) {
                    i5 = -1;
                    i4 = 1;
                } else {
                    i4 = 1;
                    i5 = (i12 == 1 ? 1 : 0) | (ix9Var.m == 1 ? 2 : 0);
                }
                y12.D(spannableStringBuilder, new StyleSpan(i5), i, length);
            } else {
                i4 = 1;
            }
            if (ix9Var.j == i4) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i, length, 33);
            }
            if (ix9Var.k == i4) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
            }
            if (ix9Var.g) {
                if (!ix9Var.g) {
                    qi0.p("Font color not defined");
                    return;
                }
                y12.D(spannableStringBuilder, new ForegroundColorSpan(ix9Var.f), i, length);
            }
            if (ix9Var.i) {
                if (!ix9Var.i) {
                    qi0.p("Background color not defined.");
                    return;
                }
                y12.D(spannableStringBuilder, new BackgroundColorSpan(ix9Var.h), i, length);
            }
            if (ix9Var.e != null) {
                y12.D(spannableStringBuilder, new TypefaceSpan(ix9Var.e), i, length);
            }
            int i13 = ix9Var.n;
            if (i13 == 1) {
                y12.D(spannableStringBuilder, new AbsoluteSizeSpan((int) ix9Var.o, true), i, length);
            } else if (i13 == 2) {
                y12.D(spannableStringBuilder, new RelativeSizeSpan(ix9Var.o), i, length);
            } else if (i13 == 3) {
                y12.D(spannableStringBuilder, new RelativeSizeSpan(ix9Var.o / 100.0f), i, length);
            }
            if (ix9Var.q) {
                spannableStringBuilder.setSpan(new cf3(), i, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList b(List list, String str, lx9 lx9Var) {
        int size;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ix9 ix9Var = (ix9) list.get(i);
            String str2 = lx9Var.a;
            Set set = lx9Var.d;
            String str3 = lx9Var.c;
            if (ix9Var.a.isEmpty() && ix9Var.b.isEmpty() && ix9Var.c.isEmpty() && ix9Var.d.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                int iA = ix9.a(ix9.a(ix9.a(0, 1073741824, ix9Var.a, str), 2, ix9Var.b, str2), 4, ix9Var.d, str3);
                size = (iA == -1 || !set.containsAll(ix9Var.c)) ? 0 : iA + (ix9Var.c.size() * 4);
            }
            if (size > 0) {
                arrayList.add(new mx9(size, ix9Var));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List list, String str, lx9 lx9Var) {
        ArrayList arrayListB = b(list, str, lx9Var);
        for (int i = 0; i < arrayListB.size(); i++) {
            int i2 = ((mx9) arrayListB.get(i)).Y.p;
            if (i2 != -1) {
                return i2;
            }
        }
        return -1;
    }

    public static jx9 d(String str, Matcher matcher, i86 i86Var, ArrayList arrayList) {
        nx9 nx9Var = new nx9();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            nx9Var.a = px9.b(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            nx9Var.b = px9.b(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, nx9Var);
            StringBuilder sb = new StringBuilder();
            String strN = i86Var.n(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strN)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strN.trim());
                strN = i86Var.n(StandardCharsets.UTF_8);
            }
            nx9Var.c = f(str, sb.toString(), arrayList);
            return new jx9(nx9Var.a().a(), nx9Var.a, nx9Var.b);
        } catch (IllegalArgumentException unused) {
            r55.p0("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(String str, nx9 nx9Var) {
        int i;
        int i2;
        int i3;
        Matcher matcher = b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, nx9Var);
                } else {
                    char c2 = 5;
                    boolean z = false;
                    if ("align".equals(strGroup)) {
                        switch (strGroup2.hashCode()) {
                            case -1364013995:
                                if (!strGroup2.equals("center")) {
                                    z = -1;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (strGroup2.equals("middle")) {
                                    z = true;
                                    break;
                                }
                                break;
                            case 100571:
                                if (strGroup2.equals("end")) {
                                    z = 2;
                                    break;
                                }
                                break;
                            case 3317767:
                                if (strGroup2.equals("left")) {
                                    z = 3;
                                    break;
                                }
                                break;
                            case 108511772:
                                if (strGroup2.equals("right")) {
                                    z = 4;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (strGroup2.equals("start")) {
                                    z = 5;
                                    break;
                                }
                                break;
                        }
                        switch (z) {
                            case false:
                            case true:
                                i = 2;
                                break;
                            case true:
                                i = 3;
                                break;
                            case true:
                                i = 4;
                                break;
                            case true:
                                i = 5;
                                break;
                            case true:
                                i = 1;
                                break;
                            default:
                                r55.p0("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                                i = 2;
                                break;
                        }
                        nx9Var.d = i;
                    } else if ("position".equals(strGroup)) {
                        int iIndexOf = strGroup2.indexOf(44);
                        if (iIndexOf != -1) {
                            String strSubstring = strGroup2.substring(iIndexOf + 1);
                            switch (strSubstring.hashCode()) {
                                case -1842484672:
                                    if (!strSubstring.equals("line-left")) {
                                        c2 = 65535;
                                        break;
                                    } else {
                                        c2 = 0;
                                        break;
                                    }
                                case -1364013995:
                                    if (strSubstring.equals("center")) {
                                        c2 = 1;
                                        break;
                                    }
                                    break;
                                case -1276788989:
                                    if (strSubstring.equals("line-right")) {
                                        c2 = 2;
                                        break;
                                    }
                                    break;
                                case -1074341483:
                                    if (strSubstring.equals("middle")) {
                                        c2 = 3;
                                        break;
                                    }
                                    break;
                                case 100571:
                                    if (strSubstring.equals("end")) {
                                        c2 = 4;
                                        break;
                                    }
                                    break;
                                case 109757538:
                                    if (!strSubstring.equals("start")) {
                                    }
                                    break;
                            }
                            switch (c2) {
                                case 0:
                                case 5:
                                    i2 = 0;
                                    break;
                                case 1:
                                case 3:
                                    i2 = 1;
                                    break;
                                case 2:
                                case 4:
                                    i2 = 2;
                                    break;
                                default:
                                    r55.p0("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                    i2 = Integer.MIN_VALUE;
                                    break;
                            }
                            nx9Var.i = i2;
                            strGroup2 = strGroup2.substring(0, iIndexOf);
                        }
                        nx9Var.h = px9.a(strGroup2);
                    } else if ("size".equals(strGroup)) {
                        nx9Var.j = px9.a(strGroup2);
                    } else if ("vertical".equals(strGroup)) {
                        if (strGroup2.equals("lr")) {
                            i3 = 2;
                        } else if (strGroup2.equals("rl")) {
                            i3 = 1;
                        } else {
                            r55.p0("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i3 = Integer.MIN_VALUE;
                        }
                        nx9Var.k = i3;
                    } else {
                        r55.p0("WebvttCueParser", "Unknown cue setting " + strGroup + ":" + strGroup2);
                    }
                }
            } catch (NumberFormatException unused) {
                r55.p0("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannedString f(String str, String str2, List list) {
        String str3;
        char c2;
        String strSubstring;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String strTrim = "";
            if (i >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    a(str, (lx9) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                a(str, new lx9("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    strSubstring = str2.substring(i, iIndexOf);
                    switch (strSubstring) {
                        case "gt":
                            spannableStringBuilder.append('>');
                            break;
                        case "lt":
                            spannableStringBuilder.append('<');
                            break;
                        case "amp":
                            spannableStringBuilder.append('&');
                            break;
                        case "nbsp":
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            r55.p0("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i++;
            } else {
                int length = i + 1;
                if (length < str2.length()) {
                    boolean z = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i2 = length - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = i + (z ? 2 : 1);
                    if (!z2) {
                        i2 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i3, i2);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim2 = strSubstring2.trim();
                        w02.A(!strTrim2.isEmpty());
                        String str4 = ao9.a;
                        str3 = strTrim2.split("[ \\.]", 2)[0];
                        str3.getClass();
                        switch (str3) {
                            case "b":
                            case "c":
                            case "i":
                            case "u":
                            case "v":
                            case "rt":
                            case "lang":
                            case "ruby":
                                if (z) {
                                    while (!arrayDeque.isEmpty()) {
                                        lx9 lx9Var = (lx9) arrayDeque.pop();
                                        a(str, lx9Var, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new kx9(lx9Var, spannableStringBuilder.length()));
                                        }
                                        if (lx9Var.a.equals(str3)) {
                                            break;
                                        }
                                    }
                                    break;
                                } else if (!z2) {
                                    int length2 = spannableStringBuilder.length();
                                    String strTrim3 = strSubstring2.trim();
                                    w02.A(!strTrim3.isEmpty());
                                    int iIndexOf4 = strTrim3.indexOf(" ");
                                    if (iIndexOf4 == -1) {
                                        c2 = 0;
                                    } else {
                                        strTrim = strTrim3.substring(iIndexOf4).trim();
                                        c2 = 0;
                                        strTrim3 = strTrim3.substring(0, iIndexOf4);
                                    }
                                    String[] strArrSplit = strTrim3.split("\\.", -1);
                                    String str5 = strArrSplit[c2];
                                    HashSet hashSet = new HashSet();
                                    for (int i4 = 1; i4 < strArrSplit.length; i4++) {
                                        hashSet.add(strArrSplit[i4]);
                                    }
                                    arrayDeque.push(new lx9(str5, length2, strTrim, hashSet));
                                    break;
                                }
                                break;
                        }
                    }
                }
                i = length;
            }
        }
    }

    public static void g(String str, nx9 nx9Var) {
        String strSubstring;
        int i;
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            strSubstring = str.substring(iIndexOf + 1);
            i = 2;
            switch (strSubstring) {
                case "center":
                case "middle":
                    i = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i = 0;
                    break;
                default:
                    r55.p0("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                    i = Integer.MIN_VALUE;
                    break;
            }
            nx9Var.g = i;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            nx9Var.e = px9.a(str);
            nx9Var.f = false;
        } else {
            nx9Var.e = Integer.parseInt(str);
            nx9Var.f = true;
        }
    }
}
