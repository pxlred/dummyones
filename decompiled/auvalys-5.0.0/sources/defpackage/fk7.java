package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fk7 implements p08 {
    public final ul1 a;
    public final ul1 b;
    public final ul1 c;
    public final ul1 d;

    public fk7(ul1 ul1Var, ul1 ul1Var2, ul1 ul1Var3, ul1 ul1Var4) {
        this.a = ul1Var;
        this.b = ul1Var2;
        this.c = ul1Var3;
        this.d = ul1Var4;
    }

    public static fk7 b(fk7 fk7Var, ul1 ul1Var, ul1 ul1Var2, ul1 ul1Var3, ul1 ul1Var4, int i) {
        if ((i & 1) != 0) {
            ul1Var = fk7Var.a;
        }
        if ((i & 2) != 0) {
            ul1Var2 = fk7Var.b;
        }
        if ((i & 4) != 0) {
            ul1Var3 = fk7Var.c;
        }
        if ((i & 8) != 0) {
            ul1Var4 = fk7Var.d;
        }
        fk7Var.getClass();
        return new fk7(ul1Var, ul1Var2, ul1Var3, ul1Var4);
    }

    @Override // defpackage.p08
    public final m52 a(long j, y64 y64Var, r02 r02Var) {
        float fA = this.a.a(j, r02Var);
        float fA2 = this.b.a(j, r02Var);
        float fA3 = this.c.a(j, r02Var);
        float fA4 = this.d.a(j, r02Var);
        float fB = f68.b(j);
        float f = fA + fA4;
        if (f > fB) {
            float f2 = fB / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fB) {
            float f4 = fB / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            StringBuilder sbP = wl1.p("Corner size in Px can't be negative(topStart = ", fA, ", topEnd = ", fA2, ", bottomEnd = ");
            sbP.append(fA3);
            sbP.append(", bottomStart = ");
            sbP.append(fA4);
            sbP.append(")!");
            jq3.a(sbP.toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new u26(n62.k(0L, j));
        }
        qc7 qc7VarK = n62.k(0L, j);
        y64 y64Var2 = y64.X;
        float f5 = y64Var == y64Var2 ? fA : fA2;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
        if (y64Var == y64Var2) {
            fA = fA2;
        }
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fA) << 32) | (Float.floatToRawIntBits(fA) & 4294967295L);
        float f6 = y64Var == y64Var2 ? fA3 : fA4;
        long jFloatToRawIntBits3 = (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
        if (y64Var != y64Var2) {
            fA4 = fA3;
        }
        return new v26(new dk7(qc7VarK.a, qc7VarK.b, qc7VarK.c, qc7VarK.d, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (Float.floatToRawIntBits(fA4) << 32) | (Float.floatToRawIntBits(fA4) & 4294967295L)));
    }

    public final Object c(float f, Object obj) {
        if (tt3.o0(obj, oz.z) || obj == null) {
            fk7 fk7Var = hk7.a;
            d17 d17Var = new d17(0.0f);
            obj = new fk7(d17Var, d17Var, d17Var, d17Var);
        }
        if (!(obj instanceof fk7)) {
            return null;
        }
        fk7 fk7Var2 = (fk7) obj;
        fk7 fk7Var3 = hk7.a;
        return new fk7(new gk7(this.a, fk7Var2.a, f), new gk7(this.b, fk7Var2.b, f), new gk7(this.c, fk7Var2.c, f), new gk7(this.d, fk7Var2.d, f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fk7)) {
            return false;
        }
        fk7 fk7Var = (fk7) obj;
        return tt3.o0(this.a, fk7Var.a) && tt3.o0(this.b, fk7Var.b) && tt3.o0(this.c, fk7Var.c) && tt3.o0(this.d, fk7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ")";
    }
}
