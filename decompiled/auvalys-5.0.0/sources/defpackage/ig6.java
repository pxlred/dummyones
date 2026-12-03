package defpackage;

import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ig6 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ PlaybackService Y;

    public /* synthetic */ ig6(PlaybackService playbackService, byte b) {
        this.X = b;
        this.Y = playbackService;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        yi8 yi8Var;
        String str;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        PlaybackService playbackService = this.Y;
        switch (b) {
            case 0:
                int i = PlaybackService.T0;
                if (playbackService.B() != playbackService.s0) {
                    playbackService.x();
                }
                el2 el2Var = playbackService.p0;
                if (el2Var != null) {
                    el2Var.b(playbackService.C());
                    return dj9Var;
                }
                tt3.N0("exo");
                throw null;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                el2 el2Var2 = playbackService.p0;
                if (el2Var2 != null) {
                    el2Var2.s1(zBooleanValue);
                    return dj9Var;
                }
                tt3.N0("exo");
                throw null;
            case 2:
                if (((l36) obj) != playbackService.w0) {
                    playbackService.x();
                }
                return dj9Var;
            case 3:
                ((Boolean) obj).getClass();
                x36 x36Var = playbackService.F0;
                if (x36Var != null) {
                    x36Var.b();
                    return dj9Var;
                }
                tt3.N0("outputs");
                throw null;
            case 4:
                su5 su5Var = (su5) obj;
                xf6 xf6Var = playbackService.C0;
                if (xf6Var == null) {
                    tt3.N0("guard");
                    throw null;
                }
                eg6 eg6Var = xf6Var.d;
                su5Var.getClass();
                if (su5Var.b) {
                    el2 el2Var3 = (el2) eg6Var.a();
                    oi2 oi2Var = xf6Var.g;
                    if (xf6Var.m) {
                        xf6Var.m = false;
                        xf6Var.f();
                        el2Var3.c();
                        el2Var3.V(true);
                    } else if (!xf6Var.n || xf6Var.o) {
                        oi2 oi2Var2 = oi2.Y;
                        if ((oi2Var == oi2Var2 || oi2Var == oi2.X) && el2Var3.i() == 1 && (yi8Var = xf6Var.f) != null && yi8Var.d()) {
                            yi8 yi8Var2 = xf6Var.f;
                            if (yi8Var2 != null) {
                                yi8Var2.j(null);
                            }
                            boolean z = oi2Var == oi2Var2;
                            el2 el2Var4 = (el2) eg6Var.a();
                            fc5 fc5VarA = el2Var4.a();
                            if (fc5VarA != null && (str = fc5VarA.a) != null) {
                                if (z) {
                                    xf6Var.b.g.g(str, false);
                                }
                                if (el2Var4.i() == 1) {
                                    el2Var4.c();
                                }
                            }
                        }
                    } else {
                        xf6Var.n = false;
                        xf6Var.f();
                        el2Var3.c();
                        el2Var3.V(true);
                    }
                }
                return dj9Var;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (zBooleanValue2 != playbackService.K0) {
                    playbackService.K0 = zBooleanValue2;
                    PlaybackService.y(playbackService, 1);
                }
                return dj9Var;
        }
    }
}
