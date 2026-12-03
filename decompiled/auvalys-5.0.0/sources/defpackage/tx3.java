package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tx3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ tx3(int i, int i2, h13 h13Var) {
        this.X = (byte) 0;
        this.Y = i;
        this.Z = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ky3.n(i, (h13) obj3, (lf1) obj, o42.t0(1));
                break;
            case 1:
                q84 q84Var = (q84) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ht3 ht3VarK = q84Var.b.g.k(i);
                    ((m84) ht3VarK.c).d.j(s84.a, Integer.valueOf(i - ht3VarK.a), b33Var, 6);
                    break;
                }
            case 2:
                mb4 mb4Var = (mb4) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ht3 ht3VarK2 = mb4Var.b.f.k(i);
                    ((jb4) ht3VarK2.c).c.j(mb4Var.c, Integer.valueOf(i - ht3VarK2.a), b33Var2, 0);
                    break;
                }
            case 3:
                l66 l66Var = (l66) obj3;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    ht3 ht3VarK3 = l66Var.b.w().k(i);
                    ((g66) ht3VarK3.c).b.j(o66.a, Integer.valueOf(i - ht3VarK3.a), b33Var3, 0);
                    break;
                }
            case 4:
                ((Integer) obj2).getClass();
                zi6.b((ej6) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 5:
                it6 it6Var = (it6) obj3;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    String strI = un9.i(R.string.poster_card_reset, b33Var4);
                    boolean zI = b33Var4.i(it6Var) | b33Var4.e(i);
                    Object objP = b33Var4.P();
                    if (zI || objP == kf1.a) {
                        objP = new t62((Object) it6Var, i, (byte) 4);
                        b33Var4.k0(objP);
                    }
                    f72.n(strI, null, false, false, null, (f13) objP, b33Var4, 0, 30);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                tt3.d((hl3) obj3, i, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ tx3(hl3 hl3Var, int i, int i2) {
        this.X = (byte) 6;
        this.Z = hl3Var;
        this.Y = i;
    }

    public /* synthetic */ tx3(Object obj, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
    }
}
