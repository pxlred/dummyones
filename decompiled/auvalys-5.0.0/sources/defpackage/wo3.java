package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wo3 extends fm3 {
    public final /* synthetic */ nm3 Z;

    public wo3(nm3 nm3Var) {
        this.Z = nm3Var;
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return this.Z.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        nm3 nm3Var = this.Z;
        switch (nm3Var.h0) {
            case 0:
                ix5 ix5Var = ((pd7) nm3Var.i0).i0;
                w02.D(i, ix5Var.c);
                return new hx5(ix5Var, i);
            default:
                ix5 ix5Var2 = ((pd7) nm3Var.i0).i0;
                w02.D(i, ix5Var2.c);
                return ix5Var2.a[i];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Z.size();
    }
}
