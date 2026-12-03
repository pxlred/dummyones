package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class b08 extends nf0 {
    public tc7 a;
    public long b = 9205357640488583168L;

    @Override // defpackage.nf0
    public final void a(float f, long j, cd9 cd9Var) {
        tc7 tc7Var = this.a;
        if (tc7Var == null || !f68.a(this.b, j)) {
            if (f68.c(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                tc7Var = null;
            } else {
                tc7Var = this.a;
                if (tc7Var == null) {
                    tc7Var = new tc7((byte) 22, false);
                    this.a = tc7Var;
                }
                tc7Var.Y = b(j);
                this.a = tc7Var;
                this.b = j;
            }
        }
        if (!di9.a(cd9Var.i(), -72057594037927936L)) {
            cd9Var.t(-72057594037927936L);
        }
        if (!tt3.o0((Shader) cd9Var.h0, tc7Var != null ? (Shader) tc7Var.Y : null)) {
            cd9Var.x(tc7Var != null ? (Shader) tc7Var.Y : null);
        }
        if (((Paint) cd9Var.Z).getAlpha() / 255.0f == f) {
            return;
        }
        cd9Var.r(f);
    }

    public abstract Shader b(long j);
}
