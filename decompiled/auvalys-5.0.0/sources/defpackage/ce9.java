package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseArray;
import java.io.File;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ce9 {
    public RuntimeException A;
    public int B;
    public int C;
    public boolean D;
    public final Context a;
    public final yf1 b;
    public final boolean c;
    public final eq d;
    public final or1 e;
    public final dx8 f;
    public final zw8 g;
    public final long h;
    public final HandlerThread i;
    public final dx8 j;
    public final ArrayList k;
    public final Object l;
    public final aj0 m;
    public final ArrayList n;
    public final xr5 o;
    public final ug1 p;
    public final Object q;
    public final Object r;
    public final bz s;
    public final Object t;
    public final fm3 u;
    public final int v;
    public final boolean w;
    public boolean x;
    public long y;
    public int z;

    /* JADX WARN: Type inference failed for: r1v0, types: [ce9, java.lang.Object] */
    public ce9(Context context, yf1 yf1Var, td9 td9Var, yw ywVar, zh0 zh0Var, cr9 cr9Var, x61 x61Var, fm3 fm3Var, int i, xr5 xr5Var, or1 or1Var, w30 w30Var, dx8 dx8Var, qi0 qi0Var, zw8 zw8Var, long j, LogSessionId logSessionId, boolean z) {
        LogSessionId logSessionId2;
        yw lu1Var;
        yf1 yf1Var2 = yf1Var;
        zw8 zw8Var2 = zw8Var;
        ?? obj = new Object();
        obj.a = context;
        obj.b = yf1Var2;
        obj.d = new eq(x61Var, (byte) 13);
        obj.u = fm3Var;
        obj.v = i;
        obj.e = or1Var;
        obj.f = dx8Var;
        obj.g = zw8Var2;
        obj.h = j;
        obj.o = xr5Var;
        obj.w = z;
        r55.V("TransformerInternal", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.10.1] [" + ao9.a + "]");
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        obj.i = handlerThread;
        handlerThread.start();
        obj.k = new ArrayList();
        Looper looper = handlerThread.getLooper();
        obj.l = new Object();
        aj0 aj0Var = new aj0();
        aj0Var.X = new ArrayList();
        for (int i2 = 0; i2 < yf1Var2.b.size(); i2++) {
            ((ArrayList) aj0Var.X).add(new ae9());
        }
        aj0Var.Y = new SparseArray();
        aj0Var.Z = new SparseArray();
        aj0Var.h0 = new SparseArray();
        fm3 fm3Var2 = yf1Var2.b;
        obj.m = aj0Var;
        if (ywVar == null) {
            logSessionId2 = logSessionId;
            lu1Var = new lu1(context, new ii(new yq3(context)), zw8Var2, logSessionId2);
        } else {
            logSessionId2 = logSessionId;
            lu1Var = ywVar;
        }
        int i3 = 0;
        ce9 ce9Var = obj;
        while (i3 < fm3Var2.size()) {
            kc2 kc2Var = new kc2(ce9Var, i3, yf1Var2, td9Var, zh0Var, cr9Var, w30Var, qi0Var, logSessionId2);
            ce9 ce9Var2 = ce9Var;
            int i4 = i3;
            yf1 yf1Var3 = yf1Var2;
            zw8 zw8Var3 = zw8Var2;
            ce9Var2.k.add(new jx7((wc2) fm3Var2.get(i4), lu1Var, new oj2(td9Var.d, yf1Var3.g), kc2Var, zw8Var3, looper));
            ce9Var2.z++;
            int i5 = i4 + 1;
            logSessionId2 = logSessionId;
            zw8Var2 = zw8Var3;
            ce9Var = ce9Var2;
            yf1Var2 = yf1Var3;
            i3 = i5;
        }
        ce9 ce9Var3 = ce9Var;
        zw8 zw8Var4 = zw8Var2;
        ce9Var3.c = ce9Var3.z != fm3Var2.size();
        ce9Var3.q = new Object();
        ce9Var3.p = new ug1();
        ce9Var3.r = new Object();
        ce9Var3.s = new bz();
        ce9Var3.t = new Object();
        ce9Var3.n = new ArrayList();
        ce9Var3.j = zw8Var4.a(looper, new al4(ce9Var3, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0163 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() throws gm2 {
        int i;
        int iS;
        int i2 = 0;
        int i3 = 0;
        while (i3 < this.n.size()) {
            while (true) {
                fn7 fn7Var = (fn7) this.n.get(i3);
                if (fn7Var.d) {
                    if (fn7Var.l()) {
                        i = i3;
                        ut1 ut1VarJ = fn7Var.j();
                        if (ut1VarJ != null) {
                            try {
                                xr5 xr5Var = fn7Var.a;
                                int i4 = fn7Var.b;
                                ByteBuffer byteBuffer = ut1VarJ.i0;
                                byteBuffer.getClass();
                                if (xr5Var.d(i4, byteBuffer, ut1VarJ.c(1), ut1VarJ.k0)) {
                                    fn7Var.o();
                                }
                            } catch (ur5 e) {
                                throw new gm2("Muxer error", e, 7001, 0);
                            }
                        }
                    } else {
                        xr5 xr5Var2 = fn7Var.a;
                        int i5 = fn7Var.b;
                        if (!xr5Var2.f || xr5Var2.d.indexOfKey(i5) < 0) {
                            i = i3;
                        } else {
                            wr5 wr5Var = (wr5) xr5Var2.d.get(i5);
                            xr5Var2.j = Math.max(0L, Math.min(xr5Var2.j, wr5Var.c));
                            xr5Var2.k = Math.max(xr5Var2.k, wr5Var.f);
                            or1 or1Var = xr5Var2.c;
                            jx2 jx2Var = wr5Var.a;
                            long j = wr5Var.f;
                            if (j > 0) {
                                i = i3;
                                long j2 = wr5Var.d;
                                if (j2 > 0) {
                                    long j3 = wr5Var.c;
                                    if (j != j3) {
                                        iS = (int) ao9.S(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    }
                                    int i6 = wr5Var.e;
                                    jm2 jm2Var = ((zv1) or1Var.Y).s;
                                    String str = jx2Var.o;
                                    if (i5 != 1) {
                                        jm2Var.h = str;
                                        int i7 = jx2Var.G;
                                        w02.A(i7 > 0 || i7 == -1);
                                        jm2Var.e = i7;
                                        int i8 = jx2Var.H;
                                        w02.A(i8 > 0 || i8 == -2147483647);
                                        jm2Var.f = i8;
                                        w02.A(iS > 0 || iS == -2147483647);
                                        jm2Var.d = iS;
                                    } else if (i5 == 2) {
                                        jm2Var.o = str;
                                        int i9 = jx2Var.v;
                                        w02.A(i9 > 0 || i9 == -1);
                                        jm2Var.l = i9;
                                        int i10 = jx2Var.w;
                                        w02.A(i10 > 0 || i10 == -1);
                                        jm2Var.k = i10;
                                        jm2Var.j = jx2Var.E;
                                        w02.A(iS > 0 || iS == -2147483647);
                                        jm2Var.i = iS;
                                        w02.A(i6 >= 0);
                                        jm2Var.m = i6;
                                    }
                                    ao9.A(i5);
                                    LinkedHashMap linkedHashMap = et1.a;
                                    synchronized (et1.class) {
                                    }
                                    if (xr5Var2.m != 1) {
                                        xr5Var2.d.delete(i5);
                                        if (xr5Var2.d.size() == 0) {
                                            xr5Var2.g = true;
                                            et1.a();
                                        }
                                    } else if (i5 == 2) {
                                        xr5Var2.n = true;
                                    } else if (i5 == 1) {
                                        xr5Var2.o = true;
                                    }
                                    long jZ = ao9.Z(xr5Var2.k - xr5Var2.j);
                                    if (xr5Var2.m == 1 && xr5Var2.n && (xr5Var2.o || xr5Var2.s == 1)) {
                                        or1 or1Var2 = xr5Var2.c;
                                        long length = new File(xr5Var2.a).length();
                                        or1Var2.m(jZ, length > 0 ? length : -1L);
                                    } else if (xr5Var2.g) {
                                        or1 or1Var3 = xr5Var2.c;
                                        long length2 = new File(xr5Var2.a).length();
                                        or1Var3.m(jZ, length2 > 0 ? length2 : -1L);
                                    }
                                }
                            } else {
                                i = i3;
                            }
                            iS = -2147483647;
                            int i62 = wr5Var.e;
                            jm2 jm2Var2 = ((zv1) or1Var.Y).s;
                            String str2 = jx2Var.o;
                            if (i5 != 1) {
                            }
                            ao9.A(i5);
                            LinkedHashMap linkedHashMap2 = et1.a;
                            synchronized (et1.class) {
                            }
                        }
                    }
                    if (fn7Var.l() || !fn7Var.m()) {
                        break;
                    }
                } else {
                    jx2 jx2VarK = fn7Var.k();
                    if (jx2VarK != null) {
                        if (fn7Var.c != null) {
                            ix2 ix2VarA = jx2VarK.a();
                            ix2VarA.k = fn7Var.c;
                            jx2VarK = new jx2(ix2VarA);
                        }
                        if (!fn7Var.a.c(jx2VarK.o)) {
                            String strC = o95.c(jx2VarK);
                            if (fn7Var.a.c(strC)) {
                                ix2 ix2VarA2 = jx2VarK.a();
                                ix2VarA2.n = tj5.k(strC);
                                jx2VarK = new jx2(ix2VarA2);
                            }
                        }
                        try {
                            fn7Var.a.a(jx2VarK);
                            fn7Var.d = true;
                            if (fn7Var.l()) {
                            }
                            if (fn7Var.l()) {
                            }
                        } catch (ur5 e2) {
                            throw new gm2("Muxer error", e2, 7001, i2);
                        } catch (vr5 e3) {
                            throw new gm2("Muxer error", e3, 7003, i2);
                        }
                    }
                    i = i3;
                    if (fn7Var.l()) {
                        break;
                    }
                }
                i3 = i;
                i2 = 0;
            }
            i3 = i + 1;
            i2 = 0;
        }
        if (!this.D) {
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (i13 >= this.k.size()) {
                    synchronized (this.r) {
                        this.B = 2;
                        this.C = i11 / i12;
                        break;
                    }
                }
                ((wc2) this.b.b.get(i13)).getClass();
                this.s.a = 0;
                int iF = ((jx7) this.k.get(i13)).f(this.s);
                if (iF != 2) {
                    synchronized (this.r) {
                        this.B = iF;
                        this.C = 0;
                    }
                    break;
                } else {
                    i11 += this.s.a;
                    i12++;
                    i13++;
                }
            }
        }
        xr5 xr5Var3 = this.o;
        if (xr5Var3.g) {
            return;
        }
        if (xr5Var3.m == 1 && xr5Var3.n && (xr5Var3.o || xr5Var3.s == 1)) {
            return;
        }
        this.j.i(3, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf A[Catch: RuntimeException -> 0x00d9, ur5 -> 0x00e4, TryCatch #5 {RuntimeException -> 0x00d9, ur5 -> 0x00e4, blocks: (B:34:0x00b0, B:44:0x00ca, B:47:0x00cf, B:49:0x00d5, B:42:0x00be), top: B:81:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5 A[Catch: RuntimeException -> 0x00d9, ur5 -> 0x00e4, TRY_LEAVE, TryCatch #5 {RuntimeException -> 0x00d9, ur5 -> 0x00e4, blocks: (B:34:0x00b0, B:44:0x00ca, B:47:0x00cf, B:49:0x00d5, B:42:0x00be), top: B:81:0x00b0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, gm2 gm2Var) throws Exception {
        xr5 xr5Var;
        char c;
        tr5 tr5Var;
        cm3 cm3Var = new cm3(4);
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            jx7 jx7Var = (jx7) this.k.get(i2);
            jx7Var.i();
            cm3Var.d(jx7Var.i.f());
        }
        boolean z = i == 1;
        boolean z2 = this.D;
        gm2 gm2Var2 = null;
        if (!z2) {
            synchronized (this.t) {
                this.D = true;
            }
            r55.V("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + ao9.a + "] [" + gc5.b() + "]");
            for (int i3 = 0; i3 < this.n.size(); i3++) {
                try {
                    ((fn7) this.n.get(i3)).n();
                } catch (RuntimeException e) {
                    if (gm2Var2 == null) {
                        gm2Var2 = gm2.d(e);
                        this.A = e;
                    }
                }
            }
            for (int i4 = 0; i4 < this.k.size(); i4++) {
                try {
                    ((jx7) this.k.get(i4)).a();
                } catch (RuntimeException e2) {
                    if (gm2Var2 == null) {
                        gm2Var2 = gm2.d(e2);
                        this.A = e2;
                    }
                }
            }
            try {
                xr5Var = this.o;
            } catch (RuntimeException e3) {
                if (gm2Var2 == null) {
                    gm2 gm2VarD = gm2.d(e3);
                    this.A = e3;
                    gm2Var2 = gm2VarD;
                }
            } catch (ur5 e4) {
                if (gm2Var2 == null) {
                    gm2Var2 = new gm2("Muxer error", e4, 7001, 0);
                    this.A = new RuntimeException(e4);
                }
            }
            if (i != 0) {
                if (i == 1) {
                    c = 1;
                } else {
                    c = 2;
                    if (i != 2) {
                        qi0.p(u06.k(i, "Unexpected end reason "));
                        c = 0;
                    }
                }
                if (c == 0 || xr5Var.m != 1) {
                    xr5Var.f = false;
                    tr5Var = xr5Var.l;
                    if (tr5Var != null) {
                        tr5Var.close();
                    }
                }
                dx8 dx8Var = this.j;
                HandlerThread handlerThread = this.i;
                Objects.requireNonNull(handlerThread);
                dx8Var.f(new o89(handlerThread, (byte) 1));
            } else {
                c = 0;
                if (c == 0) {
                    xr5Var.f = false;
                    tr5Var = xr5Var.l;
                    if (tr5Var != null) {
                    }
                    dx8 dx8Var2 = this.j;
                    HandlerThread handlerThread2 = this.i;
                    Objects.requireNonNull(handlerThread2);
                    dx8Var2.f(new o89(handlerThread2, (byte) 1));
                }
            }
        }
        if (z) {
            this.p.e();
            return;
        }
        if (gm2Var == null) {
            gm2Var = gm2Var2;
        }
        if (gm2Var == null) {
            if (z2) {
                return;
            }
            w02.L(this.f.a.post(new vl5((Object) this, (Object) cm3Var, (byte) 18)));
            return;
        }
        if (z2) {
            r55.q0("TransformerInternal", "Export error after export ended", gm2Var);
        } else {
            w02.L(this.f.a.post(new g0((Object) this, (Object) cm3Var, (Object) gm2Var, (byte) 28)));
        }
    }

    public final void c(gm2 gm2Var) {
        synchronized (this.t) {
            try {
                if (this.D) {
                    r55.q0("TransformerInternal", "Export error after export ended", gm2Var);
                } else {
                    d();
                    this.j.d(gm2Var, 4, 2, 0).b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        w02.K("Internal thread is dead.", this.i.isAlive());
    }
}
