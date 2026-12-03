package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dd6 {
    public static final cd6 Companion = new cd6();
    public static final g84[] l;
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final boolean e;
    public final float f;
    public final float g;
    public final float h;
    public final pi4 i;
    public final boolean j;
    public final hf2 k;

    static {
        ou5 ou5Var = new ou5((byte) 12);
        fc4 fc4Var = fc4.X;
        l = new g84[]{null, null, null, null, null, null, null, null, q42.I(fc4Var, ou5Var), null, q42.I(fc4Var, new ou5((byte) 13))};
    }

    public /* synthetic */ dd6(int i, float f, float f2, float f3, int i2, boolean z, float f4, float f5, float f6, pi4 pi4Var, boolean z2, hf2 hf2Var) {
        this.a = (i & 1) == 0 ? 1.0f : f;
        if ((i & 2) == 0) {
            this.b = 0.0f;
        } else {
            this.b = f2;
        }
        if ((i & 4) == 0) {
            this.c = 0.0f;
        } else {
            this.c = f3;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i2;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 32) == 0) {
            this.f = 0.12f;
        } else {
            this.f = f4;
        }
        if ((i & 64) == 0) {
            this.g = 0.0f;
        } else {
            this.g = f5;
        }
        if ((i & 128) == 0) {
            this.h = 0.35f;
        } else {
            this.h = f6;
        }
        if ((i & 256) == 0) {
            this.i = pi4.Z;
        } else {
            this.i = pi4Var;
        }
        if ((i & 512) == 0) {
            this.j = true;
        } else {
            this.j = z2;
        }
        if ((i & 1024) == 0) {
            this.k = hf2.Y;
        } else {
            this.k = hf2Var;
        }
    }

    public static dd6 a(dd6 dd6Var, float f, float f2, float f3, int i, boolean z, float f4, float f5, float f6, pi4 pi4Var, boolean z2, hf2 hf2Var, int i2) {
        if ((i2 & 1) != 0) {
            f = dd6Var.a;
        }
        float f7 = f;
        if ((i2 & 2) != 0) {
            f2 = dd6Var.b;
        }
        float f8 = f2;
        if ((i2 & 4) != 0) {
            f3 = dd6Var.c;
        }
        float f9 = f3;
        int i3 = (i2 & 8) != 0 ? dd6Var.d : i;
        boolean z3 = (i2 & 16) != 0 ? dd6Var.e : z;
        float f10 = (i2 & 32) != 0 ? dd6Var.f : f4;
        float f11 = (i2 & 64) != 0 ? dd6Var.g : f5;
        float f12 = (i2 & 128) != 0 ? dd6Var.h : f6;
        pi4 pi4Var2 = (i2 & 256) != 0 ? dd6Var.i : pi4Var;
        boolean z4 = (i2 & 512) != 0 ? dd6Var.j : z2;
        hf2 hf2Var2 = (i2 & 1024) != 0 ? dd6Var.k : hf2Var;
        dd6Var.getClass();
        pi4Var2.getClass();
        hf2Var2.getClass();
        return new dd6(f7, f8, f9, i3, z3, f10, f11, f12, pi4Var2, z4, hf2Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd6)) {
            return false;
        }
        dd6 dd6Var = (dd6) obj;
        return Float.compare(this.a, dd6Var.a) == 0 && Float.compare(this.b, dd6Var.b) == 0 && Float.compare(this.c, dd6Var.c) == 0 && this.d == dd6Var.d && this.e == dd6Var.e && Float.compare(this.f, dd6Var.f) == 0 && Float.compare(this.g, dd6Var.g) == 0 && Float.compare(this.h, dd6Var.h) == 0 && this.i == dd6Var.i && this.j == dd6Var.j && this.k == dd6Var.k;
    }

    public final int hashCode() {
        return this.k.hashCode() + u06.d((this.i.hashCode() + yf9.b(this.h, yf9.b(this.g, yf9.b(this.f, u06.d(fo0.d(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31), 31), 31)) * 31, 31, this.j);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("PhotoState(zoom=", this.a, ", panX=", this.b, ", panY=");
        sbP.append(this.c);
        sbP.append(", rotation=");
        sbP.append(this.d);
        sbP.append(", mirror=");
        sbP.append(this.e);
        sbP.append(", dim=");
        sbP.append(this.f);
        sbP.append(", blur=");
        u06.A(sbP, this.g, ", cardLight=", this.h, ", lightColor=");
        sbP.append(this.i);
        sbP.append(", moves=");
        sbP.append(this.j);
        sbP.append(", enhance=");
        sbP.append(this.k);
        sbP.append(")");
        return sbP.toString();
    }

    public dd6(float f, float f2, float f3, int i, boolean z, float f4, float f5, float f6, pi4 pi4Var, boolean z2, hf2 hf2Var) {
        pi4Var.getClass();
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = z;
        this.f = f4;
        this.g = f5;
        this.h = f6;
        this.i = pi4Var;
        this.j = z2;
        this.k = hf2Var;
    }

    public /* synthetic */ dd6(float f, float f2, float f3, pi4 pi4Var, int i) {
        this(1.0f, 0.0f, 0.0f, 0, false, (i & 32) != 0 ? 0.12f : f, (i & 64) != 0 ? 0.0f : f2, (i & 128) != 0 ? 0.35f : f3, (i & 256) != 0 ? pi4.Z : pi4Var, true, hf2.Y);
    }
}
