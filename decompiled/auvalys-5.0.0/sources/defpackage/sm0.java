package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sm0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ sm0(ym0 ym0Var, xm0 xm0Var, km0 km0Var, int i) {
        this.X = (byte) 0;
        this.Z = ym0Var;
        this.h0 = km0Var;
        this.Y = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws SecurityException, IllegalArgumentException {
        Object obj;
        fr6 fr6Var;
        int i;
        Bitmap bitmapCreateBitmap;
        uy7 uy7Var;
        switch (this.X) {
            case 0:
                ((ym0) this.Z).d(xm0.c((km0) this.h0), this.Y);
                return;
            case 1:
                ((rd1) this.Z).a(this.Y, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.h0));
                return;
            case 2:
                jy2 jy2Var = (jy2) this.Z;
                int i2 = this.Y;
                je3 je3Var = (je3) this.h0;
                Process.setThreadPriority(9);
                try {
                    fr6Var = (fr6) je3Var.a();
                    jy2Var.o[i2] = fr6Var;
                    i = i2;
                } catch (Throwable th) {
                    try {
                        if (!jy2Var.m) {
                            Log.w("AuvalysPoster", "frame worker " + i2 + " failed", th);
                        }
                        synchronized (jy2Var.i) {
                            jy2Var.n = th;
                            jy2Var.i.notifyAll();
                            obj = jy2Var.i;
                            synchronized (obj) {
                                jy2Var.p[i2] = Integer.MAX_VALUE;
                            }
                        }
                    } catch (Throwable th2) {
                        synchronized (jy2Var.i) {
                            jy2Var.p[i2] = Integer.MAX_VALUE;
                            jy2Var.a();
                            throw th2;
                        }
                    }
                }
                while (!jy2Var.m && i < jy2Var.b) {
                    synchronized (jy2Var.i) {
                        while (!jy2Var.m && i > jy2Var.l + jy2Var.a + 1) {
                            jy2Var.i.wait();
                        }
                    }
                    if (jy2Var.m) {
                        obj = jy2Var.i;
                        synchronized (obj) {
                            jy2Var.p[i2] = Integer.MAX_VALUE;
                            jy2Var.a();
                            return;
                        }
                    }
                    synchronized (jy2Var.i) {
                        bitmapCreateBitmap = (Bitmap) n81.z0(jy2Var.k);
                    }
                    if (bitmapCreateBitmap == null) {
                        bitmapCreateBitmap = Bitmap.createBitmap(jy2Var.d, jy2Var.e, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                    }
                    long j = (i * 1000000) / jy2Var.c;
                    pr9 pr9Var = jy2Var.g;
                    tq9 tq9Var = null;
                    nr9 nr9VarA = pr9Var != null ? pr9Var.a(j) : null;
                    try {
                        wm5 wm5VarB = jy2Var.f.b(j / 1000.0d, 1.0f);
                        if (nr9VarA != null) {
                            h13 h13Var = jy2Var.h;
                            h13Var.getClass();
                            tq9Var = (tq9) h13Var.b(nr9VarA);
                        }
                        fr6Var.a(bitmapCreateBitmap, wm5VarB, tq9Var);
                        if (nr9VarA != null) {
                            pr9 pr9Var2 = jy2Var.g;
                            pr9Var2.getClass();
                            pr9Var2.d(nr9VarA);
                        }
                        synchronized (jy2Var.i) {
                            jy2Var.j.put(Integer.valueOf(i), bitmapCreateBitmap);
                            jy2Var.p[i2] = jy2Var.a + i;
                            jy2Var.i.notifyAll();
                        }
                        i += jy2Var.a;
                        jy2Var.a();
                    } finally {
                        if (nr9VarA != null) {
                            pr9 pr9Var3 = jy2Var.g;
                            pr9Var3.getClass();
                            pr9Var3.d(nr9VarA);
                        }
                    }
                }
                obj = jy2Var.i;
                synchronized (obj) {
                }
            case 3:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.Z;
                int i3 = this.Y;
                bl4 bl4Var = (bl4) this.h0;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    dl4 dl4Var = (dl4) it.next();
                    if (!dl4Var.d) {
                        if (i3 != -1) {
                            dl4Var.b.a(i3);
                        }
                        dl4Var.c = true;
                        bl4Var.b(dl4Var.a);
                    }
                }
                return;
            default:
                db5 db5Var = (db5) this.Z;
                tk4 tk4Var = (tk4) this.h0;
                int i4 = this.Y;
                try {
                    uy7Var = (uy7) tk4Var.get();
                    w02.F("SessionResult must not be null", uy7Var);
                } catch (InterruptedException e) {
                    e = e;
                    r55.q0("MCImplBase", "Session operation failed", e);
                    uy7Var = new uy7(-1);
                } catch (CancellationException e2) {
                    r55.q0("MCImplBase", "Session operation cancelled", e2);
                    uy7Var = new uy7(1);
                } catch (ExecutionException e3) {
                    e = e3;
                    r55.q0("MCImplBase", "Session operation failed", e);
                    uy7Var = new uy7(-1);
                }
                ph3 ph3Var = db5Var.D;
                if (ph3Var == null) {
                    return;
                }
                try {
                    ph3Var.a(db5Var.c, i4, uy7Var.b());
                    return;
                } catch (RemoteException unused) {
                    r55.p0("MCImplBase", "Error in sending");
                    return;
                }
        }
    }

    public /* synthetic */ sm0(db5 db5Var, tk4 tk4Var, int i) {
        this.X = (byte) 4;
        this.Z = db5Var;
        this.h0 = tk4Var;
        this.Y = i;
    }

    public /* synthetic */ sm0(Object obj, int i, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
        this.h0 = obj2;
    }
}
