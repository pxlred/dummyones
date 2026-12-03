package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class st4 {
    public static final rt4 Companion = new rt4();
    public final boolean a;
    public final boolean b;

    public /* synthetic */ st4(int i, boolean z, boolean z2) {
        this.a = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.b = true;
        } else {
            this.b = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st4)) {
            return false;
        }
        st4 st4Var = (st4) obj;
        return this.a == st4Var.a && this.b == st4Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "State(rulesAccepted=" + this.a + ", autoAdd=" + this.b + ")";
    }

    public st4(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public /* synthetic */ st4() {
        this(false, true);
    }
}
