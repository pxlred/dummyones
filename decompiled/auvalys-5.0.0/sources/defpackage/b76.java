package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.auvalys.music.AuvalysApp;
import com.auvalys.music.feature.recognition.RecognitionActivity;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b76 implements qn2 {
    public static final b76 b = new b76(0);
    public static final b76 c = new b76(1);
    public static final b76 d = new b76(2);
    public static final b76 e = new b76(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ b76(byte b2) {
        this.a = b2;
    }

    public static void f(Activity activity, Intent intent) {
        String action;
        Object tg7Var;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        if (action.equals("com.auvalys.music.action.RECOGNIZE") || action.equals("com.auvalys.music.action.RECOGNITION")) {
            boolean booleanExtra = false;
            try {
                try {
                    booleanExtra = intent.getBooleanExtra("autostart", false);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                s22.y(intent);
            }
            try {
                activity.setIntent(new Intent(intent).setAction("android.intent.action.MAIN"));
            } catch (Throwable unused3) {
            }
            try {
                int i = RecognitionActivity.D0;
                activity.startActivity(ww6.d(activity, booleanExtra, null, 4));
                tg7Var = dj9.a;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.w("AuvalysRecognition", "could not open recognition", thA);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (this.a) {
            case 0:
                hl8.a = new n85(bqVar.e);
                break;
            case 1:
                Context applicationContext = auvalysApp.getApplicationContext();
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(new jw3((byte) 1));
                    break;
                }
                break;
            case 2:
                fb8 fb8Var = fb8.a;
                fb8.g.add(new m40(2, objArr2 == true ? 1 : 0, (byte) 7));
                rr5.Y(bqVar.b, null, null, new d7((Object) bqVar, (ek1) (objArr == true ? 1 : 0), (byte) 22), 3);
                break;
            default:
                cn8 cn8Var = cn8.a;
                cn8.d(bqVar);
                rr5.Y(bqVar.b, null, null, new d48(bqVar, objArr3 == true ? 1 : 0, (byte) 10), 3);
                break;
        }
    }

    @Override // defpackage.qn2
    public final Map c() {
        switch (this.a) {
            case 0:
                Map map = xv.a;
                return xv.a;
            case 1:
                return q65.i0(new g76("recognition", gn6.d), new g76("recognition_history", gn6.e));
            case 2:
                return q65.i0(new g76("temu", gn6.m), new g76("temu.page", gn6.n));
            default:
                return q65.i0(new g76("you", gn6.o), new g76("you.history", gn6.p), new g76("you.stats", gn6.q), new g76("you.recap", gn6.r), new g76("you.recap.story", gn6.s), new g76("you.flames", gn6.t));
        }
    }

    @Override // defpackage.qn2
    public final String getId() {
        switch (this.a) {
            case 0:
                return "pages";
            case 1:
                return "recognition";
            case 2:
                return "temu";
            default:
                return "you";
        }
    }
}
