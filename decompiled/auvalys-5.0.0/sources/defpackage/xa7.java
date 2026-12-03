package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xa7 {
    public final Context a;
    public final bq b;
    public final im1 c;
    public final e86 d;
    public final a86 e;
    public yi8 f;

    public xa7(Context context, bq bqVar, im1 im1Var) {
        bqVar.getClass();
        im1Var.getClass();
        this.a = context;
        this.b = bqVar;
        this.c = im1Var;
        this.d = n62.N(ob7.a);
        this.e = new a86(0.0f);
    }

    public final void a() {
        yi8 yi8Var = this.f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.f = null;
        this.e.i(0.0f);
        b(ob7.a);
    }

    public final void b(qb7 qb7Var) {
        this.d.setValue(qb7Var);
    }

    public final void c() {
        yi8 yi8Var = this.f;
        if (yi8Var == null || !yi8Var.d()) {
            this.e.i(0.0f);
            b(lb7.a);
            this.f = rr5.Y(this.c, null, null, new ys5((Object) this, (ek1) null, (byte) 19), 3);
        }
    }
}
