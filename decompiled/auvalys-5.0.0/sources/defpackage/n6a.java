package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n6a {
    public final float a;
    public final float b;
    public final float c;

    public n6a(Double d, Double d2) {
        Double dValueOf = Double.valueOf(1.0d);
        float fFloatValue = d.floatValue();
        float fFloatValue2 = d2.floatValue();
        float fFloatValue3 = dValueOf.floatValue();
        this.a = fFloatValue;
        this.b = fFloatValue2;
        this.c = fFloatValue3;
    }

    public final float a() {
        float f = 1.0f - this.a;
        float f2 = this.b;
        return ((f - f2) * this.c) / f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6a)) {
            return false;
        }
        n6a n6aVar = (n6a) obj;
        return Float.compare(this.a, n6aVar.a) == 0 && Float.compare(this.b, n6aVar.b) == 0 && Float.compare(this.c, n6aVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + yf9.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "xyY(x=" + this.a + ", y=" + this.b + ", Y=" + this.c + ')';
    }
}
