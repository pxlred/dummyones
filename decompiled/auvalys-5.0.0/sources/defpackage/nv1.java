package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nv1 implements ia2 {
    public final UUID b;
    public final ju1 c;
    public final eq2 d;
    public final HashMap e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final xd5 i;
    public final ww1 j;
    public final kv1 k;
    public final int l;
    public final ArrayList m;
    public final Set n;
    public final Set o;
    public int p;
    public gk2 q;
    public jv1 r;
    public jv1 s;
    public Looper t;
    public Handler u;
    public byte[] v;
    public wh6 w;
    public volatile fy x;

    public nv1(UUID uuid, eq2 eq2Var, HashMap map, boolean z, int[] iArr, boolean z2, ww1 ww1Var) {
        uuid.getClass();
        w02.z("Use C.CLEARKEY_UUID instead", !di0.c.equals(uuid));
        this.b = uuid;
        this.c = yy2.i0;
        this.d = eq2Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = ww1Var;
        this.i = new xd5((byte) 15);
        this.k = new kv1(this);
        this.m = new ArrayList();
        this.n = Collections.newSetFromMap(new IdentityHashMap());
        this.o = Collections.newSetFromMap(new IdentityHashMap());
        this.l = 300000;
    }

    public static boolean h(jv1 jv1Var) {
        jv1Var.o();
        if (jv1Var.p != 1) {
            return false;
        }
        aa2 aa2VarG = jv1Var.g();
        aa2VarG.getClass();
        Throwable cause = aa2VarG.getCause();
        return (cause instanceof ResourceBusyException) || e32.A(cause);
    }

    public static ArrayList k(z92 z92Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(z92Var.h0);
        for (int i = 0; i < z92Var.h0; i++) {
            y92 y92Var = z92Var.X[i];
            if ((y92Var.a(uuid) || (di0.d.equals(uuid) && y92Var.a(di0.c))) && (y92Var.i0 != null || z)) {
                arrayList.add(y92Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.ia2
    public final void a() {
        m(true);
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((jv1) arrayList.get(i2)).c(null);
            }
        }
        jj9 jj9VarH = qm3.k(this.n).iterator();
        while (jj9VarH.hasNext()) {
            ((mv1) jj9VarH.next()).a();
        }
        l();
    }

    public final ba2 b(Looper looper, ea2 ea2Var, jx2 jx2Var, boolean z) {
        ArrayList arrayListK;
        byte b = 2;
        if (this.x == null) {
            this.x = new fy(this, looper, b);
        }
        z92 z92Var = jx2Var.s;
        int i = 0;
        jv1 jv1Var = null;
        if (z92Var == null) {
            int iF = tj5.f(jx2Var.o);
            gk2 gk2Var = this.q;
            gk2Var.getClass();
            if (gk2Var.D() != 2 || !wy2.c) {
                int[] iArr = this.g;
                while (true) {
                    if (i >= iArr.length) {
                        i = -1;
                        break;
                    }
                    if (iArr[i] == iF) {
                        break;
                    }
                    i++;
                }
                if (i != -1 && gk2Var.D() != 1) {
                    jv1 jv1Var2 = this.r;
                    if (jv1Var2 == null) {
                        xt2 xt2Var = fm3.Y;
                        jv1 jv1VarJ = j(jd7.i0, true, null, z);
                        this.m.add(jv1VarJ);
                        this.r = jv1VarJ;
                    } else {
                        jv1Var2.d(null);
                    }
                    return this.r;
                }
            }
            return null;
        }
        if (this.v == null) {
            arrayListK = k(z92Var, this.b, false);
            if (arrayListK.isEmpty()) {
                lv1 lv1Var = new lv1("Media does not support uuid: " + this.b);
                r55.N("DefaultDrmSessionMgr", "DRM error", lv1Var);
                ea2Var.d(lv1Var);
                return new qi2(new aa2(lv1Var, 6003));
            }
        } else {
            arrayListK = null;
        }
        if (this.f) {
            ArrayList arrayList = this.m;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                jv1 jv1Var3 = (jv1) obj;
                if (Objects.equals(jv1Var3.a, arrayListK)) {
                    jv1Var = jv1Var3;
                    break;
                }
            }
        } else {
            jv1Var = this.s;
        }
        if (jv1Var != null) {
            jv1Var.d(ea2Var);
            return jv1Var;
        }
        jv1 jv1VarJ2 = j(arrayListK, false, ea2Var, z);
        if (!this.f) {
            this.s = jv1VarJ2;
        }
        this.m.add(jv1VarJ2);
        return jv1VarJ2;
    }

    @Override // defpackage.ia2
    public final void c() throws wj9 {
        gk2 ww1Var;
        m(true);
        int i = this.p;
        this.p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.q == null) {
            UUID uuid = this.b;
            this.c.getClass();
            try {
                try {
                    ww1Var = new yy2(uuid);
                } catch (wj9 unused) {
                    r55.M("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    ww1Var = new ww1();
                }
                this.q = ww1Var;
                ww1Var.q(new kv1(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new wj9(e);
            } catch (Exception e2) {
                throw new wj9(e2);
            }
        }
        if (this.l == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((jv1) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    @Override // defpackage.ia2
    public final ba2 d(ea2 ea2Var, jx2 jx2Var) {
        m(false);
        w02.L(this.p > 0);
        this.t.getClass();
        return b(this.t, ea2Var, jx2Var, true);
    }

    @Override // defpackage.ia2
    public final ha2 e(ea2 ea2Var, jx2 jx2Var) {
        w02.L(this.p > 0);
        this.t.getClass();
        mv1 mv1Var = new mv1(this, ea2Var);
        Handler handler = this.u;
        handler.getClass();
        handler.post(new fb((Object) mv1Var, (Object) jx2Var, (byte) 20));
        return mv1Var;
    }

    @Override // defpackage.ia2
    public final void f(Looper looper, wh6 wh6Var) {
        synchronized (this) {
            try {
                Looper looper2 = this.t;
                if (looper2 == null) {
                    this.t = looper;
                    this.u = new Handler(looper);
                } else {
                    w02.L(looper2 == looper);
                    this.u.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.w = wh6Var;
    }

    @Override // defpackage.ia2
    public final int g(jx2 jx2Var) {
        m(false);
        gk2 gk2Var = this.q;
        gk2Var.getClass();
        int iD = gk2Var.D();
        z92 z92Var = jx2Var.s;
        if (z92Var == null) {
            int iF = tj5.f(jx2Var.o);
            int i = 0;
            while (true) {
                int[] iArr = this.g;
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == iF) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.v == null) {
            UUID uuid = this.b;
            if (k(z92Var, uuid, true).isEmpty()) {
                if (z92Var.h0 == 1 && z92Var.X[0].a(di0.c)) {
                    r55.p0("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = z92Var.Z;
            if (str != null && !"cenc".equals(str) && !"cbcs".equals(str) && ("cbc1".equals(str) || "cens".equals(str))) {
                return 1;
            }
        }
        return iD;
    }

    public final jv1 i(List list, boolean z, ea2 ea2Var) {
        this.q.getClass();
        boolean z2 = this.h | z;
        gk2 gk2Var = this.q;
        byte[] bArr = this.v;
        Looper looper = this.t;
        looper.getClass();
        wh6 wh6Var = this.w;
        wh6Var.getClass();
        jv1 jv1Var = new jv1(this.b, gk2Var, this.i, this.k, list, z2, z, bArr, this.e, this.d, looper, this.j, wh6Var);
        jv1Var.d(ea2Var);
        if (this.l != -9223372036854775807L) {
            jv1Var.d(null);
        }
        return jv1Var;
    }

    public final jv1 j(List list, boolean z, ea2 ea2Var, boolean z2) {
        jv1 jv1VarI = i(list, z, ea2Var);
        boolean zH = h(jv1VarI);
        int i = this.l;
        Set set = this.o;
        if (zH && !set.isEmpty()) {
            jj9 jj9VarH = qm3.k(set).iterator();
            while (jj9VarH.hasNext()) {
                ((ba2) jj9VarH.next()).c(null);
            }
            jv1VarI.c(ea2Var);
            if (i != -9223372036854775807L) {
                jv1VarI.c(null);
            }
            jv1VarI = i(list, z, ea2Var);
        }
        if (h(jv1VarI) && z2) {
            Set set2 = this.n;
            if (!set2.isEmpty()) {
                jj9 jj9VarH2 = qm3.k(set2).iterator();
                while (jj9VarH2.hasNext()) {
                    ((mv1) jj9VarH2.next()).a();
                }
                if (!set.isEmpty()) {
                    jj9 jj9VarH3 = qm3.k(set).iterator();
                    while (jj9VarH3.hasNext()) {
                        ((ba2) jj9VarH3.next()).c(null);
                    }
                }
                jv1VarI.c(ea2Var);
                if (i != -9223372036854775807L) {
                    jv1VarI.c(null);
                }
                return i(list, z, ea2Var);
            }
        }
        return jv1VarI;
    }

    public final void l() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            gk2 gk2Var = this.q;
            gk2Var.getClass();
            gk2Var.a();
            this.q = null;
        }
    }

    public final void m(boolean z) {
        if (z && this.t == null) {
            r55.q0("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        looper.getClass();
        if (threadCurrentThread != looper.getThread()) {
            r55.q0("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }
}
