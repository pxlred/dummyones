package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class or3 extends d71 implements Runnable, kz5, View.OnAttachStateChangeListener {
    public final rg Z;
    public boolean h0;
    public int i0;
    public b0a j0;
    public final tq5 k0;
    public final b86 l0;
    public final lq5 m0;
    public final r98 n0;

    public or3(rg rgVar) {
        super(1);
        this.Z = rgVar;
        tq5 tq5Var = new tq5(9);
        h0a.a.getClass();
        tq5Var.m(g0a.b, new a1a("caption bar"));
        tq5Var.m(g0a.c, new a1a("display cutout"));
        tq5Var.m(g0a.d, new a1a("ime"));
        tq5Var.m(g0a.e, new a1a("mandatory system gestures"));
        tq5Var.m(g0a.f, new a1a("navigation bars"));
        tq5Var.m(g0a.g, new a1a("status bars"));
        tq5Var.m(g0a.h, new a1a("system gestures"));
        tq5Var.m(g0a.i, new a1a("tappable element"));
        tq5Var.m(g0a.j, new a1a("waterfall"));
        this.k0 = tq5Var;
        this.l0 = new b86(0);
        this.m0 = new lq5(4);
        this.n0 = new r98();
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(b0a b0aVar) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        long[] jArr2;
        int[] iArr2;
        Object[] objArr2;
        long j2;
        int i;
        this.Z.get_uiMediaScope$ui();
        yp5 yp5Var = j0a.a;
        int[] iArr3 = yp5Var.b;
        Object[] objArr3 = yp5Var.c;
        long[] jArr3 = yp5Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j3 = jArr3[i2];
                z = true;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j3 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr3[i6];
                            h0a h0aVar = (h0a) objArr3[i6];
                            lr3 lr3VarI = b0aVar.a.i(i7);
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            long j4 = (lr3VarI.a << 48) | (lr3VarI.b << 32) | (lr3VarI.c << 16) | lr3VarI.d;
                            Object objG = this.k0.g(h0aVar);
                            objG.getClass();
                            a1a a1aVar = (a1a) objG;
                            j2 = j3;
                            if (!or8.d(j4, a1aVar.h)) {
                                a1aVar.h = j4;
                                z2 = true;
                                if (!or8.d(j4, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                lr3 lr3VarJ = b0aVar.a.j(i7);
                                objArr2 = objArr3;
                                long j5 = (lr3VarJ.b << 32) | (lr3VarJ.a << 48) | (lr3VarJ.c << 16) | lr3VarJ.d;
                                if (!or8.d(a1aVar.i, j5)) {
                                    a1aVar.i = j5;
                                    z2 = true;
                                    if (!or8.d(j5, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            a1aVar.a.setValue(Boolean.valueOf(b0aVar.a.u(i7)));
                            i = 8;
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            j2 = j3;
                            i = i3;
                        }
                        j3 = j2 >> i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        iArr3 = iArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        z32 z32VarH = b0aVar.a.h();
        if (z32VarH == null) {
            j = 0;
        } else {
            lr3 lr3VarA = z32VarH.a();
            j = (lr3VarA.a << c3) | (lr3VarA.b << c2) | (lr3VarA.c << c) | lr3VarA.d;
        }
        tq5 tq5Var = this.k0;
        h0a.a.getClass();
        Object objG2 = tq5Var.g(g0a.j);
        objG2.getClass();
        a1a a1aVar2 = (a1a) objG2;
        a1aVar2.a.setValue(Boolean.valueOf(!or8.d(j, 0L)));
        if (!or8.d(a1aVar2.h, j)) {
            a1aVar2.h = j;
            a1aVar2.i = j;
            z2 = z;
            if (!or8.d(j, 0L)) {
                z3 = z2;
            }
        }
        if (z32VarH == null) {
            lq5 lq5Var = this.m0;
            if (lq5Var.b > 0) {
                lq5Var.d();
                this.n0.clear();
                z2 = z;
            }
        } else {
            List listD = Build.VERSION.SDK_INT >= 28 ? tj1.d(z32VarH.a) : Collections.EMPTY_LIST;
            int size = listD.size();
            lq5 lq5Var2 = this.m0;
            if (size < lq5Var2.b) {
                lq5Var2.m(listD.size(), this.m0.b);
                this.n0.c(listD.size(), this.n0.size());
                z2 = z;
            } else {
                int size2 = listD.size() - this.m0.b;
                int i8 = 0;
                while (i8 < size2) {
                    lq5 lq5Var3 = this.m0;
                    lq5Var3.a(n62.N(listD.get(lq5Var3.b)));
                    this.n0.add(new mq3(u06.k(this.m0.b, "display cutout rect ")));
                    i8++;
                    z2 = z;
                }
            }
            int size3 = listD.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = (Rect) listD.get(i9);
                zq5 zq5Var = (zq5) this.m0.g(i9);
                if (!tt3.o0(zq5Var.getValue(), rect)) {
                    zq5Var.setValue(rect);
                    z2 = z;
                }
            }
            if (!listD.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.l0.h() != 0) && z2) {
            b86 b86Var = this.l0;
            b86Var.i(b86Var.h() + 1);
            synchronized (g98.c) {
                uq5 uq5Var = g98.j.h;
                if (uq5Var != null) {
                    boolean z5 = z;
                    z4 = uq5Var.h() == z5 ? z5 : false;
                }
            }
            if (z4) {
                g98.c();
            }
        }
    }

    @Override // defpackage.kz5
    public final b0a c(View view, b0a b0aVar) {
        if (this.h0) {
            this.j0 = b0aVar;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return b0aVar;
            }
        } else if (this.i0 == 0) {
            E(b0aVar);
        }
        return b0aVar;
    }

    @Override // defpackage.d71
    public final void e(hz9 hz9Var) {
        boolean z = false;
        this.h0 = false;
        int iD = hz9Var.a.d();
        this.i0 &= ~iD;
        this.j0 = null;
        h0a h0aVar = (h0a) j0a.a.b(iD);
        if (h0aVar != null) {
            Object objG = this.k0.g(h0aVar);
            objG.getClass();
            a1a a1aVar = (a1a) objG;
            a1aVar.c.i(0.0f);
            a1aVar.e.i(1.0f);
            a1aVar.d.i(0L);
            a1aVar.c.i(0.0f);
            a1aVar.b.setValue(Boolean.FALSE);
            a1aVar.j = -1L;
            a1aVar.k = -1L;
            b86 b86Var = this.l0;
            b86Var.i(b86Var.h() + 1);
            synchronized (g98.c) {
                uq5 uq5Var = g98.j.h;
                if (uq5Var != null) {
                    if (uq5Var.h()) {
                        z = true;
                    }
                }
            }
            if (z) {
                g98.c();
            }
        }
    }

    @Override // defpackage.d71
    public final void f(hz9 hz9Var) {
        this.h0 = true;
    }

    @Override // defpackage.d71
    public final b0a g(b0a b0aVar, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            hz9 hz9Var = (hz9) list.get(i);
            h0a h0aVar = (h0a) j0a.a.b(hz9Var.a.d());
            if (h0aVar != null) {
                Object objG = this.k0.g(h0aVar);
                objG.getClass();
                a1a a1aVar = (a1a) objG;
                if (((Boolean) a1aVar.b.getValue()).booleanValue()) {
                    gz9 gz9Var = hz9Var.a;
                    a1aVar.c.i(gz9Var.c());
                    a1aVar.e.i(gz9Var.a());
                    a1aVar.d.i(gz9Var.b());
                }
            }
        }
        E(b0aVar);
        return b0aVar;
    }

    @Override // defpackage.d71
    public final ka4 h(hz9 hz9Var, ka4 ka4Var) {
        b0a b0aVar = this.j0;
        boolean z = false;
        this.h0 = false;
        this.j0 = null;
        if (hz9Var.a.b() > 0 && b0aVar != null) {
            int iD = hz9Var.a.d();
            this.i0 |= iD;
            h0a h0aVar = (h0a) j0a.a.b(iD);
            if (h0aVar != null) {
                Object objG = this.k0.g(h0aVar);
                objG.getClass();
                a1a a1aVar = (a1a) objG;
                lr3 lr3VarI = b0aVar.a.i(iD);
                long j = (lr3VarI.a << 48) | (lr3VarI.b << 32) | (lr3VarI.c << 16) | lr3VarI.d;
                long j2 = a1aVar.h;
                if (!or8.d(j, j2)) {
                    a1aVar.j = j2;
                    a1aVar.k = j;
                    a1aVar.b.setValue(Boolean.TRUE);
                    gz9 gz9Var = hz9Var.a;
                    a1aVar.c.i(gz9Var.c());
                    a1aVar.e.i(gz9Var.a());
                    a1aVar.d.i(gz9Var.b());
                    b86 b86Var = this.l0;
                    b86Var.i(b86Var.h() + 1);
                    synchronized (g98.c) {
                        uq5 uq5Var = g98.j.h;
                        if (uq5Var != null) {
                            if (uq5Var.h()) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        g98.c();
                        return ka4Var;
                    }
                }
            }
        }
        return ka4Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        int i = au9.a;
        vt9.b(view, this);
        hz9.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        int i = au9.a;
        vt9.b(view, null);
        hz9.a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.h0) {
            this.i0 = 0;
            this.h0 = false;
            b0a b0aVar = this.j0;
            if (b0aVar != null) {
                E(b0aVar);
                this.j0 = null;
            }
        }
    }
}
