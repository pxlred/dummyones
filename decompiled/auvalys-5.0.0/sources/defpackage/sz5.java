package defpackage;

import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sz5 {
    public final Runnable a;
    public final sw8 b = new sw8(new vy5(this, 1));

    public sz5(Runnable runnable) {
        this.a = runnable;
    }

    public final aj0 a() {
        return ((qz5) this.b.getValue()).c;
    }

    public final void b(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        a().Q(new lz5(onBackInvokedDispatcher, 0), 1);
        a().Q(new lz5(onBackInvokedDispatcher, 1000000), 0);
    }
}
