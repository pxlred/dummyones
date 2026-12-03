package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tp1 extends eh9 {
    public final lb0 w;

    public tp1(lb0 lb0Var) {
        this.w = lb0Var;
    }

    @Override // defpackage.eh9
    public final int O(int i, int i2, y64 y64Var) {
        return this.w.a(i2, i, y64Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tp1) && tt3.o0(this.w, ((tp1) obj).w);
    }

    public final int hashCode() {
        return this.w.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.w + ")";
    }
}
