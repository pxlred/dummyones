package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jj implements tj9 {
    public final OutputConfiguration X;
    public final Surface Y;

    public jj(OutputConfiguration outputConfiguration) {
        this.X = outputConfiguration;
        this.Y = outputConfiguration.getSurface();
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(OutputConfiguration.class)) {
            return this.X;
        }
        return null;
    }

    public final String toString() {
        return this.X.toString();
    }
}
