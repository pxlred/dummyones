package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r21 implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ep3 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ zi7 h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ Object j0;

    public r21(ep3 ep3Var, tb9 tb9Var, boolean z, zi7 zi7Var, f13 f13Var) {
        this.Y = ep3Var;
        this.j0 = tb9Var;
        this.Z = z;
        this.h0 = zi7Var;
        this.i0 = f13Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        Object obj4 = this.j0;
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
                ll5 ll5VarA = bp3.a(il5Var, aq5Var, ep3Var);
                zi7 zi7Var = this.h0;
                f13 f13Var = this.i0;
                ll5 ll5VarC = ll5VarA.c(new q21(aq5Var, null, false, this.Z, (String) obj4, zi7Var, f13Var));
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
                ll5 ll5VarC2 = bp3.a(il5Var, aq5Var2, ep3Var).c(new rf9((tb9) obj4, aq5Var2, null, this.Z, this.h0, this.i0));
                b33Var2.q(false);
                return ll5VarC2;
        }
    }

    public r21(ep3 ep3Var, boolean z, String str, zi7 zi7Var, f13 f13Var) {
        this.Y = ep3Var;
        this.Z = z;
        this.j0 = str;
        this.h0 = zi7Var;
        this.i0 = f13Var;
    }
}
