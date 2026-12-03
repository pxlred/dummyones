package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vy extends BroadcastReceiver {
    public final yk2 a;
    public final dx8 b;
    public final /* synthetic */ eq2 c;

    public vy(eq2 eq2Var, dx8 dx8Var, yk2 yk2Var) {
        this.c = eq2Var;
        this.b = dx8Var;
        this.a = yk2Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new x0((Object) this, (byte) 5));
        }
    }
}
