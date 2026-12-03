package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gt3 extends AbstractOwnableSynchronizer implements Runnable {
    public final kg9 X;

    public gt3(kg9 kg9Var) {
        this.X = kg9Var;
    }

    public final void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.X.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
