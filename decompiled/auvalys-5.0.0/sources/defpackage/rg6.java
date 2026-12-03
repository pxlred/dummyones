package defpackage;

import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rg6 implements ze {
    public final /* synthetic */ PlaybackService a;

    public rg6(PlaybackService playbackService) {
        this.a = playbackService;
    }

    @Override // defpackage.ze
    public final void h(ye yeVar, j00 j00Var) {
        g76 g76Var = new g76(Integer.valueOf(j00Var.X), Integer.valueOf(j00Var.Y));
        PlaybackService playbackService = this.a;
        playbackService.y0 = g76Var;
        x36 x36Var = playbackService.F0;
        if (x36Var != null) {
            x36Var.b();
        } else {
            tt3.N0("outputs");
            throw null;
        }
    }
}
