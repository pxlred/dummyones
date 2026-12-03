package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class w43 {
    public static final rb2 a = new rb2(new dh2(16), (byte) 1);

    public static final ll5 a(ll5 ll5Var, final p08 p08Var, k76 k76Var, boolean z, boolean z2) {
        ll5Var.getClass();
        p08Var.getClass();
        k76Var.getClass();
        if (!z) {
            return y06.L(ll5Var, new jr2(p08Var, k76Var, (byte) 9));
        }
        boolean z3 = k76Var.n;
        final long jC = z3 ? 0L : p81.c(-68098158177026048L, 0.07f);
        final long jC2 = p81.c(-4294967296L, z3 ? z2 ? 0.18f : 0.12f : z2 ? 0.72f : 0.46f);
        final float f = z3 ? 0.06f : 0.28f;
        final float f2 = z3 ? 0.34f : 0.98f;
        final float f3 = z3 ? 0.4f : 0.65f;
        return y06.L(ll5Var, new h13() { // from class: q43
            @Override // defpackage.h13
            public final Object b(Object obj) {
                ni0 ni0Var = (ni0) obj;
                Float fValueOf = Float.valueOf(0.0f);
                Float fValueOf2 = Float.valueOf(0.5f);
                ni0Var.getClass();
                sj sjVarD = w43.d(p08Var.a(ni0Var.X.b(), ni0Var.X.getLayoutDirection(), ni0Var));
                float fMax = Math.max(Float.intBitsToFloat((int) (ni0Var.X.b() >> 32)), Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)));
                Float fValueOf3 = Float.valueOf(1.0f);
                if (fMax < 1.0f) {
                    fMax = 1.0f;
                }
                float f4 = f;
                List listZ = r55.Z(new p81(p81.c(-4294967296L, f4)), new p81(p81.c(-4294967296L, f4 * 0.6f)));
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ni0Var.X.b() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L));
                ej4 ej4VarU = n69.u(listZ, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
                float f5 = f2;
                g76[] g76VarArr = {new g76(fValueOf, new p81(p81.c(-4294967296L, f5))), new g76(fValueOf2, new p81(p81.c(-4294967296L, f5 * 0.35f))), new g76(fValueOf3, new p81(0L))};
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ni0Var.X.b() >> 32)) * 0.12f;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)) * 0.05f;
                t57 t57VarZ = n69.z(g76VarArr, (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32), 0.75f * fMax);
                g76[] g76VarArr2 = {new g76(fValueOf, new p81(p81.c(-4294967296L, f3))), new g76(fValueOf2, new p81(p81.c(-4294967296L, 0.12f))), new g76(fValueOf3, new p81(0L))};
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (ni0Var.X.b() >> 32)) * 0.88f;
                float fIntBitsToFloat6 = Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)) * 0.95f;
                return ni0Var.j(new o01(sjVarD, jC, jC2, ej4VarU, new bq8(ni0Var.a() * 2.0f, 0.0f, 0, 0, null, 30), t57VarZ, n69.z(g76VarArr2, (Float.floatToRawIntBits(fIntBitsToFloat5) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat6) & 4294967295L), fMax * 0.5f)));
            }
        });
    }

    public static final f08 b(float f) {
        return new f08(f, 16, (Float.floatToRawIntBits(4.0f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), p81.c(-72057594037927936L, 0.1f));
    }

    public static final ll5 c(ll5 ll5Var, final p08 p08Var, m43 m43Var, h13 h13Var, lf1 lf1Var, int i, int i2) {
        boolean z;
        long jC;
        ll5 ll5VarL;
        dp7 dp7VarF;
        boolean z2;
        ll5Var.getClass();
        p08Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(-319377444);
        k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
        int i3 = i2 & 8;
        x43 x43Var = x43.h0;
        x43 x43Var2 = i3 != 0 ? ((ez4) b33Var.k(i89.c)).c : x43Var;
        m43 m43Var2 = m43.Z;
        float f = (m43Var == m43Var2 || m43Var == m43.h0) ? 0.0f : 12.0f;
        h13 h13Var2 = (i2 & 64) != 0 ? null : h13Var;
        k76 k76Var = (k76) b33Var.k(i89.a);
        boolean z3 = k76Var.n;
        boolean z4 = false;
        if (m43Var == m43Var2) {
            ll5 ll5VarA = a(ll5Var, p08Var, k76Var, x43Var2 != x43Var, false);
            b33Var.q(false);
            return ll5VarA;
        }
        f80 f80Var = (f80) b33Var.k(a);
        x43 x43Var3 = x43.Z;
        ll5 ll5VarC = (h13Var2 == null || !(f80Var == null || x43Var2 == x43Var3 || x43Var2 == x43Var)) ? ll5Var : yd5.C(ll5Var, h13Var2);
        m43 m43Var3 = m43.X;
        if (x43Var2 == x43Var) {
            b33Var.b0(-1979016457);
            b33Var.q(false);
            ll5VarL = y06.L(ll5VarC, new yo1((Object) p08Var, m43Var == m43Var3, (Object) k76Var, (byte) 5));
        } else {
            byte b = 4;
            if (f80Var == null || x43Var2 == x43Var3) {
                b33Var.b0(-1979012286);
                b33Var.q(false);
                Float fValueOf = Float.valueOf(1.0f);
                Float fValueOf2 = Float.valueOf(0.7f);
                Float fValueOf3 = Float.valueOf(0.45f);
                Float fValueOf4 = Float.valueOf(0.0f);
                final long jC2 = p81.c(k76Var.b, 0.97f);
                long jC3 = z3 ? p81.c(-4294967296L, 0.05f) : 0L;
                final long jC4 = p81.c(-4294967296L, z3 ? 0.07f : 0.5f);
                final long jC5 = p81.c(-72057594037927936L, z3 ? 0.14f : 0.035f);
                if (z3) {
                    jC = p81.c(-4294967296L, 0.05f);
                    z = z3;
                } else {
                    z = z3;
                    jC = p81.c(-68098158177026048L, 0.1f);
                }
                final long j = jC;
                final g76[] g76VarArr = z ? new g76[]{new g76(fValueOf4, new p81(p81.c(-4294967296L, 0.28f))), new g76(fValueOf3, new p81(p81.c(-4294967296L, 0.03f))), new g76(fValueOf2, new p81(p81.c(-4294967296L, 0.03f))), new g76(fValueOf, new p81(p81.c(-4294967296L, 0.12f)))} : new g76[]{new g76(fValueOf4, new p81(p81.c(-4294967296L, 0.95f))), new g76(fValueOf3, new p81(p81.c(-4294967296L, 0.22f))), new g76(fValueOf2, new p81(p81.c(-4294967296L, 0.22f))), new g76(fValueOf, new p81(p81.c(-4294967296L, 0.6f)))};
                if (d72.a(f, 0.0f) > 0) {
                    ll5VarC = t32.M(ll5VarC, f, p08Var, false, p81.c(-72057594037927936L, z ? 0.32f : 0.1f), p81.c(-72057594037927936L, z ? 0.44f : 0.16f));
                }
                z4 = false;
                final long j2 = jC3;
                ll5VarL = y06.L(ll5VarC, new h13() { // from class: o43
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        ni0 ni0Var = (ni0) obj;
                        ni0Var.getClass();
                        final sj sjVarD = w43.d(p08Var.a(ni0Var.X.b(), ni0Var.X.getLayoutDirection(), ni0Var));
                        g76 g76Var = new g76(Float.valueOf(0.0f), new p81(jC4));
                        Float fValueOf5 = Float.valueOf(0.55f);
                        final ej4 ej4VarG = n69.G(new g76[]{g76Var, new g76(fValueOf5, new p81(0L))}, 0.0f, 0.0f, 14);
                        final ej4 ej4VarG2 = n69.G(new g76[]{new g76(fValueOf5, new p81(0L)), new g76(Float.valueOf(1.0f), new p81(jC5))}, 0.0f, 0.0f, 14);
                        g76[] g76VarArr2 = g76VarArr;
                        g76[] g76VarArr3 = (g76[]) Arrays.copyOf(g76VarArr2, g76VarArr2.length);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ni0Var.X.b() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L));
                        final ej4 ej4VarT = n69.t(g76VarArr3, 0L, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
                        final bq8 bq8Var = new bq8(ni0Var.a() * 0.6f * 2.0f, 0.0f, 0, 0, null, 30);
                        final bq8 bq8Var2 = new bq8(ni0Var.a() * 0.9f * 2.0f, 0.0f, 0, 0, null, 30);
                        final long j3 = jC2;
                        final long j4 = j2;
                        final long j5 = j;
                        return ni0Var.j(new h13() { // from class: r43
                            @Override // defpackage.h13
                            public final Object b(Object obj2) throws Throwable {
                                eq eqVar;
                                long j6;
                                sj sjVar = sjVarD;
                                long j7 = j3;
                                long j8 = j4;
                                ej4 ej4Var = ej4VarG;
                                ej4 ej4Var2 = ej4VarG2;
                                long j9 = j5;
                                bq8 bq8Var3 = bq8Var;
                                ej4 ej4Var3 = ej4VarT;
                                bq8 bq8Var4 = bq8Var2;
                                r74 r74Var = (r74) obj2;
                                r74Var.getClass();
                                lt0 lt0Var = r74Var.X;
                                eq eqVar2 = lt0Var.Y;
                                long jF = eqVar2.F();
                                eqVar2.z().i();
                                try {
                                    ((n85) eqVar2.Y).w(sjVar);
                                } catch (Throwable th) {
                                    th = th;
                                    eqVar = eqVar2;
                                }
                                try {
                                    n92.I0(r74Var, j7, 0L, 0L, 0.0f, null, 0, 126);
                                    j6 = jF;
                                    try {
                                        n92.I0(r74Var, j8, 0L, 0L, 0.0f, null, 0, 126);
                                        n92.T0(r74Var, ej4Var, 0L, 0L, 0.0f, null, 0, 126);
                                        n92.T0(r74Var, ej4Var2, 0L, 0L, 0.0f, null, 0, 126);
                                        eqVar2.z().q();
                                        eqVar2.R(j6);
                                        r74Var.d();
                                        eq eqVar3 = lt0Var.Y;
                                        long jF2 = eqVar3.F();
                                        eqVar3.z().i();
                                        try {
                                            ((n85) eqVar3.Y).w(sjVar);
                                            n92.d1(r74Var, sjVar, j9, 0.0f, bq8Var3, 52);
                                            n92.E0(r74Var, sjVar, ej4Var3, 0.0f, bq8Var4, 0, 52);
                                            wl1.t(eqVar3, jF2);
                                            return dj9.a;
                                        } catch (Throwable th2) {
                                            wl1.t(eqVar3, jF2);
                                            throw th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        eqVar = eqVar2;
                                        wl1.t(eqVar, j6);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    eqVar = eqVar2;
                                    j6 = jF;
                                    wl1.t(eqVar, j6);
                                    throw th;
                                }
                            }
                        });
                    }
                });
            } else {
                b33Var.b0(-1219768846);
                m43 m43Var4 = m43.Y;
                if (m43Var == m43Var3 || m43Var == m43Var4) {
                    b33Var.b0(-1979007972);
                    dp7VarF = f(f80Var, b33Var);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1219668159);
                    b33Var.q(false);
                    dp7VarF = null;
                }
                boolean zG = ((((57344 & i) ^ 24576) > 16384 && b33Var.e(x43Var2.ordinal())) || (i & 24576) == 16384) | b33Var.g(f80Var) | b33Var.g(dp7VarF) | b33Var.g(p08Var) | b33Var.h(z3) | b33Var.d(f) | b33Var.g(h13Var2);
                Object objP = b33Var.P();
                if (zG || objP == kf1.a) {
                    x43 x43Var4 = x43.X;
                    final long jH = h(m43Var, z3, x43Var4);
                    final long jH2 = h(m43Var, z3, x43.Y);
                    boolean z5 = x43Var2 == x43Var4;
                    if (dp7VarF != null) {
                        dp7VarF.c = m43Var == m43Var4 ? 0.35f : 0.5f;
                        dp7VarF.d = m43Var == m43Var4 ? 1.6f : 1.5f;
                        dp7VarF.e = new e60(z5, (Object) m43Var, (byte) 6);
                    }
                    final boolean z6 = z5;
                    h13 h13Var3 = h13Var2;
                    z2 = false;
                    objP = yd5.v(il5.b, dp7VarF != null ? dp7VarF : f80Var, new il1(p08Var, (byte) 10), new yo1(z5, m43Var, dp7VarF, b), new tq(m43Var, z3, (byte) 3), d72.a(f, 0.0f) > 0 ? new dh2((byte) 17) : null, null, h13Var3, new h13() { // from class: p43
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            n92 n92Var = (n92) obj;
                            n92Var.getClass();
                            n92.I0(n92Var, (!z6 || z43.b() || z43.a()) ? jH2 : jH, 0L, 0L, 0.0f, null, 0, 126);
                            return dj9.a;
                        }
                    }, 2976);
                    b33Var.k0(objP);
                } else {
                    z2 = false;
                }
                ll5VarL = ll5Var.c((ll5) objP);
                b33Var.q(z2);
                z4 = z2;
            }
        }
        b33Var.q(z4);
        return ll5VarL;
    }

    public static final sj d(m52 m52Var) {
        m52Var.getClass();
        if (m52Var instanceof t26) {
            return ((t26) m52Var).f;
        }
        if (m52Var instanceof u26) {
            sj sjVarA = vj.a();
            sj.b(sjVarA, ((u26) m52Var).f);
            return sjVarA;
        }
        if (!(m52Var instanceof v26)) {
            k91.d();
            return null;
        }
        sj sjVarA2 = vj.a();
        sj.c(sjVarA2, ((v26) m52Var).f);
        return sjVarA2;
    }

    public static final boolean e(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            Object systemService = context.getSystemService("power");
            objP = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            b33Var.k0(objP);
        }
        PowerManager powerManager = (PowerManager) objP;
        Object objP2 = b33Var.P();
        if (objP2 == zh0Var) {
            boolean z = false;
            if (powerManager != null && powerManager.isPowerSaveMode()) {
                z = true;
            }
            objP2 = n62.N(Boolean.valueOf(z));
            b33Var.k0(objP2);
        }
        zq5 zq5Var = (zq5) objP2;
        boolean zI = b33Var.i(powerManager) | b33Var.i(context);
        Object objP3 = b33Var.P();
        if (zI || objP3 == zh0Var) {
            objP3 = new s4((Object) powerManager, (Object) zq5Var, (Object) context, (byte) 23);
            b33Var.k0(objP3);
        }
        mj7.R(powerManager, (h13) objP3, b33Var);
        return ((Boolean) zq5Var.getValue()).booleanValue();
    }

    public static final dp7 f(f80 f80Var, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(1731087443);
        if (Build.VERSION.SDK_INT < 31) {
            b33Var.q(false);
            return null;
        }
        v63 v63VarS = i52.S(b33Var);
        boolean zG = b33Var.g(f80Var) | b33Var.g(v63VarS);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new dp7(f80Var, v63VarS);
            b33Var.k0(objP);
        }
        dp7 dp7Var = (dp7) objP;
        b33Var.q(false);
        return dp7Var;
    }

    public static final void g(f92 f92Var, float f, float f2, boolean z) {
        try {
            y32.P(f92Var, f, f2, z);
        } catch (Throwable unused) {
            e86 e86Var = z43.a;
            z43.b.setValue(Boolean.TRUE);
        }
    }

    public static final long h(m43 m43Var, boolean z, x43 x43Var) {
        long j;
        float f;
        x43Var.getClass();
        if (z) {
            j = -67534108711976960L;
            f = 0.62f;
        } else {
            j = -4294967296L;
            f = 0.58f;
        }
        long jC = p81.c(j, f);
        float f2 = 1.0f;
        if (x43Var == x43.X) {
            int iOrdinal = m43Var.ordinal();
            if (iOrdinal == 0) {
                f2 = 0.72f;
            } else if (iOrdinal == 1) {
                f2 = 0.78f;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    k91.d();
                    return 0L;
                }
                f2 = 0.72f;
            }
        }
        return p81.c(jC, p81.d(jC) * f2);
    }
}
