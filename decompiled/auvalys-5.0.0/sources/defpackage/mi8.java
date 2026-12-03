package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mi8 implements jr8 {
    public static final Pattern k0 = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean X;
    public final i90 Y;
    public LinkedHashMap h0;
    public float i0 = -3.4028235E38f;
    public float j0 = -3.4028235E38f;
    public final i86 Z = new i86();

    public mi8(List list) throws NumberFormatException {
        if (list == null || list.isEmpty()) {
            this.X = false;
            this.Y = null;
            return;
        }
        this.X = true;
        String strO = ao9.o((byte[]) list.get(0));
        w02.A(strO.startsWith("Format:"));
        i90 i90VarA = i90.a(strO);
        i90VarA.getClass();
        this.Y = i90VarA;
        b(new i86((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i, Long.valueOf(j));
        arrayList2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i - 1)));
        return i;
    }

    public static long c(String str) {
        Matcher matcher = k0.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = ao9.a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc  */
    @Override // defpackage.jr8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var) throws NumberFormatException {
        Charset charset;
        i86 i86Var;
        i90 i90Var;
        long j;
        int i3;
        long jC;
        float f;
        float f2;
        int i4;
        float f3;
        int i5;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i6;
        int i7;
        int i8;
        float f4;
        float f5;
        float f6;
        boolean z;
        int i9;
        int i10;
        float f7;
        int i11;
        int i12;
        float f8;
        int i13;
        int iA;
        int i14;
        mi8 mi8Var = this;
        long j2 = ir8Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        i86 i86Var2 = mi8Var.Z;
        i86Var2.L(i + i2, bArr);
        i86Var2.N(i);
        Charset charsetJ = i86Var2.J();
        if (charsetJ == null) {
            charsetJ = StandardCharsets.UTF_8;
        }
        boolean z2 = mi8Var.X;
        if (!z2) {
            mi8Var.b(i86Var2, charsetJ);
        }
        i90 i90VarA = z2 ? mi8Var.Y : null;
        while (true) {
            String strN = i86Var2.n(charsetJ);
            if (strN == null) {
                long j3 = j2;
                ArrayList arrayList3 = (j3 == -9223372036854775807L || !ir8Var.b) ? null : new ArrayList();
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    List list = (List) arrayList.get(i15);
                    if (!list.isEmpty() || i15 == 0) {
                        if (i15 == arrayList.size() - 1) {
                            w57.m();
                            return;
                        }
                        long jLongValue = ((Long) arrayList2.get(i15)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i15 + 1)).longValue();
                        nq1 nq1Var = new nq1(jLongValue, jLongValue2 - jLongValue, list);
                        if (j3 == -9223372036854775807L || jLongValue2 >= j3) {
                            ui1Var.accept(nq1Var);
                        } else if (arrayList3 != null) {
                            arrayList3.add(nq1Var);
                        }
                    }
                }
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj = arrayList3.get(i16);
                        i16++;
                        ui1Var.accept((nq1) obj);
                    }
                    return;
                }
                return;
            }
            if (strN.startsWith("Format:")) {
                i90VarA = i90.a(strN);
            } else if (strN.startsWith("Dialogue:")) {
                if (i90VarA == null) {
                    r55.p0("SsaParser", "Skipping dialogue line before complete format: ".concat(strN));
                } else {
                    int i17 = i90VarA.f;
                    w02.A(strN.startsWith("Dialogue:"));
                    String strSubstring = strN.substring(9);
                    int i18 = i90VarA.a;
                    String[] strArrSplit = strSubstring.split(",", i17);
                    if (strArrSplit.length != i17) {
                        r55.p0("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strN));
                    } else if (i18 != -1) {
                        try {
                            i3 = Integer.parseInt(strArrSplit[i18].trim());
                        } catch (RuntimeException unused) {
                            r55.p0("SsaParser", "Fail to parse layer: " + strArrSplit[i18]);
                        }
                        jC = c(strArrSplit[i90VarA.b]);
                        charset = charsetJ;
                        if (jC != -9223372036854775807L) {
                            r55.p0("SsaParser", "Skipping invalid timing: ".concat(strN));
                            j = j2;
                            i90Var = i90VarA;
                            i86Var = i86Var2;
                            mi8Var = this;
                            charsetJ = charset;
                            j2 = j;
                            i90VarA = i90Var;
                            i86Var2 = i86Var;
                        } else {
                            j = j2;
                            long jC2 = c(strArrSplit[i90VarA.c]);
                            if (jC2 == -9223372036854775807L || jC2 <= jC) {
                                i90Var = i90VarA;
                                i86Var = i86Var2;
                                r55.p0("SsaParser", "Skipping invalid timing: ".concat(strN));
                            } else {
                                LinkedHashMap linkedHashMap = mi8Var.h0;
                                pi8 pi8Var = (linkedHashMap == null || (i14 = i90VarA.d) == -1) ? null : (pi8) linkedHashMap.get(strArrSplit[i14].trim());
                                String str = strArrSplit[i90VarA.e];
                                Matcher matcher = oi8.a.matcher(str);
                                i90Var = i90VarA;
                                PointF pointF = null;
                                int i19 = -1;
                                while (matcher.find()) {
                                    i86 i86Var3 = i86Var2;
                                    String strGroup = matcher.group(1);
                                    strGroup.getClass();
                                    try {
                                        PointF pointFA = oi8.a(strGroup);
                                        if (pointFA != null) {
                                            pointF = pointFA;
                                        }
                                    } catch (RuntimeException unused2) {
                                    }
                                    try {
                                        Matcher matcher2 = oi8.d.matcher(strGroup);
                                        if (matcher2.find()) {
                                            String strGroup2 = matcher2.group(1);
                                            strGroup2.getClass();
                                            iA = pi8.a(strGroup2);
                                        } else {
                                            iA = -1;
                                        }
                                        if (iA != -1) {
                                            i19 = iA;
                                        }
                                    } catch (RuntimeException unused3) {
                                    }
                                    i86Var2 = i86Var3;
                                }
                                i86Var = i86Var2;
                                String strReplace = oi8.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                float f9 = mi8Var.i0;
                                float f10 = mi8Var.j0;
                                SpannableString spannableString = new SpannableString(strReplace);
                                if (pi8Var != null) {
                                    boolean z3 = pi8Var.g;
                                    Integer num = pi8Var.d;
                                    Integer num2 = pi8Var.c;
                                    if (num2 != null) {
                                        z = z3;
                                        f = f9;
                                        f2 = f10;
                                        i9 = 33;
                                        i10 = 0;
                                        spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                    } else {
                                        z = z3;
                                        f = f9;
                                        f2 = f10;
                                        i9 = 33;
                                        i10 = 0;
                                    }
                                    if (pi8Var.j == 3 && num != null) {
                                        spannableString.setSpan(new BackgroundColorSpan(num.intValue()), i10, spannableString.length(), i9);
                                    }
                                    float f11 = pi8Var.e;
                                    if (f11 == -3.4028235E38f || f2 == -3.4028235E38f) {
                                        f7 = -3.4028235E38f;
                                        i11 = Integer.MIN_VALUE;
                                    } else {
                                        f7 = f11 / f2;
                                        i11 = 1;
                                    }
                                    boolean z4 = pi8Var.f;
                                    if (z4 && z) {
                                        i12 = i11;
                                        f8 = f7;
                                        i13 = 33;
                                        i4 = 0;
                                        spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                    } else {
                                        i12 = i11;
                                        f8 = f7;
                                        i13 = 33;
                                        i4 = 0;
                                        if (z4) {
                                            spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                        } else if (z) {
                                            spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                        }
                                    }
                                    if (pi8Var.h) {
                                        spannableString.setSpan(new UnderlineSpan(), i4, spannableString.length(), i13);
                                    }
                                    if (pi8Var.i) {
                                        spannableString.setSpan(new StrikethroughSpan(), i4, spannableString.length(), i13);
                                    }
                                    i5 = i12;
                                    f3 = f8;
                                } else {
                                    f = f9;
                                    f2 = f10;
                                    i4 = 0;
                                    f3 = -3.4028235E38f;
                                    i5 = Integer.MIN_VALUE;
                                }
                                if (i19 == -1) {
                                    i19 = pi8Var != null ? pi8Var.b : -1;
                                }
                                switch (i19) {
                                    case 0:
                                    default:
                                        wl1.z("Unknown alignment: ", i19, "SsaParser");
                                    case -1:
                                        alignment2 = null;
                                        break;
                                    case 1:
                                    case 4:
                                    case 7:
                                        alignment = Layout.Alignment.ALIGN_NORMAL;
                                        alignment2 = alignment;
                                        break;
                                    case 2:
                                    case 5:
                                    case 8:
                                        alignment = Layout.Alignment.ALIGN_CENTER;
                                        alignment2 = alignment;
                                        break;
                                    case 3:
                                    case 6:
                                    case 9:
                                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                        alignment2 = alignment;
                                        break;
                                }
                                int i20 = Integer.MIN_VALUE;
                                switch (i19) {
                                    case 0:
                                    default:
                                        wl1.z("Unknown alignment: ", i19, "SsaParser");
                                    case -1:
                                        i6 = Integer.MIN_VALUE;
                                        break;
                                    case 1:
                                    case 4:
                                    case 7:
                                        i6 = i4;
                                        break;
                                    case 2:
                                    case 5:
                                    case 8:
                                        i6 = 1;
                                        break;
                                    case 3:
                                    case 6:
                                    case 9:
                                        i6 = 2;
                                        break;
                                }
                                switch (i19) {
                                    case -1:
                                        break;
                                    case 0:
                                    default:
                                        wl1.z("Unknown alignment: ", i19, "SsaParser");
                                        break;
                                    case 1:
                                    case 2:
                                    case 3:
                                        i20 = 2;
                                        break;
                                    case 4:
                                    case 5:
                                    case 6:
                                        i20 = 1;
                                        break;
                                    case 7:
                                    case 8:
                                    case 9:
                                        i20 = i4;
                                        break;
                                }
                                if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
                                    float f12 = 0.95f;
                                    if (i6 != 0) {
                                        i7 = 1;
                                        if (i6 != 1) {
                                            i8 = 2;
                                            f4 = i6 != 2 ? -3.4028235E38f : 0.95f;
                                        } else {
                                            i8 = 2;
                                            f4 = 0.5f;
                                        }
                                    } else {
                                        i7 = 1;
                                        i8 = 2;
                                        f4 = 0.05f;
                                    }
                                    if (i20 == 0) {
                                        f12 = 0.05f;
                                    } else if (i20 == i7) {
                                        f12 = 0.5f;
                                    } else if (i20 != i8) {
                                        f12 = -3.4028235E38f;
                                    }
                                    f5 = f12;
                                    f6 = f4;
                                } else {
                                    f6 = pointF.x / f;
                                    f5 = pointF.y / f2;
                                }
                                kq1 kq1Var = new kq1(spannableString, alignment2, null, null, f5, i4, i20, f6, i6, i5, f3, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, i3);
                                int iA2 = a(jC2, arrayList2, arrayList);
                                for (int iA3 = a(jC, arrayList2, arrayList); iA3 < iA2; iA3++) {
                                    ((List) arrayList.get(iA3)).add(kq1Var);
                                }
                            }
                            mi8Var = this;
                            charsetJ = charset;
                            j2 = j;
                            i90VarA = i90Var;
                            i86Var2 = i86Var;
                        }
                    } else {
                        i3 = 0;
                        jC = c(strArrSplit[i90VarA.b]);
                        charset = charsetJ;
                        if (jC != -9223372036854775807L) {
                        }
                    }
                }
                charset = charsetJ;
                j = j2;
                i90Var = i90VarA;
                i86Var = i86Var2;
                mi8Var = this;
                charsetJ = charset;
                j2 = j;
                i90VarA = i90Var;
                i86Var2 = i86Var;
            } else {
                charset = charsetJ;
                j = j2;
                i90Var = i90VarA;
                i86Var = i86Var2;
                mi8Var = this;
                charsetJ = charset;
                j2 = j;
                i90VarA = i90Var;
                i86Var2 = i86Var;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i86 i86Var, Charset charset) throws NumberFormatException {
        int i;
        pi8 pi8Var;
        int i2;
        while (true) {
            String strN = i86Var.n(charset);
            if (strN == null) {
                return;
            }
            int i3 = 0;
            int i4 = 91;
            if ("[Script Info]".equalsIgnoreCase(strN)) {
                while (true) {
                    String strN2 = i86Var.n(charset);
                    if (strN2 == null) {
                        break;
                    }
                    if (i86Var.a() != 0) {
                        if ((i86Var.h(charset) != 0 ? i52.n(r2 >>> 8) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] strArrSplit = strN2.split(":");
                    if (strArrSplit.length == 2) {
                        String strD1 = s38.d1(strArrSplit[0].trim());
                        strD1.getClass();
                        if (strD1.equals("playresx")) {
                            this.i0 = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strD1.equals("playresy")) {
                            try {
                                this.j0 = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strN)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ni8 ni8Var = null;
                while (true) {
                    String strN3 = i86Var.n(charset);
                    if (strN3 != null) {
                        if (i86Var.a() != 0) {
                            if ((i86Var.h(charset) != 0 ? i52.n(r0 >>> 8) : 1114112) == i4) {
                            }
                        }
                        int i5 = -1;
                        if (strN3.startsWith("Format:")) {
                            String[] strArrSplit2 = TextUtils.split(strN3.substring(7), ",");
                            int i6 = -1;
                            int i7 = -1;
                            int i8 = -1;
                            int i9 = -1;
                            int i10 = -1;
                            int i11 = -1;
                            int i12 = -1;
                            int i13 = -1;
                            int i14 = -1;
                            int i15 = -1;
                            for (int i16 = i3; i16 < strArrSplit2.length; i16++) {
                                String strD12 = s38.d1(strArrSplit2[i16].trim());
                                strD12.getClass();
                                switch (strD12.hashCode()) {
                                    case -1178781136:
                                        if (strD12.equals("italic")) {
                                            i = i3;
                                            break;
                                        } else {
                                            i = -1;
                                            break;
                                        }
                                    case -1026963764:
                                        if (strD12.equals("underline")) {
                                            i = 1;
                                            break;
                                        }
                                        break;
                                    case -192095652:
                                        if (strD12.equals("strikeout")) {
                                            i = 2;
                                            break;
                                        }
                                        break;
                                    case -70925746:
                                        if (strD12.equals("primarycolour")) {
                                            i = 3;
                                            break;
                                        }
                                        break;
                                    case 3029637:
                                        if (strD12.equals("bold")) {
                                            i = 4;
                                            break;
                                        }
                                        break;
                                    case 3373707:
                                        if (strD12.equals("name")) {
                                            i = 5;
                                            break;
                                        }
                                        break;
                                    case 366554320:
                                        if (strD12.equals("fontsize")) {
                                            i = 6;
                                            break;
                                        }
                                        break;
                                    case 767321349:
                                        if (strD12.equals("borderstyle")) {
                                            i = 7;
                                            break;
                                        }
                                        break;
                                    case 1767875043:
                                        if (strD12.equals("alignment")) {
                                            i = 8;
                                            break;
                                        }
                                        break;
                                    case 1988365454:
                                        if (strD12.equals("outlinecolour")) {
                                            i = 9;
                                            break;
                                        }
                                        break;
                                }
                                switch (i) {
                                    case 0:
                                        i12 = i16;
                                        break;
                                    case 1:
                                        i13 = i16;
                                        break;
                                    case 2:
                                        i14 = i16;
                                        break;
                                    case 3:
                                        i8 = i16;
                                        break;
                                    case 4:
                                        i11 = i16;
                                        break;
                                    case 5:
                                        i6 = i16;
                                        break;
                                    case 6:
                                        i10 = i16;
                                        break;
                                    case 7:
                                        i15 = i16;
                                        break;
                                    case 8:
                                        i7 = i16;
                                        break;
                                    case 9:
                                        i9 = i16;
                                        break;
                                }
                            }
                            ni8Var = i6 != -1 ? new ni8(i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, strArrSplit2.length) : null;
                        } else {
                            if (strN3.startsWith("Style:")) {
                                if (ni8Var == null) {
                                    r55.p0("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strN3));
                                } else {
                                    w02.A(strN3.startsWith("Style:"));
                                    String[] strArrSplit3 = TextUtils.split(strN3.substring(6), ",");
                                    int length = strArrSplit3.length;
                                    int i17 = ni8Var.k;
                                    if (length != i17) {
                                        int length2 = strArrSplit3.length;
                                        String str = ao9.a;
                                        Locale locale = Locale.US;
                                        StringBuilder sbU = u06.u("Skipping malformed 'Style:' line (expected ", i17, " values, found ", length2, "): '");
                                        sbU.append(strN3);
                                        sbU.append("'");
                                        r55.p0("SsaStyle", sbU.toString());
                                    } else {
                                        try {
                                            String strTrim = strArrSplit3[ni8Var.a].trim();
                                            int i18 = ni8Var.b;
                                            int iA = i18 != -1 ? pi8.a(strArrSplit3[i18].trim()) : -1;
                                            int i19 = ni8Var.c;
                                            Integer numC = i19 != -1 ? pi8.c(strArrSplit3[i19].trim()) : null;
                                            int i20 = ni8Var.d;
                                            Integer numC2 = i20 != -1 ? pi8.c(strArrSplit3[i20].trim()) : null;
                                            int i21 = ni8Var.e;
                                            float f = -3.4028235E38f;
                                            if (i21 != -1) {
                                                String strTrim2 = strArrSplit3[i21].trim();
                                                try {
                                                    f = Float.parseFloat(strTrim2);
                                                } catch (NumberFormatException e) {
                                                    r55.q0("SsaStyle", "Failed to parse font size: '" + strTrim2 + "'", e);
                                                }
                                            }
                                            float f2 = f;
                                            int i22 = ni8Var.f;
                                            boolean z = i22 != -1 && pi8.b(strArrSplit3[i22].trim());
                                            int i23 = ni8Var.g;
                                            boolean z2 = i23 != -1 && pi8.b(strArrSplit3[i23].trim());
                                            int i24 = ni8Var.h;
                                            boolean z3 = i24 != -1 && pi8.b(strArrSplit3[i24].trim());
                                            int i25 = ni8Var.i;
                                            boolean z4 = i25 != -1 && pi8.b(strArrSplit3[i25].trim());
                                            int i26 = ni8Var.j;
                                            if (i26 != -1) {
                                                String strTrim3 = strArrSplit3[i26].trim();
                                                try {
                                                    i2 = Integer.parseInt(strTrim3.trim());
                                                } catch (NumberFormatException unused2) {
                                                }
                                                if (i2 == 1 || i2 == 3) {
                                                    i5 = i2;
                                                } else {
                                                    r55.p0("SsaStyle", "Ignoring unknown BorderStyle: " + strTrim3);
                                                }
                                            }
                                            pi8Var = new pi8(strTrim, iA, numC, numC2, f2, z, z2, z3, z4, i5);
                                        } catch (RuntimeException e2) {
                                            r55.q0("SsaStyle", "Skipping malformed 'Style:' line: '" + strN3 + "'", e2);
                                        }
                                        if (pi8Var != null) {
                                            linkedHashMap.put(pi8Var.a, pi8Var);
                                        }
                                    }
                                    pi8Var = null;
                                    if (pi8Var != null) {
                                    }
                                }
                            }
                            i3 = 0;
                            i4 = 91;
                        }
                    }
                }
                this.h0 = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strN)) {
                r55.V("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strN)) {
                return;
            }
        }
    }
}
