package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.HashSet;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a7 implements ks2 {
    public static final a7 Y = new a7(0);
    public static final a7 Z = new a7(1);
    public static final a7 h0 = new a7(2);
    public static final a7 i0 = new a7(3);
    public static final a7 j0 = new a7(4);
    public static final a7 k0 = new a7(5);
    public static final a7 l0 = new a7(6);
    public static final a7 m0 = new a7(7);
    public static final a7 n0 = new a7(8);
    public static final a7 o0 = new a7(9);
    public static final a7 p0 = new a7(10);
    public static final a7 q0 = new a7(11);
    public static final a7 r0 = new a7(12);
    public static final a7 s0 = new a7(13);
    public static final a7 t0 = new a7(14);
    public static final a7 u0 = new a7(15);
    public static final a7 v0 = new a7(16);
    public final /* synthetic */ byte X;

    public /* synthetic */ a7(byte b) {
        this.X = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(int i, ek1 ek1Var) {
        fs4 fs4Var;
        if (ek1Var instanceof fs4) {
            fs4Var = (fs4) ek1Var;
            int i2 = fs4Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fs4Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                fs4Var = new fs4(this, ek1Var);
            }
        }
        fs4 fs4Var2 = fs4Var;
        Object objE = fs4Var2.h0;
        int i3 = fs4Var2.j0;
        dj9 dj9Var = dj9.a;
        if (i3 == 0) {
            x32.R(objE);
            js4 js4Var = (js4) gs4.b.getValue();
            if (js4Var != null) {
                ln4 ln4Var = ln4.a;
                g94 g94Var = new g94(js4Var, (byte) 14);
                wr4 wr4Var = new wr4((byte) 4);
                fs4Var2.j0 = 1;
                objE = ln4.e(g94Var, 0L, wr4Var, fs4Var2, 2);
                jm1 jm1Var = jm1.X;
                if (objE == jm1Var) {
                    return jm1Var;
                }
            }
            return dj9Var;
        }
        if (i3 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objE);
        xo4 xo4Var = (xo4) objE;
        if (xo4Var instanceof lo4) {
            String str = ((lo4) xo4Var).a;
            if (str.equals("not_found") || str.equals("room_ended") || str.equals("forbidden")) {
                gs4.a.f();
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        el2 el2Var;
        iq4 iq4Var;
        mt4 mt4Var;
        int i = 2;
        boolean z = true;
        char c = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (this.X) {
            case 0:
                u6 u6Var = u6.a;
                if (u6.b() == null && !((Boolean) u6.c.getValue()).booleanValue()) {
                    u6.d(new o6(null, false));
                }
                return dj9.a;
            case 1:
                e86 e86Var = jb9.a;
                jb9.b((String) obj, null);
                return dj9.a;
            case 2:
                px1 px1Var = w32.a;
                Object objX0 = rr5.x0(q55.a, new hr(obj, (ek1) (objArr == true ? 1 : 0), (byte) (c == true ? 1 : 0)), ek1Var);
                return objX0 == jm1.X ? objX0 : dj9.a;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                sj8 sj8Var = kh2.i;
                sj8Var.getClass();
                sj8Var.n(null, bool);
                return dj9.a;
            case 4:
                t45 t45Var = (t45) obj;
                sw3.O = t45Var;
                s45 s45Var = t45Var instanceof s45 ? (s45) t45Var : null;
                sw3.N = s45Var != null ? s45Var.a : null;
                sw3.i();
                return dj9.a;
            case 5:
                ew3 ew3Var = (ew3) obj;
                dj9 dj9Var = dj9.a;
                if (ew3Var != null) {
                    try {
                        ly3 ly3Var = ew3Var.b;
                        ly3 ly3Var2 = sw3.g.b;
                        sw3.g = ew3Var;
                        if (ly3Var2 == ly3Var) {
                            z = false;
                        }
                        sw3.s(z);
                        sw3.t();
                        sw3.f();
                        if (ly3Var == ly3.i0) {
                            sw3.p();
                        }
                    } catch (RuntimeException e) {
                        Log.w("AuvalysIsland", "island failed", e);
                    }
                }
                return dj9Var;
            case 6:
                ((Number) obj).intValue();
                for (Map.Entry entry : sl4.c.entrySet()) {
                    String str = (String) entry.getKey();
                    if (((Number) entry.getValue()).intValue() > 0) {
                        ln4 ln4Var = ln4.a;
                        gd7 gd7Var = fq4.a;
                        str.getClass();
                        ln4.g(fq4.b(2, new k52(str, (byte) 20), "chat.sub", null));
                    }
                }
                return dj9.a;
            case 7:
                hg9 hg9Var = (hg9) obj;
                js4 js4Var = (js4) hg9Var.X;
                iq4 iq4Var2 = (iq4) hg9Var.Y;
                boolean zBooleanValue = ((Boolean) hg9Var.Z).booleanValue();
                bq bqVar = lq4.a;
                HashSet hashSet = lq4.d;
                Object[] objArr4 = js4Var != null;
                bq bqVar2 = lq4.a;
                if (bqVar2 != null) {
                    if (objArr4 == true) {
                        yi8 yi8Var = lq4.v;
                        if (yi8Var == null || !yi8Var.d()) {
                            ck1 ck1Var = bqVar2.b;
                            px1 px1Var2 = w32.a;
                            lq4.v = rr5.Y(ck1Var, q55.a, null, new m40(i, objArr2 == true ? 1 : 0, (byte) 4), 2);
                        }
                    } else {
                        yi8 yi8Var2 = lq4.v;
                        if (yi8Var2 != null) {
                            yi8Var2.j(null);
                        }
                        lq4.v = null;
                    }
                }
                if (js4Var == null) {
                    lq4.m = null;
                    lq4.n();
                    el2 el2Var2 = lq4.c;
                    if (el2Var2 != null) {
                        el2Var2.p0(lq4.w);
                    }
                    lq4.c = null;
                    yi8 yi8Var3 = lq4.j;
                    if (yi8Var3 != null) {
                        yi8Var3.j(null);
                    }
                    hashSet.clear();
                    lq4.i = null;
                    lq4.k = false;
                    lq4.l = true;
                    lq4.s = 0L;
                    lq4.u = 0L;
                } else {
                    String str2 = js4Var.a;
                    kw3 kw3Var = lq4.w;
                    el2 el2VarE = lq4.e();
                    if (el2VarE != null && (el2Var = lq4.c) != el2VarE) {
                        if (el2Var != null) {
                            el2Var.p0(kw3Var);
                        }
                        el2VarE.x(kw3Var);
                        lq4.c = el2VarE;
                    }
                    if (!tt3.o0(str2, lq4.m)) {
                        lq4.m = str2;
                        hashSet.clear();
                        lq4.i = null;
                        lq4.k = false;
                        lq4.n();
                    }
                    gs4 gs4Var = gs4.a;
                    boolean zI = gs4.i(js4Var);
                    if (zI && !lq4.k) {
                        lq4.n();
                        lq4.l();
                    }
                    lq4.k = zI;
                    if (zBooleanValue && !lq4.l) {
                        lq4.i = null;
                    }
                    if (!zBooleanValue) {
                        lq4.n();
                    }
                    lq4.l = zBooleanValue;
                    lq4.b(js4Var, iq4Var2, zBooleanValue);
                }
                return dj9.a;
            case 8:
                bq bqVar3 = lq4.a;
                gs4 gs4Var2 = gs4.a;
                js4 js4Var2 = (js4) gs4.c.getValue();
                if (js4Var2 != null && !gs4.i(js4Var2)) {
                    if (js4Var2.a()) {
                        lq4.h = SystemClock.elapsedRealtime() + 3000;
                        lq4.l();
                    } else {
                        sj8 sj8Var2 = gs4.b;
                        if (sj8Var2.getValue() != null && !gs4.b((js4) sj8Var2.getValue())) {
                            sj8 sj8Var3 = gs4.i;
                            Boolean bool2 = Boolean.FALSE;
                            sj8Var3.getClass();
                            sj8Var3.n(null, bool2);
                        }
                    }
                }
                return dj9.a;
            case 9:
                return a(((Number) obj).intValue(), ek1Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                e86 e86Var2 = hb6.a;
                qq5 qq5VarB = hb6.b((qq5) obj);
                px1 px1Var3 = w32.a;
                Object objX02 = rr5.x0(q55.a.j0, new hr((Object) qq5VarB, (ek1) (objArr3 == true ? 1 : 0), (byte) 13), ek1Var);
                return objX02 == jm1.X ? objX02 : dj9.a;
            case DictionaryEntry.READING /* 11 */:
                x32.b = ((Boolean) obj).booleanValue();
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                qb8 qb8Var = qb8.a;
                qb8.d = zBooleanValue2;
                return dj9.a;
            case 13:
                vg2 vg2Var = vd8.a;
                vd8.a = (vg2) obj;
                vd8.b++;
                return dj9.a;
            case 14:
                g76 g76Var = (g76) obj;
                boolean zBooleanValue3 = ((Boolean) g76Var.X).booleanValue();
                rz4 rz4Var = (rz4) g76Var.Y;
                vg2 vg2Var2 = vd8.a;
                vd8.d = zBooleanValue3;
                vd8.e = rz4Var.X;
                return dj9.a;
            case 15:
                yd8 yd8Var = (yd8) obj;
                vg2 vg2Var3 = vd8.a;
                yd8Var.getClass();
                vd8.c = yd8Var;
                return dj9.a;
            case 16:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                vg2 vg2Var4 = vd8.a;
                vd8.f = zBooleanValue4;
                return dj9.a;
            default:
                bg6 bg6Var = (bg6) obj;
                dj9 dj9Var2 = dj9.a;
                gs4 gs4Var3 = gs4.a;
                js4 js4Var3 = (js4) gs4.c.getValue();
                if (js4Var3 != null && (iq4Var = (iq4) gs4.e.getValue()) != null && (mt4Var = iq4Var.a) != null) {
                    String str3 = mt4Var.a;
                    if (bg6Var != null && !gs4.i(js4Var3) && bg6Var.a.equals(str3)) {
                        lq4.d.add(str3);
                        sj8 sj8Var4 = gs4.k;
                        bs4 bs4Var = bs4.Z;
                        sj8Var4.getClass();
                        sj8Var4.n(null, bs4Var);
                        try {
                            bq bqVar4 = lq4.a;
                            lq4.n();
                            el2 el2VarE2 = lq4.e();
                            if (el2VarE2 != null) {
                                el2VarE2.V(false);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                return dj9Var2;
        }
    }
}
