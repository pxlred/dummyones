package defpackage;

import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eg6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ PlaybackService Y;

    public /* synthetic */ eg6(PlaybackService playbackService, byte b) {
        this.X = b;
        this.Y = playbackService;
    }

    @Override // defpackage.f13
    public final Object a() {
        ad8 ad8Var;
        hd2 hd2Var;
        byte b = this.X;
        PlaybackService playbackService = this.Y;
        switch (b) {
            case 0:
                el2 el2Var = playbackService.p0;
                if (el2Var != null) {
                    return el2Var;
                }
                tt3.N0("exo");
                throw null;
            case 1:
                int i = PlaybackService.T0;
                return playbackService.s(false);
            case 2:
                if (playbackService.Q0) {
                    dq1 dq1Var = playbackService.H0;
                    if (dq1Var == null) {
                        tt3.N0("crossfader");
                        throw null;
                    }
                    dq1Var.a();
                } else {
                    try {
                        el2 el2Var2 = playbackService.p0;
                        if (el2Var2 == null) {
                            tt3.N0("exo");
                            throw null;
                        }
                        aw9 aw9Var = playbackService.A0;
                        if (aw9Var == null) {
                            tt3.N0("mixer");
                            throw null;
                        }
                        el2Var2.f(aw9Var.b * aw9Var.c * aw9Var.d * aw9Var.e);
                    } catch (Throwable unused) {
                    }
                }
                return dj9.a;
            case 3:
                if (playbackService.G0 != null) {
                    sj8 sj8Var = yf6.a;
                    return Boolean.valueOf((sj8Var.getValue() instanceof c78) || (sj8Var.getValue() instanceof c78));
                }
                tt3.N0("sleep");
                throw null;
            case 4:
                el2 el2Var3 = playbackService.p0;
                if (el2Var3 != null) {
                    return el2Var3;
                }
                tt3.N0("exo");
                throw null;
            case 5:
                el2 el2Var4 = playbackService.p0;
                if (el2Var4 != null) {
                    return el2Var4;
                }
                tt3.N0("exo");
                throw null;
            case 6:
                el2 el2Var5 = playbackService.p0;
                if (el2Var5 != null) {
                    return el2Var5;
                }
                tt3.N0("exo");
                throw null;
            case 7:
                el2 el2Var6 = playbackService.p0;
                if (el2Var6 != null) {
                    return el2Var6;
                }
                tt3.N0("exo");
                throw null;
            case 8:
                el2 el2Var7 = playbackService.p0;
                if (el2Var7 != null) {
                    return el2Var7;
                }
                tt3.N0("exo");
                throw null;
            case 9:
                g76 g76Var = playbackService.y0;
                if (g76Var != null) {
                    int iIntValue = ((Number) g76Var.X).intValue();
                    int iIntValue2 = ((Number) g76Var.Y).intValue();
                    sj8 sj8Var2 = yf6.p;
                    vk7 vk7Var = k75.z;
                    String str = k75.A;
                    l36 l36Var = playbackService.w0;
                    k36 k36Var = new k36(iIntValue, iIntValue2, vk7Var, str, l36Var, (l36Var != l36.Y || (ad8Var = playbackService.x0) == null || (hd2Var = ad8Var.j) == null) ? null : hd2Var.o);
                    sj8Var2.getClass();
                    sj8Var2.n(null, k36Var);
                }
                return dj9.a;
            default:
                el2 el2Var8 = playbackService.p0;
                if (el2Var8 != null) {
                    return el2Var8;
                }
                tt3.N0("exo");
                throw null;
        }
    }
}
