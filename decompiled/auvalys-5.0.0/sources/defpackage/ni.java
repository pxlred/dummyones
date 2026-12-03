package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ni implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ ni(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.X) {
            case 0:
                oi oiVar = (oi) this.Y;
                Context context = view.getContext();
                if (!oiVar.d) {
                    context.getApplicationContext().registerComponentCallbacks(oiVar.e);
                    oiVar.d = true;
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                oi oiVar = (oi) obj;
                Context context = view.getContext();
                if (oiVar.d) {
                    context.getApplicationContext().unregisterComponentCallbacks(oiVar.e);
                    oiVar.d = false;
                    break;
                }
                break;
            case 1:
                y0 y0Var = (y0) obj;
                for (Object obj2 : nx7.e0(y0Var.getParent(), eu9.l0)) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        view2.getClass();
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                y0Var.f();
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((yi8) obj).j(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
