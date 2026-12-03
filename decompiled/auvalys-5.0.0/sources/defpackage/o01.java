package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o01 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ o01(sj sjVar, long j, long j2, ej4 ej4Var, bq8 bq8Var, t57 t57Var, t57 t57Var2) {
        this.h0 = sjVar;
        this.Y = j;
        this.Z = j2;
        this.i0 = ej4Var;
        this.j0 = bq8Var;
        this.k0 = t57Var;
        this.l0 = t57Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02ef  */
    /* JADX WARN: Type inference failed for: r37v2, types: [java.util.Map] */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        long j;
        long j2;
        HashMap map;
        float f;
        float f2;
        boolean z;
        long j3;
        float f3;
        eq eqVar;
        long j4;
        long j5;
        o01 o01Var = this;
        byte b = o01Var.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = o01Var.l0;
        Object obj3 = o01Var.k0;
        Object obj4 = o01Var.j0;
        Object obj5 = o01Var.i0;
        Object obj6 = o01Var.h0;
        switch (b) {
            case 0:
                u45 u45Var = (u45) obj6;
                c21 c21Var = (c21) obj5;
                HashMap map2 = (HashMap) obj4;
                l79 l79Var = (l79) obj3;
                b89 b89Var = (b89) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                long jH = u45Var.a.h() - u45Var.e;
                long j6 = jH - 1000;
                long j7 = jH - (-11000);
                float fD0 = n92Var.D0(3.0f);
                long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32));
                Iterator it = c21Var.i.iterator();
                int i = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    j = o01Var.Z;
                    if (zHasNext) {
                        int i2 = i + 1;
                        z01 z01Var = (z01) it.next();
                        long j8 = jH;
                        long j9 = z01Var.b;
                        if (j9 > j6) {
                            long j10 = z01Var.a;
                            if (j10 < j7) {
                                if (z01Var.c != null) {
                                    float f4 = ((j10 - j6) / 12000.0f) * fIntBitsToFloat;
                                    if (f4 < 0.0f) {
                                        f4 = 0.0f;
                                    }
                                    j2 = j6;
                                    float f5 = ((j9 - j2) / 12000.0f) * fIntBitsToFloat;
                                    if (f5 > fIntBitsToFloat) {
                                        f5 = fIntBitsToFloat;
                                    }
                                    float f6 = f5 - f4;
                                    if (f6 > fD0) {
                                        boolean z2 = j8 >= j10 && j8 < j9;
                                        float f7 = f6 - fD0;
                                        ?? r37 = map2;
                                        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) & 4294967295L);
                                        long j11 = o01Var.Y;
                                        if (z2) {
                                            f = f4;
                                            j3 = j;
                                            long j12 = jFloatToRawIntBits;
                                            f2 = f7;
                                            n92.b0(n92Var, n69.F(r55.Z(new p81(p81.c(j11, 0.34f)), new p81(p81.c(j11, 0.16f))), 0.0f, 0.0f, 14), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), jFloatToRawIntBits2, j12, 0.0f, null, 240);
                                            f3 = 2.0f;
                                            z = z2;
                                            n92.M(n92Var, p81.c(j11, 0.6f), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), jFloatToRawIntBits2, j12, new bq8(n92Var.D0(1.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                            jFloatToRawIntBits = j12;
                                        } else {
                                            f = f4;
                                            f2 = f7;
                                            z = z2;
                                            j3 = j;
                                            f3 = 2.0f;
                                            jFloatToRawIntBits = jFloatToRawIntBits;
                                            n92.M(n92Var, p81.c(j3, 0.08f), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits, null, 0.0f, 240);
                                        }
                                        n92 n92Var2 = n92Var;
                                        String str = c21Var.m[i];
                                        Object objA = r37.get(str);
                                        if (objA == null) {
                                            objA = l79.a(l79Var, str, b89Var, 0L, 1020);
                                            r37.put(str, objA);
                                        }
                                        c79 c79Var = (c79) objA;
                                        long j13 = c79Var.c;
                                        map = r37;
                                        if (n92Var2.D0(20.0f) + ((int) (j13 >> 32)) <= f2) {
                                            n92Var = n92Var2;
                                            aq8.d(n92Var, c79Var, z ? j11 : p81.c(j3, 0.8f), (Float.floatToRawIntBits(n92Var2.D0(12.0f) + f) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L)) - ((int) (j13 & 4294967295L))) / f3) & 4294967295L), 248);
                                        } else {
                                            n92Var = n92Var2;
                                        }
                                    }
                                } else {
                                    j2 = j6;
                                }
                                map = map2;
                            }
                        }
                        o01Var = this;
                        i = i2;
                        jH = j8;
                        j6 = j2;
                        map2 = map;
                    }
                }
                float f8 = 0.083333336f * fIntBitsToFloat;
                n92.b1(n92Var, p81.c(j, 0.7f), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(-n92Var.D0(2.0f)) & 4294967295L), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(n92Var.D0(2.0f) + Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) & 4294967295L), n92Var.D0(2.0f), 0, null, 496);
                return dj9Var;
            default:
                sj sjVar = (sj) obj6;
                long j14 = o01Var.Y;
                long j15 = o01Var.Z;
                ej4 ej4Var = (ej4) obj5;
                bq8 bq8Var = (bq8) obj4;
                t57 t57Var = (t57) obj3;
                t57 t57Var2 = (t57) obj2;
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                lt0 lt0Var = r74Var.X;
                eq eqVar2 = lt0Var.Y;
                long jF = eqVar2.F();
                eqVar2.z().i();
                try {
                    ((n85) eqVar2.Y).w(sjVar);
                    eqVar = eqVar2;
                    j4 = jF;
                    try {
                        n92.I0(r74Var, j14, 0L, 0L, 0.0f, null, 0, 126);
                        n92.I0(r74Var, j15, 0L, 0L, 0.0f, null, 0, 126);
                        eqVar.z().q();
                        eqVar.R(j4);
                        r74Var.d();
                        eq eqVar3 = lt0Var.Y;
                        long jF2 = eqVar3.F();
                        eqVar3.z().i();
                        try {
                            ((n85) eqVar3.Y).w(sjVar);
                            j5 = jF2;
                            try {
                                n92.E0(r74Var, sjVar, ej4Var, 0.0f, bq8Var, 0, 52);
                                n92.E0(r74Var, sjVar, t57Var, 0.0f, bq8Var, 0, 52);
                                n92.E0(r74Var, sjVar, t57Var2, 0.0f, bq8Var, 0, 52);
                                wl1.t(eqVar3, j5);
                                return dj9Var;
                            } catch (Throwable th) {
                                th = th;
                                wl1.t(eqVar3, j5);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j5 = jF2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        wl1.t(eqVar, j4);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    eqVar = eqVar2;
                    j4 = jF;
                }
        }
    }

    public /* synthetic */ o01(u45 u45Var, c21 c21Var, long j, long j2, HashMap map, l79 l79Var, b89 b89Var) {
        this.h0 = u45Var;
        this.i0 = c21Var;
        this.Y = j;
        this.Z = j2;
        this.j0 = map;
        this.k0 = l79Var;
        this.l0 = b89Var;
    }
}
