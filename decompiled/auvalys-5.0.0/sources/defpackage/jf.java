package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.view.KeyEvent;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jf extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent keyEvent;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kf kfVar = (kf) obj;
                kfVar.c.execute(new hf(kfVar, (byte) 2));
                break;
            case 1:
                ao aoVar = (ao) obj;
                if (!isInitialStickyBroadcast()) {
                    aoVar.g(xy.b(context, intent, (ty) aoVar.k, (AudioDeviceInfo) aoVar.j, aoVar.d()));
                    break;
                }
                break;
            case 2:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                    ((ca5) ((ka4) ((se5) obj).m.Z).Y).a.dispatchMediaButtonEvent(keyEvent);
                    break;
                }
                break;
            default:
                ((Executor) ((ev5) obj).Z).execute(new vl5((Object) this, (Object) context, (byte) 3));
                break;
        }
    }
}
