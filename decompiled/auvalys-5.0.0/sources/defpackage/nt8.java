package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nt8 {
    public final Object a = new Object();
    public final Size b;
    public final sb2 c;
    public final ep0 d;
    public final boolean e;
    public final tj0 f;
    public final qj0 g;
    public final tj0 h;
    public final qj0 i;
    public final qj0 j;
    public final ul3 k;
    public d40 l;
    public tc m;
    public Executor n;

    static {
        Range range = z30.h;
    }

    public nt8(Size size, ep0 ep0Var, boolean z, sb2 sb2Var, vs8 vs8Var) {
        this.b = size;
        this.d = ep0Var;
        this.e = z;
        d6.q("SurfaceRequest's DynamicRange must always be fully specified.", sb2Var.b());
        this.c = sb2Var;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference(null);
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        qj0Var.a = wl1.class;
        try {
            atomicReference.set(qj0Var);
            qj0Var.a = str.concat("-cancellation");
        } catch (Exception e) {
            tj0Var.b(e);
        }
        qj0 qj0Var2 = (qj0) atomicReference.get();
        qj0Var2.getClass();
        this.j = qj0Var2;
        AtomicReference atomicReference2 = new AtomicReference(null);
        qj0 qj0Var3 = new qj0();
        qj0Var3.c = new zf7();
        tj0 tj0Var2 = new tj0(qj0Var3);
        qj0Var3.b = tj0Var2;
        qj0Var3.a = wl1.class;
        try {
            atomicReference2.set(qj0Var3);
            qj0Var3.a = str.concat("-status");
        } catch (Exception e2) {
            tj0Var2.b(e2);
        }
        this.h = tj0Var2;
        ya4 ya4Var = new ya4(qj0Var2, tj0Var);
        byte b = 0;
        tj0Var2.a(new n23(tj0Var2, ya4Var, b), a32.a());
        qj0 qj0Var4 = (qj0) atomicReference2.get();
        qj0Var4.getClass();
        AtomicReference atomicReference3 = new AtomicReference(null);
        qj0 qj0Var5 = new qj0();
        qj0Var5.c = new zf7();
        tj0 tj0Var3 = new tj0(qj0Var5);
        qj0Var5.b = tj0Var3;
        qj0Var5.a = wl1.class;
        try {
            atomicReference3.set(qj0Var5);
            qj0Var5.a = str.concat("-Surface");
        } catch (Exception e3) {
            tj0Var3.b(e3);
        }
        this.f = tj0Var3;
        qj0 qj0Var6 = (qj0) atomicReference3.get();
        qj0Var6.getClass();
        this.g = qj0Var6;
        ul3 ul3Var = new ul3(this, size);
        this.k = ul3Var;
        tk4 tk4VarC0 = r55.c0(ul3Var.e);
        tj0Var3.a(new n23(tj0Var3, new z44(tk4VarC0, qj0Var4, str, (byte) 20), b), a32.a());
        tk4VarC0.a(new wx1(this, (byte) 1), a32.a());
        a32 a32VarA = a32.a();
        AtomicReference atomicReference4 = new AtomicReference(null);
        tj0 tj0VarT = sg0.T(new nv5(this, atomicReference4, (byte) 5));
        tj0VarT.a(new n23(tj0VarT, new tc7((Object) vs8Var, (byte) 16), b), a32VarA);
        qj0 qj0Var7 = (qj0) atomicReference4.get();
        qj0Var7.getClass();
        this.i = qj0Var7;
    }

    public final void a(final Surface surface, Executor executor, final vi1 vi1Var) {
        final byte b = 0;
        if (!surface.isValid()) {
            executor.execute(new Runnable() { // from class: lt8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    Surface surface2 = surface;
                    vi1 vi1Var2 = vi1Var;
                    switch (b2) {
                        case 0:
                            vi1Var2.accept(new c40(2, surface2));
                            break;
                        case 1:
                            vi1Var2.accept(new c40(3, surface2));
                            break;
                        default:
                            vi1Var2.accept(new c40(4, surface2));
                            break;
                    }
                }
            });
            return;
        }
        if (!this.g.a(surface)) {
            tj0 tj0Var = this.f;
            if (!tj0Var.isCancelled()) {
                d6.w(null, tj0Var.Y.isDone());
                try {
                    tj0Var.get();
                    final byte b2 = 1;
                    executor.execute(new Runnable() { // from class: lt8
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            Surface surface2 = surface;
                            vi1 vi1Var2 = vi1Var;
                            switch (b22) {
                                case 0:
                                    vi1Var2.accept(new c40(2, surface2));
                                    break;
                                case 1:
                                    vi1Var2.accept(new c40(3, surface2));
                                    break;
                                default:
                                    vi1Var2.accept(new c40(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final byte b3 = 2;
                    executor.execute(new Runnable() { // from class: lt8
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            Surface surface2 = surface;
                            vi1 vi1Var2 = vi1Var;
                            switch (b22) {
                                case 0:
                                    vi1Var2.accept(new c40(2, surface2));
                                    break;
                                case 1:
                                    vi1Var2.accept(new c40(3, surface2));
                                    break;
                                default:
                                    vi1Var2.accept(new c40(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        ka4 ka4Var = new ka4(vi1Var, surface, (byte) 22);
        tj0 tj0Var2 = this.h;
        tj0Var2.a(new n23(tj0Var2, ka4Var, b), executor);
    }

    public final void b(Executor executor, tc tcVar) {
        d40 d40Var;
        synchronized (this.a) {
            this.m = tcVar;
            this.n = executor;
            d40Var = this.l;
        }
        if (d40Var != null) {
            executor.execute(new kt8(tcVar, d40Var, (byte) 1));
        }
    }

    public final void c() {
        this.g.c(new m00("Surface request will not complete."));
    }
}
