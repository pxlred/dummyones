package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l70 implements dn2 {
    public final /* synthetic */ byte a;
    public final i86 b;
    public final o58 c;

    public l70(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new i86(4);
                this.c = new o58(-1, -1, "image/webp");
                break;
            default:
                this.b = new i86(4);
                this.c = new o58(-1, -1, "image/avif");
                break;
        }
    }

    @Override // defpackage.dn2
    public final void a() {
        byte b = this.a;
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        byte b = this.a;
        i86 i86Var = this.b;
        switch (b) {
            case 0:
                aw1 aw1Var = (aw1) en2Var;
                aw1Var.a(4, false);
                i86Var.K(4);
                aw1Var.l(i86Var.a, 0, 4, false);
                if (i86Var.C() == 1718909296) {
                    i86Var.K(4);
                    aw1Var.l(i86Var.a, 0, 4, false);
                    if (i86Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                i86Var.K(4);
                aw1 aw1Var2 = (aw1) en2Var;
                aw1Var2.l(i86Var.a, 0, 4, false);
                if (i86Var.C() == 1380533830) {
                    aw1Var2.a(4, false);
                    i86Var.K(4);
                    aw1Var2.l(i86Var.a, 0, 4, false);
                    if (i86Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        byte b = this.a;
        o58 o58Var = this.c;
        switch (b) {
        }
        return o58Var.c(en2Var, nkVar);
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        byte b = this.a;
        o58 o58Var = this.c;
        switch (b) {
            case 0:
                o58Var.d(j, j2);
                break;
            default:
                o58Var.d(j, j2);
                break;
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        byte b = this.a;
        o58 o58Var = this.c;
        switch (b) {
            case 0:
                o58Var.f(fn2Var);
                break;
            default:
                o58Var.f(fn2Var);
                break;
        }
    }

    private final void g() {
    }

    private final void h() {
    }
}
