package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i22 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        gu9 gu9Var;
        Outline outline2;
        switch (this.a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 2:
                if (!(view instanceof gu9) || (outline2 = (gu9Var = (gu9) view).l0) == null) {
                    return;
                }
                outline.set(outline2);
                float f = gu9Var.r0;
                if (f == 0.0f && gu9Var.s0 == 0.0f) {
                    return;
                }
                outline.offset((int) f, (int) gu9Var.s0);
                return;
            default:
                view.getClass();
                throw new ClassCastException();
        }
    }
}
