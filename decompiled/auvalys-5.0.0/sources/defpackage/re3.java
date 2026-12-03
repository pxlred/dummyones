package defpackage;

import ai.onnxruntime.R;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class re3 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ re3(float f, h80 h80Var) {
        this.X = (byte) 1;
        this.Y = f;
        this.Z = h80Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        float f = this.Y;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Z;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                b17 b17Var = (b17) obj4;
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    s07.a.a(b17Var, ((Boolean) be3.c.getValue()).booleanValue(), rr5.j0(oe0Var.a(il5Var, t.k0), 0.0f, this.Y, 0.0f, 0.0f, 13), 0L, 0L, 0.0f, b33Var, 1572864);
                    break;
                }
            case 1:
                h80 h80Var = (h80) obj4;
                lj3 lj3Var = (lj3) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((b33) lf1Var2).g(lj3Var) : ((b33) lf1Var2).i(lj3Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else if (lj3Var == null) {
                    b33Var2.b0(-1713510231);
                    b33Var2.q(false);
                    break;
                } else {
                    b33Var2.b0(-1714243908);
                    ll5 ll5VarK = l68.k(il5Var, f);
                    boolean zG = b33Var2.g(h80Var);
                    Object objP = b33Var2.P();
                    if (zG || objP == zh0Var) {
                        objP = new g94(h80Var, (byte) 16);
                        b33Var2.k0(objP);
                    }
                    o32.d(lj3Var, yd5.C(ll5VarK, (h13) objP), kj1.a, b33Var2, (iIntValue2 & 14) | 24624, 232);
                    b33Var2.q(false);
                    break;
                }
            case 2:
                e85 e85Var = (e85) obj;
                x75 x75Var = (x75) obj2;
                qi1 qi1Var = (qi1) obj3;
                e85Var.getClass();
                x75Var.getClass();
                int iM0 = ((Boolean) ((f13) obj4).a()).booleanValue() ? e85Var.M0(f) : 0;
                long j = qi1Var.a;
                int i = qi1.i(j) - iM0;
                int i2 = i < 0 ? 0 : i;
                int iG = qi1.g(qi1Var.a) - iM0;
                ud6 ud6VarS = x75Var.S(qi1.a(0, 0, i2, iG < 0 ? 0 : iG, 3, j));
                break;
            case 3:
                final ib9 ib9Var = (ib9) obj4;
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
                    float fC = (qe0Var.c() * 0.4f) + 0.0f;
                    boolean z = ib9Var != null && ib9Var.c == null;
                    vf2 vf2VarC = qf2.c(rw.h0(140, 0, null, 6), 0.0f, 2);
                    rb2 rb2Var = i89.c;
                    vf2 vf2VarA = vf2VarC.a(qf2.e(rw.f0(((ez4) b33Var3.k(rb2Var)).b ? 0.6f : 0.78f, 420.0f, null, 4), 0.85f, 4));
                    zj2 zj2VarA = qf2.d(rw.h0(160, 0, null, 6), 0.0f, 2).a(qf2.f(rw.h0(160, 0, null, 6), 0.95f, 4));
                    ll5 ll5VarC0 = sg0.c0(qe0Var.a(il5Var, t.k0), 0.0f, (fC - 60.0f) + 0.0f, 1);
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    mj7.G(z, ll5VarC0, vf2VarA, zj2VarA, null, rw.Y(1766055549, new x13() { // from class: hb9
                        @Override // defpackage.x13
                        public final Object d(Object obj5, Object obj6, Object obj7) {
                            byte b2 = objArr2;
                            dj9 dj9Var2 = dj9.a;
                            zh0 zh0Var2 = kf1.a;
                            ib9 ib9Var2 = ib9Var;
                            jo joVar = (jo) obj5;
                            lf1 lf1Var4 = (lf1) obj6;
                            int iIntValue4 = ((Integer) obj7).intValue();
                            switch (b2) {
                                case 0:
                                    joVar.getClass();
                                    b33 b33Var4 = (b33) lf1Var4;
                                    if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                        b33Var4.V();
                                        break;
                                    } else {
                                        Object objP2 = b33Var4.P();
                                        if (objP2 == zh0Var2) {
                                            objP2 = n62.N(ib9Var2);
                                            b33Var4.k0(objP2);
                                        }
                                        zq5 zq5Var = (zq5) objP2;
                                        if (ib9Var2 != null && ib9Var2.c == null) {
                                            zq5Var.setValue(ib9Var2);
                                        }
                                        ib9 ib9Var3 = (ib9) zq5Var.getValue();
                                        if (ib9Var3 == null) {
                                            b33Var4.b0(-788371187);
                                        } else {
                                            b33Var4.b0(-788371186);
                                            s55.d(ib9Var3, b33Var4, 0);
                                        }
                                        b33Var4.q(false);
                                        break;
                                    }
                                    break;
                                default:
                                    joVar.getClass();
                                    b33 b33Var5 = (b33) lf1Var4;
                                    if (!b33Var5.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                        b33Var5.V();
                                        break;
                                    } else {
                                        Object objP3 = b33Var5.P();
                                        if (objP3 == zh0Var2) {
                                            objP3 = n62.N(ib9Var2);
                                            b33Var5.k0(objP3);
                                        }
                                        zq5 zq5Var2 = (zq5) objP3;
                                        if (ib9Var2 != null && ib9Var2.c != null) {
                                            zq5Var2.setValue(ib9Var2);
                                        }
                                        ib9 ib9Var4 = (ib9) zq5Var2.getValue();
                                        if (ib9Var4 == null) {
                                            b33Var5.b0(-360859365);
                                        } else {
                                            b33Var5.b0(-360859364);
                                            s55.a(ib9Var4, b33Var5, 0);
                                        }
                                        b33Var5.q(false);
                                        break;
                                    }
                                    break;
                            }
                            return dj9Var2;
                        }
                    }, b33Var3), b33Var3, 199680);
                    boolean z2 = (ib9Var == null || ib9Var.c == null) ? false : true;
                    li8 li8VarF0 = rw.f0(((ez4) b33Var3.k(rb2Var)).b ? 0.68f : 0.85f, 420.0f, null, 4);
                    Object objP2 = b33Var3.P();
                    if (objP2 == zh0Var) {
                        objP2 = new e59((byte) 20);
                        b33Var3.k0(objP2);
                    }
                    vf2 vf2VarA2 = new vf2(new lf2((kn2) null, new i78(new mi0((h13) objP2, (byte) 3), li8VarF0), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125)).a(qf2.c(rw.h0(160, 0, null, 6), 0.0f, 2));
                    zg9 zg9VarH0 = rw.h0(160, 0, null, 6);
                    Object objP3 = b33Var3.P();
                    if (objP3 == zh0Var) {
                        objP3 = new e59((byte) 21);
                        b33Var3.k0(objP3);
                    }
                    final byte b2 = 1;
                    mj7.G(z2, rr5.j0(bi1.O(qe0Var.a(il5Var, t.q0), bi1.o), 0.0f, 0.0f, 0.0f, this.Y, 7), vf2VarA2, new zj2(new lf2((kn2) null, new i78(new mi0((h13) objP3, (byte) 4), zg9VarH0), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125)).a(qf2.d(rw.h0(140, 0, null, 6), 0.0f, 2)), null, rw.Y(1178433140, new x13() { // from class: hb9
                        @Override // defpackage.x13
                        public final Object d(Object obj5, Object obj6, Object obj7) {
                            byte b22 = b2;
                            dj9 dj9Var2 = dj9.a;
                            zh0 zh0Var2 = kf1.a;
                            ib9 ib9Var2 = ib9Var;
                            jo joVar = (jo) obj5;
                            lf1 lf1Var4 = (lf1) obj6;
                            int iIntValue4 = ((Integer) obj7).intValue();
                            switch (b22) {
                                case 0:
                                    joVar.getClass();
                                    b33 b33Var4 = (b33) lf1Var4;
                                    if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                        b33Var4.V();
                                        break;
                                    } else {
                                        Object objP22 = b33Var4.P();
                                        if (objP22 == zh0Var2) {
                                            objP22 = n62.N(ib9Var2);
                                            b33Var4.k0(objP22);
                                        }
                                        zq5 zq5Var = (zq5) objP22;
                                        if (ib9Var2 != null && ib9Var2.c == null) {
                                            zq5Var.setValue(ib9Var2);
                                        }
                                        ib9 ib9Var3 = (ib9) zq5Var.getValue();
                                        if (ib9Var3 == null) {
                                            b33Var4.b0(-788371187);
                                        } else {
                                            b33Var4.b0(-788371186);
                                            s55.d(ib9Var3, b33Var4, 0);
                                        }
                                        b33Var4.q(false);
                                        break;
                                    }
                                    break;
                                default:
                                    joVar.getClass();
                                    b33 b33Var5 = (b33) lf1Var4;
                                    if (!b33Var5.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                        b33Var5.V();
                                        break;
                                    } else {
                                        Object objP32 = b33Var5.P();
                                        if (objP32 == zh0Var2) {
                                            objP32 = n62.N(ib9Var2);
                                            b33Var5.k0(objP32);
                                        }
                                        zq5 zq5Var2 = (zq5) objP32;
                                        if (ib9Var2 != null && ib9Var2.c != null) {
                                            zq5Var2.setValue(ib9Var2);
                                        }
                                        ib9 ib9Var4 = (ib9) zq5Var2.getValue();
                                        if (ib9Var4 == null) {
                                            b33Var5.b0(-360859365);
                                        } else {
                                            b33Var5.b0(-360859364);
                                            s55.a(ib9Var4, b33Var5, 0);
                                        }
                                        b33Var5.q(false);
                                        break;
                                    }
                                    break;
                            }
                            return dj9Var2;
                        }
                    }, b33Var3), b33Var3, 199680);
                    break;
                }
                break;
            default:
                wb4 wb4Var = (wb4) obj4;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    b33Var4.V();
                    break;
                } else {
                    String strI = un9.i(R.string.you_title, b33Var4);
                    boolean zG2 = b33Var4.g(wb4Var) | b33Var4.d(f);
                    Object objP4 = b33Var4.P();
                    if (zG2 || objP4 == zh0Var) {
                        objP4 = new lb3(wb4Var, f, (byte) 8);
                        b33Var4.k0(objP4);
                    }
                    sp8.a(0, b33Var4, (f13) objP4, null, strI);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ re3(Object obj, float f, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = f;
    }
}
