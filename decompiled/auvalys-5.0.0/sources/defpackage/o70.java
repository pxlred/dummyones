package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o70 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(o70.class, "notCompletedCount$volatile");
    public final pz1[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public o70(pz1[] pz1VarArr) {
        this.a = pz1VarArr;
        this.notCompletedCount$volatile = pz1VarArr.length;
    }
}
