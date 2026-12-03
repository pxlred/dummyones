package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class im implements b85 {
    public final /* synthetic */ du9 a;
    public final /* synthetic */ p74 b;

    public im(du9 du9Var, p74 p74Var) {
        this.a = du9Var;
        this.b = p74Var;
    }

    @Override // defpackage.b85
    public final int a(kt3 kt3Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        du9 du9Var = this.a;
        ViewGroup.LayoutParams layoutParams = du9Var.getLayoutParams();
        layoutParams.getClass();
        du9Var.measure(iMakeMeasureSpec, km.f(0, i, layoutParams.height));
        return du9Var.getMeasuredWidth();
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        du9 du9Var = this.a;
        int childCount = du9Var.getChildCount();
        he2 he2Var = he2.X;
        if (childCount == 0) {
            return e85Var.c0(qi1.j(j), qi1.i(j), he2Var, new gk((byte) 5));
        }
        if (qi1.j(j) != 0) {
            du9Var.getChildAt(0).setMinimumWidth(qi1.j(j));
        }
        if (qi1.i(j) != 0) {
            du9Var.getChildAt(0).setMinimumHeight(qi1.i(j));
        }
        int iJ = qi1.j(j);
        int iH = qi1.h(j);
        ViewGroup.LayoutParams layoutParams = du9Var.getLayoutParams();
        layoutParams.getClass();
        int iF = km.f(iJ, iH, layoutParams.width);
        int i = qi1.i(j);
        int iG = qi1.g(j);
        ViewGroup.LayoutParams layoutParams2 = du9Var.getLayoutParams();
        layoutParams2.getClass();
        du9Var.measure(iF, km.f(i, iG, layoutParams2.height));
        return e85Var.c0(du9Var.getMeasuredWidth(), du9Var.getMeasuredHeight(), he2Var, new em(du9Var, this.b, (byte) 2));
    }

    @Override // defpackage.b85
    public final int c(kt3 kt3Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        du9 du9Var = this.a;
        ViewGroup.LayoutParams layoutParams = du9Var.getLayoutParams();
        layoutParams.getClass();
        du9Var.measure(iMakeMeasureSpec, km.f(0, i, layoutParams.height));
        return du9Var.getMeasuredWidth();
    }

    @Override // defpackage.b85
    public final int d(kt3 kt3Var, List list, int i) {
        du9 du9Var = this.a;
        ViewGroup.LayoutParams layoutParams = du9Var.getLayoutParams();
        layoutParams.getClass();
        du9Var.measure(km.f(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return du9Var.getMeasuredHeight();
    }

    @Override // defpackage.b85
    public final int e(kt3 kt3Var, List list, int i) {
        du9 du9Var = this.a;
        ViewGroup.LayoutParams layoutParams = du9Var.getLayoutParams();
        layoutParams.getClass();
        du9Var.measure(km.f(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return du9Var.getMeasuredHeight();
    }
}
