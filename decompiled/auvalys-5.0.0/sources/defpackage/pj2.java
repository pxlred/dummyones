package defpackage;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pj2 extends MediaDataSource {
    public long X;
    public final /* synthetic */ uj2 Y;

    public pj2(uj2 uj2Var) {
        this.Y = uj2Var;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        uj2 uj2Var = this.Y;
        DataInputStream dataInputStream = uj2Var.X;
        if (i2 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.X;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + dataInputStream.available()) {
                        uj2Var.q(j);
                        this.X = j;
                    }
                }
                if (i2 > dataInputStream.available()) {
                    i2 = dataInputStream.available();
                }
                int i3 = uj2Var.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.X += i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.X = -1L;
            return -1;
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
