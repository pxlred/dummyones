package defpackage;

import android.net.wifi.WifiManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wy9 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ wy9(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WifiManager.WifiLock wifiLock;
        switch (this.X) {
            case 0:
                ya4 ya4Var = (ya4) this.Y;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.Z;
                synchronized (ya4Var) {
                    if (atomicBoolean.get() && (wifiLock = (WifiManager.WifiLock) ya4Var.Y) != null) {
                        wifiLock.release();
                    }
                }
                return;
            default:
                p1a p1aVar = (p1a) this.Y;
                ei4 ei4Var = (ei4) this.Z;
                if (p1aVar.Z) {
                    return;
                }
                p1aVar.h0 = ei4Var;
                ei4Var.a(p1aVar);
                return;
        }
    }
}
