package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ig2 implements qi6 {
    public static ck1 b;
    public static el2 c;
    public static gg2 d;
    public static boolean f;
    public static volatile bq h;
    public static final ig2 a = new ig2();
    public static final Handler e = new Handler(Looper.getMainLooper());
    public static final td2 g = new td2((byte) 1);

    public static void d() {
        bq bqVar;
        fc5 fc5VarA;
        String str;
        el2 el2Var = c;
        if (el2Var == null || (bqVar = h) == null || !f || (fc5VarA = el2Var.a()) == null || (str = fc5VarA.a) == null) {
            return;
        }
        long jK0 = el2Var.K0();
        long duration = el2Var.getDuration();
        if (duration > 0 && jK0 > duration * 0.95d) {
            jK0 = 0;
        }
        ck1 ck1Var = b;
        if (ck1Var != null) {
            px1 px1Var = w32.a;
            rr5.Y(ck1Var, mw1.Z, null, new hg2(bqVar, str, jK0, null), 2);
        }
    }

    @Override // defpackage.qi6
    public final void a() {
        el2 el2Var;
        d();
        e.removeCallbacks(g);
        gg2 gg2Var = d;
        if (gg2Var != null && (el2Var = c) != null) {
            el2Var.p0(gg2Var);
        }
        d = null;
        c = null;
        ck1 ck1Var = b;
        if (ck1Var != null) {
            r55.B(ck1Var, null);
        }
        b = null;
    }

    @Override // defpackage.qi6
    public final void c(PlaybackService playbackService, bq bqVar, el2 el2Var) {
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        ck1 ck1VarH = r55.h(bi1.I(tr8VarA, q55.a.j0));
        b = ck1VarH;
        c = el2Var;
        gg2 gg2Var = new gg2(ck1VarH, bqVar, el2Var);
        d = gg2Var;
        el2Var.m.a(gg2Var);
    }
}
