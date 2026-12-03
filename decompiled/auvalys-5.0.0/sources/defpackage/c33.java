package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c33 implements cg1 {
    public final zf1 X;

    public c33(zf1 zf1Var) {
        this.X = zf1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c33) {
            return this.X.equals(((c33) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        return this.X.hashCode() * 31;
    }
}
