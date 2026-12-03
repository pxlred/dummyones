package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xw8 {
    public final uw8 a;
    public final ArrayList b = new ArrayList();
    public lr3 c;
    public lr3 d;
    public int e;

    public xw8(ViewGroup viewGroup) {
        View childAt;
        lr3 lr3Var = lr3.e;
        this.c = lr3Var;
        this.d = lr3Var;
        Drawable background = viewGroup.getBackground();
        byte b = 0;
        this.e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        uw8 uw8Var = new uw8(this, viewGroup.getContext(), viewGroup);
        this.a = uw8Var;
        uw8Var.setVisibility(8);
        uw8Var.setWillNotDraw(true);
        dp5 dp5Var = new dp5(this, (byte) 8);
        int i = au9.a;
        vt9.b(uw8Var, dp5Var);
        hz9.a(uw8Var, new vw8(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(uw8Var, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new ww8(viewGroup, uw8Var, b));
        }
    }
}
