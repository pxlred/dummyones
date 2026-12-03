package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f94 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Object g;
    public final Object h;
    public Object i;

    public f94(p84 p84Var) {
        this.g = p84Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new d94(0, 0));
        this.a = arrayList;
        this.e = -1;
        this.h = new ArrayList();
        this.i = ge2.X;
    }

    public static f94 a(f94 f94Var, int i, fl flVar, df7 df7Var, int i2) {
        if ((i2 & 1) != 0) {
            i = f94Var.b;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            flVar = (fl) f94Var.h;
        }
        fl flVar2 = flVar;
        if ((i2 & 4) != 0) {
            df7Var = (df7) f94Var.i;
        }
        df7 df7Var2 = df7Var;
        int i4 = f94Var.c;
        int i5 = f94Var.d;
        int i6 = f94Var.e;
        df7Var2.getClass();
        return new f94((e77) f94Var.g, f94Var.a, i3, flVar2, df7Var2, i4, i5, i6);
    }

    public int b() {
        return ((int) Math.sqrt((e() * 1.0d) / this.f)) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hq1 c(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        List list;
        ArrayList arrayList = (ArrayList) this.h;
        if (!((p84) this.g).h) {
            int i5 = this.f;
            int i6 = i * i5;
            int iE = e() - i6;
            if (i5 > iE) {
                i5 = iE;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            if (i5 == ((List) this.i).size()) {
                list = (List) this.i;
            } else {
                ArrayList arrayList2 = new ArrayList(i5);
                for (int i7 = 0; i7 < i5; i7++) {
                    arrayList2.add(new i73(o42.n(1)));
                }
                this.i = arrayList2;
                list = arrayList2;
            }
            return new hq1(i6, list);
        }
        int iB = i / b();
        ArrayList arrayList3 = this.a;
        int iMin = Math.min(iB, arrayList3.size() - 1);
        int iB2 = b() * iMin;
        int iIntValue = ((d94) arrayList3.get(iMin)).a;
        int iG = ((d94) arrayList3.get(iMin)).b;
        int i8 = this.b;
        if (iB2 <= i8 && i8 <= i) {
            iIntValue = this.c;
            iG = this.d;
            iB2 = i8;
        } else if (iMin == this.e && (i2 = i - iB2) < arrayList.size()) {
            iIntValue = ((Number) arrayList.get(i2)).intValue();
            iB2 = i;
            iG = 0;
        }
        if (iB2 % b() == 0) {
            int i9 = i - iB2;
            z = 2 <= i9 && i9 < b();
        }
        if (z) {
            this.e = iMin;
            arrayList.clear();
        }
        if (iB2 > i) {
            jq3.c("currentLine (" + iB2 + ") > lineIndex (" + i + ")");
        }
        while (iB2 < i && iIntValue < e()) {
            if (z) {
                arrayList.add(Integer.valueOf(iIntValue));
            }
            int i10 = 0;
            while (i10 < this.f && iIntValue < e()) {
                if (iG == 0) {
                    i4 = iG;
                    iG = g(iIntValue);
                } else {
                    i4 = 0;
                }
                i10 += iG;
                if (i10 > this.f) {
                    break;
                }
                iIntValue++;
                iG = i4;
            }
            iB2++;
            if (iB2 % b() == 0 && iIntValue < e()) {
                if (arrayList3.size() != iB2 / b()) {
                    jq3.c("invalid starting point");
                }
                arrayList3.add(new d94(iIntValue, iG));
            }
        }
        this.b = i;
        this.c = iIntValue;
        this.d = iG;
        ArrayList arrayList4 = new ArrayList();
        int i11 = 0;
        int i12 = iIntValue;
        while (i11 < this.f && i12 < e()) {
            if (iG == 0) {
                int i13 = iG;
                iG = g(i12);
                i3 = i13;
            } else {
                i3 = 0;
            }
            i11 += iG;
            if (i11 > this.f) {
                break;
            }
            i12++;
            arrayList4.add(new i73(o42.n(iG)));
            iG = i3;
        }
        return new hq1(iIntValue, arrayList4);
    }

    public int d(int i) {
        int i2;
        if (e() <= 0) {
            return 0;
        }
        if (i >= e()) {
            jq3.a("ItemIndex > total count");
        }
        if (!((p84) this.g).h) {
            return i / this.f;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        r55.f0(arrayList.size(), size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int i5 = ((d94) arrayList.get(i2)).a - i;
            if (i5 >= 0) {
                if (i5 <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 < 0) {
            i2 = (-i2) - 2;
        }
        int iB = b() * i2;
        int i6 = ((d94) arrayList.get(i2)).a;
        if (i6 > i) {
            jq3.a("currentItemIndex > itemIndex");
        }
        int i7 = 0;
        while (i6 < i) {
            int i8 = i6 + 1;
            int iG = g(i6);
            i7 += iG;
            int i9 = this.f;
            if (i7 >= i9) {
                if (i7 == i9) {
                    iB++;
                    i7 = 0;
                } else {
                    iB++;
                    i7 = iG;
                }
            }
            if (iB % b() == 0 && iB / b() >= arrayList.size()) {
                arrayList.add(new d94(i8 - (i7 > 0 ? 1 : 0), 0));
            }
            i6 = i8;
        }
        return g(i) + i7 > this.f ? iB + 1 : iB;
    }

    public int e() {
        return ((p84) this.g).g.Y;
    }

    public kg7 f(df7 df7Var) {
        fl flVar = (fl) this.h;
        df7Var.getClass();
        int i = this.b;
        ArrayList arrayList = this.a;
        if (i >= arrayList.size()) {
            qi0.p("Check failed.");
            return null;
        }
        this.f++;
        if (flVar != null) {
            ij2 ij2Var = (ij2) flVar.Z;
            zg3 zg3Var = df7Var.a;
            ij2Var.getClass();
            zg3Var.getClass();
            zg3 zg3Var2 = ij2Var.b.h;
            if (zg3Var.e != zg3Var2.e || !tt3.o0(zg3Var.d, zg3Var2.d)) {
                k91.e("network interceptor ", arrayList.get(i - 1), " must retain the same host and port");
                return null;
            }
            if (this.f != 1) {
                k91.e("network interceptor ", arrayList.get(i - 1), " must call proceed() exactly once");
                return null;
            }
        }
        int i2 = i + 1;
        f94 f94VarA = a(this, i2, null, df7Var, 58);
        at3 at3Var = (at3) arrayList.get(i);
        kg7 kg7VarA = at3Var.a(f94VarA);
        if (kg7VarA == null) {
            throw new NullPointerException("interceptor " + at3Var + " returned null");
        }
        if (flVar != null && i2 < arrayList.size() && f94VarA.f != 1) {
            k91.e("network interceptor ", at3Var, " must call proceed() exactly once");
            return null;
        }
        if (kg7VarA.k0 != null) {
            return kg7VarA;
        }
        k91.e("interceptor ", at3Var, " returned a response with no body");
        return null;
    }

    public int g(int i) {
        e94.b = this.f;
        ht3 ht3VarK = ((p84) this.g).g.k(i);
        int i2 = i - ht3VarK.a;
        return (int) ((i73) ((m84) ht3VarK.c).b.l(e94.a, Integer.valueOf(i2))).a;
    }

    public f94(e77 e77Var, ArrayList arrayList, int i, fl flVar, df7 df7Var, int i2, int i3, int i4) {
        df7Var.getClass();
        this.g = e77Var;
        this.a = arrayList;
        this.b = i;
        this.h = flVar;
        this.i = df7Var;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
