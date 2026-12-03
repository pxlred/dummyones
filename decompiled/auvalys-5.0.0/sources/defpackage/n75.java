package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n75 implements Comparable {
    public final long X;
    public final long Y;
    public final long Z;

    public n75(long j, long j2, long j3) {
        this.X = j;
        this.Y = j2;
        this.Z = j3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.X, ((n75) obj).X);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n75)) {
            return false;
        }
        n75 n75Var = (n75) obj;
        return this.X == n75Var.X && this.Y == n75Var.Y && this.Z == n75Var.Z;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.X), Long.valueOf(this.Y), Long.valueOf(this.Z));
    }
}
