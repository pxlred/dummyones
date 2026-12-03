package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pd7 extends om3 {
    public static final pd7 l0;
    public final transient ix5 i0;
    public final transient int j0;
    public transient nm3 k0;

    static {
        ix5 ix5Var = new ix5();
        ix5Var.d(3);
        l0 = new pd7(ix5Var);
    }

    public pd7(ix5 ix5Var) {
        this.i0 = ix5Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = ix5Var.c;
            if (i >= i2) {
                this.j0 = i52.W(j);
                return;
            } else {
                w02.D(i, i2);
                j += ix5Var.b[i];
                i++;
            }
        }
    }

    @Override // defpackage.zl3
    public final boolean g() {
        throw null;
    }

    @Override // defpackage.om3
    public final qm3 i() {
        nm3 nm3Var = this.k0;
        if (nm3Var != null) {
            return nm3Var;
        }
        nm3 nm3Var2 = new nm3(this, (byte) 1);
        this.k0 = nm3Var2;
        return nm3Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.j0;
    }
}
