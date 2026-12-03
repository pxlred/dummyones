package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class an5 {
    public final br6 a;
    public final uq6 b;
    public final Object c = new Object();
    public final Handler d = new Handler(Looper.getMainLooper());
    public volatile zm5 e;
    public volatile boolean f;
    public boolean g;

    public an5(br6 br6Var, uq6 uq6Var) {
        this.a = br6Var;
        this.b = uq6Var;
        Thread thread = new Thread(new xm5(this, (byte) 0), "poster-motion");
        thread.setDaemon(true);
        thread.start();
    }
}
