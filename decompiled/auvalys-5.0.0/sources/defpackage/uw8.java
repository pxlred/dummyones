package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uw8 extends View {
    public final /* synthetic */ ViewGroup h0;
    public final /* synthetic */ xw8 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw8(xw8 xw8Var, Context context, ViewGroup viewGroup) {
        super(context);
        this.i0 = xw8Var;
        this.h0 = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        xw8 xw8Var = this.i0;
        ArrayList arrayList = xw8Var.b;
        Drawable background = this.h0.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (xw8Var.e != color) {
            xw8Var.e = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((sz6) arrayList.get(size)).b(color);
            }
        }
    }
}
