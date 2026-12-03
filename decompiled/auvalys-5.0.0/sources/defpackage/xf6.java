package defpackage;

import ai.onnxruntime.R;
import android.os.SystemClock;
import com.auvalys.music.playback.PlaybackService;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xf6 {
    public int A;
    public final PlaybackService a;
    public final bq b;
    public final im1 c;
    public final eg6 d;
    public final aj0 e;
    public yi8 f;
    public oi2 g;
    public int h;
    public String i;
    public long j;
    public int k;
    public long l;
    public boolean m;
    public boolean n;
    public boolean o;
    public String p;
    public int q;
    public long r;
    public long s;
    public boolean t;
    public boolean u;
    public long v;
    public long w;
    public long x;
    public int y;
    public final HashMap z;

    public xf6(PlaybackService playbackService, bq bqVar, ck1 ck1Var, eg6 eg6Var, j27 j27Var) {
        ck1Var.getClass();
        this.a = playbackService;
        this.b = bqVar;
        this.c = ck1Var;
        this.d = eg6Var;
        this.e = bqVar.e;
        this.q = -1;
        this.z = new HashMap();
    }

    public final void a(int i, fc5 fc5Var) {
        Integer numA;
        if (!tt3.o0(fc5Var != null ? fc5Var.a : null, this.p)) {
            yf6.c.m(null);
            if (!tt3.o0(fc5Var != null ? fc5Var.a : null, this.i)) {
                this.h = 0;
                this.g = null;
            }
        }
        this.p = fc5Var != null ? fc5Var.a : null;
        this.q = i;
        this.r = 0L;
        this.s = 0L;
        this.t = false;
        this.u = false;
        this.v = 0L;
        this.w = (fc5Var == null || (numA = n72.A(fc5Var)) == null) ? 0L : numA.intValue() * 1000;
        this.x = 0L;
        this.y = 0;
        HashMap map = this.z;
        if (map.size() > 64) {
            map.clear();
        }
    }

    public final boolean b(String str, int i, long j, long j2, boolean z) {
        if (j2 >= 30000 && !zp8.N(str, "local:", false)) {
            long j3 = j2 - j;
            if (j3 > 15000 && j3 > j2 * 0.08d) {
                HashMap map = this.z;
                Integer num = (Integer) map.get(str);
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue < 2) {
                    el2 el2Var = (el2) this.d.a();
                    if (i >= 0 && i < el2Var.O0() && tt3.o0(el2Var.M0(i).a, str)) {
                        map.put(str, Integer.valueOf(iIntValue + 1));
                        ap8 ap8Var = this.b.g;
                        Set set = ap8.p;
                        ap8Var.g(str, false);
                        qb8.a.h(this.a, str);
                        el2Var.l1(i, j, false);
                        if (z) {
                            el2Var.c();
                        }
                        el2Var.V(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (((java.lang.Boolean) r1.T0(defpackage.dg6.A)).booleanValue() == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(oi2 oi2Var) {
        el2 el2Var = (el2) this.d.a();
        int i = this.k + 1;
        this.k = i;
        if (i >= 3) {
            this.k = 0;
            g(R.string.playback_msg_many_failed);
            return;
        }
        boolean z = oi2Var == oi2.j0 || oi2Var == oi2.k0;
        boolean zF0 = el2Var.f0();
        PlaybackService playbackService = this.a;
        if (zF0) {
            if (!z) {
                du6 du6Var = dg6.r;
                aj0 aj0Var = this.e;
                if (!((Boolean) aj0Var.T0(du6Var)).booleanValue()) {
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.l > 30000) {
                this.l = jElapsedRealtime;
                sj8 sj8Var = yf6.a;
                String string = playbackService.getString(R.string.playback_msg_skipping);
                string.getClass();
                yf6.e.i(string);
            }
            this.h = 0;
            this.g = null;
            el2Var.c0();
            el2Var.c();
            el2Var.V(true);
            return;
        }
        sj8 sj8Var2 = yf6.a;
        String string2 = playbackService.getString(R.string.playback_msg_cannot_play_now);
        string2.getClass();
        yf6.e.i(string2);
    }

    public final void d() {
        this.o = true;
        this.n = false;
        this.m = false;
        f();
    }

    public final void e(String str) {
        str.getClass();
        el2 el2Var = (el2) this.d.a();
        ap8 ap8Var = this.b.g;
        Set set = ap8.p;
        ap8Var.g(str, false);
        int iM0 = el2Var.m0();
        long jK0 = el2Var.K0();
        boolean zS = el2Var.s();
        el2Var.stop();
        el2Var.l1(iM0, jK0, false);
        el2Var.c();
        el2Var.V(zS);
    }

    public final void f() {
        yi8 yi8Var = this.f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.h = 0;
        this.g = null;
        this.j = 0L;
        this.k = 0;
    }

    public final void g(int i) {
        yi8 yi8Var = this.f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        ((el2) this.d.a()).V(false);
        sj8 sj8Var = yf6.a;
        String string = this.a.getString(i);
        string.getClass();
        yf6.e.i(string);
    }

    public final void h() {
        el2 el2Var = (el2) this.d.a();
        fc5 fc5VarA = el2Var.a();
        if (fc5VarA == null) {
            return;
        }
        String str = fc5VarA.a;
        if (!tt3.o0(str, this.p)) {
            a(el2Var.m0(), fc5VarA);
        }
        this.q = el2Var.m0();
        long jK0 = el2Var.K0();
        if (jK0 > 0) {
            this.v = jK0;
        }
        long duration = el2Var.getDuration();
        if (duration > 0 && duration != -9223372036854775807L) {
            this.w = Math.max(duration, n72.A(fc5VarA) != null ? r10.intValue() * 1000 : 0L);
        }
        if (el2Var.h0()) {
            long j = this.r + 1000;
            this.r = j;
            this.s += 1000;
            this.u = true;
            if (j >= 3000) {
                this.x = 0L;
                this.y = 0;
            }
            if (j >= 5000 && (this.h > 0 || this.k > 0)) {
                f();
            }
            if (this.r >= 2000) {
                yf6.c.m(null);
                return;
            }
            return;
        }
        this.r = 0L;
        if (!el2Var.s() || el2Var.i() != 2) {
            this.x = 0L;
            return;
        }
        fv5 fv5Var = fv5.a;
        if (((su5) fv5.b.getValue()).a) {
            ap8 ap8Var = this.b.g;
            str.getClass();
            ap8Var.getClass();
            no8 no8Var = (no8) ap8Var.f.get(str);
            if ((no8Var == null || !no8Var.a.d()) && !n72.H(fc5VarA)) {
                long j2 = this.x + 1000;
                this.x = j2;
                long[] jArr = (jK0 >= 5000 || this.u) ? new long[]{20000, 30000, 45000} : new long[]{12000, 20000, 30000};
                int i = this.y;
                if (i < jArr.length && j2 >= jArr[i]) {
                    this.y = i + 1;
                    e(str);
                    return;
                }
                if (i >= jArr.length) {
                    if (jArr.length == 0) {
                        w57.n("Array is empty.");
                        return;
                    }
                    if (j2 >= jArr[jArr.length - 1] + 15000) {
                        this.x = 0L;
                        this.y = 0;
                        if (this.u || jK0 >= 5000) {
                            g(R.string.playback_msg_too_slow);
                        } else {
                            c(oi2.Z);
                        }
                    }
                }
            }
        }
    }
}
