package defpackage;

import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xy8 {
    public final yy8 a;
    public final String b;
    public boolean c;
    public uy8 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public xy8(yy8 yy8Var, String str) {
        this.a = yy8Var;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = zn9.a;
        synchronized (this.a) {
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final boolean b() {
        uy8 uy8Var = this.d;
        if (uy8Var != null && uy8Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((uy8) arrayList.get(size)).b) {
                uy8 uy8Var2 = (uy8) arrayList.get(size);
                yy8 yy8Var = yy8.h;
                if (yy8.i.isLoggable(Level.FINE)) {
                    c0a.m(uy8Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(uy8 uy8Var, long j) {
        uy8Var.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (d(uy8Var, j, false)) {
                    this.a.c(this);
                }
            } else if (uy8Var.b) {
                yy8 yy8Var = yy8.h;
                if (yy8.i.isLoggable(Level.FINE)) {
                    c0a.m(uy8Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                yy8 yy8Var2 = yy8.h;
                if (yy8.i.isLoggable(Level.FINE)) {
                    c0a.m(uy8Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(uy8 uy8Var, long j, boolean z) {
        int size;
        int size2;
        int i;
        uy8Var.getClass();
        xy8 xy8Var = uy8Var.c;
        if (xy8Var != this) {
            if (xy8Var != null) {
                qi0.p("task is in multiple queues");
                return false;
            }
            uy8Var.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(uy8Var);
        if (iIndexOf == -1) {
            uy8Var.d = j2;
            yy8 yy8Var = yy8.h;
            if (yy8.i.isLoggable(Level.FINE)) {
                c0a.m(uy8Var, this, z ? "run again after ".concat(c0a.h(j2 - jNanoTime)) : "scheduled after ".concat(c0a.h(j2 - jNanoTime)));
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                if (((uy8) obj).d - jNanoTime > j) {
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, uy8Var);
            if (size2 != 0) {
                return true;
            }
        } else if (uy8Var.d <= j2) {
            yy8 yy8Var2 = yy8.h;
            if (yy8.i.isLoggable(Level.FINE)) {
                c0a.m(uy8Var, this, "already scheduled");
                return false;
            }
        } else {
            arrayList.remove(iIndexOf);
            uy8Var.d = j2;
            yy8 yy8Var3 = yy8.h;
            if (yy8.i.isLoggable(Level.FINE)) {
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                }
                size2++;
            }
            if (size2 == -1) {
            }
            arrayList.add(size2, uy8Var);
            if (size2 != 0) {
            }
        }
        return false;
    }

    public final void e() {
        byte[] bArr = zn9.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
