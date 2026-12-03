package defpackage;

import android.opengl.GLES20;
import android.opengl.GLES30;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ph0 {
    public int a;
    public int b;
    public Object c;
    public Serializable d;
    public Serializable e;
    public Object f;
    public Object g;

    public void a(h43 h43Var, long j, Object obj) throws vq9 {
        try {
            oh0 oh0Var = (oh0) ((ArrayDeque) this.e).poll();
            oh0Var.getClass();
            oh0Var.b((n85) this.f);
            ((sh0) this.c).c(h43Var, obj);
        } catch (k43 e) {
            throw new vq9(e);
        }
    }

    public boolean b() {
        oh0 oh0Var = (oh0) ((ArrayDeque) this.d).poll();
        if (oh0Var == null) {
            return false;
        }
        oh0Var.c.getClass();
        nh0 nh0Var = oh0Var.c;
        int i = nh0Var.a;
        int i2 = nh0Var.b;
        GLES20.glBindBuffer(35051, i);
        k75.r();
        ByteBuffer byteBuffer = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, i2, 1);
        k75.r();
        GLES20.glBindBuffer(35051, 0);
        k75.r();
        lz7 lz7Var = oh0Var.a;
        h43 h43Var = oh0Var.b;
        lz7Var.k(new rh0(byteBuffer, h43Var.c, h43Var.d));
        oh0Var.d = true;
        ((ArrayDeque) this.e).add(oh0Var);
        return true;
    }

    public l1 c(z33 z33Var, h43 h43Var, long j) {
        int i = h43Var.d;
        int i2 = h43Var.c;
        sh0 sh0Var = (sh0) this.c;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        while (arrayDeque.size() >= 1) {
            try {
                w02.L(b());
            } catch (k43 | vq9 e) {
                e = e;
            }
        }
        try {
            if (((h43) this.g) == null || i2 != this.a || i != this.b) {
                while (b()) {
                }
                this.a = i2;
                this.b = i;
                d68 d68VarA = sh0Var.a(i2, i);
                int i3 = d68VarA.a;
                h43 h43Var2 = (h43) this.g;
                if (h43Var2 != null) {
                    h43Var2.a();
                }
                int i4 = d68VarA.b;
                this.g = z33Var.J(k75.D(i3, i4, 6408, 5121), i3, i4);
            }
            int i5 = h43Var.b;
            j00 j00VarB = sh0Var.b();
            h43 h43Var3 = (h43) this.g;
            int i6 = h43Var3.b;
            int i7 = h43Var3.c;
            int i8 = h43Var3.d;
            w02.A(i7 >= 0 && i8 >= 0);
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(36006, iArr, 0);
            k75.r();
            GLES20.glBindFramebuffer(36008, i5);
            k75.r();
            GLES20.glBindFramebuffer(36009, i6);
            k75.r();
            GLES30.glBlitFramebuffer(0, 0, j00VarB.X, j00VarB.Y, 0, 0, i7, i8, 16384, 9729);
            k75.r();
            GLES20.glBindFramebuffer(36160, iArr[0]);
            k75.r();
            oh0 oh0Var = new oh0((h43) this.g);
            oh0Var.a((n85) this.f);
            arrayDeque.add(oh0Var);
            return ao9.Y(oh0Var.a, new mh0(j, this));
        } catch (vq9 e2) {
            e = e2;
            ql3 ql3Var = new ql3();
            ql3Var.l(e);
            return ql3Var;
        }
    }

    public void d() {
        n85 n85Var = (n85) this.f;
        while (true) {
            oh0 oh0Var = (oh0) ((ArrayDeque) this.d).poll();
            if (oh0Var == null) {
                break;
            } else {
                oh0Var.b(n85Var);
            }
        }
        while (true) {
            oh0 oh0Var2 = (oh0) ((ArrayDeque) this.e).poll();
            if (oh0Var2 == null) {
                return;
            } else {
                oh0Var2.b(n85Var);
            }
        }
    }
}
