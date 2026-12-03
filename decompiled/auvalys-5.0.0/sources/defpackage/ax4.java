package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ax4 {
    public static final /* synthetic */ long a = vt.a.objectFieldOffset(ax4.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new cx4(8, false);

    public final boolean a(Runnable runnable) {
        ax4 ax4Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = a;
            cx4 cx4Var = (cx4) unsafe.getObjectVolatile(this, j);
            int iA = cx4Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                cx4 cx4VarC = cx4Var.c();
                while (true) {
                    Unsafe unsafe2 = vt.a;
                    ax4Var = this;
                    if (!unsafe2.compareAndSwapObject(ax4Var, a, cx4Var, cx4VarC) && unsafe2.getObjectVolatile(ax4Var, j) == cx4Var) {
                        this = ax4Var;
                    }
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                ax4Var = this;
            }
            this = ax4Var;
        }
    }

    public final void b() {
        ax4 ax4Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = a;
            cx4 cx4Var = (cx4) unsafe.getObjectVolatile(this, j);
            if (cx4Var.b()) {
                return;
            }
            cx4 cx4VarC = cx4Var.c();
            while (true) {
                ax4Var = this;
                if (!vt.a.compareAndSwapObject(ax4Var, a, cx4Var, cx4VarC) && vt.a.getObjectVolatile(ax4Var, j) == cx4Var) {
                    this = ax4Var;
                }
            }
            this = ax4Var;
        }
    }

    public final int c() {
        cx4 cx4Var = (cx4) vt.a.getObjectVolatile(this, a);
        cx4Var.getClass();
        long longVolatile = vt.a.getLongVolatile(cx4Var, cx4.g);
        return 1073741823 & (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile)));
    }

    public final Object d() {
        ax4 ax4Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = a;
            cx4 cx4Var = (cx4) unsafe.getObjectVolatile(this, j);
            Object objD = cx4Var.d();
            if (objD != cx4.e) {
                return objD;
            }
            cx4 cx4VarC = cx4Var.c();
            while (true) {
                ax4Var = this;
                if (!vt.a.compareAndSwapObject(ax4Var, a, cx4Var, cx4VarC) && vt.a.getObjectVolatile(ax4Var, j) == cx4Var) {
                    this = ax4Var;
                }
            }
            this = ax4Var;
        }
    }
}
