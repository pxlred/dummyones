package kotlinx.io;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class InputStreamSource implements RawSource {
    public final InputStream input;

    public InputStreamSource(InputStream inputStream) {
        this.input = inputStream;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.input.close();
    }

    @Override // kotlinx.io.RawSource
    public final long readAtMostTo(Buffer buffer, long j) {
        buffer.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) IntIntPair$$ExternalSyntheticOutline0.m(j, "byteCount (", ") < 0"));
            return 0L;
        }
        Segment segmentWritableSegment = buffer.writableSegment(1);
        long j2 = this.input.read(segmentWritableSegment.data, segmentWritableSegment.limit, (int) Math.min(j, r4.length - r5));
        int i = j2 == -1 ? 0 : (int) j2;
        if (i == 1) {
            segmentWritableSegment.limit += i;
            buffer.sizeMut += i;
            return j2;
        }
        if (i < 0 || i > segmentWritableSegment.getRemainingCapacity()) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m(IntIntPair$$ExternalSyntheticOutline0.m2m(i, "Invalid number of bytes written: ", ". Should be in 0.."), segmentWritableSegment.getRemainingCapacity());
            return 0L;
        }
        if (i != 0) {
            segmentWritableSegment.limit += i;
            buffer.sizeMut += i;
            return j2;
        }
        if (Utf8Kt.isEmpty(segmentWritableSegment)) {
            buffer.recycleTail();
        }
        return j2;
    }

    public final String toString() {
        return "RawSource(" + this.input + ')';
    }
}
