package defpackage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r61 {
    public static final Set G = rt.i1(new String[]{"song", "album", "artist", "playlist", "local_playlist"});
    public LinkedHashMap E;
    public z51 F;
    public final aj0 a;
    public final id2 b;
    public final boolean c;
    public final i d;
    public long g;
    public Long i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public final ArrayList e = new ArrayList();
    public long f = 1;
    public rj5 h = rj5.X;
    public final ArrayList u = new ArrayList();
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final ArrayList A = new ArrayList();
    public final ArrayList B = new ArrayList();
    public final ArrayList C = new ArrayList();
    public List D = ge2.X;

    public r61(aj0 aj0Var, id2 id2Var, boolean z, i iVar) {
        this.a = aj0Var;
        this.b = id2Var;
        this.c = z;
        this.d = iVar;
    }

    public final void a(long j) {
        long j2 = this.g + j;
        this.g = j2;
        rj5 rj5Var = this.h;
        float f = j2;
        long j3 = this.f;
        if (j3 < 1) {
            j3 = 1;
        }
        this.d.l(rj5Var, Float.valueOf(v62.A(f / j3, 0.0f, 0.99f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(w24 w24Var, fk1 fk1Var) throws JSONException {
        b61 b61Var;
        int i;
        if (fk1Var instanceof b61) {
            b61Var = (b61) fk1Var;
            int i2 = b61Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b61Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                b61Var = new b61(this, fk1Var);
            }
        }
        Object objH = b61Var.j0;
        int i3 = b61Var.l0;
        if (i3 == 0) {
            x32.R(objH);
            ArrayList arrayList = new ArrayList();
            for (Object obj : w24Var.X) {
                h34 h34Var = (h34) obj;
                x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
                String strK0 = x34Var != null ? l80.k0(x34Var, "k") : null;
                if (strK0 != null) {
                    h51 h51Var = h51.a;
                    if (h51.c(strK0) && !h51.c.contains(strK0)) {
                        arrayList.add(obj);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                i = this.s;
                String string = new w24(arrayList).toString();
                b61Var.h0 = this;
                b61Var.i0 = i;
                b61Var.l0 = 1;
                s57 s57Var = s57.z0;
                bq bqVar = (bq) this.a.X;
                JSONObject jSONObjectPut = new JSONObject().put("prefs", new JSONArray(string));
                jSONObjectPut.getClass();
                objH = s57Var.H(bqVar, jSONObjectPut, b61Var);
                jm1 jm1Var = jm1.X;
                if (objH == jm1Var) {
                    return jm1Var;
                }
            }
            return dj9.a;
        }
        if (i3 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i4 = b61Var.i0;
        r61 r61Var = b61Var.h0;
        x32.R(objH);
        i = i4;
        this = r61Var;
        this.s = ((Number) objH).intValue() + i;
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fk1 fk1Var) {
        c61 c61Var;
        long jLongValue;
        if (fk1Var instanceof c61) {
            c61Var = (c61) fk1Var;
            int i = c61Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c61Var.j0 = i - Integer.MIN_VALUE;
            } else {
                c61Var = new c61(this, fk1Var);
            }
        }
        Object objT0 = c61Var.h0;
        int i2 = c61Var.j0;
        if (i2 == 0) {
            x32.R(objT0);
            Long l = this.i;
            if (l != null) {
                jLongValue = l.longValue();
                return new Long(jLongValue);
            }
            c61Var.j0 = 1;
            objT0 = ((bq) this.a.X).e.T0(i2a.d);
            jm1 jm1Var = jm1.X;
            if (objT0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objT0);
        }
        Number number = (Number) objT0;
        this.i = new Long(number.longValue());
        jLongValue = number.longValue();
        return new Long(jLongValue);
    }

    public final void d(xb8 xb8Var, xb8 xb8Var2) {
        Long l = xb8Var2.k;
        if (xb8Var.k == null && l != null) {
            this.l++;
        } else if (xb8Var.l == null && xb8Var2.l != null && l == null) {
            this.m++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        if (h(r0) != r2) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fk1 fk1Var) {
        d61 d61Var;
        if (fk1Var instanceof d61) {
            d61Var = (d61) fk1Var;
            int i = d61Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                d61Var.j0 = i - Integer.MIN_VALUE;
            } else {
                d61Var = new d61(this, fk1Var);
            }
        }
        Object obj = d61Var.h0;
        int i2 = d61Var.j0;
        Object obj2 = jm1.X;
        switch (i2) {
            case 0:
                x32.R(obj);
                d61Var.j0 = 1;
                if (k(d61Var) != obj2) {
                    d61Var.j0 = 2;
                    if (j(d61Var) != obj2) {
                        d61Var.j0 = 3;
                        if (i(d61Var) != obj2) {
                            d61Var.j0 = 4;
                            if (f(d61Var) != obj2) {
                                d61Var.j0 = 5;
                                if (g(d61Var) != obj2) {
                                    d61Var.j0 = 6;
                                    break;
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                x32.R(obj);
                d61Var.j0 = 2;
                if (j(d61Var) != obj2) {
                }
                return obj2;
            case 2:
                x32.R(obj);
                d61Var.j0 = 3;
                if (i(d61Var) != obj2) {
                }
                return obj2;
            case 3:
                x32.R(obj);
                d61Var.j0 = 4;
                if (f(d61Var) != obj2) {
                }
                return obj2;
            case 4:
                x32.R(obj);
                d61Var.j0 = 5;
                if (g(d61Var) != obj2) {
                }
                return obj2;
            case 5:
                x32.R(obj);
                d61Var.j0 = 6;
                break;
            case 6:
                x32.R(obj);
                return dj9.a;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fk1 fk1Var) {
        e61 e61Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        if (fk1Var instanceof e61) {
            e61Var = (e61) fk1Var;
            int i = e61Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e61Var.k0 = i - Integer.MIN_VALUE;
            } else {
                e61Var = new e61(this, fk1Var);
            }
        }
        Object obj = e61Var.i0;
        int i2 = e61Var.k0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            ArrayList arrayList3 = this.w;
            if (arrayList3.isEmpty()) {
                return dj9Var;
            }
            arrayList = new ArrayList(arrayList3);
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                x34 x34Var = (x34) obj2;
                x34Var.getClass();
                String strS = s(l80.h0(x34Var, "s"));
                g76 g76Var = strS != null ? new g76(strS, x34Var) : null;
                if (g76Var != null) {
                    arrayList4.add(g76Var);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            int size2 = arrayList4.size();
            while (i3 < size2) {
                Object obj3 = arrayList4.get(i3);
                i3++;
                if (hashSet.add((String) ((g76) obj3).X)) {
                    arrayList5.add(obj3);
                }
            }
            if (!arrayList5.isEmpty()) {
                sv svVar = new sv(this, arrayList5, ek1Var, (byte) 2);
                e61Var.h0 = arrayList;
                e61Var.k0 = 1;
                Object objD = ((sj5) this.a.Y).D(svVar, e61Var);
                jm1 jm1Var = jm1.X;
                if (objD == jm1Var) {
                    return jm1Var;
                }
                arrayList2 = arrayList;
            }
            a(arrayList.size());
            return dj9Var;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList2 = e61Var.h0;
        x32.R(obj);
        arrayList = arrayList2;
        a(arrayList.size());
        return dj9Var;
    }

    public final Object g(fk1 fk1Var) {
        ArrayList arrayList = this.x;
        if (!arrayList.isEmpty()) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (hashSet.add(((l25) obj).a)) {
                    arrayList2.add(obj);
                }
            }
            arrayList.clear();
            Object objD = ((sj5) this.a.Y).D(new a61(this, arrayList2, null, (byte) 1), fk1Var);
            if (objD == jm1.X) {
                return objD;
            }
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fk1 fk1Var) {
        f61 f61Var;
        ArrayList arrayList;
        if (fk1Var instanceof f61) {
            f61Var = (f61) fk1Var;
            int i = f61Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f61Var.k0 = i - Integer.MIN_VALUE;
            } else {
                f61Var = new f61(this, fk1Var);
            }
        }
        Object objV0 = f61Var.i0;
        int i2 = f61Var.k0;
        int i3 = 0;
        aj0 aj0Var = this.a;
        byte b = 2;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objV0);
            ArrayList arrayList2 = this.B;
            if (!arrayList2.isEmpty()) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    if (hashSet.add(((nd6) obj2).a)) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList2.clear();
                f61Var.h0 = arrayList3;
                f61Var.k0 = 1;
                objV0 = aj0Var.V0(f61Var);
                if (objV0 != obj) {
                    arrayList = arrayList3;
                }
                return obj;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objV0);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList = f61Var.h0;
        x32.R(objV0);
        Set set = (Set) objV0;
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            if (!set.contains(((nd6) obj3).a)) {
                arrayList4.add(obj3);
            }
        }
        if (!arrayList4.isEmpty()) {
            ll llVar = new ll(this, arrayList4, ek1Var, b);
            f61Var.h0 = null;
            f61Var.k0 = 2;
            if (((sj5) aj0Var.Y).D(llVar, f61Var) == obj) {
                return obj;
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fk1 fk1Var) {
        g61 g61Var;
        ArrayList arrayList;
        if (fk1Var instanceof g61) {
            g61Var = (g61) fk1Var;
            int i = g61Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                g61Var.k0 = i - Integer.MIN_VALUE;
            } else {
                g61Var = new g61(this, fk1Var);
            }
        }
        Object obj = g61Var.i0;
        int i2 = g61Var.k0;
        dj9 dj9Var = dj9.a;
        if (i2 == 0) {
            x32.R(obj);
            ArrayList arrayList2 = this.v;
            if (arrayList2.isEmpty()) {
                return dj9Var;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            g61Var.h0 = arrayList3;
            g61Var.k0 = 1;
            Object objL = l(arrayList3, g61Var);
            Object obj2 = jm1.X;
            if (objL == obj2) {
                return obj2;
            }
            arrayList = arrayList3;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = g61Var.h0;
            x32.R(obj);
        }
        a(arrayList.size());
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fk1 fk1Var) {
        h61 h61Var;
        ArrayList arrayList;
        sj5 sj5Var = (sj5) this.a.Y;
        if (fk1Var instanceof h61) {
            h61Var = (h61) fk1Var;
            int i = h61Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                h61Var.j0 = i - Integer.MIN_VALUE;
            } else {
                h61Var = new h61(this, fk1Var);
            }
        }
        Object obj = h61Var.h0;
        int i2 = h61Var.j0;
        dj9 dj9Var = dj9.a;
        byte b = 3;
        byte b2 = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            ArrayList arrayList2 = this.y;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                a61 a61Var = new a61(this, arrayList3, ek1Var, b2);
                h61Var.j0 = 1;
                if (sj5Var.D(a61Var, h61Var) != jm1Var) {
                }
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            arrayList = this.A;
            if (!arrayList.isEmpty()) {
                ArrayList arrayList4 = new ArrayList(arrayList);
                arrayList.clear();
                a61 a61Var2 = new a61(this, arrayList4, ek1Var, (byte) 4);
                h61Var.j0 = 3;
                if (sj5Var.D(a61Var2, h61Var) == jm1Var) {
                    return jm1Var;
                }
            }
            return dj9Var;
        }
        x32.R(obj);
        ArrayList arrayList5 = this.z;
        if (!arrayList5.isEmpty()) {
            ArrayList arrayList6 = new ArrayList(arrayList5);
            arrayList5.clear();
            a61 a61Var3 = new a61(this, arrayList6, ek1Var, b);
            h61Var.j0 = 2;
            if (sj5Var.D(a61Var3, h61Var) != jm1Var) {
                arrayList = this.A;
                if (!arrayList.isEmpty()) {
                }
                return dj9Var;
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fk1 fk1Var) {
        i61 i61Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        r61 r61Var;
        j61 j61Var;
        ArrayList arrayList3;
        sj5 sj5Var = (sj5) this.a.Y;
        if (fk1Var instanceof i61) {
            i61Var = (i61) fk1Var;
            int i = i61Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                i61Var.l0 = i - Integer.MIN_VALUE;
            } else {
                i61Var = new i61(this, fk1Var);
            }
        }
        Object objD = i61Var.j0;
        int i2 = i61Var.l0;
        byte b = 0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objD);
            ArrayList arrayList4 = this.u;
            if (arrayList4.isEmpty()) {
                return dj9Var;
            }
            arrayList = new ArrayList(arrayList4);
            arrayList4.clear();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i3);
                    i3++;
                    if (zp8.N(((xb8) ((g76) obj).Y).a, "local:", false)) {
                        if (this.E == null) {
                            i61Var.h0 = arrayList;
                            i61Var.i0 = this;
                            i61Var.l0 = 1;
                            objD = sj5Var.d(i61Var);
                            if (objD != jm1Var) {
                                arrayList2 = arrayList;
                                r61Var = this;
                            }
                        }
                    }
                }
                return jm1Var;
            }
            j61Var = new j61(arrayList, this, ek1Var, b);
            i61Var.h0 = arrayList;
            i61Var.i0 = null;
            i61Var.l0 = 2;
            if (sj5Var.D(j61Var, i61Var) != jm1Var) {
                arrayList3 = arrayList;
                a(arrayList3.size());
                return dj9Var;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList3 = i61Var.h0;
            x32.R(objD);
            a(arrayList3.size());
            return dj9Var;
        }
        r61Var = i61Var.i0;
        arrayList2 = i61Var.h0;
        x32.R(objD);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : (Iterable) objD) {
            Set set = qj5.a;
            String strE = qj5.e(((xb8) obj2).b);
            Object arrayList5 = linkedHashMap.get(strE);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap.put(strE, arrayList5);
            }
            ((List) arrayList5).add(obj2);
        }
        r61Var.E = linkedHashMap;
        arrayList = arrayList2;
        j61Var = new j61(arrayList, this, ek1Var, b);
        i61Var.h0 = arrayList;
        i61Var.i0 = null;
        i61Var.l0 = 2;
        if (sj5Var.D(j61Var, i61Var) != jm1Var) {
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(List list, fk1 fk1Var) {
        k61 k61Var;
        List list2;
        Object objC;
        if (fk1Var instanceof k61) {
            k61Var = (k61) fk1Var;
            int i = k61Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k61Var.k0 = i - Integer.MIN_VALUE;
            } else {
                k61Var = new k61(this, fk1Var);
            }
        }
        Object obj = k61Var.i0;
        int i2 = k61Var.k0;
        byte b = 2;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            list2 = list;
            k61Var.h0 = list2;
            k61Var.k0 = 1;
            objC = c(k61Var);
            if (objC != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        List list3 = k61Var.h0;
        x32.R(obj);
        objC = obj;
        list2 = list3;
        long jLongValue = ((Number) objC).longValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list2) {
            long j = ((ef6) obj3).c;
            if (j > 0) {
                id2 id2Var = this.b;
                if (j <= id2Var.a + 86400000 && ((Number) ((h11) id2Var.b).b(new Long(j))).longValue() > jLongValue) {
                    arrayList.add(obj3);
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj4 = arrayList.get(i3);
            i3++;
            ef6 ef6Var = (ef6) obj4;
            if (hashSet.add(ef6Var.b + "@" + ef6Var.c)) {
                arrayList2.add(obj4);
            }
        }
        if (arrayList2.isEmpty()) {
            return new Integer(0);
        }
        d9 d9Var = new d9(this, arrayList2, ek1Var, b);
        k61Var.h0 = null;
        k61Var.k0 = 2;
        Object objD = ((sj5) this.a.Y).D(d9Var, k61Var);
        return objD == obj2 ? obj2 : objD;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(x34 x34Var, fk1 fk1Var) {
        l61 l61Var;
        LinkedHashMap linkedHashMap;
        String strA;
        sj5 sj5Var = (sj5) this.a.Y;
        if (fk1Var instanceof l61) {
            l61Var = (l61) fk1Var;
            int i = l61Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l61Var.k0 = i - Integer.MIN_VALUE;
            } else {
                l61Var = new l61(this, fk1Var);
            }
        }
        Object objP = l61Var.i0;
        int i2 = l61Var.k0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objP);
            Object obj = x34Var.get("m");
            x34 x34Var2 = obj instanceof x34 ? (x34) obj : null;
            if (x34Var2 != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : x34Var2.X.entrySet()) {
                    String str = (String) entry.getKey();
                    h34 h34Var = (h34) entry.getValue();
                    c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
                    if (c44Var != null) {
                        if (!c44Var.b()) {
                            c44Var = null;
                        }
                        if (c44Var != null && (strA = c44Var.a()) != null && !rp8.e0(str) && !rp8.e0(strA)) {
                            linkedHashMap.put(str, strA);
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    l61Var.h0 = linkedHashMap;
                    l61Var.k0 = 1;
                    objP = sj5Var.p(l61Var);
                    if (objP != jm1Var) {
                    }
                    return jm1Var;
                }
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objP);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        linkedHashMap = l61Var.h0;
        x32.R(objP);
        Map map = (Map) objP;
        if (map != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
            linkedHashMap2.putAll(map);
            if (!linkedHashMap2.equals(map)) {
                l61Var.h0 = null;
                l61Var.k0 = 2;
                if (sj5Var.a(linkedHashMap2, l61Var) == jm1Var) {
                    return jm1Var;
                }
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03dc A[LOOP:2: B:73:0x03d6->B:75:0x03dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x049e  */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v46, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v50, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r40v0, types: [r61] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Iterator, long[]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x01a0 -> B:32:0x01b2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x03f1 -> B:77:0x040c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x044c -> B:83:0x0450). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x0467 -> B:85:0x0462). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x048b -> B:88:0x0483). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(fk1 fk1Var) {
        m61 m61Var;
        int i;
        int i2;
        int i3;
        jm1 jm1Var;
        long j;
        Object obj;
        int i4;
        int i5;
        LinkedHashMap linkedHashMap;
        Iterator it;
        long j2;
        Iterator it2;
        long j3;
        ArrayList arrayList;
        dj9 dj9Var;
        long j4;
        Iterator it3;
        int i6;
        LinkedHashMap linkedHashMap2;
        long[] jArr;
        int i7;
        m61 m61Var2;
        String str;
        long j5;
        aj0 aj0Var;
        int i8;
        Object objO;
        jm1 jm1Var2;
        Iterator it4;
        aj0 aj0Var2;
        Iterator it5;
        int i9;
        int i10;
        long j6;
        long j7;
        Iterator it6;
        long j8;
        jm1 jm1Var3;
        int i11;
        Iterator it7;
        LinkedHashMap linkedHashMap3;
        long j9;
        Object obj2;
        String str2;
        long j10;
        int iB;
        long j11;
        long j12;
        int i12;
        m61 m61Var3;
        Iterator it8;
        int i13;
        int iIntValue;
        aj0 aj0Var3;
        int i14;
        int i15;
        r61 r61Var = this;
        if (fk1Var instanceof m61) {
            m61Var = (m61) fk1Var;
            int i16 = m61Var.w0;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                m61Var.w0 = i16 - Integer.MIN_VALUE;
            } else {
                m61Var = new m61(r61Var, fk1Var);
            }
        }
        Object obj3 = m61Var.u0;
        int i17 = m61Var.w0;
        aj0 aj0Var4 = r61Var.a;
        dj9 dj9Var2 = dj9.a;
        ArrayList arrayList2 = r61Var.C;
        jm1 jm1Var4 = jm1.X;
        if (i17 == 0) {
            i = 3;
            i2 = 2;
            i3 = 1;
            jm1Var = jm1Var4;
            j = 86400000;
            obj = null;
            i4 = 12;
            i5 = 0;
            x32.R(obj3);
            if (arrayList2.isEmpty()) {
                return dj9Var2;
            }
            r61Var.h = rj5.i0;
            List list = r61Var.D;
            linkedHashMap = new LinkedHashMap();
            for (Object obj4 : list) {
                LocalDate localDateOfEpochDay = LocalDate.ofEpochDay(((Number) obj4).longValue());
                Integer num = new Integer((localDateOfEpochDay.getMonthValue() + ((localDateOfEpochDay.getYear() - 1970) * 12)) - 1);
                Object arrayList3 = linkedHashMap.get(num);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(num, arrayList3);
                }
                ((List) arrayList3).add(obj4);
            }
            it = i81.C0(arrayList2, 100).iterator();
            if (it.hasNext()) {
            }
        } else if (i17 == 1) {
            obj2 = obj3;
            i = 3;
            i2 = 2;
            jm1Var3 = jm1Var4;
            j = 86400000;
            int i18 = m61Var.p0;
            long j13 = m61Var.s0;
            long j14 = m61Var.r0;
            long j15 = m61Var.q0;
            int i19 = m61Var.o0;
            int i20 = m61Var.n0;
            str2 = m61Var.k0;
            it3 = m61Var.j0;
            Iterator it9 = m61Var.i0;
            ?? r1 = m61Var.h0;
            x32.R(obj2);
            linkedHashMap = r1;
            i13 = i20;
            m61Var3 = m61Var;
            it8 = it9;
            arrayList = arrayList2;
            i12 = i19;
            j12 = j15;
            iB = i18;
            dj9Var = dj9Var2;
            j10 = j14;
            j11 = j13;
            iIntValue = iB - ((Number) obj2).intValue();
            if (iIntValue <= 0) {
            }
        } else if (i17 == 2) {
            i = 3;
            j = 86400000;
            long j16 = m61Var.t0;
            int i21 = m61Var.p0;
            long j17 = m61Var.s0;
            long j18 = m61Var.r0;
            long j19 = m61Var.q0;
            int i22 = m61Var.o0;
            int i23 = m61Var.n0;
            long[] jArr2 = m61Var.l0;
            String str3 = m61Var.k0;
            Iterator it10 = m61Var.j0;
            Iterator it11 = m61Var.i0;
            ?? r12 = m61Var.h0;
            x32.R(obj3);
            j2 = j19;
            i6 = i23;
            jm1Var2 = jm1Var4;
            it3 = it10;
            it2 = it11;
            linkedHashMap2 = r12;
            j4 = j17;
            j3 = j18;
            jArr = jArr2;
            objO = obj3;
            str = str3;
            m61Var2 = m61Var;
            i7 = i22;
            aj0Var = aj0Var4;
            arrayList = arrayList2;
            i8 = i21;
            dj9Var = dj9Var2;
            j5 = j16;
            Set set = (Set) objO;
            List listE0 = rt.E0(jArr);
            ArrayList arrayList4 = new ArrayList();
            it4 = listE0.iterator();
            while (it4.hasNext()) {
            }
            aj0Var2 = aj0Var;
            long j20 = j5;
            List listM1 = i81.m1(arrayList4, i8);
            ArrayList arrayList5 = new ArrayList(j81.r0(listM1, 10));
            it5 = listM1.iterator();
            while (it5.hasNext()) {
            }
            Iterator it12 = i81.C0(arrayList5, 500).iterator();
            i9 = i8;
            i10 = i6;
            j6 = j4;
            j7 = j3;
            it6 = it2;
            j8 = j20;
            jm1Var3 = jm1Var2;
            i11 = i7;
            it7 = it12;
            linkedHashMap3 = linkedHashMap2;
            j9 = j2;
            if (!it7.hasNext()) {
            }
        } else {
            if (i17 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j21 = m61Var.t0;
            i9 = m61Var.p0;
            j = 86400000;
            long j22 = m61Var.s0;
            long j23 = m61Var.r0;
            j9 = m61Var.q0;
            int i24 = m61Var.o0;
            i10 = m61Var.n0;
            it7 = m61Var.m0;
            Iterator it13 = m61Var.j0;
            Iterator it14 = m61Var.i0;
            ?? r13 = m61Var.h0;
            x32.R(obj3);
            aj0Var2 = aj0Var4;
            long j24 = j22;
            Iterator it15 = it13;
            jm1 jm1Var5 = jm1Var4;
            m61Var2 = m61Var;
            it6 = it14;
            dj9Var = dj9Var2;
            arrayList = arrayList2;
            j8 = j21;
            j7 = j23;
            LinkedHashMap linkedHashMap4 = r13;
            jm1Var3 = jm1Var5;
            i11 = i24;
            i = 3;
            it3 = it15;
            j6 = j24;
            linkedHashMap3 = linkedHashMap4;
            if (!it7.hasNext()) {
                long j25 = j8;
                List list2 = (List) it7.next();
                m61Var2.h0 = linkedHashMap3;
                m61Var2.i0 = it6;
                m61Var2.j0 = it3;
                m61Var2.k0 = null;
                m61Var2.l0 = null;
                m61Var2.m0 = it7;
                m61Var2.n0 = i10;
                m61Var2.o0 = i11;
                m61Var2.q0 = j9;
                m61Var2.r0 = j7;
                m61Var2.s0 = j6;
                m61Var2.p0 = i9;
                j24 = j6;
                m61Var2.t0 = j25;
                m61Var2.w0 = i;
                int i25 = i11;
                jm1Var5 = jm1Var3;
                if (l(list2, m61Var2) == jm1Var5) {
                    return jm1Var5;
                }
                j8 = j25;
                it15 = it3;
                i24 = i25;
                linkedHashMap4 = linkedHashMap3;
                jm1Var3 = jm1Var5;
                i11 = i24;
                i = 3;
                it3 = it15;
                j6 = j24;
                linkedHashMap3 = linkedHashMap4;
                if (!it7.hasNext()) {
                    r61 r61Var2 = this;
                    linkedHashMap = linkedHashMap3;
                    it = it6;
                    m61Var = m61Var2;
                    i12 = i11;
                    jm1 jm1Var6 = jm1Var3;
                    obj = null;
                    r61Var2.a(i12);
                    jm1Var = jm1Var6;
                    r61Var = r61Var2;
                    Iterator it16 = it3;
                    dj9Var2 = dj9Var;
                    arrayList2 = arrayList;
                    aj0Var4 = aj0Var2;
                    i = 3;
                    i2 = 2;
                    i3 = 1;
                    i4 = 12;
                    i5 = 0;
                    if (!it16.hasNext()) {
                        long[] jArr3 = (long[]) it16.next();
                        String strS = r61Var.s(new Long(jArr3[i5]));
                        if (strS != null) {
                            int i26 = (int) jArr3[i3];
                            iB = v62.B((int) jArr3[i2], i5, 100000);
                            long j26 = jArr3[i];
                            if (j26 < 0) {
                                j26 = 0;
                            }
                            if (iB != 0) {
                                int i27 = i4;
                                long epochDay = LocalDate.of(Math.floorDiv(i26, i27) + 1970, Math.floorMod(i26, i27) + 1, i3).toEpochDay() * j;
                                int i28 = i26 + 1;
                                dj9Var = dj9Var2;
                                arrayList = arrayList2;
                                long epochDay2 = LocalDate.of(Math.floorDiv(i28, 12) + 1970, Math.floorMod(i28, 12) + 1, i3).toEpochDay() * j;
                                m61Var.h0 = linkedHashMap;
                                m61Var.i0 = it;
                                m61Var.j0 = it16;
                                m61Var.k0 = strS;
                                ?? r5 = obj;
                                m61Var.l0 = r5;
                                m61Var.m0 = r5;
                                m61Var.n0 = i26;
                                m61Var.o0 = iB;
                                m61Var.q0 = j26;
                                m61Var.r0 = epochDay;
                                m61Var.s0 = epochDay2;
                                m61Var.p0 = iB;
                                m61Var.w0 = 1;
                                Object objV = sd0.V(m61Var, new e51(epochDay, epochDay2, strS), ((g51) aj0Var4.Z).a, true, false);
                                jm1 jm1Var7 = jm1Var;
                                if (objV == jm1Var7) {
                                    return jm1Var7;
                                }
                                obj2 = objV;
                                it3 = it16;
                                jm1Var3 = jm1Var7;
                                i12 = iB;
                                j12 = j26;
                                j10 = epochDay;
                                str2 = strS;
                                m61Var3 = m61Var;
                                it8 = it;
                                i13 = i26;
                                j11 = epochDay2;
                                iIntValue = iB - ((Number) obj2).intValue();
                                if (iIntValue <= 0) {
                                    r61Var2 = r61Var;
                                    Iterator it17 = it8;
                                    aj0Var2 = aj0Var4;
                                    m61Var = m61Var3;
                                    it = it17;
                                    jm1 jm1Var62 = jm1Var3;
                                    obj = null;
                                    r61Var2.a(i12);
                                    jm1Var = jm1Var62;
                                    r61Var = r61Var2;
                                    Iterator it162 = it3;
                                    dj9Var2 = dj9Var;
                                    arrayList2 = arrayList;
                                    aj0Var4 = aj0Var2;
                                    i = 3;
                                    i2 = 2;
                                    i3 = 1;
                                    i4 = 12;
                                    i5 = 0;
                                    if (!it162.hasNext()) {
                                        i = 3;
                                        i5 = 0;
                                        if (it.hasNext()) {
                                            dj9 dj9Var3 = dj9Var2;
                                            arrayList2.clear();
                                            return dj9Var3;
                                        }
                                        List list3 = (List) it.next();
                                        zl1 zl1Var = m61Var.Y;
                                        zl1Var.getClass();
                                        y12.T(zl1Var);
                                        it162 = list3.iterator();
                                        if (!it162.hasNext()) {
                                        }
                                    }
                                } else {
                                    List listY = (List) linkedHashMap.get(new Integer(i13));
                                    if (listY == null) {
                                        listY = ge2.X;
                                    }
                                    str2.getClass();
                                    if (listY.isEmpty()) {
                                        aj0Var3 = aj0Var4;
                                        i14 = iIntValue;
                                        i15 = i13;
                                        j3 = j10;
                                        listY = r55.Y(Long.valueOf(Math.floorDiv(LocalDate.of(Math.floorDiv(i13, 12) + 1970, Math.floorMod(i13, 12) + 1, 1).toEpochDay() * j, j)));
                                    } else {
                                        aj0Var3 = aj0Var4;
                                        i14 = iIntValue;
                                        j3 = j10;
                                        i15 = i13;
                                    }
                                    int iHashCode = str2.hashCode() & Integer.MAX_VALUE;
                                    int i29 = i12 < 0 ? 0 : i12;
                                    jArr = new long[i29];
                                    int i30 = 0;
                                    while (i30 < i29) {
                                        jArr[i30] = ((r32 % 50) * 1000) + (((i30 / listY.size()) * 61000) % 39600000) + (((Number) listY.get((i30 + iHashCode) % listY.size())).longValue() * 86400000) + 43200000;
                                        i30++;
                                        iHashCode = iHashCode;
                                        listY = listY;
                                    }
                                    j = 86400000;
                                    long j27 = j12 / i12;
                                    List listE02 = rt.E0(jArr);
                                    m61Var3.h0 = linkedHashMap;
                                    m61Var3.i0 = it8;
                                    m61Var3.j0 = it3;
                                    m61Var3.k0 = str2;
                                    m61Var3.l0 = jArr;
                                    m61Var3.n0 = i15;
                                    m61Var3.o0 = i12;
                                    m61Var3.q0 = j12;
                                    it2 = it8;
                                    linkedHashMap2 = linkedHashMap;
                                    m61Var3.r0 = j3;
                                    m61Var3.s0 = j11;
                                    i8 = i14;
                                    m61Var3.p0 = i8;
                                    m61Var3.t0 = j27;
                                    m61Var3.w0 = i2;
                                    aj0Var = aj0Var3;
                                    objO = ((sj5) aj0Var.Y).o(listE02, m61Var3);
                                    jm1Var2 = jm1Var3;
                                    if (objO == jm1Var2) {
                                        return jm1Var2;
                                    }
                                    j2 = j12;
                                    j5 = j27;
                                    i7 = i12;
                                    j4 = j11;
                                    str = str2;
                                    i6 = i15;
                                    m61Var2 = m61Var3;
                                    Set set2 = (Set) objO;
                                    List listE03 = rt.E0(jArr);
                                    ArrayList arrayList42 = new ArrayList();
                                    it4 = listE03.iterator();
                                    while (it4.hasNext()) {
                                        Object next = it4.next();
                                        aj0 aj0Var5 = aj0Var;
                                        Iterator it18 = it4;
                                        long jLongValue = ((Number) next).longValue();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(str);
                                        long j28 = j5;
                                        sb.append("@");
                                        sb.append(jLongValue);
                                        if (!set2.contains(sb.toString())) {
                                            arrayList42.add(next);
                                        }
                                        aj0Var = aj0Var5;
                                        it4 = it18;
                                        j5 = j28;
                                    }
                                    aj0Var2 = aj0Var;
                                    long j202 = j5;
                                    List listM12 = i81.m1(arrayList42, i8);
                                    ArrayList arrayList52 = new ArrayList(j81.r0(listM12, 10));
                                    it5 = listM12.iterator();
                                    while (it5.hasNext()) {
                                        arrayList52.add(new ef6(((Number) it5.next()).longValue(), j202, str));
                                    }
                                    Iterator it122 = i81.C0(arrayList52, 500).iterator();
                                    i9 = i8;
                                    i10 = i6;
                                    j6 = j4;
                                    j7 = j3;
                                    it6 = it2;
                                    j8 = j202;
                                    jm1Var3 = jm1Var2;
                                    i11 = i7;
                                    it7 = it122;
                                    linkedHashMap3 = linkedHashMap2;
                                    j9 = j2;
                                    if (!it7.hasNext()) {
                                    }
                                }
                            }
                        }
                        jm1Var = jm1Var;
                        r61Var = r61Var;
                        dj9Var2 = dj9Var2;
                        arrayList2 = arrayList2;
                        aj0Var4 = aj0Var4;
                        i = 3;
                        i3 = 1;
                        i4 = 12;
                        i5 = 0;
                        if (!it162.hasNext()) {
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(x34 x34Var, fk1 fk1Var) {
        n61 n61Var;
        ArrayList arrayList;
        String strA;
        bq bqVar = (bq) this.a.X;
        if (fk1Var instanceof n61) {
            n61Var = (n61) fk1Var;
            int i = n61Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n61Var.k0 = i - Integer.MIN_VALUE;
            } else {
                n61Var = new n61(this, fk1Var);
            }
        }
        Object objT0 = n61Var.i0;
        int i2 = n61Var.k0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        if (i2 == 0) {
            x32.R(objT0);
            Object obj = x34Var.get("r");
            w24 w24Var = obj instanceof w24 ? (w24) obj : null;
            if (w24Var != null) {
                arrayList = new ArrayList();
                for (h34 h34Var : w24Var.X) {
                    c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
                    if (c44Var == null) {
                        strA = null;
                    } else {
                        if (!c44Var.b()) {
                            c44Var = null;
                        }
                        if (c44Var == null || (strA = c44Var.a()) == null || strA.length() > 40) {
                        }
                    }
                    if (strA != null) {
                        arrayList.add(strA);
                    }
                }
                if (!arrayList.isEmpty()) {
                    n61Var.h0 = arrayList;
                    n61Var.k0 = 1;
                    objT0 = bqVar.e.T0(i2a.e);
                    if (objT0 != jm1Var) {
                    }
                    return jm1Var;
                }
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objT0);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList = n61Var.h0;
        x32.R(objT0);
        Set set = (Set) objT0;
        LinkedHashSet linkedHashSetS0 = kz7.s0(set, arrayList);
        if (!linkedHashSetS0.equals(set)) {
            n61Var.h0 = null;
            n61Var.k0 = 2;
            Object objQ1 = bqVar.e.q1(i2a.e, linkedHashSetS0, n61Var);
            if (objQ1 != jm1Var) {
                objQ1 = dj9Var;
            }
            if (objQ1 == jm1Var) {
                return jm1Var;
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(fk1 fk1Var) {
        o61 o61Var;
        HashMap map;
        HashSet hashSet;
        if (fk1Var instanceof o61) {
            o61Var = (o61) fk1Var;
            int i = o61Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                o61Var.l0 = i - Integer.MIN_VALUE;
            } else {
                o61Var = new o61(this, fk1Var);
            }
        }
        Object obj = o61Var.j0;
        int i2 = o61Var.l0;
        if (i2 == 0) {
            x32.R(obj);
            z51 z51Var = this.F;
            if (z51Var != null) {
                return z51Var;
            }
            HashSet hashSet2 = new HashSet();
            map = new HashMap();
            o61Var.h0 = hashSet2;
            o61Var.i0 = map;
            o61Var.l0 = 1;
            Object objJ = ((sj5) this.a.Y).j(o61Var);
            jm1 jm1Var = jm1.X;
            if (objJ == jm1Var) {
                return jm1Var;
            }
            hashSet = hashSet2;
            obj = objJ;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = o61Var.i0;
            hashSet = o61Var.h0;
            x32.R(obj);
        }
        for (fk6 fk6Var : (List) obj) {
            String str = fk6Var.a;
            hashSet.add(str);
            hashSet.add(rp8.m0(str, "VL"));
            String str2 = fk6Var.e;
            if (str2 != null) {
                hashSet.add(str2);
                hashSet.add(rp8.m0(str2, "VL"));
            }
            h51 h51Var = h51.a;
            if (!h51.b(str)) {
                Set set = qj5.a;
                String strK = qj5.k(fk6Var.b);
                Object arrayList = map.get(strK);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(strK, arrayList);
                }
                ((Collection) arrayList).add(str);
            }
        }
        z51 z51Var2 = new z51(hashSet, map, new HashMap());
        this.F = z51Var2;
        return z51Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:193:0x03ba, code lost:
    
        r19 = r1;
        r14 = new java.util.ArrayList(defpackage.j81.r0(r0, 10));
        r23 = r6;
        r24 = r8;
        r26 = r11;
        r6 = r15;
        r8 = r21;
        r11 = r25;
        r37 = r31;
        r39 = r33;
        r15 = r3;
        r3 = r0;
        r0 = r0.iterator();
        r1 = r57;
        r57 = r14;
        r14 = r10;
        r10 = r19;
        r19 = r13;
        r13 = r4;
        r4 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:31:0x0120, B:28:0x0117], limit reached: 189 */
    /* JADX WARN: Path cross not found for [B:72:0x01dd, B:66:0x01c5], limit reached: 189 */
    /* JADX WARN: Path cross not found for [B:75:0x01ed, B:81:0x0201], limit reached: 189 */
    /* JADX WARN: Path cross not found for [B:81:0x0201, B:75:0x01ed], limit reached: 189 */
    /* JADX WARN: Path cross not found for [B:84:0x020b, B:91:0x021f], limit reached: 189 */
    /* JADX WARN: Path cross not found for [B:91:0x021f, B:84:0x020b], limit reached: 189 */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022b  */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v59, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v63, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v64, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:155:0x0412 -> B:156:0x0424). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x0442 -> B:158:0x0452). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(x34 x34Var, fk1 fk1Var) {
        p61 p61Var;
        id2 id2Var;
        String str;
        String str2;
        z51 z51Var;
        id2 id2Var2;
        ge2 ge2Var;
        id2 id2Var3;
        long j;
        long j2;
        Long lH0;
        long jLongValue;
        String strK0;
        String strA0;
        x34 x34Var2;
        jm1 jm1Var;
        String str3;
        long j3;
        qr2 qr2Var;
        HashMap map;
        String str4;
        ArrayList arrayList;
        String str5;
        Long lH02;
        Integer num;
        e10 e10Var;
        r61 r61Var;
        String str6;
        ?? Y;
        long j4;
        long j5;
        oj5 oj5VarC;
        String str7;
        String str8;
        z51 z51Var2;
        List list;
        oj5 oj5Var;
        Object arrayList2;
        r61 r61Var2 = this;
        x34 x34Var3 = x34Var;
        sj5 sj5Var = (sj5) r61Var2.a.Y;
        if (fk1Var instanceof p61) {
            p61Var = (p61) fk1Var;
            int i = p61Var.A0;
            if ((i & Integer.MIN_VALUE) != 0) {
                p61Var.A0 = i - Integer.MIN_VALUE;
            } else {
                p61Var = new p61(r61Var2, fk1Var);
            }
        }
        p61 p61Var2 = p61Var;
        Object obj = p61Var2.y0;
        int i2 = p61Var2.A0;
        String str9 = "pn";
        String str10 = "th";
        String str11 = "au";
        ge2 ge2Var2 = ge2.X;
        id2 id2Var4 = r61Var2.b;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var2 = jm1.X;
        if (i2 == 0) {
            id2Var = id2Var4;
            str = "im";
            x32.R(obj);
            r61Var2.h = rj5.Z;
            String strK02 = l80.k0(x34Var3, "id");
            if (strK02 != null) {
                if (!rp8.e0(strK02) && strK02.length() <= 200) {
                    h51 h51Var = h51.a;
                    if (h51.b(strK02)) {
                    }
                    if (strK02 != null) {
                        p61Var2.h0 = x34Var3;
                        p61Var2.i0 = strK02;
                        p61Var2.A0 = 1;
                        Object objP = r61Var2.p(p61Var2);
                        if (objP == jm1Var2) {
                            return jm1Var2;
                        }
                        str2 = strK02;
                        obj = objP;
                    }
                }
                strK02 = null;
                if (strK02 != null) {
                }
            }
            return dj9Var;
        }
        if (i2 == 1) {
            id2Var = id2Var4;
            str = "im";
            String str12 = p61Var2.i0;
            x34 x34Var4 = p61Var2.h0;
            x32.R(obj);
            str2 = str12;
            x34Var3 = x34Var4;
        } else {
            if (i2 == 2) {
                str6 = p61Var2.l0;
                z51 z51Var3 = p61Var2.j0;
                str2 = p61Var2.i0;
                x32.R(obj);
                z51Var = z51Var3;
                r61Var = r61Var2;
                z51Var.a.add(str2);
                z51Var.a.add(str6);
                r61Var.k++;
                return dj9Var;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str7 = p61Var2.p0;
                oj5Var = (oj5) p61Var2.o0;
                list = p61Var2.k0;
                z51Var2 = p61Var2.j0;
                str8 = p61Var2.i0;
                x32.R(obj);
                z51Var2.a.add(str7);
                z51Var2.a.add(str8);
                HashMap map2 = z51Var2.b;
                Set set = qj5.a;
                String strK = qj5.k(((mj5) oj5Var).a);
                arrayList2 = map2.get(strK);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map2.put(strK, arrayList2);
                }
                ((Collection) arrayList2).add(str7);
                z51Var2.c.put(str7, list);
                int i3 = r61Var2.k;
                r61Var2.k = i3 + 1;
                tt3.q0(i3);
                return dj9Var;
            }
            long j6 = p61Var2.x0;
            long j7 = p61Var2.w0;
            Collection collection = p61Var2.v0;
            String str13 = p61Var2.u0;
            ArrayList arrayList3 = collection;
            Iterator it = p61Var2.t0;
            Collection collection2 = p61Var2.s0;
            ?? r0 = p61Var2.r0;
            ?? r02 = p61Var2.q0;
            String str14 = p61Var2.p0;
            ?? r03 = (Iterator) p61Var2.o0;
            HashMap map3 = p61Var2.n0;
            String str15 = p61Var2.m0;
            ?? r04 = p61Var2.k0;
            z51 z51Var4 = p61Var2.j0;
            String str16 = p61Var2.i0;
            x34 x34Var5 = p61Var2.h0;
            x32.R(obj);
            ge2 ge2Var3 = ge2Var2;
            String str17 = str13;
            ge2 ge2Var4 = r02;
            ArrayList arrayList4 = r04;
            String str18 = str16;
            String str19 = "th";
            x34 x34Var6 = x34Var5;
            z51 z51Var5 = z51Var4;
            long j8 = j7;
            jm1Var = jm1Var2;
            Object obj2 = obj;
            p61 p61Var3 = p61Var2;
            String str20 = str14;
            qr2 qr2Var2 = r03;
            id2 id2Var5 = id2Var4;
            String str21 = "au";
            HashMap map4 = r0;
            HashMap map5 = map3;
            long j9 = j6;
            Iterator it2 = it;
            ArrayList arrayList5 = collection2;
            String str22 = "pn";
            String str23 = "im";
            List list2 = (List) obj2;
            z51Var5.c.put(str17, list2);
            z51 z51Var6 = z51Var5;
            Iterator it3 = it2;
            List list3 = list2;
            HashMap map6 = map4;
            long j10 = j9;
            p61 p61Var4 = p61Var3;
            str20 = str20;
            String str24 = str15;
            long j11 = j8;
            ArrayList arrayList6 = arrayList3;
            ge2 ge2Var5 = ge2Var4;
            arrayList6.add(list3);
            arrayList3 = arrayList5;
            p61Var3 = p61Var4;
            HashMap map7 = map5;
            str11 = str21;
            id2Var3 = id2Var5;
            if (!it3.hasNext()) {
                str21 = str11;
                String str25 = (String) it3.next();
                id2Var5 = id2Var3;
                list3 = (List) z51Var6.c.get(str25);
                if (list3 == null) {
                    p61Var3.h0 = x34Var6;
                    p61Var3.i0 = str18;
                    p61Var3.j0 = z51Var6;
                    p61Var3.k0 = arrayList4;
                    p61Var3.l0 = null;
                    p61Var3.m0 = str24;
                    p61Var3.n0 = map7;
                    p61Var3.o0 = qr2Var2;
                    p61Var3.p0 = str20;
                    p61Var3.q0 = ge2Var5;
                    p61Var3.r0 = map6;
                    ArrayList arrayList7 = arrayList3;
                    p61Var3.s0 = arrayList7;
                    p61Var3.t0 = it3;
                    p61Var3.u0 = str25;
                    p61Var3.v0 = arrayList7;
                    ge2Var4 = ge2Var5;
                    map5 = map7;
                    long j12 = j11;
                    p61Var3.w0 = j12;
                    long j13 = j10;
                    p61Var3.x0 = j13;
                    p61Var3.A0 = 3;
                    Object objL = sj5Var.L(str25, p61Var3);
                    if (objL != jm1Var) {
                        it2 = it3;
                        z51Var5 = z51Var6;
                        obj2 = objL;
                        j8 = j12;
                        str15 = str24;
                        arrayList5 = arrayList3;
                        map4 = map6;
                        str17 = str25;
                        j9 = j13;
                        List list22 = (List) obj2;
                        z51Var5.c.put(str17, list22);
                        z51 z51Var62 = z51Var5;
                        Iterator it32 = it2;
                        List list32 = list22;
                        HashMap map62 = map4;
                        long j102 = j9;
                        p61 p61Var42 = p61Var3;
                        str20 = str20;
                        String str242 = str15;
                        long j112 = j8;
                        ArrayList arrayList62 = arrayList3;
                        ge2 ge2Var52 = ge2Var4;
                        arrayList62.add(list32);
                        arrayList3 = arrayList5;
                        p61Var3 = p61Var42;
                        HashMap map72 = map5;
                        str11 = str21;
                        id2Var3 = id2Var5;
                        if (!it32.hasNext()) {
                            ge2 ge2Var6 = ge2Var52;
                            HashMap map8 = map72;
                            id2 id2Var6 = id2Var3;
                            String str26 = str11;
                            long j14 = j112;
                            long j15 = j102;
                            map62.put(str20, arrayList3);
                            if (ge2Var6.isEmpty()) {
                                j5 = j15;
                                p61Var2 = p61Var3;
                                arrayList = arrayList4;
                                map = map8;
                                j4 = j14;
                                z51Var = z51Var62;
                                Set set2 = qj5.a;
                                str242.getClass();
                                oj5VarC = qj5.c(str242, arrayList, nx7.g0(new tt(str242, (byte) 4), new ee9(new tt(new ps3(2, 999, 1), (byte) 1), new w5(str242, (byte) 27))), new z00(map, (byte) 1));
                                if (!oj5VarC.equals(nj5.a)) {
                                    if (!(oj5VarC instanceof mj5)) {
                                        k91.d();
                                        return null;
                                    }
                                    String str27 = zp8.N(str18, "local:", false) ? str18 : (String) ((de) id2Var6.c).a();
                                    String str28 = ((mj5) oj5VarC).a;
                                    String strK03 = l80.k0(x34Var6, str26);
                                    String strA02 = strK03 != null ? rp8.A0(500, strK03) : null;
                                    h51 h51Var2 = h51.a;
                                    String strD = h51.d(l80.k0(x34Var6, str19));
                                    boolean zW = l80.w(x34Var6, str22);
                                    String strK04 = l80.k0(x34Var6, str23);
                                    String strA03 = strK04 != null ? rp8.A0(40, strK04) : null;
                                    jm1 jm1Var3 = jm1Var;
                                    r61Var2 = this;
                                    long j16 = j4;
                                    e10 e10Var2 = new e10(r61Var2, new fk6(str27, str28, strA02, strD, null, true, zW, j4, j5, strA03, null, 1040), arrayList, str27, j16, null, (byte) 3);
                                    p61Var2.h0 = null;
                                    p61Var2.i0 = str18;
                                    p61Var2.j0 = z51Var;
                                    p61Var2.k0 = arrayList;
                                    p61Var2.l0 = null;
                                    p61Var2.m0 = null;
                                    p61Var2.n0 = null;
                                    p61Var2.o0 = oj5VarC;
                                    p61Var2.p0 = str27;
                                    p61Var2.q0 = null;
                                    p61Var2.r0 = null;
                                    p61Var2.s0 = null;
                                    p61Var2.t0 = null;
                                    p61Var2.u0 = null;
                                    p61Var2.v0 = null;
                                    p61Var2.w0 = j16;
                                    p61Var2.x0 = j5;
                                    p61Var2.A0 = 4;
                                    if (sj5Var.D(e10Var2, p61Var2) == jm1Var3) {
                                        return jm1Var3;
                                    }
                                    str7 = str27;
                                    str8 = str18;
                                    z51Var2 = z51Var;
                                    list = arrayList;
                                    oj5Var = oj5VarC;
                                    z51Var2.a.add(str7);
                                    z51Var2.a.add(str8);
                                    HashMap map22 = z51Var2.b;
                                    Set set3 = qj5.a;
                                    String strK2 = qj5.k(((mj5) oj5Var).a);
                                    arrayList2 = map22.get(strK2);
                                    if (arrayList2 == null) {
                                    }
                                    ((Collection) arrayList2).add(str7);
                                    z51Var2.c.put(str7, list);
                                    int i32 = r61Var2.k;
                                    r61Var2.k = i32 + 1;
                                    tt3.q0(i32);
                                    return dj9Var;
                                }
                                return dj9Var;
                            }
                            jLongValue = j15;
                            x34Var2 = x34Var6;
                            qr2Var = qr2Var2;
                            str5 = str18;
                            p61Var2 = p61Var3;
                            arrayList = arrayList4;
                            ge2Var2 = ge2Var3;
                            str9 = str22;
                            map = map8;
                            str11 = str26;
                            id2Var3 = id2Var6;
                            j3 = j14;
                            z51Var = z51Var62;
                            str4 = str242;
                            str3 = str23;
                            str10 = str19;
                            if (qr2Var.hasNext()) {
                                id2Var6 = id2Var3;
                                str23 = str3;
                                str22 = str9;
                                str19 = str10;
                                str26 = str11;
                                str18 = str5;
                                x34Var6 = x34Var2;
                                str242 = str4;
                                j4 = j3;
                                j5 = jLongValue;
                                Set set22 = qj5.a;
                                str242.getClass();
                                oj5VarC = qj5.c(str242, arrayList, nx7.g0(new tt(str242, (byte) 4), new ee9(new tt(new ps3(2, 999, 1), (byte) 1), new w5(str242, (byte) 27))), new z00(map, (byte) 1));
                                if (!oj5VarC.equals(nj5.a)) {
                                }
                                return dj9Var;
                            }
                            str20 = (String) qr2Var.next();
                            HashMap map9 = map;
                            ?? r05 = (List) z51Var.b.get(qj5.k(str20));
                            if (r05 == 0) {
                                ge2 ge2Var7 = ge2Var2;
                                qr2 qr2Var3 = qr2Var;
                                ArrayList arrayList8 = new ArrayList(j81.r0(ge2Var7, 10));
                                str23 = str3;
                                str22 = str9;
                                str19 = str10;
                                z51Var62 = z51Var;
                                x34Var6 = x34Var2;
                                str242 = str4;
                                j112 = j3;
                                j102 = jLongValue;
                                arrayList4 = arrayList;
                                ge2Var52 = ge2Var7;
                                it32 = ge2Var7.iterator();
                                map62 = map9;
                                arrayList3 = arrayList8;
                                p61Var3 = p61Var2;
                                qr2Var2 = qr2Var3;
                                ge2Var3 = ge2Var2;
                                str18 = str5;
                                map72 = map62;
                            } else {
                                qr2 qr2Var32 = qr2Var;
                                ArrayList arrayList82 = new ArrayList(j81.r0(ge2Var7, 10));
                                str23 = str3;
                                str22 = str9;
                                str19 = str10;
                                z51Var62 = z51Var;
                                x34Var6 = x34Var2;
                                str242 = str4;
                                j112 = j3;
                                j102 = jLongValue;
                                arrayList4 = arrayList;
                                ge2Var52 = ge2Var7;
                                it32 = ge2Var7.iterator();
                                map62 = map9;
                                arrayList3 = arrayList82;
                                p61Var3 = p61Var2;
                                qr2Var2 = qr2Var32;
                                ge2Var3 = ge2Var2;
                                str18 = str5;
                                map72 = map62;
                            }
                            if (!it32.hasNext()) {
                            }
                        }
                    }
                    return jm1Var;
                }
                map5 = map72;
                p61Var42 = p61Var3;
                arrayList5 = arrayList3;
                arrayList62 = arrayList5;
                ge2Var52 = ge2Var52;
                arrayList62.add(list32);
                arrayList3 = arrayList5;
                p61Var3 = p61Var42;
                HashMap map722 = map5;
                str11 = str21;
                id2Var3 = id2Var5;
                if (!it32.hasNext()) {
                }
            }
        }
        z51Var = (z51) obj;
        long[] jArrF0 = l80.f0(x34Var3, "s");
        if (jArrF0 == null) {
            jArrF0 = new long[0];
        }
        int length = jArrF0.length;
        if (length != 0) {
            if (length != 1) {
                Y = new ArrayList(jArrF0.length);
                int length2 = jArrF0.length;
                int i4 = 0;
                while (i4 < length2) {
                    Y.add(Long.valueOf(jArrF0[i4]));
                    i4++;
                    jArrF0 = jArrF0;
                }
            } else {
                Y = r55.Y(Long.valueOf(jArrF0[0]));
            }
            id2Var2 = id2Var;
            ge2Var = Y;
        } else {
            id2Var2 = id2Var;
            ge2Var = ge2Var2;
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it4 = ge2Var.iterator();
        while (it4.hasNext()) {
            id2 id2Var7 = id2Var2;
            String strS = r61Var2.s(new Long(((Number) it4.next()).longValue()));
            if (strS != null) {
                arrayList9.add(strS);
            }
            id2Var2 = id2Var7;
        }
        id2 id2Var8 = id2Var2;
        String strK05 = l80.k0(x34Var3, "r");
        if (strK05 == null || rp8.e0(strK05)) {
            strK05 = null;
        }
        Long lH03 = l80.h0(x34Var3, "c");
        if (lH03 != null) {
            if (lH03.longValue() <= 0) {
                lH03 = null;
            }
            if (lH03 != null) {
                long jLongValue2 = lH03.longValue();
                id2Var3 = id2Var8;
                j2 = jLongValue2;
                j = 0;
            }
            lH0 = l80.h0(x34Var3, "up");
            if (lH0 != null) {
                if (lH0.longValue() <= j) {
                    lH0 = null;
                }
                if (lH0 != null) {
                    jLongValue = lH0.longValue();
                }
                strK0 = l80.k0(x34Var3, "t");
                if (strK0 != null) {
                    if (rp8.e0(strK0)) {
                        strK0 = null;
                    }
                    if (strK0 != null) {
                        strA0 = rp8.A0(500, strK0);
                    }
                    String str29 = strA0;
                    r61Var2.a(1L);
                    if (strK05 == null) {
                        HashSet hashSet = z51Var.a;
                        if (!hashSet.contains(str2) && !hashSet.contains(strK05) && !hashSet.contains(rp8.m0(strK05, "VL"))) {
                            String strK06 = l80.k0(x34Var3, "au");
                            String strA04 = strK06 != null ? rp8.A0(500, strK06) : null;
                            h51 h51Var3 = h51.a;
                            String strD2 = h51.d(l80.k0(x34Var3, "th"));
                            h34 h34Var = (h34) x34Var3.get("ed");
                            if (h34Var != null) {
                                c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
                                Boolean boolD = c44Var != null ? i34.d(c44Var) : null;
                                boolean zBooleanValue = boolD != null ? boolD.booleanValue() : false;
                                boolean zW2 = l80.w(x34Var3, "pn");
                                String strK07 = l80.k0(x34Var3, str);
                                String strA05 = strK07 == null ? rp8.A0(40, strK07) : null;
                                lH02 = l80.h0(x34Var3, "rc");
                                if (lH02 != null) {
                                    long jLongValue3 = lH02.longValue();
                                    if (j > jLongValue3 || jLongValue3 >= 1000001) {
                                        lH02 = null;
                                    }
                                    if (lH02 != null) {
                                        num = new Integer((int) lH02.longValue());
                                    }
                                    String str30 = strK05;
                                    long j17 = j2;
                                    e10Var = new e10(r61Var2, new fk6(str2, str29, strA04, strD2, str30, zBooleanValue, zW2, j2, jLongValue, strA05, num), arrayList9, str2, j17, null, (byte) 2);
                                    r61Var = r61Var2;
                                    p61Var2.h0 = null;
                                    p61Var2.i0 = str2;
                                    p61Var2.j0 = z51Var;
                                    p61Var2.k0 = null;
                                    p61Var2.l0 = str30;
                                    p61Var2.m0 = null;
                                    p61Var2.n0 = null;
                                    p61Var2.w0 = j17;
                                    p61Var2.x0 = jLongValue;
                                    p61Var2.A0 = 2;
                                    jm1Var = jm1Var2;
                                    if (sj5Var.D(e10Var, p61Var2) != jm1Var) {
                                        str6 = str30;
                                        z51Var.a.add(str2);
                                        z51Var.a.add(str6);
                                        r61Var.k++;
                                        return dj9Var;
                                    }
                                    return jm1Var;
                                }
                                num = null;
                                String str302 = strK05;
                                long j172 = j2;
                                e10Var = new e10(r61Var2, new fk6(str2, str29, strA04, strD2, str302, zBooleanValue, zW2, j2, jLongValue, strA05, num), arrayList9, str2, j172, null, (byte) 2);
                                r61Var = r61Var2;
                                p61Var2.h0 = null;
                                p61Var2.i0 = str2;
                                p61Var2.j0 = z51Var;
                                p61Var2.k0 = null;
                                p61Var2.l0 = str302;
                                p61Var2.m0 = null;
                                p61Var2.n0 = null;
                                p61Var2.w0 = j172;
                                p61Var2.x0 = jLongValue;
                                p61Var2.A0 = 2;
                                jm1Var = jm1Var2;
                                if (sj5Var.D(e10Var, p61Var2) != jm1Var) {
                                }
                                return jm1Var;
                            }
                            boolean zW22 = l80.w(x34Var3, "pn");
                            String strK072 = l80.k0(x34Var3, str);
                            if (strK072 == null) {
                            }
                            lH02 = l80.h0(x34Var3, "rc");
                            if (lH02 != null) {
                            }
                            num = null;
                            String str3022 = strK05;
                            long j1722 = j2;
                            e10Var = new e10(r61Var2, new fk6(str2, str29, strA04, strD2, str3022, zBooleanValue, zW22, j2, jLongValue, strA05, num), arrayList9, str2, j1722, null, (byte) 2);
                            r61Var = r61Var2;
                            p61Var2.h0 = null;
                            p61Var2.i0 = str2;
                            p61Var2.j0 = z51Var;
                            p61Var2.k0 = null;
                            p61Var2.l0 = str3022;
                            p61Var2.m0 = null;
                            p61Var2.n0 = null;
                            p61Var2.w0 = j1722;
                            p61Var2.x0 = jLongValue;
                            p61Var2.A0 = 2;
                            jm1Var = jm1Var2;
                            if (sj5Var.D(e10Var, p61Var2) != jm1Var) {
                            }
                            return jm1Var;
                        }
                    } else {
                        x34Var2 = x34Var3;
                        jm1Var = jm1Var2;
                        str3 = str;
                        long j18 = j2;
                        if (!z51Var.a.contains(str2)) {
                            HashMap map10 = new HashMap();
                            j3 = j18;
                            qr2Var = new qr2(nx7.g0(new tt(str29, (byte) 4), new ee9(new tt(new ps3(2, 999, 1), (byte) 1), new w5(str29, (byte) 27))));
                            map = map10;
                            str4 = str29;
                            arrayList = arrayList9;
                            str5 = str2;
                            if (qr2Var.hasNext()) {
                            }
                        }
                    }
                    return dj9Var;
                }
                strA0 = (String) id2Var3.d;
                String str292 = strA0;
                r61Var2.a(1L);
                if (strK05 == null) {
                }
                return dj9Var;
            }
            jLongValue = j2;
            strK0 = l80.k0(x34Var3, "t");
            if (strK0 != null) {
            }
            strA0 = (String) id2Var3.d;
            String str2922 = strA0;
            r61Var2.a(1L);
            if (strK05 == null) {
            }
            return dj9Var;
        }
        id2Var3 = id2Var8;
        j = 0;
        j2 = id2Var3.a;
        lH0 = l80.h0(x34Var3, "up");
        if (lH0 != null) {
        }
        jLongValue = j2;
        strK0 = l80.k0(x34Var3, "t");
        if (strK0 != null) {
        }
        strA0 = (String) id2Var3.d;
        String str29222 = strA0;
        r61Var2.a(1L);
        if (strK05 == null) {
        }
        return dj9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x098e, code lost:
    
        if (n(r2) == r4) goto L534;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:107:0x022e, B:91:0x01de], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:119:0x0258, B:116:0x024f], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:133:0x0289, B:141:0x02a7], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:144:0x02c5, B:152:0x02e4], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:152:0x02e4, B:144:0x02c5], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:155:0x02ec, B:158:0x02f7], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:158:0x02f7, B:155:0x02ec], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:180:0x0366, B:181:0x036a], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:202:0x03cd, B:210:0x03ec], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:213:0x040a, B:216:0x0415], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:219:0x041f, B:222:0x042a], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:286:0x0539, B:313:0x05aa], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:294:0x0551, B:313:0x05aa], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:313:0x05aa, B:276:0x051a], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:412:0x0792, B:406:0x0772], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:428:0x07cf, B:425:0x07c6], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:446:0x0822, B:454:0x0841], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:499:0x08ee, B:491:0x08d6], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:501:0x08f2, B:502:0x08f4], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:504:0x08fc, B:501:0x08f2], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:69:0x0173, B:70:0x0175], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:69:0x0173, B:80:0x01a9], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:89:0x01d2, B:91:0x01de], limit reached: 526 */
    /* JADX WARN: Path cross not found for [B:91:0x01de, B:92:0x01e0], limit reached: 526 */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x046b A[PHI: r0 r4 r31
      0x046b: PHI (r0v80 dj9) = (r0v194 dj9), (r0v195 dj9), (r0v196 dj9), (r0v197 dj9), (r0v198 dj9), (r0v199 dj9), (r0v200 dj9) binds: [B:521:0x0954, B:480:0x08ae, B:472:0x0889, B:466:0x0875, B:460:0x0861, B:255:0x04c9, B:230:0x0469] A[DONT_GENERATE, DONT_INLINE]
      0x046b: PHI (r4v3 jm1) = (r4v1 jm1), (r4v1 jm1), (r4v1 jm1), (r4v1 jm1), (r4v1 jm1), (r4v1 jm1), (r4v9 jm1) binds: [B:521:0x0954, B:480:0x08ae, B:472:0x0889, B:466:0x0875, B:460:0x0861, B:255:0x04c9, B:230:0x0469] A[DONT_GENERATE, DONT_INLINE]
      0x046b: PHI (r31v13 java.lang.String) = 
      (r31v1 java.lang.String)
      (r31v2 java.lang.String)
      (r31v3 java.lang.String)
      (r31v4 java.lang.String)
      (r31v5 java.lang.String)
      (r31v11 java.lang.String)
      (r31v15 java.lang.String)
     binds: [B:521:0x0954, B:480:0x08ae, B:472:0x0889, B:466:0x0875, B:460:0x0861, B:255:0x04c9, B:230:0x0469] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013b A[PHI: r0
      0x013b: PHI (r0v171 ??) = (r0v140 ??), (r0v147 ??), (r0v161 ??), (r0v169 ??), (r0v174 ??) binds: [B:164:0x031d, B:109:0x0234, B:82:0x01ba, B:62:0x015f, B:49:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0907  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013c A[PHI: r10
      0x013c: PHI (r10v4 dj9) = 
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
      (r10v7 dj9)
      (r10v3 dj9)
      (r10v3 dj9)
     binds: [B:43:0x0128, B:167:0x0325, B:112:0x023e, B:160:0x030a, B:162:0x0317, B:164:0x031d, B:85:0x01c4, B:109:0x0234, B:65:0x0168, B:82:0x01ba, B:53:0x0146, B:55:0x0149, B:60:0x0159, B:62:0x015f, B:50:0x013b, B:46:0x0132, B:49:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x096d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v109, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v140, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v147 */
    /* JADX WARN: Type inference failed for: r0v161 */
    /* JADX WARN: Type inference failed for: r0v162 */
    /* JADX WARN: Type inference failed for: r0v169, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v171 */
    /* JADX WARN: Type inference failed for: r0v174, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v192 */
    /* JADX WARN: Type inference failed for: r0v193 */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String, x34] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45, types: [int] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r52v0, types: [r61] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:525:0x095b -> B:526:0x095f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(ee9 ee9Var, fk1 fk1Var) throws r41 {
        q61 q61Var;
        int i;
        Iterator de9Var;
        ?? r3;
        x34 x34Var;
        String strK0;
        int i2;
        int i3;
        i iVar;
        String str;
        String str2;
        String strK02;
        bu buVar;
        String strK03;
        wm6 wm6Var;
        Object tg7Var;
        Object value;
        yg2 yg2Var;
        yg2 yg2Var2;
        Long lH0;
        nd6 nd6Var;
        String strK04;
        String strK05;
        long[] jArrF0;
        String strS;
        String strK06;
        int i4;
        dj9 dj9Var;
        jm1 jm1Var;
        long size;
        xb8 xb8Var;
        String strK07;
        Long lH02;
        dc dcVar;
        ?? J;
        i iVar2;
        int i5;
        if (fk1Var instanceof q61) {
            q61Var = (q61) fk1Var;
            int i6 = q61Var.n0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                q61Var.n0 = i6 - Integer.MIN_VALUE;
            } else {
                q61Var = new q61(this, fk1Var);
            }
        }
        Object obj = q61Var.l0;
        int i7 = q61Var.n0;
        jm1 jm1Var2 = jm1.X;
        String str3 = "song";
        int i8 = 10;
        i iVar3 = this.d;
        int i9 = 2;
        boolean z = false;
        ?? r12 = 1;
        boolean z2 = true;
        boolean z3 = false;
        ?? r13 = 0;
        if (i7 == 0) {
            i = 3;
            x32.R(obj);
            iVar3.l(rj5.X, new Float(0.0f));
            ee9Var.getClass();
            de9Var = new de9(ee9Var);
            r3 = 1;
            while (true) {
                if (!de9Var.hasNext()) {
                }
            }
        } else {
            if (i7 == 1) {
                int i10 = q61Var.k0;
                strK0 = q61Var.j0;
                x34Var = q61Var.i0;
                i = 3;
                de9Var = q61Var.h0;
                x32.R(obj);
                i2 = i10;
                q61Var.h0 = de9Var;
                q61Var.i0 = r13;
                q61Var.j0 = r13;
                q61Var.k0 = i2;
                q61Var.n0 = i9;
                int iHashCode = strK0.hashCode();
                i3 = i9;
                boolean z4 = z2;
                aj0 aj0Var = this.a;
                int i11 = i2;
                boolean z5 = this.c;
                Iterator it = de9Var;
                iVar = iVar3;
                dj9 dj9Var2 = dj9.a;
                switch (iHashCode) {
                    case -1409097913:
                        str = str3;
                        if (strK0.equals("artist")) {
                            x34Var.getClass();
                            String strK08 = l80.k0(x34Var, "id");
                            if (strK08 != null && !rp8.e0(strK08) && strK08.length() <= 200) {
                                for (int i12 = 0; i12 < strK08.length(); i12++) {
                                    if (!Character.isISOControl(strK08.charAt(i12))) {
                                    }
                                }
                                str2 = strK08;
                                if (str2 != null && (strK02 = l80.k0(x34Var, "n")) != null) {
                                    if (rp8.e0(strK02)) {
                                        strK02 = null;
                                    }
                                    if (strK02 == null) {
                                        String strA0 = rp8.A0(500, strK02);
                                        h51 h51Var = h51.a;
                                        String strD = h51.d(l80.k0(x34Var, "th"));
                                        boolean zW = l80.w(x34Var, "ch");
                                        Long lH03 = l80.h0(x34Var, "f");
                                        buVar = new bu(str2, strA0, strD, zW, (lH03 == null || lH03.longValue() <= 0) ? null : lH03, 0L, l80.w(x34Var, "pc"), 32);
                                    }
                                    if (buVar != null) {
                                        ArrayList arrayList = this.y;
                                        arrayList.add(buVar);
                                        if (arrayList.size() >= 500) {
                                            ?? J2 = j(q61Var);
                                            dj9Var = J2;
                                            if (J2 == jm1Var2) {
                                                dj9Var2 = dj9Var;
                                                break;
                                            }
                                        }
                                    }
                                }
                                buVar = null;
                                if (buVar != null) {
                                }
                            }
                            str2 = null;
                            if (str2 != null) {
                                if (rp8.e0(strK02)) {
                                }
                                if (strK02 == null) {
                                }
                                if (buVar != null) {
                                }
                            }
                            buVar = null;
                            if (buVar != null) {
                            }
                        }
                        break;
                    case -1087772684:
                        str = str3;
                        if (strK0.equals("lyrics")) {
                            this.h = rj5.j0;
                            ArrayList arrayList2 = this.w;
                            arrayList2.add(x34Var);
                            if (arrayList2.size() >= 500) {
                                ?? F = f(q61Var);
                                dj9Var = F;
                                if (F == jm1Var2) {
                                }
                            }
                        }
                        break;
                    case -914534658:
                        str = str3;
                        if (strK0.equals("aliases")) {
                            ?? M = m(x34Var, q61Var);
                            dj9Var = M;
                            if (M == jm1Var2) {
                            }
                        }
                        break;
                    case -891990146:
                        str = str3;
                        if (strK0.equals("streak")) {
                            ?? O = o(x34Var, q61Var);
                            dj9Var = O;
                            if (O == jm1Var2) {
                            }
                        }
                        break;
                    case -405568764:
                        str = str3;
                        if (strK0.equals("podcast")) {
                            x34Var.getClass();
                            String strA = s61.a(l80.k0(x34Var, "id"));
                            if (strA != null && (strK03 = l80.k0(x34Var, "t")) != null) {
                                if (rp8.e0(strK03)) {
                                    strK03 = null;
                                }
                                if (strK03 != null) {
                                    String strA02 = rp8.A0(1000, strK03);
                                    String strK09 = l80.k0(x34Var, "au");
                                    String strA03 = strK09 != null ? rp8.A0(500, strK09) : null;
                                    h51 h51Var2 = h51.a;
                                    String strD2 = h51.d(l80.k0(x34Var, "th"));
                                    String strA2 = s61.a(l80.k0(x34Var, "ch"));
                                    Long lH04 = l80.h0(x34Var, "s");
                                    Long l = (lH04 == null || lH04.longValue() <= 0) ? null : lH04;
                                    Long lH05 = l80.h0(x34Var, "ec");
                                    if (lH05 != null) {
                                        long jLongValue = lH05.longValue();
                                        if (0 > jLongValue || jLongValue >= 1000001) {
                                            lH05 = null;
                                        }
                                        Integer numValueOf = lH05 != null ? Integer.valueOf((int) lH05.longValue()) : null;
                                        wm6Var = new wm6(strA, strA02, strA03, strD2, strA2, l, 0L, numValueOf, 64);
                                    }
                                    wm6Var = new wm6(strA, strA02, strA03, strD2, strA2, l, 0L, numValueOf, 64);
                                }
                                if (wm6Var != null) {
                                    ArrayList arrayList3 = this.A;
                                    arrayList3.add(wm6Var);
                                    if (arrayList3.size() >= 500) {
                                        ?? J3 = j(q61Var);
                                        dj9Var = J3;
                                        if (J3 == jm1Var2) {
                                        }
                                    }
                                }
                            }
                            wm6Var = null;
                            if (wm6Var != null) {
                            }
                        }
                        break;
                    case 3244:
                        str = str3;
                        if (strK0.equals("eq")) {
                            Object obj2 = x34Var.get("data");
                            x34 x34Var2 = obj2 instanceof x34 ? (x34) obj2 : null;
                            if (x34Var2 != null) {
                                try {
                                } catch (Throwable th) {
                                    tg7Var = new tg7(th);
                                }
                                tg7Var = (yg2) ((p34) aj0Var.h0).b(yg2.Companion.serializer(), x34Var2.toString());
                                if (tg7Var instanceof tg7) {
                                    tg7Var = null;
                                }
                                yg2 yg2Var3 = (yg2) tg7Var;
                                if (yg2Var3 != null) {
                                    sj8 sj8Var = kh2.c;
                                    do {
                                        value = sj8Var.getValue();
                                        yg2 yg2Var4 = (yg2) value;
                                        List list = yg2Var4.c;
                                        ?? arrayList4 = yg2Var4.a;
                                        List list2 = yg2Var4.d;
                                        List list3 = yg2Var3.c;
                                        ArrayList arrayList5 = new ArrayList();
                                        for (Object obj3 : list3) {
                                            oh2 oh2Var = (oh2) obj3;
                                            if (rp8.e0(oh2Var.a)) {
                                                yg2Var2 = yg2Var4;
                                            } else {
                                                List list4 = yg2Var4.c;
                                                if (list4 == null || !list4.isEmpty()) {
                                                    Iterator it2 = list4.iterator();
                                                    while (it2.hasNext()) {
                                                        Iterator it3 = it2;
                                                        yg2Var2 = yg2Var4;
                                                        if (tt3.o0(((oh2) it2.next()).a, oh2Var.a)) {
                                                            break;
                                                        }
                                                        it2 = it3;
                                                        yg2Var4 = yg2Var2;
                                                    }
                                                    yg2Var2 = yg2Var4;
                                                    arrayList5.add(obj3);
                                                } else {
                                                    yg2Var2 = yg2Var4;
                                                    arrayList5.add(obj3);
                                                }
                                            }
                                            yg2Var4 = yg2Var2;
                                        }
                                        yg2 yg2Var5 = yg2Var4;
                                        ArrayList arrayListB1 = i81.b1(list, arrayList5);
                                        List list5 = yg2Var3.d;
                                        ArrayList arrayList6 = new ArrayList();
                                        for (Object obj4 : list5) {
                                            gh2 gh2Var = (gh2) obj4;
                                            if (!rp8.e0(gh2Var.a)) {
                                                if (list2 == null || !list2.isEmpty()) {
                                                    Iterator it4 = list2.iterator();
                                                    while (it4.hasNext()) {
                                                        if (tt3.o0(((gh2) it4.next()).a, gh2Var.a)) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                arrayList6.add(obj4);
                                            }
                                        }
                                        ArrayList arrayListB12 = i81.b1(list2, arrayList6);
                                        if (z5) {
                                            List list6 = yg2Var3.a;
                                            if (list6.size() != arrayList4.size()) {
                                                list6 = null;
                                            }
                                            if (list6 != null) {
                                                arrayList4 = new ArrayList(j81.r0(list6, 10));
                                                Iterator it5 = list6.iterator();
                                                while (it5.hasNext()) {
                                                    arrayList4.add(Double.valueOf(v62.z(((Number) it5.next()).doubleValue(), -12.0d, 12.0d)));
                                                }
                                            }
                                            og2 og2Var = yg2Var3.b;
                                            if (og2Var instanceof mg2) {
                                                if (!arrayListB12.isEmpty()) {
                                                    int size2 = arrayListB12.size();
                                                    int i13 = 0;
                                                    while (i13 < size2) {
                                                        Object obj5 = arrayListB12.get(i13);
                                                        i13++;
                                                        if (tt3.o0(((gh2) obj5).a, ((mg2) og2Var).a)) {
                                                        }
                                                    }
                                                }
                                                og2Var = null;
                                            }
                                            if (og2Var == null) {
                                                og2Var = yg2Var5.b;
                                            }
                                            og2Var.getClass();
                                            yg2Var = new yg2(arrayList4, og2Var, arrayListB1, arrayListB12);
                                        } else {
                                            yg2Var = yg2.a(yg2Var5, null, null, arrayListB1, arrayListB12, 3);
                                        }
                                    } while (!sj8Var.l(value, yg2Var));
                                    kh2.f(0L);
                                    break;
                                }
                            }
                        }
                        break;
                    case 100571:
                        str = str3;
                        if (strK0.equals("end")) {
                            this.j = z4;
                            break;
                        }
                        break;
                    case 110119:
                        str = str3;
                        if (strK0.equals("old") && (lH0 = l80.h0(x34Var, "s")) != null) {
                            long jLongValue2 = lH0.longValue();
                            long[] jArrF02 = l80.f0(x34Var, "m");
                            if (jArrF02 != null) {
                                int i14 = 0;
                                while (true) {
                                    int i15 = i14 + 2;
                                    if (i15 >= jArrF02.length) {
                                        break;
                                    } else {
                                        long j = jArrF02[i14];
                                        long j2 = jArrF02[i14 + 1];
                                        long j3 = jArrF02[i15];
                                        long[] jArr = new long[4];
                                        jArr[0] = jLongValue2;
                                        jArr[z4 ? 1 : 0] = j;
                                        jArr[i3] = j2;
                                        jArr[i] = j3;
                                        this.C.add(jArr);
                                        i14 += 3;
                                    }
                                }
                            }
                        }
                        break;
                    case 110997:
                        str = str3;
                        if (strK0.equals("pin")) {
                            String strK010 = l80.k0(x34Var, "id");
                            if (strK010 != null) {
                                String str4 = (rp8.e0(strK010) || strK010.length() > 300) ? null : strK010;
                                if (str4 != null && (strK04 = l80.k0(x34Var, "ty")) != null) {
                                    String str5 = G.contains(strK04) ? strK04 : null;
                                    if (str5 != null && (strK05 = l80.k0(x34Var, "tg")) != null) {
                                        String str6 = (rp8.e0(strK05) || strK05.length() > 200) ? null : strK05;
                                        if (str6 != null) {
                                            String strK011 = l80.k0(x34Var, "t");
                                            if (strK011 == null) {
                                                strK011 = "";
                                            }
                                            String strA04 = rp8.A0(500, strK011);
                                            String strK012 = l80.k0(x34Var, "st");
                                            String strA05 = strK012 != null ? rp8.A0(500, strK012) : null;
                                            h51 h51Var3 = h51.a;
                                            String strD3 = h51.d(l80.k0(x34Var, "th"));
                                            boolean zW2 = l80.w(x34Var, "x");
                                            Long lH06 = l80.h0(x34Var, "c");
                                            nd6Var = new nd6(str4, str5, str6, strA04, strA05, strD3, zW2, lH06 != null ? lH06.longValue() : 0L);
                                        }
                                        if (nd6Var != null) {
                                            this.B.add(nd6Var);
                                            break;
                                        }
                                    }
                                }
                            }
                            nd6Var = null;
                            if (nd6Var != null) {
                            }
                        }
                        break;
                    case 3076183:
                        str = str3;
                        if (strK0.equals("days") && (jArrF0 = l80.f0(x34Var, "d")) != null) {
                            ArrayList arrayList7 = new ArrayList(jArrF0.length);
                            int length = jArrF0.length;
                            int i16 = 0;
                            int i17 = 0;
                            while (i16 < length) {
                                long j4 = jArrF0[i16];
                                int i18 = i17 + 1;
                                if (i17 != 0) {
                                    j4 = j + j4;
                                }
                                arrayList7.add(new Long(j4));
                                i16++;
                                j = j4;
                                i17 = i18;
                            }
                            this.D = arrayList7;
                            break;
                        }
                        break;
                    case 3440673:
                        str = str3;
                        if (strK0.equals("pick") && (strS = s(l80.h0(x34Var, "s"))) != null && (strK06 = l80.k0(x34Var, "src")) != null) {
                            if (rp8.e0(strK06) || strK06.length() > 64) {
                                strK06 = null;
                            }
                            if (strK06 != null) {
                                Long lH07 = l80.h0(x34Var, "at");
                                l25 l25Var = new l25(lH07 != null ? lH07.longValue() : this.b.a, strS, strK06);
                                ArrayList arrayList8 = this.x;
                                arrayList8.add(l25Var);
                                if (arrayList8.size() >= 500) {
                                    ?? G2 = g(q61Var);
                                    dj9Var = G2;
                                    if (G2 == jm1Var2) {
                                    }
                                }
                            }
                        }
                        break;
                    case 3536149:
                        if (strK0.equals(str3)) {
                            this.h = rj5.Y;
                            Long lH08 = l80.h0(x34Var, "i");
                            ArrayList arrayList9 = this.e;
                            if (lH08 != null) {
                                str = str3;
                                jm1Var = jm1Var2;
                                size = lH08.longValue();
                            } else {
                                jm1Var = jm1Var2;
                                str = str3;
                                size = arrayList9.size();
                            }
                            if (size > 2147483647L) {
                                size = 2147483647L;
                            }
                            int i19 = (int) size;
                            if (i19 >= arrayList9.size() && i19 <= arrayList9.size() + 1000) {
                                while (arrayList9.size() < i19) {
                                    arrayList9.add(null);
                                }
                                arrayList9.add(null);
                                String strA3 = s61.a(l80.k0(x34Var, "id"));
                                if (strA3 != null) {
                                    String strK013 = l80.k0(x34Var, "t");
                                    if (strK013 == null) {
                                        strK013 = "";
                                    }
                                    String strA06 = rp8.A0(1000, strK013);
                                    String strK014 = l80.k0(x34Var, "an");
                                    if (strK014 == null) {
                                        strK014 = "";
                                    }
                                    String strA07 = rp8.A0(1000, strK014);
                                    String strK015 = l80.k0(x34Var, "ai");
                                    if (strK015 == null) {
                                        strK015 = "";
                                    }
                                    String strA08 = rp8.A0(1000, strK015);
                                    String strA4 = s61.a(l80.k0(x34Var, "al"));
                                    String strK016 = l80.k0(x34Var, "alt");
                                    String strA09 = strK016 != null ? rp8.A0(1000, strK016) : null;
                                    Long lH09 = l80.h0(x34Var, "d");
                                    if (lH09 != null) {
                                        long jLongValue3 = lH09.longValue();
                                        if (1 > jLongValue3 || jLongValue3 >= 86401) {
                                            lH09 = null;
                                        }
                                        Integer numValueOf2 = lH09 != null ? Integer.valueOf((int) lH09.longValue()) : null;
                                        h51 h51Var4 = h51.a;
                                        String strD4 = h51.d(l80.k0(x34Var, "th"));
                                        boolean zW3 = l80.w(x34Var, "x");
                                        boolean zW4 = l80.w(x34Var, "v");
                                        Long lH010 = l80.h0(x34Var, "lk");
                                        Long l2 = (lH010 != null || lH010.longValue() <= 0) ? null : lH010;
                                        Long lH011 = l80.h0(x34Var, "ad");
                                        xb8Var = new xb8(strA3, strA06, strA07, strA08, strA4, strA09, numValueOf2, strD4, zW3, zW4, l2, (lH011 != null || lH011.longValue() <= 0) ? null : lH011, null, l80.w(x34Var, "b"), l80.w(x34Var, "u"), l80.w(x34Var, "e"), 61440);
                                    }
                                    h51 h51Var42 = h51.a;
                                    String strD42 = h51.d(l80.k0(x34Var, "th"));
                                    boolean zW32 = l80.w(x34Var, "x");
                                    boolean zW42 = l80.w(x34Var, "v");
                                    Long lH0102 = l80.h0(x34Var, "lk");
                                    if (lH0102 != null) {
                                    }
                                    Long lH0112 = l80.h0(x34Var, "ad");
                                    xb8Var = new xb8(strA3, strA06, strA07, strA08, strA4, strA09, numValueOf2, strD42, zW32, zW42, l2, (lH0112 != null || lH0112.longValue() <= 0) ? null : lH0112, null, l80.w(x34Var, "b"), l80.w(x34Var, "u"), l80.w(x34Var, "e"), 61440);
                                } else {
                                    xb8Var = null;
                                }
                                ArrayList arrayList10 = this.u;
                                if (xb8Var != null) {
                                    arrayList10.add(new g76(new Integer(i19), xb8Var));
                                }
                                if (arrayList10.size() >= 500) {
                                    ?? K = k(q61Var);
                                    jm1Var2 = jm1Var;
                                    dj9Var = K;
                                    if (K == jm1Var2) {
                                    }
                                }
                            }
                            jm1Var2 = jm1Var;
                            break;
                        } else {
                            str = str3;
                            break;
                        }
                        break;
                    case 92896879:
                        if (strK0.equals("album")) {
                            x34Var.getClass();
                            String strA5 = s61.a(l80.k0(x34Var, "id"));
                            if (strA5 != null && (strK07 = l80.k0(x34Var, "t")) != null) {
                                if (rp8.e0(strK07)) {
                                    strK07 = null;
                                }
                                if (strK07 != null) {
                                    String strA010 = rp8.A0(1000, strK07);
                                    String strK017 = l80.k0(x34Var, "an");
                                    if (strK017 == null) {
                                        strK017 = "";
                                    }
                                    String strA011 = rp8.A0(1000, strK017);
                                    String strK018 = l80.k0(x34Var, "ai");
                                    if (strK018 == null) {
                                        strK018 = "";
                                    }
                                    String strA012 = rp8.A0(1000, strK018);
                                    Long lH012 = l80.h0(x34Var, "y");
                                    if (lH012 != null) {
                                        long jLongValue4 = lH012.longValue();
                                        if (1 > jLongValue4 || jLongValue4 >= 3001) {
                                            lH012 = null;
                                        }
                                        Integer numValueOf3 = lH012 != null ? Integer.valueOf((int) lH012.longValue()) : null;
                                        h51 h51Var5 = h51.a;
                                        String strD5 = h51.d(l80.k0(x34Var, "th"));
                                        String strA6 = s61.a(l80.k0(x34Var, "pl"));
                                        lH02 = l80.h0(x34Var, "sc");
                                        if (lH02 != null) {
                                            long jLongValue5 = lH02.longValue();
                                            if (0 > jLongValue5 || jLongValue5 >= 100001) {
                                                lH02 = null;
                                            }
                                            Integer numValueOf4 = lH02 != null ? Integer.valueOf((int) lH02.longValue()) : null;
                                            Long lH013 = l80.h0(x34Var, "s");
                                            dcVar = new dc(strA5, strA010, strA011, strA012, numValueOf3, strD5, strA6, numValueOf4, (lH013 != null || lH013.longValue() <= 0) ? null : lH013, 0L, l80.w(x34Var, "up"), 512);
                                        }
                                        Long lH0132 = l80.h0(x34Var, "s");
                                        dcVar = new dc(strA5, strA010, strA011, strA012, numValueOf3, strD5, strA6, numValueOf4, (lH0132 != null || lH0132.longValue() <= 0) ? null : lH0132, 0L, l80.w(x34Var, "up"), 512);
                                    }
                                    h51 h51Var52 = h51.a;
                                    String strD52 = h51.d(l80.k0(x34Var, "th"));
                                    String strA62 = s61.a(l80.k0(x34Var, "pl"));
                                    lH02 = l80.h0(x34Var, "sc");
                                    if (lH02 != null) {
                                    }
                                    Long lH01322 = l80.h0(x34Var, "s");
                                    dcVar = new dc(strA5, strA010, strA011, strA012, numValueOf3, strD52, strA62, numValueOf4, (lH01322 != null || lH01322.longValue() <= 0) ? null : lH01322, 0L, l80.w(x34Var, "up"), 512);
                                }
                                if (dcVar != null) {
                                    ArrayList arrayList11 = this.z;
                                    arrayList11.add(dcVar);
                                    if (arrayList11.size() >= 500 && (J = j(q61Var)) == jm1Var2) {
                                        dj9Var2 = J;
                                    }
                                }
                            }
                            dcVar = null;
                            if (dcVar != null) {
                            }
                        }
                        str = str3;
                        break;
                    case 106748863:
                        if (strK0.equals("plays")) {
                            this.h = rj5.i0;
                            Long lH014 = l80.h0(x34Var, "s");
                            if (lH014 != null) {
                                long jLongValue6 = lH014.longValue();
                                long[] jArrF03 = l80.f0(x34Var, "p");
                                if (jArrF03 != null) {
                                    String strS2 = s(new Long(jLongValue6));
                                    int i20 = 0;
                                    while (true) {
                                        int i21 = i20 + 1;
                                        int length2 = jArrF03.length;
                                        ArrayList arrayList12 = this.v;
                                        if (i21 >= length2) {
                                            if (strS2 == null) {
                                                a(jArrF03.length / 2);
                                            }
                                            if (arrayList12.size() >= 500) {
                                                Object objI = i(q61Var);
                                                J = objI;
                                                if (objI != jm1Var2) {
                                                }
                                                if (J == jm1Var2) {
                                                }
                                            }
                                        } else {
                                            long j5 = i20 == 0 ? jArrF03[0] : j + jArrF03[i20];
                                            long j6 = jArrF03[i21];
                                            i20 += 2;
                                            if (strS2 != null) {
                                                arrayList12.add(new ef6(0L, j5, v62.C(j6, 0L, 21600000L), strS2));
                                            }
                                            j = j5;
                                        }
                                    }
                                }
                            }
                            J = dj9Var2;
                            if (J == jm1Var2) {
                            }
                        }
                        str = str3;
                        break;
                    case 1091836000:
                        if (strK0.equals("removed")) {
                            long[] jArrF04 = l80.f0(x34Var, "r");
                            if (jArrF04 != null) {
                                ArrayList arrayList13 = new ArrayList();
                                int i22 = 0;
                                while (true) {
                                    int i23 = i22 + 2;
                                    if (i23 < jArrF04.length) {
                                        String strS3 = s(new Long(jArrF04[i22]));
                                        if (strS3 != null) {
                                            arrayList13.add(new if6(0L, jArrF04[i22 + 1], jArrF04[i23], strS3));
                                        }
                                        i22 += 3;
                                    } else if (!arrayList13.isEmpty()) {
                                        Object objD = ((sj5) aj0Var.Y).D(new a61(this, arrayList13, null, (byte) 0), q61Var);
                                        J = objD;
                                        if (objD != jm1Var2) {
                                        }
                                        if (J == jm1Var2) {
                                        }
                                    }
                                }
                            }
                            J = dj9Var2;
                            if (J == jm1Var2) {
                            }
                        }
                        str = str3;
                        break;
                    case 1434631203:
                        if (strK0.equals("settings") && z5) {
                            Object obj6 = x34Var.get("prefs");
                            w24 w24Var = obj6 instanceof w24 ? (w24) obj6 : null;
                            if (w24Var != null && (J = b(w24Var, q61Var)) == jm1Var2) {
                            }
                        }
                        str = str3;
                        break;
                    case 1879474642:
                        if (strK0.equals("playlist") && (J = q(x34Var, q61Var)) == jm1Var2) {
                        }
                        str = str3;
                        break;
                }
                if (dj9Var2 != jm1Var2) {
                    i4 = i11 == true ? 1 : 0;
                    de9Var = it;
                    i9 = i3;
                    iVar3 = iVar;
                    str3 = str;
                    i8 = 10;
                    z = false;
                    r12 = 1;
                    z3 = false;
                    r3 = i4;
                    while (true) {
                        if (!de9Var.hasNext()) {
                        }
                    }
                }
                return jm1Var2;
            }
            if (i7 == 2) {
                int i24 = q61Var.k0;
                Iterator it6 = q61Var.h0;
                x32.R(obj);
                str = "song";
                iVar = iVar3;
                i = 3;
                i3 = 2;
                de9Var = it6;
                i4 = i24;
                i9 = i3;
                iVar3 = iVar;
                str3 = str;
                i8 = 10;
                z = false;
                r12 = 1;
                z3 = false;
                r3 = i4;
                while (true) {
                    if (!de9Var.hasNext()) {
                        x34Var = (x34) de9Var.next();
                        zl1 zl1Var = q61Var.Y;
                        zl1Var.getClass();
                        y12.T(zl1Var);
                        if (r3 == 0) {
                            strK0 = l80.k0(x34Var, "k");
                            if (strK0 != null) {
                                i2 = r3;
                                z2 = r12;
                                r13 = z3;
                                if (!strK0.equals(str3)) {
                                    q61Var.h0 = de9Var;
                                    q61Var.i0 = x34Var;
                                    q61Var.j0 = strK0;
                                    q61Var.k0 = r3;
                                    q61Var.n0 = r12 == true ? 1 : 0;
                                    i2 = r3;
                                    z2 = r12;
                                    r13 = z3;
                                    if (k(q61Var) != jm1Var2) {
                                    }
                                }
                                if (!de9Var.hasNext()) {
                                    iVar2 = iVar3;
                                    if (r3 != 0) {
                                        throw new r41(false);
                                    }
                                    q61Var.h0 = null;
                                    q61Var.i0 = null;
                                    q61Var.j0 = null;
                                    q61Var.k0 = r3;
                                    q61Var.n0 = i;
                                    i5 = r3;
                                    if (e(q61Var) != jm1Var2) {
                                    }
                                }
                            }
                        } else {
                            i51 i51VarG = ah.G(x34Var);
                            if (i51VarG == null) {
                                throw new r41(z);
                            }
                            if (i51VarG.a > r12) {
                                throw new r41(r12);
                            }
                            d51 d51Var = i51VarG.c;
                            this.f = d51Var.a + d51Var.e + d51Var.b + d51Var.i + i8;
                            r3 = z;
                        }
                    }
                }
            } else {
                if (i7 != 3) {
                    if (i7 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    iVar2 = iVar3;
                    if (!this.j) {
                        throw new r41(false);
                    }
                    iVar2.l(this.h, new Float(1.0f));
                    return new y51(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
                }
                int i25 = q61Var.k0;
                x32.R(obj);
                iVar2 = iVar3;
                i5 = i25;
                q61Var.k0 = i5;
                q61Var.n0 = 4;
            }
        }
    }

    public final String s(Long l) {
        if (l != null) {
            return (String) i81.M0((int) l.longValue(), this.e);
        }
        return null;
    }
}
