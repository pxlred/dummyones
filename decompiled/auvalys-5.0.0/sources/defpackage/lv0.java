package defpackage;

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lv0 implements zq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lv0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.zq9
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((g43) ((eq) this.b).Y).e((h43) this.c);
                return;
            case 1:
                ((iz1) this.b).b((hz1) this.c, true);
                return;
            case 2:
                an2 an2Var = (an2) this.b;
                if (((tx1) this.c) != an2Var.i0) {
                    return;
                }
                an2Var.q0++;
                an2Var.q();
                return;
            case 3:
                xp2 xp2Var = (xp2) this.b;
                ct8 ct8Var = (ct8) this.c;
                if (xp2Var.o == null && !Objects.equals(xp2Var.z, ct8Var)) {
                    ct8 ct8Var2 = xp2Var.z;
                    if (ct8Var2 != null && (ct8Var == null || !ct8Var2.a.equals(ct8Var.a))) {
                        Executor executor = xp2Var.i;
                        EGLDisplay eGLDisplay = xp2Var.d;
                        if (xp2Var.B != null) {
                            try {
                                try {
                                    tx1 tx1Var = xp2Var.s;
                                    if (tx1Var != null) {
                                        tx1Var.a();
                                        xp2Var.s = null;
                                    }
                                    k75.K(eGLDisplay, xp2Var.e, xp2Var.f, 1, 1);
                                    k75.H(eGLDisplay, xp2Var.B);
                                } catch (k43 e) {
                                    executor.execute(new vp2(xp2Var, e, b));
                                } catch (vq9 e2) {
                                    executor.execute(new vp2((Object) xp2Var, (Object) e2, (byte) 2));
                                }
                                xp2Var.B = null;
                            } catch (Throwable th) {
                                xp2Var.B = null;
                                throw th;
                            }
                        }
                    }
                    ct8 ct8Var3 = xp2Var.z;
                    xp2Var.y = (ct8Var3 != null && ct8Var != null && ct8Var3.b == ct8Var.b && ct8Var3.c == ct8Var.c && ct8Var3.d == ct8Var.d) ? false : true;
                    xp2Var.z = ct8Var;
                    return;
                }
                return;
            case 4:
                cd9 cd9Var = (cd9) this.b;
                ga9 ga9Var = (ga9) this.c;
                ((g43) cd9Var.h0).d((z33) cd9Var.Z, ga9Var.a, ga9Var.b);
                return;
            case 5:
                i39 i39Var = (i39) this.b;
                h43 h43Var = (h43) this.c;
                ep5 ep5Var = i39Var.i0;
                ep5Var.getClass();
                int i = h43Var.a;
                k75.B();
                lp5 lp5Var = ep5Var.X;
                SparseArray sparseArray = lp5Var.k;
                String str = ao9.a;
                w02.L(sparseArray.indexOfKey(i) >= 0);
                jp5 jp5Var = (jp5) sparseArray.get(i);
                jp5Var.a.f(jp5Var.b);
                sparseArray.remove(i);
                lp5Var.c();
                return;
            default:
                ar9 ar9Var = (ar9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (ar9Var.e) {
                    ar9Var.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
