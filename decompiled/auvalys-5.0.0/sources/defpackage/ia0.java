package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ia0 implements lf7 {
    public final t14 X;

    public /* synthetic */ ia0(t14 t14Var) {
        this.X = t14Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ia0) {
            return this.X.equals(((ia0) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        return this.X.hashCode();
    }

    public final String toString() {
        return "BaseRequestDelegate(job=" + this.X + ")";
    }
}
