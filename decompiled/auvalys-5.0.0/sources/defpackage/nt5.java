package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nt5 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ im1 k0;
    public final /* synthetic */ um l0;
    public final /* synthetic */ um m0;
    public final /* synthetic */ um n0;
    public final /* synthetic */ um o0;
    public final /* synthetic */ zq5 p0;
    public final /* synthetic */ zq5 q0;
    public final /* synthetic */ um r0;
    public final /* synthetic */ zq5 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt5(int i, im1 im1Var, um umVar, um umVar2, um umVar3, um umVar4, zq5 zq5Var, zq5 zq5Var2, um umVar5, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = i;
        this.k0 = im1Var;
        this.l0 = umVar;
        this.m0 = umVar2;
        this.n0 = umVar3;
        this.o0 = umVar4;
        this.p0 = zq5Var;
        this.q0 = zq5Var2;
        this.r0 = umVar5;
        this.s0 = zq5Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((nt5) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new nt5(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00af, code lost:
    
        if (defpackage.ot5.d(r18.q0, r18.r0, r18.s0, r18.k0, r18.l0, r18.m0, r18.n0, r18.o0, r18.j0, r18) != r10) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        lj5 lj5Var;
        byte b = this.i0;
        zl1 zl1Var = this.Y;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            ot5.g(this.k0, this.l0, this.m0, this.n0, this.o0, true, false);
            lj5 lj5Var2 = new lj5((byte) 16);
            this.i0 = (byte) 1;
            zl1Var.getClass();
            if (a52.H(zl1Var).o0(this, lj5Var2) != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
        } else {
            if (b == 2) {
                x32.R(obj);
                lj5Var = new lj5((byte) 18);
                this.i0 = (byte) 3;
                zl1Var.getClass();
                if (a52.H(zl1Var).o0(this, lj5Var) != jm1Var) {
                    this.i0 = (byte) 4;
                }
                return jm1Var;
            }
            if (b != 3) {
                if (b == 4) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            this.i0 = (byte) 4;
        }
        List list = ot5.a;
        ((zt5) this.p0.getValue()).e(this.j0);
        lj5 lj5Var3 = new lj5((byte) 17);
        this.i0 = (byte) 2;
        zl1Var.getClass();
        if (a52.H(zl1Var).o0(this, lj5Var3) != jm1Var) {
            lj5Var = new lj5((byte) 18);
            this.i0 = (byte) 3;
            zl1Var.getClass();
            if (a52.H(zl1Var).o0(this, lj5Var) != jm1Var) {
            }
        }
        return jm1Var;
    }
}
