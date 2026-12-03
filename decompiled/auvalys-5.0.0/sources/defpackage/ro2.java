package defpackage;

import android.content.Context;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ro2 {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public Object i;

    public ro2(zs1 zs1Var, vj7 vj7Var, bm0 bm0Var) {
        int i;
        Object lh1Var;
        this.a = (byte) 2;
        kj7 kj7Var = zs1Var.g;
        ww1 ww1Var = zs1Var.c;
        qm7 qm7Var = zs1Var.p;
        String str = zs1Var.b;
        this.d = zs1Var;
        this.e = vj7Var;
        Object obj = zs1Var.e;
        this.f = obj == null ? ge2.X : obj;
        gz2 gz2Var = null;
        if (qm7Var != null) {
            this.h = null;
            if (qm7Var.N()) {
                lh1Var = new t86(new yq3(this, qm7Var), str == null ? ":memory:" : str, bm0Var);
            } else if (str == null) {
                lh1Var = new lh1(new yq3(this, qm7Var));
            } else {
                yq3 yq3Var = new yq3(this, qm7Var);
                int iOrdinal = kj7Var.ordinal();
                if (iOrdinal == 1) {
                    i = 1;
                } else {
                    if (iOrdinal != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + kj7Var + '\'').toString());
                    }
                    i = 4;
                }
                int iOrdinal2 = kj7Var.ordinal();
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + kj7Var + '\'').toString());
                }
                lh1Var = new lh1(yq3Var, str, i);
            }
            this.g = lh1Var;
        } else {
            if (ww1Var == null) {
                qi0.n("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            Context context = zs1Var.a;
            context.getClass();
            gz2Var = new gz2(context, str, new jd1(this, vj7Var.a));
            this.h = gz2Var;
            this.g = new t86(new tc7(gz2Var), str == null ? ":memory:" : str, bm0Var);
        }
        boolean z = kj7Var == kj7.Y;
        if (gz2Var != null) {
            gz2Var.setWriteAheadLoggingEnabled(z);
        }
    }

    public static void a(pm7 pm7Var) {
        rm7 rm7VarZ0 = pm7Var.z0("PRAGMA busy_timeout");
        try {
            rm7VarZ0.u0();
            long j = rm7VarZ0.getLong(0);
            r55.D(rm7VarZ0, null);
            if (j < 3000) {
                w02.Q(pm7Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                r55.D(rm7VarZ0, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(p74 p74Var, qi1 qi1Var) {
        boolean zF1;
        p74 p74Var2 = p74Var.l0;
        t74 t74Var = p74Var.K0;
        if (p74Var2 == null) {
            return false;
        }
        if (qi1Var == null) {
            oz4 oz4Var = t74Var.q;
            qi1 qi1Var2 = oz4Var != null ? oz4Var.r0 : null;
            if (qi1Var2 != null && p74Var2 != null) {
                oz4Var.getClass();
                zF1 = oz4Var.f1(qi1Var2.a);
            }
        } else if (p74Var2 != null) {
            oz4 oz4Var2 = t74Var.q;
            oz4Var2.getClass();
            zF1 = oz4Var2.f1(qi1Var.a);
        } else {
            zF1 = false;
        }
        p74 p74VarU = p74Var.u();
        if (zF1 && p74VarU != null) {
            if (p74VarU.l0 == null) {
                p74.W(p74VarU, false, 3);
                return zF1;
            }
            if (p74Var.s() == n74.X) {
                p74.U(p74VarU, false, 3);
                return zF1;
            }
            if (p74Var.s() == n74.Y) {
                p74VarU.T(false);
            }
        }
        return zF1;
    }

    public static boolean e(p74 p74Var, qi1 qi1Var) throws Throwable {
        boolean zF1;
        n74 n74Var = n74.Z;
        if (qi1Var != null) {
            if (p74Var.G0 == n74Var) {
                p74Var.e();
            }
            zF1 = p74Var.K0.p.f1(qi1Var.a);
        } else {
            a85 a85Var = p74Var.K0.p;
            qi1 qi1Var2 = a85Var.n0 ? new qi1(a85Var.h0) : null;
            if (qi1Var2 != null) {
                if (p74Var.G0 == n74Var) {
                    p74Var.e();
                }
                zF1 = p74Var.K0.p.f1(qi1Var2.a);
            } else {
                zF1 = false;
            }
        }
        p74 p74VarU = p74Var.u();
        if (zF1 && p74VarU != null) {
            if (p74Var.r() == n74.X) {
                p74.W(p74VarU, false, 3);
                return zF1;
            }
            if (p74Var.r() == n74.Y) {
                p74VarU.V(false);
            }
        }
        return zF1;
    }

    public static boolean j(p74 p74Var) {
        oz4 oz4Var;
        q74 q74Var;
        if (p74Var.K0.e) {
            return (p74Var.s() == n74.Z && ((oz4Var = p74Var.K0.q) == null || (q74Var = oz4Var.w0) == null || !q74Var.e())) ? false : true;
        }
        return false;
    }

    public static boolean k(p74 p74Var) {
        if (!p74Var.q()) {
            return false;
        }
        do {
            if (p74Var.r() == n74.Z && !p74Var.K0.p.C0.e()) {
                p74 p74VarU = p74Var.u();
                if ((p74VarU != null ? p74VarU.K0.d : null) != l74.X) {
                    return false;
                }
            }
            p74Var = p74Var.u();
            if (p74Var == null) {
                return false;
            }
        } while (!p74Var.I());
        return true;
    }

    public static boolean l(p74 p74Var) {
        oz4 oz4Var;
        q74 q74Var;
        t74 t74Var = p74Var.K0;
        return p74Var.I() || t74Var.p.y0 || k(p74Var) || tt3.o0(p74Var.J(), Boolean.TRUE) || j(p74Var) || t74Var.p.C0.e() || !((oz4Var = t74Var.q) == null || (q74Var = oz4Var.w0) == null || !q74Var.e());
    }

    public void b(pm7 pm7Var) throws Throwable {
        Object tg7Var;
        vj7 vj7Var = (vj7) this.e;
        a(pm7Var);
        zs1 zs1Var = (zs1) this.d;
        kj7 kj7Var = zs1Var.g;
        kj7 kj7Var2 = kj7.Y;
        if (kj7Var == kj7Var2) {
            w02.Q(pm7Var, "PRAGMA journal_mode = WAL");
        } else {
            w02.Q(pm7Var, "PRAGMA journal_mode = TRUNCATE");
        }
        if (zs1Var.g == kj7Var2) {
            w02.Q(pm7Var, "PRAGMA synchronous = NORMAL");
        } else {
            w02.Q(pm7Var, "PRAGMA synchronous = FULL");
        }
        rm7 rm7VarZ0 = pm7Var.z0("PRAGMA user_version");
        try {
            rm7VarZ0.u0();
            int i = (int) rm7VarZ0.getLong(0);
            r55.D(rm7VarZ0, null);
            int i2 = vj7Var.a;
            int i3 = vj7Var.a;
            if (i != i2) {
                w02.Q(pm7Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        p(pm7Var);
                    } else {
                        q(pm7Var, i, i3);
                    }
                    w02.Q(pm7Var, "PRAGMA user_version = " + i3);
                    tg7Var = dj9.a;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!(tg7Var instanceof tg7)) {
                    w02.Q(pm7Var, "END TRANSACTION");
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    w02.Q(pm7Var, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            r(pm7Var);
        } finally {
        }
    }

    public void c(boolean z) {
        ya4 ya4Var = (ya4) this.f;
        dr5 dr5Var = (dr5) ya4Var.X;
        if (z) {
            p74 p74Var = (p74) this.d;
            if (p74Var.T0 > 0) {
                dr5Var.g();
                dr5Var.b(p74Var);
                p74Var.S0 = true;
            }
        }
        if (dr5Var.Z != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                ya4Var.G();
            } finally {
                Trace.endSection();
            }
        }
    }

    public void f() {
        dr5 dr5Var = (dr5) this.h;
        int i = dr5Var.Z;
        if (i != 0) {
            Object[] objArr = dr5Var.X;
            for (int i2 = 0; i2 < i; i2++) {
                y75 y75Var = (y75) objArr[i2];
                if (y75Var.a.H()) {
                    boolean z = y75Var.b;
                    p74 p74Var = y75Var.a;
                    boolean z2 = y75Var.c;
                    if (z) {
                        p74.U(p74Var, z2, 2);
                    } else {
                        p74.W(p74Var, z2, 2);
                    }
                }
            }
            dr5Var.g();
        }
    }

    public void g(p74 p74Var) {
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            if (tt3.o0(p74Var2.J(), Boolean.TRUE) && !p74Var2.U0) {
                if (((eq) this.e).p(p74Var2)) {
                    p74Var2.L();
                }
                g(p74Var2);
            }
        }
    }

    public void h(p74 p74Var, boolean z) {
        if (!this.b) {
            gq3.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? p74Var.K0.e : p74Var.q()) {
            gq3.a("node not yet measured");
        }
        i(p74Var, z);
    }

    public void i(p74 p74Var, boolean z) throws Throwable {
        oz4 oz4Var;
        q74 q74Var;
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            n74 n74Var = n74.X;
            if ((!z && (p74Var2.r() == n74Var || p74Var2.K0.p.C0.e())) || (z && (p74Var2.s() == n74Var || ((oz4Var = p74Var2.K0.q) != null && (q74Var = oz4Var.w0) != null && q74Var.e())))) {
                boolean zM0 = y12.m0(p74Var2);
                t74 t74Var = p74Var2.K0;
                if (zM0 && !z) {
                    if (t74Var.e && ((eq) this.e).p(p74Var2)) {
                        t(p74Var2, true);
                    } else {
                        h(p74Var2, true);
                    }
                }
                if (z ? t74Var.e : p74Var2.q()) {
                    t(p74Var2, z);
                }
                if (!(z ? t74Var.e : p74Var2.q())) {
                    i(p74Var2, z);
                }
            }
        }
        if (z ? p74Var.K0.e : p74Var.q()) {
            t(p74Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [kl5] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public boolean m(f13 f13Var) {
        boolean z;
        kl5 kl5VarT0;
        boolean z2;
        p74 p74Var;
        boolean z3;
        boolean zT;
        eq eqVar = (eq) this.e;
        or1 or1Var = (or1) eqVar.Y;
        p74 p74Var2 = (p74) this.d;
        if (!p74Var2.H()) {
            gq3.a("performMeasureAndLayout called with unattached root");
        }
        if (!p74Var2.I()) {
            gq3.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.b) {
            gq3.a("performMeasureAndLayout called during measure layout");
        }
        boolean z4 = false;
        if (((qi1) this.i) != null) {
            this.b = true;
            this.c = true;
            try {
                if (eqVar.K()) {
                    z = false;
                    while (true) {
                        or1 or1Var2 = (or1) eqVar.h0;
                        sd8 sd8Var = (sd8) or1Var2.Y;
                        or1 or1Var3 = (or1) eqVar.Z;
                        sd8 sd8Var2 = (sd8) or1Var3.Y;
                        if (!((sd8) or1Var.Y).isEmpty()) {
                            p74Var = (p74) ((sd8) or1Var.Y).first();
                            or1Var.n(p74Var);
                            z3 = p74Var.l0 != null;
                            z2 = false;
                        } else if (!sd8Var2.isEmpty()) {
                            p74Var = (p74) sd8Var2.first();
                            or1Var3.n(p74Var);
                            z3 = p74Var.l0 != null;
                            z2 = true;
                        } else {
                            if (sd8Var.isEmpty()) {
                                break;
                            }
                            p74 p74Var3 = (p74) sd8Var.first();
                            or1Var2.n(p74Var3);
                            z2 = true;
                            p74Var = p74Var3;
                            z3 = false;
                        }
                        if (z2) {
                            zT = s(p74Var, z3);
                        } else {
                            zT = t(p74Var, z3);
                            if (p74Var.K0.f) {
                                eqVar.m(p74Var, du3.Y);
                            }
                            if (p74Var.p()) {
                                eqVar.m(p74Var, du3.h0);
                            }
                        }
                        if (p74Var == p74Var2 && zT) {
                            z = true;
                        }
                    }
                    if (f13Var != null) {
                        f13Var.a();
                    }
                } else {
                    z = false;
                }
            } finally {
            }
        } else {
            z = false;
        }
        dr5 dr5Var = (dr5) this.g;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        int i2 = 0;
        while (i2 < i) {
            go0 go0Var = ((p74) objArr[i2]).J0;
            lq3 lq3Var = (lq3) go0Var.d;
            boolean zG = zv5.g(4194304);
            kl5 kl5Var = lq3Var.g1;
            if (zG || (kl5Var = kl5Var.i0) != null) {
                lj5 lj5Var = yv5.Z0;
                kl5 kl5VarD1 = lq3Var.D1(zG);
                while (kl5VarD1 != null && (kl5VarD1.h0 & 4194304) != 0) {
                    if ((kl5VarD1.Z & 4194304) != 0) {
                        c02 c02Var = kl5VarD1;
                        dr5 dr5Var2 = null;
                        while (c02Var != 0) {
                            if (c02Var instanceof v64) {
                                ((v64) c02Var).D((lq3) go0Var.d);
                            } else {
                                if ((c02Var.Z & 4194304) != 0 && (c02Var instanceof c02)) {
                                    kl5 kl5Var2 = c02Var.t0;
                                    ?? r15 = z4;
                                    kl5VarT0 = c02Var;
                                    dr5Var2 = dr5Var2;
                                    while (kl5Var2 != null) {
                                        if ((kl5Var2.Z & 4194304) != 0) {
                                            r15++;
                                            dr5Var2 = dr5Var2;
                                            if (r15 == 1) {
                                                kl5VarT0 = kl5Var2;
                                            } else {
                                                if (dr5Var2 == null) {
                                                    dr5Var2 = new dr5(new kl5[16]);
                                                }
                                                if (kl5VarT0 != null) {
                                                    dr5Var2.b(kl5VarT0);
                                                    kl5VarT0 = null;
                                                }
                                                dr5Var2.b(kl5Var2);
                                            }
                                        }
                                        kl5Var2 = kl5Var2.j0;
                                        kl5VarT0 = kl5VarT0;
                                        dr5Var2 = dr5Var2;
                                        r15 = r15;
                                    }
                                    if (r15 == 1) {
                                    }
                                }
                                z4 = false;
                                c02Var = kl5VarT0;
                                dr5Var2 = dr5Var2;
                            }
                            kl5VarT0 = eh9.t0(dr5Var2);
                            z4 = false;
                            c02Var = kl5VarT0;
                            dr5Var2 = dr5Var2;
                        }
                    }
                    if (kl5VarD1 != kl5Var) {
                        kl5VarD1 = kl5VarD1.j0;
                        z4 = false;
                    }
                }
            }
            i2++;
            z4 = false;
        }
        dr5Var.g();
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public void n(p74 p74Var, long j) {
        p74 p74Var2 = (p74) this.d;
        if (p74Var.U0) {
            return;
        }
        if (p74Var == p74Var2) {
            gq3.a("measureAndLayout called on root");
        }
        if (!p74Var2.H()) {
            gq3.a("performMeasureAndLayout called with unattached root");
        }
        if (!p74Var2.I()) {
            gq3.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.b) {
            gq3.a("performMeasureAndLayout called during measure layout");
        }
        if (((qi1) this.i) != null) {
            this.b = true;
            this.c = false;
            try {
                eq eqVar = (eq) this.e;
                ((or1) eqVar.Y).n(p74Var);
                ((or1) eqVar.Z).n(p74Var);
                ((or1) eqVar.h0).n(p74Var);
                if ((d(p74Var, new qi1(j)) || p74Var.K0.f) && tt3.o0(p74Var.J(), Boolean.TRUE)) {
                    p74Var.L();
                }
                g(p74Var);
                e(p74Var, new qi1(j));
                if (p74Var.p() && p74Var.I()) {
                    p74Var.S();
                    ya4 ya4Var = (ya4) this.f;
                    if (p74Var.T0 > 0) {
                        ((dr5) ya4Var.X).b(p74Var);
                        p74Var.S0 = true;
                    }
                }
                f();
            } finally {
            }
        }
        dr5 dr5Var = (dr5) this.g;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            go0 go0Var = ((p74) objArr[i2]).J0;
            lq3 lq3Var = (lq3) go0Var.d;
            boolean zG = zv5.g(4194304);
            kl5 kl5Var = lq3Var.g1;
            if (zG || (kl5Var = kl5Var.i0) != null) {
                lj5 lj5Var = yv5.Z0;
                for (kl5 kl5VarD1 = lq3Var.D1(zG); kl5VarD1 != null && (kl5VarD1.h0 & 4194304) != 0; kl5VarD1 = kl5VarD1.j0) {
                    if ((kl5VarD1.Z & 4194304) != 0) {
                        c02 c02VarT0 = kl5VarD1;
                        ?? dr5Var2 = 0;
                        while (c02VarT0 != 0) {
                            if (c02VarT0 instanceof v64) {
                                ((v64) c02VarT0).D((lq3) go0Var.d);
                            } else if ((c02VarT0.Z & 4194304) != 0 && (c02VarT0 instanceof c02)) {
                                kl5 kl5Var2 = c02VarT0.t0;
                                int i3 = 0;
                                c02VarT0 = c02VarT0;
                                dr5Var2 = dr5Var2;
                                while (kl5Var2 != null) {
                                    if ((kl5Var2.Z & 4194304) != 0) {
                                        i3++;
                                        dr5Var2 = dr5Var2;
                                        if (i3 == 1) {
                                            c02VarT0 = kl5Var2;
                                        } else {
                                            if (dr5Var2 == 0) {
                                                dr5Var2 = new dr5(new kl5[16]);
                                            }
                                            if (c02VarT0 != 0) {
                                                dr5Var2.b(c02VarT0);
                                                c02VarT0 = 0;
                                            }
                                            dr5Var2.b(kl5Var2);
                                        }
                                    }
                                    kl5Var2 = kl5Var2.j0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var2 = dr5Var2;
                                }
                                if (i3 == 1) {
                                }
                            }
                            c02VarT0 = eh9.t0(dr5Var2);
                        }
                    }
                    if (kl5VarD1 != kl5Var) {
                    }
                }
            }
        }
        dr5Var.g();
    }

    public void o() {
        p74 p74Var = (p74) this.d;
        eq eqVar = (eq) this.e;
        if (eqVar.K()) {
            if (!p74Var.H()) {
                gq3.a("performMeasureAndLayout called with unattached root");
            }
            if (!p74Var.I()) {
                gq3.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.b) {
                gq3.a("performMeasureAndLayout called during measure layout");
            }
            if (((qi1) this.i) != null) {
                this.b = true;
                this.c = false;
                try {
                    if ((((sd8) ((or1) eqVar.h0).Y).isEmpty() || ((sd8) ((or1) eqVar.Y).Y).isEmpty()) ? false : true) {
                        if (p74Var.l0 != null) {
                            v(p74Var, true);
                        } else {
                            u(p74Var);
                        }
                    }
                    v(p74Var, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        this.b = false;
                        this.c = false;
                    }
                }
            }
        }
    }

    public void p(pm7 pm7Var) {
        vj7 vj7Var = (vj7) this.e;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (rm7VarZ0.u0()) {
                if (rm7VarZ0.getLong(0) == 0) {
                    z = true;
                }
            }
            r55.D(rm7VarZ0, null);
            vj7Var.a(pm7Var);
            if (!z) {
                kx0 kx0VarG = vj7Var.g(pm7Var);
                if (!kx0VarG.a) {
                    throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + kx0VarG.b).toString());
                }
            }
            x(pm7Var);
            vj7Var.c(pm7Var);
            Iterator it = ((List) this.f).iterator();
            while (it.hasNext()) {
                ((jj7) it.next()).getClass();
                if (pm7Var instanceof as8) {
                    ((as8) pm7Var).X.getClass();
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00a1 A[EDGE_INSN: B:126:0x00a1->B:39:0x00a1 BREAK  A[LOOP:3: B:9:0x0028->B:130:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(pm7 pm7Var, int i, int i2) {
        Iterable iterable;
        g76 g76Var;
        boolean z;
        boolean z2;
        vj7 vj7Var = (vj7) this.e;
        pm7Var.getClass();
        zs1 zs1Var = (zs1) this.d;
        e21 e21Var = zs1Var.d;
        if (i == i2) {
            iterable = ge2.X;
        } else {
            boolean z3 = i2 > i;
            ArrayList arrayList = new ArrayList();
            int i3 = i;
            do {
                if (z3) {
                    if (i3 >= i2) {
                        iterable = arrayList;
                        break;
                    }
                    LinkedHashMap linkedHashMap = e21Var.X;
                    if (z3) {
                        TreeMap treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                        if (treeMap != null) {
                            g76Var = new g76(treeMap, treeMap.keySet());
                        }
                        if (g76Var != null) {
                        }
                    } else {
                        TreeMap treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                        g76Var = treeMap2 == null ? null : new g76(treeMap2, treeMap2.descendingKeySet());
                        if (g76Var != null) {
                            break;
                        }
                        Map map = (Map) g76Var.X;
                        Iterator it = ((Iterable) g76Var.Y).iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            if (!z3) {
                                if (i2 <= iIntValue && iIntValue < i3) {
                                    Object obj = map.get(Integer.valueOf(iIntValue));
                                    obj.getClass();
                                    arrayList.add(obj);
                                    z = true;
                                    i3 = iIntValue;
                                    break;
                                    break;
                                }
                            } else if (i3 + 1 <= iIntValue && iIntValue <= i2) {
                                Object obj2 = map.get(Integer.valueOf(iIntValue));
                                obj2.getClass();
                                arrayList.add(obj2);
                                z = true;
                                i3 = iIntValue;
                                break;
                            }
                        }
                        z = false;
                    }
                } else {
                    if (i3 <= i2) {
                        iterable = arrayList;
                        break;
                    }
                    LinkedHashMap linkedHashMap2 = e21Var.X;
                    if (z3) {
                    }
                }
            } while (z);
            iterable = null;
        }
        if (iterable != null) {
            vj7Var.f(pm7Var);
            Iterator it2 = iterable.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                df5.b();
                return;
            }
            kx0 kx0VarG = vj7Var.g(pm7Var);
            if (kx0VarG.a) {
                vj7Var.e(pm7Var);
                x(pm7Var);
                return;
            } else {
                throw new IllegalStateException(("Migration didn't properly handle: " + kx0VarG.b).toString());
            }
        }
        zs1Var.getClass();
        if (i <= i2 || !zs1Var.k) {
            Set set = zs1Var.l;
            z2 = zs1Var.j && (set == null || !set.contains(Integer.valueOf(i)));
        }
        if (z2) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (zs1Var.o) {
            rm7 rm7VarZ0 = pm7Var.z0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                jk4 jk4VarI = r55.I();
                while (rm7VarZ0.u0()) {
                    String strX = rm7VarZ0.X(0);
                    if (!zp8.N(strX, "sqlite_", false) && !strX.equals("android_metadata")) {
                        jk4VarI.add(new g76(strX, Boolean.valueOf(tt3.o0(rm7VarZ0.X(1), "view"))));
                    }
                }
                jk4 jk4VarA = r55.A(jk4VarI);
                r55.D(rm7VarZ0, null);
                ListIterator listIterator = jk4VarA.listIterator(0);
                while (true) {
                    pb3 pb3Var = (pb3) listIterator;
                    if (!pb3Var.hasNext()) {
                        break;
                    }
                    g76 g76Var2 = (g76) pb3Var.next();
                    String str = (String) g76Var2.X;
                    if (((Boolean) g76Var2.Y).booleanValue()) {
                        w02.Q(pm7Var, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        w02.Q(pm7Var, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } finally {
            }
        } else {
            vj7Var.b(pm7Var);
        }
        Iterator it3 = ((List) this.f).iterator();
        while (it3.hasNext()) {
            ((jj7) it3.next()).getClass();
            if (pm7Var instanceof as8) {
                ((as8) pm7Var).X.getClass();
            }
        }
        vj7Var.a(pm7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r(pm7 pm7Var) throws Throwable {
        boolean z;
        Object tg7Var;
        kx0 kx0VarG;
        pm7Var.getClass();
        vj7 vj7Var = (vj7) this.e;
        rm7 rm7VarZ0 = pm7Var.z0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            if (rm7VarZ0.u0()) {
                z = rm7VarZ0.getLong(0) != 0;
            }
            r55.D(rm7VarZ0, null);
            if (z) {
                rm7VarZ0 = pm7Var.z0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strX = rm7VarZ0.u0() ? rm7VarZ0.X(0) : null;
                    r55.D(rm7VarZ0, null);
                    if (!vj7Var.b.equals(strX) && !vj7Var.c.equals(strX)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + vj7Var.b + ", found: " + strX).toString());
                    }
                } finally {
                }
            } else {
                w02.Q(pm7Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    kx0VarG = vj7Var.g(pm7Var);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!kx0VarG.a) {
                    throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + kx0VarG.b).toString());
                }
                vj7Var.e(pm7Var);
                x(pm7Var);
                tg7Var = dj9.a;
                if (!(tg7Var instanceof tg7)) {
                    w02.Q(pm7Var, "END TRANSACTION");
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    w02.Q(pm7Var, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            vj7Var.d(pm7Var);
            for (jj7 jj7Var : (List) this.f) {
                jj7Var.getClass();
                if (pm7Var instanceof as8) {
                    bz2 bz2Var = ((as8) pm7Var).X;
                    bz2Var.getClass();
                    jj7Var.a.b(bz2Var);
                }
            }
            this.b = true;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public boolean s(p74 p74Var, boolean z) {
        qi1 qi1Var;
        p74 p74VarU;
        p74 p74Var2 = (p74) this.d;
        boolean z2 = p74Var.U0;
        t74 t74Var = p74Var.K0;
        if (!z2 && l(p74Var)) {
            if (p74Var == p74Var2) {
                qi1Var = (qi1) this.i;
                qi1Var.getClass();
            } else {
                qi1Var = null;
            }
            if (z) {
                zD = t74Var.e ? d(p74Var, qi1Var) : false;
                if ((zD || t74Var.f) && tt3.o0(p74Var.J(), Boolean.TRUE)) {
                    p74Var.L();
                }
            } else {
                boolean zE = p74Var.q() ? e(p74Var, qi1Var) : false;
                if (p74Var.p() && (p74Var == p74Var2 || ((p74VarU = p74Var.u()) != null && p74VarU.I() && t74Var.p.y0))) {
                    if (p74Var == p74Var2) {
                        if (p74Var.G0 == n74.Z) {
                            p74Var.f();
                        }
                        p74 p74VarU2 = p74Var.u();
                        td6.C(p74VarU2 != null ? ((lq3) p74VarU2.J0.d).t0 : ((rg) s74.a(p74Var)).getPlacementScope(), t74Var.p, 0, 0);
                    } else {
                        p74Var.S();
                    }
                    ya4 ya4Var = (ya4) this.f;
                    if (p74Var.T0 > 0) {
                        ((dr5) ya4Var.X).b(p74Var);
                        p74Var.S0 = true;
                    }
                }
                zD = zE;
            }
            f();
        }
        return zD;
    }

    public boolean t(p74 p74Var, boolean z) throws Throwable {
        qi1 qi1Var;
        boolean zE = false;
        if (!p74Var.U0 && l(p74Var)) {
            if (p74Var == ((p74) this.d)) {
                qi1Var = (qi1) this.i;
                qi1Var.getClass();
            } else {
                qi1Var = null;
            }
            if (z) {
                if (p74Var.K0.e) {
                    zE = d(p74Var, qi1Var);
                }
            } else if (p74Var.q()) {
                zE = e(p74Var, qi1Var);
            }
            f();
        }
        return zE;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                Map map = (Map) this.i;
                Long l = (Long) this.h;
                Long l2 = (Long) this.g;
                Long l3 = (Long) this.f;
                Long l4 = (Long) this.e;
                ArrayList arrayList = new ArrayList();
                if (this.b) {
                    arrayList.add("isRegularFile");
                }
                if (this.c) {
                    arrayList.add("isDirectory");
                }
                if (l4 != null) {
                    arrayList.add("byteCount=" + l4.longValue());
                }
                if (l3 != null) {
                    arrayList.add("createdAt=" + l3.longValue());
                }
                if (l2 != null) {
                    arrayList.add("lastModifiedAt=" + l2.longValue());
                }
                if (l != null) {
                    arrayList.add("lastAccessedAt=" + l.longValue());
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return i81.Q0(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public void u(p74 p74Var) throws Throwable {
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            if (p74Var2.r() == n74.X || p74Var2.K0.p.C0.e()) {
                if (y12.m0(p74Var2)) {
                    v(p74Var2, true);
                } else {
                    u(p74Var2);
                }
            }
        }
    }

    public void v(p74 p74Var, boolean z) throws Throwable {
        qi1 qi1Var;
        if (p74Var.U0) {
            return;
        }
        if (p74Var == ((p74) this.d)) {
            qi1Var = (qi1) this.i;
            qi1Var.getClass();
        } else {
            qi1Var = null;
        }
        if (z) {
            d(p74Var, qi1Var);
        } else {
            e(p74Var, qi1Var);
        }
    }

    public boolean w(p74 p74Var, boolean z) {
        int iOrdinal = p74Var.K0.d.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                ((dr5) this.h).b(new y75(p74Var, false, z));
            } else {
                if (iOrdinal != 4) {
                    k91.d();
                    return false;
                }
                if (!p74Var.q() || z) {
                    p74Var.K0.p.z0 = true;
                    if (!p74Var.U0 && (p74Var.I() || k(p74Var))) {
                        p74 p74VarU = p74Var.u();
                        if (p74VarU == null || !p74VarU.q()) {
                            ((eq) this.e).m(p74Var, du3.Z);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void x(pm7 pm7Var) {
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        w02.Q(pm7Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((vj7) this.e).b + "')");
    }

    public void y(long j) {
        p74 p74Var = (p74) this.d;
        qi1 qi1Var = (qi1) this.i;
        if (qi1Var == null ? false : qi1.b(qi1Var.a, j)) {
            return;
        }
        if (this.b) {
            gq3.a("updateRootConstraints called while measuring");
        }
        this.i = new qi1(j);
        boolean zH = p74Var.H();
        t74 t74Var = p74Var.K0;
        if (zH) {
            p74 p74Var2 = p74Var.l0;
            if (p74Var2 != null) {
                t74Var.e = true;
            }
            t74Var.p.z0 = true;
            ((eq) this.e).m(p74Var, p74Var2 != null ? du3.X : du3.Z);
        }
    }

    public ro2(zs1 zs1Var, mc7 mc7Var, bm0 bm0Var) {
        this.a = (byte) 2;
        this.d = zs1Var;
        this.e = new ij7("", -1, "");
        List list = zs1Var.e;
        ge2 ge2Var = ge2.X;
        this.f = list == null ? ge2Var : list;
        i81.a1(new jj7(new xn6(this, (byte) 26)), list == null ? ge2Var : list);
        zs1Var.a.getClass();
        throw new ow5(0);
    }

    public ro2(p74 p74Var) {
        this.a = (byte) 1;
        this.d = p74Var;
        this.e = new eq((byte) 21);
        this.f = new ya4((byte) 10);
        this.g = new dr5(new p74[16]);
        this.h = new dr5(new y75[16]);
    }

    public ro2(boolean z, boolean z2, v86 v86Var, Long l, Long l2, Long l3, Long l4, Map map) {
        this.a = (byte) 0;
        map.getClass();
        this.b = z;
        this.c = z2;
        this.d = v86Var;
        this.e = l;
        this.f = l2;
        this.g = l3;
        this.h = l4;
        this.i = q65.n0(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ro2(boolean z, boolean z2, v86 v86Var, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, v86Var, l, l2, l3, l4, he2.X);
        this.a = (byte) 0;
    }
}
