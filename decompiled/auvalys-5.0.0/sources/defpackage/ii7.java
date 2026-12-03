package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ii7 extends ViewGroup {
    public final byte h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public final ya4 k0;
    public int l0;

    public ii7(Context context) {
        super(context);
        this.h0 = (byte) 5;
        ArrayList arrayList = new ArrayList();
        this.i0 = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.j0 = arrayList2;
        this.k0 = new ya4((byte) 15);
        setClipChildren(false);
        ji7 ji7Var = new ji7(context);
        addView(ji7Var);
        arrayList.add(ji7Var);
        arrayList2.add(ji7Var);
        this.l0 = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
