package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bk5 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ bk5(int i, long j, fc5 fc5Var, boolean z) {
        this.i0 = fc5Var;
        this.h0 = j;
        this.Y = z;
        this.Z = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        Object obj3 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                s38.H((fc5) obj3, this.h0, this.Y, (lf1) obj, o42.t0(i | 1));
                break;
            default:
                ca9 ca9Var = (ca9) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strV = aa9.v(this.Y ? 1 : 0, ca9Var.k(), i, b33Var);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    il5 il5Var = il5.b;
                    ll5 ll5VarB = bi1.B(b33Var, il5Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    boolean zG = b33Var.g(strV);
                    Object objP = b33Var.P();
                    if (!zG) {
                        Object obj4 = objP;
                        if (objP == kf1.a) {
                            ub8 ub8Var = new ub8(strV, (byte) 16);
                            b33Var.k0(ub8Var);
                            obj4 = ub8Var;
                        }
                        z69.b(gj0.a(i, 14), nw7.b(il5Var, false, (h13) obj4), this.h0, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b33Var, 0, 0, 262136);
                        b33Var.q(true);
                        break;
                    }
                }
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bk5(int i, ca9 ca9Var, int i2, long j) {
        this.Y = i;
        this.i0 = ca9Var;
        this.Z = i2;
        this.h0 = j;
    }
}
