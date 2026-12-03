package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d51 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public d51(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
    }

    public final x34 a() {
        y34 y34Var = new y34();
        s22.a0(y34Var, "songs", Integer.valueOf(this.a));
        s22.a0(y34Var, "playlists", Integer.valueOf(this.b));
        s22.a0(y34Var, "liked", Integer.valueOf(this.c));
        s22.a0(y34Var, "library", Integer.valueOf(this.d));
        s22.a0(y34Var, "plays", Integer.valueOf(this.e));
        s22.a0(y34Var, "albums", Integer.valueOf(this.f));
        s22.a0(y34Var, "artists", Integer.valueOf(this.g));
        s22.a0(y34Var, "podcasts", Integer.valueOf(this.h));
        s22.a0(y34Var, "lyrics", Integer.valueOf(this.i));
        return y34Var.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d51)) {
            return false;
        }
        d51 d51Var = (d51) obj;
        return this.a == d51Var.a && this.b == d51Var.b && this.c == d51Var.c && this.d == d51Var.d && this.e == d51Var.e && this.f == d51Var.f && this.g == d51Var.g && this.h == d51Var.h && this.i == d51Var.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + fo0.d(this.h, fo0.d(this.g, fo0.d(this.f, fo0.d(this.e, fo0.d(this.d, fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("CloudCounts(songs=", this.a, ", playlists=", this.b, ", liked=");
        u06.v(this.c, this.d, ", library=", ", plays=", sbU);
        u06.v(this.e, this.f, ", albums=", ", artists=", sbU);
        u06.v(this.g, this.h, ", podcasts=", ", lyrics=", sbU);
        return u06.p(sbU, this.i, ")");
    }
}
