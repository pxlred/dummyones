package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c53 {
    public static final b53 Companion = new b53();
    public static final g84[] n = {null, null, null, null, null, null, null, null, null, null, null, q42.I(fc4.X, new dh2(19)), null};
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final o08 l;
    public final boolean m;

    public /* synthetic */ c53(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, o08 o08Var, boolean z) {
        if ((i & 1) == 0) {
            this.a = 0.5f;
        } else {
            this.a = f;
        }
        if ((i & 2) == 0) {
            this.b = 0.4f;
        } else {
            this.b = f2;
        }
        if ((i & 4) == 0) {
            this.c = 0.6f;
        } else {
            this.c = f3;
        }
        if ((i & 8) == 0) {
            this.d = 0.85f;
        } else {
            this.d = f4;
        }
        if ((i & 16) == 0) {
            this.e = 0.5f;
        } else {
            this.e = f5;
        }
        if ((i & 32) == 0) {
            this.f = 0.5f;
        } else {
            this.f = f6;
        }
        if ((i & 64) == 0) {
            this.g = 0.25f;
        } else {
            this.g = f7;
        }
        if ((i & 128) == 0) {
            this.h = 0.6f;
        } else {
            this.h = f8;
        }
        if ((i & 256) == 0) {
            this.i = 0.5f;
        } else {
            this.i = f9;
        }
        if ((i & 512) == 0) {
            this.j = 0.5f;
        } else {
            this.j = f10;
        }
        if ((i & 1024) == 0) {
            this.k = 115.0f;
        } else {
            this.k = f11;
        }
        if ((i & 2048) == 0) {
            this.l = o08.Y;
        } else {
            this.l = o08Var;
        }
        this.m = (i & 4096) == 0 ? false : z;
    }

    public static c53 a(c53 c53Var, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, o08 o08Var, int i) {
        if ((i & 1) != 0) {
            f = c53Var.a;
        }
        float f12 = f;
        float f13 = (i & 2) != 0 ? c53Var.b : f2;
        float f14 = (i & 4) != 0 ? c53Var.c : f3;
        float f15 = (i & 8) != 0 ? c53Var.d : f4;
        float f16 = (i & 16) != 0 ? c53Var.e : f5;
        float f17 = (i & 32) != 0 ? c53Var.f : f6;
        float f18 = (i & 64) != 0 ? c53Var.g : f7;
        float f19 = (i & 128) != 0 ? c53Var.h : f8;
        float f20 = (i & 256) != 0 ? c53Var.i : f9;
        float f21 = (i & 512) != 0 ? c53Var.j : f10;
        float f22 = (i & 1024) != 0 ? c53Var.k : f11;
        o08 o08Var2 = (i & 2048) != 0 ? c53Var.l : o08Var;
        boolean z = (i & 4096) != 0 ? c53Var.m : true;
        c53Var.getClass();
        o08Var2.getClass();
        return new c53(f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, o08Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c53)) {
            return false;
        }
        c53 c53Var = (c53) obj;
        return Float.compare(this.a, c53Var.a) == 0 && Float.compare(this.b, c53Var.b) == 0 && Float.compare(this.c, c53Var.c) == 0 && Float.compare(this.d, c53Var.d) == 0 && Float.compare(this.e, c53Var.e) == 0 && Float.compare(this.f, c53Var.f) == 0 && Float.compare(this.g, c53Var.g) == 0 && Float.compare(this.h, c53Var.h) == 0 && Float.compare(this.i, c53Var.i) == 0 && Float.compare(this.j, c53Var.j) == 0 && Float.compare(this.k, c53Var.k) == 0 && this.l == c53Var.l && this.m == c53Var.m;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.m) + ((this.l.hashCode() + yf9.b(this.k, yf9.b(this.j, yf9.b(this.i, yf9.b(this.h, yf9.b(this.g, yf9.b(this.f, yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("GlassStyle(perspective=", this.a, ", thickness=", this.b, ", frost=");
        u06.A(sbP, this.c, ", opacity=", this.d, ", corners=");
        u06.A(sbP, this.e, ", reflection=", this.f, ", depthOfField=");
        u06.A(sbP, this.g, ", shadowStrength=", this.h, ", shadowBlur=");
        u06.A(sbP, this.i, ", shadowDistance=", this.j, ", shadowDirection=");
        sbP.append(this.k);
        sbP.append(", shadowTone=");
        sbP.append(this.l);
        sbP.append(", directionTouched=");
        return u06.t(sbP, this.m, ")");
    }

    public c53(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, o08 o08Var, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
        this.j = f10;
        this.k = f11;
        this.l = o08Var;
        this.m = z;
    }

    public /* synthetic */ c53(float f, int i, boolean z) {
        this(0.5f, 0.4f, 0.6f, 0.85f, 0.5f, 0.5f, 0.25f, 0.6f, 0.5f, 0.5f, (i & 1024) != 0 ? 115.0f : f, o08.Y, (i & 4096) != 0 ? false : z);
    }
}
