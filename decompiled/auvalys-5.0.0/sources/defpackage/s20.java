package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s20 {
    public static final Set h = rt.i1(new String[]{"over-ear", "in-ear", "on-ear", "earbud", "earbuds", "headphones", "iems"});
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public s20(String str) {
        String strQ0;
        this.a = str;
        List listR0 = rp8.r0(str, new char[]{'/'});
        String string = rp8.D0(rp8.n0((String) i81.R0(listR0), " ParametricEQ.txt")).toString();
        this.b = string;
        this.c = s55.P(string);
        String str2 = (String) (1 < listR0.size() ? listR0.get(1) : "");
        this.d = str2;
        int size = listR0.size() - 2;
        Iterator it = i81.A0(listR0.subList(2, size < 2 ? 2 : size)).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((xh7) it).Y;
            if (listIterator.hasPrevious()) {
                String str3 = (String) listIterator.previous();
                if (!rp8.S(str3, '_')) {
                    List listR02 = rp8.r0(str3, new char[]{' '});
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listR02) {
                        String str4 = (String) obj;
                        if (str4.length() > 0) {
                            String lowerCase = str4.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (!h.contains(lowerCase)) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        strQ0 = i81.Q0(arrayList, " ", null, null, null, 62);
                        break;
                    }
                }
            } else {
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                strQ0 = (lowerCase2.equals("headphone.com legacy") || lowerCase2.equals("innerfidelity")) ? "HMS II.3" : null;
            }
        }
        this.e = strQ0;
        this.f = rp8.R(this.b, "ANC", false);
        this.g = rp8.R(this.b, "velour", true);
    }
}
