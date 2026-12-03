package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class os7 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ Network a;
    public final /* synthetic */ Handler b;
    public final /* synthetic */ zq5 c;

    public os7(Network network, Handler handler, zq5 zq5Var) {
        this.a = network;
        this.b = handler;
        this.c = zq5Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        network.getClass();
        if (network.equals(this.a)) {
            return;
        }
        this.b.post(new zm2(this.c, (byte) 21));
    }
}
