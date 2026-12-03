package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pw4 extends vt8 implements h13 {
    public ArrayList i0;
    public HashMap j0;
    public HashMap k0;
    public byte l0;
    public final /* synthetic */ List m0;
    public final /* synthetic */ vb8 n0;
    public final /* synthetic */ List o0;
    public final /* synthetic */ ArrayList p0;
    public final /* synthetic */ sw4 q0;
    public final /* synthetic */ Map r0;
    public final /* synthetic */ yc7 s0;
    public final /* synthetic */ Map t0;
    public final /* synthetic */ long u0;
    public final /* synthetic */ LinkedHashMap v0;
    public final /* synthetic */ Map w0;
    public final /* synthetic */ jv4 x0;
    public final /* synthetic */ AuvalysDatabase y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw4(List list, vb8 vb8Var, List list2, ArrayList arrayList, sw4 sw4Var, Map map, yc7 yc7Var, Map map2, long j, LinkedHashMap linkedHashMap, Map map3, jv4 jv4Var, AuvalysDatabase auvalysDatabase, ek1 ek1Var) {
        super(1, ek1Var);
        this.m0 = list;
        this.n0 = vb8Var;
        this.o0 = list2;
        this.p0 = arrayList;
        this.q0 = sw4Var;
        this.r0 = map;
        this.s0 = yc7Var;
        this.t0 = map2;
        this.u0 = j;
        this.v0 = linkedHashMap;
        this.w0 = map3;
        this.x0 = jv4Var;
        this.y0 = auvalysDatabase;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        jv4 jv4Var = this.x0;
        AuvalysDatabase auvalysDatabase = this.y0;
        return new pw4(this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, jv4Var, auvalysDatabase, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03d0 A[PHI: r1 r4 r36 r37
      0x03d0: PHI (r1v10 java.util.HashMap) = (r1v9 java.util.HashMap), (r1v17 java.util.HashMap) binds: [B:127:0x03cd, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x03d0: PHI (r4v3 java.util.HashMap) = (r4v2 java.util.HashMap), (r4v13 java.util.HashMap) binds: [B:127:0x03cd, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x03d0: PHI (r36v3 com.auvalys.music.core.db.AuvalysDatabase) = (r36v2 com.auvalys.music.core.db.AuvalysDatabase), (r36v6 com.auvalys.music.core.db.AuvalysDatabase) binds: [B:127:0x03cd, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x03d0: PHI (r37v3 dj9) = (r37v2 dj9), (r37v6 dj9) binds: [B:127:0x03cd, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0402 A[PHI: r1 r36 r37
      0x0402: PHI (r1v11 java.util.HashMap) = (r1v10 java.util.HashMap), (r1v18 java.util.HashMap) binds: [B:133:0x03ff, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0402: PHI (r36v4 com.auvalys.music.core.db.AuvalysDatabase) = (r36v3 com.auvalys.music.core.db.AuvalysDatabase), (r36v7 com.auvalys.music.core.db.AuvalysDatabase) binds: [B:133:0x03ff, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0402: PHI (r37v4 dj9) = (r37v3 dj9), (r37v7 dj9) binds: [B:133:0x03ff, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0434 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027d  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objD;
        ArrayList arrayList;
        AuvalysDatabase auvalysDatabase;
        dj9 dj9Var;
        HashMap map;
        HashMap map2;
        ArrayList arrayList2;
        long j;
        boolean z;
        LinkedHashMap linkedHashMap;
        String str;
        String str2;
        String str3;
        String str4;
        xb8 xb8VarA;
        xb8 xb8Var;
        boolean zContainsKey;
        String str5;
        bu buVarA;
        Object objV;
        Object objV2;
        Object objV3;
        byte b = this.l0;
        jm1 jm1Var = jm1.X;
        AuvalysDatabase auvalysDatabase2 = this.y0;
        vb8 vb8Var = this.n0;
        ArrayList arrayList3 = this.p0;
        dj9 dj9Var2 = dj9.a;
        List list = this.m0;
        if (b == 0) {
            x32.R(obj);
            ArrayList arrayList4 = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList4.add((String) arrayList3.get(((Number) it.next()).intValue()));
            }
            this.l0 = (byte) 1;
            objD = vb8Var.d(arrayList4, this);
            if (objD != jm1Var) {
            }
        }
        if (b != 1) {
            if (b == 2) {
                map2 = this.k0;
                map = this.j0;
                arrayList = this.i0;
                x32.R(obj);
                auvalysDatabase = auvalysDatabase2;
                dj9Var = dj9Var2;
                arrayList2 = null;
                this.i0 = arrayList2;
                this.j0 = map;
                this.k0 = map2;
                this.l0 = (byte) 3;
                jv4 jv4Var = this.x0;
                objV = sd0.V(this, new ac4(jv4Var, arrayList, (byte) 8), jv4Var.a, false, true);
                if (objV != jm1Var) {
                    objV = dj9Var;
                }
                if (objV != jm1Var) {
                    au auVarN = auvalysDatabase.n();
                    Collection collectionValues = map.values();
                    collectionValues.getClass();
                    List listS1 = i81.s1(collectionValues);
                    this.i0 = null;
                    this.j0 = null;
                    this.k0 = map2;
                    this.l0 = (byte) 4;
                    objV2 = sd0.V(this, new y(auVarN, listS1, (byte) 24), auVarN.a, false, true);
                    if (objV2 != jm1Var) {
                    }
                    if (objV2 != jm1Var) {
                    }
                }
            }
            if (b != 3) {
                if (b != 4) {
                    if (b == 5) {
                        x32.R(obj);
                        return dj9Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                map2 = this.k0;
                x32.R(obj);
                auvalysDatabase = auvalysDatabase2;
                dj9Var = dj9Var2;
                cc ccVarM = auvalysDatabase.m();
                Collection collectionValues2 = map2.values();
                collectionValues2.getClass();
                List listS12 = i81.s1(collectionValues2);
                this.i0 = null;
                this.j0 = null;
                this.k0 = null;
                this.l0 = (byte) 5;
                objV3 = sd0.V(this, new y(ccVarM, listS12, (byte) 13), ccVarM.a, false, true);
                if (objV3 != jm1Var) {
                    objV3 = dj9Var;
                }
                return objV3 != jm1Var ? jm1Var : dj9Var;
            }
            map2 = this.k0;
            map = this.j0;
            x32.R(obj);
            auvalysDatabase = auvalysDatabase2;
            dj9Var = dj9Var2;
            au auVarN2 = auvalysDatabase.n();
            Collection collectionValues3 = map.values();
            collectionValues3.getClass();
            List listS13 = i81.s1(collectionValues3);
            this.i0 = null;
            this.j0 = null;
            this.k0 = map2;
            this.l0 = (byte) 4;
            objV2 = sd0.V(this, new y(auVarN2, listS13, (byte) 24), auVarN2.a, false, true);
            if (objV2 != jm1Var) {
                objV2 = dj9Var;
            }
            if (objV2 != jm1Var) {
                cc ccVarM2 = auvalysDatabase.m();
                Collection collectionValues22 = map2.values();
                collectionValues22.getClass();
                List listS122 = i81.s1(collectionValues22);
                this.i0 = null;
                this.j0 = null;
                this.k0 = null;
                this.l0 = (byte) 5;
                objV3 = sd0.V(this, new y(ccVarM2, listS122, (byte) 13), ccVarM2.a, false, true);
                if (objV3 != jm1Var) {
                }
                if (objV3 != jm1Var) {
                }
            }
        }
        x32.R(obj);
        objD = obj;
        Iterable iterable = (Iterable) objD;
        int iG0 = r65.g0(j81.r0(iterable, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG0);
        for (Object obj2 : iterable) {
            linkedHashMap2.put(((xb8) obj2).a, obj2);
        }
        ArrayList arrayList5 = new ArrayList(list.size());
        arrayList = new ArrayList(list.size());
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            jw4 jw4Var = (jw4) this.o0.get(iIntValue);
            Object obj3 = arrayList3.get(iIntValue);
            obj3.getClass();
            String str6 = (String) obj3;
            String str7 = jw4Var.j;
            String str8 = jw4Var.i;
            AuvalysDatabase auvalysDatabase3 = auvalysDatabase2;
            String str9 = jw4Var.b;
            String str10 = jw4Var.j;
            dj9 dj9Var3 = dj9Var2;
            long j2 = jw4Var.g;
            String str11 = jw4Var.k;
            String strC = sw4.c(str7);
            String strA = sw4.a(jw4Var);
            xb8 xb8Var2 = (xb8) linkedHashMap2.get(str6);
            ArrayList arrayList6 = arrayList3;
            kv4 kv4Var = (kv4) this.r0.get(str6);
            if (xb8Var2 == null || kv4Var == null) {
                j = j2;
            } else {
                j = j2;
                if (kv4Var.g == jw4Var.f) {
                    int i = kv4Var.h;
                    int i2 = (int) (j / 1000);
                    if (i2 < 1) {
                        i2 = 1;
                    }
                    z = i == i2;
                }
                if (xb8Var2 != null) {
                    this.s0.X++;
                    String str12 = strA != null ? str11 : null;
                    linkedHashMap = linkedHashMap2;
                    int i3 = (int) (j / 1000);
                    if (i3 < 1) {
                        i3 = 1;
                    }
                    xb8Var = new xb8(str6, str8, str10, strC, strA, str12, new Integer(i3), str9, false, false, null, new Long(jw4Var.o), str9, false, false, false, 489216);
                    str2 = str10;
                    str = strC;
                    str3 = strA;
                    str4 = str9;
                } else {
                    linkedHashMap = linkedHashMap2;
                    str = strC;
                    str2 = str10;
                    str3 = strA;
                    str4 = str9;
                    if (z) {
                        String str13 = xb8Var2.c;
                        if (rp8.e0(str13)) {
                            str13 = str2;
                        }
                        String str14 = xb8Var2.d;
                        String str15 = rp8.e0(str14) ? str : str14;
                        String str16 = xb8Var2.e;
                        String str17 = str16 == null ? str3 : str16;
                        String str18 = xb8Var2.f;
                        xb8VarA = xb8.a(xb8Var2, null, str13, str15, str17, str18 == null ? str3 != null ? str11 : null : str18, null, str4, false, false, null, null, str4, false, false, false, 491331);
                    } else {
                        String str19 = str3 != null ? str11 : null;
                        int i4 = (int) (j / 1000);
                        if (i4 < 1) {
                            i4 = 1;
                        }
                        xb8VarA = xb8.a(xb8Var2, str8, str2, str, str3, str19, new Integer(i4), str4, false, false, null, null, str4, false, false, false, 491265);
                        str2 = str2;
                    }
                    xb8Var = xb8VarA;
                }
                arrayList5.add(xb8Var);
                String str20 = str2;
                int i5 = (int) (j / 1000);
                arrayList.add(new kv4(str6, jw4Var.a, str4, jw4Var.d, jw4Var.e, jw4Var.c, jw4Var.f, i5 >= 1 ? 1 : i5, jw4Var.h, null));
                zContainsKey = map3.containsKey(str);
                Map map5 = this.t0;
                if (!zContainsKey) {
                    bu buVar = (bu) map5.get(str);
                    long j3 = this.u0;
                    map3.put(str, buVar != null ? bu.a(buVar, str20, null, false, null, j3, false, 93) : new bu(str, str20, null, false, null, j3, false, 92));
                }
                if (str3 == null && !map4.containsKey(str3)) {
                    qw4 qw4Var = (qw4) q65.h0(str3, this.v0);
                    String strC2 = sw4.c(qw4Var.b);
                    if (map3.containsKey(strC2) || strC2.equals(str)) {
                        str5 = strC2;
                    } else {
                        bu buVar2 = (bu) map5.get(strC2);
                        String str21 = qw4Var.b;
                        long j4 = this.u0;
                        if (buVar2 != null) {
                            buVarA = bu.a(buVar2, str21, null, false, null, j4, false, 93);
                            str5 = strC2;
                        } else {
                            bu buVar3 = new bu(strC2, str21, null, false, null, j4, false, 92);
                            str5 = strC2;
                            buVarA = buVar3;
                        }
                        map3.put(str5, buVarA);
                    }
                    dc dcVar = (dc) this.w0.get(str3);
                    map4.put(str3, dc.a(dcVar == null ? new dc(str3, qw4Var.a, null, null, null, null, null, null, null, 0L, false, 2044) : dcVar, qw4Var.a, qw4Var.b, str5, qw4Var.c, qw4Var.d, null, null, null, this.u0, 1473));
                }
                linkedHashMap2 = linkedHashMap;
                auvalysDatabase2 = auvalysDatabase3;
                dj9Var2 = dj9Var3;
                arrayList3 = arrayList6;
            }
            if (xb8Var2 != null) {
            }
            arrayList5.add(xb8Var);
            String str202 = str2;
            int i52 = (int) (j / 1000);
            arrayList.add(new kv4(str6, jw4Var.a, str4, jw4Var.d, jw4Var.e, jw4Var.c, jw4Var.f, i52 >= 1 ? 1 : i52, jw4Var.h, null));
            zContainsKey = map3.containsKey(str);
            Map map52 = this.t0;
            if (!zContainsKey) {
            }
            if (str3 == null) {
            }
            linkedHashMap2 = linkedHashMap;
            auvalysDatabase2 = auvalysDatabase3;
            dj9Var2 = dj9Var3;
            arrayList3 = arrayList6;
        }
        auvalysDatabase = auvalysDatabase2;
        dj9Var = dj9Var2;
        this.i0 = arrayList;
        this.j0 = map3;
        this.k0 = map4;
        this.l0 = (byte) 2;
        Object objV4 = sd0.V(this, new y97(vb8Var, arrayList5, (byte) 26), vb8Var.a, false, true);
        if (objV4 != jm1Var) {
            objV4 = dj9Var;
        }
        if (objV4 != jm1Var) {
            map = map3;
            map2 = map4;
            arrayList2 = null;
            this.i0 = arrayList2;
            this.j0 = map;
            this.k0 = map2;
            this.l0 = (byte) 3;
            jv4 jv4Var2 = this.x0;
            objV = sd0.V(this, new ac4(jv4Var2, arrayList, (byte) 8), jv4Var2.a, false, true);
            if (objV != jm1Var) {
            }
            if (objV != jm1Var) {
            }
        }
    }
}
