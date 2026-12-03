package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zh5 implements gd5, fd5 {
    public final gd5[] X;
    public final boolean[] Y;
    public final IdentityHashMap Z;
    public final ArrayList h0 = new ArrayList();
    public final HashMap i0 = new HashMap();
    public fd5 j0;
    public tc9 k0;
    public gd5[] l0;
    public xf1 m0;

    public zh5(zh0 zh0Var, long[] jArr, gd5... gd5VarArr) {
        this.X = gd5VarArr;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        this.m0 = new xf1(jd7Var, jd7Var);
        this.Z = new IdentityHashMap();
        this.l0 = new gd5[0];
        this.Y = new boolean[gd5VarArr.length];
        for (int i = 0; i < gd5VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.Y[i] = true;
                this.X[i] = new i99(gd5VarArr[i], j);
            }
        }
    }

    @Override // defpackage.fd5
    public final void a(gd5 gd5Var) {
        ArrayList arrayList = this.h0;
        arrayList.remove(gd5Var);
        if (arrayList.isEmpty()) {
            gd5[] gd5VarArr = this.X;
            int i = 0;
            for (gd5 gd5Var2 : gd5VarArr) {
                i += gd5Var2.l().a;
            }
            sc9[] sc9VarArr = new sc9[i];
            int i2 = 0;
            for (int i3 = 0; i3 < gd5VarArr.length; i3++) {
                tc9 tc9VarL = gd5VarArr[i3].l();
                int i4 = tc9VarL.a;
                int i5 = 0;
                while (i5 < i4) {
                    sc9 sc9VarA = tc9VarL.a(i5);
                    int i6 = sc9VarA.a;
                    jx2[] jx2VarArr = new jx2[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        jx2 jx2Var = sc9VarA.d[i7];
                        ix2 ix2VarA = jx2Var.a();
                        String str = jx2Var.m;
                        gd5[] gd5VarArr2 = gd5VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = jx2Var.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        ix2VarA.a = sb.toString();
                        if (str != null) {
                            ix2VarA.l = i3 + ":" + str;
                        }
                        jx2VarArr[i7] = new jx2(ix2VarA);
                        i7++;
                        gd5VarArr = gd5VarArr2;
                    }
                    gd5[] gd5VarArr3 = gd5VarArr;
                    sc9 sc9Var = new sc9(i3 + ":" + sc9VarA.b, jx2VarArr);
                    this.i0.put(sc9Var, sc9VarA);
                    sc9VarArr[i2] = sc9Var;
                    i5++;
                    i2++;
                    gd5VarArr = gd5VarArr3;
                }
            }
            this.k0 = new tc9(sc9VarArr);
            fd5 fd5Var = this.j0;
            fd5Var.getClass();
            fd5Var.a(this);
        }
    }

    @Override // defpackage.gd5
    public final long b(rl2[] rl2VarArr, boolean[] zArr, in7[] in7VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[rl2VarArr.length];
        int[] iArr3 = new int[rl2VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = rl2VarArr.length;
            identityHashMap = this.Z;
            if (i2 >= length) {
                break;
            }
            in7 in7Var = in7VarArr[i2];
            Integer num = in7Var == null ? null : (Integer) identityHashMap.get(in7Var);
            iArr2[i2] = num == null ? -1 : num.intValue();
            rl2 rl2Var = rl2VarArr[i2];
            if (rl2Var != null) {
                String str = rl2Var.a().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = rl2VarArr.length;
        in7[] in7VarArr2 = new in7[length2];
        in7[] in7VarArr3 = new in7[rl2VarArr.length];
        rl2[] rl2VarArr2 = new rl2[rl2VarArr.length];
        gd5[] gd5VarArr = this.X;
        ArrayList arrayList = new ArrayList(gd5VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < gd5VarArr.length) {
            int i4 = i;
            while (i4 < rl2VarArr.length) {
                in7VarArr3[i4] = iArr2[i4] == i3 ? in7VarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    rl2 rl2Var2 = rl2VarArr[i4];
                    rl2Var2.getClass();
                    iArr = iArr2;
                    sc9 sc9Var = (sc9) this.i0.get(rl2Var2.a());
                    sc9Var.getClass();
                    rl2VarArr2[i4] = new yh5(rl2Var2, sc9Var);
                } else {
                    iArr = iArr2;
                    rl2VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            gd5[] gd5VarArr2 = gd5VarArr;
            int i5 = i3;
            long jB = gd5VarArr2[i3].b(rl2VarArr2, zArr, in7VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jB;
            } else if (jB != j2) {
                qi0.p("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < rl2VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    in7 in7Var2 = in7VarArr3[i6];
                    in7Var2.getClass();
                    in7VarArr2[i6] = in7VarArr3[i6];
                    identityHashMap.put(in7Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    w02.L(in7VarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(gd5VarArr2[i5]);
            }
            i3 = i5 + 1;
            gd5VarArr = gd5VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(in7VarArr2, i7, in7VarArr, i7, length2);
        this.l0 = (gd5[]) arrayList.toArray(new gd5[i7]);
        this.m0 = new xf1(arrayList, x32.T(new xg0((byte) 17), arrayList));
        return j2;
    }

    @Override // defpackage.lx7
    public final long c() {
        return this.m0.c();
    }

    @Override // defpackage.gd5
    public final long d(long j, it7 it7Var) {
        gd5[] gd5VarArr = this.l0;
        return (gd5VarArr.length > 0 ? gd5VarArr[0] : this.X[0]).d(j, it7Var);
    }

    @Override // defpackage.fd5
    public final void e(lx7 lx7Var) {
        fd5 fd5Var = this.j0;
        fd5Var.getClass();
        fd5Var.e(this);
    }

    @Override // defpackage.gd5
    public final void f() {
        for (gd5 gd5Var : this.X) {
            gd5Var.f();
        }
    }

    @Override // defpackage.gd5
    public final long g(long j) {
        long jG = this.l0[0].g(j);
        int i = 1;
        while (true) {
            gd5[] gd5VarArr = this.l0;
            if (i >= gd5VarArr.length) {
                return jG;
            }
            if (gd5VarArr[i].g(jG) != jG) {
                qi0.p("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // defpackage.lx7
    public final boolean h() {
        return this.m0.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r7 = r10;
     */
    @Override // defpackage.gd5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long j() {
        long j;
        gd5 gd5Var;
        gd5[] gd5VarArr = this.l0;
        int length = gd5VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            gd5 gd5Var2 = gd5VarArr[i];
            long j4 = gd5Var2.j();
            if (j4 == j2) {
                j = j2;
                if (j3 != j && gd5Var2.g(j3) != j3) {
                    qi0.p("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                gd5[] gd5VarArr2 = this.l0;
                int length2 = gd5VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (gd5Var = gd5VarArr2[i2]) == gd5Var2) {
                        break;
                    }
                    if (gd5Var.g(j4) != j4) {
                        qi0.p("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
            } else {
                j = j2;
                if (j4 != j3) {
                    qi0.p("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // defpackage.gd5
    public final void k(fd5 fd5Var, long j) {
        this.j0 = fd5Var;
        ArrayList arrayList = this.h0;
        gd5[] gd5VarArr = this.X;
        Collections.addAll(arrayList, gd5VarArr);
        for (gd5 gd5Var : gd5VarArr) {
            gd5Var.k(this, j);
        }
    }

    @Override // defpackage.gd5
    public final tc9 l() {
        tc9 tc9Var = this.k0;
        tc9Var.getClass();
        return tc9Var;
    }

    @Override // defpackage.lx7
    public final boolean m(xu4 xu4Var) {
        ArrayList arrayList = this.h0;
        if (arrayList.isEmpty()) {
            return this.m0.m(xu4Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((gd5) arrayList.get(i)).m(xu4Var);
        }
        return false;
    }

    @Override // defpackage.lx7
    public final long n() {
        return this.m0.n();
    }

    @Override // defpackage.gd5
    public final void o(long j, boolean z) {
        for (gd5 gd5Var : this.l0) {
            gd5Var.o(j, z);
        }
    }

    @Override // defpackage.lx7
    public final void q(long j) {
        this.m0.q(j);
    }
}
