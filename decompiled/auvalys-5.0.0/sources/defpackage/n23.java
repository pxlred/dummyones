package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n23 implements Runnable {
    public final /* synthetic */ byte X;
    public final Object Y;
    public final Object Z;

    public /* synthetic */ n23(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [nv0] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        try {
            switch (this.X) {
                case 0:
                    k23 k23Var = (k23) this.Z;
                    try {
                        k23Var.e(r55.P((Future) this.Y));
                        return;
                    } catch (Error e) {
                        e = e;
                        k23Var.i(e);
                        return;
                    } catch (RuntimeException e2) {
                        e = e2;
                        k23Var.i(e);
                        return;
                    } catch (ExecutionException e3) {
                        Throwable cause = e3.getCause();
                        if (cause == null) {
                            k23Var.i(e3);
                            return;
                        } else {
                            k23Var.i(cause);
                            return;
                        }
                    }
                case 1:
                    try {
                        nv0 nv0Var = (nv0) this.Z;
                        Object objT = r55.T((tk4) this.Y);
                        qj0 qj0Var = nv0Var.Y;
                        if (qj0Var != null) {
                            qj0Var.a(objT);
                        }
                    } catch (CancellationException unused) {
                        ((nv0) this.Z).cancel(false);
                    } catch (ExecutionException e4) {
                        nv0 nv0Var2 = (nv0) this.Z;
                        Throwable cause2 = e4.getCause();
                        qj0 qj0Var2 = nv0Var2.Y;
                        if (qj0Var2 != null) {
                            qj0Var2.c(cause2);
                        }
                    }
                    return;
                case 2:
                    r81 r81Var = (r81) this.Z;
                    wd5 wd5Var = (wd5) this.Y;
                    ArrayList arrayList = (ArrayList) r81Var.Z;
                    if (!arrayList.isEmpty()) {
                        oh3 oh3VarA = wd5Var.a();
                        if (oh3VarA != null) {
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                ((Bundle) obj).putBinder("extra_session_binder", oh3VarA.asBinder());
                            }
                        }
                        arrayList.clear();
                    }
                    t85 t85Var = (t85) r81Var.X;
                    t85Var.getClass();
                    t85Var.setSessionToken(wd5Var.Y);
                    return;
                case 3:
                    ((ic2) this.Y).accept(this.Z);
                    return;
                default:
                    tk4 tk4Var = (tk4) this.Y;
                    boolean zIsCancelled = tk4Var.isCancelled();
                    dt0 dt0Var = (dt0) this.Z;
                    if (zIsCancelled) {
                        dt0Var.D(null);
                        return;
                    }
                    try {
                        dt0Var.u(f3.f(tk4Var));
                        return;
                    } catch (ExecutionException e5) {
                        Throwable cause3 = e5.getCause();
                        cause3.getClass();
                        dt0Var.u(new tg7(cause3));
                        return;
                    }
            }
        } finally {
            ((nv0) this.Z).k0 = null;
        }
        ((nv0) this.Z).k0 = null;
    }

    public String toString() {
        switch (this.X) {
            case 0:
                return n23.class.getSimpleName() + "," + ((k23) this.Z);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ n23(Object obj, Object obj2, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }
}
