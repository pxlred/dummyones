package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g1 {
    public static final g1 d = new g1();
    public final Runnable a;
    public final Executor b;
    public g1 c;

    public g1() {
        this.a = null;
        this.b = null;
    }

    public g1(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
