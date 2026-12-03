package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v43 extends BroadcastReceiver {
    public final /* synthetic */ PowerManager a;
    public final /* synthetic */ zq5 b;

    public v43(PowerManager powerManager, zq5 zq5Var) {
        this.a = powerManager;
        this.b = zq5Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z = false;
        PowerManager powerManager = this.a;
        if (powerManager != null && powerManager.isPowerSaveMode()) {
            z = true;
        }
        this.b.setValue(Boolean.valueOf(z));
    }
}
