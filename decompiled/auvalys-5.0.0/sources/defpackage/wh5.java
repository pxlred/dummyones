package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wh5 {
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

    public wh5(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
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
        if (!(obj instanceof wh5)) {
            return false;
        }
        wh5 wh5Var = (wh5) obj;
        return this.a == wh5Var.a && this.b == wh5Var.b && this.c == wh5Var.c && this.d == wh5Var.d && this.e == wh5Var.e && this.f == wh5Var.f && this.g == wh5Var.g && this.h == wh5Var.h && this.i == wh5Var.i && this.j == wh5Var.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + fo0.d(this.i, fo0.d(this.h, fo0.d(this.g, fo0.d(this.f, fo0.d(this.e, fo0.d(this.d, fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("MergeSummary(songsAdded=", this.a, ", likedAdded=", this.b, ", playlistsCreated=");
        u06.v(this.c, this.d, ", playlistsExtended=", ", playlistSongsAdded=", sbU);
        u06.v(this.e, this.f, ", savedAdded=", ", savedSkipped=", sbU);
        u06.v(this.g, this.h, ", eventsAdded=", ", searchesAdded=", sbU);
        sbU.append(this.i);
        sbU.append(", missingInfo=");
        sbU.append(this.j);
        sbU.append(")");
        return sbU.toString();
    }
}
