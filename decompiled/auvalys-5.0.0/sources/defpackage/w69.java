package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w69 {
    public static final v69 Companion = new v69();
    public static final g84[] i = {null, null, q42.I(fc4.X, new zg8((byte) 27)), null, null, null, null, null};
    public final String a;
    public final String b;
    public final a89 c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public /* synthetic */ w69(int i2, String str, String str2, a89 a89Var, int i3, float f, float f2, float f3, float f4) {
        if (51 != (i2 & 51)) {
            kz7.F0(i2, 51, u69.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.c = a89.Y;
        } else {
            this.c = a89Var;
        }
        if ((i2 & 8) == 0) {
            this.d = -1;
        } else {
            this.d = i3;
        }
        this.e = f;
        this.f = f2;
        if ((i2 & 64) == 0) {
            this.g = 1.0f;
        } else {
            this.g = f3;
        }
        if ((i2 & 128) == 0) {
            this.h = 0.0f;
        } else {
            this.h = f4;
        }
    }

    public static w69 a(w69 w69Var, String str, String str2, a89 a89Var, int i2, float f, float f2, float f3, float f4, int i3) {
        if ((i3 & 1) != 0) {
            str = w69Var.a;
        }
        String str3 = str;
        if ((i3 & 2) != 0) {
            str2 = w69Var.b;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            a89Var = w69Var.c;
        }
        a89 a89Var2 = a89Var;
        if ((i3 & 8) != 0) {
            i2 = w69Var.d;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            f = w69Var.e;
        }
        float f5 = f;
        if ((i3 & 32) != 0) {
            f2 = w69Var.f;
        }
        float f6 = f2;
        float f7 = (i3 & 64) != 0 ? w69Var.g : f3;
        float f8 = (i3 & 128) != 0 ? w69Var.h : f4;
        w69Var.getClass();
        str3.getClass();
        str4.getClass();
        a89Var2.getClass();
        return new w69(str3, str4, a89Var2, i4, f5, f6, f7, f8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w69)) {
            return false;
        }
        w69 w69Var = (w69) obj;
        return tt3.o0(this.a, w69Var.a) && tt3.o0(this.b, w69Var.b) && this.c == w69Var.c && this.d == w69Var.d && Float.compare(this.e, w69Var.e) == 0 && Float.compare(this.f, w69Var.f) == 0 && Float.compare(this.g, w69Var.g) == 0 && Float.compare(this.h, w69Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + yf9.b(this.g, yf9.b(this.f, yf9.b(this.e, fo0.d(this.d, (this.c.hashCode() + u06.c(this.a.hashCode() * 31, 31, this.b)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("TextItem(uid=", this.a, ", text=", this.b, ", style=");
        sbO.append(this.c);
        sbO.append(", color=");
        sbO.append(this.d);
        sbO.append(", x=");
        u06.A(sbO, this.e, ", y=", this.f, ", size=");
        sbO.append(this.g);
        sbO.append(", turn=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }

    public w69(String str, String str2, a89 a89Var, int i2, float f, float f2, float f3, float f4) {
        a89Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = a89Var;
        this.d = i2;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
    }
}
