package defpackage;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class jp {
    public static final void a(View view, on6 on6Var) {
        PointerIcon pointerIconC = c(view.getContext(), on6Var);
        if (tt3.o0(view.getPointerIcon(), pointerIconC)) {
            return;
        }
        view.setPointerIcon(pointerIconC);
    }

    public static final boolean b(View view, o72 o72Var, re1 re1Var) {
        throw null;
    }

    public static final PointerIcon c(Context context, on6 on6Var) {
        return on6Var instanceof ak ? PointerIcon.getSystemIcon(context, ((ak) on6Var).b) : PointerIcon.getSystemIcon(context, 1000);
    }
}
