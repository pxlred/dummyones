package defpackage;

import android.view.ViewGroup;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c84 implements se1 {
    public final p74 X;
    public ag1 Y;
    public xq8 Z;
    public int h0;
    public int i0;
    public final tq5 j0;
    public final tq5 k0;
    public final x74 l0;
    public final u74 m0;
    public final tq5 n0;
    public final wq8 o0;
    public final tq5 p0;
    public final dr5 q0;
    public int r0;
    public int s0;
    public final String t0;

    public c84(p74 p74Var, xq8 xq8Var) {
        this.X = p74Var;
        this.Z = xq8Var;
        long[] jArr = jp7.a;
        this.j0 = new tq5();
        this.k0 = new tq5();
        this.l0 = new x74(this);
        this.m0 = new u74(this);
        this.n0 = new tq5();
        this.o0 = new wq8();
        this.p0 = new tq5();
        this.q0 = new dr5(new Object[16]);
        this.t0 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void d(v74 v74Var) {
        uq5 uq5Var;
        t96 t96Var = v74Var.f;
        if (t96Var != null) {
            t96Var.h.set(v96.Y);
            fe7 fe7Var = t96Var.k;
            if (((uq5) fe7Var.g).h()) {
                uq5Var = (uq5) fe7Var.g;
                uq5 uq5Var2 = lp7.a;
                fe7Var.g = new uq5();
                ((dr5) fe7Var.c).g();
            } else {
                uq5Var = null;
            }
            fe7Var.b();
            fg1 fg1Var = t96Var.a;
            fg1Var.u0 = null;
            if (uq5Var != null) {
                fg1Var.y0.i = uq5Var;
                fg1Var.A0 = (byte) 2;
            }
            v74Var.f = null;
            fg1 fg1Var2 = v74Var.c;
            if (fg1Var2 != null) {
                fg1Var2.m();
            }
            v74Var.c = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // defpackage.se1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        fg1 fg1Var;
        p74 p74Var = this.X;
        p74Var.u0 = true;
        tq5 tq5Var = this.j0;
        Object[] objArr = tq5Var.c;
        long[] jArr = tq5Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (fg1Var = ((v74) objArr[(i << 3) + i3]).c) != null) {
                            fg1Var.m();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        p74Var.Q();
        p74Var.u0 = false;
        tq5Var.a();
        this.k0.a();
        this.s0 = 0;
        this.r0 = 0;
        this.n0.a();
        h();
    }

    @Override // defpackage.se1
    public final void b() {
        i(true);
    }

    public final void c(v74 v74Var, boolean z) {
        t96 t96Var = v74Var.f;
        if (t96Var != null) {
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            try {
                p74 p74Var = this.X;
                p74Var.u0 = true;
                if (z) {
                    while (!t96Var.c()) {
                        try {
                            t96Var.e(new ju1((byte) 25));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                t96Var.a();
                v74Var.f = null;
                p74Var.u0 = false;
            } finally {
                ww6.v(z88VarC, z88VarG, h13VarE);
            }
        }
    }

    public final tq8 e(Object obj) {
        return !this.X.H() ? new a84() : new b84(this, obj);
    }

    public final void f(int i) {
        boolean z;
        boolean z2 = false;
        this.r0 = 0;
        List listO = this.X.o();
        jq5 jq5Var = (jq5) listO;
        int i2 = (((dr5) jq5Var.Y).Z - this.s0) - 1;
        if (i <= i2) {
            this.o0.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objG = this.j0.g((p74) jq5Var.get(i3));
                    objG.getClass();
                    ((nq5) this.o0.Y).a(((v74) objG).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.Z.k(this.o0);
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            z = false;
            while (i2 >= i) {
                try {
                    p74 p74Var = (p74) ((jq5) listO).get(i2);
                    Object objG2 = this.j0.g(p74Var);
                    objG2.getClass();
                    v74 v74Var = (v74) objG2;
                    Object obj = v74Var.a;
                    if (((nq5) this.o0.Y).c(obj)) {
                        this.r0++;
                        if (((Boolean) v74Var.g.getValue()).booleanValue()) {
                            t74 t74Var = p74Var.K0;
                            a85 a85Var = t74Var.p;
                            n74 n74Var = n74.Z;
                            a85Var.p0 = n74Var;
                            oz4 oz4Var = t74Var.q;
                            if (oz4Var != null) {
                                oz4Var.n0 = n74Var;
                            }
                            l(v74Var, false);
                            if (v74Var.h) {
                                z = true;
                            }
                        }
                    } else {
                        p74 p74Var2 = this.X;
                        p74Var2.u0 = true;
                        this.j0.k(p74Var);
                        fg1 fg1Var = v74Var.c;
                        if (fg1Var != null) {
                            fg1Var.m();
                        }
                        this.X.R(i2, 1);
                        p74Var2.u0 = false;
                    }
                    this.k0.k(obj);
                    i2--;
                } catch (Throwable th) {
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    throw th;
                }
            }
            ww6.v(z88VarC, z88VarG, h13VarE);
        } else {
            z = false;
        }
        if (z) {
            synchronized (g98.c) {
                uq5 uq5Var = g98.j.h;
                if (uq5Var != null) {
                    if (uq5Var.h()) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                g98.c();
            }
        }
        h();
    }

    public final void g(Object obj) {
        h();
        p74 p74Var = (p74) this.n0.k(obj);
        p74 p74Var2 = this.X;
        if (p74Var != null) {
            if (this.s0 <= 0) {
                gq3.b("No pre-composed items to dispose");
            }
            int i = ((dr5) ((jq5) p74Var2.o()).Y).i(p74Var);
            if (i < ((dr5) ((jq5) p74Var2.o()).Y).Z - this.s0) {
                gq3.b("Item is not in pre-composed item range");
            }
            this.r0++;
            this.s0--;
            v74 v74Var = (v74) this.j0.g(p74Var);
            if (v74Var != null) {
                d(v74Var);
            }
            int i2 = (((dr5) ((jq5) p74Var2.o()).Y).Z - this.s0) - this.r0;
            j(i, i2);
            f(i2);
        }
        if (this.q0.h(obj)) {
            p74.W(p74Var2, true, 6);
        }
    }

    public final void h() {
        int i = ((dr5) ((jq5) this.X.o()).Y).Z;
        int i2 = this.j0.e;
        if (i2 != i) {
            gq3.a("Inconsistency between the count of nodes tracked by the state (" + i2 + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        int i3 = this.r0;
        int i4 = this.s0;
        if ((i - i3) - i4 < 0) {
            StringBuilder sbU = u06.u("Incorrect state. Total children ", i, ". Reusable children ", i3, ". Precomposed children ");
            sbU.append(i4);
            gq3.a(sbU.toString());
        }
        int i5 = this.n0.e;
        int i6 = this.s0;
        if (i5 == i6) {
            return;
        }
        gq3.a("Incorrect state. Precomposed children " + i6 + ". Map size " + i5);
    }

    public final void i(boolean z) {
        this.s0 = 0;
        this.n0.a();
        List listO = this.X.o();
        int i = ((dr5) ((jq5) listO).Y).Z;
        if (this.r0 != i) {
            this.r0 = i;
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    p74 p74Var = (p74) ((jq5) listO).get(i2);
                    v74 v74Var = (v74) this.j0.g(p74Var);
                    if (v74Var != null && ((Boolean) v74Var.g.getValue()).booleanValue()) {
                        t74 t74Var = p74Var.K0;
                        a85 a85Var = t74Var.p;
                        n74 n74Var = n74.Z;
                        a85Var.p0 = n74Var;
                        oz4 oz4Var = t74Var.q;
                        if (oz4Var != null) {
                            oz4Var.n0 = n74Var;
                        }
                        l(v74Var, z);
                        v74Var.a = mj7.l;
                    }
                } catch (Throwable th) {
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    throw th;
                }
            }
            ww6.v(z88VarC, z88VarG, h13VarE);
            this.k0.a();
        }
        h();
    }

    public final void j(int i, int i2) {
        p74 p74Var = this.X;
        p74Var.u0 = true;
        p74Var.M(i, i2, 1);
        p74Var.u0 = false;
    }

    public final void k(Object obj, v13 v13Var, boolean z) {
        p74 p74Var = this.X;
        if (p74Var.H()) {
            h();
            if (this.k0.c(obj)) {
                return;
            }
            this.p0.k(obj);
            tq5 tq5Var = this.n0;
            Object objG = tq5Var.g(obj);
            if (objG == null) {
                objG = n(obj);
                if (objG != null) {
                    j(((dr5) ((jq5) p74Var.o()).Y).i(objG), ((dr5) ((jq5) p74Var.o()).Y).Z);
                    this.s0++;
                } else {
                    int i = ((dr5) ((jq5) p74Var.o()).Y).Z;
                    p74 p74Var2 = new p74(2);
                    p74Var.u0 = true;
                    p74Var.B(i, p74Var2);
                    p74Var.u0 = false;
                    this.s0++;
                    objG = p74Var2;
                }
                tq5Var.m(obj, objG);
            }
            m((p74) objG, obj, z, v13Var);
        }
    }

    public final void l(v74 v74Var, boolean z) {
        fg1 fg1Var;
        if (z || !v74Var.h) {
            v74Var.g = n62.N(Boolean.FALSE);
        } else {
            v74Var.g.setValue(Boolean.FALSE);
        }
        if (v74Var.f != null) {
            d(v74Var);
            return;
        }
        if (z) {
            fg1 fg1Var2 = v74Var.c;
            if (fg1Var2 != null) {
                fg1Var2.l();
                return;
            }
            return;
        }
        s26 s26VarM69getOutOfFrameExecutor = ((rg) s74.a(this.X)).m69getOutOfFrameExecutor();
        if (s26VarM69getOutOfFrameExecutor != null) {
            ((rg) s26VarM69getOutOfFrameExecutor).D(new il1(v74Var, (byte) 18));
        } else {
            if (v74Var.h || (fg1Var = v74Var.c) == null) {
                return;
            }
            fg1Var.l();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0092 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d5, B:66:0x00d9, B:78:0x011d, B:67:0x00e6, B:68:0x00f1, B:70:0x00f5, B:72:0x010a, B:76:0x0114, B:75:0x010f, B:77:0x011a, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:81:0x0127, B:82:0x0131), top: B:85:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d5, B:66:0x00d9, B:78:0x011d, B:67:0x00e6, B:68:0x00f1, B:70:0x00f5, B:72:0x010a, B:76:0x0114, B:75:0x010f, B:77:0x011a, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:81:0x0127, B:82:0x0131), top: B:85:0x0076 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(p74 p74Var, Object obj, boolean z, v13 v13Var) {
        boolean z2;
        fg1 fg1Var;
        tq5 tq5Var = this.j0;
        Object objG = tq5Var.g(p74Var);
        Object obj2 = objG;
        if (objG == null) {
            ce1 ce1Var = tt3.g;
            v74 v74Var = new v74();
            v74Var.a = obj;
            v74Var.b = ce1Var;
            v74Var.c = null;
            v74Var.g = n62.N(Boolean.TRUE);
            tq5Var.m(p74Var, v74Var);
            obj2 = v74Var;
        }
        v74 v74Var2 = (v74) obj2;
        boolean z3 = v74Var2.b != v13Var;
        if (v74Var2.f != null) {
            if (z3) {
                d(v74Var2);
            } else if (z) {
                return;
            } else {
                c(v74Var2, true);
            }
        }
        fg1 fg1Var2 = v74Var2.c;
        if (fg1Var2 != null) {
            synchronized (fg1Var2.h0) {
                z2 = fg1Var2.r0.e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || v74Var2.d) {
            v74Var2.b = v13Var;
            if (v74Var2.f != null) {
                gq3.a("new subcompose call while paused composition is still active");
            }
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            try {
                p74 p74Var2 = this.X;
                p74Var2.u0 = true;
                fg1 fg1Var3 = v74Var2.c;
                ag1 ag1Var = this.Y;
                if (ag1Var == null) {
                    gq3.c("parent composition reference not set");
                    throw new id1();
                }
                if (fg1Var3 == null) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = s1a.a;
                        fg1Var = new fg1(ag1Var, new pi9(p74Var));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = s1a.a;
                        fg1Var = new fg1(ag1Var, new pi9(p74Var));
                    }
                    fg1Var3 = fg1Var;
                } else {
                    if (fg1Var3.A0 == 3) {
                        if (z) {
                        }
                        fg1Var3 = fg1Var;
                    }
                }
                v74Var2.c = fg1Var3;
                v13 ce1Var2 = v74Var2.b;
                if (((rg) s74.a(this.X)).m69getOutOfFrameExecutor() != null) {
                    v74Var2.h = false;
                } else {
                    v74Var2.h = true;
                    ce1Var2 = new ce1(1524156494, true, new cy1(v74Var2, ce1Var2, (byte) 18));
                }
                if (z) {
                    if (v74Var2.e) {
                        fg1Var3.i();
                        fg1Var3.q();
                        v74Var2.f = fg1Var3.k(true, ce1Var2);
                    } else {
                        v74Var2.f = fg1Var3.k(fg1Var3.i(), ce1Var2);
                    }
                } else if (v74Var2.e) {
                    fg1Var3.i();
                    fg1Var3.q();
                    b33 b33Var = fg1Var3.z0;
                    b33Var.z = 0;
                    b33Var.y = true;
                    fg1Var3.X.a(fg1Var3, ce1Var2);
                    if (b33Var.G || b33Var.z != 0) {
                        qt6.a("Cannot disable reuse from root if it was caused by other groups");
                    }
                    b33Var.z = -1;
                    b33Var.y = false;
                } else {
                    fg1Var3.A(ce1Var2);
                }
                v74Var2.e = false;
                p74Var2.u0 = false;
                ww6.v(z88VarC, z88VarG, h13VarE);
                v74Var2.d = false;
            } catch (Throwable th) {
                ww6.v(z88VarC, z88VarG, h13VarE);
                throw th;
            }
        }
    }

    public final p74 n(Object obj) {
        tq5 tq5Var;
        int i;
        if (this.r0 == 0) {
            return null;
        }
        jq5 jq5Var = (jq5) this.X.o();
        int i2 = ((dr5) jq5Var.Y).Z - this.s0;
        int i3 = i2 - this.r0;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            tq5Var = this.j0;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objG = tq5Var.g((p74) jq5Var.get(i5));
            objG.getClass();
            if (tt3.o0(((v74) objG).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (i4 >= i3) {
                Object objG2 = tq5Var.g((p74) jq5Var.get(i4));
                objG2.getClass();
                v74 v74Var = (v74) objG2;
                Object obj2 = v74Var.a;
                if (obj2 == mj7.l || this.Z.t(obj, obj2)) {
                    v74Var.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
            i5 = i4;
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            j(i5, i3);
        }
        this.r0--;
        p74 p74Var = (p74) jq5Var.get(i3);
        Object objG3 = tq5Var.g(p74Var);
        objG3.getClass();
        v74 v74Var2 = (v74) objG3;
        v74Var2.g = n62.N(Boolean.TRUE);
        v74Var2.e = true;
        v74Var2.d = true;
        return p74Var;
    }
}
