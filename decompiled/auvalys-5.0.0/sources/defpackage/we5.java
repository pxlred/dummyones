package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.session.MediaSessionService;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class we5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ MediaSessionService Y;
    public final /* synthetic */ jc5 Z;

    public /* synthetic */ we5(MediaSessionService mediaSessionService, jc5 jc5Var, byte b) {
        this.X = b;
        this.Y = mediaSessionService;
        this.Z = jc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        MediaSessionService mediaSessionService = this.Y;
        switch (b) {
            case 0:
                jc5 jc5Var = this.Z;
                tc5 tc5Var = jc5Var.a;
                int i = MediaSessionService.n0;
                ed5 ed5VarD = mediaSessionService.d(null);
                MediaSessionService mediaSessionService2 = ed5VarD.X;
                HashMap map = ed5VarD.l0;
                if (!map.containsKey(jc5Var)) {
                    dd5 dd5Var = new dd5(ed5VarD, mediaSessionService2, jc5Var);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("androidx.media3.session.MediaNotificationManager", true);
                    zy7 zy7Var = tc5Var.j;
                    zy7Var.getClass();
                    Bundle bundle2 = Bundle.EMPTY;
                    ao9.t();
                    Bundle bundle3 = new Bundle(bundle);
                    Looper mainLooper = Looper.getMainLooper();
                    mainLooper.getClass();
                    fa5 fa5Var = new fa5(mainLooper);
                    ao9.P(new Handler(mainLooper), new v95(fa5Var, new y95(mediaSessionService2, zy7Var, bundle3, dd5Var, mainLooper, fa5Var, zy7Var.a.e() ? new yq3((Object) new ds1(new ev5(mediaSessionService2, (byte) 1)), (byte) 8) : null), (byte) 0));
                    map.put(jc5Var, new cd5(fa5Var));
                    fa5Var.a(new qm0((Object) ed5VarD, (Object) fa5Var, (Object) dd5Var, (Object) jc5Var, (byte) 8), ed5VarD.i0);
                }
                tc5Var.w = new du1(mediaSessionService);
                break;
            default:
                int i2 = MediaSessionService.n0;
                HashMap map2 = mediaSessionService.d(null).l0;
                jc5 jc5Var2 = this.Z;
                cd5 cd5Var = (cd5) map2.remove(jc5Var2);
                if (cd5Var != null) {
                    y95.W0(cd5Var.a);
                }
                jc5Var2.a.w = null;
                break;
        }
    }
}
