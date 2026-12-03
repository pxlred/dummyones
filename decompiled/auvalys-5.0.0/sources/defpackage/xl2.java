package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xl2 implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ xl2(wb4 wb4Var, x46 x46Var, int i, wp7 wp7Var) {
        this.Y = wb4Var;
        this.i0 = x46Var;
        this.Z = i;
        this.h0 = wp7Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        int i = this.Z;
        dj9 dj9Var = dj9.a;
        Object obj4 = kf1.a;
        boolean z = true;
        Object obj5 = this.h0;
        Object obj6 = this.i0;
        Object obj7 = this.Y;
        switch (b) {
            case 0:
                wb4 wb4Var = (wb4) obj7;
                x46 x46Var = (x46) obj6;
                wp7 wp7Var = (wp7) obj5;
                List list = (List) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                list.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((b33) lf1Var).g(list) : ((b33) lf1Var).i(list) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    if ((iIntValue & 14) != 4 && ((iIntValue & 8) == 0 || !b33Var.i(list))) {
                        z = false;
                    }
                    boolean zE = b33Var.e(i) | z | b33Var.i(wp7Var);
                    Object objP = b33Var.P();
                    if (zE || objP == obj4) {
                        objP = new yl2(list, i, wp7Var, z ? (byte) 1 : (byte) 0);
                        b33Var.k0(objP);
                    }
                    e32.b(null, wb4Var, x46Var, false, null, null, null, false, null, (h13) objP, b33Var, 0, 505);
                    break;
                }
            case 1:
                f5a f5aVar = (f5a) obj6;
                wb4 wb4Var2 = (wb4) obj7;
                wp7 wp7Var2 = (wp7) obj5;
                x46 x46Var2 = (x46) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                x46Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(x46Var2) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    e5a e5aVarA = f5aVar.a();
                    boolean zI = b33Var2.i(f5aVar);
                    Object objP2 = b33Var2.P();
                    if (zI || objP2 == obj4) {
                        objP2 = new r8(f5aVar, (byte) 4);
                        b33Var2.k0(objP2);
                    }
                    r55.v(e5aVarA, (f13) objP2, rw.Y(-742173810, new wl2(x46Var2, (byte) 3), b33Var2), rw.Y(1411008555, new xl2(wb4Var2, x46Var2, i, wp7Var2), b33Var2), b33Var2, 3456, 0);
                    break;
                }
            default:
                um umVar = (um) obj7;
                um umVar2 = (um) obj6;
                c87 c87Var = (c87) obj5;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    b33Var3.V();
                    break;
                } else {
                    float f = ((d72) bd1.L0(new d72((qe0Var.d() * 0.84f) + 0.0f), new d72((qe0Var.c() * 0.94f) + 0.0f))).X;
                    int i2 = this.Z;
                    ld2 ld2Var = new ld2(0L, o97.c(i2) << 32, o97.c(i2) << 32, i2 << 32);
                    ll5 ll5VarM = l68.m(il5.b, f);
                    boolean zE2 = b33Var3.e(i2) | b33Var3.i(umVar) | b33Var3.i(umVar2) | b33Var3.e(c87Var.ordinal()) | b33Var3.i(ld2Var);
                    Object objP3 = b33Var3.P();
                    if (zE2 || objP3 == obj4) {
                        Object ja1Var = new ja1(i2, umVar, umVar2, c87Var, ld2Var);
                        b33Var3.k0(ja1Var);
                        objP3 = ja1Var;
                    }
                    d6.j(b33Var3, y06.L(ll5VarM, (h13) objP3));
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ xl2(o97 o97Var, int i, um umVar, um umVar2, c87 c87Var) {
        this.Z = i;
        this.Y = umVar;
        this.i0 = umVar2;
        this.h0 = c87Var;
    }

    public /* synthetic */ xl2(f5a f5aVar, wb4 wb4Var, int i, wp7 wp7Var) {
        this.i0 = f5aVar;
        this.Y = wb4Var;
        this.Z = i;
        this.h0 = wp7Var;
    }
}
