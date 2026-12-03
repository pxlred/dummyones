package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class db9 extends s90 {
    public final /* synthetic */ byte i;
    public volatile boolean j;

    @Override // defpackage.s90
    public final zz a(zz zzVar) throws b00 {
        switch (this.i) {
            case 0:
                int i = zzVar.c;
                if (i == 2) {
                    if (this.j) {
                        return new zz(zzVar.a, zzVar.b, 4);
                    }
                    zz zzVar2 = zz.e;
                    zzVar2.getClass();
                    return zzVar2;
                }
                if (i != 3) {
                    if (i == 4) {
                        zz zzVar3 = zz.e;
                        zzVar3.getClass();
                        return zzVar3;
                    }
                    if (i != 21 && i != 22) {
                        throw new b00(zzVar);
                    }
                }
                return new zz(zzVar.a, zzVar.b, 4);
            default:
                if (this.j && zzVar.c == 4) {
                    return new zz(zzVar.a, zzVar.b, 2);
                }
                zz zzVar4 = zz.e;
                zzVar4.getClass();
                return zzVar4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[PHI: r4
      0x0030: PHI (r4v6 int) = (r4v4 int), (r4v5 int) binds: [B:10:0x002e, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.c00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ByteBuffer byteBuffer) {
        int i = 0;
        switch (this.i) {
            case 0:
                byteBuffer.order(ByteOrder.nativeOrder());
                int i2 = this.b.c;
                int iRemaining = byteBuffer.remaining();
                if (i2 == 2) {
                    iRemaining /= 2;
                } else if (i2 != 3) {
                    iRemaining = i2 != 21 ? iRemaining / 4 : iRemaining / 3;
                }
                if (iRemaining != 0) {
                    ByteBuffer byteBufferN = n(iRemaining * 4);
                    byteBufferN.getClass();
                    if (i2 == 2) {
                        while (i < iRemaining) {
                            byteBufferN.putFloat(byteBuffer.getShort() / 32768.0f);
                            i++;
                        }
                    } else if (i2 == 3) {
                        while (i < iRemaining) {
                            byteBufferN.putFloat(((byteBuffer.get() & 255) - 128) / 128.0f);
                            i++;
                        }
                    } else if (i2 != 21) {
                        while (i < iRemaining) {
                            byteBufferN.putFloat((float) (byteBuffer.getInt() / 2.147483648E9d));
                            i++;
                        }
                    } else {
                        while (i < iRemaining) {
                            byteBufferN.putFloat(((byteBuffer.get() & 255) | (((byteBuffer.get() & 255) << 8) | (byteBuffer.get() << 16))) / 8388608.0f);
                            i++;
                        }
                    }
                    byteBuffer.position(byteBuffer.limit());
                    byteBufferN.flip();
                    break;
                }
                break;
            default:
                byteBuffer.order(ByteOrder.nativeOrder());
                int iRemaining2 = byteBuffer.remaining() / 4;
                if (iRemaining2 != 0) {
                    ByteBuffer byteBufferN2 = n(iRemaining2 * 2);
                    byteBufferN2.getClass();
                    while (i < iRemaining2) {
                        int iM0 = k75.m0(byteBuffer.getFloat() * 32768.0f);
                        int i3 = 32767;
                        if (iM0 > 32767) {
                            iM0 = i3;
                        } else {
                            i3 = -32768;
                            if (iM0 < -32768) {
                            }
                        }
                        byteBufferN2.putShort((short) iM0);
                        i++;
                    }
                    byteBuffer.position(byteBuffer.limit());
                    byteBufferN2.flip();
                    break;
                }
                break;
        }
    }
}
