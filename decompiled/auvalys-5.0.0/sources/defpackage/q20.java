package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q20 {
    public final int a;

    public /* synthetic */ q20(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q20) {
            return this.a == ((q20) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("AutoClearFocusBehavior(value=", this.a, ")");
    }
}
