package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xf9 extends vf9 {
    public final yb6 h0;

    public xf9(yb6 yb6Var) {
        this.h0 = yb6Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.Z;
        this.Z = i + 2;
        Object[] objArr = this.X;
        return new gq5(this.h0, objArr[i], objArr[i + 1]);
    }
}
