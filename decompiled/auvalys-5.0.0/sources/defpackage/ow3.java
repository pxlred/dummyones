package defpackage;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ow3 implements ComponentCallbacks {
    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        try {
            sw3.r();
            sw3.j();
            sw3.t();
            sw3.s(false);
            if (sw3.g.b == ly3.i0) {
                sw3.p();
            }
        } catch (RuntimeException e) {
            Log.w("AuvalysIsland", "island failed", e);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
