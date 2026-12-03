package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class be7 extends k02 {
    public final k02 g;
    public final int h;

    public be7(k02 k02Var, int i) {
        this.g = k02Var;
        this.h = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof be7)) {
            return false;
        }
        be7 be7Var = (be7) obj;
        return be7Var.g.equals(this.g) && be7Var.h == this.h;
    }

    public final int hashCode() {
        return this.g.hashCode() + (this.h * 31);
    }
}
