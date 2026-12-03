package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w46 extends kl5 implements h74 {
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public boolean w0;

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        int iM0 = e85Var.M0(this.u0) + e85Var.M0(this.s0);
        int iM02 = e85Var.M0(this.v0) + e85Var.M0(this.t0);
        ud6 ud6VarS = x75Var.S(ri1.i(j, -iM0, -iM02));
        return e85Var.c0(ri1.g(ud6VarS.X + iM0, j), ri1.f(ud6VarS.Y + iM02, j), he2.X, new ac4(this, ud6VarS, (byte) 23));
    }
}
