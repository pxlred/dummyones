package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r16 extends i05 {
    public static final r16 d = new r16(1, 0, 2);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        int[] iArr;
        w23 w23Var;
        int iC;
        int iJ = h21Var.j(0);
        if (r78Var.n != 0) {
            pf1.a("Cannot move a group while inserting");
        }
        if (iJ < 0) {
            pf1.a("Parameter offset is out of bounds");
        }
        if (iJ == 0) {
            return;
        }
        int i = r78Var.t;
        int i2 = r78Var.v;
        int i3 = r78Var.u;
        int i4 = i;
        while (true) {
            iArr = r78Var.b;
            if (iJ <= 0) {
                break;
            }
            i4 += iArr[(r78Var.q(i4) * 5) + 3];
            if (i4 > i3) {
                pf1.a("Parameter offset is out of bounds");
            }
            iJ--;
        }
        int i5 = iArr[(r78Var.q(i4) * 5) + 3];
        int iF = r78Var.f(r78Var.q(r78Var.t), r78Var.b);
        int iF2 = r78Var.f(r78Var.q(i4), r78Var.b);
        int i6 = i4 + i5;
        int iF3 = r78Var.f(r78Var.q(i6), r78Var.b);
        int i7 = iF3 - iF2;
        r78Var.w(i7, Math.max(r78Var.t - 1, 0));
        r78Var.v(i5);
        int[] iArr2 = r78Var.b;
        int iQ = r78Var.q(i6) * 5;
        rt.x0(r78Var.q(i) * 5, iQ, (i5 * 5) + iQ, iArr2, iArr2);
        if (i7 > 0) {
            Object[] objArr = r78Var.c;
            int iG = r78Var.g(iF2 + i7);
            System.arraycopy(objArr, iG, objArr, iF, r78Var.g(iF3 + i7) - iG);
        }
        int i8 = iF2 + i7;
        int i9 = i8 - iF;
        int i10 = r78Var.k;
        int i11 = r78Var.l;
        int length = r78Var.c.length;
        int i12 = r78Var.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int iQ2 = r78Var.q(i14);
            int i15 = i9;
            int[] iArr3 = iArr2;
            iArr3[(iQ2 * 5) + 4] = r78.h(r78.h(r78Var.f(iQ2, iArr2) - i15, i12 < iQ2 ? 0 : i10, i11, length), r78Var.k, r78Var.l, r78Var.c.length);
            i14++;
            i9 = i15;
            iArr2 = iArr3;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int iO = r78Var.o();
        int iB = q78.b(r78Var.d, i6, iO);
        ArrayList arrayList = new ArrayList();
        if (iB >= 0) {
            while (iB < r78Var.d.size() && (iC = r78Var.c((w23Var = (w23) r78Var.d.get(iB)))) >= i6 && iC < i16) {
                arrayList.add(w23Var);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            w23 w23Var2 = (w23) arrayList.get(i18);
            int iC2 = r78Var.c(w23Var2) + i17;
            if (iC2 >= r78Var.g) {
                w23Var2.a = -(iO - iC2);
            } else {
                w23Var2.a = iC2;
            }
            r78Var.d.add(q78.b(r78Var.d, iC2, iO), w23Var2);
        }
        if (r78Var.H(i6, i5)) {
            pf1.a("Unexpectedly removed anchors");
        }
        r78Var.l(i2, r78Var.u, i);
        if (i7 > 0) {
            r78Var.I(i8, i7, i6 - 1);
        }
    }
}
