package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b33 implements lf1 {
    public int A;
    public boolean B;
    public int C;
    public boolean D;
    public final a33 E;
    public final ArrayList F;
    public boolean G;
    public n78 H;
    public o78 I;
    public r78 J;
    public boolean K;
    public sb6 L;
    public ov0 M;
    public final mf1 N;
    public w23 O;
    public qq2 P;
    public t38 Q;
    public final dg1 R;
    public final zl1 S;
    public boolean T;
    public long U;
    public c33 V;
    public final pi9 a;
    public final ag1 b;
    public final o78 c;
    public final wq5 d;
    public final ov0 e;
    public final ov0 f;
    public final n85 g;
    public final fg1 h;
    public e33 j;
    public int k;
    public int l;
    public int m;
    public int[] o;
    public wp5 p;
    public boolean q;
    public boolean r;
    public yp5 v;
    public boolean w;
    public boolean y;
    public final ArrayList i = new ArrayList();
    public final hs3 n = new hs3();
    public final ArrayList s = new ArrayList();
    public final hs3 t = new hs3();
    public sb6 u = sb6.h0;
    public final hs3 x = new hs3();
    public int z = -1;

    public b33(pi9 pi9Var, ag1 ag1Var, o78 o78Var, wq5 wq5Var, ov0 ov0Var, ov0 ov0Var2, n85 n85Var, fg1 fg1Var) {
        this.a = pi9Var;
        this.b = ag1Var;
        this.c = o78Var;
        this.d = wq5Var;
        this.e = ov0Var;
        this.f = ov0Var2;
        this.g = n85Var;
        this.h = fg1Var;
        this.D = ag1Var.f() || ag1Var.d();
        this.E = new a33(this, (byte) 0);
        this.F = new ArrayList();
        n78 n78VarE = o78Var.e();
        n78VarE.c();
        this.H = n78VarE;
        o78 o78Var2 = new o78();
        if (ag1Var.f()) {
            o78Var2.b();
        }
        if (ag1Var.d()) {
            o78Var2.o0 = new yp5();
        }
        this.I = o78Var2;
        r78 r78VarF = o78Var2.f();
        r78VarF.e(true);
        this.J = r78VarF;
        this.N = new mf1(this, ov0Var);
        n78 n78VarE2 = this.I.e();
        try {
            w23 w23VarA = n78VarE2.a(0);
            n78VarE2.c();
            this.O = w23VarA;
            this.P = new qq2();
            this.R = new dg1(this);
            zl1 zl1VarJ = ag1Var.j();
            zl1 zl1VarC = C();
            this.S = zl1VarJ.f0(zl1VarC == null ? de2.X : zl1VarC);
        } catch (Throwable th) {
            n78VarE2.c();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int R(b33 b33Var, int i, boolean z, int i2) {
        int i3;
        long[] jArr;
        Object[] objArr;
        int i4;
        long[] jArr2;
        Object[] objArr2;
        int i5;
        int i6;
        n78 n78Var = b33Var.H;
        mf1 mf1Var = b33Var.N;
        boolean zJ = n78Var.j(i);
        int[] iArr = n78Var.b;
        int i7 = 0;
        if (zJ) {
            int i8 = n78Var.i(i);
            Object objP = n78Var.p(i, iArr);
            if (i8 == 206 && tt3.o0(objP, pf1.e)) {
                Object objH = n78Var.h(i, 0);
                he7 he7Var = objH instanceof he7 ? (he7) objH : null;
                Object objA = he7Var != null ? he7Var.a() : null;
                y23 y23Var = objA instanceof y23 ? (y23) objA : null;
                if (y23Var != null) {
                    uq5 uq5Var = y23Var.X.e;
                    Object[] objArr3 = uq5Var.b;
                    long[] jArr3 = uq5Var.a;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i9 = 0;
                        while (true) {
                            long j = jArr3[i9];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i10 = 8;
                                int i11 = 8 - ((~(i9 - length)) >>> 31);
                                int i12 = i7;
                                while (i12 < i11) {
                                    if ((255 & j) < 128) {
                                        b33 b33Var2 = (b33) objArr3[(i9 << 3) + i12];
                                        mf1 mf1Var2 = b33Var2.N;
                                        fg1 fg1Var = b33Var2.h;
                                        i5 = i10;
                                        o78 o78Var = b33Var2.c;
                                        if (o78Var.Y <= 0 || (o78Var.X[1] & 67108864) == 0) {
                                            jArr2 = jArr3;
                                            objArr2 = objArr3;
                                            i6 = 0;
                                        } else {
                                            synchronized (fg1Var.h0) {
                                                fg1Var.p();
                                                jArr2 = jArr3;
                                                tq5 tq5Var = fg1Var.r0;
                                                objArr2 = objArr3;
                                                fg1Var.r0 = q42.q();
                                                try {
                                                    fg1Var.z0.h0(tq5Var);
                                                } finally {
                                                }
                                            }
                                            ov0 ov0Var = new ov0();
                                            b33Var2.M = ov0Var;
                                            n78 n78VarE = o78Var.e();
                                            try {
                                                b33Var2.H = n78VarE;
                                                ov0 ov0Var2 = mf1Var2.b;
                                                try {
                                                    mf1Var2.b = ov0Var;
                                                    b33Var2.Q(0);
                                                    mf1Var2.b();
                                                    if (mf1Var2.c) {
                                                        mf1Var2.b.w.Y(z16.d);
                                                        if (mf1Var2.c) {
                                                            i6 = 0;
                                                            mf1Var2.d(false);
                                                            mf1Var2.d(false);
                                                            mf1Var2.b.w.Y(j16.d);
                                                            mf1Var2.c = false;
                                                        } else {
                                                            i6 = 0;
                                                        }
                                                    }
                                                } finally {
                                                }
                                            } finally {
                                                n78VarE.c();
                                            }
                                        }
                                        b33Var.b.r(fg1Var);
                                    } else {
                                        jArr2 = jArr3;
                                        objArr2 = objArr3;
                                        i5 = i10;
                                        i6 = i7;
                                    }
                                    j >>= i5;
                                    i12++;
                                    objArr3 = objArr2;
                                    i7 = i6;
                                    jArr3 = jArr2;
                                    i10 = i5;
                                }
                                jArr = jArr3;
                                objArr = objArr3;
                                int i13 = i10;
                                i4 = i7;
                                if (i11 != i13) {
                                    break;
                                }
                            } else {
                                jArr = jArr3;
                                objArr = objArr3;
                                i4 = i7;
                            }
                            if (i9 == length) {
                                break;
                            }
                            i9++;
                            objArr3 = objArr;
                            i7 = i4;
                            jArr3 = jArr;
                        }
                    }
                }
                return n78Var.o(i);
            }
            i3 = 1;
            if (!n78Var.l(i)) {
                return n78Var.o(i);
            }
        } else {
            i3 = 1;
            if (n78Var.d(i)) {
                int i14 = iArr[(i * 5) + 3] + i;
                int iR = 0;
                for (int i15 = i + 1; i15 < i14; i15 += iArr[(i15 * 5) + 3]) {
                    boolean zL = n78Var.l(i15);
                    if (zL) {
                        mf1Var.c();
                        Object objN = n78Var.n(i15);
                        mf1Var.c();
                        mf1Var.h.add(objN);
                    }
                    iR += R(b33Var, i15, zL || z, zL ? 0 : i2 + iR);
                    if (zL) {
                        mf1Var.c();
                        mf1Var.a();
                    }
                }
                if (!n78Var.l(i)) {
                    return iR;
                }
            } else if (!n78Var.l(i)) {
                return n78Var.o(i);
            }
        }
        return i3;
    }

    public final zb7 A() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.F;
        if (n62.M(arrayList)) {
            return (zb7) arrayList.get(arrayList.size() - 1);
        }
        return null;
    }

    public final boolean B() {
        if (!E() || this.w) {
            return true;
        }
        zb7 zb7VarA = A();
        return (zb7VarA == null || (zb7VarA.b & 4) == 0) ? false : true;
    }

    public final dg1 C() {
        if (this.b.k()) {
            return this.R;
        }
        return null;
    }

    public final boolean D() {
        return this.T;
    }

    public final boolean E() {
        zb7 zb7VarA;
        return (this.T || this.y || this.w || (zb7VarA = A()) == null || (zb7VarA.b & 8) != 0) ? false : true;
    }

    public final void F(ArrayList arrayList) {
        b33 b33Var = this;
        ov0 ov0Var = b33Var.f;
        mf1 mf1Var = b33Var.N;
        ov0 ov0Var2 = mf1Var.b;
        try {
            mf1Var.b = ov0Var;
            ov0Var.w.Y(x16.d);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                g76 g76Var = (g76) arrayList.get(i);
                pn5 pn5Var = (pn5) g76Var.X;
                pn5Var.getClass();
                w23 w23VarP = o32.p(null);
                o78 o78VarA = q78.a(null);
                int iA = o78VarA.a(w23VarP);
                rs3 rs3Var = new rs3();
                mf1Var.b();
                h26 h26Var = mf1Var.b.w;
                h26Var.Y(g16.d);
                t32.L(h26Var, 0, rs3Var, 1, w23VarP);
                if (o78VarA == b33Var.I) {
                    if (!b33Var.J.w) {
                        pf1.a("Check failed");
                    }
                    b33Var.x();
                }
                n78 n78VarE = o78VarA.e();
                try {
                    n78VarE.r(iA);
                    mf1Var.f = iA;
                    ov0 ov0Var3 = new ov0();
                    b33Var.K(null, null, null, ge2.X, new eb(b33Var, ov0Var3, n78VarE, pn5Var));
                    ov0 ov0Var4 = mf1Var.b;
                    ov0Var4.getClass();
                    if (!ov0Var3.w.X()) {
                        h26 h26Var2 = ov0Var4.w;
                        h26Var2.Y(c16.d);
                        t32.L(h26Var2, 0, ov0Var3, 1, rs3Var);
                    }
                    n78VarE.c();
                    mf1Var.b.w.Y(z16.d);
                    i++;
                    b33Var = this;
                } catch (Throwable th) {
                    n78VarE.c();
                    throw th;
                }
            }
            mf1Var.b();
            mf1Var.b.w.Y(k16.d);
            mf1Var.f = 0;
            mf1Var.b = ov0Var2;
        } catch (Throwable th2) {
            mf1Var.b = ov0Var2;
            throw th2;
        }
    }

    public final void G(sb6 sb6Var, Object obj) {
        Z(126665345, null);
        H();
        l0(obj);
        long j = this.U;
        try {
            this.U = 126665345L;
            if (this.T) {
                r78.y(this.J);
            }
            boolean z = (this.T || tt3.o0(this.H.f(), sb6Var)) ? false : true;
            if (z) {
                N(sb6Var);
            }
            W(202, 0, pf1.c, sb6Var);
            this.L = null;
            boolean z2 = this.w;
            this.w = z;
            n62.L(this, new ce1(-59194059, true, new w0(obj, (byte) 12)));
            this.w = z2;
        } finally {
        }
    }

    public final Object H() {
        boolean z = this.T;
        zh0 zh0Var = kf1.a;
        if (!z) {
            Object objM = this.H.m();
            if (!this.y || (objM instanceof uh7)) {
                return objM;
            }
        } else if (this.r) {
            pf1.a("A call to createNode(), emitNode() or useNode() expected");
            return zh0Var;
        }
        return zh0Var;
    }

    public final List I() {
        ag1 ag1Var = this.b;
        zf1 zf1VarH = ag1Var.h();
        fg1 fg1Var = zf1VarH != null ? (fg1) zf1VarH : null;
        if (fg1Var != null) {
            o78 o78Var = fg1Var.j0;
            n78 n78VarE = q78.a(o78Var).e();
            try {
                Integer numJ = l80.J(n78VarE, ag1Var, 0, n78VarE.c);
                if (numJ != null) {
                    n78VarE = q78.a(o78Var).e();
                    try {
                        ArrayList arrayListN0 = l80.n0(n78VarE, numJ.intValue(), 0);
                        n78VarE.c();
                        return i81.b1(arrayListN0, fg1Var.z0.I());
                    } finally {
                    }
                }
            } finally {
            }
        }
        return ge2.X;
    }

    public final int J(int i) {
        int iQ = this.H.q(i) + 1;
        int i2 = 0;
        while (iQ < i) {
            if (!this.H.k(iQ)) {
                i2++;
            }
            iQ += this.H.b[(iQ * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:20:0x003c, B:22:0x0044, B:24:0x004a, B:25:0x004e, B:26:0x004f, B:28:0x0055, B:21:0x0040), top: B:33:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K(fg1 fg1Var, fg1 fg1Var2, Integer num, List list, f13 f13Var) {
        Object objA;
        boolean z = this.G;
        int i = this.k;
        try {
            this.G = true;
            this.k = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                g76 g76Var = (g76) list.get(i2);
                zb7 zb7Var = (zb7) g76Var.X;
                Object obj = g76Var.Y;
                if (obj != null) {
                    g0(zb7Var, obj);
                } else {
                    g0(zb7Var, null);
                }
            }
            if (fg1Var == null) {
                objA = f13Var.a();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (fg1Var2 == null || fg1Var2 == fg1Var || iIntValue < 0) {
                    objA = f13Var.a();
                } else {
                    fg1Var.v0 = fg1Var2;
                    fg1Var.w0 = iIntValue;
                    try {
                        objA = f13Var.a();
                        fg1Var.v0 = null;
                        fg1Var.w0 = 0;
                    } catch (Throwable th) {
                        fg1Var.v0 = null;
                        fg1Var.w0 = 0;
                        throw th;
                    }
                }
                if (objA == null) {
                }
            }
            this.G = z;
            this.k = i;
            return objA;
        } catch (Throwable th2) {
            this.G = z;
            this.k = i;
            throw th2;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0135  */
    /* JADX WARN: Type inference failed for: r6v3, types: [tq5] */
    /* JADX WARN: Type inference failed for: r8v9, types: [n98] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L() {
        eu3 eu3Var;
        int i;
        boolean z;
        zb7 zb7Var;
        int i2;
        int i3;
        boolean z2;
        int i4;
        long j;
        ArrayList arrayList;
        long j2;
        hq5 hq5Var;
        ArrayList arrayList2;
        int iX;
        long jRotateLeft;
        int iHashCode;
        Object objB;
        boolean z3 = this.G;
        boolean z4 = true;
        this.G = true;
        n78 n78Var = this.H;
        int i5 = n78Var.i;
        int i6 = (i5 * 5) + 3;
        int i7 = n78Var.b[i6] + i5;
        int i8 = this.k;
        long j3 = this.U;
        int i9 = this.l;
        int i10 = this.m;
        int i11 = n78Var.g;
        ArrayList arrayList3 = this.s;
        int iX2 = s55.x(i11, arrayList3);
        if (iX2 < 0) {
            iX2 = -(iX2 + 1);
        }
        if (iX2 < arrayList3.size()) {
            eu3Var = (eu3) arrayList3.get(iX2);
            if (eu3Var.b >= i7) {
                eu3Var = null;
            }
        }
        boolean z5 = false;
        int i12 = i5;
        while (eu3Var != null) {
            boolean z6 = z4;
            zb7 zb7Var2 = eu3Var.a;
            int i13 = eu3Var.b;
            int iX3 = s55.x(i13, arrayList3);
            if (iX3 >= 0) {
            }
            Object obj = eu3Var.c;
            s57 s57Var = s57.J0;
            int i14 = i6;
            if (obj == null) {
                zb7Var2.getClass();
            } else {
                int i15 = 8;
                ?? r6 = zb7Var2.g;
                if (r6 != null) {
                    i = i8;
                    if (obj instanceof j12) {
                        j12 j12Var = (j12) obj;
                        ?? r8 = j12Var.Z;
                        if (r8 != 0) {
                            s57Var = r8;
                        }
                        z2 = !s57Var.e(j12Var.i().f, r6.g(j12Var));
                        z = z3;
                        zb7Var = zb7Var2;
                        i2 = i9;
                        i3 = i10;
                    } else if (obj instanceof uq5) {
                        uq5 uq5Var = (uq5) obj;
                        if (uq5Var.h()) {
                            Object[] objArr = uq5Var.b;
                            long[] jArr = uq5Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                i2 = i9;
                                i3 = i10;
                                int i16 = 0;
                                while (true) {
                                    long j4 = jArr[i16];
                                    z = z3;
                                    zb7Var = zb7Var2;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                                        int i18 = 0;
                                        while (i18 < i17) {
                                            if ((j4 & 255) < 128) {
                                                i4 = i18;
                                                Object obj2 = objArr[(i16 << 3) + i18];
                                                j = j4;
                                                if (!(obj2 instanceof j12)) {
                                                    break;
                                                }
                                                j12 j12Var2 = (j12) obj2;
                                                n98 n98Var = j12Var2.Z;
                                                if (n98Var == null) {
                                                    n98Var = s57Var;
                                                }
                                                if (!n98Var.e(j12Var2.i().f, r6.g(j12Var2))) {
                                                    break;
                                                }
                                            } else {
                                                i4 = i18;
                                                j = j4;
                                            }
                                            j4 = j >> i15;
                                            i18 = i4 + 1;
                                        }
                                        if (i17 != i15) {
                                            break;
                                        }
                                        if (i16 == length) {
                                            break;
                                        }
                                        i16++;
                                        z3 = z;
                                        zb7Var2 = zb7Var;
                                        i15 = 8;
                                    }
                                }
                            } else {
                                z = z3;
                                zb7Var = zb7Var2;
                                i2 = i9;
                                i3 = i10;
                            }
                            z2 = false;
                        }
                    } else {
                        z = z3;
                        zb7Var = zb7Var2;
                    }
                    if (z2) {
                        this.H.r(i13);
                        int i19 = this.H.g;
                        O(i12, i19, i5);
                        int iQ = this.H.q(i19);
                        while (iQ != i5 && !this.H.l(iQ)) {
                            iQ = this.H.q(iQ);
                        }
                        int iM0 = this.H.l(iQ) ? 0 : i;
                        if (iQ != i19) {
                            int iM02 = (m0(iQ) - this.H.o(i19)) + iM0;
                            while (iM0 < iM02 && iQ != i13) {
                                iQ++;
                                while (iQ < i13) {
                                    n78 n78Var2 = this.H;
                                    int i20 = n78Var2.b[(iQ * 5) + 3] + iQ;
                                    if (i13 >= i20) {
                                        iM0 += n78Var2.l(iQ) ? z6 ? 1 : 0 : m0(iQ);
                                        iQ = i20;
                                    }
                                }
                                break;
                            }
                        }
                        this.k = iM0;
                        this.m = J(i19);
                        int iQ2 = this.H.q(i19);
                        long jRotateLeft2 = 0;
                        int i21 = 3;
                        int i22 = 0;
                        while (iQ2 >= 0) {
                            if (iQ2 == i5) {
                                jRotateLeft = Long.rotateLeft(j3, i22);
                            } else {
                                n78 n78Var3 = this.H;
                                boolean zK = n78Var3.k(iQ2);
                                int[] iArr = n78Var3.b;
                                if (zK) {
                                    Object objP = n78Var3.p(iQ2, iArr);
                                    iHashCode = objP != null ? objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode() : 0;
                                } else {
                                    int i23 = n78Var3.i(iQ2);
                                    iHashCode = (i23 != 207 || (objB = n78Var3.b(iQ2, iArr)) == null || objB.equals(kf1.a)) ? i23 : objB.hashCode();
                                }
                                if (iHashCode == 126665345) {
                                    jRotateLeft = Long.rotateLeft(iHashCode, i22);
                                } else {
                                    jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iHashCode, i21)) ^ Long.rotateLeft(this.H.k(iQ2) ? 0 : J(iQ2), i22);
                                    i21 = (i21 + 6) % 64;
                                    i22 = (i22 + 6) % 64;
                                    iQ2 = this.H.q(iQ2);
                                }
                            }
                            jRotateLeft2 ^= jRotateLeft;
                            break;
                        }
                        this.U = jRotateLeft2;
                        this.L = null;
                        v13 v13Var = zb7Var.d;
                        if (v13Var == null) {
                            qi0.p("Invalid restart scope");
                            return;
                        }
                        v13Var.l(this, Integer.valueOf(z6 ? 1 : 0));
                        this.L = null;
                        n78 n78Var4 = this.H;
                        int i24 = n78Var4.b[i14] + i5;
                        int i25 = n78Var4.g;
                        if (i25 < i5 || i25 > i24) {
                            pf1.a("Index " + i5 + " is not a parent of " + i25);
                        }
                        n78Var4.i = i5;
                        n78Var4.h = i24;
                        n78Var4.l = 0;
                        n78Var4.m = 0;
                        i12 = i19;
                        j2 = j3;
                        z5 = z6 ? 1 : 0;
                    } else {
                        zb7 zb7Var3 = zb7Var;
                        ArrayList arrayList4 = this.F;
                        arrayList4.add(zb7Var3);
                        this.g.A();
                        fg1 fg1Var = zb7Var3.a;
                        if (fg1Var == null || (hq5Var = zb7Var3.f) == null) {
                            arrayList = arrayList4;
                            j2 = j3;
                        } else {
                            zb7Var3.e(z6);
                            try {
                                Object[] objArr2 = hq5Var.b;
                                int[] iArr2 = hq5Var.c;
                                long[] jArr2 = hq5Var.a;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i26 = 0;
                                    while (true) {
                                        long j5 = jArr2[i26];
                                        j2 = j3;
                                        long[] jArr3 = jArr2;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i27 = 8 - ((~(i26 - length2)) >>> 31);
                                            int i28 = 0;
                                            while (i28 < i27) {
                                                if ((j5 & 255) < 128) {
                                                    int i29 = (i26 << 3) + i28;
                                                    arrayList2 = arrayList4;
                                                    Object obj3 = objArr2[i29];
                                                    int i30 = iArr2[i29];
                                                    fg1Var.y(obj3);
                                                } else {
                                                    arrayList2 = arrayList4;
                                                }
                                                j5 >>= 8;
                                                i28++;
                                                arrayList4 = arrayList2;
                                            }
                                            arrayList = arrayList4;
                                            if (i27 != 8) {
                                                break;
                                            }
                                        } else {
                                            arrayList = arrayList4;
                                        }
                                        if (i26 == length2) {
                                            break;
                                        }
                                        i26++;
                                        jArr2 = jArr3;
                                        j3 = j2;
                                        arrayList4 = arrayList;
                                    }
                                } else {
                                    arrayList = arrayList4;
                                    j2 = j3;
                                }
                                zb7Var3.e(false);
                            } catch (Throwable th) {
                                zb7Var3.e(false);
                                throw th;
                            }
                        }
                        n62.Q(arrayList);
                    }
                    iX = s55.x(this.H.g, arrayList3);
                    if (iX < 0) {
                        iX = -(iX + 1);
                    }
                    if (iX < arrayList3.size()) {
                        eu3 eu3Var2 = (eu3) arrayList3.get(iX);
                        eu3Var = eu3Var2.b < i7 ? eu3Var2 : null;
                    }
                    i6 = i14;
                    i8 = i;
                    i9 = i2;
                    i10 = i3;
                    z3 = z;
                    j3 = j2;
                    z4 = true;
                }
                i2 = i9;
                i3 = i10;
                z2 = z6 ? 1 : 0;
                if (z2) {
                }
                iX = s55.x(this.H.g, arrayList3);
                if (iX < 0) {
                }
                if (iX < arrayList3.size()) {
                }
                i6 = i14;
                i8 = i;
                i9 = i2;
                i10 = i3;
                z3 = z;
                j3 = j2;
                z4 = true;
            }
            z = z3;
            zb7Var = zb7Var2;
            i = i8;
            i2 = i9;
            i3 = i10;
            z2 = z6 ? 1 : 0;
            if (z2) {
            }
            iX = s55.x(this.H.g, arrayList3);
            if (iX < 0) {
            }
            if (iX < arrayList3.size()) {
            }
            i6 = i14;
            i8 = i;
            i9 = i2;
            i10 = i3;
            z3 = z;
            j3 = j2;
            z4 = true;
        }
        boolean z7 = z3;
        int i31 = i8;
        long j6 = j3;
        int i32 = i9;
        int i33 = i10;
        if (z5) {
            O(i12, i5, i5);
            this.H.t();
            int iM03 = m0(i5);
            this.k = i31 + iM03;
            this.l = i32 + iM03;
            this.m = i33;
        } else {
            U();
        }
        this.U = j6;
        this.G = z7;
    }

    public final void M() {
        int i;
        Q(this.H.g);
        mf1 mf1Var = this.N;
        mf1Var.d(false);
        hs3 hs3Var = mf1Var.d;
        b33 b33Var = mf1Var.a;
        n78 n78Var = b33Var.H;
        if (n78Var.c > 0 && hs3Var.a(-2) != (i = n78Var.i)) {
            if (!mf1Var.c && mf1Var.e) {
                mf1Var.d(false);
                mf1Var.b.w.Y(n16.d);
                mf1Var.c = true;
            }
            if (i > 0) {
                w23 w23VarA = n78Var.a(i);
                hs3Var.c(i);
                mf1Var.d(false);
                h26 h26Var = mf1Var.b.w;
                h26Var.Y(m16.d);
                t32.K(h26Var, 0, w23VarA);
                mf1Var.c = true;
            }
        }
        mf1Var.b.w.Y(v16.d);
        int i2 = mf1Var.f;
        n78 n78Var2 = b33Var.H;
        mf1Var.f = n78Var2.b[(n78Var2.g * 5) + 3] + i2;
    }

    public final void N(sb6 sb6Var) {
        yp5 yp5Var = this.v;
        if (yp5Var == null) {
            yp5Var = new yp5();
            this.v = yp5Var;
        }
        yp5Var.i(this.H.g, sb6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(int i, int i2, int i3) {
        n78 n78Var = this.H;
        if (i != i2) {
            if (i != i3 && i2 != i3) {
                if (n78Var.q(i) == i2) {
                    i3 = i2;
                } else if (n78Var.q(i2) == i) {
                    i3 = i;
                } else if (n78Var.q(i) == n78Var.q(i2)) {
                    i3 = n78Var.q(i);
                } else {
                    int iQ = i;
                    int i4 = 0;
                    while (iQ > 0 && iQ != i3) {
                        iQ = n78Var.q(iQ);
                        i4++;
                    }
                    int iQ2 = i2;
                    int i5 = 0;
                    while (iQ2 > 0 && iQ2 != i3) {
                        iQ2 = n78Var.q(iQ2);
                        i5++;
                    }
                    int i6 = i4 - i5;
                    int iQ3 = i;
                    for (int i7 = 0; i7 < i6; i7++) {
                        iQ3 = n78Var.q(iQ3);
                    }
                    int i8 = i5 - i4;
                    int iQ4 = i2;
                    for (int i9 = 0; i9 < i8; i9++) {
                        iQ4 = n78Var.q(iQ4);
                    }
                    i3 = iQ3;
                    for (int iQ5 = iQ4; i3 != iQ5; iQ5 = n78Var.q(iQ5)) {
                        i3 = n78Var.q(i3);
                    }
                }
            }
        }
        while (i > 0 && i != i3) {
            if (n78Var.l(i)) {
                this.N.a();
            }
            i = n78Var.q(i);
        }
        p(i2, i3);
    }

    public final Object P() {
        boolean z = this.T;
        zh0 zh0Var = kf1.a;
        if (!z) {
            Object objM = this.H.m();
            if (!this.y || (objM instanceof uh7)) {
                return objM instanceof he7 ? ((he7) objM).a() : objM;
            }
        } else if (this.r) {
            pf1.a("A call to createNode(), emitNode() or useNode() expected");
            return zh0Var;
        }
        return zh0Var;
    }

    public final void Q(int i) {
        boolean zL = this.H.l(i);
        mf1 mf1Var = this.N;
        if (zL) {
            mf1Var.c();
            Object objN = this.H.n(i);
            mf1Var.c();
            mf1Var.h.add(objN);
        }
        R(this, i, zL, 0);
        mf1Var.c();
        if (zL) {
            mf1Var.a();
        }
    }

    public final boolean S(int i, boolean z) {
        zb7 zb7VarA;
        if ((i & 1) == 0 && (this.T || this.y)) {
            t38 t38Var = this.Q;
            if (t38Var == null || (zb7VarA = A()) == null || !t38Var.d() || (zb7VarA.b & 512) != 0) {
                return true;
            }
            zb7VarA.f();
            boolean z2 = this.y;
            int i2 = zb7VarA.b;
            zb7VarA.b = (z2 ? i2 | 128 : i2 & (-129)) | 256;
            h26 h26Var = this.N.b.w;
            h26Var.Y(u16.d);
            t32.K(h26Var, 0, zb7VarA);
            this.b.q(zb7VarA);
            return false;
        }
        if (!z && E()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T() {
        long jRotateLeft;
        if (this.s.isEmpty()) {
            this.l = this.H.s() + this.l;
            return;
        }
        n78 n78Var = this.H;
        int iG = n78Var.g();
        int[] iArr = n78Var.b;
        int i = n78Var.g;
        Object objP = i < n78Var.h ? n78Var.p(i, iArr) : null;
        Object objF = n78Var.f();
        int i2 = this.m;
        zh0 zh0Var = kf1.a;
        if (objP != null) {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode()), 3);
        } else {
            if (objF != null && iG == 207 && !objF.equals(zh0Var)) {
                this.U = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ objF.hashCode(), 3) ^ i2;
                a0(null, (iArr[(n78Var.g * 5) + 1] & 1073741824) != 0);
                L();
                n78Var.e();
                if (objP == null) {
                    if (objP instanceof Enum) {
                        this.U = Long.rotateRight(Long.rotateRight(this.U, 3) ^ ((Enum) objP).ordinal(), 3);
                        return;
                    } else {
                        this.U = Long.rotateRight(Long.rotateRight(this.U, 3) ^ objP.hashCode(), 3);
                        return;
                    }
                }
                if (objF == null || iG != 207 || objF.equals(zh0Var)) {
                    this.U = Long.rotateRight(iG ^ Long.rotateRight(this.U ^ i2, 3), 3);
                    return;
                } else {
                    this.U = Long.rotateRight(Long.rotateRight(this.U ^ i2, 3) ^ objF.hashCode(), 3);
                    return;
                }
            }
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ iG, 3) ^ i2;
        }
        this.U = jRotateLeft;
        a0(null, (iArr[(n78Var.g * 5) + 1] & 1073741824) != 0);
        L();
        n78Var.e();
        if (objP == null) {
        }
    }

    public final void U() {
        n78 n78Var = this.H;
        int i = n78Var.i;
        this.l = i >= 0 ? n78Var.b[(i * 5) + 1] & 67108863 : 0;
        n78Var.t();
    }

    public final void V() {
        if (this.l != 0) {
            pf1.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.T) {
            return;
        }
        zb7 zb7VarA = A();
        if (zb7VarA != null) {
            int i = zb7VarA.b;
            if ((i & 128) == 0) {
                zb7VarA.b = i | 16;
            }
        }
        if (this.s.isEmpty()) {
            U();
        } else {
            L();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(int i, int i2, Object obj, Object obj2) {
        long jRotateLeft;
        boolean z;
        e33 e33Var;
        int i3;
        int i4;
        Object[] objArr;
        Object[] objArr2;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        Object obj3 = obj;
        if (this.r) {
            pf1.a("A call to createNode(), emitNode() or useNode() expected");
        }
        int i9 = this.m;
        Object obj4 = kf1.a;
        if (obj3 != null) {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ (obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj3.hashCode()), 3);
        } else {
            if (obj2 != null && i == 207 && !obj2.equals(obj4)) {
                this.U = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ obj2.hashCode(), 3) ^ i9;
                if (obj3 != null || (i == 201 && obj3.equals(pf1.b))) {
                    this.m++;
                }
                boolean z3 = i2 == 0;
                if (!this.T) {
                    this.H.k++;
                    r78 r78Var = this.J;
                    int i10 = r78Var.t;
                    if (z3) {
                        r78Var.P(i, obj4, true, obj4);
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = obj4;
                        }
                        r78Var.P(i, obj3, false, obj2);
                    } else {
                        if (obj3 == null) {
                            obj3 = obj4;
                        }
                        r78Var.P(i, obj3, false, obj4);
                    }
                    e33 e33Var2 = this.j;
                    if (e33Var2 != null) {
                        int i11 = (-2) - i10;
                        c54 c54Var = new c54(-1, i, i11, -1);
                        e33Var2.e.i(i11, new m73(-1, this.k - e33Var2.b, 0));
                        e33Var2.d.add(c54Var);
                    }
                    w(z3, null);
                    return;
                }
                boolean z4 = i2 == 1 && this.y;
                if (this.j == null) {
                    int iG = this.H.g();
                    if (!z4 && iG == i) {
                        n78 n78Var = this.H;
                        int i12 = n78Var.g;
                        if (tt3.o0(obj3, i12 < n78Var.h ? n78Var.p(i12, n78Var.b) : null)) {
                            a0(obj2, z3);
                            z = z4;
                        }
                    }
                    n78 n78Var2 = this.H;
                    int[] iArr = n78Var2.b;
                    ArrayList arrayList = new ArrayList();
                    if (n78Var2.k <= 0) {
                        int i13 = n78Var2.g;
                        while (i13 < n78Var2.h) {
                            int i14 = i13 * 5;
                            int i15 = iArr[i14];
                            Object objP = n78Var2.p(i13, iArr);
                            int i16 = iArr[i14 + 1];
                            if ((i16 & 1073741824) != 0) {
                                z2 = z4;
                                i8 = 1;
                            } else {
                                z2 = z4;
                                i8 = i16 & 67108863;
                            }
                            arrayList.add(new c54(objP, i15, i13, i8));
                            i13 += iArr[i14 + 3];
                            z4 = z2;
                        }
                    }
                    z = z4;
                    this.j = new e33(this.k, arrayList);
                } else {
                    z = z4;
                }
                e33 e33Var3 = this.j;
                if (e33Var3 != null) {
                    ArrayList arrayList2 = e33Var3.d;
                    yp5 yp5Var = e33Var3.e;
                    int i17 = e33Var3.b;
                    Object q24Var = obj3 != null ? new q24(Integer.valueOf(i), obj3) : Integer.valueOf(i);
                    tq5 tq5Var = ((yo5) e33Var3.f.getValue()).a;
                    Object objG = tq5Var.g(q24Var);
                    if (objG == null) {
                        objG = null;
                    } else if (objG instanceof lq5) {
                        lq5 lq5Var = (lq5) objG;
                        Object objL = lq5Var.l(0);
                        if (lq5Var.i()) {
                            tq5Var.k(q24Var);
                        }
                        if (lq5Var.b == 1) {
                            tq5Var.m(q24Var, lq5Var.f());
                        }
                        objG = objL;
                    } else {
                        tq5Var.k(q24Var);
                    }
                    c54 c54Var2 = (c54) objG;
                    if (z || c54Var2 == null) {
                        this.H.k++;
                        this.T = true;
                        this.L = null;
                        if (this.J.w) {
                            r78 r78VarF = this.I.f();
                            this.J = r78VarF;
                            r78VarF.L();
                            this.K = false;
                            this.L = null;
                        }
                        this.J.d();
                        r78 r78Var2 = this.J;
                        int i18 = r78Var2.t;
                        if (z3) {
                            r78Var2.P(i, obj4, true, obj4);
                            i3 = 0;
                        } else if (obj2 != null) {
                            if (obj != null) {
                                obj4 = obj;
                            }
                            i3 = 0;
                            r78Var2.P(i, obj4, false, obj2);
                        } else {
                            i3 = 0;
                            r78Var2.P(i, obj == null ? obj4 : obj, false, obj4);
                        }
                        this.O = this.J.b(i18);
                        int i19 = (-2) - i18;
                        c54 c54Var3 = new c54(-1, i, i19, -1);
                        yp5Var.i(i19, new m73(-1, this.k - i17, i3));
                        arrayList2.add(c54Var3);
                        e33Var = new e33(z3 ? i3 : this.k, new ArrayList());
                    } else {
                        int i20 = c54Var2.c;
                        arrayList2.add(c54Var2);
                        m73 m73Var = (m73) yp5Var.b(i20);
                        this.k = (m73Var != null ? m73Var.b : -1) + i17;
                        m73 m73Var2 = (m73) yp5Var.b(i20);
                        int i21 = m73Var2 != null ? m73Var2.a : -1;
                        int i22 = e33Var3.c;
                        int i23 = i21 - i22;
                        int i24 = 8;
                        if (i21 > i22) {
                            Object[] objArr3 = yp5Var.c;
                            long[] jArr = yp5Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i25 = 0;
                                while (true) {
                                    long j = jArr[i25];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i26 = 8 - ((~(i25 - length)) >>> 31);
                                        int i27 = 0;
                                        while (i27 < i26) {
                                            if ((j & 255) < 128) {
                                                i7 = i24;
                                                m73 m73Var3 = (m73) objArr3[(i25 << 3) + i27];
                                                i6 = i23;
                                                int i28 = m73Var3.a;
                                                if (i28 == i21) {
                                                    m73Var3.a = i22;
                                                } else if (i22 <= i28 && i28 < i21) {
                                                    m73Var3.a = i28 + 1;
                                                }
                                            } else {
                                                i6 = i23;
                                                i7 = i24;
                                            }
                                            j >>= i7;
                                            i27++;
                                            i23 = i6;
                                            i24 = i7;
                                        }
                                        i4 = i23;
                                        if (i26 != i24) {
                                            break;
                                        }
                                    } else {
                                        i4 = i23;
                                    }
                                    if (i25 == length) {
                                        break;
                                    }
                                    i25++;
                                    i23 = i4;
                                    i24 = 8;
                                }
                            } else {
                                i4 = i23;
                            }
                        } else {
                            i4 = i23;
                            if (i22 > i21) {
                                Object[] objArr4 = yp5Var.c;
                                long[] jArr2 = yp5Var.a;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i29 = 0;
                                    while (true) {
                                        long j2 = jArr2[i29];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i30 = 8 - ((~(i29 - length2)) >>> 31);
                                            int i31 = 0;
                                            while (i31 < i30) {
                                                if ((j2 & 255) >= 128) {
                                                    objArr2 = objArr4;
                                                } else {
                                                    m73 m73Var4 = (m73) objArr4[(i29 << 3) + i31];
                                                    int i32 = m73Var4.a;
                                                    if (i32 == i21) {
                                                        m73Var4.a = i22;
                                                        objArr2 = objArr4;
                                                    } else {
                                                        objArr2 = objArr4;
                                                        if (i21 + 1 <= i32 && i32 < i22) {
                                                            m73Var4.a = i32 - 1;
                                                        }
                                                    }
                                                }
                                                j2 >>= 8;
                                                i31++;
                                                objArr4 = objArr2;
                                            }
                                            objArr = objArr4;
                                            if (i30 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr4;
                                        }
                                        if (i29 == length2) {
                                            break;
                                        }
                                        i29++;
                                        objArr4 = objArr;
                                    }
                                }
                            }
                        }
                        mf1 mf1Var = this.N;
                        int i33 = mf1Var.f;
                        b33 b33Var = mf1Var.a;
                        mf1Var.f = (i20 - b33Var.H.g) + i33;
                        this.H.r(i20);
                        if (i4 > 0) {
                            mf1Var.d(false);
                            hs3 hs3Var = mf1Var.d;
                            n78 n78Var3 = b33Var.H;
                            if (n78Var3.c > 0 && hs3Var.a(-2) != (i5 = n78Var3.i)) {
                                if (!mf1Var.c && mf1Var.e) {
                                    mf1Var.d(false);
                                    mf1Var.b.w.Y(n16.d);
                                    mf1Var.c = true;
                                }
                                if (i5 > 0) {
                                    w23 w23VarA = n78Var3.a(i5);
                                    hs3Var.c(i5);
                                    mf1Var.d(false);
                                    h26 h26Var = mf1Var.b.w;
                                    h26Var.Y(m16.d);
                                    t32.K(h26Var, 0, w23VarA);
                                    mf1Var.c = true;
                                }
                            }
                            h26 h26Var2 = mf1Var.b.w;
                            h26Var2.Y(r16.d);
                            h26Var2.h[h26Var2.i - h26Var2.f[h26Var2.g - 1].b] = i4;
                        }
                        a0(obj2, z3);
                        e33Var = null;
                    }
                } else {
                    e33Var = null;
                }
                w(z3, e33Var);
                return;
            }
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ i, 3) ^ i9;
        }
        this.U = jRotateLeft;
        if (obj3 != null) {
            this.m++;
        }
        if (i2 == 0) {
        }
        if (!this.T) {
        }
    }

    public final void X() {
        W(-127, 0, null, null);
    }

    public final void Y(int i, v06 v06Var) {
        W(i, 0, v06Var, null);
    }

    public final void Z(int i, Object obj) {
        W(i, 0, obj, null);
    }

    public final void a() {
        if (this.B) {
            this.B = false;
            this.b.c();
        }
        j();
        this.i.clear();
        this.n.b = 0;
        this.t.b = 0;
        this.x.b = 0;
        this.v = null;
        qq2 qq2Var = this.P;
        qq2Var.g.V();
        qq2Var.f.V();
        this.U = 0L;
        this.A = 0;
        this.r = false;
        this.T = false;
        this.y = false;
        this.G = false;
        this.z = -1;
        n78 n78Var = this.H;
        if (!n78Var.f) {
            n78Var.c();
        }
        if (this.J.w) {
            return;
        }
        x();
    }

    public final void a0(Object obj, boolean z) {
        if (z) {
            n78 n78Var = this.H;
            if (n78Var.k <= 0) {
                if ((n78Var.b[(n78Var.g * 5) + 1] & 1073741824) == 0) {
                    qt6.a("Expected a node group");
                }
                n78Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.H.f() != obj) {
            mf1 mf1Var = this.N;
            mf1Var.getClass();
            mf1Var.d(false);
            h26 h26Var = mf1Var.b.w;
            h26Var.Y(c26.d);
            t32.K(h26Var, 0, obj);
        }
        this.H.u();
    }

    public final void b(v13 v13Var, Object obj) {
        if (this.T) {
            h26 h26Var = this.P.f;
            h26Var.Y(d26.d);
            t32.K(h26Var, 0, obj);
            eh9.U(2, v13Var);
            t32.K(h26Var, 1, v13Var);
            return;
        }
        mf1 mf1Var = this.N;
        mf1Var.b();
        h26 h26Var2 = mf1Var.b.w;
        h26Var2.Y(d26.d);
        eh9.U(2, v13Var);
        t32.L(h26Var2, 0, obj, 1, v13Var);
    }

    public final void b0(int i) {
        int i2;
        int i3;
        if (this.j != null) {
            W(i, 0, null, null);
            return;
        }
        if (this.r) {
            pf1.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.U = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ i, 3) ^ this.m;
        this.m++;
        n78 n78Var = this.H;
        boolean z = this.T;
        zh0 zh0Var = kf1.a;
        if (z) {
            n78Var.k++;
            this.J.P(i, zh0Var, false, zh0Var);
            w(false, null);
            return;
        }
        if (n78Var.g() == i && ((i3 = n78Var.g) >= n78Var.h || (n78Var.b[(i3 * 5) + 1] & 536870912) == 0)) {
            n78Var.u();
            w(false, null);
            return;
        }
        if (n78Var.k <= 0 && (i2 = n78Var.g) != n78Var.h) {
            int i4 = this.k;
            M();
            this.N.e(i4, n78Var.s());
            s55.L(i2, n78Var.g, this.s);
        }
        n78Var.k++;
        this.T = true;
        this.L = null;
        if (this.J.w) {
            r78 r78VarF = this.I.f();
            this.J = r78VarF;
            r78VarF.L();
            this.K = false;
            this.L = null;
        }
        r78 r78Var = this.J;
        r78Var.d();
        int i5 = r78Var.t;
        r78Var.P(i, zh0Var, false, zh0Var);
        this.O = r78Var.b(i5);
        w(false, null);
    }

    public final boolean c(double d) {
        Object objH = H();
        if ((objH instanceof Double) && d == ((Number) objH).doubleValue()) {
            return false;
        }
        l0(Double.valueOf(d));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lf1 c0(int i) {
        zb7 zb7Var;
        boolean z;
        b0(i);
        boolean z2 = this.T;
        n85 n85Var = this.g;
        ArrayList arrayList = this.F;
        fg1 fg1Var = this.h;
        if (z2) {
            zb7 zb7Var2 = new zb7(fg1Var);
            arrayList.add(zb7Var2);
            l0(zb7Var2);
            zb7Var2.e = this.C;
            zb7Var2.b &= -17;
            n85Var.A();
            return this;
        }
        int i2 = this.H.i;
        ArrayList arrayList2 = this.s;
        int iX = s55.x(i2, arrayList2);
        eu3 eu3Var = iX >= 0 ? (eu3) arrayList2.remove(iX) : null;
        Object objM = this.H.m();
        if (tt3.o0(objM, kf1.a)) {
            zb7Var = new zb7(fg1Var);
            l0(zb7Var);
        } else {
            objM.getClass();
            zb7Var = (zb7) objM;
        }
        if (eu3Var == null) {
            int i3 = zb7Var.b;
            boolean z3 = (i3 & 64) != 0;
            if (z3) {
                zb7Var.b = i3 & (-65);
            }
            z = z3;
        }
        int i4 = zb7Var.b;
        zb7Var.b = z ? i4 | 8 : i4 & (-9);
        arrayList.add(zb7Var);
        zb7Var.e = this.C;
        zb7Var.b &= -17;
        n85Var.A();
        int i5 = zb7Var.b;
        if ((i5 & 256) != 0) {
            zb7Var.b = (i5 & (-257)) | 512;
            h26 h26Var = this.N.b.w;
            h26Var.Y(a26.d);
            t32.K(h26Var, 0, zb7Var);
            if (!this.y) {
                int i6 = zb7Var.b;
                if ((i6 & 128) != 0) {
                    this.y = true;
                    this.z = this.H.i;
                    zb7Var.b = i6 | 1024;
                }
            }
        }
        return this;
    }

    public final boolean d(float f) {
        Object objH = H();
        if ((objH instanceof Float) && f == ((Number) objH).floatValue()) {
            return false;
        }
        l0(Float.valueOf(f));
        return true;
    }

    public final void d0(Object obj) {
        if (!this.T && this.H.g() == 207 && !tt3.o0(this.H.f(), obj) && this.z < 0) {
            this.z = this.H.g;
            this.y = true;
        }
        W(207, 0, null, obj);
    }

    public final boolean e(int i) {
        Object objH = H();
        if ((objH instanceof Integer) && i == ((Number) objH).intValue()) {
            return false;
        }
        l0(Integer.valueOf(i));
        return true;
    }

    public final void e0() {
        W(125, 2, null, null);
        this.r = true;
    }

    public final boolean f(long j) {
        Object objH = H();
        if ((objH instanceof Long) && j == ((Number) objH).longValue()) {
            return false;
        }
        l0(Long.valueOf(j));
        return true;
    }

    public final void f0() {
        this.m = 0;
        this.H = this.c.e();
        W(100, 0, null, null);
        ag1 ag1Var = this.b;
        ag1Var.t();
        this.B = true;
        sb6 sb6VarI = ag1Var.i();
        this.x.c(this.w ? 1 : 0);
        this.w = g(sb6VarI);
        this.L = null;
        if (!this.q) {
            this.q = ag1Var.e();
        }
        boolean zF = this.D;
        if (!zF) {
            zF = ag1Var.f();
            this.D = zF;
        }
        if (zF) {
            rb2 rb2Var = eg1.a;
            rb2Var.getClass();
            sb6VarI = sb6VarI.e(rb2Var, new ik8(C()));
        }
        this.u = sb6VarI;
        Set set = (Set) tt3.H0(sb6VarI, wr3.a);
        if (set != null) {
            set.add(y());
            ag1Var.o(set);
        }
        W(Long.hashCode(ag1Var.g()), 0, null, null);
    }

    public final boolean g(Object obj) {
        if (tt3.o0(H(), obj)) {
            return false;
        }
        l0(obj);
        return true;
    }

    public final boolean g0(zb7 zb7Var, Object obj) {
        w23 w23Var = zb7Var.c;
        if (w23Var == null) {
            return false;
        }
        int iA = this.H.a.a(o32.p(w23Var));
        if (!this.G || iA < this.H.g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int iX = s55.x(iA, arrayList);
        if (iX < 0) {
            int i = -(iX + 1);
            if (!(obj instanceof j12)) {
                obj = null;
            }
            arrayList.add(i, new eu3(zb7Var, iA, obj));
            return true;
        }
        eu3 eu3Var = (eu3) arrayList.get(iX);
        if (!(obj instanceof j12)) {
            eu3Var.c = null;
            return true;
        }
        Object obj2 = eu3Var.c;
        if (obj2 == null) {
            eu3Var.c = obj;
            return true;
        }
        if (obj2 instanceof uq5) {
            ((uq5) obj2).a(obj);
            return true;
        }
        uq5 uq5Var = lp7.a;
        uq5 uq5Var2 = new uq5(2);
        uq5Var2.k(obj2);
        uq5Var2.k(obj);
        eu3Var.c = uq5Var2;
        return true;
    }

    public final boolean h(boolean z) {
        Object objH = H();
        if ((objH instanceof Boolean) && z == ((Boolean) objH).booleanValue()) {
            return false;
        }
        l0(Boolean.valueOf(z));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(tq5 tq5Var) {
        ArrayList arrayList = this.s;
        for (int iR = r55.R(arrayList); -1 < iR; iR--) {
            eu3 eu3Var = (eu3) arrayList.get(iR);
            w23 w23Var = eu3Var.a.c;
            w23 w23VarP = w23Var != null ? o32.p(w23Var) : null;
            if (w23VarP == null || !w23VarP.a()) {
                arrayList.remove(iR);
            } else {
                int i = eu3Var.b;
                int i2 = w23VarP.a;
                if (i != i2) {
                    eu3Var.b = i2;
                }
            }
        }
        Object[] objArr = tq5Var.b;
        Object[] objArr2 = tq5Var.c;
        long[] jArr = tq5Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            obj.getClass();
                            zb7 zb7Var = (zb7) obj;
                            w23 w23Var2 = zb7Var.c;
                            if (w23Var2 != null) {
                                int i7 = o32.p(w23Var2).a;
                                if (obj2 == s57.r0) {
                                    obj2 = null;
                                }
                                arrayList.add(new eu3(zb7Var, i7, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        m81.u0(arrayList, s55.k);
    }

    public final boolean i(Object obj) {
        if (H() == obj) {
            return false;
        }
        l0(obj);
        return true;
    }

    public final void i0(int i, int i2) {
        if (m0(i) != i2) {
            if (i < 0) {
                wp5 wp5Var = this.p;
                if (wp5Var == null) {
                    wp5Var = new wp5();
                    this.p = wp5Var;
                }
                wp5Var.f(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                int i3 = this.H.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.o = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void j() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.U = 0L;
        this.r = false;
        mf1 mf1Var = this.N;
        mf1Var.c = false;
        mf1Var.d.b = 0;
        mf1Var.f = 0;
        mf1Var.e = true;
        mf1Var.g = 0;
        mf1Var.h.clear();
        mf1Var.i = -1;
        mf1Var.j = -1;
        mf1Var.k = -1;
        mf1Var.l = 0;
        this.F.clear();
        this.o = null;
        this.p = null;
    }

    public final void j0(int i, int i2) {
        int iM0 = m0(i);
        if (iM0 != i2) {
            int i3 = i2 - iM0;
            ArrayList arrayList = this.i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iM02 = m0(i) + i3;
                i0(i, iM02);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        e33 e33Var = (e33) arrayList.get(i4);
                        if (e33Var != null && e33Var.a(i, iM02)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                n78 n78Var = this.H;
                if (i < 0) {
                    i = n78Var.i;
                } else if (n78Var.l(i)) {
                    return;
                } else {
                    i = this.H.q(i);
                }
            }
        }
    }

    public final Object k(xz6 xz6Var) {
        return tt3.H0(m(), xz6Var);
    }

    public final void k0(Object obj) {
        if (obj instanceof ge7) {
            f33 f33Var = new f33((ge7) obj, this.m - 1);
            if (this.T) {
                h26 h26Var = this.N.b.w;
                h26Var.Y(t16.d);
                t32.K(h26Var, 0, f33Var);
            }
            this.d.add(obj);
            obj = f33Var;
        }
        l0(obj);
    }

    public final void l(f13 f13Var) {
        if (!this.r) {
            pf1.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.T) {
            pf1.a("createNode() can only be called when inserting");
        }
        hs3 hs3Var = this.n;
        int i = hs3Var.a[hs3Var.b - 1];
        r78 r78Var = this.J;
        w23 w23VarB = r78Var.b(r78Var.v);
        this.l++;
        qq2 qq2Var = this.P;
        h26 h26Var = qq2Var.f;
        h26Var.Y(o16.e);
        t32.K(h26Var, 0, f13Var);
        h26Var.h[h26Var.i - h26Var.f[h26Var.g - 1].b] = i;
        t32.K(h26Var, 1, w23VarB);
        h26 h26Var2 = qq2Var.g;
        h26Var2.Y(o16.f);
        h26Var2.h[h26Var2.i - h26Var2.f[h26Var2.g - 1].b] = i;
        t32.K(h26Var2, 0, w23VarB);
    }

    public final void l0(Object obj) {
        if (this.T) {
            r78 r78Var = this.J;
            if (r78Var.n <= 0 || r78Var.i == r78Var.k) {
                r78Var.E(obj);
                return;
            }
            yp5 yp5Var = r78Var.s;
            if (yp5Var == null) {
                yp5Var = new yp5();
            }
            r78Var.s = yp5Var;
            int i = r78Var.v;
            Object objB = yp5Var.b(i);
            if (objB == null) {
                objB = new lq5();
                yp5Var.i(i, objB);
            }
            ((lq5) objB).a(obj);
            return;
        }
        n78 n78Var = this.H;
        boolean z = n78Var.n;
        mf1 mf1Var = this.N;
        if (!z) {
            w23 w23VarA = n78Var.a(n78Var.i);
            h26 h26Var = mf1Var.b.w;
            h26Var.Y(b16.d);
            t32.L(h26Var, 0, w23VarA, 1, obj);
            return;
        }
        int iD = (n78Var.l - q78.d(n78Var.i, n78Var.b)) - 1;
        if (mf1Var.a.H.i - mf1Var.f >= 0) {
            mf1Var.d(true);
            h26 h26Var2 = mf1Var.b.w;
            h26Var2.Y(o16.h);
            t32.K(h26Var2, 0, obj);
            h26Var2.h[h26Var2.i - h26Var2.f[h26Var2.g - 1].b] = iD;
            return;
        }
        n78 n78Var2 = this.H;
        w23 w23VarA2 = n78Var2.a(n78Var2.i);
        h26 h26Var3 = mf1Var.b.w;
        h26Var3.Y(o16.g);
        t32.L(h26Var3, 0, obj, 1, w23VarA2);
        h26Var3.h[h26Var3.i - h26Var3.f[h26Var3.g - 1].b] = iD;
    }

    public final sb6 m() {
        sb6 sb6Var;
        sb6 sb6Var2 = this.L;
        if (sb6Var2 != null) {
            return sb6Var2;
        }
        int iQ = this.H.i;
        boolean z = this.T;
        v06 v06Var = pf1.c;
        if (z && this.K) {
            int iD = this.J.v;
            while (iD > 0) {
                if (this.J.r(iD) == 202 && tt3.o0(this.J.s(iD), v06Var)) {
                    Object objP = this.J.p(iD);
                    objP.getClass();
                    sb6 sb6Var3 = (sb6) objP;
                    this.L = sb6Var3;
                    return sb6Var3;
                }
                r78 r78Var = this.J;
                iD = r78Var.D(iD, r78Var.b);
            }
        }
        if (this.H.c > 0) {
            while (iQ > 0) {
                if (this.H.i(iQ) == 202) {
                    n78 n78Var = this.H;
                    if (tt3.o0(n78Var.p(iQ, n78Var.b), v06Var)) {
                        yp5 yp5Var = this.v;
                        if (yp5Var == null || (sb6Var = (sb6) yp5Var.b(iQ)) == null) {
                            n78 n78Var2 = this.H;
                            Object objB = n78Var2.b(iQ, n78Var2.b);
                            objB.getClass();
                            sb6Var = (sb6) objB;
                        }
                        this.L = sb6Var;
                        return sb6Var;
                    }
                }
                iQ = this.H.q(iQ);
            }
        }
        sb6 sb6Var4 = this.u;
        this.L = sb6Var4;
        return sb6Var4;
    }

    public final int m0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.H.o(i) : i2;
        }
        wp5 wp5Var = this.p;
        if (wp5Var == null || wp5Var.c(i) < 0) {
            return 0;
        }
        int iC = wp5Var.c(i);
        if (iC >= 0) {
            return wp5Var.c[iC];
        }
        w57.n(u06.k(i, "Cannot find value for key "));
        return 0;
    }

    public final cf1 n() {
        Collection collection;
        if (!this.b.k()) {
            return null;
        }
        jk4 jk4VarI = r55.I();
        r78 r78Var = this.J;
        jk4VarI.addAll(l80.A(r78Var, null, r78Var.t, null));
        n78 n78Var = this.H;
        boolean z = n78Var.f;
        int[] iArr = n78Var.b;
        if (z || n78Var.c == 0) {
            collection = ge2.X;
        } else {
            v67 v67Var = new v67(n78Var, (byte) 0);
            int iQ = n78Var.i;
            Object objValueOf = Integer.valueOf(n78Var.l - q78.d(iQ, iArr));
            while (iQ >= 0) {
                v67Var.l(n78Var.i(iQ), n78Var.k(iQ) ? n78Var.p(iQ, iArr) : kf1.a, n78Var.a.h(iQ), objValueOf);
                objValueOf = n78Var.a(iQ);
                iQ = n78Var.q(iQ);
            }
            collection = (ArrayList) v67Var.a;
        }
        jk4VarI.addAll(collection);
        jk4VarI.addAll(I());
        return new cf1(r55.A(jk4VarI), this.D);
    }

    public final void n0() {
        if (!this.r) {
            pf1.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.T) {
            pf1.a("useNode() called while inserting");
        }
        n78 n78Var = this.H;
        Object objN = n78Var.n(n78Var.i);
        mf1 mf1Var = this.N;
        mf1Var.c();
        mf1Var.h.add(objN);
        if (this.y && (objN instanceof se1)) {
            mf1Var.b();
            mf1Var.b.w.Y(f26.d);
        }
    }

    public final void o(tq5 tq5Var, v13 v13Var) {
        ArrayList arrayList = this.s;
        if (this.G) {
            pf1.a("Reentrant composition is not supported");
        }
        this.g.A();
        Trace.beginSection("Compose:recompose");
        try {
            this.C = Long.hashCode(g98.h().g());
            this.v = null;
            h0(tq5Var);
            this.k = 0;
            this.G = true;
            try {
                f0();
                Object objH = H();
                if (objH != v13Var && v13Var != null) {
                    l0(v13Var);
                }
                a33 a33Var = this.E;
                dr5 dr5VarA = o98.a();
                try {
                    dr5VarA.b(a33Var);
                    v06 v06Var = pf1.a;
                    if (v13Var != null) {
                        Y(200, v06Var);
                        n62.L(this, v13Var);
                        q(false);
                    } else if (!this.w || objH == null || objH.equals(kf1.a)) {
                        T();
                    } else {
                        Y(200, v06Var);
                        eh9.U(2, objH);
                        n62.L(this, (v13) objH);
                        q(false);
                    }
                    dr5VarA.k(dr5VarA.Z - 1);
                    v();
                    this.G = false;
                    arrayList.clear();
                    if (!this.J.w) {
                        pf1.a("Check failed");
                    }
                    x();
                } catch (Throwable th) {
                    dr5VarA.k(dr5VarA.Z - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void p(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        p(this.H.q(i), i2);
        if (this.H.l(i)) {
            Object objN = this.H.n(i);
            mf1 mf1Var = this.N;
            mf1Var.c();
            mf1Var.h.add(objN);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x050c  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(boolean z) {
        long jRotateRight;
        hs3 hs3Var;
        ArrayList arrayList;
        int i;
        ?? r3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        hs3 hs3Var2;
        int i7;
        int i8;
        ArrayList arrayList2;
        uq5 uq5Var;
        int i9;
        int i10;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashSet hashSet;
        int i11;
        e33 e33Var;
        int i12;
        Object[] objArr;
        long[] jArr;
        int i13;
        Object[] objArr2;
        long[] jArr2;
        int i14;
        Object[] objArr3;
        long[] jArr3;
        int i15;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        hs3 hs3Var3 = this.n;
        int i16 = hs3Var3.a[hs3Var3.b - 2] - 1;
        boolean z2 = this.T;
        zh0 zh0Var = kf1.a;
        if (z2) {
            r78 r78Var = this.J;
            int i17 = r78Var.v;
            int iR = r78Var.r(i17);
            Object objS = this.J.s(i17);
            Object objP = this.J.p(i17);
            if (objS != null) {
                jRotateRight2 = Long.rotateRight(this.U, 3) ^ (objS instanceof Enum ? ((Enum) objS).ordinal() : objS.hashCode());
            } else if (objP == null || iR != 207 || objP.equals(zh0Var)) {
                jRotateRight2 = Long.rotateRight(this.U ^ i16, 3) ^ iR;
            } else {
                this.U = Long.rotateRight(Long.rotateRight(this.U ^ i16, 3) ^ objP.hashCode(), 3);
            }
            this.U = Long.rotateRight(jRotateRight2, 3);
        } else {
            n78 n78Var = this.H;
            int i18 = n78Var.i;
            int i19 = n78Var.i(i18);
            n78 n78Var2 = this.H;
            Object objP2 = n78Var2.p(i18, n78Var2.b);
            n78 n78Var3 = this.H;
            Object objB = n78Var3.b(i18, n78Var3.b);
            if (objP2 != null) {
                jRotateRight = Long.rotateRight(this.U, 3) ^ (objP2 instanceof Enum ? ((Enum) objP2).ordinal() : objP2.hashCode());
            } else if (objB == null || i19 != 207 || objB.equals(zh0Var)) {
                jRotateRight = Long.rotateRight(this.U ^ i16, 3) ^ i19;
            } else {
                this.U = Long.rotateRight(Long.rotateRight(this.U ^ i16, 3) ^ objB.hashCode(), 3);
            }
            this.U = Long.rotateRight(jRotateRight, 3);
        }
        int i20 = this.l;
        e33 e33Var2 = this.j;
        ArrayList arrayList5 = this.s;
        mf1 mf1Var = this.N;
        if (e33Var2 != null) {
            yp5 yp5Var = e33Var2.e;
            int i21 = e33Var2.b;
            ArrayList arrayList6 = e33Var2.a;
            if (arrayList6.size() > 0) {
                ArrayList arrayList7 = e33Var2.d;
                HashSet hashSet2 = new HashSet(arrayList7.size());
                int size = arrayList7.size();
                for (int i22 = 0; i22 < size; i22++) {
                    hashSet2.add(arrayList7.get(i22));
                }
                i = -1;
                uq5 uq5Var2 = lp7.a;
                uq5 uq5Var3 = new uq5();
                int size2 = arrayList7.size();
                int size3 = arrayList6.size();
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                while (i23 < size3) {
                    c54 c54Var = (c54) arrayList6.get(i23);
                    if (hashSet2.contains(c54Var)) {
                        hs3Var2 = hs3Var3;
                        i7 = i23;
                        if (!uq5Var3.c(c54Var)) {
                            int i26 = i24;
                            if (i26 < size2) {
                                c54 c54Var2 = (c54) arrayList7.get(i26);
                                if (c54Var2 != c54Var) {
                                    m73 m73Var = (m73) yp5Var.b(c54Var2.c);
                                    int i27 = m73Var != null ? m73Var.b : -1;
                                    uq5Var3.a(c54Var2);
                                    i8 = i26;
                                    i11 = i25;
                                    e33Var = e33Var2;
                                    if (i27 != i11) {
                                        m73 m73Var2 = (m73) yp5Var.b(c54Var2.c);
                                        int i28 = m73Var2 != null ? m73Var2.c : c54Var2.d;
                                        uq5Var = uq5Var3;
                                        int i29 = i27 + i21;
                                        i9 = size2;
                                        int i30 = i11 + i21;
                                        if (i28 > 0) {
                                            i10 = i21;
                                            int i31 = mf1Var.l;
                                            if (i31 > 0) {
                                                arrayList3 = arrayList6;
                                                if (mf1Var.j == i29 - i31 && mf1Var.k == i30 - i31) {
                                                    mf1Var.l = i31 + i28;
                                                }
                                            } else {
                                                arrayList3 = arrayList6;
                                            }
                                            mf1Var.c();
                                            mf1Var.j = i29;
                                            mf1Var.k = i30;
                                            mf1Var.l = i28;
                                        } else {
                                            i10 = i21;
                                            arrayList3 = arrayList6;
                                            mf1Var.getClass();
                                        }
                                        if (i27 > i11) {
                                            Object[] objArr5 = yp5Var.c;
                                            long[] jArr5 = yp5Var.a;
                                            int length = jArr5.length - 2;
                                            if (length >= 0) {
                                                arrayList4 = arrayList7;
                                                hashSet = hashSet2;
                                                int i32 = 0;
                                                while (true) {
                                                    long j = jArr5[i32];
                                                    int i33 = i28;
                                                    arrayList2 = arrayList5;
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i34 = 8 - ((~(i32 - length)) >>> 31);
                                                        int i35 = 0;
                                                        while (i35 < i34) {
                                                            if ((j & 255) < 128) {
                                                                i15 = i35;
                                                                m73 m73Var3 = (m73) objArr5[(i32 << 3) + i35];
                                                                objArr4 = objArr5;
                                                                int i36 = m73Var3.b;
                                                                jArr4 = jArr5;
                                                                if (i27 <= i36 && i36 < i27 + i33) {
                                                                    m73Var3.b = (i36 - i27) + i11;
                                                                } else if (i11 <= i36 && i36 < i27) {
                                                                    m73Var3.b = i36 + i33;
                                                                }
                                                            } else {
                                                                i15 = i35;
                                                                objArr4 = objArr5;
                                                                jArr4 = jArr5;
                                                            }
                                                            j >>= 8;
                                                            i35 = i15 + 1;
                                                            objArr5 = objArr4;
                                                            jArr5 = jArr4;
                                                        }
                                                        objArr3 = objArr5;
                                                        jArr3 = jArr5;
                                                        if (i34 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr5;
                                                        jArr3 = jArr5;
                                                    }
                                                    if (i32 == length) {
                                                        break;
                                                    }
                                                    i32++;
                                                    arrayList5 = arrayList2;
                                                    i28 = i33;
                                                    objArr5 = objArr3;
                                                    jArr5 = jArr3;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                        } else {
                                            int i37 = i28;
                                            arrayList2 = arrayList5;
                                            arrayList4 = arrayList7;
                                            hashSet = hashSet2;
                                            if (i11 > i27) {
                                                Object[] objArr6 = yp5Var.c;
                                                long[] jArr6 = yp5Var.a;
                                                int length2 = jArr6.length - 2;
                                                if (length2 >= 0) {
                                                    int i38 = 0;
                                                    while (true) {
                                                        long j2 = jArr6[i38];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i39 = 8 - ((~(i38 - length2)) >>> 31);
                                                            int i40 = 0;
                                                            while (i40 < i39) {
                                                                if ((j2 & 255) < 128) {
                                                                    objArr2 = objArr6;
                                                                    m73 m73Var4 = (m73) objArr6[(i38 << 3) + i40];
                                                                    jArr2 = jArr6;
                                                                    int i41 = m73Var4.b;
                                                                    i14 = i27;
                                                                    if (i27 <= i41 && i41 < i14 + i37) {
                                                                        m73Var4.b = (i41 - i14) + i11;
                                                                    } else if (i14 + 1 <= i41 && i41 < i11) {
                                                                        m73Var4.b = i41 - i37;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr6;
                                                                    jArr2 = jArr6;
                                                                    i14 = i27;
                                                                }
                                                                j2 >>= 8;
                                                                i40++;
                                                                jArr6 = jArr2;
                                                                objArr6 = objArr2;
                                                                i27 = i14;
                                                            }
                                                            objArr = objArr6;
                                                            jArr = jArr6;
                                                            i13 = i27;
                                                            if (i39 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr6;
                                                            jArr = jArr6;
                                                            i13 = i27;
                                                        }
                                                        if (i38 == length2) {
                                                            break;
                                                        }
                                                        i38++;
                                                        jArr6 = jArr;
                                                        objArr6 = objArr;
                                                        i27 = i13;
                                                    }
                                                }
                                            }
                                        }
                                        i12 = i7;
                                    } else {
                                        arrayList2 = arrayList5;
                                        uq5Var = uq5Var3;
                                        i9 = size2;
                                        i10 = i21;
                                        arrayList3 = arrayList6;
                                    }
                                    arrayList4 = arrayList7;
                                    hashSet = hashSet2;
                                    i12 = i7;
                                } else {
                                    i8 = i26;
                                    arrayList2 = arrayList5;
                                    uq5Var = uq5Var3;
                                    i9 = size2;
                                    i10 = i21;
                                    arrayList3 = arrayList6;
                                    arrayList4 = arrayList7;
                                    hashSet = hashSet2;
                                    i11 = i25;
                                    e33Var = e33Var2;
                                    i12 = i7 + 1;
                                }
                                i24 = i8 + 1;
                                m73 m73Var5 = (m73) yp5Var.b(c54Var2.c);
                                int i42 = i11 + (m73Var5 != null ? m73Var5.c : c54Var2.d);
                                i23 = i12;
                                e33Var2 = e33Var;
                                uq5Var3 = uq5Var;
                                size2 = i9;
                                i21 = i10;
                                arrayList6 = arrayList3;
                                arrayList7 = arrayList4;
                                hashSet2 = hashSet;
                                arrayList5 = arrayList2;
                                i25 = i42;
                                hs3Var3 = hs3Var2;
                            } else {
                                i24 = i26;
                                hs3Var3 = hs3Var2;
                                i23 = i7;
                            }
                        }
                    } else {
                        hs3Var2 = hs3Var3;
                        m73 m73Var6 = (m73) yp5Var.b(c54Var.c);
                        int i43 = m73Var6 != null ? m73Var6.b : -1;
                        int i44 = c54Var.c;
                        i7 = i23;
                        mf1Var.e(i43 + i21, c54Var.d);
                        e33Var2.a(i44, 0);
                        mf1Var.f = (i44 - mf1Var.a.H.g) + mf1Var.f;
                        this.H.r(i44);
                        M();
                        this.H.s();
                        s55.L(i44, this.H.b[(i44 * 5) + 3] + i44, arrayList5);
                    }
                    i23 = i7 + 1;
                    hs3Var3 = hs3Var2;
                }
                hs3Var = hs3Var3;
                arrayList = arrayList5;
                mf1Var.c();
                if (arrayList6.size() > 0) {
                    n78 n78Var4 = this.H;
                    mf1Var.f = (n78Var4.h - mf1Var.a.H.g) + mf1Var.f;
                    n78Var4.t();
                }
            } else {
                hs3Var = hs3Var3;
                arrayList = arrayList5;
                i = -1;
            }
        }
        boolean z3 = this.T;
        if (!z3) {
            n78 n78Var5 = this.H;
            int i45 = n78Var5.m - n78Var5.l;
            if (i45 > 0) {
                if (i45 > 0) {
                    mf1Var.d(false);
                    hs3 hs3Var4 = mf1Var.d;
                    n78 n78Var6 = mf1Var.a.H;
                    if (n78Var6.c > 0 && hs3Var4.a(-2) != (i6 = n78Var6.i)) {
                        if (!mf1Var.c && mf1Var.e) {
                            mf1Var.d(false);
                            mf1Var.b.w.Y(n16.d);
                            mf1Var.c = true;
                        }
                        if (i6 > 0) {
                            w23 w23VarA = n78Var6.a(i6);
                            hs3Var4.c(i6);
                            mf1Var.d(false);
                            h26 h26Var = mf1Var.b.w;
                            h26Var.Y(m16.d);
                            t32.K(h26Var, 0, w23VarA);
                            mf1Var.c = true;
                        }
                    }
                    h26 h26Var2 = mf1Var.b.w;
                    h26Var2.Y(b26.d);
                    h26Var2.h[h26Var2.i - h26Var2.f[h26Var2.g - 1].b] = i45;
                } else {
                    mf1Var.getClass();
                }
            }
        }
        int i46 = this.k;
        while (true) {
            n78 n78Var7 = this.H;
            if (n78Var7.k > 0 || (i5 = n78Var7.g) == n78Var7.h) {
                break;
            }
            M();
            mf1Var.e(i46, this.H.s());
            s55.L(i5, this.H.g, arrayList);
        }
        if (z3) {
            if (z) {
                qq2 qq2Var = this.P;
                h26 h26Var3 = qq2Var.g;
                if (h26Var3.g == 0) {
                    pf1.a("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                h26 h26Var4 = qq2Var.f;
                i05[] i05VarArr = h26Var3.f;
                int i47 = h26Var3.g - 1;
                h26Var3.g = i47;
                i05 i05Var = i05VarArr[i47];
                i05VarArr[i47] = null;
                h26Var4.Y(i05Var);
                Object[] objArr7 = h26Var3.j;
                Object[] objArr8 = h26Var4.j;
                int i48 = h26Var4.k;
                int i49 = i05Var.c;
                int i50 = h26Var3.k;
                int i51 = i50 - i49;
                System.arraycopy(objArr7, i51, objArr8, i48 - i49, i50 - i51);
                Object[] objArr9 = h26Var3.j;
                int i52 = h26Var3.k;
                Arrays.fill(objArr9, i52 - i49, i52, (Object) null);
                int[] iArr = h26Var3.h;
                int[] iArr2 = h26Var4.h;
                int i53 = h26Var4.i;
                int i54 = i05Var.b;
                int i55 = h26Var3.i;
                rt.x0(i53 - i54, i55 - i54, i55, iArr, iArr2);
                h26Var3.k -= i49;
                h26Var3.i -= i54;
                i20 = 1;
            }
            if (this.H.k <= 0) {
                qt6.a("Unbalanced begin/end empty");
            }
            r4.k--;
            r78 r78Var2 = this.J;
            int i56 = r78Var2.v;
            r78Var2.i();
            if (this.H.k <= 0) {
                int i57 = (-2) - i56;
                this.J.j();
                this.J.e(true);
                w23 w23Var = this.O;
                boolean zX = this.P.f.X();
                o78 o78Var = this.I;
                if (zX) {
                    mf1Var.b();
                    mf1Var.d(false);
                    hs3 hs3Var5 = mf1Var.d;
                    n78 n78Var8 = mf1Var.a.H;
                    if (n78Var8.c <= 0 || hs3Var5.a(-2) == (i4 = n78Var8.i)) {
                        i3 = 1;
                        mf1Var.c();
                        h26 h26Var5 = mf1Var.b.w;
                        h26Var5.Y(p16.d);
                        t32.L(h26Var5, 0, w23Var, i3, o78Var);
                        r3 = 0;
                    } else {
                        if (!mf1Var.c && mf1Var.e) {
                            mf1Var.d(false);
                            mf1Var.b.w.Y(n16.d);
                            mf1Var.c = true;
                        }
                        if (i4 > 0) {
                            w23 w23VarA2 = n78Var8.a(i4);
                            hs3Var5.c(i4);
                            mf1Var.d(false);
                            h26 h26Var6 = mf1Var.b.w;
                            h26Var6.Y(m16.d);
                            t32.K(h26Var6, 0, w23VarA2);
                            i3 = 1;
                            mf1Var.c = true;
                        }
                        mf1Var.c();
                        h26 h26Var52 = mf1Var.b.w;
                        h26Var52.Y(p16.d);
                        t32.L(h26Var52, 0, w23Var, i3, o78Var);
                        r3 = 0;
                    }
                } else {
                    qq2 qq2Var2 = this.P;
                    mf1Var.b();
                    mf1Var.d(false);
                    hs3 hs3Var6 = mf1Var.d;
                    n78 n78Var9 = mf1Var.a.H;
                    if (n78Var9.c > 0 && hs3Var6.a(-2) != (i2 = n78Var9.i)) {
                        if (!mf1Var.c && mf1Var.e) {
                            mf1Var.d(false);
                            mf1Var.b.w.Y(n16.d);
                            mf1Var.c = true;
                        }
                        if (i2 > 0) {
                            w23 w23VarA3 = n78Var9.a(i2);
                            hs3Var6.c(i2);
                            mf1Var.d(false);
                            h26 h26Var7 = mf1Var.b.w;
                            h26Var7.Y(m16.d);
                            t32.K(h26Var7, 0, w23VarA3);
                            mf1Var.c = true;
                        }
                    }
                    mf1Var.c();
                    h26 h26Var8 = mf1Var.b.w;
                    h26Var8.Y(q16.d);
                    int i58 = h26Var8.k - h26Var8.f[h26Var8.g - 1].c;
                    Object[] objArr10 = h26Var8.j;
                    objArr10[i58] = w23Var;
                    objArr10[i58 + 1] = o78Var;
                    objArr10[i58 + 2] = qq2Var2;
                    this.P = new qq2();
                    r3 = 0;
                }
                this.T = r3;
                if (this.c.Y != 0) {
                    i0(i57, r3);
                    j0(i57, i20);
                }
            }
        } else {
            if (z) {
                mf1Var.a();
            }
            int i59 = mf1Var.a.H.i;
            hs3 hs3Var7 = mf1Var.d;
            int i60 = i;
            if (hs3Var7.a(i60) > i59) {
                pf1.a("Missed recording an endGroup");
            }
            if (hs3Var7.a(i60) == i59) {
                mf1Var.d(false);
                hs3Var7.b();
                mf1Var.b.w.Y(j16.d);
            }
            int i61 = this.H.i;
            if (i20 != m0(i61)) {
                j0(i61, i20);
            }
            if (z) {
                i20 = 1;
            }
            this.H.e();
            mf1Var.c();
        }
        e33 e33Var3 = (e33) n62.Q(this.i);
        if (e33Var3 != null && !z3) {
            e33Var3.c++;
        }
        this.j = e33Var3;
        this.k = hs3Var.b() + i20;
        this.m = hs3Var.b();
        this.l = hs3Var.b() + i20;
    }

    public final void r() {
        q(false);
        zb7 zb7VarA = A();
        if (zb7VarA != null) {
            int i = zb7VarA.b;
            if ((i & 1) != 0) {
                zb7VarA.b = i | 2;
            }
        }
    }

    public final void s() {
        q(true);
    }

    public final void t() {
        q(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[EDGE_INSN: B:60:0x0031->B:11:0x0031 BREAK  A[LOOP:0: B:15:0x003f->B:27:0x0081], EDGE_INSN: B:61:0x0031->B:11:0x0031 BREAK  A[LOOP:0: B:15:0x003f->B:27:0x0081]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zb7 u() {
        zb7 zb7Var;
        w23 w23VarA;
        yl2 yl2Var;
        int i;
        ArrayList arrayList = this.F;
        zb7 zb7Var2 = n62.M(arrayList) ? (zb7) arrayList.remove(arrayList.size() - 1) : null;
        if (zb7Var2 != null) {
            zb7Var2.b &= -9;
            this.g.A();
            int i2 = this.C;
            hq5 hq5Var = zb7Var2.f;
            if (hq5Var == null || (zb7Var2.b & 16) != 0) {
                yl2Var = null;
                mf1 mf1Var = this.N;
                if (yl2Var != null) {
                    h26 h26Var = mf1Var.b.w;
                    h26Var.Y(i16.d);
                    t32.L(h26Var, 0, yl2Var, 1, this.h);
                }
                i = zb7Var2.b;
                if ((i & 512) != 0) {
                    zb7Var2.b = i & (-513);
                    h26 h26Var2 = mf1Var.b.w;
                    h26Var2.Y(l16.d);
                    t32.K(h26Var2, 0, zb7Var2);
                    int i3 = zb7Var2.b;
                    zb7Var2.b = i3 & (-129);
                    if ((i3 & 1024) != 0) {
                        zb7Var2.b = i3 & (-1153);
                        if (this.z == this.H.i) {
                            this.y = false;
                            this.z = -1;
                        }
                    }
                }
            } else {
                Object[] objArr = hq5Var.b;
                int[] iArr = hq5Var.c;
                long[] jArr = hq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    loop0: while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((j & 255) < 128) {
                                    int i7 = (i4 << 3) + i6;
                                    Object obj = objArr[i7];
                                    if (iArr[i7] != i2) {
                                        yl2Var = new yl2((Object) zb7Var2, i2, (Object) hq5Var, (byte) 6);
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            }
                            if (i4 == length) {
                                break;
                            }
                            i4++;
                        }
                    }
                    yl2Var = null;
                    mf1 mf1Var2 = this.N;
                    if (yl2Var != null) {
                    }
                    i = zb7Var2.b;
                    if ((i & 512) != 0) {
                    }
                }
            }
        }
        if (zb7Var2 != null) {
            int i8 = zb7Var2.b;
            if ((i8 & 16) == 0 && ((i8 & 1) != 0 || this.q)) {
                if (zb7Var2.c == null) {
                    if (this.T) {
                        r78 r78Var = this.J;
                        w23VarA = r78Var.b(r78Var.v);
                    } else {
                        n78 n78Var = this.H;
                        w23VarA = n78Var.a(n78Var.i);
                    }
                    zb7Var2.c = w23VarA;
                }
                zb7Var2.b &= -5;
                zb7Var = zb7Var2;
            } else {
                zb7Var = null;
            }
        }
        q(false);
        return zb7Var;
    }

    public final void v() {
        q(false);
        this.B = false;
        this.b.c();
        q(false);
        mf1 mf1Var = this.N;
        if (mf1Var.c) {
            mf1Var.d(false);
            mf1Var.d(false);
            mf1Var.b.w.Y(j16.d);
            mf1Var.c = false;
        }
        mf1Var.b();
        if (mf1Var.d.b != 0) {
            pf1.a("Missed recording an endGroup()");
        }
        if (!this.i.isEmpty()) {
            pf1.a("Start/end imbalance");
        }
        j();
        this.H.c();
        this.w = this.x.b() != 0;
    }

    public final void w(boolean z, e33 e33Var) {
        this.i.add(this.j);
        this.j = e33Var;
        int i = this.l;
        hs3 hs3Var = this.n;
        hs3Var.c(i);
        hs3Var.c(this.m);
        hs3Var.c(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    public final void x() {
        o78 o78Var = new o78();
        if (this.D) {
            o78Var.b();
        }
        if (this.b.d()) {
            o78Var.o0 = new yp5();
        }
        this.I = o78Var;
        r78 r78VarF = o78Var.f();
        r78VarF.e(true);
        this.J = r78VarF;
    }

    public final cg1 y() {
        c33 c33Var = this.V;
        if (c33Var != null) {
            return c33Var;
        }
        c33 c33Var2 = new c33(this.h);
        this.V = c33Var2;
        return c33Var2;
    }

    public final ig1 z() {
        return m();
    }
}
