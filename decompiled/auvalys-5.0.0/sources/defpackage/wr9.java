package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wr9 extends s90 {
    public final long i;
    public long j;

    public wr9(long j) {
        this.i = j;
    }

    @Override // defpackage.s90
    public final zz a(zz zzVar) throws b00 {
        int i = zzVar.c;
        if (i == 2 || i == 4) {
            return zzVar;
        }
        throw new b00(zzVar);
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        zz zzVar = this.b;
        zzVar.getClass();
        int i = zzVar.b;
        double d = zzVar.a;
        int i2 = zzVar.d;
        int i3 = iRemaining / i2;
        ByteBuffer byteBufferN = n(i2 * i3);
        byteBufferN.getClass();
        boolean z = zzVar.c == 4;
        for (int i4 = 0; i4 < i3; i4++) {
            double d2 = ((this.j + i4) * 1000.0d) / d;
            double dMin = Math.min(v62.z(d2 / 350.0d, 0.0d, 1.0d), v62.z((this.i - d2) / 800.0d, 0.0d, 1.0d));
            float f = (float) ((3.0d - (2.0d * dMin)) * dMin * dMin);
            for (int i5 = 0; i5 < i; i5++) {
                if (z) {
                    byteBufferN.putFloat(byteBuffer.getFloat() * f);
                } else {
                    byteBufferN.putShort((short) v62.B(k75.m0(byteBuffer.getShort() * f), -32768, 32767));
                }
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBufferN.put(byteBuffer.get());
        }
        this.j += i3;
        byteBufferN.flip();
    }

    @Override // defpackage.s90
    public final void k(a00 a00Var) {
        a00Var.getClass();
        this.j = 0L;
    }
}
