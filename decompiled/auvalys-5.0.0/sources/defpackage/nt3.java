package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class nt3 extends kl5 implements h74 {
    public final /* synthetic */ byte s0;

    public int G0(iz4 iz4Var, x75 x75Var, int i) {
        switch (this.s0) {
        }
        return x75Var.s0(i);
    }

    @Override // defpackage.h74
    public int O0(iz4 iz4Var, x75 x75Var, int i) {
        switch (this.s0) {
        }
        return x75Var.E(i);
    }

    public c85 j(e85 e85Var, x75 x75Var, long j) {
        long jR1 = r1(x75Var, j);
        if (s1()) {
            jR1 = ri1.e(j, jR1);
        }
        ud6 ud6VarS = x75Var.S(jR1);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 11));
    }

    public abstract long r1(x75 x75Var, long j);

    public abstract boolean s1();

    @Override // defpackage.h74
    public int u(iz4 iz4Var, x75 x75Var, int i) {
        switch (this.s0) {
        }
        return x75Var.P(i);
    }

    public int x0(iz4 iz4Var, x75 x75Var, int i) {
        switch (this.s0) {
        }
        return x75Var.j(i);
    }
}
