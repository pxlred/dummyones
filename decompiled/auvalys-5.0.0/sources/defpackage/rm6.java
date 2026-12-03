package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rm6 extends la9 {
    public static final /* synthetic */ int n = 0;
    public final int e;
    public final w38 f;
    public final int g;
    public final int h;
    public final int[] i;
    public final int[] j;
    public final la9[] k;
    public final Object[] l;
    public final HashMap m;

    public rm6(la9[] la9VarArr, Object[] objArr, w38 w38Var) {
        this.f = w38Var;
        this.e = w38Var.f();
        int length = la9VarArr.length;
        this.k = la9VarArr;
        this.i = new int[length];
        this.j = new int[length];
        this.l = objArr;
        this.m = new HashMap();
        int length2 = la9VarArr.length;
        int i = 0;
        int iO = 0;
        int iH = 0;
        int i2 = 0;
        while (i < length2) {
            la9 la9Var = la9VarArr[i];
            this.k[i2] = la9Var;
            this.j[i2] = iO;
            this.i[i2] = iH;
            iO += la9Var.o();
            iH += this.k[i2].h();
            this.m.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.g = iO;
        this.h = iH;
    }

    @Override // defpackage.la9
    public final int a(boolean z) {
        if (this.e != 0) {
            int iC = z ? this.f.c() : 0;
            do {
                la9[] la9VarArr = this.k;
                if (!la9VarArr[iC].p()) {
                    return la9VarArr[iC].a(z) + this.j[iC];
                }
                iC = q(iC, z);
            } while (iC != -1);
        }
        return -1;
    }

    @Override // defpackage.la9
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.m.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.k[iIntValue].b(obj3)) != -1) {
                return this.i[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // defpackage.la9
    public final int c(boolean z) {
        int i = this.e;
        if (i != 0) {
            w38 w38Var = this.f;
            int i2 = z ? w38Var.i() : i - 1;
            do {
                la9[] la9VarArr = this.k;
                if (!la9VarArr[i2].p()) {
                    return la9VarArr[i2].c(z) + this.j[i2];
                }
                i2 = z ? w38Var.d(i2) : i2 > 0 ? i2 - 1 : -1;
            } while (i2 != -1);
        }
        return -1;
    }

    @Override // defpackage.la9
    public final int e(int i, int i2, boolean z) {
        int[] iArr = this.j;
        int iC = ao9.c(iArr, i + 1, false, false);
        int i3 = iArr[iC];
        la9[] la9VarArr = this.k;
        int iE = la9VarArr[iC].e(i - i3, i2 != 2 ? i2 : 0, z);
        if (iE != -1) {
            return i3 + iE;
        }
        int iQ = q(iC, z);
        while (iQ != -1 && la9VarArr[iQ].p()) {
            iQ = q(iQ, z);
        }
        if (iQ != -1) {
            return la9VarArr[iQ].a(z) + iArr[iQ];
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // defpackage.la9
    public final ia9 f(int i, ia9 ia9Var, boolean z) {
        int[] iArr = this.i;
        int iC = ao9.c(iArr, i + 1, false, false);
        int i2 = this.j[iC];
        this.k[iC].f(i - iArr[iC], ia9Var, z);
        ia9Var.c += i2;
        if (z) {
            Object obj = this.l[iC];
            Object obj2 = ia9Var.b;
            obj2.getClass();
            ia9Var.b = Pair.create(obj, obj2);
        }
        return ia9Var;
    }

    @Override // defpackage.la9
    public final ia9 g(Object obj, ia9 ia9Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.m.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i = this.j[iIntValue];
        this.k[iIntValue].g(obj3, ia9Var);
        ia9Var.c += i;
        ia9Var.b = obj;
        return ia9Var;
    }

    @Override // defpackage.la9
    public final int h() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x002d, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002d, code lost:
    
        r0 = r0 - 1;
     */
    @Override // defpackage.la9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int k(int i, int i2, boolean z) {
        int iD;
        int[] iArr = this.j;
        int iC = ao9.c(iArr, i + 1, false, false);
        int i3 = iArr[iC];
        la9[] la9VarArr = this.k;
        int iK = la9VarArr[iC].k(i - i3, i2 != 2 ? i2 : 0, z);
        if (iK != -1) {
            return i3 + iK;
        }
        w38 w38Var = this.f;
        if (z) {
            iD = w38Var.d(iC);
        } else {
            iD = iC > 0 ? iD - 1 : -1;
        }
        while (iD != -1 && la9VarArr[iD].p()) {
            if (z) {
                iD = w38Var.d(iD);
            } else if (iD > 0) {
            }
        }
        if (iD != -1) {
            return la9VarArr[iD].c(z) + iArr[iD];
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // defpackage.la9
    public final Object l(int i) {
        int[] iArr = this.i;
        int iC = ao9.c(iArr, i + 1, false, false);
        return Pair.create(this.l[iC], this.k[iC].l(i - iArr[iC]));
    }

    @Override // defpackage.la9
    public final ka9 m(int i, ka9 ka9Var, long j) {
        int[] iArr = this.j;
        int iC = ao9.c(iArr, i + 1, false, false);
        int i2 = iArr[iC];
        int i3 = this.i[iC];
        this.k[iC].m(i - i2, ka9Var, j);
        Object objCreate = this.l[iC];
        Object obj = ka9.o;
        Object obj2 = ka9Var.a;
        if (obj != obj2) {
            objCreate = Pair.create(objCreate, obj2);
        }
        ka9Var.a = objCreate;
        ka9Var.l += i3;
        ka9Var.m += i3;
        return ka9Var;
    }

    @Override // defpackage.la9
    public final int o() {
        return this.g;
    }

    public final int q(int i, boolean z) {
        if (z) {
            return this.f.e(i);
        }
        if (i < this.e - 1) {
            return i + 1;
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public rm6(ArrayList arrayList, w38 w38Var) {
        la9[] la9VarArr = new la9[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            la9VarArr[i2] = ((ag5) obj).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            objArr[i] = ((ag5) obj2).a();
            i++;
        }
        this(la9VarArr, objArr, w38Var);
    }
}
