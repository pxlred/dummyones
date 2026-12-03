package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qh8 {
    public final im1 a;
    public final bq b;
    public final String c;
    public final e86 d;
    public final e86 e;
    public final e86 f;
    public final e86 g;
    public final e86 h;
    public final e86 i;
    public final e86 j;
    public final e86 k;
    public final e86 l;
    public final e86 m;
    public final e86 n;
    public final ArrayList o;
    public ql7[] p;
    public volatile boolean q;
    public hg0 r;
    public final ArrayList s;
    public final tc7 t;

    public qh8(im1 im1Var, bq bqVar, String str, String str2, String str3, String str4) {
        bqVar.getClass();
        str2.getClass();
        this.a = im1Var;
        this.b = bqVar;
        this.c = str;
        this.d = n62.N(str2);
        this.e = n62.N(str3);
        this.f = n62.N(str4);
        this.g = n62.N(null);
        this.h = n62.N(0);
        ge2 ge2Var = ge2.X;
        this.i = n62.N(ge2Var);
        this.j = n62.N(ge2Var);
        this.k = n62.N(Boolean.TRUE);
        this.l = n62.N(null);
        this.m = n62.N(Boolean.FALSE);
        this.n = n62.N(null);
        this.o = new ArrayList();
        this.p = new ql7[0];
        this.r = rr5.c(Integer.MAX_VALUE, null, null, 6);
        this.s = new ArrayList();
        this.t = new tc7(bqVar.f);
    }

    public final boolean a() {
        if (((Boolean) this.k.getValue()).booleanValue()) {
            return false;
        }
        List listB = b();
        if (listB != null && listB.isEmpty()) {
            return true;
        }
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            if (((ql7) it.next()) instanceof ol7) {
                return false;
            }
        }
        return true;
    }

    public final List b() {
        return (List) this.j.getValue();
    }

    public final ArrayList c() {
        List<ql7> listB = b();
        ArrayList arrayList = new ArrayList();
        for (ql7 ql7Var : listB) {
            nl7 nl7Var = ql7Var instanceof nl7 ? (nl7) ql7Var : null;
            oc9 oc9Var = nl7Var != null ? nl7Var.a : null;
            if (oc9Var != null) {
                arrayList.add(oc9Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fk1 fk1Var) {
        nh8 nh8Var;
        ArrayList arrayList;
        if (fk1Var instanceof nh8) {
            nh8Var = (nh8) fk1Var;
            int i = nh8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nh8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                nh8Var = new nh8(this, fk1Var);
            }
        }
        Object obj = nh8Var.h0;
        jm1 jm1Var = jm1.X;
        int i2 = nh8Var.j0;
        if (i2 != 0 && i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        while (r55.X(this.a)) {
            if (this.q) {
                this.q = false;
                synchronized (this) {
                    try {
                        ql7[] ql7VarArr = this.p;
                        arrayList = new ArrayList(ql7VarArr.length);
                        for (ql7 ql7Var : ql7VarArr) {
                            if (ql7Var == null) {
                                ql7Var = ol7.a;
                            }
                            arrayList.add(ql7Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.j.setValue(arrayList);
            }
            nh8Var.j0 = 1;
            if (s38.z0(150L, nh8Var) == jm1Var) {
                return jm1Var;
            }
        }
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        ek1 ek1Var;
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            ek1Var = null;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            ((t14) obj).j(null);
        }
        arrayList.clear();
        this.r.d(null);
        this.l.setValue(null);
        this.k.setValue(Boolean.TRUE);
        this.o.clear();
        this.p = new ql7[0];
        e86 e86Var = this.i;
        ge2 ge2Var = ge2.X;
        e86Var.setValue(ge2Var);
        this.j.setValue(ge2Var);
        this.h.setValue(0);
        this.r = rr5.c(Integer.MAX_VALUE, null, null, 6);
        oh8 oh8Var = new oh8(this, ek1Var, null == true ? 1 : 0);
        im1 im1Var = this.a;
        arrayList.add(rr5.Y(im1Var, null, null, oh8Var, 3));
        for (int i2 = 0; i2 < 3; i2++) {
            arrayList.add(rr5.Y(im1Var, null, null, new oh8(this, ek1Var, (byte) 1), 3));
        }
        arrayList.add(rr5.Y(im1Var, null, null, new oh8(this, ek1Var, (byte) 2), 3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x011b, code lost:
    
        if (defpackage.s38.z0(150, r2) == r3) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a A[PHI: r0 r4
      0x006a: PHI (r0v11 java.lang.Object) = (r0v20 java.lang.Object), (r0v1 java.lang.Object) binds: [B:22:0x0066, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r4v6 zf0) = (r4v9 zf0), (r4v13 zf0) binds: [B:22:0x0066, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0086 -> B:21:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0097 -> B:63:0x0121). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a3 -> B:63:0x0121). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x011b -> B:62:0x011e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fk1 fk1Var) {
        ph8 ph8Var;
        zf0 zf0Var;
        zf0 zf0Var2;
        String str;
        int i;
        String str2;
        oc9 oc9Var;
        di8 di8Var;
        if (fk1Var instanceof ph8) {
            ph8Var = (ph8) fk1Var;
            int i2 = ph8Var.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ph8Var.n0 = i2 - Integer.MIN_VALUE;
            } else {
                ph8Var = new ph8(this, fk1Var);
            }
        }
        Object objB = ph8Var.l0;
        jm1 jm1Var = jm1.X;
        int i3 = ph8Var.n0;
        if (i3 == 0) {
            x32.R(objB);
            zf0Var = new zf0(this.r);
            ph8Var.h0 = zf0Var;
            ph8Var.i0 = null;
            ph8Var.j0 = null;
            ph8Var.n0 = 1;
            objB = zf0Var.b(ph8Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 == 1) {
            zf0Var = ph8Var.h0;
            x32.R(objB);
            if (((Boolean) objB).booleanValue()) {
            }
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = ph8Var.k0;
                oc9Var = ph8Var.j0;
                zf0Var2 = ph8Var.h0;
                x32.R(objB);
                int iIntValue = i;
                zf0Var = zf0Var2;
                oc9 oc9Var2 = oc9Var;
                synchronized (this) {
                    try {
                        ql7[] ql7VarArr = this.p;
                        if (iIntValue < ql7VarArr.length) {
                            ql7VarArr[iIntValue] = oc9Var2 != null ? new nl7(oc9Var2) : pl7.a;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.q = true;
                ph8Var.h0 = zf0Var;
                ph8Var.i0 = null;
                ph8Var.j0 = null;
                ph8Var.n0 = 1;
                objB = zf0Var.b(ph8Var);
                if (objB != jm1Var) {
                    if (((Boolean) objB).booleanValue()) {
                        return dj9.a;
                    }
                    iIntValue = ((Number) zf0Var.c()).intValue();
                    synchronized (this) {
                        di8Var = (di8) i81.M0(iIntValue, this.o);
                    }
                    if (di8Var == null) {
                        ph8Var.h0 = zf0Var;
                        ph8Var.i0 = null;
                        ph8Var.j0 = null;
                        ph8Var.n0 = 1;
                        objB = zf0Var.b(ph8Var);
                        if (objB != jm1Var) {
                        }
                    } else {
                        jh8 jh8Var = jh8.a;
                        String strB = jh8.b(di8Var);
                        Object objA = jh8Var.a(strB);
                        if (objA instanceof oc9) {
                            oc9Var2 = (oc9) objA;
                        } else if (tt3.o0(objA, jh8.d)) {
                            oc9Var2 = null;
                        } else {
                            try {
                            } catch (Exception unused) {
                                zf0Var2 = zf0Var;
                                str = strB;
                                i = iIntValue;
                                str2 = str;
                                oc9Var = null;
                                synchronized (jh8.a) {
                                }
                            }
                            tc7 tc7Var = this.t;
                            String str3 = di8Var.a;
                            List list = di8Var.b;
                            Long l = di8Var.d;
                            ow9 ow9Var = new ow9(str3, list, l != null ? new Integer((int) (l.longValue() / 1000)) : null, di8Var.c);
                            ph8Var.h0 = zf0Var;
                            ph8Var.i0 = strB;
                            ph8Var.k0 = iIntValue;
                            ph8Var.n0 = 2;
                            Object objC = tc7Var.C(ow9Var, ph8Var);
                            if (objC != jm1Var) {
                                zf0Var2 = zf0Var;
                                i = iIntValue;
                                objB = objC;
                                str = strB;
                                String str4 = str;
                                oc9Var = (oc9) objB;
                                str2 = str4;
                                synchronized (jh8.a) {
                                    try {
                                        str2.getClass();
                                        if (oc9Var != null) {
                                            jh8.b.put(str2, oc9Var);
                                            jh8.c.remove(str2);
                                        } else {
                                            jh8.c.put(str2, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    } finally {
                                    }
                                }
                                ph8Var.h0 = zf0Var2;
                                ph8Var.i0 = null;
                                ph8Var.j0 = oc9Var;
                                ph8Var.k0 = i;
                                ph8Var.n0 = 3;
                            }
                        }
                        synchronized (this) {
                        }
                    }
                }
                return jm1Var;
            }
            i = ph8Var.k0;
            str = ph8Var.i0;
            zf0Var2 = ph8Var.h0;
            try {
                try {
                    x32.R(objB);
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused2) {
                str2 = str;
                oc9Var = null;
                synchronized (jh8.a) {
                }
            }
            String str42 = str;
            oc9Var = (oc9) objB;
            str2 = str42;
            synchronized (jh8.a) {
            }
        }
    }
}
