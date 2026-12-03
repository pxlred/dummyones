package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hp4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ hp4(Context context, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Object tg7Var;
        Object activeNetwork;
        Object tg7Var2;
        boolean z = false;
        switch (this.X) {
            case 0:
                Context context = this.Y;
                zq5 zq5Var = this.Z;
                if (((Boolean) obj).booleanValue()) {
                    zq5Var.setValue(Boolean.TRUE);
                } else {
                    e86 e86Var = jb9.a;
                    wl1.x(context, R.string.temu_camera_denied, null);
                }
                return dj9.a;
            case 1:
                Context context2 = this.Y;
                zq5 zq5Var2 = this.Z;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                v2a v2aVar = sd0.s;
                if (v2aVar != null && v2aVar.d()) {
                    obj = v2aVar;
                }
                if (obj != null) {
                    zq5Var2.setValue(bool);
                } else {
                    Handler handler = io5.a;
                    io5.a(context2, R.string.playlists_not_signed_in, new Object[0], false);
                }
                return dj9.a;
            default:
                Context context3 = this.Y;
                zq5 zq5Var3 = this.Z;
                k42 k42Var = (k42) obj;
                k42Var.getClass();
                Object systemService = context3.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                Handler handler2 = new Handler(Looper.getMainLooper());
                if (connectivityManager != null) {
                    try {
                        activeNetwork = connectivityManager.getActiveNetwork();
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                } else {
                    activeNetwork = null;
                }
                tg7Var = activeNetwork;
                os7 os7Var = new os7((Network) (tg7Var instanceof tg7 ? null : tg7Var), handler2, zq5Var3);
                if (connectivityManager != null) {
                    try {
                        connectivityManager.registerDefaultNetworkCallback(os7Var);
                        tg7Var2 = dj9.a;
                    } catch (Throwable th2) {
                        tg7Var2 = new tg7(th2);
                    }
                    if (!(tg7Var2 instanceof tg7)) {
                        z = true;
                    }
                }
                return new c13(z, k42Var, connectivityManager, os7Var);
        }
    }
}
