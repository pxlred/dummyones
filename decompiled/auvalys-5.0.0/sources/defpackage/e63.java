package defpackage;

import android.util.Log;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e63 implements Closeable {
    public final oo0 X;
    public final Map Y;
    public final Map Z;
    public final ArrayList h0;
    public final ArrayList i0;
    public final im1 j0;
    public final ck1 k0;
    public final r81 l0;
    public final Object m0;
    public volatile boolean n0;
    public cd9 o0;
    public ef7 p0;
    public final f63 q0;
    public final ky r0;
    public ef7 s0;
    public f63 t0;
    public Map u0;
    public Map v0;
    public List w0;
    public cd9 x0;

    public e63(oo0 oo0Var, Map map, Map map2, ArrayList arrayList, ArrayList arrayList2, im1 im1Var, bm1 bm1Var) {
        im1Var.getClass();
        this.X = oo0Var;
        this.Y = map;
        this.Z = map2;
        this.h0 = arrayList;
        this.i0 = arrayList2;
        this.j0 = im1Var;
        ck1 ck1VarH = r55.h(bi1.I(bm1Var, new em1("CXCP-GraphLoop")));
        this.k0 = ck1VarH;
        l0 l0Var = new l0(1, this, e63.class, "finalizeUnprocessedCommands", "finalizeUnprocessedCommands(Ljava/util/List;)V", 0, (byte) 28);
        int i = 2;
        bm0 bm0Var = new bm0(i, this, e63.class, "process", "process(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 3);
        r81 r81Var = new r81();
        r81Var.X = l0Var;
        r81Var.Y = bm0Var;
        r81Var.Z = rw.t(false);
        ek1 ek1Var = null;
        r81Var.h0 = rr5.c(Integer.MAX_VALUE, null, new xn6(r81Var, (byte) 9), 2);
        r81Var.i0 = new et();
        if (!((ky) r81Var.Z).a()) {
            qi0.p("ProcessingQueue cannot be re-started!");
            throw null;
        }
        if (rr5.Y(ck1VarH, null, null, new j9(r81Var, ek1Var, (byte) 29), 3).isCancelled()) {
            r81Var.K(null);
        }
        this.l0 = r81Var;
        this.m0 = new Object();
        this.q0 = new f63();
        this.r0 = rw.t(true);
        this.t0 = new f63();
        this.u0 = he2.X;
        this.v0 = map2;
        this.w0 = arrayList;
    }

    public final void B(List list, int i, w53 w53Var) {
        ef7 ef7Var = this.s0;
        if (ef7Var == null && i == 0) {
            list.remove(i);
            return;
        }
        if (this.r0.b() && ef7Var != null && j(false, r55.Y(ef7Var), w53Var.a)) {
            list.remove(i);
            return;
        }
        if (i > 0) {
            int i2 = i - 1;
            if (((x53) list.get(i2)) instanceof u53) {
                s(list, i2, false);
            } else {
                qi0.p("Check failed.");
            }
        }
    }

    public final boolean E() {
        Boolean boolValueOf;
        cd9 cd9Var = this.x0;
        if (cd9Var == null) {
            return false;
        }
        ef7 ef7Var = this.s0;
        if (ef7Var != null) {
            List listY = r55.Y(ef7Var);
            f63 f63Var = this.t0;
            boolValueOf = Boolean.valueOf(cd9Var.G(true, listY, this.Y, f63Var.a, this.v0, i81.b1(this.w0, f63Var.b)));
        } else {
            boolValueOf = null;
        }
        return tt3.o0(boolValueOf, Boolean.TRUE);
    }

    public final void H(boolean z) {
        this.r0.a = z ? 1 : 0;
        if (z) {
            this.l0.O(q53.b);
        }
    }

    public final void K(cd9 cd9Var) {
        synchronized (this.m0) {
            cd9 cd9Var2 = this.o0;
            this.o0 = cd9Var;
            if (this.n0) {
                ek1 ek1Var = null;
                this.o0 = null;
                if (cd9Var != null) {
                    rr5.Y(this.j0, null, null, new b63(cd9Var, ek1Var, (byte) 1), 3);
                }
                return;
            }
            if (cd9Var2 != cd9Var) {
                this.l0.O(new v53(cd9Var2, cd9Var));
            }
            if (cd9Var == null) {
                int size = this.i0.size();
                for (int i = 0; i < size; i++) {
                    ((a63) this.i0.get(i)).a();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.m0) {
            try {
                if (this.n0) {
                    return;
                }
                this.n0 = true;
                cd9 cd9Var = this.o0;
                Object[] objArr = 0;
                ek1 ek1Var = null;
                if (cd9Var != null) {
                    rr5.Y(this.j0, null, null, new b63(cd9Var, ek1Var, objArr == true ? 1 : 0), 3);
                }
                this.o0 = null;
                this.l0.O(q53.c);
                int size = this.i0.size();
                for (int i = 0; i < size; i++) {
                    ((a63) this.i0.get(i)).b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ef7 ef7Var = (ef7) arrayList.get(i);
            int size2 = i81.b1(this.w0, this.t0.b).size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((cf7) i81.b1(this.w0, this.t0.b).get(i2)).b0(ef7Var);
            }
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            ef7 ef7Var2 = (ef7) arrayList.get(i3);
            int size4 = ef7Var2.d.size();
            for (int i4 = 0; i4 < size4; i4++) {
                ((cf7) ef7Var2.d.get(i4)).b0(ef7Var2);
            }
        }
    }

    public final boolean j(boolean z, List list, Map map) throws Throwable {
        Map mapB;
        cd9 cd9Var = this.x0;
        if (cd9Var == null) {
            return false;
        }
        Map map2 = this.t0.a;
        if (map.isEmpty()) {
            mapB = this.v0;
        } else {
            a65 a65Var = new a65();
            Map map3 = this.u0;
            map3.getClass();
            a65Var.putAll(map3);
            a65Var.putAll(map);
            a65Var.putAll(this.Z);
            mapB = a65Var.b();
        }
        boolean zG = cd9Var.G(z, list, this.Y, map2, mapB, i81.b1(this.w0, this.t0.b));
        if (!zG) {
            if (z) {
                Log.w("CXCP", "Failed to repeat with " + i81.i1(list));
                return zG;
            }
            if (map.isEmpty()) {
                Log.w("CXCP", "Failed to submit capture with " + list);
                return zG;
            }
            Log.w("CXCP", "Failed to trigger with " + i81.i1(list) + " and " + map);
        }
        return zG;
    }

    public final ef7 l() {
        ef7 ef7Var;
        synchronized (this.m0) {
            ef7Var = this.p0;
        }
        return ef7Var;
    }

    public final void p(List list, int i, r53 r53Var, boolean z) {
        if (this.r0.b() && j(false, null, he2.X)) {
            list.remove(i);
            return;
        }
        if (!z || i <= 0) {
            return;
        }
        int i2 = i - 1;
        if (((x53) list.get(i2)) instanceof u53) {
            s(list, i2, false);
        } else {
            qi0.p("Check failed.");
        }
    }

    public final void s(List list, int i, boolean z) {
        int i2;
        int i3 = i;
        while (true) {
            int i4 = 0;
            if (-1 >= i3) {
                if (!z || (i2 = i + 1) >= list.size()) {
                    return;
                }
                x53 x53Var = (x53) list.get(i2);
                if (x53Var instanceof r53) {
                    p(list, i2, (r53) x53Var, false);
                    return;
                } else {
                    if (x53Var instanceof w53) {
                        B(list, i2, (w53) x53Var);
                        return;
                    }
                    return;
                }
            }
            x53 x53Var2 = (x53) list.get(i3);
            if (x53Var2 instanceof u53) {
                ef7 ef7Var = ((u53) x53Var2).a;
                if (j(true, r55.Y(ef7Var), he2.X)) {
                    this.s0 = ef7Var;
                    list.remove(i3);
                    while (i4 < i3) {
                        if (((x53) list.get(i4)) instanceof u53) {
                            list.remove(i4);
                            i3--;
                        } else {
                            i4++;
                        }
                    }
                    return;
                }
            }
            i3--;
        }
    }

    public final String toString() {
        return "GraphLoop(" + this.X + ")";
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00f1 -> B:36:0x00f2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f9 -> B:37:0x00f6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0109 -> B:41:0x010b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(List list, int i, v53 v53Var, ek1 ek1Var) {
        c63 c63Var;
        int i2;
        int i3;
        int i4;
        v53 v53Var2;
        yc7 yc7Var;
        c63 c63Var2;
        int i5;
        List list2;
        List list3;
        yc7 yc7Var2;
        x53 x53Var;
        int i6;
        int i7;
        int i8;
        List list4;
        cd9 cd9Var;
        v53 v53Var3;
        yc7 yc7Var3;
        List list5;
        x53 x53Var2;
        int i9;
        int i10;
        List list6;
        int i11;
        v53 v53Var4;
        yc7 yc7Var4;
        if (ek1Var instanceof c63) {
            c63Var = (c63) ek1Var;
            int i12 = c63Var.s0;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c63Var.s0 = i12 - Integer.MIN_VALUE;
            } else {
                c63Var = new c63(this, ek1Var);
            }
        }
        Object obj = c63Var.q0;
        int i13 = c63Var.s0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i13 == 0) {
            x32.R(obj);
            yc7 yc7Var5 = new yc7();
            yc7Var5.X = 1;
            list.remove(i);
            i2 = i;
            i3 = i2;
            i4 = i3;
            v53Var2 = v53Var;
            yc7Var = yc7Var5;
            c63Var2 = c63Var;
            i5 = 0;
            list2 = list;
            list3 = list2;
            if (i5 < i2) {
            }
            return jm1Var;
        }
        if (i13 != 1) {
            if (i13 != 2) {
                if (i13 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yc7Var4 = c63Var.j0;
                v53Var4 = c63Var.i0;
                list3 = c63Var.h0;
                x32.R(obj);
                yc7Var = yc7Var4;
                v53Var2 = v53Var4;
                this.x0 = v53Var2.b;
                if (!E()) {
                    ef7 ef7Var = this.s0;
                    if (ef7Var != null) {
                        list3.add(0, new u53(ef7Var));
                        if (yc7Var.X == 1) {
                            list3.add(q53.b);
                        }
                    }
                    this.s0 = null;
                }
                return dj9Var;
            }
            i2 = c63Var.p0;
            i8 = c63Var.o0;
            i7 = c63Var.n0;
            i6 = c63Var.m0;
            List list7 = c63Var.k0;
            yc7Var2 = c63Var.j0;
            v53Var2 = c63Var.i0;
            list4 = c63Var.h0;
            x32.R(obj);
            int i14 = i6;
            i5 = i8;
            int i15 = i14;
            list2 = list7;
            i4 = i7;
            yc7Var = yc7Var2;
            yc7Var.X++;
            int i16 = i15;
            c63Var2 = c63Var;
            list3 = list4;
            i3 = i16;
            boolean z = true;
            if (z) {
                i5++;
            } else {
                list2.remove(i5);
                i2--;
            }
            if (i5 < i2) {
                x53Var = (x53) list2.get(i5);
                if (x53Var instanceof v53) {
                    v53 v53Var5 = (v53) x53Var;
                    cd9 cd9Var2 = v53Var5.a;
                    if (cd9Var2 != null) {
                        c63Var2.h0 = list3;
                        c63Var2.i0 = v53Var2;
                        c63Var2.j0 = yc7Var;
                        c63Var2.k0 = list2;
                        c63Var2.l0 = v53Var5;
                        c63Var2.m0 = i3;
                        c63Var2.n0 = i4;
                        c63Var2.o0 = i5;
                        c63Var2.p0 = i2;
                        c63Var2.s0 = 1;
                        cd9Var2.D();
                        if (dj9Var != jm1Var) {
                            yc7Var3 = yc7Var;
                            x53Var2 = x53Var;
                            v53Var3 = v53Var2;
                            i10 = i4;
                            list6 = list3;
                            c63Var = c63Var2;
                            i9 = i3;
                            i11 = i5;
                            list5 = list2;
                            x53 x53Var3 = x53Var2;
                            i7 = i10;
                            v53Var2 = v53Var3;
                            yc7Var2 = yc7Var3;
                            x53Var = x53Var3;
                            list2 = list5;
                            i6 = i9;
                            i8 = i11;
                            list4 = list6;
                            cd9Var = ((v53) x53Var).b;
                            if (cd9Var != null) {
                                c63Var.h0 = list4;
                                c63Var.i0 = v53Var2;
                                c63Var.j0 = yc7Var2;
                                c63Var.k0 = list2;
                                c63Var.l0 = null;
                                c63Var.m0 = i6;
                                c63Var.n0 = i7;
                                c63Var.o0 = i8;
                                c63Var.p0 = i2;
                                c63Var.s0 = 2;
                                cd9Var.D();
                                if (dj9Var != jm1Var) {
                                    list7 = list2;
                                    int i142 = i6;
                                    i5 = i8;
                                    int i152 = i142;
                                    list2 = list7;
                                    i4 = i7;
                                    yc7Var = yc7Var2;
                                    yc7Var.X++;
                                    int i162 = i152;
                                    c63Var2 = c63Var;
                                    list3 = list4;
                                    i3 = i162;
                                    boolean z2 = true;
                                    if (z2) {
                                    }
                                    if (i5 < i2) {
                                    }
                                }
                            } else {
                                int i17 = i6;
                                i5 = i8;
                                i152 = i17;
                                i4 = i7;
                                yc7Var = yc7Var2;
                                yc7Var.X++;
                                int i1622 = i152;
                                c63Var2 = c63Var;
                                list3 = list4;
                                i3 = i1622;
                                boolean z22 = true;
                                if (z22) {
                                }
                                if (i5 < i2) {
                                }
                            }
                        }
                    } else {
                        int i18 = i3;
                        list4 = list3;
                        c63Var = c63Var2;
                        i8 = i5;
                        i6 = i18;
                        yc7Var2 = yc7Var;
                        i7 = i4;
                        cd9Var = ((v53) x53Var).b;
                        if (cd9Var != null) {
                        }
                    }
                } else {
                    z22 = false;
                    if (z22) {
                    }
                    if (i5 < i2) {
                        cd9 cd9Var3 = v53Var2.a;
                        if (cd9Var3 != null) {
                            c63Var2.h0 = list3;
                            c63Var2.i0 = v53Var2;
                            c63Var2.j0 = yc7Var;
                            c63Var2.k0 = null;
                            c63Var2.l0 = null;
                            c63Var2.m0 = i3;
                            c63Var2.s0 = 3;
                            cd9Var3.D();
                            if (dj9Var != jm1Var) {
                                v53Var4 = v53Var2;
                                yc7Var4 = yc7Var;
                                yc7Var = yc7Var4;
                                v53Var2 = v53Var4;
                            }
                        }
                        this.x0 = v53Var2.b;
                        if (!E()) {
                        }
                        return dj9Var;
                    }
                }
            }
            return jm1Var;
        }
        i2 = c63Var.p0;
        i11 = c63Var.o0;
        i10 = c63Var.n0;
        i9 = c63Var.m0;
        x53Var2 = c63Var.l0;
        list5 = c63Var.k0;
        yc7Var3 = c63Var.j0;
        v53Var3 = c63Var.i0;
        list6 = c63Var.h0;
        x32.R(obj);
        x53 x53Var32 = x53Var2;
        i7 = i10;
        v53Var2 = v53Var3;
        yc7Var2 = yc7Var3;
        x53Var = x53Var32;
        list2 = list5;
        i6 = i9;
        i8 = i11;
        list4 = list6;
        cd9Var = ((v53) x53Var).b;
        if (cd9Var != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        if (r2 == r8) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cb, code lost:
    
        if (r2 == r8) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0098 -> B:48:0x00d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00bc -> B:47:0x00ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00cb -> B:47:0x00ce). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(List list, ek1 ek1Var) {
        d63 d63Var;
        List list2;
        int size;
        x53 x53Var;
        int i;
        List list3;
        cd9 cd9Var;
        x53 x53Var2;
        if (ek1Var instanceof d63) {
            d63Var = (d63) ek1Var;
            int i2 = d63Var.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d63Var.n0 = i2 - Integer.MIN_VALUE;
            } else {
                d63Var = new d63(this, ek1Var);
            }
        }
        Object obj = d63Var.l0;
        int i3 = d63Var.n0;
        dj9 dj9Var = dj9.a;
        int i4 = 0;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            this.s0 = null;
            this.t0 = new f63();
            this.u0 = he2.X;
            int size2 = list.size();
            for (int i5 = 0; i5 < size2; i5++) {
                if (((x53) list.get(i5)) instanceof r53) {
                    d(null);
                }
            }
            cd9 cd9Var2 = this.x0;
            if (cd9Var2 != null) {
                d63Var.h0 = list;
                d63Var.n0 = 1;
                cd9Var2.D();
            }
        } else if (i3 == 1) {
            list = d63Var.h0;
            x32.R(obj);
        } else if (i3 == 2) {
            size = d63Var.k0;
            i = d63Var.j0;
            x53Var2 = d63Var.i0;
            list2 = d63Var.h0;
            x32.R(obj);
            x53Var = x53Var2;
            list3 = list2;
            cd9Var = ((v53) x53Var).b;
            if (cd9Var != null) {
            }
            list2 = list3;
            i4 = i;
            i4++;
            if (i4 >= size) {
            }
        } else {
            if (i3 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            size = d63Var.k0;
            i = d63Var.j0;
            list3 = d63Var.h0;
            x32.R(obj);
            list2 = list3;
            i4 = i;
            i4++;
            if (i4 >= size) {
                x53Var = (x53) list2.get(i4);
                if (x53Var instanceof v53) {
                    v53 v53Var = (v53) x53Var;
                    cd9 cd9Var3 = v53Var.a;
                    if (cd9Var3 != null) {
                        d63Var.h0 = list2;
                        d63Var.i0 = v53Var;
                        d63Var.j0 = i4;
                        d63Var.k0 = size;
                        d63Var.n0 = 2;
                        cd9Var3.D();
                        if (dj9Var != jm1Var) {
                            i = i4;
                            x53Var2 = x53Var;
                            x53Var = x53Var2;
                            list3 = list2;
                            cd9Var = ((v53) x53Var).b;
                            if (cd9Var != null) {
                                d63Var.h0 = list3;
                                d63Var.i0 = null;
                                d63Var.j0 = i;
                                d63Var.k0 = size;
                                d63Var.n0 = 3;
                                cd9Var.D();
                            }
                            list2 = list3;
                            i4 = i;
                        }
                        return jm1Var;
                    }
                    i = i4;
                    list3 = list2;
                    cd9Var = ((v53) x53Var).b;
                    if (cd9Var != null) {
                    }
                    list2 = list3;
                    i4 = i;
                }
                i4++;
                if (i4 >= size) {
                    list2.clear();
                    r55.B(this.k0, null);
                    return dj9Var;
                }
            }
        }
        this.x0 = null;
        list2 = list;
        size = list.size();
        if (i4 >= size) {
        }
    }
}
