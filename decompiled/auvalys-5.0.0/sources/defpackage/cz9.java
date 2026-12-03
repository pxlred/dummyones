package defpackage;

import ai.onnxruntime.R;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cz9 implements View.OnApplyWindowInsetsListener {
    public final d71 a;
    public b0a b;

    public cz9(View view, d71 d71Var) {
        b0a b0aVarB;
        this.a = d71Var;
        int i = au9.a;
        b0a b0aVarA = wt9.a(view);
        if (b0aVarA != null) {
            int i2 = Build.VERSION.SDK_INT;
            b0aVarB = (i2 >= 36 ? new oz9(b0aVarA) : i2 >= 35 ? new nz9(b0aVarA) : i2 >= 34 ? new mz9(b0aVarA) : i2 >= 31 ? new lz9(b0aVarA) : i2 >= 30 ? new kz9(b0aVarA) : i2 >= 29 ? new jz9(b0aVarA) : new iz9(b0aVarA)).b();
        } else {
            b0aVarB = null;
        }
        this.b = b0aVarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = b0a.c(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        b0a b0aVarC = b0a.c(windowInsets, view);
        yz9 yz9Var = b0aVarC.a;
        b0a b0aVarA = this.b;
        if (b0aVarA == null) {
            int i = au9.a;
            b0aVarA = wt9.a(view);
            this.b = b0aVarA;
        }
        if (b0aVarA == null) {
            this.b = b0aVarC;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            d71 d71VarJ = dz9.j(view);
            if (d71VarJ == null || !Objects.equals((b0a) d71VarJ.Y, b0aVarC)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                b0a b0aVar = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    lr3 lr3VarI = yz9Var.i(i2);
                    lr3 lr3VarI2 = b0aVar.a.i(i2);
                    int i3 = lr3VarI.a;
                    int i4 = lr3VarI.d;
                    int i5 = lr3VarI.c;
                    int i6 = lr3VarI.b;
                    int i7 = lr3VarI2.a;
                    int i8 = lr3VarI2.d;
                    int[] iArr4 = iArr2;
                    int i9 = lr3VarI2.c;
                    int i10 = lr3VarI2.b;
                    if (i3 > i7 || i6 > i10 || i5 > i9 || i4 > i8) {
                        iArr = iArr3;
                        z = true;
                    } else {
                        iArr = iArr3;
                        z = false;
                    }
                    if (z != (i3 < i7 || i6 < i10 || i5 < i9 || i4 < i8)) {
                        if (z) {
                            iArr4[0] = iArr4[0] | i2;
                        } else {
                            iArr[0] = iArr[0] | i2;
                        }
                    }
                    i2 <<= 1;
                    iArr2 = iArr4;
                    iArr3 = iArr;
                }
                int i11 = iArr2[0];
                int i12 = iArr3[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.b = b0aVarC;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    b0a b0aVar2 = this.b;
                    hz9 hz9Var = new hz9(i13, (i11 & 8) != 0 ? dz9.e : (i12 & 8) != 0 ? dz9.f : (i11 & 519) != 0 ? dz9.g : (i12 & 519) != 0 ? dz9.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    hz9Var.a.e(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(hz9Var.a.b());
                    lr3 lr3VarI3 = yz9Var.i(i13);
                    lr3 lr3VarI4 = b0aVar2.a.i(i13);
                    int iMin = Math.min(lr3VarI3.a, lr3VarI4.a);
                    int i14 = lr3VarI3.b;
                    int i15 = lr3VarI4.b;
                    int iMin2 = Math.min(i14, i15);
                    int i16 = lr3VarI3.c;
                    int i17 = lr3VarI4.c;
                    int iMin3 = Math.min(i16, i17);
                    int i18 = lr3VarI3.d;
                    int i19 = lr3VarI4.d;
                    ka4 ka4Var = new ka4(lr3.c(iMin, iMin2, iMin3, Math.min(i18, i19)), lr3.c(Math.max(lr3VarI3.a, lr3VarI4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 28);
                    dz9.g(view, hz9Var, b0aVarC, false);
                    duration.addUpdateListener(new az9(hz9Var, b0aVarC, b0aVar2, i13, view));
                    duration.addListener(new bz9(hz9Var, view));
                    i06 i06Var = new i06(view, new s85(view, hz9Var, ka4Var, duration));
                    view.getViewTreeObserver().addOnPreDrawListener(i06Var);
                    view.addOnAttachStateChangeListener(i06Var);
                    this.b = b0aVarC;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
