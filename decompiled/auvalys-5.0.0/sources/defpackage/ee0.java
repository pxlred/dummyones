package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ee0 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ud6 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ ee0(ud6 ud6Var, x75 x75Var, e85 e85Var, int i, int i2, fe0 fe0Var) {
        this.Y = ud6Var;
        this.i0 = x75Var;
        this.j0 = e85Var;
        this.Z = i;
        this.h0 = i2;
        this.k0 = fe0Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        switch (b) {
            case 0:
                y64 layoutDirection = ((e85) obj3).getLayoutDirection();
                qd qdVar = ((fe0) obj2).a;
                de0.d((td6) obj, this.Y, (x75) obj4, layoutDirection, this.Z, this.h0, qdVar);
                break;
            default:
                pj8 pj8Var = (pj8) obj3;
                ud6 ud6Var = (ud6) obj2;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                boolean zBooleanValue = ((Boolean) ((pj8) obj4).getValue()).booleanValue();
                int i = this.Z;
                int i2 = this.h0;
                if (!zBooleanValue) {
                    ud6 ud6Var2 = this.Y;
                    td6.C(td6Var, ud6Var2, i - ud6Var2.X, (i2 - ud6Var2.Y) / 2);
                }
                if (!((Boolean) pj8Var.getValue()).booleanValue()) {
                    td6.C(td6Var, ud6Var, i - ud6Var.X, (i2 - ud6Var.Y) / 2);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ee0(pj8 pj8Var, ud6 ud6Var, int i, int i2, pj8 pj8Var2, ud6 ud6Var2) {
        this.i0 = pj8Var;
        this.Y = ud6Var;
        this.Z = i;
        this.h0 = i2;
        this.j0 = pj8Var2;
        this.k0 = ud6Var2;
    }
}
