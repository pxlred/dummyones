package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y95 implements nh6 {
    public final ka9 a;
    public boolean b;
    public final x95 c;
    public final w95 d;
    public final Handler e;
    public final long f;
    public boolean g;
    public final fa5 h;

    public y95(Context context, zy7 zy7Var, Bundle bundle, w95 w95Var, Looper looper, fa5 fa5Var, yq3 yq3Var) {
        y95 y95Var;
        x95 db5Var;
        w02.F("token must not be null", zy7Var);
        r55.V("MediaController", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + ao9.a + "]");
        this.a = new ka9();
        this.f = -9223372036854775807L;
        this.d = w95Var;
        this.e = new Handler(looper);
        this.h = fa5Var;
        if (zy7Var.a.e()) {
            yq3Var.getClass();
            db5Var = new jb5(context, this, zy7Var, bundle, looper, yq3Var);
            y95Var = this;
        } else {
            y95Var = this;
            db5Var = new db5(context, y95Var, zy7Var, bundle, looper);
        }
        y95Var.c = db5Var;
        db5Var.P0();
    }

    public static void W0(fa5 fa5Var) {
        if (fa5Var.cancel(false)) {
            return;
        }
        try {
            ((y95) w22.u(fa5Var)).V0();
        } catch (CancellationException | ExecutionException e) {
            r55.q0("MediaController", "MediaController future failed (so we couldn't release it)", e);
        }
    }

    @Override // defpackage.nh6
    public final it9 A() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() ? x95Var.A() : it9.d;
    }

    @Override // defpackage.nh6
    public final void A0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.A0();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // defpackage.nh6
    public final void B() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.B();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
        }
    }

    @Override // defpackage.nh6
    public final boolean B0() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() && x95Var.B0();
    }

    @Override // defpackage.nh6
    public final float C() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.C();
        }
        return 1.0f;
    }

    @Override // defpackage.nh6
    public final bd9 C0() {
        a1();
        x95 x95Var = this.c;
        return !x95Var.Q0() ? bd9.J : x95Var.C0();
    }

    @Override // defpackage.nh6
    public final void D() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.D();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // defpackage.nh6
    public final long D0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.D0();
        }
        return 0L;
    }

    @Override // defpackage.nh6
    public final ty E() {
        a1();
        x95 x95Var = this.c;
        return !x95Var.Q0() ? ty.i : x95Var.E();
    }

    @Override // defpackage.nh6
    public final void E0(int i) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.E0(i);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // defpackage.nh6
    public final void F(int i, boolean z) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.F(i, z);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // defpackage.nh6
    public final void F0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.F0();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekToNext().");
        }
    }

    @Override // defpackage.nh6
    public final q12 G() {
        a1();
        x95 x95Var = this.c;
        return !x95Var.Q0() ? q12.e : x95Var.G();
    }

    @Override // defpackage.nh6
    public final void G0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.G0();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekForward().");
        }
    }

    @Override // defpackage.nh6
    public final void H() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.H();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // defpackage.nh6
    public final void H0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.H0();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekBack().");
        }
    }

    @Override // defpackage.nh6
    public final void I(int i, int i2) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.I(i, i2);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // defpackage.nh6
    public final wc5 I0() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() ? x95Var.I0() : wc5.L;
    }

    @Override // defpackage.nh6
    public final boolean J() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() && x95Var.J();
    }

    @Override // defpackage.nh6
    public final void J0(List list) {
        a1();
        w02.F("mediaItems must not be null", list);
        for (int i = 0; i < list.size(); i++) {
            w02.y(i, "items must not contain null, index=%s", list.get(i) != null);
        }
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.T0(list);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // defpackage.nh6
    public final void K(int i) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.K(i);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // defpackage.nh6
    public final long K0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.K0();
        }
        return 0L;
    }

    @Override // defpackage.nh6
    public final int L() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.L();
        }
        return -1;
    }

    @Override // defpackage.nh6
    public final long L0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.L0();
        }
        return 0L;
    }

    @Override // defpackage.nh6
    public final void M(int i, int i2, List list) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.M(i, i2, list);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring replaceMediaItems().");
        }
    }

    @Override // defpackage.nh6
    public final fc5 M0(int i) {
        return v0().m(i, this.a, 0L).b;
    }

    @Override // defpackage.nh6
    public final void N(bd9 bd9Var) {
        a1();
        x95 x95Var = this.c;
        if (!x95Var.Q0()) {
            r55.p0("MediaController", "The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        x95Var.N(bd9Var);
    }

    @Override // defpackage.nh6
    public final boolean N0() {
        return false;
    }

    @Override // defpackage.nh6
    public final void O(int i) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.O(i);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring removeMediaItem().");
        }
    }

    @Override // defpackage.nh6
    public final int O0() {
        return v0().o();
    }

    @Override // defpackage.nh6
    public final void P(long j) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.P(j);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // defpackage.nh6
    public final boolean P0() {
        a1();
        la9 la9VarV0 = v0();
        return !la9VarV0.p() && la9VarV0.m(m0(), this.a, 0L).f;
    }

    @Override // defpackage.nh6
    public final void Q(int i, int i2) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.Q(i, i2);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring removeMediaItems().");
        }
    }

    @Override // defpackage.nh6
    public final boolean Q0(int i) {
        return q().a(i);
    }

    @Override // defpackage.nh6
    public final void R(SurfaceHolder surfaceHolder) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.R(surfaceHolder);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setVideoSurfaceHolder().");
        }
    }

    @Override // defpackage.nh6
    public final boolean R0() {
        a1();
        la9 la9VarV0 = v0();
        return !la9VarV0.p() && la9VarV0.m(m0(), this.a, 0L).g;
    }

    @Override // defpackage.nh6
    public final void S() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.S();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
        }
    }

    @Override // defpackage.nh6
    public final Looper S0() {
        return this.e.getLooper();
    }

    @Override // defpackage.nh6
    public final void T(List list, int i, long j) {
        a1();
        w02.F("mediaItems must not be null", list);
        for (int i2 = 0; i2 < list.size(); i2++) {
            w02.y(i2, "items must not contain null, index=%s", list.get(i2) != null);
        }
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.T(list, i, j);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // defpackage.nh6
    public final boolean T0() {
        a1();
        la9 la9VarV0 = v0();
        return !la9VarV0.p() && la9VarV0.m(m0(), this.a, 0L).a();
    }

    @Override // defpackage.nh6
    public final vf6 U() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.U();
        }
        return null;
    }

    public final void U0() {
        w02.L(Looper.myLooper() == this.e.getLooper());
        w02.L(!this.g);
        this.g = true;
        fa5 fa5Var = this.h;
        fa5Var.n0 = true;
        y95 y95Var = fa5Var.m0;
        if (y95Var != null) {
            fa5Var.k(y95Var);
        }
    }

    @Override // defpackage.nh6
    public final void V(boolean z) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.V(z);
        }
    }

    public final void V0() {
        a1();
        if (this.b) {
            return;
        }
        r55.V("MediaController", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + ao9.a + "] [" + gc5.b() + "]");
        this.b = true;
        Handler handler = this.e;
        handler.removeCallbacksAndMessages(null);
        try {
            this.c.a();
        } catch (Exception e) {
            r55.K("MediaController", "Exception while releasing impl", e);
        }
        if (this.g) {
            w02.L(Looper.myLooper() == handler.getLooper());
            this.d.b();
        } else {
            this.g = true;
            fa5 fa5Var = this.h;
            fa5Var.getClass();
            fa5Var.l(new SecurityException("Session rejected the connection request."));
        }
    }

    @Override // defpackage.nh6
    public final void W(int i) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.W(i);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // defpackage.nh6
    public final long X() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.X();
        }
        return 0L;
    }

    public final void X0(Runnable runnable) {
        ao9.P(this.e, runnable);
    }

    @Override // defpackage.nh6
    public final long Y() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.Y();
        }
        return 0L;
    }

    public final tk4 Y0(ey7 ey7Var, Bundle bundle) {
        a1();
        w02.z("command must be a custom command", ey7Var.a == 0);
        x95 x95Var = this.c;
        return x95Var.Q0() ? x95Var.S0(ey7Var, bundle) : new tl3(new uy7(-100));
    }

    @Override // defpackage.nh6
    public final void Z(int i, List list) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.Z(i, list);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    public final void Z0(List list) {
        a1();
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                break;
            }
            w02.y(i, "items must not contain null, index=%s", arrayList.get(i) != null);
            i++;
        }
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.J0(list);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // defpackage.nh6
    public final fc5 a() {
        la9 la9VarV0 = v0();
        if (la9VarV0.p()) {
            return null;
        }
        return la9VarV0.m(m0(), this.a, 0L).b;
    }

    @Override // defpackage.nh6
    public final void a0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.a0();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring unmute().");
        }
    }

    public final void a1() {
        w02.K("MediaController method is called from a wrong thread. See javadoc of MediaController for details.", Looper.myLooper() == this.e.getLooper());
    }

    @Override // defpackage.nh6
    public final void b(cg6 cg6Var) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.b(cg6Var);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // defpackage.nh6
    public final long b0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.b0();
        }
        return 0L;
    }

    @Override // defpackage.nh6
    public final void c() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.c();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring prepare().");
        }
    }

    @Override // defpackage.nh6
    public final void c0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.c0();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
        }
    }

    @Override // defpackage.nh6
    public final cg6 d() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() ? x95Var.d() : cg6.d;
    }

    @Override // defpackage.nh6
    public final void d0(int i) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.d0(i);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // defpackage.nh6
    public final void e() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.e();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring pause().");
        }
    }

    @Override // defpackage.nh6
    public final id9 e0() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() ? x95Var.e0() : id9.b;
    }

    @Override // defpackage.nh6
    public final void f(float f) {
        a1();
        w02.z("volume must be between 0 and 1", f >= 0.0f && f <= 1.0f);
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.f(f);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setVolume().");
        }
    }

    @Override // defpackage.nh6
    public final boolean f0() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() && x95Var.f0();
    }

    @Override // defpackage.nh6
    public final void g(float f) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.g(f);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // defpackage.nh6
    public final wc5 g0() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() ? x95Var.g0() : wc5.L;
    }

    @Override // defpackage.nh6
    public final long getDuration() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.getDuration();
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.nh6
    public final boolean h() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() && x95Var.h();
    }

    @Override // defpackage.nh6
    public final boolean h0() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() && x95Var.h0();
    }

    @Override // defpackage.nh6
    public final int i() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.i();
        }
        return 1;
    }

    @Override // defpackage.nh6
    public final lq1 i0() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() ? x95Var.i0() : lq1.d;
    }

    @Override // defpackage.nh6
    public final void j() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.j();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring play().");
        }
    }

    @Override // defpackage.nh6
    public final void j0(ty tyVar, boolean z) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.j0(tyVar, z);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setAudioAttributes().");
        }
    }

    @Override // defpackage.nh6
    public final int k() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.k();
        }
        return 0;
    }

    @Override // defpackage.nh6
    public final void k0(wc5 wc5Var) {
        a1();
        w02.F("playlistMetadata must not be null", wc5Var);
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.k0(wc5Var);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    @Override // defpackage.nh6
    public final int l() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.l();
        }
        return 0;
    }

    @Override // defpackage.nh6
    public final int l0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.l0();
        }
        return -1;
    }

    @Override // defpackage.nh6
    public final boolean m() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() && x95Var.m();
    }

    @Override // defpackage.nh6
    public final int m0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.m0();
        }
        return -1;
    }

    @Override // defpackage.nh6
    public final long n() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.n();
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.nh6
    public final void n0(int i) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.n0(i);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // defpackage.nh6
    public final long o() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.o();
        }
        return 0L;
    }

    @Override // defpackage.nh6
    public final void o0(boolean z) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.o0(z);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // defpackage.nh6
    public final void p(int i, long j) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.p(i, j);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // defpackage.nh6
    public final void p0(lh6 lh6Var) {
        a1();
        w02.F("listener must not be null", lh6Var);
        this.c.p0(lh6Var);
    }

    @Override // defpackage.nh6
    public final jh6 q() {
        a1();
        x95 x95Var = this.c;
        return !x95Var.Q0() ? jh6.b : x95Var.q();
    }

    @Override // defpackage.nh6
    public final void q0(fc5 fc5Var) {
        a1();
        w02.F("mediaItems must not be null", fc5Var);
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.q0(fc5Var);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // defpackage.nh6
    public final void r(fc5 fc5Var, long j) {
        a1();
        w02.F("mediaItems must not be null", fc5Var);
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.r(fc5Var, j);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // defpackage.nh6
    public final void r0(int i, int i2) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.r0(i, i2);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring moveMediaItem().");
        }
    }

    @Override // defpackage.nh6
    public final boolean s() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() && x95Var.s();
    }

    @Override // defpackage.nh6
    public final void s0(int i, int i2, int i3) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.s0(i, i2, i3);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring moveMediaItems().");
        }
    }

    @Override // defpackage.nh6
    public final void stop() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.stop();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring stop().");
        }
    }

    @Override // defpackage.nh6
    public final void t() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.t();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring clearMediaItems().");
        }
    }

    @Override // defpackage.nh6
    public final int t0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.t0();
        }
        return 0;
    }

    @Override // defpackage.nh6
    public final void u(boolean z) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.u(z);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    @Override // defpackage.nh6
    public final void u0(List list) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.u0(list);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // defpackage.nh6
    public final int v() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.v();
        }
        return 0;
    }

    @Override // defpackage.nh6
    public final la9 v0() {
        a1();
        x95 x95Var = this.c;
        return x95Var.Q0() ? x95Var.v0() : la9.a;
    }

    @Override // defpackage.nh6
    public final long w() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.w();
        }
        return 0L;
    }

    @Override // defpackage.nh6
    public final boolean w0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.w0();
        }
        return false;
    }

    @Override // defpackage.nh6
    public final void x(lh6 lh6Var) {
        w02.F("listener must not be null", lh6Var);
        this.c.x(lh6Var);
    }

    @Override // defpackage.nh6
    public final void x0(int i, fc5 fc5Var) {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.x0(i, fc5Var);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring replaceMediaItem().");
        }
    }

    @Override // defpackage.nh6
    public final long y() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.y();
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.nh6
    public final void y0() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.y0();
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring mute().");
        }
    }

    @Override // defpackage.nh6
    public final int z() {
        a1();
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            return x95Var.z();
        }
        return -1;
    }

    @Override // defpackage.nh6
    public final void z0(fc5 fc5Var) {
        a1();
        w02.F("mediaItems must not be null", fc5Var);
        x95 x95Var = this.c;
        if (x95Var.Q0()) {
            x95Var.z0(fc5Var);
        } else {
            r55.p0("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }
}
