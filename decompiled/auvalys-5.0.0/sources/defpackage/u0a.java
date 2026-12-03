package defpackage;

import ai.onnxruntime.R;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class u0a {
    public static final tq5 a;

    static {
        long[] jArr = jp7.a;
        a = new tq5();
    }

    public static final ag1 a(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof ag1) {
            return (ag1) tag;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final fc7 b(View view) {
        zl1 zl1Var;
        am amVar;
        if (!view.isAttachedToWindow()) {
            gq3.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        Object objD = lo8.d(view);
        while (objD instanceof View) {
            View view2 = (View) objD;
            if (view2.getId() == 16908290) {
                break;
            }
            objD = view2.getParent();
            view = view2;
        }
        ag1 ag1VarA = a(view);
        ek1 ek1Var = null;
        if (ag1VarA != null) {
            if (ag1VarA instanceof fc7) {
                return (fc7) ag1VarA;
            }
            qi0.p("root viewTreeParentCompositionContext is not a Recomposer");
            return null;
        }
        ((q0a) r0a.a.get()).getClass();
        de2 de2Var = de2.X;
        sw8 sw8Var = yl.q0;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            zl1Var = (zl1) yl.q0.getValue();
        } else {
            zl1Var = (zl1) yl.r0.get();
            if (zl1Var == null) {
                qi0.p("no AndroidUiDispatcher for this thread");
                return null;
            }
        }
        zl1 zl1VarF0 = zl1Var.f0(de2Var);
        ql5 ql5Var = (ql5) zl1VarF0.k0(u02.J0);
        if (ql5Var != null) {
            am amVar2 = new am(ql5Var);
            eq2 eq2Var = (eq2) amVar2.Z;
            synchronized (eq2Var.Y) {
                eq2Var.X = false;
                amVar = amVar2;
            }
        } else {
            amVar = 0;
        }
        ad7 ad7Var = new ad7();
        zl1 nm5Var = (mm5) zl1VarF0.k0(u02.K0);
        if (nm5Var == null) {
            nm5Var = new nm5(view.getContext().getApplicationContext());
            ad7Var.X = nm5Var;
        }
        if (amVar != 0) {
            de2Var = amVar;
        }
        zl1 zl1VarF02 = zl1VarF0.f0(de2Var).f0(nm5Var);
        fc7 fc7Var = new fc7(zl1VarF02);
        synchronized (fc7Var.c) {
            fc7Var.t = true;
        }
        ck1 ck1VarH = r55.h(zl1VarF02);
        bi4 bi4VarE = jp8.e(view);
        ei4 ei4VarG = bi4VarE != null ? bi4VarE.g() : null;
        if (ei4VarG == null) {
            gq3.c("ViewTreeLifecycleOwner not found from " + view);
            ju1.j();
            return null;
        }
        view.addOnAttachStateChangeListener(new ww8(view, fc7Var, (byte) 1));
        ei4VarG.a(new t0a(ck1VarH, amVar, fc7Var, ad7Var));
        view.setTag(R.id.androidx_compose_ui_view_composition_context, fc7Var);
        f53 f53Var = f53.X;
        Handler handler = view.getHandler();
        int i = r83.a;
        view.addOnAttachStateChangeListener(new ni(rr5.Y(f53Var, new q83(handler, "windowRecomposer cleanup", false).j0, null, new xl9(fc7Var, view, ek1Var, (byte) 7), 2), (byte) 2));
        return fc7Var;
    }
}
