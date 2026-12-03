package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r68 {
    public final lf1 a;

    public /* synthetic */ r68(lf1 lf1Var) {
        this.a = lf1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r68) {
            return tt3.o0(this.a, ((r68) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.a + ")";
    }
}
