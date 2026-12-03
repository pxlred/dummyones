package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ly extends OutputStream {
    public final FileOutputStream X;
    public boolean Y = false;

    public ly(File file) {
        this.X = new FileOutputStream(file);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.X;
        if (this.Y) {
            return;
        }
        this.Y = true;
        flush();
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException e) {
            r55.q0("AtomicFile", "Failed to sync file descriptor:", e);
        }
        fileOutputStream.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.X.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        this.X.write(i);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.X.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.X.write(bArr, i, i2);
    }
}
