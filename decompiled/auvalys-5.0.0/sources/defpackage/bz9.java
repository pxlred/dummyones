package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bz9 extends AnimatorListenerAdapter {
    public final /* synthetic */ hz9 a;
    public final /* synthetic */ View b;

    public bz9(hz9 hz9Var, View view) {
        this.a = hz9Var;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hz9 hz9Var = this.a;
        hz9Var.a.e(1.0f);
        dz9.f(hz9Var, this.b);
    }
}
