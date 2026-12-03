package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lx3 implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ float Y;
    public final /* synthetic */ x31 Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ zq5 i0;
    public final /* synthetic */ a86 j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lx3(float f, aj0 aj0Var, du6 du6Var, x31 x31Var, int i, zq5 zq5Var, a86 a86Var) {
        this.Y = f;
        this.k0 = aj0Var;
        this.l0 = du6Var;
        this.Z = x31Var;
        this.h0 = i;
        this.i0 = zq5Var;
        this.j0 = a86Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        switch (b) {
            case 0:
                h13 h13Var = (h13) obj5;
                h13 h13Var2 = (h13) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    zq5 zq5Var = this.i0;
                    boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                    a86 a86Var = this.j0;
                    float fH = zBooleanValue ? a86Var.h() : this.Y;
                    boolean zG = b33Var.g(h13Var);
                    Object objP = b33Var.P();
                    if (zG || objP == zh0Var) {
                        objP = new ox3((Object) h13Var, (Object) zq5Var, (Object) a86Var, (byte) 0);
                        b33Var.k0(objP);
                    }
                    h13 h13Var3 = (h13) objP;
                    boolean zG2 = b33Var.g(h13Var2);
                    Object objP2 = b33Var.P();
                    if (zG2 || objP2 == zh0Var) {
                        objP2 = new eb(h13Var2, zq5Var, a86Var, (byte) 26);
                        b33Var.k0(objP2);
                    }
                    rw.b(fH, h13Var3, null, this.Z, this.h0, false, (f13) objP2, 0L, 0L, 0L, b33Var, 0, 4004);
                    break;
                }
            default:
                aj0 aj0Var = (aj0) obj5;
                du6 du6Var = (du6) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    ll5 ll5VarJ0 = rr5.j0(il5.b, 0.0f, 6.0f, 0.0f, 3.0f, 5);
                    boolean zH = b33Var2.h(false) | b33Var2.i(aj0Var) | b33Var2.i(du6Var) | b33Var2.g(null);
                    Object objP3 = b33Var2.P();
                    zq5 zq5Var2 = this.i0;
                    a86 a86Var2 = this.j0;
                    if (zH || objP3 == zh0Var) {
                        objP3 = new y97(aj0Var, du6Var, zq5Var2, a86Var2);
                        b33Var2.k0(objP3);
                    }
                    h13 h13Var4 = (h13) objP3;
                    boolean zI = b33Var2.i(aj0Var) | b33Var2.i(du6Var);
                    Object objP4 = b33Var2.P();
                    if (zI || objP4 == zh0Var) {
                        ii6 ii6Var = new ii6((Object) aj0Var, (Object) du6Var, (Object) a86Var2, (Object) zq5Var2, (byte) 9);
                        b33Var2.k0(ii6Var);
                        objP4 = ii6Var;
                    }
                    rw.b(this.Y, h13Var4, ll5VarJ0, this.Z, this.h0, true, (f13) objP4, 0L, 0L, 0L, b33Var2, 384, 3968);
                    break;
                }
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lx3(float f, h13 h13Var, x31 x31Var, int i, h13 h13Var2, zq5 zq5Var, a86 a86Var) {
        this.Y = f;
        this.k0 = h13Var;
        this.Z = x31Var;
        this.h0 = i;
        this.l0 = h13Var2;
        this.i0 = zq5Var;
        this.j0 = a86Var;
    }
}
