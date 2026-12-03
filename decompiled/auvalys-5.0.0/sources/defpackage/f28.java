package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class f28 extends m3 implements xq5, js2, i23 {
    public final int i0;
    public final int j0;
    public final xf0 k0;
    public Object[] l0;
    public long m0;
    public long n0;
    public int o0;
    public int p0;

    public f28(int i, int i2, xf0 xf0Var) {
        this.i0 = i;
        this.j0 = i2;
        this.k0 = xf0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0076, B:35:0x0080, B:39:0x0093, B:42:0x009a, B:43:0x009e, B:44:0x009f, B:22:0x0047), top: B:53:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [m3] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [f28] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ks2] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [n3] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [g28] */
    /* JADX WARN: Type inference failed for: r9v8, types: [g28] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ad -> B:16:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(f28 f28Var, ks2 ks2Var, ek1 ek1Var) throws Throwable {
        e28 e28Var;
        ?? r4;
        ks2 ks2Var2;
        t14 t14Var;
        t14 t14Var2;
        ks2 ks2Var3;
        Object objV;
        ln0 ln0Var;
        jm1 jm1Var;
        g28 g28Var;
        if (ek1Var instanceof e28) {
            e28Var = (e28) ek1Var;
            int i = e28Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e28Var.n0 = i - Integer.MIN_VALUE;
            } else {
                e28Var = new e28(f28Var, ek1Var);
            }
        }
        Object obj = e28Var.l0;
        int i2 = e28Var.n0;
        try {
            try {
                if (i2 == 0) {
                    x32.R(obj);
                    ks2Var2 = ks2Var;
                    ks2Var = (g28) f28Var.d();
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            t14Var2 = e28Var.k0;
                            g28 g28Var2 = e28Var.j0;
                            ks2Var3 = e28Var.i0;
                            f28 f28Var2 = e28Var.h0;
                            x32.R(obj);
                            r4 = f28Var2;
                            ks2Var = g28Var2;
                            do {
                                objV = r4.v(ks2Var);
                                ln0Var = eh9.s;
                                jm1Var = jm1.X;
                                if (objV == ln0Var) {
                                }
                            } while (r4.l(ks2Var, e28Var) != jm1Var);
                        }
                        if (i2 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return;
                        }
                        t14Var2 = e28Var.k0;
                        g28 g28Var3 = e28Var.j0;
                        ks2Var3 = e28Var.i0;
                        f28 f28Var3 = e28Var.h0;
                        x32.R(obj);
                        f28 f28Var4 = f28Var3;
                        g28 g28Var4 = g28Var3;
                        ks2Var2 = ks2Var3;
                        t14Var = t14Var2;
                        f28Var = f28Var4;
                        g28Var = g28Var4;
                        r4 = f28Var;
                        t14Var2 = t14Var;
                        ks2Var3 = ks2Var2;
                        ks2Var = g28Var;
                        do {
                            objV = r4.v(ks2Var);
                            ln0Var = eh9.s;
                            jm1Var = jm1.X;
                            if (objV == ln0Var) {
                                if (t14Var2 != null && !t14Var2.d()) {
                                    throw t14Var2.B();
                                }
                                e28Var.h0 = r4;
                                e28Var.i0 = ks2Var3;
                                e28Var.j0 = ks2Var;
                                e28Var.k0 = t14Var2;
                                e28Var.n0 = 3;
                                f28Var4 = r4;
                                g28Var4 = ks2Var;
                                if (ks2Var3.h(objV, e28Var) == jm1Var) {
                                    return;
                                }
                                ks2Var2 = ks2Var3;
                                t14Var = t14Var2;
                                f28Var = f28Var4;
                                g28Var = g28Var4;
                                r4 = f28Var;
                                t14Var2 = t14Var;
                                ks2Var3 = ks2Var2;
                                ks2Var = g28Var;
                                objV = r4.v(ks2Var);
                                ln0Var = eh9.s;
                                jm1Var = jm1.X;
                                if (objV == ln0Var) {
                                    e28Var.h0 = r4;
                                    e28Var.i0 = ks2Var3;
                                    e28Var.j0 = ks2Var;
                                    e28Var.k0 = t14Var2;
                                    e28Var.n0 = 2;
                                }
                            }
                        } while (r4.l(ks2Var, e28Var) != jm1Var);
                    }
                    ks2Var = e28Var.j0;
                    ks2 ks2Var4 = e28Var.i0;
                    f28 f28Var5 = e28Var.h0;
                    try {
                        x32.R(obj);
                        ks2Var2 = ks2Var4;
                        f28Var = f28Var5;
                        ks2Var = ks2Var;
                    } catch (Throwable th) {
                        th = th;
                        r4 = f28Var5;
                        r4.j(ks2Var);
                        throw th;
                    }
                }
                zl1 zl1Var = e28Var.Y;
                zl1Var.getClass();
                t14Var = (t14) zl1Var.k0(u02.t0);
                g28Var = ks2Var;
                r4 = f28Var;
                t14Var2 = t14Var;
                ks2Var3 = ks2Var2;
                ks2Var = g28Var;
                do {
                    objV = r4.v(ks2Var);
                    ln0Var = eh9.s;
                    jm1Var = jm1.X;
                    if (objV == ln0Var) {
                    }
                } while (r4.l(ks2Var, e28Var) != jm1Var);
            } catch (Throwable th2) {
                r4 = f28Var;
                th = th2;
                r4.j(ks2Var);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // defpackage.js2
    public final Object a(ks2 ks2Var, ek1 ek1Var) throws Throwable {
        n(this, ks2Var, ek1Var);
        return jm1.X;
    }

    @Override // defpackage.i23
    public final js2 b(zl1 zl1Var, int i, xf0 xf0Var) {
        return eh9.g0(this, zl1Var, i, xf0Var);
    }

    @Override // defpackage.xq5
    public final void g() throws Throwable {
        f28 f28Var;
        synchronized (this) {
            try {
                f28Var = this;
                try {
                    f28Var.w(r() + this.o0, this.n0, r() + this.o0, r() + this.o0 + this.p0);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                f28Var = this;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) throws Throwable {
        f28 f28Var;
        Throwable th;
        ek1[] ek1VarArrQ;
        d28 d28Var;
        Object objO;
        jm1 jm1Var;
        if (i(obj)) {
            return dj9.a;
        }
        dt0 dt0Var = new dt0(1, a52.N(ek1Var));
        dt0Var.q();
        ek1[] ek1VarArrQ2 = sd0.a;
        synchronized (this) {
            try {
                if (t(obj)) {
                    try {
                        dt0Var.u(dj9.a);
                        ek1VarArrQ = q(ek1VarArrQ2);
                        d28Var = null;
                        f28Var = this;
                        if (d28Var != null) {
                            dt0Var.t(new ys0(d28Var, (byte) 2));
                        }
                        for (ek1 ek1Var2 : ek1VarArrQ) {
                            if (ek1Var2 != null) {
                                ek1Var2.u(dj9.a);
                            }
                        }
                        objO = dt0Var.o();
                        jm1Var = jm1.X;
                        if (objO != jm1Var) {
                            objO = dj9.a;
                        }
                        return objO != jm1Var ? objO : dj9.a;
                    } catch (Throwable th2) {
                        th = th2;
                        f28Var = this;
                        throw th;
                    }
                }
                try {
                    f28Var = this;
                    try {
                        d28 d28Var2 = new d28(f28Var, r() + this.o0 + this.p0, obj, dt0Var);
                        f28Var.p(d28Var2);
                        f28Var.p0++;
                        if (f28Var.j0 == 0) {
                            ek1VarArrQ2 = f28Var.q(ek1VarArrQ2);
                        }
                        ek1VarArrQ = ek1VarArrQ2;
                        d28Var = d28Var2;
                        if (d28Var != null) {
                        }
                        while (i < r7) {
                        }
                        objO = dt0Var.o();
                        jm1Var = jm1.X;
                        if (objO != jm1Var) {
                        }
                        if (objO != jm1Var) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th4) {
                    f28Var = this;
                    th = th4;
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                f28Var = this;
            }
        }
    }

    @Override // defpackage.xq5
    public final boolean i(Object obj) {
        int i;
        boolean z;
        ek1[] ek1VarArrQ = sd0.a;
        synchronized (this) {
            if (t(obj)) {
                ek1VarArrQ = q(ek1VarArrQ);
                z = true;
            } else {
                z = false;
            }
        }
        for (ek1 ek1Var : ek1VarArrQ) {
            if (ek1Var != null) {
                ek1Var.u(dj9.a);
            }
        }
        return z;
    }

    public final Object l(g28 g28Var, e28 e28Var) {
        dt0 dt0Var = new dt0(1, a52.N(e28Var));
        dt0Var.q();
        synchronized (this) {
            try {
                if (u(g28Var) < 0) {
                    g28Var.b = dt0Var;
                } else {
                    dt0Var.u(dj9.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objO = dt0Var.o();
        return objO == jm1.X ? objO : dj9.a;
    }

    public final void m() {
        if (this.j0 != 0 || this.p0 > 1) {
            Object[] objArr = this.l0;
            objArr.getClass();
            while (this.p0 > 0) {
                long jR = r();
                int i = this.o0;
                int i2 = this.p0;
                if (objArr[((int) ((jR + (i + i2)) - 1)) & (objArr.length - 1)] != eh9.s) {
                    return;
                }
                this.p0 = i2 - 1;
                eh9.C0(objArr, r() + this.o0 + this.p0, null);
            }
        }
    }

    public final void o() {
        n3[] n3VarArr;
        Object[] objArr = this.l0;
        objArr.getClass();
        eh9.C0(objArr, r(), null);
        this.o0--;
        long jR = r() + 1;
        if (this.m0 < jR) {
            this.m0 = jR;
        }
        if (this.n0 < jR) {
            if (this.Y != 0 && (n3VarArr = this.X) != null) {
                for (n3 n3Var : n3VarArr) {
                    if (n3Var != null) {
                        g28 g28Var = (g28) n3Var;
                        long j = g28Var.a;
                        if (0 <= j && j < jR) {
                            g28Var.a = jR;
                        }
                    }
                }
            }
            this.n0 = jR;
        }
    }

    public final void p(Object obj) {
        int i = this.o0 + this.p0;
        Object[] objArrS = this.l0;
        if (objArrS == null) {
            objArrS = s(null, 0, 2);
        } else if (i >= objArrS.length) {
            objArrS = s(objArrS, i, objArrS.length * 2);
        }
        eh9.C0(objArrS, r() + i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ek1[] q(ek1[] ek1VarArr) {
        n3[] n3VarArr;
        g28 g28Var;
        dt0 dt0Var;
        int length = ek1VarArr.length;
        if (this.Y != 0 && (n3VarArr = this.X) != null) {
            int length2 = n3VarArr.length;
            int i = 0;
            ek1VarArr = ek1VarArr;
            while (i < length2) {
                n3 n3Var = n3VarArr[i];
                if (n3Var != null && (dt0Var = (g28Var = (g28) n3Var).b) != null && u(g28Var) >= 0) {
                    int length3 = ek1VarArr.length;
                    ek1VarArr = ek1VarArr;
                    if (length >= length3) {
                        ek1VarArr = Arrays.copyOf(ek1VarArr, Math.max(2, ek1VarArr.length * 2));
                    }
                    ek1VarArr[length] = dt0Var;
                    g28Var.b = null;
                    length++;
                }
                i++;
                ek1VarArr = ek1VarArr;
            }
        }
        return ek1VarArr;
    }

    public final long r() {
        return Math.min(this.n0, this.m0);
    }

    public final Object[] s(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            qi0.p("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.l0 = objArr2;
        if (objArr != null) {
            long jR = r();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + jR;
                eh9.C0(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(Object obj) {
        int i = this.Y;
        int i2 = this.i0;
        if (i != 0) {
            int i3 = this.o0;
            int i4 = this.j0;
            if (i3 < i4 || this.n0 > this.m0) {
                p(obj);
                int i5 = this.o0 + 1;
                this.o0 = i5;
                if (i5 > i4) {
                    o();
                }
                long jR = r() + this.o0;
                long j = this.m0;
                if (((int) (jR - j)) > i2) {
                    w(1 + j, this.n0, r() + this.o0, r() + this.o0 + this.p0);
                }
            } else {
                int iOrdinal = this.k0.ordinal();
                if (iOrdinal == 0) {
                    return false;
                }
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        k91.d();
                        return false;
                    }
                }
            }
        } else if (i2 != 0) {
            p(obj);
            int i6 = this.o0 + 1;
            this.o0 = i6;
            if (i6 > i2) {
                o();
            }
            this.n0 = r() + this.o0;
            return true;
        }
        return true;
    }

    public final long u(g28 g28Var) {
        long j = g28Var.a;
        if (j >= r() + this.o0 && (this.j0 > 0 || j > r() || this.p0 == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object v(g28 g28Var) {
        Object obj;
        ek1[] ek1VarArrX = sd0.a;
        synchronized (this) {
            try {
                long jU = u(g28Var);
                if (jU < 0) {
                    obj = eh9.s;
                } else {
                    long j = g28Var.a;
                    Object[] objArr = this.l0;
                    objArr.getClass();
                    Object obj2 = objArr[((int) jU) & (objArr.length - 1)];
                    if (obj2 instanceof d28) {
                        obj2 = ((d28) obj2).Z;
                    }
                    g28Var.a = jU + 1;
                    Object obj3 = obj2;
                    ek1VarArrX = x(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (ek1 ek1Var : ek1VarArrX) {
            if (ek1Var != null) {
                ek1Var.u(dj9.a);
            }
        }
        return obj;
    }

    public final void w(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jR = r(); jR < jMin; jR++) {
            Object[] objArr = this.l0;
            objArr.getClass();
            eh9.C0(objArr, jR, null);
        }
        this.m0 = j;
        this.n0 = j2;
        this.o0 = (int) (j3 - jMin);
        this.p0 = (int) (j4 - j3);
    }

    public final ek1[] x(long j) {
        long j2;
        long j3;
        int i;
        long j4;
        ek1[] ek1VarArr;
        ek1[] ek1VarArr2;
        n3[] n3VarArr;
        ln0 ln0Var = eh9.s;
        ek1[] ek1VarArr3 = sd0.a;
        if (j <= this.n0) {
            long jR = r();
            long j5 = this.o0 + jR;
            int i2 = this.j0;
            if (i2 == 0 && this.p0 > 0) {
                j5++;
            }
            int i3 = 0;
            if (this.Y != 0 && (n3VarArr = this.X) != null) {
                for (n3 n3Var : n3VarArr) {
                    if (n3Var != null) {
                        long j6 = ((g28) n3Var).a;
                        if (0 <= j6 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.n0) {
                long jR2 = r() + this.o0;
                int i4 = this.Y;
                int iMin = this.p0;
                if (i4 > 0) {
                    j2 = 1;
                    iMin = Math.min(iMin, i2 - ((int) (jR2 - j5)));
                } else {
                    j2 = 1;
                }
                long j7 = this.p0 + jR2;
                if (iMin > 0) {
                    ek1[] ek1VarArr4 = new ek1[iMin];
                    Object[] objArr = this.l0;
                    objArr.getClass();
                    j3 = j5;
                    long j8 = jR2;
                    while (true) {
                        if (jR2 >= j7) {
                            ek1VarArr2 = ek1VarArr4;
                            i = i2;
                            j4 = j7;
                            break;
                        }
                        ek1VarArr2 = ek1VarArr4;
                        Object obj = objArr[((int) jR2) & (objArr.length - 1)];
                        if (obj != ln0Var) {
                            obj.getClass();
                            d28 d28Var = (d28) obj;
                            i = i2;
                            int i5 = i3 + 1;
                            j4 = j7;
                            ek1VarArr2[i3] = d28Var.h0;
                            eh9.C0(objArr, jR2, ln0Var);
                            eh9.C0(objArr, j8, d28Var.Z);
                            j8 += j2;
                            if (i5 >= iMin) {
                                break;
                            }
                            i3 = i5;
                        } else {
                            i = i2;
                            j4 = j7;
                        }
                        jR2 += j2;
                        ek1VarArr4 = ek1VarArr2;
                        i2 = i;
                        j7 = j4;
                    }
                    jR2 = j8;
                    ek1VarArr = ek1VarArr2;
                } else {
                    j3 = j5;
                    i = i2;
                    j4 = j7;
                    ek1VarArr = ek1VarArr3;
                }
                long jMax = Math.max(this.m0, Math.max(jR, jR2 - this.i0));
                if (i == 0 && jMax < j4) {
                    Object[] objArr2 = this.l0;
                    objArr2.getClass();
                    if (tt3.o0(objArr2[((int) jMax) & (objArr2.length - 1)], ln0Var)) {
                        jR2 += j2;
                        jMax += j2;
                    }
                }
                long j9 = jR2;
                w(jMax, this.Y == 0 ? j9 : j3, j9, j4);
                m();
                return ek1VarArr.length == 0 ? ek1VarArr : q(ek1VarArr);
            }
        }
        return ek1VarArr3;
    }
}
