package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fb0 extends ut1 {
    public long n0;
    public int o0;
    public byte p0;

    @Override // defpackage.ut1
    public final void d() {
        super.d();
        this.o0 = 0;
    }

    public final boolean i(ut1 ut1Var) {
        ByteBuffer byteBuffer;
        w02.A(!ut1Var.c(1073741824));
        w02.A(!ut1Var.c(268435456));
        w02.A(!ut1Var.c(4));
        if (j()) {
            if (this.o0 >= this.p0) {
                return false;
            }
            ByteBuffer byteBuffer2 = ut1Var.i0;
            if (byteBuffer2 != null && (byteBuffer = this.i0) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.o0;
        this.o0 = i + 1;
        if (i == 0) {
            this.k0 = ut1Var.k0;
            if (ut1Var.c(1)) {
                this.Y = 1;
            }
        }
        ByteBuffer byteBuffer3 = ut1Var.i0;
        if (byteBuffer3 != null) {
            g(byteBuffer3.remaining());
            this.i0.put(byteBuffer3);
        }
        this.n0 = ut1Var.k0;
        return true;
    }

    public final boolean j() {
        return this.o0 > 0;
    }
}
