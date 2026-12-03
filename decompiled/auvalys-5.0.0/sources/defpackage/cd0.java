package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cd0 extends kl5 implements h74, ow7 {
    public h13 s0;

    public cd0(h13 h13Var) {
        this.s0 = h13Var;
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        p08 p08Var;
        boolean z;
        yv5 yv5VarX0 = eh9.x0(this, 2);
        if (yv5VarX0.R0) {
            p08Var = yv5VarX0.N0;
            z = yv5VarX0.Q0;
        } else {
            vh7 vh7Var = yd5.t;
            if (vh7Var == null) {
                yd5.t = new vh7();
            } else {
                vh7Var.d();
            }
            vh7 vh7Var2 = yd5.t;
            vh7Var2.getClass();
            vh7Var2.v0 = yv5VarX0.y0.C0;
            vh7Var2.t0 = y32.e0(yv5VarX0.Z);
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            try {
                this.s0.b(vh7Var2);
                ww6.v(z88VarC, z88VarG, h13VarE);
                p08Var = vh7Var2.q0;
                z = vh7Var2.r0;
            } catch (Throwable th) {
                ww6.v(z88VarC, z88VarG, h13VarE);
                throw th;
            }
        }
        if (z) {
            uw7.n(ww7Var, p08Var);
        }
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        ud6 ud6VarS = x75Var.S(j);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new p70(ud6VarS, this, (byte) 3));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.s0 + ")";
    }

    @Override // defpackage.ow7
    public final boolean y() {
        return false;
    }
}
