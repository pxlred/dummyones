package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zh6 {
    public static final zh6 H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public final int A;
    public final wc5 B;
    public final long C;
    public final long D;
    public final long E;
    public final id9 F;
    public final bd9 G;
    public final vf6 a;
    public final int b;
    public final sy7 c;
    public final mh6 d;
    public final mh6 e;
    public final int f;
    public final cg6 g;
    public final int h;
    public final boolean i;
    public final la9 j;
    public final int k;
    public final it9 l;
    public final wc5 m;
    public final float n;
    public final float o;
    public final int p;
    public final ty q;
    public final lq1 r;
    public final q12 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        sy7 sy7Var = sy7.l;
        mh6 mh6Var = sy7.k;
        cg6 cg6Var = cg6.d;
        it9 it9Var = it9.d;
        ha9 ha9Var = la9.a;
        wc5 wc5Var = wc5.L;
        H = new zh6(null, 0, sy7Var, mh6Var, mh6Var, 0, cg6Var, 0, false, it9Var, ha9Var, 0, wc5Var, 1.0f, 1.0f, ty.i, 0, lq1.d, q12.e, 0, false, false, 1, 0, 1, false, false, wc5Var, 5000L, 15000L, 3000L, id9.b, bd9.J);
        String str = ao9.a;
        I = Integer.toString(1, 36);
        J = Integer.toString(2, 36);
        K = Integer.toString(3, 36);
        L = Integer.toString(4, 36);
        M = Integer.toString(5, 36);
        N = Integer.toString(6, 36);
        O = Integer.toString(7, 36);
        P = Integer.toString(33, 36);
        Q = Integer.toString(8, 36);
        R = Integer.toString(9, 36);
        S = Integer.toString(10, 36);
        T = Integer.toString(11, 36);
        U = Integer.toString(12, 36);
        V = Integer.toString(13, 36);
        W = Integer.toString(14, 36);
        X = Integer.toString(15, 36);
        Y = Integer.toString(16, 36);
        Z = Integer.toString(17, 36);
        a0 = Integer.toString(18, 36);
        b0 = Integer.toString(19, 36);
        c0 = Integer.toString(20, 36);
        d0 = Integer.toString(21, 36);
        e0 = Integer.toString(22, 36);
        f0 = Integer.toString(23, 36);
        g0 = Integer.toString(24, 36);
        h0 = Integer.toString(25, 36);
        i0 = Integer.toString(26, 36);
        j0 = Integer.toString(27, 36);
        k0 = Integer.toString(28, 36);
        l0 = Integer.toString(29, 36);
        m0 = Integer.toString(30, 36);
        n0 = Integer.toString(31, 36);
        o0 = Integer.toString(32, 36);
        p0 = Integer.toString(34, 36);
    }

    public zh6(vf6 vf6Var, int i, sy7 sy7Var, mh6 mh6Var, mh6 mh6Var2, int i2, cg6 cg6Var, int i3, boolean z, it9 it9Var, la9 la9Var, int i4, wc5 wc5Var, float f, float f2, ty tyVar, int i5, lq1 lq1Var, q12 q12Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, wc5 wc5Var2, long j, long j2, long j3, id9 id9Var, bd9 bd9Var) {
        this.a = vf6Var;
        this.b = i;
        this.c = sy7Var;
        this.d = mh6Var;
        this.e = mh6Var2;
        this.f = i2;
        this.g = cg6Var;
        this.h = i3;
        this.i = z;
        this.l = it9Var;
        this.j = la9Var;
        this.k = i4;
        this.m = wc5Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = tyVar;
        this.r = lq1Var;
        this.s = q12Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = wc5Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = id9Var;
        this.G = bd9Var;
    }

    public static zh6 r(int i, Bundle bundle) {
        vf6 vf6Var;
        jd7 jd7VarM;
        jd7 jd7VarM2;
        la9 ja9Var;
        la9 la9Var;
        int i2;
        it9 it9Var;
        wc5 wc5Var;
        float f;
        it9 it9Var2;
        jd7 jd7VarF;
        lq1 lq1Var;
        lq1 lq1Var2;
        q12 q12VarD;
        int i3;
        long j;
        jd7 jd7VarM3;
        id9 id9Var;
        IBinder binder = bundle.getBinder(o0);
        if (binder instanceof yh6) {
            return ((yh6) binder).g;
        }
        Bundle bundle2 = bundle.getBundle(a0);
        byte b = 1;
        if (bundle2 == null) {
            vf6Var = null;
        } else {
            String string = bundle2.getString(vf6.j0);
            String string2 = bundle2.getString(vf6.k0);
            String string3 = bundle2.getString(vf6.l0);
            if (!TextUtils.isEmpty(string2)) {
                try {
                    Class<?> cls = Class.forName(string2, true, vf6.class.getClassLoader());
                    remoteException = Throwable.class.isAssignableFrom(cls) ? (Throwable) cls.getConstructor(String.class).newInstance(string3) : null;
                    if (remoteException == null) {
                        remoteException = new RemoteException(string3);
                    }
                } catch (Throwable unused) {
                    remoteException = new RemoteException(string3);
                }
            }
            Throwable th = remoteException;
            int i4 = bundle2.getInt(vf6.h0, 1000);
            Bundle bundleK = ao9.k(bundle2.getBundle(vf6.m0));
            if (bundleK == null) {
                bundleK = Bundle.EMPTY;
            }
            vf6Var = new vf6(string, th, i4, bundleK, bundle2.getLong(vf6.i0, SystemClock.elapsedRealtime()));
        }
        int i5 = bundle.getInt(c0, 0);
        Bundle bundle3 = bundle.getBundle(b0);
        sy7 sy7VarB = bundle3 == null ? sy7.l : sy7.b(i, bundle3);
        Bundle bundle4 = bundle.getBundle(d0);
        mh6 mh6VarC = bundle4 == null ? sy7.k : mh6.c(i, bundle4);
        Bundle bundle5 = bundle.getBundle(e0);
        mh6 mh6VarC2 = bundle5 == null ? sy7.k : mh6.c(i, bundle5);
        int i6 = bundle.getInt(f0, 0);
        Bundle bundle6 = bundle.getBundle(I);
        cg6 cg6Var = bundle6 == null ? cg6.d : new cg6(bundle6.getFloat(cg6.e, 1.0f), bundle6.getFloat(cg6.f, 1.0f));
        int i7 = bundle.getInt(J, 0);
        boolean z = bundle.getBoolean(K, false);
        Bundle bundle7 = bundle.getBundle(L);
        if (bundle7 == null) {
            ja9Var = la9.a;
        } else {
            wk2 wk2Var = new wk2(i, b);
            IBinder binder2 = bundle7.getBinder(la9.b);
            if (binder2 == null) {
                xt2 xt2Var = fm3.Y;
                jd7VarM = jd7.i0;
            } else {
                jd7VarM = sg0.M(wk2Var, tg0.a(binder2));
            }
            wk2 wk2Var2 = new wk2(i, (byte) 2);
            IBinder binder3 = bundle7.getBinder(la9.c);
            if (binder3 == null) {
                xt2 xt2Var2 = fm3.Y;
                jd7VarM2 = jd7.i0;
            } else {
                jd7VarM2 = sg0.M(wk2Var2, tg0.a(binder3));
            }
            int[] intArray = bundle7.getIntArray(la9.d);
            if (intArray == null) {
                int i8 = jd7VarM.h0;
                int[] iArr = new int[i8];
                for (int i9 = 0; i9 < i8; i9++) {
                    iArr[i9] = i9;
                }
                intArray = iArr;
            }
            ja9Var = new ja9(jd7VarM, jd7VarM2, intArray);
        }
        int i10 = bundle.getInt(n0, 0);
        Bundle bundle8 = bundle.getBundle(M);
        if (bundle8 == null) {
            it9Var = it9.d;
            la9Var = ja9Var;
            i2 = i10;
        } else {
            la9Var = ja9Var;
            i2 = i10;
            it9Var = new it9(bundle8.getFloat(it9.g, 1.0f), bundle8.getInt(it9.e, 0), bundle8.getInt(it9.f, 0));
        }
        Bundle bundle9 = bundle.getBundle(N);
        wc5 wc5VarB = bundle9 == null ? wc5.L : wc5.b(i, bundle9);
        float f2 = bundle.getFloat(O, 1.0f);
        float f3 = bundle.getFloat(P, 1.0f);
        int i11 = bundle.getInt(p0, 0);
        Bundle bundle10 = bundle.getBundle(Q);
        ty tyVarA = bundle10 == null ? ty.i : ty.a(bundle10);
        Bundle bundle11 = bundle.getBundle(g0);
        if (bundle11 == null) {
            lq1Var = lq1.d;
            wc5Var = wc5VarB;
            f = f2;
            it9Var2 = it9Var;
        } else {
            ArrayList parcelableArrayList = bundle11.getParcelableArrayList(lq1.e);
            if (parcelableArrayList == null) {
                xt2 xt2Var3 = fm3.Y;
                jd7VarF = jd7.i0;
                wc5Var = wc5VarB;
                f = f2;
                it9Var2 = it9Var;
            } else {
                wc5Var = wc5VarB;
                cm3 cm3VarJ = fm3.j();
                f = f2;
                it9Var2 = it9Var;
                for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                    Bundle bundle12 = (Bundle) parcelableArrayList.get(i12);
                    bundle12.getClass();
                    cm3VarJ.c(kq1.a(bundle12));
                }
                jd7VarF = cm3VarJ.f();
            }
            lq1Var = new lq1(jd7VarF, bundle11.getLong(lq1.f));
        }
        Bundle bundle13 = bundle.getBundle(R);
        if (bundle13 == null) {
            q12VarD = q12.e;
            lq1Var2 = lq1Var;
        } else {
            int i13 = bundle13.getInt(q12.f, 0);
            int i14 = bundle13.getInt(q12.g, 0);
            lq1Var2 = lq1Var;
            int i15 = bundle13.getInt(q12.h, 0);
            String string4 = bundle13.getString(q12.i);
            h21 h21Var = new h21(i13);
            h21Var.Z = i14;
            h21Var.h0 = i15;
            w02.A(i13 != 0 || string4 == null);
            h21Var.i0 = string4;
            q12VarD = h21Var.d();
        }
        int i16 = bundle.getInt(S, 0);
        boolean z2 = bundle.getBoolean(T, false);
        boolean z3 = bundle.getBoolean(U, false);
        int i17 = bundle.getInt(V, 1);
        int i18 = bundle.getInt(W, 0);
        int i19 = bundle.getInt(X, 1);
        boolean z4 = bundle.getBoolean(Y, false);
        boolean z5 = bundle.getBoolean(Z, false);
        Bundle bundle14 = bundle.getBundle(h0);
        wc5 wc5VarB2 = bundle14 == null ? wc5.L : wc5.b(i, bundle14);
        q12 q12Var = q12VarD;
        long j2 = bundle.getLong(i0, i < 4 ? 0L : 5000L);
        long j3 = bundle.getLong(j0, i < 4 ? 0L : 15000L);
        if (i < 4) {
            i3 = i16;
            j = 0;
        } else {
            i3 = i16;
            j = 3000;
        }
        long j4 = bundle.getLong(k0, j);
        Bundle bundle15 = bundle.getBundle(m0);
        if (bundle15 == null) {
            id9Var = id9.b;
        } else {
            ArrayList parcelableArrayList2 = bundle15.getParcelableArrayList(id9.c);
            if (parcelableArrayList2 == null) {
                xt2 xt2Var4 = fm3.Y;
                jd7VarM3 = jd7.i0;
            } else {
                jd7VarM3 = sg0.M(new xg0((byte) 22), parcelableArrayList2);
            }
            id9Var = new id9(jd7VarM3);
        }
        Bundle bundle16 = bundle.getBundle(l0);
        return new zh6(vf6Var, i5, sy7VarB, mh6VarC, mh6VarC2, i6, cg6Var, i7, z, it9Var2, la9Var, i2, wc5Var, f, f3, tyVarA, i11, lq1Var2, q12Var, i3, z2, z3, i17, i18, i19, z4, z5, wc5VarB2, j2, j3, j4, id9Var, bundle16 == null ? bd9.J : bd9.b(bundle16));
    }

    public final zh6 a(ty tyVar) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, tyVar, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 b(id9 id9Var) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, id9Var, this.G);
    }

    public final zh6 c(int i, boolean z) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, i, z, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 d(int i, int i2, boolean z) {
        int i3 = this.A;
        boolean z2 = i3 == 3 && z && i2 == 0;
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 e(cg6 cg6Var) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, cg6Var, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 f(int i, vf6 vf6Var) {
        boolean z = this.v;
        int i2 = this.z;
        boolean z2 = i == 3 && z && i2 == 0;
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(vf6Var, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, this.w, i2, i, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 g(wc5 wc5Var) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, wc5Var, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 h(int i, mh6 mh6Var, mh6 mh6Var2) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, mh6Var, mh6Var2, i, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 i(int i) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, i, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 j(sy7 sy7Var) {
        la9 la9Var = this.j;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 k(boolean z) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, z, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 l(la9 la9Var) {
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 m(w47 w47Var, int i) {
        sy7 sy7Var = this.c;
        mh6 mh6Var = sy7Var.a;
        sy7 sy7Var2 = new sy7(new mh6(mh6Var.a, i, mh6Var.c, mh6Var.d, mh6Var.e, mh6Var.f, mh6Var.g, mh6Var.h, mh6Var.i), sy7Var.b, sy7Var.c, sy7Var.d, sy7Var.e, sy7Var.f, sy7Var.g, sy7Var.h, sy7Var.i, sy7Var.j);
        w02.L(w47Var.p() || sy7Var2.a.b < w47Var.o());
        return new zh6(this.a, this.b, sy7Var2, this.d, this.e, this.f, this.g, this.h, this.i, this.l, w47Var, 0, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 n(la9 la9Var, sy7 sy7Var, int i) {
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 o(bd9 bd9Var) {
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, bd9Var);
    }

    public final zh6 p(float f) {
        float f2 = f != 0.0f ? f : this.n;
        la9 la9Var = this.j;
        boolean zP = la9Var.p();
        sy7 sy7Var = this.c;
        w02.L(zP || sy7Var.a.b < la9Var.o());
        return new zh6(this.a, this.b, sy7Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, this.m, f, f2, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final zh6 q(jh6 jh6Var, boolean z, boolean z2) {
        float f;
        float f2;
        int i;
        boolean z3;
        int i2;
        boolean zA = jh6Var.a(16);
        boolean zA2 = jh6Var.a(17);
        sy7 sy7Var = this.c;
        sy7 sy7VarA = sy7Var.a(zA, zA2);
        mh6 mh6VarB = this.d.b(zA, zA2);
        mh6 mh6VarB2 = this.e.b(zA, zA2);
        boolean z4 = true;
        la9 ja9Var = this.j;
        if (!zA2 && zA && !ja9Var.p()) {
            int i3 = sy7Var.a.b;
            if (ja9Var.o() != 1) {
                ka9 ka9VarM = ja9Var.m(i3, new ka9(), 0L);
                cm3 cm3VarJ = fm3.j();
                int i4 = ka9VarM.l;
                while (true) {
                    i2 = ka9VarM.m;
                    if (i4 > i2) {
                        break;
                    }
                    ia9 ia9VarF = ja9Var.f(i4, new ia9(), true);
                    ia9VarF.c = 0;
                    cm3VarJ.c(ia9VarF);
                    i4++;
                }
                ka9VarM.m = i2 - ka9VarM.l;
                ka9VarM.l = 0;
                ja9Var = new ja9(fm3.n(ka9VarM), cm3VarJ.f(), new int[]{0});
            }
        } else if (z || !zA2) {
            ja9Var = la9.a;
        }
        la9 la9Var = ja9Var;
        wc5 wc5Var = !jh6Var.a(18) ? wc5.L : this.m;
        if (jh6Var.a(22)) {
            f = this.n;
            f2 = this.o;
        } else {
            f = 1.0f;
            f2 = 1.0f;
        }
        ty tyVar = !jh6Var.a(21) ? ty.i : this.q;
        lq1 lq1Var = !jh6Var.a(28) ? lq1.d : this.r;
        if (jh6Var.a(23)) {
            i = this.t;
            z3 = this.u;
        } else {
            i = 0;
            z3 = false;
        }
        wc5 wc5Var2 = !jh6Var.a(18) ? wc5.L : this.B;
        id9 id9Var = (z2 || !jh6Var.a(30)) ? id9.b : this.F;
        if (!la9Var.p() && sy7VarA.a.b >= la9Var.o()) {
            z4 = false;
        }
        w02.L(z4);
        return new zh6(this.a, this.b, sy7VarA, mh6VarB, mh6VarB2, this.f, this.g, this.h, this.i, this.l, la9Var, this.k, wc5Var, f, f2, tyVar, this.p, lq1Var, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, wc5Var2, this.C, this.D, this.E, id9Var, this.G);
    }

    public final fc5 s() {
        la9 la9Var = this.j;
        if (la9Var.p()) {
            return null;
        }
        return la9Var.m(this.c.a.b, new ka9(), 0L).b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v28 */
    public final Bundle t(int i) {
        Bundle bundle;
        long j;
        int i2;
        boolean z;
        Bundle bundle2;
        ArrayList arrayList;
        la9 la9Var;
        int i3;
        ia9 ia9Var;
        int i4;
        int i5;
        Bundle bundle3;
        la9 la9Var2;
        String str;
        int i6;
        long j2;
        int i7 = i;
        Bundle bundle4 = new Bundle();
        vf6 vf6Var = this.a;
        if (vf6Var != null) {
            Bundle bundle5 = new Bundle();
            bundle5.putInt(vf6.h0, vf6Var.X);
            bundle5.putLong(vf6.i0, vf6Var.Y);
            bundle5.putString(vf6.j0, vf6Var.getMessage());
            bundle5.putBundle(vf6.m0, vf6Var.Z);
            Throwable cause = vf6Var.getCause();
            if (cause != null) {
                bundle5.putString(vf6.k0, cause.getClass().getName());
                bundle5.putString(vf6.l0, cause.getMessage());
            }
            bundle4.putBundle(a0, bundle5);
        }
        int i8 = this.b;
        if (i8 != 0) {
            bundle4.putInt(c0, i8);
        }
        sy7 sy7Var = this.c;
        if (i7 < 3 || !sy7Var.equals(sy7.l)) {
            bundle4.putBundle(b0, sy7Var.c(i7));
        }
        mh6 mh6Var = this.d;
        if (i7 < 3 || !sy7.k.a(mh6Var)) {
            bundle4.putBundle(d0, mh6Var.d(i7));
        }
        mh6 mh6Var2 = this.e;
        if (i7 < 3 || !sy7.k.a(mh6Var2)) {
            bundle4.putBundle(e0, mh6Var2.d(i7));
        }
        int i9 = this.f;
        if (i9 != 0) {
            bundle4.putInt(f0, i9);
        }
        cg6 cg6Var = cg6.d;
        cg6 cg6Var2 = this.g;
        if (!cg6Var2.equals(cg6Var)) {
            Bundle bundle6 = new Bundle();
            bundle6.putFloat(cg6.e, cg6Var2.a);
            bundle6.putFloat(cg6.f, cg6Var2.b);
            bundle4.putBundle(I, bundle6);
        }
        int i10 = this.h;
        if (i10 != 0) {
            bundle4.putInt(J, i10);
        }
        boolean z2 = this.i;
        if (z2) {
            bundle4.putBoolean(K, z2);
        }
        ha9 ha9Var = la9.a;
        la9 la9Var3 = this.j;
        boolean z3 = false;
        long j3 = 0;
        if (la9Var3.equals(ha9Var)) {
            bundle = bundle4;
            j = 0;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int iO = la9Var3.o();
            ka9 ka9Var = new ka9();
            int i11 = 0;
            while (i11 < iO) {
                ka9 ka9VarM = la9Var3.m(i11, ka9Var, j3);
                ka9VarM.getClass();
                Bundle bundle7 = new Bundle();
                long j4 = j3;
                if (!fc5.g.equals(ka9VarM.b)) {
                    bundle7.putBundle(ka9.r, ka9VarM.b.c(i7, false));
                }
                long j5 = ka9VarM.c;
                if (j5 != -9223372036854775807L) {
                    j2 = -9223372036854775807L;
                    bundle7.putLong(ka9.s, j5);
                } else {
                    j2 = -9223372036854775807L;
                }
                long j6 = ka9VarM.d;
                if (j6 != j2) {
                    bundle7.putLong(ka9.t, j6);
                }
                long j7 = ka9VarM.e;
                if (j7 != j2) {
                    bundle7.putLong(ka9.u, j7);
                }
                boolean z4 = ka9VarM.f;
                if (z4) {
                    bundle7.putBoolean(ka9.v, z4);
                }
                boolean z5 = ka9VarM.g;
                if (z5) {
                    bundle7.putBoolean(ka9.w, z5);
                }
                ac5 ac5Var = ka9VarM.h;
                if (ac5Var != null) {
                    bundle7.putBundle(ka9.x, ac5Var.c());
                }
                boolean z6 = ka9VarM.i;
                if (z6) {
                    bundle7.putBoolean(ka9.y, z6);
                }
                long j8 = ka9VarM.j;
                if (j8 != j4) {
                    bundle7.putLong(ka9.z, j8);
                }
                long j9 = ka9VarM.k;
                if (j9 != j2) {
                    bundle7.putLong(ka9.A, j9);
                }
                int i12 = ka9VarM.l;
                if (i12 != 0) {
                    bundle7.putInt(ka9.B, i12);
                }
                int i13 = ka9VarM.m;
                if (i13 != 0) {
                    bundle7.putInt(ka9.C, i13);
                }
                long j10 = ka9VarM.n;
                if (j10 != j4) {
                    bundle7.putLong(ka9.D, j10);
                }
                arrayList2.add(bundle7);
                i11++;
                j3 = j4;
            }
            j = j3;
            ArrayList arrayList3 = new ArrayList();
            int iH = la9Var3.h();
            ia9 ia9Var2 = new ia9();
            int i14 = 0;
            while (i14 < iH) {
                ia9 ia9VarF = la9Var3.f(i14, ia9Var2, z3);
                ia9VarF.getClass();
                Bundle bundle8 = new Bundle();
                int i15 = ia9VarF.c;
                if (i15 != 0) {
                    bundle8.putInt(ia9.h, i15);
                }
                long j11 = ia9VarF.d;
                if (j11 != -9223372036854775807L) {
                    z = z3;
                    bundle8.putLong(ia9.i, j11);
                } else {
                    z = z3;
                }
                long j12 = ia9VarF.e;
                if (j12 != j) {
                    bundle8.putLong(ia9.j, j12);
                }
                boolean z7 = ia9VarF.f;
                if (z7) {
                    bundle8.putBoolean(ia9.k, z7);
                }
                if (ia9VarF.g.equals(ga.f)) {
                    bundle2 = bundle4;
                    arrayList = arrayList2;
                    la9Var = la9Var3;
                    i3 = iH;
                    ia9Var = ia9Var2;
                    i4 = i14;
                } else {
                    String str2 = ia9.l;
                    ga gaVar = ia9VarF.g;
                    Bundle bundle9 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    ea[] eaVarArr = gaVar.e;
                    i3 = iH;
                    int length = eaVarArr.length;
                    ?? r6 = z;
                    while (r6 < length) {
                        int i16 = r6;
                        ea eaVar = eaVarArr[i16];
                        eaVar.getClass();
                        int i17 = length;
                        Bundle bundle10 = new Bundle();
                        ia9 ia9Var3 = ia9Var2;
                        Bundle bundle11 = bundle4;
                        ArrayList arrayList5 = arrayList2;
                        bundle10.putLong(ea.m, eaVar.a);
                        bundle10.putInt(ea.n, eaVar.b);
                        bundle10.putInt(ea.t, eaVar.c);
                        bundle10.putParcelableArrayList(ea.o, new ArrayList<>(Arrays.asList(eaVar.d)));
                        String str3 = ea.u;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        fc5[] fc5VarArr = eaVar.e;
                        int i18 = i14;
                        int length2 = fc5VarArr.length;
                        ?? r10 = z;
                        while (true) {
                            Bundle bundleC = null;
                            if (r10 >= length2) {
                                break;
                            }
                            int i19 = r10;
                            fc5 fc5Var = fc5VarArr[i19];
                            if (fc5Var == null) {
                                i6 = length2;
                            } else {
                                i6 = length2;
                                bundleC = fc5Var.c(i7, true);
                            }
                            arrayList6.add(bundleC);
                            length2 = i6;
                            r10 = i19 + 1;
                        }
                        bundle10.putParcelableArrayList(str3, arrayList6);
                        bundle10.putIntArray(ea.p, eaVar.f);
                        bundle10.putLongArray(ea.q, eaVar.g);
                        bundle10.putLong(ea.r, eaVar.j);
                        bundle10.putBoolean(ea.s, eaVar.k);
                        bundle10.putStringArrayList(ea.v, new ArrayList<>(Arrays.asList(eaVar.h)));
                        String str4 = ea.x;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        fa[] faVarArr = eaVar.i;
                        int length3 = faVarArr.length;
                        ?? r102 = z;
                        while (r102 < length3) {
                            int i20 = r102;
                            fa faVar = faVarArr[i20];
                            if (faVar == null) {
                                la9Var2 = la9Var3;
                                str = str2;
                                i5 = length3;
                                bundle3 = null;
                            } else {
                                i5 = length3;
                                bundle3 = new Bundle();
                                la9Var2 = la9Var3;
                                str = str2;
                                bundle3.putLong(fa.d, faVar.a);
                                bundle3.putLong(fa.e, faVar.b);
                                bundle3.putString(fa.f, faVar.c);
                            }
                            arrayList7.add(bundle3);
                            length3 = i5;
                            la9Var3 = la9Var2;
                            str2 = str;
                            r102 = i20 + 1;
                        }
                        bundle10.putParcelableArrayList(str4, arrayList7);
                        bundle10.putBoolean(ea.w, eaVar.l);
                        arrayList4.add(bundle10);
                        i7 = i;
                        length = i17;
                        ia9Var2 = ia9Var3;
                        bundle4 = bundle11;
                        arrayList2 = arrayList5;
                        i14 = i18;
                        r6 = i16 + 1;
                    }
                    bundle2 = bundle4;
                    arrayList = arrayList2;
                    la9Var = la9Var3;
                    String str5 = str2;
                    ia9Var = ia9Var2;
                    i4 = i14;
                    if (!arrayList4.isEmpty()) {
                        bundle9.putParcelableArrayList(ga.h, arrayList4);
                    }
                    long j13 = gaVar.b;
                    if (j13 != j) {
                        bundle9.putLong(ga.i, j13);
                    }
                    long j14 = gaVar.c;
                    if (j14 != -9223372036854775807L) {
                        bundle9.putLong(ga.j, j14);
                    }
                    int i21 = gaVar.d;
                    if (i21 != 0) {
                        bundle9.putInt(ga.k, i21);
                    }
                    bundle8.putBundle(str5, bundle9);
                }
                arrayList3.add(bundle8);
                i14 = i4 + 1;
                i7 = i;
                z3 = z;
                iH = i3;
                ia9Var2 = ia9Var;
                bundle4 = bundle2;
                arrayList2 = arrayList;
                la9Var3 = la9Var;
            }
            Bundle bundle12 = bundle4;
            ArrayList arrayList8 = arrayList2;
            la9 la9Var4 = la9Var3;
            int i22 = z3;
            int[] iArr = new int[iO];
            boolean z8 = true;
            if (iO > 0) {
                iArr[i22] = la9Var4.a(true);
            }
            int i23 = 1;
            while (i23 < iO) {
                iArr[i23] = la9Var4.e(iArr[i23 - 1], i22, z8);
                i23++;
                z8 = true;
                i22 = 0;
            }
            Bundle bundle13 = new Bundle();
            bundle13.putBinder(la9.b, new tg0(arrayList8));
            bundle13.putBinder(la9.c, new tg0(arrayList3));
            bundle13.putIntArray(la9.d, iArr);
            bundle = bundle12;
            bundle.putBundle(L, bundle13);
        }
        int i24 = this.k;
        if (i24 != 0) {
            bundle.putInt(n0, i24);
        }
        it9 it9Var = it9.d;
        it9 it9Var2 = this.l;
        if (!it9Var2.equals(it9Var)) {
            Bundle bundle14 = new Bundle();
            int i25 = it9Var2.a;
            if (i25 != 0) {
                bundle14.putInt(it9.e, i25);
            }
            int i26 = it9Var2.b;
            if (i26 != 0) {
                bundle14.putInt(it9.f, i26);
            }
            float f = it9Var2.c;
            if (f != 1.0f) {
                bundle14.putFloat(it9.g, f);
            }
            bundle.putBundle(M, bundle14);
        }
        wc5 wc5Var = wc5.L;
        wc5 wc5Var2 = this.m;
        if (wc5Var2.equals(wc5Var)) {
            i2 = i;
        } else {
            i2 = i;
            bundle.putBundle(N, wc5Var2.c(i2));
        }
        float f2 = this.n;
        if (f2 != 1.0f) {
            bundle.putFloat(O, f2);
        }
        float f3 = this.o;
        if (f3 != 1.0f) {
            bundle.putFloat(P, f3);
        }
        int i27 = this.p;
        if (i27 != 0) {
            bundle.putInt(p0, i27);
        }
        ty tyVar = ty.i;
        ty tyVar2 = this.q;
        if (!tyVar2.equals(tyVar)) {
            bundle.putBundle(Q, tyVar2.d());
        }
        lq1 lq1Var = lq1.d;
        lq1 lq1Var2 = this.r;
        if (!lq1Var2.equals(lq1Var)) {
            Bundle bundle15 = new Bundle();
            String str6 = lq1.e;
            jd7 jd7Var = lq1Var2.a;
            cm3 cm3VarJ = fm3.j();
            for (int i28 = 0; i28 < jd7Var.h0; i28++) {
                if (((kq1) jd7Var.get(i28)).d == null) {
                    cm3VarJ.c((kq1) jd7Var.get(i28));
                }
            }
            jd7 jd7VarF = cm3VarJ.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(jd7VarF.h0);
            xt2 xt2VarListIterator = jd7VarF.listIterator(0);
            while (xt2VarListIterator.hasNext()) {
                kq1 kq1Var = (kq1) xt2VarListIterator.next();
                Bundle bundleB = kq1Var.b();
                Bitmap bitmap = kq1Var.d;
                if (bitmap != null) {
                    bundleB.putParcelable(kq1.w, bitmap);
                }
                arrayList9.add(bundleB);
            }
            bundle15.putParcelableArrayList(str6, arrayList9);
            bundle15.putLong(lq1.f, lq1Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        q12 q12Var = q12.e;
        q12 q12Var2 = this.s;
        if (!q12Var2.equals(q12Var)) {
            Bundle bundle16 = new Bundle();
            int i29 = q12Var2.a;
            if (i29 != 0) {
                bundle16.putInt(q12.f, i29);
            }
            int i30 = q12Var2.b;
            if (i30 != 0) {
                bundle16.putInt(q12.g, i30);
            }
            int i31 = q12Var2.c;
            if (i31 != 0) {
                bundle16.putInt(q12.h, i31);
            }
            String str7 = q12Var2.d;
            if (str7 != null) {
                bundle16.putString(q12.i, str7);
            }
            bundle.putBundle(R, bundle16);
        }
        int i32 = this.t;
        if (i32 != 0) {
            bundle.putInt(S, i32);
        }
        boolean z9 = this.u;
        if (z9) {
            bundle.putBoolean(T, z9);
        }
        boolean z10 = this.v;
        if (z10) {
            bundle.putBoolean(U, z10);
        }
        int i33 = this.w;
        if (i33 != 1) {
            bundle.putInt(V, i33);
        }
        int i34 = this.z;
        if (i34 != 0) {
            bundle.putInt(W, i34);
        }
        int i35 = this.A;
        if (i35 != 1) {
            bundle.putInt(X, i35);
        }
        boolean z11 = this.x;
        if (z11) {
            bundle.putBoolean(Y, z11);
        }
        boolean z12 = this.y;
        if (z12) {
            bundle.putBoolean(Z, z12);
        }
        wc5 wc5Var3 = wc5.L;
        wc5 wc5Var4 = this.B;
        if (!wc5Var4.equals(wc5Var3)) {
            bundle.putBundle(h0, wc5Var4.c(i2));
        }
        long j15 = i2 < 6 ? j : 5000L;
        long j16 = this.C;
        if (j16 != j15) {
            bundle.putLong(i0, j16);
        }
        long j17 = i2 < 6 ? j : 15000L;
        long j18 = this.D;
        if (j18 != j17) {
            bundle.putLong(j0, j18);
        }
        long j19 = i2 < 6 ? j : 3000L;
        long j20 = this.E;
        if (j20 != j19) {
            bundle.putLong(k0, j20);
        }
        id9 id9Var = id9.b;
        id9 id9Var2 = this.F;
        if (!id9Var2.equals(id9Var)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(id9.c, sg0.p0(id9Var2.a, new xg0((byte) 21)));
            bundle.putBundle(m0, bundle17);
        }
        bd9 bd9Var = bd9.J;
        bd9 bd9Var2 = this.G;
        if (!bd9Var2.equals(bd9Var)) {
            bundle.putBundle(l0, bd9Var2.c());
        }
        return bundle;
    }
}
