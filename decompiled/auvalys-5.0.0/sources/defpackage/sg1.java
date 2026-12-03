package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class sg1 {
    public static final /* synthetic */ long X;
    public static final /* synthetic */ long Y;
    public static final /* synthetic */ int Z = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = vt.a;
        X = unsafe.objectFieldOffset(sg1.class.getDeclaredField("_next$volatile"));
        Y = unsafe.objectFieldOffset(sg1.class.getDeclaredField("_prev$volatile"));
    }

    public sg1(qt7 qt7Var) {
        this._prev$volatile = qt7Var;
    }

    public final void a() {
        vt.a.putObjectVolatile(this, Y, (Object) null);
    }

    public final sg1 c() {
        Object objectVolatile = vt.a.getObjectVolatile(this, X);
        if (objectVolatile == oz.q) {
            return null;
        }
        return (sg1) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        sg1 sg1Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = vt.a;
            long j = Y;
            sg1 sg1Var2 = (sg1) unsafe2.getObjectVolatile(this, j);
            while (sg1Var2 != null && sg1Var2.d()) {
                sg1Var2 = (sg1) vt.a.getObjectVolatile(sg1Var2, j);
            }
            sg1 sg1VarC = c();
            sg1VarC.getClass();
            do {
                sg1Var = sg1VarC;
                if (!sg1Var.d()) {
                    break;
                } else {
                    sg1VarC = sg1Var.c();
                }
            } while (sg1VarC != null);
            while (true) {
                Object objectVolatile = vt.a.getObjectVolatile(sg1Var, j);
                sg1 sg1Var3 = ((sg1) objectVolatile) == null ? null : sg1Var2;
                do {
                    unsafe = vt.a;
                    if (unsafe.compareAndSwapObject(sg1Var, Y, objectVolatile, sg1Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(sg1Var, j) == objectVolatile);
            }
            if (sg1Var2 != null) {
                unsafe.putObjectVolatile(sg1Var2, X, sg1Var);
            }
            if (!sg1Var.d() || sg1Var.c() == null) {
                if (sg1Var2 == null || !sg1Var2.d()) {
                    return;
                }
            }
        }
    }
}
