package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yy8 {
    public static final yy8 h = new yy8(new tc7(new xn9(u06.s(new StringBuilder(), zn9.g, " TaskRunner"), true)));
    public static final Logger i;
    public final tc7 a;
    public boolean c;
    public long d;
    public int b = 10000;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final og g = new og(this, 9);

    static {
        Logger logger = Logger.getLogger(yy8.class.getName());
        logger.getClass();
        i = logger;
    }

    public yy8(tc7 tc7Var) {
        this.a = tc7Var;
    }

    public final void a(uy8 uy8Var, long j) {
        byte[] bArr = zn9.a;
        xy8 xy8Var = uy8Var.c;
        xy8Var.getClass();
        if (xy8Var.d != uy8Var) {
            qi0.p("Check failed.");
            return;
        }
        boolean z = xy8Var.f;
        xy8Var.f = false;
        xy8Var.d = null;
        this.e.remove(xy8Var);
        if (j != -1 && !z && !xy8Var.c) {
            xy8Var.d(uy8Var, j, true);
        }
        if (xy8Var.e.isEmpty()) {
            return;
        }
        this.f.add(xy8Var);
    }

    public final uy8 b() {
        long j;
        uy8 uy8Var;
        boolean z;
        byte[] bArr = zn9.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i2 = 0;
            uy8 uy8Var2 = null;
            while (true) {
                if (i2 >= size) {
                    j = jNanoTime;
                    uy8Var = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                uy8 uy8Var3 = (uy8) ((xy8) obj).e.get(0);
                j = jNanoTime;
                uy8Var = null;
                long jMax = Math.max(0L, uy8Var3.d - j);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (uy8Var2 != null) {
                        z = true;
                        break;
                    }
                    uy8Var2 = uy8Var3;
                }
                jNanoTime = j;
            }
            ArrayList arrayList2 = this.e;
            if (uy8Var2 != null) {
                byte[] bArr2 = zn9.a;
                uy8Var2.d = -1L;
                xy8 xy8Var = uy8Var2.c;
                xy8Var.getClass();
                xy8Var.e.remove(uy8Var2);
                arrayList.remove(xy8Var);
                xy8Var.d = uy8Var2;
                arrayList2.add(xy8Var);
                if (z || (!this.c && !arrayList.isEmpty())) {
                    ((ThreadPoolExecutor) this.a.Y).execute(this.g);
                }
                return uy8Var2;
            }
            if (this.c) {
                if (jMin >= this.d - j) {
                    return uy8Var;
                }
                notify();
                return uy8Var;
            }
            this.c = true;
            this.d = j + jMin;
            try {
                try {
                    long j2 = jMin / 1000000;
                    long j3 = jMin - (1000000 * j2);
                    if (j2 > 0 || jMin > 0) {
                        wait(j2, (int) j3);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((xy8) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        xy8 xy8Var2 = (xy8) arrayList.get(size3);
                        xy8Var2.b();
                        if (xy8Var2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
            } finally {
                this.c = false;
            }
        }
    }

    public final void c(xy8 xy8Var) {
        xy8Var.getClass();
        byte[] bArr = zn9.a;
        if (xy8Var.d == null) {
            boolean zIsEmpty = xy8Var.e.isEmpty();
            ArrayList arrayList = this.f;
            if (zIsEmpty) {
                arrayList.remove(xy8Var);
            } else if (!arrayList.contains(xy8Var)) {
                arrayList.add(xy8Var);
            }
        }
        if (this.c) {
            notify();
        } else {
            ((ThreadPoolExecutor) this.a.Y).execute(this.g);
        }
    }

    public final xy8 d() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new xy8(this, u06.k(i2, "Q"));
    }

    public final void e(uy8 uy8Var) {
        byte[] bArr = zn9.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(uy8Var.a);
        try {
            long jA = uy8Var.a();
            synchronized (this) {
                a(uy8Var, jA);
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                a(uy8Var, -1L);
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }
}
