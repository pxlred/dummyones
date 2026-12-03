package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class am implements ql5 {
    public final /* synthetic */ byte X;
    public final Object Y;
    public final Object Z;

    public am(ql5 ql5Var) {
        this.X = (byte) 2;
        this.Y = ql5Var;
        this.Z = new eq2();
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        switch (this.X) {
        }
        return v13Var.l(obj, this);
    }

    @Override // defpackage.zl1
    public final zl1 K(yl1 yl1Var) {
        switch (this.X) {
        }
        return bi1.C(this, yl1Var);
    }

    @Override // defpackage.zl1
    public final zl1 f0(zl1 zl1Var) {
        switch (this.X) {
        }
        return bi1.I(this, zl1Var);
    }

    @Override // defpackage.zl1
    public final xl1 k0(yl1 yl1Var) {
        switch (this.X) {
        }
        return bi1.r(this, yl1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @Override // defpackage.ql5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o0(ek1 ek1Var, h13 h13Var) {
        s96 s96Var;
        boolean z;
        Object objO;
        byte b = 1;
        switch (this.X) {
            case 0:
                yl ylVar = (yl) this.Z;
                dt0 dt0Var = new dt0(1, a52.N(ek1Var));
                dt0Var.q();
                zl zlVar = new zl(dt0Var, this, h13Var);
                if (tt3.o0(ylVar.Z, (Choreographer) this.Y)) {
                    synchronized (ylVar.i0) {
                        ylVar.k0.add(zlVar);
                        if (!ylVar.n0) {
                            ylVar.n0 = true;
                            ylVar.Z.postFrameCallback(ylVar.o0);
                        }
                    }
                    dt0Var.s(new z8(ylVar, zlVar, (byte) 4));
                } else {
                    ((Choreographer) this.Y).postFrameCallback(zlVar);
                    dt0Var.s(new z8(this, zlVar, (byte) 5));
                }
                return dt0Var.o();
            case 1:
                dt0 dt0Var2 = new dt0(1, a52.N(ek1Var));
                dt0Var2.q();
                r81 r81Var = (r81) this.Z;
                kf0 kf0Var = new kf0();
                kf0Var.a = dt0Var2;
                kf0Var.b = h13Var;
                dt0Var2.s(new kk(r81Var.g(kf0Var, (ac7) this.Y), b));
                return dt0Var2.o();
            default:
                if (ek1Var instanceof s96) {
                    s96Var = (s96) ek1Var;
                    int i = s96Var.k0;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        s96Var.k0 = i - Integer.MIN_VALUE;
                    } else {
                        s96Var = new s96(this, ek1Var);
                    }
                }
                Object obj = s96Var.i0;
                jm1 jm1Var = jm1.X;
                int i2 = s96Var.k0;
                if (i2 == 0) {
                    x32.R(obj);
                    eq2 eq2Var = (eq2) this.Z;
                    s96Var.h0 = h13Var;
                    s96Var.k0 = 1;
                    synchronized (eq2Var.Y) {
                        z = eq2Var.X;
                    }
                    if (z) {
                        objO = dj9.a;
                    } else {
                        dt0 dt0Var3 = new dt0(1, a52.N(s96Var));
                        dt0Var3.q();
                        synchronized (eq2Var.Y) {
                            ((ArrayList) eq2Var.Z).add(dt0Var3);
                        }
                        dt0Var3.s(new z8(eq2Var, dt0Var3, (byte) 26));
                        objO = dt0Var3.o();
                        if (objO != jm1Var) {
                            objO = dj9.a;
                        }
                    }
                    if (objO != jm1Var) {
                    }
                    return jm1Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                h13Var = s96Var.h0;
                x32.R(obj);
                ql5 ql5Var = (ql5) this.Y;
                s96Var.h0 = null;
                s96Var.k0 = 2;
                Object objO0 = ql5Var.o0(s96Var, h13Var);
                if (objO0 != jm1Var) {
                    return objO0;
                }
                return jm1Var;
        }
    }

    public am(Choreographer choreographer, yl ylVar) {
        this.X = (byte) 0;
        this.Y = choreographer;
        this.Z = ylVar;
    }

    public am(ac7 ac7Var) {
        this.X = (byte) 1;
        this.Y = ac7Var;
        this.Z = new r81((byte) 1);
    }
}
