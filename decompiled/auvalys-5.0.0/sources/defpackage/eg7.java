package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eg7 {
    public final int a;
    public final ax2 b;
    public final zw2 c;

    public eg7(int i, ax2 ax2Var, zw2 zw2Var) {
        this.a = i;
        this.b = ax2Var;
        this.c = zw2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg7)) {
            return false;
        }
        eg7 eg7Var = (eg7) obj;
        return this.a == eg7Var.a && tt3.o0(this.b, eg7Var.b) && this.c.equals(eg7Var.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + fo0.d(0, fo0.d(0, ((this.a * 31) + this.b.X) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.b + ", style=Normal, loadingStrategy=Blocking)";
    }
}
