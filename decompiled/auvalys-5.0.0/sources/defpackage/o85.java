package defpackage;

import android.os.Bundle;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o85 extends v85 {
    public final /* synthetic */ q85 e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Bundle g;
    public final /* synthetic */ Bundle h;
    public final /* synthetic */ oc5 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o85(oc5 oc5Var, String str, q85 q85Var, String str2, Bundle bundle, Bundle bundle2) {
        super(str);
        this.i = oc5Var;
        this.e = q85Var;
        this.f = str2;
        this.g = bundle;
        this.h = bundle2;
    }

    @Override // defpackage.v85
    public final void d(Object obj) {
        List list = (List) obj;
        ot otVar = this.i.i0;
        q85 q85Var = this.e;
        cj4 cj4Var = q85Var.e;
        String str = q85Var.a;
        cj4Var.getClass();
        Object obj2 = otVar.get(((Messenger) cj4Var.X).getBinder());
        String str2 = this.f;
        if (obj2 != q85Var) {
            r55.J("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + str + " id=" + str2);
            return;
        }
        try {
            cj4Var.E(str2, list, this.g, this.h);
        } catch (RemoteException unused) {
            r55.p0("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str2 + " package=" + str);
        }
    }
}
