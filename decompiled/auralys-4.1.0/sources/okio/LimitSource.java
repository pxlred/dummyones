package okio;

import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import java.io.EOFException;
import java.io.IOException;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class LimitSource extends ForwardingSource {
    public final long byteCount;
    public long bytesReceived;
    public final boolean throwIfSourceIsLonger;

    public LimitSource(Source source, long j, boolean z) {
        super(source);
        this.byteCount = j;
        this.throwIfSourceIsLonger = z;
        if (j >= 0) {
            return;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) Format$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // okio.ForwardingSource, okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long read(Buffer buffer, long j) throws IOException {
        long j2;
        buffer.getClass();
        long j3 = this.bytesReceived;
        long j4 = this.byteCount;
        long j5 = j4 - j3;
        if (j5 < 0) {
            StringBuilder sbM = Fragment$5$$ExternalSyntheticOutline0.m(j4, "expected ", " bytes but got ");
            sbM.append(this.bytesReceived);
            throw new IOException(sbM.toString());
        }
        if (this.throwIfSourceIsLonger) {
            j5++;
            if (j <= j5) {
                j5 = j;
            }
            j2 = this.delegate.read(buffer, j5);
            if (j2 == -1) {
                long j6 = this.bytesReceived + j2;
                this.bytesReceived = j6;
                long j7 = j6 - j4;
                if (j7 <= 0) {
                    return j2;
                }
                long j8 = buffer.size - j7;
                Buffer buffer2 = new Buffer();
                buffer2.writeAll(buffer);
                buffer.write(buffer2, j8);
                buffer2.clear();
                StringBuilder sbM2 = Fragment$5$$ExternalSyntheticOutline0.m(j4, "expected ", " bytes but got ");
                sbM2.append(this.bytesReceived);
                throw new IOException(sbM2.toString());
            }
            if (j5 != 0) {
                StringBuilder sbM3 = Fragment$5$$ExternalSyntheticOutline0.m(j4, "expected ", " bytes but got ");
                sbM3.append(this.bytesReceived);
                throw new EOFException(sbM3.toString());
            }
        } else if (j5 != 0) {
            if (j <= j5) {
            }
            j2 = this.delegate.read(buffer, j5);
            if (j2 == -1) {
            }
        }
        return -1L;
    }
}
