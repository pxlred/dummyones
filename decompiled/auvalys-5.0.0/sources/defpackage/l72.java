package defpackage;

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l72 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ l72(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        Object obj2 = this.h0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                of9 of9Var = (of9) obj;
                m72 m72Var = (m72) of9Var;
                if (!((wh) ((rg) eh9.B0((m72) obj3)).getDragAndDropManager()).b.contains(m72Var) || !n72.r(m72Var, k02.D((or1) obj2))) {
                    return nf9.X;
                }
                ((ad7) obj4).X = of9Var;
                return nf9.Z;
            default:
                w77 w77Var = (w77) obj4;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj3;
                qu9 qu9Var = (qu9) obj2;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(qu9Var);
                } else {
                    w77Var.b.getViewTreeObserver().removeOnPreDrawListener(qu9Var);
                }
                return dj9.a;
        }
    }
}
