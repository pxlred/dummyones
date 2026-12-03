package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w77 implements n68 {
    public final View b;

    public w77(View view) {
        this.b = view;
    }

    public static v22 a(int i, int i2, int i3) {
        if (i == -2) {
            return u22.a;
        }
        int i4 = i - i3;
        if (i4 > 0) {
            t22.a(i4);
            return new t22(i4);
        }
        int i5 = i2 - i3;
        if (i5 <= 0) {
            return null;
        }
        t22.a(i5);
        return new t22(i5);
    }

    public final e68 b() {
        View view = this.b;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        v22 v22VarA = a(layoutParams != null ? layoutParams.width : -1, view.getWidth(), view.getPaddingRight() + view.getPaddingLeft());
        if (v22VarA == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        v22 v22VarA2 = a(layoutParams2 != null ? layoutParams2.height : -1, view.getHeight(), view.getPaddingBottom() + view.getPaddingTop());
        if (v22VarA2 == null) {
            return null;
        }
        return new e68(v22VarA, v22VarA2);
    }

    @Override // defpackage.n68
    public final Object e(ek1 ek1Var) {
        e68 e68VarB = b();
        if (e68VarB != null) {
            return e68VarB;
        }
        dt0 dt0Var = new dt0(1, a52.N(ek1Var));
        dt0Var.q();
        ViewTreeObserver viewTreeObserver = this.b.getViewTreeObserver();
        qu9 qu9Var = new qu9(this, viewTreeObserver, dt0Var);
        viewTreeObserver.addOnPreDrawListener(qu9Var);
        dt0Var.s(new l72(this, viewTreeObserver, qu9Var, (byte) 1));
        return dt0Var.o();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w77) && tt3.o0(this.b, ((w77) obj).b);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "RealViewSizeResolver(view=" + this.b + ", subtractPadding=true)";
    }
}
