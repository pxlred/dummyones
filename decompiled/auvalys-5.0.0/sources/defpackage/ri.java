package defpackage;

import android.hardware.HardwareBuffer;
import android.media.Image;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ri implements ll3 {
    public final Image X;
    public final Object Y = new Object();
    public Long Z;
    public volatile List h0;
    public final int i0;
    public final int j0;
    public final int k0;

    public ri(Image image) {
        this.X = image;
        this.i0 = image.getFormat();
        this.j0 = image.getWidth();
        this.k0 = image.getHeight();
    }

    @Override // defpackage.ll3, java.lang.AutoCloseable
    public final void close() {
        this.X.close();
    }

    public final long d() {
        long timestamp;
        synchronized (this.Y) {
            try {
                Long l = this.Z;
                if (l != null) {
                    timestamp = l.longValue();
                } else {
                    timestamp = this.X.getTimestamp();
                    this.Z = Long.valueOf(timestamp);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return timestamp;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.isInstance(this)) {
            return this;
        }
        boolean zEquals = cls.equals(Image.class);
        Image image = this.X;
        if (zEquals) {
            return image;
        }
        if (Build.VERSION.SDK_INT < 28 || !cls.equals(HardwareBuffer.class)) {
            return null;
        }
        return image.getHardwareBuffer();
    }

    public final String toString() {
        return "Image-" + w22.H(this.i0) + "-w" + this.j0 + "h" + this.k0 + "-t" + d();
    }

    public final List w0() {
        List list;
        List list2 = this.h0;
        if (list2 != null) {
            return list2;
        }
        synchronized (this.Y) {
            try {
                list = this.h0;
                if (list == null) {
                    Image.Plane[] planes = this.X.getPlanes();
                    if (planes != null) {
                        ArrayList arrayList = new ArrayList(planes.length);
                        for (Image.Plane plane : planes) {
                            plane.getClass();
                            arrayList.add(new qi(plane));
                        }
                        list = arrayList;
                    } else {
                        list = ge2.X;
                    }
                    this.h0 = list;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }
}
