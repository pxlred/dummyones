package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z11 {
    public final int a;
    public final int b;
    public final boolean c;
    public final List d;
    public final a21 e;
    public final boolean f;

    public z11(int i, int i2, boolean z, List list, a21 a21Var, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = list;
        this.e = a21Var;
        this.f = z2;
    }

    public static z11 a(z11 z11Var, int i, int i2, boolean z, List list, a21 a21Var, boolean z2, int i3) {
        if ((i3 & 1) != 0) {
            i = z11Var.a;
        }
        int i4 = i;
        if ((i3 & 2) != 0) {
            i2 = z11Var.b;
        }
        int i5 = i2;
        if ((i3 & 4) != 0) {
            z = z11Var.c;
        }
        boolean z3 = z;
        if ((i3 & 8) != 0) {
            list = z11Var.d;
        }
        List list2 = list;
        if ((i3 & 16) != 0) {
            a21Var = z11Var.e;
        }
        a21 a21Var2 = a21Var;
        if ((i3 & 32) != 0) {
            z2 = z11Var.f;
        }
        z11Var.getClass();
        list2.getClass();
        return new z11(i4, i5, z3, list2, a21Var2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z11)) {
            return false;
        }
        z11 z11Var = (z11) obj;
        return this.a == z11Var.a && this.b == z11Var.b && this.c == z11Var.c && tt3.o0(this.d, z11Var.d) && this.e == z11Var.e && this.f == z11Var.f;
    }

    public final int hashCode() {
        int iF = fo0.f(u06.d(fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
        a21 a21Var = this.e;
        return Boolean.hashCode(this.f) + ((iF + (a21Var == null ? 0 : a21Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("ChordUser(transpose=", this.a, ", capo=", this.b, ", simplify=");
        sbU.append(this.c);
        sbU.append(", edits=");
        sbU.append(this.d);
        sbU.append(", version=");
        sbU.append(this.e);
        sbU.append(", capoManual=");
        sbU.append(this.f);
        sbU.append(")");
        return sbU.toString();
    }

    public /* synthetic */ z11() {
        this(0, 0, false, ge2.X, null, false);
    }
}
