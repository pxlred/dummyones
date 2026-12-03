package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cp implements CharSequence {
    public static final ya4 i0 = yo7.a;
    public final List X;
    public final String Y;
    public final ArrayList Z;
    public final ArrayList h0;

    public cp(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.X = list;
        this.Y = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                bp bpVar = (bp) list.get(i);
                Object obj = bpVar.a;
                if (obj instanceof ke8) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(bpVar);
                } else if (obj instanceof s76) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(bpVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.Z = arrayList;
        this.h0 = arrayList2;
        List listK1 = arrayList2 != null ? i81.k1(arrayList2, new vv2((byte) 9)) : null;
        if (listK1 == null || listK1.isEmpty()) {
            return;
        }
        int i2 = ((bp) i81.J0(listK1)).c;
        xp5 xp5Var = is3.a;
        xp5 xp5Var2 = new xp5(1);
        xp5Var2.a(i2);
        int size2 = listK1.size();
        for (int i3 = 1; i3 < size2; i3++) {
            bp bpVar2 = (bp) listK1.get(i3);
            while (true) {
                if (xp5Var2.b == 0) {
                    break;
                }
                int iD = xp5Var2.d();
                if (bpVar2.b >= iD) {
                    xp5Var2.f(xp5Var2.b - 1);
                } else {
                    int i4 = bpVar2.c;
                    if (i4 > iD) {
                        hq3.a("Paragraph overlap not allowed, end " + i4 + " should be less than or equal to " + iD);
                    }
                }
            }
            xp5Var2.a(bpVar2.c);
        }
    }

    public final List a(int i) {
        List list = this.X;
        if (list == null) {
            return ge2.X;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            bp bpVar = (bp) obj;
            if ((bpVar.a instanceof nj4) && dp.b(0, i, bpVar.b, bpVar.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final cp b(h13 h13Var) {
        ap apVar = new ap(this);
        ArrayList arrayList = apVar.Z;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bp bpVar = (bp) h13Var.b(((zo) arrayList.get(i)).a(Integer.MIN_VALUE));
            arrayList.set(i, new zo(bpVar.a, bpVar.b, bpVar.c, bpVar.d));
        }
        return apVar.h();
    }

    @Override // java.lang.CharSequence
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final cp subSequence(int i, int i2) {
        if (i > i2) {
            hq3.a("start (" + i + ") should be less or equal to end (" + i2 + ")");
        }
        String str = this.Y;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        cp cpVar = dp.a;
        if (i > i2) {
            hq3.a("start (" + i + ") should be less than or equal to end (" + i2 + ")");
        }
        List list = this.X;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                bp bpVar = (bp) list.get(i3);
                int i4 = bpVar.b;
                int i5 = bpVar.c;
                if (dp.b(i, i2, i4, i5)) {
                    arrayList2.add(new bp(bpVar.a, Math.max(i, bpVar.b) - i, Math.min(i2, i5) - i, bpVar.d));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new cp(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.Y.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp)) {
            return false;
        }
        cp cpVar = (cp) obj;
        return tt3.o0(this.Y, cpVar.Y) && tt3.o0(this.X, cpVar.X);
    }

    public final int hashCode() {
        int iHashCode = this.Y.hashCode() * 31;
        List list = this.X;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.Y.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.Y;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public cp(String str, List list, List list2) {
        cp cpVar = dp.a;
        if (list.isEmpty() && list2.isEmpty()) {
            list = null;
        } else if (!list2.isEmpty()) {
            if (list.isEmpty()) {
                list = list2;
            } else {
                ArrayList arrayList = new ArrayList(list2.size() + list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add((bp) list.get(i));
                }
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList.add((bp) list2.get(i2));
                }
                list = arrayList;
            }
        }
        this(list, str);
    }

    public /* synthetic */ cp(String str) {
        this(str, ge2.X);
    }

    public cp(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
