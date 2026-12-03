package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n1 extends s38 {
    public static final long A;
    public static final long B;
    public static final long C;
    public static final Unsafe x;
    public static final long y;
    public static final long z;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new m1((byte) 0));
            }
            try {
                z = unsafe.objectFieldOffset(p1.class.getDeclaredField("Z"));
                y = unsafe.objectFieldOffset(p1.class.getDeclaredField("Y"));
                A = unsafe.objectFieldOffset(p1.class.getDeclaredField("X"));
                B = unsafe.objectFieldOffset(o1.class.getDeclaredField("a"));
                C = unsafe.objectFieldOffset(o1.class.getDeclaredField("b"));
                x = unsafe;
            } catch (NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        } catch (PrivilegedActionException e2) {
            df5.p("Could not initialize intrinsics", e2.getCause());
        }
    }

    @Override // defpackage.s38
    public final g1 E0(p1 p1Var) {
        g1 g1Var;
        g1 g1Var2 = g1.d;
        do {
            g1Var = p1Var.Y;
            if (g1Var2 == g1Var) {
                break;
            }
        } while (!s0(p1Var, g1Var, g1Var2));
        return g1Var;
    }

    @Override // defpackage.s38
    public final o1 F0(p1 p1Var) {
        o1 o1Var;
        o1 o1Var2 = o1.c;
        do {
            o1Var = p1Var.Z;
            if (o1Var2 == o1Var) {
                break;
            }
        } while (!u0(p1Var, o1Var, o1Var2));
        return o1Var;
    }

    @Override // defpackage.s38
    public final void R0(o1 o1Var, o1 o1Var2) {
        x.putObject(o1Var, C, o1Var2);
    }

    @Override // defpackage.s38
    public final void S0(o1 o1Var, Thread thread) {
        x.putObject(o1Var, B, thread);
    }

    @Override // defpackage.s38
    public final boolean s0(p1 p1Var, g1 g1Var, g1 g1Var2) {
        while (true) {
            Unsafe unsafe = x;
            long j = y;
            p1 p1Var2 = p1Var;
            g1 g1Var3 = g1Var;
            g1 g1Var4 = g1Var2;
            if (unsafe.compareAndSwapObject(p1Var2, j, g1Var3, g1Var4)) {
                return true;
            }
            if (unsafe.getObject(p1Var2, j) != g1Var3) {
                return false;
            }
            p1Var = p1Var2;
            g1Var = g1Var3;
            g1Var2 = g1Var4;
        }
    }

    @Override // defpackage.s38
    public final boolean t0(p1 p1Var, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = x;
            long j = A;
            p1 p1Var2 = p1Var;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(p1Var2, j, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(p1Var2, j) != obj3) {
                return false;
            }
            p1Var = p1Var2;
            obj = obj3;
            obj2 = obj4;
        }
    }

    @Override // defpackage.s38
    public final boolean u0(p1 p1Var, o1 o1Var, o1 o1Var2) {
        while (true) {
            Unsafe unsafe = x;
            long j = z;
            p1 p1Var2 = p1Var;
            o1 o1Var3 = o1Var;
            o1 o1Var4 = o1Var2;
            if (unsafe.compareAndSwapObject(p1Var2, j, o1Var3, o1Var4)) {
                return true;
            }
            if (unsafe.getObject(p1Var2, j) != o1Var3) {
                return false;
            }
            p1Var = p1Var2;
            o1Var = o1Var3;
            o1Var2 = o1Var4;
        }
    }
}
