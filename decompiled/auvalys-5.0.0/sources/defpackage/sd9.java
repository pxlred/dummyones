package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sd9 {
    public final int a;
    public final boolean b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final int g;

    public sd9(int i, boolean z, float f, float f2, float f3, float f4, int i2) {
        this.a = i;
        this.b = z;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd9)) {
            return false;
        }
        sd9 sd9Var = (sd9) obj;
        return this.a == sd9Var.a && this.b == sd9Var.b && this.c == sd9Var.c && this.d == sd9Var.d && this.e == sd9Var.e && this.f == sd9Var.f && this.g == sd9Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + yf9.b(this.f, yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, u06.d(u06.d(this.a * 31, 31, this.b), 31, false), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformationInfo(sourceRotation=");
        sb.append(this.a);
        sb.append(", isSourceMirroredHorizontally=");
        sb.append(this.b);
        sb.append(", isSourceMirroredVertically=false, cropRectLeft=");
        u06.A(sb, this.c, ", cropRectTop=", this.d, ", cropRectRight=");
        u06.A(sb, this.e, ", cropRectBottom=", this.f, ", transformationMode=");
        return u06.p(sb, this.g, ")");
    }
}
