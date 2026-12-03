package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.auvalys.music.AuvalysApp;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wf6 implements qn2 {
    public static final wf6 a = new wf6();

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        fv5.a.c(auvalysApp);
        ck1 ck1Var = bqVar.b;
        ek1 ek1Var = null;
        rr5.Y(ck1Var, null, null, new w50(bqVar, ek1Var, (byte) 3), 3);
        Context applicationContext = auvalysApp.getApplicationContext();
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, mw1.Z, null, new v7(applicationContext, ek1Var, (byte) 4), 2);
    }

    @Override // defpackage.qn2
    public final List d() {
        return r55.Y(xg6.a);
    }

    @Override // defpackage.qn2
    public final List e() {
        byte b = 20;
        return r55.Z(new oh6("sleep_timer", (hl3) zf6.a.getValue(), R.string.playback_sleep_title, new rf4(b), new r46(b)), new oh6("tempo", (hl3) zf6.d.getValue(), R.string.playback_tempo_title, new rf4((byte) 27), new r46((byte) 21)));
    }

    @Override // defpackage.qn2
    public final String getId() {
        return "playback";
    }
}
