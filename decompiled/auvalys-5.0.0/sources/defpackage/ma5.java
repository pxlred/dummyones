package defpackage;

import com.auvalys.music.feature.widget.WidgetControlReceiver;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ma5 implements Runnable {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ y95 Y;

    public /* synthetic */ ma5(y95 y95Var) {
        this.Y = y95Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        y95 y95Var = this.Y;
        switch (b) {
            case 0:
                y95Var.V0();
                break;
            default:
                int i = WidgetControlReceiver.a;
                try {
                    y95Var.V0();
                    break;
                } catch (Throwable unused) {
                    return;
                }
        }
    }

    public /* synthetic */ ma5(WidgetControlReceiver widgetControlReceiver, y95 y95Var) {
        this.Y = y95Var;
    }
}
