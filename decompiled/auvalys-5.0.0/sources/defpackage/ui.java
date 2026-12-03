package defpackage;

import java.nio.ByteBuffer;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ui implements mk3 {
    public final ik3 X;

    public ui(ik3 ik3Var) {
        this.X = ik3Var;
    }

    @Override // defpackage.ik3
    public final int b0() {
        return this.X.b0();
    }

    @Override // defpackage.ik3
    public final ByteBuffer c() {
        ByteBuffer byteBufferC = this.X.c();
        Objects.requireNonNull(byteBufferC);
        return byteBufferC;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        return this.X.e(cls);
    }

    @Override // defpackage.ik3
    public final int l() {
        return this.X.l();
    }
}
