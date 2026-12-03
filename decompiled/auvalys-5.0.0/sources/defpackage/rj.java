package defpackage;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rj implements q76 {
    public final String X;
    public final b89 Y;
    public final List Z;
    public final List h0;
    public final zv2 i0;
    public final r02 j0;
    public final pl k0;
    public final CharSequence l0;
    public final e74 m0;
    public z44 n0;
    public final boolean o0;
    public final int p0;
    public final int q0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0951  */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.text.Spannable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.CharSequence, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rj(String str, b89 b89Var, List list, List list2, zv2 zv2Var, r02 r02Var, boolean z) {
        boolean zBooleanValue;
        int i;
        Object obj;
        qj qjVar;
        boolean z2;
        Typeface typeface;
        boolean z3;
        String str2;
        long j;
        float f;
        CharSequence charSequence;
        int i2;
        o69 o69Var;
        List list3;
        int i3;
        ArrayList arrayList;
        r02 r02Var2;
        int i4;
        int i5;
        int i6;
        boolean z4;
        Class<mh9> cls;
        List list4;
        r02 r02Var3;
        b89 b89Var2;
        int i7;
        int i8;
        ne6 ne6Var;
        CharSequence charSequence2;
        CharSequence charSequence3;
        int i9;
        nj9 nj9Var;
        int iMin;
        mh9[] mh9VarArr;
        ne6 ne6Var2;
        Locale locale;
        this.X = str;
        this.Y = b89Var;
        this.Z = list;
        this.h0 = list2;
        this.i0 = zv2Var;
        this.j0 = r02Var;
        float fA = r02Var.a();
        pl plVar = new pl(1);
        ((TextPaint) plVar).density = fA;
        plVar.b = l49.b;
        plVar.c = (byte) 3;
        plVar.d = g08.d;
        this.k0 = plVar;
        byte b = 0;
        if (a52.G(b89Var)) {
            or1 or1Var = ud2.a;
            or1 or1Var2 = ud2.a;
            pj8 pj8VarJ = (pj8) or1Var2.Y;
            if (pj8VarJ == null) {
                if (qd2.d()) {
                    pj8VarJ = or1Var2.j();
                    or1Var2.Y = pj8VarJ;
                } else {
                    pj8VarJ = s38.r;
                }
            }
            zBooleanValue = ((Boolean) pj8VarJ.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.o0 = zBooleanValue;
        int i10 = b89Var.b.b;
        vw4 vw4Var = b89Var.a.k;
        if (i10 != 4) {
            if (i10 != 5) {
                if (i10 == 1) {
                    i = 0;
                } else if (i10 == 2) {
                    i = 1;
                } else {
                    if (i10 != 3 && i10 != 0) {
                        qi0.p("Invalid TextDirection.");
                        throw null;
                    }
                    int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((vw4Var == null || (locale = ((uw4) vw4Var.X.get(0)).a) == null) ? Locale.getDefault() : locale);
                    i = (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) ? 2 : 3;
                }
            }
        }
        this.p0 = i;
        this.q0 = -1;
        qj qjVar2 = new qj(this, b);
        n79 n79Var = b89Var.b.i;
        n79Var = n79Var == null ? n79.c : n79Var;
        plVar.setFlags(n79Var.b ? plVar.getFlags() | 128 : plVar.getFlags() & (-129));
        int i11 = n79Var.a;
        if (i11 == 1) {
            plVar.setFlags(plVar.getFlags() | 64);
            plVar.setHinting(0);
        } else if (i11 == 2) {
            plVar.getFlags();
            plVar.setHinting(1);
        } else if (i11 == 3) {
            plVar.getFlags();
            plVar.setHinting(0);
        } else {
            plVar.getFlags();
        }
        ke8 ke8Var = b89Var.a;
        int size = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i12);
            if (((bp) obj).a instanceof ke8) {
                break;
            } else {
                i12++;
            }
        }
        boolean z5 = obj != null;
        long j2 = ke8Var.b;
        String str3 = ke8Var.g;
        vw4 vw4Var2 = ke8Var.k;
        l69 l69Var = ke8Var.a;
        m69 m69Var = ke8Var.j;
        long j3 = ke8Var.h;
        long jB = e89.b(j2);
        if (f89.a(jB, 4294967296L)) {
            plVar.setTextSize(r02Var.W0(j2));
        } else if (f89.a(jB, 8589934592L)) {
            plVar.setTextSize(e89.c(j2) * plVar.getTextSize());
        }
        aw2 aw2Var = ke8Var.f;
        if (aw2Var == null && ke8Var.d == null && ke8Var.c == null) {
            z2 = z5;
            qjVar = qjVar2;
        } else {
            ax2 ax2Var = ke8Var.c;
            ax2Var = ax2Var == null ? ax2.i0 : ax2Var;
            ww2 ww2Var = ke8Var.d;
            int i13 = ww2Var != null ? ww2Var.a : 0;
            xw2 xw2Var = ke8Var.e;
            int i14 = xw2Var != null ? xw2Var.a : 65535;
            qjVar = qjVar2;
            rj rjVar = (rj) qjVar.Y;
            z2 = z5;
            qh9 qh9VarB = ((bw2) rjVar.i0).b(aw2Var, ax2Var, i13, i14);
            if (qh9VarB instanceof ph9) {
                Object obj2 = ((ph9) qh9VarB).X;
                obj2.getClass();
                typeface = (Typeface) obj2;
            } else {
                z44 z44Var = new z44(qh9VarB, rjVar.n0);
                rjVar.n0 = z44Var;
                Object obj3 = z44Var.h0;
                obj3.getClass();
                typeface = (Typeface) obj3;
            }
            plVar.setTypeface(typeface);
        }
        if (vw4Var2 != null) {
            vw4 vw4Var3 = vw4.Z;
            if (!vw4Var2.equals(fe6.a.A())) {
                ArrayList arrayList2 = new ArrayList(j81.r0(vw4Var2, 10));
                Iterator it = vw4Var2.X.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((uw4) it.next()).a);
                }
                Locale[] localeArr = (Locale[]) arrayList2.toArray(new Locale[0]);
                plVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
            }
        }
        if (str3 != null && !str3.equals("")) {
            plVar.setFontFeatureSettings(str3);
        }
        if (m69Var != null && !m69Var.equals(m69.c)) {
            plVar.setTextScaleX(plVar.getTextScaleX() * m69Var.a);
            plVar.setTextSkewX(plVar.getTextSkewX() + m69Var.b);
        }
        plVar.d(l69Var.a());
        plVar.c(l69Var.b(), 9205357640488583168L, l69Var.u());
        plVar.f(ke8Var.n);
        plVar.g(ke8Var.m);
        plVar.e(ke8Var.p);
        if (f89.a(e89.b(j3), 4294967296L) && e89.c(j3) != 0.0f) {
            float textScaleX = plVar.getTextScaleX() * plVar.getTextSize();
            float fW0 = r02Var.W0(j3);
            if (textScaleX != 0.0f) {
                plVar.setLetterSpacing(fW0 / textScaleX);
            }
        } else if (f89.a(e89.b(j3), 8589934592L)) {
            plVar.setLetterSpacing(e89.c(j3));
        }
        long j4 = ke8Var.l;
        la0 la0Var = ke8Var.i;
        boolean z6 = z2 && f89.a(e89.b(j3), 4294967296L) && e89.c(j3) != 0.0f;
        di7 di7Var = l91.u;
        boolean z7 = (di9.a(j4, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var)) || di9.a(j4, 0L)) ? false : true;
        if (la0Var != null) {
            float f2 = la0Var.a;
            z3 = Math.abs(f2) <= Float.MAX_VALUE && f2 != 0.0f;
        }
        ke8 ke8Var2 = (z6 || z7 || z3) ? new ke8(0L, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, z6 ? j3 : hk8.m(0L, Float.NaN), z3 ? la0Var : null, (m69) null, (vw4) null, z7 ? j4 : k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), (l49) null, (g08) null, 63103) : null;
        List list5 = this.Z;
        if (ke8Var2 != null) {
            int size2 = list5.size() + 1;
            ArrayList arrayList3 = new ArrayList(size2);
            int i15 = 0;
            while (i15 < size2) {
                arrayList3.add(i15 == 0 ? new bp(0, this.X.length(), ke8Var2) : (bp) this.Z.get(i15 - 1));
                i15++;
            }
            list5 = arrayList3;
        }
        ?? r1 = this.X;
        float textSize = this.k0.getTextSize();
        b89 b89Var3 = this.Y;
        List list6 = this.h0;
        r02 r02Var4 = this.j0;
        boolean z8 = this.o0;
        String str4 = this.X;
        if (this.q0 == -1) {
            this.q0 = (str4.length() > 512 || rp8.S(str4, '\n')) ? 1 : 0;
        }
        oj ojVar = pj.a;
        Class<mh9> cls2 = mh9.class;
        if (z8 && qd2.d()) {
            bf6 bf6Var = b89Var3.c;
            zd2 zd2Var = (bf6Var == null || (ne6Var2 = bf6Var.b) == null) ? null : new zd2(ne6Var2.b);
            boolean z9 = zd2Var != null && zd2Var.a == 2;
            qd2 qd2VarA = qd2.a();
            int length = r1.length();
            j = 0;
            d6.w("Not initialized yet", qd2VarA.c() == 1);
            if (length < 0) {
                qi0.n("end cannot be negative");
                throw null;
            }
            d6.q("start should be <= than end", length >= 0);
            d6.q("start should be < than charSequence length", r1.length() >= 0);
            d6.q("end should be < than charSequence length", length <= r1.length());
            if (r1.length() == 0 || length == 0) {
                str2 = r1;
                f = Float.MAX_VALUE;
            } else {
                boolean z10 = z9;
                eq eqVar = qd2VarA.e.b;
                eqVar.getClass();
                if (r1 instanceof Spannable) {
                    nj9Var = new nj9((Spannable) r1);
                    i9 = 0;
                } else if (!(r1 instanceof Spanned) || ((Spanned) r1).nextSpanTransition(-1, length + 1, cls2) > length) {
                    i9 = 0;
                    nj9Var = null;
                } else {
                    nj9Var = new nj9();
                    i9 = 0;
                    nj9Var.X = false;
                    nj9Var.Y = new SpannableString(r1);
                }
                if (nj9Var == null || (mh9VarArr = (mh9[]) nj9Var.Y.getSpans(i9, length, cls2)) == null || mh9VarArr.length <= 0) {
                    str2 = r1;
                    f = Float.MAX_VALUE;
                    iMin = 0;
                } else {
                    int length2 = mh9VarArr.length;
                    f = Float.MAX_VALUE;
                    iMin = 0;
                    int i16 = 0;
                    String str5 = r1;
                    while (true) {
                        str2 = str5;
                        if (i16 >= length2) {
                            break;
                        }
                        mh9 mh9Var = mh9VarArr[i16];
                        int i17 = length2;
                        int spanStart = nj9Var.Y.getSpanStart(mh9Var);
                        mh9[] mh9VarArr2 = mh9VarArr;
                        int spanEnd = nj9Var.Y.getSpanEnd(mh9Var);
                        if (spanStart != length) {
                            nj9Var.removeSpan(mh9Var);
                        }
                        iMin = Math.min(spanStart, iMin);
                        length = Math.max(spanEnd, length);
                        i16++;
                        length2 = i17;
                        str5 = str2;
                        mh9VarArr = mh9VarArr2;
                    }
                }
                if (iMin != length && iMin < str2.length()) {
                    nj9 nj9Var2 = (nj9) eqVar.M(str2, iMin, length, Integer.MAX_VALUE, z10, new yq3(nj9Var, (ww1) eqVar.Y, (byte) 21));
                    charSequence3 = nj9Var2 != null ? nj9Var2.Y : charSequence3;
                    charSequence3.getClass();
                    charSequence = charSequence3;
                }
            }
            charSequence3 = str2;
            charSequence3.getClass();
            charSequence = charSequence3;
        } else {
            str2 = r1;
            j = 0;
            f = Float.MAX_VALUE;
            charSequence = str2;
        }
        if (list5.isEmpty() && list6.isEmpty() && tt3.o0(b89Var3.b.d, o69.c)) {
            charSequence2 = charSequence;
            if ((b89Var3.b.c & 1095216660480L) != j) {
            }
        } else {
            SpannableString spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
            if (tt3.o0(b89Var3.a.m, l49.c)) {
                spannableString.setSpan(pj.a, 0, str2.length(), 33);
            }
            bf6 bf6Var2 = b89Var3.c;
            if ((bf6Var2 == null || (ne6Var = bf6Var2.b) == null) ? false : ne6Var.a) {
                s76 s76Var = b89Var3.b;
                if (s76Var.f == null) {
                    float fG0 = s22.g0(s76Var.c, textSize, r02Var4);
                    if (!Float.isNaN(fG0)) {
                        spannableString.setSpan(new wi4(fG0), 0, spannableString.length(), 33);
                    }
                } else {
                    s76 s76Var2 = b89Var3.b;
                    aj4 aj4Var = s76Var2.f;
                    aj4Var = aj4Var == null ? aj4.d : aj4Var;
                    float fG02 = s22.g0(s76Var2.c, textSize, r02Var4);
                    if (!Float.isNaN(fG02)) {
                        int length3 = (spannableString.length() == 0 || rp8.f0(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                        int i18 = aj4Var.b;
                        i2 = 0;
                        spannableString.setSpan(new bj4(fG02, length3, (i18 & 1) > 0, (i18 & 16) > 0, aj4Var.a, aj4Var.c), 0, spannableString.length(), 33);
                    }
                    o69Var = b89Var3.b.d;
                    if (o69Var == null) {
                        long j5 = o69Var.a;
                        int i19 = i2;
                        long j6 = o69Var.b;
                        if ((e89.a(j5, hk8.h(i19)) && e89.a(j6, hk8.h(i19))) || (j5 & 1095216660480L) == j || (j6 & 1095216660480L) == j) {
                            list3 = list5;
                        } else {
                            long jB2 = e89.b(j5);
                            list3 = list5;
                            float fW02 = f89.a(jB2, 4294967296L) ? r02Var4.W0(j5) : f89.a(jB2, 8589934592L) ? e89.c(j5) * textSize : 0.0f;
                            long jB3 = e89.b(j6);
                            spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fW02), (int) Math.ceil(f89.a(jB3, 4294967296L) ? r02Var4.W0(j6) : f89.a(jB3, 8589934592L) ? e89.c(j6) * textSize : 0.0f)), 0, spannableString.length(), 33);
                        }
                        ArrayList arrayList4 = new ArrayList(list3.size());
                        int size3 = list3.size();
                        int i20 = 0;
                        while (i20 < size3) {
                            List list7 = list3;
                            bp bpVar = (bp) list7.get(i20);
                            Object obj4 = bpVar.a;
                            if (obj4 instanceof ke8) {
                                ke8 ke8Var3 = (ke8) obj4;
                                if (ke8Var3.f != null || ke8Var3.d != null || ke8Var3.c != null || ((ke8) obj4).e != null) {
                                    arrayList4.add(bpVar);
                                }
                            }
                            i20++;
                            list3 = list7;
                        }
                        List list8 = list3;
                        ke8 ke8Var4 = b89Var3.a;
                        aw2 aw2Var2 = ke8Var4.f;
                        ke8 ke8Var5 = (aw2Var2 == null && ke8Var4.d == null && ke8Var4.c == null && ke8Var4.e == null) ? null : new ke8(0L, 0L, ke8Var4.c, ke8Var4.d, ke8Var4.e, aw2Var2, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65475);
                        ds7 ds7Var = new ds7(spannableString, qjVar, (byte) 5);
                        if (arrayList4.size() > 1) {
                            int size4 = arrayList4.size();
                            int i21 = size4 * 2;
                            int[] iArr = new int[i21];
                            int size5 = arrayList4.size();
                            int i22 = 0;
                            while (i22 < size5) {
                                bp bpVar2 = (bp) arrayList4.get(i22);
                                iArr[i22] = bpVar2.b;
                                iArr[i22 + size4] = bpVar2.c;
                                i22++;
                                ke8Var5 = ke8Var5;
                            }
                            ke8 ke8Var6 = ke8Var5;
                            if (i21 > 1) {
                                Arrays.sort(iArr);
                            }
                            if (i21 == 0) {
                                w57.n("Array is empty.");
                                throw null;
                            }
                            int i23 = iArr[0];
                            int i24 = 0;
                            while (i24 < i21) {
                                int i25 = iArr[i24];
                                if (i25 == i23) {
                                    arrayList = arrayList4;
                                    i3 = i24;
                                    r02Var2 = r02Var4;
                                    i4 = i21;
                                } else {
                                    int size6 = arrayList4.size();
                                    i3 = i24;
                                    int i26 = 0;
                                    ke8 ke8VarC = ke8Var6;
                                    while (i26 < size6) {
                                        ArrayList arrayList5 = arrayList4;
                                        bp bpVar3 = (bp) arrayList4.get(i26);
                                        r02 r02Var5 = r02Var4;
                                        int i27 = bpVar3.b;
                                        int i28 = i21;
                                        int i29 = bpVar3.c;
                                        if (i27 != i29 && dp.b(i23, i25, i27, i29)) {
                                            ke8 ke8Var7 = (ke8) bpVar3.a;
                                            ke8VarC = ke8VarC != null ? ke8VarC.c(ke8Var7) : ke8Var7;
                                        }
                                        i26++;
                                        arrayList4 = arrayList5;
                                        i21 = i28;
                                        r02Var4 = r02Var5;
                                    }
                                    arrayList = arrayList4;
                                    r02Var2 = r02Var4;
                                    i4 = i21;
                                    if (ke8VarC != null) {
                                        ds7Var.d(ke8VarC, Integer.valueOf(i23), Integer.valueOf(i25));
                                    }
                                    i23 = i25;
                                }
                                i24 = i3 + 1;
                                arrayList4 = arrayList;
                                i21 = i4;
                                r02Var4 = r02Var2;
                            }
                        } else if (!arrayList4.isEmpty()) {
                            ke8 ke8Var8 = (ke8) ((bp) arrayList4.get(0)).a;
                            ds7Var.d(ke8Var5 != null ? ke8Var5.c(ke8Var8) : ke8Var8, Integer.valueOf(((bp) arrayList4.get(0)).b), Integer.valueOf(((bp) arrayList4.get(0)).c));
                        }
                        r02 r02Var6 = r02Var4;
                        int size7 = list8.size();
                        boolean z11 = false;
                        int i30 = 0;
                        while (i30 < size7) {
                            bp bpVar4 = (bp) list8.get(i30);
                            Object obj5 = bpVar4.a;
                            if (obj5 instanceof ke8) {
                                int i31 = bpVar4.b;
                                int i32 = bpVar4.c;
                                if (i31 < 0 || i31 >= spannableString.length() || i32 <= i31 || i32 > spannableString.length()) {
                                    i6 = size7;
                                    z4 = z11;
                                    cls = cls2;
                                    list4 = list6;
                                    r02Var3 = r02Var6;
                                    b89Var2 = b89Var3;
                                } else {
                                    ke8 ke8Var9 = (ke8) obj5;
                                    la0 la0Var2 = ke8Var9.i;
                                    l69 l69Var2 = ke8Var9.a;
                                    if (la0Var2 != null) {
                                        float f3 = la0Var2.a;
                                        if (Math.abs(f3) <= f && f3 != 0.0f) {
                                            spannableString.setSpan(new ma0(f3, (byte) 0), i31, i32, 33);
                                        }
                                    }
                                    s22.i0(spannableString, l69Var2.a(), i31, i32);
                                    nf0 nf0VarB = l69Var2.b();
                                    float fU = l69Var2.u();
                                    if (nf0VarB != null) {
                                        if (nf0VarB instanceof nb8) {
                                            s22.i0(spannableString, ((nb8) nf0VarB).a, i31, i32);
                                        } else {
                                            spannableString.setSpan(new c08((b08) nf0VarB, fU), i31, i32, 33);
                                        }
                                    }
                                    l49 l49Var = ke8Var9.m;
                                    if (l49Var != null) {
                                        int i33 = l49Var.a;
                                        i7 = 33;
                                        spannableString.setSpan(new m49((i33 | 1) == i33, (i33 | 2) == i33), i31, i32, 33);
                                    } else {
                                        i7 = 33;
                                    }
                                    s22.j0(spannableString, ke8Var9.b, r02Var6, i31, i32);
                                    r02Var3 = r02Var6;
                                    String str6 = ke8Var9.g;
                                    if (str6 != null) {
                                        i6 = size7;
                                        spannableString.setSpan(new dw2(str6, (byte) 0), i31, i32, i7);
                                    } else {
                                        i6 = size7;
                                    }
                                    m69 m69Var2 = ke8Var9.j;
                                    if (m69Var2 != null) {
                                        spannableString.setSpan(new ScaleXSpan(m69Var2.a), i31, i32, i7);
                                        spannableString.setSpan(new ma0(m69Var2.b, (byte) 1), i31, i32, i7);
                                    }
                                    s22.l0(spannableString, ke8Var9.k, i31, i32);
                                    long j7 = ke8Var9.l;
                                    if (j7 != 16) {
                                        spannableString.setSpan(new BackgroundColorSpan(k75.v0(j7)), i31, i32, 33);
                                    }
                                    g08 g08Var = ke8Var9.n;
                                    if (g08Var != null) {
                                        long j8 = g08Var.b;
                                        int iV0 = k75.v0(g08Var.a);
                                        cls = cls2;
                                        list4 = list6;
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32));
                                        z4 = z11;
                                        b89Var2 = b89Var3;
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L));
                                        float f4 = g08Var.c;
                                        m08 m08Var = new m08(fIntBitsToFloat, fIntBitsToFloat2, f4 == 0.0f ? Float.MIN_VALUE : f4, iV0);
                                        i8 = 33;
                                        spannableString.setSpan(m08Var, i31, i32, 33);
                                    } else {
                                        z4 = z11;
                                        cls = cls2;
                                        list4 = list6;
                                        i8 = 33;
                                        b89Var2 = b89Var3;
                                    }
                                    o92 o92Var = ke8Var9.p;
                                    if (o92Var != null) {
                                        spannableString.setSpan(new p92(o92Var), i31, i32, i8);
                                    }
                                    z11 = (f89.a(e89.b(ke8Var9.h), 4294967296L) || f89.a(e89.b(ke8Var9.h), 8589934592L)) ? true : z11;
                                }
                                z11 = z4;
                            }
                            i30++;
                            size7 = i6;
                            cls2 = cls;
                            b89Var3 = b89Var2;
                            r02Var6 = r02Var3;
                            list6 = list4;
                        }
                        Class<mh9> cls3 = cls2;
                        List list9 = list6;
                        r02 r02Var7 = r02Var6;
                        b89 b89Var4 = b89Var3;
                        if (z11) {
                            int size8 = list8.size();
                            int i34 = 0;
                            while (i34 < size8) {
                                bp bpVar5 = (bp) list8.get(i34);
                                yo yoVar = (yo) bpVar5.a;
                                if (yoVar instanceof ke8) {
                                    int i35 = bpVar5.b;
                                    int i36 = bpVar5.c;
                                    if (i35 < 0 || i35 >= spannableString.length() || i36 <= i35 || i36 > spannableString.length()) {
                                        i5 = size8;
                                    } else {
                                        long j9 = ((ke8) yoVar).h;
                                        long jB4 = e89.b(j9);
                                        i5 = size8;
                                        Object xc4Var = f89.a(jB4, 4294967296L) ? new xc4(r02Var7.W0(j9)) : f89.a(jB4, 8589934592L) ? new wc4(e89.c(j9)) : null;
                                        if (xc4Var != null) {
                                            spannableString.setSpan(xc4Var, i35, i36, 33);
                                        }
                                    }
                                }
                                i34++;
                                size8 = i5;
                            }
                        }
                        o69 o69Var2 = b89Var4.b.d;
                        if (o69Var2 != null) {
                            long j10 = o69Var2.a;
                            long jB5 = e89.b(j10);
                            if (f89.a(jB5, 4294967296L)) {
                                r02Var7.W0(j10);
                            } else if (f89.a(jB5, 8589934592L)) {
                                e89.c(j10);
                            }
                        }
                        int size9 = list8.size();
                        for (int i37 = 0; i37 < size9; i37++) {
                            Object obj6 = ((bp) list8.get(i37)).a;
                        }
                        charSequence2 = spannableString;
                        if (list9.size() > 0) {
                            bp bpVar6 = (bp) list9.get(0);
                            if (bpVar6.a != null) {
                                df5.b();
                                throw null;
                            }
                            for (Object obj7 : spannableString.getSpans(bpVar6.b, bpVar6.c, cls3)) {
                                spannableString.removeSpan((mh9) obj7);
                            }
                            throw null;
                        }
                    }
                }
                i2 = 0;
                o69Var = b89Var3.b.d;
                if (o69Var == null) {
                }
            }
        }
        this.l0 = charSequence2;
        this.m0 = new e74(charSequence2, this.k0, this.p0);
    }

    @Override // defpackage.q76
    public final boolean a() {
        z44 z44Var = this.n0;
        if (z44Var != null ? z44Var.I() : false) {
            return true;
        }
        if (!this.o0 && a52.G(this.Y)) {
            or1 or1Var = ud2.a;
            or1 or1Var2 = ud2.a;
            pj8 pj8VarJ = (pj8) or1Var2.Y;
            if (pj8VarJ == null) {
                if (qd2.d()) {
                    pj8VarJ = or1Var2.j();
                    or1Var2.Y = pj8VarJ;
                } else {
                    pj8VarJ = s38.r;
                }
            }
            if (((Boolean) pj8VarJ.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.q76
    public final float b() {
        e74 e74Var = this.m0;
        float f = e74Var.e;
        TextPaint textPaint = e74Var.b;
        if (!Float.isNaN(f)) {
            return e74Var.e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = e74Var.a;
        lineInstance.setText(new yw0(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, y06.p);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new ps3(i, next, 1));
            } else {
                ps3 ps3Var = (ps3) priorityQueue.peek();
                if (ps3Var != null && ps3Var.Y - ps3Var.X < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new ps3(i, next, 1));
                }
            }
            i = next;
        }
        float desiredWidth = 0.0f;
        if (!priorityQueue.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                ju1.p();
                return 0.0f;
            }
            ps3 ps3Var2 = (ps3) it.next();
            desiredWidth = Layout.getDesiredWidth(e74Var.b(), ps3Var2.X, ps3Var2.Y, textPaint);
            while (it.hasNext()) {
                ps3 ps3Var3 = (ps3) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(e74Var.b(), ps3Var3.X, ps3Var3.Y, textPaint));
            }
        }
        e74Var.e = desiredWidth;
        return desiredWidth;
    }

    @Override // defpackage.q76
    public final float c() {
        return this.m0.c();
    }
}
