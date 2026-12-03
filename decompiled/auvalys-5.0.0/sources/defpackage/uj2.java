package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uj2 extends qj2 {
    public uj2(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.X.mark(Integer.MAX_VALUE);
        } else {
            qi0.n("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void q(long j) throws IOException {
        int i = this.Y;
        if (i > j) {
            this.Y = 0;
            this.X.reset();
        } else {
            j -= i;
        }
        d((int) j);
    }

    public uj2(byte[] bArr) {
        super(bArr);
        this.X.mark(Integer.MAX_VALUE);
    }
}
