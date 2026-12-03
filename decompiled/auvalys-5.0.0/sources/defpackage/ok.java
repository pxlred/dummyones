package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ok implements tu6, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long m0;
    public final View X;
    public boolean Z;
    public boolean j0;
    public long k0;
    public long l0;
    public final PriorityQueue Y = new PriorityQueue(11, new tg((byte) 1));
    public final Choreographer h0 = Choreographer.getInstance();
    public final nk i0 = new nk();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ok(View view) {
        float refreshRate;
        this.X = view;
        if (m0 == 0) {
            Display display = view.getDisplay();
            if (view.isInEditMode() || display == null) {
                refreshRate = 60.0f;
                m0 = (long) (1.0E9f / refreshRate);
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                }
                m0 = (long) (1.0E9f / refreshRate);
            }
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.j0 = true;
        }
    }

    @Override // defpackage.tu6
    public final void a(su6 su6Var) {
        this.Y.add(new vv6(1, su6Var));
        if (this.Z) {
            return;
        }
        this.Z = true;
        this.X.post(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.j0) {
            this.k0 = j;
            this.X.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.j0 = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.j0 = false;
        this.X.removeCallbacks(this);
        this.h0.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean zC;
        PriorityQueue priorityQueue = this.Y;
        if (!priorityQueue.isEmpty() && this.Z && this.j0) {
            View view = this.X;
            if (view.getWindowVisibility() == 0) {
                long jMax = Math.max(this.k0, TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime()));
                boolean z4 = true;
                if (System.nanoTime() - jMax <= 2 * m0) {
                    z = false;
                    z2 = false;
                } else if (this.l0 == jMax) {
                    jMax = System.nanoTime();
                    z2 = false;
                    z = true;
                } else {
                    this.l0 = jMax;
                    view.post(this);
                    z = false;
                    z2 = true;
                }
                long j = jMax + m0;
                nk nkVar = this.i0;
                nkVar.a = j;
                while (true) {
                    if (priorityQueue.isEmpty()) {
                        z4 = false;
                        break;
                    }
                    long jA = nkVar.a();
                    if (jA <= 0) {
                        break;
                    }
                    eh9.J0("compose:lazy:prefetch:available_time_nanos", jA);
                    if (z) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            Object objPeek = priorityQueue.peek();
                            objPeek.getClass();
                            zC = ((vv6) objPeek).b.c(nkVar);
                            if (!zC) {
                                priorityQueue.poll();
                            }
                            Trace.endSection();
                            z3 = false;
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        Object objPeek2 = priorityQueue.peek();
                        objPeek2.getClass();
                        boolean zC2 = ((vv6) objPeek2).b.c(nkVar);
                        if (!zC2) {
                            priorityQueue.poll();
                        }
                        z3 = z;
                        zC = zC2;
                    }
                    if (zC) {
                        break;
                    } else {
                        z = z3;
                    }
                }
                if (z2) {
                    return;
                }
                if (z4) {
                    this.h0.postFrameCallback(this);
                    return;
                } else {
                    this.Z = false;
                    return;
                }
            }
        }
        this.Z = false;
    }
}
