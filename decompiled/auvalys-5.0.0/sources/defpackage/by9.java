package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.auvalys.music.AuvalysApp;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class by9 implements qn2 {
    public static final by9 a = new by9();

    @Override // defpackage.qn2
    public final qi6 a() {
        return new uh6((byte) 1);
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        new Handler(Looper.getMainLooper()).postDelayed(new yw6(auvalysApp.getApplicationContext(), (byte) 2), 4000L);
    }

    @Override // defpackage.qn2
    public final String getId() {
        return "widget";
    }
}
