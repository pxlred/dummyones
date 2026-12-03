package defpackage;

import com.auvalys.music.feature.widget.WidgetSettingsActivity;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ry9 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ky9 Y;
    public final /* synthetic */ g76 Z;
    public final /* synthetic */ WidgetSettingsActivity h0;

    public /* synthetic */ ry9(ky9 ky9Var, g76 g76Var, WidgetSettingsActivity widgetSettingsActivity, byte b) {
        this.X = b;
        this.Y = ky9Var;
        this.Z = g76Var;
        this.h0 = widgetSettingsActivity;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = WidgetSettingsActivity.A0;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    i89.a(rw.Y(1919628376, new ry9(this.Y, this.Z, this.h0, b2), b33Var), b33Var, 6);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = WidgetSettingsActivity.A0;
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    WidgetSettingsActivity widgetSettingsActivity = this.h0;
                    int i3 = widgetSettingsActivity.z0;
                    boolean zI = b33Var2.i(widgetSettingsActivity);
                    Object objP = b33Var2.P();
                    zh0 zh0Var = kf1.a;
                    if (zI || objP == zh0Var) {
                        w14 w14Var = new w14(1, widgetSettingsActivity, WidgetSettingsActivity.class, "done", "done(Lcom/auvalys/music/feature/widget/WidgetOptions;)V", 0, (byte) 10);
                        b33Var2.k0(w14Var);
                        objP = w14Var;
                    }
                    h13 h13Var = (h13) ((h23) objP);
                    boolean zI2 = b33Var2.i(widgetSettingsActivity);
                    Object objP2 = b33Var2.P();
                    if (zI2 || objP2 == zh0Var) {
                        ir6 ir6Var = new ir6(0, widgetSettingsActivity, WidgetSettingsActivity.class, "finish", "finish()V", 0, (byte) 23);
                        b33Var2.k0(ir6Var);
                        objP2 = ir6Var;
                    }
                    List list = ky9.q;
                    l80.n(this.Y, this.Z, i3, h13Var, (f13) ((h23) objP2), b33Var2, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
