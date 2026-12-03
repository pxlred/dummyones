package defpackage;

import android.content.Context;
import android.media.metrics.EditingSession;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zd9 {
    public static final long A;
    public static final /* synthetic */ int B = 0;
    public final Context a;
    public final td9 b;
    public final fm3 c;
    public final fm3 d;
    public final fm3 e;
    public final boolean f;
    public final long g;
    public final int h;
    public final mu2 i;
    public final yw j;
    public final zh0 k;
    public final cr9 l;
    public final x61 m;
    public final sr5 n;
    public final Looper o;
    public final qi0 p;
    public final zw8 q;
    public final dx8 r;
    public final tc7 s = new tc7((Object) this, (byte) 23);
    public final ii t;
    public zv1 u;
    public yf1 v;
    public yf1 w;
    public String x;
    public ad2 y;
    public id2 z;

    static {
        gc5.a("media3.transformer");
        A = ao9.G() ? 25000L : 10000L;
    }

    public zd9(Context context, td9 td9Var, fm3 fm3Var, fm3 fm3Var2, fm3 fm3Var3, boolean z, long j, int i, mu2 mu2Var, yw ywVar, zh0 zh0Var, cr9 cr9Var, x61 x61Var, sr5 sr5Var, Looper looper, qi0 qi0Var, zw8 zw8Var, ii iiVar) {
        this.a = context;
        this.b = td9Var;
        this.c = fm3Var;
        this.d = fm3Var2;
        this.e = fm3Var3;
        this.f = z;
        this.g = j;
        this.h = i;
        this.i = mu2Var;
        this.j = ywVar;
        this.k = zh0Var;
        this.l = cr9Var;
        this.m = x61Var;
        this.n = sr5Var;
        this.o = looper;
        this.p = qi0Var;
        this.q = zw8Var;
        this.t = iiVar;
        this.r = zw8Var.a(looper, null);
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 35 && this.f;
    }

    public final void b() {
        int iB;
        int i;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.o;
        if (looperMyLooper != looper) {
            qi0.p("Transformer is accessed on the wrong thread.");
            return;
        }
        zv1 zv1Var = this.u;
        if (zv1Var == null) {
            c();
            return;
        }
        try {
            zv1Var.a();
            bz bzVar = new bz();
            if (Looper.myLooper() != looper) {
                qi0.p("Transformer is accessed on the wrong thread.");
                return;
            }
            zv1 zv1Var2 = this.u;
            iB = zv1Var2 != null ? zv1Var2.b(bzVar) : 0;
            if (a()) {
                i = iB == 2 ? bzVar.a : -1;
                if (this.y == null) {
                    d();
                }
                ad2 ad2Var = this.y;
                ad2Var.getClass();
                ad2Var.e(i);
            }
            this.u = null;
            c();
        } catch (Throwable th) {
            bz bzVar2 = new bz();
            if (Looper.myLooper() != looper) {
                qi0.p("Transformer is accessed on the wrong thread.");
                return;
            }
            zv1 zv1Var3 = this.u;
            iB = zv1Var3 != null ? zv1Var3.b(bzVar2) : 0;
            if (a()) {
                i = iB == 2 ? bzVar2.a : -1;
                if (this.y == null) {
                    d();
                }
                ad2 ad2Var2 = this.y;
                ad2Var2.getClass();
                ad2Var2.e(i);
            }
            this.u = null;
            c();
            throw th;
        }
    }

    public final void c() {
        id2 id2Var = this.z;
        if (id2Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) id2Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) id2Var.c).shutdownNow();
            this.z = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LogSessionId d() {
        boolean z;
        boolean z2;
        String str = null;
        if (!a()) {
            return null;
        }
        ii iiVar = this.t;
        iiVar.getClass();
        Context context = iiVar.X;
        zc2 zc2Var = new zc2();
        MediaMetricsManager mediaMetricsManagerF = yc5.f(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerF != null) {
            zc2Var.X = mediaMetricsManagerF.createEditingSession();
        }
        EditingSession editingSession = zc2Var.X;
        LogSessionId sessionId = editingSession != null ? editingSession.getSessionId() : null;
        sr5 sr5Var = this.n;
        if (sr5Var instanceof fo3) {
            str = "androidx.media3:media3-muxer:1.10.1";
        } else if (sr5Var instanceof dx1) {
            str = ex1.Y;
        }
        yf1 yf1Var = this.v;
        yf1Var.getClass();
        if (yf1Var.d.a.isEmpty()) {
            yf1 yf1Var2 = this.v;
            yf1Var2.getClass();
            Iterator<E> it = yf1Var2.b.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (d6.m(((wc2) it.next()).a, new hw1((byte) 3))) {
                    break;
                }
                i++;
            }
            z = i != -1;
        }
        yf1 yf1Var3 = this.v;
        yf1Var3.getClass();
        if (yf1Var3.d.b.isEmpty()) {
            yf1 yf1Var4 = this.v;
            yf1Var4.getClass();
            Iterator<E> it2 = yf1Var4.b.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (d6.m(((wc2) it2.next()).a, new hw1((byte) 2))) {
                    break;
                }
                i2++;
            }
            z2 = i2 != -1;
        }
        this.y = new ad2(zc2Var, str, z, z2);
        return sessionId;
    }

    public final void e(yf1 yf1Var, String str) {
        wc2 wc2Var;
        dx8 dx8Var = this.r;
        if (Looper.myLooper() != this.o) {
            qi0.p("Transformer is accessed on the wrong thread.");
            return;
        }
        w02.K("There is already an export in progress.", this.u == null);
        long j = this.g;
        if (j != -9223372036854775807L) {
            dp5 dp5Var = new dp5(this, (byte) 9);
            id2 id2Var = new id2(j, dp5Var);
            this.z = id2Var;
            id2Var.d = ((ScheduledExecutorService) id2Var.c).schedule(new xx8((Object) dp5Var, (byte) 10), j, TimeUnit.MILLISECONDS);
        }
        this.w = yf1Var;
        ArrayList arrayList = new ArrayList();
        xt2 xt2VarListIterator = yf1Var.b.listIterator(0);
        while (xt2VarListIterator.hasNext()) {
            wc2 wc2Var2 = (wc2) xt2VarListIterator.next();
            ArrayList arrayList2 = new ArrayList();
            xt2 xt2VarListIterator2 = wc2Var2.a.listIterator(0);
            while (xt2VarListIterator2.hasNext()) {
                vc2 vc2Var = (vc2) xt2VarListIterator2.next();
                w02.L(vc2Var.h.isEmpty());
                uc2 uc2VarA = vc2Var.a();
                uc2VarA.h = fm3.k(fm3.n(new eb9()));
                vc2 vc2Var2 = new vc2(uc2VarA);
                s57 s57Var = vc2Var2.g;
                if (s57Var != s57.D0) {
                    ArrayList arrayList3 = new ArrayList(vc2Var2.h);
                    arrayList3.add(new if8(s57Var, true));
                    uc2 uc2VarA2 = vc2Var2.a();
                    uc2VarA2.h = fm3.k(arrayList3);
                    vc2Var2 = new vc2(uc2VarA2);
                }
                arrayList2.add(vc2Var2);
            }
            w02.A(!arrayList2.isEmpty());
            qm3 qm3Var = wc2Var2.b;
            if (qm3Var.contains(-2)) {
                yq3 yq3Var = new yq3(arrayList2);
                boolean z = wc2Var2.c;
                w02.L(((qm3) yq3Var.Z).contains(-2));
                if (z) {
                    pm3 pm3Var = new pm3(4);
                    pm3Var.g((qm3) yq3Var.Z);
                    pm3Var.c(1);
                    yq3Var.Z = pm3Var.h();
                } else {
                    qm3 qm3Var2 = (qm3) yq3Var.Z;
                    int i = qm3.Z;
                    b68 b68Var = new b68(1);
                    w02.F("set1", qm3Var2);
                    yq3Var.Z = qm3.k(new gz7(qm3Var2, b68Var, (byte) 1));
                }
                boolean z2 = wc2Var2.d;
                w02.L(((qm3) yq3Var.Z).contains(-2));
                if (z2) {
                    pm3 pm3Var2 = new pm3(4);
                    pm3Var2.g((qm3) yq3Var.Z);
                    pm3Var2.c(2);
                    yq3Var.Z = pm3Var2.h();
                } else {
                    qm3 qm3Var3 = (qm3) yq3Var.Z;
                    int i2 = qm3.Z;
                    b68 b68Var2 = new b68(2);
                    w02.F("set1", qm3Var3);
                    yq3Var.Z = qm3.k(new gz7(qm3Var3, b68Var2, (byte) 1));
                }
                wc2Var = new wc2(yq3Var);
            } else {
                yq3 yq3Var2 = new yq3(qm3Var);
                ((cm3) yq3Var2.Y).d(arrayList2);
                wc2Var = new wc2(yq3Var2);
            }
            arrayList.add(wc2Var);
        }
        yf1 yf1Var2 = new yf1();
        yf1Var2.b = yf1Var.b;
        yf1Var2.c = yf1Var.c;
        yf1Var2.d = yf1Var.d;
        yf1Var2.e = yf1Var.e;
        yf1Var2.f = yf1Var.f;
        yf1Var2.g = yf1Var.g;
        w02.z("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
        yf1Var2.b = fm3.k(arrayList);
        yf1 yf1VarA = yf1Var2.a();
        this.v = yf1VarA;
        this.x = str;
        td9 td9VarB = this.b;
        if (yf1VarA.f != 0) {
            n86 n86VarA = td9VarB.a();
            n86VarA.c = this.v.f;
            td9VarB = n86VarA.b();
        }
        LogSessionId logSessionIdD = d();
        yf1 yf1Var3 = this.w;
        yf1Var3.getClass();
        mu2 mu2Var = this.i;
        w30 w30Var = new w30();
        w30Var.a = yf1Var3;
        w30Var.b = mu2Var;
        w30Var.c = dx8Var;
        w30Var.d = td9VarB;
        w30Var.f = td9VarB;
        w30Var.e = new AtomicInteger();
        yw ywVar = this.j;
        et1.b();
        td9 td9Var = td9VarB;
        Context context = this.a;
        yf1 yf1Var4 = this.v;
        yf1Var4.getClass();
        zh0 zh0Var = this.k;
        cr9 cr9Var = this.l;
        x61 x61Var = this.m;
        fm3 fm3Var = this.e;
        int i3 = this.h;
        tc7 tc7Var = this.s;
        qi0 qi0Var = this.p;
        zw8 zw8Var = this.q;
        sr5 sr5Var = this.n;
        String str2 = this.x;
        str2.getClass();
        zv1 zv1Var = new zv1(context, yf1Var4, td9Var, ywVar, zh0Var, cr9Var, x61Var, fm3Var, i3, tc7Var, w30Var, dx8Var, qi0Var, zw8Var, logSessionIdD, false, sr5Var, str2);
        this.u = zv1Var;
        String str3 = zv1Var.r;
        sr5 sr5Var2 = zv1Var.q;
        or1 or1Var = zv1Var.t;
        ce9 ce9Var = new ce9(zv1Var.a, zv1Var.b, zv1Var.c, zv1Var.d, zv1Var.e, zv1Var.f, zv1Var.g, zv1Var.h, zv1Var.i, new xr5(str3, sr5Var2, or1Var, 0, null), or1Var, zv1Var.k, zv1Var.l, zv1Var.m, zv1Var.n, 0L, zv1Var.o, zv1Var.p);
        zv1Var.u = ce9Var;
        ce9Var.d();
        ce9Var.j.h(1);
        synchronized (ce9Var.r) {
            ce9Var.B = 1;
            ce9Var.C = 0;
        }
        String str4 = ao9.a;
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
        }
    }
}
