package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class id2 {
    public static final long[] e = new long[0];
    public long a;
    public final Object b;
    public Object c;
    public Object d;

    public id2(tx7 tx7Var, bm0 bm0Var) {
        tx7Var.getClass();
        this.b = tx7Var;
        this.c = bm0Var;
        int iF = tx7Var.f();
        if (iF <= 64) {
            this.a = iF != 64 ? (-1) << iF : 0L;
            this.d = e;
            return;
        }
        this.a = 0L;
        int i = (iF - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iF & 63) != 0) {
            jArr[i - 1] = (-1) << iF;
        }
        this.d = jArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0031 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(ra raVar, e77 e77Var, ArrayList arrayList, boolean z) {
        Iterator it = ((ConcurrentLinkedQueue) this.d).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            i77 i77Var = (i77) it.next();
            i77Var.getClass();
            synchronized (i77Var) {
                if (z) {
                    try {
                        if (!(i77Var.g != null)) {
                            continue;
                        } else if (!i77Var.h(raVar, arrayList)) {
                            e77Var.a(i77Var);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (!i77Var.h(raVar, arrayList)) {
                }
            }
        }
    }

    public int b(i77 i77Var, long j) {
        byte[] bArr = zn9.a;
        ArrayList arrayList = i77Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + i77Var.b.a.h + " was leaked. Did you forget to close a response body?";
                ce6 ce6Var = ce6.a;
                ce6.a.j(str, ((c77) reference).a);
                arrayList.remove(i);
                i77Var.j = true;
                if (arrayList.isEmpty()) {
                    i77Var.q = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public /* synthetic */ id2(long j, h13 h13Var, h23 h23Var, String str) {
        this.a = j;
        this.b = h13Var;
        this.c = h23Var;
        this.d = str;
    }

    public id2(yy8 yy8Var) {
        yy8Var.getClass();
        TimeUnit.MINUTES.getClass();
        this.a = 300000000000L;
        this.b = yy8Var.d();
        this.c = new cg3(this, u06.s(new StringBuilder(), zn9.g, " ConnectionPool"));
        this.d = new ConcurrentLinkedQueue();
    }

    public id2(long j, dp5 dp5Var) {
        this.a = j;
        this.b = dp5Var;
        String str = ao9.a;
        this.c = Executors.newSingleThreadScheduledExecutor(new pg1("WatchdogTimer", (byte) 2));
    }

    public id2(af2 af2Var) {
        this.b = af2Var;
    }
}
