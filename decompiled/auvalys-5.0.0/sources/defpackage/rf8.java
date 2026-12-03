package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rf8 {
    public static volatile boolean b;
    public static final rf8 a = new rf8();
    public static final e86 c = n62.N(Boolean.FALSE);
    public static final iq1 d = new iq1(0.2f, 0.0f, 0.0f, 1.0f);
    public static final iq1 e = new iq1(0.3f, 1.45f, 0.55f, 1.0f);
    public static final iq1 f = new iq1(0.4f, 0.0f, 1.0f, 1.0f);

    public final void a(ce1 ce1Var, lf1 lf1Var, int i) {
        rf8 rf8Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(179540209);
        byte b2 = 0;
        byte b3 = 18;
        if (b33Var.S(i & 1, (i & 19) != 18)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = Boolean.valueOf(b);
                b33Var.k0(objP);
            }
            boolean zBooleanValue = ((Boolean) objP).booleanValue();
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                if (b) {
                    c.setValue(Boolean.TRUE);
                }
                objP2 = n62.N(Boolean.valueOf(b));
                b33Var.k0(objP2);
            }
            zq5 zq5Var = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N(Boolean.valueOf(b));
                b33Var.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                b33Var.b0(1448362328);
                mp2 mp2Var = l68.c;
                Object objP4 = b33Var.P();
                if (objP4 == zh0Var) {
                    objP4 = new xq7(zq5Var, b3);
                    b33Var.k0(objP4);
                }
                ll5 ll5VarC = yd5.C(mp2Var, (h13) objP4);
                b85 b85VarC = de0.c(t.j0, true);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarC);
                ff1.l.getClass();
                do3 do3Var = p74.W0;
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, t.O0, b85VarC);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                ce1Var.l(b33Var, 6);
                b33Var.q(true);
                b33Var.q(false);
            } else {
                b33Var.b0(1448601617);
                b33Var.q(false);
            }
            if (!((Boolean) zq5Var.getValue()).booleanValue() || zBooleanValue) {
                b33Var.b0(1448952785);
                b33Var.q(false);
            } else {
                b33Var.b0(1448642382);
                dj9 dj9Var = dj9.a;
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new pf8(2, null, b2);
                    b33Var.k0(objP5);
                }
                mj7.W(b33Var, (v13) objP5, dj9Var);
                b33Var.q(false);
            }
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                rf8Var = this;
                b33Var.b0(1449174001);
                b33Var.q(false);
            } else {
                b33Var.b0(1448978918);
                Object objP6 = b33Var.P();
                if (objP6 == zh0Var) {
                    objP6 = new y68(zq5Var2, (byte) 12);
                    b33Var.k0(objP6);
                }
                f13 f13Var = (f13) objP6;
                Object objP7 = b33Var.P();
                if (objP7 == zh0Var) {
                    objP7 = new y68(zq5Var, (byte) 13);
                    b33Var.k0(objP7);
                }
                rf8Var = this;
                rf8Var.c(f13Var, (f13) objP7, b33Var, 438, 0);
                b33Var.q(false);
            }
        } else {
            rf8Var = this;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(rf8Var, ce1Var, i, (byte) 27);
        }
    }

    public final void b(final String str, final b89 b89Var, final long j, final f13 f13Var, final float f2, final float f3, final float f4, final float f5, final float f6, lf1 lf1Var, final int i) {
        b33 b33Var;
        final float f7;
        final float[] fArr;
        final float f8;
        final float f9;
        int i2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(340482184);
        int i3 = i | (b33Var2.f(j) ? 256 : 128);
        boolean z = false;
        if (b33Var2.S(i3 & 1, (38347923 & i3) != 38347922)) {
            l79 l79VarH = qp8.h(0, 6, 0, b33Var2);
            r02 r02Var = (r02) b33Var2.k(jg1.i);
            boolean zG = b33Var2.g(r02Var);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                c79 c79VarA = l79.a(l79VarH, str, b89Var, 0L, 996);
                b33Var2.k0(c79VarA);
                objP = c79VarA;
            }
            c79 c79Var = (c79) objP;
            boolean zG2 = b33Var2.g(c79Var);
            Object objP2 = b33Var2.P();
            Object obj = objP2;
            if (zG2 || objP2 == zh0Var) {
                int length = str.length();
                float[] fArr2 = new float[length];
                for (int i4 = 0; i4 < length; i4++) {
                    fArr2[i4] = c79Var.f(i4, true);
                }
                b33Var2.k0(fArr2);
                obj = fArr2;
            }
            float[] fArr3 = (float[]) obj;
            float fD0 = r02Var.D0(f5 + 0.0f);
            float fD02 = r02Var.D0(f6 + 0.0f);
            float length2 = (str.length() - 1) / 2.0f;
            long jA = f72.a(r02Var.j0((int) (c79Var.c >> 32)), r02Var.j0((int) (c79Var.c & 4294967295L)));
            mp2 mp2Var = l68.a;
            float fB = h72.b(jA);
            float fA = h72.a(jA);
            il5 il5Var = il5.b;
            ll5 ll5VarN = l68.n(il5Var, fB, fA);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarN);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            b33Var2.b0(2031291933);
            int length3 = str.length();
            int i5 = 0;
            b33 b33Var3 = b33Var2;
            while (i5 < length3) {
                String strValueOf = String.valueOf(str.charAt(i5));
                boolean zE = b33Var3.e(i5) | b33Var3.i(fArr3) | b33Var3.d(length2) | b33Var3.d(fD02) | b33Var3.d(fD0);
                Object objP3 = b33Var3.P();
                if (zE || objP3 == zh0Var) {
                    f7 = fD02;
                    final int i6 = i5;
                    fArr = fArr3;
                    f8 = fD0;
                    f9 = length2;
                    h13 h13Var = new h13() { // from class: nf8
                        @Override // defpackage.h13
                        public final Object b(Object obj2) {
                            z63 z63Var = (z63) obj2;
                            z63Var.getClass();
                            rf8 rf8Var = rf8.a;
                            float fFloatValue = ((Number) f13Var.a()).floatValue();
                            int i7 = i6;
                            float f10 = i7;
                            float fA2 = v62.A((fFloatValue - ((f3 * f10) + f2)) / f4, 0.0f, 1.0f);
                            float fE = 1.0f - rf8.d.e(fA2);
                            z63Var.s(((f10 - f9) * f7 * fE) + fArr[i7]);
                            z63Var.f(fE * f8);
                            float f11 = fA2 / 0.7f;
                            z63Var.m(f11 <= 1.0f ? f11 : 1.0f);
                            return dj9.a;
                        }
                    };
                    i2 = i6;
                    b33Var3.k0(h13Var);
                    objP3 = h13Var;
                } else {
                    f7 = fD02;
                    i2 = i5;
                    fArr = fArr3;
                    f8 = fD0;
                    f9 = length2;
                }
                b33 b33Var4 = b33Var3;
                z69.b(strValueOf, yd5.C(il5Var, (h13) objP3), j, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var4, i3 & 896, 12610560, 106488);
                b33Var3 = b33Var4;
                i5 = i2 + 1;
                fArr3 = fArr;
                length2 = f9;
                fD02 = f7;
                fD0 = f8;
                i3 = i3;
                length3 = length3;
                il5Var = il5Var;
                zh0Var = zh0Var;
                z = false;
            }
            b33Var3.q(z);
            b33Var3.q(true);
            b33Var = b33Var3;
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, b89Var, j, f13Var, f2, f3, f4, f5, f6, i) { // from class: of8
                public final /* synthetic */ String Y;
                public final /* synthetic */ b89 Z;
                public final /* synthetic */ long h0;
                public final /* synthetic */ f13 i0;
                public final /* synthetic */ float j0;
                public final /* synthetic */ float k0;
                public final /* synthetic */ float l0;
                public final /* synthetic */ float m0;
                public final /* synthetic */ float n0;

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT0 = o42.t0(920349751);
                    this.X.b(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, (lf1) obj2, iT0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(f13 f13Var, f13 f13Var2, lf1 lf1Var, final int i, final int i2) {
        final f13 f13Var3;
        int i3;
        f13 f13Var4;
        final f13 f13Var5;
        zb7 zb7VarU;
        final f13 f13Var6;
        final f13 f13Var7;
        long j;
        Object tg7Var;
        Object obj = kf1.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(700344879);
        int i4 = i2 & 1;
        byte b2 = 2;
        if (i4 != 0) {
            i3 = i | 6;
            f13Var3 = f13Var;
        } else if ((i & 6) == 0) {
            f13Var3 = f13Var;
            i3 = i | (b33Var.i(f13Var3) ? 4 : 2);
        } else {
            f13Var3 = f13Var;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                f13Var4 = f13Var2;
                i3 |= b33Var.i(f13Var4) ? 32 : 16;
            }
            if (b33Var.S(i3 & 1, (i3 & 19) == 18)) {
                b33Var.V();
                f13Var5 = f13Var4;
            } else {
                if (i4 != 0) {
                    Object objP = b33Var.P();
                    if (objP == obj) {
                        objP = new su7((byte) 25);
                        b33Var.k0(objP);
                    }
                    f13Var6 = (f13) objP;
                } else {
                    f13Var6 = f13Var3;
                }
                if (i5 != 0) {
                    Object objP2 = b33Var.P();
                    if (objP2 == obj) {
                        objP2 = new su7((byte) 26);
                        b33Var.k0(objP2);
                    }
                    f13Var7 = (f13) objP2;
                } else {
                    f13Var7 = f13Var4;
                }
                Object objP3 = b33Var.P();
                if (objP3 == obj) {
                    objP3 = n62.N(Boolean.valueOf(!b));
                    b33Var.k0(objP3);
                }
                zq5 zq5Var = (zq5) objP3;
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    zb7 zb7VarU2 = b33Var.u();
                    if (zb7VarU2 != null) {
                        final byte b3 = 1;
                        zb7VarU2.d = new v13(this) { // from class: mf8
                            public final /* synthetic */ rf8 Y;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                this.Y = this;
                            }

                            @Override // defpackage.v13
                            public final Object l(Object obj2, Object obj3) {
                                byte b4 = b3;
                                dj9 dj9Var = dj9.a;
                                int i6 = i;
                                switch (b4) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int iT0 = o42.t0(i6 | 1);
                                        this.Y.c(f13Var6, f13Var7, (lf1) obj2, iT0, i2);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int iT02 = o42.t0(i6 | 1);
                                        this.Y.c(f13Var6, f13Var7, (lf1) obj2, iT02, i2);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        return;
                    }
                    return;
                }
                Context context = (Context) b33Var.k(ch.b);
                Object objP4 = b33Var.P();
                if (objP4 == obj) {
                    try {
                        tg7Var = Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    Object objValueOf = Float.valueOf(1.0f);
                    if (tg7Var instanceof tg7) {
                        tg7Var = objValueOf;
                    }
                    objP4 = Float.valueOf(((Number) tg7Var).floatValue());
                    b33Var.k0(objP4);
                }
                float fFloatValue = ((Number) objP4).floatValue();
                boolean z = fFloatValue == 0.0f;
                Object objP5 = b33Var.P();
                if (objP5 == obj) {
                    objP5 = wl1.i(1060.0f, b33Var);
                }
                a86 a86Var = (a86) objP5;
                Object objP6 = b33Var.P();
                if (objP6 == obj) {
                    objP6 = rr5.a(0.0f);
                    b33Var.k0(objP6);
                }
                um umVar = (um) objP6;
                Object objP7 = b33Var.P();
                if (objP7 == obj) {
                    objP7 = n62.N(Boolean.valueOf(!z));
                    b33Var.k0(objP7);
                }
                zq5 zq5Var2 = (zq5) objP7;
                dj9 dj9Var = dj9.a;
                boolean zI = ((i3 & 14) == 4) | b33Var.i(umVar) | ((i3 & 112) == 32);
                Object objP8 = b33Var.P();
                if (zI || objP8 == obj) {
                    f13 f13Var8 = f13Var6;
                    f13 f13Var9 = f13Var7;
                    objP8 = new qf8(z, a86Var, fFloatValue, f13Var8, umVar, f13Var9, zq5Var2, zq5Var, null);
                    f13Var6 = f13Var8;
                    f13Var7 = f13Var9;
                    b33Var.k0(objP8);
                }
                mj7.W(b33Var, (v13) objP8, dj9Var);
                Object objP9 = b33Var.P();
                if (objP9 == obj) {
                    objP9 = new bq4(a86Var, b2);
                    b33Var.k0(objP9);
                }
                f13 f13Var10 = (f13) objP9;
                Context context2 = (Context) b33Var.k(ch.b);
                Resources resources = (Resources) b33Var.k(ch.c);
                Resources.Theme theme = context2.getTheme();
                int i6 = ig7.a;
                long color = resources.getColor(R.color.window, theme) << 32;
                long color2 = ((Resources) b33Var.k(r4)).getColor(R.color.accent, ((Context) b33Var.k(r2)).getTheme()) << 32;
                boolean zW = sg0.W(b33Var);
                boolean zH = b33Var.h(zW);
                Object objP10 = b33Var.P();
                if (zH || objP10 == obj) {
                    if (zW) {
                        List list = s50.a;
                        j = -4294967296L;
                    } else {
                        List list2 = s50.a;
                        j = -64710545671979008L;
                    }
                    long j2 = j;
                    objP10 = new q50(j2, j2);
                    b33Var.k0(objP10);
                }
                q50 q50Var = (q50) objP10;
                boolean zF = b33Var.f(color);
                Object objP11 = b33Var.P();
                if (zF || objP11 == obj) {
                    objP11 = new q50(color, color);
                    b33Var.k0(objP11);
                }
                q50 q50Var2 = (q50) objP11;
                if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                    color2 = color;
                }
                Object objP12 = b33Var.P();
                if (objP12 == obj) {
                    objP12 = dx2.a(aq.k0);
                    b33Var.k0(objP12);
                }
                aw2 aw2Var = (aw2) objP12;
                Object objP13 = b33Var.P();
                if (objP13 == obj) {
                    objP13 = new b89(0L, hk8.h(36), ax2.m0, aw2Var, hk8.g(-0.6d), null, 0, hk8.h(42), null, 16645977);
                    b33Var.k0(objP13);
                }
                b89 b89Var = (b89) objP13;
                Object objP14 = b33Var.P();
                if (objP14 == obj) {
                    objP14 = new b89(0L, hk8.h(11), ax2.k0, aw2Var, hk8.m(8589934592L, 0.46f), null, 0, hk8.h(14), null, 16645977);
                    b33Var.k0(objP14);
                }
                b89 b89Var2 = (b89) objP14;
                il5 il5Var = il5.b;
                mp2 mp2Var = l68.c;
                ll5 ll5VarH = bi1.h(mp2Var, color, oz.z);
                Object objP15 = b33Var.P();
                if (objP15 == obj) {
                    objP15 = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP15;
                Object objP16 = b33Var.P();
                byte b4 = 27;
                if (objP16 == obj) {
                    objP16 = new su7(b4);
                    b33Var.k0(objP16);
                }
                ll5 ll5VarY = eh9.Y(ll5VarH, aq5Var, null, false, null, null, (f13) objP16, 28);
                nb0 nb0Var = t.n0;
                b85 b85VarC = de0.c(nb0Var, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
                ff1.l.getClass();
                f13 f13Var11 = p74.W0;
                b33Var.e0();
                long j3 = color2;
                if (b33Var.T) {
                    b33Var.l(f13Var11);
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
                boolean zI2 = b33Var.i(umVar);
                Object objP17 = b33Var.P();
                if (zI2 || objP17 == obj) {
                    objP17 = new cc1(umVar, (byte) 19);
                    b33Var.k0(objP17);
                }
                ll5 ll5VarC = yd5.C(mp2Var, (h13) objP17);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var11);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC2);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, il5Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var11);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, ka1VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB3);
                rf8 rf8Var = a;
                ll5 ll5VarN = l68.n(il5Var, 112.0f, 104.0f);
                if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                    q50Var = q50Var2;
                }
                de0.a(y06.K(ll5VarN, new y97(f13Var10, q50Var, (byte) 27)), b33Var, 0);
                d6.j(b33Var, l68.h(il5Var, 18.0f));
                rf8Var.b("Auvalys", b89Var, j3, f13Var10, 440.0f, 37.5f, 380.0f, 16.0f, 0.0f, b33Var, 920349750);
                d6.j(b33Var, l68.h(il5Var, 4.0f));
                rf8Var.b("MUSIC", b89Var2, p81.c(j3, 0.62f), f13Var10, 700.0f, 0.0f, 360.0f, 6.0f, 7.0f, b33Var, 920349750);
                u06.w(b33Var, true, true, true);
                f13Var3 = f13Var6;
                f13Var5 = f13Var7;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                final byte b5 = 0;
                zb7VarU.d = new v13(this) { // from class: mf8
                    public final /* synthetic */ rf8 Y;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.Y = this;
                    }

                    @Override // defpackage.v13
                    public final Object l(Object obj2, Object obj3) {
                        byte b42 = b5;
                        dj9 dj9Var2 = dj9.a;
                        int i62 = i;
                        switch (b42) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iT0 = o42.t0(i62 | 1);
                                this.Y.c(f13Var3, f13Var5, (lf1) obj2, iT0, i2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iT02 = o42.t0(i62 | 1);
                                this.Y.c(f13Var3, f13Var5, (lf1) obj2, iT02, i2);
                                break;
                        }
                        return dj9Var2;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        f13Var4 = f13Var2;
        if (b33Var.S(i3 & 1, (i3 & 19) == 18)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }
}
