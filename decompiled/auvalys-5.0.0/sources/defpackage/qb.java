package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qb implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ qb(boolean z, Context context, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = context;
        this.h0 = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object tg7Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.h0;
        Context context = this.Z;
        boolean z = this.Y;
        switch (b) {
            case 0:
                if (!z) {
                    Toast.makeText(context, R.string.playback_alarm_no_playlists, 0).show();
                    break;
                } else {
                    zq5Var.setValue(Boolean.TRUE);
                    break;
                }
            default:
                if (!z) {
                    zq5Var.setValue(Boolean.TRUE);
                    break;
                } else {
                    try {
                        context.startActivity(new Intent("android.settings.APP_LOCALE_SETTINGS", Uri.parse("package:" + context.getPackageName())));
                        tg7Var = dj9Var;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (ug7.a(tg7Var) != null) {
                        zq5Var.setValue(Boolean.TRUE);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }
}
