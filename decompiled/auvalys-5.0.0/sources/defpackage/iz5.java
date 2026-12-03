package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iz5 {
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

    public iz5(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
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
    }

    public final int a(gj5 gj5Var) {
        gj5Var.getClass();
        switch (gj5Var.ordinal()) {
            case 0:
                return this.a;
            case 1:
                return this.b;
            case 2:
                return this.c;
            case 3:
                return this.d;
            case 4:
                return this.e + this.f + this.g;
            case 5:
                return this.h;
            case 6:
                return this.i;
            case 7:
                return this.j;
            default:
                k91.d();
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() {
        byte b = 0;
        dg2 dg2Var = gj5.n0;
        if (dg2Var == null || !dg2Var.isEmpty()) {
            dg2Var.getClass();
            u1 u1Var = new u1(dg2Var, b);
            while (u1Var.hasNext()) {
                if (a((gj5) u1Var.next()) != 0) {
                    break;
                }
            }
            if (this.k != 0) {
                return true;
            }
        } else if (this.k != 0) {
            break;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz5)) {
            return false;
        }
        iz5 iz5Var = (iz5) obj;
        return this.a == iz5Var.a && this.b == iz5Var.b && this.c == iz5Var.c && this.d == iz5Var.d && this.e == iz5Var.e && this.f == iz5Var.f && this.g == iz5Var.g && this.h == iz5Var.h && this.i == iz5Var.i && this.j == iz5Var.j && this.k == iz5Var.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + fo0.d(this.j, fo0.d(this.i, fo0.d(this.h, fo0.d(this.g, fo0.d(this.f, fo0.d(this.e, fo0.d(this.d, fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("OldSummary(playlists=", this.a, ", liked=", this.b, ", library=");
        u06.v(this.c, this.d, ", plays=", ", albums=", sbU);
        u06.v(this.e, this.f, ", artists=", ", podcasts=", sbU);
        u06.v(this.g, this.h, ", lyrics=", ", searches=", sbU);
        u06.v(this.i, this.j, ", recognized=", ", downloaded=", sbU);
        return u06.p(sbU, this.k, ")");
    }
}
