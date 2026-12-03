package defpackage;

import ai.onnxruntime.R;
import android.graphics.Bitmap;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n60 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ w13 l0;

    public /* synthetic */ n60(r02 r02Var, y64 y64Var, d70 d70Var, im1 im1Var, boolean z, f13 f13Var, v13 v13Var) {
        this.h0 = r02Var;
        this.i0 = y64Var;
        this.j0 = d70Var;
        this.k0 = im1Var;
        this.Y = z;
        this.Z = f13Var;
        this.l0 = v13Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, byte, int] */
    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        sp1 sp1Var;
        long j;
        ?? r11;
        boolean z;
        Object obj4;
        String str;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        w13 w13Var = this.l0;
        Object obj5 = this.k0;
        Object obj6 = this.j0;
        Object obj7 = this.i0;
        Object obj8 = this.h0;
        switch (b) {
            case 0:
                r02 r02Var = (r02) obj8;
                y64 y64Var = (y64) obj7;
                d70 d70Var = (d70) obj6;
                im1 im1Var = (im1) obj5;
                v13 v13Var = (v13) w13Var;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                qe0Var.getClass();
                long j2 = qe0Var.b;
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    WeakHashMap weakHashMap = f0a.v;
                    bj9 bj9Var = new bj9(lp8.c(b33Var).g, lp8.c(b33Var).b);
                    float fD0 = r02Var.D0(56.0f);
                    float fD02 = r02Var.D0(16.0f);
                    float fA = bj9Var.a(r02Var) + fD0;
                    float fC = bj9Var.c(r02Var) + fD0;
                    float fD = bj9Var.d(r02Var, y64Var);
                    float fMin = Math.min((qi1.h(j2) - fD) - bj9Var.b(r02Var, y64Var), (qi1.g(j2) - fA) - fC) - (fD02 * 2.0f);
                    if (fMin < 1.0f) {
                        fMin = 1.0f;
                    }
                    long jFloatToRawIntBits = (Float.floatToRawIntBits((((fD + r12) - r11) - fMin) / 2.0f) << 32) | (Float.floatToRawIntBits((((fA + r3) - fC) - fMin) / 2.0f) & 4294967295L);
                    boolean zG = b33Var.g(d70Var) | b33Var.d(fMin);
                    Object objP = b33Var.P();
                    if (zG || objP == zh0Var) {
                        if (d70Var != null) {
                            Bitmap bitmap = d70Var.a;
                            objP = new sp1(new z50(fMin, bitmap.getWidth(), bitmap.getHeight()), im1Var);
                        } else {
                            objP = null;
                        }
                        b33Var.k0(objP);
                    }
                    sp1 sp1Var2 = (sp1) objP;
                    if (d70Var == null || sp1Var2 == null) {
                        sp1Var = sp1Var2;
                        j = jFloatToRawIntBits;
                        r11 = 0;
                        b33Var.b0(-1382309007);
                    } else {
                        b33Var.b0(-1984254379);
                        sg0.w(d70Var, sp1Var2, jFloatToRawIntBits, b33Var, 8);
                        sp1Var = sp1Var2;
                        j = jFloatToRawIntBits;
                        r11 = 0;
                    }
                    b33Var.q(r11);
                    sg0.e(j, fMin, b33Var, r11);
                    if (sp1Var != null) {
                        b33Var.b0(-1382245953);
                        d6.j(b33Var, xt8.c(xt8.c(l68.c, sp1Var, new dy5(j), new t60(r11, j, sp1Var)), sp1Var, new dy5(j), new t60((byte) 1, j, sp1Var)));
                        b33Var.q(r11);
                    } else {
                        b33Var.b0(-1382154596);
                        ll5 ll5VarA = qe0Var.a(il5Var, t.j0);
                        boolean zF = b33Var.f(j) | b33Var.d(fMin);
                        Object objP2 = b33Var.P();
                        if (zF || objP2 == zh0Var) {
                            z = false;
                            c60 c60Var = new c60(j, fMin, false ? 1 : 0);
                            b33Var.k0(c60Var);
                            obj4 = c60Var;
                        } else {
                            z = false;
                            obj4 = objP2;
                        }
                        r55.b(yd5.C(ll5VarA, (h13) obj4), 36.0f, 0L, b33Var, 48, 4);
                        b33Var.q(z);
                    }
                    String strI = un9.i(R.string.profile_photo_adjust, b33Var);
                    b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).c, 0L, hk8.h(17), null, null, null, null, hk8.g(-0.2d), null, 0, hk8.h(22), null, 0, 16646013);
                    long j3 = ((k76) b33Var.k(i89.a)).e;
                    ll5 ll5VarJ0 = rr5.j0(sg0.r0(qe0Var.a(il5Var, t.k0), new si4(bj9Var, 31)), 24.0f, 16.0f, 24.0f, 0.0f, 8);
                    Object objP3 = b33Var.P();
                    Object obj9 = objP3;
                    if (objP3 == zh0Var) {
                        w10 w10Var = new w10((byte) 15);
                        b33Var.k0(w10Var);
                        obj9 = w10Var;
                    }
                    z69.b(strI, nw7.b(ll5VarJ0, false, (h13) obj9), j3, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarA, b33Var, 0, 24576, 114680);
                    ll5 ll5VarG0 = rr5.g0(sg0.r0(l68.f(qe0Var.a(il5Var, t.q0), 1.0f), new si4(bj9Var, 47)), 4.0f, 6.0f);
                    el7 el7VarA = cl7.a(rw.i, t.t0, b33Var, 54);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, el7VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    String strI2 = un9.i(R.string.look_cancel, b33Var);
                    boolean z2 = this.Y;
                    sg0.n(strI2, false, z2, this.Z, b33Var, 48);
                    String strI3 = un9.i(R.string.profile_photo_choose, b33Var);
                    boolean z3 = z2 && sp1Var != null;
                    boolean zI = b33Var.i(d70Var) | b33Var.g(sp1Var) | b33Var.g(v13Var);
                    Object objP4 = b33Var.P();
                    Object obj10 = objP4;
                    if (zI || objP4 == zh0Var) {
                        eb ebVar = new eb(d70Var, sp1Var, v13Var, (byte) 5);
                        b33Var.k0(ebVar);
                        obj10 = ebVar;
                    }
                    sg0.n(strI3, true, z3, (f13) obj10, b33Var, 48);
                    b33Var.q(true);
                    break;
                }
            default:
                zq5 zq5Var = (zq5) obj8;
                List list = (List) obj7;
                f13 f13Var = (f13) obj6;
                th6 th6Var = (th6) obj5;
                h13 h13Var = (h13) w13Var;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var2, 48);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, il5Var);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var2, ne1Var, el7VarA2);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var2, ne1Var2, sb6VarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var2, ne1Var3, numValueOf);
                    nl8.y(b33Var2);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var2, ne1Var4, ll5VarB2);
                    boolean z4 = this.Y;
                    if (z4) {
                        e86 e86Var = di3.a;
                        str = "lock";
                    } else {
                        e86 e86Var2 = di3.a;
                        str = "unlock";
                    }
                    o32.k(wl1.f(null, str), un9.i(R.string.look_queue_lock, b33Var2), null, 0.0f, false, Boolean.valueOf(z4), this.Z, b33Var2, 0, 28);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode3 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM3 = b33Var2.m();
                    ll5 ll5VarB3 = bi1.B(b33Var2, il5Var);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var, b85VarC);
                    nl8.B(b33Var2, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB3);
                    hl3 hl3VarA = di3.a("more_horiz", new qy(null, (byte) 0));
                    String strI4 = un9.i(R.string.look_more, b33Var2);
                    boolean zG2 = b33Var2.g(zq5Var);
                    Object objP5 = b33Var2.P();
                    if (zG2 || objP5 == zh0Var) {
                        objP5 = new f37(zq5Var, (byte) 5);
                        b33Var2.k0(objP5);
                    }
                    o32.k(hl3VarA, strI4, null, 0.0f, false, null, (f13) objP5, b33Var2, 0, 60);
                    boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                    boolean zG3 = b33Var2.g(zq5Var);
                    Object objP6 = b33Var2.P();
                    if (zG3 || objP6 == zh0Var) {
                        objP6 = new f37(zq5Var, (byte) 6);
                        b33Var2.k0(objP6);
                    }
                    qv3.e(zBooleanValue, (f13) objP6, 0.0f, rw.Y(1367682700, new mu((Object) list, (Object) zq5Var, (Object) f13Var, (Object) th6Var, h13Var, (byte) 9), b33Var2), b33Var2, 3072);
                    b33Var2.q(true);
                    b33Var2.q(true);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ n60(boolean z, f13 f13Var, zq5 zq5Var, List list, f13 f13Var2, th6 th6Var, h13 h13Var) {
        this.Y = z;
        this.Z = f13Var;
        this.h0 = zq5Var;
        this.i0 = list;
        this.j0 = f13Var2;
        this.k0 = th6Var;
        this.l0 = h13Var;
    }
}
