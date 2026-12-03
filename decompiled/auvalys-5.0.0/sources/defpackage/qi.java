package defpackage;

import android.media.Image;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qi implements ik3 {
    public final Image.Plane X;
    public final int Y;
    public final int Z;
    public final ByteBuffer h0;

    public qi(Image.Plane plane) {
        this.X = plane;
        this.Y = plane.getPixelStride();
        this.Z = plane.getRowStride();
        ByteBuffer buffer = plane.getBuffer();
        buffer.getClass();
        this.h0 = buffer;
    }

    @Override // defpackage.ik3
    public final int b0() {
        return this.Y;
    }

    @Override // defpackage.ik3
    public final ByteBuffer c() {
        return this.h0;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.isInstance(this)) {
            return this;
        }
        if (cls.equals(Image.Plane.class)) {
            return this.X;
        }
        return null;
    }

    @Override // defpackage.ik3
    public final int l() {
        return this.Z;
    }
}
