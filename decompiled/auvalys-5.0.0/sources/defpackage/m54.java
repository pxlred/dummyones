package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m54 {
    public final Float a;
    public dc2 b;

    public m54(Float f, dc2 dc2Var) {
        this.a = f;
        this.b = dc2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m54)) {
            return false;
        }
        m54 m54Var = (m54) obj;
        return m54Var.a.equals(this.a) && tt3.o0(m54Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + fo0.d(0, this.a.hashCode() * 31, 31);
    }
}
