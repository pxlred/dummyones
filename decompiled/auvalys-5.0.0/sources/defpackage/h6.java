package defpackage;

import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h6 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;

    public h6(bq bqVar, im1 im1Var) {
        this.X = (byte) 12;
        this.Y = bqVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(long j, ek1 ek1Var) {
        yd7 yd7Var;
        if (ek1Var instanceof yd7) {
            yd7Var = (yd7) ek1Var;
            int i = yd7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yd7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                yd7Var = new yd7(this, ek1Var);
            }
        }
        Object obj = yd7Var.h0;
        int i2 = yd7Var.j0;
        try {
            if (i2 == 0) {
                x32.R(obj);
                bq bqVar = this.Y;
                ae7 ae7Var = ae7.a;
                yd7Var.j0 = 1;
                Object objB = ae7Var.b(bqVar, yd7Var);
                jm1 jm1Var = jm1.X;
                if (objB == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(g76 g76Var, ek1 ek1Var) {
        bn8 bn8Var;
        Object tg7Var;
        if (ek1Var instanceof bn8) {
            bn8Var = (bn8) ek1Var;
            int i = bn8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bn8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                bn8Var = new bn8(this, ek1Var);
            }
        }
        Object obj = bn8Var.h0;
        int i2 = bn8Var.j0;
        dj9 dj9Var = dj9.a;
        try {
            if (i2 == 0) {
                x32.R(obj);
                int iIntValue = ((Number) g76Var.X).intValue();
                Set set = (Set) g76Var.Y;
                bq bqVar = this.Y;
                cn8 cn8Var = cn8.a;
                bn8Var.j0 = 1;
                Object objC = cn8Var.c(bqVar, iIntValue, set, bn8Var);
                jm1 jm1Var = jm1.X;
                if (objC == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
            tg7Var = dj9Var;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("Auvalys", "streak check failed", thA);
        }
        return dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r7.a(r6, r0, false) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(ek1 ek1Var) {
        xx6 xx6Var;
        if (ek1Var instanceof xx6) {
            xx6Var = (xx6) ek1Var;
            int i = xx6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xx6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                xx6Var = new xx6(this, ek1Var);
            }
        }
        Object obj = xx6Var.h0;
        jm1 jm1Var = jm1.X;
        int i2 = xx6Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            xx6Var.j0 = 1;
            if (s38.z0(5000L, xx6Var) != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        ay6 ay6Var = ay6.a;
        ay6.c = 0L;
        ay6 ay6Var2 = ay6.a;
        bq bqVar = this.Y;
        xx6Var.j0 = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(ek1 ek1Var) {
        ae3 ae3Var;
        List list;
        if (ek1Var instanceof ae3) {
            ae3Var = (ae3) ek1Var;
            int i = ae3Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ae3Var.j0 = i - Integer.MIN_VALUE;
            } else {
                ae3Var = new ae3(this, ek1Var);
            }
        }
        Object objX0 = ae3Var.h0;
        int i2 = ae3Var.j0;
        dj9 dj9Var = dj9.a;
        byte b = 1;
        ek1 ek1Var2 = null;
        jm1 jm1Var = jm1.X;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
            list = null;
        }
        if (i2 == 0) {
            x32.R(objX0);
            bq bqVar = this.Y;
            bd3 bd3Var = bd3.a;
            ae3Var.j0 = 1;
            px1 px1Var = w32.a;
            objX0 = rr5.x0(mw1.Z, new vc3(bqVar, null), ae3Var);
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    x32.R(objX0);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX0);
        }
        list = (List) objX0;
        if (list != null) {
            px1 px1Var2 = w32.a;
            q83 q83Var = q55.a;
            mc1 mc1Var = new mc1(list, ek1Var2, b);
            ae3Var.j0 = 2;
            if (rr5.x0(q83Var, mc1Var, ae3Var) == jm1Var) {
                return jm1Var;
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0139  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) {
        yi8 yi8Var;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        switch (this.X) {
            case 0:
                ((wq3) this.Y.f.X).i = ((Boolean) obj).booleanValue();
                return dj9.a;
            case 1:
                ((Boolean) obj).getClass();
                g8 g8Var = g8.a;
                g8.c(this.Y);
                return dj9.a;
            case 2:
                g76 g76Var = (g76) obj;
                String str = (String) g76Var.X;
                String str2 = (String) g76Var.Y;
                wq3 wq3Var = (wq3) this.Y.f.X;
                sl2 sl2Var = sl2.a;
                wq3Var.b = sl2.f(rp8.D0(str).toString(), rp8.D0(str2).toString());
                return dj9.a;
            case 3:
                m51 m51Var = (m51) obj;
                m51 m51Var2 = q41.f;
                q41 q41Var = q41.a;
                q41.f = m51Var;
                if (m51Var == null) {
                    q41.g = 0L;
                    q41.h = 0L;
                } else if (!tt3.o0(m51Var2, m51Var)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    q7 q7Var = (q7) b8.d.getValue();
                    m51 m51Var3 = q7Var != null ? q7Var.k : null;
                    if (m51Var3 != null && tt3.o0(m51Var3.a, m51Var.a) && tt3.o0(m51Var3.b, m51Var.b) && tt3.o0(m51Var3.c, m51Var.c) && tt3.o0(m51Var3.d, m51Var.d)) {
                        long j = m51Var.e;
                        long j2 = m51Var3.e;
                        if (j < j2 || j - j2 >= 20) {
                            if (q41.g == 0) {
                                q41.g = jCurrentTimeMillis;
                            }
                            q41.h = jCurrentTimeMillis;
                        }
                    }
                }
                q41.a.c(this.Y);
                return dj9.a;
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                bq bqVar = this.Y;
                if (zBooleanValue) {
                    q41.a.c(bqVar);
                    x51 x51Var = x51.a;
                    x51.j(bqVar);
                }
                return dj9.a;
            case 5:
                g76 g76Var2 = (g76) obj;
                String str3 = (String) g76Var2.X;
                String str4 = (String) g76Var2.Y;
                wq3 wq3Var2 = (wq3) this.Y.f.X;
                sl2 sl2Var2 = sl2.a;
                wq3Var2.b = sl2.f(str3, str4);
                return dj9.a;
            case 6:
                ((Boolean) obj).getClass();
                px1 px1Var = w32.a;
                Object objX0 = rr5.x0(q55.a, new wd3(this.Y, objArr == true ? 1 : 0, b), ek1Var);
                return objX0 == jm1.X ? objX0 : dj9.a;
            case 7:
                return d(ek1Var);
            case 8:
                if (((hb8) obj) != null) {
                    ln4 ln4Var = ln4.a;
                    bq bqVar2 = this.Y;
                    sj8 sj8Var = ln4.e;
                    fn4 fn4Var = (fn4) sj8Var.getValue();
                    if (fn4Var == fn4.h0 || fn4Var == fn4.X) {
                        LinkedHashSet linkedHashSet = ln4.p;
                        synchronized (linkedHashSet) {
                            try {
                                if (!linkedHashSet.isEmpty() && ((yi8Var = ln4.q) == null || !yi8Var.d())) {
                                    sj8Var.m(null);
                                    ln4.s = bqVar2;
                                    ln4.q = rr5.Y(ln4.b, null, null, new i6(bqVar2, objArr2 == true ? 1 : 0, (byte) 18), 3);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                return dj9.a;
            case 9:
                return c(ek1Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Boolean) obj).getClass();
                Object objA = ay6.a.a(this.Y, ek1Var, true);
                return objA == jm1.X ? objA : dj9.a;
            case DictionaryEntry.READING /* 11 */:
                return a(((Number) obj).longValue(), ek1Var);
            default:
                return b((g76) obj, ek1Var);
        }
    }

    public /* synthetic */ h6(bq bqVar, byte b) {
        this.X = b;
        this.Y = bqVar;
    }
}
