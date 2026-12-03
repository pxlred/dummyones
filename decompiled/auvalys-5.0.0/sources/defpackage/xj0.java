package defpackage;

import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xj0 implements nj0 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ dt0 Y;

    public /* synthetic */ xj0(dt0 dt0Var, byte b) {
        this.X = b;
        this.Y = dt0Var;
    }

    @Override // defpackage.nj0
    public final void s(e77 e77Var, kg7 kg7Var) throws p32 {
        byte b = this.X;
        dt0 dt0Var = this.Y;
        switch (b) {
            case 0:
                dt0Var.C(kg7Var, wj0.Y);
                break;
            case 1:
                if (!(dt0Var.p() instanceof mw5)) {
                    kg7Var.close();
                    break;
                } else {
                    dt0Var.u(kg7Var);
                    break;
                }
            default:
                if (!(dt0Var.p() instanceof mw5)) {
                    kg7Var.close();
                    break;
                } else {
                    dt0Var.u(kg7Var);
                    break;
                }
        }
    }

    @Override // defpackage.nj0
    public final void y(e77 e77Var, IOException iOException) {
        yg8 vg8Var;
        byte b = this.X;
        dt0 dt0Var = this.Y;
        switch (b) {
            case 0:
                dt0Var.u(new tg7(iOException));
                break;
            case 1:
                if (dt0Var.p() instanceof mw5) {
                    dt0Var.u(new tg7(iOException));
                    break;
                }
                break;
            default:
                if (iOException instanceof yg8) {
                    vg8Var = (yg8) iOException;
                } else {
                    vg8Var = ((iOException instanceof UnknownHostException) || (iOException instanceof ConnectException) || (iOException instanceof NoRouteToHostException)) ? new vg8(iOException) : new ug8("network: ".concat(iOException.getClass().getSimpleName()), iOException);
                }
                dt0Var.u(new tg7(vg8Var));
                break;
        }
    }
}
