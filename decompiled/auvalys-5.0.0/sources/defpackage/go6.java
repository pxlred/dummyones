package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class go6 implements rm7 {
    public final rm7 X;
    public final long Y;
    public final /* synthetic */ mo6 Z;

    public go6(mo6 mo6Var, rm7 rm7Var) {
        rm7Var.getClass();
        this.Z = mo6Var;
        this.X = rm7Var;
        this.Y = hl8.i();
    }

    @Override // defpackage.rm7
    public final void C(int i, String str) {
        str.getClass();
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            this.X.C(i, str);
        } else {
            w02.B0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public final void I(double d) {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            this.X.I(d);
        } else {
            w02.B0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public final String X(int i) {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            return this.X.X(i);
        }
        w02.B0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            this.X.close();
        } else {
            w02.B0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public final void g(int i, long j) {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            this.X.g(i, j);
        } else {
            w02.B0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public final int getColumnCount() {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            return this.X.getColumnCount();
        }
        w02.B0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rm7
    public final String getColumnName(int i) {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            return this.X.getColumnName(i);
        }
        w02.B0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rm7
    public final double getDouble(int i) {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            return this.X.getDouble(i);
        }
        w02.B0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rm7
    public final long getLong(int i) {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            return this.X.getLong(i);
        }
        w02.B0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rm7
    public final void h(int i) {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            this.X.h(i);
        } else {
            w02.B0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public final void i() {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            this.X.i();
        } else {
            w02.B0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public final boolean isNull(int i) {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            return this.X.isNull(i);
        }
        w02.B0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rm7
    public final void reset() {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            this.X.reset();
        } else {
            w02.B0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public final boolean u0() {
        if (this.Z.e) {
            w02.B0(21, "Statement is recycled");
            throw null;
        }
        if (this.Y == hl8.i()) {
            return this.X.u0();
        }
        w02.B0(21, "Attempted to use statement on a different thread");
        throw null;
    }
}
