package defpackage;

import android.media.session.MediaController;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ea5 extends cj4 {
    @Override // defpackage.cj4
    public final void N(float f) {
        if (f != 0.0f) {
            ((MediaController.TransportControls) this.X).setPlaybackSpeed(f);
        } else {
            qi0.n("speed must not be zero");
        }
    }
}
