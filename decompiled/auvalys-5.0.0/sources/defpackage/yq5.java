package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class yq5 extends z88 {
    public static final int[] n = new int[0];
    public final h13 e;
    public final h13 f;
    public int g;
    public uq5 h;
    public ArrayList i;
    public d98 j;
    public int[] k;
    public int l;
    public boolean m;

    public yq5(long j, d98 d98Var, h13 h13Var, h13 h13Var2) {
        super(j, d98Var);
        this.e = h13Var;
        this.f = h13Var2;
        this.j = d98.i0;
        this.k = n;
        this.l = 1;
    }

    public final void A(long j) {
        synchronized (g98.c) {
            this.j = this.j.f(j);
        }
    }

    public void B(uq5 uq5Var) {
        this.h = uq5Var;
    }

    public yq5 C(h13 h13Var, h13 h13Var2) {
        eu5 eu5Var;
        if (this.c) {
            qt6.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            qt6.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = g98.c;
        synchronized (obj) {
            long j = g98.e;
            g98.e = j + 1;
            g98.d = g98.d.f(j);
            d98 d98VarD = d();
            r(d98VarD.f(j));
            eu5Var = new eu5(j, g98.a(d98VarD, g() + 1, j), g98.i(h13Var, e(), true), g98.j(h13Var2, i()), this);
        }
        if (this.m || this.c) {
            return eu5Var;
        }
        long jG = g();
        synchronized (obj) {
            long j2 = g98.e;
            g98.e = j2 + 1;
            s(j2);
            g98.d = g98.d.f(g());
        }
        r(g98.a(d(), jG + 1, g()));
        return eu5Var;
    }

    @Override // defpackage.z88
    public final void b() {
        g98.d = g98.d.b(g()).a(this.j);
    }

    @Override // defpackage.z88
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (g98.c) {
            o();
        }
        l();
    }

    @Override // defpackage.z88
    public int h() {
        return this.g;
    }

    @Override // defpackage.z88
    public h13 i() {
        return this.f;
    }

    @Override // defpackage.z88
    public void k() {
        this.l++;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    @Override // defpackage.z88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l() {
        if (this.l <= 0) {
            qt6.a("no pending nested snapshots");
        }
        int i = this.l - 1;
        this.l = i;
        if (i != 0 || this.m) {
            return;
        }
        uq5 uq5VarX = x();
        if (uq5VarX != null) {
            if (this.m) {
                qt6.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long jG = g();
            Object[] objArr = uq5VarX.b;
            long[] jArr = uq5VarX.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (bk8 bk8VarA = ((yj8) objArr[(i2 << 3) + i4]).a(); bk8VarA != null; bk8VarA = bk8VarA.b) {
                                    long j2 = bk8VarA.a;
                                    if (j2 == jG || i81.D0(this.j, Long.valueOf(j2))) {
                                        fs7 fs7Var = g98.a;
                                        bk8VarA.a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.z88
    public void m() {
        if (this.m || this.c) {
            return;
        }
        v();
    }

    @Override // defpackage.z88
    public void n(yj8 yj8Var) {
        uq5 uq5VarX = x();
        if (uq5VarX == null) {
            uq5 uq5Var = lp7.a;
            uq5VarX = new uq5();
            B(uq5VarX);
        }
        uq5VarX.a(yj8Var);
    }

    @Override // defpackage.z88
    public final void p() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            g98.t(this.k[i]);
        }
        o();
    }

    @Override // defpackage.z88
    public void t(int i) {
        this.g = i;
    }

    @Override // defpackage.z88
    public z88 u(h13 h13Var) {
        fu5 fu5Var;
        if (this.c) {
            qt6.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            qt6.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = g98.c;
        synchronized (obj) {
            long j = g98.e;
            g98.e = j + 1;
            g98.d = g98.d.f(j);
            fu5Var = new fu5(j, g98.a(d(), jG + 1, j), g98.i(h13Var, e(), true), this);
        }
        if (this.m || this.c) {
            return fu5Var;
        }
        long jG2 = g();
        synchronized (obj) {
            long j2 = g98.e;
            g98.e = j2 + 1;
            s(j2);
            g98.d = g98.d.f(g());
        }
        r(g98.a(d(), jG2 + 1, g()));
        return fu5Var;
    }

    public final void v() {
        A(g());
        if (this.m || this.c) {
            return;
        }
        long jG = g();
        synchronized (g98.c) {
            long j = g98.e;
            g98.e = j + 1;
            s(j);
            g98.d = g98.d.f(g());
        }
        r(g98.a(d(), jG + 1, g()));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o42 w() {
        HashMap mapM;
        List list;
        uq5 uq5Var;
        long j;
        long j2;
        uq5 uq5VarX = x();
        if (uq5VarX != null) {
            long j3 = g98.j.b;
            mapM = g98.m(j3, this, g98.d.b(j3));
        } else {
            mapM = null;
        }
        ge2 ge2Var = ge2.X;
        synchronized (g98.c) {
            try {
                g98.v(this);
                if (uq5VarX == null || uq5VarX.d == 0) {
                    b();
                    h53 h53Var = g98.j;
                    uq5 uq5Var2 = h53Var.h;
                    g98.u(h53Var, g98.a);
                    if (uq5Var2 == null || !uq5Var2.h()) {
                        list = ge2Var;
                        uq5Var = null;
                    } else {
                        list = g98.h;
                        uq5Var = uq5Var2;
                    }
                } else {
                    h53 h53Var2 = g98.j;
                    o42 o42VarZ = z(g98.e, uq5VarX, mapM, g98.d.b(h53Var2.b));
                    if (!o42VarZ.equals(b98.g)) {
                        return o42VarZ;
                    }
                    b();
                    uq5Var = h53Var2.h;
                    g98.u(h53Var2, g98.a);
                    B(null);
                    h53Var2.h = null;
                    list = g98.h;
                }
                this.m = true;
                if (uq5Var != null) {
                    mp7 mp7Var = new mp7(uq5Var);
                    if (!uq5Var.g()) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ((v13) list.get(i)).l(mp7Var, this);
                        }
                    }
                }
                if (uq5VarX != null && uq5VarX.h()) {
                    mp7 mp7Var2 = new mp7(uq5VarX);
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((v13) list.get(i2)).l(mp7Var2, this);
                    }
                }
                synchronized (g98.c) {
                    try {
                        p();
                        g98.d();
                        if (uq5Var != null) {
                            Object[] objArr = uq5Var.b;
                            long[] jArr = uq5Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                j = 128;
                                while (true) {
                                    long j4 = jArr[i3];
                                    j2 = 255;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j4 & 255) < 128) {
                                                g98.p((yj8) objArr[(i3 << 3) + i5]);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i4 != 8) {
                                            break;
                                        }
                                        if (i3 == length) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else {
                                j = 128;
                                j2 = 255;
                            }
                        }
                        if (uq5VarX != null) {
                            Object[] objArr2 = uq5VarX.b;
                            long[] jArr2 = uq5VarX.a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j5 = jArr2[i6];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j5 & j2) < j) {
                                                g98.p((yj8) objArr2[(i6 << 3) + i8]);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 == length2) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i9 = 0; i9 < size3; i9++) {
                                g98.p((yj8) arrayList.get(i9));
                            }
                        }
                        this.i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return b98.g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public uq5 x() {
        return this.h;
    }

    @Override // defpackage.z88
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public h13 e() {
        return this.e;
    }

    public final o42 z(long j, uq5 uq5Var, HashMap map, d98 d98Var) {
        ArrayList arrayList;
        ArrayList arrayListB1;
        ArrayList arrayList2;
        d98 d98Var2;
        Object[] objArr;
        long[] jArr;
        d98 d98Var3;
        Object[] objArr2;
        long[] jArr2;
        int i;
        long j2;
        ArrayList arrayList3;
        bk8 bk8VarB;
        d98 d98VarE = d().f(g()).e(this.j);
        Object[] objArr3 = uq5Var.b;
        long[] jArr3 = uq5Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            arrayList2 = null;
            arrayListB1 = null;
            while (true) {
                long j3 = jArr3[i2];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            yj8 yj8Var = (yj8) objArr3[(i2 << 3) + i4];
                            jArr2 = jArr3;
                            bk8 bk8VarA = yj8Var.a();
                            i = i4;
                            ArrayList arrayList4 = arrayList2;
                            bk8 bk8VarR = g98.r(bk8VarA, j, d98Var);
                            if (bk8VarR == null) {
                                arrayList3 = arrayListB1;
                                j2 = j3;
                            } else {
                                arrayList3 = arrayListB1;
                                j2 = j3;
                                bk8 bk8VarR2 = g98.r(bk8VarA, g(), d98VarE);
                                if (bk8VarR2 != null && bk8VarR2.a != 1 && !bk8VarR.equals(bk8VarR2)) {
                                    d98Var3 = d98VarE;
                                    bk8 bk8VarR3 = g98.r(bk8VarA, g(), d());
                                    if (bk8VarR3 == null) {
                                        g98.q();
                                        throw null;
                                    }
                                    if (map == null || (bk8VarB = (bk8) map.get(bk8VarR)) == null) {
                                        bk8VarB = yj8Var.b(bk8VarR2, bk8VarR, bk8VarR3);
                                    }
                                    if (bk8VarB == null) {
                                        return new a98(this);
                                    }
                                    if (!bk8VarB.equals(bk8VarR3)) {
                                        if (bk8VarB.equals(bk8VarR)) {
                                            ArrayList arrayList5 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayList5.add(new g76(yj8Var, bk8VarR.b(g())));
                                            arrayListB1 = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayListB1.add(yj8Var);
                                            arrayList2 = arrayList5;
                                        } else {
                                            arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayList2.add(!bk8VarB.equals(bk8VarR2) ? new g76(yj8Var, bk8VarB) : new g76(yj8Var, bk8VarR2.b(g())));
                                        }
                                    }
                                    arrayListB1 = arrayList3;
                                }
                                arrayList2 = arrayList4;
                                arrayListB1 = arrayList3;
                            }
                            d98Var3 = d98VarE;
                            arrayList2 = arrayList4;
                            arrayListB1 = arrayList3;
                        } else {
                            d98Var3 = d98VarE;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i = i4;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i4 = i + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        d98VarE = d98Var3;
                    }
                    d98Var2 = d98VarE;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i3 != 8) {
                        break;
                    }
                } else {
                    d98Var2 = d98VarE;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i2 == length) {
                    arrayList = arrayList2;
                    break;
                }
                i2++;
                jArr3 = jArr;
                objArr3 = objArr;
                d98VarE = d98Var2;
            }
        } else {
            arrayList = null;
            arrayListB1 = null;
        }
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            int size = arrayList2.size();
            for (int i5 = 0; i5 < size; i5++) {
                g76 g76Var = (g76) arrayList2.get(i5);
                yj8 yj8Var2 = (yj8) g76Var.X;
                bk8 bk8Var = (bk8) g76Var.Y;
                bk8Var.a = j;
                synchronized (g98.c) {
                    bk8Var.b = yj8Var2.a();
                    yj8Var2.e(bk8Var);
                }
            }
        }
        if (arrayListB1 != null) {
            int size2 = arrayListB1.size();
            for (int i6 = 0; i6 < size2; i6++) {
                uq5Var.l((yj8) arrayListB1.get(i6));
            }
            ArrayList arrayList6 = this.i;
            if (arrayList6 != null) {
                arrayListB1 = i81.b1(arrayList6, arrayListB1);
            }
            this.i = arrayListB1;
        }
        return b98.g;
    }
}
