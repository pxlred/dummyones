package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.auvalys.music.AuvalysApp;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yd4 implements qn2 {
    public static final yd4 a = new yd4();
    public static final sw8 b = new sw8(new bd4((byte) 9));

    @Override // defpackage.qn2
    public final qi6 a() {
        return b72.a;
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        try {
            Context applicationContext = auvalysApp.getApplicationContext();
            applicationContext.getClass();
            s57.G(applicationContext);
        } catch (Throwable unused) {
        }
        try {
            Context applicationContext2 = auvalysApp.getApplicationContext();
            applicationContext2.getClass();
            s57.p(bqVar, applicationContext2);
        } catch (Throwable unused2) {
        }
        ce1 ce1Var = b14.a;
        b14.a = oz.m;
        try {
            Context applicationContext3 = auvalysApp.getApplicationContext();
            ck1 ck1Var = bqVar.b;
            px1 px1Var = w32.a;
            rr5.Y(ck1Var, mw1.Z, null, new d62(applicationContext3, bqVar, null, (byte) 1), 2);
        } catch (Throwable unused3) {
        }
        try {
            v62.Z(auvalysApp, bqVar);
        } catch (Throwable unused4) {
        }
    }

    @Override // defpackage.qn2
    public final Map c() {
        return (Map) b.getValue();
    }

    @Override // defpackage.qn2
    public final List d() {
        e86 e86Var = di3.a;
        return r55.Y(new xz7("data", pz7.k0, R.string.settings_part_data, wl1.f(null, "storage"), 10, null, i81.b1(i81.b1(um8.b, a90.a), h2a.a), l6a.c, 32));
    }

    @Override // defpackage.qn2
    public final String getId() {
        return "library";
    }
}
