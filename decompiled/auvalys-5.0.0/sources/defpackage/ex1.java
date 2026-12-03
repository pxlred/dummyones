package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ex1 implements tr5 {
    public static final String Y = zy2.X;
    public final go3 X;

    public ex1(go3 go3Var) {
        this.X = go3Var;
    }

    @Override // defpackage.tr5
    public final void G(ji5 ji5Var) {
        this.X.G(ji5Var);
    }

    @Override // defpackage.tr5
    public final void R(int i, ByteBuffer byteBuffer, vf0 vf0Var) {
        this.X.R(i, byteBuffer, vf0Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.X.close();
    }

    @Override // defpackage.tr5
    public final int r0(jx2 jx2Var) {
        return this.X.r0(jx2Var);
    }
}
