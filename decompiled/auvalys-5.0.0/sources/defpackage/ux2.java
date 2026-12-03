package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ux2 implements zd8 {
    public final zd8 X;

    public ux2(zd8 zd8Var) {
        zd8Var.getClass();
        this.X = zd8Var;
    }

    @Override // defpackage.zd8
    public long M(tf0 tf0Var, long j) {
        tf0Var.getClass();
        return this.X.M(tf0Var, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.X.close();
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return this.X.f();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.X + ')';
    }
}
