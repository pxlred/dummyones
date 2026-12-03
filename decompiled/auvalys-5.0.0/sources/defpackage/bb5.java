package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bb5 implements ServiceConnection {
    public final Bundle X;
    public final /* synthetic */ db5 Y;

    public bb5(db5 db5Var, Bundle bundle) {
        this.Y = db5Var;
        this.X = bundle;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        y95 y95Var = this.Y.a;
        Objects.requireNonNull(y95Var);
        y95Var.X0(new ma5(y95Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ma5 ma5Var;
        db5 db5Var = this.Y;
        zy7 zy7Var = db5Var.e;
        y95 y95Var = db5Var.a;
        try {
            try {
                if (zy7Var.a.g().equals(componentName.getPackageName())) {
                    rh3 rh3VarH0 = ye5.H0(iBinder);
                    if (rh3VarH0 != null) {
                        String packageName = db5Var.d.getPackageName();
                        int iMyPid = Process.myPid();
                        Bundle bundle = this.X;
                        y95Var.getClass();
                        rh3VarH0.i0(db5Var.c, new mh1(packageName, iMyPid, bundle).b());
                        return;
                    }
                    r55.M("MCImplBase", "Service interface is missing.");
                    Objects.requireNonNull(y95Var);
                    ma5Var = new ma5(y95Var);
                } else {
                    r55.M("MCImplBase", "Expected connection to " + zy7Var.a.g() + " but is connected to " + componentName);
                    Objects.requireNonNull(y95Var);
                    ma5Var = new ma5(y95Var);
                }
            } catch (RemoteException unused) {
                r55.p0("MCImplBase", "Service " + componentName + " has died prematurely");
                Objects.requireNonNull(y95Var);
                ma5Var = new ma5(y95Var);
            }
            y95Var.X0(ma5Var);
        } catch (Throwable th) {
            Objects.requireNonNull(y95Var);
            y95Var.X0(new ma5(y95Var));
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        y95 y95Var = this.Y.a;
        Objects.requireNonNull(y95Var);
        y95Var.X0(new ma5(y95Var));
    }
}
