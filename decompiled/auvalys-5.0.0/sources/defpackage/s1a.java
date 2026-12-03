package defpackage;

import ai.onnxruntime.R;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class s1a {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final p1a a(y0 y0Var, if1 if1Var, ce1 ce1Var) {
        rg rgVar;
        p1a p1aVar;
        byte b = 0;
        Object[] objArr = 0;
        if (j53.a.compareAndSet(false, true)) {
            hg0 hg0VarC = rr5.c(1, null, null, 6);
            rr5.Y(r55.h((zl1) yl.q0.getValue()), null, null, new i53(hg0VarC, objArr == true ? 1 : 0, b), 3);
            x41 x41Var = new x41((Object) hg0VarC, (byte) 20);
            synchronized (g98.c) {
                g98.i = i81.a1(x41Var, g98.i);
            }
            g98.c();
        }
        if (y0Var.getChildCount() > 0) {
            View childAt = y0Var.getChildAt(0);
            rgVar = childAt instanceof rg ? (rg) childAt : null;
            if (rgVar != null) {
                rgVar.setComposeViewContext(if1Var);
            }
            if (rgVar == null) {
                rgVar = new rg(y0Var.getContext(), if1Var);
                y0Var.addView(rgVar.getView(), a);
            }
            rgVar.setComposeViewContext(if1Var);
            if (y0Var.getComposeViewContext$ui() != null) {
                if1Var.e();
                rgVar.setComposeViewContextIncrementedDuringInit$ui(true);
            }
            Object tag = rgVar.getTag(R.id.wrapped_composition_tag);
            p1aVar = tag instanceof p1a ? (p1a) tag : null;
            if (p1aVar == null) {
                p1aVar = new p1a(rgVar, new fg1(if1Var.c(), new pi9(rgVar.getRoot())));
                rgVar.setTag(R.id.wrapped_composition_tag, p1aVar);
            }
            p1aVar.b(ce1Var);
            rgVar.setFrameEndScheduler$ui(new r1a(if1Var.c()));
            return p1aVar;
        }
        y0Var.removeAllViews();
        rgVar = null;
        if (rgVar == null) {
        }
        rgVar.setComposeViewContext(if1Var);
        if (y0Var.getComposeViewContext$ui() != null) {
        }
        Object tag2 = rgVar.getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof p1a) {
        }
        if (p1aVar == null) {
        }
        p1aVar.b(ce1Var);
        rgVar.setFrameEndScheduler$ui(new r1a(if1Var.c()));
        return p1aVar;
    }
}
