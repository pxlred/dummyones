package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wy4 {
    public static final vy4 Companion = new vy4();
    public static final g84[] h = {q42.I(fc4.X, new bv4(7)), null, null, null, null, null, null};
    public final o53 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    public /* synthetic */ wy4(int i, o53 o53Var, float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = (i & 1) == 0 ? o53.Y : o53Var;
        if ((i & 2) == 0) {
            this.b = 0.15f;
        } else {
            this.b = f;
        }
        if ((i & 4) == 0) {
            this.c = 0.3f;
        } else {
            this.c = f2;
        }
        if ((i & 8) == 0) {
            this.d = 0.0f;
        } else {
            this.d = f3;
        }
        if ((i & 16) == 0) {
            this.e = 0.45f;
        } else {
            this.e = f4;
        }
        if ((i & 32) == 0) {
            this.f = 0.0f;
        } else {
            this.f = f5;
        }
        if ((i & 64) == 0) {
            this.g = 0.5f;
        } else {
            this.g = f6;
        }
    }

    public static wy4 a(wy4 wy4Var, o53 o53Var, float f, float f2, float f3, float f4, float f5, float f6, int i) {
        if ((i & 1) != 0) {
            o53Var = wy4Var.a;
        }
        o53 o53Var2 = o53Var;
        if ((i & 2) != 0) {
            f = wy4Var.b;
        }
        float f7 = f;
        if ((i & 4) != 0) {
            f2 = wy4Var.c;
        }
        float f8 = f2;
        if ((i & 8) != 0) {
            f3 = wy4Var.d;
        }
        float f9 = f3;
        if ((i & 16) != 0) {
            f4 = wy4Var.e;
        }
        float f10 = f4;
        if ((i & 32) != 0) {
            f5 = wy4Var.f;
        }
        float f11 = f5;
        if ((i & 64) != 0) {
            f6 = wy4Var.g;
        }
        wy4Var.getClass();
        o53Var2.getClass();
        return new wy4(o53Var2, f7, f8, f9, f10, f11, f6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy4)) {
            return false;
        }
        wy4 wy4Var = (wy4) obj;
        return this.a == wy4Var.a && Float.compare(this.b, wy4Var.b) == 0 && Float.compare(this.c, wy4Var.c) == 0 && Float.compare(this.d, wy4Var.d) == 0 && Float.compare(this.e, wy4Var.e) == 0 && Float.compare(this.f, wy4Var.f) == 0 && Float.compare(this.g, wy4Var.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + yf9.b(this.f, yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Look(grade=");
        sb.append(this.a);
        sb.append(", glow=");
        sb.append(this.b);
        sb.append(", keyLight=");
        u06.A(sb, this.c, ", streak=", this.d, ", sparkle=");
        u06.A(sb, this.e, ", grain=", this.f, ", rim=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public wy4(o53 o53Var, float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = o53Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
    }

    public /* synthetic */ wy4() {
        this(o53.Y, 0.15f, 0.3f, 0.0f, 0.45f, 0.0f, 0.5f);
    }
}
