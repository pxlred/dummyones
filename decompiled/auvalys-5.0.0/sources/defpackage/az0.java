package defpackage;

import android.media.MediaExtractor;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class az0 implements ez0 {
    public final cz0 X;
    public final boolean Y;
    public final ByteBuffer Z = ByteBuffer.allocate(65536);
    public long h0;

    public az0(cz0 cz0Var, boolean z) {
        this.X = cz0Var;
        this.Y = z;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.Y) {
            this.X.close();
        }
    }

    @Override // defpackage.ez0
    public final void q(long j) {
        this.X.X.seekTo(j, 0);
    }

    @Override // defpackage.ez0
    public final int q0(byte[] bArr) {
        ByteBuffer byteBuffer = this.Z;
        byteBuffer.clear();
        MediaExtractor mediaExtractor = this.X.X;
        int sampleData = mediaExtractor.readSampleData(byteBuffer, 0);
        long sampleTime = mediaExtractor.getSampleTime();
        this.h0 = sampleTime;
        if (sampleData < 0 || sampleTime < 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, sampleData);
        mediaExtractor.advance();
        return sampleData;
    }

    @Override // defpackage.ez0
    public final long x() {
        return this.h0;
    }
}
