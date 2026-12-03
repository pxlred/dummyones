package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w85 implements Runnable {
    public final /* synthetic */ cj4 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ cj4 i0;

    public w85(cj4 cj4Var, cj4 cj4Var2, int i, String str, int i2, Bundle bundle) {
        this.i0 = cj4Var;
        this.X = cj4Var2;
        this.Y = i;
        this.Z = str;
        this.h0 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        q85 q85Var;
        cj4 cj4Var = this.X;
        IBinder binder = ((Messenger) cj4Var.X).getBinder();
        cj4 cj4Var2 = this.i0;
        ((oc5) cj4Var2.X).i0.remove(binder);
        oc5 oc5Var = (oc5) cj4Var2.X;
        Iterator it = oc5Var.h0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            q85 q85Var2 = (q85) it.next();
            if (q85Var2.c == this.Y) {
                q85Var = (TextUtils.isEmpty(this.Z) || this.h0 <= 0) ? new q85(oc5Var, q85Var2.a, q85Var2.b, q85Var2.c, cj4Var) : null;
                it.remove();
            }
        }
        if (q85Var == null) {
            q85Var = new q85(oc5Var, this.Z, this.h0, this.Y, cj4Var);
        }
        oc5Var.i0.put(binder, q85Var);
        try {
            binder.linkToDeath(q85Var, 0);
        } catch (RemoteException unused) {
            r55.p0("MBServiceCompat", "IBinder is already dead.");
        }
    }
}
