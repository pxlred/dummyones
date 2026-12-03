package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.util.Size;
import android.util.SizeF;
import android.view.TextureView;
import android.widget.Toast;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.core.graphics.drawable.IconCompat;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class s38 {
    public static volatile r38 a;
    public static volatile ArrayList b;
    public static final ce1 c;
    public static final ce1 d;
    public static final ce1 l;
    public static final ce1 q;
    public static hl3 w;
    public static final ce1 e = new ce1(-1171627722, false, new ke1(3));
    public static final ce1 f = new ce1(504813997, false, new ke1(4));
    public static final ce1 g = new ce1(-41990845, false, new ke1(21));
    public static final ce1 h = new ce1(-1321358548, false, new ke1(22));
    public static final ce1 i = new ce1(77371185, false, new ke1(23));
    public static final ce1 j = new ce1(-1747134931, false, new ke1(24));
    public static final ce1 k = new ce1(-208536791, false, new ke1(25));
    public static final ce1 m = new ce1(495651474, false, new ke1(27));
    public static final ce1 n = new ce1(592394923, false, new ke1(28));
    public static final ce1 o = new ce1(1420453332, false, new ke1(29));
    public static final ce1 p = new ce1(1516175339, false, new me1(0));
    public static final wl3 r = new wl3(false);
    public static final int[] s = {R.string.home_reason_sounds_like, R.string.home_reason_because, R.string.home_reason_similar, R.string.home_reason_based_on, R.string.home_reason_fans};
    public static final ca4[] t = new ca4[0];
    public static final r46 u = new r46((byte) 18);
    public static final StackTraceElement[] v = new StackTraceElement[0];

    static {
        byte b2 = 26;
        c = new ce1(1210899426, false, new je1(b2));
        byte b3 = 2;
        d = new ce1(1214326816, false, new ke1(b3));
        l = new ce1(-1955554582, false, new ke1(b2));
        q = new ce1(-1989684815, false, new ne1(b3));
    }

    public static final void A(List list, ce3 ce3Var, ny3 ny3Var, v13 v13Var, lf1 lf1Var, int i2) {
        ce3Var.getClass();
        ny3Var.getClass();
        v13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1269096881);
        int i3 = (b33Var.g(list) ? 4 : 2) | i2 | (b33Var.g(ce3Var) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var.g(ny3Var) : b33Var.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(v13Var) ? 2048 : 1024;
        }
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new ne1((byte) 23);
                b33Var.k0(objP);
            }
            y(list, (v13) objP, rw.Y(718488951, new zb3(ce3Var, ny3Var, v13Var, b2), b33Var), b33Var, (i3 & 14) | 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ac3(list, ce3Var, ny3Var, v13Var, i2, (byte) 0);
        }
    }

    public static final Object A0(long j2, vt8 vt8Var) {
        Object objZ0 = z0(c1(j2), vt8Var);
        return objZ0 == jm1.X ? objZ0 : dj9.a;
    }

    public static final void B(ta7 ta7Var, lf1 lf1Var, int i2) throws Throwable {
        ma1 ma1Var = ma1.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-860923980);
        int i3 = (i2 & 6) == 0 ? (b33Var.g(ma1Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(ta7Var) : b33Var.i(ta7Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            long jC = o97.c(D0(ta7Var.e, v87.k0)) << 32;
            Context context = (Context) b33Var.k(ch.b);
            List list = ta7Var.f.a;
            if (list.isEmpty()) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new w87(ta7Var, i2, (byte) 8);
                    return;
                }
                return;
            }
            E(un9.i(R.string.recap6_genre_kicker, b33Var), ta7Var.c, jC, 0L, b33Var, 0);
            il5 il5Var = il5.b;
            d6.j(b33Var, ma1Var.a(il5Var, 1.0f, true));
            ll5 ll5VarE = sa7.e(il5Var, 300, 0.0f, b33Var, 54, 6);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarE);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            String strW = t32.w(context, ((t33) list.get(0)).a);
            sw8 sw8Var = f87.a;
            sa7.b(strW, f87.c(0.86f, 150), jC, 150, 44, 2, null, 0, b33Var, 224256, 192);
            wl1.v(b33Var, true, il5Var, 14.0f, b33Var);
            mb0 mb0Var = t.u0;
            ll5 ll5VarE2 = sa7.e(il5Var, 480, 0.0f, b33Var, 54, 6);
            el7 el7VarA = cl7.a(rw.c, mb0Var, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarE2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            z69.b(fo0.o(((t33) list.get(0)).b, "%"), null, jC, 0L, null, 0L, null, 0L, 0, false, 1, 0, f87.c(0.94f, 64), b33Var, 0, 24576, 114682);
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            z69.b(f1(un9.i(R.string.recap6_genre_share_label, b33Var)), rr5.j0(il5Var, 0.0f, 0.0f, 0.0f, 10.0f, 7), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.b(0, 3), b33Var, 48, 0, 131064);
            b33Var = b33Var;
            b33Var.q(true);
            d6.j(b33Var, ma1Var.a(il5Var, 0.6f, true));
            if (list.size() > 1) {
                b33Var.b0(1580775261);
                List<t33> listF0 = i81.F0(list, 1);
                ArrayList arrayList = new ArrayList(j81.r0(listF0, 10));
                for (t33 t33Var : listF0) {
                    arrayList.add(new g76(t32.w(context, t33Var.a), Integer.valueOf(t33Var.b)));
                }
                X(arrayList, -1, jC, jC, jC, p81.c(jC, 0.35f), 640, b33Var, 1572912);
                b33Var = b33Var;
            } else {
                b33Var.b0(1759524494);
            }
            b33Var.q(false);
            d6.j(b33Var, l68.h(il5Var, 16.0f));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new w87(ta7Var, i2, (byte) 9);
        }
    }

    public static yb0 B0(rg2 rg2Var) {
        rp2 rp2Var;
        rg2Var.getClass();
        rp2 rp2Var2 = rg2Var.a;
        double d2 = rg2Var.c;
        double d3 = rg2Var.d;
        if (rg2Var.e) {
            double d4 = rg2Var.b;
            if (d4 > 0.0d && d4 < 24000.0d && Math.abs(d4) <= Double.MAX_VALUE && Math.abs(d2) <= Double.MAX_VALUE && (((rp2Var2 != (rp2Var = rp2.Y) && rp2Var2 != rp2.i0 && rp2Var2 != rp2.j0) || d3 > 0.0d) && (rp2Var2 != rp2Var || Math.abs(d2) >= 1.0E-9d))) {
                double d5 = (d4 * 6.283185307179586d) / 48000.0d;
                double dCos = Math.cos(d5);
                double dSin = Math.sin(d5);
                double dPow = Math.pow(10.0d, d2 / 40.0d);
                int iOrdinal = rp2Var2.ordinal();
                if (iOrdinal == 0) {
                    double d6 = dSin / (d3 * 2.0d);
                    double d7 = d6 * dPow;
                    double d8 = (-2.0d) * dCos;
                    double d9 = d6 / dPow;
                    return O0(1.0d + d7, d8, 1.0d - d7, 1.0d + d9, d8, 1.0d - d9);
                }
                if (iOrdinal != 1 && iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        double d10 = dSin / (d3 * 2.0d);
                        double d11 = 1.0d - dCos;
                        double d12 = d11 / 2.0d;
                        return O0(d12, d11, d12, 1.0d + d10, (-2.0d) * dCos, 1.0d - d10);
                    }
                    if (iOrdinal != 4) {
                        k91.d();
                        return null;
                    }
                    double d13 = dSin / (d3 * 2.0d);
                    double d14 = 1.0d + dCos;
                    double d15 = d14 / 2.0d;
                    return O0(d15, -d14, d15, 1.0d + d13, (-2.0d) * dCos, 1.0d - d13);
                }
                double dSqrt = Math.sqrt(dPow) * 2.0d * Math.sqrt(2.0d) * (dSin / 2.0d);
                if (rp2Var2 == rp2.Z) {
                    double d16 = dPow + 1.0d;
                    double d17 = dPow - 1.0d;
                    double d18 = d17 * dCos;
                    double d19 = d16 - d18;
                    double d20 = dCos * d16;
                    double d21 = d16 + d18;
                    return O0((d19 + dSqrt) * dPow, (d17 - d20) * 2.0d * dPow, (d19 - dSqrt) * dPow, d21 + dSqrt, (d17 + d20) * (-2.0d), d21 - dSqrt);
                }
                double d22 = dPow + 1.0d;
                double d23 = dPow - 1.0d;
                double d24 = d23 * dCos;
                double d25 = d22 + d24;
                double d26 = dCos * d22;
                double d27 = d22 - d24;
                return O0((d25 + dSqrt) * dPow, (d23 + d26) * (-2.0d) * dPow, (d25 - dSqrt) * dPow, d27 + dSqrt, (d23 - d26) * 2.0d, d27 - dSqrt);
            }
        }
        return null;
    }

    public static final void C(String str, boolean z, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1862193939);
        int i3 = (b33Var.g(str) ? 4 : 2) | i2 | (b33Var.h(z) ? 32 : 16);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5.b, 44.0f), z ? hk7.a : te3.e), x0(b33Var), oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            e(str, l68.c, b33Var, (i3 & 14) | 48);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ub3(str, z, i2, b2);
        }
    }

    public static boolean C0(String str, String str2) {
        char c2;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) == str2.charAt(i2) || ((c2 = (char) ((r3 | ' ') - 97)) < 26 && c2 == ((char) ((r4 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void D(ta7 ta7Var, lf1 lf1Var, int i2) throws Throwable {
        int i3;
        b33 b33Var;
        char c2;
        Context context;
        int i4;
        boolean z;
        b33 b33Var2;
        ma1 ma1Var = ma1.b;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-427926464);
        if ((i2 & 6) == 0) {
            i3 = i2 | (b33Var3.g(ma1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var3.g(ta7Var) : b33Var3.i(ta7Var) ? 32 : 16;
        }
        if (b33Var3.S(i3 & 1, (i3 & 19) != 18)) {
            o97 o97Var = ta7Var.e;
            l87 l87Var = ta7Var.b;
            int iD0 = D0(o97Var, v87.l0);
            long jC = o97.c(iD0) << 32;
            Context context2 = (Context) b33Var3.k(ch.b);
            boolean zG = b33Var3.g(l87Var);
            Object objP = b33Var3.P();
            if (!zG) {
                Object obj = objP;
                if (objP == kf1.a) {
                    l87Var.getClass();
                    long[] jArr = new long[4];
                    int i5 = 0;
                    while (i5 < 24) {
                        int iR0 = kz7.r0(i5);
                        jArr[iR0] = jArr[iR0] + ((i5 < 0 || i5 >= 24) ? 0L : l87Var.e[i5]);
                        i5++;
                    }
                    int[] iArrU = d6.U(jArr);
                    b33Var3.k0(iArrU);
                    obj = iArrU;
                }
                int[] iArr = (int[]) obj;
                E(un9.i(R.string.recap_when, b33Var3), ta7Var.c, jC, 0L, b33Var3, 0);
                il5 il5Var = il5.b;
                d6.j(b33Var3, ma1Var.a(il5Var, 1.0f, true));
                ll5 ll5VarE = sa7.e(il5Var, 280, 0.0f, b33Var3, 54, 6);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode = Long.hashCode(b33Var3.U);
                sb6 sb6VarM = b33Var3.m();
                ll5 ll5VarB = bi1.B(b33Var3, ll5VarE);
                ff1.l.getClass();
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(p74.W0);
                } else {
                    b33Var3.n0();
                }
                nl8.B(b33Var3, t.O0, b85VarC);
                nl8.B(b33Var3, t.N0, sb6VarM);
                nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var3);
                nl8.B(b33Var3, t.M0, ll5VarB);
                int i6 = l87Var.f;
                int i7 = l87Var.f;
                int iR02 = kz7.r0(i6);
                context2.getClass();
                if (iR02 == 0) {
                    c2 = 2;
                    context = context2;
                    i4 = R.string.recap_part_0;
                } else if (iR02 != 1) {
                    c2 = 2;
                    if (iR02 != 2) {
                        context = context2;
                        i4 = R.string.recap_part_3;
                    } else {
                        context = context2;
                        i4 = R.string.recap_part_2;
                    }
                } else {
                    c2 = 2;
                    context = context2;
                    i4 = R.string.recap_part_1;
                }
                String string = context.getString(i4);
                string.getClass();
                sw8 sw8Var = f87.a;
                Context context3 = context;
                sa7.b(string, f87.c(0.86f, 130), jC, 130, 44, 1, null, 0, b33Var3, 224256, 192);
                wl1.v(b33Var3, true, il5Var, 10.0f, b33Var3);
                String strJ = un9.j(R.string.recap_most_at, new Object[]{w02.i0(i7, context3)}, b33Var3);
                ax2 ax2Var = ax2.l0;
                ax2Var.getClass();
                z69.b(strJ, sa7.e(il5Var, 400, 0.0f, b33Var3, 54, 6), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(18), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 24.84f), null, 16646105), b33Var3, 0, 0, 131064);
                b33 b33Var4 = b33Var3;
                d6.j(b33Var4, ma1Var.a(il5Var, 0.6f, true));
                ps3 ps3Var = new ps3(0, 3, 1);
                ArrayList arrayList = new ArrayList();
                Iterator it = ps3Var.iterator();
                while (true) {
                    os3 os3Var = (os3) it;
                    if (!os3Var.Z) {
                        break;
                    }
                    Object next = os3Var.next();
                    if (iArr[((Number) next).intValue()] > 0) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.size() >= 2) {
                    b33Var4.b0(1079555878);
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        int iIntValue = ((Number) obj2).intValue();
                        String string2 = context3.getString(iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? R.string.recap_part_3 : R.string.recap_part_2 : R.string.recap_part_1 : R.string.recap_part_0);
                        string2.getClass();
                        arrayList2.add(new g76(string2, Integer.valueOf(iArr[iIntValue])));
                    }
                    z = false;
                    X(arrayList2, arrayList.indexOf(Integer.valueOf(kz7.r0(i7))), jC, o97Var.a(iD0, 0) << 32, jC, p81.c(jC, 0.2f), 540, b33Var4, 1572864);
                    b33Var2 = b33Var4;
                } else {
                    z = false;
                    b33Var4.b0(-893346622);
                    b33Var2 = b33Var4;
                }
                b33Var2.q(z);
                d6.j(b33Var2, l68.h(il5Var, 16.0f));
                b33Var = b33Var2;
            }
        } else {
            b33Var3.V();
            b33Var = b33Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w87(ta7Var, i2, (byte) 5);
        }
    }

    public static final int D0(o97 o97Var, v87 v87Var) {
        o97Var.getClass();
        v87Var.getClass();
        switch (v87Var.ordinal()) {
            case 0:
            case 4:
            case 9:
                return o97Var.b(0);
            case 1:
            case 8:
                return o97Var.b(2);
            case 2:
            case 5:
            case DictionaryEntry.BASE_FORM /* 10 */:
                return -15856112;
            case 3:
            case 7:
                return -1;
            case 6:
            case DictionaryEntry.READING /* 11 */:
                return o97Var.b(1);
            default:
                k91.d();
                return 0;
        }
    }

    public static final void E(String str, String str2, long j2, long j3, lf1 lf1Var, int i2) {
        long j4;
        int i3;
        long jC;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-544528113);
        int i4 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.f(j2) ? 256 : 128) | 1024;
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                i3 = i4 & (-7169);
                jC = p81.c(j2, 0.35f);
            } else {
                b33Var.V();
                i3 = i4 & (-7169);
                jC = j3;
            }
            b33Var.r();
            il5 il5Var = il5.b;
            ll5 ll5VarE = sa7.e(l68.f(il5Var, 1.0f), 120, 6.0f, b33Var, 438, 4);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarE);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            String strF1 = f1(str);
            sw8 sw8Var = f87.a;
            int i5 = i3 & 896;
            z69.b(strF1, new e84(1.0f, true), j2, 0L, null, 0L, null, 0L, 0, false, 2, 0, f87.b(0, 3), b33Var, i5, 24576, 114680);
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            z69.b(f1(str2), null, j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, f87.b(0, 3), b33Var, i5, 24576, 114682);
            b33Var = b33Var;
            wl1.v(b33Var, true, il5Var, 10.0f, b33Var);
            j4 = jC;
            V(j4, null, b33Var, 0);
        } else {
            b33Var.V();
            j4 = j3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new k01(i2, j2, j4, str, str2);
        }
    }

    public static final void F(f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-678235240);
        byte b2 = 2;
        int i3 = (b33Var2.i(f13Var) ? 4 : 2) | i2;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarY = eh9.Y(t32.B(l68.m(il5Var, 40.0f), aq5Var, b33Var2, 54, 2), aq5Var, null, false, null, new zi7(0), f13Var, 12);
            b85 b85VarC = de0.c(t.o0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarY);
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
            hl3 hl3Var = tq1.f;
            e86 e86Var = di3.a;
            b33Var = b33Var2;
            fi3.a(wl1.f(hl3Var, "more"), un9.i(R.string.spec_more_options, b33Var2), l68.m(il5Var, 20.0f), ((k76) b33Var2.k(i89.a)).f, b33Var, 384, 0);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i2, b2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05f8  */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void G(final th6 th6Var, final yj5 yj5Var, final ll5 ll5Var, final float f2, final f13 f13Var, final fc5 fc5Var, final pj8 pj8Var, lf1 lf1Var, final int i2) {
        th6 th6Var2;
        b33 b33Var;
        zb7 zb7VarU;
        v13 v13Var;
        pj8 pj8Var2;
        boolean z;
        boolean z2;
        boolean z3;
        long jC;
        ll5 ll5Var2;
        c86 c86Var;
        xj5 xj5Var;
        boolean z4;
        long j2;
        bq bqVar;
        long j3;
        k76 k76Var;
        int i3;
        xj5 xj5Var2;
        um umVar;
        aq5 aq5Var;
        boolean z5;
        th6 th6Var3;
        um umVar2;
        ll5 ll5Var3;
        il5 il5Var;
        b33 b33Var2;
        ll5 ll5Var4;
        fk7 fk7Var;
        boolean z6;
        um umVar3;
        ll5 ll5VarJ;
        boolean z7;
        xj5 xj5Var3;
        boolean z8;
        mp2 mp2Var;
        ll5 ll5VarD;
        int i4;
        c86 c86Var2;
        long j4;
        il5 il5Var2;
        boolean z9;
        long j5;
        boolean zH;
        Object objP;
        b33 b33Var3;
        um umVar4;
        ne1 ne1Var;
        il5 il5Var3;
        int i5;
        mp2 mp2Var2;
        ll5 ll5Var5;
        ne1 ne1Var2;
        ?? r12;
        um umVar5;
        boolean zI;
        Object objP2;
        boolean z10;
        Object objP3;
        byte b2;
        um umVar6;
        boolean zI2;
        Object objP4;
        k76 k76Var2;
        long jC2;
        bq bqVar2;
        final boolean zM;
        Object objP5;
        boolean zI3;
        Object objP6;
        Object objP7;
        boolean z11;
        Object objP8;
        th6Var.getClass();
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(-1255507072);
        int i6 = i2 | (b33Var4.i(th6Var) ? 4 : 2) | (b33Var4.g(yj5Var) ? 32 : 16) | (b33Var4.g(ll5Var) ? 256 : 128) | (b33Var4.d(f2) ? 2048 : 1024) | (b33Var4.i(f13Var) ? 16384 : 8192) | (b33Var4.i(fc5Var) ? 131072 : 65536);
        if (b33Var4.S(i6 & 1, (i6 & 599187) != 599186)) {
            b33Var4.X();
            if ((i2 & 1) != 0 && !b33Var4.B()) {
                b33Var4.V();
            }
            b33Var4.r();
            if (fc5Var == null) {
                zb7VarU = b33Var4.u();
                if (zb7VarU != null) {
                    final byte b3 = 1;
                    v13Var = new v13(th6Var, yj5Var, ll5Var, f2, f13Var, fc5Var, pj8Var, i2, b3) { // from class: dk5
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ th6 Y;
                        public final /* synthetic */ yj5 Z;
                        public final /* synthetic */ ll5 h0;
                        public final /* synthetic */ float i0;
                        public final /* synthetic */ f13 j0;
                        public final /* synthetic */ fc5 k0;
                        public final /* synthetic */ pj8 l0;

                        {
                            this.X = b3;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b4 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(1572873);
                                    s38.G(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(1572873);
                                    s38.G(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            bq bqVarD = y76.D((Context) b33Var4.k(ch.b));
            aj0 aj0Var = bqVarD.e;
            pj8 pj8VarV1 = aj0Var.v1(cz4.o, b33Var4, 0);
            pj8 pj8VarV12 = aj0Var.v1(cz4.v, b33Var4, 0);
            k76 k76Var3 = (k76) b33Var4.k(i89.a);
            rb2 rb2Var = i89.c;
            boolean z12 = ((ez4) b33Var4.k(rb2Var)).a;
            boolean z13 = ((ez4) b33Var4.k(rb2Var)).b;
            Object objP9 = b33Var4.P();
            zh0 zh0Var = kf1.a;
            if (objP9 == zh0Var) {
                objP9 = mj7.s0(b33Var4);
                b33Var4.k0(objP9);
            }
            im1 im1Var = (im1) objP9;
            if (b33Var4.k(jg1.o) == y64.Y) {
                pj8Var2 = pj8VarV12;
                z = true;
            } else {
                pj8Var2 = pj8VarV12;
                z = false;
            }
            xj5 xj5Var4 = (xj5) pj8VarV1.getValue();
            xj5 xj5Var5 = xj5.h0;
            xj5 xj5Var6 = xj5.Z;
            xj5 xj5Var7 = (xj5Var4 != xj5Var6 || Build.VERSION.SDK_INT >= 31) ? (xj5) pj8VarV1.getValue() : xj5Var5;
            xj5 xj5Var8 = xj5.i0;
            final boolean z14 = xj5Var7 == xj5Var5 || xj5Var7 == xj5Var6 || xj5Var7 == xj5Var8;
            long j6 = z14 ? -4294967296L : k76Var3.e;
            if (z14) {
                z2 = z13;
                z3 = z12;
                jC = p81.c(-4294967296L, 0.3f);
            } else {
                z2 = z13;
                z3 = z12;
                jC = k76Var3.d;
            }
            long j7 = z14 ? -4294967296L : k76Var3.h;
            Object objP10 = b33Var4.P();
            if (objP10 == zh0Var) {
                objP10 = rr5.a(0.0f);
                b33Var4.k0(objP10);
            }
            um umVar7 = (um) objP10;
            Object objP11 = b33Var4.P();
            final long j8 = j6;
            if (objP11 == zh0Var) {
                objP11 = rr5.a(1.0f);
                b33Var4.k0(objP11);
            }
            um umVar8 = (um) objP11;
            Object objP12 = b33Var4.P();
            if (objP12 == zh0Var) {
                objP12 = fo0.h(b33Var4);
            }
            aq5 aq5Var2 = (aq5) objP12;
            long j9 = j7;
            zq5 zq5VarT = n62.T(yj5Var, b33Var4);
            Boolean bool = (Boolean) th6Var.s.getValue();
            final boolean zBooleanValue = bool.booleanValue();
            Boolean bool2 = (Boolean) th6Var.t.getValue();
            bool2.getClass();
            zq5 zq5VarT2 = n62.T(bool, b33Var4);
            zq5 zq5VarT3 = n62.T(bool2, b33Var4);
            Boolean bool3 = (Boolean) pj8Var2.getValue();
            bool3.getClass();
            zq5 zq5VarT4 = n62.T(bool3, b33Var4);
            xj5 xj5Var9 = xj5Var7;
            zq5 zq5VarT5 = n62.T(Boolean.valueOf(z2), b33Var4);
            fk7 fk7VarB = hk7.b(z3 ? f2 : 16.0f);
            int i7 = i6 & 14;
            int i8 = 8 | i7;
            ri9 ri9VarX = o32.X(th6Var, b33Var4);
            int i9 = i6 >> 12;
            c86 c86VarN = m52.N(th6Var, pj8Var, b33Var4, i7 | 440, 0);
            boolean zI4 = b33Var4.i(im1Var) | b33Var4.i(umVar8) | b33Var4.g(zq5VarT5) | b33Var4.g(zq5VarT) | b33Var4.h(z) | b33Var4.g(zq5VarT3) | b33Var4.g(zq5VarT2) | b33Var4.g(zq5VarT4) | b33Var4.i(umVar7) | (i7 == 4 || b33Var4.i(th6Var));
            Object objP13 = b33Var4.P();
            if (zI4 || objP13 == zh0Var) {
                ll5Var2 = ll5Var;
                c86Var = c86VarN;
                xj5Var = xj5Var8;
                z4 = z3;
                j2 = jC;
                bqVar = bqVarD;
                j3 = j9;
                k76Var = k76Var3;
                i3 = i7;
                xj5Var2 = xj5Var9;
                umVar = umVar7;
                objP13 = new kk5(aq5Var2, im1Var, z, th6Var, umVar8, zq5VarT5, zq5VarT, zq5VarT3, zq5VarT2, zq5VarT4, umVar);
                aq5Var = aq5Var2;
                z5 = z;
                th6Var3 = th6Var;
                umVar2 = umVar8;
                b33Var4.k0(objP13);
            } else {
                ll5Var2 = ll5Var;
                th6Var3 = th6Var;
                umVar2 = umVar8;
                c86Var = c86VarN;
                umVar = umVar7;
                xj5Var = xj5Var8;
                z4 = z3;
                j2 = jC;
                bqVar = bqVarD;
                j3 = j9;
                aq5Var = aq5Var2;
                k76Var = k76Var3;
                z5 = z;
                i3 = i7;
                xj5Var2 = xj5Var9;
            }
            il5 il5Var4 = il5.b;
            ll5 ll5VarB = xt8.b(il5Var4, dj9.a, (PointerInputEventHandler) objP13);
            boolean zI5 = b33Var4.i(umVar2);
            Object objP14 = b33Var4.P();
            if (zI5 || objP14 == zh0Var) {
                objP14 = new cc1(umVar2, (byte) 4);
                b33Var4.k0(objP14);
            }
            ll5 ll5VarC = yd5.C(ll5Var2, (h13) objP14);
            if (xj5Var2 == xj5.X) {
                b33Var4.b0(343724060);
                ll5Var4 = ll5VarC;
                ll5Var3 = ll5VarB;
                il5Var = il5Var4;
                ll5VarJ = w43.c(il5Var, fk7VarB, m43.Y, null, b33Var4, 390, 124);
                fk7Var = fk7VarB;
                b33Var2 = b33Var4;
                b33Var2.q(false);
            } else {
                ll5Var3 = ll5VarB;
                il5Var = il5Var4;
                b33Var2 = b33Var4;
                ll5Var4 = ll5VarC;
                fk7Var = fk7VarB;
                if (xj5Var2 != xj5.Y) {
                    if (xj5Var2 == xj5Var) {
                        b33Var2.b0(343731028);
                        b33Var2.q(false);
                        z6 = z5;
                        umVar3 = umVar;
                        ll5VarJ = bi1.j(bi1.h(rr5.B(il5Var, fk7Var), -72057594037927936L, oz.z), 1.0f, p81.c(-4294967296L, 0.12f), fk7Var);
                    } else {
                        z6 = z5;
                        umVar3 = umVar;
                        b33Var2.b0(343733576);
                        b33Var2.q(false);
                        ll5VarJ = il5Var;
                    }
                    ll5 ll5VarC2 = bp3.a(rr5.B(ll5Var4.c(ll5VarJ), fk7Var), aq5Var, li7.a(false, 0.0f, 0L, null, 255)).c(ll5Var3);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarC2);
                    ff1.l.getClass();
                    b33Var2.e0();
                    z7 = b33Var2.T;
                    do3 do3Var = p74.W0;
                    if (z7) {
                        b33Var2.n0();
                    } else {
                        b33Var2.l(do3Var);
                    }
                    ne1 ne1Var3 = t.O0;
                    nl8.B(b33Var2, ne1Var3, b85VarC);
                    ne1 ne1Var4 = t.N0;
                    nl8.B(b33Var2, ne1Var4, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var5 = t.P0;
                    nl8.B(b33Var2, ne1Var5, numValueOf);
                    nl8.y(b33Var2);
                    ne1 ne1Var6 = t.M0;
                    nl8.B(b33Var2, ne1Var6, ll5VarB2);
                    if (xj5Var2 == xj5Var5) {
                        xj5Var3 = xj5Var6;
                        if (xj5Var2 != xj5Var3) {
                            b33Var2.b0(1683723420);
                            z8 = false;
                            b33Var2.q(false);
                        }
                        mp2Var = l68.c;
                        ll5VarD = yd5.D(mp2Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
                        i4 = i3;
                        boolean z15 = (i4 == 4 || b33Var2.i(th6Var3)) ? true : z8;
                        c86Var2 = c86Var;
                        j4 = j2;
                        boolean zG = z15 | b33Var2.g(c86Var2) | b33Var2.f(j4);
                        il5Var2 = il5Var;
                        z9 = z6;
                        j5 = j3;
                        zH = zG | b33Var2.h(z9) | b33Var2.f(j5);
                        objP = b33Var2.P();
                        if (!zH || objP == zh0Var) {
                            b33Var3 = b33Var2;
                            umVar4 = umVar2;
                            ne1Var = ne1Var6;
                            il5Var3 = il5Var2;
                            i5 = i4;
                            mp2Var2 = mp2Var;
                            ll5Var5 = ll5VarD;
                            ne1Var2 = ne1Var5;
                            r12 = 0;
                            objP = new ek5(th6Var3, c86Var2, j4, z9, j5);
                            b33Var3.k0(objP);
                        } else {
                            b33Var3 = b33Var2;
                            umVar4 = umVar2;
                            ne1Var2 = ne1Var5;
                            ne1Var = ne1Var6;
                            il5Var3 = il5Var2;
                            i5 = i4;
                            mp2Var2 = mp2Var;
                            r12 = 0;
                            ll5Var5 = ll5VarD;
                        }
                        de0.a(y06.M(ll5Var5, (h13) objP), b33Var3, r12);
                        umVar5 = umVar3;
                        zI = b33Var3.i(umVar5);
                        objP2 = b33Var3.P();
                        if (!zI || objP2 == zh0Var) {
                            objP2 = new cc1(umVar5, (byte) 5);
                            b33Var3.k0(objP2);
                        }
                        ll5 ll5VarJ0 = rr5.j0(yd5.C(mp2Var2, (h13) objP2), 16.0f, 0.0f, 8.0f, 0.0f, 10);
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
                        int iHashCode2 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM2 = b33Var3.m();
                        ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarJ0);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.n0();
                        } else {
                            b33Var3.l(do3Var);
                        }
                        nl8.B(b33Var3, ne1Var3, el7VarA);
                        nl8.B(b33Var3, ne1Var4, sb6VarM2);
                        fo0.t(iHashCode2, b33Var3, ne1Var2, b33Var3);
                        nl8.B(b33Var3, ne1Var, ll5VarB3);
                        il5 il5Var5 = il5Var3;
                        ll5 ll5VarM = l68.m(il5Var5, 44.0f);
                        z10 = (i6 & 57344) != 16384 ? true : r12;
                        objP3 = b33Var3.P();
                        b2 = 12;
                        if (!z10 || objP3 == zh0Var) {
                            objP3 = new m60(f13Var, b2);
                            b33Var3.k0(objP3);
                        }
                        ll5 ll5VarC3 = yd5.C(ll5VarM, (h13) objP3);
                        umVar6 = umVar4;
                        zI2 = b33Var3.i(umVar6) | b33Var3.i(umVar5) | ((i6 & 112) != 32 ? true : r12);
                        objP4 = b33Var3.P();
                        if (!zI2 || objP4 == zh0Var) {
                            objP4 = new ox3((Object) umVar6, (Object) umVar5, (Object) yj5Var, (byte) 13);
                            b33Var3.k0(objP4);
                        }
                        ll5 ll5VarF0 = dt1.f0(ll5VarC3, (h13) objP4);
                        if (z14) {
                            k76Var2 = k76Var;
                            jC2 = k76Var2.d;
                        } else {
                            jC2 = p81.c(-4294967296L, 0.3f);
                            k76Var2 = k76Var;
                        }
                        final k76 k76Var4 = k76Var2;
                        b33 b33Var5 = b33Var3;
                        th6Var2 = th6Var;
                        rw.k(fc5Var, ll5VarF0, null, null, null, false, jC2, b33Var5, (i6 >> 15) & 14);
                        b33Var = b33Var5;
                        d6.j(b33Var, l68.o(il5Var5, 12.0f));
                        H(fc5Var, j8, ri9VarX == null, b33Var, 24582 | (i9 & 112));
                        d6.j(b33Var, l68.o(il5Var5, 8.0f));
                        bqVar2 = bqVar;
                        zM = m52.M(bqVar2, fc5Var, b33Var);
                        objP5 = b33Var.P();
                        if (objP5 == zh0Var) {
                            objP5 = fo0.h(b33Var);
                        }
                        aq5 aq5Var3 = (aq5) objP5;
                        zI3 = b33Var.i(bqVar2) | b33Var.i(fc5Var) | b33Var.h(zM);
                        objP6 = b33Var.P();
                        if (!zI3 || objP6 == zh0Var) {
                            objP6 = new m03(bqVar2, fc5Var, zM, (byte) 2);
                            b33Var.k0(objP6);
                        }
                        ah.f((f13) objP6, k02.F(l68.m(il5Var5, 44.0f), aq5Var3, b33Var, 54), false, null, aq5Var3, null, rw.Y(-1982642936, new v13() { // from class: fk5
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                String str;
                                lf1 lf1Var2 = (lf1) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                b33 b33Var6 = (b33) lf1Var2;
                                if (b33Var6.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    boolean z16 = zM;
                                    if (z16) {
                                        e86 e86Var = di3.a;
                                        str = "heart_filled";
                                    } else {
                                        e86 e86Var2 = di3.a;
                                        str = "heart";
                                    }
                                    fi3.a(wl1.f(null, str), un9.i(R.string.look_like, b33Var6), l68.m(il5.b, 22.0f), z16 ? z14 ? -4294967296L : k76Var4.h : j8, b33Var6, 384, 0);
                                } else {
                                    b33Var6.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var), b33Var, 1597440, 44);
                        Q(th6Var2, z4, b33Var, i8);
                        objP7 = b33Var.P();
                        if (objP7 == zh0Var) {
                            objP7 = fo0.h(b33Var);
                        }
                        aq5 aq5Var4 = (aq5) objP7;
                        ll5 ll5VarF = k02.F(l68.m(il5Var5, 44.0f), aq5Var4, b33Var, 54);
                        z11 = i5 != 4 || b33Var.i(th6Var2);
                        objP8 = b33Var.P();
                        if (!z11 || objP8 == zh0Var) {
                            objP8 = new gr(th6Var2, b2);
                            b33Var.k0(objP8);
                        }
                        ah.f((f13) objP8, ll5VarF, zBooleanValue, null, aq5Var4, null, rw.Y(1922992191, new v13() { // from class: zj5
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                lf1 lf1Var2 = (lf1) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                b33 b33Var6 = (b33) lf1Var2;
                                if (b33Var6.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    e86 e86Var = di3.a;
                                    fi3.a(di3.b() == gi3.Y ? (hl3) n46.a.getValue() : wl1.f(tq1.i, "next"), un9.i(R.string.look_next, b33Var6), l68.m(il5.b, 26.0f), p81.c(j8, zBooleanValue ? 1.0f : 0.38f), b33Var6, 384, 0);
                                } else {
                                    b33Var6.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var), b33Var, 1597440, 40);
                        b33Var.q(true);
                        b33Var.q(true);
                    } else {
                        xj5Var3 = xj5Var6;
                    }
                    b33Var2.b0(1683635969);
                    q(fc5Var, xj5Var2 != xj5Var3, b33Var2, (i6 >> 15) & 14);
                    z8 = false;
                    b33Var2.q(false);
                    mp2Var = l68.c;
                    ll5VarD = yd5.D(mp2Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
                    i4 = i3;
                    if (i4 == 4) {
                        c86Var2 = c86Var;
                        j4 = j2;
                        boolean zG2 = z15 | b33Var2.g(c86Var2) | b33Var2.f(j4);
                        il5Var2 = il5Var;
                        z9 = z6;
                        j5 = j3;
                        zH = zG2 | b33Var2.h(z9) | b33Var2.f(j5);
                        objP = b33Var2.P();
                        if (zH) {
                            b33Var3 = b33Var2;
                            umVar4 = umVar2;
                            ne1Var = ne1Var6;
                            il5Var3 = il5Var2;
                            i5 = i4;
                            mp2Var2 = mp2Var;
                            ll5Var5 = ll5VarD;
                            ne1Var2 = ne1Var5;
                            r12 = 0;
                            objP = new ek5(th6Var3, c86Var2, j4, z9, j5);
                            b33Var3.k0(objP);
                            de0.a(y06.M(ll5Var5, (h13) objP), b33Var3, r12);
                            umVar5 = umVar3;
                            zI = b33Var3.i(umVar5);
                            objP2 = b33Var3.P();
                            if (!zI) {
                                objP2 = new cc1(umVar5, (byte) 5);
                                b33Var3.k0(objP2);
                                ll5 ll5VarJ02 = rr5.j0(yd5.C(mp2Var2, (h13) objP2), 16.0f, 0.0f, 8.0f, 0.0f, 10);
                                el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var3, 48);
                                int iHashCode22 = Long.hashCode(b33Var3.U);
                                sb6 sb6VarM22 = b33Var3.m();
                                ll5 ll5VarB32 = bi1.B(b33Var3, ll5VarJ02);
                                b33Var3.e0();
                                if (b33Var3.T) {
                                }
                                nl8.B(b33Var3, ne1Var3, el7VarA2);
                                nl8.B(b33Var3, ne1Var4, sb6VarM22);
                                fo0.t(iHashCode22, b33Var3, ne1Var2, b33Var3);
                                nl8.B(b33Var3, ne1Var, ll5VarB32);
                                il5 il5Var52 = il5Var3;
                                ll5 ll5VarM2 = l68.m(il5Var52, 44.0f);
                                if ((i6 & 57344) != 16384) {
                                }
                                objP3 = b33Var3.P();
                                b2 = 12;
                                if (!z10) {
                                    objP3 = new m60(f13Var, b2);
                                    b33Var3.k0(objP3);
                                    ll5 ll5VarC32 = yd5.C(ll5VarM2, (h13) objP3);
                                    umVar6 = umVar4;
                                    zI2 = b33Var3.i(umVar6) | b33Var3.i(umVar5) | ((i6 & 112) != 32 ? true : r12);
                                    objP4 = b33Var3.P();
                                    if (!zI2) {
                                        objP4 = new ox3((Object) umVar6, (Object) umVar5, (Object) yj5Var, (byte) 13);
                                        b33Var3.k0(objP4);
                                        ll5 ll5VarF02 = dt1.f0(ll5VarC32, (h13) objP4);
                                        if (z14) {
                                        }
                                        final k76 k76Var42 = k76Var2;
                                        b33 b33Var52 = b33Var3;
                                        th6Var2 = th6Var;
                                        rw.k(fc5Var, ll5VarF02, null, null, null, false, jC2, b33Var52, (i6 >> 15) & 14);
                                        b33Var = b33Var52;
                                        d6.j(b33Var, l68.o(il5Var52, 12.0f));
                                        H(fc5Var, j8, ri9VarX == null, b33Var, 24582 | (i9 & 112));
                                        d6.j(b33Var, l68.o(il5Var52, 8.0f));
                                        bqVar2 = bqVar;
                                        zM = m52.M(bqVar2, fc5Var, b33Var);
                                        objP5 = b33Var.P();
                                        if (objP5 == zh0Var) {
                                        }
                                        aq5 aq5Var32 = (aq5) objP5;
                                        zI3 = b33Var.i(bqVar2) | b33Var.i(fc5Var) | b33Var.h(zM);
                                        objP6 = b33Var.P();
                                        if (!zI3) {
                                            objP6 = new m03(bqVar2, fc5Var, zM, (byte) 2);
                                            b33Var.k0(objP6);
                                            ah.f((f13) objP6, k02.F(l68.m(il5Var52, 44.0f), aq5Var32, b33Var, 54), false, null, aq5Var32, null, rw.Y(-1982642936, new v13() { // from class: fk5
                                                @Override // defpackage.v13
                                                public final Object l(Object obj, Object obj2) {
                                                    String str;
                                                    lf1 lf1Var2 = (lf1) obj;
                                                    int iIntValue = ((Integer) obj2).intValue();
                                                    b33 b33Var6 = (b33) lf1Var2;
                                                    if (b33Var6.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                        boolean z16 = zM;
                                                        if (z16) {
                                                            e86 e86Var = di3.a;
                                                            str = "heart_filled";
                                                        } else {
                                                            e86 e86Var2 = di3.a;
                                                            str = "heart";
                                                        }
                                                        fi3.a(wl1.f(null, str), un9.i(R.string.look_like, b33Var6), l68.m(il5.b, 22.0f), z16 ? z14 ? -4294967296L : k76Var42.h : j8, b33Var6, 384, 0);
                                                    } else {
                                                        b33Var6.V();
                                                    }
                                                    return dj9.a;
                                                }
                                            }, b33Var), b33Var, 1597440, 44);
                                            Q(th6Var2, z4, b33Var, i8);
                                            objP7 = b33Var.P();
                                            if (objP7 == zh0Var) {
                                            }
                                            aq5 aq5Var42 = (aq5) objP7;
                                            ll5 ll5VarF2 = k02.F(l68.m(il5Var52, 44.0f), aq5Var42, b33Var, 54);
                                            if (i5 != 4) {
                                                objP8 = b33Var.P();
                                                if (!z11) {
                                                    objP8 = new gr(th6Var2, b2);
                                                    b33Var.k0(objP8);
                                                    ah.f((f13) objP8, ll5VarF2, zBooleanValue, null, aq5Var42, null, rw.Y(1922992191, new v13() { // from class: zj5
                                                        @Override // defpackage.v13
                                                        public final Object l(Object obj, Object obj2) {
                                                            lf1 lf1Var2 = (lf1) obj;
                                                            int iIntValue = ((Integer) obj2).intValue();
                                                            b33 b33Var6 = (b33) lf1Var2;
                                                            if (b33Var6.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                                e86 e86Var = di3.a;
                                                                fi3.a(di3.b() == gi3.Y ? (hl3) n46.a.getValue() : wl1.f(tq1.i, "next"), un9.i(R.string.look_next, b33Var6), l68.m(il5.b, 26.0f), p81.c(j8, zBooleanValue ? 1.0f : 0.38f), b33Var6, 384, 0);
                                                            } else {
                                                                b33Var6.V();
                                                            }
                                                            return dj9.a;
                                                        }
                                                    }, b33Var), b33Var, 1597440, 40);
                                                    b33Var.q(true);
                                                    b33Var.q(true);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    zb7VarU.d = v13Var;
                }
                b33Var2.b0(343727208);
                b33Var2.q(false);
                ll5VarJ = il5Var;
            }
            z6 = z5;
            umVar3 = umVar;
            ll5 ll5VarC22 = bp3.a(rr5.B(ll5Var4.c(ll5VarJ), fk7Var), aq5Var, li7.a(false, 0.0f, 0L, null, 255)).c(ll5Var3);
            b85 b85VarC2 = de0.c(t.j0, false);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB22 = bi1.B(b33Var2, ll5VarC22);
            ff1.l.getClass();
            b33Var2.e0();
            z7 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z7) {
            }
            ne1 ne1Var32 = t.O0;
            nl8.B(b33Var2, ne1Var32, b85VarC2);
            ne1 ne1Var42 = t.N0;
            nl8.B(b33Var2, ne1Var42, sb6VarM3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            ne1 ne1Var52 = t.P0;
            nl8.B(b33Var2, ne1Var52, numValueOf2);
            nl8.y(b33Var2);
            ne1 ne1Var62 = t.M0;
            nl8.B(b33Var2, ne1Var62, ll5VarB22);
            if (xj5Var2 == xj5Var5) {
            }
            b33Var2.b0(1683635969);
            q(fc5Var, xj5Var2 != xj5Var3, b33Var2, (i6 >> 15) & 14);
            z8 = false;
            b33Var2.q(false);
            mp2Var = l68.c;
            ll5VarD = yd5.D(mp2Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
            i4 = i3;
            if (i4 == 4) {
            }
            zb7VarU.d = v13Var;
        }
        th6Var2 = th6Var;
        b33Var = b33Var4;
        b33Var.V();
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b4 = 0;
            final th6 th6Var4 = th6Var2;
            v13Var = new v13(th6Var4, yj5Var, ll5Var, f2, f13Var, fc5Var, pj8Var, i2, b4) { // from class: dk5
                public final /* synthetic */ byte X;
                public final /* synthetic */ th6 Y;
                public final /* synthetic */ yj5 Z;
                public final /* synthetic */ ll5 h0;
                public final /* synthetic */ float i0;
                public final /* synthetic */ f13 j0;
                public final /* synthetic */ fc5 k0;
                public final /* synthetic */ pj8 l0;

                {
                    this.X = b4;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b42 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b42) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT0 = o42.t0(1572873);
                            s38.G(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT02 = o42.t0(1572873);
                            s38.G(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final hl3 G0() {
        hl3 hl3Var = w;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Crop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(17.0f, 15.0f);
        w86Var.g(2.0f);
        w86Var.h(19.0f, 7.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var.h(9.0f, 5.0f);
        w86Var.n(2.0f);
        w86Var.g(7.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.n(7.0f);
        w86Var.c();
        w86Var.j(8.0f, 17.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.h(7.0f, 2.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(3.0f);
        w86Var.h(2.0f, 5.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(3.0f);
        w86Var.n(10.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(10.0f);
        w86Var.n(3.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(-3.0f);
        w86Var.g(3.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.h(8.0f, 17.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        w = hl3VarD;
        return hl3VarD;
    }

    public static final void H(fc5 fc5Var, long j2, boolean z, lf1 lf1Var, int i2) {
        int i3;
        boolean z2;
        k76 k76Var;
        fc5 fc5Var2 = fc5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-361989975);
        int i4 = i2 & 6;
        gl7 gl7Var = gl7.a;
        if (i4 == 0) {
            i3 = (b33Var.g(gl7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(fc5Var2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.f(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.h(true) ? 16384 : 8192;
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarA = gl7Var.a(il5Var, 1.0f, true);
            ka1 ka1VarA = ia1.a(rw.g, t.v0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarA);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarJ = st3.j(22);
            String strC = m52.C(fc5Var2);
            rb2 rb2Var = i89.b;
            int i5 = i3;
            z69.b(strC, ll5VarJ, j2, 0L, null, 0L, null, 0L, 1, false, 1, 0, b89.a(((dh9) b33Var.k(rb2Var)).g, 0L, hk8.h(16), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var, i3 & 896, 24960, 110584);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            sg0.q(rr5.j0(il5Var, 0.0f, 0.0f, 6.0f, 0.0f, 11), null, b33Var, 6, 2);
            fc5Var2 = fc5Var;
            Bundle bundle = fc5Var2.d.J;
            if (bundle == null) {
                z2 = true;
            } else if (bundle.getBoolean("explicit")) {
                b33Var.b0(-1186020085);
                ll5 ll5VarJ0 = rr5.j0(l68.m(il5Var, 18.0f), 0.0f, 0.0f, 2.0f, 0.0f, 11);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarJ0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC);
                nl8.B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB3);
                e86 e86Var = di3.a;
                k76Var = k76Var2;
                z2 = true;
                fi3.a(wl1.g("explicit", "explicit"), null, l68.m(il5Var, 16.0f), k76Var.f, b33Var, 432, 0);
                b33Var.q(true);
                b33Var.q(false);
                z69.b(m52.r(fc5Var2), ll5VarJ, k76Var.f, 0L, null, 0L, null, 0L, 1, false, 1, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 24960, 110584);
                b33Var.q(z2);
                mj7.I(z, null, qf2.c(null, 0.0f, 3), qf2.d(null, 0.0f, 3), null, rw.Y(1034382107, new vm3(k76Var, (byte) 2), b33Var), b33Var, 1600518 | ((i5 >> 6) & 112));
                b33Var = b33Var;
                b33Var.q(z2);
            } else {
                z2 = true;
            }
            k76Var = k76Var2;
            b33Var.b0(-1185797133);
            b33Var.q(false);
            z69.b(m52.r(fc5Var2), ll5VarJ, k76Var.f, 0L, null, 0L, null, 0L, 1, false, 1, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 24960, 110584);
            b33Var.q(z2);
            mj7.I(z, null, qf2.c(null, 0.0f, 3), qf2.d(null, 0.0f, 3), null, rw.Y(1034382107, new vm3(k76Var, (byte) 2), b33Var), b33Var, 1600518 | ((i5 >> 6) & 112));
            b33Var = b33Var;
            b33Var.q(z2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bk5(i2, j2, fc5Var2, z);
        }
    }

    public static final zz1 H0(zl1 zl1Var) {
        xl1 xl1VarK0 = zl1Var.k0(t.U0);
        zz1 zz1Var = xl1VarK0 instanceof zz1 ? (zz1) xl1VarK0 : null;
        return zz1Var == null ? yv1.a : zz1Var;
    }

    public static final void I(ta7 ta7Var, lf1 lf1Var, int i2) throws Resources.NotFoundException {
        int i3;
        l87 l87Var;
        boolean z;
        ma1 ma1Var = ma1.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-374991472);
        if ((i2 & 6) == 0) {
            i3 = i2 | (b33Var.g(ma1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(ta7Var) : b33Var.i(ta7Var) ? 32 : 16;
        }
        int i4 = i3;
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            o97 o97Var = ta7Var.e;
            l87 l87Var2 = ta7Var.b;
            j67 j67Var = ta7Var.a;
            long jC = o97.c(D0(o97Var, v87.Y)) << 32;
            rb2 rb2Var = ch.b;
            Context context = (Context) b33Var.k(rb2Var);
            E(un9.i(R.string.you_story_played_for, b33Var), ta7Var.c, jC, 0L, b33Var, 0);
            il5 il5Var = il5.b;
            d6.j(b33Var, ma1Var.a(il5Var, 1.0f, true));
            d(j67Var.d / 60000, jC, 240, sa7.e(l68.f(il5Var, 1.0f), 300, 0.0f, b33Var, 438, 4), 340, null, b33Var, 24960);
            String strF1 = f1(un9.i(R.string.you_story_minutes, b33Var));
            sw8 sw8Var = f87.a;
            z69.b(strF1, sa7.e(il5Var, 880, 6.0f, b33Var, 438, 4), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.a(0.2f, 18), b33Var, 0, 0, 131064);
            d6.j(b33Var, l68.h(il5Var, 22.0f));
            V(p81.c(jC, 0.35f), null, b33Var, 0);
            d6.j(b33Var, l68.h(il5Var, 14.0f));
            n87 n87Var = n87.c;
            int i5 = ((i4 >> 3) & 14) | 8;
            Resources resources = ((Context) b33Var.k(rb2Var)).getResources();
            boolean z2 = (((i5 & 14) ^ 6) > 4 && b33Var.g(ta7Var)) || (i5 & 6) == 4;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (z2 || objP == obj) {
                jk4 jk4VarI = r55.I();
                int i6 = j67Var.e;
                String quantityString = resources.getQuantityString(R.plurals.you_n_songs, i6, Integer.valueOf(i6));
                quantityString.getClass();
                jk4VarI.add(quantityString);
                int i7 = j67Var.f;
                String quantityString2 = resources.getQuantityString(R.plurals.you_n_artists, i7, Integer.valueOf(i7));
                quantityString2.getClass();
                jk4VarI.add(quantityString2);
                l87Var = l87Var2;
                int i8 = l87Var.h;
                if (i8 >= 2) {
                    String quantityString3 = resources.getQuantityString(R.plurals.recap_streak_days, i8, Integer.valueOf(i8));
                    quantityString3.getClass();
                    jk4VarI.add(quantityString3);
                }
                objP = r55.A(jk4VarI);
                b33Var.k0(objP);
            } else {
                l87Var = l87Var2;
            }
            sa7.d((List) objP, s57.r(16, ax2.l0), jC, sa7.e(l68.f(il5Var, 1.0f), 1080, 0.0f, b33Var, 54, 6), b33Var, 0, 16);
            b33Var = b33Var;
            boolean zG = b33Var.g(l87Var);
            Object objP2 = b33Var.P();
            if (zG || objP2 == obj) {
                objP2 = w02.u0(context, l87Var);
                b33Var.k0(objP2);
            }
            String str = (String) objP2;
            if (str.length() > 0) {
                b33Var.b0(-160102517);
                z = false;
                z69.b(str, sa7.e(rr5.j0(il5Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 1160, 0.0f, b33Var, 54, 6), p81.c(jC, 0.85f), 0L, null, 0L, null, 0L, 0, false, 0, 0, s57.r(15, ax2.j0), b33Var, 0, 0, 131064);
                b33Var = b33Var;
            } else {
                z = false;
                b33Var.b0(-159972782);
            }
            b33Var.q(z);
            d6.j(b33Var, ma1Var.a(il5Var, 0.5f, true));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w87(ta7Var, i2, (byte) 4);
        }
    }

    public static int I0(int i2, int i3, boolean z) {
        int i4 = z ? ((i3 - i2) + 360) % 360 : (i3 + i2) % 360;
        if (o32.P(2, "CameraOrientationUtil")) {
            StringBuilder sbU = u06.u("getRelativeImageRotation: destRotationDegrees=", i2, ", sourceRotationDegrees=", i3, ", isOppositeFacing=");
            sbU.append(z);
            sbU.append(", result=");
            sbU.append(i4);
            o32.z("CameraOrientationUtil", sbU.toString());
        }
        return i4;
    }

    public static final void J(List list, ce3 ce3Var, h13 h13Var, lf1 lf1Var, int i2) {
        ys ysVar;
        ce3Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-755225825);
        int i3 = (b33Var.g(list) ? 4 : 2) | i2 | (b33Var.g(ce3Var) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(h13Var) ? 256 : 128;
        }
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            int iMin = Math.min(3, list.size());
            if (iMin < 1) {
                iMin = 1;
            }
            boolean zE = ((i3 & 14) == 4) | b33Var.e(iMin);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zE || objP == zh0Var) {
                objP = i81.C0(list, iMin);
                b33Var.k0(objP);
            }
            List list2 = (List) objP;
            wb4 wb4VarA = yb4.a(0, 3, b33Var);
            fk7 fk7Var = te3.a;
            fk7 fk7Var2 = ((ez4) b33Var.k(i89.c)).a ? te3.a : te3.b;
            float f2 = ((iMin - 1) * 10.0f) + (iMin * 52.0f) + 0.0f;
            t88 t88VarE0 = s22.e0(wb4VarA, b33Var);
            z46 z46VarI = rr5.i(20.0f, 2);
            ys ysVar2 = new ys(12.0f, true, new qi0((byte) 6));
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            boolean zI = b33Var.i(list2) | ((i3 & 112) == 32) | b33Var.d(f2) | b33Var.g(fk7Var2) | ((i3 & 896) == 256);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                ysVar = ysVar2;
                xb3 xb3Var = new xb3((Object) list2, (Object) ce3Var, f2, (Object) fk7Var2, (Object) h13Var, (byte) 0);
                b33Var.k0(xb3Var);
                objP2 = xb3Var;
            } else {
                ysVar = ysVar2;
            }
            e32.c(ll5VarF, wb4VarA, z46VarI, ysVar, null, t88VarE0, false, null, (h13) objP2, b33Var, 24966, 424);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yb3(list, ce3Var, h13Var, i2, (byte) 0);
        }
    }

    public static r38 J0(Context context) {
        if (a == null) {
            try {
                a = (r38) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, s38.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
            } catch (Exception unused) {
            }
            if (a == null) {
                a = new r38();
            }
        }
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void K(ta7 ta7Var, lf1 lf1Var, int i2) throws Throwable {
        b33 b33Var;
        ma1 ma1Var = ma1.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1886968412);
        int i3 = (i2 & 6) == 0 ? i2 | (b33Var2.g(ma1Var) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var2.g(ta7Var) : b33Var2.i(ta7Var) ? 32 : 16;
        }
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            o97 o97Var = ta7Var.e;
            l87 l87Var = ta7Var.b;
            int iD0 = D0(o97Var, v87.n0);
            long jC = o97.c(iD0) << 32;
            Context context = (Context) b33Var2.k(ch.b);
            int iB = v62.B(l87Var.b(), 0, 2);
            boolean zG = b33Var2.g(l87Var);
            Object objP = b33Var2.P();
            if (!zG) {
                Object obj = objP;
                if (objP == kf1.a) {
                    int[] iArr = new int[3];
                    int i4 = 0;
                    for (int i5 = 3; i4 < i5; i5 = 3) {
                        long[] jArr = l87Var.j;
                        iArr[i4] = jArr == null ? 0 : d6.U(jArr)[i4];
                        i4++;
                    }
                    b33Var2.k0(iArr);
                    obj = iArr;
                }
                int[] iArr2 = (int[]) obj;
                E(un9.i(R.string.recap_mood, b33Var2), ta7Var.c, jC, 0L, b33Var2, 0);
                il5 il5Var = il5.b;
                d6.j(b33Var2, ma1Var.a(il5Var, 1.0f, true));
                ll5 ll5VarE = sa7.e(il5Var, 280, 0.0f, b33Var2, 54, 6);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, ll5VarE);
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
                context.getClass();
                String string = context.getString(iB != 0 ? iB != 1 ? R.string.recap_mood_2 : R.string.recap_mood_1 : R.string.recap_mood_0);
                string.getClass();
                sw8 sw8Var = f87.a;
                Context context2 = context;
                sa7.b(string, f87.c(0.88f, 110), jC, 110, 40, 2, null, 0, b33Var2, 224256, 192);
                wl1.v(b33Var2, true, il5Var, 10.0f, b33Var2);
                String strJ = un9.j(R.string.recap_mood_share, new Object[]{Integer.valueOf(iArr2[iB])}, b33Var2);
                ax2 ax2Var = ax2.l0;
                ax2Var.getClass();
                z69.b(strJ, sa7.e(il5Var, 400, 0.0f, b33Var2, 54, 6), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(18), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 24.84f), null, 16646105), b33Var2, 0, 0, 131064);
                d6.j(b33Var2, ma1Var.a(il5Var, 0.6f, true));
                ps3 ps3Var = new ps3(0, 2, 1);
                ArrayList arrayList = new ArrayList(j81.r0(ps3Var, 10));
                Iterator it = ps3Var.iterator();
                while (true) {
                    os3 os3Var = (os3) it;
                    if (!os3Var.Z) {
                        break;
                    }
                    int iNextInt = os3Var.nextInt();
                    Context context3 = context2;
                    String string2 = context3.getString(iNextInt != 0 ? iNextInt != 1 ? R.string.recap_mood_2 : R.string.recap_mood_1 : R.string.recap_mood_0);
                    string2.getClass();
                    arrayList.add(new g76(string2, Integer.valueOf(iArr2[iNextInt])));
                    context2 = context3;
                }
                X(arrayList, iB, jC, o97Var.a(iD0, 1) << 32, p81.c(jC, 0.6f), p81.c(jC, 0.3f), 540, b33Var2, 1572864);
                b33 b33Var3 = b33Var2;
                d6.j(b33Var3, l68.h(il5Var, 16.0f));
                b33Var = b33Var3;
            }
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w87(ta7Var, i2, (byte) 3);
        }
    }

    public static final boolean K0(lw7 lw7Var) {
        vw7 vw7Var = tw7.s;
        tq5 tq5Var = lw7Var.X;
        Object objG = tq5Var.g(vw7Var);
        if (objG == null) {
            objG = null;
        }
        if (tt3.o0(objG, t.R0)) {
            return false;
        }
        return tq5Var.b(kw7.g) || tq5Var.b(kw7.h);
    }

    public static final void L(String str, p08 p08Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(313663672);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(p08Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            ll5 ll5VarB = rr5.B(v0(l68.h(l68.f(il5.b, 1.0f), 52.0f), 0.97f, null, f13Var, b33Var, ((i3 << 3) & 7168) | 54, 2), p08Var);
            rb2 rb2Var = i89.a;
            ll5 ll5VarH0 = rr5.h0(bi1.h(ll5VarB, ((k76) b33Var.k(rb2Var)).c, oz.z), 16.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.m0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB2);
            z69.b(str, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).k, b33Var, i3 & 14, 24960, 110586);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 17, i2, (Object) str, (Object) p08Var, (Object) f13Var);
        }
    }

    public static boolean L0(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }

    public static final void M(ta7 ta7Var, lj3 lj3Var, boolean z, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        do3 do3Var;
        byte b2;
        ne1 ne1Var;
        do3 do3Var2;
        ne1 ne1Var2;
        ne1 ne1Var3;
        float f2;
        float f3;
        float f4;
        b33 b33Var;
        zh0 zh0Var;
        boolean z2;
        boolean z3;
        float f5;
        b33 b33Var2;
        byte b3;
        bf3 bf3Var = oz.z;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1108444542);
        if ((i2 & 48) == 0) {
            i3 = i2 | (b33Var3.i(ta7Var) ? 32 : 16);
        } else {
            i3 = i2;
        }
        int i4 = i3 | (b33Var3.g(lj3Var) ? 256 : 128) | (b33Var3.h(z) ? 2048 : 1024) | (b33Var3.i(f13Var) ? 16384 : 8192);
        if (b33Var3.S(i4 & 1, (i4 & 9363) != 9362)) {
            long jC = o97.c(D0(ta7Var.e, v87.p0)) << 32;
            il5 il5Var = il5.b;
            ll5 ll5VarE = sa7.e(il5Var, 180, 0.0f, b33Var3, 54, 6);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarE);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z4 = b33Var3.T;
            do3 do3Var3 = p74.W0;
            if (z4) {
                b33Var3.l(do3Var3);
            } else {
                b33Var3.n0();
            }
            ne1 ne1Var4 = t.O0;
            nl8.B(b33Var3, ne1Var4, b85VarC);
            ne1 ne1Var5 = t.N0;
            nl8.B(b33Var3, ne1Var5, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var6 = t.P0;
            nl8.B(b33Var3, ne1Var6, numValueOf);
            nl8.y(b33Var3);
            ne1 ne1Var7 = t.M0;
            nl8.B(b33Var3, ne1Var7, ll5VarB);
            String strI = un9.i(R.string.you_story_outro_title, b33Var3);
            sw8 sw8Var = f87.a;
            sa7.b(strI, f87.c(0.94f, 56), jC, 56, 30, 2, null, 0, b33Var3, 224256, 192);
            wl1.v(b33Var3, true, il5Var, 18.0f, b33Var3);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            ll5 ll5VarF = l68.f(new e84(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f);
            nb0 nb0Var = t.n0;
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarF);
            b33Var3.e0();
            if (b33Var3.T) {
                do3Var = do3Var3;
                b33Var3.l(do3Var);
            } else {
                do3Var = do3Var3;
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var4, b85VarC2);
            nl8.B(b33Var3, ne1Var5, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var6, b33Var3);
            nl8.B(b33Var3, ne1Var7, ll5VarB2);
            fk7 fk7VarB = hk7.b(10.0f);
            ll5 ll5VarX = oz.X(l68.c(il5Var, 1.0f), 0.5625f, true);
            zh0 zh0Var2 = kf1.a;
            if (lj3Var != null) {
                b33Var3.b0(976432240);
                ll5VarX.getClass();
                boolean zF = sa7.f(b33Var3);
                Object objP = b33Var3.P();
                if (objP == zh0Var2) {
                    objP = rr5.a(zF ? 0.0f : 1.0f);
                    b33Var3.k0(objP);
                }
                um umVar = (um) objP;
                boolean zH = b33Var3.h(zF) | b33Var3.i(umVar);
                Object objP2 = b33Var3.P();
                if (zH || objP2 == zh0Var2) {
                    do3Var2 = do3Var;
                    objP2 = new r37((byte) 1, umVar, null, zF);
                    b33Var3.k0(objP2);
                } else {
                    do3Var2 = do3Var;
                }
                mj7.W(b33Var3, (v13) objP2, dj9.a);
                float fD0 = ((r02) b33Var3.k(jg1.i)).D0(10.0f);
                boolean zI = b33Var3.i(umVar) | b33Var3.d(fD0);
                Object objP3 = b33Var3.P();
                if (zI || objP3 == zh0Var2) {
                    b3 = 5;
                    objP3 = new ex4(umVar, fD0, b3);
                    b33Var3.k0(objP3);
                } else {
                    b3 = 5;
                }
                ll5 ll5VarC = yd5.C(ll5VarX, (h13) objP3);
                boolean zI2 = b33Var3.i(umVar);
                Object objP4 = b33Var3.P();
                if (zI2 || objP4 == zh0Var2) {
                    objP4 = new cc1(umVar, (byte) 15);
                    b33Var3.k0(objP4);
                }
                z3 = false;
                o32.d(lj3Var, rr5.B(y06.M(ll5VarC, (h13) objP4), fk7VarB), null, b33Var3, ((i4 >> 6) & 14) | 48, 248);
                b33Var3.q(false);
                ne1Var2 = ne1Var5;
                ne1Var = ne1Var7;
                ne1Var3 = ne1Var6;
                b2 = b3;
                z2 = true;
                f2 = 1.0f;
                f3 = 18.0f;
                b33Var = b33Var3;
                f4 = 10.0f;
                zh0Var = zh0Var2;
            } else {
                b2 = 5;
                do3 do3Var4 = do3Var;
                ne1Var = ne1Var7;
                b33Var3.b0(976522946);
                ll5 ll5VarH = bi1.h(rr5.B(ll5VarX, fk7VarB), p81.c(jC, 0.12f), bf3Var);
                b85 b85VarC3 = de0.c(nb0Var, false);
                int iHashCode3 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM3 = b33Var3.m();
                ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarH);
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(do3Var4);
                } else {
                    b33Var3.n0();
                }
                nl8.B(b33Var3, ne1Var4, b85VarC3);
                nl8.B(b33Var3, ne1Var5, sb6VarM3);
                fo0.t(iHashCode3, b33Var3, ne1Var6, b33Var3);
                nl8.B(b33Var3, ne1Var, ll5VarB3);
                do3Var2 = do3Var4;
                ne1Var2 = ne1Var5;
                ne1Var3 = ne1Var6;
                f2 = 1.0f;
                f3 = 18.0f;
                f4 = 10.0f;
                b33Var = b33Var3;
                zh0Var = zh0Var2;
                r55.b(null, 28.0f, jC, b33Var, 48, 1);
                z2 = true;
                b33Var.q(true);
                z3 = false;
                b33Var.q(false);
            }
            b33Var.q(z2);
            d6.j(b33Var, l68.h(il5Var, f3));
            Object objP5 = b33Var.P();
            if (objP5 == zh0Var) {
                objP5 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP5;
            ne1 ne1Var8 = ne1Var2;
            ne1 ne1Var9 = ne1Var3;
            ne1 ne1Var10 = ne1Var;
            boolean z5 = z2;
            b33 b33Var4 = b33Var;
            float f6 = f4;
            boolean z6 = z3;
            byte b4 = b2;
            do3 do3Var5 = do3Var2;
            ll5 ll5VarY = eh9.Y(bi1.h(rr5.B(t32.Q(sa7.e(l68.h(l68.f(il5Var, f2), 56.0f), 420, 0.0f, b33Var4, 54, 6), aq5Var, 0.97f, b33Var4, 432), hk7.a(50)), -68101482481713152L, bf3Var), aq5Var, li7.a(false, 0.0f, -4294967296L, null, 251), false, null, null, f13Var, 28);
            el7 el7VarA = cl7.a(rw.g, t.t0, b33Var4, 54);
            int iHashCode4 = Long.hashCode(b33Var4.U);
            sb6 sb6VarM4 = b33Var4.m();
            ll5 ll5VarB4 = bi1.B(b33Var4, ll5VarY);
            b33Var4.e0();
            if (b33Var4.T) {
                b33Var4.l(do3Var5);
            } else {
                b33Var4.n0();
            }
            nl8.B(b33Var4, ne1Var4, el7VarA);
            nl8.B(b33Var4, ne1Var8, sb6VarM4);
            fo0.t(iHashCode4, b33Var4, ne1Var9, b33Var4);
            nl8.B(b33Var4, ne1Var10, ll5VarB4);
            if (z) {
                b33Var4.b0(398251119);
                f5 = f6;
                b33Var2 = b33Var4;
                r55.b(null, 20.0f, -4294967296L, b33Var2, 48, 1);
            } else {
                f5 = f6;
                b33Var4.b0(-539069612);
                hl3 hl3Var = y4a.a;
                fi3.a(di3.a("share", new rx9(b4)), null, l68.m(il5Var, 20.0f), -4294967296L, b33Var4, 432, 0);
                b33Var2 = b33Var4;
            }
            b33Var2.q(z6);
            String strN = fo0.n(f5, R.string.you_share_recap, b33Var2, b33Var2, il5Var);
            ax2 ax2Var = ax2.m0;
            ax2Var.getClass();
            b33 b33Var5 = b33Var2;
            z69.b(strN, null, -4294967296L, 0L, null, 0L, null, 0L, 0, false, 1, 0, new b89(0L, hk8.h(17), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 23.46f), null, 16646105), b33Var5, 0, 24576, 114682);
            b33Var3 = b33Var5;
            b33Var3.q(z5);
        } else {
            b33Var3.V();
        }
        zb7 zb7VarU = b33Var3.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t01(ta7Var, lj3Var, z, f13Var, i2);
        }
    }

    public static int M0(int i2, int i3, int i4) {
        return (i2 & (~i4)) | (i3 & i4);
    }

    public static final void N(int i2, f13 f13Var, lf1 lf1Var, int i3) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1854677285);
        int i4 = (b33Var.e(i2) ? 4 : 2) | i3 | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            long j2 = ((k76) b33Var.k(i89.a)).e;
            il5 il5Var = il5.b;
            ll5 ll5VarH = l68.h(rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13), 14.0f);
            el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            int iIntValue = ((Number) f13Var.a()).intValue();
            b33Var.b0(218230944);
            int i5 = 0;
            while (i5 < i2) {
                de0.a(bi1.h(rr5.B(l68.m(rr5.h0(il5Var, 4.0f, 0.0f, 2), 6.0f), hk7.a), i5 == iIntValue ? j2 : p81.c(j2, 0.22f), oz.z), b33Var, 0);
                i5++;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l12(i2, f13Var, i3);
        }
    }

    public static int N0(int i2) {
        return (i2 + 1) * (i2 < 32 ? 4 : 2);
    }

    public static final void O(String str, boolean z, boolean z2, boolean z3, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        String str2;
        f13 f13Var2;
        long jC;
        long j2;
        boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-202534894);
        int i4 = i2 & 6;
        gl7 gl7Var = gl7.a;
        if (i4 == 0) {
            i3 = (b33Var.g(gl7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i3 |= b33Var.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            f13Var2 = f13Var;
            i3 |= b33Var.i(f13Var2) ? 131072 : 65536;
        } else {
            f13Var2 = f13Var;
        }
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            if (z2) {
                jC = -4294967296L;
                if (!z) {
                    jC = p81.c(-4294967296L, 0.72f);
                }
            } else {
                jC = z ? k76Var.e : k76Var.f;
            }
            il5 il5Var = il5.b;
            ll5 ll5VarY = eh9.Y(l68.c(gl7Var.a(il5Var, 1.0f, true), 1.0f), aq5Var, null, false, null, null, f13Var2, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            int i5 = i3;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            de0.a(bp3.a(rr5.B(l68.h(l68.f(il5Var, 1.0f), 30.0f), hk7.a(50)), aq5Var, li7.a(false, 0.0f, 0L, null, 255)), b33Var, 0);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            if (z3) {
                b33Var.b0(730750702);
                z4 = true;
                dz6.a(l68.m(il5Var, 11.0f), jC, 1.5f, 0, 0.0f, b33Var, 390, 56);
                j2 = jC;
                d6.j(b33Var, l68.o(il5Var, 5.0f));
                b33Var.q(false);
            } else {
                j2 = jC;
                z4 = true;
                b33Var.b0(730915994);
                b33Var.q(false);
            }
            z69.b(str2, null, j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).l, 0L, hk8.h(13), z ? ax2.k0 : ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, (i5 >> 3) & 14, 24576, 114682);
            b33Var = b33Var;
            b33Var.q(z4);
            b33Var.q(z4);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uz2(str, z, z2, z3, f13Var, i2);
        }
    }

    public static yb0 O0(double d2, double d3, double d4, double d5, double d6, double d7) {
        if (Math.abs(d5) > Double.MAX_VALUE || Math.abs(d5) < 1.0E-12d) {
            return null;
        }
        double d8 = d2 / d5;
        double d9 = d3 / d5;
        double d10 = d4 / d5;
        double d11 = d6 / d5;
        double d12 = d7 / d5;
        yb0 yb0Var = new yb0(d8, d9, d10, d11, d12);
        List listZ = r55.Z(Double.valueOf(d8), Double.valueOf(d9), Double.valueOf(d10), Double.valueOf(d11), Double.valueOf(d12));
        if (!listZ.isEmpty()) {
            Iterator it = listZ.iterator();
            while (it.hasNext()) {
                if (Math.abs(((Number) it.next()).doubleValue()) > Double.MAX_VALUE) {
                    return null;
                }
            }
        }
        return yb0Var;
    }

    public static final void P(f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        f13 f13Var2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1928984482);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (b33Var2.i(f13Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(t32.Q(l68.m(il5Var, 34.0f), aq5Var, 0.9f, b33Var2, 438), hk7.a);
            rb2 rb2Var = i89.a;
            ll5 ll5VarY = eh9.Y(bi1.h(ll5VarB, ((k76) b33Var2.k(rb2Var)).c, oz.z), aq5Var, null, false, null, new zi7(0), f13Var, 12);
            f13Var2 = f13Var;
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarY);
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
            nl8.B(b33Var2, t.M0, ll5VarB2);
            hl3 hl3Var = tq1.g;
            e86 e86Var = di3.a;
            b33Var = b33Var2;
            fi3.a(wl1.f(hl3Var, "play"), un9.i(R.string.spec_play_all, b33Var2), l68.m(rr5.j0(il5Var, 2.0f, 0.0f, 0.0f, 0.0f, 14), 16.0f), ((k76) b33Var2.k(rb2Var)).e, b33Var, 384, 0);
            b33Var.q(true);
        } else {
            f13Var2 = f13Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l12(f13Var2, i2, b2);
        }
    }

    public static gp4 P0(yp4 yp4Var) {
        String strP;
        String string;
        gp4 gp4Var = yp4Var.f;
        mt4 mt4VarA = null;
        if (gp4Var == null || (strP = op8.p(gp4Var.a)) == null) {
            return null;
        }
        int iB = v62.B(gp4Var.d, 0, 999);
        mt4 mt4Var = gp4Var.e;
        if (mt4Var != null) {
            String str = mt4Var.d;
            if (str == null || (string = rp8.D0(str).toString()) == null || !zp8.N(string, "https://", false) || string.length() > 500) {
                string = null;
            }
            mt4VarA = mt4.a(mt4Var, string, null, 55);
        }
        String str2 = gp4Var.b;
        cp4 cp4Var = gp4Var.c;
        str2.getClass();
        cp4Var.getClass();
        return new gp4(strP, str2, cp4Var, iB, mt4VarA);
    }

    public static final void Q(th6 th6Var, boolean z, lf1 lf1Var, int i2) {
        int i3;
        hl3 hl3VarF;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(614685390);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.h(z) ? 32 : 16;
        }
        byte b2 = 0;
        boolean z2 = true;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            th6Var.getClass();
            if (th6Var.i.h() == 4) {
                e86 e86Var = di3.a;
                if (di3.b() != gi3.Z || (hl3VarF = n62.x("replay")) == null) {
                    hl3VarF = tq1.s;
                }
            } else if (th6Var.e()) {
                hl3 hl3Var = tq1.h;
                e86 e86Var2 = di3.a;
                hl3VarF = wl1.f(hl3Var, "pause");
            } else {
                hl3 hl3Var2 = tq1.g;
                e86 e86Var3 = di3.a;
                hl3VarF = wl1.f(hl3Var2, "play");
            }
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            if ((i3 & 14) != 4 && ((i3 & 8) == 0 || !b33Var.i(th6Var))) {
                z2 = false;
            }
            Object objP2 = b33Var.P();
            if (z2 || objP2 == zh0Var) {
                objP2 = new gr(th6Var, (byte) 13);
                b33Var.k0(objP2);
            }
            ah.f((f13) objP2, k02.F(l68.m(il5.b, 44.0f), aq5Var, b33Var, 54), false, null, aq5Var, null, rw.Y(984796140, new je(z, (Object) k76Var, (Object) hl3VarF, (byte) 7), b33Var), b33Var, 1597440, 44);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ak5(th6Var, z, i2, b2);
        }
    }

    public static final vm Q0(String str, lf1 lf1Var) {
        String str2;
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        boolean zG = b33Var.g(str);
        Object objP = b33Var.P();
        Object obj = kf1.a;
        if (zG || objP == obj) {
            objP = n62.N(new p81(-60189267959218176L));
            b33Var.k0(objP);
        }
        zq5 zq5Var = (zq5) objP;
        boolean zG2 = b33Var.g(str) | b33Var.i(context) | b33Var.g(zq5Var);
        Object objP2 = b33Var.P();
        ek1 ek1Var = null;
        if (zG2 || objP2 == obj) {
            str2 = str;
            Object zm1Var = new zm1(str2, context, zq5Var, ek1Var, (byte) 2);
            b33Var.k0(zm1Var);
            objP2 = zm1Var;
        } else {
            str2 = str;
        }
        mj7.W(b33Var, (v13) objP2, str2);
        return w58.a(((p81) zq5Var.getValue()).a, rw.h0(260, 0, null, 6), "panel", b33Var, 432, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void R(final t87 t87Var, final float f2, ll5 ll5Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        ll5 ll5Var2;
        zb7 zb7VarU;
        t87Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(345734148);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? b33Var.g(t87Var) : b33Var.i(t87Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var.f(-4294967296L) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= b33Var.f(-68101482481713152L) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 == 0) {
            if ((i2 & 24576) == 0) {
                ll5Var2 = ll5Var;
                i4 |= b33Var.g(ll5Var2) ? 16384 : 8192;
            }
            if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                b33Var.V();
            } else {
                if (i5 != 0) {
                    ll5Var2 = il5.b;
                }
                ll5 ll5VarH = bi1.h(rr5.B(l68.m(ll5Var2, f2), hk7.a), -4294967296L, oz.z);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(p74.W0);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, t.O0, b85VarC);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                if (t87Var.a() != null) {
                    b33Var.b0(-1497253346);
                    int iP0 = p0(-4294967296L);
                    int iP02 = p0(-68101482481713152L);
                    sa7.c(t87Var, f2, new j00(iP0, iP02, iP02, iP0), null, b33Var, i4 & 126);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1497175505);
                    ll5 ll5VarB2 = pe0.a.b();
                    boolean z = (i4 & 7168) == 2048;
                    Object objP = b33Var.P();
                    if (z || objP == kf1.a) {
                        objP = new n07((byte) 15);
                        b33Var.k0(objP);
                    }
                    l80.a(ll5VarB2, (h13) objP, b33Var, 0);
                    b33Var.q(false);
                }
                b33Var.q(true);
            }
            final ll5 ll5Var3 = ll5Var2;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: y87
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        s38.R(t87Var, f2, ll5Var3, (lf1) obj, o42.t0(i2 | 1), i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 24576;
        ll5Var2 = ll5Var;
        if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        final ll5 ll5Var32 = ll5Var2;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void S(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, f13 f13Var, lf1 lf1Var, int i2) {
        do3 do3Var;
        k76 k76Var;
        boolean z3;
        boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1852663573);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.g(str3) ? 256 : 128) | (b33Var.g(str4) ? 2048 : 1024) | (b33Var.g(str5) ? 16384 : 8192) | (b33Var.h(z) ? 131072 : 65536) | (b33Var.h(z2) ? 1048576 : 524288);
        if (b33Var.S(i3 & 1, (4793491 & i3) != 4793490)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 24.0f, 12.0f, 24.0f, 0.0f, 8);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var2 = p74.W0;
            if (z5) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarX = eh9.X(rr5.B(k02.N(l68.m(il5Var, 112.0f), aq5Var, 0.0f, 0.0f, b33Var, 54, 6), hk7.a), aq5Var, null, z2 && !z, un9.i(R.string.profile_change_photo, b33Var), new zi7(0), f13Var);
            nb0 nb0Var = t.n0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarX);
            b33Var.e0();
            if (b33Var.T) {
                do3Var = do3Var2;
                b33Var.l(do3Var);
            } else {
                do3Var = do3Var2;
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            int i4 = i3 & 14;
            int i5 = i3 >> 6;
            do3 do3Var3 = do3Var;
            vm9.a(str, str4, 112.0f, y32.U(b33Var, il5Var), str5, null, b33Var, i4 | 384 | (i5 & 112) | (i3 & 57344), 32);
            vm vmVarB = wm.b(z ? 1.0f : 0.0f, rw.h0(z ? 160 : 240, 0, null, 6), "photoBusy", b33Var, 3072, 20);
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = o98.b(new hq(vmVarB, (byte) 1));
                b33Var.k0(objP2);
            }
            if (((Boolean) ((pj8) objP2).getValue()).booleanValue()) {
                b33Var.b0(75648869);
                ll5 ll5VarB3 = pe0.a.b();
                boolean zG = b33Var.g(vmVarB);
                Object objP3 = b33Var.P();
                if (zG || objP3 == obj) {
                    objP3 = new lq(vmVarB, (byte) 1);
                    b33Var.k0(objP3);
                }
                k76Var = k76Var2;
                ll5 ll5VarH = bi1.h(yd5.C(ll5VarB3, (h13) objP3), p81.c(k76Var.a, 0.62f), oz.z);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarH);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var3);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC2);
                nl8.B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB4);
                r55.b(null, 32.0f, 0L, b33Var, 48, 5);
                z3 = true;
                b33Var.q(true);
                z4 = false;
                b33Var.q(false);
            } else {
                k76Var = k76Var2;
                z3 = true;
                z4 = false;
                b33Var.b0(75908339);
                b33Var.q(false);
            }
            wl1.v(b33Var, z3, il5Var, 16.0f, b33Var);
            boolean z6 = z4;
            k76 k76Var3 = k76Var;
            z69.b(str, null, k76Var.e, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, y32.X(b33Var), b33Var, i4, 24960, 109562);
            d6.j(b33Var, l68.h(il5Var, 2.0f));
            String strConcat = str2 != null ? "@".concat(str2) : null;
            if (strConcat == null) {
                strConcat = um2.h(b33Var, -1348117943, R.string.account_auvalys_no_username, b33Var, z6);
            } else {
                b33Var.b0(-1348118811);
                b33Var.q(z6);
            }
            z69.b(strConcat, null, k76Var3.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, y32.W(b33Var), b33Var, 0, 24960, 110586);
            b33Var = b33Var;
            if (str3 != null) {
                fo0.C(2.0f, 1158252732, b33Var, b33Var, il5Var);
                z69.b(str3, null, k76Var3.g, 0L, null, 0L, null, 0L, 2, false, 1, 0, y32.V(b33Var), b33Var, i5 & 14, 24960, 110586);
                b33Var = b33Var;
                b33Var.q(z6);
            } else {
                b33Var.b0(1158422829);
                b33Var.q(z6);
            }
            if (z2) {
                fo0.C(16.0f, 1158451969, b33Var, b33Var, il5Var);
                b33 b33Var2 = b33Var;
                y32.h(un9.i(z ? R.string.profile_photo_saving : R.string.profile_change_photo, b33Var), !z, f13Var, b33Var2, 384, 0);
                b33Var = b33Var2;
                b33Var.q(z6);
            } else {
                b33Var.b0(1158648013);
                b33Var.q(z6);
            }
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yz2(str, str2, str3, str4, str5, z, z2, f13Var, i2);
        }
    }

    public static final void T(final int i2, final String str, final boolean z, final String str2, final String str3, final String str4, final long j2, final long j3, final long j4, final boolean z2, final int i3, lf1 lf1Var, final int i4) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-638487098);
        int i5 = i4 | (b33Var.e(i2) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.g(str2) ? 2048 : 1024) | (b33Var.g(str3) ? 16384 : 8192) | (b33Var.g(str4) ? 131072 : 65536) | (b33Var.f(j2) ? 1048576 : 524288) | (b33Var.f(j3) ? 8388608 : 4194304) | (b33Var.f(j4) ? 67108864 : 33554432) | (b33Var.h(z2) ? 536870912 : 268435456);
        int i6 = b33Var.e(i3) ? 4 : 2;
        if (b33Var.S(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 3) == 2) ? false : true)) {
            r02 r02Var = (r02) b33Var.k(jg1.i);
            float f2 = z2 ? 76.0f : 56.0f;
            fk7 fk7VarB = z ? hk7.a : hk7.b(6.0f);
            il5 il5Var = il5.b;
            ll5 ll5VarG = sa7.g(i3, (i6 << 3) & 112, b33Var, rr5.h0(l68.f(il5Var, 1.0f), 0.0f, z2 ? 12.0f : 9.0f, 1));
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            fk7 fk7Var = fk7VarB;
            String strValueOf = String.valueOf(i2);
            sw8 sw8Var = f87.a;
            z69.b(strValueOf, l68.o(il5Var, z2 ? 44.0f : 36.0f), j4, 0L, null, 0L, null, 0L, 0, false, 1, 0, f87.c(0.94f, z2 ? 44 : 30), b33Var, (i5 >> 18) & 896, 24576, 114680);
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, f2), fk7Var), p81.c(j3, 0.15f), oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            nc1.a(xk1.d(str), f2, null, fk7Var, r02Var.M0(f2), b33Var, 0);
            b33Var = b33Var;
            b33Var.q(true);
            d6.j(b33Var, l68.o(il5Var, 14.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            int i7 = z2 ? 19 : 16;
            ax2 ax2Var = ax2.m0;
            ax2Var.getClass();
            int i8 = i5 >> 12;
            z69.b(str2, null, j2, 0L, null, 0L, null, 0L, 2, false, 2, 0, new b89(0L, hk8.h(i7), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, i7 * 1.38f), null, 16646105), b33Var, ((i5 >> 9) & 14) | (i8 & 896), 24960, 110586);
            f0(str3, str4, j3, b33Var, (i8 & 126) | ((i5 >> 15) & 896));
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(i2, str, z, str2, str3, str4, j2, j3, j4, z2, i3, i4) { // from class: a97
                public final /* synthetic */ int X;
                public final /* synthetic */ String Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ String h0;
                public final /* synthetic */ String i0;
                public final /* synthetic */ String j0;
                public final /* synthetic */ long k0;
                public final /* synthetic */ long l0;
                public final /* synthetic */ long m0;
                public final /* synthetic */ boolean n0;
                public final /* synthetic */ int o0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(385);
                    s38.T(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final String T0(sp5 sp5Var, float f2, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        int iCeil = (int) Math.ceil(((r02) b33Var.k(jg1.i)).a() * f2);
        int[] iArr = eh9.n;
        int i4 = 0;
        while (true) {
            if (i4 >= 11) {
                i3 = iArr[10];
                break;
            }
            i3 = iArr[i4];
            if (i3 >= iCeil) {
                break;
            }
            i4++;
        }
        boolean zE = b33Var.e(i3) | ((((i2 & 14) ^ 6) > 4 && b33Var.g(sp5Var)) || (i2 & 6) == 4);
        Object objP = b33Var.P();
        if (zE || objP == kf1.a) {
            e99 e99VarJ0 = o42.j0(i3, sp5Var.a());
            objP = e99VarJ0 != null ? o42.q0(e99VarJ0, i3) : null;
            b33Var.k0(objP);
        }
        return (String) objP;
    }

    public static final void U(ta7 ta7Var, v87 v87Var, lj3 lj3Var, boolean z, f13 f13Var, lf1 lf1Var, int i2) throws Throwable {
        ta7 ta7Var2;
        f13 f13Var2;
        boolean z2;
        lj3 lj3Var2;
        ta7Var.getClass();
        v87Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(360750396);
        int i3 = ((i2 & 8) == 0 ? b33Var.g(ta7Var) : b33Var.i(ta7Var) ? 4 : 2) | i2 | (b33Var.e(v87Var.ordinal()) ? 32 : 16) | (b33Var.g(lj3Var) ? 256 : 128) | (b33Var.h(z) ? 2048 : 1024) | (b33Var.i(f13Var) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            mp2 mp2Var = l68.c;
            WeakHashMap weakHashMap = f0a.v;
            ll5 ll5VarI0 = rr5.i0(sg0.r0(mp2Var, lp8.c(b33Var).g), 24.0f, 80.0f, 24.0f, 16.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            switch (v87Var.ordinal()) {
                case 0:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413034978);
                    Map map = o97.b;
                    n87 n87Var = n87.c;
                    s(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 1:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413033376);
                    Map map2 = o97.b;
                    n87 n87Var2 = n87.c;
                    I(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 2:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413031811);
                    Map map3 = o97.b;
                    n87 n87Var3 = n87.c;
                    a0(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 3:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413030306);
                    Map map4 = o97.b;
                    n87 n87Var4 = n87.c;
                    b0(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 4:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413028737);
                    Map map5 = o97.b;
                    n87 n87Var5 = n87.c;
                    a(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 5:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413027104);
                    Map map6 = o97.b;
                    n87 n87Var6 = n87.c;
                    b(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 6:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413025506);
                    Map map7 = o97.b;
                    n87 n87Var7 = n87.c;
                    B(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 7:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413023970);
                    Map map8 = o97.b;
                    n87 n87Var8 = n87.c;
                    D(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 8:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413022401);
                    Map map9 = o97.b;
                    n87 n87Var9 = n87.c;
                    d0(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case 9:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413020867);
                    Map map10 = o97.b;
                    n87 n87Var10 = n87.c;
                    K(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    z2 = z;
                    lj3Var2 = lj3Var;
                    b33Var.b0(-1413019230);
                    Map map11 = o97.b;
                    n87 n87Var11 = n87.c;
                    i(ta7Var2, b33Var, ((i3 << 3) & 112) | 70);
                    b33Var.q(false);
                    break;
                case DictionaryEntry.READING /* 11 */:
                    b33Var.b0(-1413017543);
                    Map map12 = o97.b;
                    n87 n87Var12 = n87.c;
                    ta7Var2 = ta7Var;
                    f13Var2 = f13Var;
                    M(ta7Var2, lj3Var, z, f13Var2, b33Var, ((i3 << 3) & 112) | 70 | (i3 & 896) | (i3 & 7168) | (i3 & 57344));
                    lj3Var2 = lj3Var;
                    z2 = z;
                    b33Var.q(false);
                    break;
                default:
                    throw yf9.c(b33Var, -1413035916, false);
            }
            b33Var.q(true);
        } else {
            ta7Var2 = ta7Var;
            f13Var2 = f13Var;
            z2 = z;
            lj3Var2 = lj3Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s56(ta7Var2, v87Var, lj3Var2, z2, f13Var2, i2);
        }
    }

    public static final pj8 U0(sp5 sp5Var, lf1 lf1Var, int i2) {
        boolean z = (((i2 & 14) ^ 6) > 4 && ((b33) lf1Var).g(sp5Var)) || (i2 & 6) == 4;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (z || objP == kf1.a) {
            objP = o98.b(new fc1(sp5Var, (byte) 2));
            b33Var.k0(objP);
        }
        return (pj8) objP;
    }

    public static final void V(final long j2, final ll5 ll5Var, lf1 lf1Var, final int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2017791431);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            il5 il5Var = il5.b;
            d6.j(b33Var, bi1.h(l68.h(l68.f(il5Var, 1.0f), 1.5f), j2, oz.z));
            ll5Var = il5Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: e97
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    s38.V(j2, ll5Var, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final um V0(int i2, float f2, float f3, lf1 lf1Var) {
        boolean zF = sa7.f(lf1Var);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        Object obj = kf1.a;
        if (objP == obj) {
            objP = rr5.a(zF ? 0.0f : 1.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        boolean zH = b33Var.h(zF) | b33Var.i(umVar);
        Object objP2 = b33Var.P();
        if (zH || objP2 == obj) {
            Object n97Var = new n97(zF, i2, umVar, f2, f3, null);
            b33Var.k0(n97Var);
            objP2 = n97Var;
        }
        mj7.W(lf1Var, (v13) objP2, dj9.a);
        return umVar;
    }

    public static final void W(final float f2, final long j2, final f13 f13Var, final int i2, final int i3, lf1 lf1Var, final int i4) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(292639942);
        int i5 = i4 | (b33Var.d(f2) ? 4 : 2) | (b33Var.f(j2) ? 32 : 16) | (b33Var.i(f13Var) ? 2048 : 1024) | (b33Var.e(i2) ? 16384 : 8192) | (b33Var.e(i3) ? 131072 : 65536);
        if (b33Var.S(i5 & 1, (74899 & i5) != 74898)) {
            ll5 ll5VarH = l68.h(l68.f(il5.b, 1.0f), 8.0f);
            boolean z = ((i5 & 112) == 32) | ((i5 & 7168) == 2048) | ((458752 & i5) == 131072) | ((57344 & i5) == 16384) | ((i5 & 14) == 4);
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new k97(f13Var, i3, i2, j2, f2, (byte) 0);
                b33Var.k0(objP);
            }
            d6.j(b33Var, y06.L(ll5VarH, (h13) objP));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(f2, j2, f13Var, i2, i3, i4) { // from class: l97
                public final /* synthetic */ float X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ f13 Z;
                public final /* synthetic */ int h0;
                public final /* synthetic */ int i0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(385);
                    s38.W(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static int W0(Object obj, Object obj2, int i2, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i3;
        int i4;
        int iB0 = kz7.B0(obj);
        int i5 = iB0 & i2;
        int iZ0 = Z0(i5, obj3);
        if (iZ0 != 0) {
            int i6 = ~i2;
            int i7 = iB0 & i6;
            int i8 = -1;
            while (true) {
                i3 = iZ0 - 1;
                i4 = iArr[i3];
                if ((i4 & i6) == i7 && n62.v(obj, objArr[i3]) && (objArr2 == null || n62.v(obj2, objArr2[i3]))) {
                    break;
                }
                int i9 = i4 & i2;
                if (i9 == 0) {
                    break;
                }
                i8 = i3;
                iZ0 = i9;
            }
            int i10 = i4 & i2;
            if (i8 == -1) {
                a1(i5, i10, obj3);
                return i3;
            }
            iArr[i8] = M0(iArr[i8], i10, i2);
            return i3;
        }
        return -1;
    }

    public static final void X(final ArrayList arrayList, final int i2, final long j2, final long j3, final long j4, final long j5, final int i3, lf1 lf1Var, final int i4) throws Throwable {
        int i5;
        long j6;
        zb7 zb7VarU;
        v13 v13Var;
        final ArrayList arrayList2 = arrayList;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-833894745);
        int i6 = i4 | (b33Var.g(arrayList2) ? 4 : 2);
        if ((i4 & 48) == 0) {
            i6 |= b33Var.e(i2) ? 32 : 16;
        }
        int i7 = i6 | (b33Var.f(j2) ? 256 : 128) | (b33Var.f(j3) ? 2048 : 1024) | (b33Var.f(j4) ? 16384 : 8192) | (b33Var.f(j5) ? 131072 : 65536);
        int i8 = 1;
        if (!b33Var.S(i7 & 1, (599187 & i7) != 599186)) {
            i5 = i2;
            j6 = j5;
            b33Var.V();
        } else {
            if (arrayList2.isEmpty()) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    v13Var = new v13() { // from class: b97
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) throws Throwable {
                            byte b3 = b2;
                            dj9 dj9Var = dj9.a;
                            int i9 = i4;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(i9 | 1);
                                    s38.X(arrayList2, i2, j2, j3, j4, j5, i3, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(i9 | 1);
                                    s38.X(arrayList2, i2, j2, j3, j4, j5, i3, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            j6 = j5;
            um umVarH = sa7.h(i3 + 60, 900, 48, b33Var);
            Iterator it = arrayList2.iterator();
            if (!it.hasNext()) {
                ju1.p();
                return;
            }
            int iIntValue = ((Number) ((g76) it.next()).Y).intValue();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) ((g76) it.next()).Y).intValue();
                if (iIntValue < iIntValue2) {
                    iIntValue = iIntValue2;
                }
            }
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            int i9 = (i7 >> 15) & 14;
            Throwable th = null;
            V(j6, null, b33Var, i9);
            int size = arrayList2.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList2.get(i11);
                int i12 = i11 + 1;
                int i13 = i10 + 1;
                if (i10 < 0) {
                    Throwable th2 = th;
                    r55.l0();
                    throw th2;
                }
                g76 g76Var = (g76) obj;
                String str = (String) g76Var.X;
                int iIntValue3 = ((Number) g76Var.Y).intValue();
                um umVar = umVarH;
                il5 il5Var = il5.b;
                ll5 ll5VarG = sa7.g((i10 * 80) + i3, 6, b33Var, rr5.h0(l68.f(il5Var, 1.0f), 0.0f, 10.0f, i8));
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarG);
                ff1.l.getClass();
                b33Var.e0();
                boolean z = b33Var.T;
                do3 do3Var = p74.W0;
                if (z) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var, ne1Var, ka1VarA);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var, ne1Var3, numValueOf);
                nl8.y(b33Var);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var, ne1Var4, ll5VarB);
                int i14 = i9;
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int i15 = size;
                int i16 = i10;
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, el7VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                sw8 sw8Var = f87.a;
                int i17 = i7 & 896;
                b33 b33Var2 = b33Var;
                int i18 = iIntValue;
                int i19 = i7;
                z69.b(str, new e84(1.0f, true), j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, f87.c(0.94f, 26), b33Var2, i17, 24960, 110584);
                d6.j(b33Var2, l68.o(il5Var, 12.0f));
                z69.b(iIntValue3 + "%", null, j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, f87.c(0.94f, 26), b33Var2, i17, 24576, 114682);
                b33Var = b33Var2;
                wl1.v(b33Var, true, il5Var, 8.0f, b33Var);
                float f2 = ((float) iIntValue3) / ((float) i18);
                long j7 = i16 == i2 ? j3 : j4;
                boolean zI = b33Var.i(umVar);
                Object objP = b33Var.P();
                if (zI || objP == kf1.a) {
                    objP = new l60(umVar, (byte) 11);
                    b33Var.k0(objP);
                }
                W(f2, j7, (f13) objP, i16, arrayList.size(), b33Var, 384);
                b33Var.q(true);
                j6 = j5;
                V(j6, null, b33Var, i14);
                i9 = i14;
                th = null;
                i8 = 1;
                umVarH = umVar;
                iIntValue = i18;
                i11 = i12;
                i10 = i13;
                i7 = i19;
                size = i15;
                arrayList2 = arrayList;
            }
            i5 = i2;
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b3 = 1;
            final long j8 = j6;
            final int i20 = i5;
            v13Var = new v13() { // from class: b97
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj22) throws Throwable {
                    byte b32 = b3;
                    dj9 dj9Var = dj9.a;
                    int i92 = i4;
                    switch (b32) {
                        case 0:
                            ((Integer) obj22).getClass();
                            int iT0 = o42.t0(i92 | 1);
                            s38.X(arrayList, i20, j2, j3, j4, j8, i3, (lf1) obj2, iT0);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int iT02 = o42.t0(i92 | 1);
                            s38.X(arrayList, i20, j2, j3, j4, j8, i3, (lf1) obj2, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static void X0(Context context, List list) {
        Bundle bundle;
        String string;
        context.getClass();
        if (Build.VERSION.SDK_INT <= 32) {
            ArrayList arrayList = new ArrayList(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((q38) it.next()).getClass();
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        for (q38 q38Var : list) {
            q38Var.getClass();
            ShortcutInfo.Builder intents = new ShortcutInfo.Builder(q38Var.a, q38Var.b).setShortLabel(q38Var.d).setIntents(q38Var.c);
            IconCompat iconCompat = q38Var.e;
            if (iconCompat != null) {
                intents.setIcon(d6.d0(iconCompat, q38Var.a));
            }
            if (!TextUtils.isEmpty(null)) {
                intents.setLongLabel(null);
            }
            if (!TextUtils.isEmpty(null)) {
                intents.setDisabledMessage(null);
            }
            intents.setRank(0);
            PersistableBundle persistableBundle = q38Var.f;
            if (persistableBundle != null) {
                intents.setExtras(persistableBundle);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                intents.setLongLived(false);
            } else {
                PersistableBundle persistableBundle2 = q38Var.f;
                if (persistableBundle2 == null) {
                    persistableBundle2 = new PersistableBundle();
                    q38Var.f = persistableBundle2;
                }
                persistableBundle2.putBoolean("extraLongLived", false);
                intents.setExtras(q38Var.f);
            }
            if (i2 >= 33) {
                l4.n(intents);
            }
            arrayList2.add(intents.build());
        }
        if (((ShortcutManager) context.getSystemService(ShortcutManager.class)).setDynamicShortcuts(arrayList2)) {
            J0(context).getClass();
            J0(context).getClass();
            if (b == null) {
                ArrayList arrayList3 = new ArrayList();
                PackageManager packageManager = context.getPackageManager();
                Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
                intent.setPackage(context.getPackageName());
                Iterator<ResolveInfo> it2 = packageManager.queryIntentActivities(intent, 128).iterator();
                while (it2.hasNext()) {
                    ActivityInfo activityInfo = it2.next().activityInfo;
                    if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                        try {
                            if (Class.forName(string, false, s38.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context) != null) {
                                throw new ClassCastException();
                            }
                            arrayList3.add(null);
                        } catch (Exception unused) {
                            continue;
                        }
                    }
                }
                if (b == null) {
                    b = arrayList3;
                }
            }
            Iterator it3 = b.iterator();
            if (it3.hasNext()) {
                it3.next().getClass();
                df5.b();
            }
        }
    }

    public static final void Y(a28 a28Var, f13 f13Var, lf1 lf1Var, int i2) {
        a28Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2077704892);
        byte b2 = 2;
        int i3 = (b33Var.i(a28Var) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16);
        byte b3 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            Integer numValueOf = Integer.valueOf(a28Var.x.h());
            boolean zI = b33Var.i(a28Var) | b33Var.i(context);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new qd6(a28Var, context, null, (byte) 25);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, numValueOf);
            st3.c(rr5.g0(bi1.O(bi1.h(l68.c, ((k76) b33Var.k(i89.a)).a, oz.z), bi1.k), 16.0f, 12.0f), null, rw.Y(-626083310, new w(a28Var, f13Var, b2), b33Var), b33Var, 3072, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w18(a28Var, f13Var, i2, b3);
        }
    }

    public static int Y0(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            return 90;
        }
        if (i2 == 2) {
            return 180;
        }
        if (i2 == 3) {
            return 270;
        }
        qi0.n(u06.k(i2, "Unsupported surface rotation: "));
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Z(final List list, ce3 ce3Var, final ny3 ny3Var, boolean z, lf1 lf1Var, int i2, int i3) {
        final boolean z2;
        b33 b33Var;
        zb7 zb7VarU;
        ys ysVar;
        ce3Var.getClass();
        ny3Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2083989857);
        int i4 = (b33Var2.g(list) ? 4 : 2) | i2 | (b33Var2.g(ce3Var) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? b33Var2.g(ny3Var) : b33Var2.i(ny3Var) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                z2 = z;
                i4 |= b33Var2.h(z2) ? 2048 : 1024;
            }
            if (b33Var2.S(i4 & 1, (i4 & 1171) == 1170)) {
                b33Var = b33Var2;
                b33Var.V();
            } else {
                if (i5 != 0) {
                    z2 = false;
                }
                final int iB = v62.B(list.size(), 1, 3);
                int i6 = i4 & 14;
                boolean zE = (i6 == 4) | b33Var2.e(iB);
                Object objP = b33Var2.P();
                zh0 zh0Var = kf1.a;
                if (zE || objP == zh0Var) {
                    objP = i81.C0(list, iB);
                    b33Var2.k0(objP);
                }
                final List list2 = (List) objP;
                wb4 wb4VarA = yb4.a(0, 3, b33Var2);
                final float f2 = ce3Var.g + 0.0f;
                final long j2 = ((k76) b33Var2.k(i89.a)).d;
                t88 t88VarE0 = s22.e0(wb4VarA, b33Var2);
                z46 z46VarI = rr5.i(20.0f, 2);
                boolean z3 = z2;
                ys ysVar2 = new ys(12.0f, true, new qi0((byte) 6));
                ll5 ll5VarF = l68.f(il5.b, 1.0f);
                boolean zI = b33Var2.i(list2) | b33Var2.d(f2) | b33Var2.e(iB) | b33Var2.f(j2) | ((i4 & 896) == 256 || ((i4 & 512) != 0 && b33Var2.i(ny3Var))) | (i6 == 4) | ((i4 & 7168) == 2048);
                Object objP2 = b33Var2.P();
                if (zI || objP2 == zh0Var) {
                    ysVar = ysVar2;
                    z2 = z3;
                    h13 h13Var = new h13() { // from class: vb3
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            lb4 lb4Var = (lb4) obj;
                            lb4Var.getClass();
                            final List list3 = list2;
                            int size = list3.size();
                            kc kcVar = new kc(list3, (byte) 2);
                            ah2 ah2Var = new ah2((byte) 26);
                            final float f3 = f2;
                            final int i7 = iB;
                            final long j3 = j2;
                            final ny3 ny3Var2 = ny3Var;
                            final List list4 = list;
                            final boolean z4 = z2;
                            lb4Var.c0(size, kcVar, ah2Var, new ce1(196290869, true, new y13() { // from class: dc3
                                @Override // defpackage.y13
                                public final Object j(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    int iIntValue = ((Integer) obj3).intValue();
                                    lf1 lf1Var2 = (lf1) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    ((o94) obj2).getClass();
                                    if ((iIntValue2 & 48) == 0) {
                                        iIntValue2 |= ((b33) lf1Var2).e(iIntValue) ? 32 : 16;
                                    }
                                    b33 b33Var3 = (b33) lf1Var2;
                                    if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                        List list5 = (List) list3.get(iIntValue);
                                        ll5 ll5VarH = l68.h(l68.o(il5.b, f3), (i7 * 64.0f) + 0.0f);
                                        boolean zI2 = b33Var3.i(list5);
                                        long j4 = j3;
                                        boolean zF = zI2 | b33Var3.f(j4);
                                        Object objP3 = b33Var3.P();
                                        if (zF || objP3 == kf1.a) {
                                            objP3 = new s60((byte) 3, j4, list5);
                                            b33Var3.k0(objP3);
                                        }
                                        ll5 ll5VarK = y06.K(ll5VarH, (h13) objP3);
                                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                                        int iHashCode = Long.hashCode(b33Var3.U);
                                        sb6 sb6VarM = b33Var3.m();
                                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarK);
                                        ff1.l.getClass();
                                        b33Var3.e0();
                                        if (b33Var3.T) {
                                            b33Var3.l(p74.W0);
                                        } else {
                                            b33Var3.n0();
                                        }
                                        nl8.B(b33Var3, t.O0, ka1VarA);
                                        nl8.B(b33Var3, t.N0, sb6VarM);
                                        nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                                        nl8.y(b33Var3);
                                        nl8.B(b33Var3, t.M0, ll5VarB);
                                        b33Var3.b0(-276029120);
                                        Iterator it = list5.iterator();
                                        while (it.hasNext()) {
                                            s38.g((oc9) it.next(), ny3Var2, list4, z4, b33Var3, 0);
                                        }
                                        b33Var3.q(false);
                                        b33Var3.q(true);
                                    } else {
                                        b33Var3.V();
                                    }
                                    return dj9.a;
                                }
                            }));
                            return dj9.a;
                        }
                    };
                    b33Var2.k0(h13Var);
                    objP2 = h13Var;
                } else {
                    ysVar = ysVar2;
                    z2 = z3;
                }
                b33Var = b33Var2;
                e32.c(ll5VarF, wb4VarA, z46VarI, ysVar, null, t88VarE0, false, null, (h13) objP2, b33Var, 24966, 424);
            }
            boolean z4 = z2;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new wb3(list, ce3Var, ny3Var, z4, i2, i3, (byte) 0);
                return;
            }
            return;
        }
        i4 |= 3072;
        z2 = z;
        if (b33Var2.S(i4 & 1, (i4 & 1171) == 1170)) {
        }
        boolean z42 = z2;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static int Z0(int i2, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i2] & 255 : obj instanceof short[] ? ((short[]) obj)[i2] & 65535 : ((int[]) obj)[i2];
    }

    public static final void a(ta7 ta7Var, lf1 lf1Var, int i2) {
        int i3;
        byte b2;
        ma1 ma1Var = ma1.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1009737332);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ma1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(ta7Var) : b33Var.i(ta7Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            e67 e67Var = (e67) i81.L0(ta7Var.a.b);
            if (e67Var == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new w87(ta7Var, i2, (byte) 13);
                    return;
                }
                return;
            }
            o97 o97Var = ta7Var.e;
            int iD0 = D0(o97Var, v87.i0);
            long jC = o97.c(iD0) << 32;
            r02 r02Var = (r02) b33Var.k(jg1.i);
            um umVarV0 = V0(180, 0.9f, 90.0f, b33Var);
            um umVarV02 = V0(420, 0.75f, 200.0f, b33Var);
            E(un9.i(R.string.you_story_top_artist, b33Var), ta7Var.c, jC, 0L, b33Var, 0);
            il5 il5Var = il5.b;
            st3.c(ma1Var.a(l68.f(il5Var, 1.0f), 1.0f, true), t.n0, rw.Y(-1129986210, new le3(o97Var.a(iD0, 1) << 32, umVarV0, umVarV02, o97Var, e67Var, r02Var), b33Var), b33Var, 3120, 4);
            ll5 ll5VarE = sa7.e(il5Var, 600, 0.0f, b33Var, 54, 6);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarE);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            String str = e67Var.c;
            sw8 sw8Var = f87.a;
            sa7.b(str, f87.c(0.94f, 66), jC, 66, 30, 2, null, 3, b33Var, 224256, 64);
            wl1.v(b33Var, true, il5Var, 8.0f, b33Var);
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            el7 el7VarA = cl7.a(rw.g, t.u0, b33Var, 54);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            d(e67Var.f / 60000, jC, 44, sa7.e(il5Var, 700, 0.0f, b33Var, 438, 4), 740, null, b33Var, 24960);
            d6.j(b33Var, l68.o(il5Var, 10.0f));
            b2 = 0;
            z69.b(f1(un9.i(R.string.you_story_minutes, b33Var)), sa7.e(rr5.j0(il5Var, 0.0f, 0.0f, 0.0f, 6.0f, 7), 880, 6.0f, b33Var, 438, 4), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.a(0.16f, 14), b33Var, 0, 0, 131064);
            b33Var = b33Var;
            wl1.v(b33Var, true, il5Var, 12.0f, b33Var);
        } else {
            b2 = 0;
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new w87(ta7Var, i2, b2);
        }
    }

    public static final void a0(ta7 ta7Var, lf1 lf1Var, int i2) {
        int i3;
        ma1 ma1Var = ma1.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1432707394);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ma1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(ta7Var) : b33Var.i(ta7Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            f67 f67Var = (f67) i81.L0(ta7Var.a.a);
            if (f67Var == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new w87(ta7Var, i2, (byte) 6);
                    return;
                }
                return;
            }
            int i4 = f67Var.b;
            xb8 xb8Var = f67Var.a;
            int iD0 = D0(ta7Var.e, v87.Z);
            long jC = o97.c(iD0) << 32;
            long jA = r4.a(iD0, 1) << 32;
            r02 r02Var = (r02) b33Var.k(jg1.i);
            um umVarV0 = V0(240, 0.85f, 160.0f, b33Var);
            E(un9.i(R.string.you_story_top_song, b33Var), ta7Var.c, jC, 0L, b33Var, 0);
            il5 il5Var = il5.b;
            st3.c(ma1Var.a(wl1.h(il5Var, 20.0f, b33Var, il5Var, 1.0f), 1.0f, true), t.m0, rw.Y(-1823146836, new z6((Object) umVarV0, (Object) f67Var, (Object) r02Var, (byte) 24), b33Var), b33Var, 3120, 4);
            d6.j(b33Var, l68.h(il5Var, 18.0f));
            ll5 ll5VarE = sa7.e(il5Var, 600, 0.0f, b33Var, 54, 6);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarE);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            String str = xb8Var.b;
            sw8 sw8Var = f87.a;
            sa7.b(str, f87.c(0.94f, 58), jC, 58, 28, 3, null, 0, b33Var, 224256, 192);
            wl1.v(b33Var, true, il5Var, 6.0f, b33Var);
            String str2 = xb8Var.c;
            ax2 ax2Var = ax2.j0;
            ax2Var.getClass();
            z69.b(str2, sa7.e(il5Var, 680, 0.0f, b33Var, 54, 6), p81.c(jC, 0.72f), 0L, null, 0L, null, 0L, 2, false, 2, 0, new b89(0L, hk8.h(17), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 23.46f), null, 16646105), b33Var, 0, 24960, 110584);
            b33Var = b33Var;
            if (i4 >= 5) {
                fo0.C(10.0f, -1597669142, b33Var, b33Var, il5Var);
                z69.b(f1(un9.h(R.plurals.you_story_played_times, i4, new Object[]{Integer.valueOf(i4)}, b33Var)), sa7.e(il5Var, 780, 6.0f, b33Var, 438, 4), jA, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.b(13, 2), b33Var, 0, 0, 131064);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                b33Var.b0(-1597432736);
                b33Var.q(false);
            }
            d6.j(b33Var, l68.h(il5Var, 8.0f));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new w87(ta7Var, i2, (byte) 7);
        }
    }

    public static void a1(int i2, int i3, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i2] = (byte) i3;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i2] = (short) i3;
        } else {
            ((int[]) obj)[i2] = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public static final void b(ta7 ta7Var, lf1 lf1Var, int i2) throws Resources.NotFoundException {
        b33 b33Var;
        int i3;
        il5 il5Var;
        ma1 ma1Var = ma1.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(115787005);
        int i4 = (i2 & 6) == 0 ? i2 | (b33Var2.g(ma1Var) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? b33Var2.g(ta7Var) : b33Var2.i(ta7Var) ? 32 : 16;
        }
        boolean z = 0;
        if (b33Var2.S(i4 & 1, (i4 & 19) != 18)) {
            int iD0 = D0(ta7Var.e, v87.j0);
            long jC = o97.c(iD0) << 32;
            long jC2 = p81.c(jC, 0.62f);
            long jA = r3.a(iD0, 1) << 32;
            Context context = (Context) b33Var2.k(ch.b);
            List listM1 = i81.m1(ta7Var.a.b, 5);
            long j2 = jC;
            Context context2 = context;
            E(un9.i(listM1.size() >= 5 ? R.string.you_story_top5_artists : R.string.you_top_artists, b33Var2), ta7Var.c, j2, 0L, b33Var2, 0);
            il5 il5Var2 = il5.b;
            d6.j(b33Var2, ma1Var.a(il5Var2, 0.5f, true));
            b33Var2.b0(-397822278);
            int i5 = 0;
            b33 b33Var3 = b33Var2;
            for (Object obj : listM1) {
                int i6 = i5;
                int i7 = i6 + 1;
                if (i6 < 0) {
                    r55.l0();
                    throw null;
                }
                e67 e67Var = (e67) obj;
                if (i6 > 0) {
                    b33Var3.b0(758105950);
                    i3 = i7;
                    il5Var = il5Var2;
                    V(p81.c(j2, 0.12f), null, b33Var3, z);
                } else {
                    i3 = i7;
                    il5Var = il5Var2;
                    b33Var3.b0(2026474880);
                }
                b33Var3.q(z);
                String str = e67Var.d;
                b33 b33Var4 = b33Var3;
                long j3 = j2;
                String str2 = e67Var.c;
                Resources resources = context2.getResources();
                int i8 = e67Var.e;
                String quantityString = resources.getQuantityString(R.plurals.you_n_plays, i8, Integer.valueOf(i8));
                quantityString.getClass();
                Context context3 = context2;
                String string = context3.getString(R.string.you_recap_minutes_value, NumberFormat.getIntegerInstance().format(e67Var.f / 60000));
                string.getClass();
                long j4 = jC2;
                long j5 = jA;
                i5 = i3;
                T(i5, str, true, str2, quantityString, string, j3, j4, j5, i6 == 0, (i6 * 80) + 280, b33Var4, 384);
                il5Var2 = il5Var;
                j2 = j3;
                jA = j5;
                b33Var3 = b33Var4;
                context2 = context3;
                jC2 = j4;
                z = 0;
            }
            b33Var3.q(z);
            d6.j(b33Var3, ma1Var.a(il5Var2, 1.0f, true));
            b33Var = b33Var3;
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w87(ta7Var, i2, (byte) 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public static final void b0(ta7 ta7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        int i3;
        il5 il5Var;
        ma1 ma1Var = ma1.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(342957039);
        int i4 = (i2 & 6) == 0 ? i2 | (b33Var2.g(ma1Var) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? b33Var2.g(ta7Var) : b33Var2.i(ta7Var) ? 32 : 16;
        }
        boolean z = true;
        boolean z2 = 0;
        if (b33Var2.S(i4 & 1, (i4 & 19) != 18)) {
            int iD0 = D0(ta7Var.e, v87.h0);
            long jC = o97.c(iD0) << 32;
            long jC2 = p81.c(jC, 0.6f);
            long jA = r3.a(iD0, 0) << 32;
            Context context = (Context) b33Var2.k(ch.b);
            List listM1 = i81.m1(ta7Var.a.a, 5);
            long j2 = jC;
            Context context2 = context;
            E(un9.i(listM1.size() >= 5 ? R.string.you_story_top5_songs : R.string.you_top_songs, b33Var2), ta7Var.c, j2, 0L, b33Var2, 0);
            il5 il5Var2 = il5.b;
            d6.j(b33Var2, ma1Var.a(il5Var2, 0.5f, true));
            b33Var2.b0(-1130752291);
            int i5 = 0;
            b33 b33Var3 = b33Var2;
            for (Object obj : listM1) {
                int i6 = i5;
                int i7 = i6 + 1;
                if (i6 < 0) {
                    r55.l0();
                    throw null;
                }
                f67 f67Var = (f67) obj;
                if (i6 > 0) {
                    b33Var3.b0(-671844543);
                    i3 = i7;
                    il5Var = il5Var2;
                    V(p81.c(j2, 0.1f), null, b33Var3, z2);
                } else {
                    i3 = i7;
                    il5Var = il5Var2;
                    b33Var3.b0(647681596);
                }
                b33Var3.q(z2);
                xb8 xb8Var = f67Var.a;
                String str = xb8Var.h;
                long j3 = jA;
                b33 b33Var4 = b33Var3;
                long j4 = j2;
                long j5 = jC2;
                boolean z3 = z2;
                String str2 = xb8Var.b;
                String str3 = xb8Var.c;
                Object[] objArr = {NumberFormat.getIntegerInstance().format(f67Var.c / 60000)};
                Context context3 = context2;
                String string = context3.getString(R.string.you_recap_minutes_value, objArr);
                string.getClass();
                if (i6 == 0) {
                    z3 = true;
                }
                context2 = context3;
                i5 = i3;
                T(i5, str, false, str2, str3, string, j4, j5, j3, z3, (i6 * 80) + 280, b33Var4, 384);
                il5Var2 = il5Var;
                j2 = j4;
                b33Var3 = b33Var4;
                jA = j3;
                z2 = z3;
                jC2 = j5;
                z = true;
            }
            b33Var3.q(z2);
            d6.j(b33Var3, ma1Var.a(il5Var2, 1.0f, true));
            b33Var = b33Var3;
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w87(ta7Var, i2, (byte) 2);
        }
    }

    public static final Shader.TileMode b1(int i2) {
        return i2 == 0 ? Shader.TileMode.CLAMP : i2 == 1 ? Shader.TileMode.REPEAT : i2 == 2 ? Shader.TileMode.MIRROR : i2 == 3 ? Build.VERSION.SDK_INT >= 31 ? Shader.TileMode.DECAL : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x024b  */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v42, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v7, types: [aj0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        int i3;
        Object obj;
        ek1 ek1Var;
        q7 q7Var;
        wp7 wp7Var3;
        zq5 zq5Var;
        ek1 ek1Var2;
        ek1 ek1Var3;
        ?? H;
        zq5 zq5Var2;
        q7 q7Var2;
        zq5 zq5Var3;
        byte b2;
        bq bqVar;
        boolean z;
        boolean z2;
        Object obj2;
        boolean z3;
        bq bqVar2;
        zq5 zq5Var4;
        Context context;
        zq5 zq5Var5;
        Context context2;
        Object obj3;
        boolean z4;
        zq5 zq5Var6;
        zq5 zq5Var7;
        String str;
        boolean z5;
        ?? r7;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-814105547);
        int i4 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            bq bqVar3 = wp7Var.a;
            Context context3 = (Context) b33Var.k(ch.b);
            q7 q7VarG0 = y06.g0(b33Var);
            zq5 zq5VarN = m52.n(fb8.d, b33Var);
            zq5 zq5VarN2 = m52.n(oa8.d, b33Var);
            zq5 zq5VarN3 = m52.n(ox6.b, b33Var);
            Object[] objArr = new Object[0];
            boolean zI = b33Var.i(q7VarG0);
            Object objP = b33Var.P();
            Object obj4 = kf1.a;
            if (zI || objP == obj4) {
                objP = new x6(q7VarG0, (byte) 12);
                b33Var.k0(objP);
            }
            zq5 zq5Var8 = (zq5) f72.T(objArr, (f13) objP, b33Var, 0);
            Boolean boolValueOf = Boolean.valueOf(q7VarG0 == null);
            int i5 = i4 & 14;
            boolean zI2 = (i5 == 4 || b33Var.i(wp7Var)) | b33Var.i(q7VarG0) | b33Var.g(zq5Var8);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == obj4) {
                i3 = i5;
                obj = obj4;
                ek1Var = null;
                as asVar = new as(q7VarG0, wp7Var, zq5Var8, ek1Var, (byte) 4);
                q7Var = q7VarG0;
                wp7Var3 = wp7Var;
                b33Var.k0(asVar);
                objP2 = asVar;
            } else {
                wp7Var3 = wp7Var;
                obj = obj4;
                q7Var = q7VarG0;
                ek1Var = null;
                i3 = i5;
            }
            mj7.W(b33Var, (v13) objP2, boolValueOf);
            if (q7Var == null) {
                b33Var.b0(662506261);
                y06.f(wp7Var3, b33Var, 8 | i3);
                b33Var.q(false);
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new h(wp7Var3, i2, (byte) 9);
                    return;
                }
                return;
            }
            ?? r0 = q7Var.c;
            ?? r3 = q7Var.b;
            b33Var.b0(662560077);
            b33Var.q(false);
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var9 = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var.k0(objP4);
            }
            zq5 zq5Var10 = (zq5) objP4;
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var.k0(objP5);
            }
            zq5 zq5Var11 = (zq5) objP5;
            ek1 ek1Var4 = ek1Var;
            Object objP6 = b33Var.P();
            if (objP6 == obj) {
                objP6 = n62.N(Boolean.FALSE);
                b33Var.k0(objP6);
            }
            zq5 zq5Var12 = (zq5) objP6;
            Object objP7 = b33Var.P();
            if (objP7 == obj) {
                objP7 = n62.N(Boolean.FALSE);
                b33Var.k0(objP7);
            }
            zq5 zq5Var13 = (zq5) objP7;
            Object objP8 = b33Var.P();
            if (objP8 == obj) {
                objP8 = n62.N(Boolean.FALSE);
                b33Var.k0(objP8);
            }
            zq5 zq5Var14 = (zq5) objP8;
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                objP9 = n62.N(Boolean.FALSE);
                b33Var.k0(objP9);
            }
            zq5 zq5Var15 = (zq5) objP9;
            pj8 pj8VarV1 = bqVar3.e.v1(px6.a, b33Var, 0);
            Object objP10 = b33Var.P();
            if (objP10 == obj) {
                objP10 = n62.N(ek1Var4);
                b33Var.k0(objP10);
            }
            zq5 zq5Var16 = (zq5) objP10;
            q9 q9Var = new q9((byte) 3);
            Object objP11 = b33Var.P();
            byte b3 = 27;
            if (objP11 == obj) {
                objP11 = new mq4(zq5Var16, b3);
                b33Var.k0(objP11);
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) objP11, b33Var, 48);
            Uri uri = (Uri) zq5Var16.getValue();
            if (uri == null) {
                b33Var.b0(-1115640326);
                b33Var.q(false);
                zq5Var = zq5VarN;
            } else {
                b33Var.b0(-1115640325);
                b33Var.Z(-169261025, uri);
                Object objP12 = b33Var.P();
                if (objP12 == obj) {
                    zq5Var = zq5VarN;
                    objP12 = new o56(zq5Var16, (byte) 19);
                    b33Var.k0(objP12);
                } else {
                    zq5Var = zq5VarN;
                }
                sg0.c(bqVar3, uri, (f13) objP12, b33Var, 392);
                b33Var.q(false);
                b33Var.q(false);
            }
            boolean zI3 = b33Var.i(u55VarI0);
            Object objP13 = b33Var.P();
            byte b4 = 5;
            if (zI3 || objP13 == obj) {
                objP13 = new p71(u55VarI0, b4);
                b33Var.k0(objP13);
            }
            f13 f13Var = (f13) objP13;
            String str2 = q7Var.a;
            boolean zI4 = b33Var.i(bqVar3);
            Object objP14 = b33Var.P();
            if (zI4 || objP14 == obj) {
                ek1Var2 = ek1Var4;
                objP14 = new w50(bqVar3, ek1Var2, (byte) 0);
                b33Var.k0(objP14);
            } else {
                ek1Var2 = ek1Var4;
            }
            mj7.W(b33Var, (v13) objP14, str2);
            hb8 hb8Var = (hb8) zq5Var.getValue();
            if (hb8Var == null || (r7 = hb8Var.b) == 0) {
                ek1Var3 = rp8.e0(r3) ? ek1Var2 : r3;
                if (ek1Var3 == null) {
                    ek1Var3 = r0;
                }
                if (ek1Var3 != null) {
                    H = um2.h(b33Var, -671339292, R.string.account_auvalys_google, b33Var, false);
                } else {
                    b33Var.b0(-671341772);
                    b33Var.q(false);
                    H = ek1Var3;
                }
                boolean zO0 = tt3.o0((Boolean) zq5VarN2.getValue(), Boolean.FALSE);
                boolean z6 = !zO0;
                long j2 = ((k76) b33Var.k(i89.a)).b;
                lq7 lq7VarE = st3.E(b33Var);
                il5 il5Var = il5.b;
                ll5 ll5VarJ0 = rr5.j0(st3.N(il5Var, lq7VarE, false, 14), 0.0f, 0.0f, 0.0f, wp7Var3.h.a() + 24.0f + 0.0f, 7);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.n0();
                } else {
                    b33Var.l(p74.W0);
                }
                nl8.B(b33Var, t.O0, ka1VarA);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                am7.h(0, b33Var);
                hb8 hb8Var2 = (hb8) zq5Var.getValue();
                String str3 = hb8Var2 == null ? hb8Var2.e : null;
                if (r0 == 0) {
                    boolean zEquals = r0.equals(H);
                    String str4 = r0;
                    if (zEquals) {
                        str4 = null;
                    }
                    hb8 hb8Var3 = (hb8) zq5Var.getValue();
                    String str5 = hb8Var3 != null ? hb8Var3.g : null;
                    String str6 = q7Var.a;
                    boolean zBooleanValue = ((Boolean) zq5VarN3.getValue()).booleanValue();
                    Object objP15 = b33Var.P();
                    if (objP15 == obj) {
                        objP15 = new p(zq5Var14, (byte) 15);
                        b33Var.k0(objP15);
                    }
                    Object obj5 = obj;
                    q7 q7Var3 = q7Var;
                    bq bqVar4 = bqVar3;
                    zq5 zq5Var17 = zq5Var;
                    S(H, str3, str4, str5, str6, zBooleanValue, z6, (f13) objP15, b33Var, 12582912);
                    b33Var = b33Var;
                    float f2 = ix6.b;
                    d6.j(b33Var, l68.h(il5Var, f2));
                    y32.c(j2, null, 0.0f, rw.Y(2063912781, new t4((Object) zq5Var9, (Object) zq5Var17, (Object) zq5Var10, (byte) 7), b33Var), b33Var, 3072, 6);
                    if (zO0) {
                        zq5Var2 = zq5Var17;
                        q7Var2 = q7Var3;
                        zq5Var3 = zq5Var15;
                        b2 = 0;
                        b33Var.b0(1032651459);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(1032073898);
                        d6.j(b33Var, l68.h(il5Var, f2));
                        ce1 ce1VarY = rw.Y(1795485714, new gh4(bqVar4, q7Var3, pj8VarV1, zq5Var15, (byte) 2), b33Var);
                        zq5Var2 = zq5Var17;
                        bqVar4 = bqVar4;
                        f2 = f2;
                        q7Var2 = q7Var3;
                        zq5Var3 = zq5Var15;
                        y32.c(j2, null, 0.0f, ce1VarY, b33Var, 3072, 6);
                        b2 = 0;
                        b33Var.q(false);
                    }
                    d6.j(b33Var, l68.h(il5Var, f2));
                    y32.c(j2, null, 0.0f, rw.Y(-10186058, new t50(zq5Var11, zq5Var12, b2), b33Var), b33Var, 3072, 6);
                    b33Var.q(true);
                    if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                        b33Var.b0(-671272993);
                        String str7 = q7Var2.a;
                        Object objP16 = b33Var.P();
                        if (objP16 == obj5) {
                            objP16 = new p(zq5Var3, (byte) 16);
                            b33Var.k0(objP16);
                        }
                        bq bqVar5 = bqVar4;
                        k07.h(bqVar5, str7, (f13) objP16, null, null, b33Var, 392, 24);
                        bqVar = bqVar5;
                        z = false;
                    } else {
                        bqVar = bqVar4;
                        z = false;
                        b33Var.b0(665444813);
                    }
                    b33Var.q(z);
                    if (((Boolean) zq5Var14.getValue()).booleanValue()) {
                        b33Var.b0(665477084);
                        b33Var.b0(-671268638);
                        jk4 jk4VarI = r55.I();
                        String strI = un9.i(R.string.profile_pick_photo, b33Var);
                        boolean zG = b33Var.g(f13Var);
                        Object objP17 = b33Var.P();
                        if (zG || objP17 == obj5) {
                            objP17 = new u50(f13Var, (byte) 0);
                            b33Var.k0(objP17);
                        }
                        jk4VarI.add(new h38(strI, null, false, null, (f13) objP17, 62));
                        hb8 hb8Var4 = (hb8) zq5Var2.getValue();
                        if ((hb8Var4 != null ? hb8Var4.g : null) != null) {
                            b33Var.b0(-2143512409);
                            String strI2 = un9.i(R.string.profile_remove_photo, b33Var);
                            boolean zI5 = b33Var.i(bqVar);
                            Object objP18 = b33Var.P();
                            if (zI5 || objP18 == obj5) {
                                objP18 = new p8(bqVar, (byte) 5);
                                b33Var.k0(objP18);
                            }
                            jk4VarI.add(new h38(strI2, null, false, null, (f13) objP18, 58));
                            z5 = false;
                        } else {
                            z5 = false;
                            b33Var.b0(-2024265683);
                        }
                        b33Var.q(z5);
                        jk4 jk4VarA = r55.A(jk4VarI);
                        b33Var.q(z5);
                        Object objP19 = b33Var.P();
                        if (objP19 == obj5) {
                            objP19 = new p(zq5Var14, (byte) 17);
                            b33Var.k0(objP19);
                        }
                        n62.c(null, jk4VarA, (f13) objP19, null, b33Var, 3078, 18);
                        b33Var = b33Var;
                        b33Var.q(false);
                    } else {
                        b33Var.b0(665862445);
                        b33Var.q(false);
                    }
                    if (((Boolean) zq5Var9.getValue()).booleanValue()) {
                        b33Var.b0(-671256543);
                        hb8 hb8Var5 = (hb8) zq5Var2.getValue();
                        String str8 = (hb8Var5 == null || (str = hb8Var5.b) == null) ? r3 : str;
                        Object objP20 = b33Var.P();
                        if (objP20 == obj5) {
                            objP20 = new p(zq5Var9, (byte) 20);
                            b33Var.k0(objP20);
                        }
                        c0a.b(bqVar, str8, (f13) objP20, b33Var, 392);
                        z2 = false;
                    } else {
                        z2 = false;
                        b33Var.b0(665956685);
                    }
                    b33Var.q(z2);
                    if (((Boolean) zq5Var10.getValue()).booleanValue()) {
                        b33Var.b0(665989669);
                        Object objP21 = b33Var.P();
                        if (objP21 == obj5) {
                            objP21 = new p(zq5Var10, (byte) 24);
                            b33Var.k0(objP21);
                        }
                        f13 f13Var2 = (f13) objP21;
                        Object objP22 = b33Var.P();
                        if (objP22 == obj5) {
                            objP22 = new p(zq5Var10, (byte) 25);
                            b33Var.k0(objP22);
                        }
                        wp7Var2 = wp7Var;
                        obj2 = obj5;
                        z3 = z2;
                        bqVar2 = bqVar;
                        zq5Var4 = zq5Var12;
                        context = context3;
                        zq5Var5 = zq5Var11;
                        c0a.e(bqVar2, rn9.Z, f13Var2, (f13) objP22, b33Var, 3512);
                        b33Var.q(z3);
                    } else {
                        wp7Var2 = wp7Var;
                        obj2 = obj5;
                        z3 = z2;
                        bqVar2 = bqVar;
                        zq5Var4 = zq5Var12;
                        context = context3;
                        zq5Var5 = zq5Var11;
                        b33Var.b0(666181869);
                        b33Var.q(z3);
                    }
                    if (((Boolean) zq5Var5.getValue()).booleanValue()) {
                        b33Var.b0(666230911);
                        String strI3 = un9.i(R.string.account_auvalys_sign_out_question, b33Var);
                        String strI4 = un9.i(R.string.account_auvalys_sign_out_message, b33Var);
                        String strI5 = un9.i(R.string.account_auvalys_sign_out, b33Var);
                        boolean zI6 = b33Var.i(bqVar2) | b33Var.i(context);
                        Object objP23 = b33Var.P();
                        if (zI6 || objP23 == obj2) {
                            objP23 = new b20(bqVar2, context, (byte) 3);
                            b33Var.k0(objP23);
                        }
                        f13 f13Var3 = (f13) objP23;
                        Object objP24 = b33Var.P();
                        if (objP24 == obj2) {
                            objP24 = new p(zq5Var5, (byte) 26);
                            b33Var.k0(objP24);
                        }
                        f13 f13Var4 = (f13) objP24;
                        b33 b33Var2 = b33Var;
                        context2 = context;
                        obj3 = obj2;
                        z4 = z3;
                        zq5Var6 = zq5Var4;
                        s22.d(strI3, strI4, f13Var3, f13Var4, strI5, null, true, b33Var2, 1575936, 160);
                        b33Var = b33Var2;
                        b33Var.q(z4);
                    } else {
                        context2 = context;
                        obj3 = obj2;
                        z4 = z3;
                        zq5Var6 = zq5Var4;
                        b33Var.b0(666803853);
                        b33Var.q(z4);
                    }
                    if (((Boolean) zq5Var6.getValue()).booleanValue()) {
                        b33Var.b0(666865884);
                        String strI6 = un9.i(R.string.account_auvalys_delete_question, b33Var);
                        String strI7 = un9.i(R.string.account_auvalys_delete_message, b33Var);
                        String strI8 = un9.i(R.string.account_auvalys_delete_confirm, b33Var);
                        boolean zI7 = b33Var.i(bqVar2) | b33Var.i(context2);
                        Object objP25 = b33Var.P();
                        if (zI7 || objP25 == obj3) {
                            zq5Var7 = zq5Var13;
                            objP25 = new eb(bqVar2, zq5Var7, context2);
                            b33Var.k0(objP25);
                        } else {
                            zq5Var7 = zq5Var13;
                        }
                        f13 f13Var5 = (f13) objP25;
                        Object objP26 = b33Var.P();
                        if (objP26 == obj3) {
                            objP26 = new p(zq5Var6, (byte) 27);
                            b33Var.k0(objP26);
                        }
                        b33 b33Var3 = b33Var;
                        s22.d(strI6, strI7, f13Var5, (f13) objP26, strI8, null, true, b33Var3, 1575936, 160);
                        b33Var = b33Var3;
                        b33Var.q(z4);
                    } else {
                        zq5Var7 = zq5Var13;
                        b33Var.b0(667749229);
                        b33Var.q(z4);
                    }
                    if (((Boolean) zq5Var7.getValue()).booleanValue()) {
                        b33Var.b0(-671195678);
                        v62.o(un9.i(R.string.account_auvalys_deleting, b33Var), null, null, null, null, b33Var, 432, 24);
                    } else {
                        b33Var.b0(667844461);
                    }
                    b33Var.q(z4);
                }
            } else {
                boolean zE0 = rp8.e0(r7);
                ek1Var3 = r7;
                if (zE0) {
                    ek1Var3 = ek1Var2;
                }
                if (ek1Var3 == null) {
                }
                if (ek1Var3 != null) {
                }
                boolean zO02 = tt3.o0((Boolean) zq5VarN2.getValue(), Boolean.FALSE);
                boolean z62 = !zO02;
                long j22 = ((k76) b33Var.k(i89.a)).b;
                lq7 lq7VarE2 = st3.E(b33Var);
                il5 il5Var2 = il5.b;
                ll5 ll5VarJ02 = rr5.j0(st3.N(il5Var2, lq7VarE2, false, 14), 0.0f, 0.0f, 0.0f, wp7Var3.h.a() + 24.0f + 0.0f, 7);
                ka1 ka1VarA2 = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ02);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                }
                nl8.B(b33Var, t.O0, ka1VarA2);
                nl8.B(b33Var, t.N0, sb6VarM2);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode2));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB2);
                am7.h(0, b33Var);
                hb8 hb8Var22 = (hb8) zq5Var.getValue();
                if (hb8Var22 == null) {
                }
                if (r0 == 0) {
                }
            }
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new h(wp7Var2, i2, (byte) 8);
        }
    }

    public static final void c0(final int i2, final f13 f13Var, final f13 f13Var2, final long j2, final String str, final f13 f13Var3, final ll5 ll5Var, lf1 lf1Var, final int i3) {
        b33 b33Var;
        int i4;
        il5 il5Var;
        ne1 ne1Var;
        f13Var.getClass();
        f13Var2.getClass();
        str.getClass();
        f13Var3.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1284468582);
        int i5 = i3 | (b33Var2.e(i2) ? 4 : 2) | (b33Var2.f(j2) ? 2048 : 1024) | (b33Var2.g(str) ? 16384 : 8192) | (b33Var2.i(f13Var3) ? 131072 : 65536) | (b33Var2.g(ll5Var) ? 1048576 : 524288);
        if (b33Var2.S(i5 & 1, (599187 & i5) != 599186)) {
            ll5 ll5VarF = l68.f(ll5Var, 1.0f);
            WeakHashMap weakHashMap = f0a.v;
            ll5 ll5VarG0 = rr5.g0(sg0.r0(ll5VarF, lp8.c(b33Var2).g), 14.0f, 8.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var2, ne1Var2, ka1VarA);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var2, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var2, ne1Var4, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var2, ne1Var5, ll5VarB);
            il5 il5Var2 = il5.b;
            ll5 ll5VarH = l68.h(l68.f(il5Var2, 1.0f), 3.0f);
            int i6 = i5 & 7168;
            boolean z2 = (i6 == 2048) | ((i5 & 14) == 4);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (z2 || objP == zh0Var) {
                i4 = i5;
                il5Var = il5Var2;
                ne1Var = ne1Var3;
                h13 h13Var = new h13() { // from class: j97
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        long j3;
                        n92 n92Var = (n92) obj;
                        n92Var.getClass();
                        float fD0 = n92Var.D0(4.0f);
                        char c2 = ' ';
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32));
                        int i7 = i2;
                        float f2 = (fIntBitsToFloat - ((i7 - 1) * fD0)) / i7;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                        float f3 = fIntBitsToFloat2 / 2.0f;
                        long jFloatToRawIntBits = (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
                        int iIntValue = ((Number) f13Var.a()).intValue();
                        float fFloatValue = ((Number) f13Var2.a()).floatValue();
                        long j4 = j2;
                        long jC = p81.c(j4, 0.25f);
                        int i8 = 0;
                        while (i8 < i7) {
                            float f4 = (f2 + fD0) * i8;
                            char c3 = c2;
                            int i9 = i7;
                            int i10 = i8;
                            n92 n92Var2 = n92Var;
                            long j5 = j4;
                            int i11 = iIntValue;
                            long j6 = jC;
                            n92.M(n92Var2, j6, (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(f4) << c3), (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(f2) << c3), jFloatToRawIntBits, null, 0.0f, 240);
                            float f5 = i10 < i11 ? 1.0f : i10 == i11 ? fFloatValue : 0.0f;
                            if (f5 > 0.0f) {
                                long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f4) << c3) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
                                float f6 = f5 * f2;
                                if (f6 < fIntBitsToFloat2) {
                                    f6 = fIntBitsToFloat2;
                                }
                                long jFloatToRawIntBits3 = (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(f6) << c3);
                                j3 = j5;
                                n92.M(n92Var2, j3, jFloatToRawIntBits2, jFloatToRawIntBits3, jFloatToRawIntBits, null, 0.0f, 240);
                            } else {
                                j3 = j5;
                            }
                            j4 = j3;
                            iIntValue = i11;
                            i7 = i9;
                            jC = j6;
                            c2 = c3;
                            n92Var = n92Var2;
                            i8 = i10 + 1;
                        }
                        return dj9.a;
                    }
                };
                b33Var2.k0(h13Var);
                objP = h13Var;
            } else {
                i4 = i5;
                il5Var = il5Var2;
                ne1Var = ne1Var3;
            }
            l80.a(ll5VarH, (h13) objP, b33Var2, 6);
            d6.j(b33Var2, l68.h(il5Var, 12.0f));
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, il5Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var2, el7VarA);
            nl8.B(b33Var2, ne1Var, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var5, ll5VarB2);
            ll5 ll5VarM = l68.m(il5Var, 22.0f);
            boolean z3 = i6 == 2048;
            Object objP2 = b33Var2.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new y5(j2, (byte) 18);
                b33Var2.k0(objP2);
            }
            l80.a(ll5VarM, (h13) objP2, b33Var2, 6);
            d6.j(b33Var2, l68.o(il5Var, 8.0f));
            ax2 ax2Var = ax2.l0;
            ax2Var.getClass();
            ne1 ne1Var6 = ne1Var;
            il5 il5Var3 = il5Var;
            z69.b(str, new e84(1.0f, true), j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, new b89(0L, hk8.h(15), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 20.7f), null, 16646105), b33Var2, ((i4 >> 12) & 14) | ((i4 >> 3) & 896), 24960, 110584);
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP3;
            ll5 ll5VarY = eh9.Y(bi1.h(rr5.B(t32.Q(l68.m(il5Var3, 36.0f), aq5Var, 0.92f, b33Var2, 438), hk7.a), p81.c(j2, 0.14f), oz.z), aq5Var, li7.a(false, 0.0f, j2, null, 251), false, null, null, f13Var3, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarY);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var2, b85VarC);
            nl8.B(b33Var2, ne1Var6, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var5, ll5VarB3);
            hl3 hl3Var = tq1.e;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var, "close"), un9.i(R.string.you_close, b33Var2), l68.m(il5Var3, 18.0f), j2, b33Var2, i6 | 384, 0);
            b33Var = b33Var2;
            u06.w(b33Var, true, true, true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(i2, f13Var, f13Var2, j2, str, f13Var3, ll5Var, i3) { // from class: m97
                public final /* synthetic */ int X;
                public final /* synthetic */ f13 Y;
                public final /* synthetic */ f13 Z;
                public final /* synthetic */ long h0;
                public final /* synthetic */ String i0;
                public final /* synthetic */ f13 j0;
                public final /* synthetic */ ll5 k0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(433);
                    s38.c0(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final long c1(long j2) {
        ww1 ww1Var = ta2.Y;
        boolean z = j2 > 0;
        if (z) {
            return ta2.d(ta2.g(j2, o32.c0(999999L, xa2.NANOSECONDS)));
        }
        if (!z) {
            return 0L;
        }
        k91.d();
        return 0L;
    }

    public static final void d(final long j2, final long j3, final int i2, final ll5 ll5Var, final int i3, String str, lf1 lf1Var, final int i4) {
        int i5;
        final String str2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(890972867);
        if ((i4 & 6) == 0) {
            i5 = (b33Var.f(j2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= b33Var.f(j3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= b33Var.e(i2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= b33Var.e(i3) ? 16384 : 8192;
        }
        int i6 = i5 | 196608;
        if (b33Var.S(i6 & 1, (74899 & i6) != 74898)) {
            final l79 l79VarH = qp8.h(0, 0, 1, b33Var);
            st3.c(ll5Var, null, rw.Y(-188042707, new x13() { // from class: z87
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    qe0 qe0Var = (qe0) obj;
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    qe0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                    }
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                        int iH = qi1.h(qe0Var.b);
                        long j4 = j2;
                        boolean zF = b33Var2.f(j4) | b33Var2.g("");
                        Object objP = b33Var2.P();
                        Object obj4 = kf1.a;
                        if (zF || objP == obj4) {
                            objP = NumberFormat.getIntegerInstance().format(j4) + "";
                            b33Var2.k0(objP);
                        }
                        String str3 = (String) objP;
                        boolean zG = b33Var2.g(str3) | b33Var2.e(iH);
                        Object objP2 = b33Var2.P();
                        if (zG || objP2 == obj4) {
                            sw8 sw8Var = f87.a;
                            int i7 = i2;
                            b89 b89VarC = f87.c(0.84f, i7);
                            while (i7 > 40 && ((int) (l79.a(l79VarH, str3, b89VarC, 0L, 1020).c >> 32)) > iH) {
                                i7 -= 6;
                                sw8 sw8Var2 = f87.a;
                                b89VarC = f87.c(0.84f, i7);
                            }
                            b33Var2.k0(b89VarC);
                            objP2 = b89VarC;
                        }
                        b89 b89Var = (b89) objP2;
                        Object objP3 = b33Var2.P();
                        if (objP3 == obj4) {
                            objP3 = NumberFormat.getIntegerInstance();
                            b33Var2.k0(objP3);
                        }
                        Object obj5 = (NumberFormat) objP3;
                        boolean zI = b33Var2.i(obj5) | b33Var2.g("");
                        Object objP4 = b33Var2.P();
                        if (zI || objP4 == obj4) {
                            objP4 = new xn6(obj5, (byte) 13);
                            b33Var2.k0(objP4);
                        }
                        sa7.a(j4, b89Var, j3, null, i3, 1300, (h13) objP4, null, b33Var2, 196608);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, ((i6 >> 9) & 14) | 3072, 6);
            str2 = "";
        } else {
            b33Var.V();
            str2 = str;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: c97
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    s38.d(j2, j3, i2, ll5Var, i3, str2, (lf1) obj, o42.t0(i4 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void d0(ta7 ta7Var, lf1 lf1Var, int i2) {
        int i3;
        byte b2;
        ma1 ma1Var = ma1.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-766422677);
        if ((i2 & 6) == 0) {
            i3 = i2 | (b33Var.g(ma1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(ta7Var) : b33Var.i(ta7Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            o97 o97Var = ta7Var.e;
            l87 l87Var = ta7Var.b;
            final long jC = o97.c(D0(o97Var, v87.m0)) << 32;
            E(un9.i(R.string.recap_longest_streak, b33Var), ta7Var.c, jC, 0L, b33Var, 0);
            il5 il5Var = il5.b;
            d6.j(b33Var, ma1Var.a(il5Var, 1.0f, true));
            d(l87Var.h, jC, 220, sa7.e(l68.f(il5Var, 1.0f), 280, 0.0f, b33Var, 438, 4), 320, null, b33Var, 24960);
            String strF1 = f1(un9.i(R.string.recap6_days_in_a_row, b33Var));
            sw8 sw8Var = f87.a;
            z69.b(strF1, sa7.e(il5Var, 780, 6.0f, b33Var, 438, 4), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.a(0.16f, 18), b33Var, 0, 0, 131064);
            d6.j(b33Var, l68.h(il5Var, 24.0f));
            final um umVarH = sa7.h(580, 1100, 54, b33Var);
            int i4 = l87Var.h;
            final int i5 = i4 <= 35 ? i4 : 0;
            final int i6 = (i5 + 6) / 7;
            st3.c(l68.f(il5Var, 1.0f), null, rw.Y(1388821077, new x13() { // from class: x87
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    qe0 qe0Var = (qe0) obj;
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    qe0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                    }
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final float f2 = ((d72) bd1.L0(new d72((((qe0Var.d() - 36.0f) + 0.0f) / 7.0f) + 0.0f), new d72(30.0f))).X;
                        ll5 ll5VarO = l68.o(il5.b, (7.0f * f2) + 0.0f + 36.0f + 0.0f);
                        int i7 = i6;
                        ll5 ll5VarH = l68.h(ll5VarO, (6.0f * (i7 - 1 >= 0 ? r13 : 0)) + 0.0f + (i7 * f2) + 0.0f + 0.0f);
                        boolean zD = b33Var2.d(f2);
                        final int i8 = i5;
                        boolean zE = zD | b33Var2.e(i8);
                        final um umVar = umVarH;
                        boolean zI = zE | b33Var2.i(umVar);
                        final long j2 = jC;
                        boolean zF = b33Var2.f(j2) | zI;
                        Object objP = b33Var2.P();
                        if (zF || objP == kf1.a) {
                            h13 h13Var = new h13() { // from class: d97
                                @Override // defpackage.h13
                                public final Object b(Object obj4) {
                                    ni0 ni0Var = (ni0) obj4;
                                    ni0Var.getClass();
                                    final float fA = ni0Var.a() * f2;
                                    final float fA2 = ni0Var.a() * 6.0f;
                                    final int i9 = i8;
                                    final um umVar2 = umVar;
                                    final long j3 = j2;
                                    return ni0Var.d(new h13() { // from class: i97
                                        @Override // defpackage.h13
                                        public final Object b(Object obj5) {
                                            n92 n92Var = (n92) obj5;
                                            n92Var.getClass();
                                            int i10 = i9;
                                            int iFloatValue = (int) (((Number) umVar2.e()).floatValue() * i10);
                                            if (iFloatValue <= i10) {
                                                i10 = iFloatValue;
                                            }
                                            for (int i11 = 0; i11 < i10; i11++) {
                                                n92.I0(n92Var, j3, (Float.floatToRawIntBits((i11 / 7) * r3) & 4294967295L) | (Float.floatToRawIntBits((i11 % 7) * (fA2 + fA)) << 32), (Float.floatToRawIntBits(r2) & 4294967295L) | (Float.floatToRawIntBits(r2) << 32), 0.0f, null, 0, 120);
                                            }
                                            return dj9.a;
                                        }
                                    });
                                }
                            };
                            b33Var2.k0(h13Var);
                            objP = h13Var;
                        }
                        d6.j(b33Var2, y06.L(ll5VarH, (h13) objP));
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 3078, 6);
            d6.j(b33Var, l68.h(il5Var, 16.0f));
            int i7 = l87Var.g;
            String strH = un9.h(R.plurals.recap_days_listened, i7, new Object[]{Integer.valueOf(i7)}, b33Var);
            ax2 ax2Var = ax2.l0;
            ax2Var.getClass();
            z69.b(strH, sa7.e(il5Var, 1080, 0.0f, b33Var, 54, 6), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(16), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 22.08f), null, 16646105), b33Var, 0, 0, 131064);
            b33Var = b33Var;
            b2 = 1;
            d6.j(b33Var, ma1Var.a(il5Var, 0.6f, true));
        } else {
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w87(ta7Var, i2, b2);
        }
    }

    public static String d1(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            if (L0(str.charAt(i2))) {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (L0(c2)) {
                        charArray[i2] = (char) (c2 ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    public static final void e(String str, ll5 ll5Var, lf1 lf1Var, int i2) {
        zb7 zb7VarU;
        tb3 tb3Var;
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1926555209);
        int i3 = (b33Var.g(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (!b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            b33Var.V();
        } else {
            if (str == null) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    tb3Var = new tb3(str, ll5Var, i2, b2);
                    zb7VarU.d = tb3Var;
                }
                return;
            }
            k02.a(str, ll5Var, ((Boolean) y76.D((Context) b33Var.k(ch.b)).e.T0(cz4.s)).booleanValue() ? kj1.a : kj1.b, b33Var, ((i3 << 3) & 896) | (i3 & 14) | 48);
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            tb3Var = new tb3(str, ll5Var, i2, b3);
            zb7VarU.d = tb3Var;
        }
    }

    public static final void e0(c21 c21Var, u45 u45Var, long j2, long j3, ll5 ll5Var, h13 h13Var, lf1 lf1Var, int i2) {
        int i3;
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1099463196);
        int i4 = i2 | (b33Var.i(c21Var) ? 4 : 2) | (b33Var.g(u45Var) ? 32 : 16) | (b33Var.f(j2) ? 256 : 128) | (b33Var.f(j3) ? 2048 : 1024) | (b33Var.i(h13Var) ? 131072 : 65536);
        if (b33Var.S(i4 & 1, (74899 & i4) != 74898)) {
            l79 l79VarH = qp8.h(32, 6, 0, b33Var);
            b89 b89Var = new b89(0L, hk8.h(15), ax2.l0, ((dh9) b33Var.k(i89.b)).b.a.f, 0L, null, 0, 0L, null, 16777177);
            int i5 = i4 & 14;
            boolean z = i5 == 4 || b33Var.g(c21Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new HashMap();
                b33Var.k0(objP);
            }
            HashMap map = (HashMap) objP;
            int i6 = i4 & 112;
            boolean z2 = (i6 == 32) | (i5 == 4 || b33Var.i(c21Var)) | ((i4 & 458752) == 131072);
            Object objP2 = b33Var.P();
            if (z2 || objP2 == zh0Var) {
                objP2 = new r01(u45Var, c21Var, h13Var, (byte) 0);
                b33Var.k0(objP2);
            }
            ll5 ll5VarB = xt8.b(ll5Var, c21Var, (PointerInputEventHandler) objP2);
            boolean zI = (i6 == 32) | (i5 == 4 || b33Var.i(c21Var)) | ((i4 & 7168) == 2048) | ((i4 & 896) == 256) | b33Var.i(map) | b33Var.g(l79VarH) | b33Var.g(b89Var);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                i3 = 0;
                ll5Var2 = ll5VarB;
                o01 o01Var = new o01(u45Var, c21Var, j3, j2, map, l79VarH, b89Var);
                b33Var.k0(o01Var);
                objP3 = o01Var;
            } else {
                ll5Var2 = ll5VarB;
                i3 = 0;
            }
            l80.a(ll5Var2, (h13) objP3, b33Var, i3);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l88(c21Var, u45Var, j2, j3, ll5Var, h13Var, i2);
        }
    }

    public static String e1(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i2] = (char) (c2 ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(String str, String str2, v13 v13Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2, int i3) {
        String str3;
        int i4;
        int i5;
        f13 f13Var3;
        int i6;
        int i7;
        f13 f13Var4;
        int i8;
        v13 v13Var2;
        String str4;
        f13 f13Var5;
        zb7 zb7VarU;
        f13 f13Var6;
        ll5 ll5VarY;
        ?? r9;
        String str5;
        v13 v13Var3;
        ne1 ne1Var;
        ne1 ne1Var2;
        fl7 fl7Var;
        mb0 mb0Var;
        il5 il5Var;
        us usVar;
        Object obj;
        boolean z;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-997126708);
        int i9 = (b33Var.g(str) ? 4 : 2) | i2;
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 = i9 | 48;
            str3 = str2;
        } else {
            str3 = str2;
            i4 = i9 | (b33Var.g(str3) ? 32 : 16);
        }
        int i11 = i3 & 4;
        if (i11 == 0) {
            if ((i2 & 384) == 0) {
                i4 |= b33Var.i(v13Var) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i6 = i4 | 3072;
                f13Var3 = f13Var;
            } else {
                f13Var3 = f13Var;
                i6 = i4 | (b33Var.i(f13Var3) ? 2048 : 1024);
            }
            i7 = i3 & 16;
            if (i7 == 0) {
                i8 = i6 | 24576;
                f13Var4 = f13Var2;
            } else {
                f13Var4 = f13Var2;
                i8 = i6 | (b33Var.i(f13Var4) ? 16384 : 8192);
            }
            if (b33Var.S(i8 & 1, (i8 & 9363) == 9362)) {
                b33Var.V();
                v13Var2 = v13Var;
                str4 = str3;
                f13Var5 = f13Var4;
            } else {
                String str6 = i10 != 0 ? null : str3;
                v13 v13Var4 = i11 != 0 ? null : v13Var;
                f13 f13Var7 = i5 != 0 ? null : f13Var3;
                f13 f13Var8 = i7 != 0 ? null : f13Var4;
                k76 k76Var = (k76) b33Var.k(i89.a);
                Object objP = b33Var.P();
                Object obj2 = kf1.a;
                if (objP == obj2) {
                    objP = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP;
                zq5 zq5VarO = w22.o(aq5Var, b33Var, 6);
                String strI = un9.i(R.string.see_all, b33Var);
                il5 il5Var2 = il5.b;
                ll5 ll5VarI0 = rr5.i0(l68.f(il5Var2, 1.0f), 20.0f, 28.0f, 20.0f, 12.0f);
                mb0 mb0Var2 = t.t0;
                us usVar2 = rw.c;
                int i12 = i8;
                el7 el7VarA = cl7.a(usVar2, mb0Var2, b33Var, 48);
                String str7 = str6;
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
                ff1.l.getClass();
                b33Var.e0();
                boolean z2 = b33Var.T;
                do3 do3Var = p74.W0;
                if (z2) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                ne1 ne1Var3 = t.O0;
                nl8.B(b33Var, ne1Var3, el7VarA);
                ne1 ne1Var4 = t.N0;
                nl8.B(b33Var, ne1Var4, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var5 = t.P0;
                nl8.B(b33Var, ne1Var5, numValueOf);
                nl8.y(b33Var);
                ne1 ne1Var6 = t.M0;
                nl8.B(b33Var, ne1Var6, ll5VarB);
                gl7 gl7Var = gl7.a;
                f13 f13Var9 = f13Var7;
                k76 k76Var2 = k76Var;
                ll5 ll5VarA = gl7Var.a(il5Var2, 1.0f, true);
                if (f13Var8 != null) {
                    b33Var.b0(1845545964);
                    boolean zG = b33Var.g(zq5VarO);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == obj2) {
                        objP2 = new lq(zq5VarO, (byte) 8);
                        b33Var.k0(objP2);
                    }
                    ll5VarY = eh9.Y(yd5.C(il5Var2, (h13) objP2), aq5Var, null, false, strI, new zi7(0), f13Var8, 4);
                    f13Var6 = f13Var8;
                    b33Var.q(false);
                } else {
                    f13Var6 = f13Var8;
                    b33Var.b0(1845813122);
                    b33Var.q(false);
                    ll5VarY = il5Var2;
                }
                ll5 ll5VarC = ll5VarA.c(ll5VarY);
                el7 el7VarA2 = cl7.a(usVar2, mb0Var2, b33Var, 48);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var3, el7VarA2);
                nl8.B(b33Var, ne1Var4, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var5, b33Var);
                nl8.B(b33Var, ne1Var6, ll5VarB2);
                if (v13Var4 != null) {
                    b33Var.b0(827093671);
                    v13Var4.l(b33Var, Integer.valueOf((i12 >> 6) & 14));
                    d6.j(b33Var, l68.o(il5Var2, 12.0f));
                    r9 = 0;
                    b33Var.q(false);
                } else {
                    r9 = 0;
                    b33Var.b0(827177278);
                    b33Var.q(false);
                }
                ll5 ll5VarA2 = gl7Var.a(il5Var2, 1.0f, r9);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, r9);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarA2);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var3, ka1VarA);
                nl8.B(b33Var, ne1Var4, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var5, b33Var);
                nl8.B(b33Var, ne1Var6, ll5VarB3);
                if (str7 == null || str7.length() == 0) {
                    str5 = str7;
                    v13Var3 = v13Var4;
                    ne1Var = ne1Var6;
                    ne1Var2 = ne1Var5;
                    fl7Var = gl7Var;
                    mb0Var = mb0Var2;
                    il5Var = il5Var2;
                    usVar = usVar2;
                    obj = obj2;
                    z = false;
                    b33Var.b0(-1390562540);
                } else {
                    b33Var.b0(-1390653835);
                    il5Var = il5Var2;
                    v13Var3 = v13Var4;
                    obj = obj2;
                    fl7Var = gl7Var;
                    k76Var2 = k76Var2;
                    mb0Var = mb0Var2;
                    usVar = usVar2;
                    ne1Var2 = ne1Var5;
                    ne1Var = ne1Var6;
                    z = false;
                    z69.b(str7, null, k76Var2.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).l, b33Var, (i12 >> 3) & 14, 24960, 110586);
                    str5 = str7;
                    b33Var = b33Var;
                }
                b33Var.q(z);
                el7 el7VarA3 = cl7.a(usVar, mb0Var, b33Var, 48);
                int iHashCode4 = Long.hashCode(b33Var.U);
                sb6 sb6VarM4 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, il5Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var3, el7VarA3);
                nl8.B(b33Var, ne1Var4, sb6VarM4);
                fo0.t(iHashCode4, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB4);
                b89 b89Var = ((dh9) b33Var.k(i89.b)).b;
                boolean zG2 = b33Var.g(b89Var);
                Object objP3 = b33Var.P();
                if (zG2 || objP3 == obj) {
                    objP3 = b89.a(b89Var, 0L, hk8.h(22), null, null, null, null, hk8.g(-0.3d), null, 0, hk8.h(28), null, 0, 16646013);
                    b33Var.k0(objP3);
                }
                k76 k76Var3 = k76Var2;
                b33 b33Var2 = b33Var;
                z69.b(str, fl7Var.a(il5Var, 1.0f, z), k76Var3.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, (b89) objP3, b33Var2, i12 & 14, 24960, 110584);
                b33Var = b33Var2;
                if (f13Var6 != null) {
                    b33Var.b0(1998157617);
                    e86 e86Var = di3.a;
                    fi3.a(wl1.f(null, "chevron_right"), null, l68.m(rr5.j0(il5Var, 2.0f, 0.0f, 0.0f, 0.0f, 14), 22.0f), k76Var3.f, b33Var, 432, 0);
                } else {
                    b33Var.b0(1998256600);
                }
                b33Var.q(z);
                u06.w(b33Var, true, true, true);
                if (f13Var9 != null) {
                    fo0.s(12.0f, 1846732768, b33Var, b33Var, il5Var);
                    f13Var3 = f13Var9;
                    P(f13Var3, b33Var, (i12 >> 9) & 14);
                    b33Var.q(z);
                } else {
                    f13Var3 = f13Var9;
                    b33Var.b0(1846819258);
                    b33Var.q(z);
                }
                b33Var.q(true);
                v13Var2 = v13Var3;
                f13Var5 = f13Var6;
                str4 = str5;
            }
            f13 f13Var10 = f13Var3;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new xp1(str, str4, v13Var2, f13Var10, f13Var5, i2, i3, (byte) 1);
                return;
            }
            return;
        }
        i4 |= 384;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        if (b33Var.S(i8 & 1, (i8 & 9363) == 9362)) {
        }
        f13 f13Var102 = f13Var3;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void f0(String str, String str2, long j2, lf1 lf1Var, int i2) {
        String str3;
        int i3;
        long j3;
        b33 b33Var;
        zb7 zb7VarU;
        g97 g97Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1658577430);
        if ((i2 & 6) == 0) {
            str3 = str;
            i3 = (b33Var2.g(str3) ? 4 : 2) | i2;
        } else {
            str3 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            j3 = j2;
            i3 |= b33Var2.f(j3) ? 256 : 128;
        } else {
            j3 = j2;
        }
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            b89 b89VarR = s57.r(14, ax2.j0);
            if (str3.length() == 0) {
                b33Var2.b0(-1376323602);
                z69.b(str2, null, j3, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarR, b33Var2, ((i3 >> 3) & 14) | (i3 & 896), 27648, 106490);
                b33Var2.q(false);
                zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    g97Var = new g97(str3, str2, j2, i2, (byte) 0);
                    zb7VarU.d = g97Var;
                }
                return;
            }
            b33Var2.b0(-1376221736);
            b33Var2.q(false);
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = th.k;
                b33Var2.k0(objP);
            }
            b85 b85Var = (b85) objP;
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, il5.b);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85Var);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            int i4 = i3 & 896;
            z69.b(str, null, j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89VarR, b33Var2, i3 & 910, 24960, 110586);
            z69.b("  ·  ", null, j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarR, b33Var2, i4 | 6, 27648, 106490);
            z69.b(str2, null, j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarR, b33Var2, ((i3 >> 3) & 14) | i4, 27648, 106490);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            g97Var = new g97(str, str2, j2, i2, (byte) 1);
            zb7VarU.d = g97Var;
        }
    }

    public static final String f1(String str) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        return upperCase;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v29 */
    public static final void g(oc9 oc9Var, ny3 ny3Var, List list, boolean z, lf1 lf1Var, int i2) {
        b33 b33Var;
        il5 il5Var;
        pj8 pj8Var;
        String str;
        ?? r10;
        oc9Var.getClass();
        String str2 = oc9Var.a;
        ny3Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1055304756);
        int i3 = i2 | (b33Var2.i(oc9Var) ? 4 : 2) | (b33Var2.g(ny3Var) ? 32 : 16) | (b33Var2.g(list) ? 256 : 128) | (b33Var2.h(z) ? 2048 : 1024);
        if (b33Var2.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var2.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            dl7 dl7Var = (dl7) b33Var2.k(bl7.a);
            int i4 = i3 & 14;
            pj8 pj8VarU0 = U0(oc9Var, b33Var2, i4);
            String strT0 = T0(oc9Var, 48.0f, b33Var2, i4 | 48);
            boolean zG = b33Var2.g(oc9Var);
            Object objP2 = b33Var2.P();
            if (zG || objP2 == zh0Var) {
                List list2 = oc9Var.c;
                ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fv) it.next()).a);
                }
                String strN = y76.N(arrayList);
                if (strN.length() <= 0) {
                    strN = null;
                }
                String strL = nc1.l(oc9Var.e);
                objP2 = i81.Q0(rt.J0(new String[]{strN, strL.length() > 0 ? strL : null}), " • ", null, null, null, 62);
                b33Var2.k0(objP2);
            }
            String str3 = (String) objP2;
            boolean zI = b33Var2.i(oc9Var);
            Object objP3 = b33Var2.P();
            if (zI || objP3 == zh0Var) {
                objP3 = new nb1(oc9Var, zq5Var, (byte) 1);
                b33Var2.k0(objP3);
            }
            f13 f13Var = (f13) objP3;
            il5 il5Var2 = il5.b;
            ll5 ll5VarH = l68.h(l68.f(il5Var2, 1.0f), 64.0f);
            boolean zG2 = ((i3 & 112) == 32) | b33Var2.g(pj8VarU0) | b33Var2.i(oc9Var) | ((i3 & 896) == 256);
            Object objP4 = b33Var2.P();
            if (zG2 || objP4 == zh0Var) {
                il5Var = il5Var2;
                pj8Var = pj8VarU0;
                str = strT0;
                y40 y40Var = new y40((Object) ny3Var, (Object) oc9Var, (Object) list, (Object) pj8Var, (byte) 11);
                b33Var2.k0(y40Var);
                objP4 = y40Var;
            } else {
                il5Var = il5Var2;
                pj8Var = pj8VarU0;
                str = strT0;
            }
            il5 il5Var3 = il5Var;
            String str4 = str;
            ll5 ll5VarV0 = v0(ll5VarH, 0.98f, f13Var, (f13) objP4, b33Var2, 54, 0);
            mb0 mb0Var = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarV0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            pj8 pj8Var2 = pj8Var;
            ll5 ll5VarH2 = bi1.h(rr5.B(l68.m(il5Var3, 48.0f), te3.e), x0(b33Var2), oz.z);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH2);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            e(str4, l68.c, b33Var2, 48);
            if (((Boolean) pj8Var2.getValue()).booleanValue()) {
                b33Var2.b0(490932680);
                gf8.a(pe0.a, yw5.b(), b33Var2, 6);
                r10 = 0;
            } else {
                r10 = 0;
                b33Var2.b0(-1960927272);
            }
            b33Var2.q(r10);
            b33Var2.q(true);
            d6.j(b33Var2, l68.o(il5Var3, 12.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, r10);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, e84Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, ka1VarA);
            nl8.B(b33Var2, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB3);
            z69.b(oc9Var.b, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).c, b33Var2, 0, 24960, 110586);
            el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var2, 48);
            int iHashCode4 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM4 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, il5Var3);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, el7VarA2);
            nl8.B(b33Var2, ne1Var2, sb6VarM4);
            fo0.t(iHashCode4, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB4);
            gf8.z(dl7Var.a.contains(str2), oc9Var.g, z && dl7Var.b.contains(str2), dl7Var.d.contains(str2), dl7Var.c.contains(str2), b33Var2, 0, 32);
            z69.b(str3, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, n62.A(b33Var2), b33Var2, 0, 24960, 110586);
            b33 b33Var3 = b33Var2;
            b33Var3.q(true);
            b33Var3.q(true);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode5 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM5 = b33Var3.m();
            ll5 ll5VarB5 = bi1.B(b33Var3, il5Var3);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, b85VarC2);
            nl8.B(b33Var3, ne1Var2, sb6VarM5);
            fo0.t(iHashCode5, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB5);
            F(f13Var, b33Var3, 0);
            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
            Object objP5 = b33Var3.P();
            if (objP5 == zh0Var) {
                objP5 = new yh2(zq5Var, (byte) 13);
                b33Var3.k0(objP5);
            }
            int i5 = i3 << 6;
            nc1.k(zBooleanValue, (f13) objP5, oc9Var, ny3Var, b33Var3, (i5 & 896) | 48 | (i5 & 7168));
            b33Var3.q(true);
            b33Var3.q(true);
            b33Var = b33Var3;
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zo1(oc9Var, ny3Var, list, z, i2);
        }
    }

    public static final void g0(a28 a28Var, f13 f13Var, lf1 lf1Var, int i2) {
        a28 a28Var2;
        f13 f13Var2;
        b33 b33Var;
        float f2;
        boolean z;
        Iterator it;
        boolean z2;
        String str;
        b89 b89Var;
        rb2 rb2Var;
        long j2;
        ne1 ne1Var;
        ne1 ne1Var2;
        long j3;
        zh0 zh0Var;
        ne1 ne1Var3 = t.M0;
        ne1 ne1Var4 = t.P0;
        ne1 ne1Var5 = t.N0;
        ne1 ne1Var6 = t.O0;
        mb0 mb0Var = t.s0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-562931672);
        byte b2 = 4;
        int i3 = (b33Var2.i(a28Var) ? 4 : 2) | i2 | (b33Var2.i(f13Var) ? 32 : 16);
        byte b3 = 0;
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            Object obj = objP;
            if (objP == zh0Var2) {
                jk4 jk4VarP = q42.P(context, true);
                b33Var2.k0(jk4VarP);
                obj = jk4VarP;
            }
            List list = (List) obj;
            File file = (File) a28Var.u.getValue();
            if (file == null) {
                zb7 zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new w18(a28Var, f13Var, i2, b3);
                    return;
                }
                return;
            }
            boolean zBooleanValue = ((Boolean) a28Var.v.getValue()).booleanValue();
            q9 q9Var = new q9(b2);
            boolean zI = b33Var2.i(context) | b33Var2.i(file) | b33Var2.h(zBooleanValue);
            Object objP2 = b33Var2.P();
            Object obj2 = objP2;
            if (zI || objP2 == zh0Var2) {
                yo1 yo1Var = new yo1((Object) context, (Object) file, zBooleanValue, (byte) 9);
                b33Var2.k0(yo1Var);
                obj2 = yo1Var;
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) obj2, b33Var2, 0);
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 14.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarJ0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z3 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var6, ka1VarA);
            nl8.B(b33Var2, ne1Var5, sb6VarM);
            fo0.t(iHashCode, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var3, ll5VarB);
            u55 u55Var = u55VarI0;
            File file2 = file;
            zh0 zh0Var3 = zh0Var2;
            boolean z4 = false;
            boolean z5 = zBooleanValue;
            z69.b(un9.i(zBooleanValue ? R.string.lyrics_video_image_done : R.string.lyrics_video_done, b33Var2), null, ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).c, b33Var2, 0, 0, 131066);
            b33 b33Var3 = b33Var2;
            ll5 ll5VarH0 = rr5.h0(st3.G(l68.f(il5Var, 1.0f), st3.E(b33Var3), true, false), 0.0f, 10.0f, 1);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), mb0Var, b33Var3, 6);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarH0);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var6, el7VarA);
            nl8.B(b33Var3, ne1Var5, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var4, b33Var3);
            nl8.B(b33Var3, ne1Var3, ll5VarB2);
            b33Var3.b0(42907228);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                o18 o18Var = (o18) it2.next();
                p18 p18Var = o18Var.a;
                String strI = un9.i(p18Var.X, b33Var3);
                b89 b89Var2 = ((dh9) b33Var3.k(i89.b)).c;
                p18 p18Var2 = p18.WHATSAPP_STATUS;
                if (p18Var == p18Var2) {
                    b33Var3.b0(42913462);
                    rb2Var = i89.a;
                    it = it2;
                    str = strI;
                    b89Var = b89Var2;
                    j2 = ((k76) b33Var3.k(rb2Var)).j;
                    z2 = false;
                } else {
                    it = it2;
                    z2 = z4;
                    str = strI;
                    b89Var = b89Var2;
                    b33Var3.b0(42914226);
                    rb2Var = i89.a;
                    j2 = ((k76) b33Var3.k(rb2Var)).e;
                }
                b33Var3.q(z2);
                long j4 = j2;
                ll5 ll5VarB3 = rr5.B(il5Var, hk7.b(14.0f));
                if (p18Var == p18Var2) {
                    b33Var3.b0(42920756);
                    ne1Var = ne1Var3;
                    ne1Var2 = ne1Var4;
                    j3 = ((k76) b33Var3.k(rb2Var)).h;
                } else {
                    ne1Var = ne1Var3;
                    ne1Var2 = ne1Var4;
                    b33Var3.b0(42921465);
                    j3 = ((k76) b33Var3.k(rb2Var)).c;
                }
                b33Var3.q(z2);
                ll5 ll5VarH = bi1.h(ll5VarB3, j3, oz.z);
                u55 u55Var2 = u55Var;
                File file3 = file2;
                boolean z6 = z5;
                boolean zI2 = b33Var3.i(o18Var) | b33Var3.i(context) | b33Var3.i(u55Var2) | b33Var3.i(file3) | b33Var3.h(z6);
                Object objP3 = b33Var3.P();
                if (zI2) {
                    zh0Var = zh0Var3;
                } else {
                    zh0Var = zh0Var3;
                    if (objP3 != zh0Var) {
                        u55Var = u55Var2;
                        z5 = z6;
                        file2 = file3;
                    }
                    b33 b33Var4 = b33Var3;
                    z69.b(str, rr5.g0(eh9.Z(ll5VarH, false, null, null, (f13) objP3, 15), 16.0f, 10.0f), j4, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var4, 0, 0, 131064);
                    zh0Var3 = zh0Var;
                    b33Var3 = b33Var4;
                    it2 = it;
                    ne1Var3 = ne1Var;
                    ne1Var4 = ne1Var2;
                    z4 = false;
                }
                mz3 mz3Var = new mz3(o18Var, context, u55Var2, file3, z6);
                u55Var = u55Var2;
                file2 = file3;
                z5 = z6;
                b33Var3.k0(mz3Var);
                objP3 = mz3Var;
                b33 b33Var42 = b33Var3;
                z69.b(str, rr5.g0(eh9.Z(ll5VarH, false, null, null, (f13) objP3, 15), 16.0f, 10.0f), j4, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var42, 0, 0, 131064);
                zh0Var3 = zh0Var;
                b33Var3 = b33Var42;
                it2 = it;
                ne1Var3 = ne1Var;
                ne1Var4 = ne1Var2;
                z4 = false;
            }
            ne1 ne1Var7 = ne1Var3;
            ne1 ne1Var8 = ne1Var4;
            boolean z7 = z4;
            zh0 zh0Var4 = zh0Var3;
            b33Var3.q(z7);
            b33Var3.q(true);
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            el7 el7VarA2 = cl7.a(rw.c, mb0Var, b33Var3, z7 ? 1 : 0);
            int iHashCode3 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM3 = b33Var3.m();
            ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarF);
            ff1.l.getClass();
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var6, el7VarA2);
            nl8.B(b33Var3, ne1Var5, sb6VarM3);
            fo0.t(iHashCode3, b33Var3, ne1Var8, b33Var3);
            nl8.B(b33Var3, ne1Var7, ll5VarB4);
            boolean zI3 = b33Var3.i(a28Var);
            Object objP4 = b33Var3.P();
            if (zI3 || objP4 == zh0Var4) {
                f2 = 1.0f;
                z = true;
                ir6 ir6Var = new ir6(0, a28Var, a28.class, "edit", "edit()V", 0, (byte) 13);
                b33Var3.k0(ir6Var);
                objP4 = ir6Var;
            } else {
                f2 = 1.0f;
                z = true;
            }
            b33 b33Var5 = b33Var3;
            eh9.K((f13) ((h23) objP4), null, false, null, null, null, eh9.j, b33Var5, 805306368, 510);
            d6.j(b33Var5, new e84(f2, z));
            f13Var2 = f13Var;
            b33 b33Var6 = b33Var5;
            a28Var2 = a28Var;
            eh9.K(f13Var2, null, false, null, null, null, eh9.k, b33Var6, ((i3 >> 3) & 14) | 805306368, 510);
            b33Var6.q(z);
            b33Var6.q(z);
            b33Var = b33Var6;
        } else {
            a28Var2 = a28Var;
            f13Var2 = f13Var;
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new w18(a28Var2, f13Var2, i2, (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(final sp5 sp5Var, final float f2, final ny3 ny3Var, final List list, final float f3, lf1 lf1Var, final int i2) {
        String strN;
        ne1 ne1Var;
        byte b2;
        dl7 dl7Var;
        pj8 pj8Var;
        ne1 ne1Var2;
        do3 do3Var;
        ne1 ne1Var3;
        ne1 ne1Var4;
        int i3;
        boolean z;
        do3 do3Var2;
        boolean z2;
        zh0 zh0Var;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        sp5Var.getClass();
        ny3Var.getClass();
        list.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(356857938);
        int i4 = i2 | (b33Var.g(sp5Var) ? 4 : 2) | (b33Var.d(f2) ? 32 : 16) | (b33Var.g(ny3Var) ? 256 : 128) | (b33Var.g(list) ? 2048 : 1024) | (b33Var.d(f3) ? 16384 : 8192);
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Context context = (Context) b33Var.k(ch.b);
            boolean z8 = sp5Var instanceof yt;
            int i5 = i4 & 14;
            String strT0 = T0(sp5Var, f2, b33Var, i5);
            pj8 pj8VarU0 = U0(sp5Var, b33Var, i5);
            dl7 dl7Var2 = (dl7) b33Var.k(bl7.a);
            boolean z9 = i5 == 4;
            Object objP = b33Var.P();
            zh0 zh0Var2 = kf1.a;
            if (z9 || objP == zh0Var2) {
                if (sp5Var instanceof oc9) {
                    List list2 = ((oc9) sp5Var).c;
                    ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((fv) it.next()).a);
                    }
                    strN = y76.N(arrayList);
                } else if (sp5Var instanceof bc) {
                    bc bcVar = (bc) sp5Var;
                    List list3 = bcVar.c;
                    ArrayList arrayList2 = new ArrayList(j81.r0(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((fv) it2.next()).a);
                    }
                    String strN2 = y76.N(arrayList2);
                    if (strN2.length() <= 0) {
                        strN2 = null;
                    }
                    Integer num = bcVar.d;
                    strN = i81.Q0(rt.J0(new String[]{strN2, num != null ? String.valueOf(num.intValue()) : null}), " • ", null, null, null, 62);
                } else {
                    if (!z8 && !(sp5Var instanceof nj6)) {
                        k91.d();
                        return;
                    }
                    strN = nc1.n(sp5Var);
                }
                objP = strN;
                b33Var.k0(objP);
            }
            String str = (String) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var2) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var = (zq5) objP2;
            int i6 = z8 ? 3 : 5;
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z10 = b33Var.T;
            do3 do3Var3 = p74.W0;
            if (z10) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var5 = t.O0;
            nl8.B(b33Var, ne1Var5, b85VarC);
            ne1 ne1Var6 = t.N0;
            nl8.B(b33Var, ne1Var6, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var7 = t.P0;
            nl8.B(b33Var, ne1Var7, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var8 = t.M0;
            nl8.B(b33Var, ne1Var8, ll5VarB);
            ll5 ll5VarO = l68.o(il5Var, f2);
            boolean z11 = i5 == 4;
            Object objP3 = b33Var.P();
            if (z11 || objP3 == zh0Var2) {
                ne1Var = ne1Var7;
                b2 = 1;
                objP3 = new sb1(sp5Var, zq5Var, b2);
                b33Var.k0(objP3);
            } else {
                ne1Var = ne1Var7;
                b2 = 1;
            }
            f13 f13Var = (f13) objP3;
            int i7 = (i5 != 4 ? (byte) 0 : b2) | ((i4 & 896) != 256 ? (byte) 0 : (byte) 1) | (b33Var.g(pj8VarU0) ? 1 : 0) | ((i4 & 7168) != 2048 ? 0 : 1);
            Object objP4 = b33Var.P();
            if (i7 != 0 || objP4 == zh0Var2) {
                dl7Var = dl7Var2;
                pj8Var = pj8VarU0;
                ne1Var2 = ne1Var5;
                do3Var = do3Var3;
                ne1Var3 = ne1Var6;
                ne1Var4 = ne1Var;
                i3 = 0;
                z = z8;
                y40 y40Var = new y40((Object) sp5Var, (Object) ny3Var, (Object) list, (Object) pj8Var, (byte) 10);
                b33Var.k0(y40Var);
                objP4 = y40Var;
            } else {
                dl7Var = dl7Var2;
                pj8Var = pj8VarU0;
                ne1Var2 = ne1Var5;
                do3Var = do3Var3;
                ne1Var3 = ne1Var6;
                ne1Var4 = ne1Var;
                i3 = 0;
                z = z8;
            }
            dl7 dl7Var3 = dl7Var;
            int i8 = i6;
            pj8 pj8Var2 = pj8Var;
            ll5 ll5VarV0 = v0(ll5VarO, 0.0f, f13Var, (f13) objP4, b33Var, 0, 1);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, i3);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarV0);
            b33Var.e0();
            if (b33Var.T) {
                do3Var2 = do3Var;
                b33Var.l(do3Var2);
            } else {
                do3Var2 = do3Var;
                b33Var.n0();
            }
            ne1 ne1Var9 = ne1Var2;
            nl8.B(b33Var, ne1Var9, ka1VarA);
            ne1 ne1Var10 = ne1Var3;
            nl8.B(b33Var, ne1Var10, sb6VarM2);
            ne1 ne1Var11 = ne1Var4;
            fo0.t(iHashCode2, b33Var, ne1Var11, b33Var);
            nl8.B(b33Var, ne1Var8, ll5VarB2);
            ll5 ll5VarN = l68.n(il5Var, f2, (f2 / f3) + 0.0f);
            fk7 fk7Var = te3.a;
            ll5 ll5VarH = bi1.h(rr5.B(ll5VarN, z ? hk7.a : ((ez4) b33Var.k(i89.c)).a ? te3.a : te3.b), x0(b33Var), oz.z);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var9, b85VarC2);
            nl8.B(b33Var, ne1Var10, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var11, b33Var);
            nl8.B(b33Var, ne1Var8, ll5VarB3);
            e(strT0, l68.c, b33Var, 48);
            boolean zBooleanValue = ((Boolean) pj8Var2.getValue()).booleanValue();
            pe0 pe0Var = pe0.a;
            if (zBooleanValue) {
                b33Var.b0(1707598414);
                gf8.a(pe0Var, yw5.b(), b33Var, 6);
                z2 = false;
            } else {
                z2 = false;
                b33Var.b0(1395972114);
            }
            b33Var.q(z2);
            boolean z12 = sp5Var instanceof bc;
            if (z12) {
                b33Var.b0(1707600553);
                boolean zI = b33Var.i(context) | (i5 == 4);
                Object objP5 = b33Var.P();
                if (zI) {
                    zh0Var = zh0Var2;
                } else {
                    zh0Var = zh0Var2;
                    if (objP5 == zh0Var) {
                    }
                    gf8.b(pe0Var, (f13) objP5, b33Var, 6);
                    z3 = false;
                }
                objP5 = new zb1(context, sp5Var, (byte) 2);
                b33Var.k0(objP5);
                gf8.b(pe0Var, (f13) objP5, b33Var, 6);
                z3 = false;
            } else {
                zh0Var = zh0Var2;
                z3 = false;
                b33Var.b0(1396064370);
            }
            b33Var.q(z3);
            wl1.v(b33Var, true, il5Var, 8.0f, b33Var);
            do3 do3Var4 = do3Var2;
            zh0 zh0Var3 = zh0Var;
            z69.b(sp5Var.getTitle(), l68.f(il5Var, 1.0f), k76Var.e, 0L, null, 0L, new k39(i8), 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).i, b33Var, 48, 24960, 109560);
            b33 b33Var2 = b33Var;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            el7 el7VarA = cl7.a(z ? rw.g : rw.c, t.t0, b33Var2, 48);
            int iHashCode4 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM4 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarF);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var4);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var9, el7VarA);
            nl8.B(b33Var2, ne1Var10, sb6VarM4);
            fo0.t(iHashCode4, b33Var2, ne1Var11, b33Var2);
            nl8.B(b33Var2, ne1Var8, ll5VarB4);
            boolean z13 = sp5Var instanceof oc9;
            if (z13) {
                b33Var2.b0(1886986523);
                Set set = dl7Var3.a;
                oc9 oc9Var = (oc9) sp5Var;
                String str2 = oc9Var.a;
                gf8.z(set.contains(str2), oc9Var.g, false, dl7Var3.d.contains(str2), dl7Var3.c.contains(str2), b33Var2, 0, 36);
                b33Var2 = b33Var2;
                z4 = false;
                b33Var2.q(false);
            } else if (z12) {
                b33Var2.b0(-1632758801);
                Set set2 = dl7Var3.a;
                bc bcVar2 = (bc) sp5Var;
                if (set2.contains(bcVar2.a)) {
                    b33Var2.b0(1886994772);
                    e86 e86Var = di3.a;
                    z5 = false;
                    gf8.I(di3.a("heart_filled", new qy(null, 0 == true ? 1 : 0)), b33Var2, 0);
                } else {
                    z5 = false;
                    b33Var2.b0(-1632671536);
                }
                b33Var2.q(z5);
                if (bcVar2.f) {
                    b33Var2.b0(1886997267);
                    hl3 hl3VarF = f72.F();
                    e86 e86Var2 = di3.a;
                    z4 = false;
                    gf8.I(di3.a("explicit", new qy(hl3VarF, (byte) 1)), b33Var2, 0);
                } else {
                    z4 = false;
                    b33Var2.b0(-1632595152);
                }
                b33Var2.q(z4);
                b33Var2.q(z4);
            } else {
                z4 = false;
                b33Var2.b0(-1632544498);
                b33Var2.q(false);
            }
            b33 b33Var3 = b33Var2;
            z69.b(str, null, k76Var.f, 0L, null, 0L, new k39(i8), 0L, 2, false, 1, 0, n62.A(b33Var2), b33Var3, 0, 24960, 109562);
            b33Var = b33Var3;
            b33Var.q(true);
            b33Var.q(true);
            if (z13) {
                b33Var.b0(825945116);
                boolean zBooleanValue2 = ((Boolean) zq5Var.getValue()).booleanValue();
                Object objP6 = b33Var.P();
                if (objP6 == zh0Var3) {
                    objP6 = new yh2(zq5Var, (byte) 12);
                    b33Var.k0(objP6);
                }
                z7 = z4;
                z6 = true;
                nc1.k(zBooleanValue2, (f13) objP6, (oc9) sp5Var, ny3Var, b33Var, ((i4 << 6) & 896) | 48 | ((i4 << 3) & 7168));
            } else {
                z6 = true;
                z7 = z4;
                b33Var.b0(-165459050);
            }
            b33Var.q(z7);
            b33Var.q(z6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(f2, ny3Var, list, f3, i2) { // from class: gc3
                public final /* synthetic */ float Y;
                public final /* synthetic */ ny3 Z;
                public final /* synthetic */ List h0;
                public final /* synthetic */ float i0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    s38.h(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void h0(Context context, File file, boolean z) {
        String str = "Auvalys-" + new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
        context.getClass();
        Toast.makeText(context, jl8.r(context, file, str, z ? bs9.PNG : bs9.VIDEO) == null ? R.string.lyrics_video_save_failed : z ? R.string.lyrics_video_image_saved : R.string.lyrics_video_saved, 0).show();
    }

    public static final void i(ta7 ta7Var, lf1 lf1Var, int i2) throws Resources.NotFoundException {
        int i3;
        int i4;
        int i5;
        int i6;
        ma1 ma1Var = ma1.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1163961306);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ma1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(ta7Var) : b33Var.i(ta7Var) ? 32 : 16;
        }
        int i7 = i3;
        byte b2 = 1;
        if (b33Var.S(i7 & 1, (i7 & 19) != 18)) {
            o97 o97Var = ta7Var.e;
            long jC = o97.c(D0(o97Var, v87.o0)) << 32;
            int iB = o97Var.b(2);
            Context context = (Context) b33Var.k(ch.b);
            c87 c87Var = ta7Var.g.a;
            E(un9.i(R.string.recap6_character_kicker, b33Var), String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2)), jC, 0L, b33Var, 0);
            um umVarV0 = V0(180, 0.9f, 80.0f, b33Var);
            um umVarV02 = V0(600, 0.75f, 160.0f, b33Var);
            il5 il5Var = il5.b;
            st3.c(ma1Var.a(l68.f(il5Var, 1.0f), 1.0f, true), t.n0, rw.Y(-1730438480, new xl2(o97Var, iB, umVarV0, umVarV02, c87Var), b33Var), b33Var, 3120, 4);
            d6.j(b33Var, l68.h(il5Var, 16.0f));
            ll5 ll5VarE = sa7.e(il5Var, 880, 0.0f, b33Var, 54, 6);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarE);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            context.getClass();
            switch (c87Var.ordinal()) {
                case 0:
                    i4 = R.string.recap6_name_GARUDA;
                    break;
                case 1:
                    i4 = R.string.recap6_name_DRAGON;
                    break;
                case 2:
                    i4 = R.string.recap6_name_OWL;
                    break;
                case 3:
                    i4 = R.string.recap6_name_ROOSTER;
                    break;
                case 4:
                    i4 = R.string.recap6_name_BEE;
                    break;
                case 5:
                    i4 = R.string.recap6_name_ELEPHANT;
                    break;
                case 6:
                    i4 = R.string.recap6_name_LION;
                    break;
                case 7:
                    i4 = R.string.recap6_name_DEER;
                    break;
                case 8:
                    i4 = R.string.recap6_name_DOLPHIN;
                    break;
                case 9:
                    i4 = R.string.recap6_name_BUTTERFLY;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    i4 = R.string.recap6_name_TURTLE;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    i4 = R.string.recap6_name_CAT;
                    break;
                default:
                    k91.d();
                    return;
            }
            String string = context.getString(i4);
            string.getClass();
            sw8 sw8Var = f87.a;
            sa7.b(string, f87.c(0.94f, 60), jC, 60, 30, 2, null, 3, b33Var, 224256, 64);
            wl1.v(b33Var, true, il5Var, 12.0f, b33Var);
            boolean zE = b33Var.e(c87Var.ordinal());
            Object objP = b33Var.P();
            if (zE || objP == kf1.a) {
                Resources resources = context.getResources();
                switch (c87Var.ordinal()) {
                    case 0:
                        i5 = R.array.recap6_traits_GARUDA;
                        break;
                    case 1:
                        i5 = R.array.recap6_traits_DRAGON;
                        break;
                    case 2:
                        i5 = R.array.recap6_traits_OWL;
                        break;
                    case 3:
                        i5 = R.array.recap6_traits_ROOSTER;
                        break;
                    case 4:
                        i5 = R.array.recap6_traits_BEE;
                        break;
                    case 5:
                        i5 = R.array.recap6_traits_ELEPHANT;
                        break;
                    case 6:
                        i5 = R.array.recap6_traits_LION;
                        break;
                    case 7:
                        i5 = R.array.recap6_traits_DEER;
                        break;
                    case 8:
                        i5 = R.array.recap6_traits_DOLPHIN;
                        break;
                    case 9:
                        i5 = R.array.recap6_traits_BUTTERFLY;
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        i5 = R.array.recap6_traits_TURTLE;
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        i5 = R.array.recap6_traits_CAT;
                        break;
                    default:
                        k91.d();
                        return;
                }
                String[] stringArray = resources.getStringArray(i5);
                stringArray.getClass();
                objP = rt.g1(stringArray);
                b33Var.k0(objP);
            }
            o32.a(sa7.e(l68.f(il5Var, 1.0f), 1040, 6.0f, b33Var, 438, 4), new ys(8.0f, true, new vl1(t.w0, b2)), new ys(8.0f, true, new qi0((byte) 6)), null, 0, 0, rw.Y(1685464575, new wu((List) objP, jC), b33Var), b33Var, 1573296, 56);
            d6.j(b33Var, l68.h(il5Var, 14.0f));
            switch (c87Var.ordinal()) {
                case 0:
                    i6 = R.string.recap6_line_GARUDA;
                    break;
                case 1:
                    i6 = R.string.recap6_line_DRAGON;
                    break;
                case 2:
                    i6 = R.string.recap6_line_OWL;
                    break;
                case 3:
                    i6 = R.string.recap6_line_ROOSTER;
                    break;
                case 4:
                    i6 = R.string.recap6_line_BEE;
                    break;
                case 5:
                    i6 = R.string.recap6_line_ELEPHANT;
                    break;
                case 6:
                    i6 = R.string.recap6_line_LION;
                    break;
                case 7:
                    i6 = R.string.recap6_line_DEER;
                    break;
                case 8:
                    i6 = R.string.recap6_line_DOLPHIN;
                    break;
                case 9:
                    i6 = R.string.recap6_line_BUTTERFLY;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    i6 = R.string.recap6_line_TURTLE;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    i6 = R.string.recap6_line_CAT;
                    break;
                default:
                    k91.d();
                    return;
            }
            String string2 = context.getString(i6);
            string2.getClass();
            ax2 ax2Var = ax2.j0;
            ax2Var.getClass();
            z69.b(string2, sa7.e(l68.f(il5Var, 1.0f), 1180, 0.0f, b33Var, 54, 6), p81.c(jC, 0.82f), 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, new b89(0L, hk8.h(16), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 22.08f), null, 16646105), b33Var, 0, 0, 130040);
            d6.j(b33Var, l68.h(il5Var, 16.0f));
            ll5 ll5VarE2 = sa7.e(il5Var, 1330, 0.0f, b33Var, 54, 6);
            n87 n87Var = n87.c;
            n0(ta7Var, iB << 32, jC, ll5VarE2, b33Var, 8 | ((i7 >> 3) & 14));
            b33Var = b33Var;
            d6.j(b33Var, l68.h(il5Var, 8.0f));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w87(ta7Var, i2, (byte) 11);
        }
    }

    public static final void i0(List list, ce3 ce3Var, ny3 ny3Var, boolean z, lf1 lf1Var, int i2, int i3) {
        boolean z2;
        int i4;
        boolean z3;
        ys ysVar;
        ce3Var.getClass();
        ny3Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1754411099);
        int i5 = (b33Var.g(list) ? 4 : 2) | i2 | (b33Var.g(ce3Var) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i5 |= (i2 & 512) == 0 ? b33Var.g(ny3Var) : b33Var.i(ny3Var) ? 256 : 128;
        }
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i4 = i5 | (b33Var.h(z2) ? 2048 : 1024);
        }
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z4 = i6 != 0 ? false : z2;
            int i7 = i4 & 14;
            boolean z5 = i7 == 4;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (z5 || objP == zh0Var) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof oc9) {
                        arrayList.add(obj2);
                    }
                }
                b33Var.k0(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            wb4 wb4VarA = yb4.a(0, 3, b33Var);
            float f2 = (z4 ? ce3Var.c : ce3Var.b) + 0.0f;
            float f3 = z4 ? 1.7777778f : 1.0f;
            t88 t88VarE0 = s22.e0(wb4VarA, b33Var);
            z46 z46VarI = rr5.i(20.0f, 2);
            ys ysVar2 = new ys(12.0f, true, new qi0((byte) 6));
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            boolean zD = (i7 == 4) | b33Var.d(f2) | ((i4 & 896) == 256 || ((i4 & 512) != 0 && b33Var.i(ny3Var))) | b33Var.i(list2) | b33Var.d(f3);
            Object objP2 = b33Var.P();
            if (zD || objP2 == zh0Var) {
                ysVar = ysVar2;
                cc3 cc3Var = new cc3(list, f2, ny3Var, list2, f3);
                b33Var.k0(cc3Var);
                objP2 = cc3Var;
            } else {
                ysVar = ysVar2;
            }
            e32.c(ll5VarF, wb4VarA, z46VarI, ysVar, null, t88VarE0, false, null, (h13) objP2, b33Var, 24966, 424);
            z3 = z4;
        } else {
            b33Var.V();
            z3 = z2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wb3(list, ce3Var, ny3Var, z3, i2, i3, (byte) 1);
        }
    }

    public static final void j(a28 a28Var, float f2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-559475746);
        byte b2 = 2;
        int i3 = (b33Var.i(a28Var) ? 4 : 2) | i2 | (b33Var.d(f2) ? 32 : 16);
        byte b3 = 1;
        byte b4 = 3;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarJ0 = rr5.j0(st3.N(l68.j(il5.b, 0.0f, f2, 1), st3.E(b33Var), false, 14), 0.0f, 10.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            a28Var.getClass();
            c86 c86Var = a28Var.j;
            jk4 jk4VarI = r55.I();
            if (a28Var.i()) {
                jk4VarI.add(pt9.FOCUS);
            }
            if (!((List) a28Var.i.getValue()).isEmpty()) {
                jk4VarI.add(pt9.LYRICS);
            }
            jk4VarI.add(pt9.CARD);
            jk4 jk4VarA = r55.A(jk4VarI);
            pt9 pt9Var = (pt9) a28Var.k.getValue();
            boolean zI = b33Var.i(a28Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new u18(a28Var, b3);
                b33Var.k0(objP);
            }
            j18.m(jk4VarA, pt9Var, (h13) objP, b33Var, 0);
            n18 n18Var = a28Var.g().b;
            boolean zI2 = b33Var.i(a28Var);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                objP2 = new u18(a28Var, b2);
                b33Var.k0(objP2);
            }
            j18.h(n18Var, (h13) objP2, b33Var, 0);
            d31 d31VarE = a28Var.e();
            long j2 = d31VarE.a;
            if (a28Var.i()) {
                b33Var.b0(625620480);
                long j3 = j2 / 1000;
                if (j3 < 0) {
                    j3 = 0;
                }
                String strN = u06.n((j3 / 60) + ":" + rp8.k0(String.valueOf(j3 % 60), 2, '0'), "  ·  ", un9.j(R.string.lyrics_video_seconds, new Object[]{Integer.valueOf((int) ((d31VarE.b - j2) / 1000))}, b33Var));
                boolean zI3 = b33Var.i(a28Var);
                Object objP3 = b33Var.P();
                if (zI3 || objP3 == zh0Var) {
                    objP3 = new v18(a28Var, b2);
                    b33Var.k0(objP3);
                }
                f13 f13Var = (f13) objP3;
                boolean zI4 = b33Var.i(a28Var);
                Object objP4 = b33Var.P();
                if (zI4 || objP4 == zh0Var) {
                    objP4 = new v18(a28Var, b4);
                    b33Var.k0(objP4);
                }
                j18.j(strN, f13Var, (f13) objP4, b33Var, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(626022488);
                long jH = a28Var.q.h();
                long jH2 = c86Var.h() - 5000;
                boolean z = c86Var.h() > 5000;
                boolean zI5 = b33Var.i(a28Var);
                Object objP5 = b33Var.P();
                if (zI5 || objP5 == zh0Var) {
                    objP5 = new u18(a28Var, b4);
                    b33Var.k0(objP5);
                }
                j18.k(jH, jH2, z, (h13) objP5, b33Var, 0);
                b33Var = b33Var;
                List listZ = r55.Z(15000L, 30000L);
                String strI = un9.i(R.string.lyrics_video_length, b33Var);
                b33Var.b0(297296798);
                ArrayList arrayList = new ArrayList(j81.r0(listZ, 10));
                Iterator it = listZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(un9.j(R.string.lyrics_video_seconds, new Object[]{Integer.valueOf((int) (((Number) it.next()).longValue() / 1000))}, b33Var));
                }
                b33Var.q(false);
                int iIndexOf = listZ.indexOf(Long.valueOf(a28Var.r.h()));
                boolean zI6 = b33Var.i(a28Var);
                Object objP6 = b33Var.P();
                if (zI6 || objP6 == zh0Var) {
                    objP6 = new y97(a28Var, listZ, (byte) 20);
                    b33Var.k0(objP6);
                }
                j18.i(strI, arrayList, iIndexOf, (h13) objP6, b33Var, 0);
                b33Var.q(false);
            }
            y08 y08VarG = a28Var.g();
            List list = (List) a28Var.h.getValue();
            String str = a28Var.m;
            boolean zI7 = b33Var.i(a28Var);
            Object objP7 = b33Var.P();
            if (zI7 || objP7 == zh0Var) {
                objP7 = new u18(a28Var, (byte) 0);
                b33Var.k0(objP7);
            }
            j18.e(y08VarG, list, str, (h13) objP7, b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xc0(a28Var, f2, i2, b4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x043d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j0(final th6 th6Var, final fc5 fc5Var, final ll5 ll5Var, lf1 lf1Var, final int i2) {
        int i3;
        b33 b33Var;
        boolean z;
        zh0 zh0Var;
        Object objP;
        zb7 zb7VarU;
        dj9 dj9Var;
        Object bnVar;
        zq5 zq5Var;
        zq5 zq5Var2;
        zh0 zh0Var2;
        b86 b86Var;
        im1 im1Var;
        dj9 dj9Var2;
        fc5 fc5Var2;
        zq5 zq5Var3;
        boolean z2;
        bc5 bc5Var;
        um umVar;
        long j2;
        Object obj;
        boolean z3;
        zq5 zq5Var4;
        boolean z4;
        char c2;
        el2 el2Var;
        um umVar2;
        zq5 zq5Var5;
        th6 th6Var2;
        boolean z5;
        boolean zI;
        Object rs9Var;
        th6 th6Var3;
        el2 el2Var2;
        fc5 fc5Var3;
        boolean zI2;
        Object objP2;
        Object objP3;
        TextureView textureView;
        th6Var.getClass();
        ll5Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-622725727);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var2.g(th6Var) : b33Var2.i(th6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var2.i(fc5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.g(ll5Var) ? 256 : 128;
        }
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) b33Var2.k(ch.b);
            bq bqVarD = y76.D(context);
            aj0 aj0Var = bqVarD.e;
            pj8 pj8VarV1 = aj0Var.v1(dg6.F, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(dg6.H, b33Var2, 0);
            if (fc5Var == null || !((Boolean) pj8VarV1.getValue()).booleanValue()) {
                z = false;
                dj9 dj9Var3 = dj9.a;
                zh0Var = kf1.a;
                if (fc5Var != null) {
                    String str = fc5Var.a;
                    if (z) {
                        b33Var2.b0(-1657809247);
                        b33Var2.q(false);
                        Object objP4 = b33Var2.P();
                        if (objP4 == zh0Var) {
                            objP4 = mj7.s0(b33Var2);
                            b33Var2.k0(objP4);
                        }
                        im1 im1Var2 = (im1) objP4;
                        boolean zG = b33Var2.g(str);
                        Object objP5 = b33Var2.P();
                        ek1 ek1Var = null;
                        if (zG || objP5 == zh0Var) {
                            objP5 = rr5.a(0.0f);
                            b33Var2.k0(objP5);
                        }
                        um umVar3 = (um) objP5;
                        boolean zG2 = b33Var2.g(str);
                        Object objP6 = b33Var2.P();
                        if (zG2 || objP6 == zh0Var) {
                            objP6 = n62.N(null);
                            b33Var2.k0(objP6);
                        }
                        zq5 zq5Var6 = (zq5) objP6;
                        boolean zG3 = b33Var2.g(str);
                        Object objP7 = b33Var2.P();
                        if (zG3 || objP7 == zh0Var) {
                            objP7 = fo0.i(0, b33Var2);
                        }
                        b86 b86Var2 = (b86) objP7;
                        Object objP8 = b33Var2.P();
                        if (objP8 == zh0Var) {
                            objP8 = n62.N(null);
                            b33Var2.k0(objP8);
                        }
                        zq5 zq5Var7 = (zq5) objP8;
                        int i4 = i3;
                        Object objP9 = b33Var2.P();
                        if (objP9 == zh0Var) {
                            objP9 = n62.N(it9.d);
                            b33Var2.k0(objP9);
                        }
                        zq5 zq5Var8 = (zq5) objP9;
                        ei4 ei4VarG = ((bi4) b33Var2.k(mv4.a)).g();
                        Object objP10 = b33Var2.P();
                        if (objP10 == zh0Var) {
                            dj9Var = dj9Var3;
                            objP10 = n62.N(Boolean.valueOf(ei4VarG.i.compareTo(oh4.h0) >= 0));
                            b33Var2.k0(objP10);
                        } else {
                            dj9Var = dj9Var3;
                        }
                        zq5 zq5Var9 = (zq5) objP10;
                        Object objP11 = b33Var2.P();
                        if (objP11 == zh0Var) {
                            Boolean bool = (Boolean) zq5Var9.getValue();
                            bool.booleanValue();
                            objP11 = n62.N(bool);
                            b33Var2.k0(objP11);
                        }
                        zq5 zq5Var10 = (zq5) objP11;
                        boolean zI3 = b33Var2.i(ei4VarG);
                        Object objP12 = b33Var2.P();
                        if (zI3 || objP12 == zh0Var) {
                            objP12 = new zu7((Object) ei4VarG, (Object) zq5Var9, (Object) zq5Var10, (byte) 17);
                            b33Var2.k0(objP12);
                        }
                        mj7.R(ei4VarG, (h13) objP12, b33Var2);
                        Boolean bool2 = (Boolean) zq5Var9.getValue();
                        bool2.booleanValue();
                        Object objP13 = b33Var2.P();
                        if (objP13 == zh0Var) {
                            objP13 = new sr4(zq5Var9, zq5Var10, ek1Var, (byte) 2);
                            b33Var2.k0(objP13);
                        }
                        mj7.W(b33Var2, (v13) objP13, bool2);
                        Integer numValueOf = Integer.valueOf(b86Var2.h());
                        boolean zI4 = b33Var2.i(bqVarD) | b33Var2.i(fc5Var) | b33Var2.i(context) | b33Var2.g(zq5Var6) | b33Var2.g(b86Var2);
                        Object objP14 = b33Var2.P();
                        if (zI4 || objP14 == zh0Var) {
                            zq5Var = zq5Var6;
                            zq5Var2 = zq5Var9;
                            zh0Var2 = zh0Var;
                            b86Var = b86Var2;
                            im1Var = im1Var2;
                            dj9Var2 = dj9Var;
                            fc5Var2 = fc5Var;
                            zq5Var3 = zq5Var10;
                            bnVar = new bn(bqVarD, fc5Var2, context, zq5Var, b86Var, (ek1) null);
                            b33Var2.k0(bnVar);
                        } else {
                            zq5Var2 = zq5Var9;
                            dj9Var2 = dj9Var;
                            fc5Var2 = fc5Var;
                            bnVar = objP14;
                            zh0Var2 = zh0Var;
                            b86Var = b86Var2;
                            im1Var = im1Var2;
                            zq5Var3 = zq5Var10;
                            zq5Var = zq5Var6;
                        }
                        mj7.X(str, numValueOf, (v13) bnVar, b33Var2);
                        Object objP15 = b33Var2.P();
                        byte b2 = 25;
                        if (objP15 == zh0Var2) {
                            objP15 = new nk9(b2);
                            b33Var2.k0(objP15);
                        }
                        mj7.R(dj9Var2, (h13) objP15, b33Var2);
                        ot9 ot9Var = (ot9) zq5Var.getValue();
                        if (ot9Var == null || !((Boolean) zq5Var3.getValue()).booleanValue()) {
                            final fc5 fc5Var4 = fc5Var2;
                            zb7 zb7VarU2 = b33Var2.u();
                            if (zb7VarU2 != null) {
                                final byte b3 = 0;
                                zb7VarU2.d = new v13() { // from class: os9
                                    @Override // defpackage.v13
                                    public final Object l(Object obj2, Object obj3) {
                                        byte b4 = b3;
                                        dj9 dj9Var4 = dj9.a;
                                        int i5 = i2;
                                        ll5 ll5Var2 = ll5Var;
                                        fc5 fc5Var5 = fc5Var4;
                                        th6 th6Var4 = th6Var;
                                        lf1 lf1Var2 = (lf1) obj2;
                                        ((Integer) obj3).intValue();
                                        switch (b4) {
                                            case 0:
                                                s38.j0(th6Var4, fc5Var5, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                                                break;
                                            case 1:
                                                s38.j0(th6Var4, fc5Var5, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                                                break;
                                            default:
                                                s38.j0(th6Var4, fc5Var5, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                                                break;
                                        }
                                        return dj9Var4;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        boolean zG4 = b33Var2.g(ot9Var);
                        Object objP16 = b33Var2.P();
                        if (zG4 || objP16 == zh0Var2) {
                            ty5 ty5Var = new ty5(bqVarD.c);
                            ty5Var.c = ot9Var.b;
                            HashMap map = new HashMap();
                            map.put(wh6.c.a, 144179200);
                            vw1.k(800, 0, "bufferForPlaybackMs", "0");
                            vw1.k(1500, 0, "bufferForPlaybackAfterRebufferMs", "0");
                            vw1.k(6000, 800, "minBufferMs", "bufferForPlaybackMs");
                            vw1.k(6000, 1500, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                            vw1.k(14000, 6000, "maxBufferMs", "minBufferMs");
                            vw1 vw1Var = new vw1(new h21((byte) 2), 6000, 6000, 14000, 14000, 800, 800, 1500, 1500, 8388608, false, map);
                            ik2 ik2Var = new ik2(context.getApplicationContext());
                            ik2Var.c(new cx1(new gw1(ty5Var)));
                            ik2Var.b(vw1Var);
                            el2 el2VarA = ik2Var.a();
                            el2VarA.f(0.0f);
                            oy1 oy1Var = (oy1) el2VarA.C0();
                            oy1Var.getClass();
                            ny1 ny1Var = new ny1(oy1Var);
                            z2 = true;
                            ny1Var.f(1);
                            el2VarA.N(new oy1(ny1Var));
                            el2VarA.B1();
                            el2VarA.X = true;
                            el2VarA.o1(2, 4, 1);
                            String str2 = ot9Var.a;
                            ub5 ub5Var = new ub5();
                            xb5 xb5Var = new xb5();
                            List list = Collections.EMPTY_LIST;
                            xt2 xt2Var = fm3.Y;
                            jd7 jd7Var = jd7.i0;
                            zb5 zb5Var = new zb5();
                            cc5 cc5Var = cc5.d;
                            Uri uri = str2 == null ? null : Uri.parse(str2);
                            w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
                            if (uri != null) {
                                bc5Var = new bc5(uri, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, jd7Var, -9223372036854775807L);
                            } else {
                                bc5Var = null;
                            }
                            fc5 fc5Var5 = new fc5("", new wb5(ub5Var), bc5Var, new ac5(zb5Var), wc5.L, cc5Var);
                            long jLongValue = ((Number) ot9Var.c.b.b(Long.valueOf(th6Var.m()))).longValue();
                            if (jLongValue < 0) {
                                umVar = umVar3;
                                j2 = 0;
                            } else {
                                umVar = umVar3;
                                j2 = jLongValue;
                            }
                            el2VarA.r(fc5Var5, j2);
                            el2VarA.c();
                            b33Var2.k0(el2VarA);
                            obj = el2VarA;
                        } else {
                            umVar = umVar3;
                            z2 = true;
                            obj = objP16;
                        }
                        el2 el2Var3 = (el2) obj;
                        el2Var3.getClass();
                        boolean zI5 = b33Var2.i(im1Var) | b33Var2.i(umVar) | b33Var2.i(fc5Var2) | b33Var2.g(b86Var) | b33Var2.g(zq5Var) | b33Var2.i(context) | b33Var2.i(el2Var3);
                        Object objP17 = b33Var2.P();
                        if (zI5 || objP17 == zh0Var2) {
                            z3 = z2;
                            zq5Var4 = zq5Var7;
                            z4 = false;
                            c2 = 2;
                            um umVar4 = umVar;
                            el2Var = el2Var3;
                            b86 b86Var3 = b86Var;
                            fc5 fc5Var6 = fc5Var2;
                            sp4 sp4Var = new sp4(el2Var, im1Var, umVar4, zq5Var8, fc5Var6, b86Var3, zq5Var, context, (byte) 2);
                            umVar2 = umVar4;
                            zq5Var5 = zq5Var8;
                            fc5Var2 = fc5Var6;
                            context = context;
                            b33Var2.k0(sp4Var);
                            objP17 = sp4Var;
                        } else {
                            z3 = z2;
                            umVar2 = umVar;
                            el2Var = el2Var3;
                            zq5Var5 = zq5Var8;
                            zq5Var4 = zq5Var7;
                            z4 = false;
                            c2 = 2;
                        }
                        mj7.R(el2Var, (h13) objP17, b33Var2);
                        if ((i4 & 14) != 4) {
                            if ((i4 & 8) != 0) {
                                th6Var2 = th6Var;
                                if (b33Var2.i(th6Var2)) {
                                }
                                zI = b33Var2.i(ot9Var) | z5 | b33Var2.i(el2Var) | b33Var2.i(fc5Var2) | b33Var2.i(context);
                                Object objP18 = b33Var2.P();
                                if (zI || objP18 == zh0Var2) {
                                    rs9Var = new rs9(th6Var2, ot9Var, el2Var, fc5Var2, zq5Var2, context, null);
                                    th6Var3 = th6Var2;
                                    el2Var2 = el2Var;
                                    fc5Var3 = fc5Var2;
                                    b33Var2.k0(rs9Var);
                                } else {
                                    fc5Var3 = fc5Var2;
                                    rs9Var = objP18;
                                    th6Var3 = th6Var2;
                                    el2Var2 = el2Var;
                                }
                                mj7.X(el2Var2, th6Var3, (v13) rs9Var, b33Var2);
                                zI2 = b33Var2.i(umVar2);
                                objP2 = b33Var2.P();
                                if (!zI2 || objP2 == zh0Var2) {
                                    objP2 = new cc1(umVar2, (byte) 22);
                                    b33Var2.k0(objP2);
                                }
                                ll5 ll5VarC = yd5.C(ll5Var, (h13) objP2);
                                b85 b85VarC = de0.c(t.j0, z4);
                                int iHashCode = Long.hashCode(b33Var2.U);
                                sb6 sb6VarM = b33Var2.m();
                                ll5 ll5VarB = bi1.B(b33Var2, ll5VarC);
                                ff1.l.getClass();
                                b33Var2.e0();
                                if (b33Var2.T) {
                                    b33Var2.n0();
                                } else {
                                    b33Var2.l(p74.W0);
                                }
                                nl8.B(b33Var2, t.O0, b85VarC);
                                nl8.B(b33Var2, t.N0, sb6VarM);
                                nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                                nl8.y(b33Var2);
                                nl8.B(b33Var2, t.M0, ll5VarB);
                                mp2 mp2Var = l68.c;
                                bf3 bf3Var = oz.z;
                                de0.a(bi1.h(mp2Var, -72057594037927936L, bf3Var), b33Var2, 6);
                                Uri uri2 = fc5Var3.d.n;
                                objP3 = b33Var2.P();
                                if (objP3 == zh0Var2) {
                                    objP3 = new nk9((byte) 26);
                                    b33Var2.k0(objP3);
                                }
                                k02.a(uri2, l80.z(yd5.C(mp2Var, (h13) objP3)), kj1.a, b33Var2, 1573296);
                                de0.a(bi1.h(mp2Var, p81.c(-72057594037927936L, 0.22f), bf3Var), b33Var2, 6);
                                el2 el2Var4 = el2Var2;
                                b33Var = b33Var2;
                                st3.c(mp2Var, null, rw.Y(1317151613, new sk8(zq5Var5, zq5Var4, (byte) 2), b33Var2), b33Var, 3078, 6);
                                b33Var.q(true);
                                textureView = (TextureView) zq5Var4.getValue();
                                if (textureView == null) {
                                    b33Var.b0(-1648095924);
                                    boolean zI6 = b33Var.i(el2Var4) | b33Var.i(textureView);
                                    Object objP19 = b33Var.P();
                                    if (zI6 || objP19 == zh0Var2) {
                                        objP19 = new rm8((Object) el2Var4, (Object) textureView, (byte) 25);
                                        b33Var.k0(objP19);
                                    }
                                    mj7.S(textureView, el2Var4, (h13) objP19, b33Var);
                                    b33Var.q(false);
                                } else {
                                    b33Var.b0(-1647952735);
                                    b33Var.q(false);
                                }
                            } else {
                                th6Var2 = th6Var;
                            }
                            z5 = z4;
                            zI = b33Var2.i(ot9Var) | z5 | b33Var2.i(el2Var) | b33Var2.i(fc5Var2) | b33Var2.i(context);
                            Object objP182 = b33Var2.P();
                            if (zI) {
                                rs9Var = new rs9(th6Var2, ot9Var, el2Var, fc5Var2, zq5Var2, context, null);
                                th6Var3 = th6Var2;
                                el2Var2 = el2Var;
                                fc5Var3 = fc5Var2;
                                b33Var2.k0(rs9Var);
                                mj7.X(el2Var2, th6Var3, (v13) rs9Var, b33Var2);
                                zI2 = b33Var2.i(umVar2);
                                objP2 = b33Var2.P();
                                if (!zI2) {
                                    objP2 = new cc1(umVar2, (byte) 22);
                                    b33Var2.k0(objP2);
                                    ll5 ll5VarC2 = yd5.C(ll5Var, (h13) objP2);
                                    b85 b85VarC2 = de0.c(t.j0, z4);
                                    int iHashCode2 = Long.hashCode(b33Var2.U);
                                    sb6 sb6VarM2 = b33Var2.m();
                                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarC2);
                                    ff1.l.getClass();
                                    b33Var2.e0();
                                    if (b33Var2.T) {
                                    }
                                    nl8.B(b33Var2, t.O0, b85VarC2);
                                    nl8.B(b33Var2, t.N0, sb6VarM2);
                                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode2));
                                    nl8.y(b33Var2);
                                    nl8.B(b33Var2, t.M0, ll5VarB2);
                                    mp2 mp2Var2 = l68.c;
                                    bf3 bf3Var2 = oz.z;
                                    de0.a(bi1.h(mp2Var2, -72057594037927936L, bf3Var2), b33Var2, 6);
                                    Uri uri22 = fc5Var3.d.n;
                                    objP3 = b33Var2.P();
                                    if (objP3 == zh0Var2) {
                                    }
                                    k02.a(uri22, l80.z(yd5.C(mp2Var2, (h13) objP3)), kj1.a, b33Var2, 1573296);
                                    de0.a(bi1.h(mp2Var2, p81.c(-72057594037927936L, 0.22f), bf3Var2), b33Var2, 6);
                                    el2 el2Var42 = el2Var2;
                                    b33Var = b33Var2;
                                    st3.c(mp2Var2, null, rw.Y(1317151613, new sk8(zq5Var5, zq5Var4, (byte) 2), b33Var2), b33Var, 3078, 6);
                                    b33Var.q(true);
                                    textureView = (TextureView) zq5Var4.getValue();
                                    if (textureView == null) {
                                    }
                                }
                            }
                        } else {
                            th6Var2 = th6Var;
                        }
                        z5 = z3;
                        zI = b33Var2.i(ot9Var) | z5 | b33Var2.i(el2Var) | b33Var2.i(fc5Var2) | b33Var2.i(context);
                        Object objP1822 = b33Var2.P();
                        if (zI) {
                        }
                    }
                }
                b33Var2.b0(-1657955319);
                objP = b33Var2.P();
                if (objP == zh0Var) {
                    objP = new vl(2, null, (byte) 14);
                    b33Var2.k0(objP);
                }
                mj7.W(b33Var2, (v13) objP, dj9Var3);
                b33Var2.q(false);
                zb7VarU = b33Var2.u();
                if (zb7VarU == null) {
                    final byte b4 = 2;
                    zb7VarU.d = new v13() { // from class: os9
                        @Override // defpackage.v13
                        public final Object l(Object obj2, Object obj3) {
                            byte b42 = b4;
                            dj9 dj9Var4 = dj9.a;
                            int i5 = i2;
                            ll5 ll5Var2 = ll5Var;
                            fc5 fc5Var52 = fc5Var;
                            th6 th6Var4 = th6Var;
                            lf1 lf1Var2 = (lf1) obj2;
                            ((Integer) obj3).intValue();
                            switch (b42) {
                                case 0:
                                    s38.j0(th6Var4, fc5Var52, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                                    break;
                                case 1:
                                    s38.j0(th6Var4, fc5Var52, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                                    break;
                                default:
                                    s38.j0(th6Var4, fc5Var52, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                                    break;
                            }
                            return dj9Var4;
                        }
                    };
                    return;
                }
                return;
            }
            pq9 pq9Var = pq9.a;
            if (pq9.a(fc5Var)) {
                t98 t98Var = ms9.a;
                String str3 = fc5Var.a;
                str3.getClass();
                if (ms9.a(str3, ((Boolean) pj8VarV12.getValue()).booleanValue())) {
                    z = true;
                }
                dj9 dj9Var32 = dj9.a;
                zh0Var = kf1.a;
                if (fc5Var != null) {
                }
                b33Var2.b0(-1657955319);
                objP = b33Var2.P();
                if (objP == zh0Var) {
                }
                mj7.W(b33Var2, (v13) objP, dj9Var32);
                b33Var2.q(false);
                zb7VarU = b33Var2.u();
                if (zb7VarU == null) {
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU3 = b33Var.u();
        if (zb7VarU3 != null) {
            final byte b5 = 1;
            zb7VarU3.d = new v13() { // from class: os9
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    byte b42 = b5;
                    dj9 dj9Var4 = dj9.a;
                    int i5 = i2;
                    ll5 ll5Var2 = ll5Var;
                    fc5 fc5Var52 = fc5Var;
                    th6 th6Var4 = th6Var;
                    lf1 lf1Var2 = (lf1) obj2;
                    ((Integer) obj3).intValue();
                    switch (b42) {
                        case 0:
                            s38.j0(th6Var4, fc5Var52, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                            break;
                        case 1:
                            s38.j0(th6Var4, fc5Var52, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                            break;
                        default:
                            s38.j0(th6Var4, fc5Var52, ll5Var2, lf1Var2, o42.t0(i5 | 1));
                            break;
                    }
                    return dj9Var4;
                }
            };
        }
    }

    public static final void k(fc5 fc5Var, u45 u45Var, final long j2, ll5 ll5Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        zb7 zb7VarU;
        m01 m01Var;
        nb0 nb0Var;
        Object obj;
        int i3;
        Object obj2;
        do3 do3Var;
        boolean z;
        Object obj3;
        float f2;
        boolean z2;
        String strJ;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        nb0 nb0Var2 = t.n0;
        String str = fc5Var.a;
        u45Var.getClass();
        ll5Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1969464304);
        int i4 = (b33Var2.f(j2) ? 256 : 128) | i2 | (b33Var2.i(fc5Var) ? 4 : 2) | (b33Var2.g(u45Var) ? 32 : 16);
        if (b33Var2.S(i4 & 1, (i4 & 1171) != 1170)) {
            Context context = (Context) b33Var2.k(ch.b);
            boolean zG = b33Var2.g(str);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            Object obj4 = objP;
            if (zG || objP == zh0Var) {
                vz0 vz0Var = vz0.a;
                str.getClass();
                rb8 rb8VarE = vz0.e(context, str);
                b33Var2.k0(rb8VarE);
                obj4 = rb8VarE;
            }
            rb8 rb8Var = (rb8) obj4;
            sj8 sj8Var = rb8Var.b;
            zq5 zq5VarM = m52.m(sj8Var, sj8Var.getValue(), b33Var2, 0, 0);
            sj8 sj8Var2 = rb8Var.c;
            zq5 zq5VarM2 = m52.m(sj8Var2, sj8Var2.getValue(), b33Var2, 0, 0);
            sj8 sj8Var3 = rb8Var.d;
            zq5 zq5VarM3 = m52.m(sj8Var3, sj8Var3.getValue(), b33Var2, 0, 0);
            int i5 = i4 >> 6;
            final long jV = s55.v(j2, b33Var2, i5 & 14);
            ty0 ty0Var = (ty0) zq5VarM.getValue();
            do3 do3Var2 = p74.W0;
            if (ty0Var == null) {
                b33Var2.b0(1237594207);
                ll5 ll5VarF0 = rr5.f0(ll5Var, 24.0f);
                b85 b85VarC = de0.c(nb0Var2, false);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, ll5VarF0);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var2);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var4, b85VarC);
                nl8.B(b33Var2, ne1Var3, sb6VarM);
                fo0.t(iHashCode, b33Var2, ne1Var2, b33Var2);
                nl8.B(b33Var2, ne1Var, ll5VarB);
                g11 g11Var = (g11) zq5VarM3.getValue();
                if (g11Var instanceof f11) {
                    b33Var2.b0(-1073671949);
                    strJ = un9.j(R.string.chord_analysing, new Object[]{Integer.valueOf((int) (((f11) g11Var).a * 100.0f))}, b33Var2);
                    b33Var2.q(false);
                } else if (g11Var instanceof e11) {
                    b33Var2.b0(-1073668260);
                    strJ = un9.i(((e11) g11Var).a ? R.string.chord_saver : R.string.chord_waiting, b33Var2);
                    b33Var2.q(false);
                } else if (tt3.o0(g11Var, c11.a)) {
                    strJ = um2.h(b33Var2, -1073664426, R.string.chord_no_cache, b33Var2, false);
                } else if (tt3.o0(g11Var, a11.a)) {
                    strJ = um2.h(b33Var2, -1073661799, R.string.chord_unavailable, b33Var2, false);
                } else {
                    b33Var2.b0(-1073659526);
                    strJ = un9.j(R.string.chord_analysing, new Object[]{0}, b33Var2);
                    b33Var2.q(false);
                }
                z69.b(strJ, null, p81.c(j2, 0.7f), 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).e, 0L, hk8.h(18), null, null, null, null, 0L, null, 0, hk8.h(24), null, 0, 16646141), b33Var2, 0, 0, 130042);
                b33Var2.q(true);
                b33Var2.q(false);
                zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    m01Var = new m01(fc5Var, u45Var, j2, ll5Var, i2, (byte) 0);
                    zb7VarU.d = m01Var;
                }
                return;
            }
            b33Var2.b0(1238381266);
            b33Var2.q(false);
            boolean zG2 = b33Var2.g((z11) zq5VarM2.getValue()) | b33Var2.g(ty0Var);
            Object objP2 = b33Var2.P();
            Object obj5 = objP2;
            if (zG2 || objP2 == zh0Var) {
                c21 c21Var = new c21(ty0Var, (z11) zq5VarM2.getValue());
                b33Var2.k0(c21Var);
                obj5 = c21Var;
            }
            final c21 c21Var2 = (c21) obj5;
            int i6 = i4 & 112;
            boolean zG3 = b33Var2.g(c21Var2) | (i6 == 32);
            Object objP3 = b33Var2.P();
            if (zG3 || objP3 == zh0Var) {
                nb0Var = nb0Var2;
                j12 j12VarB = o98.b(new r4(c21Var2, u45Var, (byte) 23));
                b33Var2.k0(j12VarB);
                obj = j12VarB;
            } else {
                nb0Var = nb0Var2;
                obj = objP3;
            }
            pj8 pj8Var = (pj8) obj;
            boolean zG4 = b33Var2.g(c21Var2) | (i6 == 32);
            Object objP4 = b33Var2.P();
            if (zG4 || objP4 == zh0Var) {
                i3 = i6;
                j12 j12VarB2 = o98.b(new eb((Object) c21Var2, (Object) u45Var, (Object) pj8Var, (byte) 9));
                b33Var2.k0(j12VarB2);
                obj2 = j12VarB2;
            } else {
                i3 = i6;
                obj2 = objP4;
            }
            pj8 pj8Var2 = (pj8) obj2;
            boolean zG5 = b33Var2.g(str);
            Object objP5 = b33Var2.P();
            Object obj6 = objP5;
            if (zG5 || objP5 == zh0Var) {
                e86 e86VarN = n62.N(null);
                b33Var2.k0(e86VarN);
                obj6 = e86VarN;
            }
            zq5 zq5Var = (zq5) obj6;
            final z01 z01Var = (z01) i81.M0(((Number) pj8Var.getValue()).intValue(), c21Var2.i);
            if (z01Var == null || z01Var.c == null) {
                z01Var = null;
            }
            z01 z01Var2 = (z01) i81.M0(((Number) pj8Var2.getValue()).intValue(), c21Var2.i);
            WeakHashMap weakHashMap = f0a.v;
            ll5 ll5VarJ0 = rr5.j0(rr5.h0(sg0.r0(ll5Var, lp8.c(b33Var2).f), 24.0f, 0.0f, 2), 0.0f, 52.0f, 0.0f, 12.0f, 5);
            lb0 lb0Var = t.w0;
            vs vsVar = rw.e;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var2, 48);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarJ0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                do3Var = do3Var2;
                b33Var2.l(do3Var);
            } else {
                do3Var = do3Var2;
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, ka1VarA);
            nl8.B(b33Var2, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var2, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB2);
            boolean z3 = ((ez4) b33Var2.k(i89.c)).a;
            k76 k76Var = (k76) b33Var2.k(i89.a);
            final boolean z4 = rr5.l0(j2, b33Var2, i5 & 14).j;
            ll5 ll5VarA = w43.a(rr5.j0(l68.f(new e84(1.0f, true), 1.0f), 0.0f, 0.0f, 0.0f, 10.0f, 7), hk7.b(30.0f), k76Var, z3, false);
            boolean zI = b33Var2.i(z01Var) | b33Var2.g(zq5Var);
            Object objP6 = b33Var2.P();
            if (zI || objP6 == zh0Var) {
                z = false;
                q01 q01Var = new q01(z01Var, zq5Var, false ? 1 : 0);
                b33Var2.k0(q01Var);
                obj3 = q01Var;
            } else {
                z = false;
                obj3 = objP6;
            }
            ll5 ll5VarB3 = xt8.b(ll5VarA, z01Var, (PointerInputEventHandler) obj3);
            nb0 nb0Var3 = nb0Var;
            b85 b85VarC2 = de0.c(nb0Var3, z);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarB3);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, b85VarC2);
            nl8.B(b33Var2, ne1Var3, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var2, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB4);
            int i7 = i3;
            byte b2 = 1;
            do3 do3Var3 = do3Var;
            st3.c(rr5.f0(l68.c, 14.0f), nb0Var3, rw.Y(1704920702, new x13() { // from class: n01
                @Override // defpackage.x13
                public final Object d(Object obj7, Object obj8, Object obj9) {
                    qe0 qe0Var = (qe0) obj7;
                    lf1 lf1Var2 = (lf1) obj8;
                    int iIntValue = ((Integer) obj9).intValue();
                    qe0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                    }
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final boolean z5 = d72.a(qe0Var.c(), 250.0f) >= 0;
                        float fC = qe0Var.c();
                        if (z5) {
                            fC = (fC - 96.0f) + 0.0f;
                        }
                        final float f3 = ((d72) v62.E(new d72(fC), new d72(64.0f), new d72(196.0f))).X;
                        boolean z6 = z4;
                        boolean zH = b33Var3.h(z6);
                        Object objP7 = b33Var3.P();
                        zh0 zh0Var2 = kf1.a;
                        if (zH || objP7 == zh0Var2) {
                            objP7 = new x10((byte) 3, z6);
                            b33Var3.k0(objP7);
                        }
                        h13 h13Var = (h13) objP7;
                        Object objP8 = b33Var3.P();
                        if (objP8 == zh0Var2) {
                            objP8 = new qg0((byte) 29);
                            b33Var3.k0(objP8);
                        }
                        h13 h13Var2 = (h13) objP8;
                        final long j3 = jV;
                        final c21 c21Var3 = c21Var2;
                        final long j4 = j2;
                        y76.b(z01Var, null, h13Var, null, "chordNow", h13Var2, rw.Y(1003436782, new y13() { // from class: j01
                            @Override // defpackage.y13
                            public final Object j(Object obj10, Object obj11, Object obj12, Object obj13) {
                                boolean z7;
                                ne1 ne1Var5 = t.M0;
                                ne1 ne1Var6 = t.P0;
                                ne1 ne1Var7 = t.N0;
                                ne1 ne1Var8 = t.O0;
                                z01 z01Var3 = (z01) obj11;
                                lf1 lf1Var3 = (lf1) obj12;
                                ((Integer) obj13).getClass();
                                n69 n69Var = rw.g;
                                ((in) obj10).getClass();
                                final long j5 = j3;
                                c21 c21Var4 = c21Var3;
                                final long j6 = j4;
                                ce1 ce1VarY = rw.Y(-1508411895, new k01(z01Var3, j5, c21Var4, j6), lf1Var3);
                                final mp5 mp5VarC = z01Var3 != null ? c21Var4.c(z01Var3) : null;
                                final float f4 = f3;
                                ce1 ce1VarY2 = rw.Y(-512232141, new v13() { // from class: l01
                                    @Override // defpackage.v13
                                    public final Object l(Object obj14, Object obj15) {
                                        lf1 lf1Var4 = (lf1) obj14;
                                        int iIntValue2 = ((Integer) obj15).intValue();
                                        b33 b33Var4 = (b33) lf1Var4;
                                        if (b33Var4.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            mp5 mp5Var = mp5VarC;
                                            if (mp5Var != null) {
                                                b33Var4.b0(1666153067);
                                                py0 py0Var = mp5Var.b;
                                                il5 il5Var = il5.b;
                                                float f5 = f4;
                                                dt1.g(py0Var, j6, j5, l68.o(l68.h(il5Var, f5), (f5 * 0.86f) + 0.0f), b33Var4, 0);
                                            } else {
                                                b33Var4.b0(111222095);
                                            }
                                            b33Var4.q(false);
                                        } else {
                                            b33Var4.V();
                                        }
                                        return dj9.a;
                                    }
                                }, lf1Var3);
                                il5 il5Var = il5.b;
                                boolean z8 = z5;
                                do3 do3Var4 = p74.W0;
                                if (z8) {
                                    b33 b33Var4 = (b33) lf1Var3;
                                    b33Var4.b0(413845040);
                                    ka1 ka1VarA2 = ia1.a(n69Var, t.w0, b33Var4, 54);
                                    int iHashCode4 = Long.hashCode(b33Var4.U);
                                    sb6 sb6VarM4 = b33Var4.m();
                                    ll5 ll5VarB5 = bi1.B(b33Var4, il5Var);
                                    ff1.l.getClass();
                                    b33Var4.e0();
                                    if (b33Var4.T) {
                                        b33Var4.l(do3Var4);
                                    } else {
                                        b33Var4.n0();
                                    }
                                    nl8.B(b33Var4, ne1Var8, ka1VarA2);
                                    nl8.B(b33Var4, ne1Var7, sb6VarM4);
                                    fo0.t(iHashCode4, b33Var4, ne1Var6, b33Var4);
                                    nl8.B(b33Var4, ne1Var5, ll5VarB5);
                                    ce1VarY.l(b33Var4, 6);
                                    d6.j(b33Var4, l68.h(il5Var, 10.0f));
                                    ce1VarY2.l(b33Var4, 6);
                                    b33Var4.q(true);
                                    b33Var4.q(false);
                                } else {
                                    b33 b33Var5 = (b33) lf1Var3;
                                    b33Var5.b0(414156931);
                                    el7 el7VarA = cl7.a(n69Var, t.t0, b33Var5, 54);
                                    int iHashCode5 = Long.hashCode(b33Var5.U);
                                    sb6 sb6VarM5 = b33Var5.m();
                                    ll5 ll5VarB6 = bi1.B(b33Var5, il5Var);
                                    ff1.l.getClass();
                                    b33Var5.e0();
                                    if (b33Var5.T) {
                                        b33Var5.l(do3Var4);
                                    } else {
                                        b33Var5.n0();
                                    }
                                    nl8.B(b33Var5, ne1Var8, el7VarA);
                                    nl8.B(b33Var5, ne1Var7, sb6VarM5);
                                    fo0.t(iHashCode5, b33Var5, ne1Var6, b33Var5);
                                    nl8.B(b33Var5, ne1Var5, ll5VarB6);
                                    ce1VarY.l(b33Var5, 6);
                                    if (mp5VarC != null) {
                                        fo0.s(24.0f, 728876035, b33Var5, b33Var5, il5Var);
                                        z7 = false;
                                    } else {
                                        z7 = false;
                                        b33Var5.b0(1120348476);
                                    }
                                    b33Var5.q(z7);
                                    ce1VarY2.l(b33Var5, 6);
                                    b33Var5.q(true);
                                    b33Var5.q(z7);
                                }
                                return dj9.a;
                            }
                        }, b33Var3), b33Var3, 1794048, 10);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            }, b33Var2), b33Var2, 3126, 4);
            b33Var2.q(true);
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(w43.a(l68.f(il5Var, 1.0f), hk7.b(22.0f), k76Var, z3, false), 18.0f, 12.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            int iHashCode4 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM4 = b33Var2.m();
            ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarG0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var3);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, el7VarA);
            nl8.B(b33Var2, ne1Var3, sb6VarM4);
            fo0.t(iHashCode4, b33Var2, ne1Var2, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB5);
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA2 = ia1.a(vsVar, t.v0, b33Var2, 0);
            int iHashCode5 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM5 = b33Var2.m();
            ll5 ll5VarB6 = bi1.B(b33Var2, e84Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var3);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, ka1VarA2);
            nl8.B(b33Var2, ne1Var3, sb6VarM5);
            fo0.t(iHashCode5, b33Var2, ne1Var2, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB6);
            String strI = un9.i(R.string.chord_next, b33Var2);
            rb2 rb2Var = i89.b;
            z69.b(strI, null, p81.c(j2, 0.6f), 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).j, b33Var2, 0, 0, 131066);
            String strB = z01Var2 != null ? c21Var2.b(z01Var2) : "–";
            b89 b89Var = new b89(0L, hk8.h(26), ax2.l0, ((dh9) b33Var2.k(rb2Var)).b.a.f, 0L, null, 0, hk8.h(30), null, 16646105);
            boolean zI2 = b33Var2.i(z01Var2) | b33Var2.g(zq5Var);
            Object objP7 = b33Var2.P();
            Object obj7 = objP7;
            if (zI2 || objP7 == zh0Var) {
                q01 q01Var2 = new q01(z01Var2, zq5Var, b2);
                b33Var2.k0(q01Var2);
                obj7 = q01Var2;
            }
            ll5 ll5VarB7 = xt8.b(il5Var, z01Var2, (PointerInputEventHandler) obj7);
            int i8 = i4 & 896;
            z69.b(strB, ll5VarB7, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, i8, 0, 131064);
            d6.j(b33Var2, l68.h(il5Var, 8.0f));
            p(c21Var2, u45Var, ((Number) pj8Var.getValue()).intValue(), ((Number) pj8Var2.getValue()).intValue(), j2, jV, l68.h(l68.f(il5Var, 1.0f), 6.0f), b33Var2, 1572872 | i7 | (57344 & (i4 << 6)));
            fo0.w(b33Var2, true, il5Var, 16.0f, b33Var2);
            mp5 mp5VarC = z01Var2 != null ? c21Var2.c(z01Var2) : null;
            if (mp5VarC != null) {
                b33Var2.b0(1279771904);
                f2 = 1.0f;
                dt1.g(mp5VarC.b, p81.c(j2, 0.8f), p81.c(jV, 0.85f), l68.n(il5Var, 58.0f, 68.0f), b33Var2, 3072);
                z2 = false;
            } else {
                f2 = 1.0f;
                z2 = false;
                b33Var2.b0(1018325228);
            }
            b33Var2.q(z2);
            wl1.v(b33Var2, true, il5Var, 10.0f, b33Var2);
            ll5 ll5VarH = l68.h(l68.f(il5Var, f2), 48.0f);
            boolean zG6 = b33Var2.g(zq5Var);
            Object objP8 = b33Var2.P();
            Object obj8 = objP8;
            if (zG6 || objP8 == zh0Var) {
                q8 q8Var = new q8(zq5Var, (byte) 12);
                b33Var2.k0(q8Var);
                obj8 = q8Var;
            }
            e0(c21Var2, u45Var, j2, jV, ll5VarH, (h13) obj8, b33Var2, 24584 | i7 | i8);
            b33Var = b33Var2;
            b33Var.q(true);
            z01 z01Var3 = (z01) zq5Var.getValue();
            if (z01Var3 == null) {
                b33Var.b0(1243924499);
            } else {
                b33Var.b0(1243924500);
                boolean zG7 = b33Var.g(zq5Var);
                Object objP9 = b33Var.P();
                if (zG7 || objP9 == zh0Var) {
                    objP9 = new za0(zq5Var, (byte) 4);
                    b33Var.k0(objP9);
                }
                r55.e(rb8Var, c21Var2, z01Var3, (f13) objP9, b33Var, 72);
            }
            b33Var.q(z2);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            m01Var = new m01(fc5Var, u45Var, j2, ll5Var, i2, (byte) 1);
            zb7VarU.d = m01Var;
        }
    }

    public static final void k0(fc5 fc5Var, Context context, boolean z) {
        t98 t98Var = ms9.a;
        String str = fc5Var.a;
        str.getClass();
        boolean zO0 = tt3.o0(ms9.a.get(str), Boolean.TRUE);
        pq9 pq9Var = pq9.a;
        String str2 = fc5Var.a;
        str2.getClass();
        synchronized (pq9Var) {
            pq9.b.remove(str2);
            pq9.c.put(str2, Long.valueOf(System.currentTimeMillis() + 600000));
        }
        pq9.e.put(str2, vr9.Z);
        String str3 = fc5Var.a;
        str3.getClass();
        ms9.b(str3, false);
        if (!z || zO0) {
            e86 e86Var = jb9.a;
            wl1.x(context, z ? R.string.core_video_missing : R.string.core_video_failed, null);
        }
    }

    public static final void l(List list, ce3 ce3Var, wp7 wp7Var, ny3 ny3Var, lf1 lf1Var, int i2) {
        ce3Var.getClass();
        ny3Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1550113926);
        int i3 = (b33Var.g(list) ? 4 : 2) | i2 | (b33Var.g(ce3Var) ? 32 : 16) | (b33Var.i(wp7Var) ? 256 : 128) | (b33Var.g(ny3Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new ne1((byte) 26);
                b33Var.k0(objP);
            }
            y(list, (v13) objP, rw.Y(536052179, new z6((Object) ce3Var, (Object) wp7Var, (Object) ny3Var, (byte) 10), b33Var), b33Var, (i3 & 14) | 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 11, i2, list, ce3Var, wp7Var, ny3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l0(final th6 th6Var, final boolean z, final ll5 ll5Var, lf1 lf1Var, final int i2) {
        b33 b33Var;
        zb7 zb7VarU;
        v13 v13Var;
        bq bqVar;
        fk7 fk7Var;
        ne1 ne1Var;
        b33 b33Var2;
        ne1 ne1Var2;
        boolean z2;
        um umVar;
        il5 il5Var;
        boolean z3;
        zh0 zh0Var;
        Object[] objArr;
        ll5 ll5Var2;
        ne1 ne1Var3;
        ll5 ll5VarH;
        ne1 ne1Var4;
        ll5 ll5VarH2;
        final byte b2;
        boolean z4;
        bf3 bf3Var = oz.z;
        th6Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(554945040);
        int i3 = i2 | (b33Var3.i(th6Var) ? 4 : 2) | (b33Var3.g(ll5Var) ? 256 : 128);
        if (b33Var3.S(i3 & 1, (i3 & 147) != 146)) {
            final fc5 fc5VarC = th6Var.c();
            if (fc5VarC == null) {
                zb7VarU = b33Var3.u();
                if (zb7VarU == null) {
                    return;
                }
                final byte b3 = 0;
                v13Var = new v13(th6Var, z, ll5Var, i2, b3) { // from class: ns9
                    public final /* synthetic */ byte X;
                    public final /* synthetic */ th6 Y;
                    public final /* synthetic */ boolean Z;
                    public final /* synthetic */ ll5 h0;

                    {
                        this.X = b3;
                    }

                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        byte b4 = this.X;
                        dj9 dj9Var = dj9.a;
                        ll5 ll5Var3 = this.h0;
                        boolean z5 = this.Z;
                        th6 th6Var2 = this.Y;
                        lf1 lf1Var2 = (lf1) obj;
                        ((Integer) obj2).getClass();
                        switch (b4) {
                            case 0:
                                s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                break;
                            case 1:
                                s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                break;
                            case 2:
                                s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                break;
                            case 3:
                                s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                break;
                            default:
                                s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                break;
                        }
                        return dj9Var;
                    }
                };
            } else {
                String str = fc5VarC.a;
                pq9 pq9Var = pq9.a;
                if (pq9.a(fc5VarC)) {
                    bq bqVarD = y76.D((Context) b33Var3.k(ch.b));
                    aj0 aj0Var = bqVarD.e;
                    if (((Boolean) aj0Var.v1(dg6.F, b33Var3, 0).getValue()).booleanValue()) {
                        pj8 pj8VarV1 = aj0Var.v1(dg6.H, b33Var3, 0);
                        boolean zI = b33Var3.i(fc5VarC) | b33Var3.i(bqVarD);
                        Object objP = b33Var3.P();
                        zh0 zh0Var2 = kf1.a;
                        ek1 ek1Var = null;
                        if (zI || objP == zh0Var2) {
                            objP = new xl9(fc5VarC, bqVarD, ek1Var, (byte) 3);
                            b33Var3.k0(objP);
                        }
                        mj7.W(b33Var3, (v13) objP, str);
                        vr9 vr9Var = n72.J(fc5VarC) ? vr9.Y : (vr9) pq9.e.get(str);
                        if (vr9Var == vr9.Z || vr9Var == null) {
                            zb7VarU = b33Var3.u();
                            if (zb7VarU == null) {
                                return;
                            }
                            final byte b4 = 3;
                            v13Var = new v13(th6Var, z, ll5Var, i2, b4) { // from class: ns9
                                public final /* synthetic */ byte X;
                                public final /* synthetic */ th6 Y;
                                public final /* synthetic */ boolean Z;
                                public final /* synthetic */ ll5 h0;

                                {
                                    this.X = b4;
                                }

                                @Override // defpackage.v13
                                public final Object l(Object obj, Object obj2) {
                                    byte b42 = this.X;
                                    dj9 dj9Var = dj9.a;
                                    ll5 ll5Var3 = this.h0;
                                    boolean z5 = this.Z;
                                    th6 th6Var2 = this.Y;
                                    lf1 lf1Var2 = (lf1) obj;
                                    ((Integer) obj2).getClass();
                                    switch (b42) {
                                        case 0:
                                            s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                            break;
                                        case 1:
                                            s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                            break;
                                        case 2:
                                            s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                            break;
                                        case 3:
                                            s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                            break;
                                        default:
                                            s38.l0(th6Var2, z5, ll5Var3, lf1Var2, o42.t0(57));
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                        } else {
                            Object[] objArr2 = vr9Var == vr9.X;
                            k76 k76Var = (k76) b33Var3.k(i89.a);
                            boolean z5 = ((ez4) b33Var3.k(i89.c)).a;
                            t98 t98Var = ms9.a;
                            str.getClass();
                            boolean zA = ms9.a(str, ((Boolean) pj8VarV1.getValue()).booleanValue());
                            Object objP2 = b33Var3.P();
                            if (objP2 == zh0Var2) {
                                objP2 = rr5.a(zA ? 1.0f : 0.0f);
                                b33Var3.k0(objP2);
                            }
                            um umVar2 = (um) objP2;
                            Boolean boolValueOf = Boolean.valueOf(zA);
                            boolean zI2 = b33Var3.i(umVar2) | b33Var3.h(zA);
                            Object objP3 = b33Var3.P();
                            if (zI2 || objP3 == zh0Var2) {
                                objP3 = new ir((byte) 13, umVar2, ek1Var, zA);
                                b33Var3.k0(objP3);
                            }
                            mj7.W(b33Var3, (v13) objP3, boolValueOf);
                            r02 r02Var = (r02) b33Var3.k(jg1.i);
                            ll5 ll5VarJ0 = rr5.j0(l68.n(ll5Var, 168.0f, 48.0f), 0.0f, 0.0f, 0.0f, 6.0f, 7);
                            b85 b85VarC = de0.c(t.q0, false);
                            int iHashCode = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM = b33Var3.m();
                            ll5 ll5VarB = bi1.B(b33Var3, ll5VarJ0);
                            ff1.l.getClass();
                            b33Var3.e0();
                            boolean z6 = b33Var3.T;
                            do3 do3Var = p74.W0;
                            if (z6) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            ne1 ne1Var5 = t.O0;
                            nl8.B(b33Var3, ne1Var5, b85VarC);
                            ne1 ne1Var6 = t.N0;
                            nl8.B(b33Var3, ne1Var6, sb6VarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            ne1 ne1Var7 = t.P0;
                            nl8.B(b33Var3, ne1Var7, numValueOf);
                            nl8.y(b33Var3);
                            ne1 ne1Var8 = t.M0;
                            nl8.B(b33Var3, ne1Var8, ll5VarB);
                            fk7 fk7VarA = hk7.a(50);
                            il5 il5Var2 = il5.b;
                            ll5 ll5VarN = l68.n(il5Var2, 168.0f, 36.0f);
                            if (z) {
                                b33Var3.b0(334281312);
                                b33Var3.q(false);
                                bqVar = bqVarD;
                                ll5 ll5VarJ = bi1.j(bi1.h(rr5.B(il5Var2, fk7VarA), p81.c(-72057594037927936L, 0.38f), bf3Var), 0.8f, p81.c(-4294967296L, 0.22f), fk7VarA);
                                fk7Var = fk7VarA;
                                ne1Var = ne1Var5;
                                b33Var2 = b33Var3;
                                ne1Var2 = ne1Var6;
                                z2 = zA;
                                umVar = umVar2;
                                il5Var = il5Var2;
                                zh0Var = zh0Var2;
                                objArr = objArr2;
                                ll5Var2 = ll5VarN;
                                ne1Var3 = ne1Var7;
                                ll5VarH = ll5VarJ;
                                z3 = false;
                            } else {
                                bqVar = bqVarD;
                                if (z5) {
                                    b33Var3.b0(334284489);
                                    b33Var2 = b33Var3;
                                    ne1Var = ne1Var5;
                                    ne1Var2 = ne1Var6;
                                    z2 = zA;
                                    umVar = umVar2;
                                    zh0Var = zh0Var2;
                                    objArr = objArr2;
                                    ll5Var2 = ll5VarN;
                                    ne1Var3 = ne1Var7;
                                    fk7Var = fk7VarA;
                                    ll5VarH = w43.c(il5Var2, fk7Var, m43.Z, null, b33Var2, 390, 124);
                                    il5Var = il5Var2;
                                    z3 = false;
                                    b33Var2.q(false);
                                } else {
                                    fk7Var = fk7VarA;
                                    ne1Var = ne1Var5;
                                    b33Var2 = b33Var3;
                                    ne1Var2 = ne1Var6;
                                    z2 = zA;
                                    umVar = umVar2;
                                    il5Var = il5Var2;
                                    z3 = false;
                                    zh0Var = zh0Var2;
                                    objArr = objArr2;
                                    ll5Var2 = ll5VarN;
                                    ne1Var3 = ne1Var7;
                                    b33Var2.b0(334286979);
                                    b33Var2.q(false);
                                    ll5VarH = bi1.h(rr5.B(il5Var, fk7Var), k76Var.c, bf3Var);
                                }
                            }
                            ll5 ll5VarF0 = rr5.f0(ll5Var2.c(ll5VarH), 3.0f);
                            b85 b85VarC2 = de0.c(t.j0, z3);
                            int iHashCode2 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM2 = b33Var2.m();
                            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarF0);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var, b85VarC2);
                            nl8.B(b33Var2, ne1Var2, sb6VarM2);
                            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                            nl8.B(b33Var2, ne1Var8, ll5VarB2);
                            boolean zG = b33Var2.g(r02Var) | b33Var2.i(umVar);
                            Object objP4 = b33Var2.P();
                            zh0 zh0Var3 = zh0Var;
                            if (zG || objP4 == zh0Var3) {
                                objP4 = new rm8((Object) r02Var, (Object) umVar, (byte) 26);
                                b33Var2.k0(objP4);
                            }
                            ll5 ll5VarC = l68.c(l68.o(sg0.a0(il5Var, (h13) objP4), 81.0f), 1.0f);
                            if (z) {
                                ne1Var4 = ne1Var8;
                                ll5VarH2 = bi1.j(bi1.h(rr5.B(il5Var, fk7Var), p81.c(-4294967296L, 0.26f), bf3Var), 0.8f, p81.c(-4294967296L, 0.3f), fk7Var);
                            } else {
                                ne1Var4 = ne1Var8;
                                if (k76Var.n) {
                                    ll5VarH2 = bi1.j(bi1.h(rr5.B(il5Var, fk7Var), p81.c(-4294967296L, 0.14f), bf3Var), 0.8f, p81.c(-4294967296L, 0.12f), fk7Var);
                                } else {
                                    fk7 fk7Var2 = fk7Var;
                                    ll5VarH2 = bi1.h(rr5.B(t32.N(il5Var, 3.0f, fk7Var2, p81.c(-72057594037927936L, 0.08f), p81.c(-72057594037927936L, 0.14f), 4), fk7Var2), k76Var.b, bf3Var);
                                }
                            }
                            de0.a(ll5VarC.c(ll5VarH2), b33Var2, 0);
                            mp2 mp2Var = l68.c;
                            el7 el7VarA = cl7.a(rw.c, t.s0, b33Var2, 0);
                            int iHashCode3 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM3 = b33Var2.m();
                            ll5 ll5VarB3 = bi1.B(b33Var2, mp2Var);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var, el7VarA);
                            nl8.B(b33Var2, ne1Var2, sb6VarM3);
                            fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
                            nl8.B(b33Var2, ne1Var4, ll5VarB3);
                            String strI = un9.i(R.string.core_audio, b33Var2);
                            boolean z7 = !z2;
                            final bq bqVar2 = bqVar;
                            boolean zI3 = b33Var2.i(bqVar2) | b33Var2.i(fc5VarC);
                            Object objP5 = b33Var2.P();
                            if (zI3 || objP5 == zh0Var3) {
                                b2 = 0;
                                objP5 = new f13() { // from class: ps9
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b5 = b2;
                                        dj9 dj9Var = dj9.a;
                                        fc5 fc5Var = fc5VarC;
                                        bq bqVar3 = bqVar2;
                                        switch (b5) {
                                            case 0:
                                                t98 t98Var2 = ms9.a;
                                                String str2 = fc5Var.a;
                                                str2.getClass();
                                                ms9.b(str2, false);
                                                bqVar3.e.c1(dg6.H, Boolean.FALSE);
                                                break;
                                            default:
                                                t98 t98Var3 = ms9.a;
                                                String str3 = fc5Var.a;
                                                str3.getClass();
                                                ms9.b(str3, true);
                                                bqVar3.e.c1(dg6.H, Boolean.TRUE);
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var2.k0(objP5);
                            } else {
                                b2 = 0;
                            }
                            b33 b33Var4 = b33Var2;
                            O(strI, z7, z, false, (f13) objP5, b33Var4, 27654);
                            String strI2 = un9.i(R.string.core_video, b33Var4);
                            boolean z8 = (objArr == true || (z2 && ((Boolean) ms9.d.getValue()).booleanValue())) ? 1 : b2;
                            boolean zI4 = b33Var4.i(bqVar2) | b33Var4.i(fc5VarC);
                            Object objP6 = b33Var4.P();
                            if (zI4 || objP6 == zh0Var3) {
                                z4 = true;
                                final char c2 = 1 == true ? 1 : 0;
                                objP6 = new f13() { // from class: ps9
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b5 = c2;
                                        dj9 dj9Var = dj9.a;
                                        fc5 fc5Var = fc5VarC;
                                        bq bqVar3 = bqVar2;
                                        switch (b5) {
                                            case 0:
                                                t98 t98Var2 = ms9.a;
                                                String str2 = fc5Var.a;
                                                str2.getClass();
                                                ms9.b(str2, false);
                                                bqVar3.e.c1(dg6.H, Boolean.FALSE);
                                                break;
                                            default:
                                                t98 t98Var3 = ms9.a;
                                                String str3 = fc5Var.a;
                                                str3.getClass();
                                                ms9.b(str3, true);
                                                bqVar3.e.c1(dg6.H, Boolean.TRUE);
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var4.k0(objP6);
                            } else {
                                z4 = true;
                            }
                            O(strI2, z2, z, z8, (f13) objP6, b33Var4, 3078);
                            b33Var = b33Var4;
                            u06.w(b33Var, z4, z4, z4);
                        }
                    } else {
                        zb7VarU = b33Var3.u();
                        if (zb7VarU == null) {
                            return;
                        }
                        final byte b5 = 2;
                        v13Var = new v13(th6Var, z, ll5Var, i2, b5) { // from class: ns9
                            public final /* synthetic */ byte X;
                            public final /* synthetic */ th6 Y;
                            public final /* synthetic */ boolean Z;
                            public final /* synthetic */ ll5 h0;

                            {
                                this.X = b5;
                            }

                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                byte b42 = this.X;
                                dj9 dj9Var = dj9.a;
                                ll5 ll5Var3 = this.h0;
                                boolean z52 = this.Z;
                                th6 th6Var2 = this.Y;
                                lf1 lf1Var2 = (lf1) obj;
                                ((Integer) obj2).getClass();
                                switch (b42) {
                                    case 0:
                                        s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                        break;
                                    case 1:
                                        s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                        break;
                                    case 2:
                                        s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                        break;
                                    case 3:
                                        s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                        break;
                                    default:
                                        s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                    }
                } else {
                    zb7VarU = b33Var3.u();
                    if (zb7VarU == null) {
                        return;
                    }
                    final byte b6 = 1;
                    v13Var = new v13(th6Var, z, ll5Var, i2, b6) { // from class: ns9
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ th6 Y;
                        public final /* synthetic */ boolean Z;
                        public final /* synthetic */ ll5 h0;

                        {
                            this.X = b6;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b42 = this.X;
                            dj9 dj9Var = dj9.a;
                            ll5 ll5Var3 = this.h0;
                            boolean z52 = this.Z;
                            th6 th6Var2 = this.Y;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b42) {
                                case 0:
                                    s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                    break;
                                case 1:
                                    s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                    break;
                                case 2:
                                    s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                    break;
                                case 3:
                                    s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                    break;
                                default:
                                    s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                }
            }
            zb7VarU.d = v13Var;
        }
        b33Var = b33Var3;
        b33Var.V();
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b7 = 4;
            v13Var = new v13(th6Var, z, ll5Var, i2, b7) { // from class: ns9
                public final /* synthetic */ byte X;
                public final /* synthetic */ th6 Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ ll5 h0;

                {
                    this.X = b7;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b42 = this.X;
                    dj9 dj9Var = dj9.a;
                    ll5 ll5Var3 = this.h0;
                    boolean z52 = this.Z;
                    th6 th6Var2 = this.Y;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b42) {
                        case 0:
                            s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                            break;
                        case 1:
                            s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                            break;
                        case 2:
                            s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                            break;
                        case 3:
                            s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                            break;
                        default:
                            s38.l0(th6Var2, z52, ll5Var3, lf1Var2, o42.t0(57));
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0388 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x045c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(pc1 pc1Var, ce3 ce3Var, wp7 wp7Var, ny3 ny3Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        int i3;
        final pc1 pc1Var2;
        nb0 nb0Var;
        Object obj;
        ne1 ne1Var;
        zh0 zh0Var;
        final pc1 pc1Var3;
        wp7 wp7Var2;
        boolean z;
        boolean z2;
        Object objP;
        String str;
        bf3 bf3Var = oz.z;
        ne1 ne1Var2 = t.M0;
        ne1 ne1Var3 = t.P0;
        ne1 ne1Var4 = t.N0;
        ne1 ne1Var5 = t.O0;
        nj6 nj6Var = pc1Var.a;
        nb0 nb0Var2 = t.j0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1931149182);
        int i4 = (i2 & 6) == 0 ? (b33Var2.g(pc1Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= b33Var2.g(ce3Var) ? 32 : 16;
        }
        int i5 = i4;
        int i6 = (i2 & 384) == 0 ? i5 | ((i2 & 512) == 0 ? b33Var2.g(wp7Var) : b33Var2.i(wp7Var) ? 256 : 128) : i5;
        if ((i2 & 3072) == 0) {
            i6 |= (i2 & 4096) == 0 ? b33Var2.g(ny3Var) : b33Var2.i(ny3Var) ? 2048 : 1024;
        }
        int i7 = i6;
        if (b33Var2.S(i7 & 1, (i7 & 1171) != 1170)) {
            float f2 = ce3Var.b + 0.0f;
            float f3 = (f2 / 2.0f) + 0.0f;
            int iCeil = (int) Math.ceil(((r02) b33Var2.k(jg1.i)).a() * f3);
            int[] iArr = eh9.n;
            int i8 = 0;
            while (true) {
                if (i8 >= 11) {
                    i3 = iArr[10];
                    break;
                }
                i3 = iArr[i8];
                if (i3 >= iCeil) {
                    break;
                } else {
                    i8++;
                }
            }
            int i9 = i7 & 14;
            boolean zE = (i9 == 4) | b33Var2.e(i3);
            Object objP2 = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (zE || objP2 == zh0Var2) {
                pc1Var2 = pc1Var;
                List listM1 = i81.m1(pc1Var2.b, 4);
                nb0Var = nb0Var2;
                ArrayList arrayList = new ArrayList(j81.r0(listM1, 10));
                Iterator it = listM1.iterator();
                while (it.hasNext()) {
                    e99 e99VarJ0 = o42.j0(i3, ((oc9) it.next()).f);
                    arrayList.add(e99VarJ0 != null ? o42.q0(e99VarJ0, i3) : null);
                }
                b33Var2.k0(arrayList);
                obj = arrayList;
            } else {
                obj = objP2;
                nb0Var = nb0Var2;
                pc1Var2 = pc1Var;
            }
            List list = (List) obj;
            long jX0 = x0(b33Var2);
            il5 il5Var = il5.b;
            ll5 ll5VarO = l68.o(il5Var, f2);
            boolean z3 = i9 == 4;
            Object objP3 = b33Var2.P();
            if (z3 || objP3 == zh0Var2) {
                ne1Var = ne1Var2;
                final byte b2 = 0;
                objP3 = new f13() { // from class: ec3
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b3 = b2;
                        pc1 pc1Var4 = pc1Var2;
                        switch (b3) {
                            case 0:
                                ce1 ce1Var = b14.a;
                                b14.c(pc1Var4.a);
                                break;
                            default:
                                ce1 ce1Var2 = b14.a;
                                b14.c(pc1Var4.a);
                                break;
                        }
                        return dj9.a;
                    }
                };
                b33Var2.k0(objP3);
            } else {
                ne1Var = ne1Var2;
            }
            f13 f13Var = (f13) objP3;
            boolean z4 = ((i7 & 7168) == 2048 || ((i7 & 4096) != 0 && b33Var2.i(ny3Var))) | (i9 == 4);
            Object objP4 = b33Var2.P();
            if (z4 || objP4 == zh0Var2) {
                objP4 = new by1(ny3Var, pc1Var2, (byte) 16);
                b33Var2.k0(objP4);
            }
            ll5 ll5VarV0 = v0(ll5VarO, 0.0f, f13Var, (f13) objP4, b33Var2, 0, 1);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarV0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z5 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var5, ka1VarA);
            nl8.B(b33Var2, ne1Var4, sb6VarM);
            fo0.t(iHashCode, b33Var2, ne1Var3, b33Var2);
            ne1 ne1Var6 = ne1Var;
            nl8.B(b33Var2, ne1Var6, ll5VarB);
            ll5 ll5VarM = l68.m(il5Var, f2);
            fk7 fk7Var = te3.a;
            ll5 ll5VarH = bi1.h(rr5.B(ll5VarM, ((ez4) b33Var2.k(i89.c)).a ? te3.a : te3.b), jX0, bf3Var);
            nb0 nb0Var3 = nb0Var;
            b85 b85VarC = de0.c(nb0Var3, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var5, b85VarC);
            nl8.B(b33Var2, ne1Var4, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var6, ll5VarB2);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, 0);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, il5Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var5, ka1VarA2);
            nl8.B(b33Var2, ne1Var4, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var6, ll5VarB3);
            b33Var2.b0(-1113568144);
            for (int i10 = 0; i10 < 2; i10++) {
                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var2, 0);
                int iHashCode4 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM4 = b33Var2.m();
                ll5 ll5VarB4 = bi1.B(b33Var2, il5Var);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var5, el7VarA);
                nl8.B(b33Var2, ne1Var4, sb6VarM4);
                fo0.t(iHashCode4, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var6, ll5VarB4);
                b33Var2.b0(-1697599492);
                for (int i11 = 0; i11 < 2; i11++) {
                    ll5 ll5VarM2 = l68.m(il5Var, f3);
                    b85 b85VarC2 = de0.c(nb0Var3, false);
                    int iHashCode5 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM5 = b33Var2.m();
                    ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarM2);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var5, b85VarC2);
                    nl8.B(b33Var2, ne1Var4, sb6VarM5);
                    fo0.t(iHashCode5, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var6, ll5VarB5);
                    e((String) i81.M0((i10 * 2) + i11, list), l68.c, b33Var2, 48);
                    b33Var2.q(true);
                }
                b33Var2.q(false);
                b33Var2.q(true);
            }
            b33Var2.q(false);
            b33Var2.q(true);
            ll5 ll5VarH2 = bi1.h(rr5.B(l68.m(rr5.f0(pe0.a.a(il5Var, t.r0), 8.0f), 36.0f), hk7.a), p81.c(-72057594037927936L, 0.42f), bf3Var);
            boolean z6 = i9 == 4;
            Object objP5 = b33Var2.P();
            if (z6) {
                zh0Var = zh0Var2;
            } else {
                zh0Var = zh0Var2;
                if (objP5 != zh0Var) {
                    pc1Var3 = pc1Var;
                }
                f13 f13Var2 = (f13) objP5;
                if ((i7 & 896) == 256) {
                    if ((i7 & 512) != 0) {
                        wp7Var2 = wp7Var;
                        if (b33Var2.i(wp7Var2)) {
                        }
                        z2 = (i9 != 4) | z;
                        objP = b33Var2.P();
                        if (!z2 || objP == zh0Var) {
                            objP = new by1(wp7Var2, pc1Var3, (byte) 17);
                            b33Var2.k0(objP);
                        }
                        ll5 ll5VarB0 = eh9.b0(ll5VarH2, f13Var2, (f13) objP);
                        b85 b85VarC3 = de0.c(t.n0, false);
                        int iHashCode6 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM6 = b33Var2.m();
                        ll5 ll5VarB6 = bi1.B(b33Var2, ll5VarB0);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.n0();
                        } else {
                            b33Var2.l(do3Var);
                        }
                        nl8.B(b33Var2, ne1Var5, b85VarC3);
                        nl8.B(b33Var2, ne1Var4, sb6VarM6);
                        fo0.t(iHashCode6, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var6, ll5VarB6);
                        hl3 hl3Var = tq1.g;
                        e86 e86Var = di3.a;
                        fi3.a(wl1.f(hl3Var, "play"), un9.i(R.string.spec_play_all, b33Var2), l68.m(rr5.j0(il5Var, 2.0f, 0.0f, 0.0f, 0.0f, 14), 18.0f), -4294967296L, b33Var2, 3456, 0);
                        b33Var2.q(true);
                        b33Var2.q(true);
                        d6.j(b33Var2, l68.h(il5Var, 8.0f));
                        String str2 = nj6Var.b;
                        b89 b89Var = ((dh9) b33Var2.k(i89.b)).i;
                        rb2 rb2Var = i89.a;
                        z69.b(str2, null, ((k76) b33Var2.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var2, 0, 24960, 110586);
                        fv fvVar = nj6Var.c;
                        str = fvVar != null ? fvVar.a : null;
                        if (str == null) {
                            str = "";
                        }
                        z69.b(str, null, ((k76) b33Var2.k(rb2Var)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, n62.A(b33Var2), b33Var2, 0, 24960, 110586);
                        b33Var = b33Var2;
                        b33Var.q(true);
                    } else {
                        wp7Var2 = wp7Var;
                    }
                    z = false;
                    z2 = (i9 != 4) | z;
                    objP = b33Var2.P();
                    if (!z2) {
                        objP = new by1(wp7Var2, pc1Var3, (byte) 17);
                        b33Var2.k0(objP);
                        ll5 ll5VarB02 = eh9.b0(ll5VarH2, f13Var2, (f13) objP);
                        b85 b85VarC32 = de0.c(t.n0, false);
                        int iHashCode62 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM62 = b33Var2.m();
                        ll5 ll5VarB62 = bi1.B(b33Var2, ll5VarB02);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                        }
                        nl8.B(b33Var2, ne1Var5, b85VarC32);
                        nl8.B(b33Var2, ne1Var4, sb6VarM62);
                        fo0.t(iHashCode62, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var6, ll5VarB62);
                        hl3 hl3Var2 = tq1.g;
                        e86 e86Var2 = di3.a;
                        fi3.a(wl1.f(hl3Var2, "play"), un9.i(R.string.spec_play_all, b33Var2), l68.m(rr5.j0(il5Var, 2.0f, 0.0f, 0.0f, 0.0f, 14), 18.0f), -4294967296L, b33Var2, 3456, 0);
                        b33Var2.q(true);
                        b33Var2.q(true);
                        d6.j(b33Var2, l68.h(il5Var, 8.0f));
                        String str22 = nj6Var.b;
                        b89 b89Var2 = ((dh9) b33Var2.k(i89.b)).i;
                        rb2 rb2Var2 = i89.a;
                        z69.b(str22, null, ((k76) b33Var2.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var2, b33Var2, 0, 24960, 110586);
                        fv fvVar2 = nj6Var.c;
                        if (fvVar2 != null) {
                        }
                        if (str == null) {
                        }
                        z69.b(str, null, ((k76) b33Var2.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, n62.A(b33Var2), b33Var2, 0, 24960, 110586);
                        b33Var = b33Var2;
                        b33Var.q(true);
                    }
                } else {
                    wp7Var2 = wp7Var;
                }
                z = true;
                z2 = (i9 != 4) | z;
                objP = b33Var2.P();
                if (!z2) {
                }
            }
            final byte b3 = 1;
            pc1Var3 = pc1Var;
            objP5 = new f13() { // from class: ec3
                @Override // defpackage.f13
                public final Object a() {
                    byte b32 = b3;
                    pc1 pc1Var4 = pc1Var3;
                    switch (b32) {
                        case 0:
                            ce1 ce1Var = b14.a;
                            b14.c(pc1Var4.a);
                            break;
                        default:
                            ce1 ce1Var2 = b14.a;
                            b14.c(pc1Var4.a);
                            break;
                    }
                    return dj9.a;
                }
            };
            b33Var2.k0(objP5);
            f13 f13Var22 = (f13) objP5;
            if ((i7 & 896) == 256) {
            }
            z = true;
            z2 = (i9 != 4) | z;
            objP = b33Var2.P();
            if (!z2) {
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1((byte) 2, i2, pc1Var, ce3Var, wp7Var, ny3Var);
        }
    }

    public static final void m0(a28 a28Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        a28 a28Var2;
        b33 b33Var;
        long j2;
        boolean z;
        float fA;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2037604202);
        int i3 = (b33Var2.i(a28Var) ? 4 : 2) | i2 | (b33Var2.g(ll5Var) ? 32 : 16);
        byte b2 = 0;
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = o98.b(new v18(a28Var, b2));
                b33Var2.k0(objP);
            }
            pj8 pj8Var = (pj8) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(new us3(0L));
                b33Var2.k0(objP2);
            }
            zq5 zq5Var = (zq5) objP2;
            boolean zG = b33Var2.g((ct9) pj8Var.getValue()) | b33Var2.f(((us3) zq5Var.getValue()).a);
            Object objP3 = b33Var2.P();
            ek1 ek1Var = null;
            if (zG || objP3 == zh0Var) {
                if (((int) (((us3) zq5Var.getValue()).a >> 32)) <= 0 || ((int) (((us3) zq5Var.getValue()).a & 4294967295L)) <= 0) {
                    j2 = 0;
                    objP3 = null;
                } else {
                    j2 = 0;
                    objP3 = new ys9(context, (ct9) pj8Var.getValue(), (int) (((us3) zq5Var.getValue()).a >> 32), (int) (((us3) zq5Var.getValue()).a & 4294967295L));
                }
                b33Var2.k0(objP3);
            } else {
                j2 = 0;
            }
            ys9 ys9Var = (ys9) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                d31 d31VarE = a28Var.e();
                ur9 ur9Var = (ur9) i81.L0((List) a28Var.i.getValue());
                long j3 = ur9Var != null ? ur9Var.b : -1L;
                if (!a28Var.i() || j3 < j2) {
                    fA = 1000.0f;
                } else {
                    long j4 = d31VarE.a;
                    fA = v62.A((j3 - j4) + 900.0f, 0.0f, d31VarE.b - j4);
                }
                a28Var.w = fA;
                objP4 = wl1.i(fA, b33Var2);
            }
            a86 a86Var = (a86) objP4;
            Boolean boolValueOf = Boolean.valueOf(a28Var.h());
            ct9 ct9Var = (ct9) pj8Var.getValue();
            boolean zI = b33Var2.i(a28Var);
            Object objP5 = b33Var2.P();
            if (zI || objP5 == zh0Var) {
                objP5 = new ub7((Object) a28Var, (Object) a86Var, ek1Var, (byte) 9);
                b33Var2.k0(objP5);
            }
            mj7.X(boolValueOf, ct9Var, (v13) objP5, b33Var2);
            Object objP6 = b33Var2.P();
            if (objP6 == zh0Var) {
                objP6 = new xq7(zq5Var, (byte) 5);
                b33Var2.k0(objP6);
            }
            ll5 ll5VarF0 = tt3.F0(ll5Var, (h13) objP6);
            boolean zI2 = b33Var2.i(ys9Var);
            Object objP7 = b33Var2.P();
            if (zI2 || objP7 == zh0Var) {
                objP7 = new y97(ys9Var, a86Var, (byte) 21);
                b33Var2.k0(objP7);
            }
            ll5 ll5VarK = y06.K(ll5VarF0, (h13) objP7);
            boolean zI3 = b33Var2.i(a28Var);
            Object objP8 = b33Var2.P();
            if (zI3 || objP8 == zh0Var) {
                ir6 ir6Var = new ir6(0, a28Var, a28.class, "togglePreview", "togglePreview()V", 0, (byte) 14);
                a28Var2 = a28Var;
                b33Var2.k0(ir6Var);
                objP8 = ir6Var;
            } else {
                a28Var2 = a28Var;
            }
            ll5 ll5VarZ = eh9.Z(ll5VarK, false, null, null, (f13) ((h23) objP8), 15);
            nb0 nb0Var = t.n0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarZ);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            if (a28Var2.h() || ((iq8) a28Var2.s.getValue()) == iq8.Y) {
                b33Var = b33Var2;
                z = true;
                b33Var.b0(1512850014);
                b33Var.q(false);
            } else {
                b33Var2.b0(1512576129);
                il5 il5Var = il5.b;
                ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 64.0f), hk7.a), 7349874591868649472L, oz.z);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC2);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                hl3 hl3Var = tq1.g;
                e86 e86Var = di3.a;
                b33Var = b33Var2;
                fi3.a(wl1.f(hl3Var, "play"), un9.i(R.string.lyrics_video_preview, b33Var2), l68.m(il5Var, 32.0f), -4294967296L, b33Var, 3456, 0);
                z = true;
                b33Var.q(true);
                b33Var.q(false);
            }
            b33Var.q(z);
        } else {
            a28Var2 = a28Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(a28Var2, ll5Var, i2, (byte) 22);
        }
    }

    public static final void n(pv7 pv7Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-954926513);
        int i3 = (b33Var.i(pv7Var) ? 4 : 2) | i2;
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            mj7.O(pv7Var, ce1Var, b33Var, i3 & 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lb1(pv7Var, ce1Var, i2, b2);
        }
    }

    public static final void n0(ta7 ta7Var, long j2, long j3, ll5 ll5Var, lf1 lf1Var, int i2) throws Resources.NotFoundException {
        int i3;
        b33 b33Var;
        boolean z;
        String string;
        boolean z2;
        int iB0;
        Object g76Var;
        boolean z3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1077427175);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var2.g(ta7Var) : b33Var2.i(ta7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var2.f(j2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.f(j3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var2.g(ll5Var) ? 2048 : 1024;
        }
        if (b33Var2.S(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) b33Var2.k(ch.b);
            boolean zG = b33Var2.g(ta7Var.g);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                q97 q97Var = ta7Var.g;
                f67 f67Var = (f67) i81.L0(ta7Var.a.a);
                String str = f67Var != null ? f67Var.a.b : null;
                if (str == null) {
                    str = "";
                }
                context.getClass();
                q97Var.getClass();
                z = true;
                long j4 = q97Var.f;
                int i4 = q97Var.e;
                int i5 = q97Var.c;
                int i6 = q97Var.d;
                Resources resources = context.getResources();
                switch (q97Var.b.ordinal()) {
                    case 0:
                        string = context.getString(R.string.recap6_why_night, Integer.valueOf(i5));
                        string.getClass();
                        break;
                    case 1:
                        string = context.getString(R.string.recap6_why_morning, Integer.valueOf(i5));
                        string.getClass();
                        break;
                    case 2:
                        string = context.getString(R.string.recap6_why_daytime, Integer.valueOf(i5));
                        string.getClass();
                        break;
                    case 3:
                        string = resources.getQuantityString(R.plurals.recap6_why_top_song, i6, str, Integer.valueOf(i6));
                        string.getClass();
                        break;
                    case 4:
                        string = resources.getQuantityString(R.plurals.recap6_why_repeats, i6, Integer.valueOf(i6));
                        string.getClass();
                        break;
                    case 5:
                        string = resources.getQuantityString(R.plurals.recap6_why_variety, i4, Integer.valueOf(i6), Integer.valueOf(i4));
                        string.getClass();
                        break;
                    case 6:
                        string = resources.getQuantityString(R.plurals.recap6_why_genres, i6, Integer.valueOf(i6));
                        string.getClass();
                        break;
                    case 7:
                        long j5 = j4 / 60000;
                        String string2 = j5 >= 60 ? context.getString(R.string.recap6_hours_minutes, Integer.valueOf((int) (j5 / 60)), Integer.valueOf((int) (j5 % 60))) : context.getString(R.string.recap_minutes_count, NumberFormat.getIntegerInstance().format(j5));
                        string2.getClass();
                        string = context.getString(R.string.recap6_why_session, string2);
                        string.getClass();
                        break;
                    case 8:
                        string = resources.getQuantityString(R.plurals.recap_streak_days, i6, Integer.valueOf(i6));
                        string.getClass();
                        break;
                    case 9:
                        string = context.getString(R.string.recap6_why_days, Integer.valueOf(i6), Integer.valueOf(i4));
                        string.getClass();
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        string = context.getString(R.string.recap6_why_upbeat, Integer.valueOf(i5));
                        string.getClass();
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        string = context.getString(R.string.recap6_why_calm, Integer.valueOf(i5));
                        string.getClass();
                        break;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        string = context.getString(R.string.recap_most_at, w02.i0(i6, context));
                        string.getClass();
                        break;
                    case 13:
                        string = context.getString(R.string.recap6_why_counts, Integer.valueOf(i6), Integer.valueOf((int) (j4 / 60000)));
                        string.getClass();
                        break;
                    default:
                        k91.d();
                        return;
                }
                objP = string;
                b33Var2.k0(objP);
            } else {
                z = true;
            }
            String str2 = (String) objP;
            boolean zG2 = b33Var2.g(str2);
            Object objP2 = b33Var2.P();
            if (zG2 || objP2 == zh0Var) {
                str2.getClass();
                String string3 = rp8.D0(str2).toString();
                if (string3.length() == 0) {
                    z2 = false;
                } else {
                    z2 = false;
                    if (Character.isDigit(string3.charAt(0)) && (iB0 = rp8.b0(string3, ' ', 0, 6)) > 0) {
                        g76Var = new g76(string3.substring(0, iB0), string3.substring(iB0 + 1));
                    }
                    b33Var2.k0(g76Var);
                }
                g76Var = null;
                b33Var2.k0(g76Var);
            } else {
                g76Var = objP2;
                z2 = false;
            }
            g76 g76Var2 = (g76) g76Var;
            ll5 ll5VarF = l68.f(ll5Var, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarF);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, ka1VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            if (g76Var2 != null) {
                b33Var2.b0(172668376);
                String str3 = (String) g76Var2.X;
                sw8 sw8Var = f87.a;
                z3 = z;
                z69.b(str3, null, j2, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, f87.c(0.94f, 54), b33Var2, (i3 << 3) & 896, 24576, 113658);
                b33Var = b33Var2;
                d6.j(b33Var, l68.h(il5.b, 4.0f));
                String str4 = (String) g76Var2.Y;
                ax2 ax2Var = ax2.l0;
                ax2Var.getClass();
                z69.b(str4, null, j3, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, new b89(0L, hk8.h(15), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 20.7f), null, 16646105), b33Var2, i3 & 896, 0, 130042);
                b33Var.q(z2);
            } else {
                b33Var = b33Var2;
                z3 = z;
                b33Var.b0(172974904);
                ax2 ax2Var2 = ax2.m0;
                ax2Var2.getClass();
                z69.b(str2, null, j3, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, new b89(0L, hk8.h(17), ax2Var2, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 23.46f), null, 16646105), b33Var, i3 & 896, 0, 130042);
                b33Var.q(z2);
            }
            b33Var.q(z3);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cb6(ta7Var, j2, j3, ll5Var, i2, (byte) 2);
        }
    }

    public static final void o(b69 b69Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2080741862);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(b69Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            mj7.P(b69Var, ce1Var, b33Var, i3 & 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mb1(b69Var, ce1Var, i2, b2);
        }
    }

    public static ll5 o0(ll5 ll5Var, zg9 zg9Var) {
        return rr5.C(ll5Var).c(new g68(zg9Var));
    }

    public static final void p(final c21 c21Var, final u45 u45Var, final int i2, final int i3, final long j2, final long j3, ll5 ll5Var, lf1 lf1Var, final int i4) {
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1535700630);
        int i5 = (b33Var.i(c21Var) ? 4 : 2) | i4 | (b33Var.g(u45Var) ? 32 : 16) | (b33Var.e(i2) ? 256 : 128) | (b33Var.e(i3) ? 2048 : 1024);
        if ((i4 & 24576) == 0) {
            i5 |= b33Var.f(j2) ? 16384 : 8192;
        }
        int i6 = i5 | (b33Var.f(j3) ? 131072 : 65536);
        if (b33Var.S(i6 & 1, (599187 & i6) != 599186)) {
            boolean z = ((i6 & 14) == 4 || b33Var.i(c21Var)) | ((i6 & 112) == 32) | ((i6 & 896) == 256) | ((i6 & 7168) == 2048) | ((57344 & i6) == 16384) | ((i6 & 458752) == 131072);
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                h13 h13Var = new h13() { // from class: h01
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        n92 n92Var = (n92) obj;
                        n92Var.getClass();
                        u45 u45Var2 = u45Var;
                        long jH = u45Var2.a.h() - u45Var2.e;
                        List list = c21Var.i;
                        z01 z01Var = (z01) i81.M0(i2, list);
                        int i7 = i3;
                        long j4 = (z01Var == null && (z01Var = (z01) i81.M0(i7 + (-1), list)) == null) ? 0L : z01Var.a;
                        z01 z01Var2 = (z01) i81.M0(i7, list);
                        dj9 dj9Var = dj9.a;
                        if (z01Var2 != null) {
                            long j5 = z01Var2.a;
                            float f2 = jH - j4;
                            long j6 = j5 - j4;
                            if (j6 < 1) {
                                j6 = 1;
                            }
                            float fA = v62.A(1.0f - (f2 / j6), 0.0f, 1.0f);
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f) & 4294967295L);
                            n92.M(n92Var, p81.c(j2, 0.12f), 0L, 0L, jFloatToRawIntBits, null, 0.0f, 246);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32)) * fA;
                            if (fIntBitsToFloat > 0.0f) {
                                long j7 = j3;
                                n92.b0(n92Var, n69.q(r55.Z(new p81(p81.c(j7, 0.55f)), new p81(j7)), fIntBitsToFloat, 8), 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) & 4294967295L), jFloatToRawIntBits, 0.0f, null, 242);
                            }
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(h13Var);
                objP = h13Var;
            }
            ll5Var2 = ll5Var;
            l80.a(ll5Var2, (h13) objP, b33Var, 6);
        } else {
            ll5Var2 = ll5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final ll5 ll5Var3 = ll5Var2;
            zb7VarU.d = new v13() { // from class: i01
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    s38.p(c21Var, u45Var, i2, i3, j2, j3, ll5Var3, (lf1) obj, o42.t0(i4 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final int p0(long j2) {
        return ((int) (p81.e(j2) * 255.0f)) | (((int) (p81.h(j2) * 255.0f)) << 16) | (-16777216) | (((int) (p81.g(j2) * 255.0f)) << 8);
    }

    public static final void q(fc5 fc5Var, boolean z, lf1 lf1Var, int i2) {
        int i3;
        Object ybVar;
        zq5 zq5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(141919468);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(fc5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.h(z) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            String str = fc5Var.a;
            wc5 wc5Var = fc5Var.d;
            boolean zG = b33Var.g(str);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            ek1 ek1Var = null;
            if (zG || objP == zh0Var) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            Uri uri = wc5Var.n;
            Uri uri2 = wc5Var.n;
            boolean zG2 = b33Var.g(zq5Var2) | b33Var.i(context) | b33Var.i(fc5Var);
            Object objP2 = b33Var.P();
            if (zG2 || objP2 == zh0Var) {
                zq5Var = zq5Var2;
                ybVar = new yb((Object) context, (Object) fc5Var, (Object) zq5Var, ek1Var, (byte) 26, false);
                b33Var.k0(ybVar);
            } else {
                ybVar = objP2;
                zq5Var = zq5Var2;
            }
            mj7.W(b33Var, (v13) ybVar, uri);
            long j2 = -72057594037927936L;
            if (z) {
                b33Var.b0(1675403249);
                mp2 mp2Var = l68.c;
                bf3 bf3Var = oz.z;
                de0.a(bi1.h(mp2Var, -72057594037927936L, bf3Var), b33Var, 6);
                boolean zG3 = b33Var.g(uri2);
                Object objP3 = b33Var.P();
                if (zG3 || objP3 == zh0Var) {
                    vk3 vk3Var = new vk3(context);
                    vk3Var.c = uri2;
                    vk3Var.c(64);
                    objP3 = vk3Var.a();
                    b33Var.k0(objP3);
                }
                yk3 yk3Var = (yk3) objP3;
                Object objP4 = b33Var.P();
                if (objP4 == zh0Var) {
                    objP4 = new lj5(b2);
                    b33Var.k0(objP4);
                }
                k02.a(yk3Var, l80.z(yd5.C(mp2Var, (h13) objP4)), kj1.a, b33Var, 1573296);
                de0.a(bi1.h(mp2Var, p81.c(-72057594037927936L, 0.45f), bf3Var), b33Var, 6);
                b33Var.q(false);
            } else {
                b33Var.b0(1675919554);
                p81 p81Var = (p81) zq5Var.getValue();
                de0.a(bi1.g(l68.c, p81Var == null ? n69.q(r55.Z(new p81(-60189285139087360L), new p81(j2)), 0.0f, 14) : n69.q(r55.Z(new p81(r(p81Var, 0.75f)), new p81(r(p81Var, 0.45f)), new p81(j2)), 0.0f, 14)), b33Var, 0);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ak5(fc5Var, z, i2, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q0(fk1 fk1Var) {
        a02 a02Var;
        if (fk1Var instanceof a02) {
            a02Var = (a02) fk1Var;
            int i2 = a02Var.i0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a02Var.i0 = i2 - Integer.MIN_VALUE;
            } else {
                a02Var = new a02(fk1Var);
            }
        }
        Object obj = a02Var.h0;
        int i3 = a02Var.i0;
        if (i3 == 0) {
            x32.R(obj);
            a02Var.i0 = 1;
            dt0 dt0Var = new dt0(1, a52.N(a02Var));
            dt0Var.q();
            if (dt0Var.o() == jm1.X) {
                return;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            x32.R(obj);
        }
        ju1.j();
    }

    public static final long r(p81 p81Var, float f2) {
        long j2 = p81Var.a;
        return k75.e(p81.h(j2) * f2, p81.g(j2) * f2, p81.e(j2) * f2, 0.0f, 24);
    }

    public static final Bundle r0(g76... g76VarArr) {
        Bundle bundle = new Bundle(g76VarArr.length);
        for (g76 g76Var : g76VarArr) {
            String str = (String) g76Var.X;
            Object obj = g76Var.Y;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        w57.j("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, 34);
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    w57.j("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, 34);
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final void s(ta7 ta7Var, lf1 lf1Var, int i2) {
        int i3;
        ta7 ta7Var2;
        b33 b33Var;
        ma1 ma1Var = ma1.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(707562216);
        if ((i2 & 6) == 0) {
            i3 = (b33Var2.g(ma1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var2.g(ta7Var) : b33Var2.i(ta7Var) ? 32 : 16;
        }
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            o97 o97Var = ta7Var.e;
            int iD0 = D0(o97Var, v87.X);
            long jC = o97.c(iD0) << 32;
            um umVarV0 = V0(180, 0.9f, 90.0f, b33Var2);
            um umVarV02 = V0(440, 0.75f, 220.0f, b33Var2);
            il5 il5Var = il5.b;
            ll5 ll5VarA = ma1Var.a(l68.f(il5Var, 1.0f), 1.0f, true);
            ta7Var2 = ta7Var;
            st3.c(ll5VarA, null, rw.Y(-1439671106, new d60(o97Var.b(1) << 32, umVarV0, ta7Var, o97Var, umVarV02), b33Var2), b33Var2, 3072, 6);
            String strF1 = f1(wl1.k(24.0f, R.string.you_recap_kicker, b33Var2, b33Var2, il5Var) + " · " + ta7Var2.c);
            sw8 sw8Var = f87.a;
            z69.b(strF1, sa7.e(il5Var, 480, 8.0f, b33Var2, 438, 4), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.b(13, 2), b33Var2, 0, 0, 131064);
            d6.j(b33Var2, l68.h(il5Var, 8.0f));
            b33Var = b33Var2;
            ll5 ll5VarE = sa7.e(il5Var, 540, 0.0f, b33Var, 54, 6);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarE);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            String strH = ta7Var2.d.a;
            if (strH == null) {
                strH = um2.h(b33Var, -1503527369, R.string.you_recap_kicker, b33Var, false);
            } else {
                b33Var.b0(-1503527803);
                b33Var.q(false);
            }
            sa7.b(strH, f87.c(0.94f, 76), jC, 76, 34, 2, null, 0, b33Var, 224256, 192);
            wl1.v(b33Var, true, il5Var, 20.0f, b33Var);
        } else {
            ta7Var2 = ta7Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w87(ta7Var2, i2, (byte) 12);
        }
    }

    public static final void t(rs7 rs7Var, ce3 ce3Var, wp7 wp7Var, ny3 ny3Var, lf1 lf1Var, int i2) {
        rs7Var.getClass();
        List list = rs7Var.e;
        ce3Var.getClass();
        int i3 = ce3Var.i;
        ny3Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1644608198);
        int i4 = i2 | (b33Var.g(rs7Var) ? 4 : 2) | (b33Var.g(ce3Var) ? 32 : 16) | (b33Var.i(wp7Var) ? 256 : 128) | (b33Var.g(ny3Var) ? 2048 : 1024);
        byte b2 = 1;
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            int i5 = ce3Var.j * i3;
            boolean zG = b33Var.g(list) | b33Var.e(i5);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = i81.C0(list, i5);
                b33Var.k0(objP);
            }
            List list2 = (List) objP;
            int iMin = ((Math.min(list.size(), i5) + i3) - 1) / i3;
            if (iMin < 1) {
                iMin = 1;
            }
            boolean zI = b33Var.i(list2);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new jx1(list2, (byte) 2);
                b33Var.k0(objP2);
            }
            kx1 kx1VarB = w66.b(0, (f13) objP2, b33Var, 3);
            float f2 = ce3Var.k + 0.0f;
            b33Var.b0(-79474103);
            float fQ = ((r02) b33Var.k(jg1.i)).Q(((dh9) b33Var.k(i89.b)).i.b.c);
            b33Var.q(false);
            w22.a(20.0f, 1769856, 32664, t.s0, null, rw.Y(2048898854, new bc3(list2, ce3Var, f2, wp7Var, ny3Var), b33Var), b33Var, null, l68.h(l68.f(il5.b, 1.0f), (14.0f * (iMin - 1)) + 0.0f + ((6.0f + f2 + 0.0f + fQ + 0.0f) * iMin) + 0.0f + 0.0f), null, null, null, rr5.i(20.0f, 2), kx1VarB, null, null, false);
            if (list2.size() > 1) {
                b33Var.b0(-79450384);
                int size = list2.size();
                boolean zG2 = b33Var.g(kx1VarB);
                Object objP3 = b33Var.P();
                if (zG2 || objP3 == zh0Var) {
                    objP3 = new v03(kx1VarB, b2);
                    b33Var.k0(objP3);
                }
                N(size, (f13) objP3, b33Var, 0);
            } else {
                b33Var.b0(1832045756);
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 10, i2, rs7Var, ce3Var, wp7Var, ny3Var);
        }
    }

    public static final void u(c22 c22Var, float f2, wp7 wp7Var, ny3 ny3Var, lf1 lf1Var, int i2) {
        Object y40Var;
        sp5 sp5Var;
        boolean z;
        hl3 hl3VarF;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1634541236);
        int i3 = i2 | (b33Var.g(c22Var) ? 4 : 2) | (b33Var.d(f2) ? 32 : 16) | (b33Var.i(wp7Var) ? 256 : 128) | (b33Var.g(ny3Var) ? 2048 : 1024);
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            sp5 sp5Var2 = c22Var.b;
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strT0 = T0(sp5Var2, f2, b33Var, 0);
            pj8 pj8VarU0 = U0(sp5Var2, b33Var, 0);
            il5 il5Var = il5.b;
            ll5 ll5VarO = l68.o(il5Var, f2);
            boolean zI = b33Var.i(sp5Var2);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new fc1(sp5Var2, b2);
                b33Var.k0(objP);
            }
            f13 f13Var = (f13) objP;
            boolean zI2 = ((i3 & 7168) == 2048) | ((i3 & 14) == 4) | ((i3 & 896) == 256 || b33Var.i(wp7Var)) | b33Var.i(sp5Var2);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                sp5Var = sp5Var2;
                y40Var = new y40((Object) c22Var, (Object) wp7Var, (Object) sp5Var, (Object) ny3Var, (byte) 9);
                b33Var.k0(y40Var);
            } else {
                y40Var = objP2;
                sp5Var = sp5Var2;
            }
            ll5 ll5VarV0 = v0(ll5VarO, 0.0f, f13Var, (f13) y40Var, b33Var, 0, 1);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarV0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarM = l68.m(il5Var, f2);
            fk7 fk7Var = te3.a;
            ll5 ll5VarH = bi1.h(rr5.B(ll5VarM, sp5Var instanceof yt ? hk7.a : ((ez4) b33Var.k(i89.c)).a ? te3.a : te3.b), x0(b33Var), oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            sp5 sp5Var3 = sp5Var;
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            e(strT0, l68.c, b33Var, 48);
            wl1.v(b33Var, true, il5Var, 6.0f, b33Var);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            if (((Boolean) pj8VarU0.getValue()).booleanValue()) {
                b33Var.b0(1575636247);
                if (wp7Var.b.e()) {
                    hl3 hl3Var = tq1.h;
                    e86 e86Var = di3.a;
                    hl3VarF = wl1.f(hl3Var, "pause");
                } else {
                    hl3 hl3Var2 = tq1.g;
                    e86 e86Var2 = di3.a;
                    hl3VarF = wl1.f(hl3Var2, "play");
                }
                hl3 hl3Var3 = hl3VarF;
                z = false;
                fi3.a(hl3Var3, null, l68.m(il5Var, 12.0f), k76Var.e, b33Var, 432, 0);
                d6.j(b33Var, l68.o(il5Var, 4.0f));
                b33Var.q(false);
            } else {
                z = false;
                b33Var.b0(1575825564);
                b33Var.q(false);
            }
            z69.b(sp5Var3.getTitle(), new e84(1.0f, true), k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).i, b33Var, 0, 24960, 110584);
            b33Var = b33Var;
            if (c22Var.c) {
                b33Var.b0(1576024212);
                fi3.a(y4a.h, null, l68.m(il5Var, 12.0f), k76Var.f, b33Var, 432, 0);
                b33Var.q(z);
            } else if (sp5Var3 instanceof oc9) {
                b33Var.b0(1576245180);
                b33Var.q(z);
            } else {
                b33Var.b0(1576153451);
                e86 e86Var3 = di3.a;
                fi3.a(wl1.f(null, "chevron_right"), null, l68.m(il5Var, 16.0f), k76Var.f, b33Var, 432, 0);
                b33Var.q(z);
            }
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fc3(c22Var, f2, wp7Var, ny3Var, i2, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06b6  */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7, types: [int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(sp5 sp5Var, ce3 ce3Var, ny3 ny3Var, v13 v13Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var;
        String strQ0;
        il5 il5Var;
        Object obj;
        boolean z;
        ll5 ll5VarZ;
        ne1 ne1Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        do3 do3Var;
        ne1 ne1Var4;
        vs vsVar;
        ?? r15;
        lb0 lb0Var;
        boolean z2;
        b33 b33Var2;
        b33 b33Var3;
        sp5 sp5Var2 = sp5Var;
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(335600435);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var4.g(sp5Var2) : b33Var4.i(sp5Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var4.g(ce3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var4.g(ny3Var) : b33Var4.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var4.i(v13Var) ? 2048 : 1024;
        }
        if (b33Var4.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var4.P();
            zh0 zh0Var = kf1.a;
            Object obj2 = objP;
            if (objP == zh0Var) {
                x64[] x64VarArr = new x64[1];
                b33Var4.k0(x64VarArr);
                obj2 = x64VarArr;
            }
            x64[] x64VarArr2 = (x64[]) obj2;
            Context context = (Context) b33Var4.k(ch.b);
            float f2 = ce3Var.d;
            float f3 = f2 + 0.0f;
            int i4 = i3 & 14;
            String strT0 = T0(sp5Var2, f2, b33Var4, i4);
            boolean z3 = i4 == 4 || ((i3 & 8) != 0 && b33Var4.g(sp5Var2));
            Object objP2 = b33Var4.P();
            if (z3 || objP2 == zh0Var) {
                e99 e99VarJ0 = o42.j0(64, sp5Var2.a());
                objP2 = e99VarJ0 != null ? o42.q0(e99VarJ0, 128) : null;
                b33Var4.k0(objP2);
            }
            vm vmVarQ0 = Q0((String) objP2, b33Var4);
            dl7 dl7Var = (dl7) b33Var4.k(bl7.a);
            pj8 pj8VarU0 = U0(sp5Var2, b33Var4, i4);
            boolean z4 = i4 == 4 || ((i3 & 8) != 0 && b33Var4.g(sp5Var2));
            Object objP3 = b33Var4.P();
            Object obj3 = objP3;
            if (z4 || objP3 == zh0Var) {
                if (sp5Var2 instanceof oc9) {
                    oc9 oc9Var = (oc9) sp5Var2;
                    List list = oc9Var.c;
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((fv) it.next()).a);
                    }
                    String strN = y76.N(arrayList);
                    if (strN.length() <= 0) {
                        strN = null;
                    }
                    String strL = nc1.l(oc9Var.e);
                    if (strL.length() <= 0) {
                        strL = null;
                    }
                    strQ0 = i81.Q0(rt.J0(new String[]{strN, strL}), " • ", null, null, null, 62);
                } else if (sp5Var2 instanceof bc) {
                    bc bcVar = (bc) sp5Var2;
                    List list2 = bcVar.c;
                    ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((fv) it2.next()).a);
                    }
                    String strN2 = y76.N(arrayList2);
                    if (strN2.length() <= 0) {
                        strN2 = null;
                    }
                    Integer num = bcVar.d;
                    strQ0 = i81.Q0(rt.J0(new String[]{strN2, num != null ? String.valueOf(num.intValue()) : null}), " • ", null, null, null, 62);
                } else if (sp5Var2 instanceof yt) {
                    String str = ((yt) sp5Var2).d;
                    if (str != null) {
                        boolean zF = zp8.F(str, " lagu", false);
                        strQ0 = str;
                        if (!zF) {
                            strQ0 = null;
                        }
                        if (strQ0 == null) {
                            strQ0 = "";
                        }
                    }
                } else if (!(sp5Var2 instanceof nj6)) {
                    k91.d();
                    return;
                } else {
                    nj6 nj6Var = (nj6) sp5Var2;
                    fv fvVar = nj6Var.c;
                    strQ0 = i81.Q0(i81.s1(i81.w1(rt.J0(new String[]{fvVar != null ? fvVar.a : null, nj6Var.e}))), " • ", null, null, null, 62);
                }
                b33Var4.k0(strQ0);
                obj3 = strQ0;
            }
            String str2 = (String) obj3;
            long jC = p81.c(((k76) b33Var4.k(i89.a)).e, 0.08f);
            il5 il5Var2 = il5.b;
            ll5 ll5VarO = l68.o(il5Var2, f3);
            boolean zI = b33Var4.i(x64VarArr2);
            Object objP4 = b33Var4.P();
            if (zI || objP4 == zh0Var) {
                il5Var = il5Var2;
                o03 o03Var = new o03(x64VarArr2, (byte) 3);
                b33Var4.k0(o03Var);
                obj = o03Var;
            } else {
                il5Var = il5Var2;
                obj = objP4;
            }
            ll5 ll5VarA = st3.A(ll5VarO, (h13) obj);
            boolean zI2 = ((i3 & 7168) == 2048) | b33Var4.i(x64VarArr2) | (i4 == 4 || ((i3 & 8) != 0 && b33Var4.i(sp5Var2)));
            Object objP5 = b33Var4.P();
            Object obj4 = objP5;
            if (zI2 || objP5 == zh0Var) {
                eb ebVar = new eb((Object) x64VarArr2, (Object) sp5Var2, (Object) v13Var, (byte) 23);
                b33Var4.k0(ebVar);
                obj4 = ebVar;
            }
            f13 f13Var = (f13) obj4;
            boolean z5 = (i4 == 4 || ((i3 & 8) != 0 && b33Var4.i(sp5Var2))) | ((i3 & 896) == 256 || ((i3 & 512) != 0 && b33Var4.i(ny3Var)));
            Object objP6 = b33Var4.P();
            Object obj5 = objP6;
            if (z5 || objP6 == zh0Var) {
                hc1 hc1Var = new hc1(sp5Var2, ny3Var);
                b33Var4.k0(hc1Var);
                obj5 = hc1Var;
            }
            il5 il5Var3 = il5Var;
            int i5 = i3;
            ll5 ll5VarV0 = v0(ll5VarA, 0.97f, f13Var, (f13) obj5, b33Var4, 48, 0);
            fk7 fk7Var = te3.c;
            ll5 ll5VarJ = bi1.j(y06.K(rr5.B(ll5VarV0, fk7Var), new lq(vmVarQ0, (byte) 9)), 1.0f, jC, fk7Var);
            vs vsVar2 = rw.e;
            lb0 lb0Var2 = t.v0;
            ka1 ka1VarA = ia1.a(vsVar2, lb0Var2, b33Var4, 0);
            int iHashCode = Long.hashCode(b33Var4.U);
            sb6 sb6VarM = b33Var4.m();
            ll5 ll5VarB = bi1.B(b33Var4, ll5VarJ);
            ff1.l.getClass();
            b33Var4.e0();
            boolean z6 = b33Var4.T;
            do3 do3Var2 = p74.W0;
            if (z6) {
                b33Var4.l(do3Var2);
            } else {
                b33Var4.n0();
            }
            ne1 ne1Var5 = t.O0;
            nl8.B(b33Var4, ne1Var5, ka1VarA);
            ne1 ne1Var6 = t.N0;
            nl8.B(b33Var4, ne1Var6, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var7 = t.P0;
            nl8.B(b33Var4, ne1Var7, numValueOf);
            nl8.y(b33Var4);
            ne1 ne1Var8 = t.M0;
            nl8.B(b33Var4, ne1Var8, ll5VarB);
            ll5 ll5VarM = l68.m(il5Var3, f3);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var4.U);
            sb6 sb6VarM2 = b33Var4.m();
            ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarM);
            b33Var4.e0();
            if (b33Var4.T) {
                b33Var4.l(do3Var2);
            } else {
                b33Var4.n0();
            }
            nl8.B(b33Var4, ne1Var5, b85VarC);
            nl8.B(b33Var4, ne1Var6, sb6VarM2);
            fo0.t(iHashCode2, b33Var4, ne1Var7, b33Var4);
            nl8.B(b33Var4, ne1Var8, ll5VarB2);
            e(strT0, l68.c, b33Var4, 48);
            nb0 nb0Var = t.q0;
            pe0 pe0Var = pe0.a;
            de0.a(y06.L(l68.h(l68.f(pe0Var.a(il5Var3, nb0Var), 1.0f), 48.0f), new lq(vmVarQ0, (byte) 7)), b33Var4, 0);
            if (((Boolean) pj8VarU0.getValue()).booleanValue()) {
                b33Var4.b0(761122477);
                gf8.a(pe0Var, yw5.b(), b33Var4, 6);
                b33Var4.q(false);
            } else if ((sp5Var2 instanceof oc9) || (sp5Var2 instanceof bc)) {
                b33Var4.b0(761245702);
                ll5 ll5VarM2 = l68.m(pe0Var.a(il5Var3, t.r0), 44.0f);
                if (sp5Var2 instanceof bc) {
                    b33Var4.b0(-945269300);
                    boolean zI3 = b33Var4.i(context) | (i4 == 4 || ((i5 & 8) != 0 && b33Var4.i(sp5Var2)));
                    Object objP7 = b33Var4.P();
                    if (!zI3) {
                        Object obj6 = objP7;
                        if (objP7 == zh0Var) {
                            zb1 zb1Var = new zb1(context, sp5Var2, (byte) 1);
                            b33Var4.k0(zb1Var);
                            obj6 = zb1Var;
                        }
                        ll5VarZ = eh9.Z(il5Var3, false, null, null, (f13) obj6, 15);
                        z = false;
                        b33Var4.q(false);
                    }
                } else {
                    z = false;
                    b33Var4.b0(-945267457);
                    b33Var4.q(false);
                    ll5VarZ = il5Var3;
                }
                ll5 ll5VarF0 = rr5.f0(ll5VarM2.c(ll5VarZ), 6.0f);
                nb0 nb0Var2 = t.n0;
                b85 b85VarC2 = de0.c(nb0Var2, z);
                int iHashCode3 = Long.hashCode(b33Var4.U);
                sb6 sb6VarM3 = b33Var4.m();
                ll5 ll5VarB3 = bi1.B(b33Var4, ll5VarF0);
                b33Var4.e0();
                if (b33Var4.T) {
                    b33Var4.l(do3Var2);
                } else {
                    b33Var4.n0();
                }
                nl8.B(b33Var4, ne1Var5, b85VarC2);
                nl8.B(b33Var4, ne1Var6, sb6VarM3);
                fo0.t(iHashCode3, b33Var4, ne1Var7, b33Var4);
                nl8.B(b33Var4, ne1Var8, ll5VarB3);
                ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var3, 32.0f), hk7.a), p81.c(-72057594037927936L, 0.4f), oz.z);
                b85 b85VarC3 = de0.c(nb0Var2, false);
                int iHashCode4 = Long.hashCode(b33Var4.U);
                sb6 sb6VarM4 = b33Var4.m();
                ll5 ll5VarB4 = bi1.B(b33Var4, ll5VarH);
                b33Var4.e0();
                if (b33Var4.T) {
                    b33Var4.l(do3Var2);
                } else {
                    b33Var4.n0();
                }
                nl8.B(b33Var4, ne1Var5, b85VarC3);
                nl8.B(b33Var4, ne1Var6, sb6VarM4);
                fo0.t(iHashCode4, b33Var4, ne1Var7, b33Var4);
                nl8.B(b33Var4, ne1Var8, ll5VarB4);
                hl3 hl3Var = tq1.g;
                e86 e86Var = di3.a;
                hl3 hl3VarF = wl1.f(hl3Var, "play");
                ll5 ll5VarJ0 = rr5.j0(il5Var3, 2.0f, 0.0f, 0.0f, 0.0f, 14);
                il5Var3 = il5Var3;
                ll5 ll5VarM3 = l68.m(ll5VarJ0, 16.0f);
                ne1Var = ne1Var5;
                ne1Var2 = ne1Var6;
                ne1Var3 = ne1Var7;
                do3Var = do3Var2;
                ne1Var4 = ne1Var8;
                vsVar = vsVar2;
                r15 = 0;
                lb0Var = lb0Var2;
                fi3.a(hl3VarF, null, ll5VarM3, -4294967296L, b33Var4, 3504, 0);
                b33 b33Var5 = b33Var4;
                z2 = true;
                u06.w(b33Var5, true, true, false);
                b33Var2 = b33Var5;
                b33Var2.q(z2);
                ll5 ll5VarI0 = rr5.i0(l68.f(il5Var3, 1.0f), 14.0f, 2.0f, 12.0f, 12.0f);
                ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, r15);
                int iHashCode5 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM5 = b33Var2.m();
                ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarI0);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.n0();
                } else {
                    b33Var2.l(do3Var);
                }
                nl8.B(b33Var2, ne1Var, ka1VarA2);
                nl8.B(b33Var2, ne1Var2, sb6VarM5);
                fo0.t(iHashCode5, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB5);
                String title = sp5Var.getTitle();
                rb2 rb2Var = i89.b;
                b33Var3 = b33Var2;
                boolean z7 = r15;
                z69.b(title, null, -4294967296L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var2.k(rb2Var)).c, 0L, hk8.h(15), null, null, null, null, 0L, null, 0, hk8.h(20), null, 0, 16646141), b33Var3, 384, 24960, 110586);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
                int iHashCode6 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM6 = b33Var3.m();
                ll5 ll5VarB6 = bi1.B(b33Var3, il5Var3);
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.n0();
                } else {
                    b33Var3.l(do3Var);
                }
                nl8.B(b33Var3, ne1Var, el7VarA);
                nl8.B(b33Var3, ne1Var2, sb6VarM6);
                fo0.t(iHashCode6, b33Var3, ne1Var3, b33Var3);
                nl8.B(b33Var3, ne1Var4, ll5VarB6);
                long jC2 = p81.c(-4294967296L, 0.74f);
                sp5Var2 = sp5Var;
                if (!(sp5Var2 instanceof oc9)) {
                    b33Var3.b0(-1530711548);
                    Set set = dl7Var.a;
                    oc9 oc9Var2 = (oc9) sp5Var2;
                    String str3 = oc9Var2.a;
                    if (set.contains(str3)) {
                        b33Var3.b0(2028833629);
                        e86 e86Var2 = di3.a;
                        w(jC2, di3.a("heart_filled", new qy(null, z7 ? (byte) 1 : (byte) 0)), b33Var3);
                    } else {
                        b33Var3.b0(-1530641953);
                    }
                    b33Var3.q(z7);
                    if (oc9Var2.g) {
                        b33Var3.b0(2028835740);
                        hl3 hl3VarF2 = f72.F();
                        e86 e86Var3 = di3.a;
                        w(jC2, di3.a("explicit", new qy(hl3VarF2, (byte) 1)), b33Var3);
                    } else {
                        b33Var3.b0(-1530577473);
                    }
                    b33Var3.q(z7);
                    if (dl7Var.d.contains(str3)) {
                        b33Var3.b0(2028838490);
                        r55.b(rr5.j0(il5Var3, 0.0f, 0.0f, 2.0f, 0.0f, 11), 12.0f, 0L, b33Var3, 54, 4);
                    } else if (dl7Var.c.contains(str3)) {
                        b33Var3.b0(2028841627);
                        hl3 hl3VarQ = ym8.q();
                        e86 e86Var4 = di3.a;
                        w(jC2, di3.a("offline", new qy(hl3VarQ, (byte) 1)), b33Var3);
                    } else {
                        b33Var3.b0(-1530395937);
                    }
                    b33Var3.q(z7);
                    b33Var3.q(z7);
                } else if ((sp5Var2 instanceof bc) && ((bc) sp5Var2).f) {
                    b33Var3.b0(-1530334402);
                    hl3 hl3VarF3 = f72.F();
                    e86 e86Var5 = di3.a;
                    w(jC2, di3.a("explicit", new qy(hl3VarF3, (byte) 1)), b33Var3);
                    b33Var3.q(z7);
                } else {
                    b33Var3.b0(-1530271937);
                    b33Var3.q(z7);
                }
                z69.b(str2, null, jC2, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).j, b33Var3, 384, 24960, 110586);
                b33 b33Var6 = b33Var3;
                u06.w(b33Var6, true, true, true);
                b33Var = b33Var6;
            } else {
                b33Var4.b0(761927051);
                b33Var4.q(false);
            }
            vsVar = vsVar2;
            r15 = 0;
            do3Var = do3Var2;
            ne1Var3 = ne1Var7;
            ne1Var2 = ne1Var6;
            ne1Var4 = ne1Var8;
            ne1Var = ne1Var5;
            lb0Var = lb0Var2;
            z2 = true;
            b33Var2 = b33Var4;
            b33Var2.q(z2);
            ll5 ll5VarI02 = rr5.i0(l68.f(il5Var3, 1.0f), 14.0f, 2.0f, 12.0f, 12.0f);
            ka1 ka1VarA22 = ia1.a(vsVar, lb0Var, b33Var2, r15);
            int iHashCode52 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM52 = b33Var2.m();
            ll5 ll5VarB52 = bi1.B(b33Var2, ll5VarI02);
            b33Var2.e0();
            if (b33Var2.T) {
            }
            nl8.B(b33Var2, ne1Var, ka1VarA22);
            nl8.B(b33Var2, ne1Var2, sb6VarM52);
            fo0.t(iHashCode52, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB52);
            String title2 = sp5Var.getTitle();
            rb2 rb2Var2 = i89.b;
            b33Var3 = b33Var2;
            boolean z72 = r15;
            z69.b(title2, null, -4294967296L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var2.k(rb2Var2)).c, 0L, hk8.h(15), null, null, null, null, 0L, null, 0, hk8.h(20), null, 0, 16646141), b33Var3, 384, 24960, 110586);
            el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var3, 48);
            int iHashCode62 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM62 = b33Var3.m();
            ll5 ll5VarB62 = bi1.B(b33Var3, il5Var3);
            b33Var3.e0();
            if (b33Var3.T) {
            }
            nl8.B(b33Var3, ne1Var, el7VarA2);
            nl8.B(b33Var3, ne1Var2, sb6VarM62);
            fo0.t(iHashCode62, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB62);
            long jC22 = p81.c(-4294967296L, 0.74f);
            sp5Var2 = sp5Var;
            if (!(sp5Var2 instanceof oc9)) {
            }
            z69.b(str2, null, jC22, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var3.k(rb2Var2)).j, b33Var3, 384, 24960, 110586);
            b33 b33Var62 = b33Var3;
            u06.w(b33Var62, true, true, true);
            b33Var = b33Var62;
        } else {
            b33Var4.V();
            b33Var = b33Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1((byte) 3, i2, sp5Var2, ce3Var, ny3Var, v13Var);
        }
    }

    public static final ll5 v0(ll5 ll5Var, float f2, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2, int i3) {
        ll5Var.getClass();
        f13Var2.getClass();
        float f3 = (i3 & 1) != 0 ? 0.96f : f2;
        f13 f13Var3 = null;
        f13 f13Var4 = (i3 & 2) != 0 ? null : f13Var;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        Object obj = kf1.a;
        if (objP == obj) {
            objP = fo0.h(b33Var);
        }
        aq5 aq5Var = (aq5) objP;
        z83 z83Var = (z83) b33Var.k(jg1.m);
        byte b2 = 3;
        ll5 ll5VarQ = t32.Q(ll5Var, aq5Var, f3, b33Var, (i2 & 14) | 48 | ((i2 << 3) & 896));
        if (f13Var4 == null) {
            b33Var.b0(-909090114);
        } else {
            b33Var.b0(-909090113);
            boolean zI = b33Var.i(z83Var) | b33Var.g(f13Var4);
            Object objP2 = b33Var.P();
            if (zI || objP2 == obj) {
                objP2 = new sc0(z83Var, f13Var4, b2);
                b33Var.k0(objP2);
            }
            f13Var3 = (f13) objP2;
        }
        b33Var.q(false);
        return eh9.a0(ll5VarQ, aq5Var, null, false, null, null, f13Var3, f13Var2, 444);
    }

    public static final void w(long j2, hl3 hl3Var, lf1 lf1Var) {
        fi3.a(hl3Var, null, l68.m(rr5.j0(il5.b, 0.0f, 0.0f, 2.0f, 0.0f, 11), 15.0f), j2, lf1Var, 3504, 0);
    }

    public static final void w0(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                x32.e(th, th2);
            }
        }
    }

    public static final void x(List list, ce3 ce3Var, ny3 ny3Var, v13 v13Var, lf1 lf1Var, int i2) {
        ce3Var.getClass();
        ny3Var.getClass();
        v13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1423927815);
        int i3 = (b33Var.g(list) ? 4 : 2) | i2 | (b33Var.g(ce3Var) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var.g(ny3Var) : b33Var.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(v13Var) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new ne1((byte) 24);
                b33Var.k0(objP);
            }
            y(list, (v13) objP, rw.Y(-24028698, new zb3(ce3Var, ny3Var, v13Var, b2), b33Var), b33Var, (i3 & 14) | 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ac3(list, ce3Var, ny3Var, v13Var, i2, (byte) 1);
        }
    }

    public static final long x0(lf1 lf1Var) {
        return p81.c(((k76) ((b33) lf1Var).k(i89.a)).e, 0.06f);
    }

    public static final void y(List list, v13 v13Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1322684631);
        int i3 = i2 | (b33Var.g(list) ? 4 : 2);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            wb4 wb4VarA = yb4.a(0, 3, b33Var);
            t88 t88VarE0 = s22.e0(wb4VarA, b33Var);
            z46 z46VarI = rr5.i(20.0f, 2);
            ys ysVar = new ys(12.0f, true, new qi0((byte) 6));
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            boolean z = (i3 & 14) == 4;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new s4((Object) list, (Object) v13Var, (Object) ce1Var, (byte) 26);
                b33Var.k0(objP);
            }
            e32.c(ll5VarF, wb4VarA, z46VarI, ysVar, null, t88VarE0, false, null, (h13) objP, b33Var, 24966, 424);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 16, i2, (Object) list, (Object) v13Var, (Object) ce1Var);
        }
    }

    public static Object y0(int i2) {
        if (i2 >= 2 && i2 <= 1073741824 && Integer.highestOneBit(i2) == i2) {
            return i2 <= 256 ? new byte[i2] : i2 <= 65536 ? new short[i2] : new int[i2];
        }
        qi0.n(u06.k(i2, "must be power of 2 between 2^1 and 2^30: "));
        return null;
    }

    public static final void z(kz2 kz2Var, ce3 ce3Var, ny3 ny3Var, v13 v13Var, lf1 lf1Var, int i2) {
        int i3;
        oc9 oc9Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        boolean z;
        ne1 ne1Var3 = t.M0;
        ne1 ne1Var4 = t.P0;
        ne1 ne1Var5 = t.N0;
        ne1 ne1Var6 = t.O0;
        oc9 oc9Var2 = kz2Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1655987396);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(kz2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ce3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var.g(ny3Var) : b33Var.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(v13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = new x64[1];
                b33Var.k0(objP);
            }
            x64[] x64VarArr = (x64[]) objP;
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objP2 = b33Var.P();
            String strH = null;
            if (z2 || objP2 == obj) {
                e99 e99VarJ0 = o42.j0(64, oc9Var2.f);
                objP2 = e99VarJ0 != null ? o42.q0(e99VarJ0, 128) : null;
                b33Var.k0(objP2);
            }
            vm vmVarQ0 = Q0((String) objP2, b33Var);
            int i5 = kz2Var.d;
            String strT0 = T0(oc9Var2, ce3Var.e, b33Var, 0);
            boolean z3 = i4 == 4;
            Object objP3 = b33Var.P();
            if (z3 || objP3 == obj) {
                oc9 oc9Var3 = kz2Var.b;
                String str = oc9Var3.b;
                List list = oc9Var3.c;
                oc9Var = oc9Var2;
                ne1Var = ne1Var4;
                ne1Var2 = ne1Var5;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fv) it.next()).a);
                }
                String strN = y76.N(arrayList);
                if (strN.length() <= 0) {
                    strN = null;
                }
                objP3 = i81.Q0(rt.J0(new String[]{str, strN}), " • ", null, null, null, 62);
                b33Var.k0(objP3);
            } else {
                ne1Var = ne1Var4;
                ne1Var2 = ne1Var5;
                oc9Var = oc9Var2;
            }
            String str2 = (String) objP3;
            long jC = p81.c(((k76) b33Var.k(i89.a)).e, 0.08f);
            float f2 = ce3Var.e + 0.0f;
            float f3 = ce3Var.f + 0.0f;
            il5 il5Var = il5.b;
            ll5 ll5VarN = l68.n(il5Var, f2, f3);
            boolean zI = b33Var.i(x64VarArr);
            Object objP4 = b33Var.P();
            if (zI || objP4 == obj) {
                objP4 = new o03(x64VarArr, (byte) 2);
                b33Var.k0(objP4);
            }
            ll5 ll5VarA = st3.A(ll5VarN, (h13) objP4);
            boolean zI2 = ((i3 & 7168) == 2048) | b33Var.i(x64VarArr) | (i4 == 4);
            Object objP5 = b33Var.P();
            if (zI2 || objP5 == obj) {
                objP5 = new eb((Object) x64VarArr, (Object) kz2Var, (Object) v13Var, (byte) 22);
                b33Var.k0(objP5);
            }
            f13 f13Var = (f13) objP5;
            boolean z4 = ((i3 & 896) == 256 || ((i3 & 512) != 0 && b33Var.i(ny3Var))) | (i4 == 4);
            Object objP6 = b33Var.P();
            if (z4 || objP6 == obj) {
                objP6 = new by1(ny3Var, kz2Var, (byte) 15);
                b33Var.k0(objP6);
            }
            ll5 ll5VarV0 = v0(ll5VarA, 0.98f, f13Var, (f13) objP6, b33Var, 48, 0);
            fk7 fk7Var = te3.d;
            ll5 ll5VarJ = bi1.j(y06.K(rr5.B(ll5VarV0, fk7Var), new lq(vmVarQ0, (byte) 9)), 1.0f, jC, fk7Var);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, ka1VarA);
            ne1 ne1Var7 = ne1Var2;
            nl8.B(b33Var, ne1Var7, sb6VarM);
            ne1 ne1Var8 = ne1Var;
            fo0.t(iHashCode, b33Var, ne1Var8, b33Var);
            nl8.B(b33Var, ne1Var3, ll5VarB);
            ll5 ll5VarC = l68.f(il5Var, 1.0f).c(new e84(1.0f, true));
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, b85VarC);
            nl8.B(b33Var, ne1Var7, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var8, b33Var);
            nl8.B(b33Var, ne1Var3, ll5VarB2);
            e(strT0, l68.c, b33Var, 48);
            de0.a(y06.L(l68.h(l68.f(pe0.a.a(il5Var, t.q0), 1.0f), 110.0f), new lq(vmVarQ0, (byte) 7)), b33Var, 0);
            b33Var.q(true);
            ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f), 20.0f, 4.0f, 16.0f, 18.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarI0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, el7VarA);
            nl8.B(b33Var, ne1Var7, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var8, b33Var);
            nl8.B(b33Var, ne1Var3, ll5VarB3);
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, ka1VarA2);
            nl8.B(b33Var, ne1Var7, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var8, b33Var);
            nl8.B(b33Var, ne1Var3, ll5VarB4);
            String strJ = un9.j(s[v62.B(kz2Var.c, 0, 4)], new Object[]{str2}, b33Var);
            rb2 rb2Var = i89.b;
            z69.b(strJ, null, p81.c(-4294967296L, 0.62f), 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).l, b33Var, 384, 24960, 110586);
            d6.j(b33Var, l68.h(il5Var, 3.0f));
            oc9 oc9Var4 = oc9Var;
            z69.b(oc9Var4.b, null, -4294967296L, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89.a(((dh9) b33Var.k(rb2Var)).c, 0L, hk8.h(19), null, null, null, null, 0L, null, 0, hk8.h(24), null, 0, 16646141), b33Var, 384, 24960, 110586);
            List list2 = oc9Var4.c;
            ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((fv) it2.next()).a);
            }
            String strN2 = y76.N(arrayList2);
            if (strN2.length() <= 0) {
                strN2 = null;
            }
            if (i5 > 0) {
                b33Var.b0(-3253488);
                strH = un9.h(R.plurals.home_plays, i5, new Object[]{Integer.valueOf(i5)}, b33Var);
                z = false;
            } else {
                z = false;
                b33Var.b0(-100794391);
            }
            b33Var.q(z);
            z69.b(i81.Q0(rt.J0(new String[]{strN2, strH}), " • ", null, null, null, 62), null, p81.c(-4294967296L, 0.74f), 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 384, 24960, 110586);
            fo0.w(b33Var, true, il5Var, 12.0f, b33Var);
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 44.0f), hk7.a), p81.c(-4294967296L, 0.18f), oz.z);
            b85 b85VarC2 = de0.c(t.n0, false);
            int iHashCode5 = Long.hashCode(b33Var.U);
            sb6 sb6VarM5 = b33Var.m();
            ll5 ll5VarB5 = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, b85VarC2);
            nl8.B(b33Var, ne1Var7, sb6VarM5);
            fo0.t(iHashCode5, b33Var, ne1Var8, b33Var);
            nl8.B(b33Var, ne1Var3, ll5VarB5);
            hl3 hl3Var = tq1.g;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var, "play"), null, l68.m(rr5.j0(il5Var, 2.0f, 0.0f, 0.0f, 0.0f, 14), 22.0f), -4294967296L, b33Var, 3504, 0);
            b33Var = b33Var;
            u06.w(b33Var, true, true, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1((byte) 1, i2, kz2Var, ce3Var, ny3Var, v13Var);
        }
    }

    public static final Object z0(long j2, ek1 ek1Var) {
        if (j2 > 0) {
            dt0 dt0Var = new dt0(1, a52.N(ek1Var));
            dt0Var.q();
            if (j2 < Long.MAX_VALUE) {
                H0(dt0Var.i0).b0(j2, dt0Var);
            }
            Object objO = dt0Var.o();
            if (objO == jm1.X) {
                return objO;
            }
        }
        return dj9.a;
    }

    public g1 E0(p1 p1Var) {
        g1 g1Var;
        g1 g1Var2 = g1.d;
        synchronized (p1Var) {
            try {
                g1Var = p1Var.Y;
                if (g1Var != g1Var2) {
                    p1Var.Y = g1Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return g1Var;
    }

    public o1 F0(p1 p1Var) {
        o1 o1Var;
        o1 o1Var2 = o1.c;
        synchronized (p1Var) {
            try {
                o1Var = p1Var.Z;
                if (o1Var != o1Var2) {
                    p1Var.Z = o1Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return o1Var;
    }

    public void R0(o1 o1Var, o1 o1Var2) {
        o1Var.b = o1Var2;
    }

    public void S0(o1 o1Var, Thread thread) {
        o1Var.a = thread;
    }

    public boolean s0(p1 p1Var, g1 g1Var, g1 g1Var2) {
        synchronized (p1Var) {
            try {
                if (p1Var.Y != g1Var) {
                    return false;
                }
                p1Var.Y = g1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean t0(p1 p1Var, Object obj, Object obj2) {
        synchronized (p1Var) {
            try {
                if (p1Var.X != obj) {
                    return false;
                }
                p1Var.X = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean u0(p1 p1Var, o1 o1Var, o1 o1Var2) {
        synchronized (p1Var) {
            try {
                if (p1Var.Z != o1Var) {
                    return false;
                }
                p1Var.Z = o1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
