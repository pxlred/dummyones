package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wi7 {
    public final boolean a;
    public final float b;
    public final z81 c;
    public final vi7 d;
    public final ri7 e;
    public final ti7 f;
    public final pi7 g;

    public wi7(boolean z, float f, h02 h02Var, vi7 vi7Var, ri7 ri7Var, ti7 ti7Var, pi7 pi7Var) {
        this.a = z;
        this.b = f;
        this.c = h02Var;
        this.d = vi7Var;
        this.e = ri7Var;
        this.f = ti7Var;
        this.g = pi7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi7)) {
            return false;
        }
        wi7 wi7Var = (wi7) obj;
        return this.a == wi7Var.a && d72.b(this.b, wi7Var.b) && tt3.o0(this.c, wi7Var.c) && this.d.equals(wi7Var.d) && this.e.equals(wi7Var.e) && this.f.equals(wi7Var.f) && this.g.equals(wi7Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + yf9.b(this.b, Boolean.hashCode(this.a) * 31, 31)) * 31)) * 31)) * 31)) * 31);
    }
}
