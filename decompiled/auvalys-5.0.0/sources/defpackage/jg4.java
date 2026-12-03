package defpackage;

import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jg4 extends vt8 implements a23 {
    public /* synthetic */ g76 i0;
    public /* synthetic */ fc j0;
    public /* synthetic */ g76 k0;
    public /* synthetic */ boolean l0;
    public /* synthetic */ String m0;

    public jg4(ek1 ek1Var) {
        super(6, ek1Var);
    }

    @Override // defpackage.a23
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        jg4 jg4Var = new jg4((ek1) serializable);
        jg4Var.i0 = (g76) obj;
        jg4Var.j0 = (fc) obj2;
        jg4Var.k0 = (g76) obj3;
        jg4Var.l0 = zBooleanValue;
        jg4Var.m0 = (String) obj5;
        return jg4Var.q(dj9.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0176 A[PHI: r12
      0x0176: PHI (r12v6 java.lang.String) = (r12v3 java.lang.String), (r12v34 java.lang.String) binds: [B:61:0x0180, B:55:0x0173] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01df  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        String str;
        ArrayList arrayList;
        Comparator d12Var;
        Object ecVar;
        boolean z;
        int i;
        x42 x42Var;
        x42 x42Var2;
        long j;
        Long l;
        long jLongValue;
        String str2;
        String str3;
        Long l2;
        int i2;
        x42 x42Var3;
        Integer num;
        g76 g76Var = this.i0;
        fc fcVar = this.j0;
        g76 g76Var2 = this.k0;
        boolean z2 = this.l0;
        String str4 = this.m0;
        x32.R(obj);
        List list = (List) g76Var.X;
        List list2 = (List) g76Var.Y;
        cd cdVar = (cd) g76Var2.X;
        boolean zBooleanValue = ((Boolean) g76Var2.Y).booleanValue();
        int iG0 = r65.g0(j81.r0(list, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (Object obj2 : list) {
            linkedHashMap.put(((dc) obj2).a, obj2);
        }
        int iG02 = r65.g0(j81.r0(list2, 10));
        if (iG02 < 16) {
            iG02 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG02);
        for (Object obj3 : list2) {
            linkedHashMap2.put(((nd) obj3).a, obj3);
        }
        int iOrdinal = fcVar.ordinal();
        if (iOrdinal == 0) {
            str = null;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : list) {
                if (((dc) obj4).i != null) {
                    arrayList2.add(obj4);
                }
            }
            arrayList = new ArrayList(j81.r0(arrayList2, 10));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj5 = arrayList2.get(i3);
                i3++;
                arrayList.add(((dc) obj5).a);
            }
        } else if (iOrdinal == 1) {
            str = null;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj6 : list2) {
                if (((nd) obj6).k > 0) {
                    arrayList3.add(obj6);
                }
            }
            ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj7 = arrayList3.get(i4);
                i4++;
                arrayList4.add(((nd) obj7).a);
            }
            arrayList = arrayList4;
        } else {
            if (iOrdinal != 2) {
                k91.d();
                return null;
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj8 : list) {
                if (((dc) obj8).k) {
                    arrayList5.add(obj8);
                }
            }
            str = null;
            arrayList = new ArrayList(j81.r0(arrayList5, 10));
            int size3 = arrayList5.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj9 = arrayList5.get(i5);
                i5++;
                arrayList.add(((dc) obj9).a);
            }
        }
        String strA = j39.a(str4);
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj10 = arrayList.get(i6);
            int i7 = i6 + 1;
            String str5 = (String) obj10;
            dc dcVar = (dc) linkedHashMap.get(str5);
            nd ndVar = (nd) linkedHashMap2.get(str5);
            if (dcVar == null || (str = dcVar.b) == null) {
                String str6 = ndVar != null ? ndVar.b : str;
                if (str6 == null) {
                    ecVar = str;
                    z = zBooleanValue;
                    i = i7;
                } else {
                    String str7 = str6;
                    z = zBooleanValue;
                    int iMax = Math.max((dcVar == null || (num = dcVar.h) == null) ? 0 : num.intValue(), ndVar != null ? ndVar.f : 0);
                    x42 x42Var4 = x42.X;
                    if (ndVar == null || (i2 = ndVar.f) == 0) {
                        x42Var = x42Var4;
                    } else {
                        x42Var = x42Var4;
                        if (ndVar.m > 0) {
                            x42Var3 = x42.Y;
                        } else if (ndVar.l >= i2) {
                            x42Var3 = x42.h0;
                        }
                        x42Var2 = x42Var3;
                        if (ig4.a[fcVar.ordinal()] != 2) {
                            if (ndVar != null && (l2 = ndVar.j) != null) {
                                jLongValue = l2.longValue();
                                i = i7;
                                j = jLongValue;
                            }
                            i = i7;
                            j = 0;
                        } else if (dcVar != null && (l = dcVar.i) != null) {
                            jLongValue = l.longValue();
                            i = i7;
                            j = jLongValue;
                        } else if (dcVar != null) {
                            i = i7;
                            j = dcVar.j;
                        } else {
                            i = i7;
                            j = 0;
                        }
                        if (dcVar != null || (str2 = dcVar.c) == null) {
                            str2 = ndVar == null ? ndVar.c : str;
                            if (str2 == null) {
                                str2 = "";
                            }
                            String str8 = str2;
                            if (dcVar != null && (str = dcVar.f) != null) {
                                str3 = str;
                            } else if (ndVar == null) {
                                String str9 = ndVar.e;
                                str3 = str9;
                                ecVar = new ec(str5, str7, str8, str3, dcVar != null ? dcVar.e : str, iMax, ndVar != null ? ndVar.g : 0L, ndVar != null ? ndVar.h : 0L, ndVar != null && ndVar.i, (dcVar == null ? dcVar.i : str) == null, j, dcVar == null ? dcVar.j : 0L, x42Var2);
                            } else {
                                str3 = str;
                                if (ndVar != null) {
                                    ecVar = new ec(str5, str7, str8, str3, dcVar != null ? dcVar.e : str, iMax, ndVar != null ? ndVar.g : 0L, ndVar != null ? ndVar.h : 0L, ndVar != null && ndVar.i, (dcVar == null ? dcVar.i : str) == null, j, dcVar == null ? dcVar.j : 0L, x42Var2);
                                }
                            }
                        } else {
                            if (rp8.e0(str2)) {
                                str2 = str;
                            }
                            if (str2 == null) {
                            }
                            String str82 = str2;
                            if (dcVar != null) {
                                if (ndVar == null) {
                                }
                            }
                        }
                    }
                    x42Var2 = x42Var;
                    if (ig4.a[fcVar.ordinal()] != 2) {
                    }
                    if (dcVar != null) {
                        if (ndVar == null) {
                        }
                        if (str2 == null) {
                        }
                        String str822 = str2;
                        if (dcVar != null) {
                        }
                    }
                }
            }
            if (ecVar != null) {
                arrayList6.add(ecVar);
            }
            i6 = i;
            zBooleanValue = z;
        }
        boolean z3 = zBooleanValue;
        ArrayList arrayList7 = new ArrayList();
        int size5 = arrayList6.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj11 = arrayList6.get(i8);
            i8++;
            ec ecVar2 = (ec) obj11;
            if (!z2 || !ecVar2.i) {
                if (str4.length() != 0) {
                    Collator collator = j39.a;
                    if (j39.b(ecVar2.b, strA) || j39.b(ecVar2.c, strA)) {
                    }
                }
                arrayList7.add(obj11);
            }
        }
        switch (cdVar.ordinal()) {
            case 0:
                d12Var = new d12((byte) 13);
                break;
            case 1:
                d12Var = new tg((byte) 18);
                break;
            case 2:
                d12Var = new cd1(new tg((byte) 19), new dd1(new o84((byte) 9), (byte) 1));
                break;
            case 3:
                d12Var = new d12((byte) 14);
                break;
            case 4:
                d12Var = new d12((byte) 15);
                break;
            case 5:
                d12Var = new d12((byte) 16);
                break;
            case 6:
                d12Var = new d12((byte) 17);
                break;
            default:
                k91.d();
                return str;
        }
        if (z3) {
            d12Var = d12Var.reversed();
        }
        d12Var.getClass();
        return new cg4(i81.k1(arrayList7, d12Var), str4, fcVar);
    }
}
