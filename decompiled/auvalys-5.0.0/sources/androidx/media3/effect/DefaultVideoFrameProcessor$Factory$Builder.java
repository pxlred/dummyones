package androidx.media3.effect;

import defpackage.gz1;
import defpackage.i43;
import defpackage.z33;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class DefaultVideoFrameProcessor$Factory$Builder {
    public ExecutorService a;
    public z33 b;
    public i43 c;
    public byte d;
    public boolean e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    public gz1 build() {
        return new gz1(!this.f, this.b, this.a, this.c, this.d, this.e, this.g, this.h);
    }

    public DefaultVideoFrameProcessor$Factory$Builder setEnableReplayableCache(boolean z) {
        this.e = z;
        return this;
    }
}
