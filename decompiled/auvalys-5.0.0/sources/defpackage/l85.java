package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l85 {
    public final Context a;
    public final MediaBrowser b;
    public final Bundle c;
    public final j85 d = new j85(this);
    public final ot e = new ot();
    public ka4 f;
    public Messenger g;
    public wd5 h;

    public l85(Context context, ComponentName componentName, z44 z44Var, Bundle bundle) {
        this.a = context;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        this.c = bundle2;
        bundle2.putInt("extra_client_version", 1);
        bundle2.putInt("extra_calling_pid", Process.myPid());
        z44Var.Z = this;
        k85 k85Var = (k85) z44Var.Y;
        k85Var.getClass();
        this.b = new MediaBrowser(context, componentName, k85Var, bundle2);
    }
}
