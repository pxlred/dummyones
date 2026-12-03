package defpackage;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mj1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ aj0 Z;

    public /* synthetic */ mj1(Context context, aj0 aj0Var) {
        this.X = (byte) 1;
        this.Y = context;
        this.Z = aj0Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        boolean zCanDrawOverlays = false;
        Locale localeForLanguageTag = null;
        dj9 dj9Var = dj9.a;
        Context context = this.Y;
        aj0 aj0Var = this.Z;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                aj0Var.c1(jj1.c, str);
                Activity activityF0 = eh9.f0(context);
                if (activityF0 != null) {
                    if (!rp8.e0(str)) {
                        if (str.equals("iw")) {
                            str = "he";
                        }
                        localeForLanguageTag = Locale.forLanguageTag(str);
                    }
                    eh9.Q(activityF0, localeForLanguageTag);
                    activityF0.recreate();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                aj0Var.c1(vw3.a, bool);
                if (zBooleanValue) {
                    try {
                        zCanDrawOverlays = Settings.canDrawOverlays(context);
                    } catch (RuntimeException unused) {
                    }
                    if (!zCanDrawOverlays) {
                        k02.K(context);
                        break;
                    }
                }
                break;
            default:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                aj0Var.c1(p25.m, bool2);
                if (zBooleanValue2) {
                    try {
                        zCanDrawOverlays = Settings.canDrawOverlays(context);
                    } catch (RuntimeException unused2) {
                    }
                    if (!zCanDrawOverlays) {
                        k02.K(context);
                    }
                }
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                rr5.Y(y76.D(applicationContext).b, null, null, new v7(applicationContext, null, (byte) 8), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ mj1(aj0 aj0Var, Context context, byte b) {
        this.X = b;
        this.Z = aj0Var;
        this.Y = context;
    }
}
