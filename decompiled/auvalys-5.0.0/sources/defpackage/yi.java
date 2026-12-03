package defpackage;

import android.media.ImageWriter;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yi implements ImageWriter.OnImageReleasedListener, tj9, AutoCloseable {
    public final ImageWriter X;
    public final int Y;
    public final py Z = rw.w(null);

    public yi(ImageWriter imageWriter, int i) {
        this.X = imageWriter;
        this.Y = i;
        imageWriter.getMaxImages();
        imageWriter.getFormat();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.X.close();
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(ImageWriter.class)) {
            return this.X;
        }
        return null;
    }

    @Override // android.media.ImageWriter.OnImageReleasedListener
    public final void onImageReleased(ImageWriter imageWriter) {
        if (this.Z.a == null) {
            return;
        }
        df5.b();
    }

    public final String toString() {
        return um2.k("ImageWriter-", w22.H(this.X.getFormat()), "-", u06.k(this.Y, "Input-"));
    }
}
