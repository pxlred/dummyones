package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pn0 implements rn0 {
    public final or2 b;
    public final i6a c;
    public final hk0 d;

    public pn0(sp0 sp0Var, ti2 ti2Var, or2 or2Var, vu2 vu2Var, nm8 nm8Var, jc9 jc9Var, uz4 uz4Var, g6a g6aVar, i6a i6aVar, hk0 hk0Var, nm9 nm9Var, rm9 rm9Var, st9 st9Var) {
        sp0Var.getClass();
        ti2Var.getClass();
        or2Var.getClass();
        vu2Var.getClass();
        nm8Var.getClass();
        jc9Var.getClass();
        uz4Var.getClass();
        g6aVar.getClass();
        i6aVar.getClass();
        hk0Var.getClass();
        nm9Var.getClass();
        rm9Var.getClass();
        st9Var.getClass();
        this.b = or2Var;
        this.c = i6aVar;
        this.d = hk0Var;
    }

    @Override // defpackage.rn0
    public final void a() {
        this.c.a();
    }

    @Override // defpackage.rn0
    public final void b(hy7 hy7Var) {
        this.c.b(hy7Var);
    }

    @Override // defpackage.rn0
    public final void c(wg1 wg1Var) {
        wg1Var.getClass();
        hk0 hk0Var = this.d;
        gm0 gm0Var = new gm0((byte) 2);
        wg1Var.h(new tc(gm0Var, wg1Var, (byte) 2));
        k26 k26VarM = k26.m(gm0Var.Y);
        hk0Var.getClass();
        ik0 ik0Var = hk0Var.X;
        synchronized (ik0Var.X) {
            for (i30 i30Var : k26VarM.c()) {
                i30Var.getClass();
                ik0Var.Z.Y.x(i30Var, vg1.X, k26VarM.d(i30Var));
            }
        }
        r55.c0(sg0.D(hk0Var.X.a(hk0Var.h0, true), "addCaptureRequestOptions"));
    }

    @Override // defpackage.rn0
    public final void d(int i) {
        boolean z = true;
        this.b.c(i, true);
        if (i != 1 && i != 0) {
            z = false;
        }
        this.c.c(z);
    }

    @Override // defpackage.rn0
    public final void e(rj3 rj3Var) {
        this.b.getClass();
    }

    @Override // defpackage.rn0
    public final wg1 f() {
        n85 n85Var;
        ik0 ik0Var = this.d.X;
        synchronized (ik0Var.X) {
            hm0 hm0VarA = ik0Var.Z.a();
            gm0 gm0Var = new gm0((byte) 2);
            hm0VarA.h(new tc(gm0Var, hm0VarA, (byte) 2));
            n85Var = new n85(k26.m(gm0Var.Y), (byte) 22);
        }
        return n85Var;
    }

    @Override // defpackage.rn0
    public final void g() {
        hk0 hk0Var = this.d;
        ik0 ik0Var = hk0Var.X;
        synchronized (ik0Var.X) {
            ik0Var.Z = new gm0((byte) 0);
        }
        r55.c0(sg0.D(hk0Var.X.a(hk0Var.h0, true), "clearCaptureRequestOptions"));
    }
}
