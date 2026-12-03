package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ak8 implements Runnable {
    public static final Object l0 = new Object();
    public final Executor X;
    public final nx5 Y;
    public final AtomicReference h0;
    public final AtomicBoolean Z = new AtomicBoolean(true);
    public Object i0 = l0;
    public int j0 = -1;
    public boolean k0 = false;

    public ak8(AtomicReference atomicReference, Executor executor, nx5 nx5Var) {
        this.h0 = atomicReference;
        this.X = executor;
        this.Y = nx5Var;
    }

    public final void a(int i) {
        synchronized (this) {
            try {
                if (this.Z.get()) {
                    if (i <= this.j0) {
                        return;
                    }
                    this.j0 = i;
                    if (this.k0) {
                        return;
                    }
                    this.k0 = true;
                    try {
                        this.X.execute(this);
                    } catch (Throwable unused) {
                        synchronized (this) {
                            this.k0 = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.Z.get()) {
                    this.k0 = false;
                    return;
                }
                Object obj = this.h0.get();
                int i = this.j0;
                while (true) {
                    if (!Objects.equals(this.i0, obj)) {
                        this.i0 = obj;
                        boolean z = obj instanceof y30;
                        nx5 nx5Var = this.Y;
                        if (z) {
                            nx5Var.onError(null);
                        } else {
                            nx5Var.m(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i == this.j0 || !this.Z.get()) {
                                break;
                            }
                            obj = this.h0.get();
                            i = this.j0;
                        } finally {
                        }
                    }
                }
                this.k0 = false;
            } finally {
            }
        }
    }
}
