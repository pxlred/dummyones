package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class li6 {
    public static final List f;
    public static final List g;
    public static final List h;
    public static final List i;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    static {
        List listZ = r55.Z(bi6.X, bi6.Y, bi6.Z, bi6.h0);
        f = listZ;
        List listZ2 = r55.Z(bi6.i0, bi6.j0, bi6.k0, bi6.l0, bi6.m0);
        g = listZ2;
        List listZ3 = r55.Z(bi6.n0, bi6.o0, bi6.p0, bi6.q0, bi6.r0);
        h = listZ3;
        List listY = r55.Y(bi6.s0);
        i = listY;
        i81.b1(i81.b1(i81.b1(listZ, listZ2), listZ3), listY);
    }

    public li6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean a(bi6 bi6Var) {
        bi6Var.getClass();
        int iOrdinal = bi6Var.ordinal();
        if (iOrdinal != 0) {
            boolean z = this.a;
            if (iOrdinal == 1) {
                return !z || this.b;
            }
            if (iOrdinal == 2) {
                return !z;
            }
            if (iOrdinal == 4) {
                return this.e;
            }
            if (iOrdinal == 5) {
                return this.d;
            }
            if (iOrdinal == 6) {
                return !z;
            }
            if (iOrdinal != 14) {
                return true;
            }
        }
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li6)) {
            return false;
        }
        li6 li6Var = (li6) obj;
        return this.a == li6Var.a && this.b == li6Var.b && this.c == li6Var.c && this.d == li6Var.d && this.e == li6Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + u06.d(u06.d(u06.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerMenuState(isLocal=");
        sb.append(this.a);
        sb.append(", hasShareVideo=");
        sb.append(this.b);
        sb.append(", itemMenus=");
        u06.C(sb, this.c, ", hasArtist=", this.d, ", hasAlbum=");
        return u06.t(sb, this.e, ")");
    }
}
