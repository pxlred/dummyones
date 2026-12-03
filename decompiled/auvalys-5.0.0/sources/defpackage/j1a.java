package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j1a {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = vt.a;
        f = unsafe.objectFieldOffset(j1a.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(j1a.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(j1a.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(j1a.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(j1a.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(j1a.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final vy8 a(vy8 vy8Var) {
        if (b() == 127) {
            return vy8Var;
        }
        if (vy8Var.Y) {
            c.incrementAndGet(this);
        }
        int intVolatile = vt.a.getIntVolatile(this, g) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, vy8Var);
                b.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return vt.a.getIntVolatile(this, g) - vt.a.getIntVolatile(this, e);
    }

    public final vy8 c() {
        vy8 vy8Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            j1a j1aVar = this;
            if (unsafe.compareAndSwapInt(j1aVar, j, intVolatile, intVolatile + 1) && (vy8Var = (vy8) j1aVar.a.getAndSet(i, null)) != null) {
                if (vy8Var.Y) {
                    c.decrementAndGet(j1aVar);
                }
                return vy8Var;
            }
            this = j1aVar;
        }
    }

    public final vy8 d(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        vy8 vy8Var = (vy8) atomicReferenceArray.get(i2);
        if (vy8Var != null && vy8Var.Y == z) {
            while (!atomicReferenceArray.compareAndSet(i2, vy8Var, null)) {
                if (atomicReferenceArray.get(i2) != vy8Var) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return vy8Var;
        }
        return null;
    }
}
