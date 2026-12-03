package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vm5 implements ji5 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public vm5(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vm5.class == obj.getClass()) {
            vm5 vm5Var = (vm5) obj;
            if (this.a == vm5Var.a && this.b == vm5Var.b && this.c == vm5Var.c && this.d == vm5Var.d && this.e == vm5Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return a52.L(this.e) + ((a52.L(this.d) + ((a52.L(this.c) + ((a52.L(this.b) + ((a52.L(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }
}
