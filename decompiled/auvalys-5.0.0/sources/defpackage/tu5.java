package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tu5 extends h23 implements h13 {
    public static final tu5 l0 = new tu5(1, bi1.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Context applicationContext = ((Context) obj).getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService(ConnectivityManager.class);
        if (connectivityManager != null && st3.m(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            try {
                return new ai1(connectivityManager);
            } catch (Exception unused) {
            }
        }
        return zh1.a;
    }
}
