package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cx4 {
    public static final ln0 e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        Unsafe unsafe = vt.a;
        f = unsafe.objectFieldOffset(cx4.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(cx4.class.getDeclaredField("_state$volatile"));
        e = new ln0((byte) 6, "REMOVE_FROZEN", false);
    }

    public cx4(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            qi0.p("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        qi0.p("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        cx4 cx4Var = this;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(cx4Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (2305843009213693952L & longVolatile) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = cx4Var.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = cx4Var.b;
            AtomicReferenceArray atomicReferenceArray = cx4Var.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(cx4Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    cx4 cx4VarC = this;
                    while ((vt.a.getLongVolatile(cx4VarC, j) & 1152921504606846976L) != 0) {
                        cx4VarC = cx4VarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = cx4VarC.d;
                        int i4 = cx4VarC.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof bx4) && ((bx4) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            cx4VarC = null;
                        }
                        if (cx4VarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                cx4Var = this;
            } else {
                int i5 = cx4Var.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = vt.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            cx4 cx4Var = this;
            if (vt.a.compareAndSwapLong(cx4Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = cx4Var;
        }
    }

    public final cx4 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = vt.a;
            long j2 = g;
            long longVolatile = unsafe2.getLongVolatile(this, j2);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j = longVolatile;
                break;
            }
            j = 1152921504606846976L | longVolatile;
            if (unsafe2.compareAndSwapLong(this, j2, longVolatile, j)) {
                break;
            }
        }
        while (true) {
            Unsafe unsafe3 = vt.a;
            long j3 = f;
            cx4 cx4Var = (cx4) unsafe3.getObjectVolatile(this, j3);
            if (cx4Var != null) {
                return cx4Var;
            }
            cx4 cx4Var2 = new cx4(this.a * 2, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object bx4Var = this.d.get(i4);
                if (bx4Var == null) {
                    bx4Var = new bx4(i);
                }
                cx4Var2.d.set(cx4Var2.c & i, bx4Var);
                i++;
            }
            vt.a.putLongVolatile(cx4Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = vt.a;
                if (unsafe.compareAndSwapObject(this, f, (Object) null, cx4Var2)) {
                    break;
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d() {
        cx4 cx4VarC = this;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(cx4VarC, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                return e;
            }
            int i = (int) (longVolatile & 1073741823);
            int i2 = cx4VarC.c;
            int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 == i4) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = cx4VarC.d;
            Object obj = atomicReferenceArray.get(i4);
            boolean z = cx4VarC.b;
            if (obj == null) {
                if (z) {
                    break;
                }
            } else {
                if (obj instanceof bx4) {
                    break;
                }
                long j2 = (i + 1) & 1073741823;
                if (unsafe.compareAndSwapLong(cx4VarC, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                    atomicReferenceArray.set(i4, null);
                    return obj;
                }
                cx4VarC = this;
                if (z) {
                    while (true) {
                        Unsafe unsafe2 = vt.a;
                        long j3 = g;
                        long longVolatile2 = unsafe2.getLongVolatile(cx4VarC, j3);
                        int i5 = (int) (longVolatile2 & 1073741823);
                        if ((longVolatile2 & 1152921504606846976L) != 0) {
                            cx4VarC = cx4VarC.c();
                        } else {
                            if (unsafe2.compareAndSwapLong(cx4VarC, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                cx4VarC.d.set(cx4VarC.c & i5, null);
                                cx4VarC = null;
                            } else {
                                continue;
                            }
                        }
                        if (cx4VarC == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
