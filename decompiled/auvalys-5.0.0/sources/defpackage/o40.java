package defpackage;

import ai.onnxruntime.R;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o40 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;

    public /* synthetic */ o40(Context context, byte b) {
        this.X = b;
        this.Y = context;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Object tg7Var;
        byte b = this.X;
        boolean z = false;
        dj9 dj9Var = dj9.a;
        Context context = this.Y;
        switch (b) {
            case 0:
                ((k42) obj).getClass();
                rx4 rx4Var = rx4.a;
                context.getClass();
                rx4.e++;
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                rx4.a(applicationContext);
                break;
            case 1:
                String string = context.getString(R.string.lyrics_size_value, String.valueOf(k75.m0(((Float) obj).floatValue())));
                string.getClass();
                break;
            case 2:
                String string2 = context.getString(R.string.playback_seconds, Integer.valueOf(k75.m0(((Float) obj).floatValue())));
                string2.getClass();
                break;
            case 3:
                String str = (String) obj;
                str.getClass();
                String string3 = context.getString(R.string.playback_semitones, str);
                string3.getClass();
                break;
            case 4:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                String string4 = context.getString(R.string.look_more);
                string4.getClass();
                uw7.f(ww7Var, string4);
                break;
            case 5:
                ww7 ww7Var2 = (ww7) obj;
                ww7Var2.getClass();
                String string5 = context.getString(R.string.look_reorder);
                string5.getClass();
                uw7.f(ww7Var2, string5);
                break;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                context.getClass();
                try {
                    z = context.getPackageManager().getApplicationInfo(str2, 0).enabled;
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                }
                break;
            case 7:
                im1 im1Var = (im1) obj;
                im1Var.getClass();
                String string6 = context.getString(R.string.spotify_liked_songs);
                string6.getClass();
                break;
            case 8:
                break;
            case 9:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                y76.D(context).e.c1(pk9.a, bool);
                n69.D(context, zBooleanValue);
                break;
            default:
                g76 g76Var = (g76) obj;
                g76Var.getClass();
                Class cls = (Class) g76Var.Y;
                try {
                    AppWidgetManager appWidgetManager = (AppWidgetManager) context.getSystemService(AppWidgetManager.class);
                    if (appWidgetManager != null && appWidgetManager.isRequestPinAppWidgetSupported() && appWidgetManager.requestPinAppWidget(new ComponentName(context, (Class<?>) cls), null, null)) {
                        z = true;
                    }
                    tg7Var = Boolean.valueOf(z);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Object obj2 = Boolean.FALSE;
                if (tg7Var instanceof tg7) {
                    tg7Var = obj2;
                }
                if (!((Boolean) tg7Var).booleanValue()) {
                    e86 e86Var = jb9.a;
                    wl1.x(context, R.string.settings_widget_unsupported, null);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
