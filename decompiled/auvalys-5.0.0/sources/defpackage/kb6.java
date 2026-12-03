package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kb6 {
    public static final kb6 a = new kb6();
    public static final ArrayList b;

    static {
        nz7 nz7Var = new nz7();
        nz7Var.a(Integer.valueOf(R.string.perf_group_mode), new r46((byte) 12));
        nz7Var.a(Integer.valueOf(R.string.perf_group_details), new r46((byte) 13));
        b = nz7Var.a;
    }

    public static final void d(aj0 aj0Var, List list, boolean z, za6 za6Var, int i, int i2, Integer num, Integer num2, b33 b33Var, int i3) {
        boolean z2;
        Integer num3 = (i3 & 4) != 0 ? null : num;
        Integer num4 = (i3 & 8) != 0 ? null : num2;
        du6 du6Var = (du6) lb6.c.get(i);
        if (num4 != null) {
            num3 = num4;
        }
        hl3 hl3Var = (hl3) list.get(i);
        boolean z3 = false;
        if (z && num4 == null) {
            z2 = false;
            z3 = true;
        } else {
            z2 = false;
        }
        Boolean bool = (z && num4 == null) ? null : (Boolean) za6Var.c().get(i);
        boolean z4 = num4 != null ? true : z2;
        boolean zI = b33Var.i(du6Var);
        Object objP = b33Var.P();
        if (zI || objP == kf1.a) {
            objP = new g94(du6Var, (byte) 25);
            b33Var.k0(objP);
        }
        am7.m(aj0Var, du6Var, i2, num3, hl3Var, z3, false, bool, z4, (h13) objP, b33Var, 0, 928);
    }

    public final void a(final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, lf1 lf1Var, final int i5) {
        boolean z3;
        f13 f13Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1549916219);
        int i6 = i5 | (b33Var.e(i2) ? 32 : 16) | (b33Var.e(i3) ? 256 : 128) | (b33Var.e(i4) ? 2048 : 1024) | (b33Var.h(z) ? 16384 : 8192) | (b33Var.h(z2) ? 131072 : 65536);
        if (b33Var.S(i6 & 1, (74899 & i6) != 74898)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            int i7 = i6 >> 6;
            String strI = un9.i(i3, b33Var);
            String strI2 = un9.i(i4, b33Var);
            String strI3 = un9.i(i2, b33Var);
            hl3 hl3Var = (hl3) gb6.g().get(i);
            if (z2) {
                b33Var.b0(-1638943624);
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    objP2 = new o56(zq5Var, (byte) 2);
                    b33Var.k0(objP2);
                }
                f13Var = (f13) objP2;
                z3 = false;
                b33Var.q(false);
            } else {
                z3 = false;
                b33Var.b0(-1638922142);
                b33Var.q(false);
                f13Var = null;
            }
            am7.i(strI3, null, hl3Var, false, f13Var, z ? strI : strI2, null, null, 0, 0, 0L, false, null, b33Var, 0, 0, 65450);
            b33Var = b33Var;
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(-1638835124);
                String strI4 = un9.i(i2, b33Var);
                List listZ = r55.Z(Boolean.TRUE, Boolean.FALSE);
                Boolean boolValueOf = Boolean.valueOf(z);
                iz3 iz3Var = new iz3(strI, strI2, (byte) 3);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new hd3(i, (byte) 1);
                    b33Var.k0(objP3);
                }
                h13 h13Var = (h13) objP3;
                Object objP4 = b33Var.P();
                if (objP4 == zh0Var) {
                    objP4 = new o56(zq5Var, (byte) 3);
                    b33Var.k0(objP4);
                }
                s22.c(strI4, listZ, boolValueOf, iz3Var, h13Var, (f13) objP4, null, b33Var, (i7 & 896) | 196656, 64);
                b33Var.q(false);
            } else {
                b33Var.b0(-1638532409);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(i, i2, i3, i4, z, z2, i5) { // from class: jb6
                public final /* synthetic */ byte Y;
                public final /* synthetic */ int Z;
                public final /* synthetic */ int h0;
                public final /* synthetic */ int i0;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ boolean k0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1572871);
                    this.X.a(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public final void b(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1752028401);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            aj0 aj0Var = y76.D(context).e;
            e86 e86Var = hb6.a;
            ib6 ib6Var = (ib6) hb6.a.getValue();
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(e39.a);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = fo0.i(0, b33Var);
            }
            b86 b86Var = (b86) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = new c39();
                b33Var.k0(objP3);
            }
            c39 c39Var = (c39) objP3;
            boolean zG = b33Var.g(context);
            Object objP4 = b33Var.P();
            if (zG || objP4 == obj) {
                Activity activityF0 = eh9.f0(context);
                objP4 = activityF0 != null ? activityF0.getWindow() : null;
                b33Var.k0(objP4);
            }
            Object obj2 = (Window) objP4;
            Object obj3 = (View) b33Var.k(ch.f);
            if (((g39) zq5Var.getValue()) instanceof f39) {
                b33Var.b0(2059948022);
                Integer numValueOf = Integer.valueOf(b86Var.h());
                boolean zI = b33Var.i(obj3) | b33Var.i(obj2);
                Object objP5 = b33Var.P();
                if (zI || objP5 == obj) {
                    Object ybVar = new yb(obj3, c39Var, obj2, zq5Var, (ek1) null, (byte) 29);
                    b33Var.k0(ybVar);
                    objP5 = ybVar;
                }
                mj7.W(b33Var, (v13) objP5, numValueOf);
                b33Var.q(false);
            } else {
                b33Var.b0(2060929203);
                b33Var.q(false);
            }
            k75.l(yz7Var, rw.Y(-1289911924, new mu(ib6Var, c39Var, zq5Var, b86Var, aj0Var, (byte) 6), b33Var), b33Var, (i2 & 14) | 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(this, yz7Var, i, (byte) 21);
        }
    }

    public final void c(ib6 ib6Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(542482986);
        int i2 = (b33Var2.g(ib6Var) ? 4 : 2) | i;
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            aj0 aj0Var = y76.D((Context) b33Var2.k(ch.b)).e;
            boolean z = ib6Var.a == bb6.i0;
            za6 za6Var = ib6Var.c;
            e86 e86Var = hb6.a;
            r12 r12Var = hb6.b;
            am7.j(Integer.valueOf(R.string.perf_group_details), 0.0f, rw.Y(890042037, new pz3(((e42) aj0Var.v1(cz4.a, b33Var2, 0).getValue()) == e42.X, r12Var, z, za6Var, aj0Var, gb6.g(), aj0Var.v1(lb6.b, b33Var2, 0)), b33Var2), b33Var2, 384);
            b33Var = b33Var2;
            z69.b(un9.i(z ? R.string.perf_footer_custom : R.string.perf_footer_locked, b33Var2), rr5.j0(il5.b, 32.0f, 8.0f, 32.0f, 0.0f, 8), ((k76) b33Var2.k(i89.a)).g, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).j, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bo4(this, ib6Var, i, (byte) 20);
        }
    }
}
