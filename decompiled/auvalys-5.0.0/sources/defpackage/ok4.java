package defpackage;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ok4 implements Runnable {
    public final /* synthetic */ int X;
    public final /* synthetic */ tk4 Y;
    public final /* synthetic */ pk4 Z;

    public ok4(pk4 pk4Var, int i, tk4 tk4Var) {
        this.Z = pk4Var;
        this.X = i;
        this.Y = tk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qj0 qj0Var;
        ArrayList arrayList;
        int i = this.X;
        tk4 tk4Var = this.Y;
        pk4 pk4Var = this.Z;
        boolean z = pk4Var.Z;
        AtomicInteger atomicInteger = pk4Var.h0;
        ArrayList arrayList2 = pk4Var.Y;
        if (pk4Var.isDone() || arrayList2 == null) {
            d6.w("Future was done before all dependencies completed", z);
            return;
        }
        try {
            try {
                try {
                    d6.w("Tried to set value from future which is not done", tk4Var.isDone());
                    arrayList2.set(i, r55.T(tk4Var));
                    int iDecrementAndGet = atomicInteger.decrementAndGet();
                    d6.w("Less than 0 remaining futures", iDecrementAndGet >= 0);
                    if (iDecrementAndGet == 0) {
                        ArrayList arrayList3 = pk4Var.Y;
                        if (arrayList3 != null) {
                            pk4Var.j0.a(new ArrayList(arrayList3));
                        } else {
                            d6.w(null, pk4Var.isDone());
                        }
                    }
                } catch (RuntimeException e) {
                    if (z) {
                        pk4Var.j0.c(e);
                    }
                    int iDecrementAndGet2 = atomicInteger.decrementAndGet();
                    d6.w("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
                    if (iDecrementAndGet2 == 0) {
                        ArrayList arrayList4 = pk4Var.Y;
                        if (arrayList4 != null) {
                            qj0Var = pk4Var.j0;
                            arrayList = new ArrayList(arrayList4);
                            qj0Var.a(arrayList);
                            return;
                        }
                        d6.w(null, pk4Var.isDone());
                    }
                } catch (ExecutionException e2) {
                    if (z) {
                        pk4Var.j0.c(e2.getCause());
                    }
                    int iDecrementAndGet3 = atomicInteger.decrementAndGet();
                    d6.w("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
                    if (iDecrementAndGet3 == 0) {
                        ArrayList arrayList5 = pk4Var.Y;
                        if (arrayList5 != null) {
                            qj0Var = pk4Var.j0;
                            arrayList = new ArrayList(arrayList5);
                            qj0Var.a(arrayList);
                            return;
                        }
                        d6.w(null, pk4Var.isDone());
                    }
                }
            } catch (Error e3) {
                pk4Var.j0.c(e3);
                int iDecrementAndGet4 = atomicInteger.decrementAndGet();
                d6.w("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
                if (iDecrementAndGet4 == 0) {
                    ArrayList arrayList6 = pk4Var.Y;
                    if (arrayList6 != null) {
                        qj0Var = pk4Var.j0;
                        arrayList = new ArrayList(arrayList6);
                        qj0Var.a(arrayList);
                        return;
                    }
                    d6.w(null, pk4Var.isDone());
                }
            } catch (CancellationException unused) {
                if (z) {
                    pk4Var.cancel(false);
                }
                int iDecrementAndGet5 = atomicInteger.decrementAndGet();
                d6.w("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
                if (iDecrementAndGet5 == 0) {
                    ArrayList arrayList7 = pk4Var.Y;
                    if (arrayList7 != null) {
                        qj0Var = pk4Var.j0;
                        arrayList = new ArrayList(arrayList7);
                        qj0Var.a(arrayList);
                        return;
                    }
                    d6.w(null, pk4Var.isDone());
                }
            }
        } catch (Throwable th) {
            int iDecrementAndGet6 = atomicInteger.decrementAndGet();
            d6.w("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
            if (iDecrementAndGet6 == 0) {
                ArrayList arrayList8 = pk4Var.Y;
                if (arrayList8 != null) {
                    pk4Var.j0.a(new ArrayList(arrayList8));
                } else {
                    d6.w(null, pk4Var.isDone());
                }
            }
            throw th;
        }
    }
}
