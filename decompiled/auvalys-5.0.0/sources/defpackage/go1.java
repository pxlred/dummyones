package defpackage;

import ai.onnxruntime.R;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class go1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ View Y;

    public /* synthetic */ go1(View view, byte b) {
        this.X = b;
        this.Y = view;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        g22 g22Var;
        Window window;
        Window window2;
        byte b = this.X;
        View view = this.Y;
        k42 k42Var = (k42) obj;
        switch (b) {
            case 0:
                k42Var.getClass();
                ViewParent parent = view.getParent();
                g22Var = parent instanceof g22 ? (g22) parent : null;
                if (g22Var != null && (window = g22Var.q0) != null) {
                    window.clearFlags(2);
                    window.setDimAmount(0.0f);
                    window.setWindowAnimations(R.style.AuPopupWindow);
                }
                return new ik((byte) 6);
            default:
                k42Var.getClass();
                ViewParent parent2 = view.getParent();
                g22Var = parent2 instanceof g22 ? (g22) parent2 : null;
                if (g22Var != null && (window2 = g22Var.q0) != null) {
                    window2.clearFlags(2);
                    window2.setDimAmount(0.0f);
                    window2.setWindowAnimations(R.style.AuPopupWindow);
                }
                return new ik((byte) 8);
        }
    }
}
