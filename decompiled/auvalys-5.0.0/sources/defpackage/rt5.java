package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rt5 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public rt5(int i, float f, float f2, float f3, long j) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rt5.class == obj.getClass()) {
            rt5 rt5Var = (rt5) obj;
            return this.c == rt5Var.c && this.d == rt5Var.d && this.b == rt5Var.b && this.a == rt5Var.a && this.e == rt5Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + fo0.d(this.a, yf9.b(this.b, yf9.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.c + ", touchY=" + this.d + ", progress=" + this.b + ", swipeEdge=" + this.a + ", frameTimeMillis=" + this.e + ')';
    }
}
