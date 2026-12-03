package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i35 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ k35 a;

    public i35(k35 k35Var) {
        this.a = k35Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        sj8 sj8Var = this.a.c;
        Boolean boolValueOf = Boolean.valueOf(networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16));
        sj8Var.getClass();
        sj8Var.n(null, boolValueOf);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        sj8 sj8Var = this.a.c;
        Boolean bool = Boolean.FALSE;
        sj8Var.getClass();
        sj8Var.n(null, bool);
    }
}
