package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.provider.Settings;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s35 {
    public static final s35 a = new s35();
    public static final List b = r55.Z(fe8.n0, fe8.q0, fe8.k0, fe8.r0, fe8.s0, fe8.t0, fe8.o0, fe8.l0, fe8.m0, fe8.p0);

    public static final void d(List list, aj0 aj0Var, r98 r98Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!r98Var.contains((fe8) obj)) {
                arrayList.add(obj);
            }
        }
        aj0Var.c1(p25.a, i81.Q0(i81.b1(r98Var, arrayList), ",", null, null, new n15((byte) 14), 30));
    }

    public final void a(int i, lf1 lf1Var) {
        b33 b33Var;
        byte b2;
        boolean zCanDrawOverlays;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1655959235);
        int i2 = i & 1;
        if (b33Var2.S(i2, i2 != 0)) {
            Context context = (Context) b33Var2.k(ch.b);
            aj0 aj0Var = y76.D(context).e;
            pj8 pj8VarV1 = aj0Var.v1(p25.m, b33Var2, 0);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (objP == obj) {
                try {
                    zCanDrawOverlays = Settings.canDrawOverlays(context);
                } catch (RuntimeException unused) {
                    zCanDrawOverlays = false;
                }
                objP = n62.N(Boolean.valueOf(zCanDrawOverlays));
                b33Var2.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            nh4 nh4Var = nh4.ON_RESUME;
            boolean zI = b33Var2.i(context);
            Object objP2 = b33Var2.P();
            if (zI || objP2 == obj) {
                objP2 = new bx3(context, zq5Var, (byte) 3);
                b33Var2.k0(objP2);
            }
            f72.d(nh4Var, null, (f13) objP2, b33Var2, 6);
            du6 du6Var = p25.m;
            Integer numValueOf = Integer.valueOf(R.string.lyrics_lock_desc);
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "lock");
            boolean zI2 = b33Var2.i(aj0Var) | b33Var2.i(context);
            Object objP3 = b33Var2.P();
            byte b3 = 2;
            if (zI2 || objP3 == obj) {
                objP3 = new mj1(aj0Var, context, b3);
                b33Var2.k0(objP3);
            }
            h13 h13Var = (h13) objP3;
            b33Var = b33Var2;
            am7.m(aj0Var, du6Var, R.string.lyrics_lock_screen, numValueOf, hl3VarF, false, false, null, false, h13Var, b33Var, 0, 4064);
            if (((Boolean) pj8VarV1.getValue()).booleanValue()) {
                b33Var.b0(-686376638);
                String strI = un9.i(((Boolean) zq5Var.getValue()).booleanValue() ? R.string.lyrics_lock_permission_hint : R.string.lyrics_lock_permission_missing, b33Var);
                hl3 hl3VarF2 = wl1.f(null, "lock");
                boolean zI3 = b33Var.i(context);
                Object objP4 = b33Var.P();
                if (zI3 || objP4 == obj) {
                    objP4 = new bx3(context, zq5Var, (byte) 2);
                    b33Var.k0(objP4);
                }
                am7.a(R.string.lyrics_lock_permission, strI, hl3VarF2, false, null, null, (f13) objP4, b33Var, 0, 248);
                b2 = 0;
                b33Var.q(false);
            } else {
                b2 = 0;
                b33Var.b0(-686035483);
                b33Var.q(false);
            }
        } else {
            b33Var = b33Var2;
            b2 = 0;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l35(this, i, b2);
        }
    }

    public final void b(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1789842283);
        int i2 = i & 1;
        byte b2 = 1;
        if (b33Var.S(i2, i2 != 0)) {
            Context context = (Context) b33Var.k(ch.b);
            aj0 aj0Var = y76.D(context).e;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = Boolean.valueOf(f72.y(context));
                b33Var.k0(objP);
            }
            boolean zBooleanValue = ((Boolean) objP).booleanValue();
            du6 du6Var = p25.j;
            x31 x31Var = new x31(18.0f, 32.0f);
            boolean zI = b33Var.i(context);
            Object objP2 = b33Var.P();
            if (zI || objP2 == obj) {
                objP2 = new o40(context, b2);
                b33Var.k0(objP2);
            }
            am7.o(aj0Var, du6Var, R.string.lyrics_text_size, x31Var, (h13) objP2, Float.valueOf(24.0f), l80.Q(), false, b33Var, 196608);
            du6 du6Var2 = p25.k;
            x31 x31Var2 = new x31(1.0f, 1.6f);
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = new n15((byte) 11);
                b33Var.k0(objP3);
            }
            am7.o(aj0Var, du6Var2, R.string.lyrics_line_spacing, x31Var2, (h13) objP3, Float.valueOf(1.2f), l80.Q(), false, b33Var, 221184);
            am7.c(aj0Var, p25.c, R.string.lyrics_position, i81.s1(o79.h0), new rf4((byte) 13), l80.Q(), false, false, null, null, b33Var, 0, 4032);
            am7.m(aj0Var, p25.d, R.string.lyrics_blur, null, l80.Q(), zBooleanValue, false, null, false, null, b33Var, 1572864, 8104);
            am7.m(aj0Var, p25.h, R.string.lyrics_agent_positions, Integer.valueOf(R.string.lyrics_agent_desc), l80.Q(), false, false, null, false, null, b33Var, 0, 8160);
            am7.m(aj0Var, p25.e, R.string.lyrics_tap_seek, null, l80.Q(), false, false, null, false, null, b33Var, 0, 8168);
            am7.m(aj0Var, p25.f, R.string.lyrics_auto_scroll, null, l80.Q(), false, false, null, false, null, b33Var, 0, 8168);
            am7.m(aj0Var, p25.g, R.string.lyrics_hide_status, null, l80.Q(), false, false, null, false, null, b33Var, 0, 8168);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l35(this, i, b2);
        }
    }

    public final void c(f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1977064907);
        int i2 = (i & 6) == 0 ? (b33Var.i(f13Var) ? 4 : 2) | i : i;
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            final aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = (Set) aj0Var.T0(p25.b);
                b33Var.k0(objP);
            }
            Set set = (Set) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                ww6 ww6Var = fe8.i0;
                List listR0 = rp8.r0((CharSequence) aj0Var.T0(p25.a), new char[]{','});
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listR0) {
                    if (!rp8.e0((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ww6Var.getClass();
                objP2 = ww6.m(arrayList);
                b33Var.k0(objP2);
            }
            final List list = (List) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    fe8 fe8Var = (fe8) obj3;
                    if (!fe8Var.h0 && !set.contains(fe8Var.X)) {
                        arrayList2.add(obj3);
                    }
                }
                r98 r98Var = new r98();
                r98Var.addAll(arrayList2);
                b33Var.k0(r98Var);
                objP3 = r98Var;
            }
            final r98 r98Var2 = (r98) objP3;
            final k76 k76Var = (k76) b33Var.k(i89.a);
            final z83 z83Var = (z83) b33Var.k(jg1.m);
            final float fD0 = ((r02) b33Var.k(jg1.i)).D0(56.0f);
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = fo0.i(-1, b33Var);
            }
            final b86 b86Var = (b86) objP4;
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = wl1.i(0.0f, b33Var);
            }
            final a86 a86Var = (a86) objP5;
            String strI = un9.i(R.string.lyrics_priority, b33Var);
            String strI2 = un9.i(R.string.close, b33Var);
            Object objP6 = b33Var.P();
            if (objP6 == obj) {
                objP6 = new bv4((byte) 15);
                b33Var.k0(objP6);
            }
            s22.a(strI, null, r55.Y(new d22(strI2, false, false, (f13) objP6, 124)), f13Var, null, false, rw.Y(-1650873774, new x13() { // from class: m35
                @Override // defpackage.x13
                public final Object d(Object obj4, Object obj5, Object obj6) {
                    r98 r98Var3;
                    ll5 ll5VarA0;
                    Object r35Var;
                    hl3 hl3Var;
                    float f;
                    r98 r98Var4;
                    fe8 fe8Var2;
                    b86 b86Var2;
                    m35 m35Var = this;
                    ne1 ne1Var = t.M0;
                    ne1 ne1Var2 = t.P0;
                    ne1 ne1Var3 = t.N0;
                    ne1 ne1Var4 = t.O0;
                    lf1 lf1Var2 = (lf1) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    ((la1) obj4).getClass();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        String strI3 = un9.i(R.string.lyrics_priority_hint, b33Var2);
                        b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).j, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                        k76 k76Var2 = k76Var;
                        z69.b(strI3, null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var2, 0, 0, 131066);
                        il5 il5Var = il5.b;
                        d6.j(b33Var2, l68.h(il5Var, 10.0f));
                        ll5 ll5VarH = l68.h(il5Var, 300.0f);
                        lq7 lq7VarE = st3.E(b33Var2);
                        b86 b86Var3 = b86Var;
                        ll5 ll5VarN = st3.N(ll5VarH, lq7VarE, b86Var3.h() < 0, 12);
                        ka1 ka1VarA = ia1.a(new ys(8.0f, true, new qi0((byte) 6)), t.v0, b33Var2, 6);
                        float f2 = 8.0f;
                        int iHashCode = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM = b33Var2.m();
                        ll5 ll5VarB = bi1.B(b33Var2, ll5VarN);
                        ff1.l.getClass();
                        b33Var2.e0();
                        boolean z = b33Var2.T;
                        do3 do3Var = p74.W0;
                        if (z) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var4, ka1VarA);
                        nl8.B(b33Var2, ne1Var3, sb6VarM);
                        fo0.t(iHashCode, b33Var2, ne1Var2, b33Var2);
                        nl8.B(b33Var2, ne1Var, ll5VarB);
                        b33Var2.b0(-480959680);
                        r98 r98Var5 = r98Var2;
                        ListIterator listIterator = r98Var5.listIterator();
                        int i3 = 0;
                        while (true) {
                            uj8 uj8Var = (uj8) listIterator;
                            if (!uj8Var.hasNext()) {
                                b33 b33Var3 = b33Var2;
                                b33Var3.q(false);
                                b33Var3.q(true);
                                break;
                            }
                            Object next = uj8Var.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                r55.l0();
                                throw null;
                            }
                            fe8 fe8Var3 = (fe8) next;
                            boolean z2 = i3 == b86Var3.h();
                            ll5 ll5VarH2 = l68.h(l68.f(il5Var, 1.0f), 48.0f);
                            a86 a86Var2 = a86Var;
                            ListIterator listIterator2 = listIterator;
                            zh0 zh0Var = kf1.a;
                            b86 b86Var4 = b86Var3;
                            if (z2) {
                                b33Var2.b0(-408504285);
                                Object objP7 = b33Var2.P();
                                if (objP7 == zh0Var) {
                                    r98Var3 = r98Var5;
                                    objP7 = new m22(a86Var2, (byte) 7);
                                    b33Var2.k0(objP7);
                                } else {
                                    r98Var3 = r98Var5;
                                }
                                ll5VarA0 = sg0.a0(il5Var, (h13) objP7);
                                b33Var2.q(false);
                            } else {
                                r98Var3 = r98Var5;
                                b33Var2.b0(-408502845);
                                b33Var2.q(false);
                                ll5VarA0 = il5Var;
                            }
                            ll5 ll5VarC = ll5VarH2.c(ll5VarA0);
                            boolean zH = b33Var2.h(z2);
                            Object objP8 = b33Var2.P();
                            if (zH || objP8 == zh0Var) {
                                objP8 = new x10((byte) 12, z2);
                                b33Var2.k0(objP8);
                            }
                            ll5 ll5VarH0 = rr5.h0(bi1.h(rr5.B(yd5.C(ll5VarC, (h13) objP8), hk7.b(f2)), k76Var2.b, oz.z), f2, 0.0f, 2);
                            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                            int iHashCode2 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM2 = b33Var2.m();
                            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH0);
                            ff1.l.getClass();
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var4, el7VarA);
                            nl8.B(b33Var2, ne1Var3, sb6VarM2);
                            fo0.t(iHashCode2, b33Var2, ne1Var2, b33Var2);
                            nl8.B(b33Var2, ne1Var, ll5VarB2);
                            ll5 ll5VarM = l68.m(il5Var, 40.0f);
                            boolean zE = b33Var2.e(fe8Var3.ordinal());
                            z83 z83Var2 = z83Var;
                            boolean zI = zE | b33Var2.i(z83Var2);
                            List list2 = list;
                            boolean zI2 = zI | b33Var2.i(list2);
                            aj0 aj0Var2 = aj0Var;
                            boolean zI3 = zI2 | b33Var2.i(aj0Var2);
                            float f3 = fD0;
                            boolean zD = zI3 | b33Var2.d(f3);
                            Object objP9 = b33Var2.P();
                            if (zD || objP9 == zh0Var) {
                                r98 r98Var6 = r98Var3;
                                hl3Var = null;
                                f = 8.0f;
                                r35Var = new r35(r98Var6, fe8Var3, z83Var2, b86Var4, a86Var2, list2, aj0Var2, f3);
                                r98Var4 = r98Var6;
                                fe8Var2 = fe8Var3;
                                b86Var2 = b86Var4;
                                b33Var2.k0(r35Var);
                            } else {
                                r35Var = objP9;
                                b86Var2 = b86Var4;
                                r98Var4 = r98Var3;
                                fe8Var2 = fe8Var3;
                                hl3Var = null;
                                f = 8.0f;
                            }
                            ll5 ll5VarB3 = xt8.b(ll5VarM, fe8Var2, (PointerInputEventHandler) r35Var);
                            b85 b85VarC = de0.c(t.n0, false);
                            int iHashCode3 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM3 = b33Var2.m();
                            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarB3);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var4, b85VarC);
                            nl8.B(b33Var2, ne1Var3, sb6VarM3);
                            fo0.t(iHashCode3, b33Var2, ne1Var2, b33Var2);
                            nl8.B(b33Var2, ne1Var, ll5VarB4);
                            e86 e86Var = di3.a;
                            b33 b33Var4 = b33Var2;
                            float f4 = f;
                            fe8 fe8Var4 = fe8Var2;
                            fi3.a(wl1.f(hl3Var, "drag"), null, l68.m(il5Var, 22.0f), k76Var2.f, b33Var4, 432, 0);
                            fo0.w(b33Var4, true, il5Var, f4, b33Var4);
                            z69.b(fe8Var4 == fe8.k0 ? "Better Lyrics" : fe8Var4.Y, null, k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(i89.b)).d, b33Var4, 0, 0, 131066);
                            b33Var4.q(true);
                            f2 = f4;
                            i3 = i4;
                            listIterator = listIterator2;
                            b86Var3 = b86Var2;
                            r98Var5 = r98Var4;
                            b33Var2 = b33Var4;
                            m35Var = this;
                        }
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 1572912 | ((i2 << 9) & 7168), 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n35(this, f13Var, i, b2);
        }
    }

    public final void e(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1865325209);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            ll5 ll5VarJ0 = rr5.j0(st3.N(il5.b, st3.E(b33Var), false, 14), 0.0f, 0.0f, 0.0f, yz7Var.a.h.a() + 16.0f + 0.0f, 7);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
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
            am7.j(Integer.valueOf(R.string.settings_sec_lyrics_sources), 0.0f, eh9.d, b33Var, 384);
            am7.j(Integer.valueOf(R.string.settings_sec_lyrics_look), 0.0f, eh9.e, b33Var, 384);
            am7.j(Integer.valueOf(R.string.settings_sec_lyrics_where), 0.0f, eh9.f, b33Var, 384);
            am7.j(Integer.valueOf(R.string.settings_sec_lyrics_more), 0.0f, rw.Y(-618716779, new q(yz7Var, b2), b33Var), b33Var, 384);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(this, yz7Var, i, (byte) 19);
        }
    }

    public final void f(f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(880801567);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(f13Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            pj8 pj8VarV1 = aj0Var.v1(p25.b, b33Var, 0);
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strI = un9.i(R.string.lyrics_providers, b33Var);
            String strI2 = un9.i(R.string.close, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new bv4((byte) 16);
                b33Var.k0(objP);
            }
            s22.a(strI, null, r55.Y(new d22(strI2, false, false, (f13) objP, 124)), f13Var, null, false, rw.Y(1539991590, new o35(k76Var, pj8VarV1, aj0Var), b33Var), b33Var, 1572912 | ((i2 << 9) & 7168), 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n35(this, f13Var, i, b2);
        }
    }

    public final void g(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-434861426);
        int i2 = i & 1;
        if (b33Var.S(i2, i2 != 0)) {
            aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            du6 du6Var = p25.l;
            hl3 hl3Var = tq1.q;
            e86 e86Var = di3.a;
            am7.m(aj0Var, du6Var, R.string.lyrics_small_line, null, wl1.f(hl3Var, "lyrics"), false, false, null, false, null, b33Var, 0, 8168);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l35(this, i, (byte) 3);
        }
    }

    public final void h(int i, lf1 lf1Var) {
        boolean z;
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1432207641);
        if (b33Var.S(i & 1, (i & 3) != 2)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            hl3 hl3Var = tq1.q;
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(hl3Var, "lyrics");
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new yv4(zq5Var, (byte) 24);
                b33Var.k0(objP3);
            }
            am7.a(R.string.lyrics_providers, null, hl3VarF, false, null, null, (f13) objP3, b33Var, 100663296, 250);
            String strI = un9.i(R.string.lyrics_priority_hint, b33Var);
            hl3 hl3VarF2 = wl1.f(hl3Var, "lyrics");
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = new yv4(zq5Var2, (byte) 25);
                b33Var.k0(objP4);
            }
            am7.a(R.string.lyrics_priority, strI, hl3VarF2, false, null, null, (f13) objP4, b33Var, 100663296, 248);
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(1962021058);
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new yv4(zq5Var, (byte) 26);
                    b33Var.k0(objP5);
                }
                f((f13) objP5, b33Var, 54);
                z = false;
            } else {
                z = false;
                b33Var.b0(693150057);
            }
            b33Var.q(z);
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                b33Var.b0(1962023130);
                Object objP6 = b33Var.P();
                if (objP6 == zh0Var) {
                    objP6 = new yv4(zq5Var2, (byte) 27);
                    b33Var.k0(objP6);
                }
                c((f13) objP6, b33Var, 54);
                z2 = false;
            } else {
                z2 = false;
                b33Var.b0(693206601);
            }
            b33Var.q(z2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l35(this, i, (byte) 2);
        }
    }
}
