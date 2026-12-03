package defpackage;

import ai.onnxruntime.R;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o35 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ pj8 Y;
    public final /* synthetic */ k76 Z;
    public final /* synthetic */ aj0 h0;

    public /* synthetic */ o35(k76 k76Var, pj8 pj8Var, aj0 aj0Var) {
        this.Z = k76Var;
        this.Y = pj8Var;
        this.h0 = aj0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0170  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        int i;
        boolean z;
        int i2;
        int i3;
        String strH;
        zh0 zh0Var;
        boolean z2;
        long j;
        zh0 zh0Var2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var3 = kf1.a;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        boolean z3 = true;
        boolean z4 = false;
        aj0 aj0Var = this.h0;
        k76 k76Var = this.Z;
        pj8 pj8Var = this.Y;
        switch (b) {
            case 0:
                zh0 zh0Var4 = zh0Var3;
                float f = 8.0f;
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                lb0 lb0Var = t.v0;
                vs vsVar = rw.e;
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    ll5 ll5VarN = st3.N(l68.j(il5Var, 0.0f, 420.0f, 1), st3.E(b33Var), false, 14);
                    ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
                    aj0 aj0Var2 = aj0Var;
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarN);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, ka1VarA);
                    nl8.B(b33Var, ne1Var3, sb6VarM);
                    fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB);
                    b33Var.b0(-1022001872);
                    Iterator it = s35.b.iterator();
                    while (it.hasNext()) {
                        fe8 fe8Var = (fe8) it.next();
                        boolean z5 = !((Set) pj8Var.getValue()).contains(fe8Var.X);
                        Iterator it2 = it;
                        ll5 ll5VarH0 = rr5.h0(l68.f(il5Var, 1.0f), 0.0f, 6.0f, 1);
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                        il5 il5Var2 = il5Var;
                        int iHashCode2 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM2 = b33Var.m();
                        ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var4, el7VarA);
                        nl8.B(b33Var, ne1Var3, sb6VarM2);
                        fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
                        nl8.B(b33Var, ne1Var, ll5VarB2);
                        e84 e84Var = new e84(1.0f, true);
                        ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
                        int iHashCode3 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM3 = b33Var.m();
                        ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var4, ka1VarA2);
                        nl8.B(b33Var, ne1Var3, sb6VarM3);
                        fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                        nl8.B(b33Var, ne1Var, ll5VarB3);
                        switch (fe8Var.ordinal()) {
                            case 0:
                                i = R.string.lyrics_enable_betterlyrics;
                                break;
                            case 1:
                                i = R.string.lyrics_enable_binilyrics;
                                break;
                            case 2:
                                i = R.string.lyrics_enable_lrcred;
                                break;
                            case 3:
                                i = R.string.lyrics_enable_lrclib;
                                break;
                            case 4:
                                i = R.string.lyrics_enable_simpmusic;
                                break;
                            case 5:
                            default:
                                i = R.string.lyrics_enable_unison;
                                break;
                            case 6:
                                i = R.string.lyrics_enable_kugou;
                                break;
                            case 7:
                                i = R.string.lyrics_enable_paxsenix;
                                break;
                            case 8:
                                i = R.string.lyrics_enable_lyricsplus;
                                break;
                            case 9:
                                i = R.string.lyrics_enable_zemer;
                                break;
                        }
                        z69.b(un9.i(i, b33Var), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, am7.q(b33Var), b33Var, 0, 0, 131066);
                        switch (fe8Var.ordinal()) {
                            case 0:
                                z = false;
                                i2 = -507195774;
                                i3 = R.string.lyrics_desc_betterlyrics;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 1:
                                z = false;
                                i2 = -507193024;
                                i3 = R.string.lyrics_desc_binilyrics;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 2:
                                z = false;
                                i2 = -507190468;
                                i3 = R.string.lyrics_desc_lrcred;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 3:
                                z = false;
                                i2 = -507188068;
                                i3 = R.string.lyrics_desc_lrclib;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 4:
                                z = false;
                                i2 = -507185569;
                                i3 = R.string.lyrics_desc_simpmusic;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 5:
                                z = false;
                                i2 = -507183076;
                                i3 = R.string.lyrics_desc_unison;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 6:
                                z = false;
                                i2 = -507180709;
                                i3 = R.string.lyrics_desc_kugou;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 7:
                                z = false;
                                i2 = -507178274;
                                i3 = R.string.lyrics_desc_paxsenix;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 8:
                                z = false;
                                i2 = -507175648;
                                i3 = R.string.lyrics_desc_lyricsplus;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            case 9:
                                z = false;
                                i2 = -507173157;
                                i3 = R.string.lyrics_desc_zemer;
                                strH = um2.h(b33Var, i2, i3, b33Var, z);
                                break;
                            default:
                                b33Var.b0(1457562636);
                                z = false;
                                b33Var.q(false);
                                strH = null;
                                break;
                        }
                        String str = strH;
                        if (str == null) {
                            b33Var.b0(-1802059890);
                        } else {
                            b33Var.b0(-1802059889);
                            z69.b(str, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131066);
                            z = false;
                        }
                        b33Var.q(z);
                        fo0.w(b33Var, true, il5Var2, f, b33Var);
                        aj0 aj0Var3 = aj0Var2;
                        boolean zI = b33Var.i(aj0Var3) | b33Var.g(pj8Var) | b33Var.e(fe8Var.ordinal());
                        Object objP = b33Var.P();
                        if (zI) {
                            zh0Var = zh0Var4;
                        } else {
                            zh0Var = zh0Var4;
                            if (objP == zh0Var) {
                            }
                            rw.c(z5, (h13) objP, false, null, b33Var, 0, 12);
                            b33Var.q(true);
                            aj0Var2 = aj0Var3;
                            zh0Var4 = zh0Var;
                            il5Var = il5Var2;
                            f = 8.0f;
                            it = it2;
                        }
                        objP = new ox3(aj0Var3, fe8Var, pj8Var, (byte) 11);
                        b33Var.k0(objP);
                        rw.c(z5, (h13) objP, false, null, b33Var, 0, 12);
                        b33Var.q(true);
                        aj0Var2 = aj0Var3;
                        zh0Var4 = zh0Var;
                        il5Var = il5Var2;
                        f = 8.0f;
                        it = it2;
                    }
                    wl1.v(b33Var, false, il5Var, f, b33Var);
                    z69.b(un9.i(R.string.lyrics_providers_note, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131066);
                    b33Var.q(true);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ut2) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    Iterator it3 = km6.i0.iterator();
                    while (it3.hasNext()) {
                        km6 km6Var = (km6) it3.next();
                        boolean z6 = km6Var == ((km6) pj8Var.getValue()) ? z3 : z4;
                        ll5 ll5VarH = l68.h(il5Var, 48.0f);
                        nb0 nb0Var = t.n0;
                        b85 b85VarC = de0.c(nb0Var, z4);
                        zh0 zh0Var5 = zh0Var3;
                        int iHashCode4 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM4 = b33Var2.m();
                        ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarH);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        ne1 ne1Var5 = t.O0;
                        nl8.B(b33Var2, ne1Var5, b85VarC);
                        ne1 ne1Var6 = t.N0;
                        nl8.B(b33Var2, ne1Var6, sb6VarM4);
                        Integer numValueOf = Integer.valueOf(iHashCode4);
                        ne1 ne1Var7 = t.P0;
                        nl8.B(b33Var2, ne1Var7, numValueOf);
                        nl8.y(b33Var2);
                        ne1 ne1Var8 = t.M0;
                        nl8.B(b33Var2, ne1Var8, ll5VarB4);
                        Iterator it4 = it3;
                        ll5 ll5VarB5 = rr5.B(l68.h(il5Var, 32.0f), hk7.b(8.0f));
                        if (z6) {
                            z2 = z6;
                            j = k76Var.e;
                        } else {
                            z2 = z6;
                            j = k76Var.c;
                        }
                        dj9 dj9Var2 = dj9Var;
                        ll5 ll5VarH2 = bi1.h(ll5VarB5, j, oz.z);
                        boolean zI2 = b33Var2.i(aj0Var) | b33Var2.e(km6Var.ordinal());
                        Object objP2 = b33Var2.P();
                        if (zI2) {
                            zh0Var2 = zh0Var5;
                        } else {
                            zh0Var2 = zh0Var5;
                            if (objP2 == zh0Var2) {
                            }
                            zh0 zh0Var6 = zh0Var2;
                            ll5 ll5VarH02 = rr5.h0(eh9.Z(ll5VarH2, false, null, null, (f13) objP2, 15), 16.0f, 0.0f, 2);
                            b85 b85VarC2 = de0.c(nb0Var, false);
                            int iHashCode5 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM5 = b33Var2.m();
                            ll5 ll5VarB6 = bi1.B(b33Var2, ll5VarH02);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.n0();
                            } else {
                                b33Var2.l(do3Var);
                            }
                            nl8.B(b33Var2, ne1Var5, b85VarC2);
                            nl8.B(b33Var2, ne1Var6, sb6VarM5);
                            fo0.t(iHashCode5, b33Var2, ne1Var7, b33Var2);
                            nl8.B(b33Var2, ne1Var8, ll5VarB6);
                            z69.b(v62.h0(km6Var, b33Var2), null, !z2 ? k76Var.a : k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(i89.b)).k, 0L, 0L, !z2 ? ax2.l0 : ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 24576, 114682);
                            b33Var2.q(true);
                            b33Var2.q(true);
                            z3 = true;
                            zh0Var3 = zh0Var6;
                            dj9Var = dj9Var2;
                            z4 = false;
                            it3 = it4;
                        }
                        objP2 = new sf6(aj0Var, km6Var, (byte) 5);
                        b33Var2.k0(objP2);
                        zh0 zh0Var62 = zh0Var2;
                        ll5 ll5VarH022 = rr5.h0(eh9.Z(ll5VarH2, false, null, null, (f13) objP2, 15), 16.0f, 0.0f, 2);
                        b85 b85VarC22 = de0.c(nb0Var, false);
                        int iHashCode52 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM52 = b33Var2.m();
                        ll5 ll5VarB62 = bi1.B(b33Var2, ll5VarH022);
                        b33Var2.e0();
                        if (b33Var2.T) {
                        }
                        nl8.B(b33Var2, ne1Var5, b85VarC22);
                        nl8.B(b33Var2, ne1Var6, sb6VarM52);
                        fo0.t(iHashCode52, b33Var2, ne1Var7, b33Var2);
                        nl8.B(b33Var2, ne1Var8, ll5VarB62);
                        z69.b(v62.h0(km6Var, b33Var2), null, !z2 ? k76Var.a : k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(i89.b)).k, 0L, 0L, !z2 ? ax2.l0 : ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 24576, 114682);
                        b33Var2.q(true);
                        b33Var2.q(true);
                        z3 = true;
                        zh0Var3 = zh0Var62;
                        dj9Var = dj9Var2;
                        z4 = false;
                        it3 = it4;
                    }
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ o35(pj8 pj8Var, k76 k76Var, aj0 aj0Var) {
        this.Y = pj8Var;
        this.Z = k76Var;
        this.h0 = aj0Var;
    }
}
