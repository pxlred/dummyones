package defpackage;

import android.graphics.Rect;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l0a {
    public final wd0 a;
    public final float b;

    public l0a(Rect rect, float f) {
        this.a = new wd0(rect);
        this.b = f;
    }

    public final Rect a() {
        wd0 wd0Var = this.a;
        wd0Var.getClass();
        return new Rect(wd0Var.a, wd0Var.b, wd0Var.c, wd0Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!l0a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        l0a l0aVar = (l0a) obj;
        return tt3.o0(this.a, l0aVar.a) && this.b == l0aVar.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }

    public l0a(wd0 wd0Var, float f) {
        this.a = wd0Var;
        this.b = f;
    }
}
