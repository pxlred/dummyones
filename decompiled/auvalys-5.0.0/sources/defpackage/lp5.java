package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lp5 implements sr9 {
    public final Context a;
    public final v81 b;
    public final ka4 c;
    public final qi0 d;
    public final rr9 e;
    public final Executor f;
    public final SparseArray g;
    public final ScheduledExecutorService h;
    public final gz1 i;
    public final ArrayDeque j;
    public final SparseArray k;
    public final boolean l;
    public List m;
    public n69 n;
    public iz1 o;
    public zy1 p;
    public d68 q;
    public boolean r;
    public boolean s;
    public long t;
    public volatile boolean u;

    public lp5(qi0 qi0Var, v81 v81Var, cr9 cr9Var, rr9 rr9Var, Context context, Executor executor, boolean z) {
        w02.A(cr9Var instanceof gz1);
        this.a = context;
        this.b = v81Var;
        this.d = qi0Var;
        this.e = rr9Var;
        this.f = executor;
        this.l = z;
        this.t = -9223372036854775807L;
        this.g = new SparseArray();
        String str = ao9.a;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new pg1("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.h = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        ka4 ka4Var = new ka4((byte) 7);
        this.c = ka4Var;
        DefaultVideoFrameProcessor$Factory$Builder defaultVideoFrameProcessor$Factory$BuilderB = ((gz1) cr9Var).b();
        defaultVideoFrameProcessor$Factory$BuilderB.b = ka4Var;
        defaultVideoFrameProcessor$Factory$BuilderB.a = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.i = defaultVideoFrameProcessor$Factory$BuilderB.build();
        this.j = new ArrayDeque();
        this.k = new SparseArray();
        this.q = d68.c;
        xt2 xt2Var = fm3.Y;
        this.m = jd7.i0;
        this.n = n69.n0;
    }

    @Override // defpackage.sr9
    public final void a() throws InterruptedException {
        if (this.s) {
            return;
        }
        byte b = 0;
        for (int i = 0; i < this.g.size(); i++) {
            SparseArray sparseArray = this.g;
            ((iz1) ((er9) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        zy1 zy1Var = this.p;
        if (zy1Var != null) {
            synchronized (zy1Var) {
                try {
                    zy1Var.e.e(new uy1(zy1Var, b));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.p = null;
        }
        iz1 iz1Var = this.o;
        if (iz1Var != null) {
            iz1Var.i();
            this.o = null;
        }
        this.h.submit(new zm2((Object) this, (byte) 9));
        this.h.shutdown();
        try {
            this.h.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            r55.M("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.s = true;
    }

    public final er9 b(int i) {
        String str = ao9.a;
        SparseArray sparseArray = this.g;
        w02.L(sparseArray.indexOfKey(i) >= 0);
        return (er9) sparseArray.get(i);
    }

    public final void c() {
        boolean z;
        ga9 ga9Var = (ga9) this.j.peek();
        if (ga9Var == null) {
            return;
        }
        iz1 iz1Var = this.o;
        iz1Var.getClass();
        h43 h43Var = ga9Var.a;
        int i = h43Var.c;
        int i2 = h43Var.d;
        d68 d68Var = this.q;
        if (i != d68Var.a || i2 != d68Var.b) {
            ix2 ix2Var = new ix2();
            ix2Var.D = this.b;
            ix2Var.u = i;
            ix2Var.v = i2;
            iz1Var.h(3, 0L, new jx2(ix2Var), this.m);
            this.q = new d68(i, i2);
        }
        int i3 = ga9Var.a.a;
        long j = ga9Var.b;
        w02.L(!iz1Var.x);
        ug1 ug1Var = iz1Var.m;
        synchronized (ug1Var) {
            z = ug1Var.b;
        }
        if (!z || iz1Var.y) {
            return;
        }
        g89 g89Var = (g89) iz1Var.f.j;
        g89Var.getClass();
        g89Var.f(i3, j);
        this.j.remove();
        if (this.r && this.j.isEmpty()) {
            iz1Var.k();
        }
    }

    @Override // defpackage.sr9
    public final void d() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sr9
    public final void e() throws vq9 {
        Object[] objArr = 0;
        byte b = 1;
        w02.L(this.g.size() == 0 && this.p == null && this.o == null && !this.s);
        iz1 iz1VarC = this.i.c(this.a, this.d, this.b, this.l, z22.X, new ip5(this, objArr == true ? 1 : 0));
        this.o = iz1VarC;
        ep5 ep5Var = new ep5(this);
        SparseArray sparseArray = (SparseArray) iz1VarC.f.h;
        w02.L(sparseArray.indexOfKey(3) >= 0);
        ((fr3) sparseArray.get(3)).a.m(ep5Var);
        zy1 zy1Var = new zy1(this.a, this.c, this.h, new ip5(this, b), new ep5(this));
        this.p = zy1Var;
        zy1Var.k = this.n;
    }

    @Override // defpackage.sr9
    public final boolean f(int i) {
        return ((iz1) b(i)).g();
    }

    @Override // defpackage.sr9
    public final void flush() throws ExecutionException, InterruptedException, TimeoutException {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.g;
            if (i >= sparseArray.size()) {
                return;
            }
            ((iz1) ((er9) sparseArray.get(sparseArray.keyAt(i)))).e();
            i++;
        }
    }

    @Override // defpackage.sr9
    public final int g(int i) {
        g89 g89Var = (g89) ((iz1) b(i)).f.j;
        if (g89Var != null) {
            return g89Var.d();
        }
        return 0;
    }

    @Override // defpackage.sr9
    public final void h(n69 n69Var) {
        this.n = n69Var;
        zy1 zy1Var = this.p;
        if (zy1Var != null) {
            zy1Var.k = n69Var;
        }
    }

    @Override // defpackage.sr9
    public final void i(List list) {
        this.m = list;
    }

    @Override // defpackage.sr9
    public final void j(int i) {
        SparseArray sparseArray = this.g;
        String str = ao9.a;
        w02.L(!(sparseArray.indexOfKey(i) >= 0));
        zy1 zy1Var = this.p;
        zy1Var.getClass();
        synchronized (zy1Var) {
            w02.L(!ao9.j(zy1Var.f, i));
            zy1Var.f.put(i, new yy1());
            if (zy1Var.o == -1) {
                zy1Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder defaultVideoFrameProcessor$Factory$BuilderB = this.i.b();
        defaultVideoFrameProcessor$Factory$BuilderB.c = new rv1((Object) this, i, (byte) 6);
        defaultVideoFrameProcessor$Factory$BuilderB.d = (byte) 2;
        this.g.put(i, defaultVideoFrameProcessor$Factory$BuilderB.build().c(this.a, qi0.Z, this.b, true, this.f, new jd1((Object) this, i, (byte) 5)));
    }

    @Override // defpackage.sr9
    public final Surface k(int i) {
        SparseArray sparseArray = (SparseArray) ((iz1) b(i)).f.h;
        String str = ao9.a;
        w02.L(sparseArray.indexOfKey(1) >= 0);
        return ((fr3) sparseArray.get(1)).a.c();
    }

    @Override // defpackage.sr9
    public final void l(long j) {
        iz1 iz1Var = this.o;
        iz1Var.getClass();
        w02.K("Calling this method is not allowed when renderFramesAutomatically is enabled", !iz1Var.j);
        iz1Var.g.g(new vy1((byte) 1, j, iz1Var));
    }

    @Override // defpackage.sr9
    public final void m(int i, int i2, jx2 jx2Var, List list, long j) {
        ((iz1) b(i)).h(i2, j, jx2Var, list);
    }

    @Override // defpackage.sr9
    public final boolean n(int i, Bitmap bitmap, mi1 mi1Var) {
        return ((iz1) b(i)).f(bitmap, mi1Var);
    }

    @Override // defpackage.sr9
    public final boolean o() {
        return this.u;
    }

    @Override // defpackage.sr9
    public final void p(ct8 ct8Var) throws ExecutionException, TimeoutException {
        iz1 iz1Var = this.o;
        iz1Var.getClass();
        iz1Var.j(ct8Var);
    }

    @Override // defpackage.sr9
    public final void q(int i) {
        ((iz1) b(i)).k();
    }
}
