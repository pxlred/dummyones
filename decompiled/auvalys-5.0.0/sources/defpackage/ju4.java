package defpackage;

import ai.onnxruntime.R;
import android.content.res.Configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ju4 {
    public static final sw8 a = new sw8(new bd4((byte) 27));

    public static final void a(au4 au4Var, h13 h13Var, f13 f13Var, lf1 lf1Var, int i) {
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1535024611);
        int i2 = i | (b33Var.i(au4Var) ? 4 : 2) | (b33Var.i(h13Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            String str = au4Var.b.b;
            String strI = un9.i(R.string.play_next, b33Var);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new ep1(h13Var, (byte) 11);
                b33Var.k0(objP);
            }
            h38 h38Var = new h38(strI, null, false, null, (f13) objP, 62);
            String strI2 = un9.i(R.string.add_to_queue, b33Var);
            boolean z2 = i3 == 32;
            Object objP2 = b33Var.P();
            if (z2 || objP2 == zh0Var) {
                objP2 = new ep1(h13Var, (byte) 12);
                b33Var.k0(objP2);
            }
            n62.c(str, r55.Z(h38Var, new h38(strI2, null, false, null, (f13) objP2, 62)), f13Var, null, b33Var, 3072, 18);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 28, i, (Object) au4Var, (Object) h13Var, (Object) f13Var);
        }
    }

    public static final void b(int i, int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2001069606);
        int i3 = (b33Var.e(i) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            ll5 ll5VarH0 = rr5.h0(bi1.h(rr5.B(l68.q(l68.j(il5.b, 20.0f, 0.0f, 2), 20.0f, 0.0f, 2), sy.a), k76Var.h, oz.z), 6.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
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
            z69.b(String.valueOf(i), null, k76Var.j, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).j, b33Var, 0, 24576, 113658);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zn3(i, i2, (byte) 6);
        }
    }

    public static final void c(du4 du4Var, ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        du4Var.getClass();
        String str = du4Var.b;
        String str2 = du4Var.c;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-734084595);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(du4Var) : b33Var.i(du4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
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
            String str3 = "";
            String str4 = rp8.e0(str2) ? str == null ? "" : str : str2;
            String str5 = du4Var.d;
            String str6 = du4Var.a;
            String strConcat = null;
            vm9.a(str4, str5, 14.0f, null, rp8.e0(str6) ? null : str6, null, b33Var, 384, 40);
            d6.j(b33Var, l68.o(il5.b, 5.0f));
            String string = rp8.D0(str2).toString();
            if (rp8.e0(string)) {
                if (str != null) {
                    if (rp8.e0(str)) {
                        str = null;
                    }
                    if (str != null) {
                        strConcat = "@".concat(str);
                    }
                }
                if (strConcat != null) {
                    str3 = strConcat;
                }
            } else {
                str3 = string;
            }
            z69.b(un9.j(R.string.live_b56_requested_by, new Object[]{str3}, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).j, b33Var, 0, 24960, 110586);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(du4Var, ll5Var, i, (byte) 14);
        }
    }

    public static final void d(final int i, final f13 f13Var, final ll5 ll5Var, lf1 lf1Var, final int i2) {
        int i3;
        zb7 zb7VarU;
        v13 v13Var;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1147018716);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if (!b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            b33Var.V();
        } else {
            if (i <= 0) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b = 0;
                    v13Var = new v13() { // from class: iu4
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b2 = b;
                            dj9 dj9Var = dj9.a;
                            int i4 = i2;
                            ll5 ll5Var2 = ll5Var;
                            f13 f13Var2 = f13Var;
                            int i5 = i;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    ju4.d(i5, f13Var2, ll5Var2, lf1Var2, o42.t0(i4 | 1));
                                    break;
                                default:
                                    ju4.d(i5, f13Var2, ll5Var2, lf1Var2, o42.t0(i4 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            k76 k76Var = (k76) b33Var.k(i89.a);
            long j = k76Var.a;
            boolean z = (i3 & 112) == 32;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new m60(f13Var, (byte) 10);
                b33Var.k0(objP);
            }
            ll5 ll5VarQ = l68.q(l68.j(yd5.C(ll5Var, (h13) objP), 20.0f, 0.0f, 2), 20.0f, 0.0f, 2);
            boolean zF = b33Var.f(j);
            Object objP2 = b33Var.P();
            if (zF || objP2 == zh0Var) {
                objP2 = new y5(j, (byte) 13);
                b33Var.k0(objP2);
            }
            ll5 ll5VarH0 = rr5.h0(bi1.h(rr5.B(y06.K(ll5VarQ, (h13) objP2), sy.a), k76Var.h, oz.z), 5.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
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
            String strValueOf = i > 99 ? "99+" : String.valueOf(i);
            z69.b(strValueOf, null, k76Var.j, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).j, b33Var, 0, 24576, 113658);
            b33Var = b33Var;
            b33Var.q(true);
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b2 = 1;
            v13Var = new v13() { // from class: iu4
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b22 = b2;
                    dj9 dj9Var = dj9.a;
                    int i4 = i2;
                    ll5 ll5Var2 = ll5Var;
                    f13 f13Var2 = f13Var;
                    int i5 = i;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b22) {
                        case 0:
                            ju4.d(i5, f13Var2, ll5Var2, lf1Var2, o42.t0(i4 | 1));
                            break;
                        default:
                            ju4.d(i5, f13Var2, ll5Var2, lf1Var2, o42.t0(i4 | 1));
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final void e(final List list, final boolean z, final String str, final f13 f13Var, final h13 h13Var, final h13 h13Var2, f13 f13Var2, lf1 lf1Var, final int i) {
        final f13 f13Var3;
        il5 il5Var;
        boolean z2;
        il5 il5Var2;
        boolean z3;
        k76 k76Var;
        rb2 rb2Var;
        list.getClass();
        f13Var.getClass();
        h13Var.getClass();
        h13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(883474567);
        int i2 = i | (b33Var.g(list) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.g(str) ? 256 : 128) | (b33Var.i(f13Var) ? 16384 : 8192) | (b33Var.i(h13Var) ? 131072 : 65536) | (b33Var.i(h13Var2) ? 1048576 : 524288) | 113246208;
        byte b = 1;
        if (b33Var.S(i2 & 1, (i2 & 38347923) != 38347922)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new bd4((byte) 28);
                b33Var.k0(objP);
            }
            final f13 f13Var4 = (f13) objP;
            List listI = i(str, list, z);
            if (listI.isEmpty()) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    zb7VarU.d = new v13(list, z, str, f13Var, h13Var, h13Var2, f13Var4, i, b2) { // from class: hu4
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ List Y;
                        public final /* synthetic */ boolean Z;
                        public final /* synthetic */ String h0;
                        public final /* synthetic */ f13 i0;
                        public final /* synthetic */ h13 j0;
                        public final /* synthetic */ h13 k0;
                        public final /* synthetic */ f13 l0;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(3073);
                                    ju4.e(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(3073);
                                    ju4.e(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            long j = k76Var2.h;
            il5 il5Var3 = il5.b;
            ll5 ll5VarF = l68.f(il5Var3, 1.0f);
            boolean zF = b33Var.f(j);
            Object objP2 = b33Var.P();
            if (zF || objP2 == zh0Var) {
                objP2 = new u43(f13Var4, j, b);
                b33Var.k0(objP2);
            }
            ll5 ll5VarK = y06.K(ll5VarF, (h13) objP2);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarK);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z4) {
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
            ll5 ll5VarJ0 = rr5.j0(l68.j(l68.f(il5Var3, 1.0f), 36.0f, 0.0f, 2), 20.0f, 4.0f, 12.0f, 0.0f, 8);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ0);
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
            String strI = un9.i(R.string.live_usulan_title, b33Var);
            rb2 rb2Var2 = i89.b;
            z69.b(strI, null, k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).i, b33Var, 0, 0, 131066);
            b33Var = b33Var;
            if (listI.isEmpty()) {
                il5Var = il5Var3;
                z2 = false;
                b33Var.b0(-383120639);
                b33Var.q(false);
            } else {
                il5Var = il5Var3;
                fo0.s(8.0f, -383215778, b33Var, b33Var, il5Var);
                z2 = false;
                b(listI.size(), 0, b33Var);
                b33Var.q(false);
            }
            d6.j(b33Var, new e84(1.0f, true));
            if (listI.size() > 3) {
                b33Var.b0(-383019207);
                il5Var2 = il5Var;
                k76Var = k76Var2;
                rb2Var = rb2Var2;
                z69.b(un9.i(R.string.live_usulan_all, b33Var), rr5.g0(eh9.Z(rr5.B(il5Var, sy.a), false, null, null, f13Var, 15), 8.0f, 6.0f), k76Var2.h, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).e, b33Var, 0, 0, 131064);
                b33Var = b33Var;
                z3 = false;
                b33Var.q(false);
            } else {
                il5Var2 = il5Var;
                z3 = z2;
                k76Var = k76Var2;
                rb2Var = rb2Var2;
                b33Var.b0(-382720863);
                b33Var.q(z3);
            }
            b33Var.q(true);
            if (listI.isEmpty()) {
                b33Var.b0(1438656614);
                b33 b33Var2 = b33Var;
                z69.b(un9.i(R.string.live_usulan_empty, b33Var), rr5.j0(il5Var2, 20.0f, 0.0f, 20.0f, 8.0f, 2), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var2, 48, 0, 131064);
                b33Var = b33Var2;
                b33Var.q(false);
            } else {
                boolean z5 = z3;
                b33Var.b0(1438828230);
                Iterator it = i81.m1(listI, 3).iterator();
                while (it.hasNext()) {
                    int i3 = i2 >> 9;
                    f((au4) it.next(), z, h13Var, h13Var2, b33Var, (i2 & 112) | 8 | (i3 & 896) | (i3 & 7168));
                }
                b33Var.q(z5);
            }
            b33Var.q(true);
            f13Var3 = f13Var4;
        } else {
            b33Var.V();
            f13Var3 = f13Var2;
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            final byte b3 = 1;
            zb7VarU2.d = new v13(list, z, str, f13Var, h13Var, h13Var2, f13Var3, i, b3) { // from class: hu4
                public final /* synthetic */ byte X;
                public final /* synthetic */ List Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ String h0;
                public final /* synthetic */ f13 i0;
                public final /* synthetic */ h13 j0;
                public final /* synthetic */ h13 k0;
                public final /* synthetic */ f13 l0;

                {
                    this.X = b3;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b32 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b32) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT0 = o42.t0(3073);
                            ju4.e(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT02 = o42.t0(3073);
                            ju4.e(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0446 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05fd  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final au4 au4Var, boolean z, final h13 h13Var, final h13 h13Var2, lf1 lf1Var, int i) {
        int i2;
        final au4 au4Var2;
        final h13 h13Var3;
        b33 b33Var;
        il5 il5Var;
        ll5 ll5VarZ;
        k76 k76Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        String str;
        zh0 zh0Var;
        int i3;
        mb0 mb0Var;
        ?? r4;
        float f;
        boolean z2;
        ne1 ne1Var3;
        ne1 ne1Var4;
        boolean z3;
        b33 b33Var2;
        final au4 au4Var3;
        boolean z4;
        boolean z5;
        Object objP;
        zi7 zi7Var;
        b33 b33Var3;
        Object objP2;
        float f2;
        boolean z6;
        boolean z7;
        Object objP3;
        final byte b;
        boolean z8;
        b33 b33Var4;
        boolean z9;
        Object obj;
        au4Var.getClass();
        mt4 mt4Var = au4Var.b;
        du4 du4Var = au4Var.c;
        h13Var.getClass();
        h13Var2.getClass();
        b33 b33Var5 = (b33) lf1Var;
        b33Var5.c0(-1954423489);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var5.g(au4Var) : b33Var5.i(au4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var5.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var5.i(h13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var5.i(h13Var2) ? 2048 : 1024;
        }
        if (b33Var5.S(i2 & 1, (i2 & 1171) != 1170)) {
            k76 k76Var2 = (k76) b33Var5.k(i89.a);
            String str2 = du4Var.c;
            String str3 = du4Var.b;
            String string = rp8.D0(str2).toString();
            if (rp8.e0(string)) {
                String strConcat = str3 != null ? "@".concat(str3) : null;
                string = strConcat == null ? "" : strConcat;
            }
            String str4 = string;
            String strN = y76.N(mt4Var.c);
            il5 il5Var2 = il5.b;
            ll5 ll5VarJ = l68.j(l68.f(il5Var2, 1.0f), 72.0f, 0.0f, 2);
            zh0 zh0Var2 = kf1.a;
            if (z) {
                b33Var5.b0(-1300248395);
                boolean z10 = ((i2 & 14) == 4 || ((i2 & 8) != 0 && b33Var5.i(au4Var))) | ((i2 & 896) == 256);
                Object objP4 = b33Var5.P();
                if (z10 || objP4 == zh0Var2) {
                    z9 = false;
                    final boolean z11 = false ? 1 : 0;
                    f13 f13Var = new f13() { // from class: gu4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b2 = z11;
                            dj9 dj9Var = dj9.a;
                            au4 au4Var4 = au4Var;
                            h13 h13Var4 = h13Var;
                            switch (b2) {
                                case 0:
                                    h13Var4.b(au4Var4);
                                    break;
                                case 1:
                                    h13Var4.b(au4Var4);
                                    break;
                                default:
                                    h13Var4.b(au4Var4);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var5.k0(f13Var);
                    obj = f13Var;
                } else {
                    z9 = false;
                    obj = objP4;
                }
                ll5VarZ = eh9.Z(il5Var2, false, null, null, (f13) obj, 15);
                il5Var = il5Var2;
                b33Var5.q(z9);
            } else {
                il5Var = il5Var2;
                b33Var5.b0(-1300247513);
                b33Var5.q(false);
                ll5VarZ = il5Var;
            }
            ll5 ll5VarI0 = rr5.i0(ll5VarJ.c(ll5VarZ), 20.0f, 6.0f, 12.0f, 6.0f);
            mb0 mb0Var2 = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var2, b33Var5, 48);
            int iHashCode = Long.hashCode(b33Var5.U);
            sb6 sb6VarM = b33Var5.m();
            ll5 ll5VarB = bi1.B(b33Var5, ll5VarI0);
            ff1.l.getClass();
            b33Var5.e0();
            boolean z12 = b33Var5.T;
            do3 do3Var = p74.W0;
            if (z12) {
                b33Var5.l(do3Var);
            } else {
                b33Var5.n0();
            }
            ne1 ne1Var5 = t.O0;
            nl8.B(b33Var5, ne1Var5, el7VarA);
            ne1 ne1Var6 = t.N0;
            nl8.B(b33Var5, ne1Var6, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var7 = t.P0;
            nl8.B(b33Var5, ne1Var7, numValueOf);
            nl8.y(b33Var5);
            ne1 ne1Var8 = t.M0;
            nl8.B(b33Var5, ne1Var8, ll5VarB);
            int i4 = i2;
            ll5 ll5VarB2 = rr5.B(l68.m(il5Var, 52.0f), hk7.b(10.0f));
            long j = k76Var2.c;
            bf3 bf3Var = oz.z;
            ll5 ll5VarH = bi1.h(ll5VarB2, j, bf3Var);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var5.U);
            sb6 sb6VarM2 = b33Var5.m();
            ll5 ll5VarB3 = bi1.B(b33Var5, ll5VarH);
            b33Var5.e0();
            if (b33Var5.T) {
                b33Var5.l(do3Var);
            } else {
                b33Var5.n0();
            }
            nl8.B(b33Var5, ne1Var5, b85VarC);
            nl8.B(b33Var5, ne1Var6, sb6VarM2);
            fo0.t(iHashCode2, b33Var5, ne1Var7, b33Var5);
            nl8.B(b33Var5, ne1Var8, ll5VarB3);
            if (mt4Var.d != null) {
                b33Var5.b0(-284813652);
                ne1Var = ne1Var8;
                k76Var = k76Var2;
                ne1Var2 = ne1Var7;
                zh0Var = zh0Var2;
                i3 = i4;
                mb0Var = mb0Var2;
                r4 = 0;
                f = 6.0f;
                str = str3;
                gf8.D(mt4Var.d, pe0.a.b(), 10.0f, null, b33Var5, 384, 8);
            } else {
                k76Var = k76Var2;
                ne1Var = ne1Var8;
                ne1Var2 = ne1Var7;
                str = str3;
                zh0Var = zh0Var2;
                i3 = i4;
                mb0Var = mb0Var2;
                r4 = 0;
                f = 6.0f;
                b33Var5.b0(-239224231);
            }
            b33Var5.q(r4);
            b33Var5.q(true);
            d6.j(b33Var5, l68.o(il5Var, 12.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var5, r4);
            int iHashCode3 = Long.hashCode(b33Var5.U);
            sb6 sb6VarM3 = b33Var5.m();
            ll5 ll5VarB4 = bi1.B(b33Var5, e84Var);
            b33Var5.e0();
            if (b33Var5.T) {
                b33Var5.l(do3Var);
            } else {
                b33Var5.n0();
            }
            nl8.B(b33Var5, ne1Var5, ka1VarA);
            nl8.B(b33Var5, ne1Var6, sb6VarM3);
            ne1 ne1Var9 = ne1Var2;
            fo0.t(iHashCode3, b33Var5, ne1Var9, b33Var5);
            nl8.B(b33Var5, ne1Var, ll5VarB4);
            String str5 = mt4Var.b;
            rb2 rb2Var = i89.b;
            il5 il5Var3 = il5Var;
            String str6 = str;
            ne1 ne1Var10 = ne1Var;
            k76 k76Var3 = k76Var;
            z69.b(str5, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var5.k(rb2Var)).c, b33Var5, 0, 24960, 110586);
            b33 b33Var6 = b33Var5;
            if (rp8.e0(strN)) {
                z2 = false;
                b33Var6.b0(1444304041);
            } else {
                b33Var6.b0(1444207941);
                z69.b(strN, null, k76Var3.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var6.k(rb2Var)).e, b33Var6, 0, 24960, 110586);
                b33Var6 = b33Var6;
                z2 = false;
            }
            b33Var6.q(z2);
            if (!z || rp8.e0(str4)) {
                ne1Var3 = ne1Var9;
                ne1Var4 = ne1Var10;
                z3 = true;
                b33Var6.b0(1444849641);
                b33Var6.q(false);
            } else {
                fo0.C(3.0f, 1444422957, b33Var6, b33Var6, il5Var3);
                el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var6, 48);
                int iHashCode4 = Long.hashCode(b33Var6.U);
                sb6 sb6VarM4 = b33Var6.m();
                ll5 ll5VarB5 = bi1.B(b33Var6, il5Var3);
                b33Var6.e0();
                if (b33Var6.T) {
                    b33Var6.l(do3Var);
                } else {
                    b33Var6.n0();
                }
                nl8.B(b33Var6, ne1Var5, el7VarA2);
                nl8.B(b33Var6, ne1Var6, sb6VarM4);
                fo0.t(iHashCode4, b33Var6, ne1Var9, b33Var6);
                nl8.B(b33Var6, ne1Var10, ll5VarB5);
                String str7 = du4Var.c;
                if (rp8.e0(str7)) {
                    str7 = str6 == null ? "" : str6;
                }
                String str8 = du4Var.d;
                String str9 = du4Var.a;
                if (rp8.e0(str9)) {
                    str9 = null;
                }
                String str10 = str9;
                b33 b33Var7 = b33Var6;
                ne1Var4 = ne1Var10;
                ne1Var3 = ne1Var9;
                vm9.a(str7, str8, 16.0f, null, str10, null, b33Var7, 384, 40);
                d6.j(b33Var7, l68.o(il5Var3, 5.0f));
                z69.b(str4, null, k76Var3.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var7.k(rb2Var)).j, b33Var7, 0, 24960, 110586);
                b33Var6 = b33Var7;
                z3 = true;
                b33Var6.q(true);
                b33Var6.q(false);
            }
            fo0.w(b33Var6, z3, il5Var3, 8.0f, b33Var6);
            if (z) {
                b33Var6.b0(2101027991);
                String strI = un9.i(R.string.live_usulan_decline, b33Var6);
                Object objP5 = b33Var6.P();
                zh0 zh0Var3 = zh0Var;
                if (objP5 == zh0Var3) {
                    objP5 = fo0.h(b33Var6);
                }
                aq5 aq5Var = (aq5) objP5;
                ll5 ll5VarN = k02.N(l68.m(il5Var3, 34.0f), aq5Var, 0.0f, 0.0f, b33Var6, 54, 6);
                fk7 fk7Var = sy.a;
                ll5 ll5VarB6 = rr5.B(w43.c(ll5VarN, fk7Var, m43.Z, null, b33Var6, 384, 124), fk7Var);
                zi7 zi7Var2 = new zi7(0);
                int i5 = i3;
                boolean z13 = (i5 & 7168) == 2048;
                int i6 = i5 & 14;
                if (i6 != 4) {
                    if ((i5 & 8) != 0) {
                        au4Var3 = au4Var;
                        if (b33Var6.i(au4Var3)) {
                        }
                        z5 = z13 | z4;
                        objP = b33Var6.P();
                        if (z5 || objP == zh0Var3) {
                            zi7Var = zi7Var2;
                            final byte b2 = 1;
                            objP = new f13() { // from class: gu4
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b22 = b2;
                                    dj9 dj9Var = dj9.a;
                                    au4 au4Var4 = au4Var3;
                                    h13 h13Var4 = h13Var2;
                                    switch (b22) {
                                        case 0:
                                            h13Var4.b(au4Var4);
                                            break;
                                        case 1:
                                            h13Var4.b(au4Var4);
                                            break;
                                        default:
                                            h13Var4.b(au4Var4);
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            b33Var6.k0(objP);
                        } else {
                            zi7Var = zi7Var2;
                        }
                        ll5 ll5VarY = eh9.Y(ll5VarB6, aq5Var, null, false, strI, zi7Var, (f13) objP, 4);
                        nb0 nb0Var = t.n0;
                        b85 b85VarC2 = de0.c(nb0Var, false);
                        int iHashCode5 = Long.hashCode(b33Var6.U);
                        sb6 sb6VarM5 = b33Var6.m();
                        ll5 ll5VarB7 = bi1.B(b33Var6, ll5VarY);
                        b33Var6.e0();
                        if (b33Var6.T) {
                            b33Var6.n0();
                        } else {
                            b33Var6.l(do3Var);
                        }
                        nl8.B(b33Var6, ne1Var5, b85VarC2);
                        nl8.B(b33Var6, ne1Var6, sb6VarM5);
                        fo0.t(iHashCode5, b33Var6, ne1Var3, b33Var6);
                        ne1 ne1Var11 = ne1Var4;
                        nl8.B(b33Var6, ne1Var11, ll5VarB7);
                        hl3 hl3Var = tq1.e;
                        e86 e86Var = di3.a;
                        b33Var3 = b33Var6;
                        ne1 ne1Var12 = ne1Var3;
                        au4Var2 = au4Var;
                        fi3.a(wl1.f(hl3Var, "close"), strI, l68.m(il5Var3, 16.0f), k76Var3.e, b33Var3, 384, 0);
                        b33Var3.q(true);
                        d6.j(b33Var3, l68.o(il5Var3, 8.0f));
                        objP2 = b33Var3.P();
                        if (objP2 == zh0Var3) {
                            objP2 = fo0.h(b33Var3);
                        }
                        aq5 aq5Var2 = (aq5) objP2;
                        String strI2 = un9.i(R.string.live_suggestion_add, b33Var3);
                        Configuration configuration = (Configuration) b33Var3.k(ch.a);
                        float f3 = configuration.screenWidthDp;
                        f2 = configuration.fontScale;
                        if (f2 < 0.5f) {
                            f2 = 0.5f;
                        }
                        z6 = f3 / f2 >= 330.0f;
                        ll5 ll5VarH2 = bi1.h(rr5.B(k02.N(!z6 ? l68.m(il5Var3, 34.0f) : l68.h(il5Var3, 34.0f), aq5Var2, 0.0f, 0.0f, b33Var3, 48, 6), fk7Var), k76Var3.h, bf3Var);
                        zi7 zi7Var3 = new zi7(0);
                        z7 = (i6 != 4 || ((i5 & 8) != 0 && b33Var3.i(au4Var2))) | ((i5 & 896) != 256);
                        objP3 = b33Var3.P();
                        if (!z7 || objP3 == zh0Var3) {
                            h13Var3 = h13Var;
                            b = 2;
                            objP3 = new f13() { // from class: gu4
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b22 = b;
                                    dj9 dj9Var = dj9.a;
                                    au4 au4Var4 = au4Var2;
                                    h13 h13Var4 = h13Var3;
                                    switch (b22) {
                                        case 0:
                                            h13Var4.b(au4Var4);
                                            break;
                                        case 1:
                                            h13Var4.b(au4Var4);
                                            break;
                                        default:
                                            h13Var4.b(au4Var4);
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            b33Var3.k0(objP3);
                        } else {
                            h13Var3 = h13Var;
                            b = 2;
                        }
                        ll5 ll5VarC = eh9.Y(ll5VarH2, aq5Var2, null, false, strI2, zi7Var3, (f13) objP3, 4).c(!z6 ? il5Var3 : rr5.h0(il5Var3, 14.0f, 0.0f, b));
                        b85 b85VarC3 = de0.c(nb0Var, false);
                        int iHashCode6 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM6 = b33Var3.m();
                        ll5 ll5VarB8 = bi1.B(b33Var3, ll5VarC);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.n0();
                        } else {
                            b33Var3.l(do3Var);
                        }
                        nl8.B(b33Var3, ne1Var5, b85VarC3);
                        nl8.B(b33Var3, ne1Var6, sb6VarM6);
                        fo0.t(iHashCode6, b33Var3, ne1Var12, b33Var3);
                        nl8.B(b33Var3, ne1Var11, ll5VarB8);
                        if (z6) {
                            b33Var3.b0(-481512156);
                            z69.b(strI2, null, k76Var3.j, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).k, b33Var3, 0, 24576, 114682);
                            b33 b33Var8 = b33Var3;
                            z8 = false;
                            b33Var8.q(false);
                            b33Var4 = b33Var8;
                        } else {
                            b33Var3.b0(-481630979);
                            fi3.a(di3.a("add", new qy(null, (byte) 0)), strI2, l68.m(il5Var3, 18.0f), k76Var3.j, b33Var3, 384, 0);
                            b33 b33Var9 = b33Var3;
                            b33Var9.q(false);
                            z8 = false;
                            b33Var4 = b33Var9;
                        }
                        b33Var4.q(true);
                        b33Var4.q(z8);
                        b33Var2 = b33Var4;
                    } else {
                        au4Var3 = au4Var;
                    }
                    z4 = false;
                    z5 = z13 | z4;
                    objP = b33Var6.P();
                    if (z5) {
                        zi7Var = zi7Var2;
                        final byte b22 = 1;
                        objP = new f13() { // from class: gu4
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b222 = b22;
                                dj9 dj9Var = dj9.a;
                                au4 au4Var4 = au4Var3;
                                h13 h13Var4 = h13Var2;
                                switch (b222) {
                                    case 0:
                                        h13Var4.b(au4Var4);
                                        break;
                                    case 1:
                                        h13Var4.b(au4Var4);
                                        break;
                                    default:
                                        h13Var4.b(au4Var4);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var6.k0(objP);
                        ll5 ll5VarY2 = eh9.Y(ll5VarB6, aq5Var, null, false, strI, zi7Var, (f13) objP, 4);
                        nb0 nb0Var2 = t.n0;
                        b85 b85VarC22 = de0.c(nb0Var2, false);
                        int iHashCode52 = Long.hashCode(b33Var6.U);
                        sb6 sb6VarM52 = b33Var6.m();
                        ll5 ll5VarB72 = bi1.B(b33Var6, ll5VarY2);
                        b33Var6.e0();
                        if (b33Var6.T) {
                        }
                        nl8.B(b33Var6, ne1Var5, b85VarC22);
                        nl8.B(b33Var6, ne1Var6, sb6VarM52);
                        fo0.t(iHashCode52, b33Var6, ne1Var3, b33Var6);
                        ne1 ne1Var112 = ne1Var4;
                        nl8.B(b33Var6, ne1Var112, ll5VarB72);
                        hl3 hl3Var2 = tq1.e;
                        e86 e86Var2 = di3.a;
                        b33Var3 = b33Var6;
                        ne1 ne1Var122 = ne1Var3;
                        au4Var2 = au4Var;
                        fi3.a(wl1.f(hl3Var2, "close"), strI, l68.m(il5Var3, 16.0f), k76Var3.e, b33Var3, 384, 0);
                        b33Var3.q(true);
                        d6.j(b33Var3, l68.o(il5Var3, 8.0f));
                        objP2 = b33Var3.P();
                        if (objP2 == zh0Var3) {
                        }
                        aq5 aq5Var22 = (aq5) objP2;
                        String strI22 = un9.i(R.string.live_suggestion_add, b33Var3);
                        Configuration configuration2 = (Configuration) b33Var3.k(ch.a);
                        float f32 = configuration2.screenWidthDp;
                        f2 = configuration2.fontScale;
                        if (f2 < 0.5f) {
                        }
                        if (f32 / f2 >= 330.0f) {
                        }
                        ll5 ll5VarH22 = bi1.h(rr5.B(k02.N(!z6 ? l68.m(il5Var3, 34.0f) : l68.h(il5Var3, 34.0f), aq5Var22, 0.0f, 0.0f, b33Var3, 48, 6), fk7Var), k76Var3.h, bf3Var);
                        zi7 zi7Var32 = new zi7(0);
                        if ((i5 & 896) != 256) {
                        }
                        if (i6 != 4) {
                            z7 = (i6 != 4 || ((i5 & 8) != 0 && b33Var3.i(au4Var2))) | ((i5 & 896) != 256);
                            objP3 = b33Var3.P();
                            if (z7) {
                                h13Var3 = h13Var;
                                b = 2;
                                objP3 = new f13() { // from class: gu4
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b222 = b;
                                        dj9 dj9Var = dj9.a;
                                        au4 au4Var4 = au4Var2;
                                        h13 h13Var4 = h13Var3;
                                        switch (b222) {
                                            case 0:
                                                h13Var4.b(au4Var4);
                                                break;
                                            case 1:
                                                h13Var4.b(au4Var4);
                                                break;
                                            default:
                                                h13Var4.b(au4Var4);
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var3.k0(objP3);
                                ll5 ll5VarC2 = eh9.Y(ll5VarH22, aq5Var22, null, false, strI22, zi7Var32, (f13) objP3, 4).c(!z6 ? il5Var3 : rr5.h0(il5Var3, 14.0f, 0.0f, b));
                                b85 b85VarC32 = de0.c(nb0Var2, false);
                                int iHashCode62 = Long.hashCode(b33Var3.U);
                                sb6 sb6VarM62 = b33Var3.m();
                                ll5 ll5VarB82 = bi1.B(b33Var3, ll5VarC2);
                                b33Var3.e0();
                                if (b33Var3.T) {
                                }
                                nl8.B(b33Var3, ne1Var5, b85VarC32);
                                nl8.B(b33Var3, ne1Var6, sb6VarM62);
                                fo0.t(iHashCode62, b33Var3, ne1Var122, b33Var3);
                                nl8.B(b33Var3, ne1Var112, ll5VarB82);
                                if (z6) {
                                }
                                b33Var4.q(true);
                                b33Var4.q(z8);
                                b33Var2 = b33Var4;
                            }
                        }
                    }
                } else {
                    au4Var3 = au4Var;
                }
                z4 = true;
                z5 = z13 | z4;
                objP = b33Var6.P();
                if (z5) {
                }
            } else {
                h13Var3 = h13Var;
                au4Var2 = au4Var;
                b33Var6.b0(2102843165);
                b33 b33Var10 = b33Var6;
                z69.b(un9.i(R.string.live_usulan_pending, b33Var6), rr5.j0(il5Var3, 0.0f, 0.0f, f, 0.0f, 11), k76Var3.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var6.k(rb2Var)).e, b33Var10, 48, 0, 131064);
                b33 b33Var11 = b33Var10;
                b33Var11.q(false);
                b33Var2 = b33Var11;
            }
            b33Var2.q(true);
            b33Var = b33Var2;
        } else {
            au4Var2 = au4Var;
            h13Var3 = h13Var;
            b33Var5.V();
            b33Var = b33Var5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11((Object) au4Var2, z, (Object) h13Var3, (Object) h13Var2, i, (byte) 6);
        }
    }

    public static final void g(boolean z, String str, h13 h13Var, h13 h13Var2, f13 f13Var, lf1 lf1Var, int i) {
        h13Var.getClass();
        h13Var2.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1216708849);
        int i2 = i | (b33Var.h(z) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.i(h13Var2) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            w02.d(f13Var, false, false, false, 0.0f, 0.0f, false, rw.Y(-1497391463, new rb1(i(str, (List) m52.n(gs4.n, b33Var).getValue(), z), z, h13Var, h13Var2, (byte) 3), b33Var), b33Var, 12582918, 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60(z, str, h13Var, h13Var2, f13Var, i);
        }
    }

    public static final hl3 h() {
        return (hl3) a.getValue();
    }

    public static final List i(String str, List list, boolean z) {
        list.getClass();
        if (z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            au4 au4Var = (au4) obj;
            if (str != null && tt3.o0(au4Var.c.a, str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
