package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ps7 {
    public static final Map a = q65.i0(new g76(yg7.X, Integer.valueOf(R.string.search_chip_songs)), new g76(yg7.Y, Integer.valueOf(R.string.search_chip_videos)), new g76(yg7.Z, Integer.valueOf(R.string.search_chip_albums)), new g76(yg7.h0, Integer.valueOf(R.string.search_chip_artists)), new g76(yg7.i0, Integer.valueOf(R.string.search_section_playlists)), new g76(yg7.j0, Integer.valueOf(R.string.search_chip_podcasts)), new g76(yg7.k0, Integer.valueOf(R.string.search_chip_episodes)), new g76(yg7.l0, Integer.valueOf(R.string.search_chip_profiles)));

    public static final void a(yt ytVar, ny3 ny3Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1561341832);
        int i2 = (b33Var.i(ytVar) ? 4 : 2) | i | (b33Var.g(ny3Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarO = l68.o(il5Var, 96.0f);
            Float fValueOf = Float.valueOf(0.95f);
            boolean zI = b33Var.i(ytVar);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new vy5(ytVar, (byte) 23);
                b33Var.k0(objP2);
            }
            f13 f13Var = (f13) objP2;
            boolean zI2 = ((i2 & 112) == 32) | b33Var.i(ytVar);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == zh0Var) {
                objP3 = new sf6(ny3Var, ytVar, (byte) 22);
                b33Var.k0(objP3);
            }
            ll5 ll5VarP = t32.P(ll5VarO, aq5Var, fValueOf, false, f13Var, (f13) objP3, b33Var, 438, 12);
            ka1 ka1VarA = ia1.a(new ys(8.0f, true, new qi0((byte) 6)), t.w0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarP);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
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
            ll5 ll5VarM = l68.m(il5Var, 96.0f);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarB2 = rr5.B(ll5VarM, fk7Var);
            rb2 rb2Var = i89.a;
            ll5 ll5VarH = bi1.h(ll5VarB2, ((k76) b33Var.k(rb2Var)).c, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            e99 e99VarJ0 = o42.j0(120, ytVar.c);
            gf8.D(e99VarJ0 != null ? o42.q0(e99VarJ0, 288) : null, pe0.a.b(), 0.0f, fk7Var, b33Var, 0, 4);
            b33Var.q(true);
            z69.b(ytVar.b, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, new k39(3), 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).i, b33Var, 0, 24960, 109562);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(ytVar, ny3Var, i, (byte) 19);
        }
    }

    public static final void b(String str, f13 f13Var, lf1 lf1Var, int i) {
        String str2;
        byte b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1151405239);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(t32.P(l68.h(l68.f(il5Var, 1.0f), 52.0f), (aq5) objP, null, false, null, f13Var, b33Var, ((i2 << 15) & 3670016) | 54, 30), 20.0f, 0.0f, 12.0f, 0.0f, 10);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            nl8.B(b33Var, t.M0, ll5VarB);
            b89 b89Var = ((dh9) b33Var.k(i89.b)).b;
            rb2 rb2Var = i89.a;
            z69.b(str, new e84(1.0f, true), ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var, i2 & 14, 24576, 114680);
            str2 = str;
            b33Var = b33Var;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "chevron_right"), null, l68.m(il5Var, 24.0f), ((k76) b33Var.k(rb2Var)).f, b33Var, 432, 0);
            b = 1;
            b33Var.q(true);
        } else {
            str2 = str;
            b = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q40(str2, f13Var, i, b);
        }
    }

    public static final void c(tr7 tr7Var, x46 x46Var, wp7 wp7Var, ny3 ny3Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        int i2;
        boolean z;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(656098885);
        int i3 = i | (b33Var2.i(tr7Var) ? 4 : 2) | (b33Var2.g(x46Var) ? 32 : 16) | (b33Var2.i(wp7Var) ? 256 : 128) | (b33Var2.g(ny3Var) ? 2048 : 1024) | (b33Var2.i(f13Var) ? 16384 : 8192);
        if (b33Var2.S(i3 & 1, (i3 & 9363) != 9362)) {
            x12 x12Var = (x12) tr7Var.k.getValue();
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new u82(f13Var);
                b33Var2.k0(objP);
            }
            u82 u82Var = (u82) objP;
            p12 p12Var = (p12) tr7Var.j.getValue();
            List listZ = r55.Z(Integer.valueOf(R.string.search_chip_all), Integer.valueOf(R.string.search_chip_songs), Integer.valueOf(R.string.search_chip_albums), Integer.valueOf(R.string.search_chip_artists), Integer.valueOf(R.string.search_device_playlists));
            mp2 mp2Var = l68.c;
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            b33Var2.b0(-932046278);
            boolean z3 = true;
            gf8.C(null, rw.Y(97268218, new z6((Object) listZ, (Object) p12Var, (Object) tr7Var, (byte) 26), b33Var2), b33Var2, 48, 1);
            if (rp8.e0(tr7Var.e()) || x12Var == null) {
                b33Var = b33Var2;
                b33Var.b0(-931971879);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, mp2Var);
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
                gf8.e(un9.i(R.string.search_device_hint, b33Var), null, b33Var, 0, 2);
                u06.w(b33Var, true, false, false);
            } else {
                b33Var2.b0(-931804665);
                b33Var2.q(false);
                boolean zG = b33Var2.g(x12Var);
                Object objP2 = b33Var2.P();
                Object obj = objP2;
                if (zG || objP2 == zh0Var) {
                    List list = x12Var.a;
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(xk1.k((xb8) it.next()));
                    }
                    b33Var2.k0(arrayList);
                    obj = arrayList;
                }
                List list2 = (List) obj;
                int i4 = i3 & 896;
                int i5 = i3 & 7168;
                boolean zG2 = b33Var2.g(list2) | (i4 == 256 || b33Var2.g(wp7Var)) | (i5 == 2048);
                Object objP3 = b33Var2.P();
                if (zG2 || objP3 == zh0Var) {
                    i2 = i3;
                    objP3 = new ny3(new cs7(wp7Var, list2, ny3Var), ny3Var.b, ny3Var.c, ny3Var.d);
                    b33Var2.k0(objP3);
                } else {
                    i2 = i3;
                }
                ny3 ny3Var2 = (ny3) objP3;
                ll5 ll5VarI0 = l80.i0(bi1.h(l68.c, ((k76) b33Var2.k(i89.a)).a, oz.z), u82Var, null);
                z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, x46Var.a(), 7);
                boolean zI = b33Var2.i(x12Var) | b33Var2.e(p12Var.ordinal()) | b33Var2.i(list2) | ((i2 & 14) == 4 || b33Var2.i(tr7Var)) | b33Var2.i(ny3Var2) | (i5 == 2048) | (i4 == 256 || b33Var2.i(wp7Var));
                Object objP4 = b33Var2.P();
                if (zI || objP4 == zh0Var) {
                    z = true;
                    mv3 mv3Var = new mv3(x12Var, p12Var, list2, tr7Var, ny3Var2, ny3Var, wp7Var, (byte) 5);
                    b33Var2.k0(mv3Var);
                    objP4 = mv3Var;
                } else {
                    z = true;
                }
                z3 = z;
                e32.b(ll5VarI0, null, z46VarJ, false, null, null, null, false, null, (h13) objP4, b33Var2, 0, 506);
                b33Var = b33Var2;
                b33Var.q(false);
            }
            b33Var.q(z3);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(tr7Var, x46Var, wp7Var, ny3Var, f13Var, i, (byte) 17);
        }
    }

    public static final void d(j32 j32Var, wp7 wp7Var, ny3 ny3Var, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1524698992);
        int i3 = i | (b33Var.g(j32Var) ? 4 : 2) | (b33Var.i(wp7Var) ? 32 : 16) | (b33Var.g(ny3Var) ? 256 : 128) | (b33Var.i(h13Var) ? 2048 : 1024);
        byte b = 1;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(new ys(24.0f, true, new qi0((byte) 6)), t.v0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            List list = j32Var.a;
            List list2 = j32Var.b;
            boolean zIsEmpty = list.isEmpty();
            zh0 zh0Var = kf1.a;
            if (zIsEmpty) {
                b33Var.b0(-625666116);
                b33Var.q(false);
                i2 = 1;
            } else {
                b33Var.b0(-626260014);
                boolean zG = b33Var.g(list);
                Object objP = b33Var.P();
                Object obj = objP;
                if (zG || objP == zh0Var) {
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(xk1.k((xb8) it.next()));
                    }
                    b33Var.k0(arrayList);
                    obj = arrayList;
                }
                e(un9.i(R.string.search_recent, b33Var), k02.G(1, 6, b33Var, il5Var), rw.Y(2145759973, new cs7((List) obj, wp7Var, ny3Var, b), b33Var), b33Var, 384);
                b33Var.q(false);
                i2 = 2;
            }
            if (list2.isEmpty()) {
                b33Var.b0(-625217732);
                b33Var.q(false);
            } else {
                b33Var.b0(-625613664);
                boolean zG2 = b33Var.g(list2);
                Object objP2 = b33Var.P();
                Object obj2 = objP2;
                if (zG2 || objP2 == zh0Var) {
                    ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(xk1.k((xb8) it2.next()));
                    }
                    b33Var.k0(arrayList2);
                    obj2 = arrayList2;
                }
                e(un9.i(R.string.search_most_played, b33Var), k02.G(i2, 6, b33Var, il5Var), rw.Y(-1632316708, new cs7((List) obj2, wp7Var, ny3Var, (byte) 2), b33Var), b33Var, 384);
                b33Var.q(false);
                i2++;
            }
            if (j32Var.c.isEmpty()) {
                b33Var.b0(-624804068);
                b33Var.q(false);
            } else {
                b33Var.b0(-625169248);
                e(un9.i(R.string.search_fav_artists, b33Var), k02.G(i2, 6, b33Var, il5Var), rw.Y(-2040340323, new kl6((Object) j32Var, (Object) ny3Var, (byte) 20), b33Var), b33Var, 384);
                b33Var.q(false);
                i2++;
            }
            if (wp7Var != null) {
                b33Var.b0(-624754158);
                e(un9.i(R.string.search_explore, b33Var), k02.G(i2, 6, b33Var, il5Var), rw.Y(1846603358, new wv4(wp7Var, (byte) 13), b33Var), b33Var, 384);
                b33Var.q(false);
                i2++;
            } else {
                b33Var.b0(-624098756);
                b33Var.q(false);
            }
            e(un9.i(R.string.search_browse_all, b33Var), k02.G(i2, 6, b33Var, il5Var), rw.Y(869196298, new n84(h13Var, (byte) 2), b33Var), b33Var, 384);
            u06.x(il5Var, 0.0f, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((byte) 14, i, (Object) j32Var, (Object) wp7Var, (Object) ny3Var, (Object) h13Var);
        }
    }

    public static final void e(String str, ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        ce1 ce1Var2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1458754056);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.g(ll5Var) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            ll5 ll5VarF = l68.f(ll5Var, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarF);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, ka1VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).b;
            long j = ((k76) b33Var2.k(i89.a)).e;
            il5 il5Var = il5.b;
            z69.b(str, rr5.h0(il5Var, 20.0f, 0.0f, 2), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, (i2 & 14) | 48, 0, 131064);
            b33Var = b33Var2;
            d6.j(b33Var, l68.h(il5Var, 12.0f));
            ce1Var2 = ce1Var;
            ce1Var2.l(b33Var, 6);
            b33Var.q(true);
        } else {
            ce1Var2 = ce1Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new aa7(str, ll5Var, ce1Var2, i, (byte) 1);
        }
    }

    public static final void f(int i, oc9 oc9Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2121747436);
        int i3 = i2 | (b33Var.e(i) ? 4 : 2) | (b33Var.i(oc9Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(t32.P(l68.f(il5Var, 1.0f), (aq5) objP, Float.valueOf(0.985f), false, null, f13Var, b33Var, ((i3 << 12) & 3670016) | 438, 28), 20.0f, 6.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            String strValueOf = String.valueOf(i);
            rb2 rb2Var = i89.b;
            z69.b(strValueOf, l68.o(il5Var, 26.0f), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).i, b33Var, 48, 0, 131064);
            e99 e99VarJ0 = o42.j0(64, oc9Var.f);
            gf8.D(e99VarJ0 != null ? o42.q0(e99VarJ0, 156) : null, l68.m(il5Var, 52.0f), 8.0f, null, b33Var, 432, 8);
            ll5 ll5VarJ0 = rr5.j0(new e84(1.0f, true), 14.0f, 0.0f, 0.0f, 0.0f, 14);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            z69.b(oc9Var.b, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).i, b33Var, 0, 24960, 110586);
            List list = oc9Var.c;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((fv) it.next()).a);
            }
            z69.b(y76.N(arrayList), null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 24960, 110586);
            b33Var = b33Var;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(i, (Object) oc9Var, f13Var, i2, (byte) 24);
        }
    }

    public static final void g(hl3 hl3Var, String str, long j, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        String str2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(487981226);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(hl3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= b33Var.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.f(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(l68.m(il5Var, 40.0f), hk7.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            ll5 ll5VarY = eh9.Y(ll5VarB, (aq5) objP, li7.a(false, 0.0f, j, null, 251), false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarY);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB2);
            fi3.a(hl3Var, str2, l68.m(il5Var, 22.0f), j, b33Var, (i2 & 14) | 384 | (i2 & 112) | ((i2 << 3) & 7168), 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r11(hl3Var, str, j, f13Var, i, (byte) 3);
        }
    }

    public static final void h(String str, hl3 hl3Var, ll5 ll5Var, f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(541032952);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.g(hl3Var) ? 32 : 16) | (b33Var.g(ll5Var) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024) | (b33Var.i(f13Var2) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i2 |= b33Var.i(f13Var3) ? 131072 : 65536;
        }
        if (b33Var.S(i2 & 1, (74899 & i2) != 74898)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            int i3 = i2;
            ll5 ll5VarJ0 = rr5.j0(t32.P(bi1.h(l68.h(l68.f(ll5Var, 1.0f), 56.0f), k76Var.a, oz.z), (aq5) objP, Float.valueOf(0.985f), false, null, f13Var, b33Var, ((i2 << 9) & 3670016) | 432, 28), 0.0f, 0.0f, 6.0f, 0.0f, 11);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            nl8.B(b33Var, t.M0, ll5VarB);
            fi3.a(hl3Var, null, l68.m(rr5.j0(il5.b, 20.0f, 0.0f, 16.0f, 0.0f, 10), 20.0f), k76Var.f, b33Var, ((i3 >> 3) & 14) | 432, 0);
            z69.b(str, new e84(1.0f, true), k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, i3 & 14, 24960, 110584);
            b33Var = b33Var;
            if (f13Var3 != null) {
                b33Var.b0(1921248119);
                ah.f(f13Var3, null, false, null, null, null, rw.Y(-175143147, new up4(k76Var, (byte) 7), b33Var), b33Var, ((i3 >> 15) & 14) | 1572864, 62);
                b33Var.q(false);
            } else {
                b33Var.b0(1921416294);
                b33Var.q(false);
            }
            ah.f(f13Var2, null, false, null, null, null, rw.Y(1366494202, new up4(k76Var, (byte) 8), b33Var), b33Var, ((i3 >> 12) & 14) | 1572864, 62);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en((Object) str, (Object) hl3Var, ll5Var, (Object) f13Var, (Object) f13Var2, (w13) f13Var3, i, (byte) 8);
        }
    }

    public static final void i(oc9 oc9Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(407681440);
        int i2 = i | (b33Var.i(oc9Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            il5 il5Var = il5.b;
            ll5 ll5VarP = t32.P(l68.o(il5Var, 140.0f), (aq5) objP, Float.valueOf(0.96f), false, f13Var2, f13Var, b33Var, ((i2 << 9) & 458752) | 438 | ((i2 << 15) & 3670016), 12);
            ys ysVar = new ys(6.0f, true, new qi0((byte) 6));
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(ysVar, lb0Var, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarP);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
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
            ll5 ll5VarB2 = rr5.B(l68.m(il5Var, 140.0f), hk7.b(16.0f));
            rb2 rb2Var = i89.a;
            ll5 ll5VarH = bi1.h(ll5VarB2, ((k76) b33Var.k(rb2Var)).c, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            e99 e99VarJ0 = o42.j0(150, oc9Var.f);
            gf8.D(e99VarJ0 != null ? o42.q0(e99VarJ0, 420) : null, pe0.a.b(), 16.0f, null, b33Var, 384, 8);
            b33Var.q(true);
            ka1 ka1VarA2 = ia1.a(rw.e, lb0Var, b33Var, 0);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            z69.b(oc9Var.b, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).i, b33Var, 0, 24960, 110586);
            List list = oc9Var.c;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((fv) it.next()).a);
            }
            z69.b(y76.N(arrayList), null, ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).j, b33Var, 0, 24960, 110586);
            b33Var = b33Var;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 21, i, (Object) oc9Var, (Object) f13Var, (Object) f13Var2);
        }
    }

    public static final void j(sp5 sp5Var, ny3 ny3Var, List list, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-794314745);
        int i2 = i | (b33Var2.g(sp5Var) ? 4 : 2) | (b33Var2.g(ny3Var) ? 32 : 16) | (b33Var2.g(list) ? 256 : 128);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            if (sp5Var instanceof oc9) {
                b33Var2.b0(1167711941);
                b33Var = b33Var2;
                nc1.i((oc9) sp5Var, ny3Var, list, null, null, false, false, false, b33Var, i2 & 1022, 504);
            } else {
                b33Var = b33Var2;
                b33Var.b0(1167713085);
                nc1.d(sp5Var, ny3Var, null, false, b33Var2, i2 & 126, 12);
            }
            b33Var.q(false);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 22, i, (Object) sp5Var, (Object) ny3Var, (Object) list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a9  */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v62 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(tr7 tr7Var, ny3 ny3Var, x46 x46Var, wp7 wp7Var, boolean z, lf1 lf1Var, int i) {
        wp7 wp7Var2;
        b33 b33Var;
        Object ht6Var;
        wb4 wb4Var;
        int i2;
        ?? r0;
        boolean z2;
        Object obj;
        tr7 tr7Var2 = tr7Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-882465322);
        byte b = 4;
        int i3 = i | (b33Var2.i(tr7Var2) ? 4 : 2) | (b33Var2.g(ny3Var) ? 32 : 16) | (b33Var2.g(x46Var) ? 256 : 128) | (b33Var2.i(wp7Var) ? 2048 : 1024) | (b33Var2.h(z) ? 16384 : 8192);
        if (b33Var2.S(i3 & 1, (i3 & 9363) != 9362)) {
            pj8 pj8VarV1 = y76.D((Context) b33Var2.k(ch.b)).e.v1(ij1.d, b33Var2, 0);
            wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            boolean zH = b33Var2.h(((Boolean) pj8VarV1.getValue()).booleanValue());
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            Object obj2 = objP;
            if (zH || objP == zh0Var) {
                ArrayList arrayList = new ArrayList();
                dg2 dg2Var = xg7.k0;
                dg2Var.getClass();
                u1 u1Var = new u1(dg2Var, (byte) 0);
                while (u1Var.hasNext()) {
                    Object next = u1Var.next();
                    xg7 xg7Var = (xg7) next;
                    if (!((Boolean) pj8VarV1.getValue()).booleanValue() || xg7Var != xg7.h0) {
                        arrayList.add(next);
                    }
                }
                b33Var2.k0(arrayList);
                obj2 = arrayList;
            }
            List list = (List) obj2;
            xg7 xg7VarC = tr7Var2.c();
            String str = (String) tr7Var2.g.getValue();
            boolean zG = b33Var2.g(wb4VarA);
            Object objP2 = b33Var2.P();
            ek1 ek1Var = null;
            Object obj3 = objP2;
            if (zG || objP2 == zh0Var) {
                cr4 cr4Var = new cr4(wb4VarA, ek1Var, b);
                b33Var2.k0(cr4Var);
                obj3 = cr4Var;
            }
            mj7.X(xg7VarC, str, (v13) obj3, b33Var2);
            Object objP3 = b33Var2.P();
            Object obj4 = objP3;
            if (objP3 == zh0Var) {
                j12 j12VarB = o98.b(new yv(wb4VarA, (byte) 12));
                b33Var2.k0(j12VarB);
                obj4 = j12VarB;
            }
            pj8 pj8Var = (pj8) obj4;
            hh7 hh7Var = (hh7) tr7Var2.i.getValue();
            Boolean bool = (Boolean) pj8Var.getValue();
            bool.getClass();
            int i4 = i3 & 14;
            boolean zI = b33Var2.i(hh7Var) | (i4 == 4 || b33Var2.i(tr7Var2));
            Object objP4 = b33Var2.P();
            if (zI || objP4 == zh0Var) {
                wb4Var = wb4VarA;
                i2 = i4;
                ht6Var = new ht6(hh7Var, tr7Var2, pj8Var, null, (byte) 7);
                hh7Var = hh7Var;
                tr7Var2 = tr7Var2;
                b33Var2.k0(ht6Var);
            } else {
                i2 = i4;
                ht6Var = objP4;
                wb4Var = wb4VarA;
            }
            mj7.X(bool, hh7Var, (v13) ht6Var, b33Var2);
            zq5 zq5VarK = gf8.K(wb4Var, b33Var2, 0);
            if (hh7Var instanceof eh7) {
                Exception exc = ((eh7) hh7Var).a;
                if (((exc instanceof v4a) && ((v4a) exc).X == 0) || (exc instanceof IOException)) {
                    b33Var2.b0(-1940585321);
                    boolean z3 = i2 == 4 || b33Var2.i(tr7Var2);
                    Object objP5 = b33Var2.P();
                    if (z3 || objP5 == zh0Var) {
                        z2 = false;
                        zr7 zr7Var = new zr7(tr7Var2, false ? 1 : 0);
                        b33Var2.k0(zr7Var);
                        obj = zr7Var;
                    } else {
                        z2 = false;
                        obj = objP5;
                    }
                    w((f13) obj, b33Var2, z2 ? 1 : 0);
                    r0 = z2;
                } else {
                    r0 = 0;
                    b33Var2.b0(-28571092);
                }
                b33Var2.q(r0);
                wb4 wb4Var2 = wb4Var;
                mp2 mp2Var = l68.c;
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, r0);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
                ff1.l.getClass();
                b33Var2.e0();
                boolean z4 = b33Var2.T;
                do3 do3Var = p74.W0;
                if (z4) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var2, ne1Var, ka1VarA);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var2, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var2, ne1Var3, numValueOf);
                nl8.y(b33Var2);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var2, ne1Var4, ll5VarB);
                gf8.C(null, rw.Y(1176796417, new w(list, tr7Var2, (byte) 29), b33Var2), b33Var2, 48, 1);
                b85 b85VarC = de0.c(t.j0, false);
                int i5 = i2;
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, mp2Var);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, x46Var.a(), 7);
                boolean zI2 = b33Var2.i(hh7Var) | (i5 == 4 || b33Var2.i(tr7Var2)) | ((i3 & 112) == 32);
                Object objP6 = b33Var2.P();
                Object obj5 = objP6;
                if (zI2 || objP6 == zh0Var) {
                    ox3 ox3Var = new ox3((Object) hh7Var, (Object) tr7Var2, (Object) ny3Var, (byte) 28);
                    b33Var2.k0(ox3Var);
                    obj5 = ox3Var;
                }
                e32.b(mp2Var, wb4Var2, z46VarJ, false, null, null, null, false, null, (h13) obj5, b33Var2, 6, 504);
                b33 b33Var3 = b33Var2;
                if (z) {
                    b33Var3.b0(644019872);
                    wp7Var2 = wp7Var;
                    gf8.h(pe0.a, ((Boolean) zq5VarK.getValue()).booleanValue(), x46Var.a(), null, rw.Y(-196083877, new k8(wp7Var2, (byte) 3), b33Var3), b33Var3, 24582, 4);
                    b33Var3.q(false);
                } else {
                    wp7Var2 = wp7Var;
                    b33Var3.b0(644304328);
                    b33Var3.q(false);
                }
                b33Var3.q(true);
                b33Var3.q(true);
                b33Var = b33Var3;
            }
        } else {
            wp7Var2 = wp7Var;
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60(tr7Var2, ny3Var, x46Var, wp7Var2, z, i);
        }
    }

    public static final void l(String str, h13 h13Var, f13 f13Var, f13 f13Var2, f13 f13Var3, kv2 kv2Var, h13 h13Var2, lf1 lf1Var, int i) {
        k76 k76Var;
        int i2;
        boolean z;
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1800734097);
        int i3 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.i(h13Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128) | (b33Var.i(f13Var2) ? 2048 : 1024) | (b33Var.i(f13Var3) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (599187 & i3) != 599186)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 20.0f, 8.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarO = t32.o(l68.j(l68.f(il5Var, 1.0f), 56.0f, 0.0f, 2), sy.a, b33Var, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarO);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            ah.f(f13Var2, null, false, null, null, null, rw.Y(707296759, new up4(k76Var2, (byte) 5), b33Var), b33Var, ((i3 >> 9) & 14) | 1572864, 62);
            e84 e84Var = new e84(1.0f, true);
            b85 b85VarC2 = de0.c(t.m0, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            if (str.length() == 0) {
                b33Var.b0(-684403263);
                k76Var = k76Var2;
                i2 = 256;
                z69.b(un9.i(R.string.search_hint_youtube, b33Var), null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 0, 24576, 114682);
                b33Var = b33Var;
                z = false;
            } else {
                k76Var = k76Var2;
                i2 = 256;
                z = false;
                b33Var.b0(-684309085);
            }
            b33Var.q(z);
            b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).c, k76Var.e, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
            nb8 nb8Var = new nb8(k76Var.e);
            k54 k54Var = new k54(0, 0, 3, 119);
            boolean z4 = (i3 & 896) == i2;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z4 || objP == zh0Var) {
                objP = new m60(f13Var, (byte) 26);
                b33Var.k0(objP);
            }
            i54 i54Var = new i54(null, (h13) objP, 47);
            ll5 ll5VarO2 = bi1.o(l68.f(il5Var, 1.0f), kv2Var);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new mi0(h13Var2, (byte) 15);
                b33Var.k0(objP2);
            }
            b33 b33Var2 = b33Var;
            s55.c(str, h13Var, sd0.U(ll5VarO2, (h13) objP2), false, false, b89VarA, k54Var, i54Var, true, 0, 0, null, null, null, nb8Var, null, b33Var2, (i3 & 14) | 102236160 | (i3 & 112), 0, 48664);
            b33Var = b33Var2;
            b33Var.q(true);
            if (str.length() > 0) {
                b33Var.b0(-332954682);
                ah.f(f13Var3, null, false, null, null, null, rw.Y(538878226, new up4(k76Var, (byte) 6), b33Var), b33Var, ((i3 >> 12) & 14) | 1572864, 62);
                z2 = false;
            } else {
                z2 = false;
                fo0.s(16.0f, -332950090, b33Var, b33Var, il5Var);
            }
            b33Var.q(z2);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z80(str, h13Var, f13Var, f13Var2, f13Var3, kv2Var, h13Var2, i, (byte) 4);
        }
    }

    public static final void m(String str, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-196456853);
        int i2 = i | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.i0(l68.f(il5.b, 1.0f), 20.0f, 20.0f, 20.0f, 8.0f), ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).b, b33Var, i2 & 14, 24960, 110584);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 21, i, str);
        }
    }

    public static final void n(tr7 tr7Var, ny3 ny3Var, final x46 x46Var, wp7 wp7Var, final boolean z, final f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        boolean z2;
        boolean z3;
        zq5 zq5Var;
        boolean z4;
        final kv2 kv2Var;
        xu2 xu2Var;
        tr7 tr7Var2 = tr7Var;
        ny3 ny3Var2 = ny3Var;
        wp7 wp7Var2 = wp7Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(100935597);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(tr7Var2) : b33Var2.i(tr7Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var2.g(ny3Var2) : b33Var2.i(ny3Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.g(x46Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? b33Var2.g(wp7Var2) : b33Var2.i(wp7Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var2.i(f13Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (b33Var2.S(i3 & 1, (74899 & i3) != 74898)) {
            final bq bqVarD = y76.D((Context) b33Var2.k(ch.b));
            aj0 aj0Var = bqVarD.e;
            final pj8 pj8VarV1 = aj0Var.v1(vr7.a, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(ij1.f, b33Var2, 0);
            xu2 xu2Var2 = (xu2) b33Var2.k(jg1.j);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new kv2();
                b33Var2.k0(objP);
            }
            kv2 kv2Var2 = (kv2) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            Object[] objArr = new Object[0];
            int i4 = i3 & 14;
            boolean z5 = i4 == 4 || ((i3 & 8) != 0 && b33Var2.i(tr7Var2));
            Object objP3 = b33Var2.P();
            if (z5 || objP3 == zh0Var) {
                objP3 = new zr7(tr7Var2, (byte) 1);
                b33Var2.k0(objP3);
            }
            final zq5 zq5Var3 = (zq5) f72.T(objArr, (f13) objP3, b33Var2, 0);
            boolean z6 = (wp7Var2 == null || eo2.d("recognition") == null) ? false : true;
            bi4 bi4Var = (bi4) b33Var2.k(mv4.a);
            boolean zI = b33Var2.i(xu2Var2) | b33Var2.i(bi4Var);
            Object objP4 = b33Var2.P();
            if (zI || objP4 == zh0Var) {
                objP4 = new y97(bi4Var, xu2Var2, (byte) 14);
                b33Var2.k0(objP4);
            }
            mj7.R(bi4Var, (h13) objP4, b33Var2);
            boolean zG = b33Var2.g(zq5Var3) | (i4 == 4 || ((i3 & 8) != 0 && b33Var2.i(tr7Var2)));
            Object objP5 = b33Var2.P();
            ek1 ek1Var = null;
            if (zG || objP5 == zh0Var) {
                objP5 = new qd6(tr7Var2, zq5Var3, ek1Var, (byte) 24);
                b33Var2.k0(objP5);
            }
            mj7.W(b33Var2, (v13) objP5, dj9.a);
            if (z) {
                z2 = false;
                z3 = true;
                b33Var2.b0(496647861);
                b33Var2.q(false);
            } else {
                b33Var2.b0(496446051);
                Object objP6 = b33Var2.P();
                if (objP6 == zh0Var) {
                    objP6 = new al0(kv2Var2, ek1Var, (byte) 5);
                    b33Var2.k0(objP6);
                }
                z3 = true;
                cu5.a(1, (h13) objP6, b33Var2, 6);
                z2 = false;
                b33Var2.q(false);
            }
            boolean z7 = (((String) tr7Var2.g.getValue()) != null || z) ? z3 : z2;
            boolean zH = ((i3 & 112) == 32 || ((i3 & 64) != 0 && b33Var2.g(ny3Var2))) | ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && b33Var2.g(wp7Var2))) | b33Var2.h(((Boolean) pj8VarV12.getValue()).booleanValue());
            Object objP7 = b33Var2.P();
            if (zH || objP7 == zh0Var) {
                zq5Var = zq5Var2;
                z4 = false;
                kv2Var = kv2Var2;
                nq nqVar = new nq(wp7Var2, tr7Var2, bqVarD, ny3Var2, pj8VarV12);
                wp7Var2 = wp7Var2;
                tr7Var2 = tr7Var2;
                ny3Var2 = ny3Var2;
                xu2Var = xu2Var2;
                ny3 ny3Var3 = new ny3(nqVar, ny3Var2.b, ny3Var2.c, ny3Var2.d);
                b33Var2.k0(ny3Var3);
                objP7 = ny3Var3;
            } else {
                zq5Var = zq5Var2;
                xu2Var = xu2Var2;
                z4 = false;
                kv2Var = kv2Var2;
            }
            final ny3 ny3Var4 = (ny3) objP7;
            boolean zG2 = b33Var2.g(zq5Var3) | ((i4 == 4 || ((i3 & 8) != 0 && b33Var2.i(tr7Var2))) ? true : z4);
            Object objP8 = b33Var2.P();
            if (zG2 || objP8 == zh0Var) {
                objP8 = new ox3((Object) tr7Var2, (Object) zq5Var3, (Object) kv2Var, (byte) 29);
                b33Var2.k0(objP8);
            }
            final h13 h13Var = (h13) objP8;
            boolean zG3 = b33Var2.g(zq5Var3) | ((i4 == 4 || ((i3 & 8) != 0 && b33Var2.i(tr7Var2))) ? true : z4);
            Object objP9 = b33Var2.P();
            if (zG3 || objP9 == zh0Var) {
                objP9 = new i56((Object) tr7Var2, (Object) zq5Var3, (Object) kv2Var, (byte) 18);
                b33Var2.k0(objP9);
            }
            final f13 f13Var2 = (f13) objP9;
            final zq5 zq5Var4 = zq5Var;
            th6 th6Var = wp7Var2 != null ? wp7Var2.b : null;
            final boolean z8 = z6;
            final wp7 wp7Var3 = wp7Var2;
            final xu2 xu2Var3 = xu2Var;
            final tr7 tr7Var3 = tr7Var2;
            final ny3 ny3Var5 = ny3Var2;
            final boolean z9 = z7;
            b33Var = b33Var2;
            bl7.a(bqVarD, th6Var, rw.Y(-476274314, new v13() { // from class: js7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    wp7 wp7Var4;
                    boolean z10;
                    pj8 pj8Var;
                    zq5 zq5Var5;
                    String str;
                    f13 f13Var3;
                    f13 f13Var4;
                    b33 b33Var3;
                    tr7 tr7Var4;
                    wp7 wp7Var5;
                    boolean z11;
                    boolean z12;
                    xu2 xu2Var4;
                    zq5 zq5Var6;
                    wp7 wp7Var6;
                    tr7 tr7Var5;
                    boolean z13;
                    Object obj3;
                    zq5 zq5Var7;
                    Object obj4;
                    boolean z14;
                    tr7 tr7Var6;
                    wp7 wp7Var7;
                    xu9 xu9Var = bi1.m;
                    lf1 lf1Var2 = (lf1) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    lb0 lb0Var = t.v0;
                    vs vsVar = rw.e;
                    b33 b33Var4 = (b33) lf1Var2;
                    if (b33Var4.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        mp2 mp2Var = l68.c;
                        ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var4.k(i89.a)).a, oz.z);
                        b85 b85VarC = de0.c(t.j0, false);
                        int iHashCode = Long.hashCode(b33Var4.U);
                        sb6 sb6VarM = b33Var4.m();
                        ll5 ll5VarB = bi1.B(b33Var4, ll5VarH);
                        ff1.l.getClass();
                        b33Var4.e0();
                        boolean z15 = b33Var4.T;
                        f13 f13Var5 = p74.W0;
                        if (z15) {
                            b33Var4.l(f13Var5);
                        } else {
                            b33Var4.n0();
                        }
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var4, ne1Var, b85VarC);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var4, ne1Var2, sb6VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var4, ne1Var3, numValueOf);
                        nl8.y(b33Var4);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var4, ne1Var4, ll5VarB);
                        final boolean z16 = z9;
                        final tr7 tr7Var7 = tr7Var3;
                        final zq5 zq5Var8 = zq5Var3;
                        final xu2 xu2Var5 = xu2Var3;
                        final wp7 wp7Var8 = wp7Var3;
                        f13 f13Var6 = f13Var2;
                        kv2 kv2Var3 = kv2Var;
                        ny3 ny3Var6 = ny3Var4;
                        x46 x46Var2 = x46Var;
                        h13 h13Var2 = h13Var;
                        boolean z17 = z8;
                        zq5 zq5Var9 = zq5Var4;
                        Object obj5 = kf1.a;
                        if (z16) {
                            b33Var4.b0(-254392194);
                            ll5 ll5VarO = bi1.O(mp2Var, xu9Var);
                            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var4, 0);
                            int iHashCode2 = Long.hashCode(b33Var4.U);
                            sb6 sb6VarM2 = b33Var4.m();
                            ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarO);
                            b33Var4.e0();
                            if (b33Var4.T) {
                                b33Var4.l(f13Var5);
                            } else {
                                b33Var4.n0();
                            }
                            nl8.B(b33Var4, ne1Var, ka1VarA);
                            nl8.B(b33Var4, ne1Var2, sb6VarM2);
                            fo0.t(iHashCode2, b33Var4, ne1Var3, b33Var4);
                            nl8.B(b33Var4, ne1Var4, ll5VarB2);
                            String str2 = (String) zq5Var8.getValue();
                            boolean zG4 = b33Var4.g(zq5Var8) | b33Var4.i(tr7Var7);
                            Object objP10 = b33Var4.P();
                            if (zG4 || objP10 == obj5) {
                                final byte b = 0;
                                objP10 = new h13() { // from class: xr7
                                    @Override // defpackage.h13
                                    public final Object b(Object obj6) {
                                        byte b2 = b;
                                        dj9 dj9Var = dj9.a;
                                        zq5 zq5Var10 = zq5Var8;
                                        tr7 tr7Var8 = tr7Var7;
                                        String str3 = (String) obj6;
                                        switch (b2) {
                                            case 0:
                                                str3.getClass();
                                                zq5Var10.setValue(str3);
                                                tr7Var8.l(str3);
                                                break;
                                            default:
                                                str3.getClass();
                                                zq5Var10.setValue(str3);
                                                tr7Var8.l(str3);
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var4.k0(objP10);
                            }
                            h13 h13Var3 = (h13) objP10;
                            boolean zI2 = b33Var4.i(tr7Var7) | b33Var4.i(xu2Var5) | b33Var4.h(z16) | b33Var4.i(wp7Var8) | b33Var4.g(zq5Var8);
                            Object objP11 = b33Var4.P();
                            if (zI2 || objP11 == obj5) {
                                final byte b2 = 0;
                                objP11 = new f13() { // from class: yr7
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b3 = b2;
                                        dj9 dj9Var = dj9.a;
                                        switch (b3) {
                                            case 0:
                                                zq5 zq5Var10 = zq5Var8;
                                                ps7.o(tr7Var7, xu2Var5, z16, wp7Var8, zq5Var10, (String) zq5Var10.getValue());
                                                break;
                                            default:
                                                zq5 zq5Var11 = zq5Var8;
                                                ps7.o(tr7Var7, xu2Var5, z16, wp7Var8, zq5Var11, (String) zq5Var11.getValue());
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                xu2Var4 = xu2Var5;
                                zq5Var6 = zq5Var8;
                                wp7Var6 = wp7Var8;
                                tr7Var5 = tr7Var7;
                                z13 = z16;
                                b33Var4.k0(objP11);
                            } else {
                                z13 = z16;
                                zq5Var6 = zq5Var8;
                                xu2Var4 = xu2Var5;
                                wp7Var6 = wp7Var8;
                                tr7Var5 = tr7Var7;
                            }
                            f13 f13Var7 = (f13) objP11;
                            boolean zI3 = b33Var4.i(xu2Var4);
                            Object obj6 = f13Var;
                            boolean zG5 = zI3 | b33Var4.g(obj6) | b33Var4.i(tr7Var5) | b33Var4.g(zq5Var6);
                            Object objP12 = b33Var4.P();
                            if (zG5 || objP12 == obj5) {
                                objP12 = new qh((Object) xu2Var4, obj6, (Object) tr7Var5, (Object) zq5Var9, (Object) zq5Var6, (byte) 23);
                                obj3 = obj6;
                                zq5Var7 = zq5Var9;
                                b33Var4.k0(objP12);
                            } else {
                                obj3 = obj6;
                                zq5Var7 = zq5Var9;
                            }
                            f13 f13Var8 = (f13) objP12;
                            Object objP13 = b33Var4.P();
                            if (objP13 == obj5) {
                                objP13 = new xq7(zq5Var7, (byte) 2);
                                b33Var4.k0(objP13);
                            }
                            ps7.l(str2, h13Var3, f13Var7, f13Var8, f13Var6, kv2Var3, (h13) objP13, b33Var4, 1769472);
                            b33Var3 = b33Var4;
                            if (((Boolean) zq5Var7.getValue()).booleanValue()) {
                                b33Var3.b0(1122121126);
                                boolean zI4 = b33Var3.i(xu2Var4);
                                Object objP14 = b33Var3.P();
                                if (zI4 || objP14 == obj5) {
                                    objP14 = new gt4(xu2Var4, (byte) 3);
                                    b33Var3.k0(objP14);
                                }
                                sd0.a(false, (f13) objP14, b33Var3, 0, 1);
                                boolean zI5 = b33Var3.i(xu2Var4);
                                Object objP15 = b33Var3.P();
                                if (zI5 || objP15 == obj5) {
                                    objP15 = new gt4(xu2Var4, (byte) 4);
                                    b33Var3.k0(objP15);
                                }
                                f13 f13Var9 = (f13) objP15;
                                boolean zI6 = b33Var3.i(tr7Var5) | b33Var3.i(xu2Var4) | b33Var3.h(z13) | b33Var3.i(wp7Var6) | b33Var3.g(zq5Var6);
                                Object objP16 = b33Var3.P();
                                if (zI6 || objP16 == obj5) {
                                    tr7Var6 = tr7Var5;
                                    wp7Var7 = wp7Var6;
                                    objP16 = new ms7((byte) 0, xu2Var4, zq5Var6, wp7Var7, tr7Var6, z13);
                                    b33Var3.k0(objP16);
                                } else {
                                    tr7Var6 = tr7Var5;
                                    wp7Var7 = wp7Var6;
                                }
                                pr7 pr7Var = tr7.p;
                                ps7.u(tr7Var6, ny3Var6, x46Var2, wp7Var7, f13Var9, (h13) ((h23) objP16), h13Var2, b33Var3, 4104);
                                b33Var3 = b33Var3;
                                b33Var3.q(false);
                                obj4 = tr7Var6;
                            } else {
                                tr7 tr7Var8 = tr7Var5;
                                b33Var3.b0(1122342838);
                                pr7 pr7Var2 = tr7.p;
                                ps7.k(tr7Var8, ny3Var6, x46Var2, wp7Var6, z17, b33Var3, 4104);
                                obj4 = tr7Var8;
                                b33Var3.q(false);
                            }
                            b33Var3.q(true);
                            if (z || obj3 != null) {
                                z14 = false;
                                b33Var3.b0(-252757006);
                                b33Var3.q(false);
                            } else {
                                b33Var3.b0(-146705682);
                                boolean z18 = !((Boolean) zq5Var7.getValue()).booleanValue();
                                boolean zI7 = b33Var3.i(obj4) | b33Var3.g(zq5Var6);
                                Object objP17 = b33Var3.P();
                                if (zI7 || objP17 == obj5) {
                                    objP17 = new sf6(obj4, zq5Var6, (byte) 23);
                                    b33Var3.k0(objP17);
                                }
                                z14 = false;
                                sd0.a(z18, (f13) objP17, b33Var3, 0, 0);
                                b33Var3.q(false);
                            }
                            b33Var3.q(z14);
                            z12 = true;
                        } else {
                            b33Var4.b0(-252689457);
                            ll5 ll5VarO2 = bi1.O(mp2Var, xu9Var);
                            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var4, 0);
                            int iHashCode3 = Long.hashCode(b33Var4.U);
                            sb6 sb6VarM3 = b33Var4.m();
                            ll5 ll5VarB3 = bi1.B(b33Var4, ll5VarO2);
                            b33Var4.e0();
                            if (b33Var4.T) {
                                b33Var4.l(f13Var5);
                            } else {
                                b33Var4.n0();
                            }
                            nl8.B(b33Var4, ne1Var, ka1VarA2);
                            nl8.B(b33Var4, ne1Var2, sb6VarM3);
                            fo0.t(iHashCode3, b33Var4, ne1Var3, b33Var4);
                            nl8.B(b33Var4, ne1Var4, ll5VarB3);
                            String str3 = (String) zq5Var8.getValue();
                            pj8 pj8Var2 = pj8VarV1;
                            qs7 qs7Var = (qs7) pj8Var2.getValue();
                            qs7 qs7Var2 = qs7.Y;
                            String strI = un9.i(qs7Var == qs7Var2 ? R.string.search_hint_device : R.string.search_hint_youtube, b33Var4);
                            boolean zG6 = b33Var4.g(zq5Var8) | b33Var4.i(tr7Var7);
                            Object objP18 = b33Var4.P();
                            if (zG6 || objP18 == obj5) {
                                final byte b3 = 1;
                                objP18 = new h13() { // from class: xr7
                                    @Override // defpackage.h13
                                    public final Object b(Object obj62) {
                                        byte b22 = b3;
                                        dj9 dj9Var = dj9.a;
                                        zq5 zq5Var10 = zq5Var8;
                                        tr7 tr7Var82 = tr7Var7;
                                        String str32 = (String) obj62;
                                        switch (b22) {
                                            case 0:
                                                str32.getClass();
                                                zq5Var10.setValue(str32);
                                                tr7Var82.l(str32);
                                                break;
                                            default:
                                                str32.getClass();
                                                zq5Var10.setValue(str32);
                                                tr7Var82.l(str32);
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var4.k0(objP18);
                            }
                            h13 h13Var4 = (h13) objP18;
                            boolean zI8 = b33Var4.i(tr7Var7) | b33Var4.i(xu2Var5) | b33Var4.h(z16) | b33Var4.i(wp7Var8) | b33Var4.g(zq5Var8);
                            Object objP19 = b33Var4.P();
                            if (zI8 || objP19 == obj5) {
                                final byte b4 = 1;
                                objP19 = new f13() { // from class: yr7
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b32 = b4;
                                        dj9 dj9Var = dj9.a;
                                        switch (b32) {
                                            case 0:
                                                zq5 zq5Var10 = zq5Var8;
                                                ps7.o(tr7Var7, xu2Var5, z16, wp7Var8, zq5Var10, (String) zq5Var10.getValue());
                                                break;
                                            default:
                                                zq5 zq5Var11 = zq5Var8;
                                                ps7.o(tr7Var7, xu2Var5, z16, wp7Var8, zq5Var11, (String) zq5Var11.getValue());
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                wp7Var4 = wp7Var8;
                                z10 = z16;
                                b33Var4.k0(objP19);
                            } else {
                                wp7Var4 = wp7Var8;
                                z10 = z16;
                            }
                            f13 f13Var10 = (f13) objP19;
                            boolean zI9 = b33Var4.i(xu2Var5) | b33Var4.i(wp7Var4);
                            Object objP20 = b33Var4.P();
                            if (zI9 || objP20 == obj5) {
                                pj8Var = pj8Var2;
                                zq5Var5 = zq5Var9;
                                objP20 = new i56((Object) xu2Var5, (Object) wp7Var4, (Object) zq5Var5, (byte) 17);
                                b33Var4.k0(objP20);
                            } else {
                                pj8Var = pj8Var2;
                                zq5Var5 = zq5Var9;
                            }
                            f13 f13Var11 = (f13) objP20;
                            if (z17) {
                                b33Var4.b0(-1418451235);
                                boolean zI10 = b33Var4.i(wp7Var4);
                                Object objP21 = b33Var4.P();
                                if (zI10 || objP21 == obj5) {
                                    str = str3;
                                    objP21 = new i8(wp7Var4, (byte) 15);
                                    b33Var4.k0(objP21);
                                } else {
                                    str = str3;
                                }
                                f13Var3 = (f13) objP21;
                                b33Var4.q(false);
                            } else {
                                str = str3;
                                b33Var4.b0(-1418399001);
                                b33Var4.q(false);
                                f13Var3 = null;
                            }
                            Object objP22 = b33Var4.P();
                            if (objP22 == obj5) {
                                f13Var4 = f13Var3;
                                objP22 = new xq7(zq5Var5, (byte) 1);
                                b33Var4.k0(objP22);
                            } else {
                                f13Var4 = f13Var3;
                            }
                            ps7.p(str, strI, h13Var4, f13Var10, f13Var11, f13Var4, f13Var6, kv2Var3, (h13) objP22, b33Var4, 113246208);
                            b33Var3 = b33Var4;
                            boolean z19 = ((qs7) pj8Var.getValue()) == qs7Var2;
                            Object obj7 = bqVarD;
                            boolean zI11 = b33Var3.i(obj7) | b33Var3.i(tr7Var7);
                            Object objP23 = b33Var3.P();
                            if (zI11 || objP23 == obj5) {
                                objP23 = new y97(obj7, tr7Var7, (byte) 13);
                                b33Var3.k0(objP23);
                            }
                            ps7.t(z19, (h13) objP23, b33Var3, 0);
                            if (((qs7) pj8Var.getValue()) == qs7Var2) {
                                b33Var3.b0(-1417873612);
                                boolean zI12 = b33Var3.i(xu2Var5);
                                Object objP24 = b33Var3.P();
                                if (zI12 || objP24 == obj5) {
                                    objP24 = new gt4(xu2Var5, (byte) 1);
                                    b33Var3.k0(objP24);
                                }
                                pr7 pr7Var3 = tr7.p;
                                ps7.c(tr7Var7, x46Var2, wp7Var4, ny3Var5, (f13) objP24, b33Var3, 520);
                                z11 = false;
                                b33Var3.q(false);
                            } else {
                                wp7 wp7Var9 = wp7Var4;
                                b33Var3.b0(-1417747318);
                                boolean zI13 = b33Var3.i(xu2Var5);
                                Object objP25 = b33Var3.P();
                                if (zI13 || objP25 == obj5) {
                                    objP25 = new gt4(xu2Var5, (byte) 2);
                                    b33Var3.k0(objP25);
                                }
                                f13 f13Var12 = (f13) objP25;
                                boolean zI14 = b33Var3.i(tr7Var7) | b33Var3.i(xu2Var5) | b33Var3.h(z10) | b33Var3.i(wp7Var9) | b33Var3.g(zq5Var8);
                                Object objP26 = b33Var3.P();
                                if (zI14 || objP26 == obj5) {
                                    tr7Var4 = tr7Var7;
                                    wp7Var5 = wp7Var9;
                                    objP26 = new ms7((byte) 1, xu2Var5, zq5Var8, wp7Var5, tr7Var4, z10);
                                    b33Var3.k0(objP26);
                                } else {
                                    tr7Var4 = tr7Var7;
                                    wp7Var5 = wp7Var9;
                                }
                                pr7 pr7Var4 = tr7.p;
                                ps7.u(tr7Var4, ny3Var6, x46Var2, wp7Var5, f13Var12, (h13) ((h23) objP26), h13Var2, b33Var3, 4104);
                                b33Var3 = b33Var3;
                                z11 = false;
                                b33Var3.q(false);
                            }
                            z12 = true;
                            b33Var3.q(true);
                            b33Var3.q(z11);
                        }
                        b33Var3.q(z12);
                    } else {
                        b33Var4.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 456);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ak1(tr7Var, ny3Var, x46Var, wp7Var, z, f13Var, i);
        }
    }

    public static final void o(tr7 tr7Var, xu2 xu2Var, boolean z, wp7 wp7Var, zq5 zq5Var, String str) {
        String string = rp8.D0(str).toString();
        if (string.length() == 0) {
            return;
        }
        String string2 = rp8.D0(string).toString();
        byte b = 1;
        if (string2.length() != 0 && !((Boolean) tr7Var.d.T0(i2a.b)).booleanValue()) {
            im1 im1Var = tr7Var.a;
            px1 px1Var = w32.a;
            rr5.Y(im1Var, mw1.Z, null, new rr7(tr7Var, string2, null, b), 2);
        }
        xu2.a(xu2Var);
        if (!z && wp7Var != null) {
            gd7 gd7Var = a5a.a;
            bk4 bk4VarB = a5a.b(string, true);
            if (bk4VarB != null) {
                a5a.a(bk4VarB, wp7Var);
                return;
            }
        }
        zq5Var.setValue(string);
        tr7Var.j(string);
    }

    public static final void p(String str, String str2, h13 h13Var, f13 f13Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, kv2 kv2Var, h13 h13Var2, lf1 lf1Var, int i) {
        f13 f13Var5;
        kv2 kv2Var2;
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1759548153);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024) | (b33Var.i(f13Var2) ? 16384 : 8192) | (b33Var.i(f13Var3) ? 131072 : 65536) | (b33Var.i(f13Var4) ? 1048576 : 524288);
        if (b33Var.S(i2 & 1, (38347923 & i2) != 38347922)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            fk7 fk7Var = sy.a;
            il5 il5Var = il5.b;
            ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f), 20.0f, 8.0f, 20.0f, 6.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarH0 = rr5.h0(t32.o(l68.h(l68.f(il5Var, 1.0f), 48.0f), fk7Var, b33Var, 2), 4.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            hl3 hl3Var = tq1.c;
            e86 e86Var = di3.a;
            int i3 = i2 >> 3;
            g(wl1.f(hl3Var, "back"), un9.i(R.string.yt_back, b33Var), k76Var.e, f13Var2, b33Var, i3 & 7168);
            d6.j(b33Var, l68.o(il5Var, 2.0f));
            fi3.a(wl1.f(tq1.a, "search"), null, l68.m(il5Var, 20.0f), k76Var.f, b33Var, 432, 0);
            d6.j(b33Var, l68.o(il5Var, 10.0f));
            e84 e84Var = new e84(1.0f, true);
            b85 b85VarC2 = de0.c(t.m0, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            if (str.length() == 0) {
                b33Var.b0(707410635);
                z69.b(str2, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).c, b33Var, i3 & 14, 24960, 110586);
                b33Var = b33Var;
                z = false;
            } else {
                z = false;
                b33Var.b0(707502891);
            }
            b33Var.q(z);
            b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).c, k76Var.e, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
            nb8 nb8Var = new nb8(k76Var.e);
            k54 k54Var = new k54(0, 0, 3, 119);
            boolean z3 = (i2 & 7168) == 2048;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z3 || objP == zh0Var) {
                objP = new m60(f13Var, (byte) 25);
                b33Var.k0(objP);
            }
            i54 i54Var = new i54(null, (h13) objP, 47);
            kv2Var2 = kv2Var;
            ll5 ll5VarO = bi1.o(l68.f(il5Var, 1.0f), kv2Var2);
            Object objP2 = b33Var.P();
            byte b = 14;
            if (objP2 == zh0Var) {
                objP2 = new mi0(h13Var2, b);
                b33Var.k0(objP2);
            }
            b33 b33Var2 = b33Var;
            s55.c(str, h13Var, sd0.U(ll5VarO, (h13) objP2), false, false, b89VarA, k54Var, i54Var, true, 0, 0, null, null, null, nb8Var, null, b33Var2, (i2 & 14) | 102236160 | (i3 & 112), 0, 48664);
            b33Var2.q(true);
            Boolean boolValueOf = Boolean.valueOf(str.length() > 0);
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = new vo7((byte) 26);
                b33Var2.k0(objP3);
            }
            h13 h13Var3 = (h13) objP3;
            f13Var5 = f13Var3;
            y76.b(boolValueOf, null, h13Var3, null, "pillEnd", null, rw.Y(1508215418, new df4(k76Var, f13Var4, f13Var5, (byte) 4), b33Var2), b33Var2, 1597824, 42);
            b33Var = b33Var2;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            f13Var5 = f13Var3;
            kv2Var2 = kv2Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cr(str, str2, h13Var, f13Var, f13Var2, f13Var5, f13Var4, kv2Var2, h13Var2, i);
        }
    }

    public static final void q(wp7 wp7Var, lf1 lf1Var, int i) {
        wp7 wp7Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-857639963);
        int i2 = (b33Var.i(wp7Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            bq bqVar = wp7Var.a;
            String str = (String) wp7Var.d.get("q");
            if (str == null) {
                str = "";
            }
            zf2 zf2Var = wp7Var.g;
            boolean zI = b33Var.i(bqVar) | b33Var.g(str);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new hc(bqVar, str, (byte) 10);
                b33Var.k0(objP);
            }
            tr7 tr7Var = (tr7) zf2Var.a((h13) objP, "search-results");
            ny3 ny3Var = wp7Var.c;
            x46 x46Var = wp7Var.h;
            yq yqVar = wp7Var.f;
            pr7 pr7Var = tr7.p;
            wp7Var2 = wp7Var;
            n(tr7Var, ny3Var, x46Var, wp7Var2, true, yqVar, b33Var, 28680 | ((i2 << 9) & 7168));
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var2, i, (byte) 12);
        }
    }

    public static final void r(zf2 zf2Var, aj0 aj0Var, ny3 ny3Var, z46 z46Var, wp7 wp7Var, lf1 lf1Var, int i) {
        aj0Var.getClass();
        ny3Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1056256401);
        int i2 = i | (b33Var.i(zf2Var) ? 4 : 2) | (b33Var.g(ny3Var) ? 256 : 128) | (b33Var.g(z46Var) ? 2048 : 1024) | (b33Var.i(wp7Var) ? 16384 : 8192);
        if (b33Var.S(i2 & 1, (i2 & 9347) != 9346)) {
            bq bqVarD = y76.D((Context) b33Var.k(ch.b));
            boolean zI = b33Var.i(bqVarD);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new t40(bqVarD, (byte) 7);
                b33Var.k0(objP);
            }
            tr7 tr7Var = (tr7) zf2Var.a((h13) objP, "search");
            pr7 pr7Var = tr7.p;
            int i3 = i2 >> 3;
            n(tr7Var, ny3Var, z46Var, wp7Var, false, null, b33Var, (i3 & 112) | 221192 | (i3 & 896) | 4096 | (i3 & 7168));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(zf2Var, aj0Var, ny3Var, z46Var, wp7Var, i, (byte) 16);
        }
    }

    public static final void s(String str, boolean z, ll5 ll5Var, f13 f13Var, lf1 lf1Var, int i) {
        long j;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1705126475);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.g(ll5Var) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            if (z) {
                b33Var.b0(2050970265);
                j = ((k76) b33Var.k(i89.a)).e;
            } else {
                b33Var.b0(2050970906);
                j = ((k76) b33Var.k(i89.a)).f;
            }
            b33Var.q(false);
            vm vmVarA = w58.a(j, null, "segInk", b33Var, 384, 10);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarY = eh9.Y(t32.B(l68.c(ll5Var, 1.0f), aq5Var, b33Var, 432, 0), aq5Var, null, false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            z69.b(str, null, ((p81) vmVarA.getValue()).a, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).l, 0L, 0L, z ? ax2.k0 : ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, i2 & 14, 24960, 110586);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zo1(str, z, (Object) ll5Var, f13Var, i, (byte) 8);
        }
    }

    public static final void t(boolean z, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        h13 h13Var2;
        boolean z2;
        float f;
        float f2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-899461782);
        int i2 = (b33Var2.h(z) ? 4 : 2) | i | (b33Var2.i(h13Var) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            boolean z3 = ((ez4) b33Var2.k(i89.c)).b;
            float f3 = z ? 1.0f : 0.0f;
            if (z3) {
                f = 0.6f;
                f2 = 400.0f;
            } else {
                f = 0.72f;
                f2 = 1500.0f;
            }
            li8 li8VarF0 = rw.f0(f, f2, null, 4);
            b33Var = b33Var2;
            vm vmVarB = wm.b(f3, li8VarF0, "segment", b33Var, 3072, 20);
            fk7 fk7Var = sy.a;
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 20.0f, 8.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            h13Var2 = h13Var;
            z2 = z;
            st3.c(rr5.f0(t32.o(l68.h(l68.f(il5Var, 1.0f), 36.0f), fk7Var, b33Var, 2), 3.0f), null, rw.Y(1632920902, new as7(z3, k76Var, fk7Var, vmVarB, z, h13Var), b33Var), b33Var, 3072, 6);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            h13Var2 = h13Var;
            z2 = z;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new au5(z2, h13Var2, i);
        }
    }

    public static final void u(final tr7 tr7Var, final ny3 ny3Var, x46 x46Var, final wp7 wp7Var, f13 f13Var, final h13 h13Var, final h13 h13Var2, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(356313203);
        int i2 = i | (b33Var2.i(tr7Var) ? 4 : 2) | (b33Var2.g(ny3Var) ? 32 : 16) | (b33Var2.g(x46Var) ? 256 : 128) | (b33Var2.i(wp7Var) ? 2048 : 1024) | (b33Var2.i(f13Var) ? 16384 : 8192) | (b33Var2.i(h13Var) ? 131072 : 65536) | (b33Var2.i(h13Var2) ? 1048576 : 524288);
        if (b33Var2.S(i2 & 1, (599187 & i2) != 599186)) {
            bq bqVarD = y76.D((Context) b33Var2.k(ch.b));
            final mr8 mr8VarD = tr7Var.d();
            final boolean zE0 = rp8.e0(tr7Var.e());
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(null);
                b33Var2.k0(objP);
            }
            final zq5 zq5Var = (zq5) objP;
            Boolean boolValueOf = Boolean.valueOf(zE0);
            boolean zH = b33Var2.h(zE0) | b33Var2.i(bqVarD);
            Object objP2 = b33Var2.P();
            if (zH || objP2 == zh0Var) {
                objP2 = new r04(zE0, bqVarD, zq5Var, (ek1) null);
                b33Var2.k0(objP2);
            }
            mj7.W(b33Var2, (v13) objP2, boolValueOf);
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = new u82(f13Var);
                b33Var2.k0(objP3);
            }
            ll5 ll5VarI0 = l80.i0(bi1.h(l68.c, ((k76) b33Var2.k(i89.a)).a, oz.z), (u82) objP3, null);
            z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, x46Var.a(), 7);
            boolean zI = b33Var2.i(mr8VarD) | ((i2 & 112) == 32) | b33Var2.h(zE0) | ((458752 & i2) == 131072) | ((3670016 & i2) == 1048576) | ((i2 & 14) == 4 || b33Var2.i(tr7Var)) | ((i2 & 7168) == 2048 || b33Var2.i(wp7Var));
            Object objP4 = b33Var2.P();
            if (zI || objP4 == zh0Var) {
                h13 h13Var3 = new h13() { // from class: bs7
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        j32 j32Var;
                        lb4 lb4Var = (lb4) obj;
                        lb4Var.getClass();
                        mr8 mr8Var = mr8VarD;
                        boolean z = mr8Var.e;
                        List listM1 = mr8Var.a;
                        List list = mr8Var.c;
                        ny3 ny3Var2 = ny3Var;
                        if (z) {
                            lb4.b0(lb4Var, "link-head", s38.g, 2);
                            sp5 sp5Var = mr8Var.d;
                            if (sp5Var != null) {
                                lb4.b0(lb4Var, "link-item", new ce1(-1955231696, true, new ds7(sp5Var, ny3Var2, (byte) 0)), 2);
                            }
                            lb4.b0(lb4Var, "link-gap", s38.h, 2);
                        }
                        boolean z2 = zE0;
                        if (!z2 && !z) {
                            listM1 = i81.m1(listM1, 3);
                        }
                        List list2 = listM1;
                        uo7 uo7Var = new uo7((byte) 27);
                        int size = list2.size();
                        ls7 ls7Var = new ls7(uo7Var, list2, (byte) 13);
                        vv4 vv4Var = new vv4(list2, (byte) 19);
                        h13 h13Var4 = h13Var;
                        h13 h13Var5 = h13Var2;
                        lb4Var.c0(size, ls7Var, vv4Var, new ce1(2039820996, true, new bz4(list2, (Object) h13Var4, (Object) h13Var5, (Object) tr7Var, (byte) 3)));
                        if (!z2 && !z) {
                            List list3 = mr8Var.b;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list3) {
                                if (!list2.contains((String) obj2)) {
                                    arrayList.add(obj2);
                                }
                            }
                            byte b = 28;
                            lb4Var.c0(arrayList.size(), new ls7(new uo7(b), arrayList, (byte) 14), new lk(arrayList, (byte) 1), new ce1(2039820996, true, new lr6(arrayList, h13Var4, h13Var5)));
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : list) {
                                if (obj3 instanceof oc9) {
                                    arrayList2.add(obj3);
                                }
                            }
                            if (!list.isEmpty() && (!list2.isEmpty() || !arrayList.isEmpty())) {
                                lb4.b0(lb4Var, "gap", s38.i, 2);
                            }
                            lb4Var.c0(list.size(), new ls7(new vo7((byte) 27), list, (byte) 11), new ls7(new vo7(b), list, (byte) 12), new ce1(802480018, true, new jc1(list, ny3Var2, arrayList2, (byte) 3)));
                        }
                        if (z2 && (j32Var = (j32) zq5Var.getValue()) != null) {
                            lb4.b0(lb4Var, "discovery", new ce1(1585935254, true, new la4((Object) j32Var, (Object) wp7Var, (Object) ny3Var2, (Object) h13Var4, (byte) 23)), 2);
                        }
                        return dj9.a;
                    }
                };
                b33Var2.k0(h13Var3);
                objP4 = h13Var3;
            }
            b33Var = b33Var2;
            e32.b(ll5VarI0, null, z46VarJ, false, null, null, null, false, null, (h13) objP4, b33Var, 0, 506);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z80(tr7Var, ny3Var, x46Var, wp7Var, f13Var, h13Var, h13Var2, i);
        }
    }

    public static final void v(List list, lf1 lf1Var, int i) {
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-933216816);
        int i2 = i | (b33Var.g(list) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(il5Var, 20.0f, 0.0f, 2);
            byte b = 6;
            float f = 12.0f;
            ka1 ka1VarA = ia1.a(new ys(12.0f, true, new qi0((byte) 6)), t.v0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            b33Var.b0(1521603692);
            ArrayList arrayListC0 = i81.C0(list, 2);
            int size = arrayListC0.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                List<g76> list2 = (List) arrayListC0.get(i3);
                el7 el7VarA = cl7.a(new ys(f, true, new qi0(b)), t.s0, b33Var, b);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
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
                b33Var.b0(-1451940176);
                for (g76 g76Var : list2) {
                    String str = (String) g76Var.X;
                    f13 f13Var = (f13) g76Var.Y;
                    Object objP = b33Var.P();
                    if (objP == kf1.a) {
                        objP = fo0.h(b33Var);
                    }
                    aq5 aq5Var = (aq5) objP;
                    ArrayList arrayList = arrayListC0;
                    il5 il5Var2 = il5Var;
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    ll5 ll5VarB3 = rr5.B(l68.h(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 64.0f), hk7.b(16.0f));
                    rb2 rb2Var = i89.a;
                    do3 do3Var2 = do3Var;
                    int i5 = size;
                    ll5 ll5VarH02 = rr5.h0(t32.P(bi1.h(ll5VarB3, ((k76) b33Var.k(rb2Var)).c, oz.z), aq5Var, Float.valueOf(0.97f), false, null, f13Var, b33Var, 432, 28), 16.0f, 0.0f, 2);
                    b85 b85VarC = de0.c(t.m0, false);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB4 = bi1.B(b33Var, ll5VarH02);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var2);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, b85VarC);
                    nl8.B(b33Var, ne1Var3, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB4);
                    b33 b33Var2 = b33Var;
                    z69.b(str, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).c, b33Var2, 0, 24960, 110586);
                    b33Var = b33Var2;
                    b33Var.q(true);
                    do3Var = do3Var2;
                    arrayListC0 = arrayList;
                    size = i5;
                    il5Var = il5Var2;
                }
                ArrayList arrayList2 = arrayListC0;
                il5 il5Var3 = il5Var;
                int i6 = size;
                do3 do3Var3 = do3Var;
                b33Var.q(false);
                if (list2.size() == 1) {
                    b33Var.b0(-1451921668);
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    d6.j(b33Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                } else {
                    b33Var.b0(-2059872799);
                }
                b33Var.q(false);
                b33Var.q(true);
                do3Var = do3Var3;
                i3 = i4;
                arrayListC0 = arrayList2;
                size = i6;
                il5Var = il5Var3;
                b = 6;
                f = 12.0f;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new p93(list, i, (byte) 3);
        }
    }

    public static final void w(f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1468376937);
        byte b = 2;
        int i2 = (b33Var.i(f13Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            zq5 zq5VarT = n62.T(f13Var, b33Var);
            boolean zI = b33Var.i(context) | b33Var.g(zq5VarT);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new hp4(context, zq5VarT, b);
                b33Var.k0(objP);
            }
            mj7.R(dj9.a, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i, (byte) 10);
        }
    }
}
