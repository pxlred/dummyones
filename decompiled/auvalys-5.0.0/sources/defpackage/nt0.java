package defpackage;

import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nt0 implements qi6 {
    public mt0 a;
    public el2 b;

    @Override // defpackage.qi6
    public final void a() {
        mt0 mt0Var = this.a;
        if (mt0Var != null) {
            try {
                el2 el2Var = this.b;
                if (el2Var != null) {
                    el2Var.p0(mt0Var);
                }
            } catch (Throwable unused) {
            }
        }
        this.a = null;
        this.b = null;
        sj8 sj8Var = ot0.c;
        Boolean bool = Boolean.FALSE;
        sj8Var.getClass();
        sj8Var.n(null, bool);
    }

    @Override // defpackage.qi6
    public final void c(PlaybackService playbackService, bq bqVar, el2 el2Var) {
        mt0 mt0Var = new mt0();
        el2Var.m.a(mt0Var);
        this.a = mt0Var;
        this.b = el2Var;
        sj8 sj8Var = ot0.c;
        Boolean boolValueOf = Boolean.valueOf(el2Var.h0());
        sj8Var.getClass();
        sj8Var.n(null, boolValueOf);
    }
}
