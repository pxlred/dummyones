package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ec7 extends vt8 implements x13 {
    public List i0;
    public List j0;
    public List k0;
    public uq5 l0;
    public uq5 m0;
    public uq5 n0;
    public Set o0;
    public uq5 p0;
    public byte q0;
    public /* synthetic */ ql5 r0;
    public final /* synthetic */ fc7 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec7(fc7 fc7Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.s0 = fc7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(fc7 fc7Var, List list, List list2, List list3, uq5 uq5Var, uq5 uq5Var2, uq5 uq5Var3, uq5 uq5Var4) {
        char c;
        long j;
        long j2;
        synchronized (fc7Var.c) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i = 0; i < size; i++) {
                    fg1 fg1Var = (fg1) list3.get(i);
                    fg1Var.a();
                    fc7Var.L(fg1Var);
                }
                list3.clear();
                Object[] objArr = uq5Var.b;
                long[] jArr = uq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    j = 255;
                    while (true) {
                        long j3 = jArr[i2];
                        c = 7;
                        j2 = -9187201950435737472L;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j3 & 255) < 128) {
                                    fg1 fg1Var2 = (fg1) objArr[(i2 << 3) + i4];
                                    fg1Var2.a();
                                    fc7Var.L(fg1Var2);
                                }
                                j3 >>= 8;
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
                } else {
                    c = 7;
                    j = 255;
                    j2 = -9187201950435737472L;
                }
                uq5Var.b();
                Object[] objArr2 = uq5Var2.b;
                long[] jArr2 = uq5Var2.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr2[i5];
                        if ((((~j4) << c) & j4 & j2) != j2) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j4 & j) < 128) {
                                    ((fg1) objArr2[(i5 << 3) + i7]).g();
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            } else if (i5 == length2) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                uq5Var2.b();
                uq5Var3.b();
                Object[] objArr3 = uq5Var4.b;
                long[] jArr3 = uq5Var4.a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j5 = jArr3[i8];
                        if ((((~j5) << c) & j5 & j2) != j2) {
                            int i9 = 8 - ((~(i8 - length3)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j5 & j) < 128) {
                                    fg1 fg1Var3 = (fg1) objArr3[(i8 << 3) + i10];
                                    fg1Var3.a();
                                    fc7Var.L(fg1Var3);
                                }
                                j5 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            } else if (i8 == length3) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                uq5Var4.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void t(List list, fc7 fc7Var) {
        list.clear();
        synchronized (fc7Var.c) {
            try {
                ArrayList arrayList = fc7Var.k;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    list.add((pn5) arrayList.get(i));
                }
                fc7Var.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        ec7 ec7Var = new ec7(this.s0, (ek1) obj3);
        ec7Var.r0 = (ql5) obj2;
        ec7Var.q(dj9.a);
        return jm1.X;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0126 -> B:44:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01de -> B:12:0x0093). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ql5 ql5Var;
        uq5 uq5Var;
        uq5 uq5Var2;
        List list;
        Set set;
        List list2;
        uq5 uq5Var3;
        List list3;
        uq5 uq5Var4;
        List list4;
        uq5 uq5Var5;
        List list5;
        uq5 uq5Var6;
        fc7 fc7Var;
        fc7 fc7Var2;
        Object objO;
        dt0 dt0Var;
        jm1 jm1Var;
        ql5 ql5Var2;
        lq5 lq5Var;
        jm1 jm1Var2 = jm1.X;
        byte b = this.q0;
        byte b2 = 2;
        byte b3 = 1;
        if (b == 0) {
            x32.R(obj);
            ql5Var = this.r0;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            uq5 uq5Var7 = lp7.a;
            uq5Var = new uq5();
            uq5 uq5Var8 = new uq5();
            uq5 uq5Var9 = new uq5();
            mp7 mp7Var = new mp7(uq5Var9);
            uq5Var2 = new uq5();
            list = arrayList;
            set = mp7Var;
            list2 = arrayList2;
            uq5Var3 = uq5Var9;
            list3 = arrayList3;
            uq5Var4 = uq5Var8;
            fc7Var2 = this.s0;
            sj8 sj8Var = fc7.z;
            synchronized (fc7Var2.c) {
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                uq5 uq5Var10 = this.p0;
                set = this.o0;
                uq5Var3 = this.n0;
                uq5Var4 = this.m0;
                uq5Var = this.l0;
                list3 = this.k0;
                list2 = this.j0;
                list = this.i0;
                ql5 ql5Var3 = this.r0;
                x32.R(obj);
                uq5Var2 = uq5Var10;
                ql5Var = ql5Var3;
                fc7 fc7Var3 = this.s0;
                sj8 sj8Var2 = fc7.z;
                synchronized (fc7Var3.c) {
                    try {
                        tq5 tq5Var = fc7Var3.l;
                        if (tq5Var.e != 0) {
                            lq5 lq5VarB = yo5.b(tq5Var);
                            fc7Var3.l.a();
                            ya4 ya4Var = fc7Var3.m;
                            ((tq5) ya4Var.X).a();
                            ((tq5) ya4Var.Y).a();
                            fc7Var3.o.a();
                            lq5Var = new lq5(lq5VarB.b);
                            Object[] objArr = lq5VarB.a;
                            jm1Var = jm1Var2;
                            int i = 0;
                            for (int i2 = lq5VarB.b; i < i2; i2 = i2) {
                                int i3 = i;
                                pn5 pn5Var = (pn5) objArr[i];
                                lq5Var.a(new g76(pn5Var, fc7Var3.n.g(pn5Var)));
                                i = i3 + 1;
                                ql5Var = ql5Var;
                            }
                            ql5Var2 = ql5Var;
                            fc7Var3.n.a();
                        } else {
                            jm1Var = jm1Var2;
                            ql5Var2 = ql5Var;
                            lq5Var = kx5.b;
                            lq5Var.getClass();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Object[] objArr2 = lq5Var.a;
                int i4 = lq5Var.b;
                for (int i5 = 0; i5 < i4; i5++) {
                    g76 g76Var = (g76) objArr2[i5];
                }
                z44 z44Var = this.s0.b;
                ((ny) z44Var.Y).set(0);
                ((r81) z44Var.Z).s(new lj5((byte) 19));
                jm1Var2 = jm1Var;
                ql5Var = ql5Var2;
                b2 = 2;
                b3 = 1;
                fc7Var2 = this.s0;
                sj8 sj8Var3 = fc7.z;
                synchronized (fc7Var2.c) {
                }
                fc7 fc7Var4 = this.s0;
                this.r0 = ql5Var;
                this.i0 = list;
                this.j0 = list2;
                this.k0 = list3;
                this.l0 = uq5Var;
                this.m0 = uq5Var4;
                this.n0 = uq5Var3;
                this.o0 = set;
                this.p0 = uq5Var2;
                this.q0 = b3;
                if (fc7Var4.C()) {
                    objO = dj9.a;
                } else {
                    dt0 dt0Var2 = new dt0(b3, a52.N(this));
                    dt0Var2.q();
                    synchronized (fc7Var4.c) {
                        if (fc7Var4.C()) {
                            dt0Var = dt0Var2;
                        } else {
                            fc7Var4.r = dt0Var2;
                            dt0Var = null;
                        }
                    }
                    if (dt0Var != null) {
                        dt0Var.u(dj9.a);
                    }
                    objO = dt0Var2.o();
                    if (objO != jm1.X) {
                        objO = dj9.a;
                    }
                }
                if (objO != jm1Var2) {
                    List list6 = list;
                    uq5Var5 = uq5Var;
                    uq5Var6 = uq5Var2;
                    list4 = list3;
                    list5 = list6;
                    Set set2 = set;
                    uq5 uq5Var11 = uq5Var4;
                    uq5 uq5Var12 = uq5Var3;
                    fc7Var = this.s0;
                    sj8 sj8Var4 = fc7.z;
                    if (fc7Var.K()) {
                        List list7 = list4;
                        uq5Var2 = uq5Var6;
                        uq5Var = uq5Var5;
                        list = list5;
                        list3 = list7;
                        uq5Var3 = uq5Var12;
                        uq5Var4 = uq5Var11;
                        set = set2;
                        fc7Var2 = this.s0;
                        sj8 sj8Var32 = fc7.z;
                        synchronized (fc7Var2.c) {
                        }
                    } else {
                        dc7 dc7Var = new dc7(this.s0, uq5Var12, uq5Var6, list5, list2, uq5Var5, list4, uq5Var11, set2);
                        this.r0 = ql5Var;
                        this.i0 = list5;
                        this.j0 = list2;
                        this.k0 = list4;
                        this.l0 = uq5Var5;
                        this.m0 = uq5Var11;
                        this.n0 = uq5Var12;
                        this.o0 = set2;
                        this.p0 = uq5Var6;
                        this.q0 = b2;
                        if (ql5Var.o0(this, dc7Var) != jm1Var2) {
                            List list8 = list4;
                            uq5Var2 = uq5Var6;
                            uq5Var = uq5Var5;
                            list = list5;
                            list3 = list8;
                            uq5Var3 = uq5Var12;
                            uq5Var4 = uq5Var11;
                            set = set2;
                            fc7 fc7Var32 = this.s0;
                            sj8 sj8Var22 = fc7.z;
                            synchronized (fc7Var32.c) {
                            }
                        }
                    }
                }
                return jm1Var2;
            }
            uq5 uq5Var13 = this.p0;
            set = this.o0;
            uq5Var3 = this.n0;
            uq5Var4 = this.m0;
            uq5 uq5Var14 = this.l0;
            List list9 = this.k0;
            list2 = this.j0;
            List list10 = this.i0;
            ql5 ql5Var4 = this.r0;
            x32.R(obj);
            uq5Var6 = uq5Var13;
            ql5Var = ql5Var4;
            list4 = list9;
            list5 = list10;
            uq5Var5 = uq5Var14;
            Set set22 = set;
            uq5 uq5Var112 = uq5Var4;
            uq5 uq5Var122 = uq5Var3;
            fc7Var = this.s0;
            sj8 sj8Var42 = fc7.z;
            if (fc7Var.K()) {
            }
        }
    }
}
