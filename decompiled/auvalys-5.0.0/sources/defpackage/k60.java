package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k60 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ um Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ bq i0;
    public final /* synthetic */ zq5 j0;

    public /* synthetic */ k60(f13 f13Var, zq5 zq5Var, um umVar, bq bqVar, zq5 zq5Var2) {
        this.h0 = f13Var;
        this.Y = zq5Var;
        this.Z = umVar;
        this.i0 = bqVar;
        this.j0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    cw3.b(0, b33Var);
                    sg0.p(0, b33Var);
                    f13 f13Var = this.h0;
                    sd0.a(false, f13Var, b33Var, 0, 1);
                    xz6 xz6Var = i89.a;
                    k76 k76VarC = (k76) b33Var.k(xz6Var);
                    if (!k76VarC.n) {
                        k76VarC = i89.c(true, true);
                    }
                    st3.d(xz6Var.a(k76VarC), rw.Y(1687217890, new k60(this.Y, this.Z, f13Var, this.i0, this.j0), b33Var), b33Var, 56);
                    break;
                }
            default:
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    d70 d70Var = (d70) this.Y.getValue();
                    um umVar = this.Z;
                    boolean zI = b33Var2.i(umVar);
                    Object objP = b33Var2.P();
                    Object obj3 = kf1.a;
                    if (zI || objP == obj3) {
                        objP = new l60(umVar, (byte) 0);
                        b33Var2.k0(objP);
                    }
                    f13 f13Var2 = (f13) objP;
                    boolean z = !((Boolean) this.j0.getValue()).booleanValue();
                    bq bqVar = this.i0;
                    boolean zI2 = b33Var2.i(bqVar);
                    f13 f13Var3 = this.h0;
                    boolean zG = b33Var2.g(f13Var3) | zI2;
                    Object objP2 = b33Var2.P();
                    if (zG || objP2 == obj3) {
                        objP2 = new o8(bqVar, f13Var3);
                        b33Var2.k0(objP2);
                    }
                    sg0.o(d70Var, f13Var2, z, f13Var3, (v13) objP2, b33Var2, 8);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ k60(zq5 zq5Var, um umVar, f13 f13Var, bq bqVar, zq5 zq5Var2) {
        this.Y = zq5Var;
        this.Z = umVar;
        this.h0 = f13Var;
        this.i0 = bqVar;
        this.j0 = zq5Var2;
    }
}
