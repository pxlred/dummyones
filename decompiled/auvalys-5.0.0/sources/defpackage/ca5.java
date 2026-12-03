package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ca5 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final wd5 e;

    public ca5(Context context, wd5 wd5Var) {
        this.e = wd5Var;
        MediaController mediaController = new MediaController(context, wd5Var.Y);
        this.a = mediaController;
        if (wd5Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ba5(this));
        }
    }

    public final void a() {
        oh3 oh3VarA = this.e.a();
        if (oh3VarA == null) {
            return;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ib5 ib5Var = (ib5) obj;
            z95 z95Var = new z95(ib5Var);
            this.d.put(ib5Var, z95Var);
            ib5Var.c = z95Var;
            try {
                oh3VarA.j0(z95Var);
                ib5Var.c(13, null);
            } catch (RemoteException | SecurityException e) {
                r55.N("MediaControllerCompat", "Dead object in registerCallback.", e);
            }
        }
        arrayList.clear();
    }

    public final void b(ib5 ib5Var) {
        MediaController mediaController = this.a;
        aa5 aa5Var = ib5Var.a;
        aa5Var.getClass();
        mediaController.unregisterCallback(aa5Var);
        synchronized (this.b) {
            oh3 oh3VarA = this.e.a();
            if (oh3VarA != null) {
                z95 z95Var = (z95) this.d.remove(ib5Var);
                if (z95Var != null) {
                    ib5Var.c = null;
                    if (oh3VarA.asBinder().isBinderAlive()) {
                        try {
                            oh3VarA.Z(z95Var);
                        } catch (RemoteException | SecurityException e) {
                            r55.q0("MediaControllerCompat", "Dead object in unregisterCallbackListener.", e);
                        }
                    }
                }
            } else {
                this.c.remove(ib5Var);
            }
        }
    }
}
