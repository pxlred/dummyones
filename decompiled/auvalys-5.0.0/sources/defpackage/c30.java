package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c30 {
    public final long a;
    public final long b;
    public final long c;

    public c30(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        if (e89.a(j, hk8.m(0L, Float.NaN))) {
            qi0.n("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
            throw null;
        }
        if (e89.a(j2, hk8.m(0L, Float.NaN))) {
            qi0.n("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
            throw null;
        }
        if (e89.a(j3, hk8.m(0L, Float.NaN))) {
            qi0.n("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
            throw null;
        }
        if (f89.a(e89.b(j), e89.b(j2))) {
            hk8.d(j, j2);
            if (Float.compare(e89.c(j), e89.c(j2)) > 0) {
                this.a = j2;
                j = j2;
            }
        }
        if (f89.a(e89.b(j3), 4294967296L)) {
            long jM = hk8.m(4294967296L, 1.0E-4f);
            hk8.d(j3, jM);
            if (Float.compare(e89.c(j3), e89.c(jM)) < 0) {
                qi0.n("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
                throw null;
            }
        }
        if (e89.c(j) < 0.0f) {
            qi0.n("AutoSize.StepBased: minFontSize must not be negative");
            throw null;
        }
        if (e89.c(j2) >= 0.0f) {
            return;
        }
        qi0.n("AutoSize.StepBased: maxFontSize must not be negative");
        throw null;
    }

    public static boolean a(c79 c79Var) {
        oo5 oo5Var = c79Var.b;
        long j = c79Var.c;
        int i = c79Var.a.f;
        if (i == 1 || i == 3) {
            return ((float) ((int) (j >> 32))) < oo5Var.d || c79Var.d();
        }
        if (i != 4 && i != 5 && i != 2) {
            qi0.n(u06.n("TextOverflow type ", sp8.x(i), " is not supported."));
            return false;
        }
        int i2 = oo5Var.f;
        if (i2 != 0) {
            if (i2 == 1) {
                return c79Var.m(0);
            }
            if (i == 4 || i == 5) {
                return ((float) ((int) (j >> 32))) < oo5Var.d || c79Var.d();
            }
            if (i == 2) {
                return c79Var.m(i2 - 1);
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof c30)) {
            return false;
        }
        c30 c30Var = (c30) obj;
        return e89.a(c30Var.a, this.a) && e89.a(c30Var.b, this.b) && e89.a(c30Var.c, this.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + wl1.c(this.b, Long.hashCode(this.a) * 31, 31);
    }
}
