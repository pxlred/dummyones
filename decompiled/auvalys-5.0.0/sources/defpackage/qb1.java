package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qb1 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ sp5 Y;
    public final /* synthetic */ dl7 Z;

    public /* synthetic */ qb1(sp5 sp5Var, dl7 dl7Var, byte b) {
        this.X = b;
        this.Y = sp5Var;
        this.Z = dl7Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        dl7 dl7Var = this.Z;
        sp5 sp5Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else if (!(sp5Var instanceof oc9)) {
                    if (!(sp5Var instanceof bc)) {
                        b33Var.b0(1066609558);
                        b33Var.q(false);
                        break;
                    } else {
                        b33Var.b0(1066395255);
                        bc bcVar = (bc) sp5Var;
                        if (dl7Var.a.contains(bcVar.a)) {
                            b33Var.b0(172948940);
                            e86 e86Var = di3.a;
                            gf8.I(di3.a("heart_filled", new qy(null, (byte) 0)), b33Var, 0);
                        } else {
                            b33Var.b0(1066482520);
                        }
                        b33Var.q(false);
                        if (bcVar.f) {
                            b33Var.b0(172951435);
                            hl3 hl3VarF = f72.F();
                            e86 e86Var2 = di3.a;
                            gf8.I(di3.a("explicit", new qy(hl3VarF, (byte) 1)), b33Var, 0);
                        } else {
                            b33Var.b0(1066558904);
                        }
                        b33Var.q(false);
                        b33Var.q(false);
                        break;
                    }
                } else {
                    b33Var.b0(172940691);
                    Set set = dl7Var.a;
                    oc9 oc9Var = (oc9) sp5Var;
                    String str = oc9Var.a;
                    gf8.z(set.contains(str), oc9Var.g, false, dl7Var.d.contains(str), dl7Var.c.contains(str), b33Var, 0, 36);
                    b33Var.q(false);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else if (!(sp5Var instanceof bc)) {
                    b33Var2.b0(527917556);
                    b33Var2.q(false);
                    break;
                } else {
                    b33Var2.b0(527755147);
                    bc bcVar2 = (bc) sp5Var;
                    if (dl7Var.a.contains(bcVar2.a)) {
                        b33Var2.b0(-537163440);
                        e86 e86Var3 = di3.a;
                        gf8.I(di3.a("heart_filled", new qy(null, (byte) 0)), b33Var2, 0);
                    } else {
                        b33Var2.b0(527835220);
                    }
                    b33Var2.q(false);
                    if (bcVar2.f) {
                        b33Var2.b0(-537161201);
                        hl3 hl3VarF2 = f72.F();
                        e86 e86Var4 = di3.a;
                        gf8.I(di3.a("explicit", new qy(hl3VarF2, (byte) 1)), b33Var2, 0);
                    } else {
                        b33Var2.b0(527903668);
                    }
                    b33Var2.q(false);
                    b33Var2.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
