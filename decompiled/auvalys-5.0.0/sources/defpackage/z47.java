package defpackage;

import android.opengl.GLES20;
import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z47 implements g43 {
    public final ph0 a;
    public final h89 b;
    public final ArrayDeque c = new ArrayDeque(6);
    public e43 d = new ww6((byte) 7);
    public f43 e = new ww6((byte) 8);
    public d43 f = new df5((byte) 29);
    public Executor g = z22.X;
    public int h = -1;
    public int i = -1;

    public z47(boolean z, ph0 ph0Var) {
        this.a = ph0Var;
        this.b = new h89(z, 6);
    }

    @Override // defpackage.g43
    public final void a() throws vq9 {
        while (true) {
            try {
                y47 y47Var = (y47) this.c.poll();
                if (y47Var == null) {
                    break;
                } else {
                    y47Var.b.cancel(false);
                }
            } catch (k43 e) {
                throw new vq9(e);
            }
        }
        ph0 ph0Var = this.a;
        try {
            ph0Var.d();
            n85 n85Var = (n85) ph0Var.f;
            while (true) {
                nh0 nh0Var = (nh0) ((ArrayDeque) n85Var.Y).poll();
                if (nh0Var == null) {
                    this.b.b();
                    return;
                } else {
                    GLES20.glDeleteBuffers(1, new int[]{nh0Var.a}, 0);
                    k75.r();
                }
            }
        } catch (k43 e2) {
            throw new vq9(e2);
        }
    }

    @Override // defpackage.g43
    public final void b() throws vq9 {
        try {
            do {
                try {
                } catch (k43 e) {
                    throw new vq9(e);
                }
            } while (this.a.b());
        } catch (vq9 e2) {
            this.g.execute(new vl5(this, e2, (byte) 9));
        }
        while (f()) {
        }
        this.e.e();
    }

    @Override // defpackage.g43
    public final void c(eq eqVar) {
        this.e = eqVar;
    }

    @Override // defpackage.g43
    public final void d(z33 z33Var, h43 h43Var, long j) {
        int i = h43Var.c;
        ArrayDeque arrayDeque = this.c;
        try {
            int i2 = this.h;
            int i3 = h43Var.b;
            int i4 = h43Var.d;
            h89 h89Var = this.b;
            if (i2 != i || this.i != i4 || !((j14) h89Var.e()).hasNext()) {
                while (f()) {
                }
                this.h = i;
                this.i = i4;
                h89Var.c(z33Var, i, i4);
            }
            h43 h43VarF = h89Var.f();
            w02.L(i3 != -1);
            int i5 = this.h;
            int i6 = this.i;
            w02.A(i5 >= 0 && i6 >= 0);
            int i7 = h43VarF.b;
            int i8 = this.h;
            int i9 = this.i;
            w02.A(i8 >= 0 && i9 >= 0);
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(36006, iArr, 0);
            k75.r();
            GLES20.glBindFramebuffer(36008, i3);
            k75.r();
            GLES20.glBindFramebuffer(36009, i7);
            k75.r();
            GLES30.glBlitFramebuffer(0, 0, i5, i6, 0, 0, i8, i9, 16384, 9729);
            k75.r();
            GLES20.glBindFramebuffer(36160, iArr[0]);
            k75.r();
            arrayDeque.add(new y47(new ga9(h43VarF, j), this.a.c(z33Var, h43VarF, j)));
            this.d.l(h43Var);
            if (arrayDeque.size() == h89Var.c) {
                w02.L(f());
            }
        } catch (k43 e) {
            this.g.execute(new vl5(this, e, (byte) 9));
        }
    }

    @Override // defpackage.g43
    public final void e(h43 h43Var) {
        h89 h89Var = this.b;
        ArrayDeque arrayDeque = h89Var.b;
        if (arrayDeque.contains(h43Var)) {
            w02.L(arrayDeque.contains(h43Var));
            arrayDeque.remove(h43Var);
            h89Var.a.add(h43Var);
            this.d.j();
        }
    }

    public final boolean f() {
        y47 y47Var = (y47) this.c.poll();
        if (y47Var == null) {
            return false;
        }
        try {
            ga9 ga9Var = y47Var.a;
            long j = ga9Var.b;
            h43 h43Var = ga9Var.a;
            Object objA = q23.a(y47Var.b);
            k75.L(h43Var.b, h43Var.c, h43Var.d);
            this.a.a(h43Var, j, objA);
            this.e.k(h43Var, j);
            return true;
        } catch (k43 | vq9 e) {
            this.g.execute(new vl5(this, e, (byte) 9));
            return false;
        }
    }

    @Override // defpackage.g43
    public final void flush() throws vq9 {
        int i;
        try {
            try {
                this.a.d();
            } catch (k43 e) {
                throw new vq9(e);
            }
        } catch (vq9 e2) {
            this.g.execute(new vl5(this, e2, (byte) 9));
        }
        while (true) {
            y47 y47Var = (y47) this.c.poll();
            if (y47Var == null) {
                break;
            } else {
                y47Var.b.cancel(false);
            }
        }
        h89 h89Var = this.b;
        ArrayDeque arrayDeque = h89Var.a;
        ArrayDeque arrayDeque2 = h89Var.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.d.y();
        for (i = 0; i < h89Var.c; i++) {
            this.d.j();
        }
    }

    @Override // defpackage.g43
    public final void g(Executor executor, bz1 bz1Var) {
        this.g = executor;
        this.f = bz1Var;
    }

    @Override // defpackage.g43
    public final void h(e43 e43Var) {
        this.d = e43Var;
        for (int i = 0; i < this.b.d(); i++) {
            e43Var.j();
        }
    }
}
