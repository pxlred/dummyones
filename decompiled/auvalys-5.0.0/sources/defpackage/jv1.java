package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jv1 implements ba2 {
    public final List a;
    public final gk2 b;
    public final xd5 c;
    public final kv1 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final zk1 h;
    public final ww1 i;
    public final wh6 j;
    public final eq2 k;
    public final UUID l;
    public final Looper m;
    public final fy n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public hv1 s;
    public wy2 t;
    public aa2 u;
    public byte[] v;
    public byte[] w;
    public ek2 x;
    public or1 y;
    public fk2 z;

    public jv1(UUID uuid, gk2 gk2Var, xd5 xd5Var, kv1 kv1Var, List list, boolean z, boolean z2, byte[] bArr, HashMap map, eq2 eq2Var, Looper looper, ww1 ww1Var, wh6 wh6Var) {
        this.l = uuid;
        this.c = xd5Var;
        this.d = kv1Var;
        this.b = gk2Var;
        this.e = z;
        this.f = z2;
        if (bArr != null) {
            this.w = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = Collections.unmodifiableList(list);
        }
        this.g = map;
        this.k = eq2Var;
        this.h = new zk1();
        this.i = ww1Var;
        this.j = wh6Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new fy(this, looper, (byte) 1);
        this.o = new Object();
    }

    @Override // defpackage.ba2
    public final UUID a() {
        o();
        return this.l;
    }

    @Override // defpackage.ba2
    public final boolean b() {
        o();
        return this.e;
    }

    @Override // defpackage.ba2
    public final void c(ea2 ea2Var) {
        o();
        int i = this.q;
        if (i <= 0) {
            r55.M("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            fy fyVar = this.n;
            String str = ao9.a;
            fyVar.removeCallbacksAndMessages(null);
            hv1 hv1Var = this.s;
            synchronized (hv1Var) {
                hv1Var.removeCallbacksAndMessages(null);
                hv1Var.b = true;
            }
            this.s = null;
            this.r.quit();
            this.r = null;
            this.t = null;
            this.u = null;
            this.x = null;
            synchronized (this.o) {
                this.y = null;
            }
            this.z = null;
            byte[] bArr = this.v;
            if (bArr != null) {
                this.b.u(bArr);
                this.v = null;
            }
        }
        if (ea2Var != null) {
            zk1 zk1Var = this.h;
            synchronized (zk1Var.X) {
                try {
                    Integer num = (Integer) zk1Var.Y.get(ea2Var);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(zk1Var.h0);
                        arrayList.remove(ea2Var);
                        zk1Var.h0 = Collections.unmodifiableList(arrayList);
                        int iIntValue = num.intValue();
                        HashMap map = zk1Var.Y;
                        if (iIntValue == 1) {
                            map.remove(ea2Var);
                            HashSet hashSet = new HashSet(zk1Var.Z);
                            hashSet.remove(ea2Var);
                            zk1Var.Z = Collections.unmodifiableSet(hashSet);
                        } else {
                            map.put(ea2Var, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } finally {
                }
            }
            if (this.h.a(ea2Var) == 0) {
                ea2Var.e();
            }
        }
        kv1 kv1Var = this.d;
        int i3 = this.q;
        nv1 nv1Var = kv1Var.a;
        if (i3 == 1 && nv1Var.p > 0 && nv1Var.l != -9223372036854775807L) {
            nv1Var.o.add(this);
            Handler handler = nv1Var.u;
            handler.getClass();
            handler.postAtTime(new x0(this, (byte) 18), this, SystemClock.uptimeMillis() + nv1Var.l);
        } else if (i3 == 0) {
            nv1Var.m.remove(this);
            if (nv1Var.r == this) {
                nv1Var.r = null;
            }
            if (nv1Var.s == this) {
                nv1Var.s = null;
            }
            xd5 xd5Var = nv1Var.i;
            HashSet hashSet2 = (HashSet) xd5Var.Y;
            hashSet2.remove(this);
            if (((jv1) xd5Var.Z) == this) {
                xd5Var.Z = null;
                if (!hashSet2.isEmpty()) {
                    jv1 jv1Var = (jv1) hashSet2.iterator().next();
                    xd5Var.Z = jv1Var;
                    fk2 fk2VarG = jv1Var.b.g();
                    jv1Var.z = fk2VarG;
                    hv1 hv1Var2 = jv1Var.s;
                    String str2 = ao9.a;
                    fk2VarG.getClass();
                    hv1Var2.getClass();
                    hv1Var2.obtainMessage(1, new iv1(qu4.f.getAndIncrement(), true, SystemClock.elapsedRealtime(), fk2VarG)).sendToTarget();
                }
            }
            if (nv1Var.l != -9223372036854775807L) {
                Handler handler2 = nv1Var.u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                nv1Var.o.remove(this);
            }
        }
        nv1Var.l();
    }

    @Override // defpackage.ba2
    public final void d(ea2 ea2Var) {
        o();
        if (this.q < 0) {
            r55.M("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (ea2Var != null) {
            zk1 zk1Var = this.h;
            synchronized (zk1Var.X) {
                try {
                    ArrayList arrayList = new ArrayList(zk1Var.h0);
                    arrayList.add(ea2Var);
                    zk1Var.h0 = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) zk1Var.Y.get(ea2Var);
                    if (num == null) {
                        HashSet hashSet = new HashSet(zk1Var.Z);
                        hashSet.add(ea2Var);
                        zk1Var.Z = Collections.unmodifiableSet(hashSet);
                    }
                    zk1Var.Y.put(ea2Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } finally {
                }
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            w02.L(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new hv1(this, this.r.getLooper());
            if (m()) {
                i(true);
            }
        } else if (ea2Var != null && j() && this.h.a(ea2Var) == 1) {
            ea2Var.c(this.p);
        }
        nv1 nv1Var = this.d.a;
        if (nv1Var.l != -9223372036854775807L) {
            nv1Var.o.remove(this);
            Handler handler = nv1Var.u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // defpackage.ba2
    public final int e() {
        o();
        return this.p;
    }

    @Override // defpackage.ba2
    public final boolean f(String str) {
        o();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.K(str, bArr);
    }

    @Override // defpackage.ba2
    public final aa2 g() {
        o();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // defpackage.ba2
    public final wy2 h() {
        o();
        return this.t;
    }

    public final void i(boolean z) {
        long jMin;
        String str;
        Set set;
        if (this.f) {
            return;
        }
        byte[] bArr = this.v;
        String str2 = ao9.a;
        boolean z2 = true;
        if (this.w == null) {
            n(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.s(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                k(e, 1);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (di0.e.equals(this.l)) {
            o();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map mapC = bArr2 == null ? null : this.b.c(bArr2);
            if (mapC != null) {
                long j = -9223372036854775807L;
                try {
                    str = (String) mapC.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                long j2 = str != null ? Long.parseLong(str) : -9223372036854775807L;
                Long lValueOf = Long.valueOf(j2);
                try {
                    String str3 = (String) mapC.get("PlaybackDurationRemaining");
                    if (str3 != null) {
                        j = Long.parseLong(str3);
                    }
                } catch (NumberFormatException unused2) {
                }
                pair = new Pair(lValueOf, Long.valueOf(j));
            }
            pair.getClass();
            jMin = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            jMin = Long.MAX_VALUE;
        }
        if (jMin <= 60) {
            r55.J("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jMin);
            n(2, z, bArr);
            return;
        }
        if (jMin <= 0) {
            k(new p54(), 2);
            return;
        }
        this.p = (byte) 4;
        zk1 zk1Var = this.h;
        synchronized (zk1Var.X) {
            set = zk1Var.Z;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((ea2) it.next()).b();
        }
    }

    public final boolean j() {
        byte b = this.p;
        return b == 3 || b == 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Throwable th, int i) {
        int iU;
        Set set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            iU = ao9.u(ao9.v(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else if (!(th instanceof MediaDrmResetException)) {
            if ((th instanceof NotProvisionedException) || e32.z(th)) {
                iU = 6002;
            } else if (th instanceof DeniedByServerException) {
                iU = 6007;
            } else if (th instanceof wj9) {
                iU = 6001;
            } else if (th instanceof lv1) {
                iU = 6003;
            } else if (th instanceof p54) {
                iU = 6008;
            } else if (i == 1) {
                iU = 6006;
            } else if (i == 2) {
                iU = 6004;
            } else {
                if (i != 3) {
                    w57.a();
                    return;
                }
                iU = 6002;
            }
        }
        this.u = new aa2(th, iU);
        r55.N("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            zk1 zk1Var = this.h;
            synchronized (zk1Var.X) {
                set = zk1Var.Z;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ea2) it.next()).d((Exception) th);
            }
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!e32.A(th) && !e32.z(th)) {
                throw ((Error) th);
            }
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void l(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || e32.z(th)) {
            this.c.G(this);
        } else {
            k(th, z ? 1 : 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m() {
        Set set;
        if (j()) {
            return true;
        }
        try {
            byte[] bArrP = this.b.p();
            this.v = bArrP;
            this.b.F(bArrP, this.j);
            this.t = this.b.n(this.v);
            this.p = (byte) 3;
            zk1 zk1Var = this.h;
            synchronized (zk1Var.X) {
                set = zk1Var.Z;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ea2) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.G(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (e32.z(e)) {
                k(e, 1);
                return false;
            }
            this.c.G(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (e32.z(e)) {
            }
        }
    }

    public final void n(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                try {
                    this.y = new or1((byte) 25);
                    List list = this.a;
                    if (list != null) {
                        fm3.k(list);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ek2 ek2VarC = this.b.C(bArr, this.a, i, this.g);
            this.x = ek2VarC;
            hv1 hv1Var = this.s;
            String str = ao9.a;
            ek2VarC.getClass();
            hv1Var.getClass();
            hv1Var.obtainMessage(2, new iv1(qu4.f.getAndIncrement(), z, SystemClock.elapsedRealtime(), ek2VarC)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            l(e, true);
        }
    }

    public final void o() {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.m;
        if (threadCurrentThread != looper.getThread()) {
            r55.q0("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
