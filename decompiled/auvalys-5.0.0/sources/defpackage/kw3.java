package defpackage;

import android.os.SystemClock;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kw3 implements lh6 {
    public final /* synthetic */ byte X;

    public /* synthetic */ kw3(byte b) {
        this.X = b;
    }

    @Override // defpackage.lh6
    public final void z(nh6 nh6Var, kh6 kh6Var) {
        bq bqVar;
        ck1 ck1Var;
        switch (this.X) {
            case 0:
                nh6Var.getClass();
                try {
                    sw3.l(nh6Var);
                    break;
                } catch (RuntimeException e) {
                    Log.w("AuvalysIsland", "island failed", e);
                    return;
                }
            default:
                wq2 wq2Var = kh6Var.a;
                nh6Var.getClass();
                gs4 gs4Var = gs4.a;
                js4 js4Var = (js4) gs4.c.getValue();
                if (js4Var != null) {
                    if (wq2Var.a.get(4) && nh6Var.i() == 3) {
                        long j = lq4.s;
                        if (j > 0) {
                            lq4.s = 0L;
                            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                            if (jElapsedRealtime <= 10000) {
                                if (lq4.t) {
                                    lq4.r = v62.C((lq4.r + (jElapsedRealtime >= 0 ? jElapsedRealtime : 0L)) / 2, 0L, 2000L);
                                } else {
                                    lq4.q = v62.C((lq4.q + (jElapsedRealtime >= 0 ? jElapsedRealtime : 0L)) / 2, 0L, 2000L);
                                }
                            }
                        }
                    }
                    byte b = 5;
                    if (wq2Var.a.get(9) && nh6Var.B0() && (bqVar = lq4.a) != null && (ck1Var = bqVar.b) != null) {
                        px1 px1Var = w32.a;
                        rr5.Y(ck1Var, q55.a, null, new vl(2, null, b), 2);
                    }
                    if (!gs4.i(js4Var)) {
                        if (js4Var.a()) {
                            bq bqVar2 = lq4.a;
                            if (SystemClock.elapsedRealtime() >= lq4.h) {
                            }
                        }
                    }
                    bq bqVar3 = lq4.a;
                    if (SystemClock.elapsedRealtime() >= lq4.g && wq2Var.a(5, 7, 1, 11, 0)) {
                        lq4.l();
                        break;
                    }
                }
                break;
        }
    }
}
