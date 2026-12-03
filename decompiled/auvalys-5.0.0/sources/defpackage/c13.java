package defpackage;

import android.net.ConnectivityManager;
import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c13 implements j42 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public c13(Window window, boolean z, View view) {
        this.c = window;
        this.b = z;
        this.d = view;
    }

    @Override // defpackage.j42
    public final void a() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                Window window = (Window) obj2;
                if (window != null && z) {
                    tc7 tc7Var = new tc7((View) obj);
                    int i = Build.VERSION.SDK_INT;
                    (i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0)).u();
                    break;
                }
                break;
            default:
                if (z) {
                    try {
                        ConnectivityManager connectivityManager = (ConnectivityManager) obj2;
                        if (connectivityManager != null) {
                            connectivityManager.unregisterNetworkCallback((os7) obj);
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
        }
    }

    public c13(boolean z, k42 k42Var, ConnectivityManager connectivityManager, os7 os7Var) {
        this.b = z;
        this.c = connectivityManager;
        this.d = os7Var;
    }
}
