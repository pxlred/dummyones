package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b78 implements e78 {
    public final long a;
    public final boolean b;
    public final boolean c;

    public b78(long j, boolean z, boolean z2) {
        this.a = j;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b78)) {
            return false;
        }
        b78 b78Var = (b78) obj;
        return this.a == b78Var.a && this.b == b78Var.b && this.c == b78Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u06.d(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "Countdown(endsAtElapsedMs=" + this.a + ", fade=" + this.b + ", stopAtEndOfSong=" + this.c + ")";
    }
}
