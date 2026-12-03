package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h6a {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public h6a(float f, float f2, float f3, float f4, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static h6a a(h6a h6aVar, float f) {
        return new h6a(h6aVar.a, h6aVar.b, h6aVar.c, f, 0);
    }

    public final float b() {
        return this.d;
    }

    public final float c() {
        return this.c;
    }

    public final float d() {
        return this.b;
    }

    public final float e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h6a)) {
            return false;
        }
        h6a h6aVar = (h6a) obj;
        return Float.compare(this.a, h6aVar.a) == 0 && Float.compare(this.b, h6aVar.b) == 0 && Float.compare(this.c, h6aVar.c) == 0 && Float.compare(this.d, h6aVar.d) == 0;
    }

    public final int hashCode() {
        return yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("ZoomValue(zoomRatio=", this.a, ", minZoomRatio=", this.b, ", maxZoomRatio=");
        sbP.append(this.c);
        sbP.append(", activeIntrinsicZoomRatio=");
        sbP.append(this.d);
        sbP.append(", linearZoom=null)");
        return sbP.toString();
    }
}
