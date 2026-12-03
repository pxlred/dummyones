package defpackage;

import android.content.BroadcastReceiver;
import android.os.Handler;
import com.auvalys.music.feature.widget.WidgetControlReceiver;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qa2 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ qa2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
        this.k0 = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        Object obj = this.k0;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        switch (b) {
            case 0:
                ((r81) obj6).p((ep0) obj5, (ep0) obj4, (at8) obj3, (at8) obj2, (Map.Entry) obj);
                return;
            default:
                fa5 fa5Var = (fa5) obj6;
                WidgetControlReceiver widgetControlReceiver = (WidgetControlReceiver) obj5;
                Handler handler = (Handler) obj4;
                String str = (String) obj3;
                vc7 vc7Var = (vc7) obj2;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) obj;
                int i = WidgetControlReceiver.a;
                try {
                    y95 y95Var = (y95) fa5Var.get();
                    try {
                        y95Var.getClass();
                        WidgetControlReceiver.b(y95Var, str);
                    } catch (Throwable unused) {
                    }
                    handler.postDelayed(new ma5(widgetControlReceiver, y95Var), 3000L);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
        }
    }
}
