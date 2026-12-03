package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cz0 implements AutoCloseable {
    public final MediaExtractor X;
    public final zy0 Y;
    public final MediaFormat Z;
    public final String h0;
    public final long i0;

    public cz0(MediaExtractor mediaExtractor, zy0 zy0Var, MediaFormat mediaFormat) {
        this.X = mediaExtractor;
        this.Y = zy0Var;
        this.Z = mediaFormat;
        String string = mediaFormat.getString("mime");
        this.h0 = string == null ? "" : string;
        this.i0 = mediaFormat.containsKey("durationUs") ? mediaFormat.getLong("durationUs") : 0L;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        try {
            this.X.release();
        } catch (Throwable unused) {
        }
        try {
            zy0 zy0Var = this.Y;
            if (zy0Var != null) {
                zy0Var.close();
            }
        } catch (Throwable unused2) {
        }
    }

    public final boolean d() {
        byte[] bArr;
        if (this.h0.equals("audio/opus")) {
            ByteBuffer byteBuffer = this.Z.getByteBuffer("csd-0");
            if (byteBuffer != null) {
                bArr = new byte[byteBuffer.remaining()];
                byteBuffer.duplicate().get(bArr);
            } else {
                bArr = null;
            }
            if (bArr != null && bArr.length >= 19 && new String(bArr, 0, 8, cx0.b).equals("OpusHead")) {
                int i = bArr[9] & 255;
                int i2 = bArr[18] & 255;
                if (1 <= i && i < 3 && i2 == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
