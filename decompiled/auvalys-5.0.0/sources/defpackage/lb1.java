package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lb1 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pv7 Y;
    public final /* synthetic */ ce1 Z;

    public /* synthetic */ lb1(ce1 ce1Var, pv7 pv7Var) {
        this.X = (byte) 2;
        this.Z = ce1Var;
        this.Y = pv7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0166  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        fu7 fu7Var;
        zo5 zo5VarD;
        fu7 fu7Var2;
        zo5 zo5VarD2;
        boolean z;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        pv7 pv7Var = this.Y;
        ce1 ce1Var = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                mj7.O(pv7Var, ce1Var, (lf1) obj, o42.t0(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                s38.n(pv7Var, ce1Var, (lf1) obj, o42.t0(49));
                break;
            default:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 1;
                byte b3 = 0;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ce1Var.l(b33Var, 0);
                    if (!pv7Var.j() || !((Boolean) pv7Var.m0.getValue()).booleanValue()) {
                        b33Var.b0(-1374590254);
                        b33Var.q(false);
                        break;
                    } else {
                        nu7 nu7VarH = pv7Var.h();
                        if (!(nu7VarH == null ? true : tt3.o0(nu7VarH.a, nu7VarH.b))) {
                            b33Var.b0(1202520707);
                            nu7 nu7VarH2 = pv7Var.h();
                            if (nu7VarH2 == null) {
                                b33Var.b0(-1376563746);
                                b33Var.q(false);
                                z = false;
                            } else {
                                b33Var.b0(-1376563745);
                                b33Var.b0(1202522235);
                                List listZ = r55.Z(Boolean.TRUE, Boolean.FALSE);
                                int size = listZ.size();
                                int i = 0;
                                while (i < size) {
                                    boolean zBooleanValue = ((Boolean) listZ.get(i)).booleanValue();
                                    boolean zH = b33Var.h(zBooleanValue);
                                    Object objP = b33Var.P();
                                    Object obj3 = kf1.a;
                                    if (zH || objP == obj3) {
                                        objP = new ov7(zBooleanValue, pv7Var);
                                        b33Var.k0(objP);
                                    }
                                    o49 o49Var = (o49) objP;
                                    boolean zH2 = b33Var.h(zBooleanValue);
                                    Object objP2 = b33Var.P();
                                    if (zH2 || objP2 == obj3) {
                                        objP2 = zBooleanValue ? new ru7(pv7Var, b3) : new ru7(pv7Var, b2);
                                        b33Var.k0(objP2);
                                    }
                                    f13 f13Var = (f13) objP2;
                                    bg7 bg7Var = zBooleanValue ? nu7VarH2.a.a : nu7VarH2.b.a;
                                    float fL = 0.0f;
                                    if (zBooleanValue) {
                                        nu7 nu7VarH3 = pv7Var.h();
                                        if (nu7VarH3 != null && (zo5VarD2 = pv7Var.d((fu7Var2 = nu7VarH3.a))) != null) {
                                            int i2 = fu7Var2.b;
                                            c79 c79Var = (c79) zo5VarD2.c.a();
                                            if (c79Var != null) {
                                                fL = op8.l(i2, c79Var);
                                            }
                                        }
                                    } else {
                                        nu7 nu7VarH4 = pv7Var.h();
                                        if (nu7VarH4 != null && (zo5VarD = pv7Var.d((fu7Var = nu7VarH4.b))) != null) {
                                            int i3 = fu7Var.b;
                                            c79 c79Var2 = (c79) zo5VarD.c.a();
                                            if (c79Var2 != null) {
                                                fL = op8.l(i3, c79Var2);
                                            }
                                        }
                                    }
                                    bg7 bg7Var2 = bg7Var;
                                    float f = fL;
                                    wu7 wu7Var = new wu7(f13Var);
                                    boolean z2 = nu7VarH2.c;
                                    boolean zI = b33Var.i(o49Var);
                                    Object objP3 = b33Var.P();
                                    if (zI || objP3 == obj3) {
                                        objP3 = new vu7(o49Var, (byte) 0);
                                        b33Var.k0(objP3);
                                    }
                                    rr5.n(wu7Var, zBooleanValue, bg7Var2, z2, 0L, f, xt8.b(il5.b, o49Var, (PointerInputEventHandler) objP3), b33Var, 0);
                                    i++;
                                    b2 = 1;
                                    b3 = 0;
                                }
                                boolean z3 = b3;
                                b33Var.q(z3);
                                b33Var.q(z3);
                                z = z3;
                            }
                            b33Var.q(z);
                            break;
                        }
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ lb1(pv7 pv7Var, ce1 ce1Var, int i, byte b) {
        this.X = b;
        this.Y = pv7Var;
        this.Z = ce1Var;
    }
}
