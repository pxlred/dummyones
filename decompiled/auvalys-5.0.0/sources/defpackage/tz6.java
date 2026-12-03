package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tz6 extends FrameLayout {
    public static final Object j0 = new Object();
    public final ArrayList h0;
    public sz6 i0;

    public tz6(Context context, List list) {
        super(context);
        this.h0 = new ArrayList();
        setProtections(list);
    }

    private xw8 getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof xw8) {
            return (xw8) tag;
        }
        xw8 xw8Var = new xw8(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, xw8Var);
        return xw8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1 A[LOOP:0: B:7:0x0028->B:27:0x00b1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i;
        int i2;
        int i3;
        ArrayList arrayList = this.h0;
        if (arrayList.isEmpty()) {
            b();
            return;
        }
        xw8 orInstallSystemBarStateMonitor = getOrInstallSystemBarStateMonitor();
        b();
        this.i0 = new sz6(orInstallSystemBarStateMonitor, arrayList);
        int childCount = getChildCount();
        int size = this.i0.a.size();
        for (int i4 = 0; i4 < size; i4++) {
            a91 a91Var = (a91) this.i0.a.get(i4);
            Context context = getContext();
            int i5 = i4 + childCount;
            rz6 rz6Var = a91Var.b;
            byte b = a91Var.a;
            int i6 = -1;
            if (b != 1) {
                if (b == 2) {
                    i3 = rz6Var.b;
                    i2 = 48;
                } else if (b == 4) {
                    i = rz6Var.a;
                    i2 = 5;
                } else if (b != 8) {
                    qi0.n(u06.k(b, "Unexpected side: "));
                    return;
                } else {
                    i3 = rz6Var.b;
                    i2 = 80;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, i3, i2);
                lr3 lr3Var = rz6Var.c;
                layoutParams.leftMargin = lr3Var.a;
                layoutParams.topMargin = lr3Var.b;
                layoutParams.rightMargin = lr3Var.c;
                layoutParams.bottomMargin = lr3Var.d;
                View view = new View(context);
                view.setTag(j0);
                view.setTranslationX(rz6Var.f);
                view.setTranslationY(rz6Var.g);
                view.setAlpha(rz6Var.h);
                view.setVisibility(rz6Var.d ? 0 : 8);
                view.setBackground(rz6Var.e);
                ya4 ya4Var = new ya4(layoutParams, view);
                if (rz6Var.i == null) {
                    qi0.p("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
                    return;
                } else {
                    rz6Var.i = ya4Var;
                    addView(view, i5, layoutParams);
                }
            } else {
                i = rz6Var.a;
                i2 = 3;
            }
            i6 = i;
            i3 = -1;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i6, i3, i2);
            lr3 lr3Var2 = rz6Var.c;
            layoutParams2.leftMargin = lr3Var2.a;
            layoutParams2.topMargin = lr3Var2.b;
            layoutParams2.rightMargin = lr3Var2.c;
            layoutParams2.bottomMargin = lr3Var2.d;
            View view2 = new View(context);
            view2.setTag(j0);
            view2.setTranslationX(rz6Var.f);
            view2.setTranslationY(rz6Var.g);
            view2.setAlpha(rz6Var.h);
            view2.setVisibility(rz6Var.d ? 0 : 8);
            view2.setBackground(rz6Var.e);
            ya4 ya4Var2 = new ya4(layoutParams2, view2);
            if (rz6Var.i == null) {
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != j0) {
            sz6 sz6Var = this.i0;
            int childCount = getChildCount() - (sz6Var != null ? sz6Var.a.size() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    public final void b() {
        sz6 sz6Var;
        if (this.i0 != null) {
            removeViews(getChildCount() - this.i0.a.size(), this.i0.a.size());
            int size = this.i0.a.size();
            int i = 0;
            while (true) {
                sz6Var = this.i0;
                if (i >= size) {
                    break;
                }
                ((a91) sz6Var.a.get(i)).b.i = null;
                i++;
            }
            ArrayList arrayList = sz6Var.a;
            if (!sz6Var.f) {
                sz6Var.f = true;
                sz6Var.b.b.remove(sz6Var);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((a91) arrayList.get(size2)).e = null;
                }
                arrayList.clear();
            }
            this.i0 = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof xw8) {
            xw8 xw8Var = (xw8) tag;
            if (xw8Var.b.isEmpty()) {
                xw8Var.a.post(new zm2(xw8Var, (byte) 29));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<a91> list) {
        ArrayList arrayList = this.h0;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            a();
            requestApplyInsets();
        }
    }
}
