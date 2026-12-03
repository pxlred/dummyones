package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d79 {
    public final c79 a;
    public x64 b = null;
    public x64 c;

    public d79(c79 c79Var, x64 x64Var) {
        this.a = c79Var;
        this.c = x64Var;
    }

    public final long a(long j) {
        qc7 qc7VarK0;
        x64 x64Var = this.b;
        qc7 qc7Var = qc7.e;
        if (x64Var != null) {
            if (x64Var.N()) {
                x64 x64Var2 = this.c;
                qc7VarK0 = x64Var2 != null ? x64Var2.k0(x64Var, true) : null;
            } else {
                qc7VarK0 = qc7Var;
            }
            if (qc7VarK0 != null) {
                qc7Var = qc7VarK0;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = qc7Var.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = qc7Var.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = qc7Var.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = qc7Var.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat5) & 4294967295L);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        c79 c79Var = this.a;
        int iE = c79Var.b.e(fIntBitsToFloat);
        int i = (int) (jD >> 32);
        return Float.intBitsToFloat(i) >= c79Var.g(iE) && Float.intBitsToFloat(i) <= c79Var.h(iE);
    }

    public final long d(long j) {
        x64 x64Var;
        x64 x64Var2 = this.b;
        if (x64Var2 != null) {
            if (!x64Var2.N()) {
                x64Var2 = null;
            }
            if (x64Var2 != null && (x64Var = this.c) != null) {
                x64 x64Var3 = x64Var.N() ? x64Var : null;
                if (x64Var3 != null) {
                    return x64Var2.g0(x64Var3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        x64 x64Var;
        x64 x64Var2 = this.b;
        if (x64Var2 != null) {
            if (!x64Var2.N()) {
                x64Var2 = null;
            }
            if (x64Var2 != null && (x64Var = this.c) != null) {
                x64 x64Var3 = x64Var.N() ? x64Var : null;
                if (x64Var3 != null) {
                    return x64Var3.g0(x64Var2, j);
                }
            }
        }
        return j;
    }
}
