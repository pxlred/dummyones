package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ye0 {
    public final dr5 a;

    public ye0(byte b) {
        switch (b) {
            case 1:
                this.a = new dr5(new r94[16]);
                break;
            default:
                this.a = new dr5(new cj1[16]);
                break;
        }
    }

    public void a(CancellationException cancellationException) {
        dr5 dr5Var = this.a;
        int i = dr5Var.Z;
        ct0[] ct0VarArr = new ct0[i];
        for (int i2 = 0; i2 < i; i2++) {
            ct0VarArr[i2] = ((cj1) dr5Var.X[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            ct0VarArr[i3].D(cancellationException);
        }
        if (dr5Var.Z == 0) {
            return;
        }
        jq3.c("uncancelled requests present");
    }

    public void b() {
        dr5 dr5Var = this.a;
        ps3 ps3VarN0 = v62.n0(0, dr5Var.Z);
        int i = ps3VarN0.X;
        int i2 = ps3VarN0.Y;
        if (i <= i2) {
            while (true) {
                ((cj1) dr5Var.X[i]).b.u(dj9.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        dr5Var.g();
    }
}
