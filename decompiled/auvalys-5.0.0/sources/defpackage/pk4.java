package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pk4 implements tk4 {
    public ArrayList X;
    public ArrayList Y;
    public final boolean Z;
    public final AtomicInteger h0;
    public final tj0 i0 = sg0.T(new cj4(this));
    public qj0 j0;

    public pk4(ArrayList arrayList, boolean z, a32 a32Var) {
        this.X = arrayList;
        this.Y = new ArrayList(arrayList.size());
        this.Z = z;
        this.h0 = new AtomicInteger(arrayList.size());
        a(new og(this, (byte) 3), a32.a());
        if (this.X.isEmpty()) {
            this.j0.a(new ArrayList(this.Y));
            return;
        }
        for (int i = 0; i < this.X.size(); i++) {
            this.Y.add(null);
        }
        ArrayList arrayList2 = this.X;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            tk4 tk4Var = (tk4) arrayList2.get(i2);
            tk4Var.a(new ok4(this, i2, tk4Var), a32Var);
        }
    }

    @Override // defpackage.tk4
    public final void a(Runnable runnable, Executor executor) {
        this.i0.Y.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ArrayList arrayList = this.X;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((tk4) obj).cancel(z);
            }
        }
        return this.i0.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        ArrayList arrayList = this.X;
        if (arrayList != null && !isDone()) {
            int size = arrayList.size();
            int i = 0;
            loop0: while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tk4 tk4Var = (tk4) obj;
                while (!tk4Var.isDone()) {
                    try {
                        tk4Var.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.Z) {
                            break loop0;
                        }
                    }
                }
            }
        }
        return (List) this.i0.Y.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.i0.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.i0.Y.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.i0.Y.get(j, timeUnit);
    }
}
