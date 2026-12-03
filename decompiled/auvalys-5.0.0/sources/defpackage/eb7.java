package defpackage;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eb7 implements vi1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ eb7(Activity activity, byte b) {
        this.a = b;
        this.b = activity;
    }

    @Override // defpackage.vi1
    public final void accept(Object obj) {
        byte b = this.a;
        Activity activity = this.b;
        Intent intent = (Intent) obj;
        switch (b) {
            case 0:
                intent.getClass();
                b76.f(activity, intent);
                break;
            default:
                intent.getClass();
                wz0.g(activity, intent);
                break;
        }
    }
}
