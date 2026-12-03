package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class b60 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ b60(tr7 tr7Var, ny3 ny3Var, x46 x46Var, wp7 wp7Var, boolean z, int i) {
        this.X = (byte) 10;
        this.h0 = tr7Var;
        this.Y = ny3Var;
        this.i0 = x46Var;
        this.j0 = wp7Var;
        this.Z = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        ne1 ne1Var;
        boolean z;
        il5 il5Var;
        ll5 ll5VarG0;
        boolean z2;
        byte b = this.X;
        zh0 zh0Var = kf1.a;
        Object obj3 = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Y;
        Object obj5 = this.j0;
        Object obj6 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sg0.o((d70) obj6, (f13) obj4, this.Z, (f13) obj3, (v13) obj5, (lf1) obj, o42.t0(9));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(1);
                rw.p(iT0, (ux0) obj5, (lf1) obj, (f13) obj4, (ll5) obj3, (tb9) obj6, this.Z);
                break;
            case 2:
                ((Integer) obj2).getClass();
                mj7.a0((wp7) obj6, (String) obj4, this.Z, (wb4) obj3, (ce1) obj5, (lf1) obj, o42.t0(24585));
                break;
            case 3:
                ((Integer) obj2).getClass();
                m52.c((th6) obj6, (iq4) obj3, this.Z, (Map) obj5, (f13) obj4, (lf1) obj, o42.t0(9));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ju4.g(this.Z, (String) obj6, (h13) obj3, (h13) obj5, (f13) obj4, (lf1) obj, o42.t0(24961));
                break;
            case 5:
                ((Integer) obj2).getClass();
                st3.h((String) obj6, (String) obj4, this.Z, (String) obj3, (List) obj5, (lf1) obj, o42.t0(385));
                break;
            case 6:
                ((Integer) obj2).getClass();
                a66.p((List) obj6, this.i0, this.Z, (h13) obj5, (f13) obj4, (lf1) obj, o42.t0(1));
                break;
            case 7:
                f13 f13Var = (f13) obj4;
                zq5 zq5Var = (zq5) obj6;
                Context context = (Context) obj3;
                zq5 zq5Var2 = (zq5) obj5;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    vs vsVar = rw.e;
                    lb0 lb0Var = t.v0;
                    ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    il5 il5Var2 = il5.b;
                    ll5 ll5VarB = bi1.B(b33Var, il5Var2);
                    ff1.l.getClass();
                    b33Var.e0();
                    boolean z3 = b33Var.T;
                    do3 do3Var = p74.W0;
                    if (z3) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    ne1 ne1Var2 = t.O0;
                    nl8.B(b33Var, ne1Var2, ka1VarA);
                    ne1 ne1Var3 = t.N0;
                    nl8.B(b33Var, ne1Var3, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var4 = t.P0;
                    nl8.B(b33Var, ne1Var4, numValueOf);
                    nl8.y(b33Var);
                    ne1 ne1Var5 = t.M0;
                    nl8.B(b33Var, ne1Var5, ll5VarB);
                    String str = (String) zq5Var.getValue();
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        ne1Var = ne1Var3;
                        objP = new mq4(zq5Var, (byte) 22);
                        b33Var.k0(objP);
                    } else {
                        ne1Var = ne1Var3;
                    }
                    h13 h13Var = (h13) objP;
                    String strI = un9.i(R.string.playlists_name, b33Var);
                    boolean zG = b33Var.g(f13Var);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == zh0Var) {
                        objP2 = new u50(f13Var, (byte) 18);
                        b33Var.k0(objP2);
                    }
                    f13 f13Var2 = (f13) objP2;
                    ne1 ne1Var6 = ne1Var;
                    v62.m(str, h13Var, strI, f13Var2, b33Var, 48);
                    b33 b33Var2 = b33Var;
                    if (this.Z) {
                        fo0.C(12.0f, -969190805, b33Var2, b33Var2, il5Var2);
                        boolean z4 = ((ez4) b33Var2.k(i89.c)).a;
                        ll5 ll5VarF = l68.f(il5Var2, 1.0f);
                        if (z4) {
                            b33Var2.b0(-1555276140);
                            il5Var = il5Var2;
                            ll5VarG0 = rr5.g0(bi1.h(rr5.B(il5Var2, hk7.b(10.0f)), p81.c(((k76) b33Var2.k(i89.a)).e, 0.08f), oz.z), 12.0f, 8.0f);
                            b33Var2.q(false);
                        } else {
                            il5Var = il5Var2;
                            b33Var2.b0(-1555274576);
                            b33Var2.q(false);
                            ll5VarG0 = il5Var;
                        }
                        ll5 ll5VarC = ll5VarF.c(ll5VarG0);
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                        int iHashCode2 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM2 = b33Var2.m();
                        ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarC);
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var2, el7VarA);
                        nl8.B(b33Var2, ne1Var6, sb6VarM2);
                        fo0.t(iHashCode2, b33Var2, ne1Var4, b33Var2);
                        nl8.B(b33Var2, ne1Var5, ll5VarB2);
                        e84 e84Var = new e84(1.0f, true);
                        ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, 0);
                        int iHashCode3 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM3 = b33Var2.m();
                        ll5 ll5VarB3 = bi1.B(b33Var2, e84Var);
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var2, ka1VarA2);
                        nl8.B(b33Var2, ne1Var6, sb6VarM3);
                        fo0.t(iHashCode3, b33Var2, ne1Var4, b33Var2);
                        nl8.B(b33Var2, ne1Var5, ll5VarB3);
                        String strI2 = un9.i(R.string.playlists_sync_switch, b33Var2);
                        rb2 rb2Var = i89.b;
                        b89 b89Var = ((dh9) b33Var2.k(rb2Var)).c;
                        rb2 rb2Var2 = i89.a;
                        z69.b(strI2, null, ((k76) b33Var2.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, 0, 0, 131066);
                        z69.b(un9.i(R.string.playlists_sync_warning, b33Var2), null, ((k76) b33Var2.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).j, b33Var2, 0, 0, 131066);
                        fo0.w(b33Var2, true, il5Var, 12.0f, b33Var2);
                        boolean zBooleanValue = ((Boolean) zq5Var2.getValue()).booleanValue();
                        boolean zI = b33Var2.i(context);
                        Object objP3 = b33Var2.P();
                        if (zI || objP3 == zh0Var) {
                            z = true;
                            objP3 = new hp4(context, zq5Var2, 1 == true ? 1 : 0);
                            b33Var2.k0(objP3);
                        } else {
                            z = true;
                        }
                        rw.c(zBooleanValue, (h13) objP3, false, null, b33Var2, 0, 12);
                        b33Var2 = b33Var2;
                        b33Var2.q(z);
                        b33Var2.q(false);
                    } else {
                        z = true;
                        b33Var2.b0(-968007814);
                        b33Var2.q(false);
                    }
                    b33Var2.q(z);
                    break;
                }
            case 8:
                ((Integer) obj2).getClass();
                v62.t((fk6) obj6, (String) obj3, this.Z, (bq) obj5, (f13) obj4, (lf1) obj, o42.t0(4097));
                break;
            case 9:
                aj0 aj0Var = (aj0) obj6;
                pj8 pj8Var = (pj8) obj4;
                aj7 aj7Var = (aj7) obj3;
                ux0 ux0Var = (ux0) obj5;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean z5 = (iIntValue2 & 3) != 2;
                int i = iIntValue2 & 1;
                b33 b33Var3 = (b33) lf1Var2;
                if (!b33Var3.S(i, z5)) {
                    b33Var3.V();
                    break;
                } else {
                    boolean zI2 = b33Var3.i(aj0Var);
                    boolean z6 = this.Z;
                    boolean zH = b33Var3.h(z6) | zI2 | b33Var3.g(pj8Var) | b33Var3.e(aj7Var.ordinal());
                    Object objP4 = b33Var3.P();
                    if (zH || objP4 == zh0Var) {
                        z2 = z6;
                        objP4 = new uk(aj0Var, z2, aj7Var, pj8Var, (byte) 5);
                        b33Var3.k0(objP4);
                    } else {
                        z2 = z6;
                    }
                    rw.e(z2, (h13) objP4, null, false, ux0Var, b33Var3, 0);
                    break;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                ps7.k((tr7) obj6, (ny3) obj4, (x46) obj3, (wp7) obj5, this.Z, (lf1) obj, o42.t0(4105));
                break;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                s55.m((di8) obj6, (ql7) obj5, this.Z, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                tt3.P((zz7) obj6, (String) obj3, this.Z, (e84) obj5, (f13) obj4, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ b60(f13 f13Var, zq5 zq5Var, zq5 zq5Var2, Context context, boolean z) {
        this.X = (byte) 7;
        this.Y = f13Var;
        this.Z = z;
        this.h0 = zq5Var;
        this.i0 = context;
        this.j0 = zq5Var2;
    }

    public /* synthetic */ b60(int i, ux0 ux0Var, f13 f13Var, ll5 ll5Var, tb9 tb9Var, boolean z) {
        this.X = (byte) 1;
        this.h0 = tb9Var;
        this.Y = f13Var;
        this.i0 = ll5Var;
        this.Z = z;
        this.j0 = ux0Var;
    }

    public /* synthetic */ b60(di8 di8Var, ql7 ql7Var, boolean z, f13 f13Var, f13 f13Var2, int i) {
        this.X = (byte) 11;
        this.h0 = di8Var;
        this.j0 = ql7Var;
        this.Z = z;
        this.Y = f13Var;
        this.i0 = f13Var2;
    }

    public /* synthetic */ b60(Object obj, Object obj2, boolean z, Object obj3, f13 f13Var, int i, byte b) {
        this.X = b;
        this.h0 = obj;
        this.i0 = obj2;
        this.Z = z;
        this.j0 = obj3;
        this.Y = f13Var;
    }

    public /* synthetic */ b60(Object obj, Object obj2, boolean z, Object obj3, Object obj4, int i, byte b) {
        this.X = b;
        this.h0 = obj;
        this.Y = obj2;
        this.Z = z;
        this.i0 = obj3;
        this.j0 = obj4;
    }

    public /* synthetic */ b60(boolean z, aj0 aj0Var, pj8 pj8Var, aj7 aj7Var, ux0 ux0Var) {
        this.X = (byte) 9;
        this.Z = z;
        this.h0 = aj0Var;
        this.Y = pj8Var;
        this.i0 = aj7Var;
        this.j0 = ux0Var;
    }

    public /* synthetic */ b60(boolean z, String str, h13 h13Var, h13 h13Var2, f13 f13Var, int i) {
        this.X = (byte) 4;
        this.Z = z;
        this.h0 = str;
        this.i0 = h13Var;
        this.j0 = h13Var2;
        this.Y = f13Var;
    }
}
