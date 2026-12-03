package defpackage;

import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fv5 {
    public static final fv5 a = new fv5();
    public static final sj8 b;
    public static final y67 c;
    public static volatile boolean d;

    static {
        sj8 sj8VarK = k75.k(new su5(true, true, false));
        b = sj8VarK;
        c = s22.k(sj8VarK);
    }

    public static su5 a(NetworkCapabilities networkCapabilities) {
        boolean z = false;
        if (networkCapabilities == null) {
            return new su5(false, false, false);
        }
        boolean zHasCapability = networkCapabilities.hasCapability(12);
        boolean z2 = zHasCapability && networkCapabilities.hasCapability(16);
        if (networkCapabilities.hasCapability(11) || (Build.VERSION.SDK_INT >= 30 && networkCapabilities.hasCapability(25))) {
            z = true;
        }
        return new su5(zHasCapability, z2, !z);
    }

    public static boolean b() {
        return ((su5) b.getValue()).c;
    }

    public final void c(ContextWrapper contextWrapper) {
        if (d) {
            return;
        }
        d = true;
        ConnectivityManager connectivityManager = (ConnectivityManager) contextWrapper.getApplicationContext().getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            return;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            sj8 sj8Var = b;
            su5 su5VarA = a(networkCapabilities);
            sj8Var.getClass();
            sj8Var.n(null, su5VarA);
        } catch (Throwable unused) {
        }
        try {
            connectivityManager.registerDefaultNetworkCallback(new wh1(this));
        } catch (Throwable unused2) {
        }
    }
}
