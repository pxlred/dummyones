package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rw3 extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PowerManager b;

    public rw3(PowerManager powerManager, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                e86 e86Var = hb6.a;
                this.b = powerManager;
                break;
            default:
                this.b = powerManager;
                break;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b = this.a;
        PowerManager powerManager = this.b;
        switch (b) {
            case 0:
                context.getClass();
                intent.getClass();
                Context context2 = sw3.a;
                sw3.Y = powerManager != null && powerManager.isPowerSaveMode();
                try {
                    sw3.i();
                    break;
                } catch (RuntimeException e) {
                    Log.w("AuvalysIsland", "island failed", e);
                    return;
                }
            default:
                hb6.c.setValue(Boolean.valueOf(powerManager != null && powerManager.isPowerSaveMode()));
                qq5 qq5Var = hb6.e;
                if (qq5Var != null) {
                    hb6.c(qq5Var);
                    break;
                }
                break;
        }
    }
}
