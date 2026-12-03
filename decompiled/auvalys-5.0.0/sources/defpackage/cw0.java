package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cw0 extends s90 {
    public int[] i;
    public int[] j;

    @Override // defpackage.s90
    public final zz a(zz zzVar) throws b00 {
        int i = zzVar.c;
        int[] iArr = this.i;
        if (iArr == null) {
            return zz.e;
        }
        int i2 = zzVar.b;
        if (!ao9.E(i)) {
            throw new b00(zzVar);
        }
        boolean z = i2 != iArr.length;
        int i3 = 0;
        while (i3 < iArr.length) {
            int i4 = iArr[i3];
            if (i4 >= i2) {
                throw new b00("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", zzVar);
            }
            z |= i4 != i3;
            i3++;
        }
        return z ? new zz(zzVar.a, iArr.length, i) : zz.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010d  */
    @Override // defpackage.c00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferN = n(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                int iR = (ao9.r(this.b.c) * i) + iPosition;
                int i2 = this.b.c;
                if (i2 == 2) {
                    byteBufferN.putShort(byteBuffer.getShort(iR));
                } else if (i2 == 3) {
                    byteBufferN.put(byteBuffer.get(iR));
                } else if (i2 == 4) {
                    byteBufferN.putFloat(byteBuffer.getFloat(iR));
                } else if (i2 == 21) {
                    ByteOrder byteOrderOrder = byteBuffer.order();
                    ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                    byte b = byteBuffer.get(byteOrderOrder == byteOrder ? iR : iR + 2);
                    byte b2 = byteBuffer.get(iR + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iR += 2;
                    }
                    int i3 = ((((b << 24) & (-16777216)) | ((b2 << 16) & 16711680)) | ((byteBuffer.get(iR) << 8) & 65280)) >> 8;
                    w02.C((i3 & (-16777216)) == 0 || (i3 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                    w02.A(byteBufferN.remaining() >= 3);
                    byteBufferN.put((byte) (byteBufferN.order() == byteOrder ? (i3 & 16711680) >> 16 : i3 & 255)).put((byte) ((i3 & 65280) >> 8)).put((byte) (byteBufferN.order() == byteOrder ? i3 & 255 : (i3 & 16711680) >> 16));
                } else if (i2 == 22) {
                    byteBufferN.putInt(byteBuffer.getInt(iR));
                } else if (i2 != 268435456) {
                    if (i2 != 1342177280) {
                        if (i2 != 1610612736) {
                            if (i2 != 1879048192) {
                                w65.g(this.b.c, "Unexpected encoding: ");
                                return;
                            }
                            byteBufferN.putDouble(byteBuffer.getDouble(iR));
                        }
                    }
                }
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferN.flip();
    }

    @Override // defpackage.s90
    public final void k(a00 a00Var) {
        this.j = this.i;
    }

    @Override // defpackage.s90
    public final void m() {
        this.j = null;
        this.i = null;
    }
}
