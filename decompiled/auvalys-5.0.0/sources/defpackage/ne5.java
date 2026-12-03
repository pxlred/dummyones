package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ jj6 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ ne5(jj6 jj6Var, int i, byte b) {
        this.X = b;
        this.Y = jj6Var;
        this.Z = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        int i = this.Z;
        jj6 jj6Var = this.Y;
        switch (b) {
            case 0:
                if (jj6Var.Q0(25) || jj6Var.Q0(33)) {
                    if (!jj6Var.Q0(33)) {
                        jj6Var.E0(i);
                        break;
                    } else {
                        jj6Var.I(i, 1);
                        break;
                    }
                }
                break;
            default:
                if (jj6Var.Q0(26) || jj6Var.Q0(34)) {
                    if (i == -100) {
                        if (!jj6Var.Q0(34)) {
                            jj6Var.o0(true);
                            break;
                        } else {
                            jj6Var.F(1, true);
                            break;
                        }
                    } else if (i == -1) {
                        if (!jj6Var.Q0(34)) {
                            jj6Var.H();
                            break;
                        } else {
                            jj6Var.d0(1);
                            break;
                        }
                    } else if (i == 1) {
                        if (!jj6Var.Q0(34)) {
                            jj6Var.A0();
                            break;
                        } else {
                            jj6Var.K(1);
                            break;
                        }
                    } else if (i == 100) {
                        if (!jj6Var.Q0(34)) {
                            jj6Var.o0(false);
                            break;
                        } else {
                            jj6Var.F(1, false);
                            break;
                        }
                    } else if (i == 101) {
                        if (!jj6Var.Q0(34)) {
                            jj6Var.o0(!jj6Var.Z0());
                            break;
                        } else {
                            jj6Var.F(1, !jj6Var.Z0());
                            break;
                        }
                    } else {
                        wl1.z("onAdjustVolume: Ignoring unknown direction: ", i, "VolumeProviderCompat");
                        break;
                    }
                }
                break;
        }
    }
}
