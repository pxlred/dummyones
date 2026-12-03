package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gm7 extends kl5 implements h74 {
    public final /* synthetic */ km7 s0;

    public gm7(km7 km7Var) {
        this.s0 = km7Var;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        x75Var.getClass();
        ud6 ud6VarS = x75Var.S(j);
        int i = ud6VarS.X;
        int i2 = i < 1 ? 1 : i;
        km7 km7Var = this.s0;
        km7Var.c = i2;
        int i3 = ud6VarS.Y;
        km7Var.d = i3 >= 1 ? i3 : 1;
        return e85Var.c0(i, i3, he2.X, new y97(ud6VarS, km7Var, (byte) 9));
    }
}
