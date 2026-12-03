package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import java.text.BreakIterator;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class c0a {
    public static hl3 d;
    public final /* synthetic */ byte a;
    public final Window b;
    public final Object c;

    public c0a(Window window, tc7 tc7Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = window.getInsetsController();
                this.b = window;
                break;
            default:
                this.b = window;
                this.c = tc7Var;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final String str, final h13 h13Var, ll5 ll5Var, final String str2, String str3, boolean z, boolean z2, k54 k54Var, f13 f13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        String str4;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        int i7;
        b33 b33Var;
        String str5;
        boolean z5;
        boolean z6;
        f13 f13Var2;
        zb7 zb7VarU;
        long jC;
        long j;
        float f;
        f13 f13Var3;
        str.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(584912411);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.i(h13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.g(ll5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var2.g(str2) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i3 |= 24576;
        } else {
            if ((i & 24576) == 0) {
                str4 = str3;
                i3 |= b33Var2.g(str4) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else {
                if ((196608 & i) == 0) {
                    z3 = z;
                    i3 |= b33Var2.h(z3) ? 131072 : 65536;
                }
                i5 = i2 & 64;
                if (i5 == 0) {
                    if ((1572864 & i) == 0) {
                        z4 = z2;
                        i3 |= b33Var2.h(z4) ? 1048576 : 524288;
                    }
                    if ((12582912 & i) == 0) {
                        i3 |= b33Var2.g(k54Var) ? 8388608 : 4194304;
                    }
                    i6 = i2 & 256;
                    if (i6 == 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        i3 |= b33Var2.i(f13Var) ? 67108864 : 33554432;
                    }
                    i7 = i3;
                    if (b33Var2.S(i7 & 1, (i3 & 38347923) == 38347922)) {
                        b33Var = b33Var2;
                        b33Var.V();
                        str5 = str4;
                        z5 = z3;
                        z6 = z4;
                        f13Var2 = f13Var;
                    } else {
                        if (i8 != 0) {
                            str4 = null;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        final boolean z7 = i5 != 0 ? false : z4;
                        f13 f13Var4 = i6 != 0 ? null : f13Var;
                        final k76 k76Var = (k76) b33Var2.k(i89.a);
                        final fk7 fk7VarB = hk7.b(10.0f);
                        if (z3) {
                            jC = k76Var.m;
                        } else {
                            jC = p81.c(k76Var.e, k76Var.n ? 0.16f : 0.2f);
                        }
                        final vm vmVarA = w58.a(jC, rw.h0(180, 0, null, 6), "alertFieldEdge", b33Var2, 432, 8);
                        if (k76Var.n) {
                            j = -4294967296L;
                            f = 0.07f;
                        } else {
                            j = -72057594037927936L;
                            f = 0.04f;
                        }
                        final long jC2 = p81.c(j, f);
                        final b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).d, k76Var.e, hk8.h(17), ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777208);
                        ll5 ll5VarF = l68.f(ll5Var, 1.0f);
                        f13 f13Var5 = f13Var4;
                        nb8 nb8Var = new nb8(k76Var.e);
                        boolean z8 = (i7 & 234881024) == 67108864;
                        Object objP = b33Var2.P();
                        byte b = 3;
                        if (z8 || objP == kf1.a) {
                            f13Var3 = f13Var5;
                            objP = new ec9(f13Var3, b);
                            b33Var2.k0(objP);
                        } else {
                            f13Var3 = f13Var5;
                        }
                        b33Var = b33Var2;
                        final String str6 = str4;
                        boolean z9 = z7;
                        s55.c(str, h13Var, ll5VarF, false, z9, b89VarA, k54Var, new i54((h13) objP, null, 62), true, 0, 0, null, null, null, nb8Var, rw.Y(-1385001410, new x13() { // from class: pn9
                            @Override // defpackage.x13
                            public final Object d(Object obj, Object obj2, Object obj3) {
                                k76 k76Var2;
                                b33 b33Var3;
                                int i9;
                                b89 b89Var;
                                ne1 ne1Var;
                                bf3 bf3Var;
                                ne1 ne1Var2;
                                ne1 ne1Var3;
                                boolean z10;
                                String str7;
                                long j2;
                                boolean z11;
                                boolean z12;
                                String str8;
                                k76 k76Var3 = k76Var;
                                long j3 = k76Var3.f;
                                v13 v13Var = (v13) obj;
                                lf1 lf1Var2 = (lf1) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                v13Var.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((b33) lf1Var2).i(v13Var) ? 4 : 2;
                                }
                                b33 b33Var4 = (b33) lf1Var2;
                                if (b33Var4.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    il5 il5Var = il5.b;
                                    ll5 ll5VarH = l68.h(l68.f(il5Var, 1.0f), 44.0f);
                                    fk7 fk7Var = fk7VarB;
                                    ll5 ll5VarB = rr5.B(ll5VarH, fk7Var);
                                    bf3 bf3Var2 = oz.z;
                                    ll5 ll5VarJ0 = rr5.j0(bi1.j(bi1.h(ll5VarB, jC2, bf3Var2), 1.0f, ((p81) vmVarA.getValue()).a, fk7Var), 12.0f, 0.0f, 4.0f, 0.0f, 10);
                                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var4, 48);
                                    int iHashCode = Long.hashCode(b33Var4.U);
                                    sb6 sb6VarM = b33Var4.m();
                                    ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarJ0);
                                    ff1.l.getClass();
                                    b33Var4.e0();
                                    boolean z13 = b33Var4.T;
                                    do3 do3Var = p74.W0;
                                    if (z13) {
                                        b33Var4.l(do3Var);
                                    } else {
                                        b33Var4.n0();
                                    }
                                    ne1 ne1Var4 = t.O0;
                                    nl8.B(b33Var4, ne1Var4, el7VarA);
                                    ne1 ne1Var5 = t.N0;
                                    nl8.B(b33Var4, ne1Var5, sb6VarM);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    ne1 ne1Var6 = t.P0;
                                    nl8.B(b33Var4, ne1Var6, numValueOf);
                                    nl8.y(b33Var4);
                                    ne1 ne1Var7 = t.M0;
                                    nl8.B(b33Var4, ne1Var7, ll5VarB2);
                                    String str9 = str6;
                                    b89 b89Var2 = b89VarA;
                                    if (str9 != null) {
                                        i9 = iIntValue;
                                        b33Var4.b0(1223885515);
                                        b89 b89VarA2 = b89.a(b89Var2, k76Var3.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
                                        ne1Var = ne1Var5;
                                        bf3Var = bf3Var2;
                                        k76Var2 = k76Var3;
                                        ne1Var2 = ne1Var7;
                                        b89Var = b89Var2;
                                        ne1Var3 = ne1Var6;
                                        z69.b(str9, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA2, b33Var4, 0, 0, 131070);
                                        b33Var3 = b33Var4;
                                        z10 = false;
                                    } else {
                                        k76Var2 = k76Var3;
                                        b33Var3 = b33Var4;
                                        i9 = iIntValue;
                                        b89Var = b89Var2;
                                        ne1Var = ne1Var5;
                                        bf3Var = bf3Var2;
                                        ne1Var2 = ne1Var7;
                                        ne1Var3 = ne1Var6;
                                        z10 = false;
                                        b33Var3.b0(-714207608);
                                    }
                                    b33Var3.q(z10);
                                    e84 e84Var = new e84(1.0f, true);
                                    b85 b85VarC = de0.c(t.m0, z10);
                                    int iHashCode2 = Long.hashCode(b33Var3.U);
                                    sb6 sb6VarM2 = b33Var3.m();
                                    ll5 ll5VarB3 = bi1.B(b33Var3, e84Var);
                                    b33Var3.e0();
                                    if (b33Var3.T) {
                                        b33Var3.l(do3Var);
                                    } else {
                                        b33Var3.n0();
                                    }
                                    nl8.B(b33Var3, ne1Var4, b85VarC);
                                    nl8.B(b33Var3, ne1Var, sb6VarM2);
                                    fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                                    nl8.B(b33Var3, ne1Var2, ll5VarB3);
                                    String str10 = str;
                                    if (str10.length() != 0 || (str8 = str2) == null) {
                                        str7 = str10;
                                        j2 = j3;
                                        z11 = false;
                                        b33Var3.b0(969665614);
                                    } else {
                                        b33Var3.b0(969556060);
                                        b89 b89VarA3 = b89.a(b89Var, p81.c(j3, 0.7f), 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
                                        str7 = str10;
                                        b33 b33Var5 = b33Var3;
                                        j2 = j3;
                                        z69.b(str8, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89VarA3, b33Var5, 0, 24960, 110590);
                                        b33Var3 = b33Var5;
                                        z11 = false;
                                    }
                                    b33Var3.q(z11);
                                    v13Var.l(b33Var3, Integer.valueOf(i9 & 14));
                                    b33Var3.q(true);
                                    if (str7.length() <= 0 || z7) {
                                        z12 = true;
                                        b33Var3.b0(-713072760);
                                        b33Var3.q(false);
                                    } else {
                                        b33Var3.b0(-713809847);
                                        ll5 ll5VarM = l68.m(il5Var, 36.0f);
                                        fk7 fk7Var2 = hk7.a;
                                        ll5 ll5VarB4 = rr5.B(ll5VarM, fk7Var2);
                                        Object objP2 = b33Var3.P();
                                        Object obj4 = kf1.a;
                                        if (objP2 == obj4) {
                                            objP2 = fo0.h(b33Var3);
                                        }
                                        aq5 aq5Var = (aq5) objP2;
                                        zi7 zi7Var = new zi7(0);
                                        h13 h13Var2 = h13Var;
                                        boolean zG = b33Var3.g(h13Var2);
                                        Object objP3 = b33Var3.P();
                                        if (zG || objP3 == obj4) {
                                            objP3 = new ep1(h13Var2, (byte) 19);
                                            b33Var3.k0(objP3);
                                        }
                                        ll5 ll5VarY = eh9.Y(ll5VarB4, aq5Var, null, false, null, zi7Var, (f13) objP3, 12);
                                        nb0 nb0Var = t.n0;
                                        b85 b85VarC2 = de0.c(nb0Var, false);
                                        long j4 = j2;
                                        int iHashCode3 = Long.hashCode(b33Var3.U);
                                        sb6 sb6VarM3 = b33Var3.m();
                                        ll5 ll5VarB5 = bi1.B(b33Var3, ll5VarY);
                                        b33Var3.e0();
                                        if (b33Var3.T) {
                                            b33Var3.l(do3Var);
                                        } else {
                                            b33Var3.n0();
                                        }
                                        nl8.B(b33Var3, ne1Var4, b85VarC2);
                                        nl8.B(b33Var3, ne1Var, sb6VarM3);
                                        fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
                                        nl8.B(b33Var3, ne1Var2, ll5VarB5);
                                        ll5 ll5VarH2 = bi1.h(rr5.B(l68.m(il5Var, 18.0f), fk7Var2), p81.c(j4, 0.6f), bf3Var);
                                        b85 b85VarC3 = de0.c(nb0Var, false);
                                        int iHashCode4 = Long.hashCode(b33Var3.U);
                                        sb6 sb6VarM4 = b33Var3.m();
                                        ll5 ll5VarB6 = bi1.B(b33Var3, ll5VarH2);
                                        b33Var3.e0();
                                        if (b33Var3.T) {
                                            b33Var3.l(do3Var);
                                        } else {
                                            b33Var3.n0();
                                        }
                                        nl8.B(b33Var3, ne1Var4, b85VarC3);
                                        nl8.B(b33Var3, ne1Var, sb6VarM4);
                                        fo0.t(iHashCode4, b33Var3, ne1Var3, b33Var3);
                                        nl8.B(b33Var3, ne1Var2, ll5VarB6);
                                        hl3 hl3Var = tq1.e;
                                        e86 e86Var = di3.a;
                                        b33 b33Var6 = b33Var3;
                                        fi3.a(wl1.f(hl3Var, "close"), un9.i(R.string.look_clear, b33Var3), l68.m(il5Var, 11.0f), k76Var2.n ? -72057594037927936L : -4294967296L, b33Var6, 384, 0);
                                        b33Var3 = b33Var6;
                                        z12 = true;
                                        u06.w(b33Var3, true, true, false);
                                    }
                                    b33Var3.q(z12);
                                } else {
                                    b33Var4.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var), b33Var, (i7 & 14) | 100663296 | (i7 & 112) | ((i7 >> 6) & 57344) | (3670016 & (i7 >> 3)), 196608, 15880);
                        str5 = str4;
                        z5 = z3;
                        z6 = z9;
                        f13Var2 = f13Var3;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new yu3(str, h13Var, ll5Var, str2, str5, z5, z6, k54Var, f13Var2, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 1572864;
                z4 = z2;
                if ((12582912 & i) == 0) {
                }
                i6 = i2 & 256;
                if (i6 == 0) {
                }
                i7 = i3;
                if (b33Var2.S(i7 & 1, (i3 & 38347923) == 38347922)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            z3 = z;
            i5 = i2 & 64;
            if (i5 == 0) {
            }
            z4 = z2;
            if ((12582912 & i) == 0) {
            }
            i6 = i2 & 256;
            if (i6 == 0) {
            }
            i7 = i3;
            if (b33Var2.S(i7 & 1, (i3 & 38347923) == 38347922)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        str4 = str3;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        z3 = z;
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        z4 = z2;
        if ((12582912 & i) == 0) {
        }
        i6 = i2 & 256;
        if (i6 == 0) {
        }
        i7 = i3;
        if (b33Var2.S(i7 & 1, (i3 & 38347923) == 38347922)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void b(bq bqVar, String str, f13 f13Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        zq5 zq5Var;
        zq5 zq5Var2;
        f22 f22Var;
        bqVar.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(980721373);
        int i2 = i | (b33Var.i(bqVar) ? 4 : 2) | (b33Var.g(str) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                oa8 oa8Var = oa8.a;
                String string = rp8.D0(str).toString();
                if (string == null) {
                    string = "";
                }
                StringBuilder sb = new StringBuilder();
                for (int i3 = 0; i3 < string.length(); i3++) {
                    char cCharAt = string.charAt(i3);
                    if (Character.getType(cCharAt) != 15) {
                        sb.append(cCharAt);
                    }
                }
                String string2 = sb.toString();
                if (string2.codePointCount(0, string2.length()) > 30) {
                    string2 = rp8.D0(string2.substring(0, string2.offsetByCodePoints(0, 30))).toString();
                }
                objP2 = n62.N(string2);
                b33Var.k0(objP2);
            }
            zq5 zq5Var3 = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var4 = (zq5) objP3;
            Object objP4 = b33Var.P();
            ek1 ek1Var = null;
            if (objP4 == obj) {
                objP4 = n62.N(null);
                b33Var.k0(objP4);
            }
            zq5 zq5Var5 = (zq5) objP4;
            oa8 oa8Var2 = oa8.a;
            String strC = oa8.c((String) zq5Var3.getValue());
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = new kv2();
                b33Var.k0(objP5);
            }
            kv2 kv2Var = (kv2) objP5;
            Object objP6 = b33Var.P();
            if (objP6 == obj) {
                objP6 = new mb3(kv2Var, ek1Var, (byte) 5);
                b33Var.k0(objP6);
            }
            mj7.W(b33Var, (v13) objP6, dj9.a);
            String strI = un9.i(R.string.account_auvalys_rename, b33Var);
            String strI2 = un9.i(R.string.account_auvalys_name_line, b33Var);
            String strI3 = un9.i(R.string.look_cancel, b33Var);
            boolean z = !((Boolean) zq5Var4.getValue()).booleanValue();
            Object objP7 = b33Var.P();
            if (objP7 == obj) {
                objP7 = new u50(f13Var, (byte) 27);
                b33Var.k0(objP7);
            }
            f22 f22Var2 = new f22(strI3, false, false, z, true, (f13) objP7, 22);
            String strI4 = un9.i(R.string.account_auvalys_save, b33Var);
            boolean z2 = (strC == null || ((Boolean) zq5Var4.getValue()).booleanValue()) ? false : true;
            boolean zG = b33Var.g(strC) | b33Var.i(im1Var) | ((i2 & 14) == 4 || b33Var.i(bqVar));
            Object objP8 = b33Var.P();
            if (zG || objP8 == obj) {
                zq5Var = zq5Var4;
                zq5Var2 = zq5Var5;
                f22Var = f22Var2;
                Object dkVar = new dk(strC, im1Var, zq5Var, bqVar, f13Var, zq5Var2);
                f13Var2 = f13Var;
                b33Var.k0(dkVar);
                objP8 = dkVar;
            } else {
                zq5Var = zq5Var4;
                f13Var2 = f13Var;
                zq5Var2 = zq5Var5;
                f22Var = f22Var2;
            }
            List listZ = r55.Z(f22Var, new f22(strI4, true, false, z2, false, (f13) objP8, 36));
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                objP9 = new w40(f13Var2, zq5Var, (byte) 11);
                b33Var.k0(objP9);
            }
            w02.c(strI, strI2, listZ, (f13) objP9, null, false, rw.Y(642122845, new z38((Object) kv2Var, zq5Var3, zq5Var2, (byte) 7), b33Var), b33Var, 12582912, 112);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 11, i, bqVar, str, f13Var2);
        }
    }

    public static final void c(String str, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2136821738);
        int i2 = (b33Var2.g(str) ? 4 : 2) | i | (b33Var2.i(f13Var) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarG0 = rr5.g0(l68.j(eh9.Y(cw3.e(bi1.h(rr5.B(il5.b, sy.a), k76Var.c, oz.z), aq5Var, b33Var2, 48), aq5Var, null, false, null, new zi7(0), f13Var, 12), 36.0f, 0.0f, 2), 14.0f, 8.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            z69.b("@" + str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var2, 0, 24960, 110586);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q40(str, f13Var, i, (byte) 3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:142:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final ln9 ln9Var, ll5 ll5Var, ll5 ll5Var2, boolean z, f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        final ll5 ll5Var3;
        int i3;
        boolean z2;
        int i4;
        f13 f13Var2;
        int i5;
        final ll5 ll5Var4;
        final boolean z3;
        final f13 f13Var3;
        zb7 zb7VarU;
        ll5 ll5Var5;
        int i6;
        ne1 ne1Var;
        boolean z4;
        float f;
        lb0 lb0Var = t.v0;
        lb0 lb0Var2 = t.w0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2133954590);
        int i7 = (b33Var.g(ln9Var) ? 4 : 2) | i;
        int i8 = i7 | 48;
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 = i7 | 432;
            ll5Var3 = ll5Var2;
        } else {
            ll5Var3 = ll5Var2;
            i3 = i8 | (b33Var.g(ll5Var3) ? 256 : 128);
        }
        int i10 = i2 & 8;
        if (i10 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= b33Var.h(z2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i5 = i3 | 24576;
                f13Var2 = f13Var;
            } else {
                f13Var2 = f13Var;
                i5 = i3 | (b33Var.i(f13Var2) ? 16384 : 8192);
            }
            if (b33Var.S(i5 & 1, (i5 & 9363) == 9362)) {
                b33Var.V();
                ll5Var4 = ll5Var;
                z3 = z2;
                f13Var3 = f13Var2;
            } else {
                il5 il5Var = il5.b;
                if (i9 != 0) {
                    i6 = i10;
                    ll5Var5 = il5Var;
                } else {
                    ll5Var5 = ll5Var3;
                    i6 = i10;
                }
                boolean z5 = i6 != 0 ? false : z2;
                f13 f13Var4 = i4 != 0 ? null : f13Var2;
                k76 k76Var = (k76) b33Var.k(i89.a);
                ll5 ll5VarF = l68.f(il5Var, 1.0f);
                ka1 ka1VarA = ia1.a(rw.e, z5 ? lb0Var2 : lb0Var, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
                ff1.l.getClass();
                b33Var.e0();
                boolean z6 = b33Var.T;
                do3 do3Var = p74.W0;
                if (z6) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                ne1 ne1Var2 = t.O0;
                nl8.B(b33Var, ne1Var2, ka1VarA);
                ne1 ne1Var3 = t.N0;
                nl8.B(b33Var, ne1Var3, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var4 = t.P0;
                nl8.B(b33Var, ne1Var4, numValueOf);
                nl8.y(b33Var);
                ne1 ne1Var5 = t.M0;
                nl8.B(b33Var, ne1Var5, ll5VarB);
                if ((ln9Var.f() instanceof dn9) || (ln9Var.f() instanceof an9) || (ln9Var.f() instanceof bn9) || (ln9Var.f() instanceof en9)) {
                    ne1Var = ne1Var2;
                    z4 = true;
                } else {
                    ne1Var = ne1Var2;
                    z4 = false;
                }
                String str = (String) ln9Var.b.getValue();
                String strI = un9.i(R.string.live_username_hint, b33Var);
                boolean z7 = z5;
                k54 k54Var = new k54(0, 0, 7, 116);
                boolean z8 = !ln9Var.e();
                boolean z9 = (i5 & 14) == 4;
                Object objP = b33Var.P();
                if (z9 || objP == kf1.a) {
                    objP = new gs7((Object) ln9Var, (byte) 26);
                    b33Var.k0(objP);
                }
                ne1 ne1Var6 = ne1Var;
                il5 il5Var2 = il5Var;
                a(str, (h13) objP, ll5Var5, strI, "@", z4, z8, k54Var, f13Var4, b33Var, (i5 & 896) | 12607488 | ((i5 << 12) & 234881024), 0);
                ll5 ll5Var6 = ll5Var5;
                f13 f13Var5 = f13Var4;
                ll5 ll5VarH0 = rr5.h0(l68.j(wl1.h(il5Var2, 8.0f, b33Var, il5Var2, 1.0f), 20.0f, 0.0f, 2), 4.0f, 0.0f, 2);
                el7 el7VarA = cl7.a(z7 ? rw.g : rw.c, t.t0, b33Var, 48);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var6, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
                nl8.B(b33Var, ne1Var5, ll5VarB2);
                gn9 gn9VarF = ln9Var.f();
                if (tt3.o0(gn9VarF, fn9.a)) {
                    b33Var.b0(-868572917);
                    f = 8.0f;
                    z69.b(un9.i(R.string.account_username_rule, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                    b33Var = b33Var;
                    b33Var.q(false);
                } else {
                    f = 8.0f;
                    if (tt3.o0(gn9VarF, ym9.a)) {
                        b33Var.b0(-868429821);
                        r55.b(null, 16.0f, 0L, b33Var, 48, 5);
                        z69.b(fo0.n(6.0f, R.string.live_username_checking, b33Var, b33Var, il5Var2), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                        b33Var = b33Var;
                        b33Var.q(false);
                    } else if (tt3.o0(gn9VarF, xm9.a)) {
                        b33Var.b0(-868153394);
                        e86 e86Var = di3.a;
                        fi3.a(wl1.f(null, "check"), null, l68.m(il5Var2, 16.0f), k76Var.h, b33Var, 432, 0);
                        z69.b(fo0.n(6.0f, R.string.account_username_available, b33Var, b33Var, il5Var2), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                        b33Var = b33Var;
                        b33Var.q(false);
                    } else if (tt3.o0(gn9VarF, cn9.a)) {
                        b33Var.b0(-867836853);
                        z69.b(un9.i(R.string.account_username_same, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                        b33Var = b33Var;
                        b33Var.q(false);
                    } else if (tt3.o0(gn9VarF, dn9.a)) {
                        b33Var.b0(-867700918);
                        z69.b(un9.i(R.string.account_username_taken, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                        b33Var = b33Var;
                        b33Var.q(false);
                    } else {
                        boolean zO0 = tt3.o0(gn9VarF, an9.a);
                        int i11 = R.string.account_username_refused;
                        if (zO0) {
                            b33Var.b0(-867561976);
                            z69.b(un9.i(R.string.account_username_refused, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                            b33Var = b33Var;
                            b33Var.q(false);
                        } else if (gn9VarF instanceof bn9) {
                            b33Var.b0(-867421546);
                            switch (((bn9) gn9VarF).a.ordinal()) {
                                case 0:
                                    i11 = R.string.live_username_short;
                                    z69.b(un9.i(i11, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                                    b33Var = b33Var;
                                    b33Var.q(false);
                                    break;
                                case 1:
                                    i11 = R.string.live_username_long;
                                    z69.b(un9.i(i11, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                                    b33Var = b33Var;
                                    b33Var.q(false);
                                    break;
                                case 2:
                                    i11 = R.string.live_username_chars;
                                    z69.b(un9.i(i11, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                                    b33Var = b33Var;
                                    b33Var.q(false);
                                    break;
                                case 3:
                                    i11 = R.string.live_username_start;
                                    z69.b(un9.i(i11, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                                    b33Var = b33Var;
                                    b33Var.q(false);
                                    break;
                                case 4:
                                    i11 = R.string.live_username_dots;
                                    z69.b(un9.i(i11, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                                    b33Var = b33Var;
                                    b33Var.q(false);
                                    break;
                                case 5:
                                    i11 = R.string.live_username_end;
                                    z69.b(un9.i(i11, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                                    b33Var = b33Var;
                                    b33Var.q(false);
                                    break;
                                case 6:
                                    z69.b(un9.i(i11, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                                    b33Var = b33Var;
                                    b33Var.q(false);
                                    break;
                                default:
                                    k91.d();
                                    return;
                            }
                        } else if (gn9VarF instanceof en9) {
                            b33Var.b0(-867290664);
                            String str2 = new SimpleDateFormat("d MMM yyyy", ((Configuration) b33Var.k(ch.a)).getLocales().get(0)).format(new Date(((en9) gn9VarF).a));
                            str2.getClass();
                            z69.b(un9.j(R.string.account_username_too_soon, new Object[]{str2}, b33Var), null, k76Var.m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                            b33Var = b33Var;
                            b33Var.q(false);
                        } else {
                            if (!(gn9VarF instanceof zm9)) {
                                throw yf9.c(b33Var, 249075269, false);
                            }
                            b33Var.b0(-867133277);
                            z69.b(un9.i(((zm9) gn9VarF).a, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 131066);
                            b33Var = b33Var;
                            b33Var.q(false);
                        }
                    }
                }
                b33Var.q(true);
                List list = (List) ln9Var.d.getValue();
                if (list.isEmpty() || !((ln9Var.f() instanceof dn9) || (ln9Var.f() instanceof an9))) {
                    b33Var.b0(-903795158);
                    b33Var.q(false);
                } else {
                    fo0.C(10.0f, -904192051, b33Var, b33Var, il5Var2);
                    b33 b33Var2 = b33Var;
                    o32.a(null, new ys(f, true, new vl1((Object) (z7 ? lb0Var2 : lb0Var), (byte) 1)), new ys(f, true, new qi0((byte) 6)), null, 0, 0, rw.Y(760979032, new ds7(list, ln9Var, (byte) 10), b33Var), b33Var2, 1573248, 57);
                    b33Var = b33Var2;
                    b33Var.q(false);
                }
                b33Var.q(true);
                z3 = z7;
                ll5Var3 = ll5Var6;
                f13Var3 = f13Var5;
                ll5Var4 = il5Var2;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: on9
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c0a.d(ln9Var, ll5Var4, ll5Var3, z3, f13Var3, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        z2 = z;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        if (b33Var.S(i5 & 1, (i5 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void e(bq bqVar, rn9 rn9Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        bqVar.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(860476209);
        int i2 = (b33Var.i(bqVar) ? 4 : 2) | i;
        if ((i & 384) == 0) {
            i2 |= b33Var.i(f13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(f13Var2) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (objP == zh0Var) {
                im1 im1VarS0 = mj7.s0(b33Var);
                b33Var.k0(im1VarS0);
                obj = im1VarS0;
            }
            im1 im1Var = (im1) obj;
            ln9 ln9VarO = o(bqVar, b33Var);
            rn9 rn9Var2 = rn9.Z;
            boolean z = rn9Var == rn9Var2 && ln9VarO.d() != null;
            int i3 = rn9Var == rn9Var2 ? R.string.account_auvalys_save : R.string.account_auvalys_continue;
            int i4 = rn9Var == rn9.X ? R.string.account_auvalys_later : R.string.look_cancel;
            Object objP2 = b33Var.P();
            Object obj2 = objP2;
            if (objP2 == zh0Var) {
                kv2 kv2Var = new kv2();
                b33Var.k0(kv2Var);
                obj2 = kv2Var;
            }
            kv2 kv2Var2 = (kv2) obj2;
            Boolean boolValueOf = Boolean.valueOf(ln9VarO.e());
            boolean zG = b33Var.g(ln9VarO);
            Object objP3 = b33Var.P();
            String strH = null;
            boolean z2 = false;
            Object obj3 = objP3;
            if (zG || objP3 == zh0Var) {
                ht6 ht6Var = new ht6((Object) ln9VarO, (Object) kv2Var2, (ek1) (z2 ? 1 : 0), (byte) 24);
                b33Var.k0(ht6Var);
                obj3 = ht6Var;
            }
            mj7.W(b33Var, (v13) obj3, boolValueOf);
            boolean zG2 = b33Var.g(ln9VarO) | b33Var.i(im1Var) | ((i2 & 896) == 256);
            Object objP4 = b33Var.P();
            Object obj4 = objP4;
            if (zG2 || objP4 == zh0Var) {
                mn9 mn9Var = new mn9(ln9VarO, im1Var, f13Var);
                b33Var.k0(mn9Var);
                obj4 = mn9Var;
            }
            f13 f13Var3 = (f13) obj4;
            String strI = un9.i(z ? R.string.account_username_change : R.string.account_username_pick, b33Var);
            if (z) {
                b33Var.b0(2083012108);
                b33Var.q(false);
            } else {
                strH = um2.h(b33Var, -2011015681, R.string.account_username_line, b33Var, false);
            }
            String strI2 = un9.i(i4, b33Var);
            boolean z3 = !ln9VarO.b();
            int i5 = i2 & 7168;
            boolean z4 = i5 == 2048;
            Object objP5 = b33Var.P();
            Object obj5 = objP5;
            if (z4 || objP5 == zh0Var) {
                u50 u50Var = new u50(f13Var2, (byte) 25);
                b33Var.k0(u50Var);
                obj5 = u50Var;
            }
            f22 f22Var = new f22(strI2, false, false, z3, true, (f13) obj5, 22);
            String strI3 = un9.i(i3, b33Var);
            boolean z5 = ln9VarO.c() && !ln9VarO.b();
            boolean zG3 = b33Var.g(f13Var3);
            Object objP6 = b33Var.P();
            Object obj6 = objP6;
            if (zG3 || objP6 == zh0Var) {
                u50 u50Var2 = new u50(f13Var3, (byte) 26);
                b33Var.k0(u50Var2);
                obj6 = u50Var2;
            }
            List listZ = r55.Z(f22Var, new f22(strI3, true, false, z5, false, (f13) obj6, 36));
            boolean zG4 = (i5 == 2048) | b33Var.g(ln9VarO);
            Object objP7 = b33Var.P();
            Object obj7 = objP7;
            if (zG4 || objP7 == zh0Var) {
                nn9 nn9Var = new nn9(ln9VarO, f13Var2, (byte) 0);
                b33Var.k0(nn9Var);
                obj7 = nn9Var;
            }
            w02.c(strI, strH, listZ, (f13) obj7, null, false, rw.Y(712916401, new z38((Object) ln9VarO, (Object) kv2Var2, (Object) f13Var3, (byte) 8), b33Var), b33Var, 12582912, 112);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 10, i, bqVar, rn9Var, f13Var, f13Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int f(int i, String str) {
        String str2;
        int spanEnd;
        qd2 qd2VarJ = j();
        Integer num = null;
        if (qd2VarJ != null) {
            d6.w("Not initialized yet", qd2VarJ.c() == 1);
            d6.v("charSequence cannot be null", str);
            eq eqVar = qd2VarJ.e.b;
            eqVar.getClass();
            if (i < 0 || i >= str.length()) {
                str2 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                mh9[] mh9VarArr = (mh9[]) spanned.getSpans(i, i + 1, mh9.class);
                if (mh9VarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(mh9VarArr[0]);
                    str2 = str;
                } else {
                    str2 = str;
                    spanEnd = ((xd2) eqVar.M(str2, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new xd2(i))).Z;
                }
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            if (spanEnd != -1) {
                num = numValueOf;
            }
        } else {
            str2 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str2);
        return characterInstance.following(i);
    }

    public static final int g(int i, String str) {
        qd2 qd2VarJ = j();
        Integer num = null;
        if (qd2VarJ != null) {
            Integer numValueOf = Integer.valueOf(qd2VarJ.b(str, Math.max(0, i - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final String h(long j) {
        return String.format("%6s", Arrays.copyOf(new Object[]{j <= -999500000 ? u06.q(new StringBuilder(), (j - 500000000) / 1000000000, " s ") : j <= -999500 ? u06.q(new StringBuilder(), (j - 500000) / 1000000, " ms") : j <= 0 ? u06.q(new StringBuilder(), (j - 500) / 1000, " µs") : j < 999500 ? u06.q(new StringBuilder(), (j + 500) / 1000, " µs") : j < 999500000 ? u06.q(new StringBuilder(), (j + 500000) / 1000000, " ms") : u06.q(new StringBuilder(), (j + 500000000) / 1000000000, " s ")}, 1));
    }

    public static final qo7 i(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            qo7 qo7Var = tag instanceof qo7 ? (qo7) tag : null;
            if (qo7Var != null) {
                return qo7Var;
            }
            Object objD = lo8.d(view);
            view = objD instanceof View ? (View) objD : null;
        }
        return null;
    }

    public static final qd2 j() {
        if (!qd2.d()) {
            return null;
        }
        qd2 qd2VarA = qd2.a();
        if (qd2VarA.c() == 1) {
            return qd2VarA;
        }
        return null;
    }

    public static final hl3 k() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.TextFields", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(2.5f, 5.5f);
        w86VarD.d(2.5f, 6.33f, 3.17f, 7.0f, 4.0f, 7.0f);
        w86VarD.g(3.5f);
        w86VarD.n(10.5f);
        w86VarD.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        w86VarD.l(1.5f, -0.67f, 1.5f, -1.5f);
        w86VarD.m(7.0f);
        w86VarD.f(14.0f);
        w86VarD.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        w86VarD.k(14.83f, 4.0f, 14.0f, 4.0f);
        w86VarD.f(4.0f);
        w86VarD.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        um2.x(w86VarD, 20.0f, 9.0f, -6.0f);
        w86VarD.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        w86VarD.k(13.17f, 12.0f, 14.0f, 12.0f);
        w86VarD.g(1.5f);
        w86VarD.n(5.5f);
        w86VarD.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        w86VarD.l(1.5f, -0.67f, 1.5f, -1.5f);
        w86VarD.m(12.0f);
        w86VarD.f(20.0f);
        w86VarD.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        w86VarD.k(20.83f, 9.0f, 20.0f, 9.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static final void m(uy8 uy8Var, xy8 xy8Var, String str) {
        yy8 yy8Var = yy8.h;
        yy8.i.fine(xy8Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + uy8Var.a);
    }

    public static long n(i86 i86Var, int i, int i2) {
        i86Var.N(i);
        if (i86Var.a() < 5) {
            return -9223372036854775807L;
        }
        int iM = i86Var.m();
        if ((8388608 & iM) != 0 || ((2096896 & iM) >> 8) != i2 || (iM & 32) == 0 || i86Var.A() < 7 || i86Var.a() < 7 || (i86Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        i86Var.k(new byte[6], 0, 6);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }

    public static final ln9 o(bq bqVar, lf1 lf1Var) {
        bqVar.getClass();
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = new ln9(bqVar);
            b33Var.k0(objP);
        }
        ln9 ln9Var = (ln9) objP;
        boolean zI = b33Var.i(context);
        Object objP2 = b33Var.P();
        ek1 ek1Var = null;
        if (zI || objP2 == zh0Var) {
            objP2 = new xl9(ln9Var, context, ek1Var, (byte) 1);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, dj9.a);
        String str = (String) ln9Var.b.getValue();
        Boolean boolValueOf = Boolean.valueOf(ln9Var.e());
        Object objP3 = b33Var.P();
        if (objP3 == zh0Var) {
            objP3 = new lv(ln9Var, ek1Var, (byte) 11);
            b33Var.k0(objP3);
        }
        mj7.X(str, boolValueOf, (v13) objP3, b33Var);
        return ln9Var;
    }

    public static final Object t(qa9 qa9Var, v13 v13Var) {
        y12.j0(qa9Var, true, new p42(s38.H0(qa9Var.i0.z()).H(qa9Var.j0, qa9Var, qa9Var.h0)));
        return ur8.h(qa9Var, false, qa9Var, v13Var);
    }

    public static final Object w(long j, v13 v13Var, fk1 fk1Var) {
        if (j > 0) {
            return t(new qa9(j, fk1Var), v13Var);
        }
        throw new pa9("Timed out immediately", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object x(long j, v13 v13Var, ek1 ek1Var) {
        ra9 ra9Var;
        ad7 ad7Var;
        if (ek1Var instanceof ra9) {
            ra9Var = (ra9) ek1Var;
            int i = ra9Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ra9Var.j0 = i - Integer.MIN_VALUE;
            } else {
                ra9Var = new ra9(ek1Var);
            }
        }
        Object obj = ra9Var.i0;
        int i2 = ra9Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            if (j > 0) {
                ad7 ad7Var2 = new ad7();
                try {
                    ra9Var.h0 = ad7Var2;
                    ra9Var.j0 = 1;
                    qa9 qa9Var = new qa9(j, ra9Var);
                    ad7Var2.X = qa9Var;
                    Object objT = t(qa9Var, v13Var);
                    jm1 jm1Var = jm1.X;
                    return objT == jm1Var ? jm1Var : objT;
                } catch (pa9 e) {
                    e = e;
                    ad7Var = ad7Var2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ad7Var = ra9Var.h0;
        try {
            x32.R(obj);
            return obj;
        } catch (pa9 e2) {
            e = e2;
        }
        if (e.X != ad7Var.X) {
            throw e;
        }
        return null;
    }

    public final void l(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                for (int i2 = 1; i2 <= 512; i2 <<= 1) {
                    if ((i & i2) != 0) {
                        if (i2 == 1) {
                            s(4);
                        } else if (i2 == 2) {
                            s(2);
                        } else if (i2 == 8) {
                            ((tc7) ((tc7) obj).Y).y();
                        }
                    }
                }
                break;
            default:
                ((WindowInsetsController) obj).hide(i & (-9));
                break;
        }
    }

    public void p(boolean z) {
        byte b = this.a;
        Window window = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    v(16);
                    break;
                } else {
                    window.clearFlags(134217728);
                    window.addFlags(Integer.MIN_VALUE);
                    s(16);
                    break;
                }
            default:
                if (window == null) {
                    WindowInsetsController windowInsetsController = (WindowInsetsController) this.c;
                    if (!z) {
                        windowInsetsController.setSystemBarsAppearance(0, 16);
                        break;
                    } else {
                        windowInsetsController.setSystemBarsAppearance(16, 16);
                        break;
                    }
                } else if (!z) {
                    v(16);
                    break;
                } else {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                    break;
                }
        }
    }

    public void q(boolean z) {
        byte b = this.a;
        Window window = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    v(8192);
                    break;
                } else {
                    window.clearFlags(67108864);
                    window.addFlags(Integer.MIN_VALUE);
                    s(8192);
                    break;
                }
            default:
                if (window == null) {
                    WindowInsetsController windowInsetsController = (WindowInsetsController) this.c;
                    if (!z) {
                        windowInsetsController.setSystemBarsAppearance(0, 8);
                        break;
                    } else {
                        windowInsetsController.setSystemBarsAppearance(8, 8);
                        break;
                    }
                } else if (!z) {
                    v(8192);
                    break;
                } else {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                    break;
                }
        }
    }

    public void r() {
        byte b = this.a;
        Window window = this.b;
        switch (b) {
            case 0:
                window.getDecorView().setTag(356039078, 2);
                v(2048);
                s(4096);
                break;
            default:
                if (window == null) {
                    ((WindowInsetsController) this.c).setSystemBarsBehavior(2);
                    break;
                } else {
                    window.getDecorView().setTag(356039078, 2);
                    v(2048);
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
                    break;
                }
        }
    }

    public void s(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void u() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                for (int i = 1; i <= 512; i <<= 1) {
                    if ((1 & i) != 0) {
                        if (i == 1) {
                            v(4);
                            this.b.clearFlags(1024);
                        } else if (i == 2) {
                            v(2);
                        } else if (i == 8) {
                            ((tc7) ((tc7) obj).Y).K();
                        }
                    }
                }
                break;
            default:
                ((WindowInsetsController) obj).show(1);
                break;
        }
    }

    public final void v(int i) {
        byte b = this.a;
        Window window = this.b;
        switch (b) {
            case 0:
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
                break;
            default:
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility((~i) & decorView2.getSystemUiVisibility());
                break;
        }
    }
}
