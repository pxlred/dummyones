package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Process;
import android.text.Spanned;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class w22 {
    public static hl3 a = null;
    public static hl3 b = null;
    public static hl3 c = null;
    public static hl3 d = null;
    public static hl3 e = null;
    public static hl3 f = null;
    public static volatile String g = "";
    public static volatile ta7 h;
    public static hl3 i;
    public static hl3 j;

    public static final hl3 A() {
        hl3 hl3Var = f;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Mic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 14.0f);
        w86VarD.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        w86VarD.h(15.0f, 5.0f);
        w86VarD.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        w86VarD.k(9.0f, 3.34f, 9.0f, 5.0f);
        w86VarD.n(6.0f);
        w86VarD.e(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        w86VarD.c();
        w86VarD.j(17.91f, 11.0f);
        w86VarD.e(-0.49f, 0.0f, -0.9f, 0.36f, -0.98f, 0.85f);
        w86VarD.d(16.52f, 14.2f, 14.47f, 16.0f, 12.0f, 16.0f);
        w86VarD.l(-4.52f, -1.8f, -4.93f, -4.15f);
        w86VarD.e(-0.08f, -0.49f, -0.49f, -0.85f, -0.98f, -0.85f);
        w86VarD.e(-0.61f, 0.0f, -1.09f, 0.54f, -1.0f, 1.14f);
        w86VarD.e(0.49f, 3.0f, 2.89f, 5.35f, 5.91f, 5.78f);
        w86VarD.h(11.0f, 20.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-2.08f);
        w86VarD.e(3.02f, -0.43f, 5.42f, -2.78f, 5.91f, -5.78f);
        w86VarD.e(0.1f, -0.6f, -0.39f, -1.14f, -1.0f, -1.14f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        f = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 B() {
        hl3 hl3Var = i;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Save", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(17.59f, 3.59f);
        w86VarD.e(-0.38f, -0.38f, -0.89f, -0.59f, -1.42f, -0.59f);
        w86VarD.h(5.0f, 3.0f);
        w86VarD.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.n(14.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.g(14.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.h(21.0f, 7.83f);
        w86VarD.e(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        w86VarD.i(-2.82f, -2.83f);
        w86VarD.c();
        w86VarD.j(12.0f, 19.0f);
        w86VarD.e(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        w86VarD.l(1.34f, -3.0f, 3.0f, -3.0f);
        w86VarD.l(3.0f, 1.34f, 3.0f, 3.0f);
        w86VarD.l(-1.34f, 3.0f, -3.0f, 3.0f);
        u06.y(w86VarD, 13.0f, 9.0f, 7.0f, 9.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        w86VarD.l(0.9f, -2.0f, 2.0f, -2.0f);
        w86VarD.g(6.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        w86VarD.l(-0.9f, 2.0f, -2.0f, 2.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        i = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 C() {
        hl3 hl3Var = j;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.SettingsSuggest", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(18.04f, 7.99f, -0.63f, -1.4f);
        w86VarE.i(-1.4f, -0.63f);
        w86VarE.e(-0.39f, -0.18f, -0.39f, -0.73f, 0.0f, -0.91f);
        w86VarE.i(1.4f, -0.63f);
        w86VarE.i(0.63f, -1.4f);
        w86VarE.e(0.18f, -0.39f, 0.73f, -0.39f, 0.91f, 0.0f);
        w86VarE.i(0.63f, 1.4f);
        w86VarE.i(1.4f, 0.63f);
        w86VarE.e(0.39f, 0.18f, 0.39f, 0.73f, 0.0f, 0.91f);
        w86VarE.i(-1.4f, 0.63f);
        w86VarE.i(-0.63f, 1.4f);
        w86VarE.d(18.78f, 8.38f, 18.22f, 8.38f, 18.04f, 7.99f);
        u06.y(w86VarE, 21.28f, 12.72f, 20.96f, 12.0f);
        w86VarE.e(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        w86VarE.i(-0.32f, 0.72f);
        w86VarE.h(19.0f, 13.04f);
        w86VarE.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        w86VarE.i(0.72f, 0.32f);
        w86VarE.h(20.04f, 15.0f);
        w86VarE.e(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        w86VarE.i(0.32f, -0.72f);
        w86VarE.h(22.0f, 13.96f);
        w86VarE.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        w86VarE.h(21.28f, 12.72f);
        w86VarE.c();
        w86VarE.j(16.24f, 14.37f);
        w86VarE.i(1.23f, 0.93f);
        w86VarE.e(0.4f, 0.3f, 0.51f, 0.86f, 0.26f, 1.3f);
        w86VarE.i(-1.62f, 2.8f);
        w86VarE.e(-0.25f, 0.44f, -0.79f, 0.62f, -1.25f, 0.42f);
        w86VarE.i(-1.43f, -0.6f);
        w86VarE.e(-0.2f, 0.13f, -0.42f, 0.26f, -0.64f, 0.37f);
        w86VarE.i(-0.19f, 1.54f);
        w86VarE.e(-0.06f, 0.5f, -0.49f, 0.88f, -0.99f, 0.88f);
        w86VarE.f(8.38f);
        w86VarE.e(-0.5f, 0.0f, -0.93f, -0.38f, -0.99f, -0.88f);
        w86VarE.h(7.2f, 19.59f);
        w86VarE.e(-0.22f, -0.11f, -0.43f, -0.23f, -0.64f, -0.37f);
        w86VarE.i(-1.43f, 0.6f);
        w86VarE.e(-0.46f, 0.2f, -1.0f, 0.02f, -1.25f, -0.42f);
        w86VarE.i(-1.62f, -2.8f);
        w86VarE.e(-0.25f, -0.44f, -0.14f, -0.99f, 0.26f, -1.3f);
        w86VarE.i(1.23f, -0.93f);
        w86VarE.d(3.75f, 14.25f, 3.75f, 14.12f, 3.75f, 14.0f);
        w86VarE.l(0.0f, -0.25f, 0.01f, -0.37f);
        w86VarE.h(2.53f, 12.7f);
        w86VarE.e(-0.4f, -0.3f, -0.51f, -0.86f, -0.26f, -1.3f);
        w86VarE.i(1.62f, -2.8f);
        w86VarE.e(0.25f, -0.44f, 0.79f, -0.62f, 1.25f, -0.42f);
        w86VarE.i(1.43f, 0.6f);
        w86VarE.e(0.2f, -0.13f, 0.42f, -0.26f, 0.64f, -0.37f);
        w86VarE.i(0.19f, -1.54f);
        w86VarE.d(7.45f, 6.38f, 7.88f, 6.0f, 8.38f, 6.0f);
        w86VarE.g(3.23f);
        w86VarE.e(0.5f, 0.0f, 0.93f, 0.38f, 0.99f, 0.88f);
        w86VarE.i(0.19f, 1.54f);
        w86VarE.e(0.22f, 0.11f, 0.43f, 0.23f, 0.64f, 0.37f);
        w86VarE.i(1.43f, -0.6f);
        w86VarE.e(0.46f, -0.2f, 1.0f, -0.02f, 1.25f, 0.42f);
        w86VarE.i(1.62f, 2.8f);
        w86VarE.e(0.25f, 0.44f, 0.14f, 0.99f, -0.26f, 1.3f);
        w86VarE.i(-1.23f, 0.93f);
        w86VarE.e(0.01f, 0.12f, 0.01f, 0.24f, 0.01f, 0.37f);
        w86VarE.k(16.25f, 14.25f, 16.24f, 14.37f);
        w86VarE.c();
        w86VarE.j(13.0f, 14.0f);
        w86VarE.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        w86VarE.l(-3.0f, 1.34f, -3.0f, 3.0f);
        w86VarE.l(1.34f, 3.0f, 3.0f, 3.0f);
        w86VarE.k(13.0f, 15.66f, 13.0f, 14.0f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        j = hl3VarD;
        return hl3VarD;
    }

    public static final boolean D(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static tl3 E(Object obj) {
        return new tl3(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:20:0x0040, B:31:0x0077, B:33:0x007f, B:35:0x008b, B:37:0x0097, B:28:0x0060), top: B:69:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f8 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:54:0x00e0, B:56:0x00e8, B:58:0x00ec, B:60:0x00f8, B:62:0x0104, B:50:0x00bb), top: B:69:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object F(bu8 bu8Var, fn5 fn5Var, yy2 yy2Var, jn6 jn6Var, t90 t90Var) {
        bv7 bv7Var;
        bu8 bu8Var2;
        vc7 vc7Var;
        int size;
        ou7 ou7Var = s57.u0;
        if (t90Var instanceof bv7) {
            bv7Var = (bv7) t90Var;
            int i2 = bv7Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bv7Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                bv7Var = new bv7(t90Var);
            }
        }
        Object objX = bv7Var.k0;
        int i3 = bv7Var.l0;
        byte b2 = 0;
        byte b3 = 1;
        try {
            try {
                if (i3 == 0) {
                    x32.R(objX);
                    rn6 rn6Var = (rn6) jn6Var.a.get(0);
                    int i4 = jn6Var.e & 1;
                    jm1 jm1Var = jm1.X;
                    if (i4 == 0) {
                        int i5 = yy2Var.Y;
                        ou7 ou7Var2 = i5 != 1 ? i5 != 2 ? s57.w0 : s57.v0 : ou7Var;
                        if (fn5Var.c(rn6Var.c, ou7Var2, i5)) {
                            vc7 vc7Var2 = new vc7();
                            vc7Var2.X = !ou7Var2.equals(ou7Var);
                            long j2 = rn6Var.a;
                            zu7 zu7Var = new zu7(fn5Var, ou7Var2, vc7Var2, b2);
                            bv7Var.h0 = bu8Var;
                            bv7Var.i0 = fn5Var;
                            bv7Var.j0 = vc7Var2;
                            bv7Var.l0 = 2;
                            objX = kz7.X(bu8Var, j2, zu7Var, bv7Var);
                            if (objX != jm1Var) {
                                bu8Var2 = bu8Var;
                                vc7Var = vc7Var2;
                                if (((Boolean) objX).booleanValue()) {
                                    List list = bu8Var2.i0.x0.a;
                                    size = list.size();
                                    while (i < size) {
                                    }
                                }
                                fn5Var.b();
                            }
                            return jm1Var;
                        }
                    } else if (fn5Var.e(rn6Var.c)) {
                        rn6Var.a();
                        long j3 = rn6Var.a;
                        gs7 gs7Var = new gs7(fn5Var, b3);
                        bv7Var.h0 = bu8Var;
                        bv7Var.i0 = fn5Var;
                        bv7Var.l0 = 1;
                        objX = kz7.X(bu8Var, j3, gs7Var, bv7Var);
                        if (objX == jm1Var) {
                            return jm1Var;
                        }
                        if (((Boolean) objX).booleanValue()) {
                        }
                    }
                } else if (i3 == 1) {
                    fn5Var = bv7Var.i0;
                    bu8Var = bv7Var.h0;
                    x32.R(objX);
                    if (((Boolean) objX).booleanValue()) {
                        List list2 = bu8Var.i0.x0.a;
                        int size2 = list2.size();
                        while (b2 < size2) {
                            rn6 rn6Var2 = (rn6) list2.get(b2);
                            if (s22.r(rn6Var2)) {
                                rn6Var2.a();
                            }
                            b2++;
                        }
                    }
                } else {
                    if (i3 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vc7Var = bv7Var.j0;
                    fn5Var = bv7Var.i0;
                    bu8Var2 = bv7Var.h0;
                    x32.R(objX);
                    if (((Boolean) objX).booleanValue() && vc7Var.X) {
                        List list3 = bu8Var2.i0.x0.a;
                        size = list3.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            rn6 rn6Var3 = (rn6) list3.get(i6);
                            if (s22.r(rn6Var3)) {
                                rn6Var3.a();
                            }
                        }
                    }
                    fn5Var.b();
                }
                return dj9.a;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List G(r78 r78Var, int i2, r78 r78Var2, boolean z, boolean z2, boolean z3) {
        ge2 ge2Var;
        boolean z4;
        int i3;
        int i4;
        int iT = r78Var.t(i2);
        int i5 = i2 + iT;
        int iF = r78Var.f(r78Var.q(i2), r78Var.b);
        int iF2 = r78Var.f(r78Var.q(i5), r78Var.b);
        int i6 = iF2 - iF;
        boolean z5 = i2 >= 0 && (r78Var.b[(r78Var.q(i2) * 5) + 1] & 201326592) != 0;
        r78Var2.v(iT);
        r78Var2.w(i6, r78Var2.t);
        if (r78Var.g < i5) {
            r78Var.A(i5);
        }
        if (r78Var.k < iF2) {
            r78Var.B(iF2, i5);
        }
        int[] iArr = r78Var2.b;
        int i7 = r78Var2.t;
        int i8 = i7 * 5;
        rt.x0(i8, i2 * 5, i5 * 5, r78Var.b, iArr);
        Object[] objArr = r78Var2.c;
        int i9 = r78Var2.i;
        System.arraycopy(r78Var.c, iF, objArr, i9, i6);
        int i10 = r78Var2.v;
        iArr[i8 + 2] = i10;
        int i11 = i7 - i2;
        int i12 = i7 + iT;
        int iF3 = i9 - r78Var2.f(i7, iArr);
        int i13 = r78Var2.m;
        int i14 = r78Var2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i15 = i13;
        int i16 = i7;
        while (i16 < i12) {
            if (i16 != i7) {
                int i17 = (i16 * 5) + 2;
                iArr[i17] = iArr[i17] + i11;
            }
            int[] iArr2 = iArr;
            int iF4 = r78Var2.f(i16, iArr) + iF3;
            if (i15 < i16) {
                i3 = i7;
                i4 = 0;
            } else {
                i3 = i7;
                i4 = r78Var2.k;
            }
            iArr2[(i16 * 5) + 4] = r78.h(iF4, i4, i14, length);
            if (i16 == i15) {
                i15++;
            }
            i16++;
            i7 = i3;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        r78Var2.m = i15;
        int iB = q78.b(r78Var.d, i2, r78Var.o());
        int iB2 = q78.b(r78Var.d, i5, r78Var.o());
        if (iB < iB2) {
            ArrayList arrayList = r78Var.d;
            ArrayList arrayList2 = new ArrayList(iB2 - iB);
            for (int i18 = iB; i18 < iB2; i18++) {
                w23 w23Var = (w23) arrayList.get(i18);
                w23Var.a += i11;
                arrayList2.add(w23Var);
            }
            r78Var2.d.addAll(q78.b(r78Var2.d, r78Var2.t, r78Var2.o()), arrayList2);
            arrayList.subList(iB, iB2).clear();
            ge2Var = arrayList2;
        } else {
            ge2Var = ge2.X;
        }
        if (!ge2Var.isEmpty()) {
            HashMap map = r78Var.e;
            HashMap map2 = r78Var2.e;
            if (map != null && map2 != null) {
                int size = ge2Var.size();
                for (int i19 = 0; i19 < size; i19++) {
                }
            }
        }
        int i20 = r78Var2.v;
        r78Var2.N(i10);
        int iD = r78Var.D(i2, r78Var.b);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iD >= 0;
            if (z7) {
                r78Var.O();
                r78Var.a(iD - r78Var.t);
                r78Var.O();
            }
            r78Var.a(i2 - r78Var.t);
            boolean zG = r78Var.G();
            if (z7) {
                r78Var.L();
                r78Var.i();
                r78Var.L();
                r78Var.i();
            }
            z4 = zG;
        } else {
            boolean zH = r78Var.H(i2, iT);
            r78Var.I(iF, i6, i2 - 1);
            z4 = zH;
        }
        if (z4) {
            pf1.a("Unexpectedly removed anchors");
        }
        int i21 = r78Var2.o;
        int i22 = iArr3[i8 + 1];
        r78Var2.o = i21 + ((1073741824 & i22) != 0 ? 1 : i22 & 67108863);
        if (z2) {
            r78Var2.t = i12;
            r78Var2.i = i9 + i6;
        }
        if (z6) {
            r78Var2.S(i10);
        }
        return ge2Var;
    }

    public static final String H(int i2) {
        if (i2 == -3) {
            return "TRANSLUCENT";
        }
        if (i2 == -2) {
            return "TRANSPARENT";
        }
        if (i2 == -1) {
            return "OPAQUE";
        }
        if (i2 == 0) {
            return "UNKNOWN";
        }
        if (i2 == 16) {
            return "NV16";
        }
        if (i2 == 17) {
            return "NV21";
        }
        if (i2 == 256) {
            return "JPEG";
        }
        if (i2 == 257) {
            return "DEPTH_POINT_CLOUD";
        }
        if (i2 == 4098) {
            return "RAW_DEPTH";
        }
        if (i2 == 4099) {
            return "RAW_DEPTH10";
        }
        if (i2 == 4101) {
            return "JPEG_R";
        }
        if (i2 == 4102) {
            return "HEIC_ULTRAHDR";
        }
        switch (i2) {
            case 4:
                return "RGB_565";
            case 20:
                return "YUY2";
            case 538982489:
                return "Y8";
            case 540422489:
                return "Y16";
            case 842094169:
                return "YV12";
            case 1144402265:
                return "DEPTH16";
            case 1212500294:
                return "HEIC";
            case 1768253795:
                return "DEPTH_JPEG";
            default:
                switch (i2) {
                    case 32:
                        return "RAW_SENSOR";
                    case 33:
                        return "BLOB";
                    case 34:
                        return "PRIVATE";
                    case 35:
                        return "YUV_420_888";
                    case 36:
                        return "RAW_PRIVATE";
                    case 37:
                        return "RAW10";
                    case 38:
                        return "RAW12";
                    case 39:
                        return "YUV_422_888";
                    case 40:
                        return "YUV_444_888";
                    case 41:
                        return "FLEX_RGB_888";
                    case 42:
                        return "FLEX_RGBA_8888";
                    default:
                        switch (i2) {
                            case 48:
                                return "D_16";
                            case 49:
                                return "D_24";
                            case 50:
                                return "DS_24UI8";
                            case 51:
                                return "D_FP32";
                            case 52:
                                return "DS_FP32UI8";
                            case 53:
                                return "S_UI8";
                            case 54:
                                return "YCBCR_P010";
                            case 55:
                                return "HSV_888";
                            case 56:
                                return "R_8";
                            case 57:
                                return "R_16";
                            case 58:
                                return "RG_1616";
                            case 59:
                                return "RGBA_10101010";
                            case 60:
                                return "YCBCR_P210";
                            default:
                                y76.q(16);
                                String string = Integer.toString(i2, 16);
                                string.getClass();
                                return u06.n("UNKNOWN(", string, ")");
                        }
                }
        }
    }

    public static jz I(List list, xn8 xn8Var) {
        Object next;
        xn8Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (rp8.R(((jz) obj).b, "opus", false)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            list = arrayList;
        }
        int iOrdinal = xn8Var.ordinal();
        Object next2 = null;
        if (iOrdinal == 0) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    int i2 = ((jz) next2).c;
                    do {
                        Object next3 = it.next();
                        int i3 = ((jz) next3).c;
                        if (i2 < i3) {
                            next2 = next3;
                            i2 = i3;
                        }
                    } while (it.hasNext());
                }
            }
            return (jz) next2;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                k91.d();
                return null;
            }
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                next2 = it2.next();
                if (it2.hasNext()) {
                    int i4 = ((jz) next2).c;
                    do {
                        Object next4 = it2.next();
                        int i5 = ((jz) next4).c;
                        if (i4 > i5) {
                            next2 = next4;
                            i4 = i5;
                        }
                    } while (it2.hasNext());
                }
            }
            return (jz) next2;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            int i6 = ((jz) obj2).c;
            if (1 <= i6 && i6 < 110001) {
                arrayList2.add(obj2);
            }
        }
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                int i7 = ((jz) next).c;
                do {
                    Object next5 = it3.next();
                    int i8 = ((jz) next5).c;
                    if (i7 < i8) {
                        next = next5;
                        i7 = i8;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        jz jzVar = (jz) next;
        if (jzVar != null) {
            return jzVar;
        }
        Iterator it4 = list.iterator();
        if (it4.hasNext()) {
            next2 = it4.next();
            if (it4.hasNext()) {
                int i9 = ((jz) next2).c;
                do {
                    Object next6 = it4.next();
                    int i10 = ((jz) next6).c;
                    if (i9 > i10) {
                        next2 = next6;
                        i9 = i10;
                    }
                } while (it4.hasNext());
            }
        }
        return (jz) next2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean J(sv2 sv2Var, s4 s4Var) {
        sv2[] sv2VarArr = new sv2[16];
        if (!sv2Var.X.r0) {
            gq3.b("visitChildren called on an unattached node");
        }
        dr5 dr5Var = new dr5(new kl5[16]);
        kl5 kl5Var = sv2Var.X;
        kl5 kl5Var2 = kl5Var.j0;
        if (kl5Var2 == null) {
            eh9.N(dr5Var, kl5Var);
        } else {
            dr5Var.b(kl5Var2);
        }
        int i2 = 0;
        while (true) {
            int i3 = dr5Var.Z;
            if (i3 == 0) {
                break;
            }
            kl5 kl5VarT0 = (kl5) dr5Var.k(i3 - 1);
            if ((kl5VarT0.h0 & 1024) == 0) {
                eh9.N(dr5Var, kl5VarT0);
            } else {
                while (true) {
                    if (kl5VarT0 == null) {
                        break;
                    }
                    if ((kl5VarT0.Z & 1024) != 0) {
                        dr5 dr5Var2 = null;
                        while (kl5VarT0 != null) {
                            if (kl5VarT0 instanceof sv2) {
                                sv2 sv2Var2 = (sv2) kl5VarT0;
                                int i4 = i2 + 1;
                                if (sv2VarArr.length < i4) {
                                    int length = sv2VarArr.length;
                                    ?? r10 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(sv2VarArr, 0, r10, 0, length);
                                    sv2VarArr = r10;
                                }
                                sv2VarArr[i2] = sv2Var2;
                                i2 = i4;
                            } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                int i5 = 0;
                                for (kl5 kl5Var3 = ((c02) kl5VarT0).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                    if ((kl5Var3.Z & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            kl5VarT0 = kl5Var3;
                                        } else {
                                            if (dr5Var2 == null) {
                                                dr5Var2 = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var2.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var2.b(kl5Var3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var2);
                        }
                    } else {
                        kl5VarT0 = kl5VarT0.j0;
                    }
                }
            }
        }
        Arrays.sort(sv2VarArr, 0, i2, vv2.Y);
        int i6 = i2 - 1;
        if (i6 < sv2VarArr.length) {
            while (i6 >= 0) {
                sv2 sv2Var3 = sv2VarArr[i6];
                if (a52.P(sv2Var3) && i(sv2Var3, s4Var)) {
                    return true;
                }
                i6--;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean K(sv2 sv2Var, s4 s4Var) {
        sv2[] sv2VarArr = new sv2[16];
        if (!sv2Var.X.r0) {
            gq3.b("visitChildren called on an unattached node");
        }
        dr5 dr5Var = new dr5(new kl5[16]);
        kl5 kl5Var = sv2Var.X;
        kl5 kl5Var2 = kl5Var.j0;
        if (kl5Var2 == null) {
            eh9.N(dr5Var, kl5Var);
        } else {
            dr5Var.b(kl5Var2);
        }
        int i2 = 0;
        while (true) {
            int i3 = dr5Var.Z;
            if (i3 == 0) {
                break;
            }
            kl5 kl5VarT0 = (kl5) dr5Var.k(i3 - 1);
            if ((kl5VarT0.h0 & 1024) == 0) {
                eh9.N(dr5Var, kl5VarT0);
            } else {
                while (true) {
                    if (kl5VarT0 == null) {
                        break;
                    }
                    if ((kl5VarT0.Z & 1024) != 0) {
                        dr5 dr5Var2 = null;
                        while (kl5VarT0 != null) {
                            if (kl5VarT0 instanceof sv2) {
                                sv2 sv2Var2 = (sv2) kl5VarT0;
                                int i4 = i2 + 1;
                                if (sv2VarArr.length < i4) {
                                    int length = sv2VarArr.length;
                                    ?? r10 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(sv2VarArr, 0, r10, 0, length);
                                    sv2VarArr = r10;
                                }
                                sv2VarArr[i2] = sv2Var2;
                                i2 = i4;
                            } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                int i5 = 0;
                                for (kl5 kl5Var3 = ((c02) kl5VarT0).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                    if ((kl5Var3.Z & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            kl5VarT0 = kl5Var3;
                                        } else {
                                            if (dr5Var2 == null) {
                                                dr5Var2 = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var2.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var2.b(kl5Var3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var2);
                        }
                    } else {
                        kl5VarT0 = kl5VarT0.j0;
                    }
                }
            }
        }
        Arrays.sort(sv2VarArr, 0, i2, vv2.Y);
        for (int i6 = 0; i6 < i2; i6++) {
            sv2 sv2Var3 = sv2VarArr[i6];
            if (a52.P(sv2Var3) && s(sv2Var3, s4Var)) {
                return true;
            }
        }
        return false;
    }

    public static ll5 L(ll5 ll5Var, ak akVar) {
        return ll5Var.c(new mn6(akVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x00fe, code lost:
    
        return true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x019b A[EDGE_INSN: B:157:0x019b->B:127:0x019b BREAK  A[LOOP:5: B:89:0x012c->B:162:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012e  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean M(sv2 sv2Var, sv2 sv2Var2, int i2, s4 s4Var) {
        kl5 kl5Var;
        p74 p74VarA0;
        go0 go0Var;
        if (sv2Var.w1() != ov2.Y) {
            qi0.p("This function should only be used within a parent that has focus.");
            return false;
        }
        sv2[] sv2VarArr = new sv2[16];
        if (!sv2Var.X.r0) {
            gq3.b("visitChildren called on an unattached node");
        }
        dr5 dr5Var = new dr5(new kl5[16]);
        kl5 kl5Var2 = sv2Var.X;
        kl5 kl5Var3 = kl5Var2.j0;
        if (kl5Var3 == null) {
            eh9.N(dr5Var, kl5Var2);
        } else {
            dr5Var.b(kl5Var3);
        }
        int i3 = 0;
        while (true) {
            int i4 = dr5Var.Z;
            kl5Var = null;
            if (i4 == 0) {
                break;
            }
            kl5 kl5VarT0 = (kl5) dr5Var.k(i4 - 1);
            if ((kl5VarT0.h0 & 1024) == 0) {
                eh9.N(dr5Var, kl5VarT0);
            } else {
                while (true) {
                    if (kl5VarT0 == null) {
                        break;
                    }
                    if ((kl5VarT0.Z & 1024) != 0) {
                        dr5 dr5Var2 = null;
                        while (kl5VarT0 != null) {
                            if (kl5VarT0 instanceof sv2) {
                                sv2 sv2Var3 = (sv2) kl5VarT0;
                                int i5 = i3 + 1;
                                if (sv2VarArr.length < i5) {
                                    int length = sv2VarArr.length;
                                    ?? r11 = new Object[Math.max(i5, length * 2)];
                                    System.arraycopy(sv2VarArr, 0, r11, 0, length);
                                    sv2VarArr = r11;
                                }
                                sv2VarArr[i3] = sv2Var3;
                                i3 = i5;
                            } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                int i6 = 0;
                                for (kl5 kl5Var4 = ((c02) kl5VarT0).t0; kl5Var4 != null; kl5Var4 = kl5Var4.j0) {
                                    if ((kl5Var4.Z & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            kl5VarT0 = kl5Var4;
                                        } else {
                                            if (dr5Var2 == null) {
                                                dr5Var2 = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var2.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var2.b(kl5Var4);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var2);
                        }
                    } else {
                        kl5VarT0 = kl5VarT0.j0;
                    }
                }
            }
        }
        Arrays.sort(sv2VarArr, 0, i3, vv2.Y);
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("This function should only be used for 1-D focus search");
                return false;
            }
            ps3 ps3VarN0 = v62.n0(0, i3);
            int i7 = ps3VarN0.X;
            int i8 = ps3VarN0.Y;
            if (i7 <= i8) {
                boolean z = false;
                while (true) {
                    if (z) {
                        sv2 sv2Var4 = sv2VarArr[i8];
                        if (a52.P(sv2Var4) && i(sv2Var4, s4Var)) {
                            break;
                        }
                    }
                    if (tt3.o0(sv2VarArr[i8], sv2Var2)) {
                        z = true;
                    }
                    if (i8 == i7) {
                        break;
                    }
                    i8--;
                }
            }
            if (i2 != 1) {
                if (!sv2Var.X.r0) {
                }
                kl5 kl5Var5 = sv2Var.X.i0;
                p74VarA0 = eh9.A0(sv2Var);
                loop5: while (true) {
                    if (p74VarA0 == null) {
                    }
                }
                if (kl5Var != null) {
                }
            }
            return false;
        }
        ps3 ps3VarN02 = v62.n0(0, i3);
        int i9 = ps3VarN02.X;
        int i10 = ps3VarN02.Y;
        if (i9 <= i10) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    sv2 sv2Var5 = sv2VarArr[i9];
                    if (a52.P(sv2Var5) && s(sv2Var5, s4Var)) {
                        break;
                    }
                }
                if (tt3.o0(sv2VarArr[i9], sv2Var2)) {
                    z2 = true;
                }
                if (i9 == i10) {
                    break;
                }
                i9++;
            }
        }
        if (i2 != 1 && sv2Var.t1().a) {
            if (!sv2Var.X.r0) {
                gq3.b("visitAncestors called on an unattached node");
            }
            kl5 kl5Var52 = sv2Var.X.i0;
            p74VarA0 = eh9.A0(sv2Var);
            loop5: while (true) {
                if (p74VarA0 == null) {
                    break;
                }
                if ((((kl5) p74VarA0.J0.g).h0 & 1024) != 0) {
                    while (kl5Var52 != null) {
                        if ((kl5Var52.Z & 1024) != 0) {
                            kl5 kl5VarT02 = kl5Var52;
                            dr5 dr5Var3 = null;
                            while (kl5VarT02 != null) {
                                if (kl5VarT02 instanceof sv2) {
                                    kl5Var = kl5VarT02;
                                    break loop5;
                                }
                                if ((kl5VarT02.Z & 1024) != 0 && (kl5VarT02 instanceof c02)) {
                                    int i11 = 0;
                                    for (kl5 kl5Var6 = ((c02) kl5VarT02).t0; kl5Var6 != null; kl5Var6 = kl5Var6.j0) {
                                        if ((kl5Var6.Z & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                kl5VarT02 = kl5Var6;
                                            } else {
                                                if (dr5Var3 == null) {
                                                    dr5Var3 = new dr5(new kl5[16]);
                                                }
                                                if (kl5VarT02 != null) {
                                                    dr5Var3.b(kl5VarT02);
                                                    kl5VarT02 = null;
                                                }
                                                dr5Var3.b(kl5Var6);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                kl5VarT02 = eh9.t0(dr5Var3);
                            }
                        }
                        kl5Var52 = kl5Var52.i0;
                    }
                }
                p74VarA0 = p74VarA0.u();
                kl5Var52 = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
            }
            if (kl5Var != null) {
                return ((Boolean) s4Var.b(sv2Var)).booleanValue();
            }
        }
        return false;
    }

    public static void N(v48 v48Var, short[] sArr, int i2, short[] sArr2, int i3, int i4) {
        short[] sArr3;
        int[] iArr = v48Var.a;
        sd0.s(i4 >= v48Var.j);
        sd0.s(v48Var.l <= v48Var.j);
        int i5 = v48Var.j;
        int i6 = v48Var.l;
        int i7 = i5 - i6;
        short[] sArr4 = v48Var.d;
        System.arraycopy(sArr2, i3, sArr4, i6, i7);
        byte b2 = v48Var.e;
        if (b2 != 1) {
            int i8 = v48Var.j;
            if (b2 == 2) {
                sArr3 = sArr4;
                O(v48Var, sArr, i2, sArr4, 0, i8);
                O(v48Var, sArr, i2 + v48Var.k, sArr2, i3 + i7, i4 - v48Var.j);
            } else if (b2 != 3) {
                System.arraycopy(sArr4, 0, sArr, i2, i8);
                System.arraycopy(sArr2, i3 + i7, sArr, i2 + v48Var.k, i4 - v48Var.j);
                sArr3 = sArr4;
            } else {
                P(v48Var, sArr, i2, sArr4, 0, i8);
                sArr3 = sArr4;
                P(v48Var, sArr, i2 + v48Var.k, sArr2, i3 + i7, i4 - v48Var.j);
            }
        } else {
            sArr3 = sArr4;
            Q(iArr, sArr, i2, sArr4, 0, v48Var.j);
            Q(iArr, sArr, i2 + v48Var.k, sArr2, i3 + i7, i4 - v48Var.j);
        }
        int i9 = v48Var.l;
        System.arraycopy(sArr2, (i3 + i4) - i9, sArr3, 0, i9);
    }

    public static void O(v48 v48Var, short[] sArr, int i2, short[] sArr2, int i3, int i4) {
        char c2 = 2;
        short[] sArr3 = new short[(v48Var.f * 2) + 8];
        short[] sArr4 = v48Var.c;
        System.arraycopy(sArr4, 0, sArr3, 0, 8);
        int i5 = v48Var.g;
        int i6 = i2;
        int i7 = i3;
        int i8 = i4;
        while (true) {
            int i9 = v48Var.f;
            int i10 = i8 < i9 ? i8 : i9;
            Q(v48Var.a, sArr3, 8, sArr2, i7, i10);
            int i11 = i10 << 17;
            int i12 = 0;
            while (i12 < i11) {
                int iJ0 = sd0.j0(65535 & i12, 12);
                int i13 = i12 >> 16;
                char c3 = c2;
                short s = sArr3[i13];
                short[][] sArr5 = w48.U;
                int i14 = 11 - iJ0;
                sArr[i6] = (short) sd0.f0(sd0.d0(sd0.g0(sd0.g0(sd0.g0(sd0.g0(sd0.g0(sd0.g0(sd0.g0(s * r18[0], sArr3[i13 + 1], sArr5[iJ0][1]), sArr3[i13 + 2], sArr5[iJ0][c3]), sArr3[i13 + 3], sArr5[iJ0][3]), sArr3[i13 + 4], sArr5[i14][3]), sArr3[i13 + 5], sArr5[i14][c3]), sArr3[i13 + 6], sArr5[i14][1]), sArr3[i13 + 7], sArr5[i14][0]), 15));
                i12 += i5;
                i6++;
                c2 = c3;
            }
            char c4 = c2;
            i7 += i10;
            i8 -= i10;
            if (i8 <= 0) {
                System.arraycopy(sArr3, i10 << 1, sArr4, 0, 8);
                return;
            } else {
                System.arraycopy(sArr3, i10 << 1, sArr3, 0, 8);
                c2 = c4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x03e3 A[LOOP:0: B:3:0x0017->B:30:0x03e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x03ec A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void P(v48 v48Var, short[] sArr, int i2, short[] sArr2, int i3, int i4) {
        int i5;
        char c2;
        int i6;
        int i7;
        int i8 = v48Var.f;
        byte b2 = v48Var.h;
        int[] iArr = new int[i8 + b2];
        int[] iArr2 = v48Var.b;
        int i9 = 0;
        System.arraycopy(iArr2, 0, iArr, 0, b2);
        int i10 = v48Var.g;
        int i11 = i2;
        int i12 = i3;
        int i13 = i4;
        while (true) {
            int i14 = v48Var.f;
            if (i13 < i14) {
                i14 = i13;
            }
            int[] iArr3 = v48Var.a;
            byte b3 = v48Var.h;
            short[] sArr3 = v48Var.m;
            int i15 = i9;
            while (true) {
                i5 = 1;
                c2 = '\b';
                if (i15 >= i14) {
                    break;
                }
                int i16 = iArr3[i9] + (sArr2[i12 + i15] << 8);
                iArr[b3 + i15] = i16;
                int i17 = i16 << 2;
                int i18 = i9;
                iArr3[i18] = sd0.j0(i17, sArr3[i18]) + iArr3[1];
                iArr3[1] = sd0.j0(i17, sArr3[1]);
                i15++;
                i9 = i18;
            }
            boolean z = i9;
            int i19 = i14 << 16;
            short[] sArr4 = v48Var.m;
            byte b4 = v48Var.h;
            byte b5 = v48Var.i;
            char c3 = 18;
            if (b4 == 18) {
                i6 = 1;
                int i20 = z ? 1 : 0;
                while (i20 < i19) {
                    int i21 = i20 >> 16;
                    int iJ0 = sd0.j0(65535 & i20, b5);
                    int i22 = iJ0 * 9;
                    int i23 = i10;
                    int i24 = ((b5 - 1) - iJ0) * 9;
                    sArr[i11] = (short) sd0.f0(sd0.d0(sd0.j0(iArr[i21 + 9], sArr4[i24 + 10]) + sd0.j0(iArr[i21 + 10], sArr4[i24 + 9]) + sd0.j0(iArr[i21 + 11], sArr4[i24 + 8]) + sd0.j0(iArr[i21 + 12], sArr4[i24 + 7]) + sd0.j0(iArr[i21 + 13], sArr4[i24 + 6]) + sd0.j0(iArr[i21 + 14], sArr4[i24 + 5]) + sd0.j0(iArr[i21 + 15], sArr4[i24 + 4]) + sd0.j0(iArr[i21 + 16], sArr4[i24 + 3]) + sd0.j0(iArr[i21 + 17], sArr4[i24 + 2]) + sd0.j0(iArr[i21 + 8], sArr4[i22 + 10]) + sd0.j0(iArr[i21 + 7], sArr4[i22 + 9]) + sd0.j0(iArr[i21 + 6], sArr4[i22 + 8]) + sd0.j0(iArr[i21 + 5], sArr4[i22 + 7]) + sd0.j0(iArr[i21 + 4], sArr4[i22 + 6]) + sd0.j0(iArr[i21 + 3], sArr4[i22 + 5]) + sd0.j0(iArr[i21 + 2], sArr4[i22 + 4]) + sd0.j0(iArr[i21 + 1], sArr4[i22 + 3]) + sd0.j0(iArr[i21], sArr4[i22 + 2]), 6));
                    i20 += i23;
                    i11++;
                    i10 = i23;
                }
            } else if (b4 == 24) {
                i6 = 1;
                int i25 = z ? 1 : 0;
                while (i25 < i19) {
                    int i26 = i25 >> 16;
                    sArr[i11] = (short) sd0.f0(sd0.d0(sd0.j0(iArr[i26 + 11] + iArr[i26 + 12], sArr4[13]) + sd0.j0(iArr[i26 + 10] + iArr[i26 + 13], sArr4[12]) + sd0.j0(iArr[i26 + 9] + iArr[i26 + 14], sArr4[11]) + sd0.j0(iArr[i26 + 8] + iArr[i26 + 15], sArr4[10]) + sd0.j0(iArr[i26 + 7] + iArr[i26 + 16], sArr4[9]) + sd0.j0(iArr[i26 + 6] + iArr[i26 + 17], sArr4[8]) + sd0.j0(iArr[i26 + 5] + iArr[i26 + 18], sArr4[7]) + sd0.j0(iArr[i26 + 4] + iArr[i26 + 19], sArr4[6]) + sd0.j0(iArr[i26 + 3] + iArr[i26 + 20], sArr4[5]) + sd0.j0(iArr[i26 + 2] + iArr[i26 + 21], sArr4[4]) + sd0.j0(iArr[i26 + 1] + iArr[i26 + 22], sArr4[3]) + sd0.j0(iArr[i26] + iArr[i26 + 23], sArr4[2]), 6));
                    i25 += i10;
                    i11++;
                }
            } else if (b4 != 36) {
                sd0.s(z);
                i7 = i10;
                i6 = 1;
                i12 += i14;
                i13 -= i14;
                byte b6 = v48Var.h;
                if (i13 > i6) {
                    System.arraycopy(iArr, i14, iArr2, z ? 1 : 0, b6);
                    return;
                } else {
                    i9 = z ? 1 : 0;
                    System.arraycopy(iArr, i14, iArr, i9, b6);
                    i10 = i7;
                }
            } else {
                int i27 = z ? 1 : 0;
                while (i27 < i19) {
                    int i28 = i27 >> 16;
                    char c4 = c3;
                    char c5 = c2;
                    sArr[i11] = (short) sd0.f0(sd0.d0(sd0.j0(iArr[i28 + 17] + iArr[i28 + 18], sArr4[19]) + sd0.j0(iArr[i28 + 16] + iArr[i28 + 19], sArr4[c4]) + sd0.j0(iArr[i28 + 15] + iArr[i28 + 20], sArr4[17]) + sd0.j0(iArr[i28 + 14] + iArr[i28 + 21], sArr4[16]) + sd0.j0(iArr[i28 + 13] + iArr[i28 + 22], sArr4[15]) + sd0.j0(iArr[i28 + 12] + iArr[i28 + 23], sArr4[14]) + sd0.j0(iArr[i28 + 11] + iArr[i28 + 24], sArr4[13]) + sd0.j0(iArr[i28 + 10] + iArr[i28 + 25], sArr4[12]) + sd0.j0(iArr[i28 + 9] + iArr[i28 + 26], sArr4[11]) + sd0.j0(iArr[i28 + 8] + iArr[i28 + 27], sArr4[10]) + sd0.j0(iArr[i28 + 7] + iArr[i28 + 28], sArr4[9]) + sd0.j0(iArr[i28 + 6] + iArr[i28 + 29], sArr4[c5]) + sd0.j0(iArr[i28 + 5] + iArr[i28 + 30], sArr4[7]) + sd0.j0(iArr[i28 + 4] + iArr[i28 + 31], sArr4[6]) + sd0.j0(iArr[i28 + 3] + iArr[i28 + 32], sArr4[5]) + sd0.j0(iArr[i28 + 2] + iArr[i28 + 33], sArr4[4]) + sd0.j0(iArr[i28 + 1] + iArr[i28 + 34], sArr4[3]) + sd0.j0(iArr[i28] + iArr[i28 + 35], sArr4[2]), 6));
                    i27 += i10;
                    i11++;
                    c2 = c5;
                    i5 = i5;
                    c3 = c4;
                }
                i6 = i5;
            }
            i7 = i10;
            i12 += i14;
            i13 -= i14;
            byte b62 = v48Var.h;
            if (i13 > i6) {
            }
        }
    }

    public static void Q(int[] iArr, short[] sArr, int i2, short[] sArr2, int i3, int i4) {
        short[] sArr3 = w48.V;
        sd0.s(sArr3[0] > 0);
        sd0.s(sArr3[1] > 0);
        sd0.s(sArr3[2] < 0);
        short[] sArr4 = w48.W;
        sd0.s(sArr4[0] > 0);
        sd0.s(sArr4[1] > 0);
        sd0.s(sArr4[2] < 0);
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = sArr2[i3 + i5] << 10;
            int iM0 = sd0.m0(i6, iArr[0]);
            short[] sArr5 = w48.V;
            int iJ0 = sd0.j0(iM0, sArr5[0]);
            int i7 = iArr[0] + iJ0;
            iArr[0] = iJ0 + i6;
            int iJ02 = sd0.j0(sd0.m0(i7, iArr[1]), sArr5[1]);
            int i8 = iArr[1] + iJ02;
            iArr[1] = i7 + iJ02;
            int iM02 = sd0.m0(i8, iArr[2]);
            int iJ03 = sd0.j0(iM02, sArr5[2]) + iM02;
            int i9 = iArr[2] + iJ03;
            iArr[2] = i8 + iJ03;
            int i10 = (i5 * 2) + i2;
            sArr[i10] = (short) sd0.f0(sd0.d0(i9, 10));
            int iM03 = sd0.m0(i6, iArr[3]);
            short[] sArr6 = w48.W;
            int iJ04 = sd0.j0(iM03, sArr6[0]);
            int i11 = iArr[3] + iJ04;
            iArr[3] = i6 + iJ04;
            int iJ05 = sd0.j0(sd0.m0(i11, iArr[4]), sArr6[1]);
            int i12 = iArr[4] + iJ05;
            iArr[4] = i11 + iJ05;
            int iM04 = sd0.m0(i12, iArr[5]);
            int iJ06 = sd0.j0(iM04, sArr6[2]) + iM04;
            int i13 = iArr[5] + iJ06;
            iArr[5] = i12 + iJ06;
            sArr[i10 + 1] = (short) sd0.f0(sd0.d0(i13, 10));
        }
    }

    public static final long R(long j2, long j3) {
        if (!e89.d(j3)) {
            qi0.n(u06.n("The multiplier must be in em, but was ", e89.e(j3), "."));
            return 0L;
        }
        if (e89.d(j2)) {
            qi0.p(u06.n("Cannot convert Em to Px when style.fontSize is Em (", e89.e(j3), "). Please declare the style.fontSize with Sp units instead."));
            return 0L;
        }
        long j4 = j2 & 1095216660480L;
        if (j4 != 0) {
            float fC = e89.c(j3);
            hk8.c(j2);
            return hk8.m(j4, e89.c(j2) * fC);
        }
        long jH = hk8.h(14);
        float fC2 = e89.c(j3);
        hk8.c(jH);
        return hk8.m(1095216660480L & jH, e89.c(jH) * fC2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r15 == r6) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object S(bu8 bu8Var, o49 o49Var, jn6 jn6Var, t90 t90Var) {
        cv7 cv7Var;
        rn6 rn6Var;
        if (t90Var instanceof cv7) {
            cv7Var = (cv7) t90Var;
            int i2 = cv7Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cv7Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                cv7Var = new cv7(t90Var);
            }
        }
        Object objI = cv7Var.k0;
        int i3 = cv7Var.l0;
        byte b2 = 1;
        jm1 jm1Var = jm1.X;
        try {
            if (i3 == 0) {
                x32.R(objI);
                rn6Var = (rn6) i81.J0(jn6Var.a);
                long j2 = rn6Var.a;
                cv7Var.h0 = bu8Var;
                cv7Var.i0 = o49Var;
                cv7Var.j0 = rn6Var;
                cv7Var.l0 = 1;
                objI = kz7.I(bu8Var, j2, cv7Var);
                if (objI == jm1Var) {
                }
                return jm1Var;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o49Var = cv7Var.i0;
                bu8Var = cv7Var.h0;
                x32.R(objI);
                if (((Boolean) objI).booleanValue()) {
                    List list = bu8Var.i0.x0.a;
                    int size = list.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        rn6 rn6Var2 = (rn6) list.get(i4);
                        if (s22.r(rn6Var2)) {
                            rn6Var2.a();
                        }
                    }
                    o49Var.b();
                } else {
                    o49Var.onCancel();
                }
                return dj9.a;
            }
            rn6 rn6Var3 = cv7Var.j0;
            o49Var = cv7Var.i0;
            bu8 bu8Var2 = cv7Var.h0;
            x32.R(objI);
            rn6Var = rn6Var3;
            bu8Var = bu8Var2;
            rn6 rn6Var4 = (rn6) objI;
            if (rn6Var4 != null) {
                long j3 = rn6Var4.c;
                if (dy5.d(dy5.e(rn6Var.c, j3)) < kz7.u0(bu8Var.l(), rn6Var.i)) {
                    o49Var.a(j3, fv7.a);
                    long j4 = rn6Var4.a;
                    ly4 ly4Var = new ly4(o49Var, b2);
                    cv7Var.h0 = bu8Var;
                    cv7Var.i0 = o49Var;
                    cv7Var.j0 = null;
                    cv7Var.l0 = 2;
                    objI = kz7.X(bu8Var, j4, ly4Var, cv7Var);
                }
            }
            return dj9.a;
        } catch (CancellationException e2) {
            o49Var.onCancel();
            throw e2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
    
        if (r15 == r6) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object T(bu8 bu8Var, o49 o49Var, jn6 jn6Var, int i2, t90 t90Var) {
        dv7 dv7Var;
        long j2;
        zc7 zc7Var;
        if (t90Var instanceof dv7) {
            dv7Var = (dv7) t90Var;
            int i3 = dv7Var.m0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dv7Var.m0 = i3 - Integer.MIN_VALUE;
            } else {
                dv7Var = new dv7(t90Var);
            }
        }
        Object objE = dv7Var.l0;
        int i4 = dv7Var.m0;
        dj9 dj9Var = dj9.a;
        byte b2 = 2;
        jm1 jm1Var = jm1.X;
        try {
            if (i4 == 0) {
                x32.R(objE);
                rn6 rn6Var = (rn6) i81.J0(jn6Var.a);
                j2 = rn6Var.a;
                o49Var.a(rn6Var.c, i2 > 2 ? s57.w0 : s57.v0);
                zc7Var = new zc7();
                zc7Var.X = 9205357640488583168L;
                long jC = bu8Var.l().c();
                ev7 ev7Var = new ev7(j2, zc7Var, null);
                dv7Var.h0 = bu8Var;
                dv7Var.i0 = o49Var;
                dv7Var.j0 = zc7Var;
                dv7Var.k0 = j2;
                dv7Var.m0 = 1;
                objE = bu8Var.E(jC, ev7Var, dv7Var);
                if (objE == jm1Var) {
                }
                return jm1Var;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o49Var = dv7Var.i0;
                bu8Var = dv7Var.h0;
                x32.R(objE);
                if (!((Boolean) objE).booleanValue()) {
                    o49Var.onCancel();
                    return dj9Var;
                }
                List list = bu8Var.i0.x0.a;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    rn6 rn6Var2 = (rn6) list.get(i5);
                    if (s22.r(rn6Var2)) {
                        rn6Var2.a();
                    }
                }
                o49Var.b();
                return dj9Var;
            }
            long j3 = dv7Var.k0;
            zc7Var = dv7Var.j0;
            o49 o49Var2 = dv7Var.i0;
            bu8 bu8Var2 = dv7Var.h0;
            try {
                x32.R(objE);
                j2 = j3;
                o49Var = o49Var2;
                bu8Var = bu8Var2;
            } catch (CancellationException e2) {
                e = e2;
                o49Var = o49Var2;
                o49Var.onCancel();
                throw e;
            }
            j52 j52Var = (j52) objE;
            if (j52Var == null) {
                j52Var = j52.Z;
            }
            if (j52Var == j52.h0) {
                o49Var.onCancel();
                return dj9Var;
            }
            if (j52Var == j52.X) {
                o49Var.b();
                return dj9Var;
            }
            if (j52Var == j52.Y) {
                o49Var.e(zc7Var.X);
            }
            ly4 ly4Var = new ly4(o49Var, b2);
            dv7Var.h0 = bu8Var;
            dv7Var.i0 = o49Var;
            dv7Var.j0 = null;
            dv7Var.m0 = 2;
            objE = kz7.X(bu8Var, j2, ly4Var, dv7Var);
        } catch (CancellationException e3) {
            e = e3;
        }
    }

    public static final Exception U(String str, FileNotFoundException fileNotFoundException) {
        int i2;
        boolean zEquals = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            method.getClass();
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.getClass();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i2 = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i2 = 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i2 + ".ce_available", "false");
            objInvoke.getClass();
            zEquals = ((String) objInvoke).equals("true");
        } catch (Throwable th) {
            x32.e(fileNotFoundException, th);
        }
        if (zEquals || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new x22(fileNotFoundException);
        } finally {
            file.delete();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(float f2, final int i2, final int i3, mb0 mb0Var, hf0 hf0Var, final ce1 ce1Var, lf1 lf1Var, h13 h13Var, final ll5 ll5Var, js5 js5Var, gu5 gu5Var, i46 i46Var, x46 x46Var, final v66 v66Var, s57 s57Var, t88 t88Var, boolean z) {
        x46 x46Var2;
        int i4;
        float f3;
        int i5;
        mb0 mb0Var2;
        int i6;
        boolean z2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        final hf0 hf0Var2;
        final h13 h13Var2;
        final js5 js5Var2;
        final s57 s57Var2;
        b33 b33Var;
        final boolean z3;
        final float f4;
        final mb0 mb0Var3;
        final gu5 gu5Var2;
        final i46 i46Var2;
        final t88 t88Var2;
        final x46 x46Var3;
        zb7 zb7VarU;
        int i13;
        t88 t88VarF;
        float f5;
        t88 t88Var3;
        s57 s57Var3;
        hf0 hf0Var3;
        int i14;
        x46 x46Var4;
        js5 js5Var3;
        int i15;
        boolean z4;
        h13 h13Var3;
        mb0 mb0Var4;
        gu5 gu5Var3;
        i46 i46Var3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1864473085);
        int i16 = (b33Var2.g(v66Var) ? 4 : 2) | i2 | (b33Var2.g(ll5Var) ? 32 : 16);
        int i17 = i3 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                x46Var2 = x46Var;
                i16 |= b33Var2.g(x46Var2) ? 256 : 128;
            }
            int i18 = i16 | 3072;
            if ((i3 & 16) == 0) {
                i18 = i16 | 27648;
            } else if ((i2 & 24576) == 0) {
                i18 |= b33Var2.e(0) ? 16384 : 8192;
            }
            i4 = i3 & 32;
            if (i4 == 0) {
                i18 |= 196608;
            } else {
                if ((i2 & 196608) == 0) {
                    f3 = f2;
                    i18 |= b33Var2.d(f3) ? 131072 : 65536;
                }
                i5 = i3 & 64;
                if (i5 == 0) {
                    if ((1572864 & i2) == 0) {
                        mb0Var2 = mb0Var;
                        i18 |= b33Var2.g(mb0Var2) ? 1048576 : 524288;
                    }
                    int i19 = i18 | (((i3 & 128) == 0 || !b33Var2.g(t88Var)) ? 4194304 : 8388608);
                    i6 = i3 & 256;
                    if (i6 == 0) {
                        i7 = i19 | 100663296;
                        z2 = z;
                    } else {
                        z2 = z;
                        i7 = i19 | (b33Var2.h(z2) ? 67108864 : 33554432);
                    }
                    i8 = i7 | 805306368;
                    i9 = i3 & 1024;
                    if (i9 == 0) {
                        i11 = 196614;
                        i10 = i4;
                    } else {
                        i10 = i4;
                        i11 = 196608 | (b33Var2.i(h13Var) ? 4 : 2);
                    }
                    i12 = i11 | 9616;
                    if (b33Var2.S(i8 & 1, (i8 & 306783379) == 306783378 || (i12 & 74899) != 74898)) {
                        b33Var2.V();
                        hf0Var2 = hf0Var;
                        h13Var2 = h13Var;
                        js5Var2 = js5Var;
                        s57Var2 = s57Var;
                        b33Var = b33Var2;
                        z3 = z2;
                        f4 = f3;
                        mb0Var3 = mb0Var2;
                        gu5Var2 = gu5Var;
                        i46Var2 = i46Var;
                        t88Var2 = t88Var;
                        x46Var3 = x46Var2;
                    } else {
                        b33Var2.X();
                        if ((i2 & 1) == 0 || b33Var2.B()) {
                            x46 z46Var = i17 != 0 ? new z46(0.0f, 0.0f, 0.0f, 0.0f) : x46Var2;
                            js5 js5Var4 = js5.x0;
                            float f6 = i10 == 0 ? f3 : 0.0f;
                            if (i5 != 0) {
                                mb0Var2 = t.t0;
                            }
                            if ((i3 & 128) != 0) {
                                i13 = -64625;
                                t88VarF = s22.F(v66Var, null, b33Var2, (i8 & 14) | 196608, 30);
                                i8 &= -29360129;
                            } else {
                                i13 = -64625;
                                t88VarF = t88Var;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            }
                            h13 h13Var4 = i9 == 0 ? h13Var : null;
                            int i20 = (i8 & 14) | 432;
                            xz6 xz6Var = jg1.o;
                            y64 y64Var = (y64) b33Var2.k(xz6Var);
                            float f7 = f6;
                            t88 t88Var4 = t88VarF;
                            boolean zE = ((((i20 & 14) ^ 6) > 4 && b33Var2.g(v66Var)) || (i20 & 6) == 4) | b33Var2.e(y64Var.ordinal());
                            Object objP = b33Var2.P();
                            Object obj = kf1.a;
                            if (zE || objP == obj) {
                                objP = new ix1(v66Var, y64Var);
                                b33Var2.k0(objP);
                            }
                            ix1 ix1Var = (ix1) objP;
                            s57 s57Var4 = s57.B0;
                            i46 i46VarB = k46.b(b33Var2);
                            int i21 = (i8 & 14) | 48;
                            hf0 hf0Var4 = (hf0) b33Var2.k(jf0.a);
                            y64 y64Var2 = (y64) b33Var2.k(xz6Var);
                            boolean zG = ((((i21 & 14) ^ 6) > 4 && b33Var2.g(v66Var)) || (i21 & 6) == 4) | b33Var2.g(hf0Var4) | b33Var2.e(y64Var2.ordinal());
                            Object objP2 = b33Var2.P();
                            if (zG || objP2 == obj) {
                                objP2 = new hx1(v66Var, hf0Var4, y64Var2);
                                b33Var2.k0(objP2);
                            }
                            f5 = f7;
                            t88Var3 = t88Var4;
                            s57Var3 = s57Var4;
                            hf0Var3 = (hx1) objP2;
                            i14 = i12 & i13;
                            x46Var4 = z46Var;
                            js5Var3 = js5Var4;
                            i15 = i8;
                            z4 = z2;
                            h13Var3 = h13Var4;
                            mb0Var4 = mb0Var2;
                            gu5Var3 = ix1Var;
                            i46Var3 = i46VarB;
                        } else {
                            b33Var2.V();
                            if ((i3 & 128) != 0) {
                                i8 &= -29360129;
                            }
                            i14 = i12 & (-64625);
                            hf0Var3 = hf0Var;
                            js5Var3 = js5Var;
                            gu5Var3 = gu5Var;
                            s57Var3 = s57Var;
                            t88Var3 = t88Var;
                            x46Var4 = x46Var2;
                            i15 = i8;
                            z4 = z2;
                            f5 = f3;
                            mb0Var4 = mb0Var2;
                            h13Var3 = h13Var;
                            i46Var3 = i46Var;
                        }
                        b33Var2.r();
                        int i22 = ((i15 >> 3) & 14) | 24576 | ((i15 << 3) & 112) | (i15 & 896) | 3072;
                        int i23 = i15 >> 6;
                        int i24 = i15 << 12;
                        n72.a(f5, (i24 & 1879048192) | i22 | (458752 & i23) | (3670016 & i23) | (234881024 & i24), ((i14 << 6) & 896) | 3078 | (57344 & i23) | 12779520, mb0Var4, hf0Var3, ce1Var, b33Var2, h13Var3, ll5Var, js5Var3, gu5Var3, i46Var3, x46Var4, v66Var, s57Var3, t88Var3, z4);
                        f4 = f5;
                        mb0Var3 = mb0Var4;
                        hf0Var2 = hf0Var3;
                        b33Var = b33Var2;
                        h13Var2 = h13Var3;
                        js5Var2 = js5Var3;
                        gu5Var2 = gu5Var3;
                        i46Var2 = i46Var3;
                        x46Var3 = x46Var4;
                        s57Var2 = s57Var3;
                        t88Var2 = t88Var3;
                        z3 = z4;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: h66
                            @Override // defpackage.v13
                            public final Object l(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                int iT0 = o42.t0(i2 | 1);
                                w22.a(f4, iT0, i3, mb0Var3, hf0Var2, ce1Var, (lf1) obj2, h13Var2, ll5Var, js5Var2, gu5Var2, i46Var2, x46Var3, v66Var, s57Var2, t88Var2, z3);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i18 |= 1572864;
                mb0Var2 = mb0Var;
                int i192 = i18 | (((i3 & 128) == 0 || !b33Var2.g(t88Var)) ? 4194304 : 8388608);
                i6 = i3 & 256;
                if (i6 == 0) {
                }
                i8 = i7 | 805306368;
                i9 = i3 & 1024;
                if (i9 == 0) {
                }
                i12 = i11 | 9616;
                if (b33Var2.S(i8 & 1, (i8 & 306783379) == 306783378 || (i12 & 74899) != 74898)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            f3 = f2;
            i5 = i3 & 64;
            if (i5 == 0) {
            }
            mb0Var2 = mb0Var;
            int i1922 = i18 | (((i3 & 128) == 0 || !b33Var2.g(t88Var)) ? 4194304 : 8388608);
            i6 = i3 & 256;
            if (i6 == 0) {
            }
            i8 = i7 | 805306368;
            i9 = i3 & 1024;
            if (i9 == 0) {
            }
            i12 = i11 | 9616;
            if (b33Var2.S(i8 & 1, (i8 & 306783379) == 306783378 || (i12 & 74899) != 74898)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        x46Var2 = x46Var;
        int i182 = i16 | 3072;
        if ((i3 & 16) == 0) {
        }
        i4 = i3 & 32;
        if (i4 == 0) {
        }
        f3 = f2;
        i5 = i3 & 64;
        if (i5 == 0) {
        }
        mb0Var2 = mb0Var;
        int i19222 = i182 | (((i3 & 128) == 0 || !b33Var2.g(t88Var)) ? 4194304 : 8388608);
        i6 = i3 & 256;
        if (i6 == 0) {
        }
        i8 = i7 | 805306368;
        i9 = i3 & 1024;
        if (i9 == 0) {
        }
        i12 = i11 | 9616;
        if (b33Var2.S(i8 & 1, (i8 & 306783379) == 306783378 || (i12 & 74899) != 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void b(ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-709502251);
        byte b2 = 2;
        byte b3 = 1;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            rb2 rb2Var = sn7.a;
            qn7 qn7Var = (qn7) b33Var.k(rb2Var);
            on7 on7VarH = e32.H(b33Var);
            Object[] objArr = {qn7Var};
            ya4 ya4Var = new ya4(new o84((byte) 3), new ac4(qn7Var, on7VarH, b3));
            boolean zI = b33Var.i(qn7Var) | b33Var.i(on7VarH);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new ra4(qn7Var, on7VarH, b3);
                b33Var.k0(objP);
            }
            bc4 bc4Var = (bc4) f72.V(objArr, ya4Var, (f13) objP, b33Var, 0);
            st3.d(rb2Var.a(bc4Var), rw.Y(-412824043, new cy1(ce1Var, bc4Var, (byte) 22), b33Var), b33Var, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xh2(ce1Var, i2, b2);
        }
    }

    public static final void c(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        ll5 ll5Var2;
        ce1 ce1Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(790527681);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                e86 e86Var = new e86(null, js5.Z);
                b33Var.k0(e86Var);
                objP = e86Var;
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new o56(zq5Var, (byte) 7);
                b33Var.k0(objP2);
            }
            f13 f13Var = (f13) objP2;
            wo6 wo6Var = ey1.a;
            qa0 qa0VarY = r55.y(ah.g, b33Var, 6);
            ll5Var2 = ll5Var;
            ce1Var2 = ce1Var;
            st3.e(new zz6[]{f49.b.a(y76.R(f13Var, b33Var, 2)), f49.a.a(qa0VarY)}, rw.Y(1070596993, new nq((Object) ll5Var2, (Object) zq5Var, (Object) ce1Var2, (Object) qa0VarY, (Object) f13Var, (byte) 11), b33Var), b33Var, 56);
        } else {
            ll5Var2 = ll5Var;
            ce1Var2 = ce1Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nl(ll5Var2, ce1Var2, i2, b2);
        }
    }

    public static final void d(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(155925518);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        byte b2 = 3;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            boolean z = b33Var.k(f49.a) != null;
            boolean z2 = b33Var.k(f49.b) != null;
            if (z && z2) {
                b33Var.b0(-1977187922);
                b85 b85VarC = de0.c(t.j0, true);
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
                nl8.B(b33Var, t.O0, b85VarC);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                ce1Var.l(b33Var, Integer.valueOf((i3 >> 3) & 14));
                b33Var.q(true);
                b33Var.q(false);
            } else if (z) {
                b33Var.b0(-1976997706);
                y76.k(ll5Var, ce1Var, b33Var, i3 & 126);
                b33Var.q(false);
            } else if (z2) {
                b33Var.b0(-1976846922);
                ey1.d(ll5Var, ce1Var, b33Var, i3 & 126);
                b33Var.q(false);
            } else {
                b33Var.b0(-1976716505);
                c(ll5Var, ce1Var, b33Var, i3 & 126);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nl(ll5Var, ce1Var, i2, b2);
        }
    }

    public static final d34 e(pt1 pt1Var) {
        pt1Var.getClass();
        d34 d34Var = pt1Var instanceof d34 ? (d34) pt1Var : null;
        if (d34Var != null) {
            return d34Var;
        }
        df5.r("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ", dd7.a(pt1Var.getClass()));
        return null;
    }

    public static final void f(ep8 ep8Var) {
        ep8Var.getClass();
        if ((ep8Var instanceof ep8 ? ep8Var : null) != null) {
            return;
        }
        df5.r("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ", dd7.a(ep8Var.getClass()));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object g(bu8 bu8Var, t90 t90Var) {
        av7 av7Var;
        jm1 jm1Var;
        int size;
        int i2;
        if (t90Var instanceof av7) {
            av7Var = (av7) t90Var;
            int i3 = av7Var.j0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                av7Var.j0 = i3 - Integer.MIN_VALUE;
            } else {
                av7Var = new av7(t90Var);
            }
        }
        Object objD = av7Var.i0;
        int i4 = av7Var.j0;
        if (i4 == 0) {
            x32.R(objD);
            av7Var.h0 = bu8Var;
            av7Var.j0 = 1;
            objD = bu8Var.d(kn6.Y, av7Var);
            jm1Var = jm1.X;
            if (objD == jm1Var) {
            }
            jn6 jn6Var = (jn6) objD;
            List list = jn6Var.a;
            size = list.size();
            i2 = 0;
            while (i2 < size) {
            }
            return jn6Var;
        }
        if (i4 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bu8Var = av7Var.h0;
        x32.R(objD);
        jn6 jn6Var2 = (jn6) objD;
        List list2 = jn6Var2.a;
        size = list2.size();
        i2 = 0;
        while (i2 < size) {
            if (s22.p((rn6) list2.get(i2))) {
                i2++;
            } else {
                av7Var.h0 = bu8Var;
                av7Var.j0 = 1;
                objD = bu8Var.d(kn6.Y, av7Var);
                jm1Var = jm1.X;
                if (objD == jm1Var) {
                    return jm1Var;
                }
                jn6 jn6Var22 = (jn6) objD;
                List list22 = jn6Var22.a;
                size = list22.size();
                i2 = 0;
                while (i2 < size) {
                }
            }
        }
        return jn6Var22;
    }

    public static final Object h(vn6 vn6Var, fn5 fn5Var, o49 o49Var, ek1 ek1Var) {
        cu8 cu8Var = (cu8) vn6Var;
        cu8Var.getClass();
        Object objK = n72.k(vn6Var, new sa4(new yy2(eh9.A0(cu8Var).E0), fn5Var, o49Var, null), ek1Var);
        return objK == jm1.X ? objK : dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0076 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean i(sv2 sv2Var, s4 s4Var) {
        int iOrdinal = sv2Var.w1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv2 sv2VarE = a52.E(sv2Var);
                if (sv2VarE == null) {
                    qi0.p("ActiveParent must have a focusedChild");
                    return false;
                }
                int iOrdinal2 = sv2VarE.w1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                k91.d();
                                return false;
                            }
                            qi0.p("ActiveParent must have a focusedChild");
                            return false;
                        }
                    } else if (i(sv2VarE, s4Var) || t(sv2Var, sv2VarE, 2, s4Var) || (sv2VarE.t1().a && ((Boolean) s4Var.b(sv2VarE)).booleanValue())) {
                        return true;
                    }
                }
                return t(sv2Var, sv2VarE, 2, s4Var);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    k91.d();
                    return false;
                }
                if (!J(sv2Var, s4Var)) {
                    if (!(sv2Var.t1().a ? ((Boolean) s4Var.b(sv2Var)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return J(sv2Var, s4Var);
    }

    public static final int j(int i2) {
        if (i2 == 4 || i2 == 20 || i2 == 32) {
            return 16;
        }
        if (i2 == 35) {
            return 12;
        }
        if (i2 == 4098) {
            return 16;
        }
        if (i2 == 538982489) {
            return 8;
        }
        if (i2 == 540422489) {
            return 16;
        }
        if (i2 == 842094169) {
            return 12;
        }
        if (i2 == 1144402265 || i2 == 16) {
            return 16;
        }
        if (i2 == 17) {
            return 12;
        }
        switch (i2) {
            case 37:
                return 10;
            case 38:
                return 12;
            case 39:
                return 16;
            case 40:
            case 41:
                return 24;
            case 42:
                return 32;
            default:
                switch (i2) {
                    case 48:
                        return 16;
                    case 49:
                    case 50:
                    case 51:
                        return 32;
                    case 52:
                        return 64;
                    case 53:
                        return 8;
                    case 54:
                    case 55:
                        return 24;
                    case 56:
                        return 8;
                    case 57:
                        return 16;
                    case 58:
                        return 32;
                    case 59:
                        return 64;
                    case 60:
                        return 32;
                    default:
                        return -1;
                }
        }
    }

    public static final long k(int i2, int i3, int i4) {
        int iJ = j(i2);
        if (iJ <= 0 && i2 == 257) {
            iJ = 16;
        }
        if (iJ <= 0 && (i2 == 33 || i2 == 256 || i2 == 1212500294 || i2 == 1768253795 || i2 == 4101 || i2 == 4102)) {
            return (((i3 * 24) * i4) / 8) / 4;
        }
        if (iJ <= 0 && i2 == 34) {
            iJ = j(35);
        }
        return ((Math.max(iJ, 0) * i3) * i4) / 8;
    }

    public static final void l(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            ju1.m(u06.j(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void m(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            ju1.m(u06.j(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void n(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            df5.d(i4, u06.u("fromIndex: ", i2, ", toIndex: ", i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            qi0.n(u06.j(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final zq5 o(aq5 aq5Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = n62.N(Boolean.FALSE);
            b33Var.k0(objP);
        }
        zq5 zq5Var = (zq5) objP;
        byte b2 = 1;
        boolean z = (((i2 & 14) ^ 6) > 4 && b33Var.g(aq5Var)) || (i2 & 6) == 4;
        Object objP2 = b33Var.P();
        if (z || objP2 == zh0Var) {
            objP2 = new ru2(aq5Var, zq5Var, null, b2);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, aq5Var);
        return zq5Var;
    }

    public static final kt2 p(js2 js2Var, js2 js2Var2, js2 js2Var3, y13 y13Var) {
        return new kt2(new js2[]{js2Var, js2Var2, js2Var3}, y13Var, (byte) 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r3 == 1.0d) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap q(Drawable drawable, Bitmap.Config config, e68 e68Var, zo7 zo7Var, e68 e68Var2, boolean z) {
        Bitmap.Config config2 = config;
        zo7 zo7Var2 = zo7Var;
        e68 e68Var3 = e68Var2;
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap.getConfig() == ((config2 == null || config2 == Bitmap.Config.HARDWARE) ? Bitmap.Config.ARGB_8888 : config2)) {
                if (!z) {
                    long jD = y06.D(bitmap.getWidth(), bitmap.getHeight(), e68Var, zo7Var2, e68Var3);
                    double dE = y06.E(bitmap.getWidth(), bitmap.getHeight(), (int) (jD >> 32), (int) (jD & 4294967295L), zo7Var, e68Var3);
                    zo7Var2 = zo7Var;
                    e68Var3 = e68Var3;
                }
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iB = fo9.b(drawableMutate);
        if (iB <= 0) {
            iB = 512;
        }
        int iA = fo9.a(drawableMutate);
        int i2 = iA > 0 ? iA : 512;
        long jD2 = y06.D(iB, i2, e68Var, zo7Var2, e68Var3);
        int i3 = i2;
        int i4 = iB;
        double dE2 = y06.E(i4, i3, (int) (jD2 >> 32), (int) (jD2 & 4294967295L), zo7Var2, e68Var3);
        int iL0 = k75.l0(i4 * dE2);
        int iL02 = k75.l0(dE2 * i3);
        if (config2 == null || config2 == Bitmap.Config.HARDWARE) {
            config2 = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iL0, iL02, config2);
        Rect bounds = drawableMutate.getBounds();
        int i5 = bounds.left;
        int i6 = bounds.top;
        int i7 = bounds.right;
        int i8 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iL0, iL02);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i5, i6, i7, i8);
        return bitmapCreateBitmap;
    }

    public static final long r(long j2, boolean z, int i2, float f2) {
        int iH = ((z || i2 == 2 || i2 == 4 || i2 == 5) && qi1.d(j2)) ? qi1.h(j2) : Integer.MAX_VALUE;
        if (qi1.j(j2) != iH) {
            iH = v62.B(hk8.b(f2), qi1.j(j2), iH);
        }
        return s55.z(0, iH, 0, qi1.g(j2));
    }

    public static final boolean s(sv2 sv2Var, s4 s4Var) {
        int iOrdinal = sv2Var.w1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv2 sv2VarE = a52.E(sv2Var);
                if (sv2VarE != null) {
                    return s(sv2VarE, s4Var) || t(sv2Var, sv2VarE, 1, s4Var);
                }
                qi0.p("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return sv2Var.t1().a ? ((Boolean) s4Var.b(sv2Var)).booleanValue() : K(sv2Var, s4Var);
                }
                k91.d();
                return false;
            }
        }
        return K(sv2Var, s4Var);
    }

    public static final boolean t(final sv2 sv2Var, final sv2 sv2Var2, final int i2, final s4 s4Var) {
        if (M(sv2Var, sv2Var2, i2, s4Var)) {
            return true;
        }
        final sv2 sv2VarG = ((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).g();
        Boolean bool = (Boolean) y76.S(sv2Var, i2, new h13() { // from class: h06
            @Override // defpackage.h13
            public final Object b(Object obj) {
                jb0 jb0Var = (jb0) obj;
                sv2 sv2Var3 = sv2Var;
                if (sv2VarG != ((zu2) ((rg) eh9.B0(sv2Var3)).getFocusOwner()).g()) {
                    return Boolean.TRUE;
                }
                boolean zM = w22.M(sv2Var3, sv2Var2, i2, s4Var);
                Boolean boolValueOf = Boolean.valueOf(zM);
                if (zM || !jb0Var.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static Object u(Future future) {
        Object obj;
        w02.M(future.isDone(), "Future was expected to be done: %s", future);
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final hl3 v() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Equalizer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 20.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.h(14.0f, 6.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.l(-2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.n(12.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(6.0f, 20.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.n(-4.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.l(-2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.n(4.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(16.0f, 11.0f);
        w86VarD.n(7.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.n(-7.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.l(-2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 w() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.FastRewind", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(11.0f, 16.07f, 11.0f, 7.93f);
        w86VarG.e(0.0f, -0.81f, -0.91f, -1.28f, -1.58f, -0.82f);
        w86VarG.i(-5.77f, 4.07f);
        w86VarG.e(-0.56f, 0.4f, -0.56f, 1.24f, 0.0f, 1.63f);
        w86VarG.i(5.77f, 4.07f);
        w86VarG.e(0.67f, 0.47f, 1.58f, 0.0f, 1.58f, -0.81f);
        w86VarG.c();
        w86VarG.j(12.66f, 12.82f);
        w86VarG.i(5.77f, 4.07f);
        w86VarG.e(0.66f, 0.47f, 1.58f, -0.01f, 1.58f, -0.82f);
        w86VarG.h(20.01f, 7.93f);
        w86VarG.e(0.0f, -0.81f, -0.91f, -1.28f, -1.58f, -0.82f);
        w86VarG.i(-5.77f, 4.07f);
        w86VarG.e(-0.57f, 0.4f, -0.57f, 1.24f, 0.0f, 1.64f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 x() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.HideImage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new d96(19.0f, 3.0f));
        arrayList.add(new b96(5.83f));
        arrayList.add(new c96(21.0f, 18.17f));
        arrayList.add(new q96(5.0f));
        arrayList.add(new a96(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f));
        arrayList.add(z86.c);
        gl3.c(gl3Var, arrayList, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(3.51f, 3.51f);
        w86VarD.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.h(3.0f, 5.83f);
        w86VarD.m(19.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.g(13.17f);
        w86VarD.i(0.9f, 0.9f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarD.h(3.51f, 3.51f);
        w86VarD.c();
        w86VarD.j(7.0f, 17.0f);
        w86VarD.e(-0.41f, 0.0f, -0.65f, -0.47f, -0.4f, -0.8f);
        w86VarD.i(2.0f, -2.67f);
        w86VarD.e(0.2f, -0.27f, 0.6f, -0.27f, 0.8f, 0.0f);
        w86VarD.h(11.25f, 16.0f);
        w86VarD.i(0.82f, -1.1f);
        w86VarD.i(2.1f, 2.1f);
        w86VarD.f(7.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 y() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.LockOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 13.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.l(0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.l(-0.9f, -2.0f, -2.0f, -2.0f);
        um2.x(w86VarD, 18.0f, 8.0f, -1.0f);
        w86VarD.h(17.0f, 6.0f);
        w86VarD.e(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        w86VarD.e(-2.28f, 0.0f, -4.27f, 1.54f, -4.84f, 3.75f);
        w86VarD.e(-0.14f, 0.54f, 0.18f, 1.08f, 0.72f, 1.22f);
        w86VarD.e(0.53f, 0.14f, 1.08f, -0.18f, 1.22f, -0.72f);
        w86VarD.d(9.44f, 3.93f, 10.63f, 3.0f, 12.0f, 3.0f);
        w86VarD.e(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        w86VarD.n(2.0f);
        w86VarD.h(6.0f, 8.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.n(10.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.g(12.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.h(20.0f, 10.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.c();
        w86VarD.j(18.0f, 19.0f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.h(7.0f, 20.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.n(-8.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(10.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(8.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 z() {
        hl3 hl3Var = e;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.ManageSearch", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(6.0f, 9.0f);
        w86Var.f(3.0f);
        w86Var.d(2.45f, 9.0f, 2.0f, 8.55f, 2.0f, 8.0f);
        w86Var.n(0.0f);
        w86Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86Var.g(3.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.n(0.0f);
        w86Var.d(7.0f, 8.55f, 6.55f, 9.0f, 6.0f, 9.0f);
        w86Var.c();
        w86Var.j(6.0f, 12.0f);
        w86Var.f(3.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(0.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(3.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(0.0f);
        w86Var.d(7.0f, 12.45f, 6.55f, 12.0f, 6.0f, 12.0f);
        w86Var.c();
        w86Var.j(19.88f, 18.29f);
        w86Var.i(-3.12f, -3.12f);
        w86Var.e(-0.86f, 0.56f, -1.89f, 0.88f, -3.0f, 0.82f);
        w86Var.e(-2.37f, -0.11f, -4.4f, -1.96f, -4.72f, -4.31f);
        w86Var.d(8.6f, 8.33f, 11.49f, 5.5f, 14.87f, 6.07f);
        w86Var.e(1.95f, 0.33f, 3.57f, 1.85f, 4.0f, 3.78f);
        w86Var.e(0.33f, 1.46f, 0.01f, 2.82f, -0.7f, 3.9f);
        w86Var.i(3.13f, 3.13f);
        w86Var.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        w86Var.i(0.0f, 0.0f);
        w86Var.d(20.91f, 18.68f, 20.27f, 18.68f, 19.88f, 18.29f);
        w86Var.c();
        w86Var.j(17.0f, 11.0f);
        w86Var.e(0.0f, -1.65f, -1.35f, -3.0f, -3.0f, -3.0f);
        w86Var.l(-3.0f, 1.35f, -3.0f, 3.0f);
        w86Var.l(1.35f, 3.0f, 3.0f, 3.0f);
        w86Var.k(17.0f, 12.65f, 17.0f, 11.0f);
        um2.x(w86Var, 3.0f, 19.0f, 8.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(0.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.f(3.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(0.0f);
        w86Var.d(2.0f, 18.55f, 2.45f, 19.0f, 3.0f, 19.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        e = hl3VarD;
        return hl3VarD;
    }
}
