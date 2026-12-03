package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hq0 {
    public final Executor a;
    public final u83 b;
    public ScheduledFuture e;
    public go0 f;
    public mq0 g;
    public hb2 h;
    public as0 i;
    public final Object c = new Object();
    public final Object d = new Object();
    public final n85 j = new n85(this, (byte) 20);
    public volatile List k = ge2.X;
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final CopyOnWriteArrayList m = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();
    public final LinkedHashMap o = new LinkedHashMap();

    public hq0(Executor executor, u83 u83Var) {
        this.a = executor;
        this.b = u83Var;
    }

    public final void a(String str) {
        mq0 mq0Var = this.g;
        if (mq0Var == null) {
            return;
        }
        try {
            cp0 cp0VarR = mq0Var.b(str).r();
            cp0VarR.getClass();
            e(cp0VarR);
        } catch (IllegalArgumentException unused) {
            o32.e0("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public final void b(Set set, Set set2) {
        boolean zIsEmpty = set.isEmpty();
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        if (!zIsEmpty) {
            o32.O("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                gq0 gq0Var = (gq0) it.next();
                gq0Var.b.execute(new kg(gq0Var, set));
            }
        }
        if (set2.isEmpty()) {
            return;
        }
        o32.O("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            gq0 gq0Var2 = (gq0) it2.next();
            gq0Var2.b.execute(new fb((Object) gq0Var2, (Object) set2, (byte) 13));
        }
    }

    public final void c(String str) {
        synchronized (this.c) {
            try {
                rx5 rx5Var = (rx5) this.o.remove(str);
                mq0 mq0Var = this.g;
                if (rx5Var != null && mq0Var != null) {
                    try {
                        eq0 eq0Var = new eq0(mq0Var.b(str), rx5Var, str, (byte) 1);
                        if (kl8.p()) {
                            eq0Var.run();
                        } else {
                            ((u83) s55.B()).execute(eq0Var);
                        }
                        o32.z("CameraPresencePrvdr", "Removed state observer for: " + str);
                    } catch (IllegalArgumentException unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(int i, List list) {
        if (i > 0 && this.l.get()) {
            this.e = this.b.schedule(new dq0(this, list, i, (byte) 0), i == 3 ? 0L : 400L, TimeUnit.MILLISECONDS);
        } else if (i <= 0) {
            o32.e0("CameraPresencePrvdr", "Exhausted all retries for camera list refresh.");
        }
    }

    public final void e(cp0 cp0Var) {
        final String strI = cp0Var.i();
        strI.getClass();
        if (this.l.get()) {
            synchronized (this.c) {
                try {
                    if (this.o.containsKey(strI)) {
                        return;
                    }
                    rx5 rx5Var = new rx5() { // from class: fq0
                        @Override // defpackage.rx5
                        public final void a(Object obj) {
                            e30 e30Var = (e30) obj;
                            hq0 hq0Var = this.a;
                            if (!hq0Var.l.get()) {
                                o32.z("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
                                return;
                            }
                            f30 f30Var = e30Var.b;
                            if (f30Var != null) {
                                int i = e30Var.a;
                                o32.e0("CameraPresencePrvdr", "Camera " + strI + " state changed to " + fo0.D(i) + " with error: " + Integer.valueOf(f30Var.a) + ". Triggering refresh.");
                                hq0Var.a.execute(new cq0(hq0Var, (byte) 2));
                            }
                        }
                    };
                    g0 g0Var = new g0((Object) cp0Var, (Object) rx5Var, (Object) strI, (byte) 5);
                    if (kl8.p()) {
                        g0Var.run();
                    } else {
                        ((u83) s55.B()).execute(g0Var);
                    }
                    this.o.put(strI, rx5Var);
                    o32.z("CameraPresencePrvdr", "Registered state observer for camera: ".concat(strI));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void f() {
        Object next;
        h0 h0Var;
        byte b = 0;
        if (!this.l.getAndSet(false)) {
            o32.z("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        o32.O("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        synchronized (this.d) {
            try {
                ScheduledFuture scheduledFuture = this.e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        hb2 hb2Var = this.h;
        if (hb2Var != null) {
            n85 n85Var = this.j;
            Iterator it = ((CopyOnWriteArrayList) hb2Var.c).iterator();
            while (true) {
                if (it.hasNext()) {
                    h0Var = (h0) it.next();
                    if (h0Var.b.equals(n85Var)) {
                        break;
                    }
                } else {
                    h0Var = null;
                    break;
                }
            }
            if (h0Var != null) {
                ((CopyOnWriteArrayList) hb2Var.c).remove(h0Var);
            }
            synchronized (hb2Var.b) {
                try {
                    if (hb2Var.a && ((CopyOnWriteArrayList) hb2Var.c).isEmpty()) {
                        Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                        hb2Var.a = false;
                        Log.i("PipePresenceSrc", "Stopping camera ID flow collection.");
                        if (((AtomicBoolean) hb2Var.h).compareAndSet(true, false)) {
                            yi8 yi8Var = (yi8) hb2Var.i;
                            if (yi8Var != null) {
                                yi8Var.j(null);
                            }
                            hb2Var.i = null;
                        }
                    }
                } finally {
                }
            }
        }
        synchronized (this.c) {
            if (!this.o.isEmpty()) {
                Map mapN0 = q65.n0(this.o);
                this.o.clear();
                mq0 mq0Var = this.g;
                if (mq0Var != null) {
                    LinkedHashSet linkedHashSetC = mq0Var.c();
                    o32.z("CameraPresencePrvdr", "Clearing all " + mapN0.size() + " state observers.");
                    for (Map.Entry entry : mapN0.entrySet()) {
                        String str = (String) entry.getKey();
                        rx5 rx5Var = (rx5) entry.getValue();
                        Iterator it2 = linkedHashSetC.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (tt3.o0(((ep0) next).r().i(), str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ep0 ep0Var = (ep0) next;
                        if (ep0Var != null) {
                            eq0 eq0Var = new eq0(ep0Var, rx5Var, str, b);
                            if (kl8.p()) {
                                eq0Var.run();
                            } else {
                                ((u83) s55.B()).execute(eq0Var);
                            }
                        }
                    }
                }
            }
        }
        this.i = null;
        this.m.clear();
        this.n.clear();
        this.k = ge2.X;
        this.f = null;
        this.g = null;
    }

    public final void g(as0 as0Var, go0 go0Var, mq0 mq0Var) {
        List listUnmodifiableList;
        Throwable th;
        go0Var.getClass();
        mq0Var.getClass();
        byte b = 0;
        byte b2 = 1;
        if (this.l.compareAndSet(false, true)) {
            o32.O("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            this.i = as0Var;
            Set<String> setD = go0Var.d();
            ArrayList arrayList = new ArrayList(j81.r0(setD, 10));
            for (String str : setD) {
                str.getClass();
                arrayList.add(y06.F(str));
            }
            this.k = arrayList;
            this.f = go0Var;
            this.g = mq0Var;
            this.h = (hb2) go0Var.h;
            this.a.execute(new cq0(this, b2));
            hb2 hb2Var = this.h;
            if (hb2Var != null) {
                sx7 sx7Var = new sx7(this.a);
                n85 n85Var = this.j;
                ((CopyOnWriteArrayList) hb2Var.c).add(new h0(sx7Var, n85Var));
                synchronized (hb2Var.b) {
                    try {
                        if (!hb2Var.a && !((CopyOnWriteArrayList) hb2Var.c).isEmpty()) {
                            Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                            hb2Var.a = true;
                            hb2Var.e();
                        }
                        listUnmodifiableList = Collections.unmodifiableList((List) hb2Var.d);
                        th = (Throwable) hb2Var.e;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                sx7Var.execute(new g0(th, new h0(sx7Var, n85Var), listUnmodifiableList, b));
            }
        }
    }
}
