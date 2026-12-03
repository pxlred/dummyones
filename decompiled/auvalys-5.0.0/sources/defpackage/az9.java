package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class az9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ hz9 a;
    public final /* synthetic */ b0a b;
    public final /* synthetic */ b0a c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public az9(hz9 hz9Var, b0a b0aVar, b0a b0aVar2, int i, View view) {
        this.a = hz9Var;
        this.b = b0aVar;
        this.c = b0aVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        hz9 hz9Var = this.a;
        gz9 gz9Var = hz9Var.a;
        gz9Var.e(animatedFraction);
        float fC = gz9Var.c();
        PathInterpolator pathInterpolator = dz9.e;
        int i = Build.VERSION.SDK_INT;
        b0a b0aVar = this.b;
        pz9 oz9Var = i >= 36 ? new oz9(b0aVar) : i >= 35 ? new nz9(b0aVar) : i >= 34 ? new mz9(b0aVar) : i >= 31 ? new lz9(b0aVar) : i >= 30 ? new kz9(b0aVar) : i >= 29 ? new jz9(b0aVar) : new iz9(b0aVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            yz9 yz9Var = b0aVar.a;
            if (i3 == 0) {
                oz9Var.d(i2, yz9Var.i(i2));
            } else {
                lr3 lr3VarI = yz9Var.i(i2);
                lr3 lr3VarI2 = this.c.a.i(i2);
                float f = 1.0f - fC;
                oz9Var.d(i2, b0a.a(lr3VarI, (int) (((lr3VarI.a - lr3VarI2.a) * f) + 0.5d), (int) (((lr3VarI.b - lr3VarI2.b) * f) + 0.5d), (int) (((lr3VarI.c - lr3VarI2.c) * f) + 0.5d), (int) (((lr3VarI.d - lr3VarI2.d) * f) + 0.5d)));
            }
        }
        dz9.h(this.e, oz9Var.b(), Collections.singletonList(hz9Var));
    }
}
