package defpackage;

import android.content.Context;
import com.auvalys.music.playback.PlaybackService;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r17 {
    public final bq a;
    public final im1 b;
    public final Context c;
    public long d;
    public String e;

    public r17(PlaybackService playbackService, bq bqVar, ck1 ck1Var) {
        ck1Var.getClass();
        this.a = bqVar;
        this.b = ck1Var;
        this.c = playbackService.getApplicationContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(lu1 lu1Var, ys5 ys5Var) {
        n17 n17Var;
        fa3 fa3VarM;
        Integer num;
        Integer num2;
        Integer num3;
        String str = (String) lu1Var.X;
        boolean zN = zp8.N(str, "local:", false);
        ConcurrentHashMap concurrentHashMap = yf6.m;
        un8 un8Var = (un8) concurrentHashMap.get(str);
        String strS = js5.s((String) lu1Var.Y, (String) lu1Var.Z);
        Integer numA = null;
        boolean z = tt3.o0(un8Var != null ? un8Var.f : null, "auvalys-api") && js5.M(strS, un8Var.b);
        n17 n17Var2 = n17.h0;
        if (zN) {
            n17Var = n17.Z;
        } else if (z) {
            n17Var = n17Var2;
        } else if (!zN) {
            l62 l62Var = l62.a;
            o52 o52VarD = l62.d(str);
            if (o52VarD == null) {
                n17Var = n17.X;
            } else {
                long j = o52VarD.b;
                File file = new File(o52VarD.a);
                if (j > 0 && file.exists() && file.length() == j) {
                    n17Var = n17.Y;
                }
            }
        }
        int iOrdinal = n17Var.ordinal();
        if (iOrdinal == 0) {
            return d(lu1Var, strS, ys5Var);
        }
        if (iOrdinal == 1) {
            return b(lu1Var, strS, ys5Var);
        }
        if (iOrdinal == 2) {
            return c(lu1Var, strS, ys5Var);
        }
        if (iOrdinal != 3) {
            k91.d();
            return null;
        }
        if (strS == null) {
            return null;
        }
        str.getClass();
        un8 un8Var2 = (un8) concurrentHashMap.get(str);
        if (un8Var2 != null) {
            int i = un8Var2.a;
            fa3.X.getClass();
            fa3VarM = ww1.M(i);
        } else {
            fa3VarM = null;
        }
        mg1 mg1VarW = js5.w(strS);
        boolean z2 = mg1VarW != mg1.X;
        g76 g76VarF = js5.F(null, (Integer) lu1Var.j0, un8Var2 != null ? Integer.valueOf(un8Var2.c) : null, z2, false);
        ap8 ap8Var = this.a.g;
        ap8Var.getClass();
        cz czVar = (cz) ap8Var.l.get(str);
        String str2 = (String) lu1Var.X;
        Integer num4 = g76VarF != null ? (Integer) g76VarF.X : null;
        rc0 rc0Var = g76VarF != null ? (rc0) g76VarF.Y : null;
        if ((czVar != null && (numValueOf = czVar.b) != null) || (numValueOf = (Integer) lu1Var.h0) != null) {
            num = numValueOf;
        } else if (fa3VarM != null) {
            Integer numValueOf = Integer.valueOf(fa3VarM == fa3.h0 ? 192000 : 44100);
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num5 = (Integer) lu1Var.i0;
        if (!z2) {
            num2 = numA;
        } else if ((czVar == null || (num3 = czVar.c) == null) && (num3 = (Integer) lu1Var.k0) == null) {
            if (fa3VarM != null) {
                numA = fa3VarM.a();
            }
            num2 = numA;
        } else {
            num2 = num3;
        }
        return new ax5(str2, n17Var2, strS, null, num4, rc0Var, num, num5, num2, mg1VarW, null, Boolean.TRUE, null, false, false, fa3VarM, 29704);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0265 A[PHI: r10
      0x0265: PHI (r10v5 java.lang.Integer) = (r10v4 java.lang.Integer), (r10v7 java.lang.Integer) binds: [B:173:0x0251, B:179:0x0260] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0145 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(lu1 lu1Var, String str, fk1 fk1Var) {
        o17 o17Var;
        Throwable th;
        Object tg7Var;
        String str2;
        m62 m62Var;
        Long l;
        lu1 lu1Var2;
        Long l2;
        String str3;
        Object tg7Var2;
        lx2 lx2Var;
        Integer num;
        fa3 fa3VarM;
        mg1 mg1Var;
        mg1 mg1Var2;
        boolean z;
        g76 g76VarF;
        Integer num2;
        Integer numA;
        String str4;
        String lowerCase;
        String str5;
        String str6;
        Integer num3;
        Integer num4;
        String string;
        String str7;
        Object tg7Var3;
        cz czVar;
        Integer num5;
        lu1 lu1Var3 = lu1Var;
        String str8 = str;
        if (fk1Var instanceof o17) {
            o17Var = (o17) fk1Var;
            int i = o17Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                o17Var.n0 = i - Integer.MIN_VALUE;
            } else {
                o17Var = new o17(this, fk1Var);
            }
        }
        Object objD = o17Var.l0;
        int i2 = o17Var.n0;
        bq bqVar = this.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objD);
            if (str8 == null) {
                return null;
            }
            try {
                l52 l52VarP = bqVar.a().p();
                String str9 = (String) lu1Var3.X;
                o17Var.h0 = lu1Var3;
                o17Var.i0 = str8;
                o17Var.j0 = null;
                o17Var.n0 = 1;
                objD = l52VarP.d(str9, o17Var);
            } catch (Throwable th2) {
                th = th2;
                tg7Var = new tg7(th);
                str2 = str8;
                if (tg7Var instanceof tg7) {
                }
                m62 m62Var2 = (m62) tg7Var;
                if (m62Var2 == null) {
                    if (m62Var == null) {
                    }
                }
                String str10 = str2;
                if (tg7Var2 instanceof tg7) {
                }
                lx2Var = (lx2) tg7Var2;
                if (lx2Var == null) {
                }
                if (m62Var != null) {
                }
                mg1Var = mg1.X;
                if (fa3VarM != null) {
                }
                if (mg1Var2 != mg1Var) {
                }
                g76VarF = js5.F(js5.q(l2, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, num, z, false);
                num2 = (Integer) lu1Var2.h0;
                numA = (Integer) lu1Var2.k0;
                if (fa3VarM != null) {
                }
                String str11 = (String) lu1Var2.X;
                if (m62Var == null) {
                }
                if (str4 != null) {
                }
                if (!tt3.o0(lowerCase, "audio/webm")) {
                }
                str5 = str6;
                if (g76VarF != null) {
                }
                if (g76VarF != null) {
                }
                if (num2 != null) {
                }
                Integer num6 = (Integer) lu1Var2.i0;
                if (z) {
                }
                return new ax5(str11, n17.Y, str10, str5, num, rc0Var, num3, num6, num4, mg1Var2, m62Var != null ? m62Var.e : null, null, null, false, false, fa3VarM, 30720);
            }
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l2 = o17Var.k0;
                m62Var = o17Var.j0;
                str2 = o17Var.i0;
                lu1Var2 = o17Var.h0;
                try {
                    x32.R(objD);
                    tg7Var2 = (lx2) objD;
                } catch (Throwable th3) {
                    th = th3;
                    tg7Var2 = new tg7(th);
                    String str102 = str2;
                    if (tg7Var2 instanceof tg7) {
                    }
                    lx2Var = (lx2) tg7Var2;
                    if (lx2Var == null) {
                    }
                    if (m62Var != null) {
                    }
                    mg1Var = mg1.X;
                    if (fa3VarM != null) {
                    }
                    if (mg1Var2 != mg1Var) {
                    }
                    g76VarF = js5.F(js5.q(l2, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, num, z, false);
                    num2 = (Integer) lu1Var2.h0;
                    numA = (Integer) lu1Var2.k0;
                    if (fa3VarM != null) {
                    }
                    String str112 = (String) lu1Var2.X;
                    if (m62Var == null) {
                    }
                    if (str4 != null) {
                    }
                    if (!tt3.o0(lowerCase, "audio/webm")) {
                    }
                    str5 = str6;
                    if (g76VarF != null) {
                    }
                    if (g76VarF != null) {
                    }
                    if (num2 != null) {
                    }
                    Integer num62 = (Integer) lu1Var2.i0;
                    if (z) {
                    }
                    return new ax5(str112, n17.Y, str102, str5, num, rc0Var, num3, num62, num4, mg1Var2, m62Var != null ? m62Var.e : null, null, null, false, false, fa3VarM, 30720);
                }
                String str1022 = str2;
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                lx2Var = (lx2) tg7Var2;
                if (lx2Var == null) {
                    num = null;
                } else {
                    if ((m62Var != null ? m62Var.e : null) != null) {
                        int i3 = lx2Var.b;
                        Integer num7 = m62Var.e;
                        if (num7 == null || i3 != num7.intValue()) {
                            lx2Var = null;
                        }
                        if (lx2Var != null) {
                            num = new Integer(lx2Var.d);
                        }
                    }
                }
                if (m62Var != null || (num5 = m62Var.e) == null) {
                    fa3VarM = null;
                } else {
                    int iIntValue = num5.intValue();
                    fa3.X.getClass();
                    fa3VarM = ww1.M(iIntValue);
                }
                mg1Var = mg1.X;
                if (fa3VarM != null || str1022 == null) {
                    mg1Var2 = mg1Var;
                } else {
                    int iHashCode = str1022.hashCode();
                    if (iHashCode != 85708) {
                        mg1Var2 = iHashCode != 2011533 ? mg1.Y : mg1.Y;
                    } else if (str1022.equals("WAV")) {
                        mg1Var2 = mg1.Z;
                    }
                }
                z = mg1Var2 != mg1Var;
                g76VarF = js5.F(js5.q(l2, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, num, z, false);
                num2 = (Integer) lu1Var2.h0;
                numA = (Integer) lu1Var2.k0;
                if (fa3VarM != null && z) {
                    if (m62Var != null || (str7 = m62Var.i) == null) {
                        l62 l62Var = l62.a;
                        o52 o52VarD = l62.d((String) lu1Var2.X);
                        str7 = o52VarD == null ? o52VarD.a : null;
                    }
                    if (str7 == null) {
                        try {
                            Context context = this.c;
                            context.getClass();
                            Long l3 = (Long) lu1Var2.l0;
                            tg7Var3 = sg0.i0(context, str7, l2, l3 != null ? new Integer((int) (l3.longValue() / 1000)) : null);
                        } catch (Throwable th4) {
                            tg7Var3 = new tg7(th4);
                        }
                        if (tg7Var3 instanceof tg7) {
                            tg7Var3 = null;
                        }
                        czVar = (cz) tg7Var3;
                    } else {
                        czVar = null;
                    }
                    if (num2 == null) {
                        num2 = czVar != null ? czVar.b : null;
                    }
                    if (numA == null) {
                        numA = czVar != null ? czVar.c : null;
                    }
                }
                String str1122 = (String) lu1Var2.X;
                str4 = m62Var == null ? m62Var.j : null;
                if (str4 != null || (string = rp8.D0(rp8.w0(str4, ';')).toString()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                if (!tt3.o0(lowerCase, "audio/webm")) {
                    str6 = "WebM";
                } else {
                    if (!tt3.o0(lowerCase, "audio/mp4")) {
                        str5 = null;
                        Integer num8 = g76VarF != null ? (Integer) g76VarF.X : null;
                        rc0 rc0Var = g76VarF != null ? (rc0) g76VarF.Y : null;
                        if (num2 != null) {
                            num3 = num2;
                        } else if (fa3VarM != null) {
                            num2 = new Integer(fa3VarM == fa3.h0 ? 192000 : 44100);
                            num3 = num2;
                        } else {
                            num3 = null;
                        }
                        Integer num622 = (Integer) lu1Var2.i0;
                        if (z) {
                            if (numA == null) {
                                if (fa3VarM != null) {
                                    numA = fa3VarM.a();
                                }
                                num4 = null;
                            }
                            num4 = numA;
                        } else {
                            num4 = null;
                        }
                        return new ax5(str1122, n17.Y, str1022, str5, num8, rc0Var, num3, num622, num4, mg1Var2, m62Var != null ? m62Var.e : null, null, null, false, false, fa3VarM, 30720);
                    }
                    str6 = "M4A";
                }
                str5 = str6;
                if (g76VarF != null) {
                }
                if (g76VarF != null) {
                }
                if (num2 != null) {
                }
                Integer num6222 = (Integer) lu1Var2.i0;
                if (z) {
                }
                return new ax5(str1122, n17.Y, str1022, str5, num8, rc0Var, num3, num6222, num4, mg1Var2, m62Var != null ? m62Var.e : null, null, null, false, false, fa3VarM, 30720);
            }
            String str12 = o17Var.i0;
            lu1 lu1Var4 = o17Var.h0;
            try {
                x32.R(objD);
                str8 = str12;
                lu1Var3 = lu1Var4;
            } catch (Throwable th5) {
                th = th5;
                str8 = str12;
                lu1Var3 = lu1Var4;
                tg7Var = new tg7(th);
                str2 = str8;
                if (tg7Var instanceof tg7) {
                }
                m62 m62Var22 = (m62) tg7Var;
                if (m62Var22 == null) {
                }
                String str10222 = str2;
                if (tg7Var2 instanceof tg7) {
                }
                lx2Var = (lx2) tg7Var2;
                if (lx2Var == null) {
                }
                if (m62Var != null) {
                }
                mg1Var = mg1.X;
                if (fa3VarM != null) {
                }
                if (mg1Var2 != mg1Var) {
                }
                g76VarF = js5.F(js5.q(l2, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, num, z, false);
                num2 = (Integer) lu1Var2.h0;
                numA = (Integer) lu1Var2.k0;
                if (fa3VarM != null) {
                }
                String str11222 = (String) lu1Var2.X;
                if (m62Var == null) {
                }
                if (str4 != null) {
                }
                if (!tt3.o0(lowerCase, "audio/webm")) {
                }
                str5 = str6;
                if (g76VarF != null) {
                }
                if (g76VarF != null) {
                }
                if (num2 != null) {
                }
                Integer num62222 = (Integer) lu1Var2.i0;
                if (z) {
                }
                return new ax5(str11222, n17.Y, str10222, str5, num8, rc0Var, num3, num62222, num4, mg1Var2, m62Var != null ? m62Var.e : null, null, null, false, false, fa3VarM, 30720);
            }
        }
        tg7Var = (m62) objD;
        str2 = str8;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        m62 m62Var222 = (m62) tg7Var;
        m62Var = (m62Var222 == null || !((str3 = m62Var222.j) == null || js5.M(str2, str3))) ? null : m62Var222;
        if (m62Var == null) {
            Long l4 = new Long(m62Var.d);
            if (l4.longValue() <= 0) {
                l4 = null;
            }
            if (l4 != null) {
                l = l4;
                kx2 kx2VarQ = bqVar.a().q();
                String str13 = (String) lu1Var3.X;
                o17Var.h0 = lu1Var3;
                o17Var.i0 = str2;
                o17Var.j0 = m62Var;
                o17Var.k0 = l;
                o17Var.n0 = 2;
                objD = kx2VarQ.a(str13, o17Var);
                if (objD != jm1Var) {
                }
                return jm1Var;
            }
            l62 l62Var2 = l62.a;
            o52 o52VarD2 = l62.d((String) lu1Var3.X);
            if (o52VarD2 == null) {
                l = null;
                kx2 kx2VarQ2 = bqVar.a().q();
                String str132 = (String) lu1Var3.X;
                o17Var.h0 = lu1Var3;
                o17Var.i0 = str2;
                o17Var.j0 = m62Var;
                o17Var.k0 = l;
                o17Var.n0 = 2;
                objD = kx2VarQ2.a(str132, o17Var);
                if (objD != jm1Var) {
                }
                return jm1Var;
            }
            l4 = new Long(o52VarD2.b);
            l = l4;
            try {
                kx2 kx2VarQ22 = bqVar.a().q();
                String str1322 = (String) lu1Var3.X;
                o17Var.h0 = lu1Var3;
                o17Var.i0 = str2;
                o17Var.j0 = m62Var;
                o17Var.k0 = l;
                o17Var.n0 = 2;
                objD = kx2VarQ22.a(str1322, o17Var);
                if (objD != jm1Var) {
                    lu1Var2 = lu1Var3;
                    l2 = l;
                    tg7Var2 = (lx2) objD;
                }
                return jm1Var;
            } catch (Throwable th6) {
                th = th6;
                lu1Var2 = lu1Var3;
                l2 = l;
                tg7Var2 = new tg7(th);
                String str102222 = str2;
                if (tg7Var2 instanceof tg7) {
                }
                lx2Var = (lx2) tg7Var2;
                if (lx2Var == null) {
                }
                if (m62Var != null) {
                }
                mg1Var = mg1.X;
                if (fa3VarM != null) {
                }
                if (mg1Var2 != mg1Var) {
                }
                g76VarF = js5.F(js5.q(l2, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, num, z, false);
                num2 = (Integer) lu1Var2.h0;
                numA = (Integer) lu1Var2.k0;
                if (fa3VarM != null) {
                }
                String str112222 = (String) lu1Var2.X;
                if (m62Var == null) {
                }
                if (str4 != null) {
                }
                if (!tt3.o0(lowerCase, "audio/webm")) {
                }
                str5 = str6;
                if (g76VarF != null) {
                }
                if (g76VarF != null) {
                }
                if (num2 != null) {
                }
                Integer num622222 = (Integer) lu1Var2.i0;
                if (z) {
                }
                return new ax5(str112222, n17.Y, str102222, str5, num8, rc0Var, num3, num622222, num4, mg1Var2, m62Var != null ? m62Var.e : null, null, null, false, false, fa3VarM, 30720);
            }
        }
        String str1022222 = str2;
        if (tg7Var2 instanceof tg7) {
        }
        lx2Var = (lx2) tg7Var2;
        if (lx2Var == null) {
        }
        if (m62Var != null) {
            fa3VarM = null;
        }
        mg1Var = mg1.X;
        if (fa3VarM != null) {
            mg1Var2 = mg1Var;
        }
        if (mg1Var2 != mg1Var) {
        }
        g76VarF = js5.F(js5.q(l2, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, num, z, false);
        num2 = (Integer) lu1Var2.h0;
        numA = (Integer) lu1Var2.k0;
        if (fa3VarM != null) {
            if (m62Var != null) {
                l62 l62Var3 = l62.a;
                o52 o52VarD3 = l62.d((String) lu1Var2.X);
                if (o52VarD3 == null) {
                }
                if (str7 == null) {
                }
                if (num2 == null) {
                }
                if (numA == null) {
                }
            }
        }
        String str1122222 = (String) lu1Var2.X;
        if (m62Var == null) {
        }
        if (str4 != null) {
            lowerCase = null;
        }
        if (!tt3.o0(lowerCase, "audio/webm")) {
        }
        str5 = str6;
        if (g76VarF != null) {
        }
        if (g76VarF != null) {
        }
        if (num2 != null) {
        }
        Integer num6222222 = (Integer) lu1Var2.i0;
        if (z) {
        }
        return new ax5(str1122222, n17.Y, str1022222, str5, num8, rc0Var, num3, num6222222, num4, mg1Var2, m62Var != null ? m62Var.e : null, null, null, false, false, fa3VarM, 30720);
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0129, code lost:
    
        if (r0 == r6) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016d A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #2 {all -> 0x0047, blocks: (B:13:0x0042, B:87:0x0169, B:89:0x016d), top: B:149:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(lu1 lu1Var, String str, fk1 fk1Var) {
        p17 p17Var;
        String str2;
        jv4 jv4VarS;
        String str3;
        Object tg7Var;
        kv4 kv4Var;
        Long l;
        Long l2;
        Integer num;
        Integer num2;
        Integer num3;
        lu1 lu1Var2;
        Integer num4;
        String str4;
        Long l3;
        Integer num5;
        Long l4;
        Integer num6;
        String str5;
        Object tg7Var2;
        String str6;
        Object tg7Var3;
        cz czVar;
        lu1 lu1Var3 = lu1Var;
        if (fk1Var instanceof p17) {
            p17Var = (p17) fk1Var;
            int i = p17Var.s0;
            if ((i & Integer.MIN_VALUE) != 0) {
                p17Var.s0 = i - Integer.MIN_VALUE;
            } else {
                p17Var = new p17(this, fk1Var);
            }
        }
        Object objV = p17Var.q0;
        int i2 = p17Var.s0;
        mg1 mg1Var = mg1.X;
        bq bqVar = this.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objV);
            try {
                jv4VarS = bqVar.a().s();
                str3 = (String) lu1Var3.X;
                p17Var.h0 = lu1Var3;
                str2 = str;
            } catch (Throwable th) {
                th = th;
                str2 = str;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                kv4Var = (kv4) tg7Var;
                if (kv4Var == null) {
                }
                Integer num7 = num2;
                str6 = str2;
                Integer num8 = num;
                if (str6 == null) {
                }
            }
            try {
                p17Var.i0 = str2;
                p17Var.j0 = null;
                p17Var.s0 = 1;
                objV = sd0.V(p17Var, new k52(str3, (byte) 27), jv4VarS.a, true, false);
            } catch (Throwable th2) {
                th = th2;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                kv4Var = (kv4) tg7Var;
                if (kv4Var == null) {
                }
                Integer num72 = num2;
                str6 = str2;
                Integer num82 = num;
                if (str6 == null) {
                }
            }
            if (objV == jm1Var) {
                return jm1Var;
            }
            tg7Var = (kv4) objV;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                num4 = p17Var.p0;
                num6 = p17Var.o0;
                num5 = p17Var.n0;
                str4 = p17Var.m0;
                l3 = p17Var.l0;
                l4 = p17Var.k0;
                kv4Var = p17Var.j0;
                lu1Var2 = p17Var.h0;
                try {
                    x32.R(objV);
                    xb8 xb8Var = (xb8) objV;
                    tg7Var2 = xb8Var == null ? xb8Var.p : null;
                    num3 = num4;
                    lu1Var3 = lu1Var2;
                    num2 = num6;
                    num = num5;
                    l2 = l3;
                } catch (Throwable th3) {
                    th = th3;
                    tg7Var2 = new tg7(th);
                    num3 = num4;
                    lu1Var3 = lu1Var2;
                    num = num5;
                    l2 = l3;
                    num2 = num6;
                    l = l4;
                    str2 = str4;
                    if (tg7Var2 instanceof tg7) {
                    }
                    str5 = (String) tg7Var2;
                    if (str5 == null) {
                    }
                    if (czVar != null) {
                    }
                    Integer num722 = num2;
                    str6 = str2;
                    Integer num822 = num;
                    if (str6 == null) {
                    }
                }
                l = l4;
                str2 = str4;
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                str5 = (String) tg7Var2;
                if (str5 == null) {
                    try {
                        Context context = this.c;
                        context.getClass();
                        tg7Var3 = sg0.i0(context, str5, l, kv4Var != null ? new Integer(kv4Var.h) : null);
                    } catch (Throwable th4) {
                        tg7Var3 = new tg7(th4);
                    }
                    if (tg7Var3 instanceof tg7) {
                        tg7Var3 = null;
                    }
                    czVar = (cz) tg7Var3;
                } else {
                    czVar = null;
                }
                if (czVar != null) {
                    if (str2 == null) {
                        str2 = czVar.a;
                    }
                    Integer num9 = czVar.c;
                    if (num9 != null) {
                        num3 = num9;
                    }
                    if (num == null) {
                        num = czVar.b;
                    }
                    if (num2 == null) {
                        num2 = czVar.d;
                    }
                }
                Integer num7222 = num2;
                str6 = str2;
                Integer num8222 = num;
                if (str6 == null) {
                    return null;
                }
                mg1 mg1VarW = js5.w(str6);
                boolean z = mg1VarW != mg1Var;
                g76 g76VarF = js5.F(js5.q(l, l2), (Integer) lu1Var3.j0, null, z, !z);
                return new ax5((String) lu1Var3.X, n17.Z, str6, null, g76VarF != null ? (Integer) g76VarF.X : null, g76VarF != null ? (rc0) g76VarF.Y : null, num8222, num7222, z ? num3 : null, mg1VarW, null, null, null, false, false, null, 64520);
            }
            String str7 = p17Var.i0;
            lu1 lu1Var4 = p17Var.h0;
            try {
                x32.R(objV);
                str2 = str7;
                lu1Var3 = lu1Var4;
                tg7Var = (kv4) objV;
            } catch (Throwable th5) {
                th = th5;
                str2 = str7;
                lu1Var3 = lu1Var4;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                kv4Var = (kv4) tg7Var;
                if (kv4Var == null) {
                }
                Integer num72222 = num2;
                str6 = str2;
                Integer num82222 = num;
                if (str6 == null) {
                }
            }
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        kv4Var = (kv4) tg7Var;
        if (kv4Var == null) {
            Long l5 = new Long(kv4Var.i);
            l = l5.longValue() > 0 ? l5 : null;
            Long l6 = (Long) lu1Var3.l0;
            if (l6 == null) {
                if (kv4Var != null) {
                    Integer num10 = new Integer(kv4Var.h);
                    if (num10.intValue() <= 0) {
                        num10 = null;
                    }
                    if (num10 != null) {
                        l6 = new Long(num10.intValue() * 1000);
                        l2 = l6;
                        num = (Integer) lu1Var3.h0;
                        num2 = (Integer) lu1Var3.i0;
                        num3 = (Integer) lu1Var3.k0;
                        if (str2 != null) {
                        }
                        if (kv4Var != null) {
                        }
                        vb8 vb8VarA = bqVar.a().A();
                        String str8 = (String) lu1Var3.X;
                        p17Var.h0 = lu1Var3;
                        p17Var.i0 = null;
                        p17Var.j0 = kv4Var;
                        p17Var.k0 = l;
                        p17Var.l0 = l2;
                        p17Var.m0 = str2;
                        p17Var.n0 = num;
                        p17Var.o0 = num2;
                        p17Var.p0 = num3;
                        p17Var.s0 = 2;
                        objV = vb8VarA.c(str8, p17Var);
                        if (objV != jm1Var) {
                        }
                        return jm1Var;
                    }
                }
                l2 = null;
                num = (Integer) lu1Var3.h0;
                num2 = (Integer) lu1Var3.i0;
                num3 = (Integer) lu1Var3.k0;
                if (str2 != null) {
                }
                if (kv4Var != null) {
                }
                vb8 vb8VarA2 = bqVar.a().A();
                String str82 = (String) lu1Var3.X;
                p17Var.h0 = lu1Var3;
                p17Var.i0 = null;
                p17Var.j0 = kv4Var;
                p17Var.k0 = l;
                p17Var.l0 = l2;
                p17Var.m0 = str2;
                p17Var.n0 = num;
                p17Var.o0 = num2;
                p17Var.p0 = num3;
                p17Var.s0 = 2;
                objV = vb8VarA2.c(str82, p17Var);
                if (objV != jm1Var) {
                }
                return jm1Var;
            }
            l2 = l6;
            num = (Integer) lu1Var3.h0;
            num2 = (Integer) lu1Var3.i0;
            num3 = (Integer) lu1Var3.k0;
            if (str2 != null) {
                int iHashCode = str2.hashCode();
                mg1 mg1Var2 = iHashCode != 85708 ? iHashCode != 2011533 ? mg1.Y : mg1.Y : !str2.equals("WAV") ? mg1Var : mg1.Z;
            }
            if (kv4Var != null || (str5 = kv4Var.c) == null) {
                try {
                    vb8 vb8VarA22 = bqVar.a().A();
                    String str822 = (String) lu1Var3.X;
                    p17Var.h0 = lu1Var3;
                    p17Var.i0 = null;
                    p17Var.j0 = kv4Var;
                    p17Var.k0 = l;
                    p17Var.l0 = l2;
                    p17Var.m0 = str2;
                    p17Var.n0 = num;
                    p17Var.o0 = num2;
                    p17Var.p0 = num3;
                    p17Var.s0 = 2;
                    objV = vb8VarA22.c(str822, p17Var);
                } catch (Throwable th6) {
                    th = th6;
                    lu1Var2 = lu1Var3;
                    num4 = num3;
                    str4 = str2;
                    l3 = l2;
                    num5 = num;
                    l4 = l;
                    num6 = num2;
                    tg7Var2 = new tg7(th);
                    num3 = num4;
                    lu1Var3 = lu1Var2;
                    num = num5;
                    l2 = l3;
                    num2 = num6;
                    l = l4;
                    str2 = str4;
                    if (tg7Var2 instanceof tg7) {
                    }
                    str5 = (String) tg7Var2;
                    if (str5 == null) {
                    }
                    if (czVar != null) {
                    }
                    Integer num722222 = num2;
                    str6 = str2;
                    Integer num822222 = num;
                    if (str6 == null) {
                    }
                }
                if (objV != jm1Var) {
                    lu1Var2 = lu1Var3;
                    num4 = num3;
                    str4 = str2;
                    l3 = l2;
                    num5 = num;
                    l4 = l;
                    num6 = num2;
                    xb8 xb8Var2 = (xb8) objV;
                    if (xb8Var2 == null) {
                    }
                    num3 = num4;
                    lu1Var3 = lu1Var2;
                    num2 = num6;
                    num = num5;
                    l2 = l3;
                    l = l4;
                    str2 = str4;
                    if (tg7Var2 instanceof tg7) {
                    }
                    str5 = (String) tg7Var2;
                }
                return jm1Var;
            }
            if (str5 == null) {
            }
            if (czVar != null) {
            }
        }
        Integer num7222222 = num2;
        str6 = str2;
        Integer num8222222 = num;
        if (str6 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3 A[PHI: r1 r2 r3
      0x00a3: PHI (r1v3 lu1) = (r1v0 lu1), (r1v9 lu1), (r1v9 lu1) binds: [B:27:0x0064, B:40:0x0097, B:42:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v29 java.lang.String), (r2v29 java.lang.String) binds: [B:27:0x0064, B:40:0x0097, B:42:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r3v11 un8) = (r3v8 un8), (r3v13 un8), (r3v13 un8) binds: [B:27:0x0064, B:40:0x0097, B:42:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0142 A[PHI: r2
      0x0142: PHI (r2v13 java.lang.Integer) = (r2v12 java.lang.Integer), (r2v15 java.lang.Integer), (r2v16 java.lang.Integer) binds: [B:83:0x0134, B:87:0x013c, B:89:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(lu1 lu1Var, String str, fk1 fk1Var) {
        q17 q17Var;
        un8 un8Var;
        Object objA;
        Throwable th;
        Object tg7Var;
        String str2;
        lx2 lx2Var;
        String str3;
        Long l;
        g76 g76VarF;
        String lowerCase;
        String str4;
        String str5;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String string;
        lu1 lu1Var2 = lu1Var;
        String str6 = str;
        if (fk1Var instanceof q17) {
            q17Var = (q17) fk1Var;
            int i = q17Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                q17Var.m0 = i - Integer.MIN_VALUE;
            } else {
                q17Var = new q17(this, fk1Var);
            }
        }
        Object obj = q17Var.k0;
        int i2 = q17Var.m0;
        if (i2 == 0) {
            x32.R(obj);
            if (str6 == null) {
                return null;
            }
            sj8 sj8Var = yf6.a;
            String str7 = (String) lu1Var2.X;
            str7.getClass();
            un8Var = (un8) yf6.m.get(str7);
            if (un8Var == null || !js5.M(str6, un8Var.b)) {
                un8Var = null;
            }
            if (un8Var == null) {
                try {
                    kx2 kx2VarQ = this.a.a().q();
                    String str8 = (String) lu1Var2.X;
                    q17Var.h0 = lu1Var2;
                    q17Var.i0 = str6;
                    q17Var.j0 = un8Var;
                    q17Var.m0 = 1;
                    objA = kx2VarQ.a(str8, q17Var);
                    jm1 jm1Var = jm1.X;
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    tg7Var = new tg7(th);
                    if (tg7Var instanceof tg7) {
                    }
                    lx2Var = (lx2) tg7Var;
                    if (lx2Var == null) {
                    }
                    if (un8Var != null) {
                    }
                    if (un8Var != null) {
                    }
                    g76VarF = js5.F(js5.q(l, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, un8Var == null ? new Integer(un8Var.c) : lx2Var != null ? new Integer(lx2Var.d) : null, false, false);
                    String str9 = (String) lu1Var2.X;
                    if (str3 != null) {
                    }
                    if (!tt3.o0(lowerCase, "audio/webm")) {
                    }
                    str4 = str5;
                    if (g76VarF != null) {
                    }
                    if (g76VarF != null) {
                    }
                    num = (Integer) lu1Var2.h0;
                    if (num != null) {
                    }
                    Integer num5 = (Integer) lu1Var2.i0;
                    if (un8Var != null) {
                    }
                    num3 = num4;
                    return new ax5(str9, n17.X, str2, str4, num, rc0Var, num2, num5, null, null, num3, un8Var == null ? un8Var.j : null, un8Var == null ? un8Var.i : null, (un8Var != null ? un8Var.h : null) == null, un8Var != null, null, 33536);
                }
            }
            str2 = str6;
            lx2Var = null;
            if (un8Var != null || (str3 = un8Var.b) == null) {
                str3 = lx2Var == null ? lx2Var.c : null;
            }
            if (un8Var != null || (l = un8Var.e) == null) {
                l = lx2Var == null ? lx2Var.f : null;
            }
            g76VarF = js5.F(js5.q(l, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, un8Var == null ? new Integer(un8Var.c) : lx2Var != null ? new Integer(lx2Var.d) : null, false, false);
            String str92 = (String) lu1Var2.X;
            if (str3 != null || (string = rp8.D0(rp8.w0(str3, ';')).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            if (!tt3.o0(lowerCase, "audio/webm")) {
                str5 = "WebM";
            } else {
                if (!tt3.o0(lowerCase, "audio/mp4")) {
                    str4 = null;
                    Integer num6 = g76VarF != null ? (Integer) g76VarF.X : null;
                    rc0 rc0Var = g76VarF != null ? (rc0) g76VarF.Y : null;
                    num = (Integer) lu1Var2.h0;
                    if (num != null) {
                        num2 = num;
                    } else {
                        num = un8Var != null ? un8Var.d : null;
                        if (num == null) {
                            if (lx2Var != null) {
                                num = lx2Var.e;
                                num2 = num;
                            } else {
                                num2 = null;
                            }
                        }
                    }
                    Integer num52 = (Integer) lu1Var2.i0;
                    if (un8Var != null) {
                        num4 = new Integer(un8Var.a);
                    } else {
                        if (lx2Var == null) {
                            num3 = null;
                            return new ax5(str92, n17.X, str2, str4, num6, rc0Var, num2, num52, null, null, num3, un8Var == null ? un8Var.j : null, un8Var == null ? un8Var.i : null, (un8Var != null ? un8Var.h : null) == null, un8Var != null, null, 33536);
                        }
                        num4 = new Integer(lx2Var.b);
                    }
                    num3 = num4;
                    return new ax5(str92, n17.X, str2, str4, num6, rc0Var, num2, num52, null, null, num3, un8Var == null ? un8Var.j : null, un8Var == null ? un8Var.i : null, (un8Var != null ? un8Var.h : null) == null, un8Var != null, null, 33536);
                }
                str5 = "M4A";
            }
            str4 = str5;
            if (g76VarF != null) {
            }
            if (g76VarF != null) {
            }
            num = (Integer) lu1Var2.h0;
            if (num != null) {
            }
            Integer num522 = (Integer) lu1Var2.i0;
            if (un8Var != null) {
            }
            num3 = num4;
            return new ax5(str92, n17.X, str2, str4, num6, rc0Var, num2, num522, null, null, num3, un8Var == null ? un8Var.j : null, un8Var == null ? un8Var.i : null, (un8Var != null ? un8Var.h : null) == null, un8Var != null, null, 33536);
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        un8 un8Var2 = q17Var.j0;
        str6 = q17Var.i0;
        lu1 lu1Var3 = q17Var.h0;
        try {
            x32.R(obj);
            objA = obj;
            un8Var = un8Var2;
            lu1Var2 = lu1Var3;
        } catch (Throwable th3) {
            th = th3;
            un8Var = un8Var2;
            lu1Var2 = lu1Var3;
            tg7Var = new tg7(th);
            if (tg7Var instanceof tg7) {
            }
            lx2Var = (lx2) tg7Var;
            if (lx2Var == null) {
                str2 = str6;
                lx2Var = null;
            }
            if (un8Var != null) {
            }
            if (un8Var != null) {
            }
            g76VarF = js5.F(js5.q(l, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, un8Var == null ? new Integer(un8Var.c) : lx2Var != null ? new Integer(lx2Var.d) : null, false, false);
            String str922 = (String) lu1Var2.X;
            if (str3 != null) {
            }
            if (!tt3.o0(lowerCase, "audio/webm")) {
            }
            str4 = str5;
            if (g76VarF != null) {
            }
            if (g76VarF != null) {
            }
            num = (Integer) lu1Var2.h0;
            if (num != null) {
            }
            Integer num5222 = (Integer) lu1Var2.i0;
            if (un8Var != null) {
            }
            num3 = num4;
            return new ax5(str922, n17.X, str2, str4, num6, rc0Var, num2, num5222, null, null, num3, un8Var == null ? un8Var.j : null, un8Var == null ? un8Var.i : null, (un8Var != null ? un8Var.h : null) == null, un8Var != null, null, 33536);
        }
        tg7Var = (lx2) objA;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        lx2Var = (lx2) tg7Var;
        if (lx2Var == null || !js5.M(str6, lx2Var.c)) {
            str2 = str6;
            lx2Var = null;
        } else {
            str2 = str6;
        }
        if (un8Var != null) {
            if (lx2Var == null) {
            }
        }
        if (un8Var != null) {
            if (lx2Var == null) {
            }
        }
        g76VarF = js5.F(js5.q(l, (Long) lu1Var2.l0), (Integer) lu1Var2.j0, un8Var == null ? new Integer(un8Var.c) : lx2Var != null ? new Integer(lx2Var.d) : null, false, false);
        String str9222 = (String) lu1Var2.X;
        if (str3 != null) {
            lowerCase = null;
        }
        if (!tt3.o0(lowerCase, "audio/webm")) {
        }
        str4 = str5;
        if (g76VarF != null) {
        }
        if (g76VarF != null) {
        }
        num = (Integer) lu1Var2.h0;
        if (num != null) {
        }
        Integer num52222 = (Integer) lu1Var2.i0;
        if (un8Var != null) {
        }
        num3 = num4;
        return new ax5(str9222, n17.X, str2, str4, num6, rc0Var, num2, num52222, null, null, num3, un8Var == null ? un8Var.j : null, un8Var == null ? un8Var.i : null, (un8Var != null ? un8Var.h : null) == null, un8Var != null, null, 33536);
    }
}
