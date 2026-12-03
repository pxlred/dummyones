package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y51 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;

    public y51(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y51)) {
            return false;
        }
        y51 y51Var = (y51) obj;
        return this.a == y51Var.a && this.b == y51Var.b && this.c == y51Var.c && this.d == y51Var.d && this.e == y51Var.e && this.f == y51Var.f && this.g == y51Var.g && this.h == y51Var.h && this.i == y51Var.i && this.j == y51Var.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + fo0.d(this.i, fo0.d(this.h, fo0.d(this.g, fo0.d(this.f, fo0.d(this.e, fo0.d(this.d, fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("CloudRestoreResult(playlists=", this.a, ", liked=", this.b, ", library=");
        u06.v(this.c, this.d, ", plays=", ", albums=", sbU);
        u06.v(this.e, this.f, ", artists=", ", podcasts=", sbU);
        u06.v(this.g, this.h, ", lyrics=", ", settings=", sbU);
        sbU.append(this.i);
        sbU.append(", songsAdded=");
        sbU.append(this.j);
        sbU.append(")");
        return sbU.toString();
    }
}
