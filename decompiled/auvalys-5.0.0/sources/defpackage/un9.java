package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.text.Layout;
import java.nio.charset.Charset;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class un9 {
    public static hl3 b;
    public final /* synthetic */ byte a;

    public /* synthetic */ un9(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static bb9 c(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return bb9.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return bb9.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return bb9.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return bb9.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return bb9.SSL_3_0;
        }
        qi0.n("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static final float d(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final sm3 e() {
        ArrayList arrayList;
        ArrayList arrayList2 = v12.a.X;
        int i = 0;
        if (arrayList2.isEmpty()) {
            arrayList = v12.a.X;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((c57) obj) instanceof qt8) {
                    }
                }
            }
            return sm3.X;
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (((c57) obj2) instanceof rt8) {
                break;
            }
        }
        arrayList = v12.a.X;
        if (!arrayList.isEmpty()) {
        }
        return sm3.X;
        return sm3.Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x025e A[EDGE_INSN: B:203:0x025e->B:144:0x025e BREAK  A[LOOP:5: B:154:0x027a->B:206:0x027a], EDGE_INSN: B:204:0x025e->B:144:0x025e BREAK  A[LOOP:5: B:154:0x027a->B:206:0x027a]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int f(a79 a79Var, Layout layout, r81 r81Var, int i, RectF rectF, rt7 rt7Var, w0 w0Var, boolean z) {
        a74[] a74VarArr;
        a74[] a74VarArr2;
        int i2;
        int iD;
        int i3;
        int i4;
        int iC;
        Bidi bidiCreateLineBidi;
        boolean z2;
        float fA;
        float fA2;
        float fA3;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i5 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i5];
        Layout layout2 = a79Var.f;
        int lineStart2 = layout2.getLineStart(i);
        int iE = a79Var.e(i);
        if (i5 < (iE - lineStart2) * 2) {
            hq3.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        xe3 xe3Var = new xe3(a79Var);
        boolean z3 = false;
        boolean z4 = layout2.getParagraphDirection(i) == 1;
        int i6 = 0;
        while (lineStart2 < iE) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z4 && !zIsRtlCharAt) {
                fA = xe3Var.a(lineStart2, z3, z3, true);
                fA3 = xe3Var.a(lineStart2 + 1, true, true, true);
                z2 = z4;
            } else if (z4 && zIsRtlCharAt) {
                z2 = z4;
                fA3 = xe3Var.a(lineStart2, false, false, false);
                fA = xe3Var.a(lineStart2 + 1, true, true, false);
            } else {
                z2 = z4;
                if (zIsRtlCharAt) {
                    fA2 = xe3Var.a(lineStart2, false, false, true);
                    fA = xe3Var.a(lineStart2 + 1, true, true, true);
                } else {
                    fA = xe3Var.a(lineStart2, false, false, false);
                    fA2 = xe3Var.a(lineStart2 + 1, true, true, false);
                }
                fA3 = fA2;
            }
            fArr[i6] = fA;
            fArr[i6 + 1] = fA3;
            i6 += 2;
            lineStart2++;
            z4 = z2;
            z3 = false;
        }
        Layout layout3 = (Layout) r81Var.X;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int iX = r81Var.x(lineStart3, false);
        int iY = r81Var.y(iX);
        int i7 = lineStart3 - iY;
        int i8 = lineEnd2 - iY;
        Bidi bidiH = r81Var.h(iX);
        if (bidiH == null || (bidiCreateLineBidi = bidiH.createLineBidi(i7, i8)) == null) {
            a74VarArr = new a74[]{new a74(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            a74VarArr = new a74[runCount];
            int i9 = 0;
            while (i9 < runCount) {
                int i10 = runCount;
                a74VarArr[i9] = new a74(bidiCreateLineBidi.getRunStart(i9) + lineStart3, bidiCreateLineBidi.getRunLimit(i9) + lineStart3, bidiCreateLineBidi.getRunLevel(i9) % 2 == 1);
                i9++;
                runCount = i10;
            }
        }
        ns3 ps3Var = z ? new ps3(0, a74VarArr.length - 1, 1) : new ns3(a74VarArr.length - 1, 0, -1);
        int i11 = ps3Var.X;
        int i12 = ps3Var.Y;
        int i13 = ps3Var.Z;
        if ((i13 <= 0 || i11 > i12) && (i13 >= 0 || i12 > i11)) {
            return -1;
        }
        while (true) {
            a74 a74Var = a74VarArr[i11];
            boolean z5 = a74Var.c;
            int iA = a74Var.a;
            int iB = a74Var.b;
            float f = z5 ? fArr[((iB - 1) - lineStart) * 2] : fArr[(iA - lineStart) * 2];
            float fD = z5 ? d(iA, lineStart, fArr) : d(iB - 1, lineStart, fArr);
            float f2 = rectF.left;
            int i14 = i13;
            if (!z) {
                a74VarArr2 = a74VarArr;
                if (fD >= f2) {
                    float f3 = rectF.right;
                    if (f > f3) {
                        iB = -1;
                        iA = iB;
                    } else {
                        if ((z5 || f3 < fD) && (!z5 || f2 > f)) {
                            int i15 = iB;
                            int i16 = iA;
                            while (i15 - i16 > 1) {
                                int i17 = (i15 + i16) / 2;
                                float f4 = fArr[(i17 - lineStart) * 2];
                                int i18 = i15;
                                if ((z5 || f4 <= rectF.right) && (!z5 || f4 >= rectF.left)) {
                                    i15 = i18;
                                    i16 = i17;
                                } else {
                                    i15 = i17;
                                }
                            }
                            i2 = z5 ? i15 : i16;
                        } else {
                            i2 = iB - 1;
                        }
                        int iC2 = rt7Var.c(i2 + 1);
                        if (iC2 != -1 && (iD = rt7Var.d(iC2)) > iA) {
                            if (iC2 < iA) {
                                iC2 = iA;
                            }
                            if (iD <= iB) {
                                iB = iD;
                            }
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int iC3 = iC2;
                            while (true) {
                                rectF2.left = z5 ? fArr[((iB - 1) - lineStart) * 2] : fArr[(iC3 - lineStart) * 2];
                                rectF2.right = z5 ? d(iC3, lineStart, fArr) : d(iB - 1, lineStart, fArr);
                                if (((Boolean) w0Var.l(rectF2, rectF)).booleanValue()) {
                                    break;
                                }
                                iB = rt7Var.b(iB);
                                if (iB == -1 || iB <= iA) {
                                    break;
                                }
                                iC3 = rt7Var.c(iB);
                                if (iC3 < iA) {
                                    iC3 = iA;
                                }
                            }
                            iB = -1;
                            iA = iB;
                        }
                    }
                }
            } else if (fD >= f2) {
                float f5 = rectF.right;
                if (f > f5) {
                    a74VarArr2 = a74VarArr;
                    iA = -1;
                } else {
                    if ((z5 || f2 > f) && (!z5 || f5 < fD)) {
                        int i19 = iB;
                        int i20 = iA;
                        while (true) {
                            i3 = i19;
                            if (i19 - i20 <= 1) {
                                break;
                            }
                            int i21 = (i3 + i20) / 2;
                            float f6 = fArr[(i21 - lineStart) * 2];
                            if ((z5 || f6 <= rectF.left) && (!z5 || f6 >= rectF.right)) {
                                i19 = i3;
                                i20 = i21;
                            } else {
                                i19 = i21;
                            }
                        }
                        i4 = z5 ? i3 : i20;
                    } else {
                        i4 = iA;
                    }
                    int iD2 = rt7Var.d(i4);
                    if (iD2 != -1 && (iC = rt7Var.c(iD2)) < iB) {
                        if (iC >= iA) {
                            iA = iC;
                        }
                        if (iD2 > iB) {
                            iD2 = iB;
                        }
                        a74VarArr2 = a74VarArr;
                        RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                        int iD3 = iD2;
                        while (true) {
                            rectF3.left = z5 ? fArr[((iD3 - 1) - lineStart) * 2] : fArr[(iA - lineStart) * 2];
                            rectF3.right = z5 ? d(iA, lineStart, fArr) : d(iD3 - 1, lineStart, fArr);
                            if (((Boolean) w0Var.l(rectF3, rectF)).booleanValue()) {
                                break;
                            }
                            iA = rt7Var.a(iA);
                            if (iA == -1 || iA >= iB) {
                                break;
                            }
                            iD3 = rt7Var.d(iA);
                            if (iD3 > iB) {
                                iD3 = iB;
                            }
                        }
                    }
                    iA = -1;
                }
            }
            if (iA >= 0) {
                return iA;
            }
            if (i11 == i12) {
                return -1;
            }
            i11 += i14;
            i13 = i14;
            a74VarArr = a74VarArr2;
        }
    }

    public static final hl3 g() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(3.0f, 18.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(5.0f);
        w86VarD.n(-2.0f);
        w86VarD.h(4.0f, 17.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.c();
        w86VarD.j(3.0f, 6.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(9.0f);
        w86VarD.h(13.0f, 5.0f);
        w86VarD.h(4.0f, 5.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.c();
        w86VarD.j(13.0f, 20.0f);
        w86VarD.n(-1.0f);
        w86VarD.g(7.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.g(-7.0f);
        w86VarD.n(-1.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(4.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.c();
        w86VarD.j(7.0f, 10.0f);
        w86VarD.n(1.0f);
        w86VarD.h(4.0f, 11.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(3.0f);
        w86VarD.n(1.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-4.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.c();
        w86VarD.j(21.0f, 12.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.g(-9.0f);
        w86VarD.n(2.0f);
        w86VarD.g(9.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.c();
        w86VarD.j(16.0f, 9.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.h(17.0f, 7.0f);
        w86VarD.g(3.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.g(-3.0f);
        w86VarD.h(17.0f, 4.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(4.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final String h(int i, int i2, Object[] objArr, lf1 lf1Var) {
        return ((Resources) ((b33) lf1Var).k(ch.c)).getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String i(int i, lf1 lf1Var) {
        return ((Resources) ((b33) lf1Var).k(ch.c)).getString(i);
    }

    public static final String j(int i, Object[] objArr, lf1 lf1Var) {
        return ((Resources) ((b33) lf1Var).k(ch.c)).getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public static boolean k(kd8 kd8Var) {
        xb8 xb8Var = kd8Var.a;
        String str = xb8Var.a;
        return (zp8.N(str, "local:", false) || rp8.e0(str) || xb8Var.s || xb8Var.r || xb8Var.q || rp8.e0(xb8Var.b)) ? false : true;
    }

    public static final void l(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(byte[] bArr, int i, int i2) throws cu3 {
        switch (this.a) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                int i3 = i + i2;
                char[] cArr = new char[i2];
                int i4 = 0;
                while (i < i3) {
                    byte b2 = bArr[i];
                    if (b2 < 0) {
                        while (i < i3) {
                            int i5 = i + 1;
                            byte b3 = bArr[i];
                            if (b3 >= 0) {
                                int i6 = i4 + 1;
                                cArr[i4] = (char) b3;
                                while (i5 < i3) {
                                    byte b4 = bArr[i5];
                                    if (b4 >= 0) {
                                        i5++;
                                        cArr[i6] = (char) b4;
                                        i6++;
                                    } else {
                                        i4 = i6;
                                        i = i5;
                                    }
                                }
                                i4 = i6;
                                i = i5;
                            } else if (b3 < -32) {
                                if (i5 >= i3) {
                                    throw cu3.a();
                                }
                                i += 2;
                                byte b5 = bArr[i5];
                                int i7 = i4 + 1;
                                if (b3 < -62 || lp8.h(b5)) {
                                    throw cu3.a();
                                }
                                cArr[i4] = (char) ((b5 & 63) | ((b3 & 31) << 6));
                                i4 = i7;
                            } else {
                                if (b3 >= -16) {
                                    if (i5 >= i3 - 2) {
                                        throw cu3.a();
                                    }
                                    byte b6 = bArr[i5];
                                    int i8 = i + 3;
                                    byte b7 = bArr[i + 2];
                                    i += 4;
                                    byte b8 = bArr[i8];
                                    int i9 = i4 + 1;
                                    if (!lp8.h(b6)) {
                                        if ((((b6 + 112) + (b3 << 28)) >> 30) == 0 && !lp8.h(b7) && !lp8.h(b8)) {
                                            int i10 = ((b6 & 63) << 12) | ((b3 & 7) << 18) | ((b7 & 63) << 6) | (b8 & 63);
                                            cArr[i4] = (char) ((i10 >>> 10) + 55232);
                                            cArr[i9] = (char) ((i10 & 1023) + 56320);
                                            i4 += 2;
                                        }
                                    }
                                    throw cu3.a();
                                }
                                if (i5 >= i3 - 1) {
                                    throw cu3.a();
                                }
                                int i11 = i + 2;
                                byte b9 = bArr[i5];
                                i += 3;
                                byte b10 = bArr[i11];
                                int i12 = i4 + 1;
                                if (lp8.h(b9) || ((b3 == -32 && b9 < -96) || ((b3 == -19 && b9 >= -96) || lp8.h(b10)))) {
                                    throw cu3.a();
                                }
                                cArr[i4] = (char) (((b9 & 63) << 6) | ((b3 & 15) << 12) | (b10 & 63));
                                i4 = i12;
                            }
                        }
                        return new String(cArr, 0, i4);
                    }
                    i++;
                    cArr[i4] = (char) b2;
                    i4++;
                }
                while (i < i3) {
                }
                return new String(cArr, 0, i4);
            default:
                Charset charset = dt3.a;
                String str = new String(bArr, i, i2, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw cu3.a();
                }
                return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(String str, byte[] bArr, int i, int i2) {
        int i3;
        char cCharAt;
        int i4;
        char cCharAt2;
        char c = 2048;
        char c2 = 55296;
        switch (this.a) {
            case 0:
                int length = str.length();
                int i5 = i2 + i;
                int i6 = 0;
                while (i6 < length) {
                    int i7 = i6 + i;
                    if (i7 >= i5 || (cCharAt = str.charAt(i6)) >= 128) {
                        if (i6 != length) {
                            return i + length;
                        }
                        int i8 = i + i6;
                        while (i6 < length) {
                            char cCharAt3 = str.charAt(i6);
                            if (cCharAt3 < 128 && i8 < i5) {
                                bArr[i8] = (byte) cCharAt3;
                                i8++;
                            } else if (cCharAt3 < 2048 && i8 <= i5 - 2) {
                                int i9 = i8 + 1;
                                bArr[i8] = (byte) ((cCharAt3 >>> 6) | 960);
                                i8 += 2;
                                bArr[i9] = (byte) ((cCharAt3 & '?') | 128);
                            } else {
                                if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i8 > i5 - 3) {
                                    if (i8 > i5 - 4) {
                                        if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i3 = i6 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i3)))) {
                                            throw new vn9(i6, length);
                                        }
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i8);
                                    }
                                    int i10 = i6 + 1;
                                    if (i10 != str.length()) {
                                        char cCharAt4 = str.charAt(i10);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                            bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                                            bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                            int i11 = i8 + 3;
                                            bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                            i8 += 4;
                                            bArr[i11] = (byte) ((codePoint & 63) | 128);
                                            i6 = i10;
                                        } else {
                                            i6 = i10;
                                        }
                                    }
                                    throw new vn9(i6 - 1, length);
                                }
                                bArr[i8] = (byte) ((cCharAt3 >>> '\f') | 480);
                                int i12 = i8 + 2;
                                bArr[i8 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                                i8 += 3;
                                bArr[i12] = (byte) ((cCharAt3 & '?') | 128);
                            }
                            i6++;
                        }
                        return i8;
                    }
                    bArr[i7] = (byte) cCharAt;
                    i6++;
                }
                if (i6 != length) {
                }
                break;
            default:
                long j = i;
                long j2 = i2 + j;
                int length2 = str.length();
                if (length2 > i2 || bArr.length - i2 < i) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i + i2));
                }
                int i13 = 0;
                while (i13 < length2 && (cCharAt2 = str.charAt(i13)) < 128) {
                    sj9.j(bArr, j, (byte) cCharAt2);
                    i13++;
                    j++;
                }
                if (i13 != length2) {
                    while (i13 < length2) {
                        char cCharAt5 = str.charAt(i13);
                        if (cCharAt5 < 128 && j < j2) {
                            sj9.j(bArr, j, (byte) cCharAt5);
                            j++;
                        } else if (cCharAt5 >= c || j > j2 - 2) {
                            int i14 = i13;
                            if ((cCharAt5 >= c2 && 57343 >= cCharAt5) || j > j2 - 3) {
                                if (j > j2 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i4 = i14 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i4)))) {
                                        throw new vn9(i14, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j);
                                }
                                i13 = i14 + 1;
                                if (i13 != length2) {
                                    char cCharAt6 = str.charAt(i13);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        sj9.j(bArr, j, (byte) ((codePoint2 >>> 18) | 240));
                                        sj9.j(bArr, j + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j3 = j + 3;
                                        sj9.j(bArr, j + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j += 4;
                                        sj9.j(bArr, j3, (byte) ((codePoint2 & 63) | 128));
                                    }
                                } else {
                                    i13 = i14;
                                }
                                throw new vn9(i13 - 1, length2);
                            }
                            sj9.j(bArr, j, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j4 = j + 2;
                            sj9.j(bArr, j + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j += 3;
                            sj9.j(bArr, j4, (byte) ((cCharAt5 & '?') | 128));
                            i13 = i14;
                        } else {
                            long j5 = j + 1;
                            sj9.j(bArr, j, (byte) ((cCharAt5 >>> 6) | 960));
                            j += 2;
                            sj9.j(bArr, j5, (byte) ((cCharAt5 & '?') | 128));
                            i13 = i13;
                        }
                        i13++;
                        c = 2048;
                        c2 = 55296;
                    }
                }
                return (int) j;
        }
    }
}
