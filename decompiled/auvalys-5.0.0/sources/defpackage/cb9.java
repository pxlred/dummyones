package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cb9 extends s90 {
    public static final int i = Float.floatToIntBits(Float.NaN);

    public static void o(int i2, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (i2 * 4.656612875245797E-10d));
        if (iFloatToIntBits == i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // defpackage.s90
    public final zz a(zz zzVar) throws b00 {
        int i2 = zzVar.c;
        if (ao9.D(i2) || i2 == 2) {
            return i2 != 4 ? new zz(zzVar.a, zzVar.b, 4) : zz.e;
        }
        throw new b00(zzVar);
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferN;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = this.b.c;
        if (i3 == 2) {
            byteBufferN = n(i2 * 2);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition) & 255) << 16) | ((byteBuffer.get(iPosition + 1) & 255) << 24), byteBufferN);
                iPosition += 2;
            }
        } else if (i3 == 1342177280) {
            byteBufferN = n((i2 / 3) * 4);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferN);
                iPosition += 3;
            }
        } else if (i3 == 1610612736) {
            byteBufferN = n(i2);
            while (iPosition < iLimit) {
                o((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferN);
                iPosition += 4;
            }
        } else if (i3 == 1879048192) {
            byteBufferN = n(i2 / 2);
            while (iPosition < iLimit) {
                byteBufferN.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        } else if (i3 == 21) {
            byteBufferN = n((i2 / 3) * 4);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferN);
                iPosition += 3;
            }
        } else {
            if (i3 != 22) {
                w57.m();
                return;
            }
            byteBufferN = n(i2);
            while (iPosition < iLimit) {
                o((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferN);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferN.flip();
    }
}
