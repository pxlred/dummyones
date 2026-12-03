package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ee {
    public static final ee d = new ee(-61323963959083008L, -64129896158330880L, -67254837053489152L);
    public final long a;
    public final long b;
    public final long c;

    public ee(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee)) {
            return false;
        }
        ee eeVar = (ee) obj;
        return di9.a(this.a, eeVar.a) && di9.a(this.b, eeVar.b) && di9.a(this.c, eeVar.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + wl1.c(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strI = p81.i(this.a);
        String strI2 = p81.i(this.b);
        return u06.s(um2.o("AmbientColors(glow=", strI, ", glow2=", strI2, ", base="), p81.i(this.c), ")");
    }
}
