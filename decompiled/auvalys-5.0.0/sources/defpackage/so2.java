package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class so2 implements WritableByteChannel {
    public final FileOutputStream X;
    public final FileChannel Y;

    public so2(FileOutputStream fileOutputStream) {
        this.X = fileOutputStream;
        this.Y = fileOutputStream.getChannel();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.X.close();
    }

    public final void d(long j) throws IOException {
        this.Y.position(j);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.Y.isOpen();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        return this.Y.write(byteBuffer);
    }
}
