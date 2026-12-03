package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nv3 implements b85 {
    public final /* synthetic */ View a;
    public final /* synthetic */ zy9 b;
    public final /* synthetic */ r02 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ f13 f;
    public final /* synthetic */ ah5 g;
    public final /* synthetic */ pd9 h;

    public nv3(View view, qm qmVar, r02 r02Var, float f, boolean z, f13 f13Var, ah5 ah5Var, pd9 pd9Var) {
        this.a = view;
        this.b = qmVar;
        this.c = r02Var;
        this.d = f;
        this.e = z;
        this.f = f13Var;
        this.g = ah5Var;
        this.h = pd9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0221  */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [ud6] */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // defpackage.b85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c85 b(e85 e85Var, List list, long j) {
        c85 c85Var;
        Object next;
        int[] iArr;
        int i;
        ?? S;
        boolean z;
        float f;
        int i2;
        e85 e85Var2;
        float f2;
        boolean z2;
        float fA;
        int i3;
        nv3 nv3Var = this;
        list.getClass();
        int[] iArr2 = new int[2];
        nv3Var.a.getLocationOnScreen(iArr2);
        int iM0 = e85Var.M0(8.0f);
        zy9 zy9Var = nv3Var.b;
        r02 r02Var = nv3Var.c;
        int iA = zy9Var.a(r02Var) + iM0;
        int iG = (qi1.g(j) - zy9Var.c(r02Var)) - iM0;
        int iD = zy9Var.d(r02Var, e85Var.getLayoutDirection()) + iM0;
        int iH = (qi1.h(j) - zy9Var.b(r02Var, e85Var.getLayoutDirection())) - iM0;
        int iM02 = e85Var.M0(nv3Var.d);
        int i4 = iH - iD;
        if (i4 < 1) {
            i4 = 1;
        }
        if (iM02 > i4) {
            iM02 = i4;
        }
        int iM03 = e85Var.M0(8.0f);
        int i5 = iG - iA;
        if (i5 < 1) {
            i5 = 1;
        }
        ah5 ah5Var = nv3Var.e ? (ah5) nv3Var.f.a() : null;
        int iB = ah5Var != null ? v62.B((int) (ah5Var.c - ah5Var.a), 1, qi1.h(j)) : iM02;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                c85Var = null;
                next = null;
                break;
            }
            next = it.next();
            c85Var = null;
            if (tt3.o0(rr5.P((x75) next), js5.I0)) {
                break;
            }
        }
        x75 x75Var = (x75) next;
        if (x75Var != null) {
            iArr = iArr2;
            i = iM03;
            S = x75Var.S(ri1.b(iB, iB, 0, ah5Var != null ? i5 / 2 : i5 / 3, 4));
        } else {
            iArr = iArr2;
            i = iM03;
            S = c85Var;
        }
        int i6 = S != 0 ? S.Y : 0;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            x75 x75Var2 = (x75) it2.next();
            if (tt3.o0(rr5.P(x75Var2), t.H0)) {
                int i7 = (i5 - i6) - (S != 0 ? i : 0);
                if (i7 < 1) {
                    i7 = 1;
                }
                int i8 = i6;
                ud6 ud6VarS = x75Var2.S(ri1.b(iM02, iM02, 0, i7, 4));
                int i9 = ud6VarS.Y;
                ah5 ah5Var2 = nv3Var.g;
                float fH = (ah5Var2 != null ? ah5Var2.a : qi1.h(j) / 2.0f) - iArr[0];
                float fH2 = (ah5Var2 != null ? ah5Var2.c : qi1.h(j) / 2.0f) - iArr[0];
                float fG = (ah5Var2 != null ? ah5Var2.b : qi1.g(j) / 2.0f) - iArr[1];
                float fG2 = (ah5Var2 != null ? ah5Var2.d : qi1.g(j) / 2.0f) - iArr[1];
                float f3 = (fH + fH2) / 2.0f;
                boolean z3 = ah5Var2 == null || ah5Var2.c - ah5Var2.a < 1.0f;
                yc7 yc7Var = new yc7();
                if (z3) {
                    f = f3 - (iM02 / 2.0f);
                    z = z3;
                } else {
                    z = z3;
                    f = f3 > ((float) qi1.h(j)) / 2.0f ? fH2 - iM02 : fH;
                }
                int i10 = iH - iM02;
                int iB2 = v62.B((int) f, iD, i10 < iD ? iD : i10);
                yc7Var.X = iB2;
                yc7 yc7Var2 = new yc7();
                yc7 yc7Var3 = new yc7();
                ud6 ud6Var = S;
                yc7 yc7Var4 = new yc7();
                yc7Var4.X = iB2;
                if (ud6Var == null || ah5Var == null) {
                    i2 = i9;
                    if (ud6Var != null) {
                        int i11 = (int) (fG - (i8 / 2.0f));
                        if (i11 + i8 + i + i2 <= iG) {
                            if (i11 >= iA) {
                                iA = i11;
                            }
                            yc7Var3.X = iA;
                            yc7Var2.X = iA + i8 + i;
                        } else if ((i11 - i) - i2 >= iA) {
                            int i12 = iG - i8;
                            if (i11 > i12) {
                                i11 = i12;
                            }
                            yc7Var3.X = i11;
                            yc7Var2.X = (i11 - i) - i2;
                            e85Var2 = e85Var;
                            z2 = false;
                        } else {
                            int i13 = ((iG - i8) - i) - i2;
                            if (i13 >= iA) {
                                iA = i13;
                            }
                            yc7Var3.X = iA;
                            yc7Var2.X = iA + i8 + i;
                        }
                        e85Var2 = e85Var;
                        z2 = true;
                    } else {
                        if (z) {
                            f2 = 10.0f;
                            e85Var2 = e85Var;
                        } else {
                            e85Var2 = e85Var;
                            f2 = 6.0f;
                        }
                        int iM04 = e85Var2.M0(f2);
                        int i14 = ((int) fG2) + iM04;
                        int i15 = (((int) fG) - iM04) - i2;
                        if (i14 + i2 <= iG) {
                            z2 = true;
                            yc7Var2.X = i14;
                        } else if (i15 >= iA) {
                            i14 = i15;
                            z2 = false;
                            yc7Var2.X = i14;
                        } else {
                            int i16 = iG - i2;
                            if (i16 >= iA) {
                                iA = i16;
                            }
                            i14 = iA;
                            z2 = true;
                            yc7Var2.X = i14;
                        }
                    }
                } else {
                    int i17 = (int) (ah5Var.a - iArr[0]);
                    int iH2 = qi1.h(j) - iB;
                    i2 = i9;
                    yc7Var4.X = v62.B(i17, 0, iH2 < 0 ? 0 : iH2);
                    int i18 = iG - i8;
                    int iB3 = v62.B((int) (ah5Var.b - iArr[1]), iA, i18 < iA ? iA : i18);
                    int i19 = iB3 + i8 + i;
                    if (i19 + i2 <= iG) {
                        yc7Var3.X = iB3;
                        yc7Var2.X = i19;
                    } else {
                        int i20 = (iB3 - i) - i2;
                        if (i20 >= iA) {
                            yc7Var3.X = iB3;
                            yc7Var2.X = i20;
                            z2 = false;
                            i3 = yc7Var4.X;
                            if (f3 > (iB / 2.0f) + i3) {
                                i3 = (i3 + iB) - iM02;
                            }
                            if (i10 < iD) {
                                i10 = iD;
                            }
                            yc7Var.X = v62.B(i3, iD, i10);
                            e85Var2 = e85Var;
                        } else {
                            int i21 = (i18 - i) - i2;
                            if (i21 >= iA) {
                                iA = i21;
                            }
                            yc7Var3.X = iA;
                            yc7Var2.X = iA + i8 + i;
                        }
                    }
                    z2 = true;
                    i3 = yc7Var4.X;
                    if (f3 > (iB / 2.0f) + i3) {
                    }
                    if (i10 < iD) {
                    }
                    yc7Var.X = v62.B(i3, iD, i10);
                    e85Var2 = e85Var;
                }
                float fA2 = v62.A((f3 - yc7Var.X) / iM02, 0.0f, 1.0f);
                pd9 pd9Var = this.h;
                pd9Var.a = fA2;
                if (ud6Var != null) {
                    fA = (ah5Var == null || z2) ? 0.0f : 1.0f;
                } else {
                    int i22 = yc7Var2.X;
                    if (z2) {
                        float f4 = fG2 - i22;
                        int i23 = i2;
                        if (i23 < 1) {
                            i23 = 1;
                        }
                        fA = v62.A(f4 / i23, 0.0f, 1.0f);
                    } else {
                        int i24 = i2;
                        float f5 = fG - i22;
                        if (i24 < 1) {
                            i24 = 1;
                        }
                        fA = v62.A(f5 / i24, 0.0f, 1.0f);
                    }
                }
                pd9Var.b = fA;
                return e85Var2.c0(qi1.h(j), qi1.g(j), he2.X, new mv3(ud6Var, ah5Var, yc7Var4, yc7Var, yc7Var3, ud6VarS, yc7Var2));
            }
            nv3Var = this;
        }
        w57.n("Collection contains no element matching the predicate.");
        return c85Var;
    }
}
