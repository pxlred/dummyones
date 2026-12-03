package defpackage;

import android.view.SoundEffectConstants;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qp {
    public static final void a(View view) {
        view.clearViewTranslationCallback();
    }

    public static final int b(int i, boolean z) {
        return SoundEffectConstants.getConstantForFocusDirection(i, z);
    }

    public static final void c(View view) {
        view.setViewTranslationCallback(pp.a);
    }
}
