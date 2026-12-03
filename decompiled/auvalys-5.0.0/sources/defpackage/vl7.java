package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vl7 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ boolean h0;

    public /* synthetic */ vl7(byte b, Object obj, boolean z, boolean z2) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
        this.h0 = z2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                h13 h13Var = (h13) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    rw.c(this.Y, h13Var, this.h0, null, b33Var, 0, 8);
                    break;
                }
            case 1:
                h13 h13Var2 = (h13) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    rw.c(this.Y, h13Var2, this.h0, null, b33Var2, 0, 8);
                    break;
                }
            default:
                wp7 wp7Var = (wp7) obj3;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    boolean z = this.Y;
                    zh0 zh0Var = kf1.a;
                    if (z) {
                        b33Var3.b0(-1899595693);
                        String strI = un9.i(R.string.you_identify, b33Var3);
                        e86 e86Var = di3.a;
                        hl3 hl3VarF = wl1.f(null, "mic");
                        boolean zI = b33Var3.i(wp7Var);
                        Object objP = b33Var3.P();
                        if (zI || objP == zh0Var) {
                            objP = new i8(wp7Var, (byte) 27);
                            b33Var3.k0(objP);
                        }
                        n62.g(strI, hl3VarF, null, 0L, false, false, (f13) objP, b33Var3, 0, 508);
                    } else {
                        b33Var3.b0(1242184256);
                    }
                    b33Var3.q(false);
                    if (this.h0) {
                        b33Var3.b0(-1899591016);
                        String strI2 = un9.i(R.string.you_equalizer, b33Var3);
                        e86 e86Var2 = di3.a;
                        hl3 hl3VarF2 = wl1.f(null, "equalizer");
                        boolean zI2 = b33Var3.i(wp7Var);
                        Object objP2 = b33Var3.P();
                        if (zI2 || objP2 == zh0Var) {
                            objP2 = new i8(wp7Var, (byte) 28);
                            b33Var3.k0(objP2);
                        }
                        n62.g(strI2, hl3VarF2, null, 0L, false, false, (f13) objP2, b33Var3, 0, 508);
                    } else {
                        b33Var3.b0(1242334048);
                    }
                    b33Var3.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
