package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xp9 {
    public static final wp9 Companion = new wp9();
    public static final g84[] n = {null, null, null, null, null, null, null, null, null, null, null, null, q42.I(fc4.X, new f79(26))};
    public final int a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final br1 m;

    public /* synthetic */ xp9(int i, int i2, String str, long j, long j2, long j3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, br1 br1Var) {
        if (4094 != (i & 4094)) {
            kz7.F0(i, 4094, vp9.a.d());
            throw null;
        }
        this.a = (i & 1) == 0 ? 1 : i2;
        this.b = str;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = i7;
        this.k = i8;
        this.l = i9;
        this.m = (i & 4096) == 0 ? br1.X : br1Var;
    }

    public final boolean a(long j, long j2, String str) {
        str.getClass();
        return this.a == 1 && tt3.o0(this.b, str) && this.c == j && j2 <= this.d && this.f > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp9)) {
            return false;
        }
        xp9 xp9Var = (xp9) obj;
        return this.a == xp9Var.a && tt3.o0(this.b, xp9Var.b) && this.c == xp9Var.c && this.d == xp9Var.d && this.e == xp9Var.e && this.f == xp9Var.f && this.g == xp9Var.g && this.h == xp9Var.h && this.i == xp9Var.i && this.j == xp9Var.j && this.k == xp9Var.k && this.l == xp9Var.l && this.m == xp9Var.m;
    }

    public final int hashCode() {
        return this.m.hashCode() + fo0.d(this.l, fo0.d(this.k, fo0.d(this.j, fo0.d(this.i, fo0.d(this.h, fo0.d(this.g, fo0.d(this.f, wl1.c(this.e, wl1.c(this.d, wl1.c(this.c, u06.c(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoCutMeta(version=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", startMs=");
        sb.append(this.c);
        u06.B(sb, ", lengthMs=", this.d, ", fadeMs=");
        sb.append(this.e);
        sb.append(", frames=");
        sb.append(this.f);
        wl1.s(this.g, this.h, ", maskW=", ", maskH=", sb);
        wl1.s(this.i, this.j, ", previewW=", ", previewH=", sb);
        wl1.s(this.k, this.l, ", videoW=", ", videoH=", sb);
        sb.append(", quality=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }

    public xp9(String str, long j, long j2, long j3, int i, int i2, int i3, int i4, int i5, int i6, int i7, br1 br1Var) {
        this.a = 1;
        this.b = str;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = br1Var;
    }
}
