package defpackage;

import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qg6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ PlaybackService k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qg6(PlaybackService playbackService, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = playbackService;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((qg6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        PlaybackService playbackService = this.k0;
        switch (b) {
            case 0:
                return new qg6(playbackService, ek1Var, (byte) 0);
            default:
                return new qg6(playbackService, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        PlaybackService playbackService = this.k0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                y67 y67Var = fv5.c;
                ig6 ig6Var = new ig6(playbackService, (byte) 4);
                this.j0 = true;
                Object objA = y67Var.a(new dk0(new yc7(), ig6Var, (byte) 3), this);
                if (objA != jm1Var) {
                    objA = dj9Var;
                }
                return objA == jm1Var ? jm1Var : dj9Var;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(1000L, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                aj0 aj0Var = y76.D(playbackService).e;
                du6 du6Var = dg6.N;
                aw9 aw9Var = playbackService.A0;
                if (aw9Var != null) {
                    aj0Var.c1(du6Var, new Float(aw9Var.b));
                    return dj9Var;
                }
                tt3.N0("mixer");
                throw null;
        }
    }
}
