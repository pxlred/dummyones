package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class hl8 {
    public static volatile n85 a;
    public static volatile u52 b;
    public static hl3 c;
    public static hl3 d;

    public static final void a(ob6 ob6Var, ArrayList arrayList, int i, h13 h13Var, h13 h13Var2, lf1 lf1Var, int i2) {
        ob6 ob6Var2;
        final h13 h13Var3;
        zq5 zq5Var;
        ArrayList arrayList2 = arrayList;
        final int i3 = i;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1378222517);
        int i4 = i2 | (b33Var.e(ob6Var.ordinal()) ? 4 : 2) | (b33Var.g(arrayList2) ? 32 : 16) | (b33Var.e(i3) ? 256 : 128);
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            vm vmVarB = wm.b(((Boolean) zq5Var2.getValue()).booleanValue() ? 180.0f : 0.0f, rw.h0(400, 0, null, 6), "periodArrow", b33Var, 3120, 20);
            List listZ = r55.Z(Integer.valueOf(R.string.you_mode_continuous), Integer.valueOf(R.string.you_mode_weeks), Integer.valueOf(R.string.you_mode_months), Integer.valueOf(R.string.you_mode_years));
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(st3.G(l68.f(il5Var, 1.0f), st3.E(b33Var), true, false), 12.0f, 0.0f, 8.0f, 0.0f, 10);
            mb0 mb0Var = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            ll5 ll5VarH = l68.h(il5Var, 48.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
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
            ll5 ll5VarB3 = rr5.B(l68.h(il5Var, 32.0f), hk7.a(50));
            rb2 rb2Var = i89.a;
            ll5 ll5VarH2 = bi1.h(ll5VarB3, ((k76) b33Var.k(rb2Var)).c, oz.z);
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = new y68(zq5Var2, (byte) 21);
                b33Var.k0(objP2);
            }
            ll5 ll5VarJ02 = rr5.j0(eh9.Z(ll5VarH2, false, null, null, (f13) objP2, 15), 16.0f, 0.0f, 10.0f, 0.0f, 10);
            el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarJ02);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            z69.b(un9.i(((Number) listZ.get(ob6Var.ordinal())).intValue(), b33Var), null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).l, b33Var, 0, 24576, 114682);
            d6.j(b33Var, l68.o(il5Var, 4.0f));
            hl3 hl3Var = tq1.d;
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(hl3Var, "chevron_down");
            long j = ((k76) b33Var.k(rb2Var)).f;
            ll5 ll5VarM = l68.m(il5Var, 18.0f);
            boolean zG = b33Var.g(vmVarB);
            Object objP3 = b33Var.P();
            if (zG || objP3 == obj) {
                objP3 = new lq(vmVarB, (byte) 23);
                b33Var.k0(objP3);
            }
            fi3.a(hl3VarF, null, yd5.C(ll5VarM, (h13) objP3), j, b33Var, 48, 0);
            b33Var.q(true);
            boolean zBooleanValue = ((Boolean) zq5Var2.getValue()).booleanValue();
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                zq5Var = zq5Var2;
                objP4 = new y68(zq5Var, (byte) 22);
                b33Var.k0(objP4);
            } else {
                zq5Var = zq5Var2;
            }
            ob6Var2 = ob6Var;
            gf8.E(zBooleanValue, (f13) objP4, null, rw.Y(578154987, new zk8(listZ, h13Var, ob6Var2, zq5Var, (byte) 0), b33Var), b33Var, 3120);
            b33Var.q(true);
            arrayList2 = arrayList;
            g76 g76Var = new g76(ob6Var2, arrayList2);
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = new hg8((byte) 7);
                b33Var.k0(objP5);
            }
            i3 = i;
            h13Var3 = h13Var2;
            y76.b(g76Var, null, (h13) objP5, null, "periodChips", null, rw.Y(-1731353908, new y13() { // from class: al8
                @Override // defpackage.y13
                public final Object j(Object obj2, Object obj3, Object obj4, Object obj5) {
                    g76 g76Var2 = (g76) obj3;
                    lf1 lf1Var2 = (lf1) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    ((in) obj2).getClass();
                    g76Var2.getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= (iIntValue & 64) == 0 ? ((b33) lf1Var2).g(g76Var2) : ((b33) lf1Var2).i(g76Var2) ? 32 : 16;
                    }
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                        List list = (List) g76Var2.Y;
                        el7 el7VarA3 = cl7.a(rw.c, t.t0, b33Var2, 48);
                        int iHashCode4 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM4 = b33Var2.m();
                        il5 il5Var2 = il5.b;
                        ll5 ll5VarB5 = bi1.B(b33Var2, il5Var2);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(p74.W0);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, t.O0, el7VarA3);
                        nl8.B(b33Var2, t.N0, sb6VarM4);
                        nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode4));
                        nl8.y(b33Var2);
                        nl8.B(b33Var2, t.M0, ll5VarB5);
                        b33Var2.b0(-684079000);
                        int i5 = 0;
                        for (Object obj6 : list) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                r55.l0();
                                throw null;
                            }
                            String str = (String) obj6;
                            d6.j(b33Var2, l68.o(il5Var2, 8.0f));
                            boolean z2 = i5 == i3;
                            h13 h13Var4 = h13Var3;
                            boolean zG2 = b33Var2.g(h13Var4) | b33Var2.e(i5);
                            Object objP6 = b33Var2.P();
                            if (zG2 || objP6 == kf1.a) {
                                objP6 = new an3(h13Var4, i5, (byte) 4);
                                b33Var2.k0(objP6);
                            }
                            gf8.B(str, z2, null, (f13) objP6, b33Var2, 0);
                            i5 = i6;
                        }
                        b33Var2.q(false);
                        b33Var2.q(true);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 1597824, 42);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            ob6Var2 = ob6Var;
            h13Var3 = h13Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1(ob6Var2, arrayList2, i3, h13Var, h13Var3, i2, (byte) 9);
        }
    }

    public static final void b(String str, xb8 xb8Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(74836819);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.g(xb8Var) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            ll5 ll5VarB = rr5.B(l68.f(il5.b, 1.0f), hk7.b(10.0f));
            rb2 rb2Var = i89.a;
            ll5 ll5VarF0 = rr5.f0(eh9.Z(bi1.h(ll5VarB, ((k76) b33Var2.k(rb2Var)).c, oz.z), false, null, null, f13Var, 15), 10.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarF0);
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
            nl8.B(b33Var2, t.M0, ll5VarB2);
            rb2 rb2Var2 = i89.b;
            z69.b(str, null, ((k76) b33Var2.k(rb2Var)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var2)).f, b33Var2, i2 & 14, 0, 131066);
            String strH = xb8Var != null ? xb8Var.b : null;
            if (strH == null) {
                strH = um2.h(b33Var2, 1862107077, R.string.you_choose_song, b33Var2, false);
            } else {
                b33Var2.b0(1862106612);
                b33Var2.q(false);
            }
            z69.b(strH, null, ((k76) b33Var2.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(rb2Var2)).c, b33Var2, 0, 24960, 110586);
            b33Var = b33Var2;
            if (xb8Var != null) {
                b33Var.b0(1890906547);
                long j = xb8Var.n / 1000;
                if (j < 0) {
                    j = 0;
                }
                z69.b(String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / 3600), Long.valueOf((j % 3600) / 60), Long.valueOf(j % 60)}, 3)), null, ((k76) b33Var.k(rb2Var)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).e, b33Var, 0, 0, 131066);
                b33Var = b33Var;
            } else {
                b33Var.b0(1890985349);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 4, i, str, xb8Var, f13Var);
        }
    }

    public static final void c(final String str, final String str2, final String str3, final float f, boolean z, boolean z2, final f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        final boolean z5;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1483301340);
        int i5 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.g(str3) ? 256 : 128) | (b33Var.d(f) ? 2048 : 1024);
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 = i5 | 24576;
            z3 = z;
        } else {
            z3 = z;
            i3 = i5 | (b33Var.h(z3) ? 16384 : 8192);
        }
        int i7 = i2 & 32;
        if (i7 != 0) {
            i4 = i3 | 196608;
            z4 = z2;
        } else {
            z4 = z2;
            i4 = i3 | (b33Var.h(z4) ? 131072 : 65536);
        }
        int i8 = i4 | (b33Var.i(f13Var) ? 1048576 : 524288) | (b33Var.i(f13Var2) ? 8388608 : 4194304);
        byte b2 = 1;
        if (b33Var.S(i8 & 1, (4793491 & i8) != 4793490)) {
            if (i6 != 0) {
                z3 = false;
            }
            boolean z6 = i7 != 0 ? false : z4;
            gf8.F(str, str2, null, new d72(f), 0.0f, 0.0f, null, rw.Y(1831972379, new ac1(str3, z3, z6, b2), b33Var), f13Var2, f13Var, b33Var, (i8 & 14) | 12582912 | (i8 & 112) | (i8 & 7168) | ((i8 << 3) & 234881024) | ((i8 << 9) & 1879048192), 116);
            z5 = z6;
        } else {
            b33Var.V();
            z5 = z4;
        }
        final boolean z7 = z3;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, str2, str3, f, z7, z5, f13Var, f13Var2, i, i2) { // from class: bl8
                public final /* synthetic */ String X;
                public final /* synthetic */ String Y;
                public final /* synthetic */ String Z;
                public final /* synthetic */ float h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ f13 k0;
                public final /* synthetic */ f13 l0;
                public final /* synthetic */ byte m0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.m0 = i2;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    hl8.c(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0, this.m0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void d(f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1361531268);
        int i2 = i | (b33Var2.i(f13Var) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(t32.Q(rr5.g0(l68.f(il5Var, 1.0f), 16.0f, 8.0f), aq5Var, 0.97f, b33Var2, 438), hk7.b(16.0f));
            rb2 rb2Var = i89.a;
            b33Var = b33Var2;
            ll5 ll5VarG0 = rr5.g0(t32.P(bi1.h(ll5VarB, ((k76) b33Var2.k(rb2Var)).b, oz.z), aq5Var, null, false, null, f13Var, b33Var2, ((i2 << 18) & 3670016) | 48, 30), 16.0f, 14.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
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
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            ll5 ll5VarM = l68.m(il5Var, 32.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarM);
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
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "trending_up"), null, l68.m(il5Var, 22.0f), ((k76) b33Var.k(rb2Var)).e, b33Var, 432, 0);
            b33Var.q(true);
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            String strJ = un9.j(R.string.you_your_recap, new Object[]{Integer.valueOf(LocalDate.now().getYear())}, b33Var);
            rb2 rb2Var2 = i89.b;
            z69.b(strJ, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(rb2Var2)).c, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, hk8.m(0L, Float.NaN), null, 0, 16646139), b33Var, 0, 24576, 114682);
            z69.b(un9.i(R.string.you_recap_hint, b33Var), null, ((k76) b33Var.k(rb2Var)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(rb2Var2)).e, 0L, 0L, null, null, null, null, 0L, null, 0, hk8.m(0L, Float.NaN), null, 0, 16646143), b33Var, 0, 24576, 114682);
            b33Var.q(true);
            fi3.a(um2.d(yd5.y(), "arrow_forward"), null, l68.m(il5Var, 20.0f), ((k76) b33Var.k(rb2Var)).f, b33Var, 432, 0);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i, (byte) 14);
        }
    }

    public static final void e(wp7 wp7Var, f13 f13Var, h13 h13Var, lf1 lf1Var, int i) {
        h13 h13Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1895393397);
        byte b2 = 2;
        int i2 = i | (b33Var.i(wp7Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N("");
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            String str = (String) zq5Var.getValue();
            boolean z = (i2 & 14) == 4 || b33Var.i(wp7Var);
            Object objP2 = b33Var.P();
            if (z || objP2 == zh0Var) {
                objP2 = new ji6((Object) wp7Var, (Object) zq5Var, (ek1) null, (byte) 11);
                b33Var.k0(objP2);
            }
            zq5 zq5VarP = i52.P(ge2.X, str, (v13) objP2, b33Var, 6);
            String strI = un9.i(R.string.you_choose_song, b33Var);
            String strI2 = un9.i(R.string.you_close, b33Var);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new zg8((byte) 5);
                b33Var.k0(objP3);
            }
            h13Var2 = h13Var;
            s22.a(strI, null, r55.Y(new d22(strI2, false, false, (f13) objP3, 62)), f13Var, null, false, rw.Y(-2108533422, new z38(zq5VarP, h13Var2, zq5Var, b2), b33Var), b33Var, 1575984, 48);
        } else {
            h13Var2 = h13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 3, i, wp7Var, f13Var, h13Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(wp7 wp7Var, lf1 lf1Var, int i) {
        b33 b33Var;
        th6 th6Var;
        ArrayList arrayList;
        th6 th6Var2;
        Object obj;
        mb6 mb6Var;
        Object cjVar;
        List list;
        ge2 ge2Var;
        ek1 ek1Var;
        zq5 zq5Var;
        zq5 zq5Var2;
        mb6 mb6Var2;
        bq bqVar;
        zq5 zq5Var3;
        Object j67Var;
        Iterator it;
        bq bqVar2;
        d67 d67Var;
        int i2;
        int i3;
        zq5 zq5Var4;
        Iterator it2;
        r02 r02Var;
        String str;
        boolean z;
        final wp7 wp7Var2 = wp7Var;
        th6 th6Var3 = wp7Var2.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1367103992);
        int i4 = i | (b33Var2.i(wp7Var2) ? 4 : 2);
        if (b33Var2.S(i4 & 1, (i4 & 3) != 2)) {
            bq bqVar3 = wp7Var2.a;
            final Context context = (Context) b33Var2.k(ch.b);
            boolean zI = b33Var2.i(bqVar3);
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            ek1 ek1Var2 = null;
            if (zI || objP == obj2) {
                objP = new d48(bqVar3, ek1Var2, (byte) 7);
                b33Var2.k0(objP);
            }
            dj9 dj9Var = dj9.a;
            mj7.W(b33Var2, (v13) objP, dj9Var);
            final zq5 zq5VarN = m52.n(cn8.c, b33Var2);
            Object objP2 = b33Var2.P();
            ob6 ob6Var = ob6.X;
            if (objP2 == obj2) {
                objP2 = n62.N(ob6Var);
                b33Var2.k0(objP2);
            }
            final zq5 zq5Var5 = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj2) {
                objP3 = n62.N(0);
                b33Var2.k0(objP3);
            }
            final zq5 zq5Var6 = (zq5) objP3;
            boolean zI2 = b33Var2.i(bqVar3);
            Object objP4 = b33Var2.P();
            if (zI2 || objP4 == obj2) {
                objP4 = new ys5((Object) bqVar3, ek1Var2, (byte) 28);
                b33Var2.k0(objP4);
            }
            zq5 zq5VarO = i52.O(b33Var2, (v13) objP4, null);
            boolean zE = b33Var2.e(((ob6) zq5Var5.getValue()).ordinal()) | b33Var2.g((Long) zq5VarO.getValue());
            Object objP5 = b33Var2.P();
            ge2 ge2Var2 = ge2.X;
            if (zE || objP5 == obj2) {
                ob6 ob6Var2 = (ob6) zq5Var5.getValue();
                Long l = (Long) zq5VarO.getValue();
                context.getClass();
                ob6Var2.getClass();
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                zoneIdSystemDefault.getClass();
                ZonedDateTime zonedDateTimeNow = ZonedDateTime.now(zoneIdSystemDefault);
                zonedDateTimeNow.getClass();
                r46 r46Var = new r46((byte) 15);
                if (ob6Var2 == ob6Var) {
                    String string = context.getString(R.string.you_span_week);
                    string.getClass();
                    ZonedDateTime zonedDateTimeMinusWeeks = zonedDateTimeNow.minusWeeks(1L);
                    zonedDateTimeMinusWeeks.getClass();
                    mb6 mb6Var3 = new mb6(((Number) r46Var.b(zonedDateTimeMinusWeeks)).longValue(), Long.MAX_VALUE, string);
                    String string2 = context.getString(R.string.you_span_month);
                    string2.getClass();
                    ZonedDateTime zonedDateTimeMinusMonths = zonedDateTimeNow.minusMonths(1L);
                    zonedDateTimeMinusMonths.getClass();
                    mb6 mb6Var4 = new mb6(((Number) r46Var.b(zonedDateTimeMinusMonths)).longValue(), Long.MAX_VALUE, string2);
                    String string3 = context.getString(R.string.you_span_3m);
                    string3.getClass();
                    ZonedDateTime zonedDateTimeMinusMonths2 = zonedDateTimeNow.minusMonths(3L);
                    zonedDateTimeMinusMonths2.getClass();
                    mb6 mb6Var5 = new mb6(((Number) r46Var.b(zonedDateTimeMinusMonths2)).longValue(), Long.MAX_VALUE, string3);
                    String string4 = context.getString(R.string.you_span_6m);
                    string4.getClass();
                    ZonedDateTime zonedDateTimeMinusMonths3 = zonedDateTimeNow.minusMonths(6L);
                    zonedDateTimeMinusMonths3.getClass();
                    mb6 mb6Var6 = new mb6(((Number) r46Var.b(zonedDateTimeMinusMonths3)).longValue(), Long.MAX_VALUE, string4);
                    String string5 = context.getString(R.string.you_span_year);
                    string5.getClass();
                    ZonedDateTime zonedDateTimeMinusYears = zonedDateTimeNow.minusYears(1L);
                    zonedDateTimeMinusYears.getClass();
                    mb6 mb6Var7 = new mb6(((Number) r46Var.b(zonedDateTimeMinusYears)).longValue(), Long.MAX_VALUE, string5);
                    String string6 = context.getString(R.string.you_span_all);
                    string6.getClass();
                    th6Var = th6Var3;
                    arrayList = r55.Z(mb6Var3, mb6Var4, mb6Var5, mb6Var6, mb6Var7, new mb6(0L, Long.MAX_VALUE, string6));
                } else if (l != null) {
                    long jLongValue = l.longValue();
                    Locale locale = Locale.getDefault();
                    LocalDate localDate = zonedDateTimeNow.toLocalDate();
                    arrayList = new ArrayList();
                    int iOrdinal = ob6Var2.ordinal();
                    if (iOrdinal == 0) {
                        th6Var = th6Var3;
                    } else if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            LocalDate localDateWithDayOfMonth = localDate.withDayOfMonth(1);
                            long j = Long.MAX_VALUE;
                            while (j > jLongValue && arrayList.size() < 600) {
                                localDateWithDayOfMonth.getClass();
                                ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
                                zoneIdSystemDefault2.getClass();
                                long epochMilli = localDateWithDayOfMonth.atStartOfDay(zoneIdSystemDefault2).toInstant().toEpochMilli();
                                String displayName = localDateWithDayOfMonth.getMonth().getDisplayName(TextStyle.FULL_STANDALONE, locale);
                                displayName.getClass();
                                if (displayName.length() > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    th6Var2 = th6Var3;
                                    char cCharAt = displayName.charAt(0);
                                    locale.getClass();
                                    sb.append((Object) y76.V(cCharAt, locale));
                                    sb.append(displayName.substring(1));
                                    displayName = sb.toString();
                                } else {
                                    th6Var2 = th6Var3;
                                }
                                if (localDateWithDayOfMonth.getYear() != localDate.getYear()) {
                                    displayName = displayName + " " + localDateWithDayOfMonth.getYear();
                                }
                                arrayList.add(new mb6(epochMilli, j, displayName));
                                localDateWithDayOfMonth = localDateWithDayOfMonth.minusMonths(1L);
                                j = epochMilli;
                                th6Var3 = th6Var2;
                            }
                        } else {
                            if (iOrdinal != 3) {
                                k91.d();
                                return;
                            }
                            LocalDate localDateOf = LocalDate.of(localDate.getYear(), 1, 1);
                            long j2 = Long.MAX_VALUE;
                            while (j2 > jLongValue && arrayList.size() < 600) {
                                localDateOf.getClass();
                                ZoneId zoneIdSystemDefault3 = ZoneId.systemDefault();
                                zoneIdSystemDefault3.getClass();
                                long epochMilli2 = localDateOf.atStartOfDay(zoneIdSystemDefault3).toInstant().toEpochMilli();
                                arrayList.add(new mb6(epochMilli2, j2, String.valueOf(localDateOf.getYear())));
                                localDateOf = localDateOf.minusYears(1L);
                                j2 = epochMilli2;
                            }
                        }
                        th6Var = th6Var3;
                    } else {
                        th6Var = th6Var3;
                        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("d MMM", locale);
                        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern("d MMM yyyy", locale);
                        LocalDate localDateMinusDays = localDate.minusDays(6L);
                        long j3 = Long.MAX_VALUE;
                        while (j3 > jLongValue && arrayList.size() < 600) {
                            localDateMinusDays.getClass();
                            ZoneId zoneIdSystemDefault4 = ZoneId.systemDefault();
                            zoneIdSystemDefault4.getClass();
                            long epochMilli3 = localDateMinusDays.atStartOfDay(zoneIdSystemDefault4).toInstant().toEpochMilli();
                            LocalDate localDatePlusDays = localDateMinusDays.plusDays(6L);
                            DateTimeFormatter dateTimeFormatter = dateTimeFormatterOfPattern;
                            arrayList.add(new mb6(epochMilli3, j3, um2.j(localDateMinusDays.format(localDateMinusDays.getYear() == localDatePlusDays.getYear() ? dateTimeFormatter : dateTimeFormatterOfPattern2), " - ", localDatePlusDays.format(localDatePlusDays.getYear() == localDate.getYear() ? dateTimeFormatterOfPattern : dateTimeFormatterOfPattern2))));
                            localDateMinusDays = localDateMinusDays.minusDays(7L);
                            dateTimeFormatterOfPattern = dateTimeFormatter;
                            j3 = epochMilli3;
                        }
                    }
                } else {
                    th6Var = th6Var3;
                    arrayList = ge2Var2;
                }
                b33Var2.k0(arrayList);
                obj = arrayList;
            } else {
                th6Var = th6Var3;
                obj = objP5;
            }
            List list2 = (List) obj;
            mb6 mb6Var8 = (mb6) i81.M0(((Number) zq5Var6.getValue()).intValue(), list2);
            if (mb6Var8 == null) {
                mb6Var8 = (mb6) i81.L0(list2);
            }
            mb6 mb6Var9 = mb6Var8;
            pj8 pj8VarV1 = bqVar3.e.v1(ij1.d, b33Var2, 0);
            Long lValueOf = mb6Var9 != null ? Long.valueOf(mb6Var9.b) : null;
            Long lValueOf2 = mb6Var9 != null ? Long.valueOf(mb6Var9.c) : null;
            Boolean bool = (Boolean) pj8VarV1.getValue();
            bool.getClass();
            boolean zG = b33Var2.g(mb6Var9) | b33Var2.i(bqVar3) | b33Var2.g(pj8VarV1);
            Object objP6 = b33Var2.P();
            if (zG || objP6 == obj2) {
                mb6Var = mb6Var9;
                list = list2;
                ge2Var = ge2Var2;
                ek1Var = null;
                cjVar = new cj(mb6Var, bqVar3, pj8VarV1, ek1Var, (byte) 24);
                b33Var2.k0(cjVar);
            } else {
                mb6Var = mb6Var9;
                cjVar = objP6;
                list = list2;
                ge2Var = ge2Var2;
                ek1Var = null;
            }
            v13 v13Var = (v13) cjVar;
            Object objP7 = b33Var2.P();
            if (objP7 == obj2) {
                objP7 = n62.N(ek1Var);
                b33Var2.k0(objP7);
            }
            zq5 zq5Var7 = (zq5) objP7;
            boolean zI3 = b33Var2.i(v13Var);
            Object objP8 = b33Var2.P();
            if (zI3 || objP8 == obj2) {
                objP8 = new p98(v13Var, zq5Var7, ek1Var, (byte) 3);
                b33Var2.k0(objP8);
            }
            mj7.Y(lValueOf, lValueOf2, bool, (v13) objP8, b33Var2);
            Object objP9 = b33Var2.P();
            if (objP9 == obj2) {
                objP9 = n62.N(le2.X);
                b33Var2.k0(objP9);
            }
            zq5 zq5Var8 = (zq5) objP9;
            Object objP10 = b33Var2.P();
            if (objP10 == obj2) {
                objP10 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP10);
            }
            final zq5 zq5Var9 = (zq5) objP10;
            Object objP11 = b33Var2.P();
            if (objP11 == obj2) {
                objP11 = n62.N("");
                b33Var2.k0(objP11);
            }
            final zq5 zq5Var10 = (zq5) objP11;
            Object objP12 = b33Var2.P();
            if (objP12 == obj2) {
                objP12 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP12);
            }
            zq5 zq5Var11 = (zq5) objP12;
            boolean zG2 = b33Var2.g((j67) zq5Var7.getValue()) | b33Var2.g((Set) zq5Var8.getValue());
            Object objP13 = b33Var2.P();
            if (zG2 || objP13 == obj2) {
                j67 j67Var2 = (j67) zq5Var7.getValue();
                if (j67Var2 != null) {
                    Set set = (Set) zq5Var8.getValue();
                    set.getClass();
                    if (set.isEmpty()) {
                        zq5Var = zq5Var8;
                        zq5Var2 = zq5Var11;
                        j67Var = j67Var2;
                        mb6Var2 = mb6Var;
                        bqVar = bqVar3;
                        zq5Var3 = zq5Var7;
                    } else {
                        List list3 = j67Var2.a;
                        zq5Var = zq5Var8;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            zq5 zq5Var12 = zq5Var11;
                            Object next = it3.next();
                            mb6 mb6Var10 = mb6Var;
                            ArrayList arrayList3 = ((f67) next).d;
                            if (arrayList3.isEmpty()) {
                                zq5Var4 = zq5Var7;
                                it2 = it3;
                            } else {
                                zq5Var4 = zq5Var7;
                                int size = arrayList3.size();
                                it2 = it3;
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size) {
                                        Object obj3 = arrayList3.get(i5);
                                        i5++;
                                        ArrayList arrayList4 = arrayList3;
                                        if (set.contains((String) obj3)) {
                                            arrayList2.add(next);
                                            break;
                                        }
                                        arrayList3 = arrayList4;
                                    }
                                }
                            }
                            it3 = it2;
                            zq5Var11 = zq5Var12;
                            mb6Var = mb6Var10;
                            zq5Var7 = zq5Var4;
                        }
                        zq5Var2 = zq5Var11;
                        mb6Var2 = mb6Var;
                        zq5Var3 = zq5Var7;
                        HashMap map = new HashMap();
                        int size2 = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj4 = arrayList2.get(i6);
                            i6++;
                            f67 f67Var = (f67) obj4;
                            ArrayList arrayList5 = arrayList2;
                            String str2 = f67Var.e;
                            if (str2 == null) {
                                arrayList2 = arrayList5;
                            } else {
                                Object obj5 = map.get(str2);
                                if (obj5 == null) {
                                    i2 = size2;
                                    i3 = i6;
                                    long[] jArr = new long[2];
                                    map.put(str2, jArr);
                                    obj5 = jArr;
                                } else {
                                    i2 = size2;
                                    i3 = i6;
                                }
                                long[] jArr2 = (long[]) obj5;
                                jArr2[0] = jArr2[0] + f67Var.b;
                                jArr2[1] = jArr2[1] + f67Var.c;
                                bqVar3 = bqVar3;
                                i6 = i3;
                                arrayList2 = arrayList5;
                                size2 = i2;
                            }
                        }
                        ArrayList arrayList6 = arrayList2;
                        bq bqVar4 = bqVar3;
                        List list4 = j67Var2.c;
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it4 = list4.iterator();
                        while (it4.hasNext()) {
                            d67 d67Var2 = (d67) it4.next();
                            long[] jArr3 = (long[]) map.get(d67Var2.a);
                            if (jArr3 != null) {
                                it = it4;
                                bqVar2 = bqVar4;
                                d67Var = new d67((int) jArr3[0], jArr3[1], d67Var2.a, d67Var2.b, d67Var2.c, d67Var2.d);
                            } else {
                                it = it4;
                                bqVar2 = bqVar4;
                                d67Var = null;
                            }
                            if (d67Var != null) {
                                arrayList7.add(d67Var);
                            }
                            it4 = it;
                            bqVar4 = bqVar2;
                        }
                        bqVar = bqVar4;
                        List listK1 = i81.k1(arrayList7, new sg5((byte) 18));
                        List list5 = j67Var2.b;
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj6 : list5) {
                            if (set.contains(((e67) obj6).a)) {
                                arrayList8.add(obj6);
                            }
                        }
                        j67Var = new j67(arrayList6, arrayList8, listK1, j67Var2.d, j67Var2.e, j67Var2.f);
                    }
                } else {
                    zq5Var = zq5Var8;
                    zq5Var2 = zq5Var11;
                    mb6Var2 = mb6Var;
                    bqVar = bqVar3;
                    zq5Var3 = zq5Var7;
                    j67Var = null;
                }
                b33Var2.k0(j67Var);
                objP13 = j67Var;
            } else {
                zq5Var = zq5Var8;
                zq5Var2 = zq5Var11;
                mb6Var2 = mb6Var;
                bqVar = bqVar3;
                zq5Var3 = zq5Var7;
            }
            final j67 j67Var3 = (j67) objP13;
            Object objP14 = b33Var2.P();
            if (objP14 == obj2) {
                objP14 = t32.r(bqVar.a().G().a, new String[]{"playlist"}, new xu9((byte) 19));
                b33Var2.k0(objP14);
            }
            final zq5 zq5VarM = m52.m((js2) objP14, ge2Var, b33Var2, 48, 6);
            Object objP15 = b33Var2.P();
            if (objP15 == obj2) {
                objP15 = t32.r(bqVar.a().G().a, new String[]{"playlist"}, new xu9((byte) 17));
                b33Var2.k0(objP15);
            }
            final zq5 zq5VarM2 = m52.m((js2) objP15, ge2Var, b33Var2, 48, 6);
            fc5 fc5VarC = th6Var.c();
            String str3 = fc5VarC != null ? fc5VarC.a : null;
            final wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            r02 r02Var2 = (r02) b33Var2.k(jg1.i);
            float fD0 = r02Var2.D0(56.0f);
            String str4 = str3;
            final float fA = t32.A(b33Var2);
            final bq bqVar5 = bqVar;
            boolean zG3 = b33Var2.g(j67Var3) | b33Var2.i(bqVar5);
            Object objP16 = b33Var2.P();
            if (zG3 || objP16 == obj2) {
                r02Var = r02Var2;
                str = str4;
                objP16 = new ht6((Object) j67Var3, (Object) bqVar5, (ek1) null, (byte) 13);
                b33Var2.k0(objP16);
            } else {
                r02Var = r02Var2;
                str = str4;
            }
            mj7.W(b33Var2, (v13) objP16, j67Var3);
            boolean zI4 = b33Var2.i(bqVar5);
            Object objP17 = b33Var2.P();
            if (zI4 || objP17 == obj2) {
                objP17 = new nj8((Object) bqVar5, (ek1) null, (byte) 1);
                b33Var2.k0(objP17);
            }
            mj7.W(b33Var2, (v13) objP17, dj9Var);
            boolean zBooleanValue = ((Boolean) zq5Var9.getValue()).booleanValue();
            Object objP18 = b33Var2.P();
            if (objP18 == obj2) {
                objP18 = new q71(zq5Var9, zq5Var10, (byte) 22);
                b33Var2.k0(objP18);
            }
            sd0.a(zBooleanValue, (f13) objP18, b33Var2, 48, 0);
            boolean zG4 = b33Var2.g(wb4VarA) | b33Var2.d(fD0);
            Object objP19 = b33Var2.P();
            if (zG4 || objP19 == obj2) {
                objP19 = new pu3(wb4VarA, fD0, zq5Var9);
                b33Var2.k0(objP19);
            }
            final f13 f13Var = (f13) objP19;
            final r02 r02Var3 = r02Var;
            final String str5 = str;
            final zq5 zq5Var13 = zq5Var;
            final zq5 zq5Var14 = zq5Var2;
            final mb6 mb6Var11 = mb6Var2;
            wp7Var2 = wp7Var;
            final List list6 = list;
            final zq5 zq5Var15 = zq5Var3;
            v13 v13Var2 = new v13() { // from class: xk8
                @Override // defpackage.v13
                public final Object l(Object obj7, Object obj8) {
                    Object obj9;
                    zq5 zq5Var16;
                    zq5 zq5Var17;
                    f13 f13Var2;
                    wp7 wp7Var3;
                    lf1 lf1Var2 = (lf1) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        mp2 mp2Var = l68.c;
                        ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var3.k(i89.a)).a, oz.z);
                        b85 b85VarC = de0.c(t.j0, false);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarH);
                        ff1.l.getClass();
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(p74.W0);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, t.O0, b85VarC);
                        nl8.B(b33Var3, t.N0, sb6VarM);
                        nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var3);
                        nl8.B(b33Var3, t.M0, ll5VarB);
                        final wp7 wp7Var4 = wp7Var2;
                        z46 z46VarR = sp8.r(wp7Var4.h, b33Var3, 2);
                        final zq5 zq5Var18 = zq5Var15;
                        boolean zG5 = b33Var3.g(zq5Var18);
                        final f13 f13Var3 = f13Var;
                        boolean zG6 = zG5 | b33Var3.g(f13Var3) | b33Var3.i(wp7Var4);
                        final pj8 pj8Var = zq5VarN;
                        boolean zG7 = zG6 | b33Var3.g(pj8Var);
                        final List list7 = list6;
                        boolean zI5 = zG7 | b33Var3.i(list7);
                        final mb6 mb6Var12 = mb6Var11;
                        boolean zG8 = zI5 | b33Var3.g(mb6Var12);
                        final pj8 pj8Var2 = zq5VarM;
                        boolean zG9 = zG8 | b33Var3.g(pj8Var2);
                        final bq bqVar6 = bqVar5;
                        boolean zI6 = zG9 | b33Var3.i(bqVar6);
                        final pj8 pj8Var3 = zq5VarM2;
                        boolean zG10 = zI6 | b33Var3.g(pj8Var3);
                        final float f = fA;
                        boolean zD = zG10 | b33Var3.d(f);
                        final j67 j67Var4 = j67Var3;
                        boolean zG11 = zD | b33Var3.g(j67Var4);
                        final Context context2 = context;
                        boolean zI7 = zG11 | b33Var3.i(context2);
                        final String str6 = str5;
                        boolean zG12 = zI7 | b33Var3.g(str6);
                        Object objP20 = b33Var3.P();
                        final zq5 zq5Var19 = zq5Var9;
                        final zq5 zq5Var20 = zq5Var10;
                        zh0 zh0Var = kf1.a;
                        if (zG12 || objP20 == zh0Var) {
                            final zq5 zq5Var21 = zq5Var13;
                            final zq5 zq5Var22 = zq5Var5;
                            final zq5 zq5Var23 = zq5Var6;
                            obj9 = new h13() { // from class: rk8
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.h13
                                public final Object b(Object obj10) {
                                    List list8;
                                    lb4 lb4Var = (lb4) obj10;
                                    lb4Var.getClass();
                                    boolean zBooleanValue2 = ((Boolean) zq5Var19.getValue()).booleanValue();
                                    final byte b2 = 0;
                                    byte b3 = 2;
                                    zq5 zq5Var24 = zq5Var21;
                                    dj9 dj9Var2 = dj9.a;
                                    List list9 = ge2.X;
                                    final byte b4 = 1;
                                    if (zBooleanValue2) {
                                        String lowerCase = rp8.D0((String) zq5Var20.getValue()).toString().toLowerCase(Locale.ROOT);
                                        lowerCase.getClass();
                                        j67 j67Var5 = (j67) zq5Var18.getValue();
                                        list8 = j67Var5 != null ? j67Var5.b : null;
                                        if (list8 != null) {
                                            list9 = list8;
                                        }
                                        ArrayList arrayList9 = new ArrayList();
                                        for (Object obj11 : list9) {
                                            e67 e67Var = (e67) obj11;
                                            if (lowerCase.length() != 0) {
                                                String lowerCase2 = e67Var.c.toLowerCase(Locale.ROOT);
                                                lowerCase2.getClass();
                                                if (rp8.R(lowerCase2, lowerCase, false)) {
                                                }
                                            }
                                            arrayList9.add(obj11);
                                        }
                                        if (arrayList9.isEmpty()) {
                                            lb4.b0(lb4Var, "none", dt1.f, 2);
                                        }
                                        byte b5 = 5;
                                        lb4Var.c0(arrayList9.size(), new ls7(new hg8(b5), arrayList9, (byte) 20), new lk(arrayList9, (byte) 2), new ce1(802480018, true, new ji2(arrayList9, zq5Var24, b5)));
                                        return dj9Var2;
                                    }
                                    lb4.b0(lb4Var, "title", new ce1(645507050, true, new vk8(f13Var3, b2)), 2);
                                    final wp7 wp7Var5 = wp7Var4;
                                    lb4.b0(lb4Var, "recap", new ce1(1507540833, true, new k8(wp7Var5, (byte) 4)), 2);
                                    in8 in8Var = (in8) pj8Var.getValue();
                                    if (in8Var != 0) {
                                        list8 = in8Var.e ? in8Var : null;
                                        if (list8 != null) {
                                            lb4.b0(lb4Var, "streak", new ce1(693976376, true, new ds7(wp7Var5, list8, (byte) 6)), 2);
                                        }
                                    }
                                    lb4.b0(lb4Var, "periods", new ce1(670745890, true, new la4(list7, (Object) mb6Var12, zq5Var22, zq5Var23, (byte) 29)), 2);
                                    boolean zIsEmpty = ((Set) zq5Var24.getValue()).isEmpty();
                                    final float f2 = f;
                                    if (zIsEmpty) {
                                        pj8 pj8Var4 = pj8Var2;
                                        boolean zIsEmpty2 = ((List) pj8Var4.getValue()).isEmpty();
                                        bq bqVar7 = bqVar6;
                                        pj8 pj8Var5 = pj8Var3;
                                        if (!zIsEmpty2 || (((wq3) bqVar7.f.X).c() && !((List) pj8Var5.getValue()).isEmpty())) {
                                            List list10 = (List) pj8Var4.getValue();
                                            if (((wq3) bqVar7.f.X).c()) {
                                                list9 = (List) pj8Var5.getValue();
                                            }
                                            ArrayList arrayListB1 = i81.b1(list10, list9);
                                            lb4.b0(lb4Var, "pl-h", new ce1(-636185284, true, new yf0((Object) arrayListB1, (byte) 26)), 2);
                                            lb4.b0(lb4Var, "pl", new ce1(733196851, true, new tk8(arrayListB1, bqVar7, f2, wp7Var5, (byte) 2)), 2);
                                        }
                                    }
                                    final j67 j67Var6 = j67Var4;
                                    if (j67Var6 == null) {
                                        lb4.b0(lb4Var, "loading", dt1.g, 2);
                                        return dj9Var2;
                                    }
                                    if (j67Var6.a()) {
                                        lb4.b0(lb4Var, "empty", dt1.h, 2);
                                        return dj9Var2;
                                    }
                                    lb4.b0(lb4Var, "songs-h", new ce1(349675974, true, new x97(j67Var6, wp7Var5, b3)), 2);
                                    final Context context3 = context2;
                                    final String str7 = str6;
                                    lb4.b0(lb4Var, "songs", new ce1(1589088381, true, new x13() { // from class: wk8
                                        @Override // defpackage.x13
                                        public final Object d(Object obj12, Object obj13, Object obj14) {
                                            lf1 lf1Var3 = (lf1) obj13;
                                            int iIntValue2 = ((Integer) obj14).intValue();
                                            ((o94) obj12).getClass();
                                            b33 b33Var4 = (b33) lf1Var3;
                                            if (b33Var4.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                z46 z46VarI = rr5.i(8.0f, 2);
                                                j67 j67Var7 = j67Var6;
                                                boolean zG13 = b33Var4.g(j67Var7);
                                                Context context4 = context3;
                                                boolean zI8 = zG13 | b33Var4.i(context4);
                                                float f3 = f2;
                                                boolean zD2 = zI8 | b33Var4.d(f3);
                                                String str8 = str7;
                                                boolean zG14 = zD2 | b33Var4.g(str8);
                                                wp7 wp7Var6 = wp7Var5;
                                                boolean zI9 = zG14 | b33Var4.i(wp7Var6);
                                                Object objP21 = b33Var4.P();
                                                if (zI9 || objP21 == kf1.a) {
                                                    xb3 xb3Var = new xb3((Object) j67Var7, (Object) context4, f3, (Object) str8, (Object) wp7Var6, (byte) 3);
                                                    b33Var4.k0(xb3Var);
                                                    objP21 = xb3Var;
                                                }
                                                e32.c(null, null, z46VarI, null, null, null, false, null, (h13) objP21, b33Var4, 384, 507);
                                            } else {
                                                b33Var4.V();
                                            }
                                            return dj9.a;
                                        }
                                    }), 2);
                                    lb4.b0(lb4Var, "artists-h", new ce1(1667209470, true, new x13() { // from class: uk8
                                        @Override // defpackage.x13
                                        public final Object d(Object obj12, Object obj13, Object obj14) {
                                            byte b6 = b4;
                                            dj9 dj9Var3 = dj9.a;
                                            j67 j67Var7 = j67Var6;
                                            switch (b6) {
                                                case 0:
                                                    lf1 lf1Var3 = (lf1) obj13;
                                                    int iIntValue2 = ((Integer) obj14).intValue();
                                                    ((o94) obj12).getClass();
                                                    b33 b33Var4 = (b33) lf1Var3;
                                                    if (!b33Var4.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        b33Var4.V();
                                                        break;
                                                    } else {
                                                        gf8.w(un9.j(R.string.you_n_albums_title, new Object[]{Integer.valueOf(j67Var7.c.size())}, b33Var4), null, null, null, null, b33Var4, 0, 62);
                                                        break;
                                                    }
                                                default:
                                                    lf1 lf1Var4 = (lf1) obj13;
                                                    int iIntValue3 = ((Integer) obj14).intValue();
                                                    ((o94) obj12).getClass();
                                                    b33 b33Var5 = (b33) lf1Var4;
                                                    if (!b33Var5.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        b33Var5.V();
                                                        break;
                                                    } else {
                                                        gf8.w(un9.j(R.string.you_n_artists_title, new Object[]{Integer.valueOf(j67Var7.b.size())}, b33Var5), null, null, null, null, b33Var5, 0, 62);
                                                        break;
                                                    }
                                            }
                                            return dj9Var3;
                                        }
                                    }), 2);
                                    lb4.b0(lb4Var, "artists", new ce1(1745330559, true, new tk8(j67Var6, context3, f2, wp7Var5, (byte) 0)), 2);
                                    if (!j67Var6.c.isEmpty()) {
                                        lb4.b0(lb4Var, "albums-h", new ce1(-612963167, true, new x13() { // from class: uk8
                                            @Override // defpackage.x13
                                            public final Object d(Object obj12, Object obj13, Object obj14) {
                                                byte b6 = b2;
                                                dj9 dj9Var3 = dj9.a;
                                                j67 j67Var7 = j67Var6;
                                                switch (b6) {
                                                    case 0:
                                                        lf1 lf1Var3 = (lf1) obj13;
                                                        int iIntValue2 = ((Integer) obj14).intValue();
                                                        ((o94) obj12).getClass();
                                                        b33 b33Var4 = (b33) lf1Var3;
                                                        if (!b33Var4.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                            b33Var4.V();
                                                            break;
                                                        } else {
                                                            gf8.w(un9.j(R.string.you_n_albums_title, new Object[]{Integer.valueOf(j67Var7.c.size())}, b33Var4), null, null, null, null, b33Var4, 0, 62);
                                                            break;
                                                        }
                                                    default:
                                                        lf1 lf1Var4 = (lf1) obj13;
                                                        int iIntValue3 = ((Integer) obj14).intValue();
                                                        ((o94) obj12).getClass();
                                                        b33 b33Var5 = (b33) lf1Var4;
                                                        if (!b33Var5.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                            b33Var5.V();
                                                            break;
                                                        } else {
                                                            gf8.w(un9.j(R.string.you_n_artists_title, new Object[]{Integer.valueOf(j67Var7.b.size())}, b33Var5), null, null, null, null, b33Var5, 0, 62);
                                                            break;
                                                        }
                                                }
                                                return dj9Var3;
                                            }
                                        }), 2);
                                        lb4.b0(lb4Var, "albums", new ce1(-1472126312, true, new tk8(j67Var6, wp7Var5, context3, f2)), 2);
                                    }
                                    return dj9Var2;
                                }
                            };
                            zq5Var16 = zq5Var19;
                            zq5Var17 = zq5Var20;
                            f13Var2 = f13Var3;
                            wp7Var3 = wp7Var4;
                            b33Var3.k0(obj9);
                        } else {
                            obj9 = objP20;
                            zq5Var16 = zq5Var19;
                            zq5Var17 = zq5Var20;
                            f13Var2 = f13Var3;
                            wp7Var3 = wp7Var4;
                        }
                        h13 h13Var = (h13) obj9;
                        wb4 wb4Var = wb4VarA;
                        e32.b(mp2Var, wb4Var, z46VarR, false, null, null, null, false, null, h13Var, b33Var3, 6, 504);
                        boolean zG13 = b33Var3.g(wb4Var);
                        r02 r02Var4 = r02Var3;
                        boolean zG14 = zG13 | b33Var3.g(r02Var4);
                        Object objP21 = b33Var3.P();
                        if (zG14 || objP21 == zh0Var) {
                            objP21 = new w78(wb4Var, r02Var4, (byte) 4);
                            b33Var3.k0(objP21);
                        }
                        f13 f13Var4 = (f13) objP21;
                        if (((Boolean) zq5Var16.getValue()).booleanValue()) {
                            b33Var3.b0(-947759853);
                            Object objP22 = b33Var3.P();
                            if (objP22 == zh0Var) {
                                objP22 = new q71(zq5Var16, zq5Var17, (byte) 23);
                                b33Var3.k0(objP22);
                            }
                            f13 f13Var5 = (f13) objP22;
                            Object objP23 = b33Var3.P();
                            if (objP23 == zh0Var) {
                                objP23 = new zg8((byte) 4);
                                b33Var3.k0(objP23);
                            }
                            sp8.e(null, f13Var5, (f13) objP23, null, null, null, false, false, rw.Y(1369834140, new oh(zq5Var17, (byte) 6), b33Var3), null, b33Var3, 805506486, 0, 744);
                            b33Var3.q(false);
                        } else {
                            b33Var3.b0(-947563344);
                            sp8.e(un9.i(R.string.you_stats, b33Var3), wp7Var3.f, f13Var4, null, null, f13Var2, false, false, null, rw.Y(1023133454, new sk8(zq5Var16, zq5Var14, (byte) 0), b33Var3), b33Var3, 6, 6, 472);
                            b33Var3.q(false);
                        }
                        b33Var3.q(true);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            };
            b33Var = b33Var2;
            bl7.a(bqVar5, th6Var, rw.Y(-327939505, v13Var2, b33Var), b33Var, 456);
            if (((Boolean) zq5Var14.getValue()).booleanValue()) {
                b33Var.b0(-472720090);
                Object objP20 = b33Var.P();
                if (objP20 == obj2) {
                    objP20 = new y68(zq5Var14, (byte) 20);
                    b33Var.k0(objP20);
                }
                g(wp7Var2, (f13) objP20, b33Var, (i4 & 14) | 56);
                z = false;
            } else {
                z = false;
                b33Var.b0(-1769376694);
            }
            b33Var.q(z);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var2, i, (byte) 24);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(wp7 wp7Var, f13 f13Var, lf1 lf1Var, int i) {
        byte b2;
        boolean z;
        boolean zI;
        Object objP;
        zq5 zq5Var;
        zq5 zq5Var2;
        boolean z2;
        zq5 zq5Var3;
        Object obj;
        boolean z3;
        Object obj2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1223282597);
        int i2 = i | (b33Var.i(wp7Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            bq bqVar = wp7Var.a;
            Object objP2 = b33Var.P();
            Object obj3 = kf1.a;
            Object obj4 = objP2;
            if (objP2 == obj3) {
                Object objS0 = mj7.s0(b33Var);
                b33Var.k0(objS0);
                obj4 = objS0;
            }
            Object obj5 = (im1) obj4;
            Object objP3 = b33Var.P();
            Object obj6 = objP3;
            if (objP3 == obj3) {
                Object objN = n62.N(null);
                b33Var.k0(objN);
                obj6 = objN;
            }
            zq5 zq5Var4 = (zq5) obj6;
            Object objP4 = b33Var.P();
            Object obj7 = objP4;
            if (objP4 == obj3) {
                Object objN2 = n62.N(null);
                b33Var.k0(objN2);
                obj7 = objN2;
            }
            zq5 zq5Var5 = (zq5) obj7;
            Object objP5 = b33Var.P();
            Object obj8 = objP5;
            if (objP5 == obj3) {
                Object objN3 = n62.N(0);
                b33Var.k0(objN3);
                obj8 = objN3;
            }
            zq5 zq5Var6 = (zq5) obj8;
            String strI = un9.i(R.string.you_time_transfer, b33Var);
            String strI2 = un9.i(R.string.you_transfer_warning, b33Var);
            String strI3 = un9.i(R.string.you_close, b33Var);
            Object objP6 = b33Var.P();
            Object obj9 = objP6;
            if (objP6 == obj3) {
                Object zg8Var = new zg8((byte) 6);
                b33Var.k0(zg8Var);
                obj9 = zg8Var;
            }
            d22 d22Var = new d22(strI3, false, false, (f13) obj9, 62);
            String strI4 = un9.i(R.string.you_convert, b33Var);
            if (((xb8) zq5Var4.getValue()) == null || ((xb8) zq5Var5.getValue()) == null) {
                z = false;
                zI = b33Var.i(obj5) | b33Var.i(bqVar);
                objP = b33Var.P();
                if (!zI || objP == obj3) {
                    Object qhVar = new qh(obj5, (Object) zq5Var4, (Object) zq5Var5, bqVar, f13Var, (byte) 27);
                    zq5Var = zq5Var4;
                    zq5Var2 = zq5Var5;
                    b33Var.k0(qhVar);
                    objP = qhVar;
                } else {
                    zq5Var = zq5Var4;
                    zq5Var2 = zq5Var5;
                }
                zq5 zq5Var7 = zq5Var2;
                s22.a(strI, strI2, r55.Z(d22Var, new d22(strI4, false, z, (f13) objP, 76)), f13Var, null, false, rw.Y(1744090082, new z38(zq5Var, zq5Var6, zq5Var2), b33Var), b33Var, 1575936, 48);
                if (((Number) zq5Var6.getValue()).intValue() == 0) {
                    b33Var.b0(1246525051);
                    Object objP7 = b33Var.P();
                    if (objP7 == obj3) {
                        zq5Var3 = zq5Var6;
                        Object y68Var = new y68(zq5Var3, (byte) 23);
                        b33Var.k0(y68Var);
                        obj = y68Var;
                    } else {
                        zq5Var3 = zq5Var6;
                        obj = objP7;
                    }
                    f13 f13Var2 = (f13) obj;
                    Object objP8 = b33Var.P();
                    if (objP8 == obj3) {
                        z3 = false;
                        Object cl8Var = new cl8(zq5Var3, zq5Var, zq5Var7, false ? 1 : 0);
                        b33Var.k0(cl8Var);
                        obj2 = cl8Var;
                    } else {
                        z3 = false;
                        obj2 = objP8;
                    }
                    e(wp7Var, f13Var2, (h13) obj2, b33Var, (i2 & 14) | 440);
                    z2 = z3;
                } else {
                    z2 = 0;
                    b33Var.b0(-12306073);
                }
                b33Var.q(z2);
                b2 = z2;
            } else {
                xb8 xb8Var = (xb8) zq5Var4.getValue();
                String str = xb8Var != null ? xb8Var.a : null;
                xb8 xb8Var2 = (xb8) zq5Var5.getValue();
                if (!tt3.o0(str, xb8Var2 != null ? xb8Var2.a : null)) {
                    z = true;
                }
                zI = b33Var.i(obj5) | b33Var.i(bqVar);
                objP = b33Var.P();
                if (zI) {
                    Object qhVar2 = new qh(obj5, (Object) zq5Var4, (Object) zq5Var5, bqVar, f13Var, (byte) 27);
                    zq5Var = zq5Var4;
                    zq5Var2 = zq5Var5;
                    b33Var.k0(qhVar2);
                    objP = qhVar2;
                    zq5 zq5Var72 = zq5Var2;
                    s22.a(strI, strI2, r55.Z(d22Var, new d22(strI4, false, z, (f13) objP, 76)), f13Var, null, false, rw.Y(1744090082, new z38(zq5Var, zq5Var6, zq5Var2), b33Var), b33Var, 1575936, 48);
                    if (((Number) zq5Var6.getValue()).intValue() == 0) {
                    }
                    b33Var.q(z2);
                    b2 = z2;
                }
            }
        } else {
            b2 = 0;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qk8(wp7Var, f13Var, i, b2);
        }
    }

    public static final boolean h(b15 b15Var, int i) {
        return (((k05) b15Var.a.get(i)).f || rp8.e0(((k05) b15Var.a.get(i)).a)) ? false : true;
    }

    public static final long i() {
        return Thread.currentThread().getId();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040 A[PHI: r11
      0x0040: PHI (r11v4 long) = (r11v3 long), (r11v6 long), (r11v6 long) binds: [B:17:0x002f, B:19:0x0033, B:21:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d31 j(long j, long j2, long j3) {
        if (j < 0) {
            j = 0;
        }
        long jMax = Math.max(j2, j);
        if (j3 > 0) {
            long jMax2 = Math.max(0L, j3 - 5000);
            if (j > jMax2) {
                j = jMax2;
            }
            if (jMax > j3) {
                jMax = j3;
            }
        }
        if (jMax - j > 30000) {
            jMax = j + 30000;
        }
        if (jMax - j < 5000) {
            jMax = j + 5000;
            if (j3 <= 0 || jMax <= j3) {
                j3 = jMax;
            } else {
                j = Math.max(0L, j3 - 5000);
            }
        }
        return new d31(j, j3);
    }

    public static d31 k(long j, long j2, long j3) {
        long jC = v62.C(j2, 5000L, 30000L);
        if (j3 > 0 && j + jC > j3) {
            j = j3 - jC;
        }
        long j4 = j;
        return j(j4, j4 + jC, j3);
    }

    public static final hl3 l() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Update", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(11.0f, 8.75f);
        w86Var.n(3.68f);
        w86Var.e(0.0f, 0.35f, 0.19f, 0.68f, 0.49f, 0.86f);
        w86Var.i(3.12f, 1.85f);
        w86Var.e(0.36f, 0.21f, 0.82f, 0.09f, 1.03f, -0.26f);
        w86Var.e(0.21f, -0.36f, 0.1f, -0.82f, -0.26f, -1.03f);
        w86Var.i(-2.87f, -1.71f);
        w86Var.n(-3.4f);
        w86Var.d(12.5f, 8.34f, 12.16f, 8.0f, 11.75f, 8.0f);
        w86Var.k(11.0f, 8.34f, 11.0f, 8.75f);
        w86Var.c();
        w86Var.j(21.0f, 9.5f);
        w86Var.m(4.21f);
        w86Var.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        w86Var.i(-1.78f, 1.78f);
        w86Var.e(-1.81f, -1.81f, -4.39f, -2.85f, -7.21f, -2.6f);
        w86Var.e(-4.19f, 0.38f, -7.64f, 3.75f, -8.1f, 7.94f);
        w86Var.d(2.46f, 16.4f, 6.69f, 21.0f, 12.0f, 21.0f);
        w86Var.e(4.59f, 0.0f, 8.38f, -3.44f, 8.93f, -7.88f);
        w86Var.e(0.07f, -0.6f, -0.4f, -1.12f, -1.0f, -1.12f);
        w86Var.e(-0.5f, 0.0f, -0.92f, 0.37f, -0.98f, 0.86f);
        w86Var.e(-0.43f, 3.49f, -3.44f, 6.19f, -7.05f, 6.14f);
        w86Var.e(-3.71f, -0.05f, -6.84f, -3.18f, -6.9f, -6.9f);
        w86Var.d(4.94f, 8.2f, 8.11f, 5.0f, 12.0f, 5.0f);
        w86Var.e(1.93f, 0.0f, 3.68f, 0.79f, 4.95f, 2.05f);
        w86Var.i(-2.09f, 2.09f);
        w86Var.d(14.54f, 9.46f, 14.76f, 10.0f, 15.21f, 10.0f);
        w86Var.g(5.29f);
        w86Var.d(20.78f, 10.0f, 21.0f, 9.78f, 21.0f, 9.5f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 m() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.WaterDrop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.66f, 2.58f);
        w86VarD.e(-0.38f, -0.33f, -0.95f, -0.33f, -1.33f, 0.0f);
        w86VarD.d(6.45f, 6.88f, 4.0f, 10.62f, 4.0f, 13.8f);
        w86VarD.e(0.0f, 4.98f, 3.8f, 8.2f, 8.0f, 8.2f);
        w86VarD.l(8.0f, -3.22f, 8.0f, -8.2f);
        w86VarD.d(20.0f, 10.62f, 17.55f, 6.88f, 12.66f, 2.58f);
        w86VarD.c();
        w86VarD.j(7.83f, 14.0f);
        w86VarD.e(0.37f, 0.0f, 0.67f, 0.26f, 0.74f, 0.62f);
        w86VarD.e(0.41f, 2.22f, 2.28f, 2.98f, 3.64f, 2.87f);
        w86VarD.e(0.43f, -0.02f, 0.79f, 0.32f, 0.79f, 0.75f);
        w86VarD.e(0.0f, 0.4f, -0.32f, 0.73f, -0.72f, 0.75f);
        w86VarD.e(-2.13f, 0.13f, -4.62f, -1.09f, -5.19f, -4.12f);
        w86VarD.d(7.01f, 14.42f, 7.37f, 14.0f, 7.83f, 14.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static final long n(long j, float f) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : p81.c(j, p81.d(j) * f);
    }

    public static final boolean o(wp7 wp7Var, String str, Map map) {
        wp7Var.getClass();
        if (eo2.d(str) == null) {
            return false;
        }
        wp7Var.e.b(new kk7(str, map));
        return true;
    }

    public static ArrayList p(List list, d31 d31Var) {
        list.getClass();
        long j = d31Var.a;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ur9 ur9Var = (ur9) it.next();
            long j2 = ur9Var.b;
            if (j2 >= 0) {
                long j3 = j2 - j;
                long j4 = ur9Var.c - j;
                List<tt9> list2 = ur9Var.d;
                ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
                for (tt9 tt9Var : list2) {
                    arrayList2.add(new tt9(tt9Var.a, tt9Var.b, tt9Var.c - j, tt9Var.d - j));
                }
                String str = ur9Var.a;
                str.getClass();
                ur9Var = new ur9(str, j3, j4, arrayList2);
            }
            arrayList.add(ur9Var);
        }
        return arrayList;
    }

    public static void q(MediaFormat mediaFormat, LogSessionId logSessionId) {
        LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        mediaFormat.setString("log-session-id", logSessionId.getStringId());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012a A[LOOP:2: B:63:0x0124->B:65:0x012a, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList r(b15 b15Var, List list, long j) {
        Object next;
        int i;
        b15Var.getClass();
        List list2 = b15Var.a;
        boolean z = b15Var.b != su8.Z;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            k05 k05Var = (k05) i81.M0(iIntValue, list2);
            ur9 ur9Var = null;
            if (k05Var != null) {
                String str = k05Var.a;
                List<kd6> list3 = k05Var.d;
                if (z) {
                    long j2 = k05Var.b;
                    if (j2 < 0) {
                        ur9Var = new ur9(str);
                    } else {
                        boolean zB = k05Var.b();
                        long jMin = k05Var.c;
                        if (zB) {
                            Iterator it2 = list3.iterator();
                            if (!it2.hasNext()) {
                                ju1.p();
                                return null;
                            }
                            long j3 = ((kd6) it2.next()).d;
                            while (it2.hasNext()) {
                                long j4 = ((kd6) it2.next()).d;
                                if (j3 < j4) {
                                    j3 = j4;
                                }
                            }
                            jMin = Math.max(jMin, j3);
                        } else {
                            if (jMin <= j2) {
                                Iterator it3 = i81.F0(list2, iIntValue + 1).iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it3.next();
                                    if (((k05) next).b > j2) {
                                        break;
                                    }
                                }
                                k05 k05Var2 = (k05) next;
                                Long lValueOf = k05Var2 != null ? Long.valueOf(k05Var2.b) : null;
                                str.getClass();
                                List listR0 = rp8.r0(str, new char[]{' '});
                                if (listR0.isEmpty()) {
                                    i = 0;
                                } else {
                                    Iterator it4 = listR0.iterator();
                                    i = 0;
                                    while (it4.hasNext()) {
                                        if (!rp8.e0((String) it4.next()) && (i = i + 1) < 0) {
                                            r55.k0();
                                            throw null;
                                        }
                                    }
                                }
                                long jC = v62.C((i * 450) + 1200, 2500L, 8000L) + j2;
                                if (lValueOf != null) {
                                    jC = lValueOf.longValue();
                                }
                                jMin = Math.min(jC, 8000 + j2);
                            }
                            String str2 = k05Var.a;
                            long j5 = j2 - j;
                            long j6 = jMin - j;
                            ArrayList arrayList2 = new ArrayList(j81.r0(list3, 10));
                            for (kd6 kd6Var : list3) {
                                arrayList2.add(new tt9(kd6Var.a, kd6Var.b, kd6Var.c - j, kd6Var.d - j));
                            }
                            ur9Var = new ur9(str2, j5, j6, arrayList2);
                        }
                        String str22 = k05Var.a;
                        long j52 = j2 - j;
                        long j62 = jMin - j;
                        ArrayList arrayList22 = new ArrayList(j81.r0(list3, 10));
                        while (r7.hasNext()) {
                        }
                        ur9Var = new ur9(str22, j52, j62, arrayList22);
                    }
                }
            }
            if (ur9Var != null) {
                arrayList.add(ur9Var);
            }
        }
        return arrayList;
    }
}
