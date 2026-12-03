package defpackage;

import android.os.Handler;
import android.os.Messenger;
import android.view.MotionEvent;
import java.util.logging.Level;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class og implements Runnable {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ og(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r1 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        defpackage.o32.E("SequentialExecutor", "Exception while executing runnable " + r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x003a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() {
        Runnable runnable;
        boolean z = false;
        boolean zInterrupted = false;
        while (true) {
            try {
                synchronized (((sx7) this.Y).X) {
                    if (z) {
                        runnable = (Runnable) ((sx7) this.Y).X.poll();
                        if (runnable != null) {
                        }
                    } else {
                        sx7 sx7Var = (sx7) this.Y;
                        if (sx7Var.h0 != 4) {
                            sx7Var.i0++;
                            sx7Var.h0 = 4;
                            z = true;
                            runnable = (Runnable) ((sx7) this.Y).X.poll();
                            if (runnable != null) {
                                ((sx7) this.Y).h0 = 1;
                            }
                        }
                    }
                }
                if (!zInterrupted) {
                    return;
                }
            } finally {
                if (zInterrupted) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x014c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int actionMasked;
        int i;
        Object obj;
        uy8 uy8VarB;
        long jNanoTime;
        switch (this.X) {
            case 0:
                rg rgVar = (rg) this.Y;
                rgVar.removeCallbacks(this);
                MotionEvent motionEvent = rgVar.s1;
                if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
                    return;
                }
                if (actionMasked == 2 || actionMasked == 7) {
                    i = 7;
                } else {
                    i = 9;
                    if (actionMasked != 8) {
                        if (actionMasked != 9) {
                            i = 2;
                        }
                    }
                }
                rgVar.H(motionEvent, i, rgVar.t1, false);
                return;
            case 1:
                ((tk4) this.Y).cancel(true);
                return;
            case 2:
                eq eqVar = (eq) this.Y;
                t83 t83Var = (t83) eqVar.h0;
                if (t83Var.X.getAndSet(null) != null) {
                    ((Handler) eqVar.Y).removeCallbacks(t83Var);
                    return;
                }
                return;
            case 3:
                pk4 pk4Var = (pk4) this.Y;
                pk4Var.Y = null;
                pk4Var.X = null;
                return;
            case 4:
                synchronized (((bq5) this.Y).a) {
                    obj = ((bq5) this.Y).f;
                    ((bq5) this.Y).f = bq5.k;
                }
                ((bq5) this.Y).i(obj);
                return;
            case 5:
                lz6 lz6Var = (lz6) this.Y;
                for (hn7 hn7Var : lz6Var.z0) {
                    hn7Var.q(true);
                    ba2 ba2Var = hn7Var.h;
                    if (ba2Var != null) {
                        ba2Var.c(hn7Var.e);
                        hn7Var.h = null;
                        hn7Var.g = null;
                    }
                }
                eq eqVar2 = lz6Var.r0;
                dn2 dn2Var = (dn2) eqVar2.Z;
                if (dn2Var != null) {
                    dn2Var.a();
                    eqVar2.Z = null;
                }
                eqVar2.h0 = null;
                return;
            case 6:
                q85 q85Var = (q85) this.Y;
                ot otVar = q85Var.g.i0;
                cj4 cj4Var = q85Var.e;
                cj4Var.getClass();
                otVar.remove(((Messenger) cj4Var.X).getBinder());
                return;
            case 7:
                ((Runnable) this.Y).run();
                return;
            case 8:
                try {
                    a();
                    return;
                } catch (Error e) {
                    synchronized (((sx7) this.Y).X) {
                        ((sx7) this.Y).h0 = 1;
                        throw e;
                    }
                }
        }
        while (true) {
            yy8 yy8Var = (yy8) this.Y;
            synchronized (yy8Var) {
                uy8VarB = yy8Var.b();
            }
            if (uy8VarB == null) {
                return;
            }
            xy8 xy8Var = uy8VarB.c;
            xy8Var.getClass();
            yy8 yy8Var2 = (yy8) this.Y;
            boolean zIsLoggable = yy8.i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                jNanoTime = System.nanoTime();
                c0a.m(uy8VarB, xy8Var, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                yy8Var2.e(uy8VarB);
                if (zIsLoggable) {
                    c0a.m(uy8VarB, xy8Var, "finished run in ".concat(c0a.h(System.nanoTime() - jNanoTime)));
                }
            } finally {
            }
        }
    }
}
