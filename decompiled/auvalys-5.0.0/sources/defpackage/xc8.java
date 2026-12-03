package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xc8 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public xc8(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc8)) {
            return false;
        }
        xc8 xc8Var = (xc8) obj;
        return Float.compare(this.a, xc8Var.a) == 0 && Float.compare(this.b, xc8Var.b) == 0 && Float.compare(this.c, xc8Var.c) == 0 && Float.compare(this.d, xc8Var.d) == 0 && Float.compare(this.e, xc8Var.e) == 0 && Float.compare(this.f, xc8Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("SongMood(energy=", this.a, ", bpm=", this.b, ", pulse=");
        u06.A(sbP, this.c, ", levelDb=", this.d, ", bassShare=");
        sbP.append(this.e);
        sbP.append(", brightShare=");
        sbP.append(this.f);
        sbP.append(")");
        return sbP.toString();
    }
}
