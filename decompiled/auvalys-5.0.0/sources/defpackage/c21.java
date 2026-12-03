package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c21 {
    public final ty0 a;
    public final z11 b;
    public final List c;
    public final y44 d;
    public final fc2 e;
    public final a21 f;
    public final int g;
    public final int h;
    public final List i;
    public final y44 j;
    public final sw8 k;
    public final String[] l;
    public final String[] m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023e  */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c21(ty0 ty0Var, z11 z11Var) {
        int i;
        int i2;
        ?? arrayList;
        py0 py0Var;
        y44 y44VarA;
        String strM;
        int iD;
        List list;
        y44 y44Var;
        fc2 fc2Var;
        double d;
        int i3;
        double d2;
        ArrayList arrayList2;
        z11Var.getClass();
        this.a = ty0Var;
        this.b = z11Var;
        List<z01> listA1 = ty0Var.g;
        List list2 = z11Var.d;
        list2.getClass();
        if (!list2.isEmpty()) {
            for (pz0 pz0Var : i81.k1(list2, new vv2((byte) 19))) {
                long j = pz0Var.b;
                long j2 = pz0Var.a;
                if (j > j2) {
                    ArrayList arrayList3 = new ArrayList();
                    for (z01 z01Var : listA1) {
                        if (z01Var.b > j2) {
                            long j3 = z01Var.a;
                            if (j3 < j) {
                                if (j3 < j2) {
                                    arrayList3.add(z01.a(z01Var, 0L, j2, 5));
                                }
                                if (z01Var.b > j) {
                                    arrayList2 = arrayList3;
                                    arrayList2.add(z01.a(z01Var, j, 0L, 6));
                                    arrayList3 = arrayList2;
                                }
                            }
                        }
                        arrayList2 = arrayList3;
                        arrayList2.add(z01Var);
                        arrayList3 = arrayList2;
                    }
                    listA1 = i81.a1(new z01(pz0Var.a, pz0Var.b, pz0Var.c), arrayList3);
                }
            }
            List<z01> listK1 = i81.k1(listA1, new vv2((byte) 20));
            ArrayList arrayList4 = new ArrayList();
            for (z01 z01Var2 : listK1) {
                z01 z01Var3 = (z01) i81.S0(arrayList4);
                if (z01Var3 != null) {
                    long j4 = z01Var3.b;
                    if (tt3.o0(z01Var3.c, z01Var2.c) && j4 >= z01Var2.a) {
                        arrayList4.set(arrayList4.size() - 1, z01.a(z01Var3, 0L, Math.max(j4, z01Var2.b), 5));
                    }
                }
                arrayList4.add(z01Var2);
            }
            listA1 = arrayList4;
        }
        this.c = listA1;
        y44 y44Var2 = this.a.c;
        y44 y44VarA2 = y44Var2 != null ? y44Var2.a(this.b.a) : null;
        this.d = y44VarA2;
        hc2 hc2Var = hc2.a;
        int i4 = this.b.a;
        int i5 = 0;
        int i6 = 7;
        ps3 ps3Var = new ps3(0, 7, 1);
        ArrayList arrayList5 = new ArrayList(j81.r0(ps3Var, 10));
        Iterator it = ps3Var.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            int i7 = i5;
            if (!os3Var.Z) {
                Iterator it2 = arrayList5.iterator();
                if (!it2.hasNext()) {
                    ju1.p();
                    throw null;
                }
                double dMax = ((fc2) it2.next()).c;
                while (it2.hasNext()) {
                    dMax = Math.max(dMax, ((fc2) it2.next()).c);
                }
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                int i8 = i7;
                while (i8 < size) {
                    Object obj = arrayList5.get(i8);
                    i8++;
                    if (((fc2) obj).c >= dMax - 1.0E-9d) {
                        arrayList6.add(obj);
                    }
                }
                o22 o22Var = new o22((byte) 19);
                o22 o22Var2 = new o22((byte) 20);
                h13[] h13VarArr = new h13[2];
                h13VarArr[i7] = o22Var;
                h13VarArr[1] = o22Var2;
                fc2 fc2Var2 = (fc2) i81.J0(i81.k1(arrayList6, eh9.c0(h13VarArr)));
                this.e = fc2Var2;
                a21 a21Var = this.b.e;
                a21 a21Var2 = a21.Z;
                a21Var = a21Var == null ? (fc2Var2.d < 0.75d || fc2Var2.e < 0.75d) ? a21Var2 : a21.X : a21Var;
                this.f = a21Var;
                int iOrdinal = a21Var.ordinal();
                if (iOrdinal == 0) {
                    z11 z11Var2 = this.b;
                    i = z11Var2.f ? z11Var2.b : fc2Var2.a;
                } else if (iOrdinal == 1) {
                    i = i7;
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        throw null;
                    }
                    i = this.b.b;
                }
                this.g = i;
                z11 z11Var3 = this.b;
                a21 a21Var3 = a21.Y;
                if (a21Var == a21Var3) {
                    int i9 = z11Var3.a;
                    y44 y44Var3 = this.d;
                    if (y44Var3 != null) {
                        hc2 hc2Var2 = hc2.a;
                        int i10 = y44Var3.b ? 9 : i7;
                        char[] cArr = np5.a;
                        iD = np5.d(i10 - y44Var3.a);
                        if (iD > 6) {
                            iD -= 12;
                        }
                    } else {
                        iD = i7;
                    }
                    i2 = i9 + iD;
                } else {
                    i2 = z11Var3.a - i;
                }
                this.h = i2;
                if (a21Var == a21Var2) {
                    arrayList = this.c;
                } else {
                    arrayList = new ArrayList(this.c.size());
                    for (z01 z01Var4 : this.c) {
                        z01 z01Var5 = (z01) i81.S0(arrayList);
                        if (z01Var5 != null) {
                            long j5 = z01Var5.b;
                            long j6 = z01Var4.a;
                            py0 py0Var2 = z01Var4.c;
                            if (j5 == j6 && (py0Var = z01Var5.c) != null && py0Var2 != null) {
                                hc2 hc2Var3 = hc2.a;
                                if (hc2.b(py0Var.c(this.h)).equals(hc2.b(py0Var2.c(this.h)))) {
                                    arrayList.set(arrayList.size() - 1, z01.a(z01Var5, 0L, z01Var4.b, 5));
                                }
                            }
                        }
                        arrayList.add(z01Var4);
                    }
                }
                this.i = arrayList;
                if (this.f == a21Var3) {
                    y44 y44Var4 = this.a.c;
                    y44VarA = y44Var4 != null ? y44Var4.a(this.h) : null;
                } else {
                    y44VarA = this.d;
                }
                this.j = y44VarA;
                this.k = new sw8(new x6(this, (byte) 22));
                int size2 = arrayList.size();
                String[] strArr = new String[size2];
                for (int i11 = i7; i11 < size2; i11++) {
                    strArr[i11] = b((z01) this.i.get(i11));
                }
                this.l = strArr;
                int size3 = this.i.size();
                String[] strArr2 = new String[size3];
                for (int i12 = i7; i12 < size3; i12++) {
                    z01 z01Var6 = (z01) this.i.get(i12);
                    if (z01Var6.c != null) {
                        hc2 hc2Var4 = hc2.a;
                        long j7 = z01Var6.b - z01Var6.a;
                        double d3 = this.a.f;
                        strM = ((double) j7) < (((30.0d > d3 ? 1 : (30.0d == d3 ? 0 : -1)) > 0 || (d3 > 300.0d ? 1 : (d3 == 300.0d ? 0 : -1)) > 0) ? 500.0d : 60000.0d / d3) * 0.9d ? u06.m("-", this.l[i12]) : this.l[i12];
                    }
                    strArr2[i12] = strM;
                }
                this.m = strArr2;
                return;
            }
            int iNextInt = os3Var.nextInt();
            hc2 hc2Var5 = hc2.a;
            int i13 = i4 - iNextInt;
            int i14 = -iNextInt;
            gc2 gc2Var = gc2.Z;
            if (y44VarA2 != null) {
                y44 y44VarA3 = y44VarA2.a(i14);
                int i15 = y44VarA3.a;
                boolean z = y44VarA3.b;
                if ((!z && i15 == 0) || (z && i15 == 9)) {
                    gc2Var = gc2.X;
                } else if ((!z && i15 == i6) || (z && i15 == 4)) {
                    gc2Var = gc2.Y;
                }
            }
            gc2 gc2Var2 = gc2Var;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : listA1) {
                z01 z01Var7 = (z01) obj2;
                int i16 = i13;
                if (z01Var7.c != null && z01Var7.b > z01Var7.a) {
                    arrayList7.add(obj2);
                }
                i13 = i16;
            }
            int i17 = i13;
            if (arrayList7.isEmpty()) {
                fc2Var = new fc2(iNextInt, gc2Var2, 0.0d, 0.0d, 0.0d);
                list = listA1;
                y44Var = y44VarA2;
            } else {
                int size4 = arrayList7.size();
                double d4 = 0.0d;
                int i18 = i7;
                int i19 = i18;
                double d5 = 0.0d;
                double d6 = 0.0d;
                double d7 = 0.0d;
                double d8 = 0.0d;
                while (i19 < size4) {
                    int i20 = i19 + 1;
                    z01 z01Var8 = (z01) arrayList7.get(i19);
                    py0 py0Var3 = z01Var8.c;
                    py0Var3.getClass();
                    int i21 = i17;
                    py0 py0VarB = hc2.b(py0Var3.c(i21));
                    List list3 = listA1;
                    y44 y44Var5 = y44VarA2;
                    py0 py0Var4 = new py0(py0VarB.a, py0VarB.b.a(), -1);
                    if (hc2.b.contains(py0Var4)) {
                        d = 1.0d;
                    } else {
                        if (py0Var4.equals(hc2.a(hc2Var5, 5, null, 6))) {
                            i3 = i21;
                            d = 0.9d;
                        } else if (py0Var4.equals(hc2.a(hc2Var5, 11, f17.i0, 4))) {
                            i3 = i21;
                            d = 0.75d;
                        } else {
                            d = 0.25d;
                        }
                        d2 = d;
                        double d9 = z01Var8.b - z01Var8.a;
                        d6 += d9;
                        d5 = (d9 * d2) + d5;
                        d8 = d2 >= 0.75d ? d8 + d9 : d8;
                        d7 += d2;
                        if (d2 < 0.75d) {
                            i18++;
                        }
                        i17 = i3;
                        i19 = i20;
                        listA1 = list3;
                        y44VarA2 = y44Var5;
                    }
                    i3 = i21;
                    d2 = d;
                    double d92 = z01Var8.b - z01Var8.a;
                    d6 += d92;
                    d5 = (d92 * d2) + d5;
                    if (d2 >= 0.75d) {
                    }
                    d7 += d2;
                    if (d2 < 0.75d) {
                    }
                    i17 = i3;
                    i19 = i20;
                    listA1 = list3;
                    y44VarA2 = y44Var5;
                }
                list = listA1;
                y44Var = y44VarA2;
                double size5 = arrayList7.size();
                double d10 = ((d7 * 0.5d) / size5) + ((d5 * 0.5d) / d6);
                int iOrdinal2 = gc2Var2.ordinal();
                if (iOrdinal2 == 0) {
                    d4 = 0.03d;
                } else if (iOrdinal2 == 1) {
                    d4 = 0.015d;
                } else if (iOrdinal2 != 2) {
                    k91.d();
                    throw null;
                }
                double d11 = d10 + d4;
                d11 = iNextInt == 0 ? d11 + 0.03d : d11;
                fc2Var = new fc2(iNextInt, gc2Var2, iNextInt > 5 ? d11 - ((iNextInt - 5) * 0.05d) : d11, d8 / d6, i18 / size5);
            }
            arrayList5.add(fc2Var);
            i5 = i7;
            listA1 = list;
            y44VarA2 = y44Var;
            i6 = 7;
        }
    }

    public final int a(long j) {
        List list = this.i;
        int size = list.size() - 1;
        if (size >= 0) {
            int i = 0;
            if (j >= ((z01) list.get(0)).a) {
                while (i < size) {
                    int i2 = ((i + size) + 1) >>> 1;
                    if (((z01) list.get(i2)).a <= j) {
                        i = i2;
                    } else {
                        size = i2 - 1;
                    }
                }
                if (j < ((z01) list.get(i)).b) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final String b(z01 z01Var) {
        z01Var.getClass();
        mp5 mp5VarC = c(z01Var);
        if (mp5VarC == null) {
            return "";
        }
        char[] cArr = np5.a;
        py0 py0Var = mp5VarC.b;
        y44 y44VarB = this.a.b(z01Var.a);
        return np5.f(py0Var, y44VarB != null ? y44VarB.a(this.h) : null);
    }

    public final mp5 c(z01 z01Var) {
        z01Var.getClass();
        py0 py0Var = z01Var.c;
        if (py0Var == null) {
            return null;
        }
        py0 py0VarC = py0Var.c(this.h);
        int[] iArr = b21.a;
        a21 a21Var = this.f;
        if (iArr[a21Var.ordinal()] != 3) {
            hc2 hc2Var = hc2.a;
            py0VarC = hc2.b(py0VarC);
        } else if (this.b.c) {
            py0VarC = new py0(py0VarC.a, py0VarC.b.a(), -1);
        }
        return new mp5(a21Var == a21.Y ? py0VarC : py0VarC.c(this.g), py0VarC);
    }
}
