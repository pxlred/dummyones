package defpackage;

import androidx.media3.session.MediaSessionService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dd5 implements w95, lh6 {
    public final MediaSessionService X;
    public final jc5 Y;
    public final /* synthetic */ ed5 Z;

    public dd5(ed5 ed5Var, MediaSessionService mediaSessionService, jc5 jc5Var) {
        this.Z = ed5Var;
        this.X = mediaSessionService;
        this.Y = jc5Var;
    }

    @Override // defpackage.w95
    public final void b() {
        MediaSessionService mediaSessionService = this.X;
        jc5 jc5Var = this.Y;
        if (mediaSessionService.h(jc5Var)) {
            mediaSessionService.o(jc5Var);
        }
        mediaSessionService.m(jc5Var, false);
    }

    @Override // defpackage.w95
    public final void h() {
        this.X.m(this.Y, false);
    }

    @Override // defpackage.w95
    public final void q() {
        this.X.m(this.Y, false);
    }

    @Override // defpackage.w95
    public final tl3 v(ey7 ey7Var) {
        int i;
        if (ey7Var.b.equals("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY")) {
            cd5 cd5Var = (cd5) this.Z.l0.get(this.Y);
            if (cd5Var != null) {
                cd5Var.b = true;
            }
            i = 0;
        } else {
            i = -6;
        }
        return new tl3(new uy7(i));
    }

    @Override // defpackage.lh6
    public final void z(nh6 nh6Var, kh6 kh6Var) {
        if (kh6Var.a.a(4, 5, 14, 0)) {
            this.X.m(this.Y, false);
        }
    }
}
