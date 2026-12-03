package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ev5 implements xr9 {
    public static ev5 j0;
    public int X;
    public boolean Y;
    public final Object Z;
    public Object h0;
    public Object i0;

    public ev5(Context context, byte b) {
        switch (b) {
            case 1:
                this.Z = context;
                this.X = -1;
                break;
            case 2:
                this.Z = context;
                this.h0 = new ju1((byte) 7);
                this.i0 = "default_channel_id";
                vr8 vr8Var = yw1.i;
                this.X = R.string.default_notification_channel_name;
                break;
            default:
                Executor executorL = l80.L();
                this.Z = executorL;
                this.h0 = new CopyOnWriteArrayList();
                this.i0 = new Object();
                this.X = 0;
                executorL.execute(new vl5((Object) this, (Object) context, (byte) 2));
                break;
        }
    }

    public static synchronized ev5 b(Context context) {
        ev5 ev5Var;
        ev5Var = j0;
        if (ev5Var == null) {
            ev5Var = new ev5(context, (byte) 0);
            j0 = ev5Var;
        }
        return ev5Var;
    }

    @Override // defpackage.xr9
    public void a() {
        if (this.Y) {
            return;
        }
        this.Y = true;
        jy2 jy2Var = (jy2) this.Z;
        synchronized (jy2Var.i) {
            jy2Var.m = true;
            jy2Var.i.notifyAll();
        }
        pr9 pr9Var = jy2Var.g;
        if (pr9Var != null) {
            pr9Var.r = true;
            synchronized (pr9Var.k) {
                pr9Var.k.notifyAll();
            }
        }
        ArrayList arrayList = jy2Var.q;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((Thread) obj).join(3000L);
            } catch (Throwable unused) {
            }
        }
        for (fr6 fr6Var : jy2Var.o) {
            if (fr6Var != null) {
                fr6Var.h();
            }
        }
        synchronized (jy2Var.i) {
            try {
                Collection collectionValues = jy2Var.j.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((Bitmap) it.next()).recycle();
                }
                jy2Var.j.clear();
                ArrayList arrayList2 = jy2Var.k;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ((Bitmap) obj2).recycle();
                }
                jy2Var.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        int i3 = this.X;
        fr6 fr6Var2 = (fr6) rt.K0(((jy2) this.Z).o);
        Log.i("AuvalysPoster", "video frames on " + i3 + " threads: " + (fr6Var2 != null ? fr6Var2.j() : ""));
        pr9 pr9Var2 = (pr9) ((ad7) this.i0).X;
        if (pr9Var2 != null) {
            int i4 = pr9Var2.A;
            int i5 = pr9Var2.B;
            double d = pr9Var2.A > 0 ? ((pr9Var2.C / pr9Var2.A) / 10000) / 100.0d : 0.0d;
            long j = pr9Var2.D / 1000000;
            StringBuilder sbU = u06.u("video frames read: ", i4, " (skipped ", i5, "), ");
            sbU.append(d);
            Log.i("AuvalysPoster", u06.r(sbU, " ms/frame to copy and prepare, waited ", j, " ms for the drawing"));
        }
        if (((fs6) this.h0).t > 0) {
            Log.i("AuvalysCutout", "video export with cut-out: matte read " + (((((fs6) this.h0).s / ((fs6) this.h0).t) / 10000) / 100.0d) + " ms/frame over " + ((fs6) this.h0).t + " frames, the person and its shadow are in glints+person");
        }
        pr9 pr9Var3 = (pr9) ((ad7) this.i0).X;
        if (pr9Var3 != null) {
            pr9Var3.e();
        }
        ((fs6) this.h0).l.b();
        Iterator it2 = ((fs6) this.h0).m.iterator();
        while (it2.hasNext()) {
            ((Bitmap) it2.next()).recycle();
        }
        ((fs6) this.h0).m = ge2.X;
    }

    public int c() {
        int i;
        synchronized (this.i0) {
            i = this.X;
        }
        return i;
    }

    public void d(int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.h0;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            dv5 dv5Var = (dv5) it.next();
            if (dv5Var.a.get() == null) {
                copyOnWriteArrayList.remove(dv5Var);
            }
        }
        synchronized (this.i0) {
            try {
                if (this.Y && this.X == i) {
                    return;
                }
                this.Y = true;
                this.X = i;
                Iterator it2 = ((CopyOnWriteArrayList) this.h0).iterator();
                while (it2.hasNext()) {
                    dv5 dv5Var2 = (dv5) it2.next();
                    dv5Var2.b.execute(new zm2((Object) dv5Var2, (byte) 11));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xr9
    public void o(Canvas canvas, float f) {
        Bitmap bitmap;
        canvas.getClass();
        jy2 jy2Var = (jy2) this.Z;
        int iB = v62.B(k75.m0((f * ((fs6) this.h0).e) / 1000.0f), 0, jy2Var.b - 1);
        synchronized (jy2Var.i) {
            try {
                if (iB > jy2Var.l) {
                    jy2Var.l = iB;
                }
                jy2Var.i.notifyAll();
                long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
                while (true) {
                    bitmap = (Bitmap) jy2Var.j.remove(Integer.valueOf(iB));
                    if (bitmap == null) {
                        Throwable th = jy2Var.n;
                        if (th != null) {
                            throw new IllegalStateException("frame drawing failed", th);
                        }
                        if (jy2Var.m || System.currentTimeMillis() >= jCurrentTimeMillis) {
                            break;
                        } else {
                            jy2Var.i.wait(200L);
                        }
                    }
                }
                throw new IllegalStateException(("frame " + iB + " not drawn").toString());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        jy2 jy2Var2 = (jy2) this.Z;
        synchronized (jy2Var2.i) {
            try {
                if (jy2Var2.k.size() < jy2Var2.a + 2) {
                    jy2Var2.k.add(bitmap);
                } else {
                    bitmap.recycle();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public ev5(jy2 jy2Var, fs6 fs6Var, int i, ad7 ad7Var) {
        this.Z = jy2Var;
        this.h0 = fs6Var;
        this.X = i;
        this.i0 = ad7Var;
    }
}
