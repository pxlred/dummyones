package defpackage;

import ai.onnxruntime.R;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f0a {
    public static final WeakHashMap v = new WeakHashMap();
    public final qm a;
    public final qm b;
    public final qm c;
    public final qm d;
    public final qm e;
    public final qm f;
    public final qm g;
    public final qm h;
    public final qm i;
    public final ko9 j;
    public final e86 k;
    public final ko9 l;
    public final ko9 m;
    public final ko9 n;
    public final ko9 o;
    public final ko9 p;
    public final ko9 q;
    public final ko9 r;
    public final boolean s;
    public int t;
    public final pr3 u;

    public f0a(View view) {
        qm qmVar = new qm(4, "captionBar");
        this.a = qmVar;
        qm qmVar2 = new qm(128, "displayCutout");
        this.b = qmVar2;
        qm qmVar3 = new qm(8, "ime");
        this.c = qmVar3;
        qm qmVar4 = new qm(32, "mandatorySystemGestures");
        this.d = qmVar4;
        qm qmVar5 = new qm(2, "navigationBars");
        this.e = qmVar5;
        qm qmVar6 = new qm(1, "statusBars");
        this.f = qmVar6;
        qm qmVar7 = new qm(519, "systemBars");
        this.g = qmVar7;
        qm qmVar8 = new qm(16, "systemGestures");
        this.h = qmVar8;
        qm qmVar9 = new qm(64, "tappableElement");
        this.i = qmVar9;
        ko9 ko9Var = new ko9(new ur3(0, 0, 0, 0), "waterfall");
        this.j = ko9Var;
        this.k = n62.N(null);
        new bj9(new bj9(new bj9(qmVar7, qmVar3), qmVar2), new bj9(new bj9(new bj9(qmVar9, qmVar4), qmVar8), ko9Var));
        this.l = lp8.j(4, "captionBarIgnoringVisibility");
        this.m = lp8.j(2, "navigationBarsIgnoringVisibility");
        this.n = lp8.j(1, "statusBarsIgnoringVisibility");
        this.o = lp8.j(519, "systemBarsIgnoringVisibility");
        this.p = lp8.j(64, "tappableElementIgnoringVisibility");
        this.q = new ko9(new ur3(0, 0, 0, 0), "imeAnimationTarget");
        this.r = new ko9(new ur3(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.s = bool != null ? bool.booleanValue() : false;
        this.u = new pr3(this);
        int i = au9.a;
        b0a b0aVarA = wt9.a(view);
        if (b0aVarA != null) {
            yz9 yz9Var = b0aVarA.a;
            qmVar.f(yz9Var.u(4));
            qmVar2.f(yz9Var.u(128));
            qmVar3.f(yz9Var.u(8));
            qmVar4.f(yz9Var.u(32));
            qmVar5.f(yz9Var.u(2));
            qmVar6.f(yz9Var.u(1));
            qmVar7.f(yz9Var.u(519));
            qmVar8.f(yz9Var.u(16));
            qmVar9.f(yz9Var.u(64));
        }
    }

    public static void b(f0a f0aVar, b0a b0aVar) {
        boolean z = false;
        f0aVar.a.g(b0aVar, 0);
        f0aVar.c.g(b0aVar, 0);
        f0aVar.b.g(b0aVar, 0);
        f0aVar.e.g(b0aVar, 0);
        f0aVar.f.g(b0aVar, 0);
        f0aVar.g.g(b0aVar, 0);
        f0aVar.h.g(b0aVar, 0);
        f0aVar.i.g(b0aVar, 0);
        f0aVar.d.g(b0aVar, 0);
        f0aVar.l.f(op8.s(b0aVar.a.j(4)));
        f0aVar.m.f(op8.s(b0aVar.a.j(2)));
        f0aVar.n.f(op8.s(b0aVar.a.j(1)));
        f0aVar.o.f(op8.s(b0aVar.a.j(519)));
        f0aVar.p.f(op8.s(b0aVar.a.j(64)));
        z32 z32VarH = b0aVar.a.h();
        f0aVar.j.f(op8.s(z32VarH != null ? z32VarH.a() : lr3.e));
        sj sjVar = null;
        if (z32VarH != null) {
            Path pathE = Build.VERSION.SDK_INT >= 31 ? eh.e(z32VarH.a) : null;
            if (pathE != null) {
                sjVar = new sj(pathE);
            }
        }
        f0aVar.k.setValue(sjVar);
        synchronized (g98.c) {
            uq5 uq5Var = g98.j.h;
            if (uq5Var != null) {
                if (uq5Var.h()) {
                    z = true;
                }
            }
        }
        if (z) {
            g98.c();
        }
    }

    public final void a(View view) {
        if (this.t == 0) {
            pr3 pr3Var = this.u;
            pr3Var.h0 = false;
            pr3Var.i0 = false;
            pr3Var.j0 = null;
            int i = au9.a;
            vt9.b(view, pr3Var);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(pr3Var);
            hz9.a(view, pr3Var);
        }
        this.t++;
    }
}
