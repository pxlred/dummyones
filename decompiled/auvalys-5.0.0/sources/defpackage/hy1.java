package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hy1 implements qy1 {
    public final /* synthetic */ oy1 X;

    public /* synthetic */ hy1(oy1 oy1Var) {
        this.X = oy1Var;
    }

    @Override // defpackage.qy1
    public jd7 c(int i, sc9 sc9Var, int[] iArr) {
        cm3 cm3VarJ = fm3.j();
        for (int i2 = 0; i2 < sc9Var.a; i2++) {
            cm3VarJ.c(new ly1(i, sc9Var, i2, this.X, iArr[i2]));
        }
        return cm3VarJ.f();
    }
}
