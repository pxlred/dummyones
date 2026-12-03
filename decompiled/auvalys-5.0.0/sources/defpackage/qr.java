package defpackage;

import ai.onnxruntime.R;
import com.auvalys.music.AuvalysApp;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qr implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ AuvalysApp Y;

    public /* synthetic */ qr(AuvalysApp auvalysApp, byte b) {
        this.X = b;
        this.Y = auvalysApp;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        String string;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        AuvalysApp auvalysApp = this.Y;
        switch (b) {
            case 0:
                g76 g76Var = (g76) obj;
                String str = (String) g76Var.X;
                boolean zBooleanValue = ((Boolean) g76Var.Y).booleanValue();
                List list = p64.a;
                p64.a(auvalysApp, str, zBooleanValue);
                return dj9Var;
            default:
                as4 as4Var = (as4) obj;
                if (tt3.o0(as4Var, zr4.a)) {
                    string = auvalysApp.getString(R.string.live_kicked);
                } else if (tt3.o0(as4Var, yr4.a)) {
                    string = auvalysApp.getString(R.string.live_room_ended);
                } else {
                    if (!(as4Var instanceof xr4)) {
                        k91.d();
                        return null;
                    }
                    xr4 xr4Var = (xr4) as4Var;
                    string = auvalysApp.getString(xr4Var.b ? R.string.live_usulan_taken : R.string.live_usulan_declined, xr4Var.a);
                }
                string.getClass();
                e86 e86Var = jb9.a;
                jb9.b(string, null);
                return dj9Var;
        }
    }
}
