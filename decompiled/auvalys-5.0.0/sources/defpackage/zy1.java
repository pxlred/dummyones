package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zy1 implements j43 {
    public final ip5 a;
    public final ep5 b;
    public final ka4 c;
    public final eq d;
    public final ar9 e;
    public boolean g;
    public v81 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final h89 h = new h89(false, 1);
    public final xc2 i = new xc2(1);
    public final xc2 j = new xc2(1);
    public n69 k = n69.n0;

    public zy1(Context context, ka4 ka4Var, ScheduledExecutorService scheduledExecutorService, ip5 ip5Var, ep5 ep5Var) {
        this.a = ip5Var;
        this.b = ep5Var;
        this.c = ka4Var;
        this.d = new eq(context, (byte) 18);
        ar9 ar9Var = new ar9(scheduledExecutorService, false, new vl1((Object) ip5Var, (byte) 11));
        this.e = ar9Var;
        ar9Var.f(new uy1(this, (byte) 1), true);
    }

    public final synchronized jd7 a() {
        if (this.h.d() == 0) {
            xt2 xt2Var = fm3.Y;
            return jd7.i0;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((yy1) this.f.valueAt(i)).a.isEmpty()) {
                xt2 xt2Var2 = fm3.Y;
                return jd7.i0;
            }
        }
        cm3 cm3Var = new cm3(4);
        xy1 xy1Var = (xy1) ((yy1) this.f.get(this.o)).a.element();
        cm3Var.c(xy1Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                yy1 yy1Var = (yy1) this.f.valueAt(i2);
                if (yy1Var.a.size() == 1 && !yy1Var.b) {
                    xt2 xt2Var3 = fm3.Y;
                    return jd7.i0;
                }
                Iterator it = yy1Var.a.iterator();
                long j = Long.MAX_VALUE;
                xy1 xy1Var2 = null;
                while (it.hasNext()) {
                    xy1 xy1Var3 = (xy1) it.next();
                    long j2 = xy1Var3.b.b;
                    long jAbs = Math.abs(j2 - xy1Var.b.b);
                    if (jAbs < j) {
                        xy1Var2 = xy1Var3;
                        j = jAbs;
                    }
                    if (j2 > xy1Var.b.b || (!it.hasNext() && yy1Var.b)) {
                        xy1Var2.getClass();
                        cm3Var.c(xy1Var2);
                        break;
                    }
                }
            }
        }
        jd7 jd7VarF = cm3Var.f();
        if (jd7VarF.h0 == this.f.size()) {
            return jd7VarF;
        }
        xt2 xt2Var4 = fm3.Y;
        return jd7.i0;
    }

    public final synchronized void b() {
        try {
            jd7 jd7VarA = a();
            if (jd7VarA.isEmpty()) {
                return;
            }
            xy1 xy1Var = (xy1) jd7VarA.get(this.o);
            dt1.J(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i2 < jd7VarA.h0) {
                h43 h43Var = ((xy1) jd7VarA.get(i2)).b.a;
                d68 d68Var = new d68(h43Var.c, h43Var.d);
                int i4 = i3 + 1;
                int iB = yl3.b(objArrCopyOf.length, i4);
                if (iB > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
                }
                objArrCopyOf[i3] = d68Var;
                i2++;
                i3 = i4;
            }
            n69 n69Var = this.k;
            jd7 jd7VarI = fm3.i(i3, objArrCopyOf);
            n69Var.getClass();
            d68 d68Var2 = (d68) jd7VarI.get(0);
            this.h.c(this.c, d68Var2.a, d68Var2.b);
            h43 h43VarF = this.h.f();
            long j = xy1Var.b.b;
            this.i.a(j);
            dt1.J(4, "initialCapacity");
            Object[] objArrCopyOf2 = new Object[4];
            int i5 = 0;
            while (i < jd7VarA.h0) {
                zu1 zu1Var = new zu1(((xy1) jd7VarA.get(i)).b.a, ((xy1) jd7VarA.get(i)).c);
                int i6 = i5 + 1;
                int iB2 = yl3.b(objArrCopyOf2.length, i6);
                if (iB2 > objArrCopyOf2.length) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iB2);
                }
                objArrCopyOf2[i5] = zu1Var;
                i++;
                i5 = i6;
            }
            this.d.u(fm3.i(i5, objArrCopyOf2), h43VarF);
            this.j.a(k75.B());
            this.b.a(this, h43VarF, j);
            yy1 yy1Var = (yy1) this.f.get(this.o);
            e(yy1Var, 1);
            c();
            if (this.g && yy1Var.a.isEmpty()) {
                this.a.u();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                d((yy1) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void d(yy1 yy1Var) {
        int iW;
        yy1 yy1Var2 = (yy1) this.f.get(this.o);
        if (yy1Var2.a.isEmpty() && yy1Var2.b) {
            e(yy1Var, yy1Var.a.size());
            return;
        }
        xy1 xy1Var = (xy1) yy1Var2.a.peek();
        final long j = xy1Var != null ? xy1Var.b.b : -9223372036854775807L;
        Iterable f14Var = new f14(yy1Var.a, new tt6() { // from class: wy1
            @Override // defpackage.tt6
            public final boolean apply(Object obj) {
                return ((xy1) obj).b.b <= j;
            }
        });
        if (f14Var instanceof Collection) {
            iW = ((Collection) f14Var).size();
        } else {
            Iterator it = f14Var.iterator();
            long j2 = 0;
            while (true) {
                g14 g14Var = (g14) it;
                if (!g14Var.hasNext()) {
                    break;
                }
                g14Var.next();
                j2++;
            }
            iW = i52.W(j2);
        }
        e(yy1Var, Math.max(iW - 1, 0));
    }

    public final synchronized void e(yy1 yy1Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            xy1 xy1Var = (xy1) yy1Var.a.remove();
            xy1Var.a.f(xy1Var.b.b);
        }
    }

    @Override // defpackage.j43
    public final void f(long j) {
        this.e.f(new vy1((byte) 0, j, this), true);
    }
}
