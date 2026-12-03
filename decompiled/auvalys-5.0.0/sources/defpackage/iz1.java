package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLDisplay;
import android.os.Build;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iz1 implements er9 {
    public static final /* synthetic */ int z = 0;
    public final Context b;
    public final z33 c;
    public final boolean d;
    public final EGLDisplay e;
    public final hb2 f;
    public final ar9 g;
    public final dr9 h;
    public final Executor i;
    public final boolean j;
    public final xp2 k;
    public final ug1 m;
    public final ug1 n;
    public hz1 o;
    public hz1 p;
    public boolean q;
    public final v81 t;
    public final qi0 u;
    public final ye7 v;
    public volatile my2 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final ArrayList l = new ArrayList();

    static {
        gc5.a("media3.effect");
    }

    public iz1(Context context, z33 z33Var, boolean z2, EGLDisplay eGLDisplay, hb2 hb2Var, ar9 ar9Var, dr9 dr9Var, Executor executor, xp2 xp2Var, boolean z3, v81 v81Var, qi0 qi0Var, ye7 ye7Var) {
        this.b = context;
        this.c = z33Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = hb2Var;
        this.g = ar9Var;
        this.h = dr9Var;
        this.i = executor;
        this.j = z3;
        this.t = v81Var;
        this.v = ye7Var;
        this.u = qi0Var;
        this.k = xp2Var;
        ug1 ug1Var = new ug1();
        this.m = ug1Var;
        ug1Var.e();
        ug1 ug1Var2 = new ug1();
        this.n = ug1Var2;
        ug1Var2.e();
        r81 r81Var = new r81();
        r81Var.i0 = this;
        r81Var.X = executor;
        r81Var.Y = dr9Var;
        r81Var.Z = ar9Var;
        r81Var.h0 = ye7Var;
        xp2Var.h.h();
        xp2Var.w = r81Var;
    }

    public static void a(z33 z33Var, jd7 jd7Var, xp2 xp2Var, ar9 ar9Var, dr9 dr9Var, Executor executor) {
        ArrayList arrayList = new ArrayList(jd7Var);
        arrayList.add(xp2Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            g43 g43Var = (g43) arrayList.get(i);
            i++;
            g43 g43Var2 = (g43) arrayList.get(i);
            eq eqVar = new eq(z33Var, g43Var, g43Var2, ar9Var);
            g43Var.c(eqVar);
            g43Var.g(executor, new bz1(dr9Var, (byte) 0));
            g43Var2.h(eqVar);
        }
    }

    public static jd7 d(Context context, jd7 jd7Var, v81 v81Var, xp2 xp2Var) {
        cm3 cm3Var = new cm3(4);
        cm3 cm3Var2 = new cm3(4);
        cm3 cm3Var3 = new cm3(4);
        for (int i = 0; i < jd7Var.h0; i++) {
            cd2 cd2Var = (cd2) jd7Var.get(i);
            w02.z("DefaultVideoFrameProcessor only supports GlEffects", cd2Var instanceof y33);
            y33 y33Var = (y33) cd2Var;
            if (y33Var instanceof m75) {
                cm3Var2.c((m75) y33Var);
            } else {
                boolean zH = v81.h(v81Var);
                jd7 jd7VarF = cm3Var2.f();
                jd7 jd7VarF2 = cm3Var3.f();
                if (!jd7VarF.isEmpty() || !jd7VarF2.isEmpty()) {
                    jd7 jd7Var2 = tx1.w;
                    cm3Var.c(new tx1(tx1.l(context, R.raw.vertex_shader_transformation_es2, jd7VarF2.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), fm3.k(jd7VarF), fm3.k(jd7VarF2), zH));
                    cm3Var2 = new cm3(4);
                    cm3Var3 = new cm3(4);
                }
                cm3Var.c(y33Var.b(context, zH));
            }
        }
        jd7 jd7VarF3 = cm3Var2.f();
        jd7 jd7VarF4 = cm3Var3.f();
        xp2Var.h.h();
        ArrayList arrayList = xp2Var.b;
        arrayList.clear();
        arrayList.addAll(jd7VarF3);
        ArrayList arrayList2 = xp2Var.c;
        arrayList2.clear();
        arrayList2.addAll(jd7VarF4);
        xp2Var.x = true;
        return cm3Var.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa A[Catch: all -> 0x009b, LOOP:0: B:52:0x00a0->B:55:0x00aa, LOOP_END, TRY_ENTER, TryCatch #1 {all -> 0x009b, blocks: (B:46:0x0090, B:65:0x0126, B:67:0x012a, B:68:0x012d, B:69:0x0144, B:71:0x0146, B:73:0x0154, B:76:0x016c, B:75:0x0160, B:82:0x0177, B:52:0x00a0, B:55:0x00aa, B:56:0x00b6, B:58:0x00ca, B:59:0x00d4, B:62:0x00f2, B:64:0x0104, B:63:0x00f8, B:70:0x0145), top: B:92:0x0090, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ca A[Catch: all -> 0x009b, TryCatch #1 {all -> 0x009b, blocks: (B:46:0x0090, B:65:0x0126, B:67:0x012a, B:68:0x012d, B:69:0x0144, B:71:0x0146, B:73:0x0154, B:76:0x016c, B:75:0x0160, B:82:0x0177, B:52:0x00a0, B:55:0x00aa, B:56:0x00b6, B:58:0x00ca, B:59:0x00d4, B:62:0x00f2, B:64:0x0104, B:63:0x00f8, B:70:0x0145), top: B:92:0x0090, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f2 A[Catch: all -> 0x009b, TRY_ENTER, TryCatch #1 {all -> 0x009b, blocks: (B:46:0x0090, B:65:0x0126, B:67:0x012a, B:68:0x012d, B:69:0x0144, B:71:0x0146, B:73:0x0154, B:76:0x016c, B:75:0x0160, B:82:0x0177, B:52:0x00a0, B:55:0x00aa, B:56:0x00b6, B:58:0x00ca, B:59:0x00d4, B:62:0x00f2, B:64:0x0104, B:63:0x00f8, B:70:0x0145), top: B:92:0x0090, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8 A[Catch: all -> 0x009b, TryCatch #1 {all -> 0x009b, blocks: (B:46:0x0090, B:65:0x0126, B:67:0x012a, B:68:0x012d, B:69:0x0144, B:71:0x0146, B:73:0x0154, B:76:0x016c, B:75:0x0160, B:82:0x0177, B:52:0x00a0, B:55:0x00aa, B:56:0x00b6, B:58:0x00ca, B:59:0x00d4, B:62:0x00f2, B:64:0x0104, B:63:0x00f8, B:70:0x0145), top: B:92:0x0090, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b6 A[EDGE_INSN: B:95:0x00b6->B:56:0x00b6 BREAK  A[LOOP:0: B:52:0x00a0->B:55:0x00aa], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(hz1 hz1Var, boolean z2) {
        int i;
        int size;
        ArrayList arrayList;
        qi0 qi0Var;
        ye7 ye7Var;
        v81 v81Var = hz1Var.b.E;
        v81Var.getClass();
        v81 v81Var2 = this.t;
        byte b = 0;
        boolean z3 = true;
        if (v81.h(v81Var)) {
            w02.A(v81Var.a == 6);
        }
        if (v81.h(v81Var) || v81.h(v81Var2)) {
            try {
                if (k75.R() != 3) {
                    throw new vq9("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (k43 e) {
                throw vq9.a(-9223372036854775807L, e);
            }
        }
        w02.A(v81Var.f());
        w02.A(v81Var.c != 1);
        boolean zF = v81Var2.f();
        int i2 = v81Var2.a;
        int i3 = v81Var2.c;
        w02.A(zF);
        w02.A(i3 != 1);
        if (v81.h(v81Var) != v81.h(v81Var2)) {
            if ((v81Var.a != 6 || i2 == 6 || !v81.h(v81Var) || (i3 != 10 && i3 != 3)) && (!v81Var.equals(v81.i) || i2 != 6 || !v81.h(v81Var2))) {
                z3 = false;
            }
            w02.A(z3);
        }
        this.n.d();
        if (z2) {
            i = 0;
            while (true) {
                size = this.l.size();
                arrayList = this.l;
                if (i < size) {
                }
                ((g43) arrayList.get(i)).a();
                i++;
            }
            arrayList.clear();
            cm3 cm3Var = new cm3(4);
            cm3Var.d(hz1Var.c);
            qi0Var = this.u;
            if (qi0Var != qi0.Z) {
            }
            this.l.addAll(d(this.b, cm3Var.f(), this.t, this.k));
            cm3 cm3Var2 = new cm3(4);
            ye7Var = this.v;
            hb2 hb2Var = this.f;
            if (ye7Var == null) {
            }
            cm3Var2.d(this.l);
            a(this.c, cm3Var2.f(), this.k, this.g, this.h, this.i);
            this.r.clear();
            this.r.addAll(hz1Var.c);
        } else {
            try {
                if (!this.r.equals(hz1Var.c)) {
                    i = 0;
                    while (true) {
                        size = this.l.size();
                        arrayList = this.l;
                        if (i < size) {
                            break;
                        }
                        ((g43) arrayList.get(i)).a();
                        i++;
                    }
                    arrayList.clear();
                    cm3 cm3Var3 = new cm3(4);
                    cm3Var3.d(hz1Var.c);
                    qi0Var = this.u;
                    if (qi0Var != qi0.Z) {
                        cm3Var3.c(new ft1(qi0Var, this.t, b));
                    }
                    this.l.addAll(d(this.b, cm3Var3.f(), this.t, this.k));
                    cm3 cm3Var22 = new cm3(4);
                    ye7Var = this.v;
                    hb2 hb2Var2 = this.f;
                    if (ye7Var == null) {
                        hb2Var2.i = ye7Var;
                        cm3Var22.c(ye7Var);
                    } else {
                        hb2Var2.i = (g43) d6.F(this.l, this.k);
                    }
                    cm3Var22.d(this.l);
                    a(this.c, cm3Var22.f(), this.k, this.g, this.h, this.i);
                    this.r.clear();
                    this.r.addAll(hz1Var.c);
                }
            } catch (Throwable th) {
                this.n.e();
                throw th;
            }
        }
        ye7 ye7Var2 = this.v;
        if (ye7Var2 != null) {
            ye7Var2.l();
        }
        this.f.f(hz1Var.a, new my2(hz1Var.b, hz1Var.d));
        this.m.e();
        synchronized (this.s) {
        }
        this.i.execute(new x0(this, hz1Var));
        hz1 hz1Var2 = this.o;
        if (hz1Var2 == null || hz1Var.b.z != hz1Var2.b.z) {
            this.i.execute(new fb((Object) this, (Object) hz1Var, (byte) 23));
        }
        this.o = hz1Var;
        this.n.e();
    }

    public final void c() {
        hz1 hz1Var;
        this.g.h();
        synchronized (this.s) {
            try {
                hz1Var = this.p;
                if (hz1Var != null) {
                    this.p = null;
                } else {
                    hz1Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hz1Var != null) {
            b(hz1Var, false);
        }
    }

    public final void e() throws ExecutionException, InterruptedException, TimeoutException {
        final byte b = 1;
        try {
            this.n.a();
            final byte b2 = 0;
            this.x = false;
            g89 g89Var = (g89) this.f.j;
            if (g89Var != null) {
                g89Var.getClass();
                g89Var.a();
                this.g.a();
                g89Var.i();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                cz1 cz1Var = new cz1(countDownLatch, b2);
                synchronized (g89Var.Y) {
                    g89Var.Z = cz1Var;
                }
                ar9 ar9Var = this.g;
                final xp2 xp2Var = this.k;
                Objects.requireNonNull(xp2Var);
                ar9Var.f(new zq9() { // from class: dz1
                    @Override // defpackage.zq9
                    public final void run() {
                        byte b3 = b2;
                        xp2 xp2Var2 = xp2Var;
                        switch (b3) {
                            case 0:
                                xp2Var2.flush();
                                break;
                            default:
                                i43 i43Var = xp2Var2.o;
                                h89 h89Var = xp2Var2.l;
                                if (i43Var != null) {
                                    ArrayDeque arrayDeque = h89Var.a;
                                    ArrayDeque arrayDeque2 = h89Var.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    xc2 xc2Var = xp2Var2.m;
                                    int i = 0;
                                    xc2Var.b = 0;
                                    xc2Var.c = -1;
                                    xc2Var.d = 0;
                                    xc2 xc2Var2 = xp2Var2.n;
                                    xc2Var2.b = 0;
                                    xc2Var2.c = -1;
                                    xc2Var2.d = 0;
                                    while (true) {
                                        if (i >= (xp2Var2.o == null ? 1 : h89Var.d())) {
                                            break;
                                        } else {
                                            xp2Var2.u.j();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, true);
                countDownLatch.await();
                synchronized (g89Var.Y) {
                    g89Var.Z = null;
                }
                ar9 ar9Var2 = this.g;
                final xp2 xp2Var2 = this.k;
                Objects.requireNonNull(xp2Var2);
                ar9Var2.c(new zq9() { // from class: dz1
                    @Override // defpackage.zq9
                    public final void run() {
                        byte b3 = b;
                        xp2 xp2Var22 = xp2Var2;
                        switch (b3) {
                            case 0:
                                xp2Var22.flush();
                                break;
                            default:
                                i43 i43Var = xp2Var22.o;
                                h89 h89Var = xp2Var22.l;
                                if (i43Var != null) {
                                    ArrayDeque arrayDeque = h89Var.a;
                                    ArrayDeque arrayDeque2 = h89Var.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    xc2 xc2Var = xp2Var22.m;
                                    int i = 0;
                                    xc2Var.b = 0;
                                    xc2Var.c = -1;
                                    xc2Var.d = 0;
                                    xc2 xc2Var2 = xp2Var22.n;
                                    xc2Var2.b = 0;
                                    xc2Var2.c = -1;
                                    xc2Var2.d = 0;
                                    while (true) {
                                        if (i >= (xp2Var22.o == null ? 1 : h89Var.d())) {
                                            break;
                                        } else {
                                            xp2Var22.u.j();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                this.g.c(new ez1(this, b2));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new az1(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, mi1 mi1Var) {
        boolean z2;
        w02.L(!this.x);
        ug1 ug1Var = this.m;
        synchronized (ug1Var) {
            z2 = ug1Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (v81.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            w02.z("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        my2 my2Var = this.w;
        my2Var.getClass();
        g89 g89Var = (g89) this.f.j;
        g89Var.getClass();
        g89Var.e(bitmap, my2Var, mi1Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        w02.L(!this.x);
        w02.F("registerInputStream must be called before registering input frames", this.w);
        ug1 ug1Var = this.m;
        synchronized (ug1Var) {
            z2 = ug1Var.b;
        }
        if (!z2 || this.y) {
            return false;
        }
        g89 g89Var = (g89) this.f.j;
        g89Var.getClass();
        g89Var.g(this.w);
        return true;
    }

    public final void h(int i, long j, jx2 jx2Var, List list) {
        jx2 jx2Var2;
        if (this.y) {
            return;
        }
        byte b = 1;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            qi0.n(String.valueOf(i));
            return;
        }
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
        }
        float f = jx2Var.B;
        if (f > 1.0f) {
            ix2 ix2VarA = jx2Var.a();
            ix2VarA.u = (int) (jx2Var.v * f);
            ix2VarA.A = 1.0f;
            jx2Var2 = new jx2(ix2VarA);
        } else if (f < 1.0f) {
            ix2 ix2VarA2 = jx2Var.a();
            ix2VarA2.v = (int) (jx2Var.w / f);
            ix2VarA2.A = 1.0f;
            jx2Var2 = new jx2(ix2VarA2);
        } else {
            jx2Var2 = jx2Var;
        }
        this.w = new my2(jx2Var2, j);
        try {
            this.m.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new az1(this, e, (byte) 0));
        }
        synchronized (this.s) {
            try {
                hz1 hz1Var = new hz1(i, j, jx2Var, list);
                if (this.q) {
                    this.p = hz1Var;
                    this.m.d();
                    g89 g89Var = (g89) this.f.j;
                    g89Var.getClass();
                    g89Var.o();
                } else {
                    this.q = true;
                    this.m.d();
                    this.g.f(new lv0(this, hz1Var, b), true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        byte b = 1;
        this.y = true;
        try {
            this.g.e(new ez1(this, b));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    public final void j(ct8 ct8Var) throws ExecutionException, TimeoutException {
        xp2 xp2Var = this.k;
        xp2Var.getClass();
        try {
            xp2Var.h.c(new lv0(xp2Var, ct8Var, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            xp2Var.i.execute(new vp2((Object) xp2Var, (Object) e, (byte) 0));
        }
    }

    public final void k() {
        et1.a();
        w02.L(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        g89 g89Var = (g89) this.f.j;
        g89Var.getClass();
        g89Var.o();
    }
}
