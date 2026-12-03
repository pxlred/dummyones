package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wh1 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ byte a = 0;

    public /* synthetic */ wh1() {
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        byte b = this.a;
        network.getClass();
        networkCapabilities.getClass();
        switch (b) {
            case 0:
                sj8 sj8Var = xh1.a;
                Boolean boolValueOf = Boolean.valueOf(networkCapabilities.hasCapability(16));
                sj8Var.getClass();
                sj8Var.n(null, boolValueOf);
                networkCapabilities.hasCapability(11);
                break;
            default:
                sj8 sj8Var2 = fv5.b;
                su5 su5VarA = fv5.a(networkCapabilities);
                sj8Var2.getClass();
                sj8Var2.n(null, su5VarA);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        byte b = this.a;
        network.getClass();
        switch (b) {
            case 0:
                sj8 sj8Var = xh1.a;
                Boolean bool = Boolean.FALSE;
                sj8Var.getClass();
                sj8Var.n(null, bool);
                break;
            default:
                sj8 sj8Var2 = fv5.b;
                su5 su5Var = new su5(false, false, ((su5) sj8Var2.getValue()).c);
                sj8Var2.getClass();
                sj8Var2.n(null, su5Var);
                break;
        }
    }

    public wh1(fv5 fv5Var) {
    }
}
