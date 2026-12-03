package defpackage;

import android.os.RemoteException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zd5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tc5 Y;

    public /* synthetic */ zd5(tc5 tc5Var, byte b) {
        this.X = b;
        this.Y = tc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        tc5 tc5Var = this.Y;
        switch (b) {
            case 0:
                de5 de5Var = tc5Var.v;
                if (de5Var != null) {
                    tc5Var.t.p0(de5Var);
                    return;
                }
                return;
            case 1:
                du1 du1Var = tc5Var.w;
                if (du1Var != null) {
                    du1Var.a.m(tc5Var.k, false);
                    return;
                }
                return;
            case 2:
                synchronized (tc5Var.a) {
                    try {
                        if (tc5Var.y) {
                            return;
                        }
                        sy7 sy7VarV0 = tc5Var.t.V0();
                        if (!tc5Var.c.hasMessages(1) && kg5.a(sy7VarV0, tc5Var.s.c)) {
                            aj0 aj0Var = tc5Var.g.h;
                            fm3 fm3VarU0 = aj0Var.u0();
                            for (int i = 0; i < fm3VarU0.size(); i++) {
                                md5 md5Var = (md5) fm3VarU0.get(i);
                                aj0Var.w0(md5Var);
                                tc5Var.c(md5Var, new ae5(sy7VarV0, aj0Var.J0(md5Var, 16), aj0Var.J0(md5Var, 17), md5Var));
                            }
                            try {
                                tc5Var.h.i.m(0, sy7VarV0, true, true, 0);
                            } catch (RemoteException e) {
                                r55.N("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                        tc5Var.D();
                        return;
                    } finally {
                    }
                }
            default:
                tc5Var.D();
                return;
        }
    }
}
