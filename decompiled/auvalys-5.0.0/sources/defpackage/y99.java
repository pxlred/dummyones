package defpackage;

import android.view.KeyEvent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y99 implements h13 {
    public final /* synthetic */ xu2 X;
    public final /* synthetic */ xe Y;
    public final /* synthetic */ h13 Z;
    public final /* synthetic */ im1 h0;
    public final /* synthetic */ aq5 i0;
    public final /* synthetic */ zq5 j0;

    public y99(xu2 xu2Var, xe xeVar, h13 h13Var, im1 im1Var, aq5 aq5Var, zq5 zq5Var) {
        this.X = xu2Var;
        this.Y = xeVar;
        this.Z = h13Var;
        this.h0 = im1Var;
        this.i0 = aq5Var;
        this.j0 = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        KeyEvent keyEvent = ((b54) obj).a;
        byte b = 2;
        if (i52.D(keyEvent) == 2) {
            boolean zU = q42.u(keyEvent.getKeyCode() << 32, 85899345920L);
            xu2 xu2Var = this.X;
            if (zU || q42.u(keyEvent.getKeyCode() << 32, -4294967304589934592L) || q42.u(keyEvent.getKeyCode() << 32, 94489280512L) || q42.u(keyEvent.getKeyCode() << 32, -4294967313179869184L)) {
                ((zu2) xu2Var).h(1, true);
                return Boolean.TRUE;
            }
            if (q42.u(keyEvent.getKeyCode() << 32, 81604378624L) || q42.u(keyEvent.getKeyCode() << 32, -4294967300294967296L) || q42.u(keyEvent.getKeyCode() << 32, 90194313216L) || q42.u(keyEvent.getKeyCode() << 32, -4294967308884901888L)) {
                ((zu2) xu2Var).h(2, true);
                return Boolean.TRUE;
            }
            if (q42.u(keyEvent.getKeyCode() << 32, 261993005056L)) {
                boolean zIsShiftPressed = keyEvent.isShiftPressed();
                xe xeVar = this.Y;
                if (zIsShiftPressed) {
                    xeVar.q(false);
                    if (xeVar.X.j() == 0) {
                        kv2.a(xeVar.j0);
                    } else {
                        kv2.a(xeVar.k0);
                    }
                } else {
                    ca9 ca9Var = xeVar.X;
                    kv2 kv2Var = xeVar.k0;
                    if (ca9Var.j() == 0) {
                        kv2.a(kv2Var);
                    } else if (xeVar.X.k()) {
                        kv2.a(kv2Var);
                        ((zu2) xu2Var).h(1, true);
                    } else {
                        kv2.a(xeVar.l0);
                    }
                }
                return Boolean.TRUE;
            }
        }
        if (i52.D(keyEvent) == 1) {
            long keyCode = keyEvent.getKeyCode() << 32;
            if (q42.u(keyCode, 98784247808L) || q42.u(keyCode, 283467841536L) || q42.u(keyCode, 687194767360L) || q42.u(keyCode, 266287972352L)) {
                this.Z.b(Boolean.FALSE);
                rr5.Y(this.h0, null, null, new ru2(this.i0, this.j0, null, b), 3);
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}
