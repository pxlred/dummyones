package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x49 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ pj8 Y;
    public final /* synthetic */ r49 Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ oe9 l0;
    public final /* synthetic */ b89 m0;
    public final /* synthetic */ b89 n0;
    public final /* synthetic */ x13 o0;

    public /* synthetic */ x49(pj8 pj8Var, r49 r49Var, boolean z, boolean z2, boolean z3, boolean z4, oe9 oe9Var, b89 b89Var, b89 b89Var2, x13 x13Var, int i) {
        this.Y = pj8Var;
        this.Z = r49Var;
        this.h0 = z;
        this.i0 = z2;
        this.j0 = z3;
        this.k0 = z4;
        this.l0 = oe9Var;
        this.m0 = b89Var;
        this.n0 = b89Var2;
        this.o0 = x13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                nl8.c(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, (lf1) obj, o42.t0(1));
                break;
            default:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    nl8.c(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, b33Var, 0);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ x49(le9 le9Var, r49 r49Var, boolean z, boolean z2, boolean z3, boolean z4, oe9 oe9Var, b89 b89Var, b89 b89Var2, x13 x13Var) {
        this.Y = le9Var;
        this.Z = r49Var;
        this.h0 = z;
        this.i0 = z2;
        this.j0 = z3;
        this.k0 = z4;
        this.l0 = oe9Var;
        this.m0 = b89Var;
        this.n0 = b89Var2;
        this.o0 = x13Var;
    }
}
