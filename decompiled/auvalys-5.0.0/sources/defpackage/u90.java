package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class u90 implements as1 {
    public final boolean X;
    public final ArrayList Y = new ArrayList(1);
    public int Z;
    public hs1 h0;

    public u90(boolean z) {
        this.X = z;
    }

    public final void a(int i) {
        boolean z;
        hs1 hs1Var = this.h0;
        String str = ao9.a;
        for (int i2 = 0; i2 < this.Z; i2++) {
            wu1 wu1Var = (wu1) this.Y.get(i2);
            boolean z2 = this.X;
            synchronized (wu1Var) {
                jd7 jd7Var = wu1.p;
                if (z2) {
                    byte b = hs1Var.i;
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    wu1Var.i += i;
                }
            }
        }
    }

    public final void b() {
        boolean z;
        hs1 hs1Var = this.h0;
        String str = ao9.a;
        for (int i = 0; i < this.Z; i++) {
            wu1 wu1Var = (wu1) this.Y.get(i);
            boolean z2 = this.X;
            synchronized (wu1Var) {
                try {
                    jd7 jd7Var = wu1.p;
                    if (z2) {
                        byte b = hs1Var.i;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        w02.L(wu1Var.g > 0);
                        wu1Var.d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i2 = (int) (jElapsedRealtime - wu1Var.h);
                        wu1Var.j += i2;
                        long j = wu1Var.k;
                        long j2 = wu1Var.i;
                        wu1Var.k = j + j2;
                        if (i2 > 0) {
                            wu1Var.f.a((j2 * 8000.0f) / i2, (int) Math.sqrt(j2));
                            if (wu1Var.j >= 2000 || wu1Var.k >= 524288) {
                                wu1Var.l = (long) wu1Var.f.e();
                            }
                            wu1Var.b(wu1Var.i, wu1Var.l, i2);
                            wu1Var.h = jElapsedRealtime;
                            wu1Var.i = 0L;
                        }
                        wu1Var.g--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.h0 = null;
    }

    public final void c() {
        for (int i = 0; i < this.Z; i++) {
            ((wu1) this.Y.get(i)).getClass();
        }
    }

    public final void d(hs1 hs1Var) {
        this.h0 = hs1Var;
        for (int i = 0; i < this.Z; i++) {
            wu1 wu1Var = (wu1) this.Y.get(i);
            boolean z = this.X;
            synchronized (wu1Var) {
                try {
                    jd7 jd7Var = wu1.p;
                    if (z) {
                        if (wu1Var.g == 0) {
                            wu1Var.d.getClass();
                            wu1Var.h = SystemClock.elapsedRealtime();
                        }
                        wu1Var.g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        ArrayList arrayList = this.Y;
        if (arrayList.contains(wu1Var)) {
            return;
        }
        arrayList.add(wu1Var);
        this.Z++;
    }
}
