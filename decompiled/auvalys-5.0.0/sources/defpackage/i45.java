package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i45 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i45(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.k0 = obj2;
        this.l0 = obj3;
        this.m0 = obj4;
        this.n0 = obj5;
        this.o0 = obj6;
        this.p0 = obj7;
        this.q0 = obj8;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws va8 {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((i45) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            default:
                return ((i45) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.q0;
        Object obj3 = this.p0;
        Object obj4 = this.o0;
        Object obj5 = this.n0;
        Object obj6 = this.m0;
        Object obj7 = this.l0;
        Object obj8 = this.k0;
        Object obj9 = this.j0;
        switch (b) {
            case 0:
                return new i45((k35) obj9, (fq2) obj8, (t98) obj7, (zq5) obj6, (im1) obj5, (Context) obj4, (fc5) obj3, (f13) obj2, ek1Var, (byte) 0);
            default:
                return new i45((String) obj9, (String) obj8, (String) obj7, (String) obj6, (l80) obj5, (hb8) obj4, (String) obj3, (bq) obj2, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws va8 {
        String string;
        Long lQ;
        String string2;
        pa8 pa8Var;
        String strA = null;
        switch (this.i0) {
            case 0:
                t98 t98Var = (t98) this.l0;
                fq2 fq2Var = (fq2) this.k0;
                k35 k35Var = (k35) this.j0;
                dj9 dj9Var = dj9.a;
                x32.R(obj);
                yc8 yc8Var = (yc8) ((zq5) this.m0).getValue();
                if (yc8Var != null) {
                    Map mapO = k35Var.b.o(yc8Var);
                    for (fe8 fe8Var : fq2Var.a) {
                        de8 de8Var = (de8) mapO.get(fe8Var);
                        if (de8Var != null) {
                            t98Var.put(fe8Var, new hl7(de8Var, n72.m(yc8Var, de8Var)));
                        } else if (kz7.O(fe8Var, yc8Var)) {
                            lu1 lu1Var = k35Var.b;
                            lu1Var.getClass();
                            if (((LinkedHashMap) lu1Var.Z).containsKey(fe8Var)) {
                                if (fq2Var.b.contains(fe8Var) || fe8Var.h0) {
                                    im1 im1Var = (im1) this.n0;
                                    k35 k35Var2 = (k35) this.j0;
                                    Context context = (Context) this.o0;
                                    fc5 fc5Var = (fc5) this.p0;
                                    f13 f13Var = (f13) this.q0;
                                    t98Var.put(fe8Var, il7.a);
                                    rr5.Y(im1Var, null, null, new m45(k35Var2, yc8Var, fe8Var, false, t98Var, context, fc5Var, f13Var, null), 3);
                                    fq2Var = fq2Var;
                                } else {
                                    t98Var.putIfAbsent(fe8Var, jl7.a);
                                }
                            }
                        }
                    }
                }
                return dj9Var;
            default:
                x32.R(obj);
                r81 r81Var = new r81((byte) 14);
                r81Var.P(((String) this.j0) + ((String) this.k0));
                r81Var.z("Accept", "application/json");
                r81Var.z("User-Agent", (String) this.l0);
                r81Var.B((String) this.m0, (l80) this.n0);
                hb8 hb8Var = (hb8) this.o0;
                if (hb8Var != null) {
                    r81Var.z("Authorization", "Bearer " + hb8Var.c);
                }
                String str = (String) this.p0;
                if (str != null) {
                    r81Var.z("If-None-Match", str);
                }
                try {
                    kg7 kg7VarE = new e77(ta8.a.c((bq) this.q0), r81Var.m(), false).e();
                    String str2 = (String) this.p0;
                    String str3 = (String) this.k0;
                    try {
                        t77 t77Var = kg7VarE.k0;
                        String strS = t77Var != null ? t77Var.s() : null;
                        if (strS == null) {
                            strS = "";
                        }
                        if (kg7VarE.j()) {
                            pa8Var = new pa8(strS, kg7VarE.h0, kg7.d(kg7VarE, "ETag"));
                        } else {
                            int i = kg7VarE.h0;
                            if (i != 304 || str2 == null) {
                                gb8 gb8VarC = ua8.c(i, strS);
                                String strD = kg7.d(kg7VarE, "Retry-After");
                                if (gb8VarC == gb8.o0) {
                                    if (strD == null || (string2 = rp8.D0(strD).toString()) == null || (lQ = zp8.Q(string2)) == null) {
                                        lQ = null;
                                    } else {
                                        long jLongValue = lQ.longValue();
                                        if (0 > jLongValue || jLongValue >= 2764801) {
                                        }
                                    }
                                } else if (strD != null && (string = rp8.D0(strD).toString()) != null && (lQ = zp8.Q(string)) != null) {
                                    long jLongValue2 = lQ.longValue();
                                    if (0 > jLongValue2 || jLongValue2 >= 86401) {
                                    }
                                }
                                gb8 gb8Var = gb8.r0;
                                if (gb8VarC == gb8Var && !zp8.N(str3, "/v1/users/me/avatar", false) && !zp8.N(str3, "/v1/users/me/stats", false) && !zp8.N(str3, "/v1/playlists", false) && !zp8.N(str3, "/v1/users/me/playlists", false)) {
                                    ta8.c = (v62.C(lQ != null ? lQ.longValue() : 30L, 1L, 3600L) * 1000) + System.currentTimeMillis();
                                }
                                int i2 = kg7VarE.h0;
                                if (gb8VarC != gb8Var) {
                                    strA = ua8.a(strS);
                                }
                                throw new va8(gb8VarC, i2, lQ, strA);
                            }
                            String strD2 = kg7.d(kg7VarE, "ETag");
                            if (strD2 != null) {
                                str2 = strD2;
                            }
                            pa8Var = new pa8("", 304, str2);
                        }
                        kg7VarE.close();
                        return pa8Var;
                    } finally {
                    }
                } catch (IOException e) {
                    Log.w("AuvalysSocial", ((String) this.m0) + " " + rp8.A0(40, rp8.w0((String) this.k0, '?')) + " failed: " + e.getClass().getSimpleName());
                    p34 p34Var = ua8.a;
                    throw new va8(((Boolean) xh1.b.getValue()).booleanValue() ? gb8.Y : gb8.X, 0, 14);
                }
        }
    }
}
