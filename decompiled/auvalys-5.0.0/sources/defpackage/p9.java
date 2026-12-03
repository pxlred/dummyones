package defpackage;

import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p9 extends tt3 {
    public final String k;

    public p9(String str) {
        this.k = str;
    }

    @Override // defpackage.tt3
    public final Object G0(Intent intent, int i) {
        if (i != -1) {
            intent = null;
        }
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }

    @Override // defpackage.tt3
    public final Intent x0(Context context, Object obj) {
        Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType(this.k).putExtra("android.intent.extra.TITLE", (String) obj);
        intentPutExtra.getClass();
        return intentPutExtra;
    }
}
