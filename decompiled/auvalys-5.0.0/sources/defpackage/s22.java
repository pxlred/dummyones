package defpackage;

import ai.onnxruntime.R;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class s22 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;

    public static final int A(int i, List list) {
        int i2;
        int i3 = ((o76) i81.R0(list)).c;
        if (i > ((o76) i81.R0(list)).c) {
            hq3.a("Index " + i + " should be less or equal than last line's end " + i3);
        }
        int size = list.size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 > size) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + size) >>> 1;
            o76 o76Var = (o76) list.get(i2);
            char c2 = o76Var.b > i ? (char) 1 : o76Var.c <= i ? (char) 65535 : (char) 0;
            if (c2 >= 0) {
                if (c2 <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        int size2 = list.size();
        String strA = sk4.a(list, null, new lj5((byte) 7), 31);
        StringBuilder sbU = u06.u("Found paragraph index ", i2, " should be in range [0, ", size2, ").\nDebug info: index=");
        sbU.append(i);
        sbU.append(", paragraphs=[");
        sbU.append(strA);
        sbU.append("]");
        hq3.a(sbU.toString());
        return i2;
    }

    public static final int B(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            o76 o76Var = (o76) list.get(i3);
            char c2 = o76Var.d > i ? (char) 1 : o76Var.e <= i ? (char) 65535 : (char) 0;
            if (c2 < 0) {
                i2 = i3 + 1;
            } else {
                if (c2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int C(ArrayList arrayList, float f) {
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((o76) i81.R0(arrayList)).g) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            o76 o76Var = (o76) arrayList.get(i2);
            char c2 = o76Var.f > f ? (char) 1 : o76Var.g <= f ? (char) 65535 : (char) 0;
            if (c2 < 0) {
                i = i2 + 1;
            } else {
                if (c2 <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void D(ArrayList arrayList, long j, h13 h13Var) {
        int size = arrayList.size();
        for (int iA = A(q79.f(j), arrayList); iA < size; iA++) {
            o76 o76Var = (o76) arrayList.get(iA);
            if (o76Var.b >= q79.e(j)) {
                return;
            }
            if (o76Var.b != o76Var.c) {
                h13Var.b(o76Var);
            }
        }
    }

    public static void E(int[] iArr, int[] iArr2, int i, int i2, int[] iArr3, int i3, int i4) {
        int iC = sd0.C(i4) - 14;
        iArr3[0] = 0;
        iArr3[1] = 1;
        int i5 = 1;
        for (int i6 = 0; i6 < i; i6++) {
            int i7 = iArr2[i6];
            i5 += (i7 * i7) >> i3;
        }
        int i8 = -1;
        int i9 = 0;
        int i10 = 0;
        int i11 = i5;
        int i12 = -1;
        for (int i13 = 0; i13 < i2; i13++) {
            int i14 = iArr[i13];
            if (i14 > 0) {
                short sW = (short) sd0.w(i14, iC);
                int iN = sd0.n(sW, sW);
                if (sd0.o(iN, i9) > sd0.o(i8, i11)) {
                    if (sd0.o(iN, i10) > sd0.o(i12, i11)) {
                        iArr3[1] = iArr3[0];
                        iArr3[0] = i13;
                        i8 = i12;
                        i9 = i10;
                        i12 = iN;
                        i10 = i11;
                    } else {
                        iArr3[1] = i13;
                        i9 = i11;
                        i8 = iN;
                    }
                }
            }
            int i15 = iArr2[i13 + i];
            int i16 = iArr2[i13];
            int i17 = (((i15 * i15) >> i3) - ((i16 * i16) >> i3)) + i11;
            i11 = 1 > i17 ? 1 : i17;
        }
    }

    public static t88 F(v66 v66Var, p66 p66Var, lf1 lf1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            p66Var = new p66();
        }
        jt1 jt1VarA = vf8.a(lf1Var);
        Map map = vv9.a;
        boolean z = true;
        li8 li8VarF0 = rw.f0(0.0f, 400.0f, Float.valueOf(1.0f), 1);
        b33 b33Var = (b33) lf1Var;
        r02 r02Var = (r02) b33Var.k(jg1.i);
        y64 y64Var = (y64) b33Var.k(jg1.o);
        boolean zG = ((((i & 14) ^ 6) > 4 && b33Var.g(v66Var)) || (i & 6) == 4) | b33Var.g(jt1VarA) | b33Var.g(li8VarF0);
        if ((((i & 112) ^ 48) <= 32 || !b33Var.g(p66Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean zG2 = zG | z | b33Var.g(r02Var) | b33Var.e(y64Var.ordinal());
        Object objP = b33Var.P();
        if (zG2 || objP == kf1.a) {
            t88 t88Var = new t88(new q66(v66Var, new w(v66Var, y64Var, (byte) 22), p66Var), jt1VarA, li8VarF0);
            b33Var.k0(t88Var);
            objP = t88Var;
        }
        return (t88) objP;
    }

    public static du6 G(String str, float f) {
        return n0(new gu6(str), Float.valueOf(f));
    }

    public static int H(int i, int i2) {
        return i2 == 0 ? i : H(i2, i % i2);
    }

    public static final hl3 I() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.FastForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(5.58f, 16.89f, 5.77f, -4.07f);
        w86VarE.e(0.56f, -0.4f, 0.56f, -1.24f, 0.0f, -1.63f);
        w86VarE.h(5.58f, 7.11f);
        w86VarE.d(4.91f, 6.65f, 4.0f, 7.12f, 4.0f, 7.93f);
        w86VarE.n(8.14f);
        w86VarE.e(0.0f, 0.81f, 0.91f, 1.28f, 1.58f, 0.82f);
        w86VarE.c();
        w86VarE.j(13.0f, 7.93f);
        w86VarE.n(8.14f);
        w86VarE.e(0.0f, 0.81f, 0.91f, 1.28f, 1.58f, 0.82f);
        w86VarE.i(5.77f, -4.07f);
        w86VarE.e(0.56f, -0.4f, 0.56f, -1.24f, 0.0f, -1.63f);
        w86VarE.i(-5.77f, -4.07f);
        w86VarE.e(-0.67f, -0.47f, -1.58f, 0.0f, -1.58f, 0.81f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 J() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Fullscreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(6.0f, 14.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(3.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(3.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.h(7.0f, 17.0f);
        w86VarD.n(-2.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.c();
        w86VarD.j(6.0f, 10.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.h(7.0f, 7.0f);
        w86VarD.g(2.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.h(6.0f, 5.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(3.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        um2.x(w86VarD, 17.0f, 17.0f, -2.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(3.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-3.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(2.0f);
        w86VarD.c();
        w86VarD.j(14.0f, 6.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(2.0f);
        w86VarD.n(2.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.h(19.0f, 6.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.g(-3.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final Object K(x75 x75Var) {
        Object objZ = x75Var.Z();
        d74 d74Var = objZ instanceof d74 ? (d74) objZ : null;
        if (d74Var != null) {
            return d74Var.s0;
        }
        return null;
    }

    public static final hl3 L() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(18.0f, 8.0f);
        w86Var.g(-1.0f);
        w86Var.h(17.0f, 6.0f);
        w86Var.e(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        w86Var.k(7.0f, 3.24f, 7.0f, 6.0f);
        w86Var.n(2.0f);
        w86Var.h(6.0f, 8.0f);
        w86Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86Var.n(10.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(12.0f);
        w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var.h(20.0f, 10.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var.c();
        w86Var.j(12.0f, 17.0f);
        w86Var.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        w86Var.l(0.9f, -2.0f, 2.0f, -2.0f);
        w86Var.l(2.0f, 0.9f, 2.0f, 2.0f);
        w86Var.l(-0.9f, 2.0f, -2.0f, 2.0f);
        u06.y(w86Var, 9.0f, 8.0f, 9.0f, 6.0f);
        w86Var.e(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        w86Var.l(3.0f, 1.34f, 3.0f, 3.0f);
        w86Var.n(2.0f);
        w86Var.h(9.0f, 8.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static du6 M(int i, String str) {
        return n0(new gu6(str), Integer.valueOf(i));
    }

    public static boolean N() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Blu")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Blu")) {
                return false;
            }
        }
        return "studio x10".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean O() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Itel")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Itel")) {
                return false;
            }
        }
        return "itel w6004".equalsIgnoreCase(Build.MODEL);
    }

    public static final boolean P(rn6 rn6Var, long j, long j2) {
        int i = rn6Var.i == 1 ? 1 : 0;
        long j3 = rn6Var.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (fIntBitsToFloat > f2) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j & 4294967295L)) + fIntBitsToFloat4);
    }

    public static boolean Q() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Positivo")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Positivo")) {
                return false;
            }
        }
        return "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean R() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Vivo")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Vivo")) {
                return false;
            }
        }
        return "vivo 1805".equalsIgnoreCase(Build.MODEL);
    }

    public static du6 S(String str, long j) {
        return n0(new gu6(str), Long.valueOf(j));
    }

    public static xp T(i86 i86Var) {
        int iM = i86Var.m();
        if (i86Var.m() != 1684108385) {
            r55.p0("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM2 = i86Var.m();
        byte[] bArr = ne0.a;
        int i = iM2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            wl1.z("Unrecognized cover art flags: ", i, "MetadataUtil");
            return null;
        }
        i86Var.O(4);
        int i2 = iM - 16;
        byte[] bArr2 = new byte[i2];
        i86Var.k(bArr2, 0, i2);
        return new xp(str, null, 3, bArr2);
    }

    public static p69 U(int i, i86 i86Var, String str) {
        int iM = i86Var.m();
        if (i86Var.m() == 1684108385 && iM >= 22) {
            i86Var.O(10);
            int iH = i86Var.H();
            if (iH > 0) {
                String strK = u06.k(iH, "");
                int iH2 = i86Var.H();
                if (iH2 > 0) {
                    strK = strK + "/" + iH2;
                }
                return new p69(str, null, fm3.n(strK));
            }
        }
        r55.p0("MetadataUtil", "Failed to parse index/count attribute: ".concat(uf0.b(i)));
        return null;
    }

    public static int V(i86 i86Var) {
        int iM = i86Var.m();
        if (i86Var.m() == 1684108385) {
            i86Var.O(8);
            int i = iM - 16;
            if (i == 1) {
                return i86Var.A();
            }
            if (i == 2) {
                return i86Var.H();
            }
            if (i == 3) {
                return i86Var.D();
            }
            if (i == 4 && (i86Var.j() & 128) == 0) {
                return i86Var.E();
            }
        }
        r55.p0("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static oi3 W(int i, String str, i86 i86Var, boolean z, boolean z2) {
        int iV = V(i86Var);
        if (z2) {
            iV = Math.min(1, iV);
        }
        if (iV >= 0) {
            return z ? new p69(str, null, fm3.n(Integer.toString(iV))) : new jb1("und", str, Integer.toString(iV));
        }
        r55.p0("MetadataUtil", "Failed to parse uint8 attribute: ".concat(uf0.b(i)));
        return null;
    }

    public static p69 X(int i, i86 i86Var, String str) {
        int iM = i86Var.m();
        if (i86Var.m() == 1684108385) {
            i86Var.O(8);
            return new p69(str, null, fm3.n(i86Var.w(iM - 16)));
        }
        r55.p0("MetadataUtil", "Failed to parse text attribute: ".concat(uf0.b(i)));
        return null;
    }

    public static final long Y(rn6 rn6Var, boolean z) {
        long jE = dy5.e(rn6Var.c, rn6Var.g);
        if (z || !rn6Var.c()) {
            return jE;
        }
        return 0L;
    }

    public static final void Z(y34 y34Var, String str, Boolean bool) {
        y34Var.getClass();
        str.getClass();
        cq3 cq3Var = i34.a;
        y34Var.b(bool == null ? u34.INSTANCE : new r34(bool, false), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, String str2, List list, f13 f13Var, hl3 hl3Var, boolean z, x13 x13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        hl3 hl3Var2;
        int i4;
        boolean z2;
        int i5;
        x13 x13Var2;
        b33 b33Var;
        hl3 hl3Var3;
        x13 x13Var3;
        zb7 zb7VarU;
        x13 x13Var4;
        list.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-192002075);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? b33Var2.g(list) : b33Var2.i(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var2.i(f13Var) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
        } else {
            if ((i & 24576) == 0) {
                hl3Var2 = hl3Var;
                i3 |= b33Var2.g(hl3Var2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else {
                if ((196608 & i) == 0) {
                    z2 = z;
                    i3 |= b33Var2.h(z2) ? 131072 : 65536;
                }
                i5 = i2 & 64;
                if (i5 == 0) {
                    if ((1572864 & i) == 0) {
                        x13Var2 = x13Var;
                        i3 |= b33Var2.i(x13Var2) ? 1048576 : 524288;
                    }
                    if (b33Var2.S(i3 & 1, (599187 & i3) == 599186)) {
                        b33Var = b33Var2;
                        b33Var.V();
                        hl3Var3 = hl3Var2;
                        x13Var3 = x13Var2;
                    } else {
                        hl3 hl3Var4 = null;
                        if (i6 != 0) {
                            x13Var4 = null;
                        } else {
                            x13Var4 = null;
                            hl3Var4 = hl3Var2;
                        }
                        boolean z3 = i4 != 0 ? true : z2;
                        x13 x13Var5 = i5 != 0 ? x13Var4 : x13Var2;
                        String strI = un9.i(R.string.look_cancel, b33Var2);
                        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            d22 d22Var = (d22) it.next();
                            String str3 = d22Var.a;
                            boolean z4 = d22Var.b;
                            b33 b33Var3 = b33Var2;
                            arrayList.add(new oo6(str3, z4, d22Var.c, d22Var.f || (!z4 && tt3.o0(str3, strI)), d22Var.d, d22Var.e, d22Var.g));
                            b33Var2 = b33Var3;
                        }
                        b33Var = b33Var2;
                        n62.j(str, str2, arrayList, f13Var, hl3Var4, z3, false, x13Var5, b33Var, (523390 & i3) | ((i3 << 3) & 29360128), 64);
                        hl3Var3 = hl3Var4;
                        z2 = z3;
                        x13Var3 = x13Var5;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new t71(str, str2, list, f13Var, hl3Var3, z2, x13Var3, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 1572864;
                x13Var2 = x13Var;
                if (b33Var2.S(i3 & 1, (599187 & i3) == 599186)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            z2 = z;
            i5 = i2 & 64;
            if (i5 == 0) {
            }
            x13Var2 = x13Var;
            if (b33Var2.S(i3 & 1, (599187 & i3) == 599186)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        hl3Var2 = hl3Var;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        x13Var2 = x13Var;
        if (b33Var2.S(i3 & 1, (599187 & i3) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void a0(y34 y34Var, String str, Number number) {
        y34Var.getClass();
        str.getClass();
        y34Var.b(i34.a(number), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final String str, final h13 h13Var, ll5 ll5Var, String str2, String str3, boolean z, int i, k54 k54Var, boolean z2, w57 w57Var, lf1 lf1Var, final int i2, final int i3) {
        ll5 ll5Var2;
        int i4;
        String str4;
        int i5;
        String str5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        b33 b33Var;
        final int i16;
        final boolean z4;
        final ll5 ll5Var3;
        final String str6;
        final String str7;
        final boolean z5;
        final k54 k54Var2;
        final w57 w57Var2;
        zb7 zb7VarU;
        boolean z6;
        String str8;
        ce1 ce1Var;
        ce1 ce1Var2;
        str.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2056145911);
        int i17 = (b33Var2.g(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i17 |= b33Var2.i(h13Var) ? 32 : 16;
        }
        int i18 = i3 & 4;
        if (i18 != 0) {
            i4 = i17 | 384;
            ll5Var2 = ll5Var;
        } else {
            ll5Var2 = ll5Var;
            i4 = i17 | (b33Var2.g(ll5Var2) ? 256 : 128);
        }
        int i19 = i3 & 8;
        if (i19 != 0) {
            i4 |= 3072;
        } else {
            if ((i2 & 3072) == 0) {
                str4 = str2;
                i4 |= b33Var2.g(str4) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else {
                if ((i2 & 24576) == 0) {
                    str5 = str3;
                    i4 |= b33Var2.g(str5) ? 16384 : 8192;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    i7 = i4 | 196608;
                    z3 = z;
                } else {
                    z3 = z;
                    i7 = i4 | (b33Var2.h(z3) ? 131072 : 65536);
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    i9 = i7 | 1572864;
                } else {
                    i9 = i7 | (b33Var2.e(i) ? 1048576 : 524288);
                }
                int i20 = i9;
                i10 = i3 & 128;
                if (i10 == 0) {
                    if ((i2 & 12582912) == 0) {
                        i11 = i10;
                        i20 |= b33Var2.g(k54Var) ? 8388608 : 4194304;
                    }
                    i12 = i3 & 256;
                    if (i12 == 0) {
                        i14 = i20 | 100663296;
                        i13 = i12;
                    } else {
                        i13 = i12;
                        i14 = i20 | (b33Var2.h(z2) ? 67108864 : 33554432);
                    }
                    i15 = i14 | 805306368;
                    if (b33Var2.S(i15 & 1, (i15 & 306783379) == 306783378)) {
                        b33Var = b33Var2;
                        b33Var.V();
                        i16 = i;
                        z4 = z2;
                        ll5Var3 = ll5Var2;
                        str6 = str4;
                        str7 = str5;
                        z5 = z3;
                        k54Var2 = k54Var;
                        w57Var2 = w57Var;
                    } else {
                        if (i18 != 0) {
                            ll5Var2 = il5.b;
                        }
                        if (i19 != 0) {
                            str4 = null;
                        }
                        if (i5 != 0) {
                            str5 = null;
                        }
                        boolean z7 = i6 != 0 ? true : z3;
                        int i21 = i8 != 0 ? 1 : i;
                        k54 k54Var3 = i11 != 0 ? k54.e : k54Var;
                        boolean z8 = i13 != 0 ? false : z2;
                        w57 w57Var3 = n69.q0;
                        k76 k76Var = (k76) b33Var2.k(i89.a);
                        fk7 fk7VarB = hk7.b(((ez4) b33Var2.k(i89.c)).a ? 10.0f : 12.0f);
                        int i22 = i21;
                        long j = k76Var.c;
                        String str9 = str4;
                        long j2 = k76Var.h;
                        ll5 ll5Var4 = ll5Var2;
                        long j3 = k76Var.e;
                        long j4 = k76Var.f;
                        long j5 = k76Var.g;
                        di7 di7Var = l91.u;
                        r49 r49VarB = s57.v(((h75) b33Var2.k(j75.b)).a, (t79) b33Var2.k(u79.a)).b(j3, j3, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), j, j, j, j, j2, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), null, 0L, 0L, 0L, 0L, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), j4, j4, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), j5, j5, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var));
                        ll5 ll5VarF = l68.f(ll5Var4, 1.0f);
                        if (str9 == null) {
                            b33Var2.b0(182300004);
                            z6 = false;
                            b33Var2.q(false);
                            str8 = str9;
                            ce1Var = null;
                        } else {
                            z6 = false;
                            b33Var2.b0(182300005);
                            str8 = str9;
                            ce1 ce1VarY = rw.Y(1413636346, new s01(str8, (byte) 2), b33Var2);
                            b33Var2.q(false);
                            ce1Var = ce1VarY;
                        }
                        if (str5 == null) {
                            b33Var2.b0(182349604);
                            b33Var2.q(z6);
                            ce1Var2 = null;
                        } else {
                            b33Var2.b0(182349605);
                            ce1 ce1VarY2 = rw.Y(-849571057, new s01(str5, (byte) 3), b33Var2);
                            b33Var2.q(z6);
                            ce1Var2 = ce1VarY2;
                        }
                        b33Var = b33Var2;
                        zl8.a(str, h13Var, ll5VarF, false, ((dh9) b33Var2.k(i89.b)).d, ce1Var, ce1Var2, z8, k54Var3, null, z7, z7 ? 1 : i22, 0, fk7VarB, r49VarB, b33Var, (i15 & 126) | 805330944, ((i15 >> 15) & 64512) | ((i15 >> 6) & 458752) | (29360128 & (i15 << 6)));
                        ll5Var3 = ll5Var4;
                        str6 = str8;
                        w57Var2 = w57Var3;
                        str7 = str5;
                        z4 = z8;
                        k54Var2 = k54Var3;
                        z5 = z7;
                        i16 = i22;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: n22
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                s22.b(str, h13Var, ll5Var3, str6, str7, z5, i16, k54Var2, z4, w57Var2, (lf1) obj, o42.t0(i2 | 1), i3);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i20 |= 12582912;
                i11 = i10;
                i12 = i3 & 256;
                if (i12 == 0) {
                }
                i15 = i14 | 805306368;
                if (b33Var2.S(i15 & 1, (i15 & 306783379) == 306783378)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            str5 = str3;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            i8 = i3 & 64;
            if (i8 != 0) {
            }
            int i202 = i9;
            i10 = i3 & 128;
            if (i10 == 0) {
            }
            i11 = i10;
            i12 = i3 & 256;
            if (i12 == 0) {
            }
            i15 = i14 | 805306368;
            if (b33Var2.S(i15 & 1, (i15 & 306783379) == 306783378)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        str4 = str2;
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        str5 = str3;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        i8 = i3 & 64;
        if (i8 != 0) {
        }
        int i2022 = i9;
        i10 = i3 & 128;
        if (i10 == 0) {
        }
        i11 = i10;
        i12 = i3 & 256;
        if (i12 == 0) {
        }
        i15 = i14 | 805306368;
        if (b33Var2.S(i15 & 1, (i15 & 306783379) == 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void b0(y34 y34Var, String str, String str2) {
        y34Var.getClass();
        str.getClass();
        y34Var.b(i34.b(str2), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(String str, List list, Object obj, x13 x13Var, h13 h13Var, f13 f13Var, x13 x13Var2, lf1 lf1Var, int i, int i2) {
        x13 x13Var3;
        x13 x13Var4;
        zb7 zb7VarU;
        String str2;
        list.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-520158558);
        int i3 = (i & 6) == 0 ? (b33Var.g(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? b33Var.g(list) : b33Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? b33Var.g(obj) : b33Var.i(obj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var.i(x13Var) ? 2048 : 1024;
        }
        int i4 = 16384;
        if ((i & 24576) == 0) {
            i3 |= b33Var.i(h13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= b33Var.i(f13Var) ? 131072 : 65536;
        }
        int i5 = i2 & 64;
        if (i5 == 0) {
            if ((1572864 & i) == 0) {
                x13 x13Var5 = x13Var2;
                i3 |= b33Var.i(x13Var5) ? 1048576 : 524288;
                x13Var3 = x13Var5;
            }
            if (b33Var.S(i3 & 1, (599187 & i3) == 599186)) {
                b33Var.V();
                x13Var4 = x13Var3;
            } else {
                x13 x13Var6 = x13Var3;
                if (i5 != 0) {
                    x13Var6 = null;
                }
                b33Var.b0(-1656159566);
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                for (Object obj2 : list) {
                    int i6 = i3 >> 6;
                    int i7 = i6 & 8;
                    String str3 = (String) x13Var.d(obj2, b33Var, Integer.valueOf(i6 & 120));
                    Boolean boolValueOf = Boolean.valueOf(tt3.o0(obj2, obj));
                    if (x13Var6 == null) {
                        b33Var.b0(1574261334);
                        b33Var.q(false);
                        str2 = null;
                    } else {
                        b33Var.b0(-641954037);
                        String str4 = (String) x13Var6.d(obj2, b33Var, Integer.valueOf(i7 | ((i3 >> 15) & 112)));
                        b33Var.q(false);
                        str2 = str4;
                    }
                    boolean zI = ((57344 & i3) == i4) | b33Var.i(obj2);
                    Object objP = b33Var.P();
                    if (zI || objP == kf1.a) {
                        objP = new p22((byte) 0, h13Var, obj2);
                        b33Var.k0(objP);
                    }
                    arrayList.add(new h38(str3, boolValueOf, false, str2, (f13) objP, 28));
                    i4 = 16384;
                }
                b33Var.q(false);
                n62.c(str, arrayList, f13Var, null, b33Var, (i3 & 14) | 48 | ((i3 >> 6) & 7168), 16);
                x13Var4 = x13Var6;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new cn(str, list, obj, x13Var, h13Var, f13Var, x13Var4, i, i2);
                return;
            }
            return;
        }
        i3 |= 1572864;
        x13Var3 = x13Var2;
        if (b33Var.S(i3 & 1, (599187 & i3) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void c0(y34 y34Var, String str, h13 h13Var) {
        x24 x24Var = new x24();
        h13Var.b(x24Var);
        y34Var.b(x24Var.a(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, String str2, f13 f13Var, f13 f13Var2, String str3, String str4, boolean z, lf1 lf1Var, int i, int i2) {
        int i3;
        String strI;
        boolean z2;
        int i4;
        b33 b33Var;
        String str5;
        boolean z3;
        String str6;
        zb7 zb7VarU;
        int i5;
        String strI2;
        boolean z4;
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-857341369);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.i(f13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var2.i(f13Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                strI = str3;
                int i6 = b33Var2.g(strI) ? 16384 : 8192;
                i3 |= i6;
            } else {
                strI = str3;
            }
            i3 |= i6;
        } else {
            strI = str3;
        }
        if ((196608 & i) == 0) {
            i3 |= 65536;
        }
        int i7 = i2 & 64;
        if (i7 == 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                i3 |= b33Var2.h(z2) ? 1048576 : 524288;
            }
            i4 = i3 | 12582912;
            if (b33Var2.S(i4 & 1, (4793491 & i4) == 4793490)) {
                b33Var = b33Var2;
                b33Var.V();
                str5 = str4;
                z3 = z2;
                str6 = strI;
            } else {
                b33Var2.X();
                if ((i & 1) == 0 || b33Var2.B()) {
                    if ((i2 & 16) != 0) {
                        strI = un9.i(R.string.look_ok, b33Var2);
                        i4 &= -57345;
                    }
                    i5 = i4 & (-458753);
                    strI2 = un9.i(R.string.look_cancel, b33Var2);
                    z4 = i7 == 0 ? z2 : false;
                } else {
                    b33Var2.V();
                    if ((i2 & 16) != 0) {
                        i4 &= -57345;
                    }
                    i5 = i4 & (-458753);
                    strI2 = str4;
                    z4 = z2;
                }
                String str7 = strI;
                b33Var2.r();
                Object objP = b33Var2.P();
                if (objP == kf1.a) {
                    objP = new un1((byte) 7);
                    b33Var2.k0(objP);
                }
                str5 = strI2;
                b33Var = b33Var2;
                a(str, str2, r55.Z(new d22(strI2, false, false, (f13) objP, 62), new d22(str7, z4, false, f13Var, 120)), f13Var2, null, false, null, b33Var, (i5 & 7294) | ((i5 >> 9) & 57344), 96);
                z3 = z4;
                str6 = str7;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new eh0(str, str2, f13Var, f13Var2, str6, str5, z3, i, i2);
                return;
            }
            return;
        }
        i3 |= 1572864;
        z2 = z;
        i4 = i3 | 12582912;
        if (b33Var2.S(i4 & 1, (4793491 & i4) == 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void d0(y34 y34Var, String str, h13 h13Var) {
        y34Var.getClass();
        y34 y34Var2 = new y34();
        h13Var.b(y34Var2);
        y34Var.b(y34Var2.a(), str);
    }

    public static final void e(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1949207773);
        int i2 = i | 6;
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Object[] objArr = new Object[0];
            ya4 ya4Var = jw7.d;
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new su7((byte) 2);
                b33Var.k0(objP);
            }
            jw7 jw7Var = (jw7) f72.V(objArr, ya4Var, (f13) objP, b33Var, 384);
            il5 il5Var = il5.b;
            f(il5Var, jw7Var, ce1Var, b33Var, 3078);
            ll5Var = il5Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rx3(ll5Var, ce1Var, i, b2);
        }
    }

    public static final t88 e0(wb4 wb4Var, lf1 lf1Var) {
        boolean zG = ((b33) lf1Var).g(wb4Var);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = new sb4(wb4Var);
            b33Var.k0(objP);
        }
        x88 x88Var = (x88) objP;
        r02 r02Var = (r02) b33Var.k(jg1.i);
        jt1 jt1VarA = vf8.a(b33Var);
        boolean zG2 = b33Var.g(r02Var) | b33Var.g(x88Var) | b33Var.g(jt1VarA);
        Object objP2 = b33Var.P();
        if (zG2 || objP2 == zh0Var) {
            objP2 = new t88(x88Var, jt1VarA, rw.f0(0.0f, 400.0f, null, 5));
            b33Var.k0(objP2);
        }
        return (t88) objP2;
    }

    public static final void f(ll5 ll5Var, final jw7 jw7Var, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1922770793);
        byte b2 = 2;
        byte b3 = 4;
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b4 = 16;
        if ((i & 48) == 0) {
            i2 |= b33Var.i(jw7Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= b33Var.i(ce1Var) ? 2048 : 1024;
        }
        final byte b5 = 0;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object[] objArr = new Object[0];
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new su7(b5);
                b33Var.k0(objP);
            }
            hw7 hw7Var = (hw7) f72.V(objArr, hw7.l, (f13) objP, b33Var, 384);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new pv7(hw7Var);
                b33Var.k0(objP2);
            }
            final pv7 pv7Var = (pv7) objP2;
            b33Var.b0(714821931);
            b33Var.q(false);
            e31 e31Var = (e31) b33Var.k(jg1.g);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = mj7.s0(b33Var);
                b33Var.k0(objP3);
            }
            im1 im1Var = (im1) objP3;
            pv7Var.i0 = (z83) b33Var.k(jg1.m);
            boolean zG = b33Var.g(im1Var) | b33Var.g(e31Var);
            Object objP4 = b33Var.P();
            if (zG || objP4 == zh0Var) {
                objP4 = new y97(im1Var, e31Var, (byte) 15);
                b33Var.k0(objP4);
            }
            pv7Var.j0 = (h13) objP4;
            pv7Var.o(jw7Var.a());
            boolean zI = b33Var.i(jw7Var) | b33Var.i(pv7Var);
            Object objP5 = b33Var.P();
            if (zI || objP5 == zh0Var) {
                objP5 = new h13() { // from class: tu7
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v3, types: [ge2] */
                    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        Object arrayList;
                        int iNextIndex;
                        byte b6 = b5;
                        pv7 pv7Var2 = pv7Var;
                        jw7 jw7Var2 = jw7Var;
                        switch (b6) {
                            case 0:
                                jw7Var2.a.setValue((nu7) obj);
                                hw7 hw7Var2 = pv7Var2.X;
                                if (pv7Var2.h() == null || hw7Var2.a().e == 0) {
                                    arrayList = ge2.X;
                                } else {
                                    arrayList = new ArrayList();
                                    ArrayList arrayListE = hw7Var2.e(pv7Var2.m());
                                    ListIterator listIterator = arrayListE.listIterator(arrayListE.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            nu7 nu7Var = (nu7) hw7Var2.a().e(((zo5) listIterator.previous()).a);
                                            if (nu7Var != null && nu7Var.a.b != nu7Var.b.b) {
                                                iNextIndex = listIterator.nextIndex();
                                            }
                                        } else {
                                            iNextIndex = -1;
                                        }
                                    }
                                    if (iNextIndex != -1) {
                                        int size = arrayListE.size();
                                        for (int i4 = 0; i4 < size; i4++) {
                                            zo5 zo5Var = (zo5) arrayListE.get(i4);
                                            nu7 nu7Var2 = (nu7) hw7Var2.a().e(zo5Var.a);
                                            if (nu7Var2 != null) {
                                                cp cpVarE = zo5Var.e();
                                                long jA = or8.a(nu7Var2.a.b, nu7Var2.b.b);
                                                arrayList.add(cpVarE.subSequence(q79.f(jA), q79.e(jA)));
                                            }
                                        }
                                    }
                                }
                                jw7Var2.c.setValue(arrayList);
                                return dj9.a;
                            default:
                                pv7 pv7Var3 = jw7Var2.b;
                                if (pv7Var3 != null && pv7Var3 != pv7Var2) {
                                    qi0.p("A SelectionState can only be bound to one SelectionContainer. Please use rememberSelectionState() to create a unique state for each container.");
                                    return null;
                                }
                                if (pv7Var3 == null || pv7Var3 == pv7Var2) {
                                    jw7Var2.b = pv7Var2;
                                    return new e0(jw7Var2, pv7Var2, (byte) 17);
                                }
                                qi0.p("A SelectionState can only be bound to one SelectionContainer. Please use rememberSelectionState() to create a unique state for each container.");
                                return null;
                        }
                    }
                };
                b33Var.k0(objP5);
            }
            pv7Var.h0 = new y97(pv7Var, (h13) objP5, b4);
            b33Var.b0(715702021);
            pv7Var.y0 = ve6.b(eu7.Y, null, b33Var, 54);
            b33Var.q(false);
            pv7Var.x0 = im1Var;
            pv7Var.k();
            byte b6 = 6;
            pl1 pl1Var = new pl1(pv7Var, new ru7(pv7Var, b6), b2);
            ll5 ll5VarN = il5.b;
            dj9 dj9Var = dj9.a;
            byte b7 = 5;
            ll5 ll5VarC = tt3.D0(xt8.b(sd0.U(bi1.o(dt1.f0(xt8.b(ll5VarN, dj9Var, pl1Var), new uu7(pv7Var, b7)), pv7Var.l0), new uu7(pv7Var, b6)).c(rv2.b), 8675309, new zh(new uu7(pv7Var, (byte) 7), b3)), new kk(pv7Var, (byte) 8)).c(xt8.b(ll5VarN, dj9Var, new zh(pv7Var, b7)));
            if (pv7Var.g() != null && pv7Var.j()) {
                nu7 nu7VarH = pv7Var.h();
                if (!(nu7VarH == null ? true : tt3.o0(nu7VarH.a, nu7VarH.b)) && n55.a()) {
                    ll5VarN = bi1.n(ll5VarN, new yf0((Object) pv7Var, (byte) 20));
                }
            }
            f72.u(ll5Var.c(bi1.e(ll5VarC.c(ll5VarN), new gk5(pv7Var, (byte) 14))), rw.Y(464404577, new qu7(pv7Var, hw7Var, ce1Var), b33Var), b33Var, 48);
            boolean zI2 = b33Var.i(jw7Var) | b33Var.i(pv7Var);
            Object objP6 = b33Var.P();
            if (zI2 || objP6 == zh0Var) {
                final byte b8 = 1;
                objP6 = new h13() { // from class: tu7
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v3, types: [ge2] */
                    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        Object arrayList;
                        int iNextIndex;
                        byte b62 = b8;
                        pv7 pv7Var2 = pv7Var;
                        jw7 jw7Var2 = jw7Var;
                        switch (b62) {
                            case 0:
                                jw7Var2.a.setValue((nu7) obj);
                                hw7 hw7Var2 = pv7Var2.X;
                                if (pv7Var2.h() == null || hw7Var2.a().e == 0) {
                                    arrayList = ge2.X;
                                } else {
                                    arrayList = new ArrayList();
                                    ArrayList arrayListE = hw7Var2.e(pv7Var2.m());
                                    ListIterator listIterator = arrayListE.listIterator(arrayListE.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            nu7 nu7Var = (nu7) hw7Var2.a().e(((zo5) listIterator.previous()).a);
                                            if (nu7Var != null && nu7Var.a.b != nu7Var.b.b) {
                                                iNextIndex = listIterator.nextIndex();
                                            }
                                        } else {
                                            iNextIndex = -1;
                                        }
                                    }
                                    if (iNextIndex != -1) {
                                        int size = arrayListE.size();
                                        for (int i4 = 0; i4 < size; i4++) {
                                            zo5 zo5Var = (zo5) arrayListE.get(i4);
                                            nu7 nu7Var2 = (nu7) hw7Var2.a().e(zo5Var.a);
                                            if (nu7Var2 != null) {
                                                cp cpVarE = zo5Var.e();
                                                long jA = or8.a(nu7Var2.a.b, nu7Var2.b.b);
                                                arrayList.add(cpVarE.subSequence(q79.f(jA), q79.e(jA)));
                                            }
                                        }
                                    }
                                }
                                jw7Var2.c.setValue(arrayList);
                                return dj9.a;
                            default:
                                pv7 pv7Var3 = jw7Var2.b;
                                if (pv7Var3 != null && pv7Var3 != pv7Var2) {
                                    qi0.p("A SelectionState can only be bound to one SelectionContainer. Please use rememberSelectionState() to create a unique state for each container.");
                                    return null;
                                }
                                if (pv7Var3 == null || pv7Var3 == pv7Var2) {
                                    jw7Var2.b = pv7Var2;
                                    return new e0(jw7Var2, pv7Var2, (byte) 17);
                                }
                                qi0.p("A SelectionState can only be bound to one SelectionContainer. Please use rememberSelectionState() to create a unique state for each container.");
                                return null;
                        }
                    }
                };
                b33Var.k0(objP6);
            }
            mj7.S(jw7Var, pv7Var, (h13) objP6, b33Var);
            boolean zI3 = b33Var.i(pv7Var);
            Object objP7 = b33Var.P();
            if (zI3 || objP7 == zh0Var) {
                objP7 = new uu7(pv7Var, (byte) 0);
                b33Var.k0(objP7);
            }
            mj7.R(pv7Var, (h13) objP7, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) ll5Var, (Object) jw7Var, (w13) ce1Var, i, (byte) 22);
        }
    }

    public static final void f0(Object[] objArr, int i, int i2) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final String str, final String str2, final h13 h13Var, final f13 f13Var, hl3 hl3Var, String str3, boolean z, int i, k54 k54Var, f13 f13Var2, String str4, h13 h13Var2, h13 h13Var3, lf1 lf1Var, final int i2, final int i3, final int i4) {
        hl3 hl3Var2;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        b33 b33Var;
        final k54 k54Var2;
        final String str5;
        final h13 h13Var4;
        final h13 h13Var5;
        final int i15;
        final hl3 hl3Var3;
        final String str6;
        final f13 f13Var3;
        zb7 zb7VarU;
        String str7;
        k54 k54Var3;
        f13 f13Var4;
        String strI;
        String str8;
        str.getClass();
        str2.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2126754795);
        int i16 = i2 | (b33Var2.g(str) ? 4 : 2) | (b33Var2.g(str2) ? 32 : 16) | (b33Var2.i(h13Var) ? 256 : 128);
        int i17 = i4 & 16;
        if (i17 != 0) {
            i5 = i16 | 24576;
            hl3Var2 = hl3Var;
        } else {
            hl3Var2 = hl3Var;
            i5 = i16 | (b33Var2.g(hl3Var2) ? 16384 : 8192);
        }
        int i18 = 196608 | i5;
        int i19 = i4 & 64;
        if (i19 != 0) {
            i6 = i5 | 1769472;
        } else {
            i6 = i18 | (b33Var2.g(str3) ? 1048576 : 524288);
        }
        int i20 = i4 & 128;
        if (i20 == 0) {
            if ((i2 & 12582912) == 0) {
                z2 = z;
                i6 |= b33Var2.h(z2) ? 8388608 : 4194304;
            }
            i7 = i4 & 256;
            if (i7 == 0) {
                i6 |= 100663296;
                i8 = i;
            } else {
                i8 = i;
                if ((i2 & 100663296) == 0) {
                    i6 |= b33Var2.e(i8) ? 67108864 : 33554432;
                }
            }
            i9 = i4 & 512;
            if (i9 == 0) {
                i6 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                i6 |= b33Var2.g(k54Var) ? 536870912 : 268435456;
            }
            i10 = i4 & 1024;
            if (i10 == 0) {
                i12 = i3 | 6;
                i11 = i10;
            } else {
                i11 = i10;
                i12 = i3 | (b33Var2.i(f13Var2) ? 4 : 2);
            }
            int i21 = i12;
            int i22 = i21 | 176;
            i13 = i4 & 8192;
            if (i13 == 0) {
                i14 = i21 | 3248;
            } else {
                if ((i3 & 3072) == 0) {
                    i22 |= b33Var2.i(h13Var2) ? 2048 : 1024;
                }
                i14 = i22;
            }
            byte b2 = 0;
            if (b33Var2.S(i6 & 1, (i6 & 306783379) == 306783378 || ((i14 | 24576) & 9363) != 9362)) {
                b33Var = b33Var2;
                b33Var.V();
                k54Var2 = k54Var;
                str5 = str4;
                h13Var4 = h13Var2;
                h13Var5 = h13Var3;
                i15 = i8;
                hl3Var3 = hl3Var2;
                str6 = str3;
                f13Var3 = f13Var2;
            } else {
                b33Var2.X();
                int i23 = i2 & 1;
                zh0 zh0Var = kf1.a;
                if (i23 == 0 || b33Var2.B()) {
                    if (i17 != 0) {
                        hl3Var2 = null;
                    }
                    str7 = i19 != 0 ? null : str3;
                    if (i20 != 0) {
                        z2 = true;
                    }
                    if (i7 != 0) {
                        i8 = 1;
                    }
                    k54Var3 = i9 != 0 ? k54.e : k54Var;
                    f13Var4 = i11 == 0 ? f13Var2 : null;
                    strI = un9.i(R.string.look_ok, b33Var2);
                    if (i13 != 0) {
                        Object objP = b33Var2.P();
                        if (objP == zh0Var) {
                            objP = new ip1((byte) 29);
                            b33Var2.k0(objP);
                        }
                        h13Var4 = (h13) objP;
                    } else {
                        h13Var4 = h13Var2;
                    }
                    Object objP2 = b33Var2.P();
                    if (objP2 == zh0Var) {
                        objP2 = new o22(b2);
                        b33Var2.k0(objP2);
                    }
                    h13Var5 = (h13) objP2;
                } else {
                    b33Var2.V();
                    str7 = str3;
                    k54Var3 = k54Var;
                    f13Var4 = f13Var2;
                    strI = str4;
                    h13Var4 = h13Var2;
                    h13Var5 = h13Var3;
                }
                b33Var2.r();
                Object objP3 = b33Var2.P();
                if (objP3 == zh0Var) {
                    objP3 = n62.N(str2);
                    b33Var2.k0(objP3);
                }
                final zq5 zq5Var = (zq5) objP3;
                final f13 f13Var5 = f13Var4;
                String strI2 = un9.i(R.string.look_cancel, b33Var2);
                Object objP4 = b33Var2.P();
                if (objP4 == zh0Var) {
                    str8 = str7;
                    objP4 = new un1((byte) 6);
                    b33Var2.k0(objP4);
                } else {
                    str8 = str7;
                }
                d22 d22Var = new d22(strI2, false, false, (f13) objP4, 62);
                boolean zBooleanValue = ((Boolean) h13Var4.b((String) zq5Var.getValue())).booleanValue();
                final int i24 = i8;
                boolean z3 = (i6 & 896) == 256;
                Object objP5 = b33Var2.P();
                if (z3 || objP5 == zh0Var) {
                    objP5 = new ub(h13Var, zq5Var, (byte) 2);
                    b33Var2.k0(objP5);
                }
                final String str9 = str8;
                final k54 k54Var4 = k54Var3;
                final h13 h13Var6 = h13Var5;
                final boolean z4 = z2;
                a(str, null, r55.Z(d22Var, new d22(strI, false, zBooleanValue, (f13) objP5, 108)), f13Var, hl3Var2, false, rw.Y(1795761838, new x13() { // from class: q22
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        lf1 lf1Var2 = (lf1) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((la1) obj).getClass();
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                            b33Var3.b0(-571702192);
                            b33Var3.q(false);
                            zq5 zq5Var2 = zq5Var;
                            String str10 = (String) zq5Var2.getValue();
                            Object objP6 = b33Var3.P();
                            Object obj4 = kf1.a;
                            if (objP6 == obj4) {
                                objP6 = new q8(zq5Var2, (byte) 15);
                                b33Var3.k0(objP6);
                            }
                            s22.b(str10, (h13) objP6, null, null, str9, z4, i24, k54Var4, ((Boolean) h13Var6.b((String) zq5Var2.getValue())).booleanValue(), null, b33Var3, 48, 3588);
                            f13 f13Var6 = f13Var5;
                            if (f13Var6 != null) {
                                b33Var3.b0(-571339832);
                                il5 il5Var = il5.b;
                                ll5 ll5VarF = l68.f(il5Var, 1.0f);
                                el7 el7VarA = cl7.a(rw.d, t.s0, b33Var3, 6);
                                int iHashCode = Long.hashCode(b33Var3.U);
                                sb6 sb6VarM = b33Var3.m();
                                ll5 ll5VarB = bi1.B(b33Var3, ll5VarF);
                                ff1.l.getClass();
                                b33Var3.e0();
                                boolean z5 = b33Var3.T;
                                f13 f13Var7 = p74.W0;
                                if (z5) {
                                    b33Var3.l(f13Var7);
                                } else {
                                    b33Var3.n0();
                                }
                                ne1 ne1Var = t.O0;
                                nl8.B(b33Var3, ne1Var, el7VarA);
                                ne1 ne1Var2 = t.N0;
                                nl8.B(b33Var3, ne1Var2, sb6VarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                ne1 ne1Var3 = t.P0;
                                nl8.B(b33Var3, ne1Var3, numValueOf);
                                nl8.y(b33Var3);
                                ne1 ne1Var4 = t.M0;
                                nl8.B(b33Var3, ne1Var4, ll5VarB);
                                ll5 ll5VarB2 = rr5.B(il5Var, hk7.b(10.0f));
                                boolean zG = b33Var3.g(f13Var6);
                                Object objP7 = b33Var3.P();
                                if (zG || objP7 == obj4) {
                                    objP7 = new u50(f13Var6, (byte) 1);
                                    b33Var3.k0(objP7);
                                }
                                ll5 ll5VarG0 = rr5.g0(eh9.Z(ll5VarB2, false, null, null, (f13) objP7, 15), 10.0f, 8.0f);
                                b85 b85VarC = de0.c(t.j0, false);
                                int iHashCode2 = Long.hashCode(b33Var3.U);
                                sb6 sb6VarM2 = b33Var3.m();
                                ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarG0);
                                b33Var3.e0();
                                if (b33Var3.T) {
                                    b33Var3.l(f13Var7);
                                } else {
                                    b33Var3.n0();
                                }
                                nl8.B(b33Var3, ne1Var, b85VarC);
                                nl8.B(b33Var3, ne1Var2, sb6VarM2);
                                fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                                nl8.B(b33Var3, ne1Var4, ll5VarB3);
                                z69.b(un9.i(R.string.look_reset, b33Var3), null, ((k76) b33Var3.k(i89.a)).h, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var3.k(i89.b)).d, 0L, hk8.h(15), ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var3, 0, 0, 131066);
                                u06.w(b33Var3, true, true, false);
                            } else {
                                b33Var3.b0(-570928524);
                                b33Var3.q(false);
                            }
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                }, b33Var2), b33Var2, (i6 & 14) | 1575984 | (i6 & 57344), 32);
                b33Var = b33Var2;
                str5 = strI;
                hl3Var3 = hl3Var2;
                f13Var3 = f13Var5;
                k54Var2 = k54Var3;
                i15 = i24;
                str6 = str9;
            }
            final boolean z5 = z2;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: r22
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT0 = o42.t0(i2 | 1);
                        int iT02 = o42.t0(i3);
                        s22.g(str, str2, h13Var, f13Var, hl3Var3, str6, z5, i15, k54Var2, f13Var3, str5, h13Var4, h13Var5, (lf1) obj, iT0, iT02, i4);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i6 |= 12582912;
        z2 = z;
        i7 = i4 & 256;
        if (i7 == 0) {
        }
        i9 = i4 & 512;
        if (i9 == 0) {
        }
        i10 = i4 & 1024;
        if (i10 == 0) {
        }
        int i212 = i12;
        int i222 = i212 | 176;
        i13 = i4 & 8192;
        if (i13 == 0) {
        }
        byte b22 = 0;
        if (b33Var2.S(i6 & 1, (i6 & 306783379) == 306783378 || ((i14 | 24576) & 9363) != 9362)) {
        }
        final boolean z52 = z2;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final float g0(long j, float f, r02 r02Var) {
        float fC;
        long jB = e89.b(j);
        if (f89.a(jB, 4294967296L)) {
            if (r02Var.w0() <= 1.05d) {
                return r02Var.W0(j);
            }
            fC = e89.c(j) / e89.c(r02Var.d0(f));
        } else {
            if (!f89.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = e89.c(j);
        }
        return fC * f;
    }

    public static final void h(String str, long j, ll5 ll5Var, lf1 lf1Var, int i) {
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-487250985);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.f(j) ? 32 : 16) | 384;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            fk7 fk7VarA = hk7.a(50);
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(bi1.j(il5Var, 1.5f, j, fk7VarA), 12.0f, 6.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            sw8 sw8Var = f87.a;
            z69.b(str, null, j, 0L, null, 0L, null, 0L, 0, false, 1, 0, f87.a(0.12f, 12), b33Var, (i2 & 14) | ((i2 << 3) & 896), 27648, 106490);
            b33Var = b33Var;
            b33Var.q(true);
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kh(str, j, ll5Var2, i);
        }
    }

    public static final void h0(qq5 qq5Var, du6 du6Var, xn8 xn8Var) {
        String str = du6Var.a;
        str.getClass();
        if (qq5Var.a.containsKey(new gu6(str))) {
            return;
        }
        String str2 = du6Var.a;
        str2.getClass();
        qq5Var.d(new gu6(str2), xn8Var.name());
    }

    public static final void i(final String str, final float f, final x31 x31Var, final Float f2, final h13 h13Var, final h13 h13Var2, final f13 f13Var, lf1 lf1Var, final int i) {
        int i2;
        f13 f13Var2;
        b33 b33Var;
        str.getClass();
        h13Var.getClass();
        h13Var2.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1545428932);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.d(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.g(x31Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.e(0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var2.g(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var2.i(h13Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= b33Var2.i(h13Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            f13Var2 = f13Var;
            i2 |= b33Var2.i(f13Var2) ? 8388608 : 4194304;
        } else {
            f13Var2 = f13Var;
        }
        if (b33Var2.S(i2 & 1, (4793491 & i2) != 4793490)) {
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = wl1.i(f, b33Var2);
            }
            a86 a86Var = (a86) objP;
            k76 k76Var = (k76) b33Var2.k(i89.a);
            b33Var2.b0(-901469696);
            jk4 jk4VarI = r55.I();
            String strI = un9.i(R.string.look_ok, b33Var2);
            boolean z = (3670016 & i2) == 1048576;
            Object objP2 = b33Var2.P();
            if (z || objP2 == zh0Var) {
                objP2 = new k22(h13Var2, a86Var, (byte) 0);
                b33Var2.k0(objP2);
            }
            jk4VarI.add(new d22(strI, false, false, (f13) objP2, 124));
            b33Var2.b0(1408092603);
            String strI2 = un9.i(R.string.look_reset, b33Var2);
            boolean z2 = (57344 & i2) == 16384;
            Object objP3 = b33Var2.P();
            if (z2 || objP3 == zh0Var) {
                objP3 = new by1(f2, a86Var, (byte) 2);
                b33Var2.k0(objP3);
            }
            jk4VarI.add(new d22(strI2, false, false, (f13) objP3, 86));
            b33Var2.q(false);
            String strI3 = un9.i(R.string.look_cancel, b33Var2);
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = new un1((byte) 5);
                b33Var2.k0(objP4);
            }
            jk4VarI.add(new d22(strI3, false, false, (f13) objP4, 62));
            jk4 jk4VarA = r55.A(jk4VarI);
            b33Var2.q(false);
            b33Var = b33Var2;
            a(str, null, jk4VarA, f13Var2, null, false, rw.Y(-1900583715, new la4((Object) h13Var, (Object) k76Var, (Object) x31Var, (Object) a86Var, (byte) 7), b33Var2), b33Var, (i2 & 14) | 1572912 | ((i2 >> 12) & 7168), 48);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: l22
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    s22.i(str, f, x31Var, f2, h13Var, h13Var2, f13Var, (lf1) obj, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void i0(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(k75.v0(j)), i, i2, 33);
        }
    }

    public static final void j(x24 x24Var, String str) {
        x24Var.getClass();
        c44 c44VarB = i34.b(str);
        c44VarB.getClass();
        x24Var.a.add(c44VarB);
    }

    public static final void j0(Spannable spannable, long j, r02 r02Var, int i, int i2) {
        long jB = e89.b(j);
        if (f89.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(k75.m0(r02Var.W0(j)), false), i, i2, 33);
        } else if (f89.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(e89.c(j)), i, i2, 33);
        }
    }

    public static final y67 k(sj8 sj8Var) {
        return new y67(sj8Var, null);
    }

    public static void k0(int i, li5 li5Var, ix2 ix2Var, li5 li5Var2, li5... li5VarArr) {
        if (li5Var2 == null) {
            li5Var2 = new li5(new ji5[0]);
        }
        if (li5Var != null) {
            cm3 cm3VarJ = fm3.j();
            for (ji5 ji5Var : li5Var.a) {
                if (w75.class.isAssignableFrom(ji5Var.getClass())) {
                    cm3VarJ.c((ji5) w75.class.cast(ji5Var));
                }
            }
            xt2 xt2VarM = cm3VarJ.f().listIterator(0);
            while (xt2VarM.hasNext()) {
                w75 w75Var = (w75) xt2VarM.next();
                if (!w75Var.a.equals("com.android.capture.fps") || i == 2) {
                    li5Var2 = li5Var2.a(w75Var);
                }
            }
        }
        for (li5 li5Var3 : li5VarArr) {
            li5Var2 = li5Var2.b(li5Var3);
        }
        if (li5Var2.a.length > 0) {
            ix2Var.k = li5Var2;
        }
    }

    public static double l(ArrayList arrayList) {
        double dMax = Double.NEGATIVE_INFINITY;
        int i = 0;
        while (true) {
            double dA = 0.0d;
            if (i >= 160) {
                break;
            }
            double dPow = Math.pow(1000.0d, i / 159.0d) * 20.0d;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yb0 yb0VarB0 = s38.B0((rg2) obj);
                if (yb0VarB0 != null) {
                    dA += yb0VarB0.a(dPow);
                }
            }
            dMax = Math.max(dMax, dA);
            i++;
        }
        if (dMax <= 0.05d) {
            return 0.0d;
        }
        return -Math.min(Math.ceil((dMax * 10.0d) - 1.0E-9d) / 10.0d, 18.0d);
    }

    public static final void l0(Spannable spannable, vw4 vw4Var, int i, int i2) {
        if (vw4Var != null) {
            ArrayList arrayList = new ArrayList(j81.r0(vw4Var, 10));
            Iterator it = vw4Var.X.iterator();
            while (it.hasNext()) {
                arrayList.add(((uw4) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    public static du6 m(String str, boolean z) {
        return n0(new gu6(str), Boolean.valueOf(z));
    }

    public static final ArrayList m0(h13 h13Var) {
        nz7 nz7Var = new nz7();
        h13Var.b(nz7Var);
        return nz7Var.a;
    }

    public static final void n(h13 h13Var, Object obj, zl1 zl1Var) {
        id1 id1VarO = o(h13Var, obj, null);
        if (id1VarO != null) {
            tt3.C0(zl1Var, id1VarO);
        }
    }

    public static du6 n0(gu6 gu6Var, Object obj) {
        return new du6(gu6Var.a, obj, new z66(gu6Var, obj, (byte) 24), new bu6(gu6Var, (byte) 2));
    }

    public static final id1 o(h13 h13Var, Object obj, id1 id1Var) {
        try {
            h13Var.b(obj);
            return id1Var;
        } catch (Throwable th) {
            if (id1Var != null && id1Var.getCause() != th) {
                x32.e(id1Var, th);
                return id1Var;
            }
            return new id1("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static ArrayList o0(List list) {
        rp2 rp2Var = rp2.Y;
        list.getClass();
        double[] dArr = ch2.a;
        ArrayList arrayList = new ArrayList(10);
        int i = 0;
        int i2 = 0;
        while (i2 < 10) {
            double d = dArr[i2];
            int i3 = i + 1;
            qp2 qp2Var = rp2.Companion;
            arrayList.add(new rg2(rp2Var, d, ((Number) ((i < 0 || i >= list.size()) ? Double.valueOf(0.0d) : list.get(i))).doubleValue(), 1.3d));
            i2++;
            i = i3;
        }
        return arrayList;
    }

    public static final boolean p(rn6 rn6Var) {
        return (rn6Var.c() || rn6Var.h || !rn6Var.d) ? false : true;
    }

    public static final y67 p0(js2 js2Var, im1 im1Var, x28 x28Var, Object obj) {
        jn2 jn2VarW = w(js2Var);
        sj8 sj8VarK = k75.k(obj);
        return new y67(sj8VarK, rr5.X(im1Var, (zl1) jn2VarW.e, x28Var.equals(w28.a) ? lm1.X : lm1.h0, new re((Object) x28Var, jn2VarW.c, (Object) sj8VarK, obj, (ek1) null, (byte) 6)));
    }

    public static final boolean q(rn6 rn6Var) {
        return !rn6Var.h && rn6Var.d;
    }

    public static du6 q0(String str, String str2) {
        str2.getClass();
        return n0(new gu6(str), str2);
    }

    public static final boolean r(rn6 rn6Var) {
        return (rn6Var.c() || !rn6Var.h || rn6Var.d) ? false : true;
    }

    public static final String r0(Object[] objArr, int i, int i2, u2 u2Var) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == u2Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final boolean s(rn6 rn6Var) {
        return rn6Var.h && !rn6Var.d;
    }

    public static final int s0(int i, int i2) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    public static final void t(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            qi0.m(i != i2 ? wl1.l("Both size ", i, " and step ", i2, " must be greater than zero.") : u06.l("size ", i, " must be greater than zero."));
        }
    }

    public static Bitmap t0(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (144 == bitmapDrawable.getBitmap().getWidth() && 144 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), 144, 144, true);
            }
            qi0.n("bitmap is null");
            return null;
        }
        Rect bounds = drawable.getBounds();
        int i = bounds.left;
        int i2 = bounds.top;
        int i3 = bounds.right;
        int i4 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(144, 144, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, 144, 144);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i, i2, i3, i4);
        return bitmapCreateBitmap;
    }

    public static void u(j55 j55Var, int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int i3, int i4, int i5) {
        short[] sArr;
        int i6;
        jn2 jn2Var;
        int i7;
        char c2;
        int i8;
        int i9;
        int[] iArr4;
        int i10;
        int i11;
        int i12;
        char c3;
        int i13;
        int i14;
        jn2 jn2Var2;
        int i15 = j55Var.a;
        int i16 = 0;
        for (int i17 = 0; i17 < i4; i17++) {
            i15 >>= 1;
            i16 += i15;
        }
        int i18 = i15 >> 1;
        short s = 2;
        int i19 = i15 >> 2;
        int i20 = i2 + (i3 >> 1);
        short[] sArr2 = (short[]) j55Var.b[i4].d;
        int i21 = ((i18 - 1) * i5) + i;
        int i22 = 0;
        int i23 = 0;
        int i24 = i;
        while (i22 < i19) {
            int i25 = i23 + 1;
            int i26 = (sArr2[i23] * s) + i20;
            int i27 = i16 + i22;
            short s2 = s;
            int i28 = i16 + i19 + i22;
            iArr2[i26 + 1] = sd0.p(j55Var.c[i28], iArr[i24]) + sd0.p(j55Var.c[i27], iArr[i21]);
            iArr2[i26] = sd0.p(j55Var.c[i27], iArr[i24]) - sd0.p(j55Var.c[i28], iArr[i21]);
            int i29 = i5 * 2;
            i24 += i29;
            i21 -= i29;
            i22++;
            i23 = i25;
            s = s2;
        }
        short s3 = s;
        int i30 = 0;
        jn2 jn2Var3 = j55Var.b[i4];
        char c4 = '\b';
        int[] iArr5 = new int[8];
        int i31 = jn2Var3.b;
        if (i31 <= 0) {
            i31 = 0;
        }
        short s4 = 1;
        iArr5[0] = 1;
        int i32 = 0;
        while (true) {
            sArr = (short[]) jn2Var3.c;
            int i33 = i32 * 2;
            short s5 = sArr[i33];
            short s6 = sArr[i33 + 1];
            i6 = i32 + 1;
            iArr5[i6] = iArr5[i32] * s5;
            if (s6 == 1) {
                break;
            } else {
                i32 = i6;
            }
        }
        short s7 = sArr[(i6 * 2) - 1];
        while (i32 >= 0) {
            short s8 = i32 != 0 ? ((short[]) jn2Var3.c)[(i32 * 2) - s4] : s4;
            short s9 = ((short[]) jn2Var3.c)[i32 * 2];
            char c5 = 4;
            if (s9 != s3) {
                if (s9 == 3) {
                    i7 = i19;
                    c2 = c4;
                    i8 = i18;
                    i9 = i16;
                    iArr4 = iArr5;
                    i10 = i31;
                    i11 = i20;
                    i12 = i32;
                    int i34 = iArr4[i12];
                    int i35 = i34 << i10;
                    int i36 = s7 * 2;
                    int i37 = s7 * 4;
                    int i38 = 0;
                    while (i38 < i34) {
                        int i39 = (i38 * 2 * s8) + i11;
                        int i40 = s7;
                        int i41 = 0;
                        int i42 = 0;
                        while (true) {
                            int i43 = i39 + i36;
                            c3 = c5;
                            int i44 = i43 + 1;
                            i13 = i34;
                            i14 = i35;
                            int i45 = i41 + 1;
                            int iP = sd0.p(((short[]) jn2Var3.e)[i41], iArr2[i43]) - sd0.p(((short[]) jn2Var3.e)[i45], iArr2[i44]);
                            int iP2 = sd0.p(((short[]) jn2Var3.e)[i41], iArr2[i44]) + sd0.p(((short[]) jn2Var3.e)[i45], iArr2[i43]);
                            int i46 = i39 + i37;
                            int iP3 = sd0.p(((short[]) jn2Var3.e)[i42], iArr2[i46]);
                            int i47 = i46 + 1;
                            int i48 = i42 + 1;
                            int iP4 = iP3 - sd0.p(((short[]) jn2Var3.e)[i48], iArr2[i47]);
                            int iP5 = sd0.p(((short[]) jn2Var3.e)[i42], iArr2[i47]) + sd0.p(((short[]) jn2Var3.e)[i48], iArr2[i46]);
                            int i49 = iP + iP4;
                            int i50 = iP2 + iP5;
                            i41 = (i14 * 2) + i41;
                            i42 = (i14 * 4) + i42;
                            iArr2[i43] = iArr2[i39] - (i49 >> 1);
                            int i51 = i39 + 1;
                            iArr2[i44] = iArr2[i51] - (i50 >> 1);
                            jn2Var2 = jn2Var3;
                            int iO = sd0.o(-28378, iP - iP4);
                            int iO2 = sd0.o(-28378, iP2 - iP5);
                            iArr2[i39] = iArr2[i39] + i49;
                            iArr2[i51] = iArr2[i51] + i50;
                            iArr2[i46] = iArr2[i43] + iO2;
                            iArr2[i47] = iArr2[i44] - iO;
                            iArr2[i43] = iArr2[i43] - iO2;
                            iArr2[i44] = iArr2[i44] + iO;
                            i39 += 2;
                            i40--;
                            if (i40 == 0) {
                                break;
                            }
                            c5 = c3;
                            i34 = i13;
                            i35 = i14;
                            jn2Var3 = jn2Var2;
                        }
                        i38++;
                        c5 = c3;
                        i34 = i13;
                        i35 = i14;
                        jn2Var3 = jn2Var2;
                    }
                } else if (s9 == 4) {
                    i7 = i19;
                    c2 = c4;
                    i8 = i18;
                    i9 = i16;
                    iArr4 = iArr5;
                    i10 = i31;
                    i11 = i20;
                    i12 = i32;
                    int i52 = iArr4[i12];
                    int i53 = i52 << i10;
                    if (s7 == 1) {
                        int i54 = i11;
                        for (int i55 = 0; i55 < i52; i55++) {
                            int i56 = iArr2[i54];
                            int i57 = i54 + 4;
                            int i58 = iArr2[i57];
                            int i59 = i56 - i58;
                            int i60 = i54 + 1;
                            int i61 = i54 + 5;
                            int i62 = iArr2[i60] - iArr2[i61];
                            iArr2[i54] = i56 + i58;
                            iArr2[i60] = iArr2[i60] + iArr2[i61];
                            int i63 = i54 + 2;
                            int i64 = i54 + 6;
                            int i65 = iArr2[i63] + iArr2[i64];
                            int i66 = i54 + 3;
                            int i67 = i54 + 7;
                            int i68 = iArr2[i66] + iArr2[i67];
                            iArr2[i57] = iArr2[i54] - i65;
                            iArr2[i61] = iArr2[i60] - i68;
                            iArr2[i54] = iArr2[i54] + i65;
                            iArr2[i60] = iArr2[i60] + i68;
                            int i69 = iArr2[i63] - iArr2[i64];
                            int i70 = iArr2[i66] - iArr2[i67];
                            iArr2[i63] = i59 + i70;
                            iArr2[i66] = i62 - i69;
                            iArr2[i64] = i59 - i70;
                            iArr2[i67] = i62 + i69;
                            i54 += 8;
                        }
                    } else {
                        for (int i71 = 0; i71 < i52; i71++) {
                            int i72 = (i71 * 2 * s8) + i11;
                            int i73 = (s7 * 2) + i72;
                            int i74 = (s7 * 4) + i72;
                            int i75 = (s7 * 6) + i72;
                            int i76 = 0;
                            int i77 = 0;
                            int i78 = 0;
                            int i79 = 0;
                            while (i76 < s7) {
                                int i80 = i52;
                                int i81 = i73 + 1;
                                int i82 = i53;
                                int i83 = i77 + 1;
                                int iP6 = sd0.p(((short[]) jn2Var3.e)[i77], iArr2[i73]) - sd0.p(((short[]) jn2Var3.e)[i83], iArr2[i81]);
                                int iP7 = sd0.p(((short[]) jn2Var3.e)[i77], iArr2[i81]) + sd0.p(((short[]) jn2Var3.e)[i83], iArr2[i73]);
                                int i84 = i74 + 1;
                                int i85 = i78 + 1;
                                int iP8 = sd0.p(((short[]) jn2Var3.e)[i78], iArr2[i74]) - sd0.p(((short[]) jn2Var3.e)[i85], iArr2[i84]);
                                int iP9 = sd0.p(((short[]) jn2Var3.e)[i78], iArr2[i84]) + sd0.p(((short[]) jn2Var3.e)[i85], iArr2[i74]);
                                int i86 = i75 + 1;
                                int i87 = i79 + 1;
                                int iP10 = sd0.p(((short[]) jn2Var3.e)[i79], iArr2[i75]) - sd0.p(((short[]) jn2Var3.e)[i87], iArr2[i86]);
                                int iP11 = sd0.p(((short[]) jn2Var3.e)[i79], iArr2[i86]) + sd0.p(((short[]) jn2Var3.e)[i87], iArr2[i75]);
                                int i88 = iArr2[i72];
                                int i89 = i88 - iP8;
                                int i90 = i72 + 1;
                                int i91 = iArr2[i90] - iP9;
                                iArr2[i72] = i88 + iP8;
                                iArr2[i90] = iArr2[i90] + iP9;
                                int i92 = iP6 + iP10;
                                int i93 = iP7 + iP11;
                                int i94 = iP6 - iP10;
                                int i95 = iP7 - iP11;
                                iArr2[i74] = iArr2[i72] - i92;
                                iArr2[i84] = iArr2[i90] - i93;
                                i77 = (i82 * 2) + i77;
                                i78 = (i82 * 4) + i78;
                                i79 = (i82 * 6) + i79;
                                iArr2[i72] = iArr2[i72] + i92;
                                iArr2[i90] = iArr2[i90] + i93;
                                iArr2[i73] = i89 + i95;
                                iArr2[i81] = i91 - i94;
                                iArr2[i75] = i89 - i95;
                                iArr2[i86] = i91 + i94;
                                i72 += 2;
                                i73 += 2;
                                i74 += 2;
                                i75 += 2;
                                i76++;
                                i52 = i80;
                                i53 = i82;
                            }
                        }
                    }
                } else if (s9 != 5) {
                    jn2Var = jn2Var3;
                    i7 = i19;
                    c2 = c4;
                    i8 = i18;
                    i9 = i16;
                    iArr4 = iArr5;
                    i10 = i31;
                    i11 = i20;
                    i12 = i32;
                } else {
                    int i96 = iArr5[i32];
                    int i97 = i96 << i31;
                    int i98 = 0;
                    while (i98 < i96) {
                        int i99 = (i98 * 2 * s8) + i20;
                        int i100 = (s7 * 2) + i99;
                        int i101 = (s7 * 4) + i99;
                        int i102 = (s7 * 6) + i99;
                        int i103 = (s7 * 8) + i99;
                        char c6 = c4;
                        int i104 = 0;
                        int i105 = 0;
                        int i106 = 0;
                        int i107 = 0;
                        int i108 = 0;
                        while (i104 < s7) {
                            int i109 = iArr2[i99];
                            int i110 = i99 + 1;
                            int i111 = iArr2[i110];
                            int i112 = i19;
                            int i113 = i100 + 1;
                            int i114 = i104;
                            int i115 = i105 + 1;
                            int iP12 = sd0.p(((short[]) jn2Var3.e)[i105], iArr2[i100]) - sd0.p(((short[]) jn2Var3.e)[i115], iArr2[i113]);
                            int iP13 = sd0.p(((short[]) jn2Var3.e)[i105], iArr2[i113]) + sd0.p(((short[]) jn2Var3.e)[i115], iArr2[i100]);
                            int i116 = i101 + 1;
                            int i117 = i106 + 1;
                            int iP14 = sd0.p(((short[]) jn2Var3.e)[i106], iArr2[i101]) - sd0.p(((short[]) jn2Var3.e)[i117], iArr2[i116]);
                            int iP15 = sd0.p(((short[]) jn2Var3.e)[i106], iArr2[i116]) + sd0.p(((short[]) jn2Var3.e)[i117], iArr2[i101]);
                            int i118 = i102 + 1;
                            int i119 = i107 + 1;
                            int iP16 = sd0.p(((short[]) jn2Var3.e)[i107], iArr2[i102]) - sd0.p(((short[]) jn2Var3.e)[i119], iArr2[i118]);
                            int iP17 = sd0.p(((short[]) jn2Var3.e)[i107], iArr2[i118]) + sd0.p(((short[]) jn2Var3.e)[i119], iArr2[i102]);
                            int i120 = i103 + 1;
                            int i121 = i108 + 1;
                            int iP18 = sd0.p(((short[]) jn2Var3.e)[i108], iArr2[i103]) - sd0.p(((short[]) jn2Var3.e)[i121], iArr2[i120]);
                            int iP19 = sd0.p(((short[]) jn2Var3.e)[i108], iArr2[i120]) + sd0.p(((short[]) jn2Var3.e)[i121], iArr2[i103]);
                            i105 = (i97 * 2) + i105;
                            i106 = (i97 * 4) + i106;
                            i107 = (i97 * 6) + i107;
                            i108 = (i97 * 8) + i108;
                            int i122 = iP12 + iP18;
                            int i123 = iP13 + iP19;
                            int i124 = i18;
                            int i125 = iP12 - iP18;
                            int i126 = i16;
                            int i127 = iP13 - iP19;
                            int[] iArr6 = iArr5;
                            int i128 = iP14 + iP16;
                            int i129 = i31;
                            int i130 = iP15 + iP17;
                            int i131 = i20;
                            int i132 = iP14 - iP16;
                            int i133 = iP15 - iP17;
                            iArr2[i99] = i122 + i128 + iArr2[i99];
                            iArr2[i110] = i123 + i130 + iArr2[i110];
                            int i134 = i32;
                            int iP20 = sd0.p((short) -26510, i128) + sd0.p((short) 10126, i122) + i109;
                            int iP21 = sd0.p((short) -26510, i130) + sd0.p((short) 10126, i123) + i111;
                            int iP22 = sd0.p((short) -19261, i133) + sd0.p((short) -31164, i127);
                            int iP23 = (0 - sd0.p((short) -31164, i125)) - sd0.p((short) -19261, i132);
                            iArr2[i100] = iP20 - iP22;
                            iArr2[i113] = iP21 - iP23;
                            iArr2[i103] = iP20 + iP22;
                            iArr2[i120] = iP21 + iP23;
                            int iP24 = sd0.p((short) 10126, i128) + sd0.p((short) -26510, i122) + i109;
                            int iP25 = sd0.p((short) 10126, i130) + sd0.p((short) -26510, i123) + i111;
                            int iP26 = sd0.p((short) -31164, i133) + (0 - sd0.p((short) -19261, i127));
                            int iP27 = sd0.p((short) -19261, i125) - sd0.p((short) -31164, i132);
                            iArr2[i101] = iP24 + iP26;
                            iArr2[i116] = iP25 + iP27;
                            iArr2[i102] = iP24 - iP26;
                            iArr2[i118] = iP25 - iP27;
                            i99 += 2;
                            i100 += 2;
                            i101 += 2;
                            i102 += 2;
                            i103 += 2;
                            i104 = i114 + 1;
                            i31 = i129;
                            i32 = i134;
                            i19 = i112;
                            iArr5 = iArr6;
                            i16 = i126;
                            i20 = i131;
                            i18 = i124;
                        }
                        i98++;
                        c4 = c6;
                    }
                    i7 = i19;
                    c2 = c4;
                    i8 = i18;
                    i9 = i16;
                    iArr4 = iArr5;
                    i10 = i31;
                    i11 = i20;
                    i12 = i32;
                }
                jn2Var = jn2Var3;
            } else {
                jn2Var = jn2Var3;
                i7 = i19;
                c2 = c4;
                i8 = i18;
                i9 = i16;
                iArr4 = iArr5;
                i10 = i31;
                i11 = i20;
                i12 = i32;
                int i135 = iArr4[i12];
                sd0.s(s7 == 4);
                int i136 = i11;
                for (int i137 = 0; i137 < i135; i137++) {
                    int i138 = i136 + 8;
                    int i139 = iArr2[i138];
                    int i140 = i136 + 9;
                    int i141 = iArr2[i140];
                    iArr2[i138] = iArr2[i136] - i139;
                    int i142 = i136 + 1;
                    iArr2[i140] = iArr2[i142] - i141;
                    iArr2[i136] = iArr2[i136] + i139;
                    iArr2[i142] = iArr2[i142] + i141;
                    int i143 = i136 + 10;
                    int i144 = i136 + 11;
                    int iP28 = sd0.p((short) 23170, iArr2[i143] + iArr2[i144]);
                    int iP29 = sd0.p((short) 23170, iArr2[i144] - iArr2[i143]);
                    int i145 = i136 + 2;
                    iArr2[i143] = iArr2[i145] - iP28;
                    int i146 = i136 + 3;
                    iArr2[i144] = iArr2[i146] - iP29;
                    iArr2[i145] = iArr2[i145] + iP28;
                    iArr2[i146] = iArr2[i146] + iP29;
                    int i147 = i136 + 13;
                    int i148 = iArr2[i147];
                    int i149 = i136 + 12;
                    int i150 = 0 - iArr2[i149];
                    int i151 = i136 + 4;
                    iArr2[i149] = iArr2[i151] - i148;
                    int i152 = i136 + 5;
                    iArr2[i147] = iArr2[i152] - i150;
                    iArr2[i151] = iArr2[i151] + i148;
                    iArr2[i152] = iArr2[i152] + i150;
                    int i153 = i136 + 15;
                    int i154 = i136 + 14;
                    int iP30 = sd0.p((short) 23170, iArr2[i153] - iArr2[i154]);
                    int iP31 = sd0.p((short) 23170, (0 - iArr2[i153]) - iArr2[i154]);
                    int i155 = i136 + 6;
                    iArr2[i154] = iArr2[i155] - iP30;
                    int i156 = i136 + 7;
                    iArr2[i153] = iArr2[i156] - iP31;
                    iArr2[i155] = iArr2[i155] + iP30;
                    iArr2[i156] = iArr2[i156] + iP31;
                    i136 += 16;
                }
            }
            i32 = i12 - 1;
            c4 = c2;
            i31 = i10;
            s7 = s8;
            jn2Var3 = jn2Var;
            i19 = i7;
            iArr5 = iArr4;
            i16 = i9;
            i20 = i11;
            i18 = i8;
            s4 = 1;
            s3 = 2;
        }
        int i157 = i19;
        int i158 = i18;
        int i159 = i16;
        int i160 = i20;
        int i161 = i159 + i157;
        int i162 = i161 - 1;
        int i163 = (i159 + i158) - 1;
        int i164 = (i160 + i158) - 2;
        int i165 = 0;
        int i166 = i160;
        for (int i167 = 1; i165 < ((i157 + 1) >> i167); i167 = 1) {
            int i168 = i166 + 1;
            int i169 = iArr2[i168];
            int i170 = iArr2[i166];
            short[] sArr3 = j55Var.c;
            short s10 = sArr3[i159 + i165];
            short s11 = sArr3[i161 + i165];
            int iP32 = sd0.p(s11, i170) + sd0.p(s10, i169);
            int iP33 = sd0.p(s11, i169) - sd0.p(s10, i170);
            int i171 = i164 + 1;
            int i172 = iArr2[i171];
            int i173 = iArr2[i164];
            iArr2[i166] = iP32;
            iArr2[i171] = iP33;
            short[] sArr4 = j55Var.c;
            short s12 = sArr4[i162 - i165];
            short s13 = sArr4[i163 - i165];
            int iP34 = sd0.p(s13, i173) + sd0.p(s12, i172);
            int iP35 = sd0.p(s13, i172) - sd0.p(s12, i173);
            iArr2[i164] = iP34;
            iArr2[i168] = iP35;
            i166 += 2;
            i164 -= 2;
            i165++;
        }
        int i174 = i3 - 1;
        int i175 = 0;
        int i176 = (i2 + i3) - 1;
        int i177 = i2;
        while (i175 < i3 / 2) {
            int i178 = iArr2[i176];
            int i179 = iArr2[i177];
            iArr2[i177] = sd0.o(iArr3[i174], i179) - sd0.o(iArr3[i30], i178);
            iArr2[i176] = sd0.o(iArr3[i174], i178) + sd0.o(iArr3[i30], i179);
            i30++;
            i174--;
            i175++;
            i176--;
            i177++;
        }
    }

    public static double u0(List list, ac9 ac9Var) {
        double dDoubleValue;
        list.getClass();
        ac9Var.getClass();
        ps3 ps3Var = ac9Var.X;
        ArrayList arrayList = new ArrayList(j81.r0(ps3Var, 10));
        Iterator it = ps3Var.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            dDoubleValue = 0.0d;
            if (!os3Var.Z) {
                break;
            }
            int iNextInt = os3Var.nextInt();
            arrayList.add(Double.valueOf(((Number) ((iNextInt < 0 || iNextInt >= list.size()) ? Double.valueOf(0.0d) : list.get(iNextInt))).doubleValue()));
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dDoubleValue += ((Number) obj).doubleValue();
            i++;
            if (i < 0) {
                r55.k0();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / i;
    }

    public static final int v(float f, float f2, float f3, int i, int i2) {
        if (i == i2) {
            return -1;
        }
        int i3 = i - 2;
        if (i3 < 0) {
            i3 = 0;
        }
        return k75.m0((f3 * (i - 1 <= 1 ? r3 : 1)) + (f2 * i3) + f);
    }

    public static final void v0(int i, int i2) {
        if (!(i > 0 && i2 > 0)) {
            jq3.a("both minLines " + i + " and maxLines " + i2 + " must be greater than zero");
        }
        if (i <= i2) {
            return;
        }
        jq3.a("minLines " + i + " must be less than or equal to maxLines " + i2);
    }

    public static final jn2 w(js2 js2Var) {
        rv0.j.getClass();
        int i = qv0.b;
        if (1 >= i) {
            i = 1;
        }
        int i2 = i - 1;
        boolean z = js2Var instanceof tv0;
        xf0 xf0Var = xf0.X;
        if (z) {
            tv0 tv0Var = (tv0) js2Var;
            xf0 xf0Var2 = tv0Var.Z;
            js2 js2VarH = tv0Var.h();
            if (js2VarH != null) {
                int i3 = tv0Var.Y;
                if (i3 != -3 && i3 != -2 && i3 != 0) {
                    i2 = i3;
                } else if (xf0Var2 != xf0Var || i3 == 0) {
                    i2 = 0;
                }
                return new jn2(i2, xf0Var2, tv0Var.X, js2VarH);
            }
        }
        return new jn2(i2, xf0Var, de2.X, js2Var);
    }

    public static sy5 x() {
        ry5 ry5Var = new ry5();
        Duration durationOfSeconds = Duration.ofSeconds(15L);
        durationOfSeconds.getClass();
        long millis = durationOfSeconds.toMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ry5Var.c(millis, timeUnit);
        Duration durationOfSeconds2 = Duration.ofSeconds(20L);
        durationOfSeconds2.getClass();
        ry5Var.d(durationOfSeconds2.toMillis(), timeUnit);
        qu5 qu5Var = ru5.a;
        qu5Var.getClass();
        if (qu5Var != ry5Var.l) {
            ry5Var.B = null;
        }
        ry5Var.l = qu5Var;
        df5 df5Var = ru5.b;
        df5Var.getClass();
        if (df5Var != ry5Var.m) {
            ry5Var.B = null;
        }
        ry5Var.m = df5Var;
        return new sy5(ry5Var);
    }

    public static void y(Intent intent) {
        intent.getClass();
        try {
            intent.replaceExtras((Bundle) null).getClass();
        } catch (Exception unused) {
        }
    }

    public static du6 z(String str, Enum r5, Enum[] enumArr) {
        r5.getClass();
        enumArr.getClass();
        gu6 gu6Var = new gu6(str);
        return new du6(str, r5, new ox3((Object) gu6Var, (Object) r5, (Object) enumArr, (byte) 21), new bu6(gu6Var, (byte) 0));
    }
}
