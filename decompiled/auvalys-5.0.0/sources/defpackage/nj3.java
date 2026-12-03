package defpackage;

import com.auvalys.music.playback.PlaybackService;
import com.materialkolor.ktx.ImageBitmapKt;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nj3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public int j0;
    public long k0;
    public boolean l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj3(lj3 lj3Var, long j, boolean z, int i, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = lj3Var;
        this.k0 = j;
        this.l0 = z;
        this.j0 = i;
        this.n0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((nj3) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            default:
                return ((nj3) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        switch (b) {
            case 0:
                return new nj3((lj3) this.m0, this.k0, this.l0, this.j0, (zq5) obj2, ek1Var);
            default:
                nj3 nj3Var = new nj3((PlaybackService) obj2, ek1Var);
                nj3Var.m0 = obj;
                return nj3Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:16:0x004c, B:18:0x0050, B:19:0x0054, B:20:0x0059), top: B:70:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:16:0x004c, B:18:0x0050, B:19:0x0054, B:20:0x0059), top: B:70:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0046 -> B:15:0x004b). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long j;
        int i;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.n0;
        switch (b) {
            case 0:
                x32.R(obj);
                ((zq5) obj2).setValue(new p81(ImageBitmapKt.m52themeColorRPmYEkk((lj3) this.m0, this.k0, this.l0, this.j0)));
                return dj9Var;
            default:
                PlaybackService playbackService = (PlaybackService) obj2;
                im1 im1Var = (im1) this.m0;
                boolean z = this.l0;
                if (!z) {
                    x32.R(obj);
                    j = -1;
                    i = 0;
                    if (r55.X(im1Var)) {
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = this.k0;
                    i = this.j0;
                    x32.R(obj);
                    i++;
                    xf6 xf6Var = playbackService.C0;
                    if (xf6Var == null) {
                        xf6Var.h();
                        if (i % 15 == 0) {
                            el2 el2Var = playbackService.p0;
                            if (el2Var == null) {
                                tt3.N0("exo");
                                throw null;
                            }
                            long jK0 = el2Var.K0();
                            if (jK0 != j) {
                                el2 el2Var2 = playbackService.p0;
                                if (el2Var2 == null) {
                                    tt3.N0("exo");
                                    throw null;
                                }
                                if (el2Var2.O0() > 0) {
                                    j27 j27Var = playbackService.B0;
                                    if (j27Var == null) {
                                        tt3.N0("queue");
                                        throw null;
                                    }
                                    j27Var.q();
                                    j = jK0;
                                }
                            }
                            el2 el2Var3 = playbackService.p0;
                            if (el2Var3 == null) {
                                tt3.N0("exo");
                                throw null;
                            }
                            if (el2Var3.h0()) {
                                fg2 fg2Var = playbackService.I0;
                                if (fg2Var == null) {
                                    tt3.N0("episodes");
                                    throw null;
                                }
                                el2 el2Var4 = playbackService.p0;
                                if (el2Var4 == null) {
                                    tt3.N0("exo");
                                    throw null;
                                }
                                fc5 fc5VarA = el2Var4.a();
                                mf6 mf6Var = playbackService.u0;
                                fg2Var.d(fc5VarA, jK0, mf6Var != null ? mf6Var.c() : 0L);
                            }
                        }
                        if (i % 60 == 0) {
                            j27 j27Var2 = playbackService.B0;
                            if (j27Var2 == null) {
                                tt3.N0("queue");
                                throw null;
                            }
                            j27Var2.p(false);
                        }
                        if (r55.X(im1Var)) {
                            return dj9Var;
                        }
                        this.m0 = im1Var;
                        this.j0 = i;
                        this.k0 = j;
                        this.l0 = true;
                        Object objZ0 = s38.z0(1000L, this);
                        jm1 jm1Var = jm1.X;
                        if (objZ0 == jm1Var) {
                            return jm1Var;
                        }
                        i++;
                        xf6 xf6Var2 = playbackService.C0;
                        if (xf6Var2 == null) {
                            tt3.N0("guard");
                            throw null;
                        }
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj3(PlaybackService playbackService, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = playbackService;
    }
}
