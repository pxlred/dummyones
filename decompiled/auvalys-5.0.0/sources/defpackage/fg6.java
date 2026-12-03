package defpackage;

import com.auvalys.music.playback.PlaybackService;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fg6 extends sx2 {
    public final /* synthetic */ PlaybackService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg6(PlaybackService playbackService, el2 el2Var) {
        super(el2Var);
        el2Var.getClass();
        this.c = playbackService;
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void B() {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.h0);
        V0();
        super.B();
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final float C() {
        aw9 aw9Var = this.c.A0;
        if (aw9Var != null) {
            return aw9Var.b;
        }
        tt3.N0("mixer");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    @Override // defpackage.sx2, defpackage.nh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0() {
        boolean z;
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.h0);
        V0();
        PlaybackService playbackService = this.c;
        el2 el2Var = playbackService.p0;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        if (el2Var.i() == 1) {
            z = true;
        } else {
            el2 el2Var2 = playbackService.p0;
            if (el2Var2 == null) {
                tt3.N0("exo");
                throw null;
            }
            if (el2Var2.i() != 4) {
                z = false;
            }
        }
        super.F0();
        if (z) {
            el2 el2Var3 = playbackService.p0;
            if (el2Var3 == null) {
                tt3.N0("exo");
                throw null;
            }
            el2Var3.c();
            el2 el2Var4 = playbackService.p0;
            if (el2Var4 != null) {
                el2Var4.V(true);
            } else {
                tt3.N0("exo");
                throw null;
            }
        }
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void G0() {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.Z);
        V0();
        super.G0();
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void H0() {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.Z);
        V0();
        super.H0();
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void J0(List list) {
        list.getClass();
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.i0);
        j27 j27Var = this.c.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        j27Var.p = true;
        U0();
        super.J0(list);
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void P(long j) {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.Z);
        V0();
        super.P(j);
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void S() {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.h0);
        V0();
        super.S();
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void T(List list, int i, long j) {
        list.getClass();
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.i0);
        j27 j27Var = this.c.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        j27Var.p = true;
        U0();
        super.T(list, i, j);
    }

    public final void U0() {
        PlaybackService playbackService = this.c;
        xf6 xf6Var = playbackService.C0;
        if (xf6Var == null) {
            tt3.N0("guard");
            throw null;
        }
        xf6Var.d();
        dq1 dq1Var = playbackService.H0;
        if (dq1Var != null) {
            dq1Var.b();
        } else {
            tt3.N0("crossfader");
            throw null;
        }
    }

    @Override // defpackage.nh6
    public final void V(boolean z) {
        if (z) {
            j();
        } else {
            e();
        }
    }

    public final void V0() {
        U0();
        xf6 xf6Var = this.c.C0;
        if (xf6Var != null) {
            xf6Var.t = true;
        } else {
            tt3.N0("guard");
            throw null;
        }
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void W(int i) {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.h0);
        V0();
        super.W(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    @Override // defpackage.sx2, defpackage.nh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        boolean z;
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.h0);
        V0();
        PlaybackService playbackService = this.c;
        el2 el2Var = playbackService.p0;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        if (el2Var.i() == 1) {
            z = true;
        } else {
            el2 el2Var2 = playbackService.p0;
            if (el2Var2 == null) {
                tt3.N0("exo");
                throw null;
            }
            if (el2Var2.i() != 4) {
                z = false;
            }
        }
        super.c0();
        if (z) {
            el2 el2Var3 = playbackService.p0;
            if (el2Var3 == null) {
                tt3.N0("exo");
                throw null;
            }
            el2Var3.c();
            el2 el2Var4 = playbackService.p0;
            if (el2Var4 != null) {
                el2Var4.V(true);
            } else {
                tt3.N0("exo");
                throw null;
            }
        }
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void e() {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.Y);
        U0();
        mu2 mu2Var = this.c.D0;
        if (mu2Var == null) {
            tt3.N0("focus");
            throw null;
        }
        mu2Var.b = false;
        mu2Var.c();
        super.e();
    }

    @Override // defpackage.nh6
    public final void f(float f) {
        int i = PlaybackService.T0;
        this.c.A(f);
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void j() {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.X);
        U0();
        PlaybackService playbackService = this.c;
        el2 el2Var = playbackService.p0;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        if (el2Var.i() == 4) {
            el2 el2Var2 = playbackService.p0;
            if (el2Var2 == null) {
                tt3.N0("exo");
                throw null;
            }
            j27 j27Var = playbackService.B0;
            if (j27Var == null) {
                tt3.N0("queue");
                throw null;
            }
            Integer num = (Integer) i81.L0(j27Var.l());
            el2Var2.l1(num != null ? num.intValue() : 0, 0L, false);
        }
        el2 el2Var3 = playbackService.p0;
        if (el2Var3 == null) {
            tt3.N0("exo");
            throw null;
        }
        if (el2Var3.i() == 1) {
            el2 el2Var4 = playbackService.p0;
            if (el2Var4 == null) {
                tt3.N0("exo");
                throw null;
            }
            if (el2Var4.O0() > 0) {
                el2 el2Var5 = playbackService.p0;
                if (el2Var5 == null) {
                    tt3.N0("exo");
                    throw null;
                }
                el2Var5.c();
            }
        }
        super.j();
    }

    @Override // defpackage.sx2, defpackage.nh6
    public final void p(int i, long j) {
        sj8 sj8Var = yf6.a;
        yf6.x.i(wm9.h0);
        V0();
        j27 j27Var = this.c.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        j27Var.p = true;
        super.p(i, j);
    }
}
