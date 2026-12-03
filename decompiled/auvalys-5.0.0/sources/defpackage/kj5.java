package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kj5 {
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
    public final int k;
    public final int l;
    public final ArrayList m;

    public kj5(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, ArrayList arrayList) {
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
        this.k = i11;
        this.l = i12;
        this.m = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj5)) {
            return false;
        }
        kj5 kj5Var = (kj5) obj;
        return this.a == kj5Var.a && this.b == kj5Var.b && this.c == kj5Var.c && this.d == kj5Var.d && this.e == kj5Var.e && this.f == kj5Var.f && this.g == kj5Var.g && this.h == kj5Var.h && this.i == kj5Var.i && this.j == kj5Var.j && this.k == kj5Var.k && this.l == kj5Var.l && this.m.equals(kj5Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + fo0.d(this.l, fo0.d(this.k, fo0.d(this.j, fo0.d(this.i, fo0.d(this.h, fo0.d(this.g, fo0.d(this.f, fo0.d(this.e, fo0.d(this.d, fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("MigrateResult(playlists=", this.a, ", liked=", this.b, ", library=");
        u06.v(this.c, this.d, ", plays=", ", albums=", sbU);
        u06.v(this.e, this.f, ", artists=", ", podcasts=", sbU);
        u06.v(this.g, this.h, ", lyrics=", ", searches=", sbU);
        u06.v(this.i, this.j, ", recognized=", ", songsAdded=", sbU);
        u06.v(this.k, this.l, ", aliases=", ", redownload=", sbU);
        sbU.append(this.m);
        sbU.append(")");
        return sbU.toString();
    }
}
