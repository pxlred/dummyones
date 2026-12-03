package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.util.Log;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b66 {
    public final Context a;
    public final im1 b;
    public final th6 c;
    public final ny3 d;
    public final h13 e;

    public b66(Context context, im1 im1Var, th6 th6Var, ny3 ny3Var, h13 h13Var) {
        im1Var.getClass();
        ny3Var.getClass();
        this.a = context;
        this.b = im1Var;
        this.c = th6Var;
        this.d = ny3Var;
        this.e = h13Var;
    }

    public static /* synthetic */ void b(b66 b66Var, List list, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        b66Var.a(list, i, (i2 & 4) == 0);
    }

    public final void a(List list, int i, boolean z) {
        list.getClass();
        if (list.isEmpty()) {
            x32.P(this.a, R.string.pages_nothing_to_play, new Object[0]);
            return;
        }
        int iB = v62.B(i, 0, list.size() - 1);
        th6 th6Var = this.c;
        if (th6Var != null) {
            d(th6Var, new u41(list, iB, z));
            return;
        }
        ny3 ny3Var = this.d;
        if (!z) {
            ny3Var.a.l(list.get(iB), list);
            return;
        }
        h13 h13Var = this.e;
        if (h13Var != null) {
            h13Var.b(list);
        } else {
            ny3Var.a.l(i81.c1(list, y57.X), list);
        }
    }

    public final void c() {
        th6 th6Var = this.c;
        if (th6Var != null) {
            d(th6Var, new r46((byte) 5));
        }
    }

    public final void d(th6 th6Var, h13 h13Var) {
        Object tg7Var;
        if (th6Var.b() == null) {
            rr5.Y(this.b, null, null, new yb((Object) this, (Object) th6Var, (Object) h13Var, (ek1) null, (byte) 28), 3);
            return;
        }
        try {
            h13Var.b(th6Var);
            tg7Var = dj9.a;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("Auvalys", "player call failed", thA);
        }
    }
}
