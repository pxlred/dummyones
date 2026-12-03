package defpackage;

import android.graphics.RenderEffect;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gd0 extends le7 {
    public final le7 b;
    public final float c;
    public final float d;
    public final int e;

    public gd0(le7 le7Var, float f, float f2, int i) {
        this.b = le7Var;
        this.c = f;
        this.d = f2;
        this.e = i;
    }

    @Override // defpackage.le7
    public final RenderEffect b() {
        float f = this.c;
        float f2 = this.d;
        if (f == 0.0f && f2 == 0.0f) {
            return RenderEffect.createOffsetEffect(0.0f, 0.0f);
        }
        le7 le7Var = this.b;
        int i = this.e;
        return le7Var == null ? RenderEffect.createBlurEffect(f, f2, s38.b1(i)) : RenderEffect.createBlurEffect(f, f2, le7Var.a(), s38.b1(i));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd0)) {
            return false;
        }
        gd0 gd0Var = (gd0) obj;
        return this.c == gd0Var.c && this.d == gd0Var.d && this.e == gd0Var.e && tt3.o0(this.b, gd0Var.b);
    }

    public final int hashCode() {
        le7 le7Var = this.b;
        return Integer.hashCode(this.e) + yf9.b(this.d, yf9.b(this.c, (le7Var != null ? le7Var.hashCode() : 0) * 31, 31), 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=" + this.b + ", radiusX=" + this.c + ", radiusY=" + this.d + ", edgeTreatment=" + tm8.f(this.e) + ")";
    }
}
