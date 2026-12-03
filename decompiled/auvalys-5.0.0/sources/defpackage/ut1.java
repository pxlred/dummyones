package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ut1 extends uf0 {
    public jx2 Z;
    public final eq1 h0 = new eq1();
    public ByteBuffer i0;
    public boolean j0;
    public long k0;
    public ByteBuffer l0;
    public final byte m0;

    static {
        gc5.a("media3.decoder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ut1(int i) {
        this.m0 = i;
    }

    public void d() {
        this.Y = 0;
        ByteBuffer byteBuffer = this.i0;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.l0;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.j0 = false;
    }

    public final ByteBuffer e(int i) {
        byte b = this.m0;
        if (b == 1) {
            return ByteBuffer.allocate(i);
        }
        if (b == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.i0;
        throw new tt1(wl1.l("Buffer too small (", byteBuffer == null ? 0 : byteBuffer.capacity(), " < ", i, ")"));
    }

    public final void g(int i) {
        ByteBuffer byteBuffer = this.i0;
        if (byteBuffer == null) {
            this.i0 = e(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            this.i0 = byteBuffer;
            return;
        }
        ByteBuffer byteBufferE = e(i2);
        byteBufferE.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferE.put(byteBuffer);
        }
        this.i0 = byteBufferE;
    }

    public final void h() {
        ByteBuffer byteBuffer = this.i0;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.l0;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
