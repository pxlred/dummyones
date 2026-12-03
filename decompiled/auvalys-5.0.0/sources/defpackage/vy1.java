package defpackage;

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vy1 implements zq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vy1(byte b, long j, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // defpackage.zq9
    public final void run() {
        switch (this.a) {
            case 0:
                zy1 zy1Var = (zy1) this.c;
                long j = this.b;
                synchronized (zy1Var) {
                    while (zy1Var.h.d() < zy1Var.h.c && zy1Var.i.c() <= j) {
                        try {
                            h89 h89Var = zy1Var.h;
                            ArrayDeque arrayDeque = h89Var.b;
                            w02.L(!arrayDeque.isEmpty());
                            h89Var.a.add((h43) arrayDeque.remove());
                            zy1Var.i.f();
                            long jF = zy1Var.j.f();
                            if (jF != -1) {
                                GLES30.glDeleteSync(jF);
                            }
                            k75.r();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    zy1Var.b();
                }
                return;
            case 1:
                iz1 iz1Var = (iz1) this.c;
                long j2 = this.b;
                xp2 xp2Var = iz1Var.k;
                z33 z33Var = iz1Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = xp2Var.k;
                xp2Var.h.h();
                if (xp2Var.o != null) {
                    return;
                }
                w02.L(!xp2Var.p);
                if (concurrentLinkedQueue.isEmpty()) {
                    return;
                }
                ga9 ga9Var = (ga9) concurrentLinkedQueue.remove();
                xp2Var.j(z33Var, ga9Var.a, ga9Var.b, j2);
                if (concurrentLinkedQueue.isEmpty() && xp2Var.t) {
                    r81 r81Var = xp2Var.w;
                    r81Var.getClass();
                    r81Var.F();
                    xp2Var.t = false;
                    return;
                }
                return;
            default:
                xp2 xp2Var2 = (xp2) this.c;
                long j3 = this.b;
                xc2 xc2Var = xp2Var2.m;
                h89 h89Var2 = xp2Var2.l;
                w02.L(xp2Var2.o != null);
                while (h89Var2.d() < h89Var2.c && xc2Var.c() <= j3) {
                    ArrayDeque arrayDeque2 = h89Var2.b;
                    w02.L(!arrayDeque2.isEmpty());
                    h89Var2.a.add((h43) arrayDeque2.remove());
                    xc2Var.f();
                    long jF2 = xp2Var2.n.f();
                    if (jF2 != -1) {
                        GLES30.glDeleteSync(jF2);
                    }
                    k75.r();
                    xp2Var2.u.j();
                }
                return;
        }
    }
}
