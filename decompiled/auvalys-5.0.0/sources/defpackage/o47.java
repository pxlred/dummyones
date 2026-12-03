package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class o47 {
    public static final rb2 a = new rb2(new yi6((byte) 26), (byte) 1);
    public static final rb2 b = new rb2(new yi6((byte) 27), (byte) 1);

    /* JADX WARN: Removed duplicated region for block: B:200:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(int i, hl3 hl3Var, hl3 hl3Var2, String str, ai6 ai6Var, boolean z, String str2, boolean z2, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2, int i3) {
        int i4;
        f13 f13Var3;
        int i5;
        b33 b33Var;
        boolean z3;
        f13 f13Var4;
        zb7 zb7VarU;
        b33 b33Var2;
        um umVar;
        Object obj;
        boolean z4;
        float f;
        Object obj2;
        um umVar2;
        um umVar3;
        um umVar4;
        ll5 ll5VarB;
        boolean z5;
        boolean z6;
        f13 f13Var5;
        boolean z7;
        boolean z8;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1169290142);
        int i6 = i2 & 6;
        gl7 gl7Var = gl7.a;
        if (i6 == 0) {
            i4 = (b33Var3.g(gl7Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var3.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var3.g(hl3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= b33Var3.g(hl3Var2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= b33Var3.g(str) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= (i2 & 262144) == 0 ? b33Var3.g(ai6Var) : b33Var3.i(ai6Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= b33Var3.h(z) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= b33Var3.g(str2) ? 8388608 : 4194304;
        }
        int i7 = 100663296 | i4;
        int i8 = i3 & 256;
        if (i8 == 0) {
            if ((i2 & 805306368) == 0) {
                f13Var3 = f13Var;
                i7 |= b33Var3.i(f13Var3) ? 536870912 : 268435456;
            }
            i5 = i7;
            if (b33Var3.S(i5 & 1, (i5 & 306783379) == 306783378 || ((!b33Var3.i(f13Var2) ? (char) 4 : (char) 2) & 3) != 2)) {
                b33Var = b33Var3;
                b33Var.V();
                z3 = z2;
                f13Var4 = f13Var3;
            } else {
                if (i8 != 0) {
                    f13Var3 = null;
                }
                boolean z9 = ((ez4) b33Var3.k(i89.c)).b;
                long jC = ai6Var.a;
                if (!z) {
                    jC = p81.c(jC, 0.66f);
                }
                vm vmVarA = w58.a(jC, rw.h0(200, 0, null, 6), "dockTint", b33Var3, 432, 8);
                Object objP = b33Var3.P();
                Object obj3 = kf1.a;
                if (objP == obj3) {
                    objP = rr5.a(z ? 1.0f : 0.68f);
                    b33Var3.k0(objP);
                }
                um umVar5 = (um) objP;
                Object objP2 = b33Var3.P();
                if (objP2 == obj3) {
                    objP2 = rr5.a(z ? 1.0f : 0.0f);
                    b33Var3.k0(objP2);
                }
                um umVar6 = (um) objP2;
                Object objP3 = b33Var3.P();
                if (objP3 == obj3) {
                    objP3 = rr5.a(1.0f);
                    b33Var3.k0(objP3);
                }
                um umVar7 = (um) objP3;
                Object objP4 = b33Var3.P();
                if (objP4 == obj3) {
                    objP4 = rr5.a(z ? 0.3f : 0.0f);
                    b33Var3.k0(objP4);
                }
                um umVar8 = (um) objP4;
                Boolean boolValueOf = Boolean.valueOf(z);
                boolean zI = b33Var3.i(umVar5) | ((i5 & 3670016) == 1048576) | b33Var3.h(z9) | b33Var3.i(umVar6) | b33Var3.i(umVar8) | b33Var3.i(umVar7);
                Object objP5 = b33Var3.P();
                if (zI || objP5 == obj3) {
                    b33Var2 = b33Var3;
                    umVar = umVar5;
                    obj = obj3;
                    z4 = z9;
                    f = 1.0f;
                    Object h04Var = new h04(z, umVar, z4, umVar6, umVar8, umVar7, null);
                    obj2 = umVar6;
                    umVar2 = umVar8;
                    b33Var2.k0(h04Var);
                    objP5 = h04Var;
                } else {
                    b33Var2 = b33Var3;
                    umVar2 = umVar8;
                    obj = obj3;
                    z4 = z9;
                    umVar = umVar5;
                    obj2 = umVar6;
                    f = 1.0f;
                }
                mj7.W(b33Var2, (v13) objP5, boolValueOf);
                Object objP6 = b33Var2.P();
                if (objP6 == obj) {
                    objP6 = rr5.a(z4 ? 0.0f : f);
                    b33Var2.k0(objP6);
                }
                um umVar9 = (um) objP6;
                boolean zH = ((i5 & 112) == 32) | b33Var2.h(z4) | b33Var2.i(umVar9);
                Object objP7 = b33Var2.P();
                if (zH || objP7 == obj) {
                    umVar3 = umVar9;
                    umVar4 = umVar7;
                    Object s37Var = new s37(z4, i, umVar3, null, (byte) 0);
                    b33Var2.k0(s37Var);
                    objP7 = s37Var;
                } else {
                    umVar3 = umVar9;
                    umVar4 = umVar7;
                }
                dj9 dj9Var = dj9.a;
                mj7.W(b33Var2, (v13) objP7, dj9Var);
                Object objP8 = b33Var2.P();
                if (objP8 == obj) {
                    objP8 = fo0.h(b33Var2);
                }
                aq5 aq5Var = (aq5) objP8;
                zq5 zq5VarT = n62.T(f13Var3, b33Var2);
                il5 il5Var = il5.b;
                ll5 ll5VarC = l68.c(gl7Var.a(il5Var, f, true), f);
                boolean zI2 = b33Var2.i(umVar3);
                Object objP9 = b33Var2.P();
                if (zI2 || objP9 == obj) {
                    objP9 = new cc1(umVar3, (byte) 11);
                    b33Var2.k0(objP9);
                }
                ll5 ll5VarC2 = yd5.C(ll5VarC, (h13) objP9);
                if (f13Var3 == null) {
                    b33Var2.b0(-2135532944);
                    b33Var2.q(false);
                    z5 = false;
                    ll5VarB = il5Var;
                } else {
                    b33Var2.b0(-2135472370);
                    boolean zG = b33Var2.g(zq5VarT);
                    Object objP10 = b33Var2.P();
                    if (zG || objP10 == obj) {
                        objP10 = new hy3(zq5VarT, (byte) 1);
                        b33Var2.k0(objP10);
                    }
                    ll5VarB = xt8.b(il5Var, dj9Var, (PointerInputEventHandler) objP10);
                    z5 = false;
                    b33Var2.q(false);
                }
                ll5 ll5VarY = eh9.Y(ll5VarC2.c(ll5VarB), aq5Var, null, true, null, null, f13Var2, 24);
                z3 = true;
                b85 b85VarC = de0.c(t.n0, z5);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarY);
                ff1.l.getClass();
                b33Var2.e0();
                boolean z10 = b33Var2.T;
                f13 f13Var6 = p74.W0;
                if (z10) {
                    b33Var2.l(f13Var6);
                } else {
                    b33Var2.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var2, ne1Var, b85VarC);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var2, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var2, ne1Var3, numValueOf);
                nl8.y(b33Var2);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                Object obj4 = umVar;
                um umVar10 = umVar4;
                f13 f13Var7 = f13Var3;
                b33Var = b33Var2;
                Object obj5 = obj2;
                ll5 ll5VarJ = l68.j(k02.N(il5Var, aq5Var, 0.9f, 0.0f, b33Var, 438, 4), 44.0f, 0.0f, 2);
                boolean zI3 = b33Var.i(obj5) | b33Var.i(obj4) | ((i5 & 458752) == 131072 || ((i5 & 262144) != 0 && b33Var.i(ai6Var)));
                Object objP11 = b33Var.P();
                if (zI3 || objP11 == obj) {
                    objP11 = new ox3(obj5, obj4, (Object) ai6Var, (byte) 23);
                    b33Var.k0(objP11);
                }
                ll5 ll5VarH0 = rr5.h0(l68.j(y06.K(ll5VarJ, (h13) objP11), 44.0f, 0.0f, 2), 10.0f, 0.0f, 2);
                el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var6);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, el7VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB3);
                ll5 ll5VarM = l68.m(il5Var, 28.0f);
                boolean zI4 = b33Var.i(umVar10);
                Object objP12 = b33Var.P();
                if (zI4 || objP12 == obj) {
                    objP12 = new cc1(umVar10, (byte) 12);
                    b33Var.k0(objP12);
                }
                ll5 ll5VarC3 = yd5.C(ll5VarM, (h13) objP12);
                b85 b85VarC2 = de0.c(t.j0, false);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarC3);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var6);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC2);
                nl8.B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB4);
                if (hl3Var2 != null) {
                    b33Var.b0(25285514);
                    z6 = false;
                    f13Var5 = f13Var7;
                    z7 = true;
                    fi3.a(hl3Var2, null, l68.m(il5Var, 28.0f), p81.c(((p81) vmVarA.getValue()).a, ((Number) umVar2.e()).floatValue() * p81.d(((p81) vmVarA.getValue()).a)), b33Var, ((i5 >> 9) & 14) | 432, 0);
                } else {
                    z6 = false;
                    f13Var5 = f13Var7;
                    z7 = true;
                    b33Var.b0(25383536);
                }
                b33Var.q(z6);
                fi3.a(hl3Var, str, l68.m(il5Var, 28.0f), ((p81) vmVarA.getValue()).a, b33Var, ((i5 >> 6) & 14) | 384 | ((i5 >> 9) & 112), 0);
                b33Var.q(z7);
                if (str2 != null) {
                    fo0.s(5.0f, 1628742103, b33Var, b33Var, il5Var);
                    z8 = z7;
                    z69.b(str2, null, ((p81) vmVarA.getValue()).a, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).l, 0L, 0L, null, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777151), b33Var, (i5 >> 21) & 14, 0, 131066);
                    b33Var = b33Var;
                    b33Var.q(z6);
                } else {
                    z8 = z7;
                    b33Var.b0(1628894902);
                    b33Var.q(z6);
                }
                b33Var.q(z8);
                b33Var.q(z8);
                f13Var4 = f13Var5;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new m37(i, hl3Var, hl3Var2, str, ai6Var, z, str2, z3, f13Var4, f13Var2, i2, i3);
                return;
            }
            return;
        }
        i7 = 905969664 | i4;
        f13Var3 = f13Var;
        i5 = i7;
        if (b33Var3.S(i5 & 1, (i5 & 306783379) == 306783378 || ((!b33Var3.i(f13Var2) ? (char) 4 : (char) 2) & 3) != 2)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void b(s47 s47Var, ej6 ej6Var, lf1 lf1Var, int i) {
        int i2;
        s47 s47Var2;
        ej6 ej6Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(870270859);
        if ((i & 48) == 0) {
            i2 = (b33Var.g(ej6Var) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            e86 e86Var = hb6.a;
            boolean z = hb6.a().h;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = b33Var.h(z) | ((i2 & 112) == 32);
            Object objP = b33Var.P();
            if (zH || objP == kf1.a) {
                s47Var2 = s47Var;
                ej6Var2 = ej6Var;
                s6 s6Var = new s6(z, (Object) s47Var2, (Object) ej6Var2, (ek1) null, (byte) 15);
                b33Var.k0(s6Var);
                objP = s6Var;
            } else {
                s47Var2 = s47Var;
                ej6Var2 = ej6Var;
            }
            mj7.Y(s47Var2, ej6Var2, boolValueOf, (v13) objP, b33Var);
        } else {
            s47Var2 = s47Var;
            ej6Var2 = ej6Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b37(s47Var2, ej6Var2, i, b2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final hl3 hl3Var, final int i, boolean z, boolean z2, final f13 f13Var, lf1 lf1Var, final int i2, final int i3) {
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        b33 b33Var;
        final boolean z5;
        final boolean z6;
        zb7 zb7VarU;
        hl3Var.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(479685327);
        int i6 = (b33Var2.g(hl3Var) ? 4 : 2) | i2 | (b33Var2.e(i) ? 32 : 16);
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 = i6 | 384;
            z3 = z;
        } else {
            z3 = z;
            i4 = i6 | (b33Var2.h(z3) ? 256 : 128);
        }
        int i8 = i4 | 3072;
        int i9 = i3 & 16;
        if (i9 == 0) {
            if ((i2 & 24576) == 0) {
                z4 = z2;
                i8 |= b33Var2.h(z4) ? 16384 : 8192;
            }
            i5 = i8 | (!b33Var2.i(f13Var) ? 131072 : 65536);
            if (b33Var2.S(i5 & 1, (74899 & i5) == 74898)) {
                b33Var = b33Var2;
                b33Var.V();
                z5 = z3;
                z6 = z4;
            } else {
                boolean z7 = i7 != 0 ? true : z3;
                boolean z8 = i9 != 0 ? false : z4;
                int i10 = i5 << 6;
                b33Var = b33Var2;
                qv3.a(un9.i(i, b33Var2), f13Var, hl3Var, null, null, false, z8, z7, 0L, null, null, null, b33Var, ((i5 >> 12) & 112) | (i10 & 896) | 3072 | (i10 & 3670016) | ((i5 << 15) & 29360128), 0, 3888);
                z6 = z8;
                z5 = z7;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: w27
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        o47.c(hl3Var, i, z5, z6, f13Var, (lf1) obj, o42.t0(i2 | 1), i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i8 = i4 | 27648;
        z4 = z2;
        i5 = i8 | (!b33Var2.i(f13Var) ? 131072 : 65536);
        if (b33Var2.S(i5 & 1, (74899 & i5) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, ll5 ll5Var, lf1 lf1Var, int i) {
        x47 x47Var;
        float fB;
        hg9 hg9Var;
        boolean z;
        hg9 hg9Var2;
        int iC;
        zh0 zh0Var;
        k76 k76Var;
        boolean z2;
        boolean z3;
        rm1 rm1Var;
        Object zm1Var;
        zq5 zq5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1527873433);
        int i2 = i | (b33Var.g(str) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            boolean z4 = k76Var2.n;
            final boolean z5 = ((ez4) b33Var.k(i89.c)).a;
            if (z5) {
                e86 e86Var = hb6.a;
                boolean z6 = hb6.a().a;
                fn1 fn1Var = fn1.a;
                p81 p81Var = (p81) fn1.b.getValue();
                boolean zG = b33Var.g(k76Var2) | b33Var.g(p81Var);
                Object objP = b33Var.P();
                zh0 zh0Var2 = kf1.a;
                if (zG || objP == zh0Var2) {
                    long j = k76Var2.r;
                    if (j != 16) {
                        x47Var = new x47(new p81(j), true);
                    } else if (k76Var2.p) {
                        objP = p81Var != null ? new x47(new p81(u02.q0.i(0.35f, 0.55f, 0.55f, p81Var.a)), false) : new x47(null, false);
                        b33Var.k0(objP);
                    } else {
                        x47Var = new x47(new p81(k76Var2.h), true);
                    }
                    objP = x47Var;
                    b33Var.k0(objP);
                }
                x47 x47Var2 = (x47) objP;
                long j2 = k76Var2.s;
                boolean zF = b33Var.f(j2) | b33Var.g(x47Var2) | b33Var.h(z4);
                Object objP2 = b33Var.P();
                if (zF || objP2 == zh0Var2) {
                    int iV0 = k75.v0(j2);
                    p81 p81Var2 = x47Var2.a;
                    Integer numValueOf = p81Var2 != null ? Integer.valueOf(k75.v0(p81Var2.a)) : null;
                    boolean z7 = x47Var2.b;
                    if (numValueOf == null) {
                        iC = iV0 | (-16777216);
                        z = true;
                    } else {
                        int iIntValue = numValueOf.intValue();
                        Float fValueOf = Float.valueOf(0.0f);
                        float f = ((iIntValue >> 16) & 255) / 255.0f;
                        float f2 = ((iIntValue >> 8) & 255) / 255.0f;
                        float f3 = (iIntValue & 255) / 255.0f;
                        float fMax = Math.max(f, Math.max(f2, f3));
                        float fMin = Math.min(f, Math.min(f2, f3));
                        float f4 = fMax + fMin;
                        float f5 = f4 / 2.0f;
                        float f6 = 0.5f;
                        if (fMax == fMin) {
                            hg9Var = new hg9(fValueOf, fValueOf, Float.valueOf(f5));
                        } else {
                            float f7 = fMax - fMin;
                            if (f5 > 0.5f) {
                                f4 = (2.0f - fMax) - fMin;
                            }
                            float f8 = f7 / f4;
                            if (fMax == f) {
                                fB = ((f2 - f3) / f7) + (f2 < f3 ? 6.0f : 0.0f);
                            } else {
                                fB = fMax == f2 ? wl1.B(f3, f, f7, 2.0f) : wl1.B(f, f2, f7, 4.0f);
                            }
                            hg9Var = new hg9(Float.valueOf(fB * 60.0f), Float.valueOf(f8), Float.valueOf(f5));
                        }
                        float fFloatValue = ((Number) hg9Var.X).floatValue();
                        float fMin2 = Math.min(((Number) hg9Var.Y).floatValue(), z4 ? 0.45f : 0.6f);
                        float f9 = z4 ? 0.15f : 0.9f;
                        float fAbs = (1.0f - Math.abs((f9 * 2.0f) - 1.0f)) * fMin2;
                        float f10 = (((fFloatValue % 360.0f) + 360.0f) % 360.0f) / 60.0f;
                        float fAbs2 = (1.0f - Math.abs((f10 % 2.0f) - 1.0f)) * fAbs;
                        int i3 = (int) f10;
                        if (i3 != 0) {
                            z = true;
                            hg9Var2 = i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? new hg9(Float.valueOf(fAbs), fValueOf, Float.valueOf(fAbs2)) : new hg9(Float.valueOf(fAbs2), fValueOf, Float.valueOf(fAbs)) : new hg9(fValueOf, Float.valueOf(fAbs2), Float.valueOf(fAbs)) : new hg9(fValueOf, Float.valueOf(fAbs), Float.valueOf(fAbs2)) : new hg9(Float.valueOf(fAbs2), Float.valueOf(fAbs), fValueOf);
                        } else {
                            z = true;
                            hg9Var2 = new hg9(Float.valueOf(fAbs), Float.valueOf(fAbs2), fValueOf);
                        }
                        float f11 = f9 - (fAbs / 2.0f);
                        int iV = t32.v(f11, ((Number) hg9Var2.Z).floatValue()) | (t32.v(f11, ((Number) hg9Var2.X).floatValue()) << 16) | (-16777216) | (t32.v(f11, ((Number) hg9Var2.Y).floatValue()) << 8);
                        if (z4 && z7) {
                            f6 = 0.55f;
                        } else if (z4) {
                            f6 = 0.35f;
                        } else if (!z7) {
                            f6 = 0.3f;
                        }
                        float fA = v62.A(f6, 0.0f, 1.0f);
                        iC = t32.C(iV0, iV, fA, 0) | (t32.C(iV0, iV, fA, 16) << 16) | (-16777216) | (t32.C(iV0, iV, fA, 8) << 8);
                    }
                    objP2 = new p81(iC << 32);
                    b33Var.k0(objP2);
                } else {
                    z = true;
                }
                ek1 ek1Var = null;
                final vm vmVarA = w58.a(((p81) objP2).a, rw.h0(450, 0, null, 6), "queueSheet", b33Var, 432, 8);
                if (z6) {
                    b33Var.b0(592462969);
                    Context context = (Context) b33Var.k(ch.b);
                    Object objP3 = b33Var.P();
                    if (objP3 == zh0Var2) {
                        objP3 = n62.N(str != null ? (rm1) ym1.d.get(str) : null);
                        b33Var.k0(objP3);
                    }
                    zq5 zq5Var2 = (zq5) objP3;
                    if ((((i2 & 14) ^ 6) <= 4 || !b33Var.g(str)) && (i2 & 6) != 4) {
                        z = false;
                    }
                    boolean zI = b33Var.i(context) | z;
                    Object objP4 = b33Var.P();
                    if (zI || objP4 == zh0Var2) {
                        k76Var = k76Var2;
                        zq5Var = zq5Var2;
                        zh0Var = zh0Var2;
                        z3 = z6;
                        z2 = z4;
                        zm1Var = new zm1(str, context, zq5Var, ek1Var, (byte) 1);
                        b33Var.k0(zm1Var);
                    } else {
                        k76Var = k76Var2;
                        zq5Var = zq5Var2;
                        zh0Var = zh0Var2;
                        zm1Var = objP4;
                        z3 = z6;
                        z2 = z4;
                    }
                    mj7.W(b33Var, (v13) zm1Var, str);
                    rm1Var = (rm1) zq5Var.getValue();
                    b33Var.q(false);
                } else {
                    zh0Var = zh0Var2;
                    k76Var = k76Var2;
                    z2 = z4;
                    z3 = z6;
                    b33Var.b0(1186506230);
                    b33Var.q(false);
                    rm1Var = null;
                }
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = n62.N(rm1Var);
                    b33Var.k0(objP5);
                }
                final zq5 zq5Var3 = (zq5) objP5;
                Object objP6 = b33Var.P();
                if (objP6 == zh0Var) {
                    objP6 = n62.N(null);
                    b33Var.k0(objP6);
                }
                final zq5 zq5Var4 = (zq5) objP6;
                Object objP7 = b33Var.P();
                if (objP7 == zh0Var) {
                    objP7 = rr5.a(1.0f);
                    b33Var.k0(objP7);
                }
                final um umVar = (um) objP7;
                boolean zI2 = b33Var.i(rm1Var) | b33Var.i(umVar);
                Object objP8 = b33Var.P();
                if (zI2 || objP8 == zh0Var) {
                    objP8 = new re(rm1Var, umVar, zq5Var3, zq5Var4, (ek1) null);
                    b33Var.k0(objP8);
                }
                mj7.W(b33Var, (v13) objP8, rm1Var);
                ll5 ll5VarD = yd5.D(ll5Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
                boolean zH = b33Var.h(z5) | b33Var.h(z2) | b33Var.g(vmVarA) | b33Var.h(z3) | b33Var.i(umVar) | b33Var.g(k76Var);
                Object objP9 = b33Var.P();
                if (zH || objP9 == zh0Var) {
                    final k76 k76Var3 = k76Var;
                    final boolean z8 = z2;
                    final boolean z9 = z3;
                    objP9 = new h13() { // from class: c37
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            ej4 ej4VarG;
                            ni0 ni0Var = (ni0) obj;
                            ni0Var.getClass();
                            final boolean z10 = z5;
                            final boolean z11 = z8;
                            if (z10) {
                                ej4VarG = n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(p81.c(-4294967296L, z11 ? 0.06f : 0.3f))), new g76(Float.valueOf(1.0f), new p81(0L))}, 0.0f, ni0Var.a() * 220.0f, 8);
                            } else {
                                ej4VarG = null;
                            }
                            final ej4 ej4Var = ej4VarG;
                            final float fA2 = ni0Var.a() * 1.0f;
                            final boolean z12 = z9;
                            final um umVar2 = umVar;
                            final k76 k76Var4 = k76Var3;
                            final pj8 pj8Var = vmVarA;
                            final zq5 zq5Var5 = zq5Var3;
                            final zq5 zq5Var6 = zq5Var4;
                            return ni0Var.d(new h13() { // from class: k37
                                @Override // defpackage.h13
                                public final Object b(Object obj2) {
                                    n92 n92Var = (n92) obj2;
                                    n92Var.getClass();
                                    pj8 pj8Var2 = pj8Var;
                                    n92.I0(n92Var, ((p81) pj8Var2.getValue()).a, 0L, 0L, 0.0f, null, 0, 126);
                                    rm1 rm1Var2 = z12 ? (rm1) zq5Var5.getValue() : null;
                                    if (rm1Var2 != null) {
                                        rm1 rm1Var3 = (rm1) zq5Var6.getValue();
                                        float fFloatValue2 = ((Number) umVar2.e()).floatValue();
                                        boolean z13 = z11;
                                        if (rm1Var3 != null && fFloatValue2 < 1.0f) {
                                            o47.s(n92Var, rm1Var3, ((p81) pj8Var2.getValue()).a, z13, 1.0f);
                                        }
                                        o47.s(n92Var, rm1Var2, ((p81) pj8Var2.getValue()).a, z13, fFloatValue2);
                                        n92.T0(n92Var, (b08) n76.a.getValue(), 0L, 0L, z13 ? 0.8f : 0.45f, null, 0, 118);
                                    }
                                    nf0 nf0Var = ej4Var;
                                    if (nf0Var != null) {
                                        n92.T0(n92Var, nf0Var, 0L, 0L, 0.0f, null, 0, 126);
                                    }
                                    if (!z10) {
                                        n92.I0(n92Var, k76Var4.d, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32))) << 32) | (4294967295L & Float.floatToRawIntBits(fA2)), 0.0f, null, 0, 122);
                                    }
                                    return dj9.a;
                                }
                            });
                        }
                    };
                    b33Var.k0(objP9);
                }
                de0.a(y06.L(ll5VarD, (h13) objP9), b33Var, 0);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wc0(str, ll5Var, i, (byte) 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0802  */
    /* JADX WARN: Type inference failed for: r15v1, types: [b33, lf1] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [h13] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r5v1, types: [aj0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final s47 s47Var, final th6 th6Var, final bq bqVar, final h13 h13Var, final float f, final f13 f13Var, lf1 lf1Var, final int i) {
        b33 b33Var;
        im1 im1Var;
        zq5 zq5Var;
        aj0 aj0Var;
        x13 x13Var;
        final r98 r98Var;
        int i2;
        q27 q27Var;
        final zq5 zq5Var2;
        int i3;
        byte b2;
        ek1 ek1Var;
        Object obj;
        zq5 zq5Var3;
        zq5 zq5Var4;
        int i4;
        int i5;
        wb4 wb4Var;
        ek1 ek1Var2;
        int i6;
        int i7;
        int i8;
        im1 im1Var2;
        r02 r02Var;
        x13 x13Var2;
        k76 k76Var;
        zq5 zq5Var5;
        Object obj2;
        zq5 zq5Var6;
        zq5 zq5Var7;
        zq5 zq5Var8;
        List list;
        wb4 wb4Var2;
        b86 b86Var;
        b86 b86Var2;
        um umVar;
        s47 s47Var2;
        Object obj3;
        Object objP;
        dj9 dj9Var;
        boolean zBooleanValue;
        Object objP2;
        Object objP3;
        Object obj4;
        wb4 wb4Var3;
        r02 r02Var2;
        boolean z;
        boolean zI;
        Object objP4;
        boolean z2;
        Object objP5;
        im1 im1Var3;
        boolean zI2;
        Object objP6;
        final k76 k76Var2;
        boolean zG;
        zq5 zq5Var9;
        Object p81Var;
        String str;
        boolean z3;
        Object obj5;
        zq5 zq5Var10;
        x13 x13Var3;
        x13 x13Var4;
        s27 s27Var;
        Object t37Var;
        dj9 dj9Var2;
        ?? r15 = (b33) lf1Var;
        r15.c0(1762593477);
        int i9 = i | (r15.g(s47Var) ? 4 : 2) | (r15.i(th6Var) ? 32 : 16) | (r15.i(bqVar) ? 256 : 128) | (r15.i(h13Var) ? 2048 : 1024) | (r15.d(f) ? 16384 : 8192) | (r15.i(f13Var) ? 1048576 : 524288);
        if (r15.S(i9 & 1, (i9 & 599187) != 599186)) {
            k76 k76Var3 = (k76) r15.k(i89.a);
            final Context context = (Context) r15.k(ch.b);
            final z83 z83Var = (z83) r15.k(jg1.m);
            r02 r02Var3 = (r02) r15.k(jg1.i);
            Object objP7 = r15.P();
            Object obj6 = kf1.a;
            if (objP7 == obj6) {
                objP7 = mj7.s0(r15);
                r15.k0(objP7);
            }
            im1 im1Var4 = (im1) objP7;
            ?? r5 = bqVar.e;
            final pj8 pj8VarV1 = r5.v1(cz4.B, r15, 0);
            Object objP8 = r15.P();
            if (objP8 == obj6) {
                objP8 = n62.N(le2.X);
                r15.k0(objP8);
            }
            zq5 zq5Var11 = (zq5) objP8;
            Object objP9 = r15.P();
            if (objP9 == obj6) {
                objP9 = n62.N(Boolean.FALSE);
                r15.k0(objP9);
            }
            zq5 zq5Var12 = (zq5) objP9;
            Object objP10 = r15.P();
            if (objP10 == obj6) {
                objP10 = n62.N(null);
                r15.k0(objP10);
            }
            zq5 zq5Var13 = (zq5) objP10;
            Object objP11 = r15.P();
            if (objP11 == obj6) {
                objP11 = n62.N(null);
                r15.k0(objP11);
            }
            zq5 zq5Var14 = (zq5) objP11;
            Object objP12 = r15.P();
            if (objP12 == obj6) {
                objP12 = n62.N(null);
                r15.k0(objP12);
            }
            zq5 zq5Var15 = (zq5) objP12;
            Object objP13 = r15.P();
            if (objP13 == obj6) {
                im1Var = im1Var4;
                objP13 = new o71(zq5Var15, (byte) 9);
                r15.k0(objP13);
            } else {
                im1Var = im1Var4;
            }
            x13 x13Var5 = (x13) objP13;
            p27 p27Var = (p27) zq5Var15.getValue();
            Long lValueOf = p27Var != null ? Long.valueOf(p27Var.a) : null;
            Object objP14 = r15.P();
            if (objP14 == obj6) {
                zq5Var = zq5Var12;
                objP14 = new te(zq5Var15, null, (byte) 5);
                r15.k0(objP14);
            } else {
                zq5Var = zq5Var12;
            }
            mj7.W(r15, (v13) objP14, lValueOf);
            List listD = th6Var.d();
            b86 b86Var3 = th6Var.l;
            final zq5 zq5VarN = m52.n(yf6.h, r15);
            List list2 = (List) th6Var.o.getValue();
            boolean zG2 = r15.g(listD) | r15.g(list2);
            Object objP15 = r15.P();
            if (zG2 || objP15 == obj6) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                aj0 aj0Var2 = r5;
                while (it.hasNext()) {
                    Iterator it2 = it;
                    Object next = it2.next();
                    aj0 aj0Var3 = aj0Var2;
                    int iIntValue = ((Number) next).intValue();
                    x13 x13Var6 = x13Var5;
                    if (iIntValue >= 0 && iIntValue < listD.size()) {
                        arrayList.add(next);
                    }
                    it = it2;
                    x13Var5 = x13Var6;
                    aj0Var2 = aj0Var3;
                }
                aj0Var = aj0Var2;
                x13Var = x13Var5;
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ArrayList arrayList3 = arrayList;
                    int iIntValue2 = ((Number) arrayList.get(i10)).intValue();
                    arrayList2.add(new s27(iIntValue2, (fc5) listD.get(iIntValue2)));
                    size = size;
                    arrayList = arrayList3;
                }
                r15.k0(arrayList2);
                objP15 = arrayList2;
            } else {
                aj0Var = r5;
                x13Var = x13Var5;
            }
            List list3 = (List) objP15;
            Object objP16 = r15.P();
            if (objP16 == obj6) {
                objP16 = new r98();
                r15.k0(objP16);
            }
            r98 r98Var2 = (r98) objP16;
            Object objP17 = r15.P();
            if (objP17 == obj6) {
                objP17 = new q27();
                r15.k0(objP17);
            }
            q27 q27Var2 = (q27) objP17;
            if (((String) q27Var2.a.getValue()) == null) {
                r98Var2.getClass();
                if (!tt3.o0(l80.W(r98Var2).c, list3)) {
                    r98Var2.clear();
                    r98Var2.addAll(list3);
                }
            }
            boolean zG3 = r15.g(listD);
            Object objP18 = r15.P();
            if (zG3 || objP18 == obj6) {
                Iterator it3 = listD.iterator();
                int i11 = 0;
                while (it3.hasNext()) {
                    Iterator it4 = it3;
                    Bundle bundle = ((fc5) it3.next()).d.J;
                    r98 r98Var3 = r98Var2;
                    i11 += bundle != null ? bundle.getInt("duration_sec") : 0;
                    it3 = it4;
                    r98Var2 = r98Var3;
                }
                r98Var = r98Var2;
                objP18 = Integer.valueOf(i11);
                r15.k0(objP18);
            } else {
                r98Var = r98Var2;
            }
            final int iIntValue3 = ((Number) objP18).intValue();
            Iterator it5 = list3.iterator();
            int i12 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i12 = -1;
                    break;
                }
                Iterator it6 = it5;
                if (((s27) it5.next()).a == b86Var3.h()) {
                    break;
                }
                i12++;
                it5 = it6;
            }
            if (i12 < 0) {
                i12 = 0;
            }
            boolean zE = r15.e(b86Var3.h()) | r15.g(list2);
            Object objP19 = r15.P();
            if (zE || objP19 == obj6) {
                int iH = b86Var3.h();
                list2.getClass();
                int iIndexOf = list2.indexOf(Integer.valueOf(iH));
                Integer num = iIndexOf < 0 ? null : (Integer) i81.M0(iIndexOf + 1, list2);
                r15.k0(num);
                objP19 = num;
            }
            final Integer num2 = (Integer) objP19;
            ListIterator listIterator = r98Var.listIterator();
            int i13 = 0;
            while (true) {
                uj8 uj8Var = (uj8) listIterator;
                if (!uj8Var.hasNext()) {
                    i2 = -1;
                    break;
                }
                ListIterator listIterator2 = listIterator;
                if (((s27) uj8Var.next()).a == b86Var3.h()) {
                    i2 = i13;
                    break;
                } else {
                    i13++;
                    listIterator = listIterator2;
                }
            }
            boolean zG4 = r15.g(l80.W(r98Var).c) | r15.e(i2);
            Object objP20 = r15.P();
            if (zG4 || objP20 == obj6) {
                jk4 jk4VarI = r55.I();
                ListIterator listIterator3 = r98Var.listIterator();
                q27Var = q27Var2;
                int i14 = 0;
                while (true) {
                    uj8 uj8Var2 = (uj8) listIterator3;
                    if (!uj8Var2.hasNext()) {
                        zq5Var2 = zq5Var15;
                        objP20 = r55.A(jk4VarI);
                        r15.k0(objP20);
                        break;
                    }
                    Object next2 = uj8Var2.next();
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        r55.l0();
                        throw null;
                    }
                    ListIterator listIterator4 = listIterator3;
                    s27 s27Var2 = (s27) next2;
                    zq5 zq5Var16 = zq5Var15;
                    jk4VarI.add(new yb8(i14, s27Var2));
                    if (i14 == i2 && i14 < r98Var.size() - 1) {
                        jk4VarI.add(jv5.a);
                    }
                    zq5Var15 = zq5Var16;
                    i14 = i15;
                    listIterator3 = listIterator4;
                }
            } else {
                q27Var = q27Var2;
                zq5Var2 = zq5Var15;
            }
            final List list4 = (List) objP20;
            int i16 = i12 - 1;
            wb4 wb4VarA = yb4.a(i16 < 0 ? 0 : i16, 2, r15);
            Integer numValueOf = Integer.valueOf(b86Var3.h());
            Boolean bool = (Boolean) th6Var.m.getValue();
            bool.getClass();
            boolean zG5 = r15.g(wb4VarA) | r15.e(i12);
            final int i17 = i2;
            Object objP21 = r15.P();
            if (zG5 || objP21 == obj6) {
                i3 = i16;
                b2 = 4;
                ek1Var = null;
                objP21 = new ea0(b2, i12, ek1Var, wb4VarA);
                r15.k0(objP21);
            } else {
                i3 = i16;
                b2 = 4;
                ek1Var = null;
            }
            mj7.X(numValueOf, bool, (v13) objP21, r15);
            int i18 = i9 & 14;
            boolean zE2 = r15.e(i12) | (i18 == b2) | r15.g(wb4VarA);
            Object objP22 = r15.P();
            if (zE2 || objP22 == obj6) {
                obj = obj6;
                ek1 ek1Var3 = ek1Var;
                zq5Var3 = zq5Var13;
                zq5Var4 = zq5Var;
                i4 = i18;
                ub4 ub4Var = new ub4(i12, (Object) s47Var, (Object) wb4VarA, ek1Var3, (byte) 2);
                i5 = i12;
                wb4Var = wb4VarA;
                ek1Var2 = ek1Var3;
                r15.k0(ub4Var);
                objP22 = ub4Var;
            } else {
                zq5 zq5Var17 = zq5Var;
                ek1Var2 = ek1Var;
                zq5Var4 = zq5Var17;
                i5 = i12;
                wb4Var = wb4VarA;
                obj = obj6;
                zq5Var3 = zq5Var13;
                i4 = i18;
            }
            mj7.W(r15, (v13) objP22, list3);
            boolean z4 = ((Boolean) zq5Var4.getValue()).booleanValue() || !((Set) zq5Var11.getValue()).isEmpty();
            Object objP23 = r15.P();
            if (objP23 == obj) {
                objP23 = new q71(zq5Var11, zq5Var4, (byte) 19);
                r15.k0(objP23);
            }
            sd0.a(z4, (f13) objP23, r15, 48, 0);
            boolean zA = po6.a();
            Object objP24 = r15.P();
            if (objP24 == obj) {
                objP24 = rr5.a(zA ? 515.0f : 0.0f);
                r15.k0(objP24);
            }
            um umVar2 = (um) objP24;
            Object objP25 = r15.P();
            if (objP25 == obj) {
                i6 = 0;
                objP25 = fo0.i(0, r15);
            } else {
                i6 = 0;
            }
            b86 b86Var4 = (b86) objP25;
            Object objP26 = r15.P();
            if (objP26 == obj) {
                objP26 = fo0.i(i6, r15);
            }
            b86 b86Var5 = (b86) objP26;
            if (i3 < 0) {
                i3 = i6;
            }
            zq5 zq5VarT = n62.T(Integer.valueOf(i3), r15);
            final boolean z5 = z4;
            boolean zG6 = (i4 == 4) | r15.g(wb4Var) | r15.g(zq5VarT) | r15.i(umVar2);
            Object objP27 = r15.P();
            if (zG6 || objP27 == obj) {
                i7 = 4;
                i8 = i4;
                im1Var2 = im1Var;
                r02Var = r02Var3;
                x13Var2 = x13Var;
                k76Var = k76Var3;
                zq5Var5 = zq5Var14;
                obj2 = obj;
                zq5Var6 = zq5Var11;
                zq5Var7 = zq5Var4;
                zq5Var8 = zq5Var3;
                list = list3;
                objP27 = new nh5(wb4Var, umVar2, b86Var4, s47Var, b86Var5, zq5VarT, zq5Var6, zq5Var7, zq5Var8, zq5Var5, zq5Var2, (ek1) null);
                wb4Var2 = wb4Var;
                b86Var = b86Var4;
                b86Var2 = b86Var5;
                umVar = umVar2;
                s47Var2 = s47Var;
                r15.k0(objP27);
            } else {
                umVar = umVar2;
                b86Var2 = b86Var5;
                obj2 = obj;
                zq5Var6 = zq5Var11;
                zq5Var7 = zq5Var4;
                i8 = i4;
                zq5Var8 = zq5Var3;
                im1Var2 = im1Var;
                r02Var = r02Var3;
                x13Var2 = x13Var;
                k76Var = k76Var3;
                zq5Var5 = zq5Var14;
                i7 = 4;
                s47Var2 = s47Var;
                b86Var = b86Var4;
                list = list3;
                wb4Var2 = wb4Var;
            }
            dj9 dj9Var3 = dj9.a;
            mj7.W(r15, (v13) objP27, dj9Var3);
            boolean z6 = i8 == i7;
            Object objP28 = r15.P();
            if (z6) {
                obj3 = obj2;
            } else {
                obj3 = obj2;
                if (objP28 == obj3) {
                }
                final pj8 pj8Var = (pj8) objP28;
                objP = r15.P();
                if (objP != obj3) {
                    z88 z88VarC = ww6.c();
                    ?? E = z88VarC != null ? z88VarC.e() : ek1Var2;
                    z88 z88VarG = ww6.g(z88VarC);
                    try {
                        boolean zB = s47Var2.b();
                        um umVar3 = s47Var2.a;
                        if (zB) {
                            dj9Var = dj9Var3;
                            if (!((Boolean) s47Var2.e.getValue()).booleanValue() && ((Number) umVar3.e()).floatValue() <= 5.0E-4f) {
                                boolean z7 = umVar3.f() ? false : true;
                                ww6.v(z88VarC, z88VarG, E);
                                objP = Boolean.valueOf(z7);
                                r15.k0(objP);
                            }
                        } else {
                            dj9Var = dj9Var3;
                        }
                        ww6.v(z88VarC, z88VarG, E);
                        objP = Boolean.valueOf(z7);
                        r15.k0(objP);
                    } catch (Throwable th) {
                        ww6.v(z88VarC, z88VarG, E);
                        throw th;
                    }
                } else {
                    dj9Var = dj9Var3;
                }
                zBooleanValue = ((Boolean) objP).booleanValue();
                objP2 = r15.P();
                if (objP2 == obj3) {
                    objP2 = fo0.i(zBooleanValue ? 0 : Integer.MAX_VALUE, r15);
                }
                final b86 b86Var6 = (b86) objP2;
                objP3 = r15.P();
                if (objP3 == obj3) {
                    objP3 = new int[1];
                    r15.k0(objP3);
                }
                final int[] iArr = (int[]) objP3;
                if (zBooleanValue) {
                    obj4 = obj3;
                    wb4Var3 = wb4Var2;
                    r02Var2 = r02Var;
                    z = false;
                    r15.b0(-840988227);
                    r15.q(false);
                } else {
                    r15.b0(-841579242);
                    r02Var2 = r02Var;
                    boolean zG7 = r15.g(r02Var2) | (i8 == 4) | r15.i(iArr);
                    Object objP29 = r15.P();
                    if (zG7 || objP29 == obj3) {
                        obj4 = obj3;
                        wb4 wb4Var4 = wb4Var2;
                        dj9Var2 = dj9Var;
                        wb4Var3 = wb4Var4;
                        t37Var = new t37(r02Var2, s47Var2, b86Var6, iArr, null);
                        r15.k0(t37Var);
                    } else {
                        wb4 wb4Var5 = wb4Var2;
                        dj9Var2 = dj9Var;
                        wb4Var3 = wb4Var5;
                        obj4 = obj3;
                        t37Var = objP29;
                    }
                    mj7.W(r15, (v13) t37Var, dj9Var2);
                    z = false;
                    r15.q(false);
                }
                final float fD0 = r02Var2.D0(8.0f);
                zI = r15.i(umVar);
                objP4 = r15.P();
                if (!zI || objP4 == obj4) {
                    objP4 = new z66(umVar, b86Var, (byte) 26);
                    r15.k0(objP4);
                }
                final h13 h13Var2 = (h13) objP4;
                z2 = i8 != 4 ? true : z;
                objP5 = r15.P();
                if (!z2 || objP5 == obj4) {
                    im1Var3 = im1Var2;
                    objP5 = new c47(im1Var3, s47Var2);
                    r15.k0(objP5);
                } else {
                    im1Var3 = im1Var2;
                }
                final c47 c47Var = (c47) objP5;
                zI2 = r15.i(im1Var3) | (i8 != 4 ? true : z);
                objP6 = r15.P();
                if (!zI2 || objP6 == obj4) {
                    objP6 = new a37(im1Var3, s47Var2, (byte) 1);
                    r15.k0(objP6);
                }
                final gv1 gv1VarB = b92.b((h13) objP6, r15);
                k76Var2 = k76Var;
                zG = r15.g(k76Var2);
                Object objP30 = r15.P();
                if (!zG || objP30 == obj4) {
                    zq5Var9 = zq5Var6;
                    p81Var = new p81(!k76Var2.n ? -59624118982541312L : -4294967296L);
                    r15.k0(p81Var);
                } else {
                    p81Var = objP30;
                    zq5Var9 = zq5Var6;
                }
                final long j = ((p81) p81Var).a;
                rb2 rb2Var = a;
                final zq5 zq5Var18 = zq5Var9;
                x13 x13Var7 = x13Var2;
                zz6 zz6VarA = rb2Var.a(x13Var7);
                final zq5 zq5Var19 = zq5Var5;
                Object obj7 = obj4;
                final b86 b86Var7 = b86Var2;
                final int i19 = i5;
                boolean z8 = true;
                final wb4 wb4Var6 = wb4Var3;
                final zq5 zq5Var20 = zq5Var7;
                final im1 im1Var5 = im1Var3;
                final q27 q27Var3 = q27Var;
                final List list5 = list;
                final zq5 zq5Var21 = zq5Var8;
                final s47 s47Var3 = s47Var2;
                final aj0 aj0Var4 = aj0Var;
                b33Var = r15;
                st3.d(zz6VarA, rw.Y(1469210117, new v13() { // from class: e37
                    /* JADX WARN: Removed duplicated region for block: B:20:0x00c0  */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x0121  */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x012d  */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x0137  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0148  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x01d0  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x01d4  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x01f1  */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x02bb  */
                    /* JADX WARN: Removed duplicated region for block: B:61:0x032a  */
                    /* JADX WARN: Removed duplicated region for block: B:65:0x035b  */
                    /* JADX WARN: Removed duplicated region for block: B:68:0x037c  */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x0386  */
                    @Override // defpackage.v13
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object l(Object obj8, Object obj9) {
                        String strConcat;
                        final im1 im1Var6;
                        s47 s47Var4;
                        boolean zG8;
                        Object objP31;
                        zh0 zh0Var;
                        th6 th6Var2;
                        final aj0 aj0Var5;
                        boolean zI3;
                        Object objP32;
                        Object objP33;
                        List list6;
                        Object objP34;
                        f13 f13Var2;
                        do3 do3Var;
                        Object objP35;
                        final boolean z9;
                        final th6 th6Var3;
                        int[] iArr2;
                        boolean zI4;
                        Object objP36;
                        final List list7;
                        final h13 h13Var3;
                        final float f2;
                        final float f3;
                        final Integer num3;
                        final pj8 pj8Var2;
                        final int i20;
                        final long j2;
                        final z83 z83Var2;
                        final wb4 wb4Var7;
                        final pj8 pj8Var3;
                        boolean zG9;
                        Object obj10;
                        th6 th6Var4;
                        final wb4 wb4Var8;
                        final k76 k76Var4;
                        boolean zG10;
                        Object objP37;
                        final byte b3;
                        boolean zG11;
                        Object objP38;
                        Object objP39;
                        boolean z10;
                        lf1 lf1Var2 = (lf1) obj8;
                        int iIntValue4 = ((Integer) obj9).intValue();
                        b33 b33Var2 = (b33) lf1Var2;
                        if (b33Var2.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                            mp2 mp2Var = l68.c;
                            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                            int iHashCode = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM = b33Var2.m();
                            ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
                            ff1.l.getClass();
                            b33Var2.e0();
                            boolean z11 = b33Var2.T;
                            do3 do3Var2 = p74.W0;
                            if (z11) {
                                b33Var2.l(do3Var2);
                            } else {
                                b33Var2.n0();
                            }
                            ne1 ne1Var = t.O0;
                            nl8.B(b33Var2, ne1Var, ka1VarA);
                            ne1 ne1Var2 = t.N0;
                            nl8.B(b33Var2, ne1Var2, sb6VarM);
                            Integer numValueOf2 = Integer.valueOf(iHashCode);
                            ne1 ne1Var3 = t.P0;
                            nl8.B(b33Var2, ne1Var3, numValueOf2);
                            nl8.y(b33Var2);
                            ne1 ne1Var4 = t.M0;
                            nl8.B(b33Var2, ne1Var4, ll5VarB);
                            final zq5 zq5Var22 = zq5Var18;
                            Set set = (Set) zq5Var22.getValue();
                            final pj8 pj8Var4 = pj8VarV1;
                            boolean zBooleanValue2 = ((Boolean) pj8Var4.getValue()).booleanValue();
                            List list8 = list5;
                            String string = context.getString(R.string.look_queue_summary, Integer.valueOf(list8.size()), tt3.y0(iIntValue3 * 1000));
                            th6 th6Var5 = th6Var;
                            String str2 = (String) th6Var5.p.getValue();
                            if (str2 == null) {
                                strConcat = "";
                                String strN = wl1.n(string, strConcat);
                                im1Var6 = im1Var5;
                                boolean zI5 = b33Var2.i(im1Var6);
                                s47Var4 = s47Var3;
                                zG8 = zI5 | b33Var2.g(s47Var4);
                                objP31 = b33Var2.P();
                                zh0Var = kf1.a;
                                if (!zG8 || objP31 == zh0Var) {
                                    th6Var2 = th6Var5;
                                    objP31 = new a37(im1Var6, s47Var4, (byte) 2);
                                    b33Var2.k0(objP31);
                                } else {
                                    th6Var2 = th6Var5;
                                }
                                h13 h13Var4 = (h13) objP31;
                                aj0Var5 = aj0Var4;
                                zI3 = b33Var2.i(aj0Var5) | b33Var2.g(pj8Var4);
                                objP32 = b33Var2.P();
                                if (!zI3 || objP32 == zh0Var) {
                                    objP32 = new gw(aj0Var5, pj8Var4, (byte) 16);
                                    b33Var2.k0(objP32);
                                }
                                f13 f13Var3 = (f13) objP32;
                                objP33 = b33Var2.P();
                                zq5 zq5Var23 = zq5Var20;
                                if (objP33 != zh0Var) {
                                    list6 = list8;
                                    objP33 = new f37(zq5Var23, (byte) 0);
                                    b33Var2.k0(objP33);
                                } else {
                                    list6 = list8;
                                }
                                f13 f13Var4 = (f13) objP33;
                                objP34 = b33Var2.P();
                                if (objP34 != zh0Var) {
                                    f13Var2 = f13Var4;
                                    do3Var = do3Var2;
                                    objP34 = new mq4(zq5Var21, (byte) 28);
                                    b33Var2.k0(objP34);
                                } else {
                                    f13Var2 = f13Var4;
                                    do3Var = do3Var2;
                                }
                                h13 h13Var5 = (h13) objP34;
                                objP35 = b33Var2.P();
                                if (objP35 == zh0Var) {
                                    objP35 = new vb(zq5Var22, zq5Var23, (byte) 5);
                                    b33Var2.k0(objP35);
                                }
                                h13 h13Var6 = (h13) objP35;
                                int iH2 = b86Var7.h();
                                do3 do3Var3 = do3Var;
                                z9 = z5;
                                gv1 gv1Var = gv1VarB;
                                f13 f13Var5 = f13Var;
                                th6Var3 = th6Var2;
                                o47.h(th6Var3, bqVar, list6, set, z9, zBooleanValue2, strN, gv1Var, h13Var4, f13Var5, f13Var3, f13Var2, h13Var5, h13Var6, iH2, b33Var2, 72);
                                ll5 ll5VarF = l68.f(new e84(1.0f, true), 1.0f);
                                b85 b85VarC = de0.c(t.j0, false);
                                int iHashCode2 = Long.hashCode(b33Var2.U);
                                sb6 sb6VarM2 = b33Var2.m();
                                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarF);
                                b33Var2.e0();
                                if (b33Var2.T) {
                                    b33Var2.n0();
                                } else {
                                    b33Var2.l(do3Var3);
                                }
                                nl8.B(b33Var2, ne1Var, b85VarC);
                                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                                iArr2 = iArr;
                                zI4 = b33Var2.i(iArr2);
                                objP36 = b33Var2.P();
                                if (!zI4 || objP36 == zh0Var) {
                                    objP36 = new w(b86Var6, iArr2, (byte) 27);
                                    b33Var2.k0(objP36);
                                }
                                il5 il5Var = il5.b;
                                ll5 ll5VarI0 = l80.i0(yd5.D(y76.O(il5Var, (x13) objP36).c(mp2Var), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575), c47Var, null);
                                z46 z46VarJ = rr5.j(0.0f, 2.0f, 0.0f, 16.0f, 5);
                                list7 = list4;
                                boolean zI6 = b33Var2.i(list7);
                                h13Var3 = h13Var2;
                                boolean zG12 = zI6 | b33Var2.g(h13Var3);
                                f2 = fD0;
                                boolean zD = zG12 | b33Var2.d(f2) | b33Var2.i(th6Var3);
                                f3 = f;
                                boolean zD2 = zD | b33Var2.d(f3) | b33Var2.g(pj8Var4);
                                num3 = num2;
                                boolean zG13 = zD2 | b33Var2.g(num3);
                                pj8Var2 = pj8Var;
                                boolean zG14 = zG13 | b33Var2.g(pj8Var2);
                                i20 = i17;
                                boolean zE3 = zG14 | b33Var2.e(i20) | b33Var2.h(z9);
                                j2 = j;
                                boolean zF = zE3 | b33Var2.f(j2);
                                z83Var2 = z83Var;
                                boolean zI7 = b33Var2.i(z83Var2) | zF | b33Var2.i(aj0Var5);
                                wb4Var7 = wb4Var6;
                                boolean zG15 = zI7 | b33Var2.g(wb4Var7) | b33Var2.i(im1Var6);
                                pj8Var3 = zq5VarN;
                                zG9 = zG15 | b33Var2.g(pj8Var3);
                                Object objP40 = b33Var2.P();
                                if (!zG9 || objP40 == zh0Var) {
                                    final q27 q27Var4 = q27Var3;
                                    final r98 r98Var4 = r98Var;
                                    final zq5 zq5Var24 = zq5Var19;
                                    obj10 = new h13() { // from class: g37
                                        @Override // defpackage.h13
                                        public final Object b(Object obj11) {
                                            lb4 lb4Var = (lb4) obj11;
                                            lb4Var.getClass();
                                            i07 i07Var = new i07((byte) 4);
                                            List list9 = list7;
                                            int size2 = list9.size();
                                            yf4 yf4Var = new yf4(i07Var, list9, (byte) 26);
                                            vv4 vv4Var = new vv4(list9, (byte) 11);
                                            h13 h13Var7 = h13Var3;
                                            float f4 = f2;
                                            q27 q27Var5 = q27Var4;
                                            th6 th6Var6 = th6Var3;
                                            float f5 = f3;
                                            Integer num4 = num3;
                                            pj8 pj8Var5 = pj8Var2;
                                            int i21 = i20;
                                            boolean z12 = z9;
                                            lb4Var.c0(size2, yf4Var, vv4Var, new ce1(2039820996, true, new d47(list9, h13Var7, f4, q27Var5, th6Var6, f5, num4, pj8Var5, i21, z12, j2, z83Var2, aj0Var5, r98Var4, wb4Var7, im1Var6, pj8Var4, zq5Var22, zq5Var24)));
                                            pj8 pj8Var6 = pj8Var3;
                                            if (!((List) pj8Var6.getValue()).isEmpty() && !z12) {
                                                lb4Var.a0("label:similar", "label", yd5.n);
                                                List list10 = (List) pj8Var6.getValue();
                                                lb4Var.c0(list10.size(), new yf4(new i07((byte) 5), list10, (byte) 27), new vv4(list10, (byte) 12), new ce1(2039820996, true, new ji2(list10, th6Var6, (byte) 3)));
                                            }
                                            return dj9.a;
                                        }
                                    };
                                    th6Var4 = th6Var3;
                                    wb4Var8 = wb4Var7;
                                    b33Var2.k0(obj10);
                                } else {
                                    obj10 = objP40;
                                    th6Var4 = th6Var3;
                                    wb4Var8 = wb4Var7;
                                }
                                e32.b(ll5VarI0, wb4Var8, z46VarJ, false, null, null, null, false, null, (h13) obj10, b33Var2, 384, 504);
                                ll5 ll5VarH = l68.h(l68.f(il5Var, 1.0f), 1.0f);
                                nb0 nb0Var = t.k0;
                                pe0 pe0Var = pe0.a;
                                ll5 ll5VarA = pe0Var.a(ll5VarH, nb0Var);
                                boolean zG16 = b33Var2.g(wb4Var8);
                                k76Var4 = k76Var2;
                                zG10 = zG16 | b33Var2.g(k76Var4);
                                objP37 = b33Var2.P();
                                if (!zG10 || objP37 == zh0Var) {
                                    b3 = 0;
                                    objP37 = new h13() { // from class: h37
                                        @Override // defpackage.h13
                                        public final Object b(Object obj11) {
                                            byte b4 = b3;
                                            dj9 dj9Var4 = dj9.a;
                                            k76 k76Var5 = k76Var4;
                                            wb4 wb4Var9 = wb4Var8;
                                            switch (b4) {
                                                case 0:
                                                    n92 n92Var = (n92) obj11;
                                                    n92Var.getClass();
                                                    if (wb4Var9.b()) {
                                                        n92.I0(n92Var, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    n92 n92Var2 = (n92) obj11;
                                                    n92Var2.getClass();
                                                    if (wb4Var9.d()) {
                                                        n92.I0(n92Var2, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                        break;
                                                    }
                                                    break;
                                            }
                                            return dj9Var4;
                                        }
                                    };
                                    b33Var2.k0(objP37);
                                } else {
                                    b3 = 0;
                                }
                                de0.a(y06.K(ll5VarA, (h13) objP37), b33Var2, b3);
                                ll5 ll5VarA2 = pe0Var.a(l68.h(l68.f(il5Var, 1.0f), 1.0f), t.q0);
                                zG11 = b33Var2.g(wb4Var8) | b33Var2.g(k76Var4);
                                objP38 = b33Var2.P();
                                if (!zG11 || objP38 == zh0Var) {
                                    final byte b4 = 1;
                                    objP38 = new h13() { // from class: h37
                                        @Override // defpackage.h13
                                        public final Object b(Object obj11) {
                                            byte b42 = b4;
                                            dj9 dj9Var4 = dj9.a;
                                            k76 k76Var5 = k76Var4;
                                            wb4 wb4Var9 = wb4Var8;
                                            switch (b42) {
                                                case 0:
                                                    n92 n92Var = (n92) obj11;
                                                    n92Var.getClass();
                                                    if (wb4Var9.b()) {
                                                        n92.I0(n92Var, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    n92 n92Var2 = (n92) obj11;
                                                    n92Var2.getClass();
                                                    if (wb4Var9.d()) {
                                                        n92.I0(n92Var2, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                        break;
                                                    }
                                                    break;
                                            }
                                            return dj9Var4;
                                        }
                                    };
                                    b33Var2.k0(objP38);
                                }
                                de0.a(y06.K(ll5VarA2, (h13) objP38), b33Var2, 0);
                                zq5 zq5Var25 = zq5Var2;
                                p27 p27Var2 = (p27) zq5Var25.getValue();
                                objP39 = b33Var2.P();
                                if (objP39 != zh0Var) {
                                    z10 = true;
                                    objP39 = new f37(zq5Var25, (byte) 1);
                                    b33Var2.k0(objP39);
                                } else {
                                    z10 = true;
                                }
                                o47.k(p27Var2, (f13) objP39, b33Var2, 390);
                                b33Var2.q(z10);
                                o47.f(th6Var4, wb4Var8, i19, f13Var5, b33Var2, 8);
                                WeakHashMap weakHashMap = f0a.v;
                                d6.j(b33Var2, l68.h(sg0.r0(il5Var, lp8.c(b33Var2).e), 28.0f));
                                b33Var2.q(z10);
                            } else {
                                if (rp8.e0(str2)) {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    strConcat = " · ".concat(str2);
                                }
                                String strN2 = wl1.n(string, strConcat);
                                im1Var6 = im1Var5;
                                boolean zI52 = b33Var2.i(im1Var6);
                                s47Var4 = s47Var3;
                                zG8 = zI52 | b33Var2.g(s47Var4);
                                objP31 = b33Var2.P();
                                zh0Var = kf1.a;
                                if (zG8) {
                                    th6Var2 = th6Var5;
                                    objP31 = new a37(im1Var6, s47Var4, (byte) 2);
                                    b33Var2.k0(objP31);
                                    h13 h13Var42 = (h13) objP31;
                                    aj0Var5 = aj0Var4;
                                    zI3 = b33Var2.i(aj0Var5) | b33Var2.g(pj8Var4);
                                    objP32 = b33Var2.P();
                                    if (!zI3) {
                                        objP32 = new gw(aj0Var5, pj8Var4, (byte) 16);
                                        b33Var2.k0(objP32);
                                        f13 f13Var32 = (f13) objP32;
                                        objP33 = b33Var2.P();
                                        zq5 zq5Var232 = zq5Var20;
                                        if (objP33 != zh0Var) {
                                        }
                                        f13 f13Var42 = (f13) objP33;
                                        objP34 = b33Var2.P();
                                        if (objP34 != zh0Var) {
                                        }
                                        h13 h13Var52 = (h13) objP34;
                                        objP35 = b33Var2.P();
                                        if (objP35 == zh0Var) {
                                        }
                                        h13 h13Var62 = (h13) objP35;
                                        int iH22 = b86Var7.h();
                                        do3 do3Var32 = do3Var;
                                        z9 = z5;
                                        gv1 gv1Var2 = gv1VarB;
                                        f13 f13Var52 = f13Var;
                                        th6Var3 = th6Var2;
                                        o47.h(th6Var3, bqVar, list6, set, z9, zBooleanValue2, strN2, gv1Var2, h13Var42, f13Var52, f13Var32, f13Var2, h13Var52, h13Var62, iH22, b33Var2, 72);
                                        ll5 ll5VarF2 = l68.f(new e84(1.0f, true), 1.0f);
                                        b85 b85VarC2 = de0.c(t.j0, false);
                                        int iHashCode22 = Long.hashCode(b33Var2.U);
                                        sb6 sb6VarM22 = b33Var2.m();
                                        ll5 ll5VarB22 = bi1.B(b33Var2, ll5VarF2);
                                        b33Var2.e0();
                                        if (b33Var2.T) {
                                        }
                                        nl8.B(b33Var2, ne1Var, b85VarC2);
                                        nl8.B(b33Var2, ne1Var2, sb6VarM22);
                                        fo0.t(iHashCode22, b33Var2, ne1Var3, b33Var2);
                                        nl8.B(b33Var2, ne1Var4, ll5VarB22);
                                        iArr2 = iArr;
                                        zI4 = b33Var2.i(iArr2);
                                        objP36 = b33Var2.P();
                                        if (!zI4) {
                                            objP36 = new w(b86Var6, iArr2, (byte) 27);
                                            b33Var2.k0(objP36);
                                            il5 il5Var2 = il5.b;
                                            ll5 ll5VarI02 = l80.i0(yd5.D(y76.O(il5Var2, (x13) objP36).c(mp2Var), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575), c47Var, null);
                                            z46 z46VarJ2 = rr5.j(0.0f, 2.0f, 0.0f, 16.0f, 5);
                                            list7 = list4;
                                            boolean zI62 = b33Var2.i(list7);
                                            h13Var3 = h13Var2;
                                            boolean zG122 = zI62 | b33Var2.g(h13Var3);
                                            f2 = fD0;
                                            boolean zD3 = zG122 | b33Var2.d(f2) | b33Var2.i(th6Var3);
                                            f3 = f;
                                            boolean zD22 = zD3 | b33Var2.d(f3) | b33Var2.g(pj8Var4);
                                            num3 = num2;
                                            boolean zG132 = zD22 | b33Var2.g(num3);
                                            pj8Var2 = pj8Var;
                                            boolean zG142 = zG132 | b33Var2.g(pj8Var2);
                                            i20 = i17;
                                            boolean zE32 = zG142 | b33Var2.e(i20) | b33Var2.h(z9);
                                            j2 = j;
                                            boolean zF2 = zE32 | b33Var2.f(j2);
                                            z83Var2 = z83Var;
                                            boolean zI72 = b33Var2.i(z83Var2) | zF2 | b33Var2.i(aj0Var5);
                                            wb4Var7 = wb4Var6;
                                            boolean zG152 = zI72 | b33Var2.g(wb4Var7) | b33Var2.i(im1Var6);
                                            pj8Var3 = zq5VarN;
                                            zG9 = zG152 | b33Var2.g(pj8Var3);
                                            Object objP402 = b33Var2.P();
                                            if (zG9) {
                                                final q27 q27Var42 = q27Var3;
                                                final r98 r98Var42 = r98Var;
                                                final zq5 zq5Var242 = zq5Var19;
                                                obj10 = new h13() { // from class: g37
                                                    @Override // defpackage.h13
                                                    public final Object b(Object obj11) {
                                                        lb4 lb4Var = (lb4) obj11;
                                                        lb4Var.getClass();
                                                        i07 i07Var = new i07((byte) 4);
                                                        List list9 = list7;
                                                        int size2 = list9.size();
                                                        yf4 yf4Var = new yf4(i07Var, list9, (byte) 26);
                                                        vv4 vv4Var = new vv4(list9, (byte) 11);
                                                        h13 h13Var7 = h13Var3;
                                                        float f4 = f2;
                                                        q27 q27Var5 = q27Var42;
                                                        th6 th6Var6 = th6Var3;
                                                        float f5 = f3;
                                                        Integer num4 = num3;
                                                        pj8 pj8Var5 = pj8Var2;
                                                        int i21 = i20;
                                                        boolean z12 = z9;
                                                        lb4Var.c0(size2, yf4Var, vv4Var, new ce1(2039820996, true, new d47(list9, h13Var7, f4, q27Var5, th6Var6, f5, num4, pj8Var5, i21, z12, j2, z83Var2, aj0Var5, r98Var42, wb4Var7, im1Var6, pj8Var4, zq5Var22, zq5Var242)));
                                                        pj8 pj8Var6 = pj8Var3;
                                                        if (!((List) pj8Var6.getValue()).isEmpty() && !z12) {
                                                            lb4Var.a0("label:similar", "label", yd5.n);
                                                            List list10 = (List) pj8Var6.getValue();
                                                            lb4Var.c0(list10.size(), new yf4(new i07((byte) 5), list10, (byte) 27), new vv4(list10, (byte) 12), new ce1(2039820996, true, new ji2(list10, th6Var6, (byte) 3)));
                                                        }
                                                        return dj9.a;
                                                    }
                                                };
                                                th6Var4 = th6Var3;
                                                wb4Var8 = wb4Var7;
                                                b33Var2.k0(obj10);
                                                e32.b(ll5VarI02, wb4Var8, z46VarJ2, false, null, null, null, false, null, (h13) obj10, b33Var2, 384, 504);
                                                ll5 ll5VarH2 = l68.h(l68.f(il5Var2, 1.0f), 1.0f);
                                                nb0 nb0Var2 = t.k0;
                                                pe0 pe0Var2 = pe0.a;
                                                ll5 ll5VarA3 = pe0Var2.a(ll5VarH2, nb0Var2);
                                                boolean zG162 = b33Var2.g(wb4Var8);
                                                k76Var4 = k76Var2;
                                                zG10 = zG162 | b33Var2.g(k76Var4);
                                                objP37 = b33Var2.P();
                                                if (zG10) {
                                                    b3 = 0;
                                                    objP37 = new h13() { // from class: h37
                                                        @Override // defpackage.h13
                                                        public final Object b(Object obj11) {
                                                            byte b42 = b3;
                                                            dj9 dj9Var4 = dj9.a;
                                                            k76 k76Var5 = k76Var4;
                                                            wb4 wb4Var9 = wb4Var8;
                                                            switch (b42) {
                                                                case 0:
                                                                    n92 n92Var = (n92) obj11;
                                                                    n92Var.getClass();
                                                                    if (wb4Var9.b()) {
                                                                        n92.I0(n92Var, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    n92 n92Var2 = (n92) obj11;
                                                                    n92Var2.getClass();
                                                                    if (wb4Var9.d()) {
                                                                        n92.I0(n92Var2, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                            return dj9Var4;
                                                        }
                                                    };
                                                    b33Var2.k0(objP37);
                                                    de0.a(y06.K(ll5VarA3, (h13) objP37), b33Var2, b3);
                                                    ll5 ll5VarA22 = pe0Var2.a(l68.h(l68.f(il5Var2, 1.0f), 1.0f), t.q0);
                                                    zG11 = b33Var2.g(wb4Var8) | b33Var2.g(k76Var4);
                                                    objP38 = b33Var2.P();
                                                    if (!zG11) {
                                                        final byte b42 = 1;
                                                        objP38 = new h13() { // from class: h37
                                                            @Override // defpackage.h13
                                                            public final Object b(Object obj11) {
                                                                byte b422 = b42;
                                                                dj9 dj9Var4 = dj9.a;
                                                                k76 k76Var5 = k76Var4;
                                                                wb4 wb4Var9 = wb4Var8;
                                                                switch (b422) {
                                                                    case 0:
                                                                        n92 n92Var = (n92) obj11;
                                                                        n92Var.getClass();
                                                                        if (wb4Var9.b()) {
                                                                            n92.I0(n92Var, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        n92 n92Var2 = (n92) obj11;
                                                                        n92Var2.getClass();
                                                                        if (wb4Var9.d()) {
                                                                            n92.I0(n92Var2, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                                return dj9Var4;
                                                            }
                                                        };
                                                        b33Var2.k0(objP38);
                                                        de0.a(y06.K(ll5VarA22, (h13) objP38), b33Var2, 0);
                                                        zq5 zq5Var252 = zq5Var2;
                                                        p27 p27Var22 = (p27) zq5Var252.getValue();
                                                        objP39 = b33Var2.P();
                                                        if (objP39 != zh0Var) {
                                                        }
                                                        o47.k(p27Var22, (f13) objP39, b33Var2, 390);
                                                        b33Var2.q(z10);
                                                        o47.f(th6Var4, wb4Var8, i19, f13Var52, b33Var2, 8);
                                                        WeakHashMap weakHashMap2 = f0a.v;
                                                        d6.j(b33Var2, l68.h(sg0.r0(il5Var2, lp8.c(b33Var2).e), 28.0f));
                                                        b33Var2.q(z10);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            b33Var2.V();
                        }
                        return dj9.a;
                    }
                }, b33Var), b33Var, 56);
                str = (String) zq5Var21.getValue();
                if (str != null) {
                    b33Var.b0(-827942250);
                    z3 = false;
                    b33Var.q(false);
                    x13Var4 = x13Var7;
                } else {
                    z3 = false;
                    b33Var.b0(-827942249);
                    String strI = un9.i(str.equals("played") ? R.string.look_queue_remove_played : R.string.look_queue_clear, b33Var);
                    String strI2 = un9.i(str.equals("played") ? R.string.look_queue_remove_played_ask : R.string.look_queue_clear_ask, b33Var);
                    String strI3 = un9.i(R.string.look_cancel, b33Var);
                    Object objP31 = b33Var.P();
                    if (objP31 == obj7) {
                        objP31 = new o56(zq5Var21, (byte) 28);
                        b33Var.k0(objP31);
                    }
                    f22 f22Var = new f22(strI3, false, false, false, false, (f13) objP31, 62);
                    String strI4 = un9.i(R.string.look_ok, b33Var);
                    boolean zG8 = b33Var.g(str);
                    if ((i9 & 112) != 32 && !b33Var.i(th6Var)) {
                        z8 = false;
                    }
                    boolean zI3 = zG8 | z8 | b33Var.i(context);
                    Object objP32 = b33Var.P();
                    if (zI3 || objP32 == obj7) {
                        obj5 = obj7;
                        zq5Var10 = zq5Var21;
                        qh qhVar = new qh((Object) str, (Object) th6Var, (Object) zq5Var10, (Object) x13Var7, (Object) context, (byte) 22);
                        x13Var3 = x13Var7;
                        b33Var.k0(qhVar);
                        objP32 = qhVar;
                    } else {
                        obj5 = obj7;
                        zq5Var10 = zq5Var21;
                        x13Var3 = x13Var7;
                    }
                    List listZ = r55.Z(f22Var, new f22(strI4, true, false, false, false, (f13) objP32, 60));
                    Object objP33 = b33Var.P();
                    if (objP33 == obj5) {
                        objP33 = new o56(zq5Var10, (byte) 29);
                        b33Var.k0(objP33);
                    }
                    x13Var4 = x13Var3;
                    w02.c(strI, strI2, listZ, (f13) objP33, null, false, null, b33Var, 3072, 240);
                    b33Var.q(false);
                }
                s27Var = (s27) zq5Var19.getValue();
                if (s27Var != null) {
                    b33Var.b0(-827025363);
                } else {
                    b33Var.b0(-827025362);
                    st3.d(rb2Var.a(x13Var4), rw.Y(680342132, new nq((Object) th6Var, (Object) bqVar, (Object) s27Var, (Object) h13Var, (Object) zq5Var19, (byte) 12), b33Var), b33Var, 56);
                }
                b33Var.q(z3);
            }
            objP28 = o98.b(new t27(s47Var2, (byte) 2));
            r15.k0(objP28);
            final pj8 pj8Var2 = (pj8) objP28;
            objP = r15.P();
            if (objP != obj3) {
            }
            zBooleanValue = ((Boolean) objP).booleanValue();
            objP2 = r15.P();
            if (objP2 == obj3) {
            }
            final b86 b86Var62 = (b86) objP2;
            objP3 = r15.P();
            if (objP3 == obj3) {
            }
            final int[] iArr2 = (int[]) objP3;
            if (zBooleanValue) {
            }
            final float fD02 = r02Var2.D0(8.0f);
            zI = r15.i(umVar);
            objP4 = r15.P();
            if (!zI) {
                objP4 = new z66(umVar, b86Var, (byte) 26);
                r15.k0(objP4);
                final h13 h13Var22 = (h13) objP4;
                if (i8 != 4) {
                }
                objP5 = r15.P();
                if (z2) {
                    im1Var3 = im1Var2;
                    objP5 = new c47(im1Var3, s47Var2);
                    r15.k0(objP5);
                    final c47 c47Var2 = (c47) objP5;
                    zI2 = r15.i(im1Var3) | (i8 != 4 ? true : z);
                    objP6 = r15.P();
                    if (!zI2) {
                        objP6 = new a37(im1Var3, s47Var2, (byte) 1);
                        r15.k0(objP6);
                        final gv1 gv1VarB2 = b92.b((h13) objP6, r15);
                        k76Var2 = k76Var;
                        zG = r15.g(k76Var2);
                        Object objP302 = r15.P();
                        if (zG) {
                            zq5Var9 = zq5Var6;
                            p81Var = new p81(!k76Var2.n ? -59624118982541312L : -4294967296L);
                            r15.k0(p81Var);
                            final long j2 = ((p81) p81Var).a;
                            rb2 rb2Var2 = a;
                            final zq5 zq5Var182 = zq5Var9;
                            x13 x13Var72 = x13Var2;
                            zz6 zz6VarA2 = rb2Var2.a(x13Var72);
                            final zq5 zq5Var192 = zq5Var5;
                            Object obj72 = obj4;
                            final b86 b86Var72 = b86Var2;
                            final int i192 = i5;
                            boolean z82 = true;
                            final wb4 wb4Var62 = wb4Var3;
                            final zq5 zq5Var202 = zq5Var7;
                            final im1 im1Var52 = im1Var3;
                            final q27 q27Var32 = q27Var;
                            final List list52 = list;
                            final zq5 zq5Var212 = zq5Var8;
                            final s47 s47Var32 = s47Var2;
                            final aj0 aj0Var42 = aj0Var;
                            b33Var = r15;
                            st3.d(zz6VarA2, rw.Y(1469210117, new v13() { // from class: e37
                                /* JADX WARN: Removed duplicated region for block: B:20:0x00c0  */
                                /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
                                /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x0121  */
                                /* JADX WARN: Removed duplicated region for block: B:34:0x012d  */
                                /* JADX WARN: Removed duplicated region for block: B:37:0x0137  */
                                /* JADX WARN: Removed duplicated region for block: B:38:0x0148  */
                                /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
                                /* JADX WARN: Removed duplicated region for block: B:44:0x01d0  */
                                /* JADX WARN: Removed duplicated region for block: B:45:0x01d4  */
                                /* JADX WARN: Removed duplicated region for block: B:49:0x01f1  */
                                /* JADX WARN: Removed duplicated region for block: B:53:0x02bb  */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x032a  */
                                /* JADX WARN: Removed duplicated region for block: B:65:0x035b  */
                                /* JADX WARN: Removed duplicated region for block: B:68:0x037c  */
                                /* JADX WARN: Removed duplicated region for block: B:69:0x0386  */
                                @Override // defpackage.v13
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object l(Object obj8, Object obj9) {
                                    String strConcat;
                                    final im1 im1Var6;
                                    s47 s47Var4;
                                    boolean zG82;
                                    Object objP312;
                                    zh0 zh0Var;
                                    th6 th6Var2;
                                    final aj0 aj0Var5;
                                    boolean zI32;
                                    Object objP322;
                                    Object objP332;
                                    List list6;
                                    Object objP34;
                                    f13 f13Var2;
                                    do3 do3Var;
                                    Object objP35;
                                    final boolean z9;
                                    final th6 th6Var3;
                                    int[] iArr22;
                                    boolean zI4;
                                    Object objP36;
                                    final List list7;
                                    final h13 h13Var3;
                                    final float f2;
                                    final float f3;
                                    final Integer num3;
                                    final pj8 pj8Var22;
                                    final int i20;
                                    final long j22;
                                    final z83 z83Var2;
                                    final wb4 wb4Var7;
                                    final pj8 pj8Var3;
                                    boolean zG9;
                                    Object obj10;
                                    th6 th6Var4;
                                    final wb4 wb4Var8;
                                    final k76 k76Var4;
                                    boolean zG10;
                                    Object objP37;
                                    final byte b3;
                                    boolean zG11;
                                    Object objP38;
                                    Object objP39;
                                    boolean z10;
                                    lf1 lf1Var2 = (lf1) obj8;
                                    int iIntValue4 = ((Integer) obj9).intValue();
                                    b33 b33Var2 = (b33) lf1Var2;
                                    if (b33Var2.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                        mp2 mp2Var = l68.c;
                                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                                        int iHashCode = Long.hashCode(b33Var2.U);
                                        sb6 sb6VarM = b33Var2.m();
                                        ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
                                        ff1.l.getClass();
                                        b33Var2.e0();
                                        boolean z11 = b33Var2.T;
                                        do3 do3Var2 = p74.W0;
                                        if (z11) {
                                            b33Var2.l(do3Var2);
                                        } else {
                                            b33Var2.n0();
                                        }
                                        ne1 ne1Var = t.O0;
                                        nl8.B(b33Var2, ne1Var, ka1VarA);
                                        ne1 ne1Var2 = t.N0;
                                        nl8.B(b33Var2, ne1Var2, sb6VarM);
                                        Integer numValueOf2 = Integer.valueOf(iHashCode);
                                        ne1 ne1Var3 = t.P0;
                                        nl8.B(b33Var2, ne1Var3, numValueOf2);
                                        nl8.y(b33Var2);
                                        ne1 ne1Var4 = t.M0;
                                        nl8.B(b33Var2, ne1Var4, ll5VarB);
                                        final zq5 zq5Var22 = zq5Var182;
                                        Set set = (Set) zq5Var22.getValue();
                                        final pj8 pj8Var4 = pj8VarV1;
                                        boolean zBooleanValue2 = ((Boolean) pj8Var4.getValue()).booleanValue();
                                        List list8 = list52;
                                        String string = context.getString(R.string.look_queue_summary, Integer.valueOf(list8.size()), tt3.y0(iIntValue3 * 1000));
                                        th6 th6Var5 = th6Var;
                                        String str2 = (String) th6Var5.p.getValue();
                                        if (str2 == null) {
                                            strConcat = "";
                                            String strN2 = wl1.n(string, strConcat);
                                            im1Var6 = im1Var52;
                                            boolean zI52 = b33Var2.i(im1Var6);
                                            s47Var4 = s47Var32;
                                            zG82 = zI52 | b33Var2.g(s47Var4);
                                            objP312 = b33Var2.P();
                                            zh0Var = kf1.a;
                                            if (!zG82 || objP312 == zh0Var) {
                                                th6Var2 = th6Var5;
                                                objP312 = new a37(im1Var6, s47Var4, (byte) 2);
                                                b33Var2.k0(objP312);
                                            } else {
                                                th6Var2 = th6Var5;
                                            }
                                            h13 h13Var42 = (h13) objP312;
                                            aj0Var5 = aj0Var42;
                                            zI32 = b33Var2.i(aj0Var5) | b33Var2.g(pj8Var4);
                                            objP322 = b33Var2.P();
                                            if (!zI32 || objP322 == zh0Var) {
                                                objP322 = new gw(aj0Var5, pj8Var4, (byte) 16);
                                                b33Var2.k0(objP322);
                                            }
                                            f13 f13Var32 = (f13) objP322;
                                            objP332 = b33Var2.P();
                                            zq5 zq5Var232 = zq5Var202;
                                            if (objP332 != zh0Var) {
                                                list6 = list8;
                                                objP332 = new f37(zq5Var232, (byte) 0);
                                                b33Var2.k0(objP332);
                                            } else {
                                                list6 = list8;
                                            }
                                            f13 f13Var42 = (f13) objP332;
                                            objP34 = b33Var2.P();
                                            if (objP34 != zh0Var) {
                                                f13Var2 = f13Var42;
                                                do3Var = do3Var2;
                                                objP34 = new mq4(zq5Var212, (byte) 28);
                                                b33Var2.k0(objP34);
                                            } else {
                                                f13Var2 = f13Var42;
                                                do3Var = do3Var2;
                                            }
                                            h13 h13Var52 = (h13) objP34;
                                            objP35 = b33Var2.P();
                                            if (objP35 == zh0Var) {
                                                objP35 = new vb(zq5Var22, zq5Var232, (byte) 5);
                                                b33Var2.k0(objP35);
                                            }
                                            h13 h13Var62 = (h13) objP35;
                                            int iH22 = b86Var72.h();
                                            do3 do3Var32 = do3Var;
                                            z9 = z5;
                                            gv1 gv1Var2 = gv1VarB2;
                                            f13 f13Var52 = f13Var;
                                            th6Var3 = th6Var2;
                                            o47.h(th6Var3, bqVar, list6, set, z9, zBooleanValue2, strN2, gv1Var2, h13Var42, f13Var52, f13Var32, f13Var2, h13Var52, h13Var62, iH22, b33Var2, 72);
                                            ll5 ll5VarF2 = l68.f(new e84(1.0f, true), 1.0f);
                                            b85 b85VarC2 = de0.c(t.j0, false);
                                            int iHashCode22 = Long.hashCode(b33Var2.U);
                                            sb6 sb6VarM22 = b33Var2.m();
                                            ll5 ll5VarB22 = bi1.B(b33Var2, ll5VarF2);
                                            b33Var2.e0();
                                            if (b33Var2.T) {
                                                b33Var2.n0();
                                            } else {
                                                b33Var2.l(do3Var32);
                                            }
                                            nl8.B(b33Var2, ne1Var, b85VarC2);
                                            nl8.B(b33Var2, ne1Var2, sb6VarM22);
                                            fo0.t(iHashCode22, b33Var2, ne1Var3, b33Var2);
                                            nl8.B(b33Var2, ne1Var4, ll5VarB22);
                                            iArr22 = iArr2;
                                            zI4 = b33Var2.i(iArr22);
                                            objP36 = b33Var2.P();
                                            if (!zI4 || objP36 == zh0Var) {
                                                objP36 = new w(b86Var62, iArr22, (byte) 27);
                                                b33Var2.k0(objP36);
                                            }
                                            il5 il5Var2 = il5.b;
                                            ll5 ll5VarI02 = l80.i0(yd5.D(y76.O(il5Var2, (x13) objP36).c(mp2Var), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575), c47Var2, null);
                                            z46 z46VarJ2 = rr5.j(0.0f, 2.0f, 0.0f, 16.0f, 5);
                                            list7 = list4;
                                            boolean zI62 = b33Var2.i(list7);
                                            h13Var3 = h13Var22;
                                            boolean zG122 = zI62 | b33Var2.g(h13Var3);
                                            f2 = fD02;
                                            boolean zD3 = zG122 | b33Var2.d(f2) | b33Var2.i(th6Var3);
                                            f3 = f;
                                            boolean zD22 = zD3 | b33Var2.d(f3) | b33Var2.g(pj8Var4);
                                            num3 = num2;
                                            boolean zG132 = zD22 | b33Var2.g(num3);
                                            pj8Var22 = pj8Var2;
                                            boolean zG142 = zG132 | b33Var2.g(pj8Var22);
                                            i20 = i17;
                                            boolean zE32 = zG142 | b33Var2.e(i20) | b33Var2.h(z9);
                                            j22 = j2;
                                            boolean zF2 = zE32 | b33Var2.f(j22);
                                            z83Var2 = z83Var;
                                            boolean zI72 = b33Var2.i(z83Var2) | zF2 | b33Var2.i(aj0Var5);
                                            wb4Var7 = wb4Var62;
                                            boolean zG152 = zI72 | b33Var2.g(wb4Var7) | b33Var2.i(im1Var6);
                                            pj8Var3 = zq5VarN;
                                            zG9 = zG152 | b33Var2.g(pj8Var3);
                                            Object objP402 = b33Var2.P();
                                            if (!zG9 || objP402 == zh0Var) {
                                                final q27 q27Var42 = q27Var32;
                                                final r98 r98Var42 = r98Var;
                                                final zq5 zq5Var242 = zq5Var192;
                                                obj10 = new h13() { // from class: g37
                                                    @Override // defpackage.h13
                                                    public final Object b(Object obj11) {
                                                        lb4 lb4Var = (lb4) obj11;
                                                        lb4Var.getClass();
                                                        i07 i07Var = new i07((byte) 4);
                                                        List list9 = list7;
                                                        int size2 = list9.size();
                                                        yf4 yf4Var = new yf4(i07Var, list9, (byte) 26);
                                                        vv4 vv4Var = new vv4(list9, (byte) 11);
                                                        h13 h13Var7 = h13Var3;
                                                        float f4 = f2;
                                                        q27 q27Var5 = q27Var42;
                                                        th6 th6Var6 = th6Var3;
                                                        float f5 = f3;
                                                        Integer num4 = num3;
                                                        pj8 pj8Var5 = pj8Var22;
                                                        int i21 = i20;
                                                        boolean z12 = z9;
                                                        lb4Var.c0(size2, yf4Var, vv4Var, new ce1(2039820996, true, new d47(list9, h13Var7, f4, q27Var5, th6Var6, f5, num4, pj8Var5, i21, z12, j22, z83Var2, aj0Var5, r98Var42, wb4Var7, im1Var6, pj8Var4, zq5Var22, zq5Var242)));
                                                        pj8 pj8Var6 = pj8Var3;
                                                        if (!((List) pj8Var6.getValue()).isEmpty() && !z12) {
                                                            lb4Var.a0("label:similar", "label", yd5.n);
                                                            List list10 = (List) pj8Var6.getValue();
                                                            lb4Var.c0(list10.size(), new yf4(new i07((byte) 5), list10, (byte) 27), new vv4(list10, (byte) 12), new ce1(2039820996, true, new ji2(list10, th6Var6, (byte) 3)));
                                                        }
                                                        return dj9.a;
                                                    }
                                                };
                                                th6Var4 = th6Var3;
                                                wb4Var8 = wb4Var7;
                                                b33Var2.k0(obj10);
                                            } else {
                                                obj10 = objP402;
                                                th6Var4 = th6Var3;
                                                wb4Var8 = wb4Var7;
                                            }
                                            e32.b(ll5VarI02, wb4Var8, z46VarJ2, false, null, null, null, false, null, (h13) obj10, b33Var2, 384, 504);
                                            ll5 ll5VarH2 = l68.h(l68.f(il5Var2, 1.0f), 1.0f);
                                            nb0 nb0Var2 = t.k0;
                                            pe0 pe0Var2 = pe0.a;
                                            ll5 ll5VarA3 = pe0Var2.a(ll5VarH2, nb0Var2);
                                            boolean zG162 = b33Var2.g(wb4Var8);
                                            k76Var4 = k76Var2;
                                            zG10 = zG162 | b33Var2.g(k76Var4);
                                            objP37 = b33Var2.P();
                                            if (!zG10 || objP37 == zh0Var) {
                                                b3 = 0;
                                                objP37 = new h13() { // from class: h37
                                                    @Override // defpackage.h13
                                                    public final Object b(Object obj11) {
                                                        byte b422 = b3;
                                                        dj9 dj9Var4 = dj9.a;
                                                        k76 k76Var5 = k76Var4;
                                                        wb4 wb4Var9 = wb4Var8;
                                                        switch (b422) {
                                                            case 0:
                                                                n92 n92Var = (n92) obj11;
                                                                n92Var.getClass();
                                                                if (wb4Var9.b()) {
                                                                    n92.I0(n92Var, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                n92 n92Var2 = (n92) obj11;
                                                                n92Var2.getClass();
                                                                if (wb4Var9.d()) {
                                                                    n92.I0(n92Var2, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                        return dj9Var4;
                                                    }
                                                };
                                                b33Var2.k0(objP37);
                                            } else {
                                                b3 = 0;
                                            }
                                            de0.a(y06.K(ll5VarA3, (h13) objP37), b33Var2, b3);
                                            ll5 ll5VarA22 = pe0Var2.a(l68.h(l68.f(il5Var2, 1.0f), 1.0f), t.q0);
                                            zG11 = b33Var2.g(wb4Var8) | b33Var2.g(k76Var4);
                                            objP38 = b33Var2.P();
                                            if (!zG11 || objP38 == zh0Var) {
                                                final byte b42 = 1;
                                                objP38 = new h13() { // from class: h37
                                                    @Override // defpackage.h13
                                                    public final Object b(Object obj11) {
                                                        byte b422 = b42;
                                                        dj9 dj9Var4 = dj9.a;
                                                        k76 k76Var5 = k76Var4;
                                                        wb4 wb4Var9 = wb4Var8;
                                                        switch (b422) {
                                                            case 0:
                                                                n92 n92Var = (n92) obj11;
                                                                n92Var.getClass();
                                                                if (wb4Var9.b()) {
                                                                    n92.I0(n92Var, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                n92 n92Var2 = (n92) obj11;
                                                                n92Var2.getClass();
                                                                if (wb4Var9.d()) {
                                                                    n92.I0(n92Var2, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                        return dj9Var4;
                                                    }
                                                };
                                                b33Var2.k0(objP38);
                                            }
                                            de0.a(y06.K(ll5VarA22, (h13) objP38), b33Var2, 0);
                                            zq5 zq5Var252 = zq5Var2;
                                            p27 p27Var22 = (p27) zq5Var252.getValue();
                                            objP39 = b33Var2.P();
                                            if (objP39 != zh0Var) {
                                                z10 = true;
                                                objP39 = new f37(zq5Var252, (byte) 1);
                                                b33Var2.k0(objP39);
                                            } else {
                                                z10 = true;
                                            }
                                            o47.k(p27Var22, (f13) objP39, b33Var2, 390);
                                            b33Var2.q(z10);
                                            o47.f(th6Var4, wb4Var8, i192, f13Var52, b33Var2, 8);
                                            WeakHashMap weakHashMap2 = f0a.v;
                                            d6.j(b33Var2, l68.h(sg0.r0(il5Var2, lp8.c(b33Var2).e), 28.0f));
                                            b33Var2.q(z10);
                                        } else {
                                            if (rp8.e0(str2)) {
                                                str2 = null;
                                            }
                                            if (str2 != null) {
                                                strConcat = " · ".concat(str2);
                                            }
                                            String strN22 = wl1.n(string, strConcat);
                                            im1Var6 = im1Var52;
                                            boolean zI522 = b33Var2.i(im1Var6);
                                            s47Var4 = s47Var32;
                                            zG82 = zI522 | b33Var2.g(s47Var4);
                                            objP312 = b33Var2.P();
                                            zh0Var = kf1.a;
                                            if (zG82) {
                                                th6Var2 = th6Var5;
                                                objP312 = new a37(im1Var6, s47Var4, (byte) 2);
                                                b33Var2.k0(objP312);
                                                h13 h13Var422 = (h13) objP312;
                                                aj0Var5 = aj0Var42;
                                                zI32 = b33Var2.i(aj0Var5) | b33Var2.g(pj8Var4);
                                                objP322 = b33Var2.P();
                                                if (!zI32) {
                                                    objP322 = new gw(aj0Var5, pj8Var4, (byte) 16);
                                                    b33Var2.k0(objP322);
                                                    f13 f13Var322 = (f13) objP322;
                                                    objP332 = b33Var2.P();
                                                    zq5 zq5Var2322 = zq5Var202;
                                                    if (objP332 != zh0Var) {
                                                    }
                                                    f13 f13Var422 = (f13) objP332;
                                                    objP34 = b33Var2.P();
                                                    if (objP34 != zh0Var) {
                                                    }
                                                    h13 h13Var522 = (h13) objP34;
                                                    objP35 = b33Var2.P();
                                                    if (objP35 == zh0Var) {
                                                    }
                                                    h13 h13Var622 = (h13) objP35;
                                                    int iH222 = b86Var72.h();
                                                    do3 do3Var322 = do3Var;
                                                    z9 = z5;
                                                    gv1 gv1Var22 = gv1VarB2;
                                                    f13 f13Var522 = f13Var;
                                                    th6Var3 = th6Var2;
                                                    o47.h(th6Var3, bqVar, list6, set, z9, zBooleanValue2, strN22, gv1Var22, h13Var422, f13Var522, f13Var322, f13Var2, h13Var522, h13Var622, iH222, b33Var2, 72);
                                                    ll5 ll5VarF22 = l68.f(new e84(1.0f, true), 1.0f);
                                                    b85 b85VarC22 = de0.c(t.j0, false);
                                                    int iHashCode222 = Long.hashCode(b33Var2.U);
                                                    sb6 sb6VarM222 = b33Var2.m();
                                                    ll5 ll5VarB222 = bi1.B(b33Var2, ll5VarF22);
                                                    b33Var2.e0();
                                                    if (b33Var2.T) {
                                                    }
                                                    nl8.B(b33Var2, ne1Var, b85VarC22);
                                                    nl8.B(b33Var2, ne1Var2, sb6VarM222);
                                                    fo0.t(iHashCode222, b33Var2, ne1Var3, b33Var2);
                                                    nl8.B(b33Var2, ne1Var4, ll5VarB222);
                                                    iArr22 = iArr2;
                                                    zI4 = b33Var2.i(iArr22);
                                                    objP36 = b33Var2.P();
                                                    if (!zI4) {
                                                        objP36 = new w(b86Var62, iArr22, (byte) 27);
                                                        b33Var2.k0(objP36);
                                                        il5 il5Var22 = il5.b;
                                                        ll5 ll5VarI022 = l80.i0(yd5.D(y76.O(il5Var22, (x13) objP36).c(mp2Var), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575), c47Var2, null);
                                                        z46 z46VarJ22 = rr5.j(0.0f, 2.0f, 0.0f, 16.0f, 5);
                                                        list7 = list4;
                                                        boolean zI622 = b33Var2.i(list7);
                                                        h13Var3 = h13Var22;
                                                        boolean zG1222 = zI622 | b33Var2.g(h13Var3);
                                                        f2 = fD02;
                                                        boolean zD32 = zG1222 | b33Var2.d(f2) | b33Var2.i(th6Var3);
                                                        f3 = f;
                                                        boolean zD222 = zD32 | b33Var2.d(f3) | b33Var2.g(pj8Var4);
                                                        num3 = num2;
                                                        boolean zG1322 = zD222 | b33Var2.g(num3);
                                                        pj8Var22 = pj8Var2;
                                                        boolean zG1422 = zG1322 | b33Var2.g(pj8Var22);
                                                        i20 = i17;
                                                        boolean zE322 = zG1422 | b33Var2.e(i20) | b33Var2.h(z9);
                                                        j22 = j2;
                                                        boolean zF22 = zE322 | b33Var2.f(j22);
                                                        z83Var2 = z83Var;
                                                        boolean zI722 = b33Var2.i(z83Var2) | zF22 | b33Var2.i(aj0Var5);
                                                        wb4Var7 = wb4Var62;
                                                        boolean zG1522 = zI722 | b33Var2.g(wb4Var7) | b33Var2.i(im1Var6);
                                                        pj8Var3 = zq5VarN;
                                                        zG9 = zG1522 | b33Var2.g(pj8Var3);
                                                        Object objP4022 = b33Var2.P();
                                                        if (zG9) {
                                                            final q27 q27Var422 = q27Var32;
                                                            final r98 r98Var422 = r98Var;
                                                            final zq5 zq5Var2422 = zq5Var192;
                                                            obj10 = new h13() { // from class: g37
                                                                @Override // defpackage.h13
                                                                public final Object b(Object obj11) {
                                                                    lb4 lb4Var = (lb4) obj11;
                                                                    lb4Var.getClass();
                                                                    i07 i07Var = new i07((byte) 4);
                                                                    List list9 = list7;
                                                                    int size2 = list9.size();
                                                                    yf4 yf4Var = new yf4(i07Var, list9, (byte) 26);
                                                                    vv4 vv4Var = new vv4(list9, (byte) 11);
                                                                    h13 h13Var7 = h13Var3;
                                                                    float f4 = f2;
                                                                    q27 q27Var5 = q27Var422;
                                                                    th6 th6Var6 = th6Var3;
                                                                    float f5 = f3;
                                                                    Integer num4 = num3;
                                                                    pj8 pj8Var5 = pj8Var22;
                                                                    int i21 = i20;
                                                                    boolean z12 = z9;
                                                                    lb4Var.c0(size2, yf4Var, vv4Var, new ce1(2039820996, true, new d47(list9, h13Var7, f4, q27Var5, th6Var6, f5, num4, pj8Var5, i21, z12, j22, z83Var2, aj0Var5, r98Var422, wb4Var7, im1Var6, pj8Var4, zq5Var22, zq5Var2422)));
                                                                    pj8 pj8Var6 = pj8Var3;
                                                                    if (!((List) pj8Var6.getValue()).isEmpty() && !z12) {
                                                                        lb4Var.a0("label:similar", "label", yd5.n);
                                                                        List list10 = (List) pj8Var6.getValue();
                                                                        lb4Var.c0(list10.size(), new yf4(new i07((byte) 5), list10, (byte) 27), new vv4(list10, (byte) 12), new ce1(2039820996, true, new ji2(list10, th6Var6, (byte) 3)));
                                                                    }
                                                                    return dj9.a;
                                                                }
                                                            };
                                                            th6Var4 = th6Var3;
                                                            wb4Var8 = wb4Var7;
                                                            b33Var2.k0(obj10);
                                                            e32.b(ll5VarI022, wb4Var8, z46VarJ22, false, null, null, null, false, null, (h13) obj10, b33Var2, 384, 504);
                                                            ll5 ll5VarH22 = l68.h(l68.f(il5Var22, 1.0f), 1.0f);
                                                            nb0 nb0Var22 = t.k0;
                                                            pe0 pe0Var22 = pe0.a;
                                                            ll5 ll5VarA32 = pe0Var22.a(ll5VarH22, nb0Var22);
                                                            boolean zG1622 = b33Var2.g(wb4Var8);
                                                            k76Var4 = k76Var2;
                                                            zG10 = zG1622 | b33Var2.g(k76Var4);
                                                            objP37 = b33Var2.P();
                                                            if (zG10) {
                                                                b3 = 0;
                                                                objP37 = new h13() { // from class: h37
                                                                    @Override // defpackage.h13
                                                                    public final Object b(Object obj11) {
                                                                        byte b422 = b3;
                                                                        dj9 dj9Var4 = dj9.a;
                                                                        k76 k76Var5 = k76Var4;
                                                                        wb4 wb4Var9 = wb4Var8;
                                                                        switch (b422) {
                                                                            case 0:
                                                                                n92 n92Var = (n92) obj11;
                                                                                n92Var.getClass();
                                                                                if (wb4Var9.b()) {
                                                                                    n92.I0(n92Var, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                n92 n92Var2 = (n92) obj11;
                                                                                n92Var2.getClass();
                                                                                if (wb4Var9.d()) {
                                                                                    n92.I0(n92Var2, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return dj9Var4;
                                                                    }
                                                                };
                                                                b33Var2.k0(objP37);
                                                                de0.a(y06.K(ll5VarA32, (h13) objP37), b33Var2, b3);
                                                                ll5 ll5VarA222 = pe0Var22.a(l68.h(l68.f(il5Var22, 1.0f), 1.0f), t.q0);
                                                                zG11 = b33Var2.g(wb4Var8) | b33Var2.g(k76Var4);
                                                                objP38 = b33Var2.P();
                                                                if (!zG11) {
                                                                    final byte b422 = 1;
                                                                    objP38 = new h13() { // from class: h37
                                                                        @Override // defpackage.h13
                                                                        public final Object b(Object obj11) {
                                                                            byte b4222 = b422;
                                                                            dj9 dj9Var4 = dj9.a;
                                                                            k76 k76Var5 = k76Var4;
                                                                            wb4 wb4Var9 = wb4Var8;
                                                                            switch (b4222) {
                                                                                case 0:
                                                                                    n92 n92Var = (n92) obj11;
                                                                                    n92Var.getClass();
                                                                                    if (wb4Var9.b()) {
                                                                                        n92.I0(n92Var, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    n92 n92Var2 = (n92) obj11;
                                                                                    n92Var2.getClass();
                                                                                    if (wb4Var9.d()) {
                                                                                        n92.I0(n92Var2, k76Var5.d, 0L, 0L, 0.0f, null, 0, 126);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            return dj9Var4;
                                                                        }
                                                                    };
                                                                    b33Var2.k0(objP38);
                                                                    de0.a(y06.K(ll5VarA222, (h13) objP38), b33Var2, 0);
                                                                    zq5 zq5Var2522 = zq5Var2;
                                                                    p27 p27Var222 = (p27) zq5Var2522.getValue();
                                                                    objP39 = b33Var2.P();
                                                                    if (objP39 != zh0Var) {
                                                                    }
                                                                    o47.k(p27Var222, (f13) objP39, b33Var2, 390);
                                                                    b33Var2.q(z10);
                                                                    o47.f(th6Var4, wb4Var8, i192, f13Var522, b33Var2, 8);
                                                                    WeakHashMap weakHashMap22 = f0a.v;
                                                                    d6.j(b33Var2, l68.h(sg0.r0(il5Var22, lp8.c(b33Var2).e), 28.0f));
                                                                    b33Var2.q(z10);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b33Var2.V();
                                    }
                                    return dj9.a;
                                }
                            }, b33Var), b33Var, 56);
                            str = (String) zq5Var212.getValue();
                            if (str != null) {
                            }
                            s27Var = (s27) zq5Var192.getValue();
                            if (s27Var != null) {
                            }
                            b33Var.q(z3);
                        }
                    }
                }
            }
        } else {
            b33Var = r15;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(th6Var, bqVar, h13Var, f, f13Var, i) { // from class: d37
                public final /* synthetic */ th6 Y;
                public final /* synthetic */ bq Z;
                public final /* synthetic */ h13 h0;
                public final /* synthetic */ float i0;
                public final /* synthetic */ f13 j0;

                @Override // defpackage.v13
                public final Object l(Object obj8, Object obj9) {
                    ((Integer) obj9).getClass();
                    int iT0 = o42.t0(197185);
                    o47.e(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj8, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void f(th6 th6Var, wb4 wb4Var, int i, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(427887792);
        int i3 = i2 | (b33Var.i(th6Var) ? 4 : 2) | (b33Var.g(wb4Var) ? 32 : 16) | (b33Var.e(i) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            int iH = th6Var.n.h();
            String strI = un9.i(iH != 1 ? iH != 2 ? R.string.playback_button_repeat_off : R.string.playback_button_repeat_all : R.string.playback_button_repeat_one, b33Var);
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            boolean z = (i3 & 7168) == 2048;
            Object objP2 = b33Var.P();
            if (z || objP2 == obj) {
                objP2 = new wv3(f13Var, (byte) 3);
                b33Var.k0(objP2);
            }
            ll5 ll5VarI0 = rr5.i0(xt8.b(ll5VarF, dj9.a, (PointerInputEventHandler) objP2), 16.0f, 8.0f, 16.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            hl3 hl3VarX = l80.X();
            String strI2 = un9.i(R.string.shuffle, b33Var);
            boolean zBooleanValue = ((Boolean) th6Var.m.getValue()).booleanValue();
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            e84 e84Var = new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            int i4 = i3 & 14;
            boolean zI = ((i3 & 112) == 32) | b33Var.i(im1Var) | (i4 == 4 || b33Var.i(th6Var)) | ((i3 & 896) == 256);
            Object objP3 = b33Var.P();
            if (zI || objP3 == obj) {
                objP3 = new j07(im1Var, th6Var, wb4Var, i);
                b33Var.k0(objP3);
            }
            o32.i(hl3VarX, strI2, zBooleanValue, e84Var, null, (f13) objP3, b33Var, 0, 16);
            o32.k(l80.K(tq1.d, "chevron_down"), un9.i(R.string.close, b33Var), rr5.h0(il5Var, 4.0f, 0.0f, 2), 44.0f, false, null, f13Var, b33Var, ((i3 << 9) & 3670016) | 3456, 48);
            hl3 hl3VarK = iH == 1 ? di3.b() == gi3.Y ? tq1.m : l80.K(tq1.m, "repeat_one") : l80.K(tq1.l, "repeat");
            String strI3 = un9.i(R.string.look_repeat, b33Var);
            boolean z2 = iH != 0;
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            e84 e84Var2 = new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            boolean z3 = i4 == 4 || b33Var.i(th6Var);
            Object objP4 = b33Var.P();
            if (z3 || objP4 == obj) {
                objP4 = new gr(th6Var, (byte) 19);
                b33Var.k0(objP4);
            }
            o32.i(hl3VarK, strI3, z2, e84Var2, strI, (f13) objP4, b33Var, 0, 0);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh(th6Var, wb4Var, i, f13Var, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0465 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(s47 s47Var, th6 th6Var, bq bqVar, ai6 ai6Var, boolean z, boolean z2, f13 f13Var, h13 h13Var, lf1 lf1Var, int i) {
        ek1 ek1Var;
        Object next;
        String str;
        String strY0;
        boolean zI;
        Object objP;
        byte b2;
        boolean z3;
        Object objP2;
        boolean zI2;
        Object objP3;
        Object obj;
        z83 z83Var;
        im1 im1Var;
        boolean z4;
        int i2;
        boolean z5;
        int i3;
        int i4;
        boolean zI3;
        Object objP4;
        boolean zI4;
        Object objP5;
        int i5;
        boolean z6;
        th6 th6Var2;
        boolean z7;
        bq bqVar2;
        boolean z8;
        boolean z9;
        Object objP6;
        boolean z10;
        s47Var.getClass();
        th6Var.getClass();
        f13Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-546045291);
        int i6 = i | (b33Var.g(s47Var) ? 4 : 2) | (b33Var.i(th6Var) ? 32 : 16) | (b33Var.i(bqVar) ? 256 : 128) | (b33Var.g(ai6Var) ? 2048 : 1024) | (b33Var.h(z) ? 16384 : 8192) | (b33Var.h(z2) ? 131072 : 65536) | (b33Var.i(h13Var) ? 8388608 : 4194304);
        if (b33Var.S(i6 & 1, (4793491 & i6) != 4793490)) {
            Context context = (Context) b33Var.k(ch.b);
            z83 z83Var2 = (z83) b33Var.k(jg1.m);
            Object objP7 = b33Var.P();
            Object obj2 = kf1.a;
            if (objP7 == obj2) {
                objP7 = mj7.s0(b33Var);
                b33Var.k0(objP7);
            }
            im1 im1Var2 = (im1) objP7;
            fc5 fc5VarC = th6Var.c();
            Object objP8 = b33Var.P();
            if (objP8 == obj2) {
                objP8 = eo2.b();
                b33Var.k0(objP8);
            }
            Iterator it = ((List) objP8).iterator();
            while (true) {
                ek1Var = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Iterator it2 = it;
                if (rp8.R(((oh6) next).a, "sleep", false)) {
                    break;
                } else {
                    it = it2;
                }
            }
            oh6 oh6Var = (oh6) next;
            zq5 zq5VarN = m52.n(yf6.b, b33Var);
            Object objP9 = b33Var.P();
            if (objP9 == obj2) {
                objP9 = n62.N(Long.valueOf(SystemClock.elapsedRealtime()));
                b33Var.k0(objP9);
            }
            zq5 zq5Var = (zq5) objP9;
            fj6 fj6Var = (fj6) b33Var.k(bo2.a);
            j12 j12Var = fj6Var != null ? fj6Var.c : null;
            e78 e78Var = (e78) zq5VarN.getValue();
            boolean zG = b33Var.g(zq5VarN) | b33Var.g(j12Var);
            Object objP10 = b33Var.P();
            if (zG || objP10 == obj2) {
                objP10 = new gb(j12Var, zq5VarN, zq5Var, ek1Var, (byte) 24);
                b33Var.k0(objP10);
            }
            mj7.X(e78Var, j12Var, (v13) objP10, b33Var);
            e78 e78Var2 = (e78) zq5VarN.getValue();
            if (e78Var2 instanceof b78) {
                long jLongValue = ((b78) e78Var2).a - ((Number) zq5Var.getValue()).longValue();
                strY0 = tt3.y0(jLongValue >= 0 ? jLongValue : 0L);
            } else if (tt3.o0(e78Var2, c78.a)) {
                long jH = th6Var.j.h() - th6Var.m();
                strY0 = tt3.y0(jH >= 0 ? jH : 0L);
            } else {
                str = null;
                int i7 = i6 & 14;
                zI = b33Var.i(im1Var2) | (i7 != 4);
                objP = b33Var.P();
                b2 = 3;
                if (!zI || objP == obj2) {
                    objP = new a37(im1Var2, s47Var, b2);
                    b33Var.k0(objP);
                }
                gv1 gv1VarB = b92.b((h13) objP, b33Var);
                ll5 ll5VarF = l68.f(il5.b, 1.0f);
                z3 = i7 != 4;
                objP2 = b33Var.P();
                if (!z3 || objP2 == obj2) {
                    objP2 = new ve1(s47Var, null, (byte) 3);
                    b33Var.k0(objP2);
                }
                x13 x13Var = (x13) objP2;
                zI2 = b33Var.i(im1Var2) | (i7 != 4);
                objP3 = b33Var.P();
                if (!zI2 || objP3 == obj2) {
                    objP3 = new e47(im1Var2, s47Var, null, (byte) 0);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarA = b92.a(ll5VarF, gv1VarB, false, x13Var, (x13) objP3, 156);
                WeakHashMap weakHashMap = f0a.v;
                ll5 ll5VarH = l68.h(l68.j(rr5.g0(sg0.r0(ll5VarA, lp8.c(b33Var).e), 16.0f, 6.0f), 0.0f, 53.0f, 1), 53.0f);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.n0();
                } else {
                    b33Var.l(p74.W0);
                }
                nl8.B(b33Var, t.O0, el7VarA);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                if (z2) {
                    obj = obj2;
                    z83Var = z83Var2;
                    im1Var = im1Var2;
                    z4 = false;
                    i2 = 0;
                    z5 = true;
                    i3 = 458752;
                    b33Var.b0(-277256055);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-277569341);
                    hl3 hl3Var = (hl3) z42.a.getValue();
                    hl3 hl3Var2 = (hl3) z42.b.getValue();
                    String strI = un9.i(R.string.look_lyrics, b33Var);
                    i3 = 458752;
                    boolean zI5 = ((i6 & 57344) == 16384) | b33Var.i(z83Var2);
                    Object objP11 = b33Var.P();
                    if (zI5 || objP11 == obj2) {
                        objP11 = new xu(z83Var2, z, f13Var, (byte) 7);
                        b33Var.k0(objP11);
                    }
                    int i8 = i6 << 6;
                    int i9 = (i8 & 3670016) | 12582918 | (i8 & 458752);
                    obj = obj2;
                    z4 = false;
                    z5 = true;
                    z83Var = z83Var2;
                    im1Var = im1Var2;
                    a(0, hl3Var, hl3Var2, strI, ai6Var, z, null, false, null, (f13) objP11, b33Var, i9, 384);
                    b33Var = b33Var;
                    b33Var.q(false);
                    i2 = 1;
                }
                i4 = i2 + 1;
                hl3 hl3Var3 = (hl3) z42.c.getValue();
                String strI2 = un9.i(R.string.queue, b33Var);
                zI3 = (i7 != 4 ? z5 : z4) | b33Var.i(im1Var);
                objP4 = b33Var.P();
                if (!zI3 || objP4 == obj) {
                    objP4 = new j37(s47Var, im1Var);
                    b33Var.k0(objP4);
                }
                f13 f13Var2 = (f13) objP4;
                zI4 = (i7 != 4 ? z5 : z4) | b33Var.i(z83Var) | b33Var.i(im1Var);
                objP5 = b33Var.P();
                if (!zI4 || objP5 == obj) {
                    objP5 = new i56((Object) z83Var, (Object) im1Var, (Object) s47Var, (byte) 9);
                    b33Var.k0(objP5);
                }
                int i10 = (i6 << 6) & i3;
                int i11 = 14158854 | i10;
                b33 b33Var2 = b33Var;
                a(i2, hl3Var3, null, strI2, ai6Var, false, null, false, f13Var2, (f13) objP5, b33Var2, i11, 128);
                b33Var = b33Var2;
                if (fc5VarC != null || m52.F(fc5VarC)) {
                    b33Var.b0(-276103351);
                    b33Var.q(z4);
                    i5 = i4;
                } else {
                    b33Var.b0(-276363782);
                    int i12 = i2 + 2;
                    hl3 hl3Var4 = (hl3) z42.d.getValue();
                    String strI3 = un9.i(R.string.look_share, b33Var);
                    boolean zI6 = b33Var.i(z83Var) | b33Var.i(context) | b33Var.i(fc5VarC);
                    Object objP12 = b33Var.P();
                    if (zI6 || objP12 == obj) {
                        objP12 = new i56((Object) z83Var, (Object) context, (Object) fc5VarC, (byte) 10);
                        b33Var.k0(objP12);
                    }
                    a(i4, hl3Var4, null, strI3, ai6Var, false, null, false, null, (f13) objP12, b33Var, i11, 384);
                    b33Var = b33Var;
                    b33Var.q(z4);
                    i5 = i12;
                }
                if (oh6Var == null) {
                    b33Var.b0(-276057967);
                    boolean z11 = str != null ? z5 : z4;
                    hl3 hl3Var5 = (hl3) z42.e.getValue();
                    hl3 hl3Var6 = (hl3) z42.f.getValue();
                    String strI4 = un9.i(oh6Var.c, b33Var);
                    boolean zH = b33Var.h(z11) | b33Var.i(z83Var);
                    if ((i6 & 112) != 32) {
                        th6Var2 = th6Var;
                        if (!b33Var.i(th6Var2)) {
                            z7 = z4;
                        }
                        boolean zI7 = zH | z7 | b33Var.i(oh6Var) | b33Var.i(context);
                        if ((i6 & 896) == 256) {
                            bqVar2 = bqVar;
                            if (!b33Var.i(bqVar2)) {
                                z8 = z4;
                            }
                            z9 = zI7 | z8 | ((i6 & 29360128) == 8388608 ? z5 : z4);
                            objP6 = b33Var.P();
                            if (z9 || objP6 == obj) {
                                z83 z83Var3 = z83Var;
                                boolean z12 = z11;
                                z6 = z5;
                                z10 = z4;
                                yy3 yy3Var = new yy3(z12, z83Var3, th6Var2, oh6Var, context, bqVar2, h13Var);
                                z11 = z12;
                                b33Var.k0(yy3Var);
                                objP6 = yy3Var;
                            } else {
                                z10 = z4;
                                z6 = z5;
                            }
                            a(i5, hl3Var5, hl3Var6, strI4, ai6Var, z11, str, false, null, (f13) objP6, b33Var, 6 | i10, 384);
                            b33Var.q(z10);
                        } else {
                            bqVar2 = bqVar;
                        }
                        z8 = z5;
                        z9 = zI7 | z8 | ((i6 & 29360128) == 8388608 ? z5 : z4);
                        objP6 = b33Var.P();
                        if (z9) {
                            z83 z83Var32 = z83Var;
                            boolean z122 = z11;
                            z6 = z5;
                            z10 = z4;
                            yy3 yy3Var2 = new yy3(z122, z83Var32, th6Var2, oh6Var, context, bqVar2, h13Var);
                            z11 = z122;
                            b33Var.k0(yy3Var2);
                            objP6 = yy3Var2;
                            a(i5, hl3Var5, hl3Var6, strI4, ai6Var, z11, str, false, null, (f13) objP6, b33Var, 6 | i10, 384);
                            b33Var.q(z10);
                        }
                    } else {
                        th6Var2 = th6Var;
                    }
                    z7 = z5;
                    boolean zI72 = zH | z7 | b33Var.i(oh6Var) | b33Var.i(context);
                    if ((i6 & 896) == 256) {
                    }
                    z8 = z5;
                    z9 = zI72 | z8 | ((i6 & 29360128) == 8388608 ? z5 : z4);
                    objP6 = b33Var.P();
                    if (z9) {
                    }
                } else {
                    z6 = z5;
                    b33Var.b0(-275512119);
                    b33Var.q(z4);
                }
                b33Var.q(z6);
            }
            str = strY0;
            int i72 = i6 & 14;
            zI = b33Var.i(im1Var2) | (i72 != 4);
            objP = b33Var.P();
            b2 = 3;
            if (!zI) {
                objP = new a37(im1Var2, s47Var, b2);
                b33Var.k0(objP);
                gv1 gv1VarB2 = b92.b((h13) objP, b33Var);
                ll5 ll5VarF2 = l68.f(il5.b, 1.0f);
                if (i72 != 4) {
                }
                objP2 = b33Var.P();
                if (!z3) {
                    objP2 = new ve1(s47Var, null, (byte) 3);
                    b33Var.k0(objP2);
                    x13 x13Var2 = (x13) objP2;
                    zI2 = b33Var.i(im1Var2) | (i72 != 4);
                    objP3 = b33Var.P();
                    if (!zI2) {
                        objP3 = new e47(im1Var2, s47Var, null, (byte) 0);
                        b33Var.k0(objP3);
                        ll5 ll5VarA2 = b92.a(ll5VarF2, gv1VarB2, false, x13Var2, (x13) objP3, 156);
                        WeakHashMap weakHashMap2 = f0a.v;
                        ll5 ll5VarH2 = l68.h(l68.j(rr5.g0(sg0.r0(ll5VarA2, lp8.c(b33Var).e), 16.0f, 6.0f), 0.0f, 53.0f, 1), 53.0f);
                        el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var, 48);
                        int iHashCode2 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM2 = b33Var.m();
                        ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH2);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                        }
                        nl8.B(b33Var, t.O0, el7VarA2);
                        nl8.B(b33Var, t.N0, sb6VarM2);
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode2));
                        nl8.y(b33Var);
                        nl8.B(b33Var, t.M0, ll5VarB2);
                        if (z2) {
                        }
                        i4 = i2 + 1;
                        hl3 hl3Var32 = (hl3) z42.c.getValue();
                        String strI22 = un9.i(R.string.queue, b33Var);
                        zI3 = (i72 != 4 ? z5 : z4) | b33Var.i(im1Var);
                        objP4 = b33Var.P();
                        if (!zI3) {
                            objP4 = new j37(s47Var, im1Var);
                            b33Var.k0(objP4);
                            f13 f13Var22 = (f13) objP4;
                            zI4 = (i72 != 4 ? z5 : z4) | b33Var.i(z83Var) | b33Var.i(im1Var);
                            objP5 = b33Var.P();
                            if (!zI4) {
                                objP5 = new i56((Object) z83Var, (Object) im1Var, (Object) s47Var, (byte) 9);
                                b33Var.k0(objP5);
                                int i102 = (i6 << 6) & i3;
                                int i112 = 14158854 | i102;
                                b33 b33Var22 = b33Var;
                                a(i2, hl3Var32, null, strI22, ai6Var, false, null, false, f13Var22, (f13) objP5, b33Var22, i112, 128);
                                b33Var = b33Var22;
                                if (fc5VarC != null) {
                                    b33Var.b0(-276103351);
                                    b33Var.q(z4);
                                    i5 = i4;
                                    if (oh6Var == null) {
                                    }
                                    b33Var.q(z6);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yz2(s47Var, th6Var, bqVar, ai6Var, z, z2, f13Var, h13Var, i);
        }
    }

    public static final void h(final th6 th6Var, final bq bqVar, final List list, final Set set, final boolean z, final boolean z2, final String str, final gv1 gv1Var, final h13 h13Var, final f13 f13Var, final f13 f13Var2, final f13 f13Var3, final h13 h13Var2, final h13 h13Var3, final int i, lf1 lf1Var, final int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(649798147);
        int i3 = i2 | (b33Var.i(th6Var) ? 4 : 2) | (b33Var.i(bqVar) ? 32 : 16) | (b33Var.g(list) ? 256 : 128) | (b33Var.g(set) ? 2048 : 1024) | (b33Var.h(z) ? 16384 : 8192) | (b33Var.h(z2) ? 131072 : 65536) | (b33Var.g(str) ? 1048576 : 524288) | (b33Var.g(gv1Var) ? 8388608 : 4194304) | (b33Var.i(h13Var) ? 67108864 : 33554432) | (b33Var.i(f13Var) ? 536870912 : 268435456);
        int i4 = 3504 | (b33Var.i(f13Var2) ? (char) 4 : (char) 2) | (b33Var.e(i) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 9363) == 9362) ? false : true)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z3 = (i4 & 57344) == 16384;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z3 || objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            boolean z4 = (i3 & 234881024) == 67108864;
            Object objP2 = b33Var.P();
            ek1 ek1Var = null;
            if (z4 || objP2 == zh0Var) {
                objP2 = new a13(h13Var, ek1Var, (byte) 1);
                b33Var.k0(objP2);
            }
            ll5 ll5VarA = b92.a(ll5VarF, gv1Var, false, null, (x13) objP2, 188);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarA);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            o32.j((i3 >> 24) & 112, b33Var, f13Var, new ue3(t.w0), un9.i(R.string.close, b33Var));
            ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f), 20.0f, 2.0f, 10.0f, 6.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarI0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            e84 e84Var = new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new n07((byte) 4);
                b33Var.k0(objP3);
            }
            ll5 ll5VarB3 = nw7.b(e84Var, true, (h13) objP3);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarB3);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            String strI = un9.i(R.string.queue, b33Var);
            rb2 rb2Var = i89.b;
            z69.b(strI, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).n, b33Var, 0, 24960, 110586);
            z69.b(str, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, (i3 >> 18) & 14, 24960, 110586);
            b33Var.q(true);
            mj7.H(!z, null, qf2.c(rw.h0(160, 0, null, 6), 0.0f, 2), qf2.d(rw.h0(120, 0, null, 6), 0.0f, 2), null, rw.Y(533971729, new n60(z2, f13Var2, zq5Var, list, f13Var3, th6Var, h13Var2), b33Var), b33Var, 1600518);
            b33Var = b33Var;
            b33Var.q(true);
            mj7.I(z, null, qf2.c(null, 0.0f, 3).a(qf2.b(null, 15)), qf2.d(null, 0.0f, 3).a(qf2.g(null, 15)), null, rw.Y(320235509, new mu((Object) th6Var, (Object) bqVar, (Object) list, (Object) set, h13Var3, (byte) 8), b33Var), b33Var, 1600518 | ((i3 >> 9) & 112));
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(bqVar, list, set, z, z2, str, gv1Var, h13Var, f13Var, f13Var2, f13Var3, h13Var2, h13Var3, i, i2) { // from class: n37
                public final /* synthetic */ bq Y;
                public final /* synthetic */ List Z;
                public final /* synthetic */ Set h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ String k0;
                public final /* synthetic */ gv1 l0;
                public final /* synthetic */ h13 m0;
                public final /* synthetic */ f13 n0;
                public final /* synthetic */ f13 o0;
                public final /* synthetic */ f13 p0;
                public final /* synthetic */ h13 q0;
                public final /* synthetic */ h13 r0;
                public final /* synthetic */ int s0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(73);
                    o47.h(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void i(th6 th6Var, bq bqVar, s27 s27Var, f13 f13Var, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1821098259);
        byte b2 = 16;
        int i2 = i | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.i(bqVar) ? 32 : 16) | (b33Var2.i(s27Var) ? 256 : 128) | (b33Var2.i(h13Var) ? 16384 : 8192);
        if (b33Var2.S(i2 & 1, (i2 & 9363) != 9362)) {
            Context context = (Context) b33Var2.k(ch.b);
            x13 x13Var = (x13) b33Var2.k(a);
            k76 k76Var = (k76) b33Var2.k(i89.a);
            fc5 fc5Var = s27Var.b;
            b33Var = b33Var2;
            qv3.d(f13Var, null, 0.0f, false, rw.Y(1042206827, new hx4(fc5Var, k76Var, bqVar, b2), b33Var2), null, null, rw.Y(1165975870, new iw(fc5Var, f13Var, th6Var, s27Var.a == th6Var.l.h(), x13Var, context, s27Var, h13Var), b33Var2), b33Var, 12607494, 110);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(th6Var, bqVar, s27Var, f13Var, h13Var, i, (byte) 13);
        }
    }

    public static final void j(final s47 s47Var, final th6 th6Var, final bq bqVar, final ej6 ej6Var, final h13 h13Var, lf1 lf1Var, final int i) {
        b33 b33Var;
        zb7 zb7VarU;
        v13 v13Var;
        s47Var.getClass();
        th6Var.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2078861439);
        int i2 = i | (b33Var2.i(th6Var) ? 32 : 16) | (b33Var2.i(bqVar) ? 256 : 128) | (b33Var2.g(ej6Var) ? 2048 : 1024) | (b33Var2.i(h13Var) ? 16384 : 8192);
        if (b33Var2.S(i2 & 1, (i2 & 9363) != 9362)) {
            r02 r02Var = (r02) b33Var2.k(jg1.i);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            im1 im1Var = (im1) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = o98.b(new t27(s47Var, (byte) 0));
                b33Var2.k0(objP2);
            }
            pj8 pj8Var = (pj8) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = o98.b(new t27(s47Var, (byte) 1));
                b33Var2.k0(objP3);
            }
            pj8 pj8Var2 = (pj8) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = o98.b(new t27(s47Var, (byte) 3));
                b33Var2.k0(objP4);
            }
            boolean zBooleanValue = ((Boolean) ((pj8) objP4).getValue()).booleanValue();
            boolean zI = b33Var2.i(im1Var);
            Object objP5 = b33Var2.P();
            if (zI || objP5 == zh0Var) {
                objP5 = new g47(s47Var, im1Var, null);
                b33Var2.k0(objP5);
            }
            y12.n(zBooleanValue, (v13) objP5, b33Var2, 0);
            int i3 = ((i2 >> 6) & 112) | 6;
            m(s47Var, ej6Var, b33Var2, i3);
            b(s47Var, ej6Var, b33Var2, i3);
            if (!((Boolean) pj8Var.getValue()).booleanValue()) {
                zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    v13Var = new v13(s47Var, th6Var, bqVar, ej6Var, h13Var, i, b2) { // from class: i37
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ s47 Y;
                        public final /* synthetic */ th6 Z;
                        public final /* synthetic */ bq h0;
                        public final /* synthetic */ ej6 i0;
                        public final /* synthetic */ h13 j0;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(583);
                                    o47.j(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(583);
                                    o47.j(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            mp2 mp2Var = l68.c;
            boolean z = (i2 & 7168) == 2048;
            Object objP6 = b33Var2.P();
            if (z || objP6 == zh0Var) {
                objP6 = new ar(ej6Var, (byte) 9);
                b33Var2.k0(objP6);
            }
            b33Var = b33Var2;
            st3.c(yd5.C(mp2Var, (h13) objP6), null, rw.Y(-975461033, new l37(r02Var, s47Var, im1Var, ej6Var, h13Var, pj8Var2, th6Var, bqVar, (byte) 0), b33Var2), b33Var, 3072, 6);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b3 = 1;
            v13Var = new v13(s47Var, th6Var, bqVar, ej6Var, h13Var, i, b3) { // from class: i37
                public final /* synthetic */ byte X;
                public final /* synthetic */ s47 Y;
                public final /* synthetic */ th6 Z;
                public final /* synthetic */ bq h0;
                public final /* synthetic */ ej6 i0;
                public final /* synthetic */ h13 j0;

                {
                    this.X = b3;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b32 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b32) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT0 = o42.t0(583);
                            o47.j(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj, iT0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT02 = o42.t0(583);
                            o47.j(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final void k(p27 p27Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(552142465);
        int i2 = (b33Var.g(p27Var) ? 32 : 16) | i;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            rb2 rb2Var = i89.c;
            boolean z = ((ez4) b33Var.k(rb2Var)).a;
            boolean z2 = ((ez4) b33Var.k(rb2Var)).b;
            boolean z3 = p27Var != null;
            ll5 ll5VarA = pe0.a.a(il5.b, t.q0);
            li8 li8VarF0 = rw.f0(z2 ? 0.68f : 0.85f, 420.0f, null, 4);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new n07((byte) 2);
                b33Var.k0(objP);
            }
            o22 o22Var = qf2.a;
            vf2 vf2VarA = new vf2(new lf2((kn2) null, new i78(new mi0((h13) objP, (byte) 3), li8VarF0), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125)).a(qf2.c(rw.h0(160, 0, null, 6), 0.0f, 2));
            zg9 zg9VarH0 = rw.h0(160, 0, null, 6);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new n07((byte) 3);
                b33Var.k0(objP2);
            }
            mj7.G(z3, ll5VarA, vf2VarA, new zj2(new lf2((kn2) null, new i78(new mi0((h13) objP2, (byte) 4), zg9VarH0), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125)).a(qf2.d(rw.h0(140, 0, null, 6), 0.0f, 2)), null, rw.Y(785091241, new rb1(p27Var, z, k76Var, f13Var, (byte) 4), b33Var), b33Var, 199680);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(p27Var, f13Var, i, (byte) 14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0911 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0917  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x09d1  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0a15  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0a3d  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0a9a  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0a9e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0b0b  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0b15  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0b74  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0b83  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0c75  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final s27 s27Var, final th6 th6Var, final float f, final boolean z, final boolean z2, final pj8 pj8Var, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final long j, final f13 f13Var, final f13 f13Var2, final f13 f13Var3, final f13 f13Var4, final ll5 ll5Var, final ll5 ll5Var2, lf1 lf1Var, final int i) {
        ne1 ne1Var;
        ne1 ne1Var2;
        vs vsVar;
        long j2;
        il5 il5Var;
        pe0 pe0Var;
        String str;
        b33 b33Var;
        k76 k76Var;
        String str2;
        k76 k76Var2;
        ne1 ne1Var3;
        int i2;
        Object obj;
        String str3;
        um umVar;
        do3 do3Var;
        ne1 ne1Var4;
        int i3;
        int i4;
        ne1 ne1Var5;
        pe0 pe0Var2;
        b33 b33Var2;
        il5 il5Var2;
        im1 im1Var;
        fc5 fc5Var;
        nb0 nb0Var;
        float f2;
        float f3;
        k76 k76Var3;
        ne1 ne1Var6;
        final x13 x13Var;
        ll5 ll5Var3;
        int i5;
        final boolean z7;
        boolean z8;
        Context context;
        th6 th6Var2;
        s27 s27Var2;
        ne1 ne1Var7;
        int i6;
        ll5 ll5Var4;
        nb0 nb0Var2;
        vs vsVar2;
        Object obj2;
        Context context2;
        boolean z9;
        b33 b33Var3;
        do3 do3Var2;
        boolean zG;
        Object obj3;
        boolean z10;
        Object objP;
        il5 il5Var3;
        ne1 ne1Var8;
        ne1 ne1Var9;
        do3 do3Var3;
        ne1 ne1Var10;
        Object obj4;
        k76 k76Var4;
        wc5 wc5Var;
        nb0 nb0Var3;
        b33 b33Var4;
        int i7;
        String str4;
        ne1 ne1Var11;
        String str5;
        long jW;
        hg9 hg9Var;
        String str6;
        boolean zG2;
        Object objP2;
        vs vsVar3 = rw.e;
        nb0 nb0Var4 = t.n0;
        b33 b33Var5 = (b33) lf1Var;
        b33Var5.c0(-1810470554);
        int i8 = i | (b33Var5.i(s27Var) ? 4 : 2) | (b33Var5.i(th6Var) ? 32 : 16) | (b33Var5.d(f) ? 256 : 128) | (b33Var5.h(z) ? 2048 : 1024) | (b33Var5.h(z2) ? 16384 : 8192) | (b33Var5.g(pj8Var) ? 131072 : 65536) | (b33Var5.h(z3) ? 1048576 : 524288) | (b33Var5.h(z4) ? 8388608 : 4194304) | (b33Var5.h(z5) ? 67108864 : 33554432) | (b33Var5.h(z6) ? 536870912 : 268435456);
        int i9 = (b33Var5.f(j) ? (char) 4 : (char) 2) | (b33Var5.i(f13Var) ? ' ' : (char) 16) | (b33Var5.i(f13Var2) ? (char) 256 : (char) 128) | (b33Var5.i(f13Var3) ? (char) 2048 : (char) 1024) | (b33Var5.i(f13Var4) ? (char) 16384 : (char) 8192) | (b33Var5.g(ll5Var) ? (char) 0 : (char) 0) | (b33Var5.g(ll5Var2) ? (char) 0 : (char) 0);
        if (b33Var5.S(i8 & 1, ((i8 & 306783379) == 306783378 && (599187 & i9) == 599186) ? false : true)) {
            k76 k76Var5 = (k76) b33Var5.k(i89.a);
            boolean z11 = k76Var5.n;
            long j3 = k76Var5.e;
            long j4 = k76Var5.h;
            long j5 = k76Var5.f;
            final Context context3 = (Context) b33Var5.k(ch.b);
            z83 z83Var = (z83) b33Var5.k(jg1.m);
            r02 r02Var = (r02) b33Var5.k(jg1.i);
            Object objP3 = b33Var5.P();
            Object obj5 = kf1.a;
            if (objP3 == obj5) {
                objP3 = mj7.s0(b33Var5);
                b33Var5.k0(objP3);
            }
            im1 im1Var2 = (im1) objP3;
            int i10 = s27Var.a;
            fc5 fc5Var2 = s27Var.b;
            boolean z12 = i10 == th6Var.l.h();
            x13 x13Var2 = (x13) b33Var5.k(a);
            Object objP4 = b33Var5.P();
            if (objP4 == obj5) {
                objP4 = rr5.a(0.0f);
                b33Var5.k0(objP4);
            }
            um umVar2 = (um) objP4;
            Object objP5 = b33Var5.P();
            if (objP5 == obj5) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var5.k0(objP5);
            }
            zq5 zq5Var = (zq5) objP5;
            Object objP6 = b33Var5.P();
            if (objP6 == obj5) {
                objP6 = n62.N(0L);
                b33Var5.k0(objP6);
            }
            zq5 zq5Var2 = (zq5) objP6;
            boolean z13 = z12 || z2;
            vm vmVarA = w58.a(z12 ? p81.c(j4, 0.08f) : 0L, rw.h0(220, 0, null, 6), "plate", b33Var5, 432, 8);
            long j6 = z11 ? 2666130975108366336L : 1657324662872342528L;
            Object objP7 = b33Var5.P();
            if (objP7 == obj5) {
                objP7 = fo0.h(b33Var5);
            }
            aq5 aq5Var = (aq5) objP7;
            zq5 zq5VarO = w22.o(aq5Var, b33Var5, 6);
            vm vmVarB = wm.b((!((Boolean) zq5Var.getValue()).booleanValue() || z13) ? 1.0f : 1.15f, rw.f0(0.7f, 600.0f, null, 4), "pop", b33Var5, 3120, 20);
            String strI = un9.i(R.string.play_next, b33Var5);
            String strI2 = un9.i(R.string.look_queue_remove, b33Var5);
            boolean z14 = z13;
            final String strI3 = un9.i(R.string.look_queue_playing_now, b33Var5);
            ll5 ll5VarH = l68.h(l68.f(ll5Var2, 1.0f), 64.0f);
            nb0 nb0Var5 = t.j0;
            final boolean z15 = z12;
            b85 b85VarC = de0.c(nb0Var5, false);
            int iHashCode = Long.hashCode(oz.o0(b33Var5));
            ig1 ig1VarZ = b33Var5.z();
            ll5 ll5VarB = bi1.B(b33Var5, ll5VarH);
            ff1.l.getClass();
            b33Var5.e0();
            boolean zD = b33Var5.D();
            do3 do3Var4 = p74.W0;
            if (zD) {
                b33Var5.l(do3Var4);
            } else {
                b33Var5.n0();
            }
            ne1 ne1Var12 = t.O0;
            nl8.B(b33Var5, ne1Var12, b85VarC);
            ne1 ne1Var13 = t.N0;
            nl8.B(b33Var5, ne1Var13, ig1VarZ);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var14 = t.P0;
            nl8.B(b33Var5, ne1Var14, numValueOf);
            nl8.y(b33Var5);
            ne1 ne1Var15 = t.M0;
            nl8.B(b33Var5, ne1Var15, ll5VarB);
            float f4 = 0.4f * f;
            float f5 = f * 0.22f;
            String str7 = "check";
            il5 il5Var4 = il5.b;
            pe0 pe0Var3 = pe0.a;
            if (z) {
                ne1Var = ne1Var12;
                ne1Var2 = ne1Var15;
                vsVar = vsVar3;
                j2 = j4;
                il5Var = il5Var4;
                pe0Var = pe0Var3;
                str = strI2;
                b33Var = b33Var5;
                k76Var = k76Var5;
                str2 = strI;
                b33Var.b0(1383743874);
                b33Var.t();
            } else {
                b33Var5.b0(1380928144);
                final boolean z16 = ((Number) umVar2.e()).floatValue() > 0.0f;
                if (!((Boolean) zq5Var.getValue()).booleanValue() || z16) {
                    str4 = "check";
                    ne1Var11 = ne1Var14;
                    str5 = strI2;
                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        b33Var5.b0(1014381224);
                        b33Var5.t();
                        jW = p81.c(j4, z11 ? 0.24f : 0.16f);
                    } else {
                        b33Var5.b0(1014383410);
                        jW = o32.W(b33Var5);
                        b33Var5.t();
                    }
                } else {
                    str4 = "check";
                    b33Var5.b0(1014379347);
                    b33Var5.t();
                    ne1Var11 = ne1Var14;
                    str5 = strI2;
                    jW = p81.c(z11 ? -205359566290944L : -216397632241664L, 0.2f);
                }
                vm vmVarA2 = w58.a(jW, rw.h0(200, 0, null, 6), "pill", b33Var5, 432, 8);
                ll5 ll5VarE = l68.e(il5Var4);
                boolean zI = b33Var5.i(umVar2) | b33Var5.g(vmVarA2);
                Object objP8 = b33Var5.P();
                if (zI || objP8 == obj5) {
                    j2 = j4;
                    objP8 = new z66(umVar2, vmVarA2, (byte) 28);
                    b33Var5.k0(objP8);
                } else {
                    j2 = j4;
                }
                de0.a(y06.K(ll5VarE, (h13) objP8), b33Var5, 0);
                final float fS = k02.S(((Math.abs(((Number) umVar2.e()).floatValue()) / ((z14 && z16) ? f5 : f4)) - 0.25f) / 0.6f);
                if (fS > 0.0f) {
                    b33Var5.b0(1382337621);
                    ll5 ll5VarH0 = rr5.h0(pe0Var3.a(il5Var4, z16 ? t.m0 : t.o0), 28.0f, 0.0f, 2);
                    boolean zD2 = b33Var5.d(fS) | b33Var5.h(z16);
                    Object objP9 = b33Var5.P();
                    if (zD2 || objP9 == obj5) {
                        objP9 = new h13() { // from class: o37
                            @Override // defpackage.h13
                            public final Object b(Object obj6) {
                                z63 z63Var = (z63) obj6;
                                z63Var.getClass();
                                float f6 = fS;
                                z63Var.m(f6);
                                float f7 = (f6 * 0.12f) + 0.88f;
                                z63Var.q(f7);
                                z63Var.i(f7);
                                z63Var.N0(ut8.a(z16 ? 0.0f : 1.0f, 0.5f));
                                return dj9.a;
                            }
                        };
                        b33Var5.k0(objP9);
                    }
                    ll5 ll5VarC = yd5.C(ll5VarH0, (h13) objP9);
                    ka1 ka1VarA = ia1.a(vsVar3, t.w0, b33Var5, 48);
                    int iHashCode2 = Long.hashCode(oz.o0(b33Var5));
                    ig1 ig1VarZ2 = b33Var5.z();
                    ll5 ll5VarB2 = bi1.B(b33Var5, ll5VarC);
                    b33Var5.e0();
                    if (b33Var5.D()) {
                        b33Var5.l(do3Var4);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, ne1Var12, ka1VarA);
                    nl8.B(b33Var5, ne1Var13, ig1VarZ2);
                    ne1Var14 = ne1Var11;
                    fo0.t(iHashCode2, b33Var5, ne1Var14, b33Var5);
                    nl8.B(b33Var5, ne1Var15, ll5VarB2);
                    if (z16) {
                        str = str5;
                        if (z15) {
                            hl3 hl3Var = tq1.g;
                            e86 e86Var = di3.a;
                            hg9Var = new hg9(wl1.f(hl3Var, "play"), p81.a(j5), null);
                        } else {
                            if (z2) {
                                e86 e86Var2 = di3.a;
                                str7 = str4;
                                ne1Var = ne1Var12;
                                hg9Var = new hg9(wl1.f(null, str7), p81.a(j5), null);
                                str2 = strI;
                            } else {
                                ne1Var = ne1Var12;
                                str7 = str4;
                                e86 e86Var3 = di3.a;
                                str2 = strI;
                                hg9Var = new hg9(wl1.g("playlist_play", "playlist_play"), p81.a(j3), str2);
                            }
                            hl3 hl3Var2 = (hl3) hg9Var.X;
                            pe0Var = pe0Var3;
                            long j7 = ((p81) hg9Var.Y).a;
                            str6 = (String) hg9Var.Z;
                            ll5 ll5VarM = l68.m(il5Var4, 22.0f);
                            zG2 = b33Var5.g(vmVarB);
                            ne1Var2 = ne1Var15;
                            objP2 = b33Var5.P();
                            if (!zG2 || objP2 == obj5) {
                                vsVar = vsVar3;
                                objP2 = new lq(vmVarB, (byte) 18);
                                b33Var5.k0(objP2);
                            } else {
                                vsVar = vsVar3;
                            }
                            fi3.a(hl3Var2, null, yd5.C(ll5VarM, (h13) objP2), j7, b33Var5, 48, 0);
                            if (str6 == null) {
                                fo0.C(2.0f, 1908411622, b33Var5, b33Var5, il5Var4);
                                il5Var = il5Var4;
                                k76Var = k76Var5;
                                z69.b(str6, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var5.k(i89.b)).j, b33Var5, 0, 24576, 114682);
                                b33Var = b33Var5;
                                b33Var.t();
                            } else {
                                il5Var = il5Var4;
                                b33Var = b33Var5;
                                k76Var = k76Var5;
                                b33Var.b0(1908573070);
                                b33Var.t();
                            }
                            b33Var.s();
                            b33Var.t();
                        }
                    } else {
                        e86 e86Var4 = di3.a;
                        str = str5;
                        hg9Var = new hg9(wl1.f(null, "trash"), p81.a(z11 ? -205359566290944L : -216397632241664L), str);
                    }
                    ne1Var = ne1Var12;
                    str2 = strI;
                    str7 = str4;
                    hl3 hl3Var22 = (hl3) hg9Var.X;
                    pe0Var = pe0Var3;
                    long j72 = ((p81) hg9Var.Y).a;
                    str6 = (String) hg9Var.Z;
                    ll5 ll5VarM2 = l68.m(il5Var4, 22.0f);
                    zG2 = b33Var5.g(vmVarB);
                    ne1Var2 = ne1Var15;
                    objP2 = b33Var5.P();
                    if (zG2) {
                        vsVar = vsVar3;
                        objP2 = new lq(vmVarB, (byte) 18);
                        b33Var5.k0(objP2);
                        fi3.a(hl3Var22, null, yd5.C(ll5VarM2, (h13) objP2), j72, b33Var5, 48, 0);
                        if (str6 == null) {
                        }
                        b33Var.s();
                        b33Var.t();
                    }
                } else {
                    ne1Var = ne1Var12;
                    pe0Var = pe0Var3;
                    str = str5;
                    k76Var = k76Var5;
                    str2 = strI;
                    str7 = str4;
                    ne1Var14 = ne1Var11;
                    ne1Var2 = ne1Var15;
                    vsVar = vsVar3;
                    il5Var = il5Var4;
                    b33Var = b33Var5;
                    b33Var.b0(1383733954);
                    b33Var.t();
                }
                b33Var.t();
            }
            ll5 ll5VarE2 = l68.e(il5Var);
            int i11 = i8 & 1879048192;
            boolean zI2 = b33Var.i(umVar2) | (i11 == 536870912);
            Object objP10 = b33Var.P();
            if (zI2 || objP10 == obj5) {
                k76Var2 = k76Var;
                objP10 = new e60((Object) umVar2, z6, (byte) 13);
                b33Var.k0(objP10);
            } else {
                k76Var2 = k76Var;
            }
            ll5 ll5VarC2 = yd5.C(ll5VarE2, (h13) objP10);
            il5 il5Var5 = il5Var;
            boolean zG3 = (i11 == 536870912) | ((i9 & 14) == 4) | b33Var.g(vmVarA) | b33Var.g(zq5VarO) | b33Var.f(j6);
            Object objP11 = b33Var.P();
            if (zG3 || objP11 == obj5) {
                objP11 = new ek5(z6, j, j6, vmVarA, zq5VarO);
                b33Var.k0(objP11);
            }
            ll5 ll5VarA0 = eh9.a0(y06.K(ll5VarC2, (h13) objP11), aq5Var, null, false, null, null, f13Var2, f13Var, 444);
            int i12 = i8 & 234881024;
            int i13 = i8 & 7168;
            pe0 pe0Var4 = pe0Var;
            int i14 = i8 & 112;
            boolean zH = ((i8 & 29360128) == 8388608) | b33Var.h(z15) | b33Var.g(strI3) | (i12 == 67108864) | (i13 == 2048) | b33Var.h(z14) | b33Var.g(str2) | b33Var.i(context3) | (i14 == 32 || b33Var.i(th6Var)) | b33Var.i(s27Var) | b33Var.g(x13Var2) | b33Var.g(str);
            b33 b33Var6 = b33Var;
            Object objP12 = b33Var6.P();
            if (zH || objP12 == obj5) {
                ne1Var3 = ne1Var;
                i2 = i8;
                obj = obj5;
                str3 = str7;
                umVar = umVar2;
                do3Var = do3Var4;
                ne1Var4 = ne1Var14;
                i3 = i13;
                final String str8 = str2;
                i4 = i14;
                final String str9 = str;
                ne1Var5 = ne1Var13;
                pe0Var2 = pe0Var4;
                b33Var2 = b33Var6;
                il5Var2 = il5Var5;
                im1Var = im1Var2;
                fc5Var = fc5Var2;
                nb0Var = nb0Var5;
                f2 = f4;
                f3 = f5;
                k76Var3 = k76Var2;
                ne1Var6 = ne1Var2;
                x13Var = x13Var2;
                ll5Var3 = ll5VarA0;
                i5 = i12;
                z7 = z14;
                objP12 = new h13() { // from class: p37
                    @Override // defpackage.h13
                    public final Object b(Object obj6) {
                        ww7 ww7Var = (ww7) obj6;
                        ww7Var.getClass();
                        if (z15) {
                            uw7.o(ww7Var, strI3);
                        }
                        if (z5) {
                            uw7.l(ww7Var, 1);
                            uw7.p(ww7Var, qp8.b(z4));
                        } else if (!z) {
                            jk4 jk4VarI = r55.I();
                            boolean z17 = z7;
                            final Context context4 = context3;
                            final th6 th6Var3 = th6Var;
                            final s27 s27Var3 = s27Var;
                            final x13 x13Var3 = x13Var;
                            if (!z17) {
                                final byte b2 = 0;
                                jk4VarI.add(new rq1(str8, new f13() { // from class: x27
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b3 = b2;
                                        x13 x13Var4 = x13Var3;
                                        s27 s27Var4 = s27Var3;
                                        th6 th6Var4 = th6Var3;
                                        Context context5 = context4;
                                        switch (b3) {
                                            case 0:
                                                o47.t(context5, th6Var4, s27Var4, x13Var4);
                                                break;
                                            default:
                                                o47.u(context5, th6Var4, s27Var4, x13Var4);
                                                break;
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                            final byte b3 = 1;
                            jk4VarI.add(new rq1(str9, new f13() { // from class: x27
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b32 = b3;
                                    x13 x13Var4 = x13Var3;
                                    s27 s27Var4 = s27Var3;
                                    th6 th6Var4 = th6Var3;
                                    Context context5 = context4;
                                    switch (b32) {
                                        case 0:
                                            o47.t(context5, th6Var4, s27Var4, x13Var4);
                                            break;
                                        default:
                                            o47.u(context5, th6Var4, s27Var4, x13Var4);
                                            break;
                                    }
                                    return Boolean.TRUE;
                                }
                            }));
                            jk4 jk4VarA = r55.A(jk4VarI);
                            v44[] v44VarArr = uw7.a;
                            vw7 vw7Var = kw7.x;
                            v44 v44Var = uw7.a[32];
                            vw7Var.getClass();
                            ww7Var.a(vw7Var, jk4VarA);
                        }
                        return dj9.a;
                    }
                };
                z8 = z15;
                context = context3;
                th6Var2 = th6Var;
                s27Var2 = s27Var;
                b33Var2.k0(objP12);
            } else {
                ne1Var3 = ne1Var;
                x13Var = x13Var2;
                i2 = i8;
                obj = obj5;
                str3 = str7;
                umVar = umVar2;
                do3Var = do3Var4;
                ne1Var4 = ne1Var14;
                i3 = i13;
                i4 = i14;
                ne1Var5 = ne1Var13;
                pe0Var2 = pe0Var4;
                b33Var2 = b33Var6;
                il5Var2 = il5Var5;
                im1Var = im1Var2;
                fc5Var = fc5Var2;
                context = context3;
                z8 = z15;
                nb0Var = nb0Var5;
                f2 = f4;
                f3 = f5;
                k76Var3 = k76Var2;
                ne1Var6 = ne1Var2;
                s27Var2 = s27Var;
                ll5Var3 = ll5VarA0;
                i5 = i12;
                z7 = z14;
                th6Var2 = th6Var;
            }
            ll5 ll5VarB3 = nw7.b(ll5Var3, false, (h13) objP12);
            Object[] objArr = {Boolean.valueOf(z), Boolean.valueOf(z8), Boolean.valueOf(z5), Boolean.valueOf(z2)};
            int i15 = i2;
            im1 im1Var3 = im1Var;
            um umVar3 = umVar;
            float f6 = f2;
            float f7 = f3;
            boolean zG4 = (i4 == 32 || b33Var2.i(th6Var2)) | (i5 == 67108864) | b33Var2.g(r02Var) | (i3 == 2048) | ((i15 & 896) == 256) | b33Var2.g(x13Var) | b33Var2.i(context) | ((i9 & 57344) == 16384) | b33Var2.i(im1Var3) | b33Var2.i(umVar3) | b33Var2.d(f6) | b33Var2.h(z7) | b33Var2.i(z83Var) | b33Var2.i(s27Var2) | b33Var2.h(z8) | b33Var2.d(f7);
            Object objP13 = b33Var2.P();
            if (zG4) {
                ne1Var7 = ne1Var5;
                boolean z17 = z8;
                i6 = i15;
                ll5Var4 = ll5VarB3;
                nb0Var2 = nb0Var4;
                vsVar2 = vsVar;
                obj2 = obj;
                l47 l47Var = new l47(z5, zq5Var, r02Var, z, f, x13Var, context, f13Var4, im1Var3, f6, zq5Var2, umVar3, z7, z83Var, th6Var2, s27Var2, z17, f7);
                context2 = context;
                z9 = z17;
                b33Var3 = b33Var2;
                b33Var3.k0(l47Var);
                objP13 = l47Var;
                jn6 jn6Var = xt8.a;
                ll5 ll5VarJ0 = rr5.j0(ll5Var4.c(new wt8(null, null, objArr, (PointerInputEventHandler) objP13, 3)), 18.0f, 0.0f, 4.0f, 0.0f, 10);
                mb0 mb0Var = t.t0;
                us usVar = rw.c;
                el7 el7VarA = cl7.a(usVar, mb0Var, b33Var3, 48);
                int iHashCode3 = Long.hashCode(oz.o0(b33Var3));
                ig1 ig1VarZ3 = b33Var3.z();
                ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarJ0);
                b33Var3.e0();
                if (b33Var3.D()) {
                    do3Var2 = do3Var;
                    b33Var3.l(do3Var2);
                } else {
                    do3Var2 = do3Var;
                    b33Var3.n0();
                }
                ne1 ne1Var16 = ne1Var3;
                nl8.B(b33Var3, ne1Var16, el7VarA);
                ne1 ne1Var17 = ne1Var7;
                nl8.B(b33Var3, ne1Var17, ig1VarZ3);
                ne1 ne1Var18 = ne1Var4;
                fo0.t(iHashCode3, b33Var3, ne1Var18, b33Var3);
                ne1 ne1Var19 = ne1Var6;
                nl8.B(b33Var3, ne1Var19, ll5VarB4);
                fc5 fc5Var3 = fc5Var;
                wc5 wc5Var2 = fc5Var3.d;
                wc5 wc5Var3 = fc5Var3.d;
                zG = b33Var3.g(wc5Var2.n);
                Object objP14 = b33Var3.P();
                if (zG) {
                    obj3 = obj2;
                } else {
                    obj3 = obj2;
                    if (objP14 == obj3) {
                    }
                    yk3 yk3Var = (yk3) objP14;
                    il5 il5Var6 = il5Var2;
                    Context context4 = context2;
                    k76 k76Var6 = k76Var3;
                    ll5 ll5VarI = bi1.i(k76Var6.c, rr5.B(l68.m(il5Var6, 48.0f), hk7.b(8.0f)));
                    b85 b85VarC2 = de0.c(nb0Var, false);
                    int iHashCode4 = Long.hashCode(oz.o0(b33Var3));
                    ig1 ig1VarZ4 = b33Var3.z();
                    ll5 ll5VarB5 = bi1.B(b33Var3, ll5VarI);
                    b33Var3.e0();
                    if (b33Var3.D()) {
                        b33Var3.n0();
                    } else {
                        b33Var3.l(do3Var2);
                    }
                    nl8.B(b33Var3, ne1Var16, b85VarC2);
                    nl8.B(b33Var3, ne1Var17, ig1VarZ4);
                    fo0.t(iHashCode4, b33Var3, ne1Var18, b33Var3);
                    nl8.B(b33Var3, ne1Var19, ll5VarB5);
                    ll5 ll5VarE3 = l68.e(il5Var6);
                    z10 = (i6 & 3670016) != 1048576;
                    objP = b33Var3.P();
                    if (!z10 || objP == obj3) {
                        objP = new x10((byte) 15, z3);
                        b33Var3.k0(objP);
                    }
                    k02.a(yk3Var, yd5.C(ll5VarE3, (h13) objP), kj1.a, b33Var3, 1572912);
                    if (z9) {
                        il5Var3 = il5Var6;
                        ne1Var8 = ne1Var19;
                        ne1Var9 = ne1Var18;
                        do3Var3 = do3Var2;
                        ne1Var10 = ne1Var16;
                        obj4 = obj3;
                        k76Var4 = k76Var6;
                        wc5Var = wc5Var3;
                        nb0Var3 = nb0Var2;
                        b33Var3.b0(-1679162356);
                        b33Var3.t();
                    } else {
                        b33Var3.b0(-1679769708);
                        de0.a(bi1.i(p81.c(-72057594037927936L, 0.38f), l68.e(il5Var6)), b33Var3, 6);
                        nb0 nb0Var6 = nb0Var2;
                        ll5 ll5VarA = pe0Var2.a(il5Var6, nb0Var6);
                        k76Var4 = k76Var6;
                        b33 b33Var7 = b33Var3;
                        nb0Var3 = nb0Var6;
                        wc5Var = wc5Var3;
                        il5Var3 = il5Var6;
                        ne1Var8 = ne1Var19;
                        ne1Var9 = ne1Var18;
                        ne1Var10 = ne1Var16;
                        obj4 = obj3;
                        do3Var3 = do3Var2;
                        gf8.p(ll5VarA, 3.0f, 14.0f, 2.5f, -4294967296L, th6Var.e() && !po6.a() && ((Boolean) pj8Var.getValue()).booleanValue(), b33Var7, 28080, 0);
                        b33Var3 = b33Var7;
                        b33Var3.t();
                    }
                    b33Var3.s();
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    ll5 ll5VarJ02 = rr5.j0(new e84(1.0f <= Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 12.0f, 0.0f, 4.0f, 0.0f, 10);
                    ka1 ka1VarA2 = ia1.a(vsVar2, t.v0, b33Var3, 0);
                    int iHashCode5 = Long.hashCode(oz.o0(b33Var3));
                    ig1 ig1VarZ5 = b33Var3.z();
                    ll5 ll5VarB6 = bi1.B(b33Var3, ll5VarJ02);
                    b33Var3.e0();
                    if (b33Var3.D()) {
                        b33Var3.n0();
                    } else {
                        b33Var3.l(do3Var3);
                    }
                    nl8.B(b33Var3, ne1Var10, ka1VarA2);
                    nl8.B(b33Var3, ne1Var17, ig1VarZ5);
                    fo0.t(iHashCode5, b33Var3, ne1Var9, b33Var3);
                    nl8.B(b33Var3, ne1Var8, ll5VarB6);
                    String strC = m52.C(fc5Var3);
                    rb2 rb2Var = i89.b;
                    b33Var4 = b33Var3;
                    z69.b(strC, null, !z3 ? j5 : j3, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).c, b33Var4, 0, 24960, 110586);
                    el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var4, 48);
                    int iHashCode6 = Long.hashCode(oz.o0(b33Var4));
                    ig1 ig1VarZ6 = b33Var4.z();
                    il5 il5Var7 = il5Var3;
                    ll5 ll5VarB7 = bi1.B(b33Var4, il5Var7);
                    b33Var4.e0();
                    if (b33Var4.D()) {
                        b33Var4.n0();
                    } else {
                        b33Var4.l(do3Var3);
                    }
                    nl8.B(b33Var4, ne1Var10, el7VarA2);
                    nl8.B(b33Var4, ne1Var17, ig1VarZ6);
                    fo0.t(iHashCode6, b33Var4, ne1Var9, b33Var4);
                    nl8.B(b33Var4, ne1Var8, ll5VarB7);
                    String strR = m52.r(fc5Var3);
                    b89 b89Var = ((dh9) b33Var4.k(rb2Var)).e;
                    k76 k76Var7 = k76Var4;
                    long j8 = k76Var7.f;
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    ne1 ne1Var20 = ne1Var8;
                    z69.b(strR, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), j8, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var4, 0, 24960, 110584);
                    b33Var5 = b33Var4;
                    Bundle bundle = wc5Var.J;
                    i7 = bundle == null ? bundle.getInt("duration_sec") : 0;
                    if (i7 <= 0) {
                        b33Var5.b0(-201264958);
                        z69.b(" · ".concat(tt3.y0(i7 * 1000)), null, k76Var7.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var5.k(rb2Var)).e, 0L, 0L, null, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777151), b33Var5, 0, 24576, 114682);
                        b33Var5 = b33Var5;
                    } else {
                        b33Var5.b0(-201143872);
                    }
                    b33Var5.t();
                    b33Var5.s();
                    b33Var5.s();
                    if (z5) {
                        nb0 nb0Var7 = nb0Var3;
                        b33Var5.b0(1580008110);
                        ll5 ll5VarC3 = l68.c(l68.o(il5Var7, 44.0f), 1.0f);
                        Object objP15 = b33Var5.P();
                        Object obj6 = obj4;
                        if (objP15 == obj6) {
                            objP15 = fo0.h(b33Var5);
                        }
                        ll5 ll5VarY = eh9.Y(ll5VarC3, (aq5) objP15, null, false, null, new zi7(0), f13Var3, 12);
                        boolean zI3 = b33Var5.i(context4);
                        Object objP16 = b33Var5.P();
                        if (zI3 || objP16 == obj6) {
                            objP16 = new o40(context4, (byte) 4);
                            b33Var5.k0(objP16);
                        }
                        ll5 ll5VarB8 = nw7.b(ll5VarY, false, (h13) objP16);
                        b85 b85VarC3 = de0.c(nb0Var7, false);
                        int iHashCode7 = Long.hashCode(oz.o0(b33Var5));
                        ig1 ig1VarZ7 = b33Var5.z();
                        ll5 ll5VarB9 = bi1.B(b33Var5, ll5VarB8);
                        b33Var5.e0();
                        if (b33Var5.D()) {
                            b33Var5.l(do3Var3);
                        } else {
                            b33Var5.n0();
                        }
                        nl8.B(b33Var5, ne1Var10, b85VarC3);
                        nl8.B(b33Var5, ne1Var17, ig1VarZ7);
                        fo0.t(iHashCode7, b33Var5, ne1Var9, b33Var5);
                        nl8.B(b33Var5, ne1Var20, ll5VarB9);
                        hl3 hl3Var3 = tq1.f;
                        e86 e86Var5 = di3.a;
                        ne1 ne1Var21 = ne1Var9;
                        fi3.a(wl1.f(hl3Var3, "more"), null, l68.m(il5Var7, 20.0f), k76Var7.f, b33Var5, 432, 0);
                        b33Var5.s();
                        if (z) {
                            b33Var5.b0(1581062854);
                            b33Var5.t();
                        } else {
                            b33Var5.b0(1580566017);
                            ll5 ll5VarC4 = l68.c(l68.o(il5Var7, 44.0f), 1.0f).c(ll5Var);
                            boolean zI4 = b33Var5.i(context4);
                            Object objP17 = b33Var5.P();
                            if (zI4 || objP17 == obj6) {
                                objP17 = new o40(context4, (byte) 5);
                                b33Var5.k0(objP17);
                            }
                            ll5 ll5VarB10 = nw7.b(ll5VarC4, false, (h13) objP17);
                            b85 b85VarC4 = de0.c(nb0Var7, false);
                            int iHashCode8 = Long.hashCode(oz.o0(b33Var5));
                            ig1 ig1VarZ8 = b33Var5.z();
                            ll5 ll5VarB11 = bi1.B(b33Var5, ll5VarB10);
                            b33Var5.e0();
                            if (b33Var5.D()) {
                                b33Var5.l(do3Var3);
                            } else {
                                b33Var5.n0();
                            }
                            nl8.B(b33Var5, ne1Var10, b85VarC4);
                            nl8.B(b33Var5, ne1Var17, ig1VarZ8);
                            fo0.t(iHashCode8, b33Var5, ne1Var21, b33Var5);
                            nl8.B(b33Var5, ne1Var20, ll5VarB11);
                            fi3.a(di3.a("drag", new qy(null, (byte) 0)), null, l68.m(il5Var7, 22.0f), k76Var7.g, b33Var5, 432, 0);
                            b33Var5.s();
                            b33Var5.t();
                        }
                        b33Var5.t();
                    } else {
                        b33Var5.b0(1579229638);
                        ll5 ll5VarC5 = l68.c(l68.o(il5Var7, 48.0f), 1.0f);
                        nb0 nb0Var8 = nb0Var3;
                        b85 b85VarC5 = de0.c(nb0Var8, false);
                        int iHashCode9 = Long.hashCode(oz.o0(b33Var5));
                        ig1 ig1VarZ9 = b33Var5.z();
                        ll5 ll5VarB12 = bi1.B(b33Var5, ll5VarC5);
                        b33Var5.e0();
                        if (b33Var5.D()) {
                            b33Var5.l(do3Var3);
                        } else {
                            b33Var5.n0();
                        }
                        nl8.B(b33Var5, ne1Var10, b85VarC5);
                        nl8.B(b33Var5, ne1Var17, ig1VarZ9);
                        fo0.t(iHashCode9, b33Var5, ne1Var9, b33Var5);
                        nl8.B(b33Var5, ne1Var20, ll5VarB12);
                        b33 b33Var8 = b33Var5;
                        vm vmVarA3 = w58.a(z4 ? j2 : k76Var7.g, rw.h0(160, 0, null, 6), "ring", b33Var8, 432, 8);
                        b33Var5 = b33Var8;
                        ll5 ll5VarM3 = l68.m(il5Var7, 24.0f);
                        fk7 fk7Var = hk7.a;
                        ll5 ll5VarJ = bi1.j(bi1.i(z4 ? j2 : 0L, rr5.B(ll5VarM3, fk7Var)), 1.5f, ((p81) vmVarA3.getValue()).a, fk7Var);
                        b85 b85VarC6 = de0.c(nb0Var8, false);
                        int iHashCode10 = Long.hashCode(oz.o0(b33Var5));
                        ig1 ig1VarZ10 = b33Var5.z();
                        ll5 ll5VarB13 = bi1.B(b33Var5, ll5VarJ);
                        b33Var5.e0();
                        if (b33Var5.D()) {
                            b33Var5.l(do3Var3);
                        } else {
                            b33Var5.n0();
                        }
                        nl8.B(b33Var5, ne1Var10, b85VarC6);
                        nl8.B(b33Var5, ne1Var17, ig1VarZ10);
                        fo0.t(iHashCode10, b33Var5, ne1Var9, b33Var5);
                        nl8.B(b33Var5, ne1Var20, ll5VarB13);
                        if (z4) {
                            b33Var5.b0(47349120);
                            e86 e86Var6 = di3.a;
                            fi3.a(wl1.f(null, str3), null, l68.m(il5Var7, 16.0f), k76Var7.j, b33Var5, 432, 0);
                        } else {
                            b33Var5.b0(47423117);
                        }
                        b33Var5.t();
                        b33Var5.s();
                        b33Var5.s();
                        b33Var5.t();
                    }
                    b33Var5.s();
                    b33Var5.s();
                }
                vk3 vk3Var = new vk3(context2);
                vk3Var.c = wc5Var3.n;
                vk3Var.c(132);
                objP14 = vk3Var.a();
                b33Var3.k0(objP14);
                yk3 yk3Var2 = (yk3) objP14;
                il5 il5Var62 = il5Var2;
                Context context42 = context2;
                k76 k76Var62 = k76Var3;
                ll5 ll5VarI2 = bi1.i(k76Var62.c, rr5.B(l68.m(il5Var62, 48.0f), hk7.b(8.0f)));
                b85 b85VarC22 = de0.c(nb0Var, false);
                int iHashCode42 = Long.hashCode(oz.o0(b33Var3));
                ig1 ig1VarZ42 = b33Var3.z();
                ll5 ll5VarB52 = bi1.B(b33Var3, ll5VarI2);
                b33Var3.e0();
                if (b33Var3.D()) {
                }
                nl8.B(b33Var3, ne1Var16, b85VarC22);
                nl8.B(b33Var3, ne1Var17, ig1VarZ42);
                fo0.t(iHashCode42, b33Var3, ne1Var18, b33Var3);
                nl8.B(b33Var3, ne1Var19, ll5VarB52);
                ll5 ll5VarE32 = l68.e(il5Var62);
                if ((i6 & 3670016) != 1048576) {
                }
                objP = b33Var3.P();
                if (!z10) {
                    objP = new x10((byte) 15, z3);
                    b33Var3.k0(objP);
                    k02.a(yk3Var2, yd5.C(ll5VarE32, (h13) objP), kj1.a, b33Var3, 1572912);
                    if (z9) {
                    }
                    b33Var3.s();
                    if (1.0f <= 0.0d) {
                    }
                    ll5 ll5VarJ022 = rr5.j0(new e84(1.0f <= Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 12.0f, 0.0f, 4.0f, 0.0f, 10);
                    ka1 ka1VarA22 = ia1.a(vsVar2, t.v0, b33Var3, 0);
                    int iHashCode52 = Long.hashCode(oz.o0(b33Var3));
                    ig1 ig1VarZ52 = b33Var3.z();
                    ll5 ll5VarB62 = bi1.B(b33Var3, ll5VarJ022);
                    b33Var3.e0();
                    if (b33Var3.D()) {
                    }
                    nl8.B(b33Var3, ne1Var10, ka1VarA22);
                    nl8.B(b33Var3, ne1Var17, ig1VarZ52);
                    fo0.t(iHashCode52, b33Var3, ne1Var9, b33Var3);
                    nl8.B(b33Var3, ne1Var8, ll5VarB62);
                    String strC2 = m52.C(fc5Var3);
                    rb2 rb2Var2 = i89.b;
                    b33Var4 = b33Var3;
                    z69.b(strC2, null, !z3 ? j5 : j3, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var3.k(rb2Var2)).c, b33Var4, 0, 24960, 110586);
                    el7 el7VarA22 = cl7.a(usVar, mb0Var, b33Var4, 48);
                    int iHashCode62 = Long.hashCode(oz.o0(b33Var4));
                    ig1 ig1VarZ62 = b33Var4.z();
                    il5 il5Var72 = il5Var3;
                    ll5 ll5VarB72 = bi1.B(b33Var4, il5Var72);
                    b33Var4.e0();
                    if (b33Var4.D()) {
                    }
                    nl8.B(b33Var4, ne1Var10, el7VarA22);
                    nl8.B(b33Var4, ne1Var17, ig1VarZ62);
                    fo0.t(iHashCode62, b33Var4, ne1Var9, b33Var4);
                    nl8.B(b33Var4, ne1Var8, ll5VarB72);
                    String strR2 = m52.r(fc5Var3);
                    b89 b89Var2 = ((dh9) b33Var4.k(rb2Var2)).e;
                    k76 k76Var72 = k76Var4;
                    long j82 = k76Var72.f;
                    if (1.0f <= 0.0d) {
                    }
                    ne1 ne1Var202 = ne1Var8;
                    z69.b(strR2, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), j82, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var2, b33Var4, 0, 24960, 110584);
                    b33Var5 = b33Var4;
                    Bundle bundle2 = wc5Var.J;
                    if (bundle2 == null) {
                    }
                    if (i7 <= 0) {
                    }
                    b33Var5.t();
                    b33Var5.s();
                    b33Var5.s();
                    if (z5) {
                    }
                    b33Var5.s();
                    b33Var5.s();
                }
            } else {
                Object obj7 = obj;
                if (objP13 == obj7) {
                    obj = obj7;
                    ne1Var7 = ne1Var5;
                    boolean z172 = z8;
                    i6 = i15;
                    ll5Var4 = ll5VarB3;
                    nb0Var2 = nb0Var4;
                    vsVar2 = vsVar;
                    obj2 = obj;
                    l47 l47Var2 = new l47(z5, zq5Var, r02Var, z, f, x13Var, context, f13Var4, im1Var3, f6, zq5Var2, umVar3, z7, z83Var, th6Var2, s27Var2, z172, f7);
                    context2 = context;
                    z9 = z172;
                    b33Var3 = b33Var2;
                    b33Var3.k0(l47Var2);
                    objP13 = l47Var2;
                    jn6 jn6Var2 = xt8.a;
                    ll5 ll5VarJ03 = rr5.j0(ll5Var4.c(new wt8(null, null, objArr, (PointerInputEventHandler) objP13, 3)), 18.0f, 0.0f, 4.0f, 0.0f, 10);
                    mb0 mb0Var2 = t.t0;
                    us usVar2 = rw.c;
                    el7 el7VarA3 = cl7.a(usVar2, mb0Var2, b33Var3, 48);
                    int iHashCode32 = Long.hashCode(oz.o0(b33Var3));
                    ig1 ig1VarZ32 = b33Var3.z();
                    ll5 ll5VarB42 = bi1.B(b33Var3, ll5VarJ03);
                    b33Var3.e0();
                    if (b33Var3.D()) {
                    }
                    ne1 ne1Var162 = ne1Var3;
                    nl8.B(b33Var3, ne1Var162, el7VarA3);
                    ne1 ne1Var172 = ne1Var7;
                    nl8.B(b33Var3, ne1Var172, ig1VarZ32);
                    ne1 ne1Var182 = ne1Var4;
                    fo0.t(iHashCode32, b33Var3, ne1Var182, b33Var3);
                    ne1 ne1Var192 = ne1Var6;
                    nl8.B(b33Var3, ne1Var192, ll5VarB42);
                    fc5 fc5Var32 = fc5Var;
                    wc5 wc5Var22 = fc5Var32.d;
                    wc5 wc5Var32 = fc5Var32.d;
                    zG = b33Var3.g(wc5Var22.n);
                    Object objP142 = b33Var3.P();
                    if (zG) {
                    }
                    vk3 vk3Var2 = new vk3(context2);
                    vk3Var2.c = wc5Var32.n;
                    vk3Var2.c(132);
                    objP142 = vk3Var2.a();
                    b33Var3.k0(objP142);
                    yk3 yk3Var22 = (yk3) objP142;
                    il5 il5Var622 = il5Var2;
                    Context context422 = context2;
                    k76 k76Var622 = k76Var3;
                    ll5 ll5VarI22 = bi1.i(k76Var622.c, rr5.B(l68.m(il5Var622, 48.0f), hk7.b(8.0f)));
                    b85 b85VarC222 = de0.c(nb0Var, false);
                    int iHashCode422 = Long.hashCode(oz.o0(b33Var3));
                    ig1 ig1VarZ422 = b33Var3.z();
                    ll5 ll5VarB522 = bi1.B(b33Var3, ll5VarI22);
                    b33Var3.e0();
                    if (b33Var3.D()) {
                    }
                    nl8.B(b33Var3, ne1Var162, b85VarC222);
                    nl8.B(b33Var3, ne1Var172, ig1VarZ422);
                    fo0.t(iHashCode422, b33Var3, ne1Var182, b33Var3);
                    nl8.B(b33Var3, ne1Var192, ll5VarB522);
                    ll5 ll5VarE322 = l68.e(il5Var622);
                    if ((i6 & 3670016) != 1048576) {
                    }
                    objP = b33Var3.P();
                    if (!z10) {
                    }
                } else {
                    ne1Var7 = ne1Var5;
                    obj2 = obj7;
                    z9 = z8;
                    context2 = context;
                    i6 = i15;
                    b33Var3 = b33Var2;
                    ll5Var4 = ll5VarB3;
                    nb0Var2 = nb0Var4;
                    vsVar2 = vsVar;
                    jn6 jn6Var22 = xt8.a;
                    ll5 ll5VarJ032 = rr5.j0(ll5Var4.c(new wt8(null, null, objArr, (PointerInputEventHandler) objP13, 3)), 18.0f, 0.0f, 4.0f, 0.0f, 10);
                    mb0 mb0Var22 = t.t0;
                    us usVar22 = rw.c;
                    el7 el7VarA32 = cl7.a(usVar22, mb0Var22, b33Var3, 48);
                    int iHashCode322 = Long.hashCode(oz.o0(b33Var3));
                    ig1 ig1VarZ322 = b33Var3.z();
                    ll5 ll5VarB422 = bi1.B(b33Var3, ll5VarJ032);
                    b33Var3.e0();
                    if (b33Var3.D()) {
                    }
                    ne1 ne1Var1622 = ne1Var3;
                    nl8.B(b33Var3, ne1Var1622, el7VarA32);
                    ne1 ne1Var1722 = ne1Var7;
                    nl8.B(b33Var3, ne1Var1722, ig1VarZ322);
                    ne1 ne1Var1822 = ne1Var4;
                    fo0.t(iHashCode322, b33Var3, ne1Var1822, b33Var3);
                    ne1 ne1Var1922 = ne1Var6;
                    nl8.B(b33Var3, ne1Var1922, ll5VarB422);
                    fc5 fc5Var322 = fc5Var;
                    wc5 wc5Var222 = fc5Var322.d;
                    wc5 wc5Var322 = fc5Var322.d;
                    zG = b33Var3.g(wc5Var222.n);
                    Object objP1422 = b33Var3.P();
                    if (zG) {
                    }
                    vk3 vk3Var22 = new vk3(context2);
                    vk3Var22.c = wc5Var322.n;
                    vk3Var22.c(132);
                    objP1422 = vk3Var22.a();
                    b33Var3.k0(objP1422);
                    yk3 yk3Var222 = (yk3) objP1422;
                    il5 il5Var6222 = il5Var2;
                    Context context4222 = context2;
                    k76 k76Var6222 = k76Var3;
                    ll5 ll5VarI222 = bi1.i(k76Var6222.c, rr5.B(l68.m(il5Var6222, 48.0f), hk7.b(8.0f)));
                    b85 b85VarC2222 = de0.c(nb0Var, false);
                    int iHashCode4222 = Long.hashCode(oz.o0(b33Var3));
                    ig1 ig1VarZ4222 = b33Var3.z();
                    ll5 ll5VarB5222 = bi1.B(b33Var3, ll5VarI222);
                    b33Var3.e0();
                    if (b33Var3.D()) {
                    }
                    nl8.B(b33Var3, ne1Var1622, b85VarC2222);
                    nl8.B(b33Var3, ne1Var1722, ig1VarZ4222);
                    fo0.t(iHashCode4222, b33Var3, ne1Var1822, b33Var3);
                    nl8.B(b33Var3, ne1Var1922, ll5VarB5222);
                    ll5 ll5VarE3222 = l68.e(il5Var6222);
                    if ((i6 & 3670016) != 1048576) {
                    }
                    objP = b33Var3.P();
                    if (!z10) {
                    }
                }
            }
        } else {
            b33Var5.V();
        }
        zb7 zb7VarU = b33Var5.u();
        if (zb7VarU != null) {
            zb7VarU.g(new v13(th6Var, f, z, z2, pj8Var, z3, z4, z5, z6, j, f13Var, f13Var2, f13Var3, f13Var4, ll5Var, ll5Var2, i) { // from class: q37
                public final /* synthetic */ th6 Y;
                public final /* synthetic */ float Z;
                public final /* synthetic */ boolean h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ pj8 j0;
                public final /* synthetic */ boolean k0;
                public final /* synthetic */ boolean l0;
                public final /* synthetic */ boolean m0;
                public final /* synthetic */ boolean n0;
                public final /* synthetic */ long o0;
                public final /* synthetic */ f13 p0;
                public final /* synthetic */ f13 q0;
                public final /* synthetic */ f13 r0;
                public final /* synthetic */ f13 s0;
                public final /* synthetic */ ll5 t0;
                public final /* synthetic */ ll5 u0;

                @Override // defpackage.v13
                public final Object l(Object obj8, Object obj9) {
                    ((Integer) obj9).getClass();
                    int iT0 = o42.t0(65);
                    o47.l(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, (lf1) obj8, iT0);
                    return dj9.a;
                }
            });
        }
    }

    public static final void m(s47 s47Var, ej6 ej6Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-624492789);
        if ((i & 48) == 0) {
            i2 = (b33Var.g(ej6Var) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            View view = (View) b33Var.k(ch.f);
            Context context = (Context) b33Var.k(ch.b);
            boolean zG = b33Var.g(context);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = eh9.f0(context);
                b33Var.k0(objP);
            }
            Activity activity = (Activity) objP;
            boolean z = !((k76) b33Var.k(i89.a)).n;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = b33Var.i(activity) | ((i2 & 112) == 32) | b33Var.i(view) | b33Var.h(z);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                qm4 qm4Var = new qm4(activity, view, z, ej6Var, s47Var, null);
                b33Var.k0(qm4Var);
                objP2 = qm4Var;
            }
            mj7.X(s47Var, boolValueOf, (v13) objP2, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b37(s47Var, ej6Var, i, b2);
        }
    }

    public static final void n(String str, ll5 ll5Var, lf1 lf1Var, int i, int i2) {
        ll5 ll5Var2;
        int i3;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(563850355);
        int i4 = i | (b33Var2.g(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            ll5Var2 = ll5Var;
        } else {
            ll5Var2 = ll5Var;
            i3 = i4 | (b33Var2.g(ll5Var2) ? 32 : 16);
        }
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5Var3 = i5 != 0 ? il5.b : ll5Var2;
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).c, 0L, hk8.h(17), ax2.l0, null, null, null, 0L, null, 0, hk8.h(22), null, 0, 16646137);
            long j = ((k76) b33Var2.k(i89.a)).e;
            ll5 ll5VarI0 = rr5.i0(l68.f(ll5Var3, 1.0f), 20.0f, 16.0f, 20.0f, 6.0f);
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = new n07((byte) 5);
                b33Var2.k0(objP);
            }
            b33Var = b33Var2;
            z69.b(str, nw7.b(ll5VarI0, false, (h13) objP), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89VarA, b33Var, i3 & 14, 24960, 110584);
            ll5Var2 = ll5Var3;
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tb3(str, ll5Var2, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02e0 A[LOOP:1: B:85:0x02de->B:86:0x02e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02fe  */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(th6 th6Var, bq bqVar, List list, Set set, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        byte b2;
        boolean z;
        zh0 zh0Var;
        ?? r14;
        Object objP;
        zq5 zq5Var;
        int size;
        int i2;
        Object objP2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1452235826);
        int i3 = i | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.i(bqVar) ? 32 : 16) | (b33Var2.g(list) ? 256 : 128) | (b33Var2.g(set) ? 2048 : 1024) | (b33Var2.i(h13Var) ? 16384 : 8192);
        if (b33Var2.S(i3 & 1, (i3 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            Context context = (Context) b33Var2.k(ch.b);
            Object objP3 = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (objP3 == zh0Var2) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 6.0f, 0.0f, 10.0f, 6.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarJ0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            hl3 hl3Var = tq1.e;
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(hl3Var, "close");
            String strI = un9.i(R.string.close, b33Var2);
            int i4 = i3 & 57344;
            boolean z3 = i4 == 16384;
            Object objP4 = b33Var2.P();
            if (z3 || objP4 == zh0Var2) {
                objP4 = new ep1(h13Var, (byte) 15);
                b33Var2.k0(objP4);
            }
            o32.k(hl3VarF, strI, null, 0.0f, false, null, (f13) objP4, b33Var2, 0, 60);
            String string = context.getString(R.string.look_selected_n, Integer.valueOf(set.size()));
            string.getClass();
            zh0 zh0Var3 = zh0Var2;
            z69.b(string, rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).c, b33Var2, 0, 0, 131064);
            hl3 hl3VarF2 = wl1.f(null, "trash");
            String strI2 = un9.i(R.string.look_queue_remove, b33Var2);
            boolean z4 = !set.isEmpty();
            boolean z5 = ((i3 & 14) == 4 || b33Var2.i(th6Var)) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | (i4 == 16384);
            Object objP5 = b33Var2.P();
            if (z5) {
                b2 = 4;
                z = true;
                zh0Var = zh0Var3;
                r14 = 0;
                ii6 ii6Var = new ii6(list, (Object) set, (Object) h13Var, (Object) th6Var, (byte) 7);
                b33Var2.k0(ii6Var);
                objP5 = ii6Var;
                o32.k(hl3VarF2, strI2, null, 0.0f, z4, null, (f13) objP5, b33Var2, 0, 44);
                b85 b85VarC = de0.c(t.j0, r14);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, il5Var);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                hl3 hl3VarA = di3.a("more_horiz", new qy(null, r14));
                String strI3 = un9.i(R.string.look_more, b33Var2);
                objP = b33Var2.P();
                if (objP == zh0Var) {
                    zq5Var = zq5Var2;
                    objP = new f37(zq5Var, (byte) 3);
                    b33Var2.k0(objP);
                } else {
                    zq5Var = zq5Var2;
                }
                o32.k(hl3VarA, strI3, null, 0.0f, false, null, (f13) objP, b33Var2, 1572864, 60);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (set.contains(Integer.valueOf(((s27) obj).a))) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                size = arrayList.size();
                for (i2 = r14; i2 < size; i2++) {
                    arrayList2.add(((s27) arrayList.get(i2)).b);
                }
                boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                objP2 = b33Var2.P();
                if (objP2 == zh0Var) {
                    objP2 = new f37(zq5Var, b2);
                    b33Var2.k0(objP2);
                }
                qv3.e(zBooleanValue, (f13) objP2, 0.0f, rw.Y(-20075945, new l37(set, list, h13Var, arrayList2, th6Var, context, bqVar, zq5Var), b33Var2), b33Var2, 3120);
                b33Var = b33Var2;
                b33Var.q(z);
                b33Var.q(z);
            } else if (objP5 == zh0Var3) {
                zh0Var3 = zh0Var3;
                b2 = 4;
                z = true;
                zh0Var = zh0Var3;
                r14 = 0;
                ii6 ii6Var2 = new ii6(list, (Object) set, (Object) h13Var, (Object) th6Var, (byte) 7);
                b33Var2.k0(ii6Var2);
                objP5 = ii6Var2;
                o32.k(hl3VarF2, strI2, null, 0.0f, z4, null, (f13) objP5, b33Var2, 0, 44);
                b85 b85VarC2 = de0.c(t.j0, r14);
                int iHashCode22 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM22 = b33Var2.m();
                ll5 ll5VarB22 = bi1.B(b33Var2, il5Var);
                b33Var2.e0();
                if (b33Var2.T) {
                }
                nl8.B(b33Var2, ne1Var, b85VarC2);
                nl8.B(b33Var2, ne1Var2, sb6VarM22);
                fo0.t(iHashCode22, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB22);
                hl3 hl3VarA2 = di3.a("more_horiz", new qy(null, r14));
                String strI32 = un9.i(R.string.look_more, b33Var2);
                objP = b33Var2.P();
                if (objP == zh0Var) {
                }
                o32.k(hl3VarA2, strI32, null, 0.0f, false, null, (f13) objP, b33Var2, 1572864, 60);
                ArrayList arrayList3 = new ArrayList();
                while (r1.hasNext()) {
                }
                ArrayList arrayList22 = new ArrayList(j81.r0(arrayList3, 10));
                size = arrayList3.size();
                while (i2 < size) {
                }
                boolean zBooleanValue2 = ((Boolean) zq5Var.getValue()).booleanValue();
                objP2 = b33Var2.P();
                if (objP2 == zh0Var) {
                }
                qv3.e(zBooleanValue2, (f13) objP2, 0.0f, rw.Y(-20075945, new l37(set, list, h13Var, arrayList22, th6Var, context, bqVar, zq5Var), b33Var2), b33Var2, 3120);
                b33Var = b33Var2;
                b33Var.q(z);
                b33Var.q(z);
            } else {
                zh0Var = zh0Var3;
                z = true;
                b2 = 4;
                r14 = 0;
                o32.k(hl3VarF2, strI2, null, 0.0f, z4, null, (f13) objP5, b33Var2, 0, 44);
                b85 b85VarC22 = de0.c(t.j0, r14);
                int iHashCode222 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM222 = b33Var2.m();
                ll5 ll5VarB222 = bi1.B(b33Var2, il5Var);
                b33Var2.e0();
                if (b33Var2.T) {
                }
                nl8.B(b33Var2, ne1Var, b85VarC22);
                nl8.B(b33Var2, ne1Var2, sb6VarM222);
                fo0.t(iHashCode222, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB222);
                hl3 hl3VarA22 = di3.a("more_horiz", new qy(null, r14));
                String strI322 = un9.i(R.string.look_more, b33Var2);
                objP = b33Var2.P();
                if (objP == zh0Var) {
                }
                o32.k(hl3VarA22, strI322, null, 0.0f, false, null, (f13) objP, b33Var2, 1572864, 60);
                ArrayList arrayList32 = new ArrayList();
                while (r1.hasNext()) {
                }
                ArrayList arrayList222 = new ArrayList(j81.r0(arrayList32, 10));
                size = arrayList32.size();
                while (i2 < size) {
                }
                boolean zBooleanValue22 = ((Boolean) zq5Var.getValue()).booleanValue();
                objP2 = b33Var2.P();
                if (objP2 == zh0Var) {
                }
                qv3.e(zBooleanValue22, (f13) objP2, 0.0f, rw.Y(-20075945, new l37(set, list, h13Var, arrayList222, th6Var, context, bqVar, zq5Var), b33Var2), b33Var2, 3120);
                b33Var = b33Var2;
                b33Var.q(z);
                b33Var.q(z);
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(th6Var, bqVar, list, set, h13Var, i, (byte) 14);
        }
    }

    public static final void p(zq5 zq5Var, boolean z) {
        zq5Var.setValue(Boolean.valueOf(z));
    }

    public static final void q(fc5 fc5Var, f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(238905415);
        int i2 = i | (b33Var.i(fc5Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128) | (b33Var.i(f13Var3) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarH = l68.h(l68.f(il5Var, 1.0f), 64.0f);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new yi6((byte) 25);
                b33Var.k0(objP);
            }
            ll5 ll5VarJ0 = rr5.j0(eh9.b0(ll5VarH, f13Var3, (f13) objP), 18.0f, 0.0f, 4.0f, 0.0f, 10);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            k02.a(fc5Var.d.n, bi1.h(rr5.B(l68.m(il5Var, 48.0f), hk7.b(8.0f)), k76Var.c, oz.z), kj1.a, b33Var, 1572912);
            ll5 ll5VarH0 = rr5.h0(new e84(1.0f, true), 12.0f, 0.0f, 2);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String strC = m52.C(fc5Var);
            rb2 rb2Var = i89.b;
            z69.b(strC, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, 0, 24960, 110586);
            z69.b(m52.r(fc5Var), null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 0, 24960, 110586);
            b33Var = b33Var;
            b33Var.q(true);
            ah.f(f13Var, null, false, null, null, null, rw.Y(-1015466423, new up4(k76Var, (byte) 3), b33Var), b33Var, ((i2 >> 3) & 14) | 1572864, 62);
            ah.f(f13Var2, null, false, null, null, null, rw.Y(-77006272, new up4(k76Var, (byte) 4), b33Var), b33Var, ((i2 >> 6) & 14) | 1572864, 62);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((byte) 8, i, (Object) fc5Var, (Object) f13Var, (Object) f13Var2, (Object) f13Var3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object r(fk1 fk1Var) {
        n47 n47Var;
        if (fk1Var instanceof n47) {
            n47Var = (n47) fk1Var;
            int i = n47Var.i0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n47Var.i0 = i - Integer.MIN_VALUE;
            } else {
                n47Var = new n47(fk1Var);
            }
        }
        Object obj = n47Var.h0;
        int i2 = n47Var.i0;
        if (i2 == 0) {
            x32.R(obj);
            n47Var.i0 = 1;
            dt0 dt0Var = new dt0(1, a52.N(n47Var));
            dt0Var.q();
            MessageQueue messageQueueMyQueue = Looper.myQueue();
            messageQueueMyQueue.getClass();
            k25 k25Var = new k25(dt0Var, (byte) 2);
            messageQueueMyQueue.addIdleHandler(k25Var);
            dt0Var.s(new yf4(messageQueueMyQueue, k25Var, (byte) 28));
            Object objO = dt0Var.o();
            jm1 jm1Var = jm1.X;
            if (objO == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    public static final void s(n92 n92Var, rm1 rm1Var, long j, boolean z, float f) {
        if (f <= 0.0f) {
            return;
        }
        ti tiVar = rm1Var.a;
        Bitmap bitmap = tiVar.a;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        if (width > 0.0f && height > 0.0f && Float.intBitsToFloat((int) (n92Var.b() >> 32)) > 0.0f && Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) > 0.0f) {
            float fMax = Math.max(Float.intBitsToFloat((int) (n92Var.b() >> 32)) / width, Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / height);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32)) / fMax;
            if (fIntBitsToFloat > width) {
                fIntBitsToFloat = width;
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / fMax;
            if (fIntBitsToFloat2 > height) {
                fIntBitsToFloat2 = height;
            }
            long jM0 = (k75.m0((height - fIntBitsToFloat2) / 2.0f) & 4294967295L) | (k75.m0((width - fIntBitsToFloat) / 2.0f) << 32);
            int iM0 = k75.m0(fIntBitsToFloat);
            if (iM0 < 1) {
                iM0 = 1;
            }
            n92.v0(n92Var, tiVar, jM0, ((k75.m0(fIntBitsToFloat2) >= 1 ? r10 : 1) & 4294967295L) | (iM0 << 32), 0L, (k75.m0(Float.intBitsToFloat((int) (n92Var.b() >> 32))) << 32) | (k75.m0(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) & 4294967295L), f, null, 1, 448);
        }
        float fA = v62.A(rm1Var.b, 0.0f, 1.0f);
        n92.I0(n92Var, j, 0L, 0L, (z ? (fA * 0.11f) + 0.86f : wl1.b(1.0f, fA, 0.1f, 0.85f)) * f, null, 0, 118);
    }

    public static final void t(Context context, final th6 th6Var, s27 s27Var, x13 x13Var) {
        f13 f13Var;
        int iH = th6Var.l.h();
        int i = s27Var.a;
        if (i == iH) {
            return;
        }
        List list = (List) th6Var.o.getValue();
        final int iIndexOf = list.indexOf(Integer.valueOf(i));
        final int iIndexOf2 = list.indexOf(Integer.valueOf(th6Var.l.h()));
        Bundle bundle = new Bundle();
        bundle.putInt("index", i);
        th6.r(th6Var, "auvalys.PLAY_NEXT_FROM_QUEUE", bundle, null, 4);
        if (iIndexOf < 0 || iIndexOf2 < 0) {
            f13Var = null;
        } else {
            if (iIndexOf >= iIndexOf2) {
                iIndexOf2++;
            }
            f13Var = new f13() { // from class: nf6
                @Override // defpackage.f13
                public final Object a() {
                    int i2 = iIndexOf;
                    int i3 = iIndexOf2;
                    if (i2 != i3) {
                        th6Var.f(i3, i2);
                    }
                    return dj9.a;
                }
            };
        }
        if (f13Var != null) {
            String string = context.getString(R.string.look_queue_moved_next);
            string.getClass();
            x13Var.d(string, context.getString(R.string.look_undo), f13Var);
        } else {
            String string2 = context.getString(R.string.look_queue_moved_next);
            string2.getClass();
            x13Var.d(string2, null, null);
        }
    }

    public static final void u(Context context, th6 th6Var, s27 s27Var, x13 x13Var) {
        int i = s27Var.a;
        fc5 fc5Var = s27Var.b;
        b86 b86Var = th6Var.l;
        b86 b86Var2 = th6Var.l;
        gr grVar = null;
        if (i == b86Var.h()) {
            int iH = b86Var2.h();
            y95 y95VarB = th6Var.b();
            if (y95VarB != null) {
                if (y95VarB.f0()) {
                    y95VarB.c0();
                } else if (y95VarB.J()) {
                    y95VarB.B();
                }
                th6Var.p(iH);
                grVar = new gr(th6Var, (byte) 17);
            }
        } else {
            int i2 = s27Var.a;
            fc5Var.getClass();
            if (i2 != b86Var2.h()) {
                th6Var.p(i2);
                grVar = new gr(th6Var, (byte) 16);
            }
        }
        if (grVar == null) {
            return;
        }
        String string = context.getString(R.string.core_queue_removed_title, m52.C(fc5Var));
        string.getClass();
        x13Var.d(string, context.getString(R.string.look_undo), grVar);
    }

    public static final void v(Window window, View view, boolean z, ej6 ej6Var) {
        boolean z2 = ((Number) ej6Var.b.e()).floatValue() >= 0.999f;
        tc7 tc7Var = new tc7(view);
        int i = Build.VERSION.SDK_INT;
        c0a e0aVar = i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0);
        if (z2) {
            z = z && !((Boolean) ej6Var.t.getValue()).booleanValue();
        }
        e0aVar.q(z);
    }
}
