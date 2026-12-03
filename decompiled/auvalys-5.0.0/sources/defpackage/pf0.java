package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pf0 implements l69 {
    public final b08 a;
    public final float b;

    public pf0(b08 b08Var, float f) {
        this.a = b08Var;
        this.b = f;
    }

    @Override // defpackage.l69
    public final long a() {
        float[] fArr = l91.a;
        return k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
    }

    @Override // defpackage.l69
    public final nf0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pf0)) {
            return false;
        }
        pf0 pf0Var = (pf0) obj;
        return this.a.equals(pf0Var.a) && Float.compare(this.b, pf0Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.a + ", alpha=" + this.b + ")";
    }

    @Override // defpackage.l69
    public final float u() {
        return this.b;
    }
}
