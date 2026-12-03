package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.AuvalysApp;
import java.nio.ByteBuffer;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class eh9 {
    public static final ce1 b;
    public static final ce1 c;
    public static final ce1 e;
    public static final ce1 j;
    public static final ce1 k;
    public static final ce1 l;
    public static final ce1 m;
    public static s31 p;
    public static final ln0 s = new ln0(6, "NO_VALUE", false);
    public static final jm8 t;
    public static hl3 u;
    public static hl3 v;
    public static final ce1 a = new ce1(-1571120048, false, new ge1());
    public static final ce1 d = new ce1(876373166, false, new wa1(26));
    public static final ce1 f = new ce1(-903852682, false, new wa1(28));
    public static final ce1 g = new ce1(139676897, false, new me1(1));
    public static final ce1 h = new ce1(-677341438, false, new le1(15));
    public static final ce1 i = new ce1(-939373696, false, new me1(2));
    public static final int[] n = {96, 144, 192, 240, 288, 360, 432, 544, 720, 960, 1200};
    public static final s31 o = new s31(null, null, null);
    public static final StackTraceElement[] q = new StackTraceElement[0];
    public static final ya4 r = new ya4(new i07(9), new n07(16));

    static {
        byte b2 = 27;
        b = new ce1(-1455401925, false, new je1(b2));
        byte b3 = 5;
        c = new ce1(-1439340106, false, new ke1(b3));
        e = new ce1(-1188988585, false, new wa1(b2));
        byte b4 = 3;
        j = new ce1(967453210, false, new me1(b4));
        byte b5 = 4;
        k = new ce1(2099836483, false, new me1(b5));
        l = new ce1(14503955, false, new ne1(b4));
        m = new ce1(2124809346, false, new ne1(b5));
        t = new jm8(b3);
    }

    public static final void A(ta7 ta7Var, ll5 ll5Var, f13 f13Var, lf1 lf1Var, int i2) {
        fk7 fk7Var;
        ne1 ne1Var;
        bf3 bf3Var;
        ne1 ne1Var2;
        boolean z;
        do3 do3Var;
        Context context;
        ne1 ne1Var3;
        il5 il5Var;
        o97 o97Var;
        int i3;
        ta7 ta7Var2 = ta7Var;
        f13 f13Var2 = f13Var;
        bf3 bf3Var2 = oz.z;
        vs vsVar = rw.e;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2083093192);
        int i4 = i2 | ((i2 & 8) == 0 ? b33Var.g(ta7Var2) : b33Var.i(ta7Var2) ? 4 : 2) | (b33Var.g(ll5Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128);
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            Context context2 = (Context) b33Var.k(ch.b);
            o97 o97Var2 = ta7Var2.e;
            fk7 fk7VarB = hk7.b(24.0f);
            t33 t33Var = (t33) i81.L0(ta7Var2.f.a);
            float fW0 = ((r02) b33Var.k(jg1.i)).w0();
            if (fW0 < 1.0f) {
                fW0 = 1.0f;
            }
            ll5 ll5VarH = l68.h(rr5.g0(l68.f(ll5Var, 1.0f), 16.0f, 8.0f), (176.0f * fW0) + 0.0f);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var2 = p74.W0;
            if (z2) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var4 = t.O0;
            nl8.B(b33Var, ne1Var4, el7VarA);
            ne1 ne1Var5 = t.N0;
            nl8.B(b33Var, ne1Var5, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var6 = t.P0;
            nl8.B(b33Var, ne1Var6, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var7 = t.M0;
            nl8.B(b33Var, ne1Var7, ll5VarB);
            il5 il5Var2 = il5.b;
            if (t33Var != null) {
                b33Var.b0(-891439891);
                int iB = o97Var2.b(1);
                long jC = o97.c(iB) << 32;
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                ll5 ll5VarH2 = bi1.h(rr5.B(l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), fk7VarB), iB << 32, bf3Var2);
                bf3Var = bf3Var2;
                ne1Var = ne1Var7;
                ne1Var3 = ne1Var4;
                ll5 ll5VarF0 = rr5.f0(Z(ll5VarH2, false, null, null, f13Var, 15), 16.0f);
                ka1 ka1VarA = ia1.a(vsVar, t.v0, b33Var, 0);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var2);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var3, ka1VarA);
                nl8.B(b33Var, ne1Var5, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var6, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB2);
                String strI = un9.i(R.string.recap6_genre_kicker, b33Var);
                Locale locale = Locale.getDefault();
                locale.getClass();
                String upperCase = strI.toUpperCase(locale);
                upperCase.getClass();
                sw8 sw8Var = f87.a;
                ne1Var2 = ne1Var5;
                o97Var = o97Var2;
                do3Var = do3Var2;
                fk7Var = fk7VarB;
                z = true;
                z69.b(upperCase, null, jC, 0L, null, 0L, null, 0L, 0, false, 2, 0, f87.b(11, 2), b33Var, 0, 24576, 114682);
                d6.j(b33Var, new e84(1.0f, true));
                sa7.b(t32.w(context2, t33Var.a), f87.c(0.94f, 40), jC, 40, 20, 2, null, 0, b33Var, 224256, 192);
                d6.j(b33Var, l68.h(il5Var2, 6.0f));
                String strJ = un9.j(R.string.recap6_genre_share, new Object[]{Integer.valueOf(t33Var.b)}, b33Var);
                ax2 ax2Var = ax2.l0;
                ax2Var.getClass();
                context = context2;
                il5Var = il5Var2;
                z69.b(strJ, null, jC, 0L, null, 0L, null, 0L, 0, false, 2, 0, new b89(0L, hk8.h(13), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 17.94f), null, 16646105), b33Var, 0, 24576, 114682);
                b33Var = b33Var;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                fk7Var = fk7VarB;
                ne1Var = ne1Var7;
                bf3Var = bf3Var2;
                ne1Var2 = ne1Var5;
                z = true;
                do3Var = do3Var2;
                context = context2;
                ne1Var3 = ne1Var4;
                il5Var = il5Var2;
                o97Var = o97Var2;
                b33Var.b0(-890693194);
                b33Var.q(false);
            }
            c87 c87Var = ta7Var.g.a;
            int iB2 = o97Var.b(2);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            ne1 ne1Var8 = ne1Var2;
            Context context3 = context;
            f13Var2 = f13Var;
            ll5 ll5VarF02 = rr5.f0(Z(bi1.j(bi1.h(rr5.B(l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z), 1.0f), fk7Var), -68101482481713152L, bf3Var), 1.0f, ((k76) b33Var.k(i89.a)).d, fk7Var), false, null, null, f13Var2, 15), 16.0f);
            ka1 ka1VarA2 = ia1.a(vsVar, t.w0, b33Var, 48);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF02);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var3, ka1VarA2);
            nl8.B(b33Var, ne1Var8, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var6, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB3);
            String strI2 = un9.i(R.string.recap6_character_kicker, b33Var);
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String upperCase2 = strI2.toUpperCase(locale2);
            upperCase2.getClass();
            sw8 sw8Var2 = f87.a;
            b33 b33Var2 = b33Var;
            ta7Var2 = ta7Var;
            z69.b(upperCase2, l68.f(il5Var, 1.0f), -4294967296L, 0L, null, 0L, null, 0L, 0, false, 2, 0, f87.b(11, 2), b33Var2, 48, 24576, 114680);
            d6.j(b33Var2, new e84(1.0f, true));
            boolean zE = b33Var2.e(iB2);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (zE || objP == zh0Var) {
                long j2 = iB2 << 32;
                ld2 ld2Var = new ld2(j2, o97.c(iB2) << 32, o97.c(iB2) << 32, j2);
                b33Var2.k0(ld2Var);
                objP = ld2Var;
            }
            ld2 ld2Var2 = (ld2) objP;
            ll5 ll5VarM = l68.m(il5Var, 70.0f);
            boolean zE2 = b33Var2.e(c87Var.ordinal()) | b33Var2.i(ld2Var2);
            Object objP2 = b33Var2.P();
            if (zE2 || objP2 == zh0Var) {
                objP2 = new y97(c87Var, ld2Var2, (byte) 0);
                b33Var2.k0(objP2);
            }
            l80.a(ll5VarM, (h13) objP2, b33Var2, 6);
            d6.j(b33Var2, l68.h(il5Var, 8.0f));
            context3.getClass();
            switch (c87Var.ordinal()) {
                case 0:
                    i3 = R.string.recap6_name_GARUDA;
                    break;
                case 1:
                    i3 = R.string.recap6_name_DRAGON;
                    break;
                case 2:
                    i3 = R.string.recap6_name_OWL;
                    break;
                case 3:
                    i3 = R.string.recap6_name_ROOSTER;
                    break;
                case 4:
                    i3 = R.string.recap6_name_BEE;
                    break;
                case 5:
                    i3 = R.string.recap6_name_ELEPHANT;
                    break;
                case 6:
                    i3 = R.string.recap6_name_LION;
                    break;
                case 7:
                    i3 = R.string.recap6_name_DEER;
                    break;
                case 8:
                    i3 = R.string.recap6_name_DOLPHIN;
                    break;
                case 9:
                    i3 = R.string.recap6_name_BUTTERFLY;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    i3 = R.string.recap6_name_TURTLE;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    i3 = R.string.recap6_name_CAT;
                    break;
                default:
                    k91.d();
                    return;
            }
            String string = context3.getString(i3);
            string.getClass();
            sa7.b(string, f87.c(0.94f, 22), -4294967296L, 22, 14, 2, null, 3, b33Var2, 224256, 64);
            b33Var = b33Var2;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yj1(ta7Var2, ll5Var, f13Var2, i2);
        }
    }

    public static final p74 A0(b02 b02Var) {
        yv5 yv5Var = ((kl5) b02Var).X.l0;
        if (yv5Var != null) {
            return yv5Var.y0;
        }
        throw wl1.e("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x091d  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0991  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x09f7  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0a84  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0a89  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0ad9  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0b2a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B(wp7 wp7Var, lf1 lf1Var, int i2) throws Resources.NotFoundException {
        byte b2;
        b33 b33Var;
        wp7 wp7Var2;
        int i3;
        ek1 ek1Var;
        Context context;
        bq bqVar;
        int i4;
        Object next;
        Context context2;
        zq5 zq5Var;
        ek1 ek1Var2;
        float f2;
        Object obj;
        boolean z;
        zq5 zq5Var2;
        l87 l87Var;
        int i5;
        String string;
        String str;
        String string2;
        Object t87Var;
        String str2;
        String string3;
        String str3;
        j67 j67Var;
        List list;
        p97 p97Var;
        List list2;
        Object obj2;
        b33 b33Var2;
        k76 k76Var;
        Object obj3;
        Object obj4;
        b33 b33Var3;
        int i6;
        float fZ;
        float fZ2;
        int i7;
        int i8;
        float fZ3;
        Object obj5;
        f13 f13Var;
        k76 k76Var2;
        List list3;
        p97 p97Var2;
        zq5 zq5Var3;
        j67 j67Var2;
        String str4;
        boolean z2;
        List list4;
        boolean zI;
        b33 b33Var4;
        Object objP;
        zq5 zq5Var4;
        Object obj6;
        float f3;
        ta7 ta7Var;
        boolean z3;
        k76 k76Var3;
        b33 b33Var5;
        boolean zG;
        Object obj7;
        boolean z4;
        nb6 nb6Var = nb6.X;
        Object obj8 = kf1.a;
        b33 b33Var6 = (b33) lf1Var;
        b33Var6.c0(780892600);
        int i9 = i2 | (b33Var6.i(wp7Var) ? 4 : 2);
        int i10 = 1;
        if (b33Var6.S(i9 & 1, (i9 & 3) != 2)) {
            bq bqVar2 = wp7Var.a;
            Context context3 = (Context) b33Var6.k(ch.b);
            Object objP2 = b33Var6.P();
            if (objP2 == obj8) {
                objP2 = mj7.s0(b33Var6);
                b33Var6.k0(objP2);
            }
            im1 im1Var = (im1) objP2;
            int i11 = i9 & 14;
            int i12 = 8 | i11;
            ge2 ge2Var = ge2.X;
            boolean z5 = (((i12 & 14) ^ 6) > 4 && b33Var6.i(wp7Var)) || (i12 & 6) == 4;
            Object objP3 = b33Var6.P();
            byte b3 = 18;
            ek1 ek1Var3 = null;
            if (z5 || objP3 == obj8) {
                objP3 = new ys5(wp7Var, ek1Var3, b3);
                b33Var6.k0(objP3);
            }
            zq5 zq5VarO = i52.O(b33Var6, (v13) objP3, ge2Var);
            int year = LocalDate.now().getYear();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strI = un9.i(R.string.you_recap_this_year, b33Var6);
            String strI2 = un9.i(R.string.you_recap_30_days, b33Var6);
            String strI3 = un9.i(R.string.you_recap_all_time, b33Var6);
            boolean zG2 = b33Var6.g((List) zq5VarO.getValue()) | b33Var6.g(strI);
            Object objP4 = b33Var6.P();
            if (zG2 || objP4 == obj8) {
                String strValueOf = String.valueOf(year);
                LocalDate localDateOf = LocalDate.of(year, 1, 1);
                localDateOf.getClass();
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                zoneIdSystemDefault.getClass();
                i3 = i11;
                ek1Var = null;
                context = context3;
                bqVar = bqVar2;
                i4 = 0;
                List listZ = r55.Z(new p97("year", strI, strValueOf, localDateOf.atStartOfDay(zoneIdSystemDefault).toInstant().toEpochMilli(), Long.MAX_VALUE, nb6Var, year), new p97("30", strI2, strI2, jCurrentTimeMillis - 2592000000L, nb6.Y), new p97("all", strI3, strI3, 0L, nb6.Z));
                List list5 = (List) zq5VarO.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj9 : list5) {
                    if (((Number) obj9).intValue() < year) {
                        arrayList.add(obj9);
                    }
                }
                List listK1 = i81.k1(arrayList, ks5.Z);
                ArrayList arrayList2 = new ArrayList(j81.r0(listK1, 10));
                Iterator it = listK1.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    String strK = u06.k(iIntValue, "y");
                    ArrayList arrayList3 = arrayList2;
                    String strValueOf2 = String.valueOf(iIntValue);
                    String strValueOf3 = String.valueOf(iIntValue);
                    LocalDate localDateOf2 = LocalDate.of(iIntValue, i10, i10);
                    localDateOf2.getClass();
                    ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
                    zoneIdSystemDefault2.getClass();
                    long epochMilli = localDateOf2.atStartOfDay(zoneIdSystemDefault2).toInstant().toEpochMilli();
                    LocalDate localDateOf3 = LocalDate.of(iIntValue + 1, i10, i10);
                    localDateOf3.getClass();
                    ZoneId zoneIdSystemDefault3 = ZoneId.systemDefault();
                    zoneIdSystemDefault3.getClass();
                    arrayList3.add(new p97(strK, strValueOf2, strValueOf3, epochMilli, localDateOf3.atStartOfDay(zoneIdSystemDefault3).toInstant().toEpochMilli(), nb6Var, iIntValue));
                    listZ = listZ;
                    arrayList2 = arrayList3;
                    i10 = 1;
                }
                objP4 = i81.b1(listZ, arrayList2);
                b33Var6.k0(objP4);
            } else {
                i3 = i11;
                bqVar = bqVar2;
                ek1Var = null;
                context = context3;
                i4 = 0;
            }
            List list6 = (List) objP4;
            Object[] objArr = new Object[i4];
            Object objP5 = b33Var6.P();
            if (objP5 == obj8) {
                objP5 = new e87((byte) 6);
                b33Var6.k0(objP5);
            }
            zq5 zq5Var5 = (zq5) f72.T(objArr, (f13) objP5, b33Var6, 48);
            Iterator it2 = list6.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (tt3.o0(((p97) next).a, (String) zq5Var5.getValue())) {
                        break;
                    }
                } else {
                    next = ek1Var;
                    break;
                }
            }
            p97 p97Var3 = (p97) next;
            if (p97Var3 == null) {
                p97Var3 = (p97) i81.J0(list6);
            }
            p97 p97Var4 = p97Var3;
            bq bqVar3 = bqVar;
            pj8 pj8VarV1 = bqVar3.e.v1(ij1.d, b33Var6, i4);
            Object[] objArr2 = new Object[i4];
            Object objP6 = b33Var6.P();
            byte b4 = 7;
            if (objP6 == obj8) {
                objP6 = new e87(b4);
                b33Var6.k0(objP6);
            }
            zq5 zq5Var6 = (zq5) f72.T(objArr2, (f13) objP6, b33Var6, 48);
            Object objP7 = b33Var6.P();
            if (objP7 == obj8) {
                objP7 = n62.N(ek1Var);
                b33Var6.k0(objP7);
            }
            zq5 zq5Var7 = (zq5) objP7;
            Object objP8 = b33Var6.P();
            if (objP8 == obj8) {
                objP8 = n62.N(ek1Var);
                b33Var6.k0(objP8);
            }
            zq5 zq5Var8 = (zq5) objP8;
            Object objP9 = b33Var6.P();
            if (objP9 == obj8) {
                objP9 = n62.N(k87.b);
                b33Var6.k0(objP9);
            }
            zq5 zq5Var9 = (zq5) objP9;
            Object objP10 = b33Var6.P();
            if (objP10 == obj8) {
                objP10 = n62.N(n87.c);
                b33Var6.k0(objP10);
            }
            zq5 zq5Var10 = (zq5) objP10;
            Object objP11 = b33Var6.P();
            if (objP11 == obj8) {
                objP11 = n62.N(m87.Z);
                b33Var6.k0(objP11);
            }
            zq5 zq5Var11 = (zq5) objP11;
            h13 h13Var = (h13) b33Var6.k(u87.b);
            String str5 = p97Var4.a;
            Long lValueOf = Long.valueOf(p97Var4.d);
            Long lValueOf2 = Long.valueOf(p97Var4.e);
            Boolean bool = (Boolean) pj8VarV1.getValue();
            bool.getClass();
            Object[] objArr3 = {str5, lValueOf, lValueOf2, bool};
            Context context4 = context;
            boolean zG3 = b33Var6.g(h13Var) | b33Var6.g(p97Var4) | b33Var6.i(context4) | b33Var6.i(bqVar3) | b33Var6.g(pj8VarV1);
            Object objP12 = b33Var6.P();
            if (zG3 || objP12 == obj8) {
                objP12 = new pc6(h13Var, p97Var4, bqVar3, context4, zq5Var11, zq5Var9, zq5Var10, zq5Var7, zq5Var8, pj8VarV1, null);
                context2 = context4;
                zq5Var = zq5Var7;
                b33Var6.k0(objP12);
            } else {
                context2 = context4;
                zq5Var = zq5Var7;
            }
            mj7.Z(objArr3, (v13) objP12, b33Var6);
            Object objP13 = b33Var6.P();
            if (objP13 == obj8) {
                objP13 = n62.N(Boolean.FALSE);
                b33Var6.k0(objP13);
            }
            zq5 zq5Var12 = (zq5) objP13;
            Object objP14 = b33Var6.P();
            if (objP14 == obj8) {
                objP14 = n62.N(Boolean.FALSE);
                b33Var6.k0(objP14);
            }
            zq5 zq5Var13 = (zq5) objP14;
            j67 j67Var3 = (j67) zq5Var.getValue();
            boolean zI2 = b33Var6.i(bqVar3);
            Object objP15 = b33Var6.P();
            byte b5 = 3;
            if (zI2 || objP15 == obj8) {
                ek1Var2 = ek1Var;
                objP15 = new ht6(zq5Var, bqVar3, ek1Var2, b5);
                b33Var6.k0(objP15);
            } else {
                ek1Var2 = ek1Var;
            }
            mj7.W(b33Var6, (v13) objP15, j67Var3);
            fc5 fc5VarC = wp7Var.b.c();
            Object obj10 = fc5VarC != null ? fc5VarC.a : ek1Var2;
            boolean z6 = ((ez4) b33Var6.k(i89.c)).a;
            k76 k76Var4 = (k76) b33Var6.k(i89.a);
            wb4 wb4VarA = yb4.a(0, 3, b33Var6);
            float fA = ((r02) b33Var6.k(jg1.i)).a();
            j67 j67Var4 = (j67) zq5Var.getValue();
            Object objJ = un9.j(R.string.you_your_recap_label, new Object[]{p97Var4.c}, b33Var6);
            l87 l87Var2 = ((k87) zq5Var9.getValue()).a;
            Context context5 = (Context) b33Var6.k(ch.b);
            boolean zG4 = b33Var6.g(l87Var2) | b33Var6.g(context5);
            Object objP16 = b33Var6.P();
            if (zG4 || objP16 == obj8) {
                jk4 jk4VarI = r55.I();
                boolean zA = l87Var2.a();
                f2 = fA;
                int i13 = l87Var2.h;
                if (zA) {
                    z = z6;
                    obj = obj10;
                    int iOrdinal = l87Var2.a.ordinal();
                    if (iOrdinal != 0) {
                        zq5Var2 = zq5Var5;
                        if (iOrdinal == 1) {
                            i5 = R.string.recap_busiest_day;
                        } else {
                            if (iOrdinal != 2) {
                                k91.d();
                                return;
                            }
                            i5 = R.string.recap_busiest_year;
                        }
                    } else {
                        zq5Var2 = zq5Var5;
                        i5 = R.string.recap_busiest_month;
                    }
                    jk4VarI.add(new ja3(i5, w02.w0(context5, l87Var2)));
                } else {
                    obj = obj10;
                    z = z6;
                    zq5Var2 = zq5Var5;
                }
                int i14 = l87Var2.f;
                if (i14 >= 0 && l87Var2.g > 0) {
                    jk4VarI.add(new ja3(R.string.recap_favourite_hour, w02.i0(i14, context5)));
                }
                if (i13 >= 2) {
                    l87Var = l87Var2;
                    String quantityString = context5.getResources().getQuantityString(R.plurals.you_n_days, i13, Integer.valueOf(i13));
                    quantityString.getClass();
                    jk4VarI.add(new ja3(R.string.recap_longest_streak, quantityString));
                } else {
                    l87Var = l87Var2;
                }
                if (l87Var.b() >= 0) {
                    int iB = l87Var.b();
                    context5.getClass();
                    String string4 = context5.getString(iB != 0 ? iB != 1 ? R.string.recap_mood_2 : R.string.recap_mood_1 : R.string.recap_mood_0);
                    string4.getClass();
                    jk4VarI.add(new ja3(R.string.recap_mood, string4));
                }
                objP16 = r55.A(jk4VarI);
                b33Var6.k0(objP16);
            } else {
                obj = obj10;
                z = z6;
                zq5Var2 = zq5Var5;
                f2 = fA;
            }
            List list7 = (List) objP16;
            b33Var6.b0(-509288912);
            t87 t87Var2 = (t87) b33Var6.k(u87.a);
            if (t87Var2 == null) {
                zq5 zq5VarN = m52.n(fb8.d, b33Var6);
                zq5 zq5VarN2 = m52.n(b8.d, b33Var6);
                zq5 zq5VarN3 = m52.n(k5a.c, b33Var6);
                boolean zG5 = b33Var6.g((q7) zq5VarN2.getValue()) | b33Var6.g((hb8) zq5VarN.getValue()) | b33Var6.g((j5a) zq5VarN3.getValue());
                Object objP17 = b33Var6.P();
                if (zG5 || objP17 == obj8) {
                    hb8 hb8Var = (hb8) zq5VarN.getValue();
                    q7 q7Var = (q7) zq5VarN2.getValue();
                    j5a j5aVar = (j5a) zq5VarN3.getValue();
                    if (hb8Var == null || (str3 = hb8Var.b) == null || (string = rp8.D0(str3).toString()) == null) {
                        string = (q7Var == null || (str = q7Var.b) == null || (string2 = rp8.D0(str).toString()) == null || string2.length() == 0) ? null : string2;
                        if (string == null || hb8Var != null) {
                            t87Var = new t87(string, rw.C(hb8Var == null ? hb8Var.g : null));
                        } else if (j5aVar == null || (str2 = j5aVar.e) == null || (string3 = rp8.D0(str2).toString()) == null) {
                            t87Var = t87.c;
                        } else {
                            if (string3.length() == 0) {
                                string3 = null;
                            }
                            if (string3 != null) {
                                String str6 = j5aVar.h;
                                if (str6 == null || !zp8.N(str6, "https://", false)) {
                                    str6 = null;
                                }
                                t87Var = new t87(string3, str6);
                            }
                        }
                        b33Var6.k0(t87Var);
                    } else {
                        if (string.length() == 0) {
                            string = null;
                        }
                        if (string == null) {
                        }
                        if (string == null) {
                            t87Var = new t87(string, rw.C(hb8Var == null ? hb8Var.g : null));
                            b33Var6.k0(t87Var);
                        }
                    }
                } else {
                    t87Var = objP17;
                }
                t87Var2 = (t87) t87Var;
            }
            b33Var6.q(false);
            t87 t87Var3 = t87Var2;
            boolean zG6 = b33Var6.g(j67Var4) | b33Var6.g((k87) zq5Var9.getValue()) | b33Var6.g(p97Var4.c) | b33Var6.g(t87Var3) | b33Var6.e(((m87) zq5Var11.getValue()).ordinal()) | b33Var6.g((n87) zq5Var10.getValue());
            Object objP18 = b33Var6.P();
            if (!zG6 && objP18 != obj8) {
                j67Var = j67Var4;
                list = list6;
                p97Var = p97Var4;
                list2 = list7;
                obj2 = obj8;
                b33Var3 = b33Var6;
                k76Var = k76Var4;
                obj3 = objJ;
            } else if (j67Var4 == null) {
                j67Var = j67Var4;
                list = list6;
                p97Var = p97Var4;
                list2 = list7;
                obj2 = obj8;
                b33Var2 = b33Var6;
                k76Var = k76Var4;
                obj3 = objJ;
                obj4 = null;
                b33Var3 = b33Var2;
                b33Var3.k0(obj4);
                objP18 = obj4;
            } else {
                j67 j67Var5 = !j67Var4.a() ? j67Var4 : null;
                if (j67Var5 != null) {
                    byte b6 = ta7.h;
                    k87 k87Var = (k87) zq5Var9.getValue();
                    String str7 = p97Var4.c;
                    m87 m87Var = (m87) zq5Var11.getValue();
                    n87 n87Var = (n87) zq5Var10.getValue();
                    c87 c87Var = c87.p0;
                    c87 c87Var2 = c87.j0;
                    k87Var.getClass();
                    str7.getClass();
                    t87Var3.getClass();
                    m87Var.getClass();
                    n87Var.getClass();
                    l87 l87Var3 = k87Var.a;
                    int i15 = j67Var5.e;
                    int i16 = j67Var5.f;
                    f67 f67Var = (f67) i81.L0(j67Var5.a);
                    int i17 = f67Var != null ? f67Var.b : 0;
                    j67 j67Var6 = j67Var5;
                    int i18 = n87Var.b;
                    l87Var3.getClass();
                    long[] jArr = l87Var3.e;
                    long[] jArr2 = l87Var3.j;
                    j67Var = j67Var4;
                    list = list6;
                    long jC1 = rt.c1(jArr);
                    ArrayList arrayList4 = new ArrayList();
                    list2 = list7;
                    int i19 = l87Var3.k;
                    p97Var = p97Var4;
                    if (i19 < 3 || jC1 < 900000) {
                        i6 = i15;
                        obj2 = obj8;
                        b33Var2 = b33Var6;
                        k76Var = k76Var4;
                        obj3 = objJ;
                    } else {
                        obj2 = obj8;
                        b33Var2 = b33Var6;
                        long jC = l87Var3.c(21, 4);
                        float f4 = jC1;
                        k76Var = k76Var4;
                        float fZ4 = o32.Z(jC / f4, 0.45f, 0.85f);
                        if (fZ4 >= 0.0f) {
                            arrayList4.add(new q97(c87.Z, lc6.X, o32.U(jC, jC1), 0, 0, 0L, fZ4, 56));
                        }
                        obj3 = objJ;
                        long jC2 = l87Var3.c(4, 10);
                        float fZ5 = o32.Z(jC2 / f4, 0.35f, 0.7f);
                        if (fZ5 >= 0.0f) {
                            arrayList4.add(new q97(c87.h0, lc6.Y, o32.U(jC2, jC1), 0, 0, 0L, fZ5, 56));
                        }
                        long jC3 = l87Var3.c(10, 18);
                        float fZ6 = o32.Z(jC3 / f4, 0.55f, 0.85f);
                        if (fZ6 >= 0.0f) {
                            arrayList4.add(new q97(c87.i0, lc6.Z, o32.U(jC3, jC1), 0, 0, 0L, fZ6, 56));
                        }
                        float f5 = (i15 <= 0 || i19 < 15) ? 0.0f : i19 / i15;
                        float fZ7 = o32.Z(f5, 3.0f, 8.0f);
                        float fZ8 = o32.Z((i19 <= 0 || i17 < 8) ? 0.0f : i17 / i19, 0.25f, 0.6f);
                        if (fZ7 >= 0.0f || fZ8 >= 0.0f) {
                            arrayList4.add(fZ8 >= fZ7 ? new q97(c87Var2, lc6.h0, 0, i17, 0, 0L, fZ8, 52) : new q97(c87Var2, lc6.i0, 0, Math.round(f5), 0, 0L, fZ7, 52));
                        }
                        if (i15 < 40 || i19 <= 0) {
                            i6 = i15;
                            if (i18 >= 0) {
                                float fZ9 = o32.Z(i18, 4.0f, 7.0f);
                                if (fZ9 >= 0.0f) {
                                    arrayList4.add(new q97(c87.m0, lc6.k0, 0, i18, 0, 0L, fZ9, 52));
                                }
                            }
                            fZ = o32.Z(l87Var3.l / 60000, 120.0f, 300.0f);
                            if (fZ >= 0.0f) {
                                arrayList4.add(new q97(c87.Y, lc6.l0, 0, 0, 0, l87Var3.l, fZ, 28));
                            }
                            fZ2 = o32.Z(l87Var3.h, 14.0f, 60.0f);
                            if (fZ2 >= 0.0f) {
                                arrayList4.add(new q97(c87.X, lc6.m0, 0, l87Var3.h, 0, 0L, fZ2, 52));
                            }
                            i7 = l87Var3.g;
                            if (i7 >= 7 && (i8 = l87Var3.m) > 0 && jC1 / i7 <= 1500000) {
                                fZ3 = o32.Z(i7 / i8, 0.5f, 0.95f);
                                if (fZ3 >= 0.0f) {
                                    arrayList4.add(new q97(c87.o0, lc6.n0, 0, l87Var3.g, l87Var3.m, 0L, fZ3, 36));
                                }
                            }
                            if (jArr2 != null) {
                                long jC12 = rt.c1(jArr2);
                                if (jC12 > 0) {
                                    float f6 = jC12;
                                    float fZ10 = o32.Z(jArr2[2] / f6, 0.5f, 0.85f);
                                    if (fZ10 >= 0.0f) {
                                        arrayList4.add(new q97(c87.k0, lc6.o0, d6.U(jArr2)[2], 0, 0, 0L, fZ10, 56));
                                    }
                                    float fZ11 = o32.Z(jArr2[0] / f6, 0.45f, 0.8f);
                                    if (fZ11 >= 0.0f) {
                                        arrayList4.add(new q97(c87.l0, lc6.p0, d6.U(jArr2)[0], 0, 0, 0L, fZ11, 56));
                                    }
                                }
                            }
                        } else {
                            float fZ12 = o32.Z(i15 / i19, 0.8f, 1.0f);
                            if (fZ12 >= 0.0f) {
                                i6 = i15;
                                arrayList4.add(new q97(c87.n0, lc6.j0, 0, i15, i16, 0L, fZ12, 36));
                            }
                            if (i18 >= 0) {
                            }
                            fZ = o32.Z(l87Var3.l / 60000, 120.0f, 300.0f);
                            if (fZ >= 0.0f) {
                            }
                            fZ2 = o32.Z(l87Var3.h, 14.0f, 60.0f);
                            if (fZ2 >= 0.0f) {
                            }
                            i7 = l87Var3.g;
                            if (i7 >= 7) {
                                fZ3 = o32.Z(i7 / i8, 0.5f, 0.95f);
                                if (fZ3 >= 0.0f) {
                                }
                            }
                            if (jArr2 != null) {
                            }
                        }
                    }
                    m81.u0(arrayList4, new iu(new sg5((byte) 26), (byte) 15));
                    int i20 = l87Var3.f;
                    arrayList4.add((i20 < 0 || i19 < 2) ? new q97(c87Var, lc6.r0, 0, i6, 0, rt.c1(jArr), 0.0f, 84) : new q97(c87Var, lc6.q0, 0, i20, 0, 0L, 0.0f, 116));
                    q97 q97Var = (q97) i81.J0(arrayList4);
                    l87 l87Var4 = k87Var.a;
                    Map map = o97.b;
                    Object ta7Var2 = new ta7(j67Var6, l87Var4, str7, t87Var3, e32.E(m87Var), n87Var, q97Var);
                    t87Var3 = t87Var3;
                    obj4 = ta7Var2;
                }
                b33Var3 = b33Var2;
                b33Var3.k0(obj4);
                objP18 = obj4;
            }
            ta7 ta7Var3 = (ta7) objP18;
            Object obj11 = obj3;
            boolean zI3 = b33Var3.i(ta7Var3) | b33Var3.g(obj11) | b33Var3.g(zq5Var6);
            Object objP19 = b33Var3.P();
            if (zI3) {
                obj5 = obj2;
            } else {
                obj5 = obj2;
                if (objP19 == obj5) {
                }
                f13Var = (f13) objP19;
                k76Var2 = k76Var;
                ll5 ll5VarH = bi1.h(l68.c, k76Var2.a, oz.z);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode = Long.hashCode(b33Var3.U);
                sb6 sb6VarM = b33Var3.m();
                ll5 ll5VarB = bi1.B(b33Var3, ll5VarH);
                ff1.l.getClass();
                f13 f13Var2 = p74.W0;
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.n0();
                } else {
                    b33Var3.l(f13Var2);
                }
                nl8.B(b33Var3, t.O0, b85VarC);
                nl8.B(b33Var3, t.N0, sb6VarM);
                nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var3);
                nl8.B(b33Var3, t.M0, ll5VarB);
                z46 z46VarR = sp8.r(wp7Var.h, b33Var3, 0);
                list3 = list;
                p97Var2 = p97Var;
                zq5Var3 = zq5Var2;
                j67Var2 = j67Var;
                str4 = obj;
                z2 = z;
                list4 = list2;
                zI = b33Var3.i(list3) | b33Var3.g(p97Var2) | b33Var3.g(zq5Var3) | b33Var3.g(j67Var2) | b33Var3.i(t87Var3) | b33Var3.i(ta7Var3) | b33Var3.g(f13Var) | b33Var3.g(str4) | (i3 != 4 || b33Var3.i(wp7Var)) | b33Var3.h(z2) | b33Var3.g(k76Var2) | b33Var3.i(list4);
                b33Var4 = b33Var3;
                objP = b33Var4.P();
                if (!zI || objP == obj5) {
                    zq5Var4 = zq5Var6;
                    obj6 = obj5;
                    f3 = f2;
                    objP = new wc(ta7Var3, j67Var2, list4, list3, p97Var2, zq5Var3, zq5Var13, t87Var3, f13Var, zq5Var11, zq5Var9, zq5Var8, str4, wp7Var, z2, k76Var2);
                    ta7Var = ta7Var3;
                    wp7Var2 = wp7Var;
                    z3 = z2;
                    k76Var3 = k76Var2;
                    b33Var5 = b33Var4;
                    b33Var5.k0(objP);
                } else {
                    ta7Var = ta7Var3;
                    zq5Var4 = zq5Var6;
                    obj6 = obj5;
                    k76Var3 = k76Var2;
                    wp7Var2 = wp7Var;
                    z3 = z2;
                    f3 = f2;
                    b33Var5 = b33Var4;
                }
                b33 b33Var7 = b33Var5;
                e32.b(null, wb4VarA, z46VarR, false, null, null, null, false, null, (h13) objP, b33Var7, 0, 505);
                b33Var = b33Var7;
                String strI4 = un9.i(R.string.you_recap, b33Var);
                yq yqVar = wp7Var2.f;
                float f7 = f3;
                zG = b33Var.g(wb4VarA) | b33Var.d(f7);
                Object objP20 = b33Var.P();
                if (zG) {
                    obj7 = obj6;
                    if (objP20 == obj7) {
                    }
                    sp8.e(strI4, yqVar, (f13) objP20, null, null, null, false, false, null, rw.Y(-2085568643, new rz3((byte) 3, k76Var3, ta7Var, im1Var, context2, zq5Var12, z3), b33Var), b33Var, 6, 6, 504);
                    b33Var.q(true);
                    if (((Boolean) zq5Var4.getValue()).booleanValue()) {
                        b33Var.b0(2040116021);
                        ta7 ta7Var4 = w22.h;
                        if (ta7Var4 != null) {
                            b33Var.b0(-1181113836);
                            String str8 = w22.g;
                            zq5 zq5Var14 = zq5Var4;
                            boolean zG7 = b33Var.g(zq5Var14);
                            Object objP21 = b33Var.P();
                            if (zG7 || objP21 == obj7) {
                                b2 = 9;
                                objP21 = new f37(zq5Var14, b2);
                                b33Var.k0(objP21);
                            } else {
                                b2 = 9;
                            }
                            l6a.i(ta7Var4, str8, (f13) objP21, b33Var, ta7.h);
                            z4 = false;
                            b33Var.q(false);
                        } else {
                            b2 = 9;
                            z4 = false;
                            b33Var.b0(-1181111771);
                            b33Var.q(false);
                            zq5Var4.setValue(Boolean.FALSE);
                        }
                        b33Var.q(z4);
                    } else {
                        b2 = 9;
                        b33Var.b0(2040259210);
                        b33Var.q(false);
                    }
                } else {
                    obj7 = obj6;
                }
                objP20 = new lb3(wb4VarA, f7, (byte) 3);
                b33Var.k0(objP20);
                sp8.e(strI4, yqVar, (f13) objP20, null, null, null, false, false, null, rw.Y(-2085568643, new rz3((byte) 3, k76Var3, ta7Var, im1Var, context2, zq5Var12, z3), b33Var), b33Var, 6, 6, 504);
                b33Var.q(true);
                if (((Boolean) zq5Var4.getValue()).booleanValue()) {
                }
            }
            objP19 = new i56((Object) ta7Var3, obj11, (Object) zq5Var6, (byte) 11);
            b33Var3.k0(objP19);
            f13Var = (f13) objP19;
            k76Var2 = k76Var;
            ll5 ll5VarH2 = bi1.h(l68.c, k76Var2.a, oz.z);
            b85 b85VarC2 = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarH2);
            ff1.l.getClass();
            f13 f13Var22 = p74.W0;
            b33Var3.e0();
            if (b33Var3.T) {
            }
            nl8.B(b33Var3, t.O0, b85VarC2);
            nl8.B(b33Var3, t.N0, sb6VarM2);
            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode2));
            nl8.y(b33Var3);
            nl8.B(b33Var3, t.M0, ll5VarB2);
            z46 z46VarR2 = sp8.r(wp7Var.h, b33Var3, 0);
            list3 = list;
            p97Var2 = p97Var;
            zq5Var3 = zq5Var2;
            j67Var2 = j67Var;
            str4 = obj;
            if (i3 != 4) {
                z2 = z;
                list4 = list2;
                zI = b33Var3.i(list3) | b33Var3.g(p97Var2) | b33Var3.g(zq5Var3) | b33Var3.g(j67Var2) | b33Var3.i(t87Var3) | b33Var3.i(ta7Var3) | b33Var3.g(f13Var) | b33Var3.g(str4) | (i3 != 4 || b33Var3.i(wp7Var)) | b33Var3.h(z2) | b33Var3.g(k76Var2) | b33Var3.i(list4);
                b33Var4 = b33Var3;
                objP = b33Var4.P();
                if (zI) {
                    zq5Var4 = zq5Var6;
                    obj6 = obj5;
                    f3 = f2;
                    objP = new wc(ta7Var3, j67Var2, list4, list3, p97Var2, zq5Var3, zq5Var13, t87Var3, f13Var, zq5Var11, zq5Var9, zq5Var8, str4, wp7Var, z2, k76Var2);
                    ta7Var = ta7Var3;
                    wp7Var2 = wp7Var;
                    z3 = z2;
                    k76Var3 = k76Var2;
                    b33Var5 = b33Var4;
                    b33Var5.k0(objP);
                    b33 b33Var72 = b33Var5;
                    e32.b(null, wb4VarA, z46VarR2, false, null, null, null, false, null, (h13) objP, b33Var72, 0, 505);
                    b33Var = b33Var72;
                    String strI42 = un9.i(R.string.you_recap, b33Var);
                    yq yqVar2 = wp7Var2.f;
                    float f72 = f3;
                    zG = b33Var.g(wb4VarA) | b33Var.d(f72);
                    Object objP202 = b33Var.P();
                    if (zG) {
                    }
                    objP202 = new lb3(wb4VarA, f72, (byte) 3);
                    b33Var.k0(objP202);
                    sp8.e(strI42, yqVar2, (f13) objP202, null, null, null, false, false, null, rw.Y(-2085568643, new rz3((byte) 3, k76Var3, ta7Var, im1Var, context2, zq5Var12, z3), b33Var), b33Var, 6, 6, 504);
                    b33Var.q(true);
                    if (((Boolean) zq5Var4.getValue()).booleanValue()) {
                    }
                }
            }
        } else {
            b2 = 9;
            b33Var = b33Var6;
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var2, i2, b2);
        }
    }

    public static final p46 B0(b02 b02Var) {
        p46 p46Var = A0(b02Var).r0;
        if (p46Var != null) {
            return p46Var;
        }
        throw wl1.e("This node does not have an owner.");
    }

    public static final void C(String str, List list, List list2, String str2, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-644626929);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(list) : b33Var.i(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var.g(list2) : b33Var.i(list2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(str2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.i(f13Var) ? 16384 : 8192;
        }
        int i4 = i3;
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            h(rw.Y(-1044950462, new z38(str, list, false, list2, (byte) 5), b33Var), b33Var, 6);
            d6.j(b33Var, l68.h(il5.b, 16.0f));
            L(str2, true, f13Var, b33Var, ((i4 >> 9) & 14) | 48 | ((i4 >> 6) & 896));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(str, list, list2, str2, f13Var, i2);
        }
    }

    public static final void C0(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static final void D(pv8 pv8Var, f13 f13Var, lf1 lf1Var, int i2) {
        String strJ;
        boolean z;
        rv8 rv8Var = pv8Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(702007856);
        int i3 = (b33Var.g(pv8Var) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 32.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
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
            rb2 rb2Var = i89.a;
            dz6.a(l68.m(il5Var, 40.0f), ((k76) b33Var.k(rb2Var)).h, 2.5f, 0, 0.0f, b33Var, 390, 56);
            d6.j(b33Var, l68.h(il5Var, 20.0f));
            String str = pv8Var.b;
            switch (rv8Var.ordinal()) {
                case 0:
                    b33Var.b0(334352545);
                    strJ = un9.j(R.string.sync_step_connecting, new Object[]{str}, b33Var);
                    b33Var.q(false);
                    break;
                case 1:
                    b33Var.b0(334355713);
                    strJ = un9.j(R.string.sync_step_contacting, new Object[]{str}, b33Var);
                    b33Var.q(false);
                    break;
                case 2:
                    strJ = um2.h(b33Var, 334358768, R.string.sync_step_reading, b33Var, false);
                    break;
                case 3:
                    strJ = um2.h(b33Var, 334361296, R.string.sync_step_sending, b33Var, false);
                    break;
                case 4:
                    strJ = um2.h(b33Var, 334363824, R.string.sync_step_waiting, b33Var, false);
                    break;
                case 5:
                    strJ = um2.h(b33Var, 334366319, R.string.sync_step_backup, b33Var, false);
                    break;
                case 6:
                    strJ = um2.h(b33Var, 334368816, R.string.sync_step_merging, b33Var, false);
                    break;
                case 7:
                    strJ = um2.h(b33Var, 334371410, R.string.sync_step_finishing, b33Var, false);
                    break;
                default:
                    throw yf9.c(b33Var, 334351305, false);
            }
            z69.b(strJ, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).c, b33Var, 0, 0, 130042);
            b33Var = b33Var;
            if (rv8Var.ordinal() < 5) {
                fo0.C(24.0f, 1775770917, b33Var, b33Var, il5Var);
                z = true;
                nc1.f(un9.i(R.string.sync_cancel, b33Var), null, false, f13Var, b33Var, ((i3 << 6) & 7168) | 384, 2);
                b33Var.q(false);
            } else {
                z = true;
                b33Var.b0(1775916028);
                b33Var.q(false);
            }
            b33Var.q(z);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) pv8Var, (Object) f13Var, i2, (byte) 11);
        }
    }

    public static final double D0(long j2) {
        return (E0(p81.e(j2)) * 0.0722d) + (E0(p81.g(j2)) * 0.7152d) + (E0(p81.h(j2)) * 0.2126d);
    }

    public static final void E(h13 h13Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(120838628);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            bi1.a(f13Var2, new h22(false, false, false, false, 4071), rw.Y(-929205523, new fv8(h13Var, f13Var), b33Var), b33Var, 438);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 7, i2, h13Var, f13Var, f13Var2);
        }
    }

    public static final double E0(float f2) {
        return f2 <= 0.03928f ? f2 / 12.92d : Math.pow((f2 + 0.055d) / 1.055d, 2.4d);
    }

    public static final void F(Activity activity, boolean z, pj8 pj8Var, ej6 ej6Var, boolean z2, lf1 lf1Var, int i2) {
        boolean z3;
        boolean z4;
        Activity activity2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1112732242);
        int i3 = (b33Var.i(activity) ? 4 : 2) | i2 | (b33Var.h(z) ? 32 : 16) | (b33Var.h(z2) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            z3 = z;
            M(activity, z3, ((Boolean) pj8Var.getValue()).booleanValue(), ((Boolean) ej6Var.t.getValue()).booleanValue(), z2, b33Var, i3 & 57470);
            activity2 = activity;
            z4 = z2;
        } else {
            z3 = z;
            z4 = z2;
            activity2 = activity;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uq(activity2, z3, pj8Var, ej6Var, z4, i2);
        }
    }

    public static void F0(String str, Object obj) {
        ClassCastException classCastException = new ClassCastException(u06.n(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        tt3.J0(classCastException, eh9.class.getName());
        throw classCastException;
    }

    public static final void G(th6 th6Var, pj8 pj8Var, boolean z, lf1 lf1Var, int i2) {
        int i3;
        Object tg7Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(365874074);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(pj8Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z) ? 256 : 128;
        }
        boolean z2 = false;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) b33Var.k(ch.b);
            boolean z3 = (i3 & 896) == 256;
            Object objP = b33Var.P();
            if (z3 || objP == kf1.a) {
                context.getClass();
                try {
                    tg7Var = Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Object obj = Boolean.FALSE;
                if (tg7Var instanceof tg7) {
                    tg7Var = obj;
                }
                objP = Boolean.valueOf(!((Boolean) tg7Var).booleanValue());
                b33Var.k0(objP);
            }
            boolean zBooleanValue = ((Boolean) objP).booleanValue();
            jn1 jn1Var = jn1.a;
            if (th6Var.e() && !((Boolean) pj8Var.getValue()).booleanValue() && !z && zBooleanValue) {
                e86 e86Var = hb6.a;
                if (hb6.a().e) {
                    z2 = true;
                }
            }
            jn1Var.a(48, b33Var, z2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq((Object) th6Var, (Object) pj8Var, z, i2, (byte) 0);
        }
    }

    public static final BlendMode G0(int i2) {
        return i2 == 0 ? BlendMode.CLEAR : i2 == 1 ? BlendMode.SRC : i2 == 2 ? BlendMode.DST : i2 == 3 ? BlendMode.SRC_OVER : i2 == 4 ? BlendMode.DST_OVER : i2 == 5 ? BlendMode.SRC_IN : i2 == 6 ? BlendMode.DST_IN : i2 == 7 ? BlendMode.SRC_OUT : i2 == 8 ? BlendMode.DST_OUT : i2 == 9 ? BlendMode.SRC_ATOP : i2 == 10 ? BlendMode.DST_ATOP : i2 == 11 ? BlendMode.XOR : i2 == 12 ? BlendMode.PLUS : i2 == 13 ? BlendMode.MODULATE : i2 == 14 ? BlendMode.SCREEN : i2 == 15 ? BlendMode.OVERLAY : i2 == 16 ? BlendMode.DARKEN : i2 == 17 ? BlendMode.LIGHTEN : i2 == 18 ? BlendMode.COLOR_DODGE : i2 == 19 ? BlendMode.COLOR_BURN : i2 == 20 ? BlendMode.HARD_LIGHT : i2 == 21 ? BlendMode.SOFT_LIGHT : i2 == 22 ? BlendMode.DIFFERENCE : i2 == 23 ? BlendMode.EXCLUSION : i2 == 24 ? BlendMode.MULTIPLY : i2 == 25 ? BlendMode.HUE : i2 == 26 ? BlendMode.SATURATION : i2 == 27 ? BlendMode.COLOR : i2 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final void H(wp7 wp7Var, lf1 lf1Var, int i2) {
        yq yqVar = wp7Var.f;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(348598754);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, mp2Var);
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
            I(wp7Var.a, bi1.O(mp2Var, bi1.m), null, true, true, wp7Var.h, yqVar, b33Var, 27656, 4);
            kz7.e(yqVar, b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var, i2, (byte) 28);
        }
    }

    public static final PorterDuff.Mode H0(int i2) {
        return i2 == 0 ? PorterDuff.Mode.CLEAR : i2 == 1 ? PorterDuff.Mode.SRC : i2 == 2 ? PorterDuff.Mode.DST : i2 == 3 ? PorterDuff.Mode.SRC_OVER : i2 == 4 ? PorterDuff.Mode.DST_OVER : i2 == 5 ? PorterDuff.Mode.SRC_IN : i2 == 6 ? PorterDuff.Mode.DST_IN : i2 == 7 ? PorterDuff.Mode.SRC_OUT : i2 == 8 ? PorterDuff.Mode.DST_OUT : i2 == 9 ? PorterDuff.Mode.SRC_ATOP : i2 == 10 ? PorterDuff.Mode.DST_ATOP : i2 == 11 ? PorterDuff.Mode.XOR : i2 == 12 ? PorterDuff.Mode.ADD : i2 == 14 ? PorterDuff.Mode.SCREEN : i2 == 15 ? PorterDuff.Mode.OVERLAY : i2 == 16 ? PorterDuff.Mode.DARKEN : i2 == 17 ? PorterDuff.Mode.LIGHTEN : i2 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, byte, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void I(bq bqVar, ll5 ll5Var, String str, boolean z, boolean z2, x46 x46Var, f13 f13Var, lf1 lf1Var, int i2, int i3) {
        String str2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        x46 x46Var2;
        int i7;
        int i8;
        f13 f13Var2;
        int i9;
        boolean z4;
        String str3;
        boolean z5;
        x46 x46Var3;
        b33 b33Var;
        zb7 zb7VarU;
        u55 u55Var;
        f13 f13Var3;
        iv8 iv8Var;
        x46 x46Var4;
        Context context;
        zq5 zq5Var;
        el5 el5Var;
        do3 do3Var;
        ne1 ne1Var;
        zh0 zh0Var;
        final ?? r2;
        lb0 lb0Var;
        zq5 zq5Var2;
        il5 il5Var;
        b33 b33Var2;
        zq5 zq5Var3;
        zq5 zq5Var4;
        final f13 f13Var4;
        zq5 zq5Var5;
        zh0 zh0Var2;
        boolean z6;
        Object obj;
        Object obj2;
        Object obj3;
        Object objP;
        Object obj4;
        bqVar.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(1515306872);
        int i10 = (b33Var3.i(bqVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i10 |= b33Var3.g(ll5Var) ? 32 : 16;
        }
        int i11 = i3 & 4;
        if (i11 != 0) {
            i4 = i10 | 384;
            str2 = str;
        } else {
            str2 = str;
            i4 = i10 | (b33Var3.g(str2) ? 256 : 128);
        }
        int i12 = i3 & 8;
        if (i12 != 0) {
            i4 |= 3072;
        } else {
            if ((i2 & 3072) == 0) {
                z3 = z;
                i4 |= b33Var3.h(z3) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    i4 |= b33Var3.h(z2) ? 16384 : 8192;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    i7 = i4 | 196608;
                    x46Var2 = x46Var;
                } else {
                    x46Var2 = x46Var;
                    i7 = i4 | (b33Var3.g(x46Var2) ? 131072 : 65536);
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    i9 = i7 | 1572864;
                    f13Var2 = f13Var;
                } else {
                    f13Var2 = f13Var;
                    i9 = i7 | (b33Var3.i(f13Var2) ? 1048576 : 524288);
                }
                if (b33Var3.S(i9 & 1, (i9 & 599187) != 599186)) {
                    String str4 = i11 != 0 ? null : str2;
                    boolean z7 = i12 != 0 ? false : z3;
                    boolean z8 = i5 != 0 ? false : z2;
                    x46 x46VarI = i6 != 0 ? rr5.i(0.0f, 3) : x46Var2;
                    if (i8 != 0) {
                        f13Var2 = null;
                    }
                    Context context2 = (Context) b33Var3.k(ch.b);
                    Object objP2 = b33Var3.P();
                    zh0 zh0Var3 = kf1.a;
                    Object obj5 = objP2;
                    if (objP2 == zh0Var3) {
                        im1 im1VarS0 = mj7.s0(b33Var3);
                        b33Var3.k0(im1VarS0);
                        obj5 = im1VarS0;
                    }
                    im1 im1Var = (im1) obj5;
                    boolean z9 = (i9 & 14) == 4 || b33Var3.g(bqVar);
                    Object objP3 = b33Var3.P();
                    Object obj6 = objP3;
                    if (z9 || objP3 == zh0Var3) {
                        iv8 iv8Var2 = new iv8(bqVar, im1Var);
                        b33Var3.k0(iv8Var2);
                        obj6 = iv8Var2;
                    }
                    iv8 iv8Var3 = (iv8) obj6;
                    boolean zI = b33Var3.i(iv8Var3);
                    Object objP4 = b33Var3.P();
                    byte b2 = 14;
                    Object obj7 = objP4;
                    if (zI || objP4 == zh0Var3) {
                        gs7 gs7Var = new gs7(iv8Var3, b2);
                        b33Var3.k0(gs7Var);
                        obj7 = gs7Var;
                    }
                    mj7.R(iv8Var3, (h13) obj7, b33Var3);
                    sj8 sj8Var = iv8Var3.d;
                    zq5 zq5VarM = m52.m(sj8Var, sj8Var.getValue(), b33Var3, 0, 0);
                    Object objP5 = b33Var3.P();
                    el5 el5Var2 = el5.a;
                    Object obj8 = objP5;
                    if (objP5 == zh0Var3) {
                        e86 e86VarN = n62.N(el5Var2);
                        b33Var3.k0(e86VarN);
                        obj8 = e86VarN;
                    }
                    zq5 zq5Var6 = (zq5) obj8;
                    Object objP6 = b33Var3.P();
                    Object obj9 = objP6;
                    if (objP6 == zh0Var3) {
                        e86 e86VarN2 = n62.N(null);
                        b33Var3.k0(e86VarN2);
                        obj9 = e86VarN2;
                    }
                    zq5 zq5Var7 = (zq5) obj9;
                    Object objP7 = b33Var3.P();
                    Object obj10 = objP7;
                    if (objP7 == zh0Var3) {
                        e86 e86VarN3 = n62.N(Boolean.FALSE);
                        b33Var3.k0(e86VarN3);
                        obj10 = e86VarN3;
                    }
                    zq5 zq5Var8 = (zq5) obj10;
                    int i13 = i9;
                    boolean z10 = (i9 & 896) == 256;
                    Object objP8 = b33Var3.P();
                    Object obj11 = objP8;
                    if (z10 || objP8 == zh0Var3) {
                        ht6 ht6Var = new ht6(str4, zq5Var7, zq5Var6, (ek1) null);
                        b33Var3.k0(ht6Var);
                        obj11 = ht6Var;
                    }
                    mj7.W(b33Var3, (v13) obj11, str4);
                    q(0, b33Var3, ((qv8) zq5VarM.getValue()) instanceof pv8);
                    boolean z11 = (((qv8) zq5VarM.getValue()) instanceof ov8) && !tt3.o0((hl5) zq5Var6.getValue(), el5Var2);
                    Object objP9 = b33Var3.P();
                    byte b3 = 6;
                    Object obj12 = objP9;
                    if (objP9 == zh0Var3) {
                        xm8 xm8Var = new xm8(zq5Var6, b3);
                        b33Var3.k0(xm8Var);
                        obj12 = xm8Var;
                    }
                    String str5 = str4;
                    sd0.a(z11, (f13) obj12, b33Var3, 48, 0);
                    q9 q9Var = new q9((byte) 4);
                    boolean zI2 = b33Var3.i(context2);
                    Object objP10 = b33Var3.P();
                    Object obj13 = objP10;
                    if (zI2 || objP10 == zh0Var3) {
                        zu7 zu7Var = new zu7((Object) context2, (Object) zq5Var7, (Object) zq5Var6, (byte) 10);
                        b33Var3.k0(zu7Var);
                        obj13 = zu7Var;
                    }
                    u55 u55VarI0 = k75.i0(q9Var, (h13) obj13, b33Var3, 0);
                    ll5 ll5VarJ0 = rr5.j0(rr5.e0(st3.N(ll5Var, st3.E(b33Var3), false, 14), x46VarI), 0.0f, z8 ? 48.0f : 0.0f, 0.0f, 0.0f, 13);
                    vs vsVar = rw.e;
                    lb0 lb0Var2 = t.v0;
                    boolean z12 = z7;
                    ka1 ka1VarA = ia1.a(vsVar, lb0Var2, b33Var3, 0);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var3.e0();
                    boolean z13 = b33Var3.T;
                    do3 do3Var2 = p74.W0;
                    if (z13) {
                        b33Var3.l(do3Var2);
                    } else {
                        b33Var3.n0();
                    }
                    ne1 ne1Var2 = t.O0;
                    nl8.B(b33Var3, ne1Var2, ka1VarA);
                    ne1 ne1Var3 = t.N0;
                    nl8.B(b33Var3, ne1Var3, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var4 = t.P0;
                    nl8.B(b33Var3, ne1Var4, numValueOf);
                    nl8.y(b33Var3);
                    ne1 ne1Var5 = t.M0;
                    nl8.B(b33Var3, ne1Var5, ll5VarB);
                    il5 il5Var2 = il5.b;
                    if (z12) {
                        b33Var3.b0(1976702852);
                        String strI = un9.i(R.string.sync_title, b33Var3);
                        b89 b89Var = ((dh9) b33Var3.k(i89.b)).a;
                        long j2 = ((k76) b33Var3.k(i89.a)).e;
                        zq5Var = zq5Var6;
                        context = context2;
                        x46Var4 = x46VarI;
                        iv8Var = iv8Var3;
                        el5Var = el5Var2;
                        lb0Var = lb0Var2;
                        u55Var = u55VarI0;
                        zq5Var2 = zq5Var7;
                        do3Var = do3Var2;
                        zh0Var = zh0Var3;
                        il5Var = il5Var2;
                        f13Var3 = f13Var2;
                        ne1Var = ne1Var4;
                        r2 = 0;
                        z69.b(strI, rr5.g0(il5Var2, 16.0f, 8.0f), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var3, 48, 0, 131064);
                        b33 b33Var4 = b33Var3;
                        b33Var4.q(false);
                        b33Var2 = b33Var4;
                    } else {
                        u55Var = u55VarI0;
                        f13Var3 = f13Var2;
                        iv8Var = iv8Var3;
                        x46Var4 = x46VarI;
                        context = context2;
                        zq5Var = zq5Var6;
                        el5Var = el5Var2;
                        do3Var = do3Var2;
                        ne1Var = ne1Var4;
                        zh0Var = zh0Var3;
                        r2 = 0;
                        b33 b33Var5 = b33Var3;
                        lb0Var = lb0Var2;
                        zq5Var2 = zq5Var7;
                        il5Var = il5Var2;
                        b33Var5.b0(1976862688);
                        b33Var5.q(false);
                        b33Var2 = b33Var5;
                    }
                    ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 16.0f, 8.0f);
                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, r2);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarG0);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var2, ka1VarA2);
                    nl8.B(b33Var2, ne1Var3, sb6VarM2);
                    fo0.t(iHashCode2, b33Var2, ne1Var, b33Var2);
                    nl8.B(b33Var2, ne1Var5, ll5VarB2);
                    qv8 qv8Var = (qv8) zq5VarM.getValue();
                    if (tt3.o0(qv8Var, ov8.a)) {
                        b33Var2.b0(499258305);
                        hl5 hl5Var = (hl5) zq5Var.getValue();
                        if (tt3.o0(hl5Var, el5Var)) {
                            b33Var2.b0(-1646463471);
                            Integer num = (Integer) zq5Var2.getValue();
                            Context context3 = context;
                            u55 u55Var2 = u55Var;
                            boolean zI3 = b33Var2.i(context3) | b33Var2.i(u55Var2);
                            Object objP11 = b33Var2.P();
                            if (zI3) {
                                zh0Var2 = zh0Var;
                            } else {
                                zh0Var2 = zh0Var;
                                if (objP11 != zh0Var2) {
                                    zq5Var3 = zq5Var2;
                                    zq5Var5 = zq5Var;
                                    obj3 = objP11;
                                }
                                f13 f13Var5 = (f13) ((h23) obj3);
                                objP = b33Var2.P();
                                if (objP != zh0Var2) {
                                    zq5Var4 = zq5Var8;
                                    xm8 xm8Var2 = new xm8(zq5Var4, (byte) 7);
                                    b33Var2.k0(xm8Var2);
                                    obj4 = xm8Var2;
                                } else {
                                    zq5Var4 = zq5Var8;
                                    obj4 = objP;
                                }
                                p(num, f13Var5, (f13) obj4, b33Var2, 384);
                                b33Var2.q(r2);
                            }
                            zq5Var3 = zq5Var2;
                            zq5Var5 = zq5Var;
                            s04 s04Var = new s04(context3, u55Var2, zq5Var3, zq5Var5);
                            b33Var2.k0(s04Var);
                            obj3 = s04Var;
                            f13 f13Var52 = (f13) ((h23) obj3);
                            objP = b33Var2.P();
                            if (objP != zh0Var2) {
                            }
                            p(num, f13Var52, (f13) obj4, b33Var2, 384);
                            b33Var2.q(r2);
                        } else {
                            zq5Var3 = zq5Var2;
                            zq5Var4 = zq5Var8;
                            zq5Var5 = zq5Var;
                            zh0Var2 = zh0Var;
                            if (tt3.o0(hl5Var, fl5.a)) {
                                b33Var2.b0(-1646457451);
                                Object objP12 = b33Var2.P();
                                Object obj14 = objP12;
                                if (objP12 == zh0Var2) {
                                    vb vbVar = new vb(zq5Var3, zq5Var5, (byte) 9);
                                    b33Var2.k0(vbVar);
                                    obj14 = vbVar;
                                }
                                h13 h13Var = (h13) obj14;
                                Object objP13 = b33Var2.P();
                                Object obj15 = objP13;
                                if (objP13 == zh0Var2) {
                                    q71 q71Var = new q71(zq5Var5, zq5Var3, (byte) 24);
                                    b33Var2.k0(q71Var);
                                    obj15 = q71Var;
                                }
                                f13 f13Var6 = (f13) obj15;
                                Object objP14 = b33Var2.P();
                                Object obj16 = objP14;
                                if (objP14 == zh0Var2) {
                                    xm8 xm8Var3 = new xm8(zq5Var5, (byte) 4);
                                    b33Var2.k0(xm8Var3);
                                    obj16 = xm8Var3;
                                }
                                E(h13Var, f13Var6, (f13) obj16, b33Var2, 438);
                                b33Var2.q(r2);
                            } else {
                                if (!(hl5Var instanceof dl5)) {
                                    throw yf9.c(b33Var2, -1646462879, r2);
                                }
                                b33Var2.b0(-1646403660);
                                dl5 dl5Var = (dl5) hl5Var;
                                fu8 fu8Var = dl5Var.a;
                                iv8 iv8Var4 = iv8Var;
                                boolean zI4 = b33Var2.i(iv8Var4) | b33Var2.i(hl5Var);
                                Object objP15 = b33Var2.P();
                                Object obj17 = objP15;
                                if (zI4 || objP15 == zh0Var2) {
                                    dv8 dv8Var = new dv8(iv8Var4, dl5Var, zq5Var5, r2);
                                    b33Var2.k0(dv8Var);
                                    obj17 = dv8Var;
                                }
                                f13 f13Var7 = (f13) obj17;
                                boolean zI5 = b33Var2.i(hl5Var) | ((i13 & 3670016) == 1048576 ? true : r2);
                                Object objP16 = b33Var2.P();
                                if (zI5 || objP16 == zh0Var2) {
                                    f13Var4 = f13Var3;
                                    dv8 dv8Var2 = new dv8(f13Var4, dl5Var, zq5Var5, (byte) 1);
                                    b33Var2.k0(dv8Var2);
                                    obj2 = dv8Var2;
                                } else {
                                    f13Var4 = f13Var3;
                                    obj2 = objP16;
                                }
                                i(fu8Var, f13Var7, (f13) obj2, b33Var2, 8);
                                b33Var2.q(r2);
                                b33Var2.q(r2);
                            }
                        }
                        f13Var4 = f13Var3;
                        b33Var2.q(r2);
                    } else {
                        zq5Var3 = zq5Var2;
                        zq5Var4 = zq5Var8;
                        f13Var4 = f13Var3;
                        zq5Var5 = zq5Var;
                        final iv8 iv8Var5 = iv8Var;
                        zh0Var2 = zh0Var;
                        if (qv8Var instanceof pv8) {
                            b33Var2.b0(-1646382503);
                            pv8 pv8Var = (pv8) qv8Var;
                            boolean zI6 = b33Var2.i(iv8Var5);
                            Object objP17 = b33Var2.P();
                            if (zI6 || objP17 == zh0Var2) {
                                objP17 = new ir6(0, iv8Var5, iv8.class, "cancel", "cancel()V", 0, (byte) 19);
                                b33Var2.k0(objP17);
                            }
                            D(pv8Var, (f13) ((h23) objP17), b33Var2, r2);
                            b33Var2.q(r2);
                        } else if (qv8Var instanceof nv8) {
                            b33Var2.b0(-1646378991);
                            nv8 nv8Var = (nv8) qv8Var;
                            boolean zI7 = ((i13 & 3670016) == 1048576 ? true : r2) | b33Var2.i(iv8Var5);
                            Object objP18 = b33Var2.P();
                            Object obj18 = objP18;
                            if (zI7 || objP18 == zh0Var2) {
                                f13 f13Var8 = new f13() { // from class: ev8
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b4 = r2;
                                        dj9 dj9Var = dj9.a;
                                        f13 f13Var9 = f13Var4;
                                        iv8 iv8Var6 = iv8Var5;
                                        switch (b4) {
                                            case 0:
                                                iv8Var6.d();
                                                if (f13Var9 != null) {
                                                    f13Var9.a();
                                                    break;
                                                }
                                                break;
                                            default:
                                                iv8Var6.d();
                                                if (f13Var9 != null) {
                                                    f13Var9.a();
                                                    break;
                                                }
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var2.k0(f13Var8);
                                obj18 = f13Var8;
                            }
                            m(nv8Var, (f13) obj18, b33Var2, 8);
                            b33Var2.q(r2);
                        } else if (qv8Var instanceof lv8) {
                            b33Var2.b0(502040369);
                            h(k75.p, b33Var2, 6);
                            String strK = wl1.k(16.0f, R.string.sync_done_button, b33Var2, b33Var2, il5Var);
                            boolean zI8 = ((i13 & 3670016) == 1048576 ? true : r2) | b33Var2.i(iv8Var5);
                            Object objP19 = b33Var2.P();
                            if (zI8 || objP19 == zh0Var2) {
                                z6 = true;
                                final boolean z14 = true ? 1 : 0;
                                f13 f13Var9 = new f13() { // from class: ev8
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b4 = z14;
                                        dj9 dj9Var = dj9.a;
                                        f13 f13Var92 = f13Var4;
                                        iv8 iv8Var6 = iv8Var5;
                                        switch (b4) {
                                            case 0:
                                                iv8Var6.d();
                                                if (f13Var92 != null) {
                                                    f13Var92.a();
                                                    break;
                                                }
                                                break;
                                            default:
                                                iv8Var6.d();
                                                if (f13Var92 != null) {
                                                    f13Var92.a();
                                                    break;
                                                }
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var2.k0(f13Var9);
                                obj = f13Var9;
                            } else {
                                z6 = true;
                                obj = objP19;
                            }
                            L(strK, z6, (f13) obj, b33Var2, 48);
                            b33Var2.q(r2);
                        } else {
                            if (!(qv8Var instanceof mv8)) {
                                throw yf9.c(b33Var2, -1646464458, r2);
                            }
                            b33Var2.b0(-1646359754);
                            mv8 mv8Var = (mv8) qv8Var;
                            boolean zI9 = b33Var2.i(iv8Var5);
                            Object objP20 = b33Var2.P();
                            if (zI9 || objP20 == zh0Var2) {
                                objP20 = new ir6(0, iv8Var5, iv8.class, "reset", "reset()V", 0, (byte) 18);
                                b33Var2.k0(objP20);
                            }
                            k(mv8Var, (f13) ((h23) objP20), b33Var2, r2);
                            b33Var2.q(r2);
                        }
                    }
                    wl1.v(b33Var2, true, il5Var, 24.0f, b33Var2);
                    b33Var2.q(true);
                    if (((Boolean) zq5Var4.getValue()).booleanValue()) {
                        b33Var2.b0(-1888262582);
                        Object objP21 = b33Var2.P();
                        Object obj19 = objP21;
                        if (objP21 == zh0Var2) {
                            xm8 xm8Var4 = new xm8(zq5Var4, (byte) 5);
                            b33Var2.k0(xm8Var4);
                            obj19 = xm8Var4;
                        }
                        f13 f13Var10 = (f13) obj19;
                        Object objP22 = b33Var2.P();
                        Object obj20 = objP22;
                        if (objP22 == zh0Var2) {
                            cl8 cl8Var = new cl8(zq5Var4, zq5Var3, zq5Var5, (byte) 1);
                            b33Var2.k0(cl8Var);
                            obj20 = cl8Var;
                        }
                        v(f13Var10, (h13) obj20, b33Var2, 54);
                        b33Var2.q(r2);
                    } else {
                        b33Var2.b0(-1888016566);
                        b33Var2.q(r2);
                    }
                    z5 = z12;
                    f13Var2 = f13Var4;
                    z4 = z8;
                    str3 = str5;
                    x46Var3 = x46Var4;
                    b33Var = b33Var2;
                } else {
                    b33 b33Var6 = b33Var3;
                    b33Var6.V();
                    z4 = z2;
                    str3 = str2;
                    z5 = z3;
                    x46Var3 = x46Var2;
                    b33Var = b33Var6;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new nf4(bqVar, ll5Var, str3, z5, z4, x46Var3, f13Var2, i2, i3);
                    return;
                }
                return;
            }
            i4 |= 24576;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            i8 = i3 & 64;
            if (i8 != 0) {
            }
            if (b33Var3.S(i9 & 1, (i9 & 599187) != 599186)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        z3 = z;
        i5 = i3 & 16;
        if (i5 != 0) {
        }
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        i8 = i3 & 64;
        if (i8 != 0) {
        }
        if (b33Var3.S(i9 & 1, (i9 & 599187) != 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final String I0(byte b2) {
        return b2 == 1 ? "quotation mark '\"'" : b2 == 2 ? "string escape sequence '\\'" : b2 == 4 ? "comma ','" : b2 == 5 ? "colon ':'" : b2 == 6 ? "start of the object '{'" : b2 == 7 ? "end of the object '}'" : b2 == 8 ? "start of the array '['" : b2 == 9 ? "end of the array ']'" : b2 == 10 ? "end of the input" : b2 == 127 ? "invalid token" : "valid token";
    }

    public static final void J(pj8 pj8Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1284201713);
        int i3 = (b33Var.i(f13Var) ? 32 : 16) | i2;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            sd0.a(!((Boolean) pj8Var.getValue()).booleanValue(), f13Var, b33Var, i3 & 112, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i(pj8Var, f13Var, i2, (byte) 9);
        }
    }

    public static final void J0(String str, long j2) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void K(f13 f13Var, ll5 ll5Var, boolean z, p08 p08Var, yg0 yg0Var, x46 x46Var, x13 x13Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        ll5 ll5Var2;
        int i5;
        boolean z2;
        yg0 yg0Var2;
        int i6;
        x13 x13Var2;
        b33 b33Var;
        p08 p08Var2;
        ll5 ll5Var3;
        boolean z3;
        yg0 yg0Var3;
        x46 x46Var2;
        zb7 zb7VarU;
        int i7;
        ll5 ll5Var4;
        x46 x46Var3;
        yg0 yg0Var4;
        boolean z4;
        int i8;
        p08 p08Var3;
        yg0 yg0Var5;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1061374109);
        if ((i2 & 6) == 0) {
            i4 = (b33Var2.i(f13Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                ll5Var2 = ll5Var;
                i4 |= b33Var2.g(ll5Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    z2 = z;
                    i4 |= b33Var2.h(z2) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i4 |= 1024;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        yg0Var2 = yg0Var;
                        int i10 = b33Var2.g(yg0Var2) ? 16384 : 8192;
                        i4 |= i10;
                    } else {
                        yg0Var2 = yg0Var;
                    }
                    i4 |= i10;
                } else {
                    yg0Var2 = yg0Var;
                }
                i6 = i4 | 115015680;
                if ((805306368 & i2) == 0) {
                    x13Var2 = x13Var;
                    i6 |= b33Var2.i(x13Var2) ? 536870912 : 268435456;
                } else {
                    x13Var2 = x13Var;
                }
                if (b33Var2.S(i6 & 1, (306783379 & i6) != 306783378)) {
                    b33Var2.X();
                    if ((i2 & 1) == 0 || b33Var2.B()) {
                        ll5 ll5Var5 = i9 != 0 ? il5.b : ll5Var2;
                        boolean z5 = i5 == 0 ? z2 : true;
                        z46 z46Var = zg0.a;
                        p08 p08VarB = v08.b(6, b33Var2);
                        int i11 = i6 & (-7169);
                        if ((i3 & 16) != 0) {
                            b91 b91Var = ((h75) b33Var2.k(j75.b)).a;
                            yg0 yg0Var6 = b91Var.Z;
                            if (yg0Var6 == null) {
                                yg0Var5 = new yg0(0L, f91.c(b91Var, 25), 0L, p81.c(f91.c(b91Var, 18), 0.38f));
                                b91Var.Z = yg0Var5;
                            } else {
                                yg0Var5 = yg0Var6;
                            }
                            i7 = i6 & (-64513);
                            yg0Var2 = yg0Var5;
                        } else {
                            i7 = i11;
                        }
                        ll5Var4 = ll5Var5;
                        x46Var3 = zg0.b;
                        yg0Var4 = yg0Var2;
                        z4 = z5;
                        i8 = i7;
                        p08Var3 = p08VarB;
                    } else {
                        b33Var2.V();
                        i8 = i6 & (-7169);
                        if ((i3 & 16) != 0) {
                            i8 = i6 & (-64513);
                        }
                        p08Var3 = p08Var;
                        x46Var3 = x46Var;
                        ll5Var4 = ll5Var2;
                        z4 = z2;
                        yg0Var4 = yg0Var2;
                    }
                    b33Var2.r();
                    b33Var = b33Var2;
                    g(f13Var, ll5Var4, z4, p08Var3, yg0Var4, null, null, x46Var3, x13Var2, b33Var, i8 & 2147483646, 0);
                    ll5Var3 = ll5Var4;
                    z3 = z4;
                    p08Var2 = p08Var3;
                    yg0Var3 = yg0Var4;
                    x46Var2 = x46Var3;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    p08Var2 = p08Var;
                    ll5Var3 = ll5Var2;
                    z3 = z2;
                    yg0Var3 = yg0Var2;
                    x46Var2 = x46Var;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new eh0(f13Var, ll5Var3, z3, p08Var2, yg0Var3, x46Var2, x13Var, i2, i3);
                    return;
                }
                return;
            }
            i4 |= 384;
            z2 = z;
            if ((i2 & 3072) == 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            i6 = i4 | 115015680;
            if ((805306368 & i2) == 0) {
            }
            if (b33Var2.S(i6 & 1, (306783379 & i6) != 306783378)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        ll5Var2 = ll5Var;
        i5 = i3 & 4;
        if (i5 != 0) {
        }
        z2 = z;
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        i6 = i4 | 115015680;
        if ((805306368 & i2) == 0) {
        }
        if (b33Var2.S(i6 & 1, (306783379 & i6) != 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void L(String str, boolean z, f13 f13Var, lf1 lf1Var, int i2) {
        String str2;
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-257796563);
        if ((i2 & 6) == 0) {
            str2 = str;
            i3 = (b33Var.g(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(f13Var) ? 256 : 128;
        }
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarZ = Z(rr5.B(l68.h(l68.f(il5Var, 1.0f), 52.0f), hk7.b(26.0f)).c(z ? bi1.h(il5Var, k76Var.h, oz.z) : bi1.j(il5Var, 1.0f, k76Var.g, hk7.b(26.0f))), false, null, null, f13Var, 15);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarZ);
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
            b89 b89Var = ((dh9) b33Var.k(i89.b)).k;
            z69.b(str2, null, z ? k76Var.j : k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, i3 & 14, 0, 131066);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new km4(str, z, f13Var, i2, (byte) 1);
        }
    }

    public static final void M(final Activity activity, final boolean z, final boolean z2, final boolean z3, final boolean z4, lf1 lf1Var, final int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(581180941);
        int i3 = (b33Var.h(z4) ? 16384 : 8192) | i2 | (b33Var.i(activity) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.h(z2) ? 256 : 128) | (b33Var.h(z3) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            final View view = (View) b33Var.k(ch.f);
            boolean zI = ((i3 & 112) == 32) | ((i3 & 896) == 256) | b33Var.i(activity) | b33Var.i(view) | ((i3 & 7168) == 2048);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                f13 f13Var = new f13() { // from class: vq
                    @Override // defpackage.f13
                    public final Object a() {
                        Window window;
                        Activity activity2 = activity;
                        dj9 dj9Var = dj9.a;
                        if (activity2 != null && (window = activity2.getWindow()) != null) {
                            tc7 tc7Var = new tc7(view);
                            int i4 = Build.VERSION.SDK_INT;
                            boolean z5 = false;
                            c0a e0aVar = i4 >= 35 ? new e0a(window, tc7Var, (byte) 1) : i4 >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0);
                            boolean z6 = z2;
                            boolean z7 = z;
                            if (!z6) {
                                z5 = z7;
                            } else if (z7 && !z3) {
                                z5 = true;
                            }
                            e0aVar.q(z5);
                            e0aVar.p(z7);
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(f13Var);
                objP = f13Var;
            }
            mj7.e0((f13) objP, b33Var);
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zI2 = b33Var.i(activity) | ((57344 & i3) == 16384);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                objP2 = new k0(activity, z4, (ek1) null);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, boolValueOf);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(activity, z, z2, z3, z4, i2) { // from class: wq
                public final /* synthetic */ Activity X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ boolean h0;
                public final /* synthetic */ boolean i0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    eh9.M(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void N(dr5 dr5Var, kl5 kl5Var) {
        dr5 dr5VarZ = A0(kl5Var).z();
        int i2 = dr5VarZ.Z - 1;
        Object[] objArr = dr5VarZ.X;
        if (i2 < objArr.length) {
            while (i2 >= 0) {
                dr5Var.b((kl5) ((p74) objArr[i2]).J0.g);
                i2--;
            }
        }
    }

    public static final ll5 P(int i2, int i3, lf1 lf1Var, ll5 ll5Var) {
        Object[] objArr = new Object[0];
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = new e87((byte) 8);
            b33Var.k0(objP);
        }
        um umVar = (um) f72.V(objArr, r, (f13) objP, b33Var, 384);
        boolean zI = b33Var.i(umVar);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            objP2 = new da7(umVar, i2, null);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, dj9.a);
        boolean zI2 = b33Var.i(umVar);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == zh0Var) {
            objP3 = new cc1(umVar, (byte) 13);
            b33Var.k0(objP3);
        }
        return yd5.C(ll5Var, (h13) objP3);
    }

    public static final void Q(Activity activity, Locale locale) {
        activity.getClass();
        if (locale == null) {
            locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        }
        for (Resources resources : r55.Z(activity.getResources(), activity.getApplicationContext().getResources())) {
            Configuration configuration = new Configuration(resources.getConfiguration());
            if (!tt3.o0(configuration.getLocales().get(0), locale)) {
                configuration.setLocale(locale);
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            }
        }
        Locale.setDefault(locale);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final h74 R(kl5 kl5Var) {
        if ((kl5Var.Z & 2) != 0) {
            if (kl5Var instanceof h74) {
                return (h74) kl5Var;
            }
            if (kl5Var instanceof c02) {
                kl5 kl5Var2 = ((c02) kl5Var).t0;
                while (kl5Var2 != 0) {
                    if (kl5Var2 instanceof h74) {
                        return (h74) kl5Var2;
                    }
                    kl5Var2 = (!(kl5Var2 instanceof c02) || (kl5Var2.Z & 2) == 0) ? kl5Var2.j0 : ((c02) kl5Var2).t0;
                }
            }
        }
        return null;
    }

    public static Collection S(Object obj) {
        if ((obj instanceof o44) && !(obj instanceof p44)) {
            F0("kotlin.collections.MutableCollection", obj);
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e2) {
            tt3.J0(e2, eh9.class.getName());
            throw e2;
        }
    }

    public static Map T(Object obj) {
        if ((obj instanceof o44) && !(obj instanceof r44)) {
            F0("kotlin.collections.MutableMap", obj);
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            tt3.J0(e2, eh9.class.getName());
            throw e2;
        }
    }

    public static void U(int i2, Object obj) {
        if (obj == null || n0(i2, obj)) {
            return;
        }
        F0("kotlin.jvm.functions.Function" + i2, obj);
        throw null;
    }

    public static float V(float f2, float f3, int i2) {
        return (((f2 - 20.0f) - 28.0f) / Math.max(i2, k75.m0(r1 / (f3 + 12.0f)))) - 12.0f;
    }

    public static final byte W(char c2) {
        if (c2 < '~') {
            return pw0.b[c2];
        }
        return (byte) 0;
    }

    public static final ll5 X(ll5 ll5Var, aq5 aq5Var, ep3 ep3Var, boolean z, String str, zi7 zi7Var, f13 f13Var) {
        ll5 ll5VarC;
        if (ep3Var != null) {
            ll5VarC = new q21(aq5Var, ep3Var, false, z, str, zi7Var, f13Var);
        } else if (ep3Var == null) {
            ll5VarC = new q21(aq5Var, null, false, z, str, zi7Var, f13Var);
        } else {
            il5 il5Var = il5.b;
            ll5VarC = aq5Var != null ? bp3.a(il5Var, aq5Var, ep3Var).c(new q21(aq5Var, null, false, z, str, zi7Var, f13Var)) : bi1.n(il5Var, new r21(ep3Var, z, str, zi7Var, f13Var));
        }
        return ll5Var.c(ll5VarC);
    }

    public static /* synthetic */ ll5 Y(ll5 ll5Var, aq5 aq5Var, xi7 xi7Var, boolean z, String str, zi7 zi7Var, f13 f13Var, int i2) {
        zi7 zi7Var2;
        ll5 ll5Var2;
        aq5 aq5Var2;
        xi7 xi7Var2;
        f13 f13Var2;
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        String str2 = (i2 & 8) != 0 ? null : str;
        if ((i2 & 16) != 0) {
            zi7Var2 = null;
            aq5Var2 = aq5Var;
            xi7Var2 = xi7Var;
            f13Var2 = f13Var;
            ll5Var2 = ll5Var;
        } else {
            zi7Var2 = zi7Var;
            ll5Var2 = ll5Var;
            aq5Var2 = aq5Var;
            xi7Var2 = xi7Var;
            f13Var2 = f13Var;
        }
        return X(ll5Var2, aq5Var2, xi7Var2, z2, str2, zi7Var2, f13Var2);
    }

    public static ll5 Z(ll5 ll5Var, boolean z, String str, zi7 zi7Var, f13 f13Var, int i2) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return ll5Var.c(new q21(null, null, true, z, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : zi7Var, f13Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:308:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0718 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0906  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final bq bqVar, final th6 th6Var, f13 f13Var, lf1 lf1Var, int i2) {
        k76 k76Var;
        pt5 pt5Var;
        byte b2;
        boolean z;
        int i3;
        Context context;
        f13 f13Var2;
        ej6 ej6Var;
        pj8 pj8Var;
        Object obj;
        ez4 ez4Var;
        rb2 rb2Var;
        k76 k76Var2;
        th6 th6Var2;
        ej6 ej6Var2;
        r02 r02Var;
        boolean z2;
        final float f2;
        ro roVar;
        float f3;
        vm vmVar;
        ro roVar2;
        float f4;
        boolean z3;
        vm vmVarB;
        vm vmVarB2;
        boolean zG;
        Object objP;
        p81 p81Var;
        float f5;
        float f6;
        p81 p81Var2;
        Object objP2;
        um umVar;
        boolean zG2;
        Object objP3;
        Object objP4;
        pj8 pj8Var2;
        boolean zG3;
        Object objP5;
        boolean zF;
        Object objP6;
        boolean z4;
        Object objP7;
        boolean zI;
        Object objP8;
        boolean zI2;
        Object objP9;
        wc5 wc5Var;
        Uri uri;
        Integer num;
        Object tg7Var;
        int iIntValue;
        Intent intent;
        th6Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1825968417);
        int i4 = (b33Var.i(f13Var) ? 256 : 128) | i2 | (b33Var.i(bqVar) ? 4 : 2) | (b33Var.i(th6Var) ? 32 : 16);
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            final aj0 aj0Var = bqVar.f;
            Context context2 = (Context) b33Var.k(ch.b);
            boolean zG4 = b33Var.g(context2);
            Object objP10 = b33Var.P();
            Object obj2 = kf1.a;
            if (zG4 || objP10 == obj2) {
                objP10 = f0(context2);
                b33Var.k0(objP10);
            }
            Activity activity = (Activity) objP10;
            aj0 aj0Var2 = bqVar.e;
            c(activity, b33Var, 0);
            boolean zG5 = b33Var.g(activity);
            Object objP11 = b33Var.P();
            if (zG5 || objP11 == obj2) {
                td1 td1Var = activity instanceof td1 ? (td1) activity : null;
                if (td1Var != null) {
                    ou9 ou9VarD = td1Var.d();
                    mu9 mu9Var = (mu9) td1Var.x0.getValue();
                    vp5 vp5VarC = td1Var.c();
                    mu9Var.getClass();
                    aj0 aj0Var3 = new aj0(ou9VarD, mu9Var, vp5VarC);
                    k21 k21VarA = dd7.a(qt5.class);
                    String strB = k21VarA.b();
                    if (strB == null) {
                        qi0.n("Local and anonymous classes can not be ViewModels");
                        return;
                    }
                    objP11 = (qt5) aj0Var3.z0(k21VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
                } else {
                    objP11 = null;
                }
                b33Var.k0(objP11);
            }
            qt5 qt5Var = (qt5) objP11;
            Object objP12 = b33Var.P();
            if (objP12 == obj2) {
                if (qt5Var == null || (objP12 = qt5Var.b) == null) {
                    String action = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getAction();
                    if (action == null) {
                        num = null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            try {
                                tg7Var = (gj8) aj0Var2.T0(cz4.w);
                            } catch (Throwable th) {
                                tg7Var = new tg7(th);
                            }
                            if (tg7Var instanceof tg7) {
                                tg7Var = gj8.X;
                            }
                            int iOrdinal = ((gj8) tg7Var).ordinal();
                            if (iOrdinal == 0) {
                                iIntValue = 0;
                            } else if (iOrdinal == 1) {
                                iIntValue = 1;
                            } else {
                                if (iOrdinal != 2) {
                                    k91.d();
                                    return;
                                }
                                iIntValue = 2;
                            }
                        }
                        zt5 zt5Var = new zt5(iIntValue);
                        if (qt5Var != null) {
                            qt5Var.b = zt5Var;
                        }
                        objP12 = zt5Var;
                    } else {
                        int iHashCode = action.hashCode();
                        if (iHashCode != -473278653) {
                            if (iHashCode == 706111072 && action.equals("com.auvalys.music.action.LIBRARY")) {
                                num = 2;
                            }
                            if (num != null) {
                            }
                            zt5 zt5Var2 = new zt5(iIntValue);
                            if (qt5Var != null) {
                            }
                            objP12 = zt5Var2;
                        } else {
                            if (action.equals("com.auvalys.music.action.SEARCH")) {
                                num = 1;
                            }
                            if (num != null) {
                            }
                            zt5 zt5Var22 = new zt5(iIntValue);
                            if (qt5Var != null) {
                            }
                            objP12 = zt5Var22;
                        }
                    }
                }
                b33Var.k0(objP12);
            }
            final zt5 zt5Var3 = (zt5) objP12;
            boolean zI3 = b33Var.i(zt5Var3) | b33Var.i(activity);
            Object objP13 = b33Var.P();
            if (zI3 || objP13 == obj2) {
                objP13 = new y(activity, zt5Var3, (byte) 20);
                b33Var.k0(objP13);
            }
            mj7.R(activity, (h13) objP13, b33Var);
            Object objP14 = b33Var.P();
            if (objP14 == obj2) {
                objP14 = mj7.s0(b33Var);
                b33Var.k0(objP14);
            }
            im1 im1Var = (im1) objP14;
            Object objP15 = b33Var.P();
            if (objP15 == obj2) {
                objP15 = new ej6(im1Var);
                b33Var.k0(objP15);
            }
            ej6 ej6Var3 = (ej6) objP15;
            final on7 on7VarH = e32.H(b33Var);
            rb2 rb2Var2 = i89.a;
            k76 k76Var3 = (k76) b33Var.k(rb2Var2);
            ez4 ez4Var2 = (ez4) b33Var.k(i89.c);
            r02 r02Var2 = (r02) b33Var.k(jg1.i);
            Object objP16 = b33Var.P();
            if (objP16 == obj2) {
                pt5 pt5Var2 = new pt5(r02Var2.D0(56.0f), r02Var2.D0(28.0f));
                b33Var.k0(pt5Var2);
                objP16 = pt5Var2;
            }
            pt5 pt5Var3 = (pt5) objP16;
            pj8 pj8VarV1 = aj0Var2.v1(cz4.a, b33Var, 0);
            final pj8 pj8VarV12 = aj0Var2.v1(cz4.y, b33Var, 0);
            pj8 pj8VarV13 = aj0Var2.v1(cz4.d, b33Var, 0);
            pj8 pj8VarV14 = aj0Var2.v1(cz4.l, b33Var, 0);
            e86 e86Var = hb6.a;
            boolean z5 = hb6.a().f;
            final boolean z6 = ((e42) pj8VarV1.getValue()) == e42.Y;
            boolean zE = w43.e(b33Var);
            Object objP17 = b33Var.P();
            byte b3 = 3;
            if (objP17 == obj2) {
                objP17 = o98.b(new gq(ej6Var3, b3));
                b33Var.k0(objP17);
            }
            pj8 pj8Var3 = (pj8) objP17;
            F(activity, !k76Var3.n, pj8Var3, ej6Var3, z5, b33Var, 3456);
            rb2 rb2Var3 = ch.a;
            r(activity, ((Configuration) b33Var.k(rb2Var3)).orientation == 2, b33Var, 0);
            boolean z7 = th6Var.c() != null;
            int i5 = i4 & 112;
            boolean z8 = i5 == 32 || b33Var.i(th6Var);
            Object objP18 = b33Var.P();
            if (z8 || objP18 == obj2) {
                k76Var = k76Var3;
                objP18 = new gr(th6Var, (byte) 0);
                b33Var.k0(objP18);
            } else {
                k76Var = k76Var3;
            }
            f13 f13Var3 = (f13) objP18;
            ej6Var3.getClass();
            f13Var3.getClass();
            ej6Var3.i = f13Var3;
            fc5 fc5VarC = th6Var.c();
            String string = (fc5VarC == null || (wc5Var = fc5VarC.d) == null || (uri = wc5Var.n) == null) ? null : uri.toString();
            boolean zI4 = b33Var.i(context2) | b33Var.g(string);
            Object objP19 = b33Var.P();
            boolean z9 = z7;
            byte b4 = 6;
            if (zI4 || objP19 == obj2) {
                pt5Var = pt5Var3;
                objP19 = new m0(context2, string, (ek1) null, b4);
                b33Var.k0(objP19);
            } else {
                pt5Var = pt5Var3;
            }
            mj7.W(b33Var, (v13) objP19, string);
            G(th6Var, pj8Var3, zE, b33Var, ((i4 >> 3) & 14) | 56);
            Object objP20 = b33Var.P();
            if (objP20 == obj2) {
                b2 = 0;
                objP20 = o98.b(new gq(ej6Var3, b2));
                b33Var.k0(objP20);
            } else {
                b2 = 0;
            }
            pj8 pj8Var4 = (pj8) objP20;
            Object objP21 = b33Var.P();
            if (objP21 == obj2) {
                objP21 = new hq(pj8Var4, b2);
                b33Var.k0(objP21);
            }
            f13 f13Var4 = (f13) objP21;
            boolean zI5 = ((i4 & 896) == 256) | b33Var.i(zt5Var3);
            Object objP22 = b33Var.P();
            if (zI5 || objP22 == obj2) {
                objP22 = new iq(zt5Var3, f13Var);
                b33Var.k0(objP22);
            }
            J(pj8Var4, (f13) objP22, b33Var, 6);
            boolean zI6 = b33Var.i(zt5Var3);
            Object objP23 = b33Var.P();
            if (zI6 || objP23 == obj2) {
                objP23 = new jq(zt5Var3, (byte) 0);
                b33Var.k0(objP23);
            }
            boolean zG6 = b33Var.g(zt5Var3) | (i5 == 32 || b33Var.g(th6Var));
            Object objP24 = b33Var.P();
            if (zG6 || objP24 == obj2) {
                kq kqVar = new kq(th6Var, (byte) 0);
                z = zE;
                y yVar = new y(zt5Var3, th6Var, (byte) 21);
                int i6 = 0;
                Class<th6> cls = th6.class;
                i3 = i5;
                context = context2;
                f13Var2 = f13Var4;
                ej6Var = ej6Var3;
                pj8Var = pj8Var3;
                obj = obj2;
                ez4Var = ez4Var2;
                rb2Var = rb2Var2;
                k76Var2 = k76Var;
                l0 l0Var = new l0(1, th6Var, cls, "playNext", "playNext(Lcom/auvalys/engine/model/Track;)V", i6, (byte) 6);
                l0 l0Var2 = new l0(1, th6Var, cls, "addToQueue", "addToQueue(Lcom/auvalys/engine/model/Track;)V", i6, (byte) 7);
                th6Var2 = th6Var;
                ny3 ny3Var = new ny3(kqVar, yVar, l0Var, l0Var2);
                b33Var.k0(ny3Var);
                objP24 = ny3Var;
            } else {
                f13Var2 = f13Var4;
                i3 = i5;
                z = zE;
                context = context2;
                ej6Var = ej6Var3;
                pj8Var = pj8Var3;
                ez4Var = ez4Var2;
                rb2Var = rb2Var2;
                k76Var2 = k76Var;
                obj = obj2;
                th6Var2 = th6Var;
            }
            final ny3 ny3Var2 = (ny3) objP24;
            boolean zG7 = b33Var.g(ny3Var2);
            Object objP25 = b33Var.P();
            if (zG7 || objP25 == obj) {
                objP25 = new ny3(new kq(th6Var2, (byte) 1), ny3Var2.b, ny3Var2.c, ny3Var2.d);
                b33Var.k0(objP25);
            }
            final ny3 ny3Var3 = (ny3) objP25;
            Configuration configuration = (Configuration) b33Var.k(rb2Var3);
            boolean z10 = configuration.orientation == 2;
            boolean z11 = configuration.screenWidthDp >= 600 || z10;
            boolean z12 = ((r98) zt5Var3.b.get(zt5Var3.c.h())).size() == 1 && !z11;
            y64 y64Var = (y64) b33Var.k(jg1.o);
            WeakHashMap weakHashMap = f0a.v;
            qm qmVar = lp8.c(b33Var).b;
            qm qmVar2 = lp8.c(b33Var).e;
            boolean z13 = y64Var == y64.X;
            final float fJ0 = r02Var2.j0(z13 ? Math.max(qmVar.e().a, qmVar2.e().a) : Math.max(qmVar.e().c, qmVar2.e().c));
            float fJ02 = r02Var2.j0(z13 ? Math.max(qmVar.e().c, qmVar2.e().c) : Math.max(qmVar.e().a, qmVar2.e().a));
            float f7 = z11 ? ot5.b + fJ0 + 0.0f : 0.0f;
            float f8 = z11 ? fJ02 : 0.0f;
            Object objP26 = b33Var.P();
            if (objP26 == obj) {
                ej6Var2 = ej6Var;
                objP26 = o98.b(new gq(ej6Var2, (byte) 1));
                b33Var.k0(objP26);
            } else {
                ej6Var2 = ej6Var;
            }
            final pt5 pt5Var4 = pt5Var;
            n(pt5Var4, z6 && ((Boolean) pj8VarV13.getValue()).booleanValue() && z12, (pj8) objP26, b33Var, 390);
            String str = zt5Var3.c().b;
            Object objP27 = b33Var.P();
            if (objP27 == obj) {
                r02Var = r02Var2;
                objP27 = new hr((Object) pt5Var4, (ek1) null, (byte) 0);
                b33Var.k0(objP27);
            } else {
                r02Var = r02Var2;
            }
            mj7.W(b33Var, (v13) objP27, str);
            Object objP28 = b33Var.P();
            if (objP28 == obj) {
                objP28 = rr5.a(0.0f);
                b33Var.k0(objP28);
            }
            um umVar2 = (um) objP28;
            boolean zI7 = b33Var.i(umVar2);
            Object objP29 = b33Var.P();
            byte b5 = 7;
            if (zI7 || objP29 == obj) {
                objP29 = new k0(pt5Var4, umVar2, null, b5);
                b33Var.k0(objP29);
            }
            mj7.W(b33Var, (v13) objP29, pt5Var4);
            ro roVar3 = umVar2.d;
            if (((Boolean) pj8VarV12.getValue()).booleanValue()) {
                z2 = z9;
                f2 = 68.0f;
            } else {
                z2 = z9;
                f2 = 80.0f;
            }
            if (z12) {
                roVar = roVar3;
                f3 = f2;
            } else {
                roVar = roVar3;
                f3 = 0.0f;
            }
            final ej6 ej6Var4 = ej6Var2;
            r02 r02Var3 = r02Var;
            ro roVar4 = roVar;
            byte b6 = 0;
            final boolean z14 = z11;
            float f9 = f7;
            final float f10 = f8;
            vm vmVarA = wm.a(f3, rw.f0(1.0f, 400.0f, null, 4), "slot", b33Var, 432, 8);
            boolean zH = b33Var.h(((Boolean) pj8VarV12.getValue()).booleanValue()) | b33Var.g(vmVarA) | b33Var.g(roVar4) | b33Var.e(configuration.screenWidthDp) | b33Var.h(z10) | b33Var.d(f9) | b33Var.d(f10);
            Object objP30 = b33Var.P();
            if (zH || objP30 == obj) {
                vmVar = vmVarA;
                roVar2 = roVar4;
                objP30 = new j38(vmVar, roVar2, ((Boolean) pj8VarV12.getValue()).booleanValue() ? 60.0f : 72.0f, configuration.screenWidthDp >= 600 && z10, new rq(pt5Var4, b6), f9, f10);
                b33Var.k0(objP30);
            } else {
                vmVar = vmVarA;
                roVar2 = roVar4;
            }
            final j38 j38Var = (j38) objP30;
            b33Var.b0(-1885731611);
            float fJ03 = r02Var3.j0(lp8.c(b33Var).e.e().d);
            b33Var.q(false);
            final z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, fJ03 + (z14 ? 16.0f : 80.0f) + 0.0f + ((!z2 || ((Boolean) ej6Var4.h.getValue()).booleanValue()) ? 0.0f : 80.0f) + 0.0f, 7);
            fc5 fc5VarC2 = th6Var.c();
            final String str2 = fc5VarC2 != null ? fc5VarC2.a : null;
            boolean zG8 = b33Var.g(zt5Var3);
            Object objP31 = b33Var.P();
            if (zG8 || objP31 == obj) {
                objP31 = new lx8(new yq(zt5Var3, b6), new yq(zt5Var3, (byte) 3));
                b33Var.k0(objP31);
            }
            final lx8 lx8Var = (lx8) objP31;
            final ez4 ez4Var3 = ez4Var;
            x43 x43Var = ez4Var3.c;
            boolean zE2 = b33Var.e(x43Var.ordinal());
            Object objP32 = b33Var.P();
            if (zE2 || objP32 == obj) {
                context.getClass();
                objP32 = Boolean.valueOf(x43Var == x43.X || x43Var == x43.Y);
                b33Var.k0(objP32);
            }
            final boolean zBooleanValue = ((Boolean) objP32).booleanValue();
            final k76 k76Var4 = k76Var2;
            final long j2 = k76Var4.a;
            zz7 zz7Var = (zz7) pj8VarV14.getValue();
            tk7 tk7Var = zt5Var3.c().a;
            k76 k76Var5 = (k76) b33Var.k(rb2Var);
            p81 p81Var3 = (p81) fn1.b.getValue();
            if ((tk7Var instanceof ik7) || (tk7Var instanceof jk7) || (tk7Var instanceof nk7)) {
                f4 = fJ03;
            } else {
                if (tk7Var instanceof kk7) {
                    String str3 = ((kk7) tk7Var).a;
                    f4 = fJ03;
                    if (rp8.R(str3, "playlist", false) || rp8.R(str3, "podcast", false) || rp8.R(str3, "channel", false)) {
                    }
                    boolean z15 = k76Var5.n;
                    boolean z16 = z3;
                    float fQ = (p81Var3 == null || z16) ? 0.0f : (p81Var3 != null ? e32.Q(p81Var3.a) : 0.0f) * e32.M(zz7Var, z15, k76Var5.o) * (z6 ? 1.0f : 0.8f);
                    int i7 = !z16 ? 350 : 700;
                    iq1 iq1Var = ec2.a;
                    vmVarB = wm.b(fQ, rw.h0(i7, 0, iq1Var, 2), "shadeA", b33Var, 3072, 20);
                    vmVarB2 = wm.b(e32.G(zz7Var), rw.h0(700, 0, iq1Var, 2), "shadeR", b33Var, 3072, 20);
                    zG = b33Var.g(p81Var3) | b33Var.h(z15);
                    objP = b33Var.P();
                    if (!zG || objP == obj) {
                        if (p81Var3 == null) {
                            long j3 = p81Var3.a;
                            u02 u02Var = u02.q0;
                            float[] fArrL = u02.l(j3);
                            float f11 = fArrL[0];
                            float f12 = fArrL[1];
                            float f13 = fArrL[2];
                            float fMin = Math.min(f12, 0.6f);
                            if (z15) {
                                f5 = 0.3f;
                                f6 = 0.5f;
                            } else {
                                f5 = 0.42f;
                                f6 = 0.62f;
                            }
                            float fA = v62.A(f13, f5, f6);
                            long j4 = u02.j(u02Var, f11, fMin, fA);
                            if (z15) {
                                for (int i8 = 0; D0(j4) > 0.22d && fA > 0.04f && i8 < 60; i8++) {
                                    fA -= 0.01f;
                                    j4 = u02.j(u02Var, f11, fMin, fA);
                                }
                            } else {
                                for (int i9 = 0; D0(j4) < 0.12d && fA < 0.85f && i9 < 60; i9++) {
                                    fA += 0.01f;
                                    j4 = u02.j(u02Var, f11, fMin, fA);
                                }
                            }
                            p81Var = new p81(j4);
                        } else {
                            p81Var = null;
                        }
                        b33Var.k0(p81Var);
                        objP = p81Var;
                    }
                    p81Var2 = (p81) objP;
                    objP2 = b33Var.P();
                    if (objP2 == obj) {
                        long j5 = p81Var2 != null ? p81Var2.a : 0L;
                        li8 li8Var = w58.a;
                        objP2 = new um(new p81(j5), new bh9(jk.Z, new kk(p81.f(j5), (byte) 2)), (Object) null, 12);
                        b33Var.k0(objP2);
                    }
                    umVar = (um) objP2;
                    zG2 = b33Var.g(p81Var2) | b33Var.i(umVar);
                    objP3 = b33Var.P();
                    if (!zG2 || objP3 == obj) {
                        objP3 = new d7(p81Var2, umVar, null, (byte) 3);
                        b33Var.k0(objP3);
                    }
                    mj7.W(b33Var, (v13) objP3, p81Var2);
                    objP4 = b33Var.P();
                    if (objP4 == obj) {
                        objP4 = o98.b(new lr(umVar, (byte) 0));
                        b33Var.k0(objP4);
                    }
                    pj8Var2 = (pj8) objP4;
                    zG3 = b33Var.g(vmVarB) | b33Var.g(vmVarB2) | b33Var.e(zz7Var.ordinal());
                    objP5 = b33Var.P();
                    if (!zG3 || objP5 == obj) {
                        objP5 = new a08(pj8Var2, vmVarB, vmVarB2, zz7Var == zz7.X);
                        b33Var.k0(objP5);
                    }
                    final a08 a08Var = (a08) objP5;
                    zF = b33Var.f(j2);
                    objP6 = b33Var.P();
                    if (!zF || objP6 == obj) {
                        objP6 = new y5(j2, (byte) 2);
                        b33Var.k0(objP6);
                    }
                    final q64 q64VarJ0 = k75.j0((h13) objP6, b33Var, 1);
                    z4 = i3 != 32 || b33Var.i(th6Var);
                    objP7 = b33Var.P();
                    if (!z4 || objP7 == obj) {
                        objP7 = new jr(th6Var, null, (byte) 0);
                        b33Var.k0(objP7);
                    }
                    mj7.W(b33Var, (v13) objP7, th6Var);
                    zI = b33Var.i(zt5Var3);
                    objP8 = b33Var.P();
                    if (!zI || objP8 == obj) {
                        objP8 = new j9(zt5Var3, null, (byte) 1);
                        b33Var.k0(objP8);
                    }
                    CopyOnWriteArraySet copyOnWriteArraySet = zt5.h;
                    mj7.W(b33Var, (v13) objP8, zt5Var3);
                    zI2 = b33Var.i(zt5Var3);
                    objP9 = b33Var.P();
                    if (!zI2 || objP9 == obj) {
                        objP9 = new k0(zt5Var3, ej6Var4, null, (byte) 8);
                        b33Var.k0(objP9);
                    }
                    mj7.W(b33Var, (v13) objP9, zt5Var3);
                    zz6 zz6VarA = cu5.a.a(zt5Var3);
                    final boolean z17 = z12;
                    final pj8 pj8Var5 = pj8Var;
                    final boolean z18 = z;
                    final pj8 pj8Var6 = pj8Var;
                    final boolean z19 = z2;
                    final Context context3 = context;
                    final f13 f13Var5 = f13Var2;
                    final vm vmVar2 = vmVar;
                    final ro roVar5 = roVar2;
                    final float f14 = f4;
                    v13 v13Var = new v13() { // from class: er
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r4v13 */
                        /* JADX WARN: Type inference failed for: r4v8 */
                        /* JADX WARN: Type inference failed for: r4v9, types: [boolean, int] */
                        @Override // defpackage.v13
                        public final Object l(Object obj3, Object obj4) throws Resources.NotFoundException {
                            b33 b33Var2;
                            ne1 ne1Var;
                            ne1 ne1Var2;
                            final a08 a08Var2;
                            final lx8 lx8Var2;
                            pj8 pj8Var7;
                            zt5 zt5Var4;
                            boolean z20;
                            ej6 ej6Var5;
                            ?? r4;
                            th6 th6Var3;
                            z46 z46Var;
                            bq bqVar2;
                            Object obj5;
                            boolean z21 = z18;
                            Context context4 = context3;
                            final k76 k76Var6 = k76Var4;
                            long j6 = j2;
                            boolean z22 = z19;
                            final ej6 ej6Var6 = ej6Var4;
                            final th6 th6Var4 = th6Var;
                            zt5 zt5Var5 = zt5Var3;
                            boolean z23 = zBooleanValue;
                            q64 q64Var = q64VarJ0;
                            boolean z24 = z14;
                            boolean z25 = z17;
                            pj8 pj8Var8 = vmVar2;
                            lx8 lx8Var3 = lx8Var;
                            float f15 = fJ0;
                            a08 a08Var3 = a08Var;
                            final pt5 pt5Var5 = pt5Var4;
                            pj8 pj8Var9 = pj8Var6;
                            pj8 pj8Var10 = pj8Var5;
                            final float f16 = f10;
                            final ez4 ez4Var4 = ez4Var3;
                            final f13 f13Var6 = f13Var5;
                            final nn7 nn7Var = on7VarH;
                            final aj0 aj0Var4 = aj0Var;
                            final ny3 ny3Var4 = ny3Var3;
                            final z46 z46Var2 = z46VarJ;
                            final ny3 ny3Var5 = ny3Var2;
                            final String str4 = str2;
                            final bq bqVar3 = bqVar;
                            j38 j38Var2 = j38Var;
                            final boolean z26 = z6;
                            final float f17 = f2;
                            final pj8 pj8Var11 = roVar5;
                            final float f18 = f14;
                            final pj8 pj8Var12 = pj8VarV12;
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            dj9 dj9Var = dj9.a;
                            Object obj6 = kf1.a;
                            b33 b33Var3 = (b33) lf1Var2;
                            if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                b33Var3.V();
                                return dj9Var;
                            }
                            e86 e86Var2 = hb6.a;
                            boolean z27 = hb6.a().e;
                            Boolean boolValueOf = Boolean.valueOf(z21);
                            Boolean boolValueOf2 = Boolean.valueOf(z27);
                            boolean zH2 = b33Var3.h(z27) | b33Var3.i(context4);
                            Object objP33 = b33Var3.P();
                            if (zH2 || objP33 == obj6) {
                                objP33 = new nb(z27, context4, (ek1) null);
                                b33Var3.k0(objP33);
                            }
                            mj7.X(boolValueOf, boolValueOf2, (v13) objP33, b33Var3);
                            il5 il5Var = il5.b;
                            mp2 mp2Var = l68.c;
                            long j7 = k76Var6.o ? -72057594037927936L : j6;
                            bf3 bf3Var = oz.z;
                            ll5 ll5VarC = bi1.h(mp2Var, j7, bf3Var).c(xt8.b(il5Var, dj9Var, io1.d));
                            b33Var3.b0(581967560);
                            ll5 ll5VarP = e32.P(b33Var3, il5Var);
                            b33Var3.q(false);
                            ll5 ll5VarC2 = ll5VarC.c(ll5VarP);
                            nb0 nb0Var = t.j0;
                            b85 b85VarC = de0.c(nb0Var, false);
                            int iHashCode2 = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM = b33Var3.m();
                            ll5 ll5VarB = bi1.B(b33Var3, ll5VarC2);
                            ff1.l.getClass();
                            do3 do3Var = p74.W0;
                            b33Var3.e0();
                            if (b33Var3.T) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            ne1 ne1Var3 = t.O0;
                            nl8.B(b33Var3, ne1Var3, b85VarC);
                            ne1 ne1Var4 = t.N0;
                            nl8.B(b33Var3, ne1Var4, sb6VarM);
                            Integer numValueOf = Integer.valueOf(iHashCode2);
                            ne1 ne1Var5 = t.P0;
                            nl8.B(b33Var3, ne1Var5, numValueOf);
                            nl8.y(b33Var3);
                            ne1 ne1Var6 = t.M0;
                            nl8.B(b33Var3, ne1Var6, ll5VarB);
                            el7 el7VarA = cl7.a(rw.c, t.s0, b33Var3, 0);
                            int iHashCode3 = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM2 = b33Var3.m();
                            ll5 ll5VarB2 = bi1.B(b33Var3, mp2Var);
                            b33Var3.e0();
                            if (b33Var3.T) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, ne1Var3, el7VarA);
                            nl8.B(b33Var3, ne1Var4, sb6VarM2);
                            fo0.t(iHashCode3, b33Var3, ne1Var5, b33Var3);
                            nl8.B(b33Var3, ne1Var6, ll5VarB2);
                            if (z24) {
                                b33Var3.b0(-2034766905);
                                tk7 tk7Var2 = zt5Var5.c().a;
                                vm vmVarB3 = wm.b((tt3.o0(tk7Var2, lk7.a) || tt3.o0(tk7Var2, mk7.a) || tt3.o0(tk7Var2, rk7.a)) ? 1.0f : 0.0f, rw.h0(350, 0, ec2.a, 2), "railShade", b33Var3, 3072, 20);
                                boolean zI8 = b33Var3.i(a08Var3) | b33Var3.g(vmVarB3);
                                Object objP34 = b33Var3.P();
                                if (zI8 || objP34 == obj6) {
                                    objP34 = new y(a08Var3, vmVarB3, (byte) 22);
                                    b33Var3.k0(objP34);
                                }
                                CopyOnWriteArraySet copyOnWriteArraySet2 = zt5.h;
                                ne1Var = ne1Var3;
                                zt5Var4 = zt5Var5;
                                a08Var2 = a08Var3;
                                ne1Var2 = ne1Var6;
                                pj8Var7 = pj8Var8;
                                ot5.i(zt5Var4, lx8Var3, null, f15, (h13) objP34, b33Var3, 0);
                                b33Var2 = b33Var3;
                                lx8Var2 = lx8Var3;
                                z20 = false;
                                b33Var2.q(false);
                            } else {
                                b33Var2 = b33Var3;
                                ne1Var = ne1Var3;
                                ne1Var2 = ne1Var6;
                                a08Var2 = a08Var3;
                                lx8Var2 = lx8Var3;
                                pj8Var7 = pj8Var8;
                                zt5Var4 = zt5Var5;
                                z20 = false;
                                b33Var2.b0(-2034259497);
                                b33Var2.q(false);
                            }
                            final zt5 zt5Var6 = zt5Var4;
                            ll5 ll5VarH = bi1.h(new e84(1.0f, true).c(mp2Var), k76Var6.a, bf3Var);
                            b85 b85VarC2 = de0.c(nb0Var, z20);
                            int iHashCode4 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM3 = b33Var2.m();
                            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarH);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var, b85VarC2);
                            nl8.B(b33Var2, ne1Var4, sb6VarM3);
                            fo0.t(iHashCode4, b33Var2, ne1Var5, b33Var2);
                            nl8.B(b33Var2, ne1Var2, ll5VarB3);
                            Object objP35 = b33Var2.P();
                            if (objP35 == obj6) {
                                objP35 = new lq(pj8Var9, (byte) 0);
                                b33Var2.k0(objP35);
                            }
                            ll5 ll5VarC3 = yd5.C(mp2Var, (h13) objP35);
                            ll5 ll5VarG = il5Var;
                            if (z23) {
                                ll5VarG = yd5.G(ll5VarG, q64Var);
                            }
                            ll5 ll5VarI0 = l80.i0(ll5VarC3.c(ll5VarG), pt5Var5.g, null);
                            b85 b85VarC3 = de0.c(nb0Var, false);
                            int iHashCode5 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM4 = b33Var2.m();
                            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarI0);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var, b85VarC3);
                            nl8.B(b33Var2, ne1Var4, sb6VarM4);
                            fo0.t(iHashCode5, b33Var2, ne1Var5, b33Var2);
                            nl8.B(b33Var2, ne1Var2, ll5VarB4);
                            boolean zI9 = b33Var2.i(a08Var2);
                            Object objP36 = b33Var2.P();
                            if (zI9 || objP36 == obj6) {
                                objP36 = new t0(a08Var2, (byte) 10);
                                b33Var2.k0(objP36);
                            }
                            de0.a(y06.K(mp2Var, (h13) objP36), b33Var2, 0);
                            b33 b33Var4 = b33Var2;
                            st3.e(new zz6[]{zi6.a.a(pj8Var10), gf8.b.a(Boolean.valueOf(z24))}, rw.Y(1249315863, new v13() { // from class: mq
                                @Override // defpackage.v13
                                public final Object l(Object obj7, Object obj8) {
                                    lf1 lf1Var3 = (lf1) obj7;
                                    int iIntValue3 = ((Integer) obj8).intValue();
                                    b33 b33Var5 = (b33) lf1Var3;
                                    if (b33Var5.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        ll5 ll5VarJ0 = rr5.j0(l68.c, 0.0f, 0.0f, f16, 0.0f, 11);
                                        b85 b85VarC4 = de0.c(t.j0, false);
                                        int iHashCode6 = Long.hashCode(b33Var5.U);
                                        sb6 sb6VarM5 = b33Var5.m();
                                        ll5 ll5VarB5 = bi1.B(b33Var5, ll5VarJ0);
                                        ff1.l.getClass();
                                        b33Var5.e0();
                                        if (b33Var5.T) {
                                            b33Var5.l(p74.W0);
                                        } else {
                                            b33Var5.n0();
                                        }
                                        nl8.B(b33Var5, t.O0, b85VarC4);
                                        nl8.B(b33Var5, t.N0, sb6VarM5);
                                        nl8.B(b33Var5, t.P0, Integer.valueOf(iHashCode6));
                                        nl8.y(b33Var5);
                                        nl8.B(b33Var5, t.M0, ll5VarB5);
                                        boolean z28 = ez4Var4.b;
                                        a08 a08Var4 = a08Var2;
                                        k76 k76Var7 = k76Var6;
                                        nn7 nn7Var2 = nn7Var;
                                        aj0 aj0Var5 = aj0Var4;
                                        ny3 ny3Var6 = ny3Var4;
                                        zt5 zt5Var7 = zt5Var6;
                                        ce1 ce1VarY = rw.Y(279712456, new xq(a08Var4, k76Var7, nn7Var2, aj0Var5, ny3Var6, zt5Var7, z46Var2, ny3Var5, th6Var4, str4, bqVar3), b33Var5);
                                        CopyOnWriteArraySet copyOnWriteArraySet3 = zt5.h;
                                        y06.r(zt5Var7, z28, f13Var6, ce1VarY, b33Var5, 3456);
                                        b33Var5.q(true);
                                    } else {
                                        b33Var5.V();
                                    }
                                    return dj9.a;
                                }
                            }, b33Var4), b33Var4, 48);
                            u06.w(b33Var4, true, true, true);
                            rb2 rb2Var4 = w43.a;
                            final zt5 zt5Var7 = zt5Var6;
                            st3.d(rb2Var4.a(z23 ? q64Var : null), rw.Y(-1477291737, new nq((Object) th6Var4, (Object) bqVar3, (Object) ej6Var6, (Object) j38Var2, (Object) zt5Var6, (byte) 0), b33Var4), b33Var4, 48);
                            if (z24 || (!z25 && d72.a(((d72) pj8Var7.getValue()).X, 0.5f) <= 0)) {
                                ej6Var5 = ej6Var6;
                                r4 = 0;
                                b33Var4.b0(1334746843);
                                b33Var4.q(false);
                            } else {
                                b33Var4.b0(1334503710);
                                zz6 zz6VarA2 = rb2Var4.a(z23 ? q64Var : null);
                                final pj8 pj8Var13 = pj8Var7;
                                v13 v13Var2 = new v13() { // from class: oq
                                    @Override // defpackage.v13
                                    public final Object l(Object obj7, Object obj8) {
                                        lf1 lf1Var3 = (lf1) obj7;
                                        int iIntValue3 = ((Integer) obj8).intValue();
                                        b33 b33Var5 = (b33) lf1Var3;
                                        if (b33Var5.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                            boolean zBooleanValue2 = ((Boolean) pj8Var12.getValue()).booleanValue();
                                            CopyOnWriteArraySet copyOnWriteArraySet3 = zt5.h;
                                            eh9.e(zt5Var7, z26, zBooleanValue2, f17, pj8Var13, ej6Var6, pt5Var5, pj8Var11, lx8Var2, f18, b33Var5, 14155776);
                                        } else {
                                            b33Var5.V();
                                        }
                                        return dj9.a;
                                    }
                                };
                                zt5Var7 = zt5Var7;
                                ej6Var5 = ej6Var6;
                                st3.d(zz6VarA2, rw.Y(102601602, v13Var2, b33Var4), b33Var4, 48);
                                r4 = 0;
                                b33Var4.q(false);
                            }
                            b33Var4.q(true);
                            if (z22) {
                                b33Var4.b0(582147107);
                                zi6.a(ej6Var5, th6Var4.c(), b33Var4, 6);
                            } else {
                                b33Var4.b0(866723809);
                            }
                            b33Var4.q(r4);
                            Object obj7 = (sp5) b14.b.getValue();
                            if (obj7 == null) {
                                b33Var4.b0(866851559);
                                b33Var4.q(r4);
                                th6Var3 = th6Var4;
                                obj5 = obj6;
                                z46Var = z46Var2;
                                bqVar2 = bqVar3;
                            } else {
                                b33Var4.b0(866851560);
                                ce1 ce1Var = b14.a;
                                if (ce1Var == null) {
                                    b33Var4.b0(1305011285);
                                    b33Var4.q(r4);
                                    th6Var3 = th6Var4;
                                    obj5 = obj6;
                                    z46Var = z46Var2;
                                    bqVar2 = bqVar3;
                                } else {
                                    b33Var4.b0(1981759788);
                                    th6Var3 = th6Var4;
                                    z46Var = z46Var2;
                                    bqVar2 = bqVar3;
                                    Object objB = eh9.b(ny3Var5, bqVar2, th6Var3, zt5Var7, z46Var, zt5Var7.c(), null, null, 192);
                                    Object objP37 = b33Var4.P();
                                    obj5 = obj6;
                                    if (objP37 == obj5) {
                                        objP37 = new w6((byte) 18);
                                        b33Var4.k0(objP37);
                                    }
                                    ce1Var.m(obj7, objB, (f13) objP37, b33Var4, 448);
                                    b33Var4.q(r4);
                                }
                                b33Var4.q(r4);
                            }
                            s55.q(z22 ? 80.0f : 16.0f, b33Var4, r4);
                            Object objP38 = b33Var4.P();
                            if (objP38 == obj5) {
                                objP38 = new gq(ej6Var5, (byte) 2);
                                b33Var4.k0(objP38);
                            }
                            f13 f13Var7 = (f13) objP38;
                            boolean zI10 = b33Var4.i(zt5Var7);
                            Object objP39 = b33Var4.P();
                            if (zI10 || objP39 == obj5) {
                                objP39 = new y(ej6Var5, zt5Var7, (byte) 23);
                                b33Var4.k0(objP39);
                            }
                            bi1.c(f13Var7, (h13) objP39, b33Var4, 6);
                            f72.v(eh9.b(ny3Var5, bqVar2, th6Var3, zt5Var7, z46Var, zt5Var7.c(), null, null, 192), b33Var4, 8);
                            rf8.a.c(null, null, b33Var4, 384, 3);
                            return dj9Var;
                        }
                    };
                    b33Var = b33Var;
                    st3.d(zz6VarA, rw.Y(1015129569, v13Var, b33Var), b33Var, 56);
                } else {
                    f4 = fJ03;
                }
                z3 = false;
                boolean z152 = k76Var5.n;
                boolean z162 = z3;
                if (p81Var3 == null) {
                    if (!z162) {
                    }
                    iq1 iq1Var2 = ec2.a;
                    vmVarB = wm.b(fQ, rw.h0(i7, 0, iq1Var2, 2), "shadeA", b33Var, 3072, 20);
                    vmVarB2 = wm.b(e32.G(zz7Var), rw.h0(700, 0, iq1Var2, 2), "shadeR", b33Var, 3072, 20);
                    zG = b33Var.g(p81Var3) | b33Var.h(z152);
                    objP = b33Var.P();
                    if (!zG) {
                        if (p81Var3 == null) {
                        }
                        b33Var.k0(p81Var);
                        objP = p81Var;
                        p81Var2 = (p81) objP;
                        objP2 = b33Var.P();
                        if (objP2 == obj) {
                        }
                        umVar = (um) objP2;
                        zG2 = b33Var.g(p81Var2) | b33Var.i(umVar);
                        objP3 = b33Var.P();
                        if (!zG2) {
                            objP3 = new d7(p81Var2, umVar, null, (byte) 3);
                            b33Var.k0(objP3);
                            mj7.W(b33Var, (v13) objP3, p81Var2);
                            objP4 = b33Var.P();
                            if (objP4 == obj) {
                            }
                            pj8Var2 = (pj8) objP4;
                            zG3 = b33Var.g(vmVarB) | b33Var.g(vmVarB2) | b33Var.e(zz7Var.ordinal());
                            objP5 = b33Var.P();
                            if (!zG3) {
                                objP5 = new a08(pj8Var2, vmVarB, vmVarB2, zz7Var == zz7.X);
                                b33Var.k0(objP5);
                                final a08 a08Var2 = (a08) objP5;
                                zF = b33Var.f(j2);
                                objP6 = b33Var.P();
                                if (!zF) {
                                    objP6 = new y5(j2, (byte) 2);
                                    b33Var.k0(objP6);
                                    final q64 q64VarJ02 = k75.j0((h13) objP6, b33Var, 1);
                                    if (i3 != 32) {
                                        objP7 = b33Var.P();
                                        if (!z4) {
                                            objP7 = new jr(th6Var, null, (byte) 0);
                                            b33Var.k0(objP7);
                                            mj7.W(b33Var, (v13) objP7, th6Var);
                                            zI = b33Var.i(zt5Var3);
                                            objP8 = b33Var.P();
                                            if (!zI) {
                                                objP8 = new j9(zt5Var3, null, (byte) 1);
                                                b33Var.k0(objP8);
                                                CopyOnWriteArraySet copyOnWriteArraySet2 = zt5.h;
                                                mj7.W(b33Var, (v13) objP8, zt5Var3);
                                                zI2 = b33Var.i(zt5Var3);
                                                objP9 = b33Var.P();
                                                if (!zI2) {
                                                    objP9 = new k0(zt5Var3, ej6Var4, null, (byte) 8);
                                                    b33Var.k0(objP9);
                                                    mj7.W(b33Var, (v13) objP9, zt5Var3);
                                                    zz6 zz6VarA2 = cu5.a.a(zt5Var3);
                                                    final boolean z172 = z12;
                                                    final pj8 pj8Var52 = pj8Var;
                                                    final boolean z182 = z;
                                                    final pj8 pj8Var62 = pj8Var;
                                                    final boolean z192 = z2;
                                                    final Context context32 = context;
                                                    final f13 f13Var52 = f13Var2;
                                                    final vm vmVar22 = vmVar;
                                                    final ro roVar52 = roVar2;
                                                    final float f142 = f4;
                                                    v13 v13Var2 = new v13() { // from class: er
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        /* JADX WARN: Type inference failed for: r4v13 */
                                                        /* JADX WARN: Type inference failed for: r4v8 */
                                                        /* JADX WARN: Type inference failed for: r4v9, types: [boolean, int] */
                                                        @Override // defpackage.v13
                                                        public final Object l(Object obj3, Object obj4) throws Resources.NotFoundException {
                                                            b33 b33Var2;
                                                            ne1 ne1Var;
                                                            ne1 ne1Var2;
                                                            final a08 a08Var22;
                                                            final lx8 lx8Var2;
                                                            pj8 pj8Var7;
                                                            zt5 zt5Var4;
                                                            boolean z20;
                                                            ej6 ej6Var5;
                                                            ?? r4;
                                                            th6 th6Var3;
                                                            z46 z46Var;
                                                            bq bqVar2;
                                                            Object obj5;
                                                            boolean z21 = z182;
                                                            Context context4 = context32;
                                                            final k76 k76Var6 = k76Var4;
                                                            long j6 = j2;
                                                            boolean z22 = z192;
                                                            final ej6 ej6Var6 = ej6Var4;
                                                            final th6 th6Var4 = th6Var;
                                                            zt5 zt5Var5 = zt5Var3;
                                                            boolean z23 = zBooleanValue;
                                                            q64 q64Var = q64VarJ02;
                                                            boolean z24 = z14;
                                                            boolean z25 = z172;
                                                            pj8 pj8Var8 = vmVar22;
                                                            lx8 lx8Var3 = lx8Var;
                                                            float f15 = fJ0;
                                                            a08 a08Var3 = a08Var2;
                                                            final pt5 pt5Var5 = pt5Var4;
                                                            pj8 pj8Var9 = pj8Var62;
                                                            pj8 pj8Var10 = pj8Var52;
                                                            final float f16 = f10;
                                                            final ez4 ez4Var4 = ez4Var3;
                                                            final f13 f13Var6 = f13Var52;
                                                            final nn7 nn7Var = on7VarH;
                                                            final aj0 aj0Var4 = aj0Var;
                                                            final ny3 ny3Var4 = ny3Var3;
                                                            final z46 z46Var2 = z46VarJ;
                                                            final ny3 ny3Var5 = ny3Var2;
                                                            final String str4 = str2;
                                                            final bq bqVar3 = bqVar;
                                                            j38 j38Var2 = j38Var;
                                                            final boolean z26 = z6;
                                                            final float f17 = f2;
                                                            final pj8 pj8Var11 = roVar52;
                                                            final float f18 = f142;
                                                            final pj8 pj8Var12 = pj8VarV12;
                                                            lf1 lf1Var2 = (lf1) obj3;
                                                            int iIntValue2 = ((Integer) obj4).intValue();
                                                            dj9 dj9Var = dj9.a;
                                                            Object obj6 = kf1.a;
                                                            b33 b33Var3 = (b33) lf1Var2;
                                                            if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                b33Var3.V();
                                                                return dj9Var;
                                                            }
                                                            e86 e86Var2 = hb6.a;
                                                            boolean z27 = hb6.a().e;
                                                            Boolean boolValueOf = Boolean.valueOf(z21);
                                                            Boolean boolValueOf2 = Boolean.valueOf(z27);
                                                            boolean zH2 = b33Var3.h(z27) | b33Var3.i(context4);
                                                            Object objP33 = b33Var3.P();
                                                            if (zH2 || objP33 == obj6) {
                                                                objP33 = new nb(z27, context4, (ek1) null);
                                                                b33Var3.k0(objP33);
                                                            }
                                                            mj7.X(boolValueOf, boolValueOf2, (v13) objP33, b33Var3);
                                                            il5 il5Var = il5.b;
                                                            mp2 mp2Var = l68.c;
                                                            long j7 = k76Var6.o ? -72057594037927936L : j6;
                                                            bf3 bf3Var = oz.z;
                                                            ll5 ll5VarC = bi1.h(mp2Var, j7, bf3Var).c(xt8.b(il5Var, dj9Var, io1.d));
                                                            b33Var3.b0(581967560);
                                                            ll5 ll5VarP = e32.P(b33Var3, il5Var);
                                                            b33Var3.q(false);
                                                            ll5 ll5VarC2 = ll5VarC.c(ll5VarP);
                                                            nb0 nb0Var = t.j0;
                                                            b85 b85VarC = de0.c(nb0Var, false);
                                                            int iHashCode2 = Long.hashCode(b33Var3.U);
                                                            sb6 sb6VarM = b33Var3.m();
                                                            ll5 ll5VarB = bi1.B(b33Var3, ll5VarC2);
                                                            ff1.l.getClass();
                                                            do3 do3Var = p74.W0;
                                                            b33Var3.e0();
                                                            if (b33Var3.T) {
                                                                b33Var3.l(do3Var);
                                                            } else {
                                                                b33Var3.n0();
                                                            }
                                                            ne1 ne1Var3 = t.O0;
                                                            nl8.B(b33Var3, ne1Var3, b85VarC);
                                                            ne1 ne1Var4 = t.N0;
                                                            nl8.B(b33Var3, ne1Var4, sb6VarM);
                                                            Integer numValueOf = Integer.valueOf(iHashCode2);
                                                            ne1 ne1Var5 = t.P0;
                                                            nl8.B(b33Var3, ne1Var5, numValueOf);
                                                            nl8.y(b33Var3);
                                                            ne1 ne1Var6 = t.M0;
                                                            nl8.B(b33Var3, ne1Var6, ll5VarB);
                                                            el7 el7VarA = cl7.a(rw.c, t.s0, b33Var3, 0);
                                                            int iHashCode3 = Long.hashCode(b33Var3.U);
                                                            sb6 sb6VarM2 = b33Var3.m();
                                                            ll5 ll5VarB2 = bi1.B(b33Var3, mp2Var);
                                                            b33Var3.e0();
                                                            if (b33Var3.T) {
                                                                b33Var3.l(do3Var);
                                                            } else {
                                                                b33Var3.n0();
                                                            }
                                                            nl8.B(b33Var3, ne1Var3, el7VarA);
                                                            nl8.B(b33Var3, ne1Var4, sb6VarM2);
                                                            fo0.t(iHashCode3, b33Var3, ne1Var5, b33Var3);
                                                            nl8.B(b33Var3, ne1Var6, ll5VarB2);
                                                            if (z24) {
                                                                b33Var3.b0(-2034766905);
                                                                tk7 tk7Var2 = zt5Var5.c().a;
                                                                vm vmVarB3 = wm.b((tt3.o0(tk7Var2, lk7.a) || tt3.o0(tk7Var2, mk7.a) || tt3.o0(tk7Var2, rk7.a)) ? 1.0f : 0.0f, rw.h0(350, 0, ec2.a, 2), "railShade", b33Var3, 3072, 20);
                                                                boolean zI8 = b33Var3.i(a08Var3) | b33Var3.g(vmVarB3);
                                                                Object objP34 = b33Var3.P();
                                                                if (zI8 || objP34 == obj6) {
                                                                    objP34 = new y(a08Var3, vmVarB3, (byte) 22);
                                                                    b33Var3.k0(objP34);
                                                                }
                                                                CopyOnWriteArraySet copyOnWriteArraySet22 = zt5.h;
                                                                ne1Var = ne1Var3;
                                                                zt5Var4 = zt5Var5;
                                                                a08Var22 = a08Var3;
                                                                ne1Var2 = ne1Var6;
                                                                pj8Var7 = pj8Var8;
                                                                ot5.i(zt5Var4, lx8Var3, null, f15, (h13) objP34, b33Var3, 0);
                                                                b33Var2 = b33Var3;
                                                                lx8Var2 = lx8Var3;
                                                                z20 = false;
                                                                b33Var2.q(false);
                                                            } else {
                                                                b33Var2 = b33Var3;
                                                                ne1Var = ne1Var3;
                                                                ne1Var2 = ne1Var6;
                                                                a08Var22 = a08Var3;
                                                                lx8Var2 = lx8Var3;
                                                                pj8Var7 = pj8Var8;
                                                                zt5Var4 = zt5Var5;
                                                                z20 = false;
                                                                b33Var2.b0(-2034259497);
                                                                b33Var2.q(false);
                                                            }
                                                            final zt5 zt5Var6 = zt5Var4;
                                                            ll5 ll5VarH = bi1.h(new e84(1.0f, true).c(mp2Var), k76Var6.a, bf3Var);
                                                            b85 b85VarC2 = de0.c(nb0Var, z20);
                                                            int iHashCode4 = Long.hashCode(b33Var2.U);
                                                            sb6 sb6VarM3 = b33Var2.m();
                                                            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarH);
                                                            b33Var2.e0();
                                                            if (b33Var2.T) {
                                                                b33Var2.l(do3Var);
                                                            } else {
                                                                b33Var2.n0();
                                                            }
                                                            nl8.B(b33Var2, ne1Var, b85VarC2);
                                                            nl8.B(b33Var2, ne1Var4, sb6VarM3);
                                                            fo0.t(iHashCode4, b33Var2, ne1Var5, b33Var2);
                                                            nl8.B(b33Var2, ne1Var2, ll5VarB3);
                                                            Object objP35 = b33Var2.P();
                                                            if (objP35 == obj6) {
                                                                objP35 = new lq(pj8Var9, (byte) 0);
                                                                b33Var2.k0(objP35);
                                                            }
                                                            ll5 ll5VarC3 = yd5.C(mp2Var, (h13) objP35);
                                                            ll5 ll5VarG = il5Var;
                                                            if (z23) {
                                                                ll5VarG = yd5.G(ll5VarG, q64Var);
                                                            }
                                                            ll5 ll5VarI0 = l80.i0(ll5VarC3.c(ll5VarG), pt5Var5.g, null);
                                                            b85 b85VarC3 = de0.c(nb0Var, false);
                                                            int iHashCode5 = Long.hashCode(b33Var2.U);
                                                            sb6 sb6VarM4 = b33Var2.m();
                                                            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarI0);
                                                            b33Var2.e0();
                                                            if (b33Var2.T) {
                                                                b33Var2.l(do3Var);
                                                            } else {
                                                                b33Var2.n0();
                                                            }
                                                            nl8.B(b33Var2, ne1Var, b85VarC3);
                                                            nl8.B(b33Var2, ne1Var4, sb6VarM4);
                                                            fo0.t(iHashCode5, b33Var2, ne1Var5, b33Var2);
                                                            nl8.B(b33Var2, ne1Var2, ll5VarB4);
                                                            boolean zI9 = b33Var2.i(a08Var22);
                                                            Object objP36 = b33Var2.P();
                                                            if (zI9 || objP36 == obj6) {
                                                                objP36 = new t0(a08Var22, (byte) 10);
                                                                b33Var2.k0(objP36);
                                                            }
                                                            de0.a(y06.K(mp2Var, (h13) objP36), b33Var2, 0);
                                                            b33 b33Var4 = b33Var2;
                                                            st3.e(new zz6[]{zi6.a.a(pj8Var10), gf8.b.a(Boolean.valueOf(z24))}, rw.Y(1249315863, new v13() { // from class: mq
                                                                @Override // defpackage.v13
                                                                public final Object l(Object obj7, Object obj8) {
                                                                    lf1 lf1Var3 = (lf1) obj7;
                                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                                    b33 b33Var5 = (b33) lf1Var3;
                                                                    if (b33Var5.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                        ll5 ll5VarJ0 = rr5.j0(l68.c, 0.0f, 0.0f, f16, 0.0f, 11);
                                                                        b85 b85VarC4 = de0.c(t.j0, false);
                                                                        int iHashCode6 = Long.hashCode(b33Var5.U);
                                                                        sb6 sb6VarM5 = b33Var5.m();
                                                                        ll5 ll5VarB5 = bi1.B(b33Var5, ll5VarJ0);
                                                                        ff1.l.getClass();
                                                                        b33Var5.e0();
                                                                        if (b33Var5.T) {
                                                                            b33Var5.l(p74.W0);
                                                                        } else {
                                                                            b33Var5.n0();
                                                                        }
                                                                        nl8.B(b33Var5, t.O0, b85VarC4);
                                                                        nl8.B(b33Var5, t.N0, sb6VarM5);
                                                                        nl8.B(b33Var5, t.P0, Integer.valueOf(iHashCode6));
                                                                        nl8.y(b33Var5);
                                                                        nl8.B(b33Var5, t.M0, ll5VarB5);
                                                                        boolean z28 = ez4Var4.b;
                                                                        a08 a08Var4 = a08Var22;
                                                                        k76 k76Var7 = k76Var6;
                                                                        nn7 nn7Var2 = nn7Var;
                                                                        aj0 aj0Var5 = aj0Var4;
                                                                        ny3 ny3Var6 = ny3Var4;
                                                                        zt5 zt5Var7 = zt5Var6;
                                                                        ce1 ce1VarY = rw.Y(279712456, new xq(a08Var4, k76Var7, nn7Var2, aj0Var5, ny3Var6, zt5Var7, z46Var2, ny3Var5, th6Var4, str4, bqVar3), b33Var5);
                                                                        CopyOnWriteArraySet copyOnWriteArraySet3 = zt5.h;
                                                                        y06.r(zt5Var7, z28, f13Var6, ce1VarY, b33Var5, 3456);
                                                                        b33Var5.q(true);
                                                                    } else {
                                                                        b33Var5.V();
                                                                    }
                                                                    return dj9.a;
                                                                }
                                                            }, b33Var4), b33Var4, 48);
                                                            u06.w(b33Var4, true, true, true);
                                                            rb2 rb2Var4 = w43.a;
                                                            final zt5 zt5Var7 = zt5Var6;
                                                            st3.d(rb2Var4.a(z23 ? q64Var : null), rw.Y(-1477291737, new nq((Object) th6Var4, (Object) bqVar3, (Object) ej6Var6, (Object) j38Var2, (Object) zt5Var6, (byte) 0), b33Var4), b33Var4, 48);
                                                            if (z24 || (!z25 && d72.a(((d72) pj8Var7.getValue()).X, 0.5f) <= 0)) {
                                                                ej6Var5 = ej6Var6;
                                                                r4 = 0;
                                                                b33Var4.b0(1334746843);
                                                                b33Var4.q(false);
                                                            } else {
                                                                b33Var4.b0(1334503710);
                                                                zz6 zz6VarA22 = rb2Var4.a(z23 ? q64Var : null);
                                                                final pj8 pj8Var13 = pj8Var7;
                                                                v13 v13Var22 = new v13() { // from class: oq
                                                                    @Override // defpackage.v13
                                                                    public final Object l(Object obj7, Object obj8) {
                                                                        lf1 lf1Var3 = (lf1) obj7;
                                                                        int iIntValue3 = ((Integer) obj8).intValue();
                                                                        b33 b33Var5 = (b33) lf1Var3;
                                                                        if (b33Var5.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                            boolean zBooleanValue2 = ((Boolean) pj8Var12.getValue()).booleanValue();
                                                                            CopyOnWriteArraySet copyOnWriteArraySet3 = zt5.h;
                                                                            eh9.e(zt5Var7, z26, zBooleanValue2, f17, pj8Var13, ej6Var6, pt5Var5, pj8Var11, lx8Var2, f18, b33Var5, 14155776);
                                                                        } else {
                                                                            b33Var5.V();
                                                                        }
                                                                        return dj9.a;
                                                                    }
                                                                };
                                                                zt5Var7 = zt5Var7;
                                                                ej6Var5 = ej6Var6;
                                                                st3.d(zz6VarA22, rw.Y(102601602, v13Var22, b33Var4), b33Var4, 48);
                                                                r4 = 0;
                                                                b33Var4.q(false);
                                                            }
                                                            b33Var4.q(true);
                                                            if (z22) {
                                                                b33Var4.b0(582147107);
                                                                zi6.a(ej6Var5, th6Var4.c(), b33Var4, 6);
                                                            } else {
                                                                b33Var4.b0(866723809);
                                                            }
                                                            b33Var4.q(r4);
                                                            Object obj7 = (sp5) b14.b.getValue();
                                                            if (obj7 == null) {
                                                                b33Var4.b0(866851559);
                                                                b33Var4.q(r4);
                                                                th6Var3 = th6Var4;
                                                                obj5 = obj6;
                                                                z46Var = z46Var2;
                                                                bqVar2 = bqVar3;
                                                            } else {
                                                                b33Var4.b0(866851560);
                                                                ce1 ce1Var = b14.a;
                                                                if (ce1Var == null) {
                                                                    b33Var4.b0(1305011285);
                                                                    b33Var4.q(r4);
                                                                    th6Var3 = th6Var4;
                                                                    obj5 = obj6;
                                                                    z46Var = z46Var2;
                                                                    bqVar2 = bqVar3;
                                                                } else {
                                                                    b33Var4.b0(1981759788);
                                                                    th6Var3 = th6Var4;
                                                                    z46Var = z46Var2;
                                                                    bqVar2 = bqVar3;
                                                                    Object objB = eh9.b(ny3Var5, bqVar2, th6Var3, zt5Var7, z46Var, zt5Var7.c(), null, null, 192);
                                                                    Object objP37 = b33Var4.P();
                                                                    obj5 = obj6;
                                                                    if (objP37 == obj5) {
                                                                        objP37 = new w6((byte) 18);
                                                                        b33Var4.k0(objP37);
                                                                    }
                                                                    ce1Var.m(obj7, objB, (f13) objP37, b33Var4, 448);
                                                                    b33Var4.q(r4);
                                                                }
                                                                b33Var4.q(r4);
                                                            }
                                                            s55.q(z22 ? 80.0f : 16.0f, b33Var4, r4);
                                                            Object objP38 = b33Var4.P();
                                                            if (objP38 == obj5) {
                                                                objP38 = new gq(ej6Var5, (byte) 2);
                                                                b33Var4.k0(objP38);
                                                            }
                                                            f13 f13Var7 = (f13) objP38;
                                                            boolean zI10 = b33Var4.i(zt5Var7);
                                                            Object objP39 = b33Var4.P();
                                                            if (zI10 || objP39 == obj5) {
                                                                objP39 = new y(ej6Var5, zt5Var7, (byte) 23);
                                                                b33Var4.k0(objP39);
                                                            }
                                                            bi1.c(f13Var7, (h13) objP39, b33Var4, 6);
                                                            f72.v(eh9.b(ny3Var5, bqVar2, th6Var3, zt5Var7, z46Var, zt5Var7.c(), null, null, 192), b33Var4, 8);
                                                            rf8.a.c(null, null, b33Var4, 384, 3);
                                                            return dj9Var;
                                                        }
                                                    };
                                                    b33Var = b33Var;
                                                    st3.d(zz6VarA2, rw.Y(1015129569, v13Var2, b33Var), b33Var, 56);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            z3 = true;
            boolean z1522 = k76Var5.n;
            boolean z1622 = z3;
            if (p81Var3 == null) {
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fr(bqVar, th6Var, f13Var, i2, (byte) 0);
        }
    }

    public static ll5 a0(ll5 ll5Var, aq5 aq5Var, xi7 xi7Var, boolean z, String str, zi7 zi7Var, f13 f13Var, f13 f13Var2, int i2) {
        ll5 ll5VarC;
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        String str2 = (i2 & 8) != 0 ? null : str;
        zi7 zi7Var2 = (i2 & 16) != 0 ? null : zi7Var;
        f13 f13Var3 = (i2 & 64) != 0 ? null : f13Var;
        if (xi7Var != null) {
            ll5VarC = new sa1(f13Var2, f13Var3, xi7Var, aq5Var, zi7Var2, str2, false, z2);
        } else if (xi7Var == null) {
            ll5VarC = new sa1(f13Var2, f13Var3, null, aq5Var, zi7Var2, str2, false, z2);
        } else {
            il5 il5Var = il5.b;
            ll5VarC = aq5Var != null ? bp3.a(il5Var, aq5Var, xi7Var).c(new sa1(f13Var2, f13Var3, null, aq5Var, zi7Var2, str2, false, z2)) : bi1.n(il5Var, new s21(xi7Var, z2, str2, zi7Var2, f13Var2, f13Var3));
        }
        return ll5Var.c(ll5VarC);
    }

    public static wp7 b(ny3 ny3Var, bq bqVar, th6 th6Var, zt5 zt5Var, x46 x46Var, zf2 zf2Var, Map map, ny3 ny3Var2, int i2) {
        return new wp7(bqVar, th6Var, (i2 & 128) != 0 ? ny3Var : ny3Var2, (i2 & 64) != 0 ? he2.X : map, new l0(1, zt5Var, zt5.class, "open", "open(Lcom/auvalys/music/ui/nav/Route;)V", 0, (byte) 8), new yq(zt5Var, (byte) 1), zf2Var, x46Var);
    }

    public static ll5 b0(ll5 ll5Var, f13 f13Var, f13 f13Var2) {
        return ll5Var.c(new sa1(f13Var2, f13Var, null, null, null, null, true, true));
    }

    public static final void c(final Activity activity, lf1 lf1Var, final int i2) {
        zb7 zb7VarU;
        v13 v13Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1954428360);
        int i3 = (b33Var.i(activity) ? 4 : 2) | i2;
        final byte b2 = 0;
        final byte b3 = 1;
        if (!b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var.V();
        } else {
            if (Build.VERSION.SDK_INT >= 33 || activity == null) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    v13Var = new v13(activity, i2, b2) { // from class: pq
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ Activity Y;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b4 = this.X;
                            dj9 dj9Var = dj9.a;
                            Activity activity2 = this.Y;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    eh9.c(activity2, lf1Var2, o42.t0(1));
                                    break;
                                default:
                                    eh9.c(activity2, lf1Var2, o42.t0(1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            Context applicationContext = ((Context) b33Var.k(ch.b)).getApplicationContext();
            applicationContext.getClass();
            bq bqVar = ((AuvalysApp) applicationContext).X;
            if (bqVar == null) {
                tt3.N0("graph");
                throw null;
            }
            pj8 pj8VarV1 = bqVar.e.v1(jj1.c, b33Var, 0);
            boolean zG = b33Var.g((String) pj8VarV1.getValue());
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                Q(activity, rp8.e0((String) pj8VarV1.getValue()) ? null : Locale.forLanguageTag((String) pj8VarV1.getValue()));
                objP = (String) pj8VarV1.getValue();
                b33Var.k0(objP);
            }
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            v13Var = new v13(activity, i2, b3) { // from class: pq
                public final /* synthetic */ byte X;
                public final /* synthetic */ Activity Y;

                {
                    this.X = b3;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b4 = this.X;
                    dj9 dj9Var = dj9.a;
                    Activity activity2 = this.Y;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            eh9.c(activity2, lf1Var2, o42.t0(1));
                            break;
                        default:
                            eh9.c(activity2, lf1Var2, o42.t0(1));
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static dd1 c0(h13... h13VarArr) {
        if (h13VarArr.length > 0) {
            return new dd1(h13VarArr, (byte) 0);
        }
        qi0.n("Failed requirement.");
        return null;
    }

    public static lc0 d(lj3 lj3Var, int i2) {
        lc0 lc0Var = new lc0(lj3Var, (((ti) lj3Var).a.getHeight() & 4294967295L) | (((ti) lj3Var).a.getWidth() << 32));
        lc0Var.l0 = i2;
        return lc0Var;
    }

    public static int d0(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(final zt5 zt5Var, final boolean z, final boolean z2, final float f2, final pj8 pj8Var, ej6 ej6Var, final pt5 pt5Var, final pj8 pj8Var2, final lx8 lx8Var, final float f3, lf1 lf1Var, final int i2) {
        final ej6 ej6Var2;
        b33 b33Var;
        il5 il5Var;
        float f4;
        zh0 zh0Var;
        int i3;
        byte b2;
        boolean z3;
        long j2;
        ll5 ll5VarG;
        boolean z4;
        float f5 = f2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1825659334);
        pe0 pe0Var = pe0.a;
        int i4 = (b33Var2.g(lx8Var) ? 536870912 : 268435456) | i2 | (b33Var2.g(pe0Var) ? 4 : 2) | (b33Var2.g(zt5Var) ? 32 : 16) | (b33Var2.h(z) ? 256 : 128) | (b33Var2.h(z2) ? 2048 : 1024) | (b33Var2.d(f5) ? 16384 : 8192) | (b33Var2.g(pj8Var) ? 131072 : 65536) | (b33Var2.g(pj8Var2) ? 67108864 : 33554432);
        char c2 = b33Var2.d(f3) ? (char) 4 : (char) 2;
        if (b33Var2.S(i4 & 1, ((i4 & 306783379) == 306783378 && (c2 & 3) == 2) ? false : true)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            nb0 nb0Var = t.q0;
            il5 il5Var2 = il5.b;
            ll5 ll5VarF = l68.f(pe0Var.a(il5Var2, nb0Var), 1.0f);
            boolean z5 = ((c2 & 14) == 4) | ((57344 & i4) == 16384) | ((i4 & 458752) == 131072);
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (z5 || objP == zh0Var2) {
                il5Var = il5Var2;
                f4 = 1.0f;
                mp6 mp6Var = new mp6(f3, f5, pj8Var, ej6Var, (byte) 3);
                f5 = f5;
                b33Var2.k0(mp6Var);
                objP = mp6Var;
            } else {
                il5Var = il5Var2;
                f4 = 1.0f;
            }
            ll5 ll5VarC = yd5.C(ll5VarF, (h13) objP);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarC);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z6 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z6) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            ll5 ll5VarH = l68.h(l68.f(il5Var, f4), f5);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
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
            if (z) {
                b33Var2.b0(2092346521);
                boolean z7 = pt5Var.a() && ((Boolean) pt5Var.d.getValue()).booleanValue();
                Object objP2 = b33Var2.P();
                if (objP2 == zh0Var2) {
                    z4 = true;
                    objP2 = new rq(pt5Var, 1 == true ? 1 : 0);
                    b33Var2.k0(objP2);
                } else {
                    z4 = true;
                }
                f13 f13Var = (f13) objP2;
                CopyOnWriteArraySet copyOnWriteArraySet = zt5.h;
                zh0Var = zh0Var2;
                i3 = 14;
                z3 = z4;
                ot5.c(zt5Var, z2, pj8Var2, z7, f13Var, lx8Var, null, b33Var2, ((i4 >> 3) & 14) | ((i4 >> 6) & 112) | ((i4 >> 18) & 896) | ((i4 >> 12) & 458752));
                b33Var = b33Var2;
                b33Var.q(false);
                b2 = 0;
                j2 = -72057594037927936L;
            } else {
                zh0Var = zh0Var2;
                b33Var = b33Var2;
                i3 = 14;
                b2 = 0;
                z3 = true;
                j2 = -72057594037927936L;
                b33Var.b0(2092498328);
                if (k76Var.o) {
                    b33Var.b0(67500969);
                    de0.a(bi1.h(l68.c, -72057594037927936L, oz.z), b33Var, 6);
                } else {
                    b33Var.b0(2092579052);
                }
                b33Var.q(false);
                CopyOnWriteArraySet copyOnWriteArraySet2 = zt5.h;
                ot5.a(zt5Var, z2, lx8Var, null, b33Var, ((i4 >> 3) & 14) | ((i4 >> 6) & 112) | ((i4 >> 21) & 896));
                b33Var.q(false);
            }
            b33Var.q(z3);
            ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
            WeakHashMap weakHashMap = f0a.v;
            ll5 ll5VarS0 = dt1.s0(ll5VarF2, lp8.c(b33Var).e);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                ej6Var2 = ej6Var;
                objP3 = new ar(ej6Var2, b2);
                b33Var.k0(objP3);
            } else {
                ej6Var2 = ej6Var;
            }
            ll5 ll5VarC2 = yd5.C(ll5VarS0, (h13) objP3);
            if (z) {
                ll5VarG = il5Var;
            } else {
                long j3 = k76Var.o ? j2 : k76Var.a;
                ll5VarG = bi1.g(il5Var, n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(p81.c(j3, 0.0f))), new g76(Float.valueOf(0.28f), new p81(p81.c(j3, 0.94f))), new g76(Float.valueOf(0.5f), new p81(j3)), new g76(Float.valueOf(1.0f), new p81(j3))}, 0.0f, 0.0f, i3));
            }
            de0.a(ll5VarC2.c(ll5VarG), b33Var, b2);
            b33Var.q(true);
        } else {
            ej6Var2 = ej6Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(z, z2, f2, pj8Var, ej6Var2, pt5Var, pj8Var2, lx8Var, f3, i2) { // from class: br
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ float h0;
                public final /* synthetic */ pj8 i0;
                public final /* synthetic */ ej6 j0;
                public final /* synthetic */ pt5 k0;
                public final /* synthetic */ pj8 l0;
                public final /* synthetic */ lx8 m0;
                public final /* synthetic */ float n0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(14155777);
                    eh9.e(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static double e0(double d2, double d3) {
        if (d2 < 0.0d || d2 > 100.0d) {
            return -1.0d;
        }
        double dJ0 = rw.j0(d2);
        double d4 = ((dJ0 + 5.0d) / d3) - 5.0d;
        if (d4 < 0.0d || d4 > 100.0d) {
            return -1.0d;
        }
        double dV0 = v0(dJ0, d4);
        double dAbs = Math.abs(dV0 - d3);
        if (dV0 < d3 && dAbs > 0.04d) {
            return -1.0d;
        }
        double dL = ((rw.L(d4 / 100.0d) * 116.0d) - 16.0d) - 0.4d;
        if (dL < 0.0d || dL > 100.0d) {
            return -1.0d;
        }
        return dL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    public static final void f(List list, lf1 lf1Var, int i2) {
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2040015832);
        int i3 = (b33Var.g(list) ? 4 : 2) | i2;
        boolean z = 0;
        boolean z2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(bi1.h(rr5.B(l68.f(il5Var, 1.0f), hk7.b(18.0f)), ((k76) b33Var.k(i89.a)).b, oz.z), 16.0f, 12.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            b33Var.b0(1002709899);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ll5 ll5VarH0 = rr5.h0(il5Var, 0.0f, 4.0f, z2);
                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, z);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode2));
                nl8.y(b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB2);
                rb2 rb2Var = i89.b;
                b89 b89Var = ((dh9) b33Var.k(rb2Var)).d;
                rb2 rb2Var2 = i89.a;
                b33 b33Var2 = b33Var;
                boolean z4 = z2;
                il5 il5Var2 = il5Var;
                z69.b("•", null, ((k76) b33Var.k(rb2Var2)).h, 0L, ax2.l0, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, 1572870, 0, 131002);
                d6.j(b33Var2, l68.o(il5Var2, 10.0f));
                z69.b(str, null, ((k76) b33Var2.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).d, b33Var2, 0, 0, 131066);
                b33Var = b33Var2;
                b33Var.q(z4);
                il5Var = il5Var2;
                z2 = z4;
                ne1Var2 = ne1Var2;
                ne1Var3 = ne1Var3;
                ne1Var4 = ne1Var4;
                do3Var = do3Var;
                ne1Var = ne1Var;
                z = 0;
            }
            b33Var.q(z);
            b33Var.q(z2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new p93(list, i2, (byte) 5);
        }
    }

    public static final Activity f0(Context context) {
        context.getClass();
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final f13 f13Var, ll5 ll5Var, boolean z, final p08 p08Var, yg0 yg0Var, dh0 dh0Var, rd0 rd0Var, x46 x46Var, x13 x13Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        boolean z2;
        dh0 dh0Var2;
        int i5;
        rd0 rd0Var2;
        int i6;
        int i7;
        boolean z3;
        dh0 dh0Var3;
        rd0 rd0Var3;
        x46 x46Var2;
        zb7 zb7VarU;
        int i8;
        x46 x46Var3;
        float f2;
        rd0 rd0Var4;
        x46 x46Var4;
        aq5 aq5Var;
        final boolean z4;
        dh0 dh0Var4;
        ro roVar;
        final aq5 aq5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1310015664);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.i(f13Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 != 0) {
            i4 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                z2 = z;
                i4 |= b33Var.h(z2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i4 |= b33Var.g(p08Var) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                i4 |= b33Var.g(yg0Var) ? 16384 : 8192;
            }
            if ((196608 & i2) != 0) {
                if ((i3 & 32) == 0) {
                    dh0Var2 = dh0Var;
                    int i10 = b33Var.g(dh0Var2) ? 131072 : 65536;
                    i4 |= i10;
                } else {
                    dh0Var2 = dh0Var;
                }
                i4 |= i10;
            } else {
                dh0Var2 = dh0Var;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                if ((1572864 & i2) == 0) {
                    rd0Var2 = rd0Var;
                    i4 |= b33Var.g(rd0Var2) ? 1048576 : 524288;
                }
                i6 = i3 & 128;
                if (i6 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    i4 |= b33Var.g(x46Var) ? 8388608 : 4194304;
                }
                if ((i3 & 256) != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    i4 |= b33Var.g(null) ? 67108864 : 33554432;
                }
                if ((i2 & 805306368) == 0) {
                    i4 |= b33Var.i(x13Var) ? 536870912 : 268435456;
                }
                boolean z5 = true;
                i7 = i4;
                if (b33Var.S(i7 & 1, (i4 & 306783379) != 306783378)) {
                    b33Var.X();
                    if ((i2 & 1) == 0 || b33Var.B()) {
                        if (i9 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 32) != 0) {
                            z46 z46Var = zg0.a;
                            i8 = i7 & (-458753);
                            dh0Var2 = new dh0();
                        } else {
                            i8 = i7;
                        }
                        if (i5 != 0) {
                            rd0Var2 = null;
                        }
                        x46Var3 = i6 != 0 ? zg0.a : x46Var;
                        i7 = i8;
                    } else {
                        b33Var.V();
                        if ((i3 & 32) != 0) {
                            i7 &= -458753;
                        }
                        x46Var3 = x46Var;
                    }
                    b33Var.r();
                    b33Var.b0(1691726283);
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    if (objP == zh0Var) {
                        objP = fo0.h(b33Var);
                    }
                    aq5 aq5Var3 = (aq5) objP;
                    b33Var.q(false);
                    final long j2 = z2 ? yg0Var.a : yg0Var.c;
                    long j3 = z2 ? yg0Var.b : yg0Var.d;
                    if (dh0Var2 == null) {
                        b33Var.b0(1691909926);
                        b33Var.q(false);
                        x46Var4 = x46Var3;
                        aq5Var = aq5Var3;
                        z4 = z2;
                        dh0Var4 = dh0Var2;
                        rd0Var4 = rd0Var2;
                        f2 = 0.0f;
                        roVar = null;
                    } else {
                        b33Var.b0(-499611589);
                        f2 = 0.0f;
                        int i11 = ((i7 >> 9) & 896) | ((i7 >> 6) & 14);
                        Object objP2 = b33Var.P();
                        if (objP2 == zh0Var) {
                            objP2 = new r98();
                            b33Var.k0(objP2);
                        }
                        r98 r98Var = (r98) objP2;
                        boolean zG = b33Var.g(aq5Var3);
                        Object objP3 = b33Var.P();
                        if (zG || objP3 == zh0Var) {
                            rd0Var4 = rd0Var2;
                            objP3 = new bh0(aq5Var3, r98Var, null, (byte) 0);
                            b33Var.k0(objP3);
                        } else {
                            rd0Var4 = rd0Var2;
                        }
                        mj7.W(b33Var, (v13) objP3, aq5Var3);
                        ws3 ws3Var = (ws3) i81.S0(r98Var);
                        float f3 = (z2 && !(ws3Var instanceof gv6) && (ws3Var instanceof ff3)) ? 1.0f : 0.0f;
                        Object objP4 = b33Var.P();
                        if (objP4 == zh0Var) {
                            aq5Var = aq5Var3;
                            x46Var4 = x46Var3;
                            objP4 = new um(new d72(f3), mj7.p, (Object) null, 12);
                            b33Var.k0(objP4);
                        } else {
                            x46Var4 = x46Var3;
                            aq5Var = aq5Var3;
                        }
                        um umVar = (um) objP4;
                        d72 d72Var = new d72(f3);
                        boolean zI = b33Var.i(umVar) | b33Var.d(f3) | ((((i11 & 14) ^ 6) > 4 && b33Var.h(z2)) || (i11 & 6) == 4);
                        if ((((i11 & 896) ^ 384) <= 256 || !b33Var.g(dh0Var2)) && (i11 & 384) != 256) {
                            z5 = false;
                        }
                        boolean zI2 = zI | z5 | b33Var.i(ws3Var);
                        Object objP5 = b33Var.P();
                        if (zI2 || objP5 == zh0Var) {
                            boolean z6 = z2;
                            dh0 dh0Var5 = dh0Var2;
                            objP5 = new ch0(umVar, f3, z6, dh0Var5, ws3Var, null, (byte) 0);
                            z4 = z6;
                            dh0Var4 = dh0Var5;
                            b33Var.k0(objP5);
                        } else {
                            z4 = z2;
                            dh0Var4 = dh0Var2;
                        }
                        mj7.W(b33Var, (v13) objP5, d72Var);
                        roVar = umVar.d;
                        b33Var.q(false);
                    }
                    final float f4 = roVar != null ? ((d72) roVar.Y.getValue()).X : f2;
                    Object objP6 = b33Var.P();
                    if (objP6 == zh0Var) {
                        objP6 = new qg0((byte) 13);
                        b33Var.k0(objP6);
                    }
                    final ll5 ll5VarB = nw7.b(ll5Var, false, (h13) objP6);
                    x46 x46Var5 = x46Var4;
                    final ce1 ce1VarY = rw.Y(-535639973, new kh(j3, x46Var5, x13Var), b33Var);
                    rb2 rb2Var = ht8.a;
                    if (aq5Var == null) {
                        b33Var.b0(-1701074900);
                        Object objP7 = b33Var.P();
                        if (objP7 == zh0Var) {
                            objP7 = fo0.h(b33Var);
                        }
                        b33Var.q(false);
                        aq5Var2 = (aq5) objP7;
                    } else {
                        b33Var.b0(2023335947);
                        b33Var.q(false);
                        aq5Var2 = aq5Var;
                    }
                    rb2 rb2Var2 = ht8.a;
                    final float f5 = ((d72) b33Var.k(rb2Var2)).X + f2 + f2;
                    final rd0 rd0Var5 = rd0Var4;
                    st3.e(new zz6[]{yi1.a.a(new p81(j3)), rb2Var2.a(new d72(f5))}, rw.Y(849208527, new v13() { // from class: gt8
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            lf1 lf1Var2 = (lf1) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            b33 b33Var2 = (b33) lf1Var2;
                            if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                we3 we3Var = zs3.a;
                                ll5 ll5VarC = ll5VarB.c(ok5.b);
                                rb2 rb2Var3 = li7.a;
                                ((yi7) b33Var2.k(rb2Var3)).getClass();
                                ll5 ll5VarC2 = ll5VarC.c(il5.b);
                                long jC = ht8.c(j2, f5, b33Var2);
                                float fD0 = ((r02) b33Var2.k(jg1.i)).D0(f4);
                                p08 p08Var2 = p08Var;
                                ll5 ll5VarB2 = ht8.b(ll5VarC2, p08Var2, jC, rd0Var5, fD0);
                                ((yi7) b33Var2.k(rb2Var3)).getClass();
                                ll5 ll5VarB3 = l80.B(eh9.Y(ll5VarB2, aq5Var2, li7.a(false, 0.0f, 0L, p08Var2, 215), z4, null, null, f13Var, 24));
                                b85 b85VarC = de0.c(t.j0, true);
                                int iHashCode = Long.hashCode(b33Var2.U);
                                sb6 sb6VarM = b33Var2.m();
                                ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarB3);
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
                                nl8.B(b33Var2, t.M0, ll5VarB4);
                                um2.p(0, ce1VarY, b33Var2, true);
                            } else {
                                b33Var2.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var), b33Var, 56);
                    dh0Var3 = dh0Var4;
                    x46Var2 = x46Var5;
                    rd0Var3 = rd0Var5;
                    z3 = z4;
                } else {
                    b33Var.V();
                    z3 = z2;
                    dh0Var3 = dh0Var2;
                    rd0Var3 = rd0Var2;
                    x46Var2 = x46Var;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new ho(f13Var, ll5Var, z3, p08Var, yg0Var, dh0Var3, rd0Var3, x46Var2, x13Var, i2, i3);
                    return;
                }
                return;
            }
            i4 |= 1572864;
            rd0Var2 = rd0Var;
            i6 = i3 & 128;
            if (i6 != 0) {
            }
            if ((i3 & 256) != 0) {
            }
            if ((i2 & 805306368) == 0) {
            }
            boolean z52 = true;
            i7 = i4;
            if (b33Var.S(i7 & 1, (i4 & 306783379) != 306783378)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        z2 = z;
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if ((196608 & i2) != 0) {
        }
        i5 = i3 & 64;
        if (i5 != 0) {
        }
        rd0Var2 = rd0Var;
        i6 = i3 & 128;
        if (i6 != 0) {
        }
        if ((i3 & 256) != 0) {
        }
        if ((i2 & 805306368) == 0) {
        }
        boolean z522 = true;
        i7 = i4;
        if (b33Var.S(i7 & 1, (i4 & 306783379) != 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final js2 g0(c28 c28Var, zl1 zl1Var, int i2, xf0 xf0Var) {
        return ((i2 == 0 || i2 == -3) && xf0Var == xf0.X) ? c28Var : new xv0(i2, xf0Var, zl1Var, c28Var);
    }

    public static final void h(ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1917612729);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            ll5 ll5VarF0 = rr5.f0(bi1.h(rr5.B(l68.f(il5.b, 1.0f), hk7.b(16.0f)), ((k76) b33Var.k(i89.a)).b, oz.z), 16.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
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
            ce1Var.d(ma1.b, b33Var, 54);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xh2(ce1Var, i2, (byte) 11);
        }
    }

    public static final hl3 h0() {
        hl3 hl3Var = u;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.AspectRatio", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(18.0f, 12.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(2.0f);
        w86VarD.g(-2.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(3.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-3.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        um2.x(w86VarD, 7.0f, 9.0f, 2.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.h(6.0f, 7.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(3.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.h(7.0f, 9.0f);
        w86VarD.c();
        w86VarD.j(21.0f, 3.0f);
        w86VarD.h(3.0f, 3.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.n(14.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.g(18.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.h(23.0f, 5.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        u06.y(w86VarD, 20.0f, 19.01f, 4.0f, 19.01f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.h(3.0f, 5.99f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(16.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(12.02f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        u = hl3VarD;
        return hl3VarD;
    }

    public static final void i(fu8 fu8Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(983479162);
        int i3 = i2 | (b33Var.i(fu8Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            hl3 hl3Var = ru8.a;
            rb2 rb2Var = i89.a;
            long j2 = ((k76) b33Var.k(rb2Var)).h;
            il5 il5Var = il5.b;
            fi3.a(hl3Var, null, l68.m(rr5.j0(il5Var, 0.0f, 4.0f, 0.0f, 12.0f, 5), 44.0f), j2, b33Var, 432, 0);
            String strJ = un9.j(R.string.sync_confirm_title, new Object[]{fu8Var.d}, b33Var);
            rb2 rb2Var2 = i89.b;
            z69.b(strJ, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).b, b33Var, 0, 0, 131066);
            d6.j(b33Var, l68.h(il5Var, 8.0f));
            z69.b(un9.j(R.string.sync_confirm_hosts, new Object[]{i81.Q0(fu8Var.a, ", ", null, null, null, 62)}, b33Var), null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).d, b33Var, 0, 0, 131066);
            z69.b(wl1.k(8.0f, R.string.sync_confirm_text, b33Var, b33Var, il5Var), null, ((k76) b33Var.k(rb2Var)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).d, b33Var, 0, 0, 131066);
            b33Var = b33Var;
            d6.j(b33Var, l68.h(il5Var, 18.0f));
            el7 el7VarA = cl7.a(new ys(10.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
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
            nc1.f(un9.i(R.string.sync_start, b33Var), null, false, f13Var, b33Var, (i3 << 6) & 7168, 6);
            nc1.f(un9.i(R.string.sync_cancel, b33Var), null, false, f13Var2, b33Var, ((i3 << 3) & 7168) | 384, 2);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 6, i2, fu8Var, f13Var, f13Var2);
        }
    }

    public static final hl3 i0() {
        hl3 hl3Var = v;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(9.0f, 16.17f, 5.53f, 12.7f);
        w86VarG.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarG.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarG.i(4.18f, 4.18f);
        w86VarG.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarG.h(20.29f, 7.71f);
        w86VarG.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarG.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarG.h(9.0f, 16.17f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        v = hl3VarD;
        return hl3VarD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final void j(List list, boolean z, boolean z2, ll5 ll5Var, lf1 lf1Var, int i2) {
        ll5 ll5Var2;
        boolean z3;
        ?? r17;
        Double dValueOf;
        double dMax;
        list.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1397790451);
        int i3 = i2 | (b33Var.g(list) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.h(z2) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z4 = (i3 & 14) == 4;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z4 || objP == zh0Var) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    yb0 yb0VarB0 = s38.B0((rg2) it.next());
                    if (yb0VarB0 != null) {
                        arrayList.add(yb0VarB0);
                    }
                }
                double[] dArr = new double[200];
                int i4 = 0;
                for (int i5 = 200; i4 < i5; i5 = 200) {
                    double dPow = Math.pow(1000.0d, i4 / 199.0d) * 20.0d;
                    int size = arrayList.size();
                    int i6 = 0;
                    double dA = 0.0d;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        dA = ((yb0) obj).a(dPow) + dA;
                    }
                    if (Math.abs(dA) > Double.MAX_VALUE) {
                        dA = 0.0d;
                    }
                    dArr[i4] = dA;
                    i4++;
                }
                z3 = true;
                r17 = 0;
                b33Var.k0(dArr);
                objP = dArr;
            } else {
                z3 = true;
                r17 = 0;
            }
            final double[] dArr2 = (double[]) objP;
            boolean zG = ((i3 & 112) == 32 ? z3 : r17) | b33Var.g(dArr2);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                dArr2.getClass();
                if (z) {
                    dMax = 12.5d;
                } else {
                    if (dArr2.length == 0) {
                        dValueOf = null;
                    } else {
                        double dAbs = Math.abs(dArr2[r17]);
                        int length = dArr2.length - 1;
                        if (z3 <= length) {
                            int i7 = 1;
                            while (true) {
                                dAbs = Math.max(dAbs, Math.abs(dArr2[i7]));
                                if (i7 == length) {
                                    break;
                                } else {
                                    i7++;
                                }
                            }
                        }
                        dValueOf = Double.valueOf(dAbs);
                    }
                    dMax = Math.max(2.5d, Math.ceil(((dValueOf != null ? dValueOf.doubleValue() : 0.0d) + 1.0d) / 2.5d) * 2.5d);
                }
                objP2 = Double.valueOf(dMax);
                b33Var.k0(objP2);
            }
            final double dDoubleValue = ((Number) objP2).doubleValue();
            k76 k76Var = (k76) b33Var.k(i89.a);
            long j2 = z2 ? k76Var.h : k76Var.e;
            final long jC = p81.c(k76Var.e, 0.19f);
            final long jC2 = p81.c(k76Var.e, 0.08f);
            final b89 b89Var = new b89(p81.c(k76Var.f, 0.7f), hk8.h(11), null, null, 0L, null, 0, 0L, null, 16777212);
            int i8 = r17;
            final l79 l79VarH = qp8.h(i8, i8, 1, b33Var);
            final Locale locale = ((Configuration) b33Var.k(ch.a)).getLocales().get(i8);
            ll5Var2 = ll5Var;
            ll5 ll5VarC = rr5.C(ll5Var2.c(l68.c));
            boolean zC = b33Var.c(dDoubleValue) | b33Var.f(jC) | b33Var.g(locale) | b33Var.g(l79VarH) | b33Var.g(b89Var) | b33Var.i(dArr2) | b33Var.f(jC2) | b33Var.f(j2);
            Object objP3 = b33Var.P();
            if (zC || objP3 == zh0Var) {
                final long j3 = j2;
                objP3 = new h13() { // from class: zg2
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        long j4;
                        l79 l79Var;
                        b89 b89Var2;
                        char c2;
                        n92 n92Var = (n92) obj2;
                        n92Var.getClass();
                        float fD0 = n92Var.D0(14.5f);
                        float fD02 = n92Var.D0(2.9f);
                        char c3 = ' ';
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32)) - n92Var.D0(2.8f);
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - n92Var.D0(8.4f);
                        float f2 = fIntBitsToFloat - fD0;
                        float f3 = fIntBitsToFloat2 - fD02;
                        double dLog10 = Math.log10(1000.0d);
                        double d2 = dDoubleValue;
                        double d3 = -d2;
                        while (true) {
                            double d4 = 1.0E-6d + d2;
                            j4 = jC;
                            l79Var = l79VarH;
                            b89Var2 = b89Var;
                            c2 = c3;
                            if (d3 > d4) {
                                break;
                            }
                            float f4 = f3 / 2.0f;
                            float f5 = fD0;
                            float fA = v62.A((fD02 + f4) - ((float) (f4 * (d3 / d2))), fD02, fIntBitsToFloat2);
                            float f6 = fIntBitsToFloat;
                            float f7 = fIntBitsToFloat2;
                            float f8 = f2;
                            n92Var = n92Var;
                            double d5 = d2;
                            n92.b1(n92Var, j4, (Float.floatToRawIntBits(fA) & 4294967295L) | (Float.floatToRawIntBits(f5) << c2), (Float.floatToRawIntBits(fA) & 4294967295L) | (Float.floatToRawIntBits(f6) << c2), 1.0f, 0, null, 496);
                            double dRint = Math.rint(d3 * 10.0d) / 10.0d;
                            c79 c79VarA = l79.a(l79Var, dRint % 1.0d == 0.0d ? String.valueOf((int) dRint) : String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dRint)}, 1)), b89Var2, 0L, 1020);
                            float fD03 = f5 - n92Var.D0(1.8f);
                            long j5 = c79VarA.c;
                            aq8.d(n92Var, c79VarA, 0L, (Float.floatToRawIntBits(fA - (((int) (j5 & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fD03 - ((int) (j5 >> c2))) << c2), 250);
                            d3 += 2.5d;
                            fIntBitsToFloat2 = f7;
                            f2 = f8;
                            fD0 = f5;
                            fIntBitsToFloat = f6;
                            d2 = d5;
                            c3 = c2;
                        }
                        float f9 = fIntBitsToFloat2;
                        double d6 = d2;
                        float f10 = fD0;
                        float f11 = fIntBitsToFloat;
                        float f12 = f2;
                        long j6 = j4;
                        float f13 = 2.0f;
                        for (g76 g76Var : r55.Z(new g76(Double.valueOf(100.0d), "100"), new g76(Double.valueOf(1000.0d), "1k"), new g76(Double.valueOf(10000.0d), "10k"))) {
                            double dDoubleValue2 = ((Number) g76Var.X).doubleValue();
                            String str = (String) g76Var.Y;
                            float fLog10 = f10 + ((float) ((Math.log10(dDoubleValue2 / 20.0d) / dLog10) * f12));
                            n92.b1(n92Var, j6, (Float.floatToRawIntBits(fLog10) << c2) | (Float.floatToRawIntBits(fD02) & 4294967295L), (Float.floatToRawIntBits(fLog10) << c2) | (Float.floatToRawIntBits(f9) & 4294967295L), 1.0f, 0, null, 496);
                            long j7 = j6;
                            c79 c79VarA2 = l79.a(l79Var, str, b89Var2, 0L, 1020);
                            float fD04 = n92Var.D0(1.0f) + f9;
                            aq8.d(n92Var, c79VarA2, 0L, (Float.floatToRawIntBits(fD04) & 4294967295L) | (Float.floatToRawIntBits(fLog10 - (((int) (c79VarA2.c >> c2)) / 2.0f)) << c2), 250);
                            j6 = j7;
                        }
                        sj sjVarA = vj.a();
                        sj sjVarA2 = vj.a();
                        double[] dArr3 = dArr2;
                        int length2 = dArr3.length;
                        int i9 = 0;
                        while (i9 < length2) {
                            float length3 = ((i9 / (dArr3.length - 1)) * f12) + f10;
                            float f14 = f3 / f13;
                            float f15 = fD02;
                            float fA2 = v62.A((fD02 + f14) - ((float) ((dArr3[i9] / d6) * f14)), f15, f9);
                            if (i9 == 0) {
                                sjVarA.h(length3, fA2);
                                sjVarA2.h(length3, f9);
                                sjVarA2.g(length3, fA2);
                            } else {
                                sjVarA.g(length3, fA2);
                                sjVarA2.g(length3, fA2);
                            }
                            i9++;
                            fD02 = f15;
                            f13 = 2.0f;
                        }
                        sjVarA2.g(f11, f9);
                        sjVarA2.d();
                        n92.d1(n92Var, sjVarA2, jC2, 0.0f, null, 60);
                        n92.d1(n92Var, sjVarA, j3, 0.0f, new bq8(n92Var.D0(2.0f), 0.0f, 1, 1, null, 18), 52);
                        return dj9.a;
                    }
                };
                b33Var.k0(objP3);
            }
            l80.a(ll5VarC, (h13) objP3, b33Var, 0);
        } else {
            ll5Var2 = ll5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new g60(list, z, z2, ll5Var2, i2, (byte) 2);
        }
    }

    public static ByteBuffer j0(wx5 wx5Var) {
        ByteBuffer byteBuffer = wx5Var.b;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining() + 9);
        byteBufferAllocate.put((byte) ((wx5Var.a << 3) | 2));
        int iRemaining = byteBuffer.remaining();
        w02.A(iRemaining > 0);
        int i2 = iRemaining;
        int i3 = 0;
        do {
            i3++;
            i2 >>= 7;
        } while (i2 != 0);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i3);
        w02.L(i3 < 8);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (byte) (iRemaining & 127);
            iRemaining >>= 7;
            if (iRemaining != 0) {
                i5 |= 128;
            }
            byteBufferAllocate2.put((byte) i5);
        }
        byteBufferAllocate2.flip();
        byteBufferAllocate.put(byteBufferAllocate2);
        byteBufferAllocate.put(byteBuffer.duplicate());
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(mv8 mv8Var, f13 f13Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        String strH;
        ge2 ge2Var;
        pu8 pu8Var = mv8Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1895895128);
        int i3 = (b33Var.g(mv8Var) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16);
        byte b2 = 9;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            switch (pu8Var.ordinal()) {
                case 0:
                    strH = um2.h(b33Var, 889089282, R.string.sync_fail_connect, b33Var, false);
                    break;
                case 1:
                    strH = um2.h(b33Var, 889091745, R.string.sync_fail_closed, b33Var, false);
                    break;
                case 2:
                    strH = um2.h(b33Var, 889094210, R.string.sync_fail_timeout, b33Var, false);
                    break;
                case 3:
                    strH = um2.h(b33Var, 889096707, R.string.sync_wrong_version, b33Var, false);
                    break;
                case 4:
                    b33Var.b0(1792275735);
                    String str = mv8Var.c;
                    if (str == null) {
                        b33Var.b0(1792290552);
                        b33Var.q(false);
                        strH = null;
                    } else {
                        b33Var.b0(1792290553);
                        strH = un9.j(R.string.sync_fail_pc, new Object[]{str}, b33Var);
                        b33Var.q(false);
                    }
                    if (strH == null) {
                        strH = um2.h(b33Var, 889101509, R.string.sync_fail_pc_unknown, b33Var, false);
                    } else {
                        b33Var.b0(889099339);
                        b33Var.q(false);
                    }
                    b33Var.q(false);
                    break;
                case 5:
                    strH = um2.h(b33Var, 889104197, R.string.sync_fail_unexpected, b33Var, false);
                    break;
                case 6:
                    strH = um2.h(b33Var, 889106720, R.string.sync_fail_phone, b33Var, false);
                    break;
                case 7:
                    strH = um2.h(b33Var, 889109121, R.string.sync_fail_backup, b33Var, false);
                    break;
                case 8:
                    strH = um2.h(b33Var, 889111487, R.string.sync_fail_lost, b33Var, false);
                    break;
                default:
                    throw yf9.c(b33Var, 889088216, false);
            }
            if (pu8Var == pu8.X) {
                b33Var.b0(1792774308);
                List listZ = r55.Z(Integer.valueOf(R.string.sync_check_wifi), Integer.valueOf(R.string.sync_check_window), Integer.valueOf(R.string.sync_check_firewall), Integer.valueOf(R.string.sync_check_vpn));
                ArrayList arrayList = new ArrayList(j81.r0(listZ, 10));
                Iterator it = listZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(un9.i(((Number) it.next()).intValue(), b33Var));
                }
                b33Var.q(false);
                ge2Var = arrayList;
            } else {
                b33Var.b0(1792940871);
                b33Var.q(false);
                ge2Var = ge2.X;
            }
            f13Var2 = f13Var;
            C(un9.i(R.string.sync_failed_title, b33Var), r55.Y(strH), ge2Var, un9.i(R.string.sync_again, b33Var), f13Var2, b33Var, (i3 << 9) & 57344);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8(mv8Var, f13Var2, i2, b2);
        }
    }

    public static final Object k0(CopyOnWriteArrayList copyOnWriteArrayList, int i2, int i3) {
        copyOnWriteArrayList.getClass();
        if (i3 == 0) {
            return null;
        }
        int i4 = i2 % i3;
        if (i4 < 0) {
            i4 += i3;
        }
        try {
            return copyOnWriteArrayList.get(i4);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static final void l(final f13 f13Var, ll5 ll5Var, boolean z, p08 p08Var, yg0 yg0Var, dh0 dh0Var, x46 x46Var, final ce1 ce1Var, lf1 lf1Var, final int i2, final int i3) {
        boolean z2;
        int i4;
        final ll5 ll5Var2;
        final p08 p08Var2;
        final yg0 yg0Var2;
        final dh0 dh0Var2;
        final x46 x46Var2;
        final boolean z3;
        yg0 yg0Var3;
        dh0 dh0Var3;
        boolean z4;
        x46 x46Var3;
        p08 p08Var3;
        int i5;
        ll5 ll5Var3;
        yg0 yg0Var4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-102343472);
        int i6 = i2 | (b33Var.i(f13Var) ? 4 : 2);
        int i7 = i6 | 48;
        int i8 = i3 & 4;
        if (i8 != 0) {
            i4 = i6 | 432;
            z2 = z;
        } else {
            z2 = z;
            i4 = i7 | (b33Var.h(z2) ? 256 : 128);
        }
        int i9 = i4 | 114893824;
        if (b33Var.S(i9 & 1, (306783379 & i9) != 306783378)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                boolean z5 = i8 == 0 ? z2 : true;
                z46 z46Var = zg0.a;
                p08 p08VarB = v08.b(6, b33Var);
                b91 b91Var = ((h75) b33Var.k(j75.b)).a;
                yg0 yg0Var5 = b91Var.X;
                if (yg0Var5 == null) {
                    yg0Var3 = new yg0(f91.c(b91Var, 31), f91.c(b91Var, 14), p81.c(f91.c(b91Var, 17), 0.12f), p81.c(f91.c(b91Var, 17), 0.38f));
                    b91Var.X = yg0Var3;
                } else {
                    yg0Var3 = yg0Var5;
                }
                boolean z6 = z5;
                dh0Var3 = new dh0();
                z4 = z6;
                x46Var3 = zg0.a;
                p08Var3 = p08VarB;
                i5 = i9 & (-523265);
                ll5Var3 = il5.b;
                yg0Var4 = yg0Var3;
            } else {
                b33Var.V();
                p08Var3 = p08Var;
                yg0Var4 = yg0Var;
                dh0Var3 = dh0Var;
                x46Var3 = x46Var;
                z4 = z2;
                i5 = i9 & (-523265);
                ll5Var3 = ll5Var;
            }
            b33Var.r();
            g(f13Var, ll5Var3, z4, p08Var3, yg0Var4, dh0Var3, null, x46Var3, ce1Var, b33Var, i5 & 2147483646, 0);
            ll5Var2 = ll5Var3;
            z3 = z4;
            p08Var2 = p08Var3;
            yg0Var2 = yg0Var4;
            dh0Var2 = dh0Var3;
            x46Var2 = x46Var3;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
            p08Var2 = p08Var;
            yg0Var2 = yg0Var;
            dh0Var2 = dh0Var;
            x46Var2 = x46Var;
            z3 = z2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(ll5Var2, z3, p08Var2, yg0Var2, dh0Var2, x46Var2, ce1Var, i2, i3) { // from class: fh0
                public final /* synthetic */ ll5 Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ p08 h0;
                public final /* synthetic */ yg0 i0;
                public final /* synthetic */ dh0 j0;
                public final /* synthetic */ x46 k0;
                public final /* synthetic */ ce1 l0;
                public final /* synthetic */ short m0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.m0 = i3;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(805306369);
                    eh9.l(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0, this.m0);
                    return dj9.a;
                }
            };
        }
    }

    public static final w31 l0(iu9 iu9Var) {
        w31 w31Var;
        iu9Var.getClass();
        synchronized (t) {
            w31Var = (w31) iu9Var.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (w31Var == null) {
                zl1 zl1Var = de2.X;
                try {
                    px1 px1Var = w32.a;
                    zl1Var = q55.a.j0;
                } catch (IllegalStateException | ow5 unused) {
                }
                w31 w31Var2 = new w31(zl1Var.f0(ur8.a()));
                iu9Var.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", w31Var2);
                w31Var = w31Var2;
            }
        }
        return w31Var;
    }

    public static final void m(nv8 nv8Var, f13 f13Var, lf1 lf1Var, int i2) {
        nv8 nv8Var2;
        f13 f13Var2;
        u55 u55Var;
        int i3;
        boolean z;
        List listA;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1930367442);
        int i4 = i2 | (b33Var.i(nv8Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            p9 p9Var = new p9("application/zip");
            boolean zI = ((i4 & 14) == 4 || b33Var.i(nv8Var)) | b33Var.i(im1Var) | b33Var.i(context);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new zu7((Object) im1Var, (Object) context, (Object) nv8Var, (byte) 9);
                b33Var.k0(objP2);
            }
            u55 u55VarI0 = k75.i0(p9Var, (h13) objP2, b33Var, 0);
            wh5 wh5Var = nv8Var.b;
            int i5 = wh5Var.a;
            int i6 = wh5Var.e;
            int i7 = wh5Var.j;
            int i8 = wh5Var.i;
            int i9 = wh5Var.h;
            int i10 = wh5Var.g;
            int i11 = wh5Var.f;
            int i12 = wh5Var.d;
            int i13 = wh5Var.c;
            int i14 = wh5Var.b;
            if (i5 == 0 && i14 == 0 && i13 == 0 && i12 == 0 && i6 == 0 && i11 == 0 && i10 == 0 && i9 == 0 && i8 == 0 && i7 == 0) {
                b33Var.b0(2036295537);
                b33Var.q(false);
                listA = ge2.X;
                u55Var = u55VarI0;
                z = false;
            } else {
                b33Var.b0(2036373440);
                jk4 jk4VarI = r55.I();
                u55Var = u55VarI0;
                if (i13 > 0) {
                    b33Var.b0(89126647);
                    i3 = i6;
                    jk4VarI.add(un9.h(R.plurals.sync_line_playlists_new, i13, new Object[]{Integer.valueOf(i13)}, b33Var));
                    z = false;
                } else {
                    i3 = i6;
                    z = false;
                    b33Var.b0(-1531945137);
                }
                b33Var.q(z);
                if (i12 > 0) {
                    b33Var.b0(89131348);
                    jk4VarI.add(un9.h(R.plurals.sync_line_playlists_extended, i12, new Object[]{Integer.valueOf(i12), Integer.valueOf(i3)}, b33Var));
                } else {
                    b33Var.b0(-1531771537);
                }
                b33Var.q(z);
                if (i14 > 0) {
                    b33Var.b0(89136675);
                    jk4VarI.add(un9.h(R.plurals.sync_line_liked, i14, new Object[]{Integer.valueOf(i14)}, b33Var));
                } else {
                    b33Var.b0(-1531653489);
                }
                b33Var.q(z);
                if (i11 > 0) {
                    b33Var.b0(89140483);
                    jk4VarI.add(un9.h(R.plurals.sync_line_saved, i11, new Object[]{Integer.valueOf(i11)}, b33Var));
                } else {
                    b33Var.b0(-1531535441);
                }
                b33Var.q(z);
                if (i10 > 0) {
                    b33Var.b0(89144367);
                    jk4VarI.add(un9.h(R.plurals.sync_line_saved_skipped, i10, new Object[]{Integer.valueOf(i10)}, b33Var));
                } else {
                    b33Var.b0(-1531403505);
                }
                b33Var.q(z);
                if (i9 > 0) {
                    b33Var.b0(89148581);
                    jk4VarI.add(un9.h(R.plurals.sync_line_plays, i9, new Object[]{Integer.valueOf(i9)}, b33Var));
                } else {
                    b33Var.b0(-1531282481);
                }
                b33Var.q(z);
                if (i8 > 0) {
                    b33Var.b0(89152556);
                    jk4VarI.add(un9.h(R.plurals.sync_line_searches, i8, new Object[]{Integer.valueOf(i8)}, b33Var));
                } else {
                    b33Var.b0(-1531152529);
                }
                b33Var.q(z);
                if (i5 > 0) {
                    b33Var.b0(89156643);
                    jk4VarI.add(un9.h(R.plurals.sync_line_songs, i5, new Object[]{Integer.valueOf(i5)}, b33Var));
                } else {
                    b33Var.b0(-1531034481);
                }
                b33Var.q(z);
                if (i7 > 0) {
                    b33Var.b0(89160487);
                    jk4VarI.add(un9.h(R.plurals.sync_line_missing, i7, new Object[]{Integer.valueOf(i7)}, b33Var));
                } else {
                    b33Var.b0(-1530911473);
                }
                b33Var.q(z);
                listA = r55.A(jk4VarI);
                b33Var.q(z);
            }
            String strI = un9.i(R.string.sync_done_title, b33Var);
            rb2 rb2Var = i89.b;
            b89 b89Var = ((dh9) b33Var.k(rb2Var)).b;
            rb2 rb2Var2 = i89.a;
            long j2 = ((k76) b33Var.k(rb2Var2)).e;
            il5 il5Var = il5.b;
            List list = listA;
            u55 u55Var2 = u55Var;
            z69.b(strI, rr5.j0(il5Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 48, 0, 131064);
            d6.j(b33Var, l68.h(il5Var, 6.0f));
            z69.b(un9.j(R.string.sync_done_with, new Object[]{nv8Var.a}, b33Var), null, ((k76) b33Var.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).d, b33Var, 0, 0, 131066);
            b33Var = b33Var;
            d6.j(b33Var, l68.h(il5Var, 14.0f));
            if (list.isEmpty()) {
                b33Var.b0(2037918263);
                z69.b(un9.i(R.string.sync_no_new_data, b33Var), null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).d, b33Var, 0, 0, 131066);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                b33Var.b0(2038020532);
                f(list, b33Var, 0);
                b33Var.q(false);
            }
            d6.j(b33Var, l68.h(il5Var, 16.0f));
            nv8Var2 = nv8Var;
            h(rw.Y(-1759605989, new ds7(nv8Var2, u55Var2, (byte) 7), b33Var), b33Var, 6);
            f13Var2 = f13Var;
            L(wl1.k(16.0f, R.string.sync_done_button, b33Var, b33Var, il5Var), true, f13Var2, b33Var, ((i4 << 3) & 896) | 48);
        } else {
            nv8Var2 = nv8Var;
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) nv8Var2, (Object) f13Var2, i2, (byte) 10);
        }
    }

    public static final boolean m0(KeyEvent keyEvent) {
        long jY = i52.y(keyEvent);
        return q42.u(jY, 98784247808L) || q42.u(jY, 283467841536L) || q42.u(jY, 687194767360L) || q42.u(jY, 266287972352L);
    }

    public static final void n(pt5 pt5Var, boolean z, pj8 pj8Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1165535489);
        int i3 = (b33Var.h(z) ? 32 : 16) | i2;
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = z && ((Boolean) pj8Var.getValue()).booleanValue();
            boolean zH = b33Var.h(z2);
            Object objP = b33Var.P();
            if (zH || objP == kf1.a) {
                objP = new tq(pt5Var, z2, b2);
                b33Var.k0(objP);
            }
            mj7.e0((f13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new je((Object) pt5Var, z, (Object) pj8Var, i2, (byte) 1);
        }
    }

    public static boolean n0(int i2, Object obj) {
        if (obj instanceof w13) {
            if ((obj instanceof g23 ? ((g23) obj).c() : obj instanceof f13 ? 0 : obj instanceof h13 ? 1 : obj instanceof v13 ? 2 : obj instanceof x13 ? 3 : obj instanceof y13 ? 4 : obj instanceof z13 ? 5 : obj instanceof a23 ? 6 : obj instanceof b23 ? 7 : obj instanceof c23 ? 8 : obj instanceof d23 ? 9 : obj instanceof g13 ? 10 : obj instanceof i13 ? 11 : obj instanceof k13 ? 13 : obj instanceof l13 ? 14 : obj instanceof m13 ? 15 : obj instanceof n13 ? 16 : obj instanceof o13 ? 17 : obj instanceof p13 ? 18 : obj instanceof q13 ? 19 : obj instanceof s13 ? 20 : obj instanceof t13 ? 21 : -1) == i2) {
                return true;
            }
        }
        return false;
    }

    public static final void o(List list, ll5 ll5Var, lf1 lf1Var, int i2) {
        do3 do3Var;
        k76 k76Var;
        Iterator it;
        ll5 ll5VarJ;
        List list2 = list;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        lb0 lb0Var = t.v0;
        vs vsVar = rw.e;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(498496267);
        int i3 = i2 | (b33Var.g(list2) ? 4 : 2) | (b33Var.g(ll5Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            boolean z = ((ez4) b33Var.k(i89.c)).a;
            ll5 ll5VarJ0 = rr5.j0(l68.f(ll5Var, 1.0f), 0.0f, 18.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var2 = p74.W0;
            if (z2) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            String strI = un9.i(R.string.recap_highlights, b33Var);
            b89 b89VarR0 = r0(((dh9) b33Var.k(i89.b)).b);
            long j2 = k76Var2.e;
            il5 il5Var = il5.b;
            vs vsVar2 = vsVar;
            k76 k76Var3 = k76Var2;
            float f2 = 1.0f;
            z69.b(strI, rr5.g0(il5Var, 20.0f, 6.0f), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarR0, b33Var, 48, 0, 131064);
            b33Var = b33Var;
            ll5 ll5VarH0 = rr5.h0(l68.f(il5Var, 1.0f), 16.0f, 0.0f, 2);
            byte b2 = 6;
            ka1 ka1VarA2 = ia1.a(new ys(8.0f, true, new qi0(b2)), lb0Var, b33Var, 6);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA2);
            nl8.B(b33Var, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB2);
            b33Var.b0(-313767765);
            List list3 = list;
            ArrayList arrayListC0 = i81.C0(list3, 2);
            int size = arrayListC0.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                List list4 = (List) arrayListC0.get(i4);
                ll5 ll5VarF = l68.f(il5Var, f2);
                ArrayList arrayList = arrayListC0;
                el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0(b2)), t.s0, b33Var, 6);
                do3 do3Var3 = do3Var2;
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    do3Var = do3Var3;
                    b33Var.l(do3Var);
                } else {
                    do3Var = do3Var3;
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB3);
                b33Var.b0(-1212933386);
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    ja3 ja3Var = (ja3) it2.next();
                    fk7 fk7VarB = hk7.b(20.0f);
                    ll5 ll5VarB4 = rr5.B(new e84(1.0f, true), fk7VarB);
                    if (z) {
                        k76Var = k76Var3;
                        ll5VarJ = bi1.h(il5Var, k76Var.b, oz.z);
                        it = it2;
                    } else {
                        k76Var = k76Var3;
                        it = it2;
                        ll5VarJ = bi1.j(il5Var, 1.0f, k76Var.d, fk7VarB);
                    }
                    ll5 ll5VarG0 = rr5.g0(ll5VarB4.c(ll5VarJ), 14.0f, 12.0f);
                    vs vsVar3 = vsVar2;
                    ka1 ka1VarA3 = ia1.a(vsVar3, lb0Var, b33Var, 0);
                    int iHashCode4 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM4 = b33Var.m();
                    ll5 ll5VarB5 = bi1.B(b33Var, ll5VarG0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, ka1VarA3);
                    nl8.B(b33Var, ne1Var3, sb6VarM4);
                    fo0.t(iHashCode4, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB5);
                    String strI2 = un9.i(ja3Var.a, b33Var);
                    rb2 rb2Var = i89.b;
                    vsVar2 = vsVar3;
                    k76 k76Var4 = k76Var;
                    b33 b33Var2 = b33Var;
                    z69.b(strI2, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 2, 0, r0(((dh9) b33Var.k(rb2Var)).j), b33Var2, 0, 24960, 110586);
                    d6.j(b33Var2, l68.h(il5Var, 2.0f));
                    sa7.b(ja3Var.b, b89.a(((dh9) b33Var2.k(rb2Var)).c, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), k76Var4.e, (int) e89.c(((dh9) b33Var2.k(rb2Var)).c.a.b), 12, 2, null, 0, b33Var2, 221184, 192);
                    b33Var = b33Var2;
                    b33Var.q(true);
                    list3 = list;
                    it2 = it;
                    size = size;
                    do3Var = do3Var;
                    ne1Var2 = ne1Var2;
                    k76Var3 = k76Var4;
                    ne1Var = ne1Var;
                }
                b33Var.q(false);
                b33Var.q(true);
                i4 = i5;
                ne1Var = ne1Var;
                do3Var2 = do3Var;
                f2 = 1.0f;
                ne1Var2 = ne1Var2;
                b2 = 6;
                arrayListC0 = arrayList;
            }
            list2 = list3;
            u06.w(b33Var, false, true, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(list2, ll5Var, i2, (byte) 15);
        }
    }

    public static final ll5 o0(ll5 ll5Var, ga4 ga4Var) {
        return ll5Var.c(new f42(ga4Var));
    }

    public static final void p(Integer num, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        f13 f13Var3;
        boolean z;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1542381733);
        int i3 = i2 | (b33Var.g(num) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(bi1.h(rr5.B(l68.f(il5Var, 1.0f), hk7.b(16.0f)), k76Var.b, oz.z), 16.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            int i4 = i3;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            b33Var.b0(-871471036);
            int i5 = 0;
            for (Object obj : r55.Z(Integer.valueOf(R.string.sync_step_1), Integer.valueOf(R.string.sync_step_2), Integer.valueOf(R.string.sync_step_3))) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    r55.l0();
                    throw null;
                }
                int iIntValue = ((Number) obj).intValue();
                if (i5 > 0) {
                    fo0.C(14.0f, -1548997483, b33Var, b33Var, il5Var);
                    z = false;
                } else {
                    z = false;
                    b33Var.b0(-774252885);
                }
                b33Var.q(z);
                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 48);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB2);
                String strValueOf = String.valueOf(i6);
                rb2 rb2Var = i89.b;
                k76 k76Var2 = k76Var;
                il5 il5Var2 = il5Var;
                b33 b33Var2 = b33Var;
                ne1 ne1Var5 = ne1Var3;
                ne1 ne1Var6 = ne1Var2;
                z69.b(strValueOf, null, k76Var2.h, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).d, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 0, 131066);
                z69.b(fo0.n(12.0f, iIntValue, b33Var2, b33Var2, il5Var2), new e84(1.0f, true), k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).d, b33Var2, 0, 0, 131064);
                b33Var = b33Var2;
                b33Var.q(true);
                k76Var = k76Var2;
                il5Var = il5Var2;
                i5 = i6;
                ne1Var = ne1Var;
                ne1Var2 = ne1Var6;
                ne1Var3 = ne1Var5;
                i4 = i4;
                do3Var = do3Var;
                ne1Var4 = ne1Var4;
            }
            il5 il5Var3 = il5Var;
            b33Var.q(false);
            b33Var.q(true);
            d6.j(b33Var, l68.h(il5Var3, 16.0f));
            L(un9.i(R.string.sync_scan, b33Var), true, f13Var, b33Var, ((i4 << 3) & 896) | 48);
            f13Var3 = f13Var2;
            L(wl1.k(16.0f, R.string.sync_paste, b33Var, b33Var, il5Var3), false, f13Var3, b33Var, 432);
            if (num != null) {
                fo0.C(14.0f, 1535065120, b33Var, b33Var, il5Var3);
                b33 b33Var3 = b33Var;
                z69.b(un9.i(num.intValue(), b33Var), null, -6606441385295872L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var3, 384, 0, 131066);
                b33Var = b33Var3;
                b33Var.q(false);
            } else {
                b33Var.b0(1535185245);
                b33Var.q(false);
            }
        } else {
            f13Var3 = f13Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 8, i2, num, f13Var, f13Var3);
        }
    }

    public static double p0(double d2, double d3) {
        if (d2 < 0.0d || d2 > 100.0d) {
            return -1.0d;
        }
        double dJ0 = rw.j0(d2);
        double d4 = ((dJ0 + 5.0d) * d3) - 5.0d;
        if (d4 < 0.0d || d4 > 100.0d) {
            return -1.0d;
        }
        double dV0 = v0(d4, dJ0);
        double dAbs = Math.abs(dV0 - d3);
        if (dV0 < d3 && dAbs > 0.04d) {
            return -1.0d;
        }
        double dL = ((rw.L(d4 / 100.0d) * 116.0d) - 16.0d) + 0.4d;
        if (dL < 0.0d || dL > 100.0d) {
            return -1.0d;
        }
        return dL;
    }

    public static final void q(int i2, lf1 lf1Var, boolean z) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(541947869);
        byte b2 = 2;
        int i3 = (b33Var.h(z) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            View view = (View) b33Var.k(ch.f);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = b33Var.i(view) | ((i3 & 14) == 4);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new tz2(z, view, b2);
                b33Var.k0(objP);
            }
            mj7.R(boolValueOf, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ap1(z, i2, (byte) 6);
        }
    }

    public static final String q0(long j2, b33 b33Var) {
        String str = NumberFormat.getIntegerInstance().format(j2 / 60000);
        str.getClass();
        return un9.j(R.string.you_recap_minutes_value, new Object[]{str}, b33Var);
    }

    public static final void r(Activity activity, boolean z, lf1 lf1Var, int i2) {
        Activity activity2;
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1324262025);
        int i3 = (b33Var.i(activity) ? 4 : 2) | i2 | (b33Var.h(z) ? 32 : 16);
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) b33Var.k(ch.f);
            ei4 ei4VarG = ((bi4) b33Var.k(mv4.a)).g();
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = b33Var.i(activity) | ((i3 & 112) == 32) | b33Var.i(view) | b33Var.i(ei4VarG);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                activity2 = activity;
                z2 = z;
                uk ukVar = new uk((Object) activity2, z2, (Object) ei4VarG, (Object) view, (byte) 1);
                b33Var.k0(ukVar);
                objP = ukVar;
            } else {
                activity2 = activity;
                z2 = z;
            }
            mj7.S(boolValueOf, ei4VarG, (h13) objP, b33Var);
        } else {
            activity2 = activity;
            z2 = z;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh(activity2, z2, i2, b2);
        }
    }

    public static final b89 r0(b89 b89Var) {
        return b89.a(b89Var, 0L, 0L, null, null, null, null, 0L, null, 0, hk8.m(0L, Float.NaN), null, 0, 16646143);
    }

    public static final f28 s(int i2, int i3, xf0 xf0Var) {
        if (i2 < 0) {
            qi0.m(u06.k(i2, "replay cannot be negative, but was "));
            return null;
        }
        if (i3 < 0) {
            qi0.m(u06.k(i3, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i2 <= 0 && i3 <= 0 && xf0Var != xf0.X) {
            w57.o("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ", xf0Var);
            return null;
        }
        int i4 = i3 + i2;
        if (i4 < 0) {
            i4 = Integer.MAX_VALUE;
        }
        return new f28(i2, i4, xf0Var);
    }

    public static final int s0(x34 x34Var, String str) {
        Integer numE;
        Object obj = x34Var != null ? (h34) x34Var.get(str) : null;
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        int iIntValue = (c44Var == null || (numE = i34.e(c44Var)) == null) ? 0 : numE.intValue();
        if (iIntValue < 0) {
            return 0;
        }
        return iIntValue;
    }

    public static /* synthetic */ f28 t(int i2, int i3, xf0 xf0Var) {
        int i4 = (i3 & 1) != 0 ? 0 : 1;
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            xf0Var = xf0.X;
        }
        return s(i4, i2, xf0Var);
    }

    public static final kl5 t0(dr5 dr5Var) {
        int i2;
        if (dr5Var == null || (i2 = dr5Var.Z) == 0) {
            return null;
        }
        return (kl5) dr5Var.k(i2 - 1);
    }

    public static final void u(f13 f13Var, ll5 ll5Var, boolean z, p08 p08Var, yg0 yg0Var, rd0 rd0Var, x46 x46Var, lf1 lf1Var, int i2) {
        ll5 ll5Var2;
        boolean z2;
        ll5 ll5Var3;
        boolean z3;
        ce1 ce1Var = l80.l;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(399974542);
        int i3 = i2 | (b33Var.i(f13Var) ? 4 : 2) | 432 | (b33Var.g(p08Var) ? 2048 : 1024) | (b33Var.g(yg0Var) ? 16384 : 8192) | 196608 | (b33Var.g(rd0Var) ? 1048576 : 524288) | 100663296;
        if (b33Var.S(i3 & 1, (306783379 & i3) != 306783378)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                ll5Var3 = il5.b;
                z3 = true;
            } else {
                b33Var.V();
                ll5Var3 = ll5Var;
                z3 = z;
            }
            b33Var.r();
            g(f13Var, ll5Var3, z3, p08Var, yg0Var, null, rd0Var, x46Var, ce1Var, b33Var, i3 & 2147483646, 0);
            ll5Var2 = ll5Var3;
            z2 = z3;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
            z2 = z;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wb(f13Var, ll5Var2, z2, p08Var, yg0Var, rd0Var, x46Var, i2);
        }
    }

    public static double u0(double d2, double d3) {
        return v0(rw.j0(d2), rw.j0(d3));
    }

    public static final void v(f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(59375249);
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N("");
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(null);
                b33Var.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            String strI = un9.i(R.string.sync_paste_title, b33Var);
            String strI2 = un9.i(R.string.sync_cancel, b33Var);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new zg8((byte) 14);
                b33Var.k0(objP3);
            }
            d22 d22Var = new d22(strI2, false, false, (f13) objP3, 62);
            String strI3 = un9.i(R.string.sync_start, b33Var);
            boolean z = !rp8.e0((String) zq5Var.getValue());
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = new a50(h13Var, zq5Var, zq5Var2, b2);
                b33Var.k0(objP4);
            }
            s22.a(strI, null, r55.Z(d22Var, new d22(strI3, false, z, (f13) objP4, 76)), f13Var, null, false, rw.Y(-1102375126, new z38((Object) context, zq5Var, zq5Var2, (byte) 4), b33Var), b33Var, 1575984, 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fv8(f13Var, h13Var, i2, (byte) 3);
        }
    }

    public static double v0(double d2, double d3) {
        double dMax = Math.max(d2, d3);
        if (dMax != d3) {
            d2 = d3;
        }
        return (dMax + 5.0d) / (d2 + 5.0d);
    }

    public static final void w(String str, boolean z, f13 f13Var, lf1 lf1Var, int i2) {
        fk7 fk7Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-582453329);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z2 = ((ez4) b33Var.k(i89.c)).a;
            fk7 fk7Var2 = sy.a;
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            vm vmVarA = w58.a(z ? k76Var.e : p81.c(k76Var.e, 0.0f), rw.h0(200, 0, null, 6), "chipFill", b33Var, 432, 8);
            vm vmVarA2 = w58.a(z ? k76Var.a : k76Var.e, rw.h0(200, 0, null, 6), "chipInk", b33Var, 432, 8);
            ll5 ll5VarJ = il5.b;
            ll5 ll5VarQ = t32.Q(ll5VarJ, aq5Var, 0.95f, b33Var, 438);
            if (z) {
                b33Var.b0(-1391881961);
                b33Var.q(false);
                fk7Var = fk7Var2;
            } else if (z2) {
                b33Var.b0(-1391880447);
                fk7Var = fk7Var2;
                ll5VarJ = t32.o(ll5VarJ, fk7Var, b33Var, 2);
                b33Var.q(false);
            } else {
                fk7Var = fk7Var2;
                b33Var.b0(-1391878647);
                b33Var.q(false);
                ll5VarJ = bi1.j(ll5VarJ, 1.0f, k76Var.d, fk7Var);
            }
            ll5 ll5VarG0 = rr5.g0(Y(bi1.h(rr5.B(ll5VarQ.c(ll5VarJ), fk7Var), ((p81) vmVarA.getValue()).a, oz.z), aq5Var, null, false, null, null, f13Var, 28), 16.0f, 9.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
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
            z69.b(str, null, ((p81) vmVarA2.getValue()).a, 0L, null, 0L, null, 0L, 0, false, 1, 0, r0(b89.a(((dh9) b33Var.k(i89.b)).k, 0L, 0L, z ? ax2.l0 : ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211)), b33Var, i3 & 14, 24576, 114682);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z, f13Var, i2, (byte) 7);
        }
    }

    public static final void w0(b02 b02Var) {
        mf mfVarM65getAutofillManager;
        p74 p74VarA0 = A0(b02Var);
        if (p74VarA0.x0 || (mfVarM65getAutofillManager = ((rg) s74.a(p74VarA0)).getAutofillManager()) == null) {
            return;
        }
        Rect rect = mfVarM65getAutofillManager.j0;
        sc7 sc7Var = mfVarM65getAutofillManager.h0;
        p74 p74Var = (p74) sc7Var.a.b(p74VarA0.Y);
        if (p74Var == null || p74Var.k0 == -4) {
            return;
        }
        yy2 yy2Var = sc7Var.c;
        int iD = sc7Var.d(p74Var);
        long[] jArr = (long[]) yy2Var.Z;
        long j2 = jArr[iD];
        long j3 = jArr[iD + 1];
        rect.set((int) (j2 >> 32), (int) j2, (int) (j3 >> 32), (int) j3);
        mfVarM65getAutofillManager.X.K().requestAutofill(mfVarM65getAutofillManager.Z, p74VarA0.Y, rect);
    }

    public static final void x(final Integer num, final String str, final boolean z, final String str2, final String str3, final String str4, f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        final f13 f13Var3;
        int i5;
        boolean z2;
        ne1 ne1Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        ne1 ne1Var4;
        do3 do3Var;
        fk7 fk7VarB;
        boolean z3;
        boolean z4;
        boolean z5;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1694596306);
        if ((i2 & 6) == 0) {
            i4 = i2 | (b33Var.g(num) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i6 = i4 | (b33Var.g(str) ? 32 : 16) | (b33Var.g(str2) ? 2048 : 1024) | (b33Var.g(str3) ? 16384 : 8192) | (b33Var.g(str4) ? 131072 : 65536);
        int i7 = i3 & 64;
        if (i7 != 0) {
            i5 = i6 | 1572864;
            f13Var3 = f13Var;
        } else {
            f13Var3 = f13Var;
            i5 = i6 | (b33Var.i(f13Var3) ? 1048576 : 524288);
        }
        int i8 = i5 | (b33Var.i(f13Var2) ? 8388608 : 4194304);
        if (b33Var.S(i8 & 1, (4793491 & i8) != 4793490)) {
            if (i7 != 0) {
                f13Var3 = null;
            }
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            il5 il5Var = il5.b;
            f13 f13Var4 = f13Var3;
            int i9 = i8 >> 3;
            ll5 ll5VarP = t32.P(l68.f(il5Var, 1.0f), (aq5) objP, Float.valueOf(0.985f), false, f13Var4, f13Var2, b33Var, (i9 & 458752) | 438 | (i9 & 3670016), 12);
            b33 b33Var2 = b33Var;
            ll5 ll5VarG0 = rr5.g0(ll5VarP, 16.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z6 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z6) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var5 = t.O0;
            nl8.B(b33Var2, ne1Var5, el7VarA);
            ne1 ne1Var6 = t.N0;
            nl8.B(b33Var2, ne1Var6, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var7 = t.P0;
            nl8.B(b33Var2, ne1Var7, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var8 = t.M0;
            nl8.B(b33Var2, ne1Var8, ll5VarB);
            if (num != null) {
                b33Var2.b0(-178829992);
                ne1Var = ne1Var6;
                ne1Var3 = ne1Var7;
                do3Var = do3Var2;
                ne1Var2 = ne1Var8;
                ne1Var4 = ne1Var5;
                z69.b(String.valueOf(num.intValue()), l68.o(il5Var, 32.0f), num.intValue() <= 3 ? k76Var.e : p81.c(k76Var.f, 0.75f), 0L, null, 0L, null, 0L, 0, false, 1, 0, r0(b89.a(((dh9) b33Var2.k(i89.b)).c, 0L, 0L, ax2.l0, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777147)), b33Var2, 48, 24576, 114680);
                b33Var2 = b33Var2;
                z2 = false;
                b33Var2.q(false);
            } else {
                z2 = false;
                ne1Var = ne1Var6;
                ne1Var2 = ne1Var8;
                ne1Var3 = ne1Var7;
                ne1Var4 = ne1Var5;
                do3Var = do3Var2;
                b33Var2.b0(-178516396);
                b33Var2.q(false);
            }
            if (z) {
                b33Var2.b0(-559946887);
                b33Var2.q(z2);
                fk7VarB = hk7.a;
                z3 = false;
            } else {
                b33Var2.b0(-559946300);
                fk7VarB = hk7.b(((ez4) b33Var2.k(i89.c)).a ? 10.0f : 6.0f);
                z3 = false;
                b33Var2.q(false);
            }
            fk7 fk7Var = fk7VarB;
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 52.0f), fk7Var), k76Var.k, oz.z);
            b85 b85VarC = de0.c(t.j0, z3);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, b85VarC);
            nl8.B(b33Var2, ne1Var, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var2, ll5VarB2);
            gf8.D(str, pe0.a.b(), 0.0f, fk7Var, b33Var2, i9 & 14, 4);
            b33Var2.q(true);
            d6.j(b33Var2, l68.o(il5Var, 14.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, e84Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, ka1VarA);
            nl8.B(b33Var2, ne1Var, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var2, ll5VarB3);
            rb2 rb2Var = i89.b;
            b33 b33Var3 = b33Var2;
            z69.b(str2, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, r0(b89.a(((dh9) b33Var2.k(rb2Var)).d, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211)), b33Var3, (i8 >> 9) & 14, 24960, 110586);
            b33Var = b33Var3;
            if (str3.length() > 0) {
                b33Var.b0(1892728671);
                z69.b(str3, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, r0(((dh9) b33Var.k(rb2Var)).e), b33Var, (i8 >> 12) & 14, 24960, 110586);
                b33Var = b33Var;
                z4 = false;
            } else {
                z4 = false;
                b33Var.b0(1892831498);
            }
            b33Var.q(z4);
            b33Var.q(true);
            if (str4 != null) {
                fo0.s(10.0f, -177864249, b33Var, b33Var, il5Var);
                b89 b89VarR0 = r0(((dh9) b33Var.k(rb2Var)).j);
                int i10 = (i8 >> 15) & 14;
                z5 = true;
                b33 b33Var4 = b33Var;
                z69.b(str4, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarR0, b33Var4, i10, 24576, 114682);
                b33Var = b33Var4;
                b33Var.q(false);
            } else {
                z5 = true;
                b33Var.b0(-177728748);
                b33Var.q(false);
            }
            b33Var.q(z5);
            f13Var3 = f13Var4;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ba7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    eh9.x(num, str, z, str2, str3, str4, f13Var3, f13Var2, (lf1) obj, o42.t0(i2 | 1), i3);
                    return dj9.a;
                }
            };
        }
    }

    public static final yv5 x0(b02 b02Var, int i2) {
        yv5 yv5Var = ((kl5) b02Var).X.l0;
        yv5Var.getClass();
        if (yv5Var.A1() != b02Var || !zv5.g(i2)) {
            return yv5Var;
        }
        yv5 yv5Var2 = yv5Var.z0;
        yv5Var2.getClass();
        return yv5Var2;
    }

    public static final void y(String str, ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        ce1 ce1Var2;
        b33 b33Var;
        boolean z;
        int i3;
        ll5 ll5VarH0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1497097569);
        int i4 = i2 | (b33Var2.g(str) ? 4 : 2) | (b33Var2.g(ll5Var) ? 32 : 16);
        if (b33Var2.S(i4 & 1, (i4 & 147) != 146)) {
            boolean z2 = ((ez4) b33Var2.k(i89.c)).a;
            ll5 ll5VarJ0 = rr5.j0(l68.f(ll5Var, 1.0f), 0.0f, 18.0f, 0.0f, 0.0f, 13);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var2, 0);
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
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            b89 b89VarR0 = r0(((dh9) b33Var2.k(i89.b)).b);
            rb2 rb2Var = i89.a;
            long j2 = ((k76) b33Var2.k(rb2Var)).e;
            il5 il5Var = il5.b;
            z69.b(str, rr5.g0(il5Var, 20.0f, 6.0f), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarR0, b33Var2, (i4 & 14) | 48, 0, 131064);
            b33Var = b33Var2;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            if (z2) {
                b33Var.b0(913860611);
                z = true;
                ll5VarH0 = rr5.h0(bi1.h(rr5.B(rr5.h0(il5Var, 12.0f, 0.0f, 2), hk7.b(24.0f)), ((k76) b33Var.k(rb2Var)).b, oz.z), 0.0f, 6.0f, 1);
                i3 = 0;
                b33Var.q(false);
            } else {
                z = true;
                i3 = 0;
                b33Var.b0(913861555);
                b33Var.q(false);
                ll5VarH0 = il5Var;
            }
            ll5 ll5VarO0 = s38.o0(ll5VarF.c(ll5VarH0), rw.h0(300, i3, null, 6));
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, i3);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarO0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            ce1Var2 = ce1Var;
            ce1Var2.l(b33Var, 6);
            b33Var.q(z);
            b33Var.q(z);
        } else {
            ce1Var2 = ce1Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new aa7(str, ll5Var, ce1Var2, i2, (byte) 0);
        }
    }

    public static final t63 y0(b02 b02Var) {
        return ((rg) B0(b02Var)).getGraphicsContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0420 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0412  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void z(String str, t87 t87Var, o97 o97Var, long j2, List list, l87 l87Var, f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        zh0 zh0Var;
        l87 l87Var2;
        boolean z;
        boolean zG;
        Object objP;
        String strU0;
        String str2;
        float f2;
        boolean z2;
        zh0 zh0Var2;
        ne1 ne1Var;
        b33 b33Var;
        boolean z3;
        float f3;
        boolean z4;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-196233017);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2) | (b33Var2.g(t87Var) ? 32 : 16) | (b33Var2.i(o97Var) ? 256 : 128) | (b33Var2.f(j2) ? 2048 : 1024) | (b33Var2.g(list) ? 16384 : 8192) | (b33Var2.i(l87Var) ? 131072 : 65536) | (b33Var2.i(f13Var) ? 1048576 : 524288) | (b33Var2.g(ll5Var) ? 8388608 : 4194304);
        if (b33Var2.S(i3 & 1, (i3 & 4793491) != 4793490)) {
            Context context = (Context) b33Var2.k(ch.b);
            vm vmVarA = w58.a(o97Var.b(0) << 32, rw.h0(420, 0, null, 6), "heroFill", b33Var2, 432, 8);
            vm vmVarA2 = w58.a(o97Var.b(1) << 32, rw.h0(420, 0, null, 6), "heroDisc", b33Var2, 432, 8);
            vm vmVarA3 = w58.a(o97.c(o97Var.b(0)) << 32, rw.h0(420, 0, null, 6), "heroOn", b33Var2, 432, 8);
            ll5 ll5VarB = rr5.B(rr5.g0(l68.f(ll5Var, 1.0f), 16.0f, 8.0f), hk7.b(24.0f));
            boolean zG2 = b33Var2.g(vmVarA);
            Object objP2 = b33Var2.P();
            zh0 zh0Var3 = kf1.a;
            if (zG2 || objP2 == zh0Var3) {
                objP2 = new lq(vmVarA, (byte) 19);
                b33Var2.k0(objP2);
            }
            ll5 ll5VarO0 = s38.o0(rr5.f0(y06.K(ll5VarB, (h13) objP2), 20.0f), rw.h0(260, 0, null, 6));
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarO0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z5 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z5) {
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
            nl8.B(b33Var2, ne1Var5, ll5VarB2);
            mb0 mb0Var = t.s0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var2, 48);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB3 = bi1.B(b33Var2, il5Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var2, el7VarA);
            nl8.B(b33Var2, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var5, ll5VarB3);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            ll5 ll5VarJ0 = rr5.j0(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 4.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, 0);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarJ0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var2, ka1VarA2);
            nl8.B(b33Var2, ne1Var3, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var5, ll5VarB4);
            String strJ = um2.j(un9.i(R.string.you_recap_kicker, b33Var2), " · ", str);
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = strJ.toUpperCase(locale);
            upperCase.getClass();
            sw8 sw8Var = f87.a;
            z69.b(upperCase, null, ((p81) vmVarA3.getValue()).a, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.b(0, 3), b33Var2, 0, 0, 131066);
            d6.j(b33Var2, l68.h(il5Var, 8.0f));
            String str3 = t87Var.a;
            if (str3 == null) {
                str3 = str;
            }
            sa7.b(str3, f87.c(0.94f, 44), ((p81) vmVarA3.getValue()).a, 44, 24, 3, null, 0, b33Var2, 224256, 192);
            fo0.w(b33Var2, true, il5Var, 14.0f, b33Var2);
            ll5 ll5VarB5 = rr5.B(l68.m(il5Var, 92.0f), hk7.a);
            boolean zG3 = b33Var2.g(vmVarA2);
            Object objP3 = b33Var2.P();
            if (zG3) {
                zh0Var = zh0Var3;
            } else {
                zh0Var = zh0Var3;
                if (objP3 == zh0Var) {
                }
                ll5 ll5VarK = y06.K(ll5VarB5, (h13) objP3);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode4 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM4 = b33Var2.m();
                ll5 ll5VarB6 = bi1.B(b33Var2, ll5VarK);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.n0();
                } else {
                    b33Var2.l(do3Var);
                }
                nl8.B(b33Var2, ne1Var2, b85VarC);
                nl8.B(b33Var2, ne1Var3, sb6VarM4);
                fo0.t(iHashCode4, b33Var2, ne1Var4, b33Var2);
                nl8.B(b33Var2, ne1Var5, ll5VarB6);
                s38.R(t87Var, 70.0f, null, b33Var2, 48 | ((i3 >> 3) & 14), 16);
                b33Var2.q(true);
                b33Var2.q(true);
                d6.j(b33Var2, l68.h(il5Var, 18.0f));
                el7 el7VarA2 = cl7.a(usVar, t.u0, b33Var2, 48);
                int iHashCode5 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM5 = b33Var2.m();
                ll5 ll5VarB7 = bi1.B(b33Var2, il5Var);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.n0();
                } else {
                    b33Var2.l(do3Var);
                }
                nl8.B(b33Var2, ne1Var2, el7VarA2);
                nl8.B(b33Var2, ne1Var3, sb6VarM5);
                fo0.t(iHashCode5, b33Var2, ne1Var4, b33Var2);
                nl8.B(b33Var2, ne1Var5, ll5VarB7);
                long j3 = ((p81) vmVarA3.getValue()).a;
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                zh0 zh0Var4 = zh0Var;
                s38.d(j2, j3, 84, new e84(1.0f <= Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), 120, null, b33Var2, ((i3 >> 9) & 14) | 24960);
                String strN = fo0.n(10.0f, R.string.you_minutes_listened, b33Var2, b33Var2, il5Var);
                Locale locale2 = Locale.getDefault();
                locale2.getClass();
                String upperCase2 = strN.toUpperCase(locale2);
                upperCase2.getClass();
                z69.b(upperCase2, rr5.j0(il5Var, 0.0f, 0.0f, 0.0f, 10.0f, 7), ((p81) vmVarA3.getValue()).a, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.a(0.1f, 12), b33Var2, 48, 0, 131064);
                b33Var2.q(true);
                if ((i3 & 458752) == 131072) {
                    l87Var2 = l87Var;
                    if (!b33Var2.g(l87Var2)) {
                        z = false;
                    }
                    zG = z | b33Var2.g(context);
                    objP = b33Var2.P();
                    if (zG || objP == zh0Var4) {
                        strU0 = l87Var2 == null ? w02.u0(context, l87Var2) : null;
                        if (strU0 == null) {
                            strU0 = "";
                        }
                        objP = strU0;
                        b33Var2.k0(objP);
                    }
                    str2 = (String) objP;
                    if (str2.length() <= 0) {
                        b33Var2.b0(-1557216725);
                        f2 = 0.88f;
                        z69.b(str2, null, p81.c(((p81) vmVarA3.getValue()).a, 0.88f), 0L, null, 0L, null, 0L, 0, false, 0, 0, s57.r(14, ax2.j0), b33Var2, 0, 0, 131066);
                        z2 = false;
                    } else {
                        f2 = 0.88f;
                        z2 = false;
                        b33Var2.b0(-1557149455);
                    }
                    b33Var2.q(z2);
                    if (list == null) {
                        b33Var2.b0(642507041);
                        ax2 ax2Var = ax2.l0;
                        ax2Var.getClass();
                        zh0Var2 = zh0Var4;
                        ne1Var = ne1Var3;
                        f3 = 18.0f;
                        sa7.d(list, new b89(0L, hk8.h(14), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 19.32f), null, 16646105), p81.c(((p81) vmVarA3.getValue()).a, f2), null, b33Var2, (i3 >> 12) & 14, 24);
                        b33Var = b33Var2;
                        z3 = false;
                    } else {
                        zh0Var2 = zh0Var4;
                        ne1Var = ne1Var3;
                        b33Var = b33Var2;
                        z3 = false;
                        f3 = 18.0f;
                        b33Var.b0(-1557041327);
                    }
                    b33Var.q(z3);
                    if (f13Var == null) {
                        b33Var.b0(-1556984690);
                        d6.j(b33Var, l68.h(il5Var, f3));
                        Object objP4 = b33Var.P();
                        if (objP4 == zh0Var2) {
                            objP4 = fo0.h(b33Var);
                        }
                        aq5 aq5Var = (aq5) objP4;
                        b33 b33Var3 = b33Var;
                        ll5 ll5VarY = Y(bi1.h(rr5.B(t32.Q(l68.h(l68.f(il5Var, 1.0f), 50.0f), aq5Var, 0.97f, b33Var, 438), sy.a), -68101482481713152L, oz.z), aq5Var, li7.a(false, 0.0f, -4294967296L, null, 251), false, null, null, f13Var, 28);
                        el7 el7VarA3 = cl7.a(rw.g, t.t0, b33Var3, 54);
                        int iHashCode6 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM6 = b33Var3.m();
                        ll5 ll5VarB8 = bi1.B(b33Var3, ll5VarY);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var2, el7VarA3);
                        nl8.B(b33Var3, ne1Var, sb6VarM6);
                        fo0.t(iHashCode6, b33Var3, ne1Var4, b33Var3);
                        nl8.B(b33Var3, ne1Var5, ll5VarB8);
                        hl3 hl3Var = tq1.g;
                        e86 e86Var = di3.a;
                        b33Var2 = b33Var3;
                        fi3.a(wl1.f(hl3Var, "play"), null, l68.m(il5Var, 20.0f), -4294967296L, b33Var2, 432, 0);
                        String strN2 = fo0.n(8.0f, R.string.you_watch_recap, b33Var2, b33Var2, il5Var);
                        ax2 ax2Var2 = ax2.m0;
                        ax2Var2.getClass();
                        z69.b(strN2, null, -4294967296L, 0L, null, 0L, null, 0L, 0, false, 1, 0, new b89(0L, hk8.h(16), ax2Var2, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, 22.08f), null, 16646105), b33Var2, 0, 24576, 114682);
                        z4 = true;
                        b33Var2.q(true);
                        b33Var2.q(false);
                    } else {
                        b33Var2 = b33Var;
                        z4 = true;
                        b33Var2.b0(-1556151503);
                        b33Var2.q(false);
                    }
                    b33Var2.q(z4);
                } else {
                    l87Var2 = l87Var;
                }
                z = true;
                zG = z | b33Var2.g(context);
                objP = b33Var2.P();
                if (zG) {
                    if (l87Var2 == null) {
                    }
                    if (strU0 == null) {
                    }
                    objP = strU0;
                    b33Var2.k0(objP);
                    str2 = (String) objP;
                    if (str2.length() <= 0) {
                    }
                    b33Var2.q(z2);
                    if (list == null) {
                    }
                    b33Var.q(z3);
                    if (f13Var == null) {
                    }
                    b33Var2.q(z4);
                }
            }
            objP3 = new lq(vmVarA2, (byte) 20);
            b33Var2.k0(objP3);
            ll5 ll5VarK2 = y06.K(ll5VarB5, (h13) objP3);
            b85 b85VarC2 = de0.c(t.n0, false);
            int iHashCode42 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM42 = b33Var2.m();
            ll5 ll5VarB62 = bi1.B(b33Var2, ll5VarK2);
            b33Var2.e0();
            if (b33Var2.T) {
            }
            nl8.B(b33Var2, ne1Var2, b85VarC2);
            nl8.B(b33Var2, ne1Var3, sb6VarM42);
            fo0.t(iHashCode42, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var5, ll5VarB62);
            s38.R(t87Var, 70.0f, null, b33Var2, 48 | ((i3 >> 3) & 14), 16);
            b33Var2.q(true);
            b33Var2.q(true);
            d6.j(b33Var2, l68.h(il5Var, 18.0f));
            el7 el7VarA22 = cl7.a(usVar, t.u0, b33Var2, 48);
            int iHashCode52 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM52 = b33Var2.m();
            ll5 ll5VarB72 = bi1.B(b33Var2, il5Var);
            b33Var2.e0();
            if (b33Var2.T) {
            }
            nl8.B(b33Var2, ne1Var2, el7VarA22);
            nl8.B(b33Var2, ne1Var3, sb6VarM52);
            fo0.t(iHashCode52, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var5, ll5VarB72);
            long j32 = ((p81) vmVarA3.getValue()).a;
            if (1.0f <= 0.0d) {
            }
            zh0 zh0Var42 = zh0Var;
            s38.d(j2, j32, 84, new e84(1.0f <= Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), 120, null, b33Var2, ((i3 >> 9) & 14) | 24960);
            String strN3 = fo0.n(10.0f, R.string.you_minutes_listened, b33Var2, b33Var2, il5Var);
            Locale locale22 = Locale.getDefault();
            locale22.getClass();
            String upperCase22 = strN3.toUpperCase(locale22);
            upperCase22.getClass();
            z69.b(upperCase22, rr5.j0(il5Var, 0.0f, 0.0f, 0.0f, 10.0f, 7), ((p81) vmVarA3.getValue()).a, 0L, null, 0L, null, 0L, 0, false, 0, 0, f87.a(0.1f, 12), b33Var2, 48, 0, 131064);
            b33Var2.q(true);
            if ((i3 & 458752) == 131072) {
            }
            z = true;
            zG = z | b33Var2.g(context);
            objP = b33Var2.P();
            if (zG) {
            }
        } else {
            b33Var2.V();
        }
        zb7 zb7VarU = b33Var2.u();
        if (zb7VarU != null) {
            zb7VarU.d = new d45(str, t87Var, o97Var, j2, list, l87Var, f13Var, ll5Var, i2);
        }
    }

    public static final yv5 z0(b02 b02Var) {
        if (!((kl5) b02Var).X.r0) {
            gq3.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        yv5 yv5VarX0 = x0(b02Var, 2);
        if (!yv5VarX0.A1().r0) {
            gq3.b("LayoutCoordinates is not attached.");
        }
        return yv5VarX0;
    }

    public int O(int i2, int i3, y64 y64Var) {
        return Math.round((1.0f - 1.0f) * ((i2 - i3) / 2.0f));
    }
}
