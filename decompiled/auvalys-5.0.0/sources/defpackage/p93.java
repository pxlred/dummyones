package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p93 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;

    public /* synthetic */ p93(List list, byte b) {
        this.X = b;
        this.Y = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        Object next;
        g76 g76Var;
        Object next2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                y76.h(list, (lf1) obj, o42.t0(7));
                return dj9Var;
            case 1:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        v13 v13Var = (v13) list.get(i);
                        int iHashCode = Long.hashCode(b33Var.U);
                        ff1.l.getClass();
                        gs0 gs0Var = t.L0;
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(gs0Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                        v13Var.l(b33Var, 0);
                        b33Var.q(true);
                    }
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 2:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    n62.l(list.size(), 0, b33Var2, null);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 3:
                ((Integer) obj2).getClass();
                ps7.v(list, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 4:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                charSequence.getClass();
                if (list.size() == 1) {
                    String str = (String) i81.h1(list);
                    int iC0 = rp8.c0(charSequence, str, iIntValue3, false, 4);
                    g76Var = iC0 < 0 ? null : new g76(Integer.valueOf(iC0), str);
                } else {
                    if (iIntValue3 < 0) {
                        iIntValue3 = 0;
                    }
                    ps3 ps3Var = new ps3(iIntValue3, charSequence.length(), 1);
                    boolean z = charSequence instanceof String;
                    int i2 = ps3Var.Z;
                    int i3 = ps3Var.Y;
                    if (z) {
                        if ((i2 > 0 && iIntValue3 <= i3) || (i2 < 0 && i3 <= iIntValue3)) {
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        String str2 = (String) next2;
                                        if (str2.regionMatches(0, (String) charSequence, iIntValue3, str2.length())) {
                                        }
                                    } else {
                                        next2 = null;
                                    }
                                }
                                String str3 = (String) next2;
                                if (str3 != null) {
                                    g76Var = new g76(Integer.valueOf(iIntValue3), str3);
                                } else if (iIntValue3 != i3) {
                                    iIntValue3 += i2;
                                }
                            }
                        }
                    } else if ((i2 > 0 && iIntValue3 <= i3) || (i2 < 0 && i3 <= iIntValue3)) {
                        int i4 = iIntValue3;
                        while (true) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    String str4 = (String) next;
                                    if (rp8.l0(str4, 0, charSequence, i4, str4.length(), false)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            String str5 = (String) next;
                            if (str5 != null) {
                                g76Var = new g76(Integer.valueOf(i4), str5);
                            } else if (i4 != i3) {
                                i4 += i2;
                            }
                        }
                    }
                }
                if (g76Var != null) {
                    return new g76(g76Var.X, Integer.valueOf(((String) g76Var.Y).length()));
                }
                return null;
            default:
                ((Integer) obj2).getClass();
                eh9.f(list, (lf1) obj, o42.t0(1));
                return dj9Var;
        }
    }

    public /* synthetic */ p93(List list, int i, byte b) {
        this.X = b;
        this.Y = list;
    }
}
