package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v00 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ eq a;

    public v00(eq eqVar) {
        this.a = eqVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        ((w00) this.a.h0).i.g(-1, new qi0((byte) 11));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        ((w00) this.a.h0).i.g(-1, new qi0((byte) 12));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        ((w00) this.a.h0).i.g(-1, new qi0((byte) 11));
    }
}
