package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k01 implements v13 {
    public final /* synthetic */ byte X = 3;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ k01(int i, long j, long j2, String str, String str2) {
        this.h0 = str;
        this.i0 = str2;
        this.Y = j;
        this.Z = j2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        String strF;
        byte b = this.X;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        long j = this.Z;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        switch (b) {
            case 0:
                z01 z01Var = (z01) obj4;
                c21 c21Var = (c21) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, il5Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, ka1VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    String strB = z01Var != null ? c21Var.b(z01Var) : "–";
                    rb2 rb2Var = i89.b;
                    z69.b(strB, null, this.Y, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(56), ax2.l0, ((dh9) b33Var.k(rb2Var)).b.a.f, 0L, null, 0, hk8.h(62), null, 16646105), b33Var, 0, 0, 131066);
                    if (z01Var != null) {
                        mp5 mp5VarC = c21Var.c(z01Var);
                        if (mp5VarC != null) {
                            char[] cArr = np5.a;
                            strF = np5.f(mp5VarC.a, c21Var.d);
                        } else {
                            strF = "";
                        }
                    } else {
                        strF = null;
                    }
                    if (c21Var.g <= 0 || strF == null) {
                        b33Var.b0(-887696637);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-887829224);
                        z69.b(un9.j(R.string.chord_sounds, new Object[]{strF}, b33Var), null, p81.c(j, 0.65f), 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 0, 0, 131066);
                        b33Var.q(false);
                    }
                    b33Var.q(true);
                    break;
                }
            case 1:
                aq5 aq5Var = (aq5) obj4;
                pj8 pj8Var = (pj8) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ll5 ll5VarF = k02.F(l68.m(il5Var, 36.0f), aq5Var, b33Var2, 54);
                    boolean zG = b33Var2.g(pj8Var);
                    long j2 = this.Y;
                    boolean zF = b33Var2.f(j2) | zG;
                    Object objP = b33Var2.P();
                    if (zF || objP == kf1.a) {
                        objP = new y11(j2, pj8Var, (byte) 0);
                        b33Var2.k0(objP);
                    }
                    ll5 ll5VarK = y06.K(ll5VarF, (h13) objP);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarK);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM2);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB2);
                    fi3.a(a01.d(), un9.i(R.string.chord_toggle, b33Var2), l68.m(il5Var, 22.0f), k75.Z(j, j2, v62.A(((Number) pj8Var.getValue()).floatValue(), 0.0f, 1.0f)), b33Var2, 384, 0);
                    b33Var2.q(true);
                    break;
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                y12.A(this.Y, this.Z, (h13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                s38.E((String) obj4, (String) obj3, this.Y, this.Z, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ k01(long j, long j2, h13 h13Var, f13 f13Var, int i) {
        this.Y = j;
        this.Z = j2;
        this.h0 = h13Var;
        this.i0 = f13Var;
    }

    public /* synthetic */ k01(z01 z01Var, long j, c21 c21Var, long j2) {
        this.h0 = z01Var;
        this.Y = j;
        this.i0 = c21Var;
        this.Z = j2;
    }

    public /* synthetic */ k01(aq5 aq5Var, vm vmVar, long j, long j2) {
        this.h0 = aq5Var;
        this.i0 = vmVar;
        this.Y = j;
        this.Z = j2;
    }
}
