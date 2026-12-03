package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dv5 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ ev5 c;

    public dv5(ev5 ev5Var, vu1 vu1Var, Executor executor) {
        this.c = ev5Var;
        this.a = new WeakReference(vu1Var);
        this.b = executor;
    }
}
