package defpackage;

import android.opengl.GLES20;
import android.opengl.GLES30;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oh0 {
    public final lz7 a = new lz7();
    public final h43 b;
    public nh0 c;
    public boolean d;

    public oh0(h43 h43Var) {
        this.b = h43Var;
    }

    public final void a(n85 n85Var) {
        nh0 nh0Var;
        h43 h43Var = this.b;
        int i = h43Var.c * h43Var.d * 4;
        while (true) {
            nh0Var = (nh0) ((ArrayDeque) n85Var.Y).poll();
            if (nh0Var == null) {
                nh0Var = new nh0(i);
                break;
            } else {
                if (nh0Var.b == i) {
                    break;
                }
                GLES20.glDeleteBuffers(1, new int[]{nh0Var.a}, 0);
                k75.r();
            }
        }
        this.c = nh0Var;
        int i2 = h43Var.b;
        int i3 = h43Var.c;
        int i4 = h43Var.d;
        int i5 = nh0Var.a;
        k75.L(i2, i3, i4);
        GLES20.glBindBuffer(35051, i5);
        k75.r();
        GLES30.glReadBuffer(36064);
        GLES30.glReadPixels(0, 0, i3, i4, 6408, 5121, 0);
        k75.r();
        GLES20.glBindBuffer(35051, 0);
        k75.r();
    }

    public final void b(n85 n85Var) {
        this.c.getClass();
        if (this.d) {
            GLES20.glBindBuffer(35051, this.c.a);
            k75.r();
            GLES30.glUnmapBuffer(35051);
            k75.r();
            GLES20.glBindBuffer(35051, 0);
            k75.r();
        }
        ((ArrayDeque) n85Var.Y).add(this.c);
    }
}
