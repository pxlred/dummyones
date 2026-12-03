package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.materialkolor.DynamicColorSchemeKt;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class i89 {
    public static final rb2 a = new rb2(new f79((byte) 3), (byte) 1);
    public static final rb2 b = new rb2(new f79((byte) 4), (byte) 1);
    public static final rb2 c = new rb2(new f79((byte) 5), (byte) 1);
    public static final aj4 d;

    static {
        xi4.a(0.5f);
        d = new aj4(0.5f, 0, 0);
        hk8.h(11);
    }

    public static final void a(ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var;
        byte b2;
        p81 p81Var;
        b91 b91VarD;
        x81 x81Var;
        long jD;
        pj8 pj8Var;
        pj8 pj8Var2;
        k76 k76VarA;
        pj8 pj8Var3;
        boolean z;
        boolean z2;
        boolean z3;
        b91 b91Var;
        k76 k76Var;
        zh0 zh0Var;
        rb2 rb2Var;
        e42 e42Var;
        boolean z4;
        Object tg7Var;
        boolean z5;
        ez4 ez4Var;
        long j;
        b91 b91VarE;
        boolean z6;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1558214670);
        if (b33Var2.S(i & 1, (i & 3) != 2)) {
            rb2 rb2Var2 = ch.b;
            aj0 aj0Var = y76.D((Context) b33Var2.k(rb2Var2)).e;
            pj8 pj8VarV1 = aj0Var.v1(cz4.k, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(cz4.g, b33Var2, 0);
            pj8 pj8VarV13 = aj0Var.v1(cz4.h, b33Var2, 0);
            pj8 pj8VarV14 = aj0Var.v1(cz4.m, b33Var2, 0);
            pj8 pj8VarV15 = aj0Var.v1(cz4.n, b33Var2, 0);
            pj8 pj8VarV16 = aj0Var.v1(cz4.a, b33Var2, 0);
            pj8 pj8VarV17 = aj0Var.v1(cz4.e, b33Var2, 0);
            pj8 pj8VarV18 = aj0Var.v1(cz4.z, b33Var2, 0);
            boolean zW = sg0.W(b33Var2);
            int iOrdinal = ((j89) pj8VarV1.getValue()).ordinal();
            b2 = 12;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    zW = false;
                } else {
                    if (iOrdinal != 2 && iOrdinal != 3) {
                        k91.d();
                        return;
                    }
                    zW = true;
                }
            }
            boolean z7 = ((j89) pj8VarV1.getValue()) == j89.h0;
            if (((x81) pj8VarV12.getValue()) == x81.Y) {
                fn1 fn1Var = fn1.a;
                p81Var = (p81) fn1.b.getValue();
            } else {
                p81Var = null;
            }
            x81 x81Var2 = (x81) pj8VarV12.getValue();
            int iIntValue = ((Number) pj8VarV13.getValue()).intValue();
            x81Var2.getClass();
            Integer numValueOf = (x81Var2 != x81.Z || iIntValue == 0 || (16777215 & iIntValue) == 12739135) ? null : Integer.valueOf(iIntValue);
            if (numValueOf == null) {
                numValueOf = p81Var != null ? Integer.valueOf(k75.v0(p81Var.a)) : null;
            }
            if (numValueOf != null) {
                b33Var2.b0(-765505734);
                b91VarD = d(numValueOf.intValue(), b33Var2, zW);
                b33Var2.q(false);
            } else {
                b33Var2.b0(-765447020);
                b33Var2.q(false);
                b91VarD = null;
            }
            e42 e42Var2 = (e42) pj8VarV16.getValue();
            e42 e42Var3 = e42.Y;
            boolean z8 = e42Var2 == e42Var3;
            boolean zH = b33Var2.h(zW) | b33Var2.h(z7) | b33Var2.e(((x81) pj8VarV12.getValue()).ordinal()) | b33Var2.g(p81Var) | b33Var2.g(b91VarD);
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (zH || objP == zh0Var2) {
                x81 x81Var3 = (x81) pj8VarV12.getValue();
                x81Var3.getClass();
                k76 k76VarC = c(zW, z7);
                if (p81Var != null) {
                    x81Var = x81Var3;
                    jD = u02.q0.i(0.35f, 0.55f, 0.55f, p81Var.a);
                } else {
                    x81Var = x81Var3;
                    jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
                }
                int iOrdinal2 = x81Var.ordinal();
                if (iOrdinal2 == 0) {
                    pj8Var = pj8VarV14;
                    pj8Var2 = pj8VarV15;
                    objP = k76VarC;
                    b33Var2.k0(objP);
                } else {
                    if (iOrdinal2 == 1) {
                        pj8Var = pj8VarV14;
                        if (b91VarD == null) {
                            k76VarA = k76.a(k76VarC, 0L, 0L, 0L, 0L, jD, 4063231);
                        } else {
                            long j2 = b91VarD.a;
                            pj8Var2 = pj8VarV15;
                            objP = k76.a(k76VarC, j2, p81.c(j2, zW ? 0.18f : 0.14f), b91VarD.b, b91VarD.j, jD, 3964031);
                            b33Var2.k0(objP);
                        }
                    } else {
                        if (iOrdinal2 != 2) {
                            k91.d();
                            return;
                        }
                        if (b91VarD != null) {
                            pj8Var = pj8VarV14;
                            long j3 = b91VarD.a;
                            k76VarA = k76.a(k76VarC, j3, p81.c(j3, zW ? 0.18f : 0.14f), b91VarD.b, b91VarD.j, 0L, 4095103);
                        }
                        pj8Var = pj8VarV14;
                        pj8Var2 = pj8VarV15;
                        objP = k76VarC;
                        b33Var2.k0(objP);
                    }
                    objP = k76VarA;
                    pj8Var2 = pj8VarV15;
                    b33Var2.k0(objP);
                }
            } else {
                pj8Var = pj8VarV14;
                pj8Var2 = pj8VarV15;
            }
            k76 k76Var2 = (k76) objP;
            boolean zG = b33Var2.g((String) pj8Var.getValue()) | b33Var2.e(((Number) pj8Var2.getValue()).intValue());
            Object objP2 = b33Var2.P();
            if (zG || objP2 == zh0Var2) {
                n69 n69Var = aq.j0;
                String str = (String) pj8Var.getValue();
                n69Var.getClass();
                aw2 aw2VarA = dx2.a(n69.v(str));
                int iB = v62.B(((Number) pj8Var2.getValue()).intValue(), -3, 3);
                aw2VarA.getClass();
                long jH = hk8.h(34);
                long jH2 = hk8.h(40);
                ax2 ax2Var = ax2.l0;
                b89 b89Var = new b89(0L, jH, ax2Var, null, hk8.g(-0.4d), null, 0, jH2, null, 16646009);
                b89 b89Var2 = new b89(0L, hk8.h(20), ax2Var, null, 0L, null, 0, hk8.h(26), null, 16646137);
                long jH3 = hk8.h(16);
                long jH4 = hk8.h(22);
                ax2 ax2Var2 = ax2.k0;
                b89 b89Var3 = new b89(0L, jH3, ax2Var2, null, 0L, null, 0, jH4, null, 16646137);
                b89 b89Var4 = new b89(0L, hk8.h(16), ax2.i0, null, 0L, null, 0, hk8.h(24), null, 16646137);
                pj8Var3 = pj8VarV16;
                long jH5 = hk8.h(14);
                long jH6 = hk8.h(20);
                ax2 ax2Var3 = ax2.j0;
                z = z8;
                z2 = z7;
                z3 = zW;
                b91Var = b91VarD;
                k76Var = k76Var2;
                zh0Var = zh0Var2;
                rb2Var = rb2Var2;
                e42Var = e42Var3;
                z4 = true;
                b33Var = b33Var2;
                objP2 = new dh9(f(b89Var, aw2VarA, 0), f(b89Var2, aw2VarA, iB), f(b89Var3, aw2VarA, iB), f(b89Var4, aw2VarA, iB), f(new b89(0L, jH5, ax2Var3, null, 0L, null, 0, jH6, null, 16646137), aw2VarA, iB), f(new b89(0L, hk8.h(11), ax2Var2, null, 0L, null, 0, hk8.h(14), null, 16646137), aw2VarA, iB), f(new b89(0L, hk8.h(20), ax2Var, null, 0L, null, 0, hk8.h(26), null, 16646137), aw2VarA, iB), f(new b89(0L, hk8.h(24), ax2Var, null, 0L, null, 0, hk8.h(30), null, 16646137), aw2VarA, iB), f(new b89(0L, hk8.h(14), ax2Var2, null, 0L, null, 0, hk8.h(20), null, 16646137), aw2VarA, iB), f(new b89(0L, hk8.h(12), ax2Var3, null, 0L, null, 0, hk8.h(16), null, 16646073), aw2VarA, iB), f(new b89(0L, hk8.h(15), ax2Var2, null, 0L, null, 0, hk8.h(20), null, 16646137), aw2VarA, iB), f(new b89(0L, hk8.h(13), ax2Var2, null, 0L, null, 0, hk8.h(16), null, 16646137), aw2VarA, iB), f(new b89(0L, hk8.h(34), ax2.m0, null, hk8.g(-0.3d), null, 0, hk8.h(38), null, 16646009), aw2VarA, iB), f(new b89(0L, hk8.h(28), ax2Var, null, hk8.g(-0.2d), null, 0, hk8.h(34), null, 16646009), aw2VarA, iB));
                b33Var.k0(objP2);
            } else {
                rb2Var = rb2Var2;
                b33Var = b33Var2;
                b91Var = b91VarD;
                z = z8;
                e42Var = e42Var3;
                zh0Var = zh0Var2;
                z2 = z7;
                k76Var = k76Var2;
                pj8Var3 = pj8VarV16;
                z3 = zW;
                z4 = true;
            }
            dh9 dh9Var = (dh9) objP2;
            e42 e42Var4 = e42Var;
            boolean z9 = ((e42) pj8Var3.getValue()) == e42Var4 ? z4 : false;
            rb2 rb2Var3 = w43.a;
            Context context = (Context) b33Var.k(rb2Var);
            e86 e86Var = hb6.a;
            boolean z10 = hb6.a().a;
            boolean z11 = hb6.a().b;
            boolean zE = w43.e(b33Var);
            Object objP3 = b33Var.P();
            zh0 zh0Var3 = zh0Var;
            if (objP3 == zh0Var3) {
                context.getClass();
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                objP3 = Boolean.valueOf(activityManager == null ? z4 : activityManager.isLowRamDevice());
                b33Var.k0(objP3);
            }
            boolean zBooleanValue = ((Boolean) objP3).booleanValue();
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var3) {
                objP4 = n62.N(Boolean.TRUE);
                b33Var.k0(objP4);
            }
            zq5 zq5Var = (zq5) objP4;
            Object objP5 = b33Var.P();
            if (objP5 == zh0Var3) {
                objP5 = fo0.i(0, b33Var);
            }
            b86 b86Var = (b86) objP5;
            ei4 ei4VarG = ((bi4) b33Var.k(mv4.a)).g();
            boolean zI = b33Var.i(ei4VarG);
            Object objP6 = b33Var.P();
            if (zI || objP6 == zh0Var3) {
                objP6 = new s4((Object) ei4VarG, (Object) zq5Var, (Object) b86Var, (byte) 22);
                b33Var.k0(objP6);
            }
            mj7.R(ei4VarG, (h13) objP6, b33Var);
            boolean zE2 = b33Var.e(b86Var.h()) | b33Var.h(zE);
            Object objP7 = b33Var.P();
            if (zE2 || objP7 == zh0Var3) {
                context.getClass();
                try {
                    tg7Var = Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f ? z4 : false);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Boolean bool = Boolean.FALSE;
                if (tg7Var instanceof tg7) {
                    tg7Var = bool;
                }
                objP7 = (Boolean) tg7Var;
                b33Var.k0(objP7);
            }
            boolean zBooleanValue2 = ((Boolean) objP7).booleanValue();
            int i2 = Build.VERSION.SDK_INT;
            x43 x43Var = !z9 ? x43.h0 : (i2 < 31 || !z10) ? x43.Z : (!z11 || i2 < 33 || zBooleanValue || zE || zBooleanValue2 || !((Boolean) zq5Var.getValue()).booleanValue() || z43.a()) ? x43.Y : x43.X;
            boolean zE3 = b33Var.e(((e42) pj8Var3.getValue()).ordinal()) | b33Var.h(((Boolean) pj8VarV17.getValue()).booleanValue()) | b33Var.e(x43Var.ordinal());
            Object objP8 = b33Var.P();
            if (zE3 || objP8 == zh0Var3) {
                objP8 = new ez4(((e42) pj8Var3.getValue()) == e42Var4 ? z4 : false, ((Boolean) pj8VarV17.getValue()).booleanValue(), x43Var);
                b33Var.k0(objP8);
            }
            ez4 ez4Var2 = (ez4) objP8;
            rb2 rb2Var4 = jg1.i;
            r02 v02Var = (r02) b33Var.k(rb2Var4);
            float f = ((qi9) pj8VarV18.getValue()).X;
            boolean zG2 = b33Var.g(v02Var) | b33Var.d(f);
            Object objP9 = b33Var.P();
            if (zG2 || objP9 == zh0Var3) {
                if (f != 1.0f) {
                    v02Var = new v02(v02Var.a() * f, v02Var.w0());
                }
                b33Var.k0(v02Var);
                objP9 = v02Var;
            }
            r02 r02Var = (r02) objP9;
            k76 k76Var3 = k76Var;
            boolean z12 = k76Var3.p;
            long j4 = k76Var3.q;
            long j5 = k76Var3.f;
            if (z12) {
                z5 = z12;
                ez4Var = ez4Var2;
                j = j5;
            } else {
                z5 = z12;
                ez4Var = ez4Var2;
                j = k76Var3.h;
            }
            long j6 = k76Var3.h;
            long j7 = k76Var3.j;
            if (z3) {
                long j8 = k76Var3.k;
                long j9 = k76Var3.e;
                long j10 = k76Var3.a;
                long j11 = z5 ? j5 : j4;
                long j12 = k76Var3.c;
                long j13 = k76Var3.m;
                long j14 = k76Var3.u;
                long j15 = k76Var3.v;
                long j16 = k76Var3.g;
                long j17 = k76Var3.d;
                long j18 = k76Var3.b;
                b91VarE = f91.b(j6, j7, j8, j9, j10, j, j10, j8, j9, j11, j10, j8, j9, j10, j9, j10, j9, j12, j5, 0L, j9, j10, j13, j14, j15, j9, j16, j17, 0L, j18, j18, j12, j8, j18, j10, j10, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 268435456, 65520);
            } else {
                long j19 = k76Var3.k;
                long j20 = k76Var3.e;
                long j21 = k76Var3.a;
                long j22 = z5 ? j5 : j4;
                long j23 = k76Var3.c;
                long j24 = k76Var3.m;
                long j25 = k76Var3.u;
                long j26 = k76Var3.v;
                long j27 = k76Var3.g;
                long j28 = k76Var3.d;
                long j29 = k76Var3.b;
                b91VarE = f91.e(j6, j7, j19, j20, j21, j, j21, j19, j20, j22, j21, j19, j20, j21, j20, j21, j20, j23, j5, 0L, j20, j21, j24, j25, j26, j20, j27, j28, 0L, j29, j29, j23, j19, j29, j21, j23, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 268435456, 65520);
            }
            if (b91Var != null) {
                b33Var.b0(-761350835);
                b91 b91Var2 = b91Var;
                boolean z13 = z3;
                boolean z14 = z2;
                boolean z15 = z;
                boolean zG3 = b33Var.g(b91Var2) | b33Var.h(z13) | b33Var.h(z14) | b33Var.h(z15);
                Object objP10 = b33Var.P();
                if (zG3 || objP10 == zh0Var3) {
                    objP10 = b(b91Var2, z13, z14, z15);
                    b33Var.k0(objP10);
                }
                b91VarE = (b91) objP10;
                z6 = false;
            } else {
                z6 = false;
                b33Var.b0(1499464223);
            }
            b33Var.q(z6);
            b91 b91Var3 = b91VarE;
            b89 b89Var5 = dh9Var.m;
            b89 b89Var6 = dh9Var.n;
            b89 b89Var7 = dh9Var.h;
            b89 b89Var8 = dh9Var.b;
            b89 b89Var9 = dh9Var.g;
            b89 b89Var10 = dh9Var.c;
            b89 b89Var11 = dh9Var.i;
            b89 b89Var12 = dh9Var.d;
            b89 b89Var13 = dh9Var.e;
            b89 b89Var14 = dh9Var.j;
            b89 b89Var15 = dh9Var.k;
            b89 b89Var16 = dh9Var.l;
            b89 b89Var17 = dh9Var.f;
            st3.d(rb2Var4.a(r02Var), rw.Y(1287506738, new lb(b91Var3, new rh9(b89Var5, b89Var5, b89Var6, b89Var6, b89Var7, b89Var8, b89Var9, b89Var10, b89Var11, b89Var12, b89Var13, b89Var14, b89Var15, b89Var16, b89Var17, b89Var5, b89Var5, b89Var6, b89Var6, b89Var7, b89Var8, b89Var9, b89Var10, b89Var11, b89Var12, b89Var13, b89Var14, b89Var15, b89Var16, b89Var17), k76Var3, dh9Var, ez4Var, (j46) b33Var.k(k46.a), ce1Var, pj8VarV17), b33Var), b33Var, 56);
        } else {
            b33Var = b33Var2;
            b2 = 12;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xh2(ce1Var, i, b2);
        }
    }

    public static final b91 b(b91 b91Var, boolean z, boolean z2, boolean z3) {
        b91Var.getClass();
        b91 b91VarA = z3 ? z ? b91.a(b91Var, 3386706915487645696L, 1729382252615303168L, 2305843004918726656L, 3026418945298006016L, 1152921500311879680L, 648518342046384128L, 2013265919, 65520) : b91.a(b91Var, 3682564702585487360L, -7349874596163616768L, -5476377151177490432L, -3674937300229292032L, -9151314447111815168L, 7421932181611610112L, 2013265919, 65520) : b91Var;
        return z2 ? b91.a(b91VarA, 0L, 0L, 0L, 0L, 0L, 0L, -40961, 65535) : b91VarA;
    }

    public static final k76 c(boolean z, boolean z2) {
        return !z ? new k76(-2824679731494912L, -4294967296L, p81.c(-68098158177026048L, 0.08f), p81.c(-68098158177026048L, 0.07f), -2824679731494912L, p81.c(-68098158177026048L, 0.4f), -4294967296L, -2543209049751552L, -4541124756635648L, 180224) : z2 ? new k76(-72057594037927936L, -68948110730067968L, 0L, 0L, -72057594037927936L, 0L, -68948110730067968L, -60753326014201856L, -63313113637715968L, 1293820) : new k76(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4194303);
    }

    public static final b91 d(int i, lf1 lf1Var, boolean z) {
        return DynamicColorSchemeKt.m5rememberDynamicColorSchemeUQznLDA(i << 32, z, false, null, null, null, null, null, null, m76.X, 0.0d, m91.h0, null, null, lf1Var, 805306368, 48, 13820);
    }

    public static final b91 e(long j, boolean z) {
        return DynamicColorSchemeKt.m1dynamicColorSchemeN98v4SY$default(j, z, false, null, null, null, null, null, null, m76.X, 0.0d, null, null, null, 15868, null);
    }

    public static final b89 f(b89 b89Var, aw2 aw2Var, int i) {
        ax2 ax2Var = b89Var.a.c;
        if (ax2Var == null) {
            ax2Var = ax2.i0;
        }
        return b89.a(b89Var, 0L, 0L, new ax2(v62.B((i * 100) + ax2Var.X, 100, 900)), null, aw2Var, null, 0L, null, 0, 0L, d, 0, 15728603);
    }
}
