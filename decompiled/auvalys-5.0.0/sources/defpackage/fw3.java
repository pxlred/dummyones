package defpackage;

import android.util.Log;
import android.view.Choreographer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fw3 implements Choreographer.FrameCallback {
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        try {
            sw3.k();
        } catch (RuntimeException e) {
            Log.w("AuvalysIsland", "island failed", e);
        }
    }
}
