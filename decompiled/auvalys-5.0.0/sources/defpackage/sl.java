package defpackage;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sl implements ThreadFactory {
    public final /* synthetic */ ThreadFactory a;
    public final /* synthetic */ String b;
    public final /* synthetic */ my c;

    public /* synthetic */ sl(ThreadFactory threadFactory, String str, my myVar) {
        this.a = threadFactory;
        this.b = str;
        this.c = myVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.a.newThread(runnable);
        threadNewThread.getClass();
        threadNewThread.setName(this.b + rp8.k0(String.valueOf(my.b.incrementAndGet(this.c)), 2, '0'));
        return threadNewThread;
    }
}
