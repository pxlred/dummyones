package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class uq4 {
    public static final c30 a = new c30(hk8.h(11), hk8.h(15), hk8.g(0.5d));

    public static final void a(String str, hl3 hl3Var, boolean z, ll5 ll5Var, f13 f13Var, lf1 lf1Var, int i) {
        ll5 ll5Var2;
        ll5 ll5VarB;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1728232243);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.g(hl3Var) ? 32 : 16);
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        int i3 = i2 | (b33Var.i(f13Var) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            long j = z ? k76Var.j : k76Var.e;
            ll5 ll5VarN = k02.N(l68.j(ll5Var, 46.0f, 0.0f, 2), aq5Var, 0.0f, 0.0f, b33Var, 48, 6);
            il5 il5Var = il5.b;
            if (z) {
                b33Var.b0(1321170657);
                b33Var.q(false);
                ll5VarB = bi1.h(rr5.B(il5Var, sy.a), k76Var.h, oz.z);
                ll5Var2 = ll5VarN;
            } else {
                b33Var.b0(1321173023);
                ll5Var2 = ll5VarN;
                fk7 fk7Var = sy.a;
                ll5VarB = rr5.B(w43.c(il5Var, fk7Var, m43.Z, null, b33Var, 390, 124), fk7Var);
                b33Var.q(false);
            }
            ll5 ll5VarG0 = rr5.g0(eh9.Y(ll5Var2.c(ll5VarB), aq5Var, null, false, null, new zi7(0), f13Var, 12), 12.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB2);
            fi3.a(hl3Var, null, l68.m(il5Var, 20.0f), j, b33Var, ((i3 >> 3) & 14) | 432, 0);
            d6.j(b33Var, l68.o(il5Var, 8.0f));
            k75.b(str, null, b89.a(((dh9) b33Var.k(i89.b)).k, j, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214), 0, false, 1, 0, a, b33Var, (i3 & 14) | 1572864, 442);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jp4(str, hl3Var, z, ll5Var, f13Var, i);
        }
    }

    public static final void b(f13 f13Var, lf1 lf1Var, int i) {
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-203908312);
        byte b = 1;
        if (b33Var.S(i & 1, (i & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            gf8.H(un9.i(R.string.live_b57_from_playlist, b33Var), null, null, null, false, null, null, null, null, rw.Y(-1216663364, new vm3(k76Var, b), b33Var), rw.Y(524702629, new up4(k76Var, b), b33Var), null, f13Var, b33Var, 805306416, 390, 2556);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(bq bqVar, List list, Map map, h13 h13Var, lf1 lf1Var, int i) {
        boolean z;
        bq bqVar2;
        boolean z2;
        boolean zG;
        Object objP;
        boolean z3;
        boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1044013416);
        int i2 = i | (b33Var.i(bqVar) ? 4 : 2) | (b33Var.g(list) ? 32 : 16) | (b33Var.g(map) ? 256 : 128) | (b33Var.i(h13Var) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            String strI = un9.i(R.string.live_b57_your_playlists, b33Var);
            rb2 rb2Var = i89.b;
            z69.b(strI, rr5.i0(il5Var, 20.0f, 4.0f, 20.0f, 8.0f), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).b, b33Var, 0, 0, 131064);
            b33Var = b33Var;
            if (list == null) {
                b33Var.b0(924654704);
                ll5 ll5VarF0 = rr5.f0(l68.f(il5Var, 1.0f), 24.0f);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                r55.b(null, 30.0f, 0L, b33Var, 48, 5);
                b33Var = b33Var;
                z = true;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                z = true;
                if (list.isEmpty()) {
                    b33Var.b0(-1400316929);
                    z69.b(un9.i(R.string.live_b57_playlists_empty, b33Var), rr5.g0(il5Var, 20.0f, 16.0f), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 48, 0, 131064);
                    b33Var = b33Var;
                    b33Var.q(false);
                } else {
                    b33Var.b0(924667042);
                    ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
                    z46 z46VarJ = rr5.j(6.0f, 0.0f, 6.0f, 16.0f, 2);
                    boolean z6 = ((i2 & 896) == 256) | ((i2 & 112) == 32);
                    if ((i2 & 14) != 4) {
                        bqVar2 = bqVar;
                        if (!b33Var.i(bqVar2)) {
                            z2 = false;
                        }
                        zG = z6 | z2 | b33Var.g(k76Var) | ((i2 & 7168) != 2048);
                        objP = b33Var.P();
                        if (!zG || objP == kf1.a) {
                            z3 = true;
                            z4 = false;
                            aa aaVar = new aa(list, map, h13Var, bqVar2, k76Var, (byte) 8);
                            b33Var.k0(aaVar);
                            objP = aaVar;
                        } else {
                            z3 = true;
                            z4 = false;
                        }
                        e32.b(ll5VarF2, null, z46VarJ, false, null, null, null, false, null, (h13) objP, b33Var, 390, 506);
                        b33Var.q(z4);
                        b33Var.q(z3);
                    } else {
                        bqVar2 = bqVar;
                    }
                    z2 = true;
                    zG = z6 | z2 | b33Var.g(k76Var) | ((i2 & 7168) != 2048);
                    objP = b33Var.P();
                    if (zG) {
                        z3 = true;
                        z4 = false;
                        aa aaVar2 = new aa(list, map, h13Var, bqVar2, k76Var, (byte) 8);
                        b33Var.k0(aaVar2);
                        objP = aaVar2;
                        e32.b(ll5VarF2, null, z46VarJ, false, null, null, null, false, null, (h13) objP, b33Var, 390, 506);
                        b33Var.q(z4);
                        b33Var.q(z3);
                    }
                }
            }
            z3 = z;
            b33Var.q(z3);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 21, i, bqVar, list, map, h13Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x07d1  */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(bq bqVar, final th6 th6Var, final fk6 fk6Var, f13 f13Var, final f13 f13Var2, lf1 lf1Var, int i) {
        b33 b33Var;
        ?? r14;
        boolean z;
        il5 il5Var;
        k76 k76Var;
        int i2;
        String str;
        hl3 hl3Var;
        ll5 ll5Var;
        zh0 zh0Var;
        hl3 hl3Var2;
        boolean z2;
        final Context context;
        final List list;
        int i3;
        final Context context2;
        List list2;
        boolean zG;
        Object objP;
        final List list3;
        b33 b33Var2;
        Context context3;
        th6 th6Var2;
        List list4;
        t98 t98Var;
        b33 b33Var3;
        boolean z3;
        float f;
        boolean z4;
        boolean z5;
        zh0 zh0Var2;
        ll5 ll5Var2;
        hl3 hl3Var3;
        zh0 zh0Var3;
        float f2;
        final Context context4;
        final List list5;
        Object obj;
        final List list6;
        final Context context5;
        boolean zG2;
        Object objP2;
        b33 b33Var4;
        List list7;
        Context context6;
        t98 t98Var2;
        b33 b33Var5;
        b33 b33Var6;
        b33 b33Var7 = (b33) lf1Var;
        b33Var7.c0(1957738349);
        int i4 = i | (b33Var7.i(bqVar) ? 4 : 2) | (b33Var7.i(th6Var) ? 32 : 16) | (b33Var7.g(fk6Var) ? 256 : 128) | (b33Var7.i(f13Var) ? 2048 : 1024) | (b33Var7.i(f13Var2) ? 16384 : 8192);
        if (b33Var7.S(i4 & 1, (i4 & 9363) != 9362)) {
            k76 k76Var2 = (k76) b33Var7.k(i89.a);
            Context context7 = (Context) b33Var7.k(ch.b);
            String str2 = fk6Var.a;
            boolean zG3 = b33Var7.g(str2);
            Object objP3 = b33Var7.P();
            zh0 zh0Var4 = kf1.a;
            if (zG3 || objP3 == zh0Var4) {
                objP3 = bqVar.a().w().i(str2);
                b33Var7.k0(objP3);
            }
            zq5 zq5VarM = m52.m((js2) objP3, null, b33Var7, 48, 6);
            boolean zG4 = b33Var7.g((List) zq5VarM.getValue());
            Object objP4 = b33Var7.P();
            if (zG4 || objP4 == zh0Var4) {
                List list8 = (List) zq5VarM.getValue();
                if (list8 != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list8.iterator();
                    while (it.hasNext()) {
                        xb8 xb8Var = (xb8) it.next();
                        xb8Var.getClass();
                        gd7 gd7Var = fq4.a;
                        String str3 = xb8Var.a;
                        String str4 = xb8Var.b;
                        Iterator it2 = it;
                        List listS0 = rp8.s0(xb8Var.c, new String[]{", "}, 6);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listS0) {
                            if (!rp8.e0((String) obj2)) {
                                arrayList2.add(obj2);
                            }
                        }
                        mt4 mt4VarC = fq4.c(str3, str4, arrayList2, xb8Var.h, xb8Var.g);
                        if (mt4VarC != null) {
                            arrayList.add(mt4VarC);
                        }
                        it = it2;
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj3 = arrayList.get(i5);
                        i5++;
                        if (hashSet.add(((mt4) obj3).a)) {
                            arrayList3.add(obj3);
                        }
                    }
                    objP4 = arrayList3;
                } else {
                    objP4 = null;
                }
                b33Var7.k0(objP4);
            }
            List list9 = (List) objP4;
            boolean zG5 = b33Var7.g(str2);
            Object objP5 = b33Var7.P();
            if (zG5 || objP5 == zh0Var4) {
                objP5 = new t98();
                b33Var7.k0(objP5);
            }
            final t98 t98Var3 = (t98) objP5;
            long j = k76Var2.h;
            b33Var7.b0(190896897);
            String strI = un9.i(R.string.live_b56_added_next, b33Var7);
            boolean zG6 = b33Var7.g(strI) | b33Var7.f(j);
            Object objP6 = b33Var7.P();
            if (zG6 || objP6 == zh0Var4) {
                ke8 ke8Var = new ke8(j, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65534);
                cp cpVar = dp.a;
                r14 = 0;
                objP6 = new cp(strI, r55.Y(new bp(0, strI.length(), ke8Var)), ge2.X);
                b33Var7.k0(objP6);
            } else {
                r14 = 0;
            }
            cp cpVar2 = (cp) objP6;
            b33Var7.q(r14);
            il5 il5Var2 = il5.b;
            ll5 ll5VarF = l68.f(il5Var2, 1.0f);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var7, r14);
            int iHashCode = Long.hashCode(b33Var7.U);
            sb6 sb6VarM = b33Var7.m();
            ll5 ll5VarB = bi1.B(b33Var7, ll5VarF);
            ff1.l.getClass();
            b33Var7.e0();
            boolean z6 = b33Var7.T;
            do3 do3Var = p74.W0;
            if (z6) {
                b33Var7.l(do3Var);
            } else {
                b33Var7.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var7, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var7, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var7, ne1Var3, numValueOf);
            nl8.y(b33Var7);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var7, ne1Var4, ll5VarB);
            ll5 ll5VarI0 = rr5.i0(l68.f(il5Var2, 1.0f), 12.0f, 2.0f, 20.0f, 10.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var7, 48);
            int iHashCode2 = Long.hashCode(b33Var7.U);
            sb6 sb6VarM2 = b33Var7.m();
            ll5 ll5VarB2 = bi1.B(b33Var7, ll5VarI0);
            b33Var7.e0();
            if (b33Var7.T) {
                b33Var7.l(do3Var);
            } else {
                b33Var7.n0();
            }
            nl8.B(b33Var7, ne1Var, el7VarA);
            nl8.B(b33Var7, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var7, ne1Var3, b33Var7);
            nl8.B(b33Var7, ne1Var4, ll5VarB2);
            String strI2 = un9.i(R.string.pages_back, b33Var7);
            Object objP7 = b33Var7.P();
            if (objP7 == zh0Var4) {
                objP7 = fo0.h(b33Var7);
            }
            aq5 aq5Var = (aq5) objP7;
            ll5 ll5VarN = k02.N(l68.m(il5Var2, 40.0f), aq5Var, 0.0f, 0.0f, b33Var7, 54, 6);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarY = eh9.Y(rr5.B(w43.c(ll5VarN, fk7Var, m43.Z, null, b33Var7, 384, 124), fk7Var), aq5Var, null, false, strI2, new zi7(0), f13Var, 4);
            nb0 nb0Var = t.n0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode3 = Long.hashCode(b33Var7.U);
            sb6 sb6VarM3 = b33Var7.m();
            ll5 ll5VarB3 = bi1.B(b33Var7, ll5VarY);
            b33Var7.e0();
            if (b33Var7.T) {
                b33Var7.l(do3Var);
            } else {
                b33Var7.n0();
            }
            nl8.B(b33Var7, ne1Var, b85VarC);
            nl8.B(b33Var7, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var7, ne1Var3, b33Var7);
            nl8.B(b33Var7, ne1Var4, ll5VarB3);
            fi3.a(l80.K(tq1.c, "back"), strI2, l68.m(il5Var2, 20.0f), k76Var2.e, b33Var7, 384, 0);
            fo0.w(b33Var7, true, il5Var2, 12.0f, b33Var7);
            gl7 gl7Var = gl7.a;
            ll5 ll5VarA = gl7Var.a(il5Var2, 1.0f, true);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var7, 0);
            int iHashCode4 = Long.hashCode(b33Var7.U);
            sb6 sb6VarM4 = b33Var7.m();
            ll5 ll5VarB4 = bi1.B(b33Var7, ll5VarA);
            b33Var7.e0();
            if (b33Var7.T) {
                b33Var7.l(do3Var);
            } else {
                b33Var7.n0();
            }
            nl8.B(b33Var7, ne1Var, ka1VarA2);
            nl8.B(b33Var7, ne1Var2, sb6VarM4);
            fo0.t(iHashCode4, b33Var7, ne1Var3, b33Var7);
            nl8.B(b33Var7, ne1Var4, ll5VarB4);
            String str5 = fk6Var.b;
            rb2 rb2Var = i89.b;
            zh0 zh0Var5 = zh0Var4;
            z69.b(str5, null, k76Var2.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var7.k(rb2Var)).b, b33Var7, 0, 24960, 110586);
            b33 b33Var8 = b33Var7;
            Integer numValueOf2 = list9 != null ? Integer.valueOf(list9.size()) : null;
            if (numValueOf2 != null) {
                b33Var8.b0(-1289015307);
                z69.b(un9.h(R.plurals.library_n_songs, numValueOf2.intValue(), new Object[]{numValueOf2}, b33Var8), null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var8.k(rb2Var)).e, b33Var8, 0, 24576, 114682);
                b33Var8 = b33Var8;
                z = false;
            } else {
                z = false;
                b33Var8.b0(-1288907675);
            }
            b33Var8.q(z);
            b33Var8.q(true);
            b33Var8.q(true);
            if (list9 == null) {
                b33Var8.b0(2114168357);
                ll5 ll5VarF0 = rr5.f0(l68.f(il5Var2, 1.0f), 24.0f);
                b85 b85VarC2 = de0.c(nb0Var, z);
                int iHashCode5 = Long.hashCode(b33Var8.U);
                sb6 sb6VarM5 = b33Var8.m();
                ll5 ll5VarB5 = bi1.B(b33Var8, ll5VarF0);
                b33Var8.e0();
                if (b33Var8.T) {
                    b33Var8.l(do3Var);
                } else {
                    b33Var8.n0();
                }
                nl8.B(b33Var8, ne1Var, b85VarC2);
                nl8.B(b33Var8, ne1Var2, sb6VarM5);
                fo0.t(iHashCode5, b33Var8, ne1Var3, b33Var8);
                nl8.B(b33Var8, ne1Var4, ll5VarB5);
                b33 b33Var9 = b33Var8;
                r55.b(null, 30.0f, 0L, b33Var9, 48, 5);
                b33 b33Var10 = b33Var9;
                b33Var10.q(true);
                b33Var10.q(false);
                b33Var5 = b33Var10;
            } else if (list9.isEmpty()) {
                b33Var8.b0(1114866985);
                b33 b33Var11 = b33Var8;
                z69.b(un9.i(R.string.live_b57_playlist_nothing, b33Var8), rr5.g0(il5Var2, 20.0f, 16.0f), k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var8.k(rb2Var)).e, b33Var11, 48, 0, 131064);
                b33Var11.q(false);
                b33Var5 = b33Var11;
            } else {
                b33 b33Var12 = b33Var8;
                b33Var12.b0(1115130702);
                Configuration configuration = (Configuration) b33Var12.k(ch.a);
                float f3 = configuration.screenWidthDp;
                float f4 = configuration.fontScale;
                if (f4 < 0.5f) {
                    f4 = 0.5f;
                }
                if (f3 / f4 < 340.0f) {
                    b33Var12.b0(1115414011);
                    ll5 ll5VarH0 = rr5.h0(l68.f(il5Var2, 1.0f), 20.0f, 0.0f, 2);
                    ka1 ka1VarA3 = ia1.a(new ys(8.0f, true, new qi0((byte) 6)), lb0Var, b33Var12, 6);
                    int iHashCode6 = Long.hashCode(b33Var12.U);
                    sb6 sb6VarM6 = b33Var12.m();
                    ll5 ll5VarB6 = bi1.B(b33Var12, ll5VarH0);
                    b33Var12.e0();
                    if (b33Var12.T) {
                        b33Var12.l(do3Var);
                    } else {
                        b33Var12.n0();
                    }
                    nl8.B(b33Var12, ne1Var, ka1VarA3);
                    nl8.B(b33Var12, ne1Var2, sb6VarM6);
                    fo0.t(iHashCode6, b33Var12, ne1Var3, b33Var12);
                    nl8.B(b33Var12, ne1Var4, ll5VarB6);
                    String strI3 = un9.i(R.string.live_b57_play, b33Var12);
                    hl3 hl3VarU = l80.U();
                    ll5 ll5VarF2 = l68.f(il5Var2, 1.0f);
                    int i6 = i4 & 112;
                    int i7 = i4 & 57344;
                    boolean zI = ((i4 & 896) == 256) | (i6 == 32 || b33Var12.i(th6Var)) | b33Var12.i(context7) | (i7 == 16384) | b33Var12.i(list9);
                    Object objP8 = b33Var12.P();
                    if (zI) {
                        zh0Var2 = zh0Var5;
                    } else {
                        zh0Var2 = zh0Var5;
                        if (objP8 != zh0Var2) {
                            i2 = i4;
                            obj = objP8;
                            il5Var = il5Var2;
                            k76Var = k76Var2;
                            list5 = list9;
                            hl3Var3 = hl3VarU;
                            ll5Var2 = ll5VarF2;
                            f2 = 1.0f;
                            zh0Var3 = zh0Var2;
                            context4 = context7;
                        }
                        list6 = list5;
                        context5 = context4;
                        a(strI3, hl3Var3, true, ll5Var2, (f13) obj, b33Var12, 3456);
                        String strI4 = un9.i(R.string.live_b57_add_all, b33Var12);
                        hl3 hl3VarK = l80.K(null, "queue_add");
                        ll5 ll5VarF3 = l68.f(il5Var, f2);
                        zG2 = b33Var12.g(t98Var3) | b33Var12.i(context5) | (i6 != 32 || b33Var12.i(th6Var)) | (i7 != 16384) | b33Var12.i(list6);
                        objP2 = b33Var12.P();
                        if (!zG2 || objP2 == zh0Var3) {
                            final byte b = 0;
                            b33Var4 = b33Var12;
                            f13 f13Var3 = new f13() { // from class: oq4
                                @Override // defpackage.f13
                                public final Object a() throws Resources.NotFoundException {
                                    byte b2 = b;
                                    dj9 dj9Var = dj9.a;
                                    t98 t98Var4 = t98Var3;
                                    f13 f13Var4 = f13Var2;
                                    th6 th6Var3 = th6Var;
                                    Context context8 = context5;
                                    List list10 = list6;
                                    switch (b2) {
                                        case 0:
                                            uq4.e(context8, th6Var3, f13Var4, t98Var4, list10);
                                            break;
                                        default:
                                            uq4.e(context8, th6Var3, f13Var4, t98Var4, list10);
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            list7 = list6;
                            context6 = context5;
                            th6Var2 = th6Var;
                            t98Var2 = t98Var3;
                            b33Var4.k0(f13Var3);
                            objP2 = f13Var3;
                        } else {
                            list7 = list6;
                            t98Var2 = t98Var3;
                            th6Var2 = th6Var;
                            context6 = context5;
                            b33Var4 = b33Var12;
                        }
                        a(strI4, hl3VarK, false, ll5VarF3, (f13) objP2, b33Var4, 3456);
                        b33Var4.q(true);
                        b33Var4.q(false);
                        z2 = true;
                        z3 = false;
                        f = f2;
                        zh0Var = zh0Var3;
                        context3 = context6;
                        t98Var = t98Var2;
                        b33Var3 = b33Var4;
                        list4 = list7;
                    }
                    final byte b2 = 0;
                    il5Var = il5Var2;
                    k76Var = k76Var2;
                    list5 = list9;
                    hl3Var3 = hl3VarU;
                    ll5Var2 = ll5VarF2;
                    i2 = i4;
                    f2 = 1.0f;
                    zh0Var3 = zh0Var2;
                    context4 = context7;
                    obj = new f13() { // from class: nq4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b3 = b2;
                            dj9 dj9Var = dj9.a;
                            f13 f13Var4 = f13Var2;
                            Context context8 = context4;
                            th6 th6Var3 = th6Var;
                            fk6 fk6Var2 = fk6Var;
                            List list10 = list5;
                            switch (b3) {
                                case 0:
                                    uq4.g(fk6Var2, th6Var3, context8, f13Var4, list10);
                                    break;
                                default:
                                    uq4.g(fk6Var2, th6Var3, context8, f13Var4, list10);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var12.k0(obj);
                    list6 = list5;
                    context5 = context4;
                    a(strI3, hl3Var3, true, ll5Var2, (f13) obj, b33Var12, 3456);
                    String strI42 = un9.i(R.string.live_b57_add_all, b33Var12);
                    hl3 hl3VarK2 = l80.K(null, "queue_add");
                    ll5 ll5VarF32 = l68.f(il5Var, f2);
                    if (i6 != 32) {
                        zG2 = b33Var12.g(t98Var3) | b33Var12.i(context5) | (i6 != 32 || b33Var12.i(th6Var)) | (i7 != 16384) | b33Var12.i(list6);
                        objP2 = b33Var12.P();
                        if (zG2) {
                            final byte b3 = 0;
                            b33Var4 = b33Var12;
                            f13 f13Var32 = new f13() { // from class: oq4
                                @Override // defpackage.f13
                                public final Object a() throws Resources.NotFoundException {
                                    byte b22 = b3;
                                    dj9 dj9Var = dj9.a;
                                    t98 t98Var4 = t98Var3;
                                    f13 f13Var4 = f13Var2;
                                    th6 th6Var3 = th6Var;
                                    Context context8 = context5;
                                    List list10 = list6;
                                    switch (b22) {
                                        case 0:
                                            uq4.e(context8, th6Var3, f13Var4, t98Var4, list10);
                                            break;
                                        default:
                                            uq4.e(context8, th6Var3, f13Var4, t98Var4, list10);
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            list7 = list6;
                            context6 = context5;
                            th6Var2 = th6Var;
                            t98Var2 = t98Var3;
                            b33Var4.k0(f13Var32);
                            objP2 = f13Var32;
                            a(strI42, hl3VarK2, false, ll5VarF32, (f13) objP2, b33Var4, 3456);
                            b33Var4.q(true);
                            b33Var4.q(false);
                            z2 = true;
                            z3 = false;
                            f = f2;
                            zh0Var = zh0Var3;
                            context3 = context6;
                            t98Var = t98Var2;
                            b33Var3 = b33Var4;
                            list4 = list7;
                        }
                    }
                } else {
                    il5Var = il5Var2;
                    k76Var = k76Var2;
                    i2 = i4;
                    b33Var12.b0(1115911747);
                    ll5 ll5VarH02 = rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2);
                    el7 el7VarA2 = cl7.a(new ys(10.0f, true, new qi0((byte) 6)), t.s0, b33Var12, 6);
                    int iHashCode7 = Long.hashCode(b33Var12.U);
                    sb6 sb6VarM7 = b33Var12.m();
                    ll5 ll5VarB7 = bi1.B(b33Var12, ll5VarH02);
                    b33Var12.e0();
                    if (b33Var12.T) {
                        b33Var12.l(do3Var);
                    } else {
                        b33Var12.n0();
                    }
                    nl8.B(b33Var12, ne1Var, el7VarA2);
                    nl8.B(b33Var12, ne1Var2, sb6VarM7);
                    fo0.t(iHashCode7, b33Var12, ne1Var3, b33Var12);
                    nl8.B(b33Var12, ne1Var4, ll5VarB7);
                    String strI5 = un9.i(R.string.live_b57_play, b33Var12);
                    hl3 hl3VarU2 = l80.U();
                    ll5 ll5VarA2 = gl7Var.a(il5Var, 1.0f, true);
                    int i8 = i2 & 112;
                    int i9 = i2 & 57344;
                    boolean zI2 = ((i2 & 896) == 256) | (i8 == 32 || b33Var12.i(th6Var)) | b33Var12.i(context7) | (i9 == 16384) | b33Var12.i(list9);
                    Object objP9 = b33Var12.P();
                    if (zI2) {
                        final byte b4 = 1;
                        str = strI5;
                        hl3Var = hl3VarU2;
                        ll5Var = ll5VarA2;
                        zh0Var = zh0Var5;
                        hl3Var2 = null;
                        z2 = true;
                        context = context7;
                        list = list9;
                        i3 = i9;
                        f13 f13Var4 = new f13() { // from class: nq4
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b32 = b4;
                                dj9 dj9Var = dj9.a;
                                f13 f13Var42 = f13Var2;
                                Context context8 = context;
                                th6 th6Var3 = th6Var;
                                fk6 fk6Var2 = fk6Var;
                                List list10 = list;
                                switch (b32) {
                                    case 0:
                                        uq4.g(fk6Var2, th6Var3, context8, f13Var42, list10);
                                        break;
                                    default:
                                        uq4.g(fk6Var2, th6Var3, context8, f13Var42, list10);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var12.k0(f13Var4);
                        objP9 = f13Var4;
                        context2 = context;
                        list2 = list;
                        a(str, hl3Var, true, ll5Var, (f13) objP9, b33Var12, 384);
                        String strI6 = un9.i(R.string.live_b57_add_all, b33Var12);
                        hl3 hl3VarK3 = l80.K(hl3Var2, "queue_add");
                        ll5 ll5VarA3 = gl7Var.a(il5Var, 1.0f, z2);
                        zG = b33Var12.g(t98Var3) | b33Var12.i(context2) | ((i8 == 32 || b33Var12.i(th6Var)) ? z2 : false) | (i3 != 16384 ? z2 : false) | b33Var12.i(list2);
                        objP = b33Var12.P();
                        if (!zG || objP == zh0Var) {
                            final byte b5 = 1;
                            list3 = list2;
                            b33Var2 = b33Var12;
                            f13 f13Var5 = new f13() { // from class: oq4
                                @Override // defpackage.f13
                                public final Object a() throws Resources.NotFoundException {
                                    byte b22 = b5;
                                    dj9 dj9Var = dj9.a;
                                    t98 t98Var4 = t98Var3;
                                    f13 f13Var42 = f13Var2;
                                    th6 th6Var3 = th6Var;
                                    Context context8 = context2;
                                    List list10 = list3;
                                    switch (b22) {
                                        case 0:
                                            uq4.e(context8, th6Var3, f13Var42, t98Var4, list10);
                                            break;
                                        default:
                                            uq4.e(context8, th6Var3, f13Var42, t98Var4, list10);
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            context3 = context2;
                            th6Var2 = th6Var;
                            b33Var2.k0(f13Var5);
                            objP = f13Var5;
                        } else {
                            list3 = list2;
                            context3 = context2;
                            th6Var2 = th6Var;
                            b33Var2 = b33Var12;
                        }
                        b33 b33Var13 = b33Var2;
                        list4 = list3;
                        t98Var = t98Var3;
                        a(strI6, hl3VarK3, false, ll5VarA3, (f13) objP, b33Var13, 384);
                        b33Var3 = b33Var13;
                        b33Var3.q(z2);
                        z3 = false;
                        b33Var3.q(false);
                        f = 1.0f;
                    } else if (objP9 == zh0Var5) {
                        zh0Var5 = zh0Var5;
                        final byte b42 = 1;
                        str = strI5;
                        hl3Var = hl3VarU2;
                        ll5Var = ll5VarA2;
                        zh0Var = zh0Var5;
                        hl3Var2 = null;
                        z2 = true;
                        context = context7;
                        list = list9;
                        i3 = i9;
                        f13 f13Var42 = new f13() { // from class: nq4
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b32 = b42;
                                dj9 dj9Var = dj9.a;
                                f13 f13Var422 = f13Var2;
                                Context context8 = context;
                                th6 th6Var3 = th6Var;
                                fk6 fk6Var2 = fk6Var;
                                List list10 = list;
                                switch (b32) {
                                    case 0:
                                        uq4.g(fk6Var2, th6Var3, context8, f13Var422, list10);
                                        break;
                                    default:
                                        uq4.g(fk6Var2, th6Var3, context8, f13Var422, list10);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var12.k0(f13Var42);
                        objP9 = f13Var42;
                        context2 = context;
                        list2 = list;
                        a(str, hl3Var, true, ll5Var, (f13) objP9, b33Var12, 384);
                        String strI62 = un9.i(R.string.live_b57_add_all, b33Var12);
                        hl3 hl3VarK32 = l80.K(hl3Var2, "queue_add");
                        ll5 ll5VarA32 = gl7Var.a(il5Var, 1.0f, z2);
                        if (i8 == 32) {
                            zG = b33Var12.g(t98Var3) | b33Var12.i(context2) | ((i8 == 32 || b33Var12.i(th6Var)) ? z2 : false) | (i3 != 16384 ? z2 : false) | b33Var12.i(list2);
                            objP = b33Var12.P();
                            if (zG) {
                                final byte b52 = 1;
                                list3 = list2;
                                b33Var2 = b33Var12;
                                f13 f13Var52 = new f13() { // from class: oq4
                                    @Override // defpackage.f13
                                    public final Object a() throws Resources.NotFoundException {
                                        byte b22 = b52;
                                        dj9 dj9Var = dj9.a;
                                        t98 t98Var4 = t98Var3;
                                        f13 f13Var422 = f13Var2;
                                        th6 th6Var3 = th6Var;
                                        Context context8 = context2;
                                        List list10 = list3;
                                        switch (b22) {
                                            case 0:
                                                uq4.e(context8, th6Var3, f13Var422, t98Var4, list10);
                                                break;
                                            default:
                                                uq4.e(context8, th6Var3, f13Var422, t98Var4, list10);
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                context3 = context2;
                                th6Var2 = th6Var;
                                b33Var2.k0(f13Var52);
                                objP = f13Var52;
                                b33 b33Var132 = b33Var2;
                                list4 = list3;
                                t98Var = t98Var3;
                                a(strI62, hl3VarK32, false, ll5VarA32, (f13) objP, b33Var132, 384);
                                b33Var3 = b33Var132;
                                b33Var3.q(z2);
                                z3 = false;
                                b33Var3.q(false);
                                f = 1.0f;
                            }
                        }
                    } else {
                        i3 = i9;
                        str = strI5;
                        hl3Var = hl3VarU2;
                        ll5Var = ll5VarA2;
                        hl3Var2 = null;
                        zh0Var = zh0Var5;
                        z2 = true;
                        context = context7;
                        list = list9;
                        context2 = context;
                        list2 = list;
                        a(str, hl3Var, true, ll5Var, (f13) objP9, b33Var12, 384);
                        String strI622 = un9.i(R.string.live_b57_add_all, b33Var12);
                        hl3 hl3VarK322 = l80.K(hl3Var2, "queue_add");
                        ll5 ll5VarA322 = gl7Var.a(il5Var, 1.0f, z2);
                    }
                }
                ll5 ll5VarH = wl1.h(il5Var, 8.0f, b33Var3, il5Var, f);
                z46 z46VarJ = rr5.j(6.0f, 0.0f, 6.0f, 16.0f, 2);
                k76 k76Var3 = k76Var;
                boolean zI3 = b33Var3.i(list4) | b33Var3.g(t98Var) | b33Var3.g(cpVar2) | b33Var3.g(k76Var3) | b33Var3.i(context3) | (((i2 & 112) == 32 || b33Var3.i(th6Var2)) ? z2 : z3);
                Object objP10 = b33Var3.P();
                if (zI3 || objP10 == zh0Var) {
                    z4 = z3;
                    ck ckVar = new ck((Object) list4, (Object) t98Var, (Object) cpVar2, (Object) context3, (Object) th6Var2, (Object) k76Var3, (byte) 6);
                    b33Var3.k0(ckVar);
                    objP10 = ckVar;
                } else {
                    z4 = z3;
                }
                z5 = z2;
                e32.b(ll5VarH, null, z46VarJ, false, null, null, null, false, null, (h13) objP10, b33Var3, 390, 506);
                b33 b33Var14 = b33Var3;
                b33Var14.q(z4);
                b33Var6 = b33Var14;
                b33Var6.q(z5);
                b33Var = b33Var6;
            }
            z5 = true;
            b33Var6 = b33Var5;
            b33Var6.q(z5);
            b33Var = b33Var6;
        } else {
            b33Var7.V();
            b33Var = b33Var7;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(bqVar, th6Var, fk6Var, f13Var, f13Var2, i);
        }
    }

    public static final void e(Context context, th6 th6Var, f13 f13Var, t98 t98Var, List list) throws Resources.NotFoundException {
        String quantityString;
        int i = ((kp4) ln4.m.getValue()).a;
        bq bqVar = lq4.a;
        Integer numD = lq4.d();
        int iIntValue = numD != null ? numD.intValue() : i;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!tt3.o0(t98Var.get(((mt4) obj).a), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        List listM1 = i81.m1(arrayList, iIntValue);
        int i2 = 0;
        if (listM1.isEmpty()) {
            e86 e86Var = jb9.a;
            if (iIntValue == 0) {
                quantityString = f(i, context);
            } else {
                quantityString = context.getResources().getQuantityString(R.plurals.live_b57_added_all, 0, 0);
                quantityString.getClass();
            }
            jb9.b(quantityString, null);
            return;
        }
        bq bqVar2 = lq4.a;
        if (!lq4.a(listM1, false)) {
            ArrayList arrayList2 = new ArrayList(j81.r0(listM1, 10));
            Iterator it = listM1.iterator();
            while (it.hasNext()) {
                arrayList2.add(i52.c0((mt4) it.next()));
            }
            th6Var.a(arrayList2);
            bq bqVar3 = lq4.a;
            lq4.s();
        }
        String quantityString2 = context.getResources().getQuantityString(R.plurals.live_b57_added_all, listM1.size(), Integer.valueOf(listM1.size()));
        quantityString2.getClass();
        e86 e86Var2 = jb9.a;
        int size = listM1.size();
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!tt3.o0(t98Var.get(((mt4) it2.next()).a), Boolean.TRUE) && (i2 = i2 + 1) < 0) {
                    r55.k0();
                    throw null;
                }
            }
        }
        if (size < i2) {
            quantityString2 = u06.n(quantityString2, ". ", f(i, context));
        }
        jb9.b(quantityString2, null);
        f13Var.a();
    }

    public static final String f(int i, Context context) throws Resources.NotFoundException {
        String quantityString = context.getResources().getQuantityString(R.plurals.live_b57_queue_full, i, Integer.valueOf(i));
        quantityString.getClass();
        return quantityString;
    }

    public static final void g(fk6 fk6Var, th6 th6Var, Context context, f13 f13Var, List list) {
        js4 js4Var;
        String str;
        List listB1;
        bq bqVar = lq4.a;
        String str2 = fk6Var.b;
        str2.getClass();
        sj8 sj8Var = yf6.a;
        cj4 cj4Var = yf6.z;
        int i = 0;
        if (cj4Var == null || (js4Var = (js4) gs4.c.getValue()) == null || (str = js4Var.a) == null) {
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(i52.c0((mt4) it.next()));
            }
            th6.h(th6Var, arrayList, 0, fk6Var.b, Boolean.FALSE);
            bq bqVar2 = lq4.a;
            lq4.s();
        } else if (!list.isEmpty()) {
            el2 el2VarZ = cj4Var.z();
            List listH = lq4.h(el2VarZ);
            int iIndexOf = listH.indexOf(Integer.valueOf(el2VarZ.m0()));
            if (iIndexOf < 0) {
                listB1 = ge2.X;
            } else {
                List listF0 = i81.F0(listH, iIndexOf + 1);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listF0) {
                    int iIntValue = ((Number) obj).intValue();
                    bq bqVar3 = lq4.a;
                    fc5 fc5VarM0 = el2VarZ.M0(iIntValue);
                    fc5VarM0.getClass();
                    if (!lq4.f(fc5VarM0, str)) {
                        break;
                    } else {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    arrayList3.add(el2VarZ.M0(((Number) obj2).intValue()));
                }
                listB1 = arrayList3;
            }
            ArrayList arrayList4 = new ArrayList(j81.r0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList4.add(i52.c0((mt4) it2.next()));
            }
            lq4.h = SystemClock.elapsedRealtime() + 3000;
            if (!arrayList4.isEmpty()) {
                listB1 = i81.b1(i81.b1(r55.Y(i81.J0(arrayList4)), listB1), i81.F0(arrayList4, 1));
            }
            cj4Var.O(new r27(listB1, 0, 0L, str2, Boolean.FALSE, null, false, 228));
            lq4.l();
        }
        e86 e86Var = jb9.a;
        String string = context.getString(R.string.live_b57_playing, fk6Var.b);
        string.getClass();
        jb9.b(string, null);
        f13Var.a();
    }

    public static final void h(bq bqVar, th6 th6Var, f13 f13Var, lf1 lf1Var, int i) {
        bqVar.getClass();
        th6Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1670223442);
        int i2 = i | (b33Var.i(bqVar) ? 4 : 2) | (b33Var.i(th6Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = bqVar.a().w().a();
                b33Var.k0(objP);
            }
            ArrayList arrayList = null;
            zq5 zq5VarM = m52.m((js2) objP, null, b33Var, 48, 6);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = bqVar.a().w().j();
                b33Var.k0(objP2);
            }
            zq5 zq5VarM2 = m52.m((js2) objP2, ge2.X, b33Var, 48, 6);
            boolean zG = b33Var.g((List) zq5VarM2.getValue());
            Object objP3 = b33Var.P();
            Object obj = objP3;
            if (zG || objP3 == zh0Var) {
                List<lm6> list = (List) zq5VarM2.getValue();
                int iG0 = r65.g0(j81.r0(list, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0 >= 16 ? iG0 : 16);
                for (lm6 lm6Var : list) {
                    linkedHashMap.put(lm6Var.a, Integer.valueOf(lm6Var.b));
                }
                b33Var.k0(linkedHashMap);
                obj = linkedHashMap;
            }
            Map map = (Map) obj;
            boolean zG2 = b33Var.g((List) zq5VarM.getValue()) | b33Var.g(map);
            Object objP4 = b33Var.P();
            if (zG2 || objP4 == zh0Var) {
                List list2 = (List) zq5VarM.getValue();
                if (list2 != null) {
                    List listN = i52.N(list2, false);
                    arrayList = new ArrayList();
                    for (Object obj2 : listN) {
                        Integer num = (Integer) map.get(((fk6) obj2).a);
                        if ((num != null ? num.intValue() : 0) > 0) {
                            arrayList.add(obj2);
                        }
                    }
                }
                b33Var.k0(arrayList);
                objP4 = arrayList;
            }
            List list3 = (List) objP4;
            Object[] objArr = new Object[0];
            Object objP5 = b33Var.P();
            if (objP5 == zh0Var) {
                objP5 = new bd4((byte) 18);
                b33Var.k0(objP5);
            }
            w02.d(f13Var, false, !(list3 == null || list3.isEmpty()), false, 0.0f, 0.0f, false, rw.Y(-1950906056, new sz7(bqVar, f13Var, (zq5) f72.T(objArr, (f13) objP5, b33Var, 48), th6Var, list3, map), b33Var), b33Var, 12582966, 120);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fr(bqVar, th6Var, f13Var, i, (byte) 1);
        }
    }
}
