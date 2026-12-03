package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jy2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final wp6 f;
    public final pr9 g;
    public final h13 h;
    public final Object i;
    public final HashMap j;
    public final ArrayList k;
    public volatile int l;
    public volatile boolean m;
    public Throwable n;
    public final fr6[] o;
    public final int[] p;
    public final ArrayList q;

    public jy2(int i, int i2, int i3, int i4, int i5, wp6 wp6Var, pr9 pr9Var, z66 z66Var, je3 je3Var) {
        wp6Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = wp6Var;
        this.g = pr9Var;
        this.h = z66Var;
        this.i = new Object();
        this.j = new HashMap();
        this.k = new ArrayList();
        this.o = new fr6[i];
        int[] iArr = new int[i];
        for (int i6 = 0; i6 < i; i6++) {
            iArr[i6] = i6;
        }
        this.p = iArr;
        int i7 = this.a;
        ArrayList arrayList = new ArrayList(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            Thread thread = new Thread(new sm0((Object) this, i8, (Object) je3Var, (byte) 2), u06.k(i8, "poster-frames-"));
            thread.setDaemon(true);
            thread.start();
            arrayList.add(thread);
        }
        this.q = arrayList;
    }

    public final void a() {
        int iU0;
        pr9 pr9Var = this.g;
        if (pr9Var == null) {
            return;
        }
        synchronized (this.i) {
            iU0 = rt.U0(this.p);
        }
        if (iU0 < this.b) {
            long j = (iU0 * 1000000) / this.c;
            synchronized (pr9Var.k) {
                if (j <= pr9Var.o) {
                    return;
                }
                pr9Var.o = j;
                pr9Var.b();
                pr9Var.k.notifyAll();
            }
        }
    }
}
