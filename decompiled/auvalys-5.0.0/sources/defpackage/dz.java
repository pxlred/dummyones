package defpackage;

import android.media.AudioManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dz implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dz(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        ty tyVar;
        byte b = this.a;
        Object obj = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                fz fzVar = (fz) obj;
                fzVar.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        ol2 ol2Var = fzVar.c;
                        if (ol2Var != null) {
                            ol2Var.l0.b(33, -1, 0).b();
                        }
                        fzVar.a();
                        fzVar.b(1);
                        break;
                    } else if (i == 1) {
                        fzVar.b(2);
                        ol2 ol2Var2 = fzVar.c;
                        if (ol2Var2 != null) {
                            ol2Var2.l0.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        wl1.z("Unknown focus change type: ", i, "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((tyVar = fzVar.d) == null || tyVar.a != 1)) {
                    fzVar.b(4);
                    break;
                } else {
                    ol2 ol2Var3 = fzVar.c;
                    if (ol2Var3 != null) {
                        ol2Var3.l0.b(33, 0, 0).b();
                    }
                    fzVar.b(3);
                    break;
                }
                break;
            default:
                mu2 mu2Var = (mu2) obj;
                eg6 eg6Var = (eg6) mu2Var.e;
                aj0 aj0Var = (aj0) mu2Var.c;
                im1 im1Var = (im1) mu2Var.d;
                ek1 ek1Var = null;
                if (i == -3) {
                    if (!((Boolean) aj0Var.T0(dg6.E)).booleanValue()) {
                        aw9 aw9Var = (aw9) mu2Var.f;
                        aw9Var.getClass();
                        aw9Var.e = v62.A(0.2f, 0.0f, 1.0f);
                        aw9Var.a.a();
                        yi8 yi8Var = (yi8) mu2Var.h;
                        if (yi8Var != null) {
                            yi8Var.j(null);
                        }
                        mu2Var.h = rr5.Y(im1Var, null, null, new lu2(mu2Var, ek1Var, b3), 3);
                        break;
                    }
                } else if (i == -2) {
                    mu2Var.a = false;
                    nh6 nh6Var = (nh6) eg6Var.a();
                    if (nh6Var.s()) {
                        mu2Var.b = true;
                        nh6Var.V(false);
                        break;
                    }
                } else if (i == -1) {
                    if (!((Boolean) aj0Var.T0(dg6.E)).booleanValue()) {
                        mu2Var.a = false;
                        mu2Var.b = false;
                        mu2Var.c();
                        ((nh6) eg6Var.a()).V(false);
                        break;
                    }
                } else if (i == 1) {
                    mu2Var.a = true;
                    mu2Var.c();
                    if (mu2Var.b) {
                        mu2Var.b = false;
                        yi8 yi8Var2 = (yi8) mu2Var.i;
                        if (yi8Var2 != null) {
                            yi8Var2.j(null);
                        }
                        mu2Var.i = rr5.Y(im1Var, null, null, new lu2(mu2Var, ek1Var, b2), 3);
                        break;
                    }
                }
                break;
        }
    }
}
