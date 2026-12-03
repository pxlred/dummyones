package defpackage;

import android.content.Context;
import android.util.LruCache;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ty9 extends vt8 implements v13 {
    public /* synthetic */ Object i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ int k0;
    public final /* synthetic */ ky9 l0;
    public final /* synthetic */ g76 m0;
    public final /* synthetic */ ay9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty9(Context context, int i, ky9 ky9Var, g76 g76Var, ay9 ay9Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = context;
        this.k0 = i;
        this.l0 = ky9Var;
        this.m0 = g76Var;
        this.n0 = ay9Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ty9) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ty9 ty9Var = new ty9(this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
        ty9Var.i0 = obj;
        return ty9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        x32.R(obj);
        Context context = this.j0;
        ky9 ky9Var = this.l0;
        g76 g76Var = this.m0;
        ay9 ay9Var = this.n0;
        try {
            LruCache lruCache = qy9.a;
            tg7Var = qy9.a(context, ky9Var, ((Number) g76Var.X).floatValue(), ((Number) g76Var.Y).floatValue(), ay9Var);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            return null;
        }
        return tg7Var;
    }
}
