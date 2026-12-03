package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vu0 {
    public static final uu0 Companion = new uu0();
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final boolean h;

    public /* synthetic */ vu0(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
        if (7 != (i & 7)) {
            kz7.F0(i, 7, tu0.a.d());
            throw null;
        }
        this.a = f;
        this.b = f2;
        this.c = f3;
        if ((i & 8) == 0) {
            this.d = 0.0f;
        } else {
            this.d = f4;
        }
        if ((i & 16) == 0) {
            this.e = 0.0f;
        } else {
            this.e = f5;
        }
        if ((i & 32) == 0) {
            this.f = 0.0f;
        } else {
            this.f = f6;
        }
        if ((i & 64) == 0) {
            this.g = 0.5f;
        } else {
            this.g = f7;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
    }

    public static vu0 a(vu0 vu0Var, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        if ((i & 1) != 0) {
            f = vu0Var.a;
        }
        float f8 = f;
        if ((i & 2) != 0) {
            f2 = vu0Var.b;
        }
        float f9 = f2;
        if ((i & 4) != 0) {
            f3 = vu0Var.c;
        }
        float f10 = f3;
        if ((i & 8) != 0) {
            f4 = vu0Var.d;
        }
        float f11 = f4;
        if ((i & 16) != 0) {
            f5 = vu0Var.e;
        }
        float f12 = f5;
        if ((i & 32) != 0) {
            f6 = vu0Var.f;
        }
        float f13 = f6;
        float f14 = (i & 64) != 0 ? vu0Var.g : f7;
        boolean z = (i & 128) != 0 ? vu0Var.h : true;
        vu0Var.getClass();
        return new vu0(f8, f9, f10, f11, f12, f13, f14, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu0)) {
            return false;
        }
        vu0 vu0Var = (vu0) obj;
        return Float.compare(this.a, vu0Var.a) == 0 && Float.compare(this.b, vu0Var.b) == 0 && Float.compare(this.c, vu0Var.c) == 0 && Float.compare(this.d, vu0Var.d) == 0 && Float.compare(this.e, vu0Var.e) == 0 && Float.compare(this.f, vu0Var.f) == 0 && Float.compare(this.g, vu0Var.g) == 0 && this.h == vu0Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + yf9.b(this.g, yf9.b(this.f, yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("CardState(x=", this.a, ", y=", this.b, ", scale=");
        u06.A(sbP, this.c, ", turn=", this.d, ", tiltSide=");
        u06.A(sbP, this.e, ", tiltForward=", this.f, ", lift=");
        sbP.append(this.g);
        sbP.append(", moved=");
        sbP.append(this.h);
        sbP.append(")");
        return sbP.toString();
    }

    public vu0(float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = z;
    }

    public /* synthetic */ vu0(float f, float f2, float f3, float f4, float f5, int i) {
        this(f, f2, f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? 0.0f : f5, 0.0f, 0.5f, false);
    }
}
