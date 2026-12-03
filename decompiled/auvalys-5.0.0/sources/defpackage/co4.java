package defpackage;

import ai.onnxruntime.R;
import com.auvalys.music.AuvalysApp;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class co4 implements qn2 {
    public static final co4 b = new co4(0);
    public static final co4 c = new co4(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ co4(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        byte b2 = 1;
        ek1 ek1Var = null;
        byte b3 = 2;
        switch (this.a) {
            case 0:
                zt5.h.add("live.room");
                zt5.i.put("live.room", "live");
                gs4 gs4Var = gs4.a;
                gs4.t = bqVar;
                byte b4 = 3;
                rr5.Y(bqVar.b, null, null, new b7(b3, ek1Var, (byte) 15), 3);
                sl4 sl4Var = sl4.a;
                rr5.Y(bqVar.b, null, null, new b7(b3, ek1Var, (byte) 9), 3);
                if (!lq4.b) {
                    lq4.b = true;
                    lq4.a = bqVar;
                    ck1 ck1Var = bqVar.b;
                    px1 px1Var = w32.a;
                    q83 q83Var = q55.a;
                    rr5.Y(ck1Var, q83Var, null, new b7(b3, ek1Var, (byte) 13), 2);
                    rr5.Y(bqVar.b, q83Var, null, new b7(b3, ek1Var, (byte) 14), 2);
                    rr5.Y(bqVar.b, q83Var, null, new m40(b3, ek1Var, b4), 2);
                }
                fb8 fb8Var = fb8.a;
                fb8.g.add(new m40(b3, ek1Var, b3));
                byte b5 = 20;
                rr5.Y(bqVar.b, null, null, new i6(bqVar, ek1Var, b5), 3);
                rr5.Y(bqVar.b, null, null, new i6(bqVar, ek1Var, (byte) 21), 3);
                rr5.Y(bqVar.b, null, null, new b7(b3, ek1Var, (byte) 11), 3);
                rr5.Y(bqVar.b, null, null, new j9(auvalysApp, ek1Var, b5), 3);
                break;
            default:
                ck1 ck1Var2 = bqVar.b;
                px1 px1Var2 = w32.a;
                rr5.Y(ck1Var2, mw1.Z, null, new nr(auvalysApp, ek1Var, b2), 2);
                break;
        }
    }

    @Override // defpackage.qn2
    public final Map c() {
        switch (this.a) {
            case 0:
                return q65.i0(new g76("live", j.s), new g76("live.room", j.t), new g76("live.reports", j.u));
            default:
                Map mapSingletonMap = Collections.singletonMap("poster", gn6.c);
                mapSingletonMap.getClass();
                return mapSingletonMap;
        }
    }

    @Override // defpackage.qn2
    public final List e() {
        byte b2 = 27;
        switch (this.a) {
            case 0:
                sw8 sw8Var = dp4.a;
                return r55.Y(new oh6("listen_together", dp4.a(), R.string.live_action, new rf4(b2), new ff4((byte) 12)));
            default:
                hl3 hl3Var = vp6.a;
                return r55.Y(new oh6("poster", wl1.f(null, "image"), R.string.poster_make, new rf4(b2), new vg6((byte) 22)));
        }
    }

    @Override // defpackage.qn2
    public final String getId() {
        switch (this.a) {
            case 0:
                return "live";
            default:
                return "poster";
        }
    }
}
