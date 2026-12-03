package defpackage;

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ez1 implements zq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz1 b;

    public /* synthetic */ ez1(iz1 iz1Var, byte b) {
        this.a = b;
        this.b = iz1Var;
    }

    @Override // defpackage.zq9
    public final void run() {
        byte b = this.a;
        iz1 iz1Var = this.b;
        switch (b) {
            case 0:
                iz1Var.c();
                return;
            case 1:
                EGLDisplay eGLDisplay = iz1Var.e;
                z33 z33Var = iz1Var.c;
                boolean z = iz1Var.d;
                ArrayList arrayList = iz1Var.l;
                try {
                    try {
                        iz1Var.f.d();
                        ye7 ye7Var = iz1Var.v;
                        if (ye7Var != null) {
                            ye7Var.a();
                        }
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((g43) arrayList.get(i)).a();
                        }
                        iz1Var.k.a();
                    } catch (Exception e) {
                        r55.N("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z) {
                        try {
                            z33Var.P(eGLDisplay);
                            return;
                        } catch (k43 e2) {
                            r55.N("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z) {
                        try {
                            z33Var.P(eGLDisplay);
                        } catch (k43 e3) {
                            r55.N("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            case 2:
                xp2 xp2Var = iz1Var.k;
                ye7 ye7Var2 = iz1Var.v;
                String str = ao9.a;
                boolean z2 = ye7Var2.j == 0;
                ga9[] ga9VarArr = ye7Var2.i;
                long j = z2 ? -9223372036854775807L : ga9VarArr[0].b;
                ConcurrentLinkedQueue concurrentLinkedQueue = xp2Var.k;
                xp2Var.A = j;
                for (int i2 = 0; i2 < concurrentLinkedQueue.size(); i2++) {
                    xp2Var.u.l(((ga9) concurrentLinkedQueue.remove()).a);
                }
                if (ye7Var2.j == 0) {
                    return;
                }
                ga9 ga9Var = ga9VarArr[0];
                ye7Var2.c.k(ga9Var.a, ga9Var.b);
                if (ye7Var2.j > 1) {
                    ga9 ga9Var2 = ga9VarArr[1];
                    ye7Var2.c.k(ga9Var2.a, ga9Var2.b);
                    return;
                }
                return;
            default:
                int i3 = iz1.z;
                iz1Var.c();
                return;
        }
    }
}
