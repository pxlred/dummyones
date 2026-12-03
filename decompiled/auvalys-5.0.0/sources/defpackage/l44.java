package defpackage;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l44 implements Closeable {
    public boolean X;
    public int Y;
    public final ReentrantLock Z = new ReentrantLock();
    public final RandomAccessFile h0;

    public l44(RandomAccessFile randomAccessFile) {
        this.h0 = randomAccessFile;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.Z;
        reentrantLock.lock();
        try {
            if (this.X) {
                return;
            }
            this.X = true;
            if (this.Y != 0) {
                return;
            }
            synchronized (this) {
                this.h0.close();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final po2 d(long j) {
        ReentrantLock reentrantLock = this.Z;
        reentrantLock.lock();
        try {
            if (this.X) {
                throw new IllegalStateException("closed");
            }
            this.Y++;
            reentrantLock.unlock();
            return new po2(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.Z;
        reentrantLock.lock();
        try {
            if (this.X) {
                throw new IllegalStateException("closed");
            }
            synchronized (this) {
                length = this.h0.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }
}
