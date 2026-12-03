package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ni7 implements ks2 {
    public final /* synthetic */ vc7 X;
    public final /* synthetic */ rk Y;
    public final /* synthetic */ ArrayList Z;
    public final /* synthetic */ ad7 h0;
    public final /* synthetic */ im1 i0;

    public ni7(vc7 vc7Var, rk rkVar, ArrayList arrayList, ad7 ad7Var, im1 im1Var) {
        this.X = vc7Var;
        this.Y = rkVar;
        this.Z = arrayList;
        this.h0 = ad7Var;
        this.i0 = im1Var;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        ws3 ws3Var = (ws3) obj;
        boolean z = ws3Var instanceof iv6;
        rk rkVar = this.Y;
        if (z) {
            if (rkVar.w0) {
                rkVar.s1((iv6) ws3Var);
            } else {
                rkVar.x0.a(ws3Var);
            }
        }
        boolean z2 = ws3Var instanceof ff3;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.Z;
        if (z2) {
            arrayList.add(ws3Var);
        } else if (ws3Var instanceof gf3) {
            arrayList.remove(((gf3) ws3Var).a);
        } else {
            boolean z3 = ws3Var instanceof nu2;
            vc7 vc7Var = this.X;
            if (z3) {
                arrayList.add(ws3Var);
                vc7Var.X = true;
            } else if (ws3Var instanceof ou2) {
                arrayList.remove(((ou2) ws3Var).a);
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        vc7Var.X = false;
                        break;
                    }
                    if (((ws3) arrayList.get(i)) instanceof nu2) {
                        break;
                    }
                    i++;
                }
            } else if (ws3Var instanceof w82) {
                arrayList.add(ws3Var);
            } else {
                if (!(ws3Var instanceof x82)) {
                    if (ws3Var instanceof v82) {
                        arrayList.remove(((v82) ws3Var).a);
                    }
                    return dj9Var;
                }
                arrayList.remove(((x82) ws3Var).a);
            }
        }
        ws3 ws3Var2 = (ws3) i81.S0(arrayList);
        wi7 wi7VarR1 = rkVar.r1(false);
        ad7 ad7Var = this.h0;
        if (!tt3.o0(ad7Var.X, ws3Var2)) {
            im1 im1Var = this.i0;
            if (ws3Var2 != null) {
                boolean z4 = ws3Var2 instanceof ff3;
                float f = 0.0f;
                if (z4) {
                    if (wi7VarR1.f instanceof si7) {
                        f = 0.08f;
                    }
                } else if (ws3Var2 instanceof nu2) {
                    if (wi7VarR1.e instanceof qi7) {
                        f = 0.1f;
                    }
                } else if ((ws3Var2 instanceof w82) && (wi7VarR1.g instanceof oi7)) {
                    f = 0.16f;
                }
                float f2 = f;
                zg9 zg9Var = ki7.a;
                if (!z4 && ((ws3Var2 instanceof nu2) || (ws3Var2 instanceof w82))) {
                    zg9Var = new zg9(45, 0, ec2.c);
                }
                rr5.Y(im1Var, null, null, new vd4(rkVar, f2, zg9Var, (ek1) null, (byte) 3), 3);
            } else {
                ws3 ws3Var3 = (ws3) ad7Var.X;
                zg9 zg9Var2 = ki7.a;
                if (!(ws3Var3 instanceof ff3) && !(ws3Var3 instanceof nu2) && (ws3Var3 instanceof w82)) {
                    zg9Var2 = new zg9(150, 0, ec2.c);
                }
                rr5.Y(im1Var, null, null, new ub7(rkVar, zg9Var2, (ek1) null, (byte) 4), 3);
            }
            if (ws3Var instanceof pu2) {
                rr5.Y(im1Var, null, null, new c07(rkVar, (ek1) null, (byte) 3), 3);
            }
            ad7Var.X = ws3Var2;
        }
        return dj9Var;
    }
}
