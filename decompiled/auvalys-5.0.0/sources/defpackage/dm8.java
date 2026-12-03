package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dm8 {
    public static final cm8 Companion = new cm8();
    public static final g84[] i = {null, q42.I(fc4.X, new zg8((byte) 9)), null, null, null, null, null, null};
    public final String a;
    public final fm8 b;
    public final String c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final boolean h;

    public /* synthetic */ dm8(int i2, String str, fm8 fm8Var, String str2, float f, float f2, float f3, float f4, boolean z) {
        if (27 != (i2 & 27)) {
            kz7.F0(i2, 27, bm8.a.d());
            throw null;
        }
        this.a = str;
        this.b = fm8Var;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        this.d = f;
        this.e = f2;
        if ((i2 & 32) == 0) {
            this.f = 1.0f;
        } else {
            this.f = f3;
        }
        if ((i2 & 64) == 0) {
            this.g = 0.0f;
        } else {
            this.g = f4;
        }
        if ((i2 & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
    }

    public static dm8 a(dm8 dm8Var, String str, float f, float f2, float f3, float f4, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            str = dm8Var.a;
        }
        String str2 = str;
        fm8 fm8Var = dm8Var.b;
        String str3 = dm8Var.c;
        if ((i2 & 8) != 0) {
            f = dm8Var.d;
        }
        float f5 = f;
        if ((i2 & 16) != 0) {
            f2 = dm8Var.e;
        }
        float f6 = f2;
        if ((i2 & 32) != 0) {
            f3 = dm8Var.f;
        }
        float f7 = f3;
        float f8 = (i2 & 64) != 0 ? dm8Var.g : f4;
        boolean z2 = (i2 & 128) != 0 ? dm8Var.h : z;
        dm8Var.getClass();
        str2.getClass();
        fm8Var.getClass();
        return new dm8(str2, fm8Var, str3, f5, f6, f7, f8, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm8)) {
            return false;
        }
        dm8 dm8Var = (dm8) obj;
        return tt3.o0(this.a, dm8Var.a) && this.b == dm8Var.b && tt3.o0(this.c, dm8Var.c) && Float.compare(this.d, dm8Var.d) == 0 && Float.compare(this.e, dm8Var.e) == 0 && Float.compare(this.f, dm8Var.f) == 0 && Float.compare(this.g, dm8Var.g) == 0 && this.h == dm8Var.h;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return Boolean.hashCode(this.h) + yf9.b(this.g, yf9.b(this.f, yf9.b(this.e, yf9.b(this.d, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerItem(uid=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", userId=");
        sb.append(this.c);
        sb.append(", x=");
        sb.append(this.d);
        sb.append(", y=");
        u06.A(sb, this.e, ", size=", this.f, ", turn=");
        sb.append(this.g);
        sb.append(", mirror=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public dm8(String str, fm8 fm8Var, String str2, float f, float f2, float f3, float f4, boolean z) {
        this.a = str;
        this.b = fm8Var;
        this.c = str2;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = f4;
        this.h = z;
    }
}
