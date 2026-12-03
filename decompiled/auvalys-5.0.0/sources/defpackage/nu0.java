package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nu0 implements gn0 {
    public static final long A;
    public static final long B;
    public static final long C;
    public static final /* synthetic */ int D = 0;
    public final g63 a;
    public final hu0 b;
    public final r81 c;
    public final mr0 d;
    public final hx8 e;
    public final lo0 f;
    public final sn8 g;
    public final x89 h;
    public final im1 i;
    public final int j;
    public final Object k;
    public final py l;
    public final Map m;
    public final Map n;
    public ua9 o;
    public final tc7 p;
    public yn0 q;
    public iu0 r;
    public Map s;
    public LinkedHashMap t;
    public ju0 u;
    public final CountDownLatch v;
    public boolean w;
    public final CountDownLatch x;
    public Map y;
    public final LinkedHashMap z;

    static {
        ww1 ww1Var = ta2.Y;
        xa2 xa2Var = xa2.SECONDS;
        A = o32.b0(3, xa2Var);
        B = o32.b0(2, xa2Var);
        C = o32.b0(3, xa2Var);
    }

    public nu0(g63 g63Var, hu0 hu0Var, r81 r81Var, mr0 mr0Var, hx8 hx8Var, lo0 lo0Var, r55 r55Var, sn8 sn8Var, hp8 hp8Var, x89 x89Var, im1 im1Var) {
        hu0Var.getClass();
        mr0Var.getClass();
        hx8Var.getClass();
        hp8Var.getClass();
        x89Var.getClass();
        im1Var.getClass();
        this.a = g63Var;
        this.b = hu0Var;
        this.c = r81Var;
        this.d = mr0Var;
        this.e = hx8Var;
        this.f = lo0Var;
        this.g = sn8Var;
        this.h = x89Var;
        this.i = im1Var;
        my myVar = ou0.a;
        myVar.getClass();
        this.j = my.b.incrementAndGet(myVar);
        this.k = new Object();
        this.l = rw.w(Boolean.FALSE);
        this.m = Collections.synchronizedMap(new HashMap());
        this.n = Collections.synchronizedMap(new HashMap());
        this.p = r55Var != null ? new tc7(r55Var) : null;
        this.u = ju0.X;
        this.v = new CountDownLatch(1);
        this.x = new CountDownLatch(1);
        this.z = new LinkedHashMap();
    }

    @Override // defpackage.xy7
    public final void a() throws Exception {
        if (this.l.a(Boolean.FALSE, Boolean.TRUE)) {
            Log.d("CXCP", this + " session finalizing");
            Trace.beginSection(this + "#onSessionFinalized");
            this.x.countDown();
            n();
            ww1 ww1Var = ta2.Y;
            m(o32.b0(0, xa2.MILLISECONDS));
            Trace.endSection();
        }
    }

    @Override // defpackage.xy7
    public final void b() {
        Log.d("CXCP", this + " session disconnecting");
        Trace.beginSection(this + "#onSessionDisconnected");
        k();
        try {
            Trace.beginSection(this + "#onSessionDisconnected Await");
            this.v.await();
            Trace.endSection();
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.gn0
    public final void c(hn0 hn0Var) {
        Log.d("CXCP", this + " Active");
    }

    @Override // defpackage.gn0
    public final void d(hn0 hn0Var) {
        Log.d("CXCP", this + " Closed");
        Trace.beginSection(this + "#onClosed");
        n();
        this.x.countDown();
        tc7 tc7Var = this.p;
        if (tc7Var != null) {
            tc7Var.a();
        }
        Trace.endSection();
    }

    @Override // defpackage.gn0
    public final void e(hn0 hn0Var) {
        Log.d("CXCP", this + " Ready");
    }

    @Override // defpackage.gn0
    public final void f(hn0 hn0Var) {
        Log.d("CXCP", this + " CaptureQueueEmpty");
    }

    @Override // defpackage.gn0
    public final void g(hn0 hn0Var) {
        Log.d("CXCP", this + " Configured");
        Trace.beginSection(this + "#configure");
        i(hn0Var);
        this.x.countDown();
        tc7 tc7Var = this.p;
        if (tc7Var != null) {
            tc7Var.a();
        }
        Trace.endSection();
    }

    @Override // defpackage.gn0
    public final void h(hn0 hn0Var) {
        Log.w("CXCP", this + " Configuration Failed");
        Trace.beginSection(this + "#onConfigureFailed");
        this.a.a(new k63(9, false));
        n();
        this.x.countDown();
        tc7 tc7Var = this.p;
        if (tc7Var != null) {
            tc7Var.a();
        }
        Trace.endSection();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(hn0 hn0Var) {
        boolean z;
        synchronized (this.k) {
            try {
                iu0 iu0Var = this.r;
                if (iu0Var == null && hn0Var != null) {
                    r81 r81Var = this.c;
                    Map map = this.m;
                    map.getClass();
                    Map map2 = this.n;
                    map2.getClass();
                    bl0 bl0VarO = r81Var.o(hn0Var, map, map2);
                    iu0 iu0Var2 = new iu0(hn0Var, new cd9(bl0VarO), bl0VarO);
                    this.r = iu0Var2;
                    iu0Var = iu0Var2;
                }
                if (this.u == ju0.Z && iu0Var != null) {
                    if (this.s != null) {
                        z = this.t != null;
                    }
                    if (z) {
                        l(false);
                    }
                    synchronized (this.k) {
                        this.e.getClass();
                        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                        ua9 ua9Var = this.o;
                        ua9Var.getClass();
                        long j = ua9Var.a;
                        ww1 ww1Var = ta2.Y;
                        Log.i("CXCP", "Configured " + this + " in " + String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(o32.c0(jElapsedRealtimeNanos - j, xa2.NANOSECONDS)))}, 1)));
                        this.a.b(iu0Var.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Map map) {
        map.getClass();
        synchronized (this.k) {
            try {
                ju0 ju0Var = this.u;
                if (ju0Var != ju0.h0 && ju0Var != ju0.i0) {
                    Map map2 = this.y;
                    if (map2 == null) {
                        map2 = he2.X;
                    }
                    p(map2, map);
                    this.y = map;
                    Map map3 = this.s;
                    byte b = 3;
                    ek1 ek1Var = null;
                    if (map3 != null && this.t == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            if (map3.containsKey(entry.getKey())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (linkedHashMap.size() == map3.size()) {
                            this.t = linkedHashMap;
                            rr5.Y(this.i, null, null, new hr(this, ek1Var, b), 3);
                        }
                    }
                    rr5.Y(this.i, null, null, new ku0(this, ek1Var, (byte) 1), 3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        iu0 iu0Var;
        synchronized (this.k) {
            try {
                ju0 ju0Var = this.u;
                ju0 ju0Var2 = ju0.h0;
                if (ju0Var != ju0Var2 && ju0Var != ju0.i0) {
                    this.u = ju0Var2;
                    iu0 iu0Var2 = this.r;
                    ek1 ek1Var = null;
                    boolean z = false;
                    if (iu0Var2 != null) {
                        this.r = null;
                    } else {
                        if (this.f.d && this.w) {
                            z = true;
                        }
                        iu0Var2 = null;
                    }
                    tc7 tc7Var = this.p;
                    if (tc7Var != null) {
                        tc7Var.a();
                    }
                    byte b = 2;
                    if (z) {
                        Log.d("CXCP", "Waiting for CameraCaptureSession configuration");
                        if (((dj9) this.h.b(A, new tm(this, ek1Var, b))) == null) {
                            Log.e("CXCP", "Waiting for CameraCaptureSession configuration timed out");
                        }
                        synchronized (this.k) {
                            iu0Var = this.r;
                            this.r = null;
                        }
                        iu0Var2 = iu0Var;
                    }
                    Trace.beginSection(this.a + "#onGraphStopping");
                    g63 g63Var = this.a;
                    Log.d("CXCP", g63Var + " onGraphStopping");
                    g63Var.d.m(n63.b);
                    g63Var.b.K(null);
                    for (q63 q63Var : g63Var.c) {
                        q63Var.a.b(q63Var.a(), n63.b);
                    }
                    Trace.endSection();
                    if (iu0Var2 != null) {
                        cd9 cd9Var = iu0Var2.b;
                        Log.d("CXCP", this + " Shutdown");
                        Trace.beginSection(this + "#shutdown");
                        if (this.f.a) {
                            x89 x89Var = this.h;
                            long j = B;
                            if (((dj9) x89Var.b(j, new sm(this, cd9Var, ek1Var, (byte) 3))) == null) {
                                Log.e("CXCP", "Failed to abort captures in ".concat(ta2.k(j)));
                            }
                        }
                        Trace.beginSection(this + "#disconnect");
                        iu0Var2.c.c();
                        Trace.endSection();
                        if (this.f.d) {
                            x89 x89Var2 = this.h;
                            long j2 = C;
                            if (((dj9) x89Var2.b(j2, new sm(this, iu0Var2, ek1Var, b))) == null) {
                                Log.e("CXCP", "Failed to close the capture session in ".concat(ta2.k(j2)));
                            }
                        }
                        Trace.beginSection(this.a + "#onGraphStopped");
                        this.a.c();
                        Trace.endSection();
                        Trace.endSection();
                    } else {
                        Trace.beginSection(this.a + "#onGraphStopped");
                        this.a.c();
                        Trace.endSection();
                    }
                    this.v.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(boolean z) {
        boolean z2;
        synchronized (this.k) {
            iu0 iu0Var = this.r;
            Map map = this.s;
            LinkedHashMap linkedHashMap = this.t;
            if (iu0Var != null && map != null && linkedHashMap != null) {
                this.s = null;
                this.t = null;
                Trace.beginSection(this + "#finalizeOutputConfigurations");
                this.e.getClass();
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                for (Map.Entry entry : map.entrySet()) {
                    tn8 tn8Var = (tn8) entry.getKey();
                    int i = tn8Var.a;
                    jj jjVar = (jj) entry.getValue();
                    Object obj = linkedHashMap.get(tn8Var);
                    if (obj == null) {
                        qi0.p("Required value was null.");
                        return;
                    } else {
                        jjVar.getClass();
                        jjVar.X.addSurface((Surface) obj);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    linkedHashSet.add((jj) ((Map.Entry) it.next()).getValue());
                }
                iu0Var.a.c0(i81.s1(linkedHashSet));
                synchronized (this.k) {
                    try {
                        if (this.u == ju0.Z) {
                            this.m.putAll(linkedHashMap);
                            Iterator it2 = linkedHashMap.entrySet().iterator();
                            while (true) {
                                z2 = true;
                                if (it2.hasNext()) {
                                    Map.Entry entry2 = (Map.Entry) it2.next();
                                    int i2 = ((tn8) entry2.getKey()).a;
                                    Surface surface = (Surface) entry2.getValue();
                                    ir0 ir0VarD = this.g.d(i2);
                                    if (ir0VarD == null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    if (ir0VarD.b.size() != 1) {
                                        throw new IllegalStateException("Cannot finalize a multi-output stream!");
                                    }
                                    Map map2 = this.n;
                                    map2.getClass();
                                    map2.put(new h36(((rn8) i81.i1(ir0VarD.b)).a), surface);
                                } else {
                                    this.e.getClass();
                                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                                    ww1 ww1Var = ta2.Y;
                                    long jC0 = o32.c0(jElapsedRealtimeNanos2 - jElapsedRealtimeNanos, xa2.NANOSECONDS);
                                    ArrayList arrayList = new ArrayList(map.size());
                                    Iterator it3 = map.entrySet().iterator();
                                    while (it3.hasNext()) {
                                        tn8 tn8Var2 = (tn8) ((Map.Entry) it3.next()).getKey();
                                        int i3 = tn8Var2.a;
                                        arrayList.add(tn8Var2);
                                    }
                                    Log.i("CXCP", "Finalized " + arrayList + " for " + this + " in " + String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(jC0))}, 1)));
                                }
                            }
                        } else {
                            z2 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z2 && z) {
                    g63 g63Var = this.a;
                    Log.d("CXCP", g63Var + " onGraphModified");
                    g63Var.b.l0.O(q53.b);
                }
                Trace.endSection();
            }
        }
    }

    public final void m(long j) throws Exception {
        List<AutoCloseable> listS1;
        boolean zIsTerminated;
        ww1 ww1Var = ta2.Y;
        if (j != o32.b0(0, xa2.MILLISECONDS)) {
            rr5.Y(this.i, null, null, new lu0(j, this, null), 3);
            return;
        }
        Log.d("CXCP", "Finalizing " + this);
        synchronized (this.k) {
            listS1 = i81.s1(this.z.values());
            this.z.clear();
        }
        for (AutoCloseable autoCloseable : listS1) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else if (autoCloseable instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    w57.a();
                    return;
                }
                ((MediaDrm) autoCloseable).release();
            }
        }
    }

    public final void n() {
        int i;
        k();
        ww1 ww1Var = ta2.Y;
        boolean z = false;
        long jB0 = o32.b0(0, xa2.MILLISECONDS);
        synchronized (this.k) {
            try {
                ju0 ju0Var = this.u;
                ju0 ju0Var2 = ju0.i0;
                if (ju0Var != ju0Var2) {
                    if (this.q == null || !this.w || (i = this.f.c) == 1) {
                        z = true;
                    } else if (i == 2) {
                        jB0 = o32.b0(2, xa2.SECONDS);
                        z = true;
                    }
                }
                this.q = null;
                this.u = ju0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m(jB0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4 A[LOOP:0: B:44:0x00be->B:46:0x00c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(fk1 fk1Var) {
        mu0 mu0Var;
        ad7 ad7VarE;
        ad7 ad7Var;
        ad7 ad7Var2;
        ad7 ad7Var3;
        gu0 gu0VarA;
        LinkedHashMap linkedHashMap;
        if (fk1Var instanceof mu0) {
            mu0Var = (mu0) fk1Var;
            int i = mu0Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mu0Var.l0 = i - Integer.MIN_VALUE;
            } else {
                mu0Var = new mu0(this, fk1Var);
            }
        }
        Object obj = mu0Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = mu0Var.l0;
        try {
            if (i2 == 0) {
                ad7VarE = yf9.e(obj);
                ad7Var = new ad7();
                synchronized (this.k) {
                    if (this.u != ju0.X) {
                        return dj9.a;
                    }
                    ad7VarE.X = this.y;
                    yn0 yn0Var = this.q;
                    ad7Var.X = yn0Var;
                    if (ad7VarE.X != null && yn0Var != null) {
                        this.u = ju0.Y;
                        this.w = true;
                        this.e.getClass();
                        this.o = new ua9(SystemClock.elapsedRealtimeNanos());
                        tc7 tc7Var = this.p;
                        if (tc7Var != null) {
                            Log.d("CXCP", "Awaiting session lock");
                            mu0Var.h0 = ad7VarE;
                            mu0Var.i0 = ad7Var;
                            mu0Var.l0 = 1;
                            if (tc7Var.r(mu0Var) == jm1Var) {
                                return jm1Var;
                            }
                            ad7Var2 = ad7VarE;
                            ad7Var3 = ad7Var;
                        }
                        yn0 yn0Var2 = (yn0) ad7Var.X;
                        String strS = yn0Var2 == null ? yn0Var2.s() : null;
                        String strB = strS != null ? "null" : vo0.b(strS);
                        Object obj2 = ad7VarE.X;
                        obj2.getClass();
                        Map map = (Map) obj2;
                        ArrayList arrayList = new ArrayList(map.size());
                        for (Map.Entry entry : map.entrySet()) {
                            arrayList.add(rp8.k0(tn8.a(((tn8) entry.getKey()).a), 10, ' ') + " -> " + entry.getValue());
                        }
                        Log.i("CXCP", "Creating CameraCaptureSession from " + strB + " using " + this + " with: \n" + i81.Q0(arrayList, "\n", null, null, null, 62));
                        yn0 yn0Var3 = (yn0) ad7Var.X;
                        Trace.beginSection(u06.n("CameraDevice-", yn0Var3 == null ? yn0Var3.s() : null, "#createCaptureSession"));
                        hu0 hu0Var = this.b;
                        Object obj3 = ad7Var.X;
                        obj3.getClass();
                        Object obj4 = ad7VarE.X;
                        obj4.getClass();
                        gu0VarA = hu0Var.a((yn0) obj3, (Map) obj4, this);
                        Trace.endSection();
                        if (gu0VarA instanceof fu0) {
                            Log.e("CXCP", "Failed to create capture session for " + this + "!");
                            return dj9.a;
                        }
                        synchronized (this.k) {
                            try {
                                ju0 ju0Var = this.u;
                                if (ju0Var != ju0.h0 && ju0Var != ju0.i0) {
                                    if (ju0Var != ju0.Y) {
                                        throw new IllegalStateException(("Unexpected state: " + ju0Var).toString());
                                    }
                                    this.u = ju0.Z;
                                    Map map2 = this.m;
                                    Object obj5 = ad7VarE.X;
                                    obj5.getClass();
                                    map2.putAll((Map) obj5);
                                    this.n.putAll(((fu0) gu0VarA).Y);
                                    Map map3 = ((fu0) gu0VarA).X;
                                    if (!map3.isEmpty()) {
                                        Log.i("CXCP", "Created " + this + " with " + i81.s1(((Map) ad7VarE.X).keySet()) + ". Waiting to finalize " + i81.s1(map3.keySet()));
                                        this.s = map3;
                                        Map map4 = this.y;
                                        if (map4 != null) {
                                            linkedHashMap = new LinkedHashMap();
                                            for (Map.Entry entry2 : map4.entrySet()) {
                                                if (map3.containsKey(entry2.getKey())) {
                                                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                                }
                                            }
                                        } else {
                                            linkedHashMap = null;
                                        }
                                        if (linkedHashMap != null && linkedHashMap.size() == map3.size()) {
                                            this.t = linkedHashMap;
                                        }
                                    }
                                    i(null);
                                    return dj9.a;
                                }
                                Log.i("CXCP", "Warning: " + this + " was " + ju0Var + " while configuration was in progress.");
                                return dj9.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return dj9.a;
                }
            }
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var3 = mu0Var.i0;
            ad7Var2 = mu0Var.h0;
            x32.R(obj);
            Trace.beginSection(u06.n("CameraDevice-", yn0Var3 == null ? yn0Var3.s() : null, "#createCaptureSession"));
            hu0 hu0Var2 = this.b;
            Object obj32 = ad7Var.X;
            obj32.getClass();
            Object obj42 = ad7VarE.X;
            obj42.getClass();
            gu0VarA = hu0Var2.a((yn0) obj32, (Map) obj42, this);
            Trace.endSection();
            if (gu0VarA instanceof fu0) {
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
        ad7VarE = ad7Var2;
        ad7Var = ad7Var3;
        yn0 yn0Var22 = (yn0) ad7Var.X;
        if (yn0Var22 == null) {
        }
        if (strS != null) {
        }
        Object obj22 = ad7VarE.X;
        obj22.getClass();
        Map map5 = (Map) obj22;
        ArrayList arrayList2 = new ArrayList(map5.size());
        while (r3.hasNext()) {
        }
        Log.i("CXCP", "Creating CameraCaptureSession from " + strB + " using " + this + " with: \n" + i81.Q0(arrayList2, "\n", null, null, null, 62));
        yn0 yn0Var32 = (yn0) ad7Var.X;
    }

    public final void p(Map map, Map map2) throws Exception {
        Surface surface;
        AutoCloseable autoCloseable;
        boolean zIsTerminated;
        Set setX1 = i81.x1(map.values());
        Set setX12 = i81.x1(map2.values());
        Iterator it = kz7.o0(setX1, setX12).iterator();
        do {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap = this.z;
            if (!zHasNext) {
                for (Surface surface2 : kz7.o0(setX12, setX1)) {
                    linkedHashMap.put(surface2, this.d.a(surface2));
                }
                return;
            }
            surface = (Surface) it.next();
            autoCloseable = (AutoCloseable) linkedHashMap.remove(surface);
            if (autoCloseable == null) {
                autoCloseable = null;
            } else if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else if (autoCloseable instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    w57.a();
                    return;
                }
                ((MediaDrm) autoCloseable).release();
            }
        } while (autoCloseable != null);
        k91.e("Surface ", surface, " doesn't have a matching surface token!");
    }

    public final String toString() {
        return u06.k(this.j, "CaptureSessionState-");
    }
}
