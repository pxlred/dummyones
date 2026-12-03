package defpackage;

import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ng6 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ PlaybackService Y;
    public final /* synthetic */ ad7 Z;

    public /* synthetic */ ng6(PlaybackService playbackService, ad7 ad7Var, byte b) {
        this.X = b;
        this.Y = playbackService;
        this.Z = ad7Var;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        String str;
        byte b = this.X;
        ad7 ad7Var = this.Z;
        PlaybackService playbackService = this.Y;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                xn8 xn8VarD = y76.D(playbackService).g.d();
                if (xn8VarD != ad7Var.X) {
                    ad7Var.X = xn8VarD;
                    y76.D(playbackService).g.h(null);
                    el2 el2Var = playbackService.p0;
                    if (el2Var == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarA = el2Var.a();
                    if (fc5VarA != null && (str = fc5VarA.a) != null) {
                        el2 el2Var2 = playbackService.p0;
                        if (el2Var2 == null) {
                            tt3.N0("exo");
                            throw null;
                        }
                        fc5 fc5VarA2 = el2Var2.a();
                        fc5VarA2.getClass();
                        if (!n72.H(fc5VarA2)) {
                            qb8 qb8Var = qb8.a;
                            if (qb8.b(str) == null) {
                                el2 el2Var3 = playbackService.p0;
                                if (el2Var3 == null) {
                                    tt3.N0("exo");
                                    throw null;
                                }
                                if (el2Var3.i() != 1) {
                                    xf6 xf6Var = playbackService.C0;
                                    if (xf6Var == null) {
                                        tt3.N0("guard");
                                        throw null;
                                    }
                                    xf6Var.e(str);
                                }
                            }
                        }
                    }
                }
                return dj9Var;
            default:
                ((Boolean) obj).getClass();
                xn8 xn8VarD2 = y76.D(playbackService).g.d();
                if (xn8VarD2 != ad7Var.X) {
                    ad7Var.X = xn8VarD2;
                    ap8 ap8Var = y76.D(playbackService).g;
                    el2 el2Var4 = playbackService.p0;
                    if (el2Var4 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarA3 = el2Var4.a();
                    ap8Var.h(fc5VarA3 != null ? fc5VarA3.a : null);
                }
                return dj9Var;
        }
    }
}
