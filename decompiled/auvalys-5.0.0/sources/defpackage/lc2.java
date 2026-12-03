package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lc2 extends View {
    public final /* synthetic */ dh1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc2(dh1 dh1Var, Context context) {
        super(context);
        this.h0 = dh1Var;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.h0.run();
    }
}
