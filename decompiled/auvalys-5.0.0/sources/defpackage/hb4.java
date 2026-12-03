package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hb4 extends kl5 implements ow7 {
    public f13 s0;
    public bb4 t0;
    public q26 u0;
    public boolean v0;
    public boolean w0;
    public yp7 x0;
    public final fb4 y0 = new fb4(this, 0);
    public fb4 z0;

    public hb4(f13 f13Var, bb4 bb4Var, q26 q26Var, boolean z, boolean z2) {
        this.s0 = f13Var;
        this.t0 = bb4Var;
        this.u0 = q26Var;
        this.v0 = z;
        this.w0 = z2;
        r1();
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        v44[] v44VarArr;
        uw7.q(ww7Var);
        ww7Var.a(tw7.Q, this.y0);
        q26 q26Var = this.u0;
        yp7 yp7Var = this.x0;
        if (q26Var == q26.X) {
            if (yp7Var == null) {
                tt3.N0("scrollAxisRange");
                throw null;
            }
            vw7 vw7Var = tw7.x;
            v44VarArr = uw7.a;
            v44 v44Var = v44VarArr[14];
            vw7Var.getClass();
            ww7Var.a(vw7Var, yp7Var);
        } else {
            if (yp7Var == null) {
                tt3.N0("scrollAxisRange");
                throw null;
            }
            vw7 vw7Var2 = tw7.w;
            v44VarArr = uw7.a;
            v44 v44Var2 = v44VarArr[13];
            vw7Var2.getClass();
            ww7Var.a(vw7Var2, yp7Var);
        }
        fb4 fb4Var = this.z0;
        if (fb4Var != null) {
            ww7Var.a(kw7.f, new u3(null, fb4Var));
        }
        ww7Var.a(kw7.C, new u3(null, new gs7((Object) new gb4(this, (byte) 2), (byte) 3)));
        k71 k71VarF = this.t0.f();
        vw7 vw7Var3 = tw7.f;
        v44 v44Var3 = v44VarArr[25];
        vw7Var3.getClass();
        ww7Var.a(vw7Var3, k71VarF);
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    public final void r1() {
        this.x0 = new yp7(new gb4(this, (byte) 0), new gb4(this, (byte) 1), this.w0);
        this.z0 = this.v0 ? new fb4(this, (byte) 1) : null;
    }
}
