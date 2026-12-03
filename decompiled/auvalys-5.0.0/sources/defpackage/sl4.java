package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sl4 {
    public static final sl4 a = new sl4();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final sj8 e;
    public static final sj8 f;
    public static volatile long g;

    static {
        sj8 sj8VarK = k75.k(le2.X);
        e = sj8VarK;
        f = sj8VarK;
    }

    public static sj8 d(String str) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = b;
        Object objK = concurrentHashMap.get(str);
        if (objK == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (objK = k75.k(new ll4())))) != null) {
            objK = objPutIfAbsent;
        }
        return (sj8) objK;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(xo4 xo4Var) {
        if (xo4Var instanceof io4) {
            io4 io4Var = (io4) xo4Var;
            sj8 sj8VarD = d(io4Var.a);
            sj8VarD.n(null, ll4.a((ll4) sj8VarD.getValue(), i81.n1(300, i81.k1(io4Var.b, new d12((byte) 24))), null, 0L, 12));
            return;
        }
        if (xo4Var instanceof jo4) {
            jo4 jo4Var = (jo4) xo4Var;
            sj8 sj8VarD2 = d(jo4Var.a);
            ll4 ll4Var = (ll4) sj8VarD2.getValue();
            List listA1 = ((ll4) sj8VarD2.getValue()).a;
            yp4 yp4Var = jo4Var.b;
            listA1.getClass();
            yp4Var.getClass();
            if (listA1.isEmpty()) {
                listA1 = (!listA1.isEmpty() || ((yp4) i81.R0(listA1)).b <= yp4Var.b) ? i81.a1(yp4Var, listA1) : i81.k1(i81.a1(yp4Var, listA1), new vv2((byte) 18));
                if (listA1.size() > 300) {
                    listA1 = i81.n1(300, listA1);
                }
            } else {
                Iterator it = listA1.iterator();
                while (it.hasNext()) {
                    if (tt3.o0(((yp4) it.next()).a, yp4Var.a)) {
                        break;
                    }
                }
                if (listA1.isEmpty()) {
                    listA1 = (!listA1.isEmpty() || ((yp4) i81.R0(listA1)).b <= yp4Var.b) ? i81.a1(yp4Var, listA1) : i81.k1(i81.a1(yp4Var, listA1), new vv2((byte) 18));
                    if (listA1.size() > 300) {
                    }
                }
            }
            sj8VarD2.n(null, ll4.a(ll4Var, listA1, null, 0L, 14));
            return;
        }
        boolean z = xo4Var instanceof go4;
        ConcurrentHashMap concurrentHashMap = b;
        if (z) {
            go4 go4Var = (go4) xo4Var;
            sj8 sj8Var = (sj8) concurrentHashMap.get(go4Var.a);
            if (sj8Var == null) {
                return;
            }
            ll4 ll4Var2 = (ll4) sj8Var.getValue();
            List list = ((ll4) sj8Var.getValue()).a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!tt3.o0(((yp4) obj).a, go4Var.b)) {
                    arrayList.add(obj);
                }
            }
            sj8Var.n(null, ll4.a(ll4Var2, arrayList, null, 0L, 14));
            return;
        }
        if (!(xo4Var instanceof ho4)) {
            if (xo4Var instanceof qo4) {
                sj8 sj8VarD3 = d("global");
                sj8VarD3.n(null, ll4.a((ll4) sj8VarD3.getValue(), null, Integer.valueOf(((qo4) xo4Var).a), 0L, 11));
                return;
            }
            return;
        }
        ho4 ho4Var = (ho4) xo4Var;
        sj8 sj8Var2 = (sj8) concurrentHashMap.get(ho4Var.a);
        if (sj8Var2 == null) {
            return;
        }
        long jH = ho4Var.d;
        if (jH <= 0) {
            ln4 ln4Var = ln4.a;
            jH = ln4.h();
        }
        sj8Var2.n(null, ll4.a((ll4) sj8Var2.getValue(), mj7.l0(((ll4) sj8Var2.getValue()).a, ho4Var.b, ho4Var.c, jH, false), null, 0L, 14));
    }

    public static qj8 j(String str) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = b;
        Object objK = concurrentHashMap.get(str);
        if (objK == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (objK = k75.k(new ll4())))) != null) {
            objK = objPutIfAbsent;
        }
        return (qj8) objK;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(h13 h13Var, fk1 fk1Var) {
        ml4 ml4Var;
        if (fk1Var instanceof ml4) {
            ml4Var = (ml4) fk1Var;
            int i = ml4Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ml4Var.j0 = i - Integer.MIN_VALUE;
            } else {
                ml4Var = new ml4(this, fk1Var);
            }
        }
        ml4 ml4Var2 = ml4Var;
        Object objE = ml4Var2.h0;
        int i2 = ml4Var2.j0;
        if (i2 == 0) {
            x32.R(objE);
            ln4 ln4Var = ln4.a;
            ml4Var2.j0 = 1;
            objE = ln4.e(h13Var, 6000L, null, ml4Var2, 4);
            jm1 jm1Var = jm1.X;
            if (objE == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objE);
        }
        xo4 xo4Var = (xo4) objE;
        if (!(xo4Var instanceof lo4)) {
            return (xo4Var != null || ln4.d.getValue() == en4.Z) ? tr4.a : new ur4("offline");
        }
        lo4 lo4Var = (lo4) xo4Var;
        return new ur4(lo4Var.a, lo4Var.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, vl4 vl4Var, fk1 fk1Var) {
        nl4 nl4Var;
        if (fk1Var instanceof nl4) {
            nl4Var = (nl4) fk1Var;
            int i = nl4Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nl4Var.k0 = i - Integer.MIN_VALUE;
            } else {
                nl4Var = new nl4(this, fk1Var);
            }
        }
        Object obj = nl4Var.i0;
        int i2 = nl4Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            xt4 xt4Var = xt4.a;
            String str = vl4Var.a;
            String str2 = vl4Var.b;
            nl4Var.h0 = vl4Var;
            nl4Var.k0 = 1;
            Object objA = xt4Var.a(context, str, str2, nl4Var);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vl4Var = nl4Var.h0;
            x32.R(obj);
        }
        ln4 ln4Var = ln4.a;
        gd7 gd7Var = fq4.a;
        String str3 = vl4Var.a;
        String str4 = "a" + ln4.u.getAndIncrement();
        str3.getClass();
        y34 y34Var = new y34();
        s22.b0(y34Var, "t", "user.block");
        s22.b0(y34Var, "user", str3);
        s22.b0(y34Var, "n", rp8.A0(32, str4));
        ln4.g(y34Var.a().toString());
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, String str2, String str3, fk1 fk1Var) {
        ol4 ol4Var;
        String str4;
        if (fk1Var instanceof ol4) {
            ol4Var = (ol4) fk1Var;
            int i = ol4Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ol4Var.m0 = i - Integer.MIN_VALUE;
            } else {
                ol4Var = new ol4(this, fk1Var);
            }
        }
        ol4 ol4Var2 = ol4Var;
        Object objE = ol4Var2.k0;
        int i2 = ol4Var2.m0;
        byte b2 = 1;
        if (i2 == 0) {
            x32.R(objE);
            ln4 ln4Var = ln4.a;
            jl4 jl4Var = new jl4(str, str2, str3, b2);
            ol4Var2.h0 = str;
            ol4Var2.i0 = str2;
            ol4Var2.j0 = str3;
            ol4Var2.m0 = 1;
            objE = ln4.e(jl4Var, 8000L, null, ol4Var2, 4);
            jm1 jm1Var = jm1.X;
            if (objE == jm1Var) {
                return jm1Var;
            }
            str4 = str3;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str5 = ol4Var2.j0;
            str2 = ol4Var2.i0;
            String str6 = ol4Var2.h0;
            x32.R(objE);
            str4 = str5;
            str = str6;
        }
        String str7 = str2;
        xo4 xo4Var = (xo4) objE;
        if (xo4Var instanceof lo4) {
            lo4 lo4Var = (lo4) xo4Var;
            return new ur4(lo4Var.a, lo4Var.c);
        }
        if (xo4Var == null && ln4.d.getValue() != en4.Z) {
            return new ur4("offline");
        }
        if (xo4Var == null) {
            return new ur4("server");
        }
        sj8 sj8Var = (sj8) b.get(str);
        if (sj8Var != null) {
            ll4 ll4Var = (ll4) sj8Var.getValue();
            List list = ((ll4) sj8Var.getValue()).a;
            ln4 ln4Var2 = ln4.a;
            sj8Var.n(null, ll4.a(ll4Var, mj7.l0(list, str7, str4, ln4.h(), true), null, 0L, 14));
        }
        return tr4.a;
    }

    public final Object e(final String str, final int i, final String str2, vt8 vt8Var) {
        return a(new h13() { // from class: kl4
            @Override // defpackage.h13
            public final Object b(Object obj) {
                String str3 = (String) obj;
                str3.getClass();
                gd7 gd7Var = fq4.a;
                String str4 = str;
                str4.getClass();
                y34 y34Var = new y34();
                s22.b0(y34Var, "t", "mod.ban");
                s22.b0(y34Var, "user", str4);
                s22.a0(y34Var, "minutes", Integer.valueOf(i));
                s22.b0(y34Var, "reason", str2);
                s22.b0(y34Var, "n", rp8.A0(32, str3));
                return y34Var.a().toString();
            }
        }, vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fk1 fk1Var) {
        pl4 pl4Var;
        if (fk1Var instanceof pl4) {
            pl4Var = (pl4) fk1Var;
            int i = pl4Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pl4Var.j0 = i - Integer.MIN_VALUE;
            } else {
                pl4Var = new pl4(this, fk1Var);
            }
        }
        pl4 pl4Var2 = pl4Var;
        Object objE = pl4Var2.h0;
        int i2 = pl4Var2.j0;
        if (i2 == 0) {
            x32.R(objE);
            ln4 ln4Var = ln4.a;
            ff4 ff4Var = new ff4((byte) 6);
            ff4 ff4Var2 = new ff4((byte) 7);
            pl4Var2.j0 = 1;
            objE = ln4.e(ff4Var, 0L, ff4Var2, pl4Var2, 2);
            jm1 jm1Var = jm1.X;
            if (objE == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objE);
        }
        xo4 xo4Var = (xo4) objE;
        ro4 ro4Var = xo4Var instanceof ro4 ? (ro4) xo4Var : null;
        if (ro4Var != null) {
            return ro4Var.a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, String str2, String str3, fk1 fk1Var) {
        ql4 ql4Var;
        long j;
        sj8 sj8Var;
        long j2;
        Object objE;
        long j3;
        String str4 = str;
        if (fk1Var instanceof ql4) {
            ql4Var = (ql4) fk1Var;
            int i = ql4Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ql4Var.l0 = i - Integer.MIN_VALUE;
            } else {
                ql4Var = new ql4(this, fk1Var);
            }
        }
        ql4 ql4Var2 = ql4Var;
        Object obj = ql4Var2.j0;
        int i2 = ql4Var2.l0;
        ConcurrentHashMap concurrentHashMap = d;
        if (i2 == 0) {
            x32.R(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            sj8 sj8VarD = d(str4);
            if (((ll4) sj8VarD.getValue()).d > jCurrentTimeMillis) {
                return new ur4("slow_mode");
            }
            concurrentHashMap.put(str4, new Long(jCurrentTimeMillis));
            ll4 ll4Var = (ll4) sj8VarD.getValue();
            str4.getClass();
            if (jCurrentTimeMillis > 0) {
                j = jCurrentTimeMillis + (str4.equals("global") ? 4000L : 1000L);
            } else {
                j = 0;
            }
            sj8VarD.n(null, ll4.a(ll4Var, null, null, Math.max(j, 0L), 7));
            ln4 ln4Var = ln4.a;
            jl4 jl4Var = new jl4(str4, str2, str3, (byte) 0);
            ql4Var2.h0 = str4;
            ql4Var2.i0 = sj8VarD;
            ql4Var2.l0 = 1;
            sj8Var = sj8VarD;
            j2 = 0;
            objE = ln4.e(jl4Var, 8000L, null, ql4Var2, 4);
            jm1 jm1Var = jm1.X;
            if (objE == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sj8 sj8Var2 = ql4Var2.i0;
            String str5 = ql4Var2.h0;
            x32.R(obj);
            sj8Var = sj8Var2;
            objE = obj;
            str4 = str5;
            j2 = 0;
        }
        xo4 xo4Var = (xo4) objE;
        if (!(xo4Var instanceof lo4)) {
            return (xo4Var != null || ln4.d.getValue() == en4.Z) ? tr4.a : new ur4("offline");
        }
        lo4 lo4Var = (lo4) xo4Var;
        Long l = lo4Var.c;
        long jLongValue = l != null ? l.longValue() + System.currentTimeMillis() : j2;
        if (jLongValue > j2) {
            ll4 ll4Var2 = (ll4) sj8Var.getValue();
            Long l2 = (Long) concurrentHashMap.get(str4);
            long jLongValue2 = l2 != null ? l2.longValue() : j2;
            str4.getClass();
            if (jLongValue2 > j2) {
                j3 = jLongValue2 + (str4.equals("global") ? 4000L : 1000L);
            } else {
                j3 = j2;
            }
            sj8Var.n(null, ll4.a(ll4Var2, null, null, Math.max(j3, jLongValue), 7));
        }
        return new ur4(lo4Var.a, l);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fk1 fk1Var) {
        rl4 rl4Var;
        long j;
        if (fk1Var instanceof rl4) {
            rl4Var = (rl4) fk1Var;
            int i = rl4Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rl4Var.k0 = i - Integer.MIN_VALUE;
            } else {
                rl4Var = new rl4(this, fk1Var);
            }
        }
        rl4 rl4Var2 = rl4Var;
        Object objE = rl4Var2.i0;
        jm1 jm1Var = jm1.X;
        int i2 = rl4Var2.k0;
        if (i2 == 0) {
            x32.R(objE);
            if (gs4.c.getValue() == null) {
                return new ur4("not_in_room");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (g > jCurrentTimeMillis) {
                return new ur4("slow_mode", new Long(g - jCurrentTimeMillis));
            }
            ln4 ln4Var = ln4.a;
            ff4 ff4Var = new ff4((byte) 8);
            rl4Var2.h0 = jCurrentTimeMillis;
            rl4Var2.k0 = 1;
            objE = ln4.e(ff4Var, 8000L, null, rl4Var2, 4);
            if (objE == jm1Var) {
                return jm1Var;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = rl4Var2.h0;
            x32.R(objE);
        }
        xo4 xo4Var = (xo4) objE;
        if (xo4Var instanceof lo4) {
            lo4 lo4Var = (lo4) xo4Var;
            if (lo4Var.a.equals("slow_mode") && lo4Var.c != null) {
                g = lo4Var.c.longValue() + System.currentTimeMillis();
            }
            return new ur4(lo4Var.a, lo4Var.c);
        }
        if (xo4Var == null && ln4.d.getValue() != en4.Z) {
            return new ur4("offline");
        }
        g = 60000 + j;
        sj8 sj8VarD = d("global");
        d.put("global", new Long(j));
        sj8VarD.n(null, ll4.a((ll4) sj8VarD.getValue(), null, null, Math.max(((ll4) sj8VarD.getValue()).d, Math.max(j > 0 ? j + 4000 : 0L, 0L)), 7));
        return tr4.a;
    }
}
