package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z01 {
    public final long a;
    public final long b;
    public final py0 c;

    public z01(long j, long j2, py0 py0Var) {
        this.a = j;
        this.b = j2;
        this.c = py0Var;
    }

    public static z01 a(z01 z01Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = z01Var.a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = z01Var.b;
        }
        py0 py0Var = z01Var.c;
        z01Var.getClass();
        return new z01(j3, j2, py0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z01)) {
            return false;
        }
        z01 z01Var = (z01) obj;
        return this.a == z01Var.a && this.b == z01Var.b && tt3.o0(this.c, z01Var.c);
    }

    public final int hashCode() {
        int iC = wl1.c(this.b, Long.hashCode(this.a) * 31, 31);
        py0 py0Var = this.c;
        return iC + (py0Var == null ? 0 : py0Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM = um2.m(this.a, "ChordSegment(startMs=", ", endMs=");
        sbM.append(this.b);
        sbM.append(", chord=");
        sbM.append(this.c);
        sbM.append(")");
        return sbM.toString();
    }
}
