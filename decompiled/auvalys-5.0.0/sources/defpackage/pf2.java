package defpackage;

import com.auvalys.music.playback.PlaybackService;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pf2 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pf2(boolean z, boolean z2, Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = z;
        this.l0 = z2;
        this.m0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((pf2) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                return new pf2(this.k0, this.l0, (p28) obj2, ek1Var, (byte) 0);
            default:
                return new pf2(this.k0, this.l0, (PlaybackService) obj2, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        boolean z = this.l0;
        boolean z2 = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (!z2 || z) {
                    return dj9Var;
                }
                this.j0 = true;
                return ((p28) obj2).d(this) == jm1Var ? jm1Var : dj9Var;
            default:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    if (!z2) {
                        long j = z ? 1000L : 150L;
                        this.j0 = true;
                        if (s38.z0(j, this) == jm1Var) {
                            return jm1Var;
                        }
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                PlaybackService playbackService = (PlaybackService) obj2;
                jc5 jc5Var = playbackService.r0;
                if (jc5Var == null) {
                    return dj9Var;
                }
                List listT = playbackService.t();
                tc5 tc5Var = jc5Var.a;
                fm3 fm3VarK = fm3.k(listT);
                tc5Var.C = fm3VarK;
                se5 se5Var = tc5Var.h;
                se5Var.x = fm3VarK;
                se5Var.O();
                tc5Var.d(new be5(fm3VarK));
                return dj9Var;
        }
    }
}
