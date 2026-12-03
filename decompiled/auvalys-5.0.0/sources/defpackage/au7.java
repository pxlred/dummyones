package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class au7 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ep3 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ zi7 i0;
    public final /* synthetic */ w13 j0;

    public /* synthetic */ au7(ep3 ep3Var, boolean z, boolean z2, zi7 zi7Var, w13 w13Var, byte b) {
        this.X = b;
        this.Y = ep3Var;
        this.Z = z;
        this.h0 = z2;
        this.i0 = zi7Var;
        this.j0 = w13Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        w13 w13Var = this.j0;
        ep3 ep3Var = this.Y;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        switch (b) {
            case 0:
                ((Number) obj3).intValue();
                b33 b33Var = (b33) ((lf1) obj2);
                b33Var.b0(-1525724089);
                Object objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP;
                ll5 ll5VarC = bp3.a(il5Var, aq5Var, ep3Var).c(new yt7(this.Z, aq5Var, null, this.h0, this.i0, (f13) w13Var));
                b33Var.q(false);
                return ll5VarC;
            default:
                ((Number) obj3).intValue();
                b33 b33Var2 = (b33) ((lf1) obj2);
                b33Var2.b0(-1525724089);
                Object objP2 = b33Var2.P();
                if (objP2 == zh0Var) {
                    objP2 = fo0.h(b33Var2);
                }
                aq5 aq5Var2 = (aq5) objP2;
                ll5 ll5VarC2 = bp3.a(il5Var, aq5Var2, ep3Var).c(new rb9(this.Z, aq5Var2, null, this.h0, this.i0, (h13) w13Var));
                b33Var2.q(false);
                return ll5VarC2;
        }
    }
}
