package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ci8 {
    public final String a;
    public final String b;
    public final long c;

    public ci8(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci8)) {
            return false;
        }
        ci8 ci8Var = (ci8) obj;
        return this.a.equals(ci8Var.a) && this.b.equals(ci8Var.b) && this.c == ci8Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u06.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("SpotifyToken(clientId=", this.b, ", expiresAtMs=", this.c);
        sbQ.append(")");
        return sbQ.toString();
    }
}
