package defpackage;

import android.hardware.camera2.CaptureResult;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y41 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Map Y;

    public /* synthetic */ y41(Map map, byte b) {
        this.X = b;
        this.Y = map;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        boolean z = true;
        Map map = this.Y;
        switch (b) {
            case 0:
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                gc7Var.c("m");
                StringBuilder sb = gc7Var.a;
                sb.append('{');
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!z) {
                        sb.append(',');
                    }
                    a52.V(sb, str);
                    sb.append(':');
                    a52.V(sb, str2);
                    z = false;
                }
                sb.append('}');
                return dj9.a;
            case 1:
                return (Long) map.get(((xb8) obj).a);
            case 2:
                rk4 rk4Var = (rk4) obj;
                rk4Var.getClass();
                oc9 oc9Var = (oc9) map.get(rk4Var.b.a);
                if (oc9Var != null) {
                    u02.G0 = new g76(oc9Var, new bh5(null, null, null, false, null, 63));
                    b14.c(oc9Var);
                }
                return dj9.a;
            case 3:
                String str3 = (String) obj;
                Float f = (Float) map.get(str3);
                return f == null ? wl5.b(str3) : f;
            case 4:
                li liVar = (li) obj;
                liVar.getClass();
                Iterator it = map.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        CaptureResult.Key key = (CaptureResult.Key) entry2.getKey();
                        List list = (List) entry2.getValue();
                        key.getClass();
                        if (!i81.D0(list, liVar.X.get(key))) {
                            z = false;
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                rk4 rk4Var2 = (rk4) obj;
                rk4Var2.getClass();
                oc9 oc9Var2 = (oc9) map.get(rk4Var2.b.a);
                if (oc9Var2 != null) {
                    u02.G0 = new g76(oc9Var2, new bh5(null, null, null, false, null, 63));
                    b14.c(oc9Var2);
                }
                return dj9.a;
        }
    }
}
