package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y08 {
    public final x08 a;
    public final n18 b;
    public final String c;
    public final b28 d;
    public final w08 e;
    public final int f;
    public final int g;

    public /* synthetic */ y08(String str, int i) {
        this(x08.Y, (i & 2) != 0 ? n18.h0 : n18.j0, (i & 4) != 0 ? "inter" : str, b28.Z, w08.X, -15592942, 0);
    }

    public static y08 a(y08 y08Var, x08 x08Var, n18 n18Var, String str, b28 b28Var, w08 w08Var, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            x08Var = y08Var.a;
        }
        x08 x08Var2 = x08Var;
        if ((i3 & 2) != 0) {
            n18Var = y08Var.b;
        }
        n18 n18Var2 = n18Var;
        if ((i3 & 4) != 0) {
            str = y08Var.c;
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            b28Var = y08Var.d;
        }
        b28 b28Var2 = b28Var;
        if ((i3 & 16) != 0) {
            w08Var = y08Var.e;
        }
        w08 w08Var2 = w08Var;
        if ((i3 & 32) != 0) {
            i = y08Var.f;
        }
        int i4 = i;
        if ((i3 & 64) != 0) {
            i2 = y08Var.g;
        }
        y08Var.getClass();
        x08Var2.getClass();
        n18Var2.getClass();
        b28Var2.getClass();
        w08Var2.getClass();
        return new y08(x08Var2, n18Var2, str2, b28Var2, w08Var2, i4, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y08)) {
            return false;
        }
        y08 y08Var = (y08) obj;
        return this.a == y08Var.a && this.b == y08Var.b && tt3.o0(this.c, y08Var.c) && this.d == y08Var.d && this.e == y08Var.e && this.f == y08Var.f && this.g == y08Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return Integer.hashCode(this.g) + fo0.d(this.f, (this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareCardOptions(background=");
        sb.append(this.a);
        sb.append(", ratio=");
        sb.append(this.b);
        sb.append(", font=");
        sb.append(this.c);
        sb.append(", weight=");
        sb.append(this.d);
        sb.append(", align=");
        sb.append(this.e);
        sb.append(", solid=");
        sb.append(this.f);
        sb.append(", textColor=");
        return u06.p(sb, this.g, ")");
    }

    public y08(x08 x08Var, n18 n18Var, String str, b28 b28Var, w08 w08Var, int i, int i2) {
        n18Var.getClass();
        this.a = x08Var;
        this.b = n18Var;
        this.c = str;
        this.d = b28Var;
        this.e = w08Var;
        this.f = i;
        this.g = i2;
    }
}
