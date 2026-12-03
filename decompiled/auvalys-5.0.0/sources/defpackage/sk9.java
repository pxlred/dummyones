package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sk9 implements zk9 {
    public final mk9 a;
    public final boolean b;
    public final long c;
    public final long d;
    public final boolean e;

    public sk9(mk9 mk9Var, boolean z, long j, long j2, boolean z2) {
        this.a = mk9Var;
        this.b = z;
        this.c = j;
        this.d = j2;
        this.e = z2;
    }

    public static sk9 a(sk9 sk9Var, long j, long j2, boolean z, int i) {
        mk9 mk9Var = sk9Var.a;
        boolean z2 = sk9Var.b;
        if ((i & 4) != 0) {
            j = sk9Var.c;
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = sk9Var.d;
        }
        long j4 = j2;
        if ((i & 16) != 0) {
            z = sk9Var.e;
        }
        return new sk9(mk9Var, z2, j3, j4, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sk9) {
            sk9 sk9Var = (sk9) obj;
            if (this.a == sk9Var.a && this.b == sk9Var.b && this.c == sk9Var.c && this.d == sk9Var.d && this.e == sk9Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + wl1.c(this.d, wl1.c(this.c, u06.d(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(manifest=");
        sb.append(this.a);
        sb.append(", forced=");
        sb.append(this.b);
        sb.append(", done=");
        sb.append(this.c);
        u06.B(sb, ", total=", this.d, ", hidden=");
        return u06.t(sb, this.e, ")");
    }
}
