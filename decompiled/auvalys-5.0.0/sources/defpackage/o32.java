package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class o32 {
    public static hl3 a = null;
    public static byte b = 3;
    public static hl3 c;

    public static int A(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (js3.a[roundingMode.ordinal()]) {
            case 1:
                y32.r(i4 == 0);
                return i3;
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i3;
                }
                if (iAbs2 <= 0) {
                    return i3;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i3 + i5;
    }

    public static final long B(long j) {
        long j2 = (j << 1) + 1;
        ta2.Y.getClass();
        int i = va2.a;
        return j2;
    }

    public static final long C(long j) {
        ww1 ww1Var = ta2.Y;
        long j2 = j << 1;
        int i = va2.a;
        return j2;
    }

    public static void D(String str, String str2) {
        if (P(6, str)) {
            Log.e(str, str2);
        }
    }

    public static void E(String str, String str2, Throwable th) {
        if (P(6, str)) {
            Log.e(str, str2, th);
        }
    }

    public static hl3 F(hl3 hl3Var, String str) {
        e86 e86Var = di3.a;
        return um2.d(hl3Var, str);
    }

    public static g93 G(g93 g93Var) {
        g93Var.getClass();
        double dRint = Math.rint(g93Var.b);
        return (((90.0d > dRint ? 1 : (90.0d == dRint ? 0 : -1)) <= 0 && (dRint > 111.0d ? 1 : (dRint == 111.0d ? 0 : -1)) <= 0) && ((Math.rint(g93Var.c) > 16.0d ? 1 : (Math.rint(g93Var.c) == 16.0d ? 0 : -1)) > 0) && (Math.rint(g93Var.d) < 65.0d)) ? new g93(rr5.o0(g93Var.b, g93Var.c, 70.0d)) : g93Var;
    }

    public static final f85 H(na4 na4Var, int i, long j, l66 l66Var, long j2, mb0 mb0Var, y64 y64Var, int i2, yp5 yp5Var) {
        List list;
        Object objC = l66Var.c(i);
        List list2 = (List) yp5Var.b(i);
        if (list2 != null) {
            list = list2;
        } else {
            List listD = na4Var.d(i);
            int size = listD.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((x75) listD.get(i3)).S(j));
            }
            yp5Var.i(i, arrayList);
            list = arrayList;
        }
        return new f85(i, i2, list, j2, objC, mb0Var, y64Var);
    }

    public static hl3 I() {
        hl3 hl3VarD = k75.H;
        if (hl3VarD == null) {
            gl3 gl3Var = new gl3("Rounded.ArrowDownward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            nb8 nb8Var = new nb8(-72057594037927936L);
            w86 w86Var = new w86();
            w86Var.j(11.0f, 5.0f);
            w86Var.n(11.17f);
            w86Var.i(-4.88f, -4.88f);
            w86Var.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
            w86Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
            w86Var.i(6.59f, 6.59f);
            w86Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
            w86Var.i(6.59f, -6.59f);
            w86Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
            w86Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
            w86Var.h(13.0f, 16.17f);
            w86Var.m(5.0f);
            w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
            w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
            w86Var.c();
            gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
            hl3VarD = gl3Var.d();
            k75.H = hl3VarD;
        }
        return F(hl3VarD, "arrow_downward");
    }

    public static hl3 J() {
        hl3 hl3VarD = rr5.F;
        if (hl3VarD == null) {
            gl3 gl3Var = new gl3("Rounded.ArrowUpward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            nb8 nb8Var = new nb8(-72057594037927936L);
            w86 w86Var = new w86();
            w86Var.j(13.0f, 19.0f);
            w86Var.m(7.83f);
            w86Var.i(4.88f, 4.88f);
            w86Var.e(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
            w86Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
            w86Var.i(-6.59f, -6.59f);
            w86Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
            w86Var.i(-6.6f, 6.58f);
            w86Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
            w86Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
            w86Var.h(11.0f, 7.83f);
            w86Var.m(19.0f);
            w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
            w86Var.l(1.0f, -0.45f, 1.0f, -1.0f);
            w86Var.c();
            gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
            hl3VarD = gl3Var.d();
            rr5.F = hl3VarD;
        }
        return F(hl3VarD, "arrow_upward");
    }

    public static String K(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z = false;
        String str = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = ((wc9) obj).a.g.o;
            if (tj5.j(str2)) {
                return "video/mp4";
            }
            if (tj5.g(str2)) {
                z = true;
            } else if (tj5.h(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        return z ? "audio/mp4" : str != null ? str : "application/mp4";
    }

    public static final hl3 L() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(13.26f, 3.0f);
        w86VarD.d(8.17f, 2.86f, 4.0f, 6.95f, 4.0f, 12.0f);
        w86VarD.h(2.21f, 12.0f);
        w86VarD.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
        w86VarD.i(2.79f, 2.8f);
        w86VarD.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        w86VarD.i(2.79f, -2.8f);
        w86VarD.e(0.31f, -0.31f, 0.09f, -0.85f, -0.36f, -0.85f);
        w86VarD.h(6.0f, 12.0f);
        w86VarD.e(0.0f, -3.9f, 3.18f, -7.05f, 7.1f, -7.0f);
        w86VarD.e(3.72f, 0.05f, 6.85f, 3.18f, 6.9f, 6.9f);
        w86VarD.e(0.05f, 3.91f, -3.1f, 7.1f, -7.0f, 7.1f);
        w86VarD.e(-1.61f, 0.0f, -3.1f, -0.55f, -4.28f, -1.48f);
        w86VarD.e(-0.4f, -0.31f, -0.96f, -0.28f, -1.32f, 0.08f);
        w86VarD.e(-0.42f, 0.42f, -0.39f, 1.13f, 0.08f, 1.49f);
        w86VarD.d(9.0f, 20.29f, 10.91f, 21.0f, 13.0f, 21.0f);
        w86VarD.e(5.05f, 0.0f, 9.14f, -4.17f, 9.0f, -9.26f);
        w86VarD.e(-0.13f, -4.69f, -4.05f, -8.61f, -8.74f, -8.74f);
        w86VarD.c();
        w86VarD.j(12.75f, 8.0f);
        w86VarD.e(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        w86VarD.n(3.68f);
        w86VarD.e(0.0f, 0.35f, 0.19f, 0.68f, 0.49f, 0.86f);
        w86VarD.i(3.12f, 1.85f);
        w86VarD.e(0.36f, 0.21f, 0.82f, 0.09f, 1.03f, -0.26f);
        w86VarD.e(0.21f, -0.36f, 0.09f, -0.82f, -0.26f, -1.03f);
        w86VarD.i(-2.88f, -1.71f);
        w86VarD.n(-3.4f);
        w86VarD.e(0.0f, -0.4f, -0.34f, -0.74f, -0.75f, -0.74f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static hl3 M() {
        hl3 hl3VarD = q42.Z;
        if (hl3VarD == null) {
            gl3 gl3Var = new gl3("Rounded.LibraryAddCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            nb8 nb8Var = new nb8(-72057594037927936L);
            w86 w86Var = new w86();
            w86Var.j(20.0f, 2.0f);
            w86Var.f(8.0f);
            w86Var.d(6.9f, 2.0f, 6.0f, 2.9f, 6.0f, 4.0f);
            w86Var.n(12.0f);
            w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            w86Var.g(12.0f);
            w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            w86Var.m(4.0f);
            w86Var.d(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
            u06.y(w86Var, 11.76f, 13.28f, 9.69f, 11.2f);
            w86Var.e(-0.38f, -0.39f, -0.38f, -1.01f, 0.0f, -1.4f);
            w86Var.i(0.0f, 0.0f);
            w86Var.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
            w86Var.i(1.36f, 1.37f);
            w86Var.i(4.42f, -4.46f);
            w86Var.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
            w86Var.i(0.0f, 0.0f);
            w86Var.e(0.38f, 0.39f, 0.38f, 1.01f, 0.0f, 1.4f);
            w86Var.i(-5.13f, 5.17f);
            w86Var.d(12.79f, 13.68f, 12.15f, 13.68f, 11.76f, 13.28f);
            u06.y(w86Var, 3.0f, 6.0f, 3.0f, 6.0f);
            w86Var.d(2.45f, 6.0f, 2.0f, 6.45f, 2.0f, 7.0f);
            w86Var.n(13.0f);
            w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            w86Var.g(13.0f);
            w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
            w86Var.n(0.0f);
            w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
            w86Var.f(5.0f);
            w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
            w86Var.m(7.0f);
            w86Var.d(4.0f, 6.45f, 3.55f, 6.0f, 3.0f, 6.0f);
            w86Var.c();
            gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
            hl3VarD = gl3Var.d();
            q42.Z = hl3VarD;
        }
        return F(hl3VarD, "library_add_check");
    }

    public static final hl3 N() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Restore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(13.25f, 3.0f);
        w86VarD.e(-5.09f, -0.14f, -9.26f, 3.94f, -9.26f, 9.0f);
        w86VarD.h(2.2f, 12.0f);
        w86VarD.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
        w86VarD.i(2.79f, 2.8f);
        w86VarD.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        w86VarD.i(2.79f, -2.8f);
        w86VarD.e(0.32f, -0.31f, 0.09f, -0.85f, -0.35f, -0.85f);
        w86VarD.g(-1.8f);
        w86VarD.e(0.0f, -3.9f, 3.18f, -7.05f, 7.1f, -7.0f);
        w86VarD.e(3.72f, 0.05f, 6.85f, 3.18f, 6.9f, 6.9f);
        w86VarD.e(0.05f, 3.91f, -3.1f, 7.1f, -7.0f, 7.1f);
        w86VarD.e(-1.61f, 0.0f, -3.1f, -0.55f, -4.28f, -1.48f);
        w86VarD.e(-0.4f, -0.31f, -0.96f, -0.28f, -1.32f, 0.08f);
        w86VarD.e(-0.42f, 0.43f, -0.39f, 1.13f, 0.08f, 1.5f);
        w86VarD.e(1.52f, 1.19f, 3.44f, 1.9f, 5.52f, 1.9f);
        w86VarD.e(5.05f, 0.0f, 9.14f, -4.17f, 9.0f, -9.26f);
        w86VarD.e(-0.13f, -4.69f, -4.05f, -8.61f, -8.74f, -8.74f);
        w86VarD.c();
        w86VarD.j(12.74f, 8.0f);
        w86VarD.e(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        w86VarD.n(3.68f);
        w86VarD.e(0.0f, 0.35f, 0.19f, 0.68f, 0.49f, 0.86f);
        w86VarD.i(3.12f, 1.85f);
        w86VarD.e(0.36f, 0.21f, 0.82f, 0.09f, 1.03f, -0.26f);
        w86VarD.e(0.21f, -0.36f, 0.09f, -0.82f, -0.26f, -1.03f);
        w86VarD.i(-2.88f, -1.71f);
        w86VarD.n(-3.4f);
        w86VarD.e(0.0f, -0.4f, -0.33f, -0.74f, -0.75f, -0.74f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static void O(String str, String str2) {
        if (P(4, str)) {
            Log.i(str, str2);
        }
    }

    public static boolean P(int i, String str) {
        return b <= i || Log.isLoggable(str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Q(ji5 ji5Var) {
        if (!(ji5Var instanceof bo5) && !(ji5Var instanceof zn5)) {
            if (ji5Var instanceof co5) {
                co5 co5Var = (co5) ji5Var;
                if (co5Var.a > 4294967295L || co5Var.b > 4294967295L) {
                    if (!(ji5Var instanceof w75)) {
                        return false;
                    }
                    int i = ((w75) ji5Var).d;
                    if (i != 1 && i != 23) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final ya4 R(v13 v13Var, h13 h13Var) {
        hv3 hv3Var = new hv3(v13Var, (byte) 1);
        eh9.U(1, h13Var);
        return new ya4(hv3Var, h13Var);
    }

    public static int S(int i) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i <= 0) {
            qi0.n(u06.l("x (", i, ") must be > 0"));
            return 0;
        }
        switch (js3.a[roundingMode.ordinal()]) {
            case 1:
                y32.r((i > 0) & (((i + (-1)) & i) == 0));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x029a, code lost:
    
        defpackage.qi0.n("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x029d, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010a, code lost:
    
        r25 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0110, code lost:
    
        if (r5 == r26.length()) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0116, code lost:
    
        if (r2 == '+') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0118, code lost:
    
        if (r2 == '-') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011a, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x011c, code lost:
    
        r2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0120, code lost:
    
        if (r5 == (r23 + r2)) goto L195;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0199 A[LOOP:7: B:106:0x0197->B:107:0x0199, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015c A[LOOP:5: B:95:0x015a->B:96:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long T(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        int iMin;
        int i7;
        int i8;
        int i9;
        int i10;
        double d;
        long jN0;
        char cCharAt;
        int i11;
        char cCharAt2;
        int i12;
        int i13;
        char cCharAt3;
        if (str.length() == 0) {
            qi0.n("The string is empty");
            return 0L;
        }
        char cCharAt4 = str.charAt(0);
        int i14 = 1;
        char c2 = '-';
        char c3 = '+';
        if (cCharAt4 != '+') {
            i2 = cCharAt4 != '-' ? 0 : 1;
            i = i2;
        } else {
            i = 0;
            i2 = 1;
        }
        if (str.length() <= i2) {
            qi0.n("No components");
            return 0L;
        }
        if (str.charAt(i2) != 'P') {
            qi0.n("");
            return 0L;
        }
        int i15 = i2 + 1;
        if (i15 == str.length()) {
            qi0.n("");
            return 0L;
        }
        int i16 = 0;
        xa2 xa2Var = null;
        long jP = 0;
        long j2 = 0;
        while (i15 < str.length()) {
            char cCharAt5 = str.charAt(i15);
            if (cCharAt5 != 'T') {
                yx4 yx4Var = yx4.c;
                int i17 = i14;
                char cCharAt6 = str.charAt(i15);
                if (cCharAt6 == c3) {
                    i3 = i15 + 1;
                } else {
                    if (cCharAt6 == c2) {
                        i3 = i15 + 1;
                        i4 = -1;
                        while (i3 < str.length() && str.charAt(i3) == '0') {
                            i3++;
                        }
                        j = 0;
                        while (true) {
                            if (i3 >= str.length()) {
                                char cCharAt7 = str.charAt(i3);
                                i5 = i15;
                                if ('0' <= cCharAt7 && cCharAt7 < ':') {
                                    i12 = cCharAt7 - '0';
                                    i13 = i;
                                    long j3 = yx4Var.a;
                                    if (j <= j3 && (j != j3 || i12 <= yx4Var.b)) {
                                        j = (j << 3) + (j << i17) + i12;
                                        i3++;
                                        i15 = i5;
                                        yx4Var = yx4Var;
                                        i = i13;
                                    }
                                }
                            } else {
                                i5 = i15;
                            }
                        }
                        int i18 = i13;
                        while (i3 < str.length() && '0' <= (cCharAt3 = str.charAt(i3)) && cCharAt3 < ':') {
                            i3++;
                        }
                        if (i3 != str.length()) {
                            if (i3 != i5 + ((cCharAt5 == '+' || cCharAt5 == '-') ? i17 : 0)) {
                                j = 4611686018427387903L;
                                long j4 = j;
                                char cCharAt8 = str.charAt(i3);
                                xa2 xa2Var2 = xa2.SECONDS;
                                if (cCharAt8 == '.') {
                                    int i19 = i3 + 1;
                                    int iMin2 = Math.min(i3 + 7, str.length());
                                    int i20 = 0;
                                    for (int i21 = i19; i21 < iMin2; i21++) {
                                        char cCharAt9 = str.charAt(i21);
                                        if ('0' > cCharAt9 || cCharAt9 >= ':') {
                                            for (i6 = 0; i6 < 6 - (i21 - i19); i6++) {
                                                i20 = (i20 << 1) + (i20 << 3);
                                            }
                                            iMin = Math.min(i21 + 9, str.length());
                                            i7 = i21;
                                            i8 = 0;
                                            while (true) {
                                                if (i7 >= iMin) {
                                                    i11 = iMin;
                                                    cCharAt2 = str.charAt(i7);
                                                    i9 = i7;
                                                    if ('0' <= cCharAt2 && cCharAt2 < ':') {
                                                        i8 = (cCharAt2 - '0') + (i8 << 3) + (i8 << 1);
                                                        i7 = i9 + 1;
                                                        iMin = i11;
                                                    }
                                                } else {
                                                    i9 = i7;
                                                }
                                            }
                                            for (i10 = 0; i10 < 9 - (i9 - i21); i10++) {
                                                i8 = (i8 << 1) + (i8 << 3);
                                            }
                                            i3 = i9;
                                            while (i3 < str.length() && '0' <= (cCharAt = str.charAt(i3)) && cCharAt < ':') {
                                                i3++;
                                            }
                                            if (i3 != i19 || i3 == str.length() || str.charAt(i3) != 'S') {
                                                qi0.n("");
                                                return 0L;
                                            }
                                            long j5 = (i20 * 1000000000) + i8;
                                            long j6 = i4;
                                            double d2 = j5;
                                            switch (xa2Var2.ordinal()) {
                                                case 0:
                                                    d = 1.0E-15d;
                                                    jN0 = k75.n0(d2 * d);
                                                    break;
                                                case 1:
                                                    d = 1.0E-12d;
                                                    jN0 = k75.n0(d2 * d);
                                                    break;
                                                case 2:
                                                    d = 1.0E-9d;
                                                    jN0 = k75.n0(d2 * d);
                                                    break;
                                                case 3:
                                                    d = 1.0E-6d;
                                                    jN0 = k75.n0(d2 * d);
                                                    break;
                                                case 4:
                                                    d = 6.0E-5d;
                                                    jN0 = k75.n0(d2 * d);
                                                    break;
                                                case 5:
                                                    d = 0.0036d;
                                                    jN0 = k75.n0(d2 * d);
                                                    break;
                                                case 6:
                                                    d = 0.0864d;
                                                    jN0 = k75.n0(d2 * d);
                                                    break;
                                                default:
                                                    ju1.n("Unknown unit: ", xa2Var2);
                                                    jN0 = 0;
                                                    break;
                                            }
                                            j2 = jN0 * j6;
                                        } else {
                                            i20 = (cCharAt9 - '0') + (i20 << 3) + (i20 << 1);
                                        }
                                    }
                                    while (i6 < 6 - (i21 - i19)) {
                                    }
                                    iMin = Math.min(i21 + 9, str.length());
                                    i7 = i21;
                                    i8 = 0;
                                    while (true) {
                                        if (i7 >= iMin) {
                                        }
                                        i8 = (cCharAt2 - '0') + (i8 << 3) + (i8 << 1);
                                        i7 = i9 + 1;
                                        iMin = i11;
                                    }
                                    while (i10 < 9 - (i9 - i21)) {
                                    }
                                    i3 = i9;
                                    while (i3 < str.length()) {
                                        i3++;
                                    }
                                    if (i3 != i19) {
                                    }
                                    qi0.n("");
                                    return 0L;
                                }
                                char cCharAt10 = str.charAt(i3);
                                xa2 xa2Var3 = xa2.DAYS;
                                if (cCharAt10 == 'D') {
                                    xa2Var2 = xa2Var3;
                                } else if (cCharAt10 == 'H') {
                                    xa2Var2 = xa2.HOURS;
                                } else if (cCharAt10 == 'M') {
                                    xa2Var2 = xa2.MINUTES;
                                } else if (cCharAt10 != 'S') {
                                    xa2Var2 = null;
                                }
                                if (xa2Var2 == null) {
                                    throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i3));
                                }
                                if (xa2Var != null && xa2Var.compareTo(xa2Var2) <= 0) {
                                    qi0.n("Unexpected order of duration components");
                                    return 0L;
                                }
                                if (xa2Var2 == xa2Var3) {
                                    if (i16 != 0) {
                                        qi0.n("");
                                        return 0L;
                                    }
                                    jP = t32.p(j4, xa2Var2) * i4;
                                } else {
                                    if (i16 == 0) {
                                        qi0.n("");
                                        return 0L;
                                    }
                                    long jO = o(jP, t32.p(j4, xa2Var2) * i4);
                                    if (jO == 9223372036854759646L) {
                                        qi0.n("");
                                        return 0L;
                                    }
                                    jP = jO;
                                }
                                i15 = i3 + 1;
                                xa2Var = xa2Var2;
                                i14 = i17;
                                i = i18;
                                c2 = '-';
                                c3 = '+';
                            }
                        }
                        qi0.n("");
                        return 0L;
                    }
                    i3 = i15;
                }
                i4 = i17;
                while (i3 < str.length()) {
                    i3++;
                }
                j = 0;
                while (true) {
                    if (i3 >= str.length()) {
                    }
                    j = (j << 3) + (j << i17) + i12;
                    i3++;
                    i15 = i5;
                    yx4Var = yx4Var;
                    i = i13;
                }
                int i182 = i13;
                while (i3 < str.length()) {
                    i3++;
                }
                if (i3 != str.length()) {
                }
                qi0.n("");
                return 0L;
            }
            if (i16 != 0 || (i15 = i15 + 1) == str.length()) {
                qi0.n("");
                return 0L;
            }
            i16 = i14;
        }
        int i22 = i;
        long jG = ta2.g(c0(jP, xa2.MILLISECONDS), c0(j2, xa2.NANOSECONDS));
        return (i22 == 0 || jG == ta2.i0) ? jG : ta2.l(jG);
    }

    public static int U(long j, long j2) {
        if (j2 <= 0) {
            return 0;
        }
        return (int) Math.round((j * 100.0d) / j2);
    }

    public static final void V(r78 r78Var, ps psVar, int i) {
        while (true) {
            int i2 = r78Var.v;
            if (i > i2 && i < r78Var.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            r78Var.L();
            if (r78Var.x(r78Var.v)) {
                psVar.i();
            }
            r78Var.i();
        }
    }

    public static final long W(lf1 lf1Var) {
        return ((k76) ((b33) lf1Var).k(i89.a)).n ? 6663208139845795840L : 2988270843911471104L;
    }

    public static final ri9 X(th6 th6Var, lf1 lf1Var) {
        boolean z;
        String string;
        ArrayList arrayList;
        String strConcat;
        Object next;
        th6Var.getClass();
        Context context = th6Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(70858942);
        bg6 bg6Var = (bg6) m52.n(yf6.d, b33Var).getValue();
        if (bg6Var == null) {
            b33Var.q(false);
            return null;
        }
        List list = bg6Var.d;
        ArrayList arrayList2 = bg6Var.e;
        String str = bg6Var.c;
        oi2 oi2Var = bg6Var.b;
        String str2 = bg6Var.a;
        fc5 fc5VarC = th6Var.c();
        if ((fc5VarC != null ? fc5VarC.a : null) != null) {
            fc5 fc5VarC2 = th6Var.c();
            if (!str2.equals(fc5VarC2 != null ? fc5VarC2.a : null)) {
                b33Var.q(false);
                return null;
            }
        }
        boolean zG = b33Var.g(bg6Var);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            boolean z2 = bg6Var.h;
            String string2 = context.getString(z2 ? R.string.playback_error_offline_title : R.string.playback_error_title);
            string2.getClass();
            if (bg6Var.h || oi2Var == oi2.X) {
                z = z2;
                string = context.getString(R.string.playback_error_offline);
                string.getClass();
            } else {
                z = z2;
                String lowerCase = i81.Q0(list, " ", null, null, null, 62).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String string3 = oi2Var == oi2.k0 ? context.getString(R.string.playback_error_age) : oi2Var == oi2.j0 ? context.getString(R.string.playback_error_no_audio) : (rp8.R(lowerCase, "403", false) || rp8.R(lowerCase, "sign in", false) || rp8.R(lowerCase, "login", false) || rp8.R(lowerCase, "age", false)) ? context.getString(R.string.playback_error_login) : (rp8.R(lowerCase, "job", false) && rp8.R(lowerCase, "cancel", false)) ? context.getString(R.string.playback_error_cancelled) : null;
                String strQ0 = i81.Q0(i81.m1(list, 3), "\n", null, null, null, 62);
                if (rp8.e0(strQ0)) {
                    strQ0 = null;
                }
                string = i81.Q0(rt.J0(new String[]{string3, strQ0}), "\n", null, null, null, 62);
                if (rp8.e0(string)) {
                    string = context.getString(R.string.playback_error_unknown);
                    string.getClass();
                }
            }
            String str3 = string;
            if (arrayList2.isEmpty()) {
                arrayList = arrayList2;
                strConcat = "";
            } else {
                arrayList = arrayList2;
                strConcat = "\n".concat(i81.Q0(arrayList, " < ", null, null, null, 62));
            }
            String strConcat2 = str.concat(strConcat);
            Iterator it = th6Var.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (tt3.o0(((fc5) next).a, str2)) {
                    break;
                }
            }
            fc5 fc5VarC3 = (fc5) next;
            if (fc5VarC3 == null) {
                fc5VarC3 = th6Var.c();
            }
            wc5 wc5Var = fc5VarC3 != null ? fc5VarC3.d : null;
            String strConcat3 = (fc5VarC3 == null || !n72.H(fc5VarC3)) ? "https://music.youtube.com/watch?v=".concat(str2) : context.getString(R.string.playback_device_file);
            strConcat3.getClass();
            StringBuilder sb = new StringBuilder("Auvalys playback report\n");
            sb.append("Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT).format(new Date(bg6Var.i)));
            sb.append("\nApp: 5.0.0 (500)\n");
            String[] strArr = Build.SUPPORTED_ABIS;
            strArr.getClass();
            sb.append("CPU: ".concat(rt.S0(strArr, null, null, null, null, 63)));
            sb.append('\n');
            sb.append("Android: " + Build.VERSION.RELEASE + " (SDK " + Build.VERSION.SDK_INT + ")");
            sb.append('\n');
            sb.append("Device: " + Build.MANUFACTURER + " " + Build.MODEL);
            sb.append('\n');
            sb.append("Song: " + ((Object) (wc5Var != null ? wc5Var.a : null)) + " - " + ((Object) (wc5Var != null ? wc5Var.b : null)) + " [" + str2 + "]");
            sb.append('\n');
            sb.append("Link: ".concat(strConcat3));
            sb.append('\n');
            String str4 = bg6Var.g;
            if (str4 == null) {
                str4 = "-";
            }
            sb.append("Client: ".concat(str4));
            sb.append('\n');
            sb.append("Kind: " + oi2Var);
            sb.append('\n');
            sb.append("Error: ".concat(str));
            sb.append('\n');
            sb.append("Causes: ".concat(i81.Q0(arrayList, " > ", null, null, null, 62)));
            sb.append("\n\n");
            sb.append(bg6Var.f);
            objP = new ri9(z, string2, str3, strConcat2, sb.toString());
            b33Var.k0(objP);
        }
        ri9 ri9Var = (ri9) objP;
        b33Var.q(false);
        return ri9Var;
    }

    public static final c32 Y(c32 c32Var, c32 c32Var2) {
        int iOrdinal = c32Var2.ordinal();
        c32 c32Var3 = c32.X;
        if (iOrdinal != 0) {
            c32 c32Var4 = c32.Z;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return c32Var4;
                }
                k91.d();
                return null;
            }
            int iOrdinal2 = c32Var.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    return c32.Y;
                }
                if (iOrdinal2 == 2) {
                    return c32Var4;
                }
                k91.d();
                return null;
            }
        }
        return c32Var3;
    }

    public static float Z(float f, float f2, float f3) {
        if (f < f2) {
            return -1.0f;
        }
        return (v62.A((f - f2) / (f3 - f2), 0.0f, 1.0f) * 0.95f) + 0.05f;
    }

    public static final void a(ll5 ll5Var, final xs xsVar, at atVar, mb0 mb0Var, int i, int i2, final ce1 ce1Var, lf1 lf1Var, final int i3, final int i4) {
        int i5;
        final ll5 ll5Var2;
        final at atVar2;
        final int i6;
        b33 b33Var;
        final int i7;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1303174015);
        int i8 = i4 & 1;
        if (i8 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (b33Var2.g(ll5Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= b33Var2.g(xsVar) ? 32 : 16;
        }
        int i9 = i4 & 4;
        if (i9 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= b33Var2.g(atVar) ? 256 : 128;
        }
        int i10 = i5 | 224256;
        if ((i3 & 1572864) == 0) {
            i10 |= b33Var2.i(ce1Var) ? 1048576 : 524288;
        }
        if (b33Var2.S(i10 & 1, (599187 & i10) != 599186)) {
            if (i8 != 0) {
                ll5Var = il5.b;
            }
            ll5 ll5Var3 = ll5Var;
            if (i9 != 0) {
                atVar = rw.e;
            }
            at atVar3 = atVar;
            mb0Var = t.s0;
            b(ll5Var3, xsVar, atVar3, u02.m0, ce1Var, b33Var2, 1572864 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128));
            i6 = Integer.MAX_VALUE;
            ll5Var2 = ll5Var3;
            atVar2 = atVar3;
            b33Var = b33Var2;
            i7 = Integer.MAX_VALUE;
        } else {
            b33Var2.V();
            ll5Var2 = ll5Var;
            atVar2 = atVar;
            i6 = i2;
            b33Var = b33Var2;
            i7 = i;
        }
        final mb0 mb0Var2 = mb0Var;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ot2
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o32.a(ll5Var2, xsVar, atVar2, mb0Var2, i7, i6, ce1Var, (lf1) obj, o42.t0(i3 | 1), i4);
                    return dj9.a;
                }
            };
        }
    }

    public static final int a0(xp5 xp5Var) {
        int iC;
        int i = xp5Var.b;
        int iC2 = xp5Var.c(0);
        while (xp5Var.b != 0 && xp5Var.c(0) == iC2) {
            xp5Var.g(0, xp5Var.d());
            xp5Var.f(xp5Var.b - 1);
            int i2 = xp5Var.b;
            int i3 = i2 >>> 1;
            int i4 = 0;
            while (i4 < i3) {
                int iC3 = xp5Var.c(i4);
                int i5 = (i4 + 1) * 2;
                int i6 = i5 - 1;
                int iC4 = xp5Var.c(i6);
                if (i5 >= i2 || (iC = xp5Var.c(i5)) <= iC4) {
                    if (iC4 > iC3) {
                        xp5Var.g(i4, iC4);
                        xp5Var.g(i6, iC3);
                        i4 = i6;
                    }
                } else if (iC > iC3) {
                    xp5Var.g(i4, iC);
                    xp5Var.g(i5, iC3);
                    i4 = i5;
                }
            }
        }
        return iC2;
    }

    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v21 */
    public static final void b(ll5 ll5Var, xs xsVar, at atVar, u02 u02Var, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        u02 u02Var2;
        ?? r4;
        Object obj;
        mb0 mb0Var = t.s0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1956591841);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(xsVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(atVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(mb0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.e(Integer.MAX_VALUE) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.e(Integer.MAX_VALUE) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            u02Var2 = u02Var;
            i2 |= b33Var.g(u02Var2) ? 1048576 : 524288;
        } else {
            u02Var2 = u02Var;
        }
        if ((i & 12582912) == 0) {
            i2 |= b33Var.i(ce1Var) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (b33Var.S(i3 & 1, (i3 & 4793491) != 4793490)) {
            int i4 = i3 & 3670016;
            boolean z = i4 == 1048576;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj2 = objP;
            if (z || objP == zh0Var) {
                u02Var2.getClass();
                rt2 rt2Var = new rt2();
                b33Var.k0(rt2Var);
                obj2 = rt2Var;
            }
            rt2 rt2Var2 = (rt2) obj2;
            int i5 = i3 >> 3;
            boolean zG = ((((i5 & 896) ^ 384) > 256 && b33Var.g(mb0Var)) || (i5 & 384) == 256) | ((((i5 & 14) ^ 6) > 4 && b33Var.g(xsVar)) || (i5 & 6) == 4) | ((((i5 & 112) ^ 48) > 32 && b33Var.g(atVar)) || (i5 & 48) == 32) | ((((i5 & 7168) ^ 3072) > 2048 && b33Var.e(Integer.MAX_VALUE)) || (i5 & 3072) == 2048) | ((((57344 & i5) ^ 24576) > 16384 && b33Var.e(Integer.MAX_VALUE)) || (i5 & 24576) == 16384) | b33Var.g(rt2Var2);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                tt2 tt2Var = new tt2(xsVar, atVar, xsVar.a(), new up1(), atVar.a(), rt2Var2);
                b33Var.k0(tt2Var);
                objP2 = tt2Var;
            }
            tt2 tt2Var2 = (tt2) objP2;
            boolean z2 = (i4 == 1048576) | ((i3 & 29360128) == 8388608) | ((i3 & 458752) == 131072);
            Object objP3 = b33Var.P();
            if (z2 || objP3 == zh0Var) {
                ArrayList arrayList = new ArrayList();
                r4 = 1;
                arrayList.add(new ce1(-1192950673, true, new xh2(ce1Var, true ? 1 : 0)));
                u02Var.getClass();
                b33Var.k0(arrayList);
                obj = arrayList;
            } else {
                r4 = 1;
                obj = objP3;
            }
            ce1 ce1Var2 = new ce1(1271844412, r4, new p93((List) obj, r4));
            boolean zG2 = b33Var.g(tt2Var2);
            Object objP4 = b33Var.P();
            Object obj3 = objP4;
            if (zG2 || objP4 == zh0Var) {
                ko5 ko5Var = new ko5(tt2Var2);
                b33Var.k0(ko5Var);
                obj3 = ko5Var;
            }
            b85 b85Var = (b85) obj3;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85Var);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            um2.p(0, ce1Var2, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(ll5Var, xsVar, atVar, u02Var, ce1Var, i, (byte) 4);
        }
    }

    public static final long b0(int i, xa2 xa2Var) {
        if (xa2Var.compareTo(xa2.SECONDS) > 0) {
            return c0(i, xa2Var);
        }
        return C(TimeUnit.NANOSECONDS.convert(i, xa2Var.X));
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(d76 d76Var, String str, ll5 ll5Var, qd qdVar, lj1 lj1Var, float f, lf1 lf1Var, int i, int i2) {
        int i3;
        qd qdVar2;
        int i4;
        lj1 lj1Var2;
        int i5;
        float f2;
        lj1 lj1Var3;
        float f3;
        zb7 zb7VarU;
        lj1 lj1Var4;
        float f4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1142754848);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var.g(d76Var) : b33Var.i(d76Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                qdVar2 = qdVar;
                i3 |= b33Var.g(qdVar2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    lj1Var2 = lj1Var;
                    i3 |= b33Var.g(lj1Var2) ? 16384 : 8192;
                }
                i5 = i2 & 32;
                if (i5 == 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        i3 |= b33Var.d(f2) ? 131072 : 65536;
                    }
                    if ((i2 & 64) == 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i3 |= b33Var.g(null) ? 1048576 : 524288;
                    }
                    if (b33Var.S(i3 & 1, (599187 & i3) == 599186)) {
                        b33Var.V();
                        lj1Var3 = lj1Var2;
                        f3 = f2;
                    } else {
                        qd qdVar3 = i6 != 0 ? t.n0 : qdVar2;
                        lj1 lj1Var5 = i4 != 0 ? kj1.b : lj1Var2;
                        if (i5 != 0) {
                            lj1Var4 = lj1Var5;
                            f4 = 1.0f;
                        } else {
                            lj1Var4 = lj1Var5;
                            f4 = f2;
                        }
                        ll5 ll5VarB = il5.b;
                        zh0 zh0Var = kf1.a;
                        if (str != null) {
                            b33Var.b0(1899222916);
                            boolean z = (i3 & 112) == 32;
                            Object objP = b33Var.P();
                            if (z || objP == zh0Var) {
                                objP = new k52(str, (byte) 8);
                                b33Var.k0(objP);
                            }
                            ll5VarB = nw7.b(ll5VarB, false, (h13) objP);
                            b33Var.q(false);
                        } else {
                            b33Var.b0(1899381698);
                            b33Var.q(false);
                        }
                        lj1 lj1Var6 = lj1Var4;
                        ll5 ll5VarP = y76.P(rr5.C(ll5Var.c(ll5VarB)), d76Var, qdVar3, lj1Var6, f4, null, 2);
                        Object objP2 = b33Var.P();
                        if (objP2 == zh0Var) {
                            objP2 = th.h;
                            b33Var.k0(objP2);
                        }
                        b85 b85Var = (b85) objP2;
                        int iHashCode = Long.hashCode(b33Var.U);
                        ll5 ll5VarB2 = bi1.B(b33Var, ll5VarP);
                        sb6 sb6VarM = b33Var.m();
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(p74.W0);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, t.O0, b85Var);
                        nl8.B(b33Var, t.N0, sb6VarM);
                        nl8.y(b33Var);
                        nl8.B(b33Var, t.M0, ll5VarB2);
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                        b33Var.q(true);
                        lj1Var3 = lj1Var6;
                        f3 = f4;
                        qdVar2 = qdVar3;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new ck3(d76Var, str, ll5Var, qdVar2, lj1Var3, f3, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 196608;
                f2 = f;
                if ((i2 & 64) == 0) {
                }
                if (b33Var.S(i3 & 1, (599187 & i3) == 599186)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            lj1Var2 = lj1Var;
            i5 = i2 & 32;
            if (i5 == 0) {
            }
            f2 = f;
            if ((i2 & 64) == 0) {
            }
            if (b33Var.S(i3 & 1, (599187 & i3) == 599186)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        qdVar2 = qdVar;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        lj1Var2 = lj1Var;
        i5 = i2 & 32;
        if (i5 == 0) {
        }
        f2 = f;
        if ((i2 & 64) == 0) {
        }
        if (b33Var.S(i3 & 1, (599187 & i3) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final long c0(long j, xa2 xa2Var) {
        TimeUnit timeUnit = xa2Var.X;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) <= j && j <= jConvert) {
            return C(timeUnit2.convert(j, timeUnit));
        }
        if (xa2Var.compareTo(xa2.MILLISECONDS) < 0) {
            return B(v62.C(TimeUnit.MILLISECONDS.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j);
        if (j < -9223372036854775807L) {
            j = -9223372036854775807L;
        }
        return B(t32.p(Math.abs(j), xa2Var) * jSignum);
    }

    public static final void d(lj3 lj3Var, ll5 ll5Var, lj1 lj1Var, lf1 lf1Var, int i, int i2) {
        nb0 nb0Var = t.n0;
        if ((i2 & 16) != 0) {
            lj1Var = kj1.b;
        }
        lj1 lj1Var2 = lj1Var;
        int i3 = (i2 & 128) != 0 ? 1 : 2;
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(lj3Var);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = eh9.d(lj3Var, i3);
            b33Var.k0(objP);
        }
        c((lc0) objP, null, ll5Var, nb0Var, lj1Var2, 1.0f, b33Var, (i & 112) | 8 | (i & 896) | (i & 7168) | (57344 & i) | (458752 & i) | (3670016 & i), 0);
    }

    public static final void d0(th6 th6Var, Context context, float f) {
        th6Var.getClass();
        context.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("value", v62.A(f, 0.0f, 1.0f));
        th6.r(th6Var, "auvalys.SYSTEM_VOLUME", bundle, null, 4);
    }

    public static p34 e(h13 h13Var) {
        t24 t24Var = u24.d;
        t24Var.getClass();
        a34 a34Var = new a34();
        c34 c34Var = t24Var.a;
        a34Var.a = c34Var.a;
        a34Var.b = c34Var.d;
        a34Var.c = c34Var.b;
        a34Var.d = c34Var.c;
        String str = c34Var.e;
        a34Var.e = c34Var.f;
        String str2 = c34Var.g;
        j21 j21Var = c34Var.i;
        boolean z = c34Var.h;
        ww6 ww6Var = t24Var.b;
        boolean z2 = c34Var.j;
        h13Var.b(a34Var);
        if (!str.equals("    ")) {
            qi0.n("Indent should not be specified when default printing mode is used");
            return null;
        }
        c34 c34Var2 = new c34(a34Var.a, a34Var.c, a34Var.d, a34Var.b, str, a34Var.e, str2, z, j21Var, z2);
        ww6Var.getClass();
        return new p34(c34Var2, ww6Var);
    }

    public static void e0(String str, String str2) {
        if (P(5, str)) {
            Log.w(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final h73 h73Var, ll5 ll5Var, k94 k94Var, x46 x46Var, at atVar, xs xsVar, tr2 tr2Var, boolean z, i46 i46Var, x94 x94Var, final h13 h13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        ll5 ll5Var2;
        k94 k94Var2;
        int i4;
        x46 x46Var2;
        at atVar2;
        int i5;
        xs xsVar2;
        int i6;
        int i7;
        b33 b33Var;
        final i46 i46Var2;
        final ll5 ll5Var3;
        final k94 k94Var3;
        final x46 x46Var3;
        final at atVar3;
        final xs xsVar3;
        final tr2 tr2Var2;
        final boolean z2;
        final x94 x94Var2;
        zb7 zb7VarU;
        k94 k94VarA;
        at atVar4;
        xs xsVar4;
        int i8;
        tr2 tr2Var3;
        i46 i46VarB;
        x94 x94Var3;
        boolean z3;
        ll5 ll5Var4;
        k94 k94Var4;
        at atVar5;
        int i9;
        boolean z4;
        x46 x46Var4;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1784484862);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(h73Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var2.g(ll5Var2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    k94Var2 = k94Var;
                    int i11 = b33Var2.g(k94Var2) ? 256 : 128;
                    i3 |= i11;
                } else {
                    k94Var2 = k94Var;
                }
                i3 |= i11;
            } else {
                k94Var2 = k94Var;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    x46Var2 = x46Var;
                    i3 |= b33Var2.g(x46Var2) ? 2048 : 1024;
                }
                int i12 = i3 | 24576;
                if ((i & 196608) == 0) {
                    if ((i2 & 32) == 0) {
                        atVar2 = atVar;
                        int i13 = b33Var2.g(atVar2) ? 131072 : 65536;
                        i12 |= i13;
                    } else {
                        atVar2 = atVar;
                    }
                    i12 |= i13;
                } else {
                    atVar2 = atVar;
                }
                i5 = i2 & 64;
                if (i5 == 0) {
                    if ((1572864 & i) == 0) {
                        xsVar2 = xsVar;
                        i12 |= b33Var2.g(xsVar2) ? 1048576 : 524288;
                    }
                    if ((i & 12582912) == 0) {
                        i12 |= 4194304;
                    }
                    int i14 = i12 | 100663296;
                    if ((i & 805306368) == 0) {
                        i14 = i12 | 369098752;
                    }
                    i6 = i14;
                    i7 = 6 | (!b33Var2.i(h13Var) ? 32 : 16);
                    if (b33Var2.S(i6 & 1, (i6 & 306783379) == 306783378 || (i7 & 19) != 18)) {
                        b33Var = b33Var2;
                        b33Var.V();
                        i46Var2 = i46Var;
                        ll5Var3 = ll5Var2;
                        k94Var3 = k94Var2;
                        x46Var3 = x46Var2;
                        atVar3 = atVar2;
                        xsVar3 = xsVar2;
                        tr2Var2 = tr2Var;
                        z2 = z;
                        x94Var2 = x94Var;
                    } else {
                        b33Var2.X();
                        int i15 = i & 1;
                        Object obj = kf1.a;
                        if (i15 == 0 || b33Var2.B()) {
                            ll5 ll5Var5 = i10 != 0 ? il5.b : ll5Var2;
                            if ((i2 & 4) != 0) {
                                k94VarA = m94.a(b33Var2);
                                i6 &= -897;
                            } else {
                                k94VarA = k94Var2;
                            }
                            x46 z46Var = i4 != 0 ? new z46(0.0f, 0.0f, 0.0f, 0.0f) : x46Var2;
                            if ((i2 & 32) != 0) {
                                atVar4 = rw.e;
                                i6 &= -458753;
                            } else {
                                atVar4 = atVar2;
                            }
                            xsVar4 = i5 != 0 ? rw.c : xsVar2;
                            jt1 jt1VarA = vf8.a(b33Var2);
                            boolean zG = b33Var2.g(jt1VarA);
                            Object objP = b33Var2.P();
                            if (zG || objP == obj) {
                                objP = new cw1(jt1VarA);
                                b33Var2.k0(objP);
                            }
                            i8 = i6 & (-1908408321);
                            tr2Var3 = (cw1) objP;
                            i46VarB = k46.b(b33Var2);
                            x94Var3 = nw1.Y;
                            z3 = true;
                            ll5Var4 = ll5Var5;
                            k94Var4 = k94VarA;
                            atVar5 = atVar4;
                            i9 = i7;
                            z4 = true;
                            x46Var4 = z46Var;
                        } else {
                            b33Var2.V();
                            if ((i2 & 4) != 0) {
                                i6 &= -897;
                            }
                            if ((i2 & 32) != 0) {
                                i6 &= -458753;
                            }
                            i8 = i6 & (-1908408321);
                            z3 = z;
                            i46VarB = i46Var;
                            x94Var3 = x94Var;
                            k94Var4 = k94Var2;
                            xsVar4 = xsVar2;
                            i9 = i7;
                            z4 = true;
                            x46Var4 = x46Var2;
                            atVar5 = atVar2;
                            tr2Var3 = tr2Var;
                            ll5Var4 = ll5Var2;
                        }
                        b33Var2.r();
                        int i16 = (i8 & 14) | ((i8 >> 15) & 112);
                        boolean z5 = (((((i16 & 14) ^ 6) <= 4 || !b33Var2.g(h73Var)) && (i16 & 6) != 4) ? false : z4) | (((((i16 & 112) ^ 48) > 32 && b33Var2.g(xsVar4)) || (i16 & 48) == 32) ? z4 : false);
                        Object objP2 = b33Var2.P();
                        if (z5 || objP2 == obj) {
                            objP2 = new k73(new cy1(h73Var, xsVar4, (byte) 19));
                            b33Var2.k0(objP2);
                        }
                        int i17 = i8 >> 3;
                        b33Var = b33Var2;
                        xs xsVar5 = xsVar4;
                        t32.b(ll5Var4, k94Var4, (k73) objP2, x46Var4, tr2Var3, z3, i46VarB, atVar5, xsVar5, x94Var3, h13Var, b33Var, (i17 & 29360128) | (i17 & 14) | 196608 | (i17 & 112) | (i8 & 7168) | (57344 & i8) | ((i8 << 12) & 1879048192), ((i8 >> 18) & 14) | 48 | ((i9 << 3) & 896));
                        ll5Var3 = ll5Var4;
                        k94Var3 = k94Var4;
                        x46Var3 = x46Var4;
                        tr2Var2 = tr2Var3;
                        z2 = z3;
                        i46Var2 = i46VarB;
                        atVar3 = atVar5;
                        xsVar3 = xsVar5;
                        x94Var2 = x94Var3;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: l84
                            @Override // defpackage.v13
                            public final Object l(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                int iT0 = o42.t0(i | 1);
                                o32.f(h73Var, ll5Var3, k94Var3, x46Var3, atVar3, xsVar3, tr2Var2, z2, i46Var2, x94Var2, h13Var, (lf1) obj2, iT0, i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i12 |= 1572864;
                xsVar2 = xsVar;
                if ((i & 12582912) == 0) {
                }
                int i142 = i12 | 100663296;
                if ((i & 805306368) == 0) {
                }
                i6 = i142;
                i7 = 6 | (!b33Var2.i(h13Var) ? 32 : 16);
                if (b33Var2.S(i6 & 1, (i6 & 306783379) == 306783378 || (i7 & 19) != 18)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            x46Var2 = x46Var;
            int i122 = i3 | 24576;
            if ((i & 196608) == 0) {
            }
            i5 = i2 & 64;
            if (i5 == 0) {
            }
            xsVar2 = xsVar;
            if ((i & 12582912) == 0) {
            }
            int i1422 = i122 | 100663296;
            if ((i & 805306368) == 0) {
            }
            i6 = i1422;
            i7 = 6 | (!b33Var2.i(h13Var) ? 32 : 16);
            if (b33Var2.S(i6 & 1, (i6 & 306783379) == 306783378 || (i7 & 19) != 18)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        if ((i & 384) != 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        x46Var2 = x46Var;
        int i1222 = i3 | 24576;
        if ((i & 196608) == 0) {
        }
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        xsVar2 = xsVar;
        if ((i & 12582912) == 0) {
        }
        int i14222 = i1222 | 100663296;
        if ((i & 805306368) == 0) {
        }
        i6 = i14222;
        i7 = 6 | (!b33Var2.i(h13Var) ? 32 : 16);
        if (b33Var2.S(i6 & 1, (i6 & 306783379) == 306783378 || (i7 & 19) != 18)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static void f0(String str, String str2, Throwable th) {
        if (P(5, str)) {
            Log.w(str, str2, th);
        }
    }

    public static final void g(th6 th6Var, lf1 lf1Var, int i) {
        th6Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-508703597);
        int i2 = (b33Var.i(th6Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            rf6.a.a(th6Var, b33Var, (i2 & 14) | 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq(th6Var, i, (byte) 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x047f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(th6 th6Var, ri9 ri9Var, ai6 ai6Var, ll5 ll5Var, lf1 lf1Var, int i) {
        String strH;
        float f;
        List list;
        float f2;
        o33 o33Var;
        fk7 fk7Var;
        th6 th6Var2;
        boolean z;
        Object objP;
        b33 b33Var;
        yg0 yg0Var;
        boolean zI;
        Object objP2;
        long j = ai6Var.b;
        th6Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-932607815);
        int i2 = (b33Var2.i(th6Var) ? 4 : 2) | i | (b33Var2.g(ri9Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? b33Var2.g(ai6Var) : b33Var2.i(ai6Var) ? 256 : 128;
        }
        if (b33Var2.S(i2 & 1, (i2 & 1171) != 1170)) {
            Context context = (Context) b33Var2.k(ch.b);
            k76 k76Var = (k76) b33Var2.k(i89.a);
            ll5 ll5VarF0 = rr5.f0(ll5Var, 16.0f);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var2, 54);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarF0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            e86 e86Var = di3.a;
            hl3 hl3VarG = wl1.g("error", "error");
            int i3 = i2;
            long j2 = k76Var.m;
            il5 il5Var = il5.b;
            fi3.a(hl3VarG, null, l68.m(il5Var, 48.0f), j2, b33Var2, 432, 0);
            d6.j(b33Var2, l68.h(il5Var, 12.0f));
            if (ri9Var.a) {
                b33Var2.b0(-1955180117);
                b33Var2.q(false);
                strH = ri9Var.b;
            } else {
                strH = um2.h(b33Var2, -1955179632, R.string.core_playback_failed, b33Var2, false);
            }
            rb2 rb2Var = i89.b;
            z69.b(strH, null, k76Var.m, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(rb2Var)).c, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 0, 130042);
            d6.j(b33Var2, l68.h(il5Var, 8.0f));
            z69.b(ri9Var.c, null, ai6Var.b, 0L, null, 0L, new k39(3), 0L, 2, false, 3, 0, ((dh9) b33Var2.k(rb2Var)).e, b33Var2, 0, 24960, 109562);
            b33 b33Var3 = b33Var2;
            List listR0 = rp8.r0(ri9Var.d, new char[]{'\n'});
            String str = (String) i81.L0(listR0);
            if (str == null) {
                str = "";
            }
            boolean zE0 = rp8.e0(str);
            o33 o33Var2 = aw2.Z;
            if (zE0) {
                f = 8.0f;
                list = listR0;
                f2 = 4.0f;
                o33Var = o33Var2;
                b33Var3.b0(-480267969);
                b33Var3.q(false);
            } else {
                fo0.C(4.0f, -480513985, b33Var3, b33Var3, il5Var);
                o33Var = o33Var2;
                f = 8.0f;
                f2 = 4.0f;
                list = listR0;
                z69.b(un9.j(R.string.core_error_code, new Object[]{str}, b33Var3), null, p81.c(j, 0.7f), 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, new b89(0L, hk8.h(11), null, o33Var2, 0L, null, 0, 0L, null, 16777181), b33Var3, 0, 0, 130042);
                b33Var3 = b33Var3;
                b33Var3.q(false);
            }
            String strL = zp8.L(i81.Q0(i81.F0(list, 1), " ", null, null, null, 62), " < ", " → ");
            if (rp8.e0(strL)) {
                b33Var3.b0(-479897953);
                b33Var3.q(false);
            } else {
                fo0.C(f2, -480151657, b33Var3, b33Var3, il5Var);
                b33 b33Var4 = b33Var3;
                z69.b(strL, null, p81.c(j, 0.7f), 0L, null, 0L, new k39(3), 0L, 2, false, 1, 0, new b89(0L, hk8.h(10), null, o33Var, 0L, null, 0, 0L, null, 16777181), b33Var4, 0, 24960, 109562);
                b33Var3 = b33Var4;
                b33Var3.q(false);
            }
            d6.j(b33Var3, l68.h(il5Var, 16.0f));
            el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.t0, b33Var3, 54);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, il5Var);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, el7VarA);
            nl8.B(b33Var3, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB2);
            fk7 fk7VarA = hk7.a(50);
            z46 z46Var = zg0.a;
            long j3 = k76Var.h;
            long j4 = k76Var.j;
            di7 di7Var = l91.u;
            long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
            long jD2 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
            rb2 rb2Var2 = j75.b;
            b91 b91Var = ((h75) b33Var3.k(rb2Var2)).a;
            yg0 yg0Var2 = b91Var.W;
            if (yg0Var2 == null) {
                fk7Var = fk7VarA;
                yg0Var2 = new yg0(f91.c(b91Var, 25), f91.c(b91Var, 9), p81.c(f91.c(b91Var, 17), 0.1f), p81.c(f91.c(b91Var, 18), 0.38f));
                b91Var.W = yg0Var2;
            } else {
                fk7Var = fk7VarA;
            }
            yg0 yg0VarA = yg0Var2.a(j3, j4, jD, jD2);
            ll5 ll5VarB3 = l68.b(il5Var, 48.0f, 1);
            if ((i3 & 14) != 4) {
                th6Var2 = th6Var;
                if (!b33Var3.i(th6Var2)) {
                    z = false;
                }
                objP = b33Var3.P();
                zh0 zh0Var = kf1.a;
                if (!z || objP == zh0Var) {
                    objP = new gr(th6Var2, (byte) 1);
                    b33Var3.k0(objP);
                }
                b33Var = b33Var3;
                eh9.g((f13) objP, ll5VarB3, false, fk7Var, yg0VarA, null, null, null, l80.k, b33Var, 805306416, 484);
                fk7 fk7VarB = hk7.b(f);
                rd0 rd0Var = new rd0(1.0f, new nb8(k76Var.g));
                long j5 = k76Var.e;
                long jD3 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                long jD4 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                long jD5 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                b91 b91Var2 = ((h75) b33Var.k(rb2Var2)).a;
                yg0Var = b91Var2.Y;
                if (yg0Var == null) {
                    yg0Var = new yg0(0L, f91.c(b91Var2, 18), 0L, p81.c(f91.c(b91Var2, 18), 0.38f));
                    b91Var2.Y = yg0Var;
                }
                yg0 yg0VarA2 = yg0Var.a(jD3, j5, jD4, jD5);
                float f3 = f;
                z46 z46Var2 = new z46(16.0f, f3, 16.0f, f3);
                zI = b33Var.i(context) | ((i3 & 112) != 32);
                objP2 = b33Var.P();
                if (!zI || objP2 == zh0Var) {
                    objP2 = new by1(context, ri9Var, (byte) 5);
                    b33Var.k0(objP2);
                }
                eh9.u((f13) objP2, null, false, fk7VarB, yg0VarA2, rd0Var, z46Var2, b33Var, 817889280);
                b33Var2 = b33Var;
                b33Var2.q(true);
                b33Var2.q(true);
            } else {
                th6Var2 = th6Var;
            }
            z = true;
            objP = b33Var3.P();
            zh0 zh0Var2 = kf1.a;
            if (!z) {
                objP = new gr(th6Var2, (byte) 1);
                b33Var3.k0(objP);
                b33Var = b33Var3;
                eh9.g((f13) objP, ll5VarB3, false, fk7Var, yg0VarA, null, null, null, l80.k, b33Var, 805306416, 484);
                fk7 fk7VarB2 = hk7.b(f);
                rd0 rd0Var2 = new rd0(1.0f, new nb8(k76Var.g));
                long j52 = k76Var.e;
                long jD32 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                long jD42 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                long jD52 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                b91 b91Var22 = ((h75) b33Var.k(rb2Var2)).a;
                yg0Var = b91Var22.Y;
                if (yg0Var == null) {
                }
                yg0 yg0VarA22 = yg0Var.a(jD32, j52, jD42, jD52);
                float f32 = f;
                z46 z46Var22 = new z46(16.0f, f32, 16.0f, f32);
                zI = b33Var.i(context) | ((i3 & 112) != 32);
                objP2 = b33Var.P();
                if (!zI) {
                    objP2 = new by1(context, ri9Var, (byte) 5);
                    b33Var.k0(objP2);
                    eh9.u((f13) objP2, null, false, fk7VarB2, yg0VarA22, rd0Var2, z46Var22, b33Var, 817889280);
                    b33Var2 = b33Var;
                    b33Var2.q(true);
                    b33Var2.q(true);
                }
            }
        } else {
            b33Var2.V();
        }
        zb7 zb7VarU = b33Var2.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 0, i, th6Var, ri9Var, ai6Var, ll5Var);
        }
    }

    public static final void i(hl3 hl3Var, String str, boolean z, ll5 ll5Var, String str2, f13 f13Var, lf1 lf1Var, int i, int i2) {
        String str3;
        int i3;
        String str4;
        String str5;
        long jW;
        boolean z2;
        aq5 aq5Var;
        int i4;
        il5 il5Var;
        String str6;
        b33 b33Var;
        ll5 ll5Var2;
        hl3Var.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1349354513);
        int i5 = i | (b33Var2.g(hl3Var) ? 4 : 2) | (b33Var2.g(str) ? 32 : 16) | (b33Var2.h(z) ? 256 : 128) | (b33Var2.g(ll5Var) ? 2048 : 1024);
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 = i5 | 24576;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i5 | (b33Var2.g(str3) ? 16384 : 8192);
        }
        int i7 = i3 | (b33Var2.i(f13Var) ? 131072 : 65536);
        if (b33Var2.S(i7 & 1, (i7 & 74899) != 74898)) {
            if (i6 != 0) {
                str3 = null;
            }
            k76 k76Var = (k76) b33Var2.k(i89.a);
            if (z) {
                b33Var2.b0(-350428841);
                b33Var2.q(false);
                str5 = str3;
                jW = k76Var.h;
            } else {
                str5 = str3;
                b33Var2.b0(-350428445);
                jW = W(b33Var2);
                b33Var2.q(false);
            }
            vm vmVarA = w58.a(jW, rw.h0(180, 0, null, 6), "capFill", b33Var2, 432, 8);
            vm vmVarA2 = w58.a(z ? k76Var.j : k76Var.e, rw.h0(180, 0, null, 6), "capInk", b33Var2, 432, 8);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var2 = (aq5) objP;
            il5 il5Var2 = il5.b;
            if (str5 == null) {
                b33Var2.b0(2021898692);
                zi7 zi7Var = new zi7(2);
                boolean z3 = (i7 & 458752) == 131072;
                Object objP2 = b33Var2.P();
                if (z3 || objP2 == zh0Var) {
                    objP2 = new m60(f13Var, (byte) 20);
                    b33Var2.k0(objP2);
                }
                ll5 ll5VarW0 = k75.w0(il5Var2, z, aq5Var2, null, true, zi7Var, (h13) objP2);
                b33Var2.q(false);
                aq5Var = aq5Var2;
                i4 = 2;
                il5Var = il5Var2;
                ll5Var2 = ll5VarW0;
                z2 = true;
                b33Var = b33Var2;
                str6 = str5;
            } else {
                b33Var2.b0(2022025110);
                z2 = true;
                aq5Var = aq5Var2;
                i4 = 2;
                il5Var = il5Var2;
                str6 = str5;
                b33Var = b33Var2;
                ll5 ll5VarY = eh9.Y(il5Var, aq5Var, null, false, null, new zi7(0), f13Var, 12);
                boolean z4 = (i7 & 57344) == 16384;
                Object objP3 = b33Var.P();
                if (z4 || objP3 == zh0Var) {
                    objP3 = new sj6(str6, (byte) 21);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarB = nw7.b(ll5VarY, false, (h13) objP3);
                b33Var.q(false);
                ll5Var2 = ll5VarB;
            }
            String str7 = str6;
            boolean z5 = z2;
            b33 b33Var3 = b33Var;
            ll5 ll5VarH0 = rr5.h0(bi1.h(rr5.B(k02.N(l68.h(ll5Var, 44.0f), aq5Var, 0.95f, 0.0f, b33Var, 432, 4), hk7.a), ((p81) vmVarA.getValue()).a, oz.z).c(ll5Var2), 14.0f, 0.0f, i4);
            el7 el7VarA = cl7.a(rw.g, t.t0, b33Var3, 54);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarH0);
            ff1.l.getClass();
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(p74.W0);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, t.O0, el7VarA);
            nl8.B(b33Var3, t.N0, sb6VarM);
            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var3);
            nl8.B(b33Var3, t.M0, ll5VarB2);
            fi3.a(hl3Var, null, l68.m(il5Var, 18.0f), ((p81) vmVarA2.getValue()).a, b33Var3, (i7 & 14) | 432, 0);
            d6.j(b33Var3, l68.o(il5Var, 7.0f));
            z69.b(str, null, ((p81) vmVarA2.getValue()).a, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var3.k(i89.b)).k, b33Var3, (i7 >> 3) & 14, 24960, 110586);
            b33Var2 = b33Var3;
            b33Var2.q(z5);
            str4 = str7;
        } else {
            b33Var2.V();
            str4 = str3;
        }
        zb7 zb7VarU = b33Var2.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l27(hl3Var, str, z, ll5Var, str4, f13Var, i, i2);
        }
    }

    public static final void j(int i, lf1 lf1Var, f13 f13Var, ll5 ll5Var, String str) {
        int i2;
        String str2;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1987723438);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((k76) b33Var.k(i89.a)).n;
            ll5 ll5VarO = l68.o(l68.h(rr5.j0(ll5Var, 0.0f, 6.0f, 0.0f, 0.0f, 13), 14.0f), 72.0f);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            str2 = str;
            ll5 ll5VarY = eh9.Y(ll5VarO, (aq5) objP, null, false, str2, new zi7(0), f13Var, 4);
            boolean z2 = (i2 & 14) == 4;
            Object objP2 = b33Var.P();
            if (z2 || objP2 == zh0Var) {
                objP2 = new sj6(str2, (byte) 20);
                b33Var.k0(objP2);
            }
            ll5 ll5VarB = nw7.b(ll5VarY, false, (h13) objP2);
            b85 b85VarC = de0.c(t.k0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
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
            nl8.B(b33Var, t.M0, ll5VarB2);
            de0.a(bi1.h(rr5.B(l68.n(il5.b, 36.0f, 5.0f), hk7.a), z ? 6695704708515889152L : 5565389497983565824L, oz.z), b33Var, 0);
            b33Var.q(true);
        } else {
            str2 = str;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) str2, f13Var, (Object) ll5Var, i, (byte) 19);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(final hl3 hl3Var, final String str, ll5 ll5Var, float f, boolean z, Boolean bool, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        ll5 ll5Var2;
        int i4;
        float f2;
        int i5;
        boolean z2;
        int i6;
        Boolean bool2;
        int i7;
        final ll5 ll5Var3;
        final float f3;
        final Boolean bool3;
        final boolean z3;
        zb7 zb7VarU;
        long jW;
        boolean z4;
        float f4;
        il5 il5Var;
        ll5 ll5VarY;
        hl3Var.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1122753741);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(hl3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(str) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var.g(ll5Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    f2 = f;
                    i3 |= b33Var.d(f2) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        z2 = z;
                        i3 |= b33Var.h(z2) ? 16384 : 8192;
                    }
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                        bool2 = bool;
                    } else {
                        bool2 = bool;
                        if ((i & 196608) == 0) {
                            i3 |= b33Var.g(bool2) ? 131072 : 65536;
                        }
                    }
                    if ((i & 1572864) == 0) {
                        i3 |= b33Var.i(f13Var) ? 1048576 : 524288;
                    }
                    i7 = i3;
                    if (b33Var.S(i7 & 1, (i7 & 599187) == 599186)) {
                        b33Var.V();
                        ll5Var3 = ll5Var2;
                        f3 = f2;
                        bool3 = bool2;
                        z3 = z2;
                    } else {
                        il5 il5Var2 = il5.b;
                        ll5 ll5Var4 = i8 != 0 ? il5Var2 : ll5Var2;
                        float f5 = i4 != 0 ? 36.0f : f2;
                        boolean z5 = i5 != 0 ? true : z2;
                        Boolean bool4 = i6 != 0 ? null : bool2;
                        k76 k76Var = (k76) b33Var.k(i89.a);
                        boolean zO0 = tt3.o0(bool4, Boolean.TRUE);
                        if (zO0) {
                            b33Var.b0(929563347);
                            b33Var.q(false);
                            jW = k76Var.h;
                        } else {
                            b33Var.b0(929563743);
                            jW = W(b33Var);
                            b33Var.q(false);
                        }
                        Boolean bool5 = bool4;
                        vm vmVarA = w58.a(jW, rw.h0(180, 0, null, 6), "roundFill", b33Var, 432, 8);
                        vm vmVarA2 = w58.a(zO0 ? k76Var.j : k76Var.e, rw.h0(180, 0, null, 6), "roundInk", b33Var, 432, 8);
                        Object objP = b33Var.P();
                        zh0 zh0Var = kf1.a;
                        if (objP == zh0Var) {
                            objP = fo0.h(b33Var);
                        }
                        aq5 aq5Var = (aq5) objP;
                        byte b2 = 19;
                        if (bool5 != null) {
                            b33Var.b0(-1248013867);
                            boolean zBooleanValue = bool5.booleanValue();
                            zi7 zi7Var = new zi7(2);
                            boolean z6 = (i7 & 3670016) == 1048576;
                            Object objP2 = b33Var.P();
                            if (z6 || objP2 == zh0Var) {
                                objP2 = new m60(f13Var, b2);
                                b33Var.k0(objP2);
                            }
                            ll5 ll5VarW0 = k75.w0(il5Var2, zBooleanValue, aq5Var, null, z5, zi7Var, (h13) objP2);
                            b33Var.q(false);
                            f4 = f5;
                            z4 = false;
                            ll5VarY = ll5VarW0;
                            il5Var = il5Var2;
                        } else {
                            b33Var.b0(-1247870864);
                            b33Var.q(false);
                            z4 = false;
                            f4 = f5;
                            il5Var = il5Var2;
                            ll5VarY = eh9.Y(il5Var, aq5Var, null, z5, null, new zi7(0), f13Var, 8);
                        }
                        boolean z7 = z5;
                        d72 d72Var = new d72(f4);
                        d72 d72Var2 = new d72(48.0f);
                        if (d72Var.compareTo(d72Var2) < 0) {
                            d72Var = d72Var2;
                        }
                        ll5 ll5VarC = l68.m(ll5Var4, d72Var.X).c(ll5VarY);
                        boolean z8 = (i7 & 112) == 32 ? true : z4;
                        Object objP3 = b33Var.P();
                        if (z8 || objP3 == zh0Var) {
                            objP3 = new sj6(str, b2);
                            b33Var.k0(objP3);
                        }
                        ll5 ll5VarB = nw7.b(ll5VarC, z4, (h13) objP3);
                        nb0 nb0Var = t.n0;
                        b85 b85VarC = de0.c(nb0Var, z4);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
                        ff1.l.getClass();
                        b33Var.e0();
                        boolean z9 = b33Var.T;
                        do3 do3Var = p74.W0;
                        if (z9) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var, ne1Var, b85VarC);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var, ne1Var2, sb6VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var, ne1Var3, numValueOf);
                        nl8.y(b33Var);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var, ne1Var4, ll5VarB2);
                        il5 il5Var3 = il5Var;
                        ll5 ll5VarN = k02.N(l68.m(il5Var3, f4), aq5Var, 0.88f, 0.0f, b33Var, 432, 4);
                        boolean z10 = (i7 & 57344) == 16384 ? true : z4;
                        Object objP4 = b33Var.P();
                        byte b3 = 14;
                        if (z10 || objP4 == zh0Var) {
                            objP4 = new x10(b3, z7);
                            b33Var.k0(objP4);
                        }
                        ll5 ll5VarH = bi1.h(rr5.B(yd5.C(ll5VarN, (h13) objP4), hk7.a), ((p81) vmVarA.getValue()).a, oz.z);
                        b85 b85VarC2 = de0.c(nb0Var, z4);
                        int iHashCode2 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM2 = b33Var.m();
                        ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var, b85VarC2);
                        nl8.B(b33Var, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                        nl8.B(b33Var, ne1Var4, ll5VarB3);
                        fi3.a(hl3Var, null, l68.m(il5Var3, d72.a(f4, 44.0f) >= 0 ? 22.0f : 20.0f), ((p81) vmVarA2.getValue()).a, b33Var, (i7 & 14) | 48, 0);
                        b33Var = b33Var;
                        b33Var.q(true);
                        b33Var.q(true);
                        f3 = f4;
                        ll5Var3 = ll5Var4;
                        z3 = z7;
                        bool3 = bool5;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: k27
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                o32.k(hl3Var, str, ll5Var3, f3, z3, bool3, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                z2 = z;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                if ((i & 1572864) == 0) {
                }
                i7 = i3;
                if (b33Var.S(i7 & 1, (i7 & 599187) == 599186)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            f2 = f;
            i5 = i2 & 16;
            if (i5 == 0) {
            }
            z2 = z;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            if ((i & 1572864) == 0) {
            }
            i7 = i3;
            if (b33Var.S(i7 & 1, (i7 & 599187) == 599186)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        f2 = f;
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        z2 = z;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        i7 = i3;
        if (b33Var.S(i7 & 1, (i7 & 599187) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void l(th6 th6Var, rc8 rc8Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1143866154);
        int i2 = i | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.i(rc8Var) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        byte b2 = 0;
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            u45 u45VarY0 = w02.y0(th6Var, rc8Var.e, null, null, null, b33Var2, 8 | (i2 & 14), 28);
            b33 b33Var3 = b33Var2;
            v45 v45Var = rc8Var.c;
            boolean zG = b33Var3.g(v45Var);
            Object objP = b33Var3.P();
            Object obj = kf1.a;
            if (zG || objP == obj) {
                objP = o98.b(new w78(u45VarY0, v45Var, b2));
                b33Var3.k0(objP);
            }
            pj8 pj8Var = (pj8) objP;
            l79 l79VarH = qp8.h(8, 6, 0, b33Var3);
            r02 r02Var = (r02) b33Var3.k(jg1.i);
            boolean zG2 = b33Var3.g(r02Var);
            Object objP2 = b33Var3.P();
            if (zG2 || objP2 == obj) {
                objP2 = new du8(r02Var.D0(10.0f));
                b33Var3.k0(objP2);
            }
            du8 du8Var = (du8) objP2;
            long j = ((k76) b33Var3.k(i89.a)).e;
            aw2 aw2Var = ((dh9) b33Var3.k(i89.b)).b.a.f;
            boolean zG3 = b33Var3.g(aw2Var);
            Object objP3 = b33Var3.P();
            if (zG3 || objP3 == obj) {
                objP3 = new b89(0L, hk8.h(15), ax2.k0, aw2Var, 0L, null, 0, hk8.g(18.75d), null, 16646105);
                b33Var3.k0(objP3);
            }
            b89 b89Var = (b89) objP3;
            ll5 ll5VarC = rr5.C(l68.h(rr5.j0(l68.f(il5.b, 1.0f), 0.0f, 14.0f, 0.0f, 0.0f, 13), 22.0f));
            Object objP4 = b33Var3.P();
            if (objP4 == obj) {
                objP4 = fo0.h(b33Var3);
            }
            ll5 ll5VarY = eh9.Y(ll5VarC, (aq5) objP4, null, false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarY);
            ff1.l.getClass();
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(p74.W0);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, t.O0, b85VarC);
            nl8.B(b33Var3, t.N0, sb6VarM);
            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var3);
            nl8.B(b33Var3, t.M0, ll5VarB);
            l6a.e(Integer.valueOf(((Number) pj8Var.getValue()).intValue()), null, rw.h0(160, 0, null, 6), "line", rw.Y(1044792522, new v01(v45Var, b89Var, u45VarY0, du8Var, j, l79VarH), b33Var3), b33Var3, 28032, 2);
            b33Var3.q(true);
            b33Var = b33Var3;
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((Object) th6Var, (Object) rc8Var, f13Var, i, (byte) 27);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final th6 th6Var, final f13 f13Var, final ll5 ll5Var, lf1 lf1Var, final int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(371366899);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        int i3 = i2;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            bq bqVarD = y76.D((Context) b33Var.k(ch.b));
            pj8 pj8VarV1 = bqVarD.e.v1(p25.l, b33Var, 0);
            fc5 fc5VarC = th6Var.c();
            if (!((Boolean) pj8VarV1.getValue()).booleanValue() || fc5VarC == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    zb7VarU.d = new v13() { // from class: v78
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = b2;
                            dj9 dj9Var = dj9.a;
                            int i4 = i;
                            ll5 ll5Var2 = ll5Var;
                            f13 f13Var2 = f13Var;
                            th6 th6Var2 = th6Var;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    o32.m(th6Var2, f13Var2, ll5Var2, lf1Var2, o42.t0(i4 | 1));
                                    break;
                                default:
                                    o32.m(th6Var2, f13Var2, ll5Var2, lf1Var2, o42.t0(i4 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            String str = fc5VarC.a;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = k35.i.w(bqVarD);
                b33Var.k0(objP);
            }
            k35 k35Var = (k35) objP;
            fj6 fj6Var = (fj6) b33Var.k(bo2.a);
            boolean z = fj6Var != null && ((Boolean) fj6Var.c.getValue()).booleanValue();
            boolean zG = b33Var.g(str) | b33Var.h(z);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = k35Var.n(fc5VarC, !z);
                b33Var.k0(objP2);
            }
            t45 t45Var = (t45) m52.m((js2) objP2, p45.a, b33Var, 48, 6).getValue();
            s45 s45Var = t45Var instanceof s45 ? (s45) t45Var : null;
            if (s45Var != null) {
                rc8 rc8Var = s45Var.a;
                if (!rc8Var.b.b() || rc8Var.c.g.length == 0 || !tt3.o0(rc8Var.a, str)) {
                    rc8Var = null;
                }
                boolean z2 = rc8Var != null;
                boolean zH = b33Var.h(z2);
                Object objP3 = b33Var.P();
                byte b3 = 3;
                if (zH || objP3 == zh0Var) {
                    objP3 = new ln1(b3, z2);
                    b33Var.k0(objP3);
                }
                mj7.e0((f13) objP3, b33Var);
                Object objP4 = b33Var.P();
                if (objP4 == zh0Var) {
                    objP4 = new fs7((byte) 25);
                    b33Var.k0(objP4);
                }
                mj7.R(dj9.a, (h13) objP4, b33Var);
                mj7.G(rc8Var != null, ll5Var, qf2.c(rw.h0(220, 0, null, 6), 0.0f, 2).a(qf2.b(rw.h0(220, 0, null, 6), 14)), qf2.d(rw.h0(160, 0, null, 6), 0.0f, 2).a(qf2.g(rw.h0(160, 0, null, 6), 14)), null, rw.Y(-1274581301, new rb1(rc8Var, z, th6Var, f13Var, (byte) 5), b33Var), b33Var, ((i3 >> 3) & 112) | 200064);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            final byte b4 = 1;
            zb7VarU2.d = new v13() { // from class: v78
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b32 = b4;
                    dj9 dj9Var = dj9.a;
                    int i4 = i;
                    ll5 ll5Var2 = ll5Var;
                    f13 f13Var2 = f13Var;
                    th6 th6Var2 = th6Var;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b32) {
                        case 0:
                            o32.m(th6Var2, f13Var2, ll5Var2, lf1Var2, o42.t0(i4 | 1));
                            break;
                        default:
                            o32.m(th6Var2, f13Var2, ll5Var2, lf1Var2, o42.t0(i4 | 1));
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    public static final void n(xp5 xp5Var, int i) {
        if (xp5Var.b == 0 || !(xp5Var.c(0) == i || xp5Var.c(xp5Var.b - 1) == i)) {
            int i2 = xp5Var.b;
            xp5Var.a(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int iC = xp5Var.c(i3);
                if (i <= iC) {
                    break;
                }
                xp5Var.g(i2, iC);
                i2 = i3;
            }
            xp5Var.g(i2, i);
        }
    }

    public static final long o(long j, long j2) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j2 == 4611686018427387903L || j2 == -4611686018427387903L) ? j2 : v62.C(j + j2, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j2 || j2 >= 4611686018427387903L) && (j2 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    public static final w23 p(w23 w23Var) {
        if (!(w23Var instanceof w23)) {
            w23Var = null;
        }
        if (w23Var != null) {
            return w23Var;
        }
        pf1.b("Inconsistent composition");
        ju1.j();
        return null;
    }

    public static IOException q(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        return new IOException(sb.toString(), iOException);
    }

    public static IOException r(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        return parentFile == null ? q(file, iOException) : parentFile.exists() ? parentFile.isFile() ? parentFile.canRead() ? parentFile.canWrite() ? q(file, iOException) : q(file, iOException) : parentFile.canWrite() ? q(file, iOException) : q(file, iOException) : parentFile.canRead() ? parentFile.canWrite() ? q(file, iOException) : q(file, iOException) : parentFile.canWrite() ? q(file, iOException) : q(file, iOException) : q(file, iOException);
    }

    public static final ArrayList s(int i, int i2, int i3) {
        int i4 = i - ((i2 - 1) * i3);
        int i5 = i4 / i2;
        int i6 = i4 % i2;
        ArrayList arrayList = new ArrayList(i2);
        int i7 = 0;
        while (i7 < i2) {
            arrayList.add(Integer.valueOf((i7 < i6 ? 1 : 0) + i5));
            i7++;
        }
        return arrayList;
    }

    public static int t(int i, int i2) {
        long j = i + i2;
        int i3 = (int) j;
        if (j == ((long) i3)) {
            return i3;
        }
        throw new ArithmeticException(wl1.l("overflow: checkedAdd(", i, ", ", i2, ")"));
    }

    public static final String u(u24 u24Var, tx7 tx7Var) {
        tx7Var.getClass();
        u24Var.getClass();
        for (Annotation annotation : tx7Var.getAnnotations()) {
            if (annotation instanceof b34) {
                return ((b34) annotation).discriminator();
            }
        }
        return u24Var.a.g;
    }

    public static Parcelable v(Parcelable parcelable, Parcelable.Creator creator) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList w(List list, Parcelable.Creator creator) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(v((Parcelable) list.get(i), creator));
        }
        return arrayList;
    }

    public static jo7 x(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            jo7 jo7Var = new jo7();
            new LinkedHashMap();
            jo7Var.a = new r81(he2.X);
            return jo7Var;
        }
        ClassLoader classLoader = jo7.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        a65 a65Var = new a65(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            a65Var.put(str, bundle.get(str));
        }
        a65 a65VarB = a65Var.b();
        jo7 jo7Var2 = new jo7();
        new LinkedHashMap();
        jo7Var2.a = new r81(a65VarB);
        return jo7Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0 A[LOOP:2: B:29:0x007d->B:40:0x00d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9 A[EDGE_INSN: B:48:0x00d9->B:41:0x00d9 BREAK  A[LOOP:2: B:29:0x007d->B:40:0x00d0], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final eq5 y(nu7 nu7Var, ArrayList arrayList, h13 h13Var, v13 v13Var, y13 y13Var) {
        nu7 nu7Var2;
        nu7 nu7Var3 = nu7Var;
        ArrayList arrayList2 = arrayList;
        h13 h13Var2 = h13Var;
        long j = nu7Var3.a.c;
        fu7 fu7Var = nu7Var3.b;
        long j2 = fu7Var.c;
        if (j == j2) {
            eq5 eq5Var = xx4.a;
            eq5 eq5Var2 = new eq5();
            eq5Var2.i(j, nu7Var3);
            return eq5Var2;
        }
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList2.get(i2);
            i2++;
            if (((Number) h13Var2.b(obj)).longValue() == j) {
                break;
            }
            i++;
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                i3 = -1;
                break;
            }
            Object obj2 = arrayList2.get(i4);
            i4++;
            if (((Number) h13Var2.b(obj2)).longValue() == j2) {
                break;
            }
            i3++;
        }
        if (i == -1 || i3 == -1) {
            eq5 eq5Var3 = xx4.a;
            eq5Var3.getClass();
            return eq5Var3;
        }
        int iMin = Math.min(i, i3);
        int iMax = Math.max(i, i3);
        boolean z = i > i3;
        eq5 eq5Var4 = xx4.a;
        eq5 eq5Var5 = new eq5();
        if (iMin <= iMax) {
            while (true) {
                Object obj3 = arrayList2.get(iMin);
                long jLongValue = ((Number) h13Var2.b(obj3)).longValue();
                if (jLongValue != j) {
                    if (jLongValue != j2) {
                        nu7Var2 = (nu7) v13Var.l(obj3, Boolean.valueOf(z));
                        if (nu7Var2 != null) {
                            eq5Var5.i(jLongValue, nu7Var2);
                        }
                        if (iMin != iMax) {
                            break;
                        }
                        iMin++;
                        nu7Var3 = nu7Var;
                        arrayList2 = arrayList;
                        h13Var2 = h13Var;
                    } else {
                        nu7Var2 = (nu7) y13Var.j(obj3, Boolean.FALSE, Integer.valueOf(fu7Var.b), Boolean.valueOf(z));
                    }
                } else {
                    nu7Var2 = (nu7) y13Var.j(obj3, Boolean.TRUE, Integer.valueOf(nu7Var3.a.b), Boolean.valueOf(z));
                }
                if (nu7Var2 != null) {
                }
                if (iMin != iMax) {
                }
            }
        }
        return eq5Var5;
    }

    public static void z(String str, String str2) {
        if (P(3, str)) {
            Log.d(str, str2);
        }
    }
}
