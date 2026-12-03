package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yt5 extends x32 {
    public final rt5 f;

    public yt5(rt5 rt5Var) {
        rt5Var.getClass();
        this.f = rt5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && yt5.class == obj.getClass() && tt3.o0(this.f, ((yt5) obj).f);
    }

    public final int hashCode() {
        return this.f.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.f + ", direction=-1)";
    }
}
