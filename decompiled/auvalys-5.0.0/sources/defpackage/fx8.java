package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fx8 extends sr3 {
    public h13 v0;
    public f0a w0;

    @Override // defpackage.nr3, defpackage.kl5
    public final void j1() {
        View viewZ = l6a.z(this);
        WeakHashMap weakHashMap = f0a.v;
        f0a f0aVarF = lp8.f(viewZ);
        f0aVarF.a(viewZ);
        zy9 zy9Var = (zy9) this.v0.b(f0aVarF);
        if (!tt3.o0(zy9Var, this.u0)) {
            this.u0 = zy9Var;
            r1();
        }
        this.w0 = f0aVarF;
        super.j1();
    }

    @Override // defpackage.nr3, defpackage.kl5
    public final void k1() {
        View viewZ = l6a.z(this);
        f0a f0aVar = this.w0;
        if (f0aVar != null) {
            int i = f0aVar.t - 1;
            f0aVar.t = i;
            if (i == 0) {
                int i2 = au9.a;
                vt9.b(viewZ, null);
                hz9.a(viewZ, null);
                viewZ.removeOnAttachStateChangeListener(f0aVar.u);
            }
        }
        super.k1();
    }
}
