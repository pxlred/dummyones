package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uo extends wo {
    public float a;
    public float b;
    public float c;

    public uo(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // defpackage.wo
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // defpackage.wo
    public final int b() {
        return 3;
    }

    @Override // defpackage.wo
    public final wo c() {
        return new uo(0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.wo
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // defpackage.wo
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uo)) {
            return false;
        }
        uo uoVar = (uo) obj;
        return uoVar.a == this.a && uoVar.b == this.b && uoVar.c == this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + yf9.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        StringBuilder sbP = wl1.p("AnimationVector3D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbP.append(f3);
        return sbP.toString();
    }
}
