package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eo3 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ l0 Y;

    public /* synthetic */ eo3(l0 l0Var) {
        this.Y = l0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        Map mapSingletonMap;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        l0 l0Var = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                m52.b(l0Var, (lf1) obj, o42.t0(7));
                break;
            default:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                if (zBooleanValue) {
                    mapSingletonMap = q65.i0(new g76("id", str), new g76("invite", "1"));
                } else {
                    mapSingletonMap = Collections.singletonMap("id", str);
                    mapSingletonMap.getClass();
                }
                l0Var.b(new kk7("temu.page", mapSingletonMap));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ eo3(l0 l0Var, int i) {
        this.Y = l0Var;
    }
}
