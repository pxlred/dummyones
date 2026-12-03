package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s21 implements x13 {
    public final /* synthetic */ ep3 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ zi7 h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ f13 j0;

    public s21(ep3 ep3Var, boolean z, String str, zi7 zi7Var, f13 f13Var, f13 f13Var2) {
        this.X = ep3Var;
        this.Y = z;
        this.Z = str;
        this.h0 = zi7Var;
        this.i0 = f13Var;
        this.j0 = f13Var2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        b33 b33Var = (b33) ((lf1) obj2);
        b33Var.b0(-1525724089);
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = fo0.h(b33Var);
        }
        aq5 aq5Var = (aq5) objP;
        ll5 ll5VarC = bp3.a(il5.b, aq5Var, this.X).c(new sa1(this.i0, this.j0, null, aq5Var, this.h0, this.Z, false, this.Y));
        b33Var.q(false);
        return ll5VarC;
    }
}
