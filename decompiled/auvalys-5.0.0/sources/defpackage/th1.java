package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class th1 implements rm7 {
    public final rm7 X;

    public th1(rm7 rm7Var) {
        this.X = rm7Var;
    }

    @Override // defpackage.rm7
    public final void C(int i, String str) {
        str.getClass();
        this.X.C(i, str);
    }

    @Override // defpackage.rm7
    public final boolean F() {
        return this.X.F();
    }

    @Override // defpackage.rm7
    public final void I(double d) {
        this.X.I(d);
    }

    @Override // defpackage.rm7
    public final String X(int i) {
        return this.X.X(i);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        rm7 rm7Var = this.X;
        rm7Var.reset();
        rm7Var.i();
    }

    @Override // defpackage.rm7
    public final void g(int i, long j) {
        this.X.g(i, j);
    }

    @Override // defpackage.rm7
    public final int getColumnCount() {
        return this.X.getColumnCount();
    }

    @Override // defpackage.rm7
    public final String getColumnName(int i) {
        return this.X.getColumnName(i);
    }

    @Override // defpackage.rm7
    public final double getDouble(int i) {
        return this.X.getDouble(i);
    }

    @Override // defpackage.rm7
    public final long getLong(int i) {
        return this.X.getLong(i);
    }

    @Override // defpackage.rm7
    public final void h(int i) {
        this.X.h(i);
    }

    @Override // defpackage.rm7
    public final void i() {
        this.X.i();
    }

    @Override // defpackage.rm7
    public final boolean isNull(int i) {
        return this.X.isNull(i);
    }

    @Override // defpackage.rm7
    public final void reset() {
        this.X.reset();
    }

    @Override // defpackage.rm7
    public final boolean u0() {
        return this.X.u0();
    }
}
