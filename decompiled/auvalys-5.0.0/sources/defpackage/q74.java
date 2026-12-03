package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q74 {
    public final vd a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public vd h;
    public final /* synthetic */ byte j;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public q74(vd vdVar, byte b) {
        this.j = b;
        this.a = vdVar;
    }

    public final void a(rd rdVar, int i, yv5 yv5Var) {
        float f = i;
        long jFloatToRawIntBits = Float.floatToRawIntBits(f) << 32;
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(f) & 4294967295L;
        while (true) {
            long jF = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                switch (this.j) {
                    case 0:
                        o46 o46Var = yv5Var.X0;
                        if (o46Var != null) {
                            y63 y63Var = (y63) o46Var;
                            float[] fArrB = y63Var.b();
                            if (!y63Var.w0) {
                                jF = l75.b(jF, fArrB);
                            }
                        }
                        jF = t32.F(jF, yv5Var.J0);
                        break;
                    default:
                        kz4 kz4VarY1 = yv5Var.y1();
                        kz4VarY1.getClass();
                        long j = kz4VarY1.z0;
                        jF = dy5.f((Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32), jF);
                        break;
                }
                yv5Var = yv5Var.A0;
                yv5Var.getClass();
                if (yv5Var.equals(this.a.u())) {
                    int iRound = Math.round(rdVar instanceof we3 ? Float.intBitsToFloat((int) (jF & 4294967295L)) : Float.intBitsToFloat((int) (jF >> 32)));
                    HashMap map = this.i;
                    if (map.containsKey(rdVar)) {
                        int iIntValue = ((Number) q65.h0(rdVar, map)).intValue();
                        we3 we3Var = ud.a;
                        iRound = ((Number) rdVar.a.l(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                    }
                    map.put(rdVar, Integer.valueOf(iRound));
                    return;
                }
            } while (!b(yv5Var).containsKey(rdVar));
            float fC = c(yv5Var, rdVar);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fC);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fC);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
    }

    public final Map b(yv5 yv5Var) {
        switch (this.j) {
            case 0:
                return yv5Var.g1().d();
            default:
                kz4 kz4VarY1 = yv5Var.y1();
                kz4VarY1.getClass();
                return kz4VarY1.g1().d();
        }
    }

    public final int c(yv5 yv5Var, rd rdVar) {
        switch (this.j) {
            case 0:
                return yv5Var.u0(rdVar);
            default:
                kz4 kz4VarY1 = yv5Var.y1();
                kz4VarY1.getClass();
                return kz4VarY1.u0(rdVar);
        }
    }

    public final boolean d() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean e() {
        h();
        return this.h != null;
    }

    public final void f() {
        this.b = true;
        vd vdVar = this.a;
        vd vdVarY = vdVar.y();
        if (vdVarY == null) {
            return;
        }
        if (this.c) {
            vdVarY.r0();
        } else if (this.e || this.d) {
            vdVarY.requestLayout();
        }
        if (this.f) {
            vdVar.r0();
        }
        if (this.g) {
            vdVar.requestLayout();
        }
        vdVarY.d().f();
    }

    public final void g() {
        HashMap map = this.i;
        map.clear();
        t0 t0Var = new t0(this, (byte) 4);
        vd vdVar = this.a;
        vdVar.X(t0Var);
        map.putAll(b(vdVar.u()));
        this.b = false;
    }

    public final void h() {
        q74 q74VarD;
        q74 q74VarD2;
        boolean zD = d();
        vd vdVar = this.a;
        if (!zD) {
            vd vdVarY = vdVar.y();
            if (vdVarY == null) {
                return;
            }
            vdVar = vdVarY.d().h;
            if (vdVar == null || !vdVar.d().d()) {
                vd vdVar2 = this.h;
                if (vdVar2 == null || vdVar2.d().d()) {
                    return;
                }
                vd vdVarY2 = vdVar2.y();
                if (vdVarY2 != null && (q74VarD2 = vdVarY2.d()) != null) {
                    q74VarD2.h();
                }
                vd vdVarY3 = vdVar2.y();
                vdVar = (vdVarY3 == null || (q74VarD = vdVarY3.d()) == null) ? null : q74VarD.h;
            }
        }
        this.h = vdVar;
    }
}
