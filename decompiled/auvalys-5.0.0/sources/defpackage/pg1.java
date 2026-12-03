package defpackage;

import java.io.Serializable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg1 implements ThreadFactory {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ pg1(Serializable serializable, byte b) {
        this.a = b;
        this.b = serializable;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        byte b = this.a;
        Serializable serializable = this.b;
        switch (b) {
            case 0:
                Thread thread = new Thread(runnable, (String) serializable);
                thread.setPriority(10);
                return thread;
            case 1:
                return new Thread(runnable, (String) serializable);
            case 2:
                return new Thread(runnable, (String) serializable);
            default:
                Thread thread2 = new Thread(new co0(runnable, (byte) 1), u06.k(((AtomicInteger) serializable).incrementAndGet(), "chord-decode-"));
                thread2.setDaemon(true);
                return thread2;
        }
    }
}
