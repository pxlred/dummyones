package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ru1 {
    public final Context a;
    public final xy b = xy.f;
    public eq c;
    public boolean d;
    public boolean e;
    public boolean f;
    public t g;
    public x00 h;
    public xd5 i;

    public ru1(Context context) {
        this.a = context;
    }

    public final uu1 a() {
        w02.L(!this.f);
        this.f = true;
        if (this.c == null) {
            this.c = new eq(new c00[0], new t48(100000L, 0.2f, 10, (short) 1024), new rd8(false));
        }
        x00 x00Var = this.h;
        xd5 xd5Var = this.i;
        if (x00Var == null) {
            Context context = this.a;
            if (xd5Var == null) {
                this.i = new xd5(context);
            }
            if (this.g == null) {
                this.g = t.a1;
            }
            aj0 aj0Var = new aj0(context, (byte) 3);
            xy xyVar = context != null ? null : this.b;
            Context context2 = (Context) aj0Var.X;
            if (context2 == null) {
                aj0Var.h0 = xyVar;
            }
            xd5 xd5Var2 = this.i;
            aj0Var.Y = xd5Var2;
            aj0Var.Z = this.g;
            if (xd5Var2 == null) {
                aj0Var.Y = new xd5(context2);
            }
            this.h = new x00(aj0Var);
        } else {
            w02.L(xd5Var == null);
            w02.L(this.g == null);
        }
        return new uu1(this);
    }
}
