package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.bq3;
import defpackage.iw3;
import defpackage.ww6;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements bq3 {
    @Override // defpackage.bq3
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.bq3
    public final Object b(Context context) {
        Choreographer.getInstance().postFrameCallback(new iw3(this, context.getApplicationContext()));
        return new ww6((byte) 2);
    }
}
