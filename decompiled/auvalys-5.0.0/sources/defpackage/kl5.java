package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class kl5 implements b02 {
    public ck1 Y;
    public int Z;
    public kl5 i0;
    public kl5 j0;
    public tx5 k0;
    public yv5 l0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public by1 q0;
    public boolean r0;
    public kl5 X = this;
    public int h0 = -1;

    public final im1 f1() {
        ck1 ck1Var = this.Y;
        if (ck1Var != null) {
            return ck1Var;
        }
        ck1 ck1VarH = r55.h(((rg) eh9.B0(this)).getCoroutineContext().f0(new v14((t14) ((rg) eh9.B0(this)).getCoroutineContext().k0(u02.t0))));
        this.Y = ck1VarH;
        return ck1VarH;
    }

    public boolean g1() {
        return !(this instanceof m80);
    }

    public void h1() {
        if (this.r0) {
            gq3.b("node attached multiple times");
        }
        if (this.l0 == null) {
            gq3.b("attach invoked on a node without a coordinator");
        }
        this.r0 = true;
        this.o0 = true;
    }

    public void i1() {
        if (!this.r0) {
            gq3.b("Cannot detach a node that is not attached");
        }
        if (this.o0) {
            gq3.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.p0) {
            gq3.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.r0 = false;
        ck1 ck1Var = this.Y;
        if (ck1Var != null) {
            r55.B(ck1Var, new ol5("The Modifier.Node was detached", (byte) 1));
            this.Y = null;
        }
    }

    public void m1() {
        if (!this.r0) {
            gq3.b("reset() called on an unattached node");
        }
        l1();
    }

    public void n1() {
        if (!this.r0) {
            gq3.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.o0) {
            gq3.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.o0 = false;
        j1();
        this.p0 = true;
    }

    public void o1() {
        if (!this.r0) {
            gq3.b("node detached multiple times");
        }
        if (this.l0 == null) {
            gq3.b("detach invoked on a node without a coordinator");
        }
        if (!this.p0) {
            gq3.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.p0 = false;
        by1 by1Var = this.q0;
        if (by1Var != null) {
            by1Var.a();
        }
        k1();
    }

    public void p1(kl5 kl5Var) {
        this.X = kl5Var;
    }

    public void q1(yv5 yv5Var) {
        this.l0 = yv5Var;
    }

    public void j1() {
    }

    public void k1() {
    }

    public void l1() {
    }
}
