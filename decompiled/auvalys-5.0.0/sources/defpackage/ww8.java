package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ww8 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte X;
    public final /* synthetic */ View Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ ww8(View view, Object obj, byte b) {
        this.X = b;
        this.Y = view;
        this.Z = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.X) {
            case 0:
                ((ViewGroup) this.Y).addView((uw8) this.Z, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.X;
        Object obj = this.Z;
        View view2 = this.Y;
        switch (b) {
            case 0:
                ((ViewGroup) view2).addView((uw8) obj, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                view2.removeOnAttachStateChangeListener(this);
                ((fc7) obj).x();
                break;
        }
    }

    private final void a(View view) {
    }
}
