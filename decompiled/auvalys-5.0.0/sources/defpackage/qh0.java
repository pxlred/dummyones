package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qh0 implements zd8 {
    public final ByteBuffer X;
    public final int Y;

    public qh0(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        this.X = byteBufferSlice;
        this.Y = byteBufferSlice.capacity();
    }

    @Override // defpackage.zd8
    public final long M(tf0 tf0Var, long j) {
        ByteBuffer byteBuffer = this.X;
        int iPosition = byteBuffer.position();
        int i = this.Y;
        if (iPosition == i) {
            return -1L;
        }
        int iPosition2 = (int) (byteBuffer.position() + j);
        if (iPosition2 <= i) {
            i = iPosition2;
        }
        byteBuffer.limit(i);
        return tf0Var.write(byteBuffer);
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return oa9.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
