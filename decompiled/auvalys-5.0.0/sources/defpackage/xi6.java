package defpackage;

import android.graphics.DashPathEffect;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xi6 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ float Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ float h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ xi6(ej6 ej6Var, float f, float f2, float f3, s47 s47Var) {
        this.i0 = ej6Var;
        this.Y = f;
        this.Z = f2;
        this.h0 = f3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Throwable {
        Object next;
        eq eqVar;
        long jC;
        int i;
        int i2;
        Object next2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        float f = this.h0;
        float f2 = this.Z;
        float f3 = this.Y;
        Object obj2 = this.i0;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fA = v62.A(((Number) ((ej6) obj2).b.e()).floatValue(), 0.0f, 1.0f);
                float f4 = (((1.0f - f3) * fA) + f3) * 1.0f;
                z63Var.q(f4);
                z63Var.i(f4);
                z63Var.N0(ut8.a(0.5f, 0.0f));
                z63Var.f(f2 * 0.0f);
                float fMax = Math.max((1.0f - ((fA * fA) * fA)) * z63Var.a() * f, z63Var.a() * 22.0f * 0.0f);
                if (fA < 0.999f && fMax > 0.5f) {
                    fk7 fk7Var = hk7.a;
                    d17 d17Var = new d17(fMax / f4);
                    z63Var.B0(new fk7(d17Var, d17Var, d17Var, d17Var));
                    z63Var.r(true);
                } else {
                    z63Var.B0(oz.z);
                    z63Var.r(false);
                }
                return dj9Var;
            default:
                it6 it6Var = (it6) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                lu7 lu7VarA = it6Var.A();
                lu7VarA.getClass();
                g76 g76Var = null;
                if (lu7VarA instanceof ju7) {
                    Iterator it = it6Var.s().k.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (tt3.o0(((w69) next2).a, ((ju7) lu7VarA).a)) {
                            }
                        } else {
                            next2 = null;
                        }
                    }
                    w69 w69Var = (w69) next2;
                    if (w69Var != null) {
                        g76Var = new g76(new hg9(Float.valueOf(w69Var.e), Float.valueOf(w69Var.f), new f68(a52.f0(it6Var, w69Var))), Float.valueOf(w69Var.h));
                    }
                } else if (lu7VarA instanceof iu7) {
                    Iterator it2 = it6Var.s().j.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (tt3.o0(((dm8) next).a, ((iu7) lu7VarA).a)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    dm8 dm8Var = (dm8) next;
                    if (dm8Var != null) {
                        g76Var = new g76(new hg9(Float.valueOf(dm8Var.d), Float.valueOf(dm8Var.e), new f68(a52.e0(it6Var, dm8Var))), Float.valueOf(dm8Var.g));
                    }
                } else if (lu7VarA instanceof gu7) {
                    vu0 vu0Var = (vu0) i81.M0(((gu7) lu7VarA).a, it6Var.s().c);
                    if (vu0Var != null) {
                        Float fValueOf = Float.valueOf(vu0Var.a);
                        Float fValueOf2 = Float.valueOf(vu0Var.b);
                        float f5 = vu0Var.c;
                        g76Var = new g76(new hg9(fValueOf, fValueOf2, new f68((Float.floatToRawIntBits(440.0f * f5) << 32) | (Float.floatToRawIntBits(f5 * 660.0f) & 4294967295L))), Float.valueOf(vu0Var.d));
                    }
                } else if (!lu7VarA.equals(hu7.a)) {
                    k91.d();
                    return null;
                }
                if (g76Var == null) {
                    return dj9Var;
                }
                hg9 hg9Var = (hg9) g76Var.X;
                float fFloatValue = ((Number) hg9Var.X).floatValue();
                float fFloatValue2 = ((Number) hg9Var.Y).floatValue();
                long j = ((f68) hg9Var.Z).a;
                float fFloatValue3 = ((Number) g76Var.Y).floatValue();
                long jFloatToRawIntBits = (Float.floatToRawIntBits((fFloatValue * f2) + f3) << 32) | (Float.floatToRawIntBits((fFloatValue2 * f2) + f) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) * f2;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) * f2;
                long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    ((n85) eqVarH0.Y).H(jFloatToRawIntBits, fFloatValue3);
                    jC = p81.c(-4294967296L, 0.9f);
                    i = (int) (jFloatToRawIntBits >> 32);
                    i2 = (int) (jFloatToRawIntBits2 >> 32);
                } catch (Throwable th) {
                    th = th;
                    eqVar = eqVarH0;
                }
                try {
                    float fIntBitsToFloat3 = Float.intBitsToFloat(i) - (Float.intBitsToFloat(i2) / 2.0f);
                    int i3 = (int) (jFloatToRawIntBits & 4294967295L);
                    int i4 = (int) (jFloatToRawIntBits2 & 4294967295L);
                    float fIntBitsToFloat4 = Float.intBitsToFloat(i3) - (Float.intBitsToFloat(i4) / 2.0f);
                    n92.I0(n92Var, jC, (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L), jFloatToRawIntBits2, 0.0f, new bq8(n92Var.D0(1.5f), 0.0f, 0, 0, new tj(new DashPathEffect(new float[]{10.0f, 8.0f}, 0.0f)), 14), 0, 104);
                    if (!(lu7VarA instanceof gu7)) {
                        float fD0 = n92Var.D0(9.0f);
                        float fIntBitsToFloat5 = (Float.intBitsToFloat(i2) / 2.0f) + Float.intBitsToFloat(i);
                        float fIntBitsToFloat6 = (Float.intBitsToFloat(i4) / 2.0f) + Float.intBitsToFloat(i3);
                        n92.X0(n92Var, -4294967296L, fD0, (Float.floatToRawIntBits(fIntBitsToFloat5) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat6) & 4294967295L), 0.0f, null, 0, 120);
                        float fD02 = n92Var.D0(6.0f);
                        float fIntBitsToFloat7 = (Float.intBitsToFloat(i2) / 2.0f) + Float.intBitsToFloat(i);
                        float fIntBitsToFloat8 = (Float.intBitsToFloat(i4) / 2.0f) + Float.intBitsToFloat(i3);
                        n92.X0(n92Var, -58670077897080832L, fD02, (Float.floatToRawIntBits(fIntBitsToFloat7) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat8) & 4294967295L), 0.0f, null, 0, 120);
                    }
                    wl1.t(eqVarH0, jF);
                    return dj9Var;
                } catch (Throwable th2) {
                    th = th2;
                    eqVar = eqVarH0;
                    wl1.t(eqVar, jF);
                    throw th;
                }
        }
    }

    public /* synthetic */ xi6(it6 it6Var, float f, float f2, float f3) {
        this.i0 = it6Var;
        this.Y = f;
        this.Z = f2;
        this.h0 = f3;
    }
}
