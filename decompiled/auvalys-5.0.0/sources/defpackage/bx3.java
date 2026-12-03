package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bx3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ bx3(Context context, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        boolean zCanDrawOverlays = false;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        Context context = this.Y;
        switch (b) {
            case 0:
                try {
                    zCanDrawOverlays = Settings.canDrawOverlays(context);
                } catch (RuntimeException unused) {
                }
                zq5Var.setValue(Boolean.valueOf(zCanDrawOverlays));
                break;
            case 1:
                zq5Var.setValue(Boolean.FALSE);
                e86 e86Var = jb9.a;
                wl1.x(context, R.string.temu_camera_failed, null);
                break;
            case 2:
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    k02.K(context);
                    break;
                } else {
                    try {
                        context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                        break;
                    } catch (RuntimeException unused2) {
                        break;
                    }
                }
            default:
                try {
                    zCanDrawOverlays = Settings.canDrawOverlays(context);
                } catch (RuntimeException unused3) {
                }
                zq5Var.setValue(Boolean.valueOf(zCanDrawOverlays));
                break;
        }
        return dj9Var;
        return dj9Var;
    }
}
