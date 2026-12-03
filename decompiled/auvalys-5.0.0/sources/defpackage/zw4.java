package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zw4 {
    public static final /* synthetic */ long X;
    public static final /* synthetic */ long Y;
    public static final /* synthetic */ long Z;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = vt.a;
        X = unsafe.objectFieldOffset(zw4.class.getDeclaredField("_next$volatile"));
        Y = unsafe.objectFieldOffset(zw4.class.getDeclaredField("_prev$volatile"));
        Z = unsafe.objectFieldOffset(zw4.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean e(zw4 zw4Var, int i) {
        zw4 zw4Var2;
        zw4 zw4Var3;
        while (true) {
            zw4 zw4VarJ = this.j();
            if (zw4VarJ instanceof lk4) {
                return (((lk4) zw4VarJ).h0 & i) == 0 && zw4VarJ.e(zw4Var, i);
            }
            Unsafe unsafe = vt.a;
            unsafe.putObjectVolatile(zw4Var, Y, zw4VarJ);
            long j = X;
            unsafe.putObjectVolatile(zw4Var, j, this);
            while (true) {
                Unsafe unsafe2 = vt.a;
                zw4Var2 = this;
                zw4Var3 = zw4Var;
                if (unsafe2.compareAndSwapObject(zw4VarJ, X, zw4Var2, zw4Var3)) {
                    zw4Var3.g(zw4Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(zw4VarJ, j) != zw4Var2) {
                    break;
                }
                this = zw4Var2;
                zw4Var = zw4Var3;
            }
            this = zw4Var2;
            zw4Var = zw4Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zw4 f() {
        zw4 zw4Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = vt.a;
            long j = Y;
            zw4 zw4Var2 = (zw4) unsafe2.getObjectVolatile(this, j);
            zw4 zw4Var3 = null;
            zw4 zw4Var4 = zw4Var2;
            while (zw4Var4 != null) {
                Unsafe unsafe3 = vt.a;
                long j2 = X;
                Object objectVolatile = unsafe3.getObjectVolatile(zw4Var4, j2);
                if (objectVolatile != this) {
                    zw4 zw4Var5 = zw4Var2;
                    zw4Var = this;
                    if (zw4Var.k()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ke7)) {
                        objectVolatile.getClass();
                        zw4Var3 = zw4Var4;
                        zw4Var4 = (zw4) objectVolatile;
                    } else if (zw4Var3 != null) {
                        zw4 zw4Var6 = ((ke7) objectVolatile).a;
                        do {
                            zw4 zw4Var7 = zw4Var4;
                            unsafe = vt.a;
                            boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(zw4Var3, X, zw4Var7, zw4Var6);
                            zw4Var4 = zw4Var7;
                            if (zCompareAndSwapObject) {
                                this = zw4Var;
                                zw4Var4 = zw4Var3;
                                zw4Var2 = zw4Var5;
                                zw4Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(zw4Var3, j2) == zw4Var4);
                    } else {
                        if (zw4Var4 == null) {
                            df5.b();
                            return null;
                        }
                        zw4Var4 = (zw4) unsafe3.getObjectVolatile(zw4Var4, j);
                    }
                    this = zw4Var;
                    zw4Var2 = zw4Var5;
                } else {
                    if (zw4Var2 == zw4Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = vt.a;
                        zw4 zw4Var8 = this;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(zw4Var8, Y, zw4Var2, zw4Var4);
                        zw4 zw4Var9 = zw4Var2;
                        zw4Var = zw4Var8;
                        if (zCompareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(zw4Var, j) != zw4Var9) {
                            break;
                        }
                        this = zw4Var;
                        zw4Var2 = zw4Var9;
                    }
                }
                this = zw4Var;
            }
            df5.b();
            return null;
        }
    }

    public final void g(zw4 zw4Var) {
        zw4 zw4Var2;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = Y;
            zw4 zw4Var3 = (zw4) unsafe.getObjectVolatile(zw4Var, j);
            if (this.h() != zw4Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = vt.a;
                zw4Var2 = this;
                zw4 zw4Var4 = zw4Var;
                if (unsafe2.compareAndSwapObject(zw4Var4, Y, zw4Var3, zw4Var2)) {
                    if (zw4Var2.k()) {
                        zw4Var4.f();
                        return;
                    }
                    return;
                } else {
                    zw4Var = zw4Var4;
                    if (unsafe2.getObjectVolatile(zw4Var4, j) != zw4Var3) {
                        break;
                    } else {
                        this = zw4Var2;
                    }
                }
            }
            this = zw4Var2;
        }
    }

    public final Object h() {
        return vt.a.getObjectVolatile(this, X);
    }

    public final zw4 i() {
        Object objH = h();
        ke7 ke7Var = objH instanceof ke7 ? (ke7) objH : null;
        if (ke7Var != null) {
            return ke7Var.a;
        }
        objH.getClass();
        return (zw4) objH;
    }

    public final zw4 j() {
        zw4 zw4VarF = f();
        if (zw4VarF != null) {
            return zw4VarF;
        }
        Unsafe unsafe = vt.a;
        long j = Y;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            zw4 zw4Var = (zw4) objectVolatile;
            if (!zw4Var.k()) {
                return zw4Var;
            }
            objectVolatile = vt.a.getObjectVolatile(zw4Var, j);
        }
    }

    public boolean k() {
        return h() instanceof ke7;
    }

    public String toString() {
        return new r84(this, dt1.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1, (byte) 3) + '@' + dt1.a0(this);
    }
}
