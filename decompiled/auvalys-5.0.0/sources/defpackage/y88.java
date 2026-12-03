package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y88 implements ua2 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public y88(int i) {
        this.a = i;
    }

    @Override // defpackage.qo
    public final wo9 a(bh9 bh9Var) {
        return new cp9(this.a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y88) && ((y88) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }
}
