package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hf implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ kf Y;

    public /* synthetic */ hf(kf kfVar, byte b) {
        this.X = b;
        this.Y = kfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        kf kfVar = this.Y;
        switch (b) {
            case 0:
                kfVar.a.unregisterReceiver(kfVar.d);
                break;
            case 1:
                jf jfVar = kfVar.d;
                IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
                int i = Build.VERSION.SDK_INT;
                Context context = kfVar.a;
                if (i >= 33) {
                    context.registerReceiver(jfVar, intentFilter, 2);
                } else {
                    context.registerReceiver(jfVar, intentFilter);
                }
                kfVar.a();
                break;
            default:
                Uri uri = kf.g;
                kfVar.a();
                break;
        }
    }
}
