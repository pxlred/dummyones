package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v98 {
    public final h13 a;
    public boolean c;
    public dp5 h;
    public u98 i;
    public final AtomicReference b = new AtomicReference(null);
    public final gk5 d = new gk5(this, 19);
    public final gs7 e = new gs7((Object) this, (byte) 11);
    public final dr5 f = new dr5(new u98[16]);
    public final Object g = new Object();
    public long j = -1;

    public v98(h13 h13Var) {
        this.a = h13Var;
    }

    public final void a() {
        synchronized (this.g) {
            dr5 dr5Var = this.f;
            Object[] objArr = dr5Var.X;
            int i = dr5Var.Z;
            for (int i2 = 0; i2 < i; i2++) {
                u98 u98Var = (u98) objArr[i2];
                u98Var.c().a();
                u98Var.a().a();
                u98Var.n.a();
                u98Var.p.a();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.g) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                List list = null;
                List listSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        pf1.b("Unexpected notification");
                        ju1.j();
                        return false;
                    }
                    List list2 = (List) obj;
                    Set set3 = (Set) list2.get(0);
                    if (list2.size() == 2) {
                        listSubList = list2.get(1);
                    } else if (list2.size() > 2) {
                        listSubList = list2.subList(1, list2.size());
                    }
                    set2 = set3;
                    list = listSubList;
                }
                while (!atomicReference.compareAndSet(obj, list)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set = set2;
                break;
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.g) {
                dr5 dr5Var = this.f;
                Object[] objArr = dr5Var.X;
                int i = dr5Var.Z;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((u98) objArr[i2]).d(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, h13 h13Var, f13 f13Var) {
        dr5 dr5Var;
        Object obj2;
        u98 u98Var;
        boolean z;
        u98 u98Var2;
        long j;
        long j2;
        u98 u98Var3;
        z88 lf9Var;
        long j3;
        hq5 hq5Var;
        int i;
        long j4;
        hq5 hq5Var2;
        long jD = jl8.d();
        synchronized (this.g) {
            dr5Var = this.f;
            Object[] objArr = dr5Var.X;
            int i2 = dr5Var.Z;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((u98) obj2).a == h13Var) {
                    break;
                } else {
                    i3++;
                }
            }
            u98Var = (u98) obj2;
            z = true;
            if (u98Var == null) {
                h13Var.getClass();
                eh9.U(1, h13Var);
                u98Var = new u98(h13Var);
                dr5Var.b(u98Var);
            }
            u98Var2 = this.i;
            j = this.j;
        }
        long j5 = dr5Var;
        if (j != -1) {
            j5 = dr5Var;
            if (j != jD) {
                String name = Thread.currentThread().getName();
                StringBuilder sbM = um2.m(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
                sbM.append(jD);
                sbM.append(", name=");
                sbM.append(name);
                sbM.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
                qt6.a(sbM.toString());
                j5 = sbM;
            }
        }
        try {
            synchronized (this.g) {
                try {
                    this.i = u98Var;
                    this.j = jD;
                } catch (Throwable th) {
                    th = th;
                    j2 = j5;
                }
            }
            gs7 gs7Var = this.e;
            Object obj3 = u98Var.b;
            hq5 hq5Var3 = u98Var.c;
            int i4 = u98Var.d;
            u98Var.b = obj;
            u98Var.c = (hq5) u98Var.a().g(obj);
            if (u98Var.d == -1) {
                u98Var.d = Long.hashCode(g98.h().g());
            }
            a33 a33Var = u98Var.j;
            dr5 dr5VarA = o98.a();
            try {
                dr5VarA.b(a33Var);
                if (gs7Var == null) {
                    f13Var.a();
                    u98Var3 = u98Var;
                } else {
                    z88 z88Var = (z88) g98.b.s();
                    if (z88Var instanceof lf9) {
                        u98Var3 = u98Var;
                        if (((lf9) z88Var).t == jl8.d()) {
                            h13 h13Var2 = ((lf9) z88Var).r;
                            h13 h13Var3 = ((lf9) z88Var).s;
                            try {
                                ((lf9) z88Var).r = g98.i(gs7Var, h13Var2, true);
                                ((lf9) z88Var).s = h13Var3;
                                f13Var.a();
                                ((lf9) z88Var).r = h13Var2;
                                ((lf9) z88Var).s = h13Var3;
                            } catch (Throwable th2) {
                                ((lf9) z88Var).r = h13Var2;
                                ((lf9) z88Var).s = h13Var3;
                                throw th2;
                            }
                        }
                    } else {
                        u98Var3 = u98Var;
                    }
                    if (z88Var == null || (z88Var instanceof yq5)) {
                        lf9Var = new lf9(z88Var instanceof yq5 ? (yq5) z88Var : null, gs7Var, null, true, false);
                    } else {
                        lf9Var = z88Var.u(gs7Var);
                    }
                    try {
                        z88 z88VarJ = lf9Var.j();
                        try {
                            f13Var.a();
                            z88.q(z88VarJ);
                            lf9Var.c();
                        } catch (Throwable th3) {
                            try {
                                z88.q(z88VarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    lf9Var.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    dr5VarA.k(dr5VarA.Z - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                dr5VarA.k(dr5VarA.Z - 1);
                u98 u98Var4 = u98Var3;
                Object obj4 = u98Var4.b;
                obj4.getClass();
                int i5 = u98Var4.d;
                hq5 hq5Var4 = u98Var4.c;
                if (hq5Var4 != null) {
                    try {
                        long[] jArr = hq5Var4.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j6 = jArr[i6];
                                boolean z2 = z;
                                hq5 hq5Var5 = hq5Var4;
                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j6 & 255) < 128) {
                                            i = i8;
                                            int i9 = (i6 << 3) + i;
                                            j4 = j6;
                                            hq5Var2 = hq5Var5;
                                            Object obj5 = hq5Var2.b[i9];
                                            j3 = j;
                                            try {
                                                boolean z3 = hq5Var2.c[i9] != i5 ? z2 : false;
                                                if (z3) {
                                                    u98Var4.f(obj4, obj5);
                                                }
                                                if (z3) {
                                                    hq5Var2.f(i9);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = j3;
                                                synchronized (this.g) {
                                                    this.i = u98Var2;
                                                    this.j = j2;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            i = i8;
                                            j4 = j6;
                                            hq5Var2 = hq5Var5;
                                            j3 = j;
                                        }
                                        i8 = i + 1;
                                        long j7 = j3;
                                        hq5Var5 = hq5Var2;
                                        j6 = j4 >> 8;
                                        j = j7;
                                    }
                                    hq5Var = hq5Var5;
                                    j3 = j;
                                    if (i7 != 8) {
                                        break;
                                    }
                                } else {
                                    hq5Var = hq5Var5;
                                    j3 = j;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                hq5Var4 = hq5Var;
                                z = z2;
                                j = j3;
                            }
                        } else {
                            j3 = j;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j3 = j;
                        j2 = j3;
                        synchronized (this.g) {
                        }
                    }
                }
                u98Var4.b = obj3;
                u98Var4.c = hq5Var3;
                u98Var4.d = i4;
                synchronized (this.g) {
                    this.i = u98Var2;
                    this.j = j3;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            j2 = j;
        }
    }

    public final void d() {
        gk5 gk5Var = this.d;
        g98.b(g98.a);
        synchronized (g98.c) {
            g98.h = i81.a1(gk5Var, g98.h);
        }
        this.h = new dp5(gk5Var, (byte) 5);
    }
}
