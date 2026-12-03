package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a08 {
    public final pj8 a;
    public final pj8 b;
    public final pj8 c;
    public final boolean d;
    public long e;
    public float f;
    public float g;
    public ej4 h;

    public a08(pj8 pj8Var, vm vmVar, vm vmVar2, boolean z) {
        pj8Var.getClass();
        vmVar.getClass();
        vmVar2.getClass();
        this.a = pj8Var;
        this.b = vmVar;
        this.c = vmVar2;
        this.d = z;
        this.e = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
        this.f = -1.0f;
        this.g = -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(n92 n92Var, float f) {
        long j;
        float fFloatValue = ((Number) this.b.getValue()).floatValue();
        float fFloatValue2 = ((Number) this.c.getValue()).floatValue();
        if (fFloatValue < 0.004f || f < 0.004f) {
            return;
        }
        long j2 = 4294967295L;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) * fFloatValue2;
        if (fIntBitsToFloat < 1.0f) {
            return;
        }
        long j3 = ((p81) this.a.getValue()).a;
        ej4 ej4VarG = this.h;
        if (ej4VarG == null) {
            g76[] g76VarArr = new g76[14];
            int i = 0;
            while (i < 14) {
                float f2 = i / 13.0f;
                g76VarArr[i] = new g76(Float.valueOf(f2), new p81(p81.c(j3, v62.A((((float) Math.cos(f2 * 3.141592653589793d)) + 1.0f) * 0.5f * fFloatValue, 0.0f, 1.0f))));
                i++;
                j2 = j2;
            }
            j = j2;
            ej4VarG = n69.G((g76[]) Arrays.copyOf(g76VarArr, 14), 0.0f, fIntBitsToFloat, 8);
            this.h = ej4VarG;
            this.e = j3;
            this.f = fFloatValue;
            this.g = fIntBitsToFloat;
        } else {
            if (!di9.a(j3, this.e) || fFloatValue != this.f || fIntBitsToFloat != this.g) {
                ej4VarG = null;
            }
            if (ej4VarG != null) {
                j = 4294967295L;
            }
        }
        n92.T0(n92Var, ej4VarG, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32))) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & j), v62.A(f, 0.0f, 1.0f), null, 0, 114);
    }
}
