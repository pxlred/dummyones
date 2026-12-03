package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class r33 implements pe9, qw1, py8 {
    private boolean isStarted;

    @Override // defpackage.pe9
    public abstract Drawable getDrawable();

    @Override // defpackage.pe9
    public abstract View getView();

    @Override // defpackage.py8
    public void onError(ti3 ti3Var) {
        updateImage(ti3Var);
    }

    @Override // defpackage.qw1
    public void onStart(bi4 bi4Var) {
        this.isStarted = true;
        updateAnimation();
    }

    @Override // defpackage.qw1
    public void onStop(bi4 bi4Var) {
        this.isStarted = false;
        updateAnimation();
    }

    @Override // defpackage.py8
    public void onSuccess(ti3 ti3Var) {
        updateImage(ti3Var);
    }

    public abstract void setDrawable(Drawable drawable);

    public final void updateAnimation() {
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.isStarted) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public final void updateImage(ti3 ti3Var) {
        Drawable drawableK = ti3Var != null ? q42.k(ti3Var, getView().getResources()) : null;
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable != null) {
            animatable.stop();
        }
        setDrawable(drawableK);
        updateAnimation();
    }

    @Override // defpackage.py8
    public void onStart(ti3 ti3Var) {
        updateImage(ti3Var);
    }
}
