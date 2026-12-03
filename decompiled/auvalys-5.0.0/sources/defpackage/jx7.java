package defpackage;

import android.graphics.Bitmap;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jx7 implements ax, zw {
    public static final jx2 A;
    public static final jx2 B;
    public final jd7 a;
    public final qm3 b;
    public final ya4 c;
    public final oj2 d;
    public final kc2 e;
    public final dx8 f;
    public final HashMap g;
    public final HashMap h;
    public final cm3 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public ax n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public jx2 t;
    public jx2 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        ix2 ix2Var = new ix2();
        ix2Var.n = tj5.k("audio/mp4a-latm");
        ix2Var.G = 44100;
        ix2Var.F = 2;
        A = new jx2(ix2Var);
        ix2 ix2Var2 = new ix2();
        ix2Var2.u = 1;
        ix2Var2.v = 1;
        ix2Var2.n = tj5.k("image/raw");
        ix2Var2.D = v81.i;
        B = new jx2(ix2Var2);
    }

    public jx7(wc2 wc2Var, yw ywVar, oj2 oj2Var, kc2 kc2Var, zw8 zw8Var, Looper looper) {
        qm3 qm3Var = wc2Var.b;
        this.b = qm3Var;
        jd7 jd7VarF = wc2Var.a;
        if (!qm3Var.contains(-2)) {
            cm3 cm3Var = new cm3(4);
            xt2 xt2VarListIterator = jd7VarF.listIterator(0);
            while (xt2VarListIterator.hasNext()) {
                vc2 vc2Var = (vc2) xt2VarListIterator.next();
                if (vc2.d(vc2Var.a)) {
                    cm3Var.c(vc2Var);
                } else {
                    uc2 uc2VarA = vc2Var.a();
                    uc2VarA.b = vc2Var.b || !qm3Var.contains(1);
                    uc2VarA.c = vc2Var.c || !qm3Var.contains(2);
                    cm3Var.c(new vc2(uc2VarA));
                }
            }
            jd7VarF = cm3Var.f();
        }
        this.a = jd7VarF;
        ya4 ya4Var = new ya4();
        ya4Var.Y = this;
        ya4Var.X = ywVar;
        this.c = ya4Var;
        this.d = oj2Var;
        this.e = kc2Var;
        this.f = zw8Var.a(looper, null);
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new cm3(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = ya4Var.C((vc2) jd7VarF.get(0), looper, this, oj2Var);
    }

    @Override // defpackage.ax
    public final void a() {
        this.n.a();
        this.v = true;
    }

    @Override // defpackage.zw
    public final void b(gm2 gm2Var) {
        this.e.b(gm2Var);
    }

    @Override // defpackage.zw
    public final void c(int i) {
        this.j.set(i);
        this.k.set(i);
    }

    @Override // defpackage.ax
    public final im3 e() {
        return this.n.e();
    }

    @Override // defpackage.ax
    public final int f(bz bzVar) {
        int iF = this.n.f(bzVar);
        int i = this.a.h0;
        if (i == 1 || iF == 0) {
            return iF;
        }
        int iO = ao9.O(this.m, i);
        if (iF == 2) {
            iO += bzVar.a / i;
        }
        bzVar.a = iO;
        return 2;
    }

    @Override // defpackage.zw
    public final void g(long j) {
        w02.y(this.m, "Could not retrieve required duration for EditedMediaItem %s", j != -9223372036854775807L || k());
        this.x = ((vc2) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.h0 == 1) {
            this.e.getClass();
        }
    }

    @Override // defpackage.zw
    public final boolean h(int i, jx2 jx2Var) {
        boolean z;
        boolean z2;
        boolean z3 = jl8.f(jx2Var.o) == 1;
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
        }
        if (z3) {
            this.t = jx2Var;
        } else {
            this.u = jx2Var;
        }
        if (!this.l) {
            boolean z4 = z3 ? this.p : this.q;
            if (z4) {
                return z4;
            }
            w02.A((i & 1) != 0);
            return z4;
        }
        if (this.j.get() == 1) {
            boolean z5 = this.b.contains(1) && !z3;
            if (this.b.contains(2) && z3) {
                z2 = true;
                z = z5;
            } else {
                z2 = false;
                z = z5;
            }
        } else {
            z = false;
            z2 = false;
        }
        if (!this.o) {
            this.e.c(this.j.get() + ((z || z2) ? 1 : 0));
            this.o = true;
        }
        boolean zH = this.e.h(i, jx2Var);
        if (z3) {
            this.p = zH;
        } else {
            this.q = zH;
        }
        if (z) {
            this.e.h(2, A);
            this.p = true;
        }
        if (z2) {
            this.e.h(2, B);
            this.q = true;
        }
        return zH;
    }

    public final void i() {
        int i = this.r;
        jd7 jd7Var = this.a;
        int i2 = jd7Var.h0 * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            im3 im3VarE = this.n.e();
            this.i.c(new km2(this.w, this.t, this.u, (String) im3VarE.get(1), (String) im3VarE.get(2)));
            this.s++;
        }
    }

    public final void j(Bitmap bitmap) {
        ix7 ix7Var = (ix7) this.g.get(2);
        ix7Var.getClass();
        if (ix7Var.a.d(bitmap, new mi1(this.w, 30.0f, 0).a()) == 1) {
            ix7Var.e();
            return;
        }
        dx8 dx8Var = this.f;
        dx8Var.a.postDelayed(new vl5(this, bitmap, (byte) 12), 10L);
    }

    public final boolean k() {
        return this.m == this.a.h0 - 1;
    }

    public final void l(int i, jx2 jx2Var) {
        zz5 zz5Var = (zz5) this.h.get(Integer.valueOf(i));
        if (zz5Var == null) {
            return;
        }
        vc2 vc2Var = (vc2) this.a.get(this.m);
        long j = this.w;
        if (vc2.d(vc2Var.a) && i == 1) {
            jx2Var = null;
        }
        zz5Var.b(vc2Var, j, jx2Var, k());
    }

    @Override // defpackage.zw
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final ix7 d(jx2 jx2Var) {
        ix7 ix7Var;
        int iF = jl8.f(jx2Var.o);
        ao9.A(iF);
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
        }
        if (this.l) {
            if (iF == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            en7 en7VarD = this.e.d(jx2Var);
            if (en7VarD == null) {
                return null;
            }
            ix7Var = new ix7(this, en7VarD, iF);
            this.g.put(Integer.valueOf(iF), ix7Var);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && iF == 2) {
                    kc2 kc2Var = this.e;
                    ix2 ix2VarA = A.a();
                    ix2VarA.n = tj5.k("audio/raw");
                    ix2VarA.H = 2;
                    en7 en7VarD2 = kc2Var.d(new jx2(ix2VarA));
                    en7VarD2.getClass();
                    this.g.put(1, new ix7(this, en7VarD2, 1));
                } else if (this.b.contains(2) && iF == 1) {
                    en7 en7VarD3 = this.e.d(B);
                    en7VarD3.getClass();
                    this.g.put(2, new ix7(this, en7VarD3, 2));
                }
            }
        } else {
            String str = iF == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            ix7Var = (ix7) this.g.get(Integer.valueOf(iF));
            w02.F(str, ix7Var);
        }
        l(iF, jx2Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (iF == 1) {
                l(2, B);
                this.k.incrementAndGet();
                this.f.f(new zm2(this, (byte) 22));
                return ix7Var;
            }
            l(1, null);
        }
        return ix7Var;
    }

    @Override // defpackage.ax
    public final void start() {
        this.n.start();
        if (this.a.h0 <= 1) {
            return;
        }
        this.e.getClass();
    }
}
