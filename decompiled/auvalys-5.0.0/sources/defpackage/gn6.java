package defpackage;

import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gn6 implements co2 {
    public static final gn6 b = new gn6(0);
    public static final gn6 c = new gn6(1);
    public static final gn6 d = new gn6(2);
    public static final gn6 e = new gn6(3);
    public static final gn6 f = new gn6(4);
    public static final gn6 g = new gn6(5);
    public static final gn6 h = new gn6(6);
    public static final gn6 i = new gn6(7);
    public static final gn6 j = new gn6(8);
    public static final gn6 k = new gn6(9);
    public static final gn6 l = new gn6(10);
    public static final gn6 m = new gn6(11);
    public static final gn6 n = new gn6(12);
    public static final gn6 o = new gn6(13);
    public static final gn6 p = new gn6(14);
    public static final gn6 q = new gn6(15);
    public static final gn6 r = new gn6(16);
    public static final gn6 s = new gn6(17);
    public static final gn6 t = new gn6(18);
    public final /* synthetic */ byte a;

    public /* synthetic */ gn6(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.co2
    public final void a(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2;
        byte b2 = this.a;
        byte b3 = 3;
        byte b4 = 25;
        byte b5 = 26;
        ek1 ek1Var = null;
        zh0 zh0Var = kf1.a;
        byte b6 = 8;
        byte b7 = 14;
        switch (b2) {
            case 0:
                b33 b33Var3 = (b33) lf1Var;
                b33Var3.c0(-1419510867);
                int i3 = i2 | (b33Var3.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var3.g(this) ? 32 : 16);
                if (b33Var3.S(i3 & 1, (i3 & 19) != 18)) {
                    zf2 zf2Var = wp7Var.g;
                    String str = (String) wp7Var.d.get("id");
                    if (str == null) {
                        str = "SE";
                    }
                    dt1.j(zf2Var, str, wp7Var.c, wp7Var.f, wp7Var.h, wp7Var, b33Var3, ((i3 << 15) & 458752) | 262152);
                } else {
                    b33Var3.V();
                }
                zb7 zb7VarU = b33Var3.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new kl6(this, wp7Var, i2, b);
                    break;
                }
                break;
            case 1:
                b33 b33Var4 = (b33) lf1Var;
                b33Var4.c0(1533189639);
                int i4 = i2 | (b33Var4.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var4.g(this) ? 32 : 16);
                if (b33Var4.S(i4 & 1, (i4 & 19) != 18)) {
                    Context context = (Context) b33Var4.k(ch.b);
                    boolean zI = b33Var4.i(context) | ((i4 & 14) == 4 || b33Var4.i(wp7Var));
                    Object objP = b33Var4.P();
                    Object obj = objP;
                    if (zI || objP == zh0Var) {
                        lp6 lp6Var = new lp6(wp7Var, context, (ek1) null);
                        b33Var4.k0(lp6Var);
                        obj = lp6Var;
                    }
                    mj7.W(b33Var4, (v13) obj, dj9.a);
                } else {
                    b33Var4.V();
                }
                zb7 zb7VarU2 = b33Var4.u();
                if (zb7VarU2 != null) {
                    zb7VarU2.d = new kl6(this, wp7Var, i2, b3);
                    break;
                }
                break;
            case 2:
                yq yqVar = wp7Var.f;
                Map map = wp7Var.d;
                b33 b33Var5 = (b33) lf1Var;
                b33Var5.c0(-4935432);
                int i5 = i2 | (b33Var5.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var5.g(this) ? 32 : 16);
                if (b33Var5.S(i5 & 1, (i5 & 19) != 18)) {
                    Context context2 = (Context) b33Var5.k(ch.b);
                    bq bqVar = wp7Var.a;
                    String str2 = wp7Var.g.b;
                    boolean zO0 = tt3.o0(map.get("autostart"), "1");
                    String str3 = (String) map.get("result");
                    Long lQ = str3 != null ? zp8.Q(str3) : null;
                    int i6 = i5 & 14;
                    boolean z = i6 == 4 || b33Var5.i(wp7Var);
                    Object objP2 = b33Var5.P();
                    Object obj2 = objP2;
                    if (z || objP2 == zh0Var) {
                        i8 i8Var = new i8(wp7Var, (byte) 11);
                        b33Var5.k0(i8Var);
                        obj2 = i8Var;
                    }
                    f13 f13Var = (f13) obj2;
                    boolean zI2 = b33Var5.i(context2) | (i6 == 4 || b33Var5.i(wp7Var));
                    Object objP3 = b33Var5.P();
                    Object obj3 = objP3;
                    if (zI2 || objP3 == zh0Var) {
                        fb7 fb7Var = new fb7(context2, wp7Var, ek1Var, b);
                        b33Var5.k0(fb7Var);
                        obj3 = fb7Var;
                    }
                    b33Var = b33Var5;
                    ah.q(bqVar, str2, zO0, lQ, yqVar, f13Var, (v13) obj3, yqVar, wp7Var.h, b33Var, 8);
                } else {
                    b33Var = b33Var5;
                    b33Var.V();
                }
                zb7 zb7VarU3 = b33Var.u();
                if (zb7VarU3 != null) {
                    zb7VarU3.d = new kl6(this, wp7Var, i2, (byte) 16);
                    break;
                }
                break;
            case 3:
                b33 b33Var6 = (b33) lf1Var;
                b33Var6.c0(-1943474729);
                int i7 = i2 | (b33Var6.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var6.g(this) ? 32 : 16);
                if (b33Var6.S(i7 & 1, (i7 & 19) != 18)) {
                    Context context3 = (Context) b33Var6.k(ch.b);
                    bq bqVar2 = wp7Var.a;
                    yq yqVar2 = wp7Var.f;
                    int i8 = (b33Var6.i(context3) ? 1 : 0) | (((i7 & 14) == 4 || b33Var6.i(wp7Var)) ? (byte) 1 : (byte) 0);
                    Object objP4 = b33Var6.P();
                    Object obj4 = objP4;
                    if (i8 != 0 || objP4 == zh0Var) {
                        fb7 fb7Var2 = new fb7(context3, wp7Var, ek1Var, z ? (byte) 1 : (byte) 0);
                        b33Var6.k0(fb7Var2);
                        obj4 = fb7Var2;
                    }
                    b33Var2 = b33Var6;
                    ah.p(bqVar2, yqVar2, (v13) obj4, wp7Var.h, b33Var2, 8);
                } else {
                    b33Var2 = b33Var6;
                    b33Var2.V();
                }
                zb7 zb7VarU4 = b33Var2.u();
                if (zb7VarU4 != null) {
                    zb7VarU4.d = new kl6(this, wp7Var, i2, (byte) 17);
                    break;
                }
                break;
            case 4:
                b33 b33Var7 = (b33) lf1Var;
                b33Var7.c0(1096916048);
                int i9 = i2 | (b33Var7.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var7.g(this) ? 32 : 16);
                if (b33Var7.S(i9 & 1, (i9 & 19) != 18)) {
                    mi2.e(wp7Var, b33Var7, (i9 & 14) | 8);
                } else {
                    b33Var7.V();
                }
                zb7 zb7VarU5 = b33Var7.u();
                if (zb7VarU5 != null) {
                    zb7VarU5.d = new kl6(this, wp7Var, i2, b4);
                    break;
                }
                break;
            case 5:
                b33 b33Var8 = (b33) lf1Var;
                b33Var8.c0(-1971805457);
                int i10 = i2 | (b33Var8.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var8.g(this) ? 32 : 16);
                if (b33Var8.S(i10 & 1, (i10 & 19) != 18)) {
                    mi2.a(wp7Var, b33Var8, (i10 & 14) | 8);
                } else {
                    b33Var8.V();
                }
                zb7 zb7VarU6 = b33Var8.u();
                if (zb7VarU6 != null) {
                    zb7VarU6.d = new kl6(this, wp7Var, i2, b5);
                    break;
                }
                break;
            case 6:
                b33 b33Var9 = (b33) lf1Var;
                b33Var9.c0(2020962163);
                int i11 = i2 | (b33Var9.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var9.g(this) ? 32 : 16);
                if (b33Var9.S(i11 & 1, (i11 & 19) != 18)) {
                    tt3.Z(wp7Var, b33Var9, (i11 & 14) | 8);
                } else {
                    b33Var9.V();
                }
                zb7 zb7VarU7 = b33Var9.u();
                if (zb7VarU7 != null) {
                    zb7VarU7.d = new ah8(this, wp7Var, i2, b);
                    break;
                }
                break;
            case 7:
                b33 b33Var10 = (b33) lf1Var;
                b33Var10.c0(-1124823533);
                int i12 = i2 | (b33Var10.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var10.g(this) ? 32 : 16);
                if (b33Var10.S(i12 & 1, (i12 & 19) != 18)) {
                    ih8.a(wp7Var, b33Var10, (i12 & 14) | 8);
                } else {
                    b33Var10.V();
                }
                zb7 zb7VarU8 = b33Var10.u();
                if (zb7VarU8 != null) {
                    zb7VarU8.d = new ah8(this, wp7Var, i2, b);
                    break;
                }
                break;
            case 8:
                b33 b33Var11 = (b33) lf1Var;
                b33Var11.c0(1987126228);
                int i13 = i2 | (b33Var11.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var11.g(this) ? 32 : 16);
                if (b33Var11.S(i13 & 1, (i13 & 19) != 18)) {
                    r55.t(wp7Var, b33Var11, (i13 & 14) | 8);
                } else {
                    b33Var11.V();
                }
                zb7 zb7VarU9 = b33Var11.u();
                if (zb7VarU9 != null) {
                    zb7VarU9.d = new ah8(this, wp7Var, i2, b3);
                    break;
                }
                break;
            case 9:
                b33 b33Var12 = (b33) lf1Var;
                b33Var12.c0(804108693);
                int i14 = i2 | (b33Var12.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var12.g(this) ? 32 : 16);
                if (b33Var12.S(i14 & 1, (i14 & 19) != 18)) {
                    s55.n(wp7Var, b33Var12, (i14 & 14) | 8);
                } else {
                    b33Var12.V();
                }
                zb7 zb7VarU10 = b33Var12.u();
                if (zb7VarU10 != null) {
                    zb7VarU10.d = new ah8(this, wp7Var, i2, b);
                    break;
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                b33 b33Var13 = (b33) lf1Var;
                b33Var13.c0(1284494641);
                int i15 = i2 | (b33Var13.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var13.g(this) ? 32 : 16);
                if (b33Var13.S(i15 & 1, (i15 & 19) != 18)) {
                    eh9.H(wp7Var, b33Var13, (i15 & 14) | 8);
                } else {
                    b33Var13.V();
                }
                zb7 zb7VarU11 = b33Var13.u();
                if (zb7VarU11 != null) {
                    zb7VarU11.d = new ah8(this, wp7Var, i2, b6);
                    break;
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                b33 b33Var14 = (b33) lf1Var;
                b33Var14.c0(1710651434);
                int i16 = i2 | (b33Var14.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var14.g(this) ? 32 : 16);
                if (b33Var14.S(i16 & 1, (i16 & 19) != 18)) {
                    oz.L(wp7Var, b33Var14, (i16 & 14) | 8);
                } else {
                    b33Var14.V();
                }
                zb7 zb7VarU12 = b33Var14.u();
                if (zb7VarU12 != null) {
                    zb7VarU12.d = new ah8((Object) this, (Object) wp7Var, i2, (byte) 13);
                    break;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                b33 b33Var15 = (b33) lf1Var;
                b33Var15.c0(527633899);
                int i17 = i2 | (b33Var15.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var15.g(this) ? 32 : 16);
                if (b33Var15.S(i17 & 1, (i17 & 19) != 18)) {
                    rw.l(wp7Var, b33Var15, (i17 & 14) | 8);
                } else {
                    b33Var15.V();
                }
                zb7 zb7VarU13 = b33Var15.u();
                if (zb7VarU13 != null) {
                    zb7VarU13.d = new ah8(this, wp7Var, i2, b7);
                    break;
                }
                break;
            case 13:
                b33 b33Var16 = (b33) lf1Var;
                b33Var16.c0(1366964832);
                int i18 = i2 | (b33Var16.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var16.g(this) ? 32 : 16);
                if (b33Var16.S(i18 & 1, (i18 & 19) != 18)) {
                    tt3.m0(wp7Var, b33Var16, (i18 & 14) | 8);
                } else {
                    b33Var16.V();
                }
                zb7 zb7VarU14 = b33Var16.u();
                if (zb7VarU14 != null) {
                    zb7VarU14.d = new ah8(this, wp7Var, i2, b4);
                    break;
                }
                break;
            case 14:
                b33 b33Var17 = (b33) lf1Var;
                b33Var17.c0(1602643007);
                int i19 = i2 | (b33Var17.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var17.g(this) ? 32 : 16);
                if (b33Var17.S(i19 & 1, (i19 & 19) != 18)) {
                    mj7.U(wp7Var, b33Var17, (i19 & 14) | 8);
                } else {
                    b33Var17.V();
                }
                zb7 zb7VarU15 = b33Var17.u();
                if (zb7VarU15 != null) {
                    zb7VarU15.d = new ah8(this, wp7Var, i2, b5);
                    break;
                }
                break;
            case 15:
                b33 b33Var18 = (b33) lf1Var;
                b33Var18.c0(1838321182);
                int i20 = i2 | (b33Var18.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var18.g(this) ? 32 : 16);
                if (b33Var18.S(i20 & 1, (i20 & 19) != 18)) {
                    hl8.f(wp7Var, b33Var18, (i20 & 14) | 8);
                } else {
                    b33Var18.V();
                }
                zb7 zb7VarU16 = b33Var18.u();
                if (zb7VarU16 != null) {
                    zb7VarU16.d = new ah8((Object) this, (Object) wp7Var, i2, (byte) 27);
                    break;
                }
                break;
            case 16:
                b33 b33Var19 = (b33) lf1Var;
                b33Var19.c0(2073999357);
                int i21 = i2 | (b33Var19.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var19.g(this) ? 32 : 16);
                if (b33Var19.S(i21 & 1, (i21 & 19) != 18)) {
                    eh9.B(wp7Var, b33Var19, (i21 & 14) | 8);
                } else {
                    b33Var19.V();
                }
                zb7 zb7VarU17 = b33Var19.u();
                if (zb7VarU17 != null) {
                    zb7VarU17.d = new ah8((Object) this, (Object) wp7Var, i2, (byte) 28);
                    break;
                }
                break;
            case 17:
                b33 b33Var20 = (b33) lf1Var;
                b33Var20.c0(-1985289764);
                int i22 = i2 | (b33Var20.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var20.g(this) ? 32 : 16);
                if (b33Var20.S(i22 & 1, (i22 & 19) != 18)) {
                    l6a.h(wp7Var, b33Var20, (i22 & 14) | 8);
                } else {
                    b33Var20.V();
                }
                zb7 zb7VarU18 = b33Var20.u();
                if (zb7VarU18 != null) {
                    zb7VarU18.d = new ah8((Object) this, (Object) wp7Var, i2, (byte) 29);
                    break;
                }
                break;
            default:
                b33 b33Var21 = (b33) lf1Var;
                b33Var21.c0(-1749611589);
                int i23 = i2 | (b33Var21.i(wp7Var) ? (byte) 4 : (byte) 2) | (b33Var21.g(this) ? 32 : 16);
                if (b33Var21.S(i23 & 1, (i23 & 19) != 18)) {
                    kn8.b(wp7Var, b33Var21, (i23 & 14) | 8);
                } else {
                    b33Var21.V();
                }
                zb7 zb7VarU19 = b33Var21.u();
                if (zb7VarU19 != null) {
                    zb7VarU19.d = new g2a(this, wp7Var, i2);
                    break;
                }
                break;
        }
    }
}
