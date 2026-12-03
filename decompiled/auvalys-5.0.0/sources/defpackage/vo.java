package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vo extends wo {
    public float a;
    public float b;
    public float c;
    public float d;

    public vo(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.wo
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.wo
    public final int b() {
        return 4;
    }

    @Override // defpackage.wo
    public final wo c() {
        return new vo(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.wo
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.wo
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vo)) {
            return false;
        }
        vo voVar = (vo) obj;
        return voVar.a == this.a && voVar.b == this.b && voVar.c == this.c && voVar.d == this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        StringBuilder sbP = wl1.p("AnimationVector4D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbP.append(f3);
        sbP.append(", v4 = ");
        sbP.append(f4);
        return sbP.toString();
    }
}
