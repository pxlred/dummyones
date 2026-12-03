package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sg9 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final xg9 f;
    public final String[] g;
    public final String h;
    public final String i;
    public final sg9 j;
    public final HashMap k;
    public final HashMap l;
    public ArrayList m;

    public sg9(String str, String str2, long j, long j2, xg9 xg9Var, String[] strArr, String str3, String str4, sg9 sg9Var) {
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = xg9Var;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        str3.getClass();
        this.h = str3;
        this.j = sg9Var;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public static sg9 a(String str) {
        return new sg9(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            jq1 jq1Var = new jq1();
            jq1Var.a = new SpannableStringBuilder();
            jq1Var.b = null;
            treeMap.put(str, jq1Var);
        }
        CharSequence charSequence = ((jq1) treeMap.get(str)).a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final sg9 b(int i) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (sg9) arrayList.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z) {
        String str = this.a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z || zEquals || (zEquals2 && this.i != null)) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i = 0; i < this.m.size(); i++) {
            ((sg9) this.m.get(i)).d(treeSet, z || zEquals);
        }
    }

    public final boolean f(long j) {
        long j2 = this.d;
        long j3 = this.e;
        if (j2 == -9223372036854775807L && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    public final void g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j) && "div".equals(this.a) && (str2 = this.i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i = 0; i < c(); i++) {
            b(i).g(j, str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(long j, Map map, HashMap map2, String str, TreeMap treeMap) {
        Iterator it;
        int i;
        sg9 sg9Var;
        int i2;
        xg9 xg9VarI;
        int i3;
        float f;
        int i4;
        int i5;
        int i6;
        Map map3 = map;
        if (f(j)) {
            String str2 = this.h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator it2 = this.l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map4 = this.k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    jq1 jq1Var = (jq1) treeMap.get(str4);
                    jq1Var.getClass();
                    vg9 vg9Var = (vg9) map2.get(str3);
                    vg9Var.getClass();
                    int i7 = vg9Var.j;
                    xg9 xg9VarI2 = lp8.i(this.f, this.g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) jq1Var.a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        jq1Var.a = spannableStringBuilder;
                        jq1Var.b = null;
                    }
                    if (xg9VarI2 != null) {
                        int i8 = xg9VarI2.h;
                        int i9 = 1;
                        if (((i8 == -1 && xg9VarI2.i == -1) ? -1 : (i8 == 1 ? (char) 1 : (char) 0) | (xg9VarI2.i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i10 = xg9VarI2.h;
                            if (i10 != -1) {
                                i6 = (i10 != i9 ? i9 : 0) | (xg9VarI2.i != i9 ? 2 : 0);
                                StyleSpan styleSpan = new StyleSpan(i6);
                                i = 33;
                                spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                            } else if (xg9VarI2.i == -1) {
                                i6 = -1;
                                i9 = 1;
                                StyleSpan styleSpan2 = new StyleSpan(i6);
                                i = 33;
                                spannableStringBuilder.setSpan(styleSpan2, iIntValue, iIntValue2, 33);
                            } else {
                                i9 = 1;
                                i6 = (i10 != i9 ? i9 : 0) | (xg9VarI2.i != i9 ? 2 : 0);
                                StyleSpan styleSpan22 = new StyleSpan(i6);
                                i = 33;
                                spannableStringBuilder.setSpan(styleSpan22, iIntValue, iIntValue2, 33);
                            }
                        } else {
                            i = 33;
                        }
                        if (xg9VarI2.f == i9) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i);
                        }
                        if (xg9VarI2.g == i9) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i);
                        }
                        if (xg9VarI2.c) {
                            if (!xg9VarI2.c) {
                                qi0.p("Font color has not been defined.");
                                return;
                            }
                            y12.D(spannableStringBuilder, new ForegroundColorSpan(xg9VarI2.b), iIntValue, iIntValue2);
                        }
                        if (xg9VarI2.e) {
                            if (!xg9VarI2.e) {
                                qi0.p("Background color has not been defined.");
                                return;
                            }
                            y12.D(spannableStringBuilder, new BackgroundColorSpan(xg9VarI2.d), iIntValue, iIntValue2);
                        }
                        if (xg9VarI2.a != null) {
                            y12.D(spannableStringBuilder, new TypefaceSpan(xg9VarI2.a), iIntValue, iIntValue2);
                        }
                        p49 p49Var = xg9VarI2.r;
                        if (p49Var != null) {
                            int i11 = p49Var.a;
                            if (i11 == -1) {
                                i11 = (i7 == 2 || i7 == 1) ? 3 : 1;
                                i5 = 1;
                            } else {
                                i5 = p49Var.b;
                            }
                            int i12 = p49Var.c;
                            if (i12 == -2) {
                                i12 = 1;
                            }
                            y12.D(spannableStringBuilder, new q49(i11, i5, i12), iIntValue, iIntValue2);
                        }
                        int i13 = xg9VarI2.m;
                        if (i13 == 2) {
                            sg9 sg9Var2 = this.j;
                            while (true) {
                                if (sg9Var2 == null) {
                                    sg9Var2 = null;
                                    break;
                                }
                                xg9 xg9VarI3 = lp8.i(sg9Var2.f, sg9Var2.g, map3);
                                if (xg9VarI3 != null && xg9VarI3.m == 1) {
                                    break;
                                } else {
                                    sg9Var2 = sg9Var2.j;
                                }
                            }
                            if (sg9Var2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(sg9Var2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        sg9Var = null;
                                        break;
                                    }
                                    sg9 sg9Var3 = (sg9) arrayDeque.pop();
                                    xg9 xg9VarI4 = lp8.i(sg9Var3.f, sg9Var3.g, map3);
                                    if (xg9VarI4 != null && xg9VarI4.m == 3) {
                                        sg9Var = sg9Var3;
                                        break;
                                    }
                                    for (int iC = sg9Var3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(sg9Var3.b(iC));
                                    }
                                }
                                if (sg9Var != null) {
                                    if (sg9Var.c() == 1) {
                                        i2 = 0;
                                        if (sg9Var.b(0).b != null) {
                                            String str5 = sg9Var.b(0).b;
                                            String str6 = ao9.a;
                                            xg9 xg9VarI5 = lp8.i(sg9Var.f, sg9Var.g, map3);
                                            int i14 = xg9VarI5 != null ? xg9VarI5.n : -1;
                                            if (i14 == -1 && (xg9VarI = lp8.i(sg9Var2.f, sg9Var2.g, map3)) != null) {
                                                i14 = xg9VarI.n;
                                            }
                                            spannableStringBuilder.setSpan(new mm7(str5, i14), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    r55.V("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                }
                                if (xg9VarI2.q == 1) {
                                    y12.D(spannableStringBuilder, new cf3(), iIntValue, iIntValue2);
                                }
                                i3 = xg9VarI2.j;
                                float f2 = 100.0f;
                                if (i3 != 1) {
                                    it = it2;
                                    f = 100.0f;
                                    y12.D(spannableStringBuilder, new AbsoluteSizeSpan((int) xg9VarI2.k, true), iIntValue, iIntValue2);
                                } else if (i3 == 2) {
                                    it = it2;
                                    f = 100.0f;
                                    y12.D(spannableStringBuilder, new RelativeSizeSpan(xg9VarI2.k), iIntValue, iIntValue2);
                                } else if (i3 != 3) {
                                    it = it2;
                                    f = 100.0f;
                                } else {
                                    float f3 = xg9VarI2.k / 100.0f;
                                    RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                    int length = relativeSizeSpanArr.length;
                                    int i15 = i2;
                                    float sizeChange = f3;
                                    int i16 = i15;
                                    while (i16 < length) {
                                        float f4 = f2;
                                        RelativeSizeSpan relativeSizeSpan = relativeSizeSpanArr[i16];
                                        Iterator it3 = it2;
                                        if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                            sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                        }
                                        if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) == iIntValue2) {
                                            i4 = i16;
                                            if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                                spannableStringBuilder.removeSpan(relativeSizeSpan);
                                            }
                                        } else {
                                            i4 = i16;
                                        }
                                        i16 = i4 + 1;
                                        f2 = f4;
                                        it2 = it3;
                                    }
                                    it = it2;
                                    f = f2;
                                    spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                                }
                                if (!"p".equals(this.a)) {
                                    float f5 = xg9VarI2.s;
                                    if (f5 != Float.MAX_VALUE) {
                                        jq1Var.q = (f5 * (-90.0f)) / f;
                                    }
                                    Layout.Alignment alignment = xg9VarI2.o;
                                    if (alignment != null) {
                                        jq1Var.c = alignment;
                                    }
                                    Layout.Alignment alignment2 = xg9VarI2.p;
                                    if (alignment2 != null) {
                                        jq1Var.d = alignment2;
                                    }
                                }
                            }
                        } else if (i13 == 3 || i13 == 4) {
                            spannableStringBuilder.setSpan(new n02(), iIntValue, iIntValue2, 33);
                        }
                        i2 = 0;
                        if (xg9VarI2.q == 1) {
                        }
                        i3 = xg9VarI2.j;
                        float f22 = 100.0f;
                        if (i3 != 1) {
                        }
                        if (!"p".equals(this.a)) {
                        }
                    }
                    it2 = it;
                }
                it = it2;
                it2 = it;
            }
            int i17 = 0;
            while (i17 < c()) {
                b(i17).h(j, map3, map2, str3, treeMap);
                i17++;
                map3 = map;
            }
        }
    }

    public final void i(long j, boolean z, String str, TreeMap treeMap) {
        HashMap map = this.k;
        map.clear();
        HashMap map2 = this.l;
        map2.clear();
        String str2 = this.a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.c && z) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((jq1) entry.getValue()).a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i = 0; i < c(); i++) {
                b(i).i(j, z || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((jq1) entry2.getValue()).a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
