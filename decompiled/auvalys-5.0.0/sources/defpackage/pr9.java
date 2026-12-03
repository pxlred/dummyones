package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pr9 {
    public volatile int A;
    public volatile int B;
    public volatile long C;
    public volatile long D;
    public final Context a;
    public final Uri b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final List i;
    public final gk5 j;
    public boolean m;
    public Throwable n;
    public int p;
    public volatile boolean r;
    public HandlerThread u;
    public Handler v;
    public zd9 w;
    public final ExecutorService x;
    public final dm5 y;
    public final File z;
    public final Object k = new Object();
    public final TreeMap l = new TreeMap();
    public long o = Long.MIN_VALUE;
    public long q = Long.MIN_VALUE;
    public final ArrayList s = new ArrayList();
    public final ConcurrentLinkedQueue t = new ConcurrentLinkedQueue();

    public pr9(Context context, Uri uri, long j, long j2, int i, int i2, int i3, int i4, List list, gk5 gk5Var) {
        this.a = context;
        this.b = uri;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = list;
        this.j = gk5Var;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new qz0((byte) 7));
        this.x = executorServiceNewSingleThreadExecutor;
        this.y = m52.I(executorServiceNewSingleThreadExecutor);
        this.z = new File(context.getCacheDir(), fo0.p(System.nanoTime(), "poster-video-read-", ".tmp"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        r12 = r11.l.floorEntry(java.lang.Long.valueOf((500000 / r11.g) + r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0093, code lost:
    
        if (r12 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
    
        r12 = (defpackage.nr9) r12.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        if (r12 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009d, code lost:
    
        r11 = r11.l.firstEntry();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
    
        if (r11 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a5, code lost:
    
        r11 = (defpackage.nr9) r11.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ab, code lost:
    
        r12 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00af, code lost:
    
        if (r12 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
    
        r12.c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c0, code lost:
    
        throw new java.lang.IllegalStateException("the video has no frames");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nr9 a(long j) {
        nr9 nr9Var;
        long j2 = 500000 / this.g;
        synchronized (this.k) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
                while (true) {
                    Throwable th = this.n;
                    if (th != null) {
                        throw new IllegalStateException("video frames failed", th);
                    }
                    if (!this.r) {
                        Map.Entry entryLastEntry = this.l.lastEntry();
                        if (this.m || (entryLastEntry != null && ((Number) entryLastEntry.getKey()).longValue() > j + j2)) {
                            break;
                        }
                        if (System.currentTimeMillis() >= jCurrentTimeMillis) {
                            throw new IllegalStateException(("video frame at " + j + " µs not read").toString());
                        }
                        this.p++;
                        try {
                            this.k.notifyAll();
                            this.k.wait(200L);
                            this.p--;
                        } catch (Throwable th2) {
                            this.p--;
                            throw th2;
                        }
                    } else {
                        throw new IllegalStateException("stopped");
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return nr9Var;
    }

    public final void b() {
        Long l;
        TreeMap treeMap = this.l;
        long j = this.o;
        if (j == Long.MIN_VALUE || (l = (Long) treeMap.floorKey(Long.valueOf((500000 / this.g) + j))) == null) {
            return;
        }
        Iterator it = treeMap.headMap(l, false).values().iterator();
        while (it.hasNext()) {
            nr9 nr9Var = (nr9) it.next();
            if (nr9Var.c <= 0) {
                it.remove();
                Bitmap bitmap = nr9Var.a;
                if (this.r || this.s.size() >= 3) {
                    bitmap.recycle();
                } else {
                    this.s.add(bitmap);
                }
            }
        }
    }

    public final void c(Throwable th) {
        Object tg7Var;
        if (th != null && !this.r) {
            Log.w("AuvalysPoster", "video frames: reading failed", th);
        }
        try {
            this.x.execute(new vl5((Object) this, (Object) th, (byte) 23));
            tg7Var = dj9.a;
        } catch (Throwable th2) {
            tg7Var = new tg7(th2);
        }
        if (ug7.a(tg7Var) != null) {
            synchronized (this.k) {
                try {
                    if (th != null) {
                        this.n = th;
                    } else {
                        this.m = true;
                    }
                    this.k.notifyAll();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.z.delete();
    }

    public final void d(nr9 nr9Var) {
        synchronized (this.k) {
            nr9Var.c--;
            b();
            this.k.notifyAll();
        }
    }

    public final void e() {
        this.r = true;
        synchronized (this.k) {
            this.k.notifyAll();
        }
        Handler handler = this.v;
        if (handler != null) {
            handler.post(new xx8((Object) this, (byte) 7));
        }
        this.x.shutdown();
        try {
            this.x.awaitTermination(2L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
        synchronized (this.k) {
            try {
                Collection collectionValues = this.l.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((nr9) it.next()).a.recycle();
                }
                this.l.clear();
                ArrayList arrayList = this.s;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Bitmap) obj).recycle();
                }
                this.s.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            Bitmap bitmap = (Bitmap) this.t.poll();
            if (bitmap == null) {
                this.z.delete();
                return;
            }
            bitmap.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Bitmap bitmap, long j) {
        Bitmap bitmapCreateBitmap;
        long j2 = this.q;
        int i = this.g;
        if (j2 != Long.MIN_VALUE && j - j2 < 750000 / i) {
            this.B++;
            return;
        }
        this.q = j;
        long jNanoTime = System.nanoTime();
        synchronized (this.k) {
            bitmapCreateBitmap = (Bitmap) n81.z0(this.s);
            if (bitmapCreateBitmap == null || bitmapCreateBitmap.getWidth() != bitmap.getWidth()) {
                bitmapCreateBitmap = null;
            } else if (bitmapCreateBitmap.getHeight() != bitmap.getHeight()) {
            }
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        matrix.postTranslate(0.0f, bitmap.getHeight());
        canvas.drawBitmap(bitmap, matrix, null);
        Bitmap bitmap2 = (Bitmap) this.j.l(bitmapCreateBitmap, Long.valueOf(j));
        if (bitmap2 != bitmapCreateBitmap) {
            synchronized (this.k) {
                if (this.r || this.s.size() >= 3) {
                    bitmapCreateBitmap.recycle();
                } else {
                    this.s.add(bitmapCreateBitmap);
                }
            }
        }
        long jNanoTime2 = System.nanoTime();
        synchronized (this.k) {
            while (!this.r && this.l.size() >= this.h && this.p == 0) {
                try {
                    b();
                    if (this.l.size() < this.h) {
                        break;
                    } else {
                        this.k.wait(100L);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.r) {
                bitmap2.recycle();
                return;
            }
            this.l.put(Long.valueOf(j), new nr9(bitmap2, j));
            this.A++;
            this.k.notifyAll();
            this.C = (jNanoTime2 - jNanoTime) + this.C;
            this.D = (System.nanoTime() - jNanoTime2) + this.D;
        }
    }
}
