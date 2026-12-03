package defpackage;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ns0 implements j42 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ Window b;
    public final /* synthetic */ float c;

    public ns0(Activity activity, Window window, float f) {
        this.a = activity;
        this.b = window;
        this.c = f;
    }

    @Override // defpackage.j42
    public final void a() {
        Activity activity = this.a;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Window window = this.b;
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = this.c;
        window.setAttributes(attributes);
    }
}
