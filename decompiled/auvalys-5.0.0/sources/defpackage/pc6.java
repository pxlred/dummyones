package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pc6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public Object j0;
    public Object k0;
    public byte l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public Object p0;
    public Object q0;
    public Object r0;
    public Object s0;
    public Object t0;
    public Object u0;
    public Object v0;
    public Object w0;
    public Object x0;
    public final /* synthetic */ Object y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc6(h13 h13Var, p97 p97Var, bq bqVar, Context context, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, zq5 zq5Var5, pj8 pj8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = h13Var;
        this.q0 = p97Var;
        this.r0 = bqVar;
        this.s0 = context;
        this.t0 = zq5Var;
        this.u0 = zq5Var2;
        this.v0 = zq5Var3;
        this.w0 = zq5Var4;
        this.x0 = zq5Var5;
        this.y0 = pj8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((pc6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.y0;
        switch (b) {
            case 0:
                pc6 pc6Var = new pc6((qc6) obj2, ek1Var);
                pc6Var.k0 = obj;
                return pc6Var;
            default:
                pc6 pc6Var2 = new pc6((h13) this.p0, (p97) this.q0, (bq) this.r0, (Context) this.s0, (zq5) this.t0, (zq5) this.u0, (zq5) this.v0, (zq5) this.w0, (zq5) this.x0, (pj8) obj2, ek1Var);
                pc6Var2.o0 = obj;
                return pc6Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x0478, code lost:
    
        if (r0 != r3) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a2, code lost:
    
        if (r0 == r3) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0210, code lost:
    
        if (r0 == r3) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:196:0x05b1, B:206:0x05ca], limit reached: 341 */
    /* JADX WARN: Path cross not found for [B:206:0x05ca, B:196:0x05b1], limit reached: 341 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x056d A[LOOP:7: B:185:0x0567->B:187:0x056d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0687 A[PHI: r0 r2 r4 r5 r11 r12 r13 r14
      0x0687: PHI (r0v44 java.util.ArrayList) = (r0v41 java.util.ArrayList), (r0v46 java.util.ArrayList) binds: [B:221:0x0683, B:106:0x029c] A[DONT_GENERATE, DONT_INLINE]
      0x0687: PHI (r2v32 java.util.List) = (r2v29 java.util.List), (r2v34 java.util.List) binds: [B:221:0x0683, B:106:0x029c] A[DONT_GENERATE, DONT_INLINE]
      0x0687: PHI (r4v34 java.util.List) = (r4v31 java.util.List), (r4v41 java.util.List) binds: [B:221:0x0683, B:106:0x029c] A[DONT_GENERATE, DONT_INLINE]
      0x0687: PHI (r5v34 java.lang.Object) = (r5v29 java.lang.Object), (r5v41 java.lang.Object) binds: [B:221:0x0683, B:106:0x029c] A[DONT_GENERATE, DONT_INLINE]
      0x0687: PHI (r11v13 java.util.List) = (r11v10 java.util.List), (r11v15 java.util.List) binds: [B:221:0x0683, B:106:0x029c] A[DONT_GENERATE, DONT_INLINE]
      0x0687: PHI (r12v25 java.util.List) = (r12v22 java.util.List), (r12v27 java.util.List) binds: [B:221:0x0683, B:106:0x029c] A[DONT_GENERATE, DONT_INLINE]
      0x0687: PHI (r13v22 nu8) = (r13v19 nu8), (r13v24 nu8) binds: [B:221:0x0683, B:106:0x029c] A[DONT_GENERATE, DONT_INLINE]
      0x0687: PHI (r14v17 java.lang.String) = (r14v15 java.lang.String), (r14v19 java.lang.String) binds: [B:221:0x0683, B:106:0x029c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06b3 A[LOOP:3: B:230:0x06b1->B:231:0x06b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x070a A[LOOP:5: B:244:0x0708->B:245:0x070a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0778 A[LOOP:1: B:251:0x0772->B:253:0x0778, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x07d7 A[LOOP:0: B:259:0x07d1->B:261:0x07d7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x01b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01dd A[PHI: r2 r8 r9 r14
      0x01dd: PHI (r2v75 j67) = (r2v71 j67), (r2v76 j67) binds: [B:75:0x01b2, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]
      0x01dd: PHI (r8v21 pc6) = (r8v17 pc6), (r8v22 pc6) binds: [B:75:0x01b2, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]
      0x01dd: PHI (r9v37 java.lang.Object) = (r9v33 java.lang.Object), (r9v39 java.lang.Object) binds: [B:75:0x01b2, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]
      0x01dd: PHI (r14v33 zq5) = (r14v26 zq5), (r14v34 zq5) binds: [B:75:0x01b2, B:88:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f1  */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:183:0x0547 -> B:184:0x0554). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        nu8 nu8VarB;
        Object objV;
        Object objV2;
        nu8 nu8Var;
        List list;
        Object obj2;
        ArrayList arrayList;
        Object objV3;
        List list2;
        List list3;
        List list4;
        Iterator it;
        ArrayList arrayList2;
        String str;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object objV4;
        nu8 nu8Var2;
        List list5;
        String str2;
        Object objV5;
        ArrayList arrayList5;
        String str3;
        String str4;
        List list6;
        Long l;
        fk6 fk6Var;
        nu8 nu8Var3;
        ArrayList arrayList6;
        Iterator it2;
        int size;
        int i;
        String strConcat;
        String str5;
        Iterator it3;
        Object objV6;
        int size2;
        int i2;
        int size3;
        int i3;
        Object objV7;
        List list7;
        nu8 nu8Var4;
        String str6;
        Object objV8;
        List list8;
        List list9;
        List list10;
        ArrayList arrayList7;
        ArrayList arrayList8;
        Iterator it4;
        Object obj3;
        ArrayList arrayList9;
        List list11;
        ?? r1;
        List list12;
        n85 n85Var;
        Object tg7Var;
        Object objB;
        ArrayList arrayList10;
        ArrayList arrayList11;
        List list13;
        List list14;
        Map map;
        pc6 pc6Var;
        Object objX0;
        j67 j67Var;
        k87 k87Var;
        n87 n87Var;
        Object objA;
        Object tg7Var2;
        Object tg7Var3;
        j67 j67Var2;
        j67 j67Var3;
        Object objX02;
        k87 k87Var2;
        j67 j67Var4;
        Object objA2;
        Throwable th;
        Object tg7Var4;
        Object objX03;
        switch (this.i0) {
            case 0:
                im1 im1Var = (im1) this.k0;
                jm1 jm1Var = jm1.X;
                String str7 = "VL";
                switch (this.l0) {
                    case 0:
                        x32.R(obj);
                        nu8VarB = ((qc6) this.y0).a.a().B();
                        this.k0 = im1Var;
                        this.m0 = nu8VarB;
                        this.l0 = (byte) 1;
                        objV = sd0.V(this, new mu8((byte) 4), nu8VarB.a, true, false);
                        if (objV != jm1Var) {
                            Iterable<xb8> iterable = (Iterable) objV;
                            ArrayList arrayList12 = new ArrayList(j81.r0(iterable, 10));
                            for (xb8 xb8Var : iterable) {
                                String str8 = xb8Var.a;
                                String str9 = xb8Var.b;
                                String str10 = xb8Var.c;
                                List listR0 = rp8.r0(xb8Var.d, new char[]{','});
                                ArrayList arrayList13 = new ArrayList(j81.r0(listR0, 10));
                                Iterator it5 = listR0.iterator();
                                while (it5.hasNext()) {
                                    um2.u((String) it5.next(), arrayList13);
                                }
                                int size4 = arrayList13.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 < size4) {
                                        obj2 = arrayList13.get(i4);
                                        i4++;
                                        if (((String) obj2).length() > 0) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                String str11 = (String) obj2;
                                arrayList12.add(new kv8(str8, str9, str10, (str11 == null || !zp8.N(str11, "UC", false)) ? null : str11, xb8Var.f, xb8Var.e, xb8Var.g, xb8Var.h));
                            }
                            this.k0 = im1Var;
                            this.m0 = nu8VarB;
                            this.n0 = arrayList12;
                            this.l0 = (byte) 2;
                            objV2 = sd0.V(this, new mu8((byte) 2), nu8VarB.a, true, false);
                            if (objV2 != jm1Var) {
                                nu8Var = nu8VarB;
                                list = arrayList12;
                                arrayList = new ArrayList();
                                for (xb8 xb8Var2 : (Iterable) objV2) {
                                    Long l2 = xb8Var2.k;
                                    tu8 tu8Var = l2 != null ? new tu8(xb8Var2.a, l2.longValue()) : null;
                                    if (tu8Var != null) {
                                        arrayList.add(tu8Var);
                                    }
                                }
                                this.k0 = im1Var;
                                this.m0 = nu8Var;
                                this.n0 = list;
                                this.o0 = arrayList;
                                this.l0 = (byte) 3;
                                objV3 = sd0.V(this, new mu8((byte) 5), nu8Var.a, true, false);
                                break;
                            }
                        }
                        return jm1Var;
                    case 1:
                        nu8VarB = (nu8) this.m0;
                        x32.R(obj);
                        objV = obj;
                        Iterable<xb8> iterable2 = (Iterable) objV;
                        ArrayList arrayList122 = new ArrayList(j81.r0(iterable2, 10));
                        while (r5.hasNext()) {
                        }
                        this.k0 = im1Var;
                        this.m0 = nu8VarB;
                        this.n0 = arrayList122;
                        this.l0 = (byte) 2;
                        objV2 = sd0.V(this, new mu8((byte) 2), nu8VarB.a, true, false);
                        if (objV2 != jm1Var) {
                        }
                        return jm1Var;
                    case 2:
                        List list15 = (List) this.n0;
                        nu8 nu8Var5 = (nu8) this.m0;
                        x32.R(obj);
                        nu8Var = nu8Var5;
                        list = list15;
                        objV2 = obj;
                        arrayList = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        this.k0 = im1Var;
                        this.m0 = nu8Var;
                        this.n0 = list;
                        this.o0 = arrayList;
                        this.l0 = (byte) 3;
                        objV3 = sd0.V(this, new mu8((byte) 5), nu8Var.a, true, false);
                        break;
                    case 3:
                        ?? r0 = (List) this.o0;
                        list = (List) this.n0;
                        nu8Var = (nu8) this.m0;
                        x32.R(obj);
                        arrayList = r0;
                        objV3 = obj;
                        List list16 = (List) objV3;
                        ArrayList arrayList14 = new ArrayList();
                        for (Object obj4 : list16) {
                            fk6 fk6Var2 = (fk6) obj4;
                            boolean z = fk6Var2.f;
                            String str12 = fk6Var2.a;
                            if (z) {
                                String str13 = fk6Var2.e;
                                String strM0 = str13 != null ? rp8.m0(str13, "VL") : null;
                                if (!tt3.o0(str12, "LM") && !tt3.o0(str12, "VLLM") && !tt3.o0(strM0, "LM") && !zp8.N(str12, "auto:", false) && !zp8.N(str12, "stats:", false)) {
                                    arrayList14.add(obj4);
                                }
                            }
                        }
                        ArrayList arrayList15 = new ArrayList(j81.r0(arrayList14, 10));
                        list2 = list16;
                        list3 = list;
                        list4 = arrayList;
                        it = arrayList14.iterator();
                        arrayList2 = arrayList15;
                        if (!it.hasNext()) {
                            fk6 fk6Var3 = (fk6) it.next();
                            String str14 = fk6Var3.a;
                            String str15 = fk6Var3.b;
                            str2 = str7;
                            ArrayList arrayList16 = arrayList2;
                            Long l3 = new Long(fk6Var3.h);
                            if (l3.longValue() <= 0) {
                                l3 = null;
                            }
                            String str16 = fk6Var3.a;
                            this.k0 = im1Var;
                            this.m0 = nu8Var;
                            this.n0 = list3;
                            this.o0 = list4;
                            this.p0 = list2;
                            this.q0 = null;
                            this.r0 = null;
                            ArrayList arrayList17 = arrayList16;
                            this.s0 = arrayList17;
                            this.j0 = it;
                            this.u0 = fk6Var3;
                            this.v0 = str15;
                            this.w0 = str14;
                            this.x0 = l3;
                            this.t0 = arrayList17;
                            this.l0 = (byte) 4;
                            Long l4 = l3;
                            objV5 = sd0.V(this, new ub8(str16, (byte) 7), nu8Var.a, true, false);
                            if (objV5 != jm1Var) {
                                arrayList5 = arrayList16;
                                str3 = str14;
                                str4 = str15;
                                list6 = list3;
                                l = l4;
                                fk6Var = fk6Var3;
                                nu8Var3 = nu8Var;
                                arrayList6 = arrayList5;
                                Iterable iterable3 = (Iterable) objV5;
                                ArrayList arrayList18 = arrayList6;
                                ArrayList arrayList19 = new ArrayList(j81.r0(iterable3, 10));
                                it2 = iterable3.iterator();
                                while (it2.hasNext()) {
                                    arrayList19.add(((jm6) it2.next()).c);
                                }
                                ArrayList arrayList20 = new ArrayList();
                                size = arrayList19.size();
                                i = 0;
                                while (i < size) {
                                    int i5 = size;
                                    Object obj5 = arrayList19.get(i);
                                    int i6 = i + 1;
                                    ArrayList arrayList21 = arrayList19;
                                    nu8 nu8Var6 = nu8Var3;
                                    if (!zp8.N((String) obj5, "local:", false)) {
                                        arrayList20.add(obj5);
                                    }
                                    size = i5;
                                    arrayList19 = arrayList21;
                                    i = i6;
                                    nu8Var3 = nu8Var6;
                                }
                                nu8 nu8Var7 = nu8Var3;
                                strConcat = fk6Var.e;
                                if (strConcat != null) {
                                    if (rp8.e0(strConcat)) {
                                        strConcat = null;
                                    }
                                    if (strConcat != null) {
                                        if (!zp8.N(strConcat, str2, false)) {
                                            strConcat = str2.concat(strConcat);
                                        }
                                        str5 = strConcat;
                                    }
                                    arrayList5.add(new zu8(str3, str4, l, arrayList20, str5));
                                    arrayList2 = arrayList18;
                                    list3 = list6;
                                    str7 = str2;
                                    nu8Var = nu8Var7;
                                    if (!it.hasNext()) {
                                        str = str7;
                                        arrayList3 = arrayList2;
                                        arrayList4 = new ArrayList();
                                        this.k0 = im1Var;
                                        this.m0 = nu8Var;
                                        this.n0 = list3;
                                        this.o0 = list4;
                                        this.p0 = list2;
                                        this.q0 = arrayList3;
                                        this.r0 = arrayList4;
                                        this.s0 = null;
                                        this.j0 = null;
                                        this.u0 = null;
                                        this.v0 = null;
                                        this.w0 = null;
                                        this.x0 = null;
                                        this.t0 = null;
                                        this.l0 = (byte) 5;
                                        objV4 = sd0.V(this, new hg8((byte) 24), nu8Var.a, true, false);
                                        if (objV4 != jm1Var) {
                                            nu8Var2 = nu8Var;
                                            list5 = list2;
                                            for (it3 = ((Iterable) objV4).iterator(); it3.hasNext(); it3 = it3) {
                                                dc dcVar = (dc) it3.next();
                                                String str17 = dcVar.a;
                                                String str18 = dcVar.b;
                                                String str19 = dcVar.c;
                                                arrayList4.add(new cv8("album", str17, str18, !rp8.e0(str19) ? str19 : null, dcVar.f, dcVar.g, dcVar.e));
                                            }
                                            this.k0 = im1Var;
                                            this.m0 = nu8Var2;
                                            this.n0 = list3;
                                            this.o0 = list4;
                                            this.p0 = list5;
                                            this.q0 = arrayList3;
                                            this.r0 = arrayList4;
                                            this.l0 = (byte) 6;
                                            objV6 = sd0.V(this, new mu8((byte) 1), nu8Var2.a, true, false);
                                            if (objV6 != jm1Var) {
                                                ArrayList arrayList22 = new ArrayList();
                                                for (Object obj6 : (Iterable) objV6) {
                                                    if (zp8.N(((bu) obj6).a, "UC", false)) {
                                                        arrayList22.add(obj6);
                                                    }
                                                }
                                                size2 = arrayList22.size();
                                                i2 = 0;
                                                while (i2 < size2) {
                                                    Object obj7 = arrayList22.get(i2);
                                                    i2++;
                                                    bu buVar = (bu) obj7;
                                                    arrayList4.add(new cv8("artist", buVar.a, buVar.b, null, buVar.c, null, null));
                                                }
                                                ArrayList arrayList23 = new ArrayList();
                                                for (Object obj8 : list5) {
                                                    fk6 fk6Var4 = (fk6) obj8;
                                                    if (!fk6Var4.f && (str6 = fk6Var4.e) != null && !rp8.e0(str6)) {
                                                        arrayList23.add(obj8);
                                                    }
                                                }
                                                size3 = arrayList23.size();
                                                i3 = 0;
                                                while (i3 < size3) {
                                                    Object obj9 = arrayList23.get(i3);
                                                    i3++;
                                                    fk6 fk6Var5 = (fk6) obj9;
                                                    String str20 = fk6Var5.e;
                                                    str20.getClass();
                                                    String strM02 = rp8.m0(str20, str);
                                                    arrayList4.add(new cv8("playlist", strM02, fk6Var5.b, fk6Var5.c, fk6Var5.d, str.concat(strM02), null));
                                                }
                                                this.k0 = im1Var;
                                                this.m0 = nu8Var2;
                                                this.n0 = list3;
                                                this.o0 = list4;
                                                this.p0 = null;
                                                this.q0 = arrayList3;
                                                this.r0 = arrayList4;
                                                this.l0 = (byte) 7;
                                                objV7 = sd0.V(this, new mu8((byte) 0), nu8Var2.a, true, false);
                                                if (objV7 != jm1Var) {
                                                    list7 = list3;
                                                    nu8Var4 = nu8Var2;
                                                    Iterable<ef6> iterable4 = (Iterable) objV7;
                                                    ArrayList arrayList24 = new ArrayList(j81.r0(iterable4, 10));
                                                    for (ef6 ef6Var : iterable4) {
                                                        arrayList24.add(new yu8(ef6Var.c, ef6Var.d, ef6Var.b));
                                                    }
                                                    this.k0 = im1Var;
                                                    this.m0 = null;
                                                    this.n0 = list7;
                                                    this.o0 = list4;
                                                    this.p0 = null;
                                                    this.q0 = arrayList3;
                                                    this.r0 = arrayList4;
                                                    this.s0 = arrayList24;
                                                    this.l0 = (byte) 8;
                                                    objV8 = sd0.V(this, new mu8((byte) 3), nu8Var4.a, true, false);
                                                    if (objV8 != jm1Var) {
                                                        List list17 = list7;
                                                        list8 = arrayList3;
                                                        list9 = arrayList24;
                                                        list10 = list17;
                                                        arrayList7 = arrayList4;
                                                        Iterable iterable5 = (Iterable) objV8;
                                                        arrayList8 = new ArrayList(j81.r0(iterable5, 10));
                                                        it4 = iterable5.iterator();
                                                        while (it4.hasNext()) {
                                                            arrayList8.add(((wr7) it4.next()).a);
                                                        }
                                                        try {
                                                            n85Var = hl8.a;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            obj3 = null;
                                                        }
                                                        if (n85Var != null) {
                                                            obj3 = null;
                                                            tg7Var = null;
                                                            arrayList11 = arrayList7;
                                                            list13 = list8;
                                                            arrayList10 = arrayList8;
                                                            list14 = list4;
                                                            List list18 = list9;
                                                            List list19 = list10;
                                                            map = (Map) (!(tg7Var instanceof tg7) ? obj3 : tg7Var);
                                                            if (map == null) {
                                                            }
                                                            jv8 jv8Var = new jv8(list19, list14, list13, arrayList11, list18, arrayList10, map);
                                                            int size5 = list19.size();
                                                            int size6 = list14.size();
                                                            int size7 = list13.size();
                                                            int size8 = arrayList11.size();
                                                            int size9 = list18.size();
                                                            int size10 = arrayList10.size();
                                                            StringBuilder sbU = u06.u("phone data: ", size5, " songs, ", size6, " liked, ");
                                                            u06.v(size7, size8, " playlists, ", " saved, ", sbU);
                                                            sbU.append(size9);
                                                            sbU.append(" plays, ");
                                                            sbU.append(size10);
                                                            sbU.append(" searches");
                                                            Log.i("AuvalysSync", sbU.toString());
                                                            return jv8Var;
                                                        }
                                                        obj3 = null;
                                                        try {
                                                            this.k0 = null;
                                                            this.m0 = null;
                                                            this.n0 = list10;
                                                            this.o0 = list4;
                                                            this.p0 = null;
                                                            this.q0 = list8;
                                                            this.r0 = arrayList7;
                                                            this.s0 = list9;
                                                            this.j0 = arrayList8;
                                                            this.l0 = (byte) 9;
                                                            du6 du6Var = zt.a;
                                                            objB = zt.b((aj0) n85Var.Y);
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            arrayList9 = arrayList7;
                                                            list11 = list8;
                                                            r1 = arrayList8;
                                                            list12 = list4;
                                                            tg7Var = new tg7(th);
                                                            arrayList10 = r1;
                                                            arrayList11 = arrayList9;
                                                            list13 = list11;
                                                            list14 = list12;
                                                            List list182 = list9;
                                                            List list192 = list10;
                                                            map = (Map) (!(tg7Var instanceof tg7) ? obj3 : tg7Var);
                                                            if (map == null) {
                                                            }
                                                            jv8 jv8Var2 = new jv8(list192, list14, list13, arrayList11, list182, arrayList10, map);
                                                            int size52 = list192.size();
                                                            int size62 = list14.size();
                                                            int size72 = list13.size();
                                                            int size82 = arrayList11.size();
                                                            int size92 = list182.size();
                                                            int size102 = arrayList10.size();
                                                            StringBuilder sbU2 = u06.u("phone data: ", size52, " songs, ", size62, " liked, ");
                                                            u06.v(size72, size82, " playlists, ", " saved, ", sbU2);
                                                            sbU2.append(size92);
                                                            sbU2.append(" plays, ");
                                                            sbU2.append(size102);
                                                            sbU2.append(" searches");
                                                            Log.i("AuvalysSync", sbU2.toString());
                                                            return jv8Var2;
                                                        }
                                                        if (objB != jm1Var) {
                                                            arrayList9 = arrayList7;
                                                            list11 = list8;
                                                            r1 = arrayList8;
                                                            list12 = list4;
                                                            try {
                                                                tg7Var = (Map) objB;
                                                                arrayList8 = r1;
                                                                list4 = list12;
                                                                list8 = list11;
                                                                arrayList7 = arrayList9;
                                                                arrayList11 = arrayList7;
                                                                list13 = list8;
                                                                arrayList10 = arrayList8;
                                                                list14 = list4;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                tg7Var = new tg7(th);
                                                                arrayList10 = r1;
                                                                arrayList11 = arrayList9;
                                                                list13 = list11;
                                                                list14 = list12;
                                                                List list1822 = list9;
                                                                List list1922 = list10;
                                                                map = (Map) (!(tg7Var instanceof tg7) ? obj3 : tg7Var);
                                                                if (map == null) {
                                                                }
                                                                jv8 jv8Var22 = new jv8(list1922, list14, list13, arrayList11, list1822, arrayList10, map);
                                                                int size522 = list1922.size();
                                                                int size622 = list14.size();
                                                                int size722 = list13.size();
                                                                int size822 = arrayList11.size();
                                                                int size922 = list1822.size();
                                                                int size1022 = arrayList10.size();
                                                                StringBuilder sbU22 = u06.u("phone data: ", size522, " songs, ", size622, " liked, ");
                                                                u06.v(size722, size822, " playlists, ", " saved, ", sbU22);
                                                                sbU22.append(size922);
                                                                sbU22.append(" plays, ");
                                                                sbU22.append(size1022);
                                                                sbU22.append(" searches");
                                                                Log.i("AuvalysSync", sbU22.toString());
                                                                return jv8Var22;
                                                            }
                                                            List list18222 = list9;
                                                            List list19222 = list10;
                                                            map = (Map) (!(tg7Var instanceof tg7) ? obj3 : tg7Var);
                                                            if (map == null) {
                                                                map = he2.X;
                                                            }
                                                            jv8 jv8Var222 = new jv8(list19222, list14, list13, arrayList11, list18222, arrayList10, map);
                                                            int size5222 = list19222.size();
                                                            int size6222 = list14.size();
                                                            int size7222 = list13.size();
                                                            int size8222 = arrayList11.size();
                                                            int size9222 = list18222.size();
                                                            int size10222 = arrayList10.size();
                                                            StringBuilder sbU222 = u06.u("phone data: ", size5222, " songs, ", size6222, " liked, ");
                                                            u06.v(size7222, size8222, " playlists, ", " saved, ", sbU222);
                                                            sbU222.append(size9222);
                                                            sbU222.append(" plays, ");
                                                            sbU222.append(size10222);
                                                            sbU222.append(" searches");
                                                            Log.i("AuvalysSync", sbU222.toString());
                                                            return jv8Var222;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                str5 = null;
                                arrayList5.add(new zu8(str3, str4, l, arrayList20, str5));
                                arrayList2 = arrayList18;
                                list3 = list6;
                                str7 = str2;
                                nu8Var = nu8Var7;
                                if (!it.hasNext()) {
                                }
                            }
                        }
                        return jm1Var;
                    case 4:
                        Collection collection = (Collection) this.t0;
                        Long l5 = (Long) this.x0;
                        String str21 = (String) this.w0;
                        String str22 = (String) this.v0;
                        fk6Var = (fk6) this.u0;
                        it = (Iterator) this.j0;
                        Collection collection2 = (Collection) this.s0;
                        list2 = (List) this.p0;
                        List list20 = (List) this.o0;
                        list6 = (List) this.n0;
                        nu8Var3 = (nu8) this.m0;
                        x32.R(obj);
                        l = l5;
                        str3 = str21;
                        str4 = str22;
                        arrayList6 = collection2;
                        arrayList5 = collection;
                        list4 = list20;
                        str2 = "VL";
                        objV5 = obj;
                        Iterable iterable32 = (Iterable) objV5;
                        ArrayList arrayList182 = arrayList6;
                        ArrayList arrayList192 = new ArrayList(j81.r0(iterable32, 10));
                        it2 = iterable32.iterator();
                        while (it2.hasNext()) {
                        }
                        ArrayList arrayList202 = new ArrayList();
                        size = arrayList192.size();
                        i = 0;
                        while (i < size) {
                        }
                        nu8 nu8Var72 = nu8Var3;
                        strConcat = fk6Var.e;
                        if (strConcat != null) {
                        }
                        str5 = null;
                        arrayList5.add(new zu8(str3, str4, l, arrayList202, str5));
                        arrayList2 = arrayList182;
                        list3 = list6;
                        str7 = str2;
                        nu8Var = nu8Var72;
                        if (!it.hasNext()) {
                        }
                        return jm1Var;
                    case 5:
                        arrayList4 = (ArrayList) this.r0;
                        arrayList3 = (List) this.q0;
                        list5 = (List) this.p0;
                        list4 = (List) this.o0;
                        list3 = (List) this.n0;
                        nu8Var2 = (nu8) this.m0;
                        x32.R(obj);
                        objV4 = obj;
                        str = "VL";
                        while (it3.hasNext()) {
                        }
                        this.k0 = im1Var;
                        this.m0 = nu8Var2;
                        this.n0 = list3;
                        this.o0 = list4;
                        this.p0 = list5;
                        this.q0 = arrayList3;
                        this.r0 = arrayList4;
                        this.l0 = (byte) 6;
                        objV6 = sd0.V(this, new mu8((byte) 1), nu8Var2.a, true, false);
                        if (objV6 != jm1Var) {
                        }
                        return jm1Var;
                    case 6:
                        arrayList4 = (ArrayList) this.r0;
                        arrayList3 = (List) this.q0;
                        list5 = (List) this.p0;
                        list4 = (List) this.o0;
                        list3 = (List) this.n0;
                        nu8Var2 = (nu8) this.m0;
                        x32.R(obj);
                        objV6 = obj;
                        str = "VL";
                        ArrayList arrayList222 = new ArrayList();
                        while (r5.hasNext()) {
                        }
                        size2 = arrayList222.size();
                        i2 = 0;
                        while (i2 < size2) {
                        }
                        ArrayList arrayList232 = new ArrayList();
                        while (r4.hasNext()) {
                        }
                        size3 = arrayList232.size();
                        i3 = 0;
                        while (i3 < size3) {
                        }
                        this.k0 = im1Var;
                        this.m0 = nu8Var2;
                        this.n0 = list3;
                        this.o0 = list4;
                        this.p0 = null;
                        this.q0 = arrayList3;
                        this.r0 = arrayList4;
                        this.l0 = (byte) 7;
                        objV7 = sd0.V(this, new mu8((byte) 0), nu8Var2.a, true, false);
                        if (objV7 != jm1Var) {
                        }
                        return jm1Var;
                    case 7:
                        arrayList4 = (ArrayList) this.r0;
                        arrayList3 = (List) this.q0;
                        List list21 = (List) this.o0;
                        list7 = (List) this.n0;
                        nu8Var4 = (nu8) this.m0;
                        x32.R(obj);
                        list4 = list21;
                        objV7 = obj;
                        Iterable<ef6> iterable42 = (Iterable) objV7;
                        ArrayList arrayList242 = new ArrayList(j81.r0(iterable42, 10));
                        while (r4.hasNext()) {
                        }
                        this.k0 = im1Var;
                        this.m0 = null;
                        this.n0 = list7;
                        this.o0 = list4;
                        this.p0 = null;
                        this.q0 = arrayList3;
                        this.r0 = arrayList4;
                        this.s0 = arrayList242;
                        this.l0 = (byte) 8;
                        objV8 = sd0.V(this, new mu8((byte) 3), nu8Var4.a, true, false);
                        if (objV8 != jm1Var) {
                        }
                        return jm1Var;
                    case 8:
                        List list22 = (List) ((Collection) this.s0);
                        ArrayList arrayList25 = (ArrayList) this.r0;
                        List list23 = (List) this.q0;
                        List list24 = (List) this.o0;
                        List list25 = (List) this.n0;
                        x32.R(obj);
                        list4 = list24;
                        list10 = list25;
                        arrayList7 = arrayList25;
                        list8 = list23;
                        objV8 = obj;
                        list9 = list22;
                        Iterable iterable52 = (Iterable) objV8;
                        arrayList8 = new ArrayList(j81.r0(iterable52, 10));
                        it4 = iterable52.iterator();
                        while (it4.hasNext()) {
                        }
                        n85Var = hl8.a;
                        if (n85Var != null) {
                        }
                        break;
                    case 9:
                        r1 = (List) this.j0;
                        list9 = (List) ((Collection) this.s0);
                        arrayList9 = (ArrayList) this.r0;
                        list11 = (List) this.q0;
                        list12 = (List) this.o0;
                        list10 = (List) this.n0;
                        try {
                            x32.R(obj);
                            objB = obj;
                            obj3 = null;
                            r1 = r1;
                            tg7Var = (Map) objB;
                            arrayList8 = r1;
                            list4 = list12;
                            list8 = list11;
                            arrayList7 = arrayList9;
                            arrayList11 = arrayList7;
                            list13 = list8;
                            arrayList10 = arrayList8;
                            list14 = list4;
                        } catch (Throwable th5) {
                            th = th5;
                            obj3 = null;
                            tg7Var = new tg7(th);
                            arrayList10 = r1;
                            arrayList11 = arrayList9;
                            list13 = list11;
                            list14 = list12;
                            List list182222 = list9;
                            List list192222 = list10;
                            map = (Map) (!(tg7Var instanceof tg7) ? obj3 : tg7Var);
                            if (map == null) {
                            }
                            jv8 jv8Var2222 = new jv8(list192222, list14, list13, arrayList11, list182222, arrayList10, map);
                            int size52222 = list192222.size();
                            int size62222 = list14.size();
                            int size72222 = list13.size();
                            int size82222 = arrayList11.size();
                            int size92222 = list182222.size();
                            int size102222 = arrayList10.size();
                            StringBuilder sbU2222 = u06.u("phone data: ", size52222, " songs, ", size62222, " liked, ");
                            u06.v(size72222, size82222, " playlists, ", " saved, ", sbU2222);
                            sbU2222.append(size92222);
                            sbU2222.append(" plays, ");
                            sbU2222.append(size102222);
                            sbU2222.append(" searches");
                            Log.i("AuvalysSync", sbU2222.toString());
                            return jv8Var2222;
                        }
                        List list1822222 = list9;
                        List list1922222 = list10;
                        map = (Map) (!(tg7Var instanceof tg7) ? obj3 : tg7Var);
                        if (map == null) {
                        }
                        jv8 jv8Var22222 = new jv8(list1922222, list14, list13, arrayList11, list1822222, arrayList10, map);
                        int size522222 = list1922222.size();
                        int size622222 = list14.size();
                        int size722222 = list13.size();
                        int size822222 = arrayList11.size();
                        int size922222 = list1822222.size();
                        int size1022222 = arrayList10.size();
                        StringBuilder sbU22222 = u06.u("phone data: ", size522222, " songs, ", size622222, " liked, ");
                        u06.v(size722222, size822222, " playlists, ", " saved, ", sbU22222);
                        sbU22222.append(size922222);
                        sbU22222.append(" plays, ");
                        sbU22222.append(size1022222);
                        sbU22222.append(" searches");
                        Log.i("AuvalysSync", sbU22222.toString());
                        return jv8Var22222;
                    default:
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            default:
                Object obj10 = m87.Z;
                dj9 dj9Var = dj9.a;
                zq5 zq5Var = (zq5) this.x0;
                zq5 zq5Var2 = (zq5) this.w0;
                zq5 zq5Var3 = (zq5) this.u0;
                zq5 zq5Var4 = (zq5) this.t0;
                zq5 zq5Var5 = (zq5) this.v0;
                Context context = (Context) this.s0;
                p97 p97Var = (p97) this.q0;
                String str23 = p97Var.a;
                im1 im1Var2 = (im1) this.o0;
                jm1 jm1Var2 = jm1.X;
                byte b = this.l0;
                if (b == 0) {
                    x32.R(obj);
                    h13 h13Var = (h13) this.p0;
                    if (h13Var != null) {
                        hg9 hg9Var = (hg9) h13Var.b(p97Var);
                        j67 j67Var5 = (j67) hg9Var.X;
                        k87 k87Var3 = (k87) hg9Var.Y;
                        n87 n87Var2 = (n87) hg9Var.Z;
                        try {
                            w97 w97Var = w97.a;
                            this.o0 = null;
                            this.m0 = j67Var5;
                            this.j0 = k87Var3;
                            this.k0 = n87Var2;
                            this.n0 = zq5Var4;
                            this.l0 = (byte) 1;
                            objA = w97Var.a(context, j67Var5, this);
                        } catch (Throwable th6) {
                            th = th6;
                            j67Var = j67Var5;
                            k87Var = k87Var3;
                            n87Var = n87Var2;
                            tg7Var2 = new tg7(th);
                            if (!(tg7Var2 instanceof tg7)) {
                            }
                            zq5Var4.setValue((m87) obj10);
                            zq5Var3.setValue(k87Var);
                            zq5Var5.setValue(n87Var);
                            zq5Var2.setValue(j67Var);
                            zq5Var.setValue(str23);
                            return dj9Var;
                        }
                        if (objA != jm1Var2) {
                            j67Var = j67Var5;
                            k87Var = k87Var3;
                            n87Var = n87Var2;
                            tg7Var2 = (m87) objA;
                            if (!(tg7Var2 instanceof tg7)) {
                            }
                            zq5Var4.setValue((m87) obj10);
                            zq5Var3.setValue(k87Var);
                            zq5Var5.setValue(n87Var);
                            zq5Var2.setValue(j67Var);
                            zq5Var.setValue(str23);
                        }
                    } else {
                        bq bqVar = (bq) this.r0;
                        pj8 pj8Var = (pj8) this.y0;
                        try {
                            long j = p97Var.d;
                            long j2 = p97Var.e;
                            boolean zBooleanValue = ((Boolean) pj8Var.getValue()).booleanValue();
                            pc6Var = this;
                            try {
                                pc6Var.o0 = im1Var2;
                                pc6Var.m0 = null;
                                pc6Var.l0 = (byte) 2;
                                px1 px1Var = w32.a;
                                objX0 = rr5.x0(mw1.Z, new i67(bqVar, j, j2, zBooleanValue, false, null), pc6Var);
                                if (objX0 == jm1Var2) {
                                }
                                tg7Var3 = (j67) objX0;
                            } catch (Throwable th7) {
                                th = th7;
                                tg7Var3 = new tg7(th);
                                Object obj11 = j67.g;
                                if (tg7Var3 instanceof tg7) {
                                }
                                j67Var2 = (j67) tg7Var3;
                                if (j67Var2.a()) {
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            pc6Var = this;
                            tg7Var3 = new tg7(th);
                            Object obj112 = j67.g;
                            if (tg7Var3 instanceof tg7) {
                            }
                            j67Var2 = (j67) tg7Var3;
                            if (j67Var2.a()) {
                            }
                        }
                        Object obj1122 = j67.g;
                        if (tg7Var3 instanceof tg7) {
                        }
                        j67Var2 = (j67) tg7Var3;
                        if (j67Var2.a()) {
                        }
                    }
                    return jm1Var2;
                }
                if (b == 1) {
                    zq5Var4 = (zq5) this.n0;
                    n87Var = (n87) this.k0;
                    k87Var = (k87) this.j0;
                    j67Var = (j67) this.m0;
                    try {
                        x32.R(obj);
                        objA = obj;
                        tg7Var2 = (m87) objA;
                    } catch (Throwable th9) {
                        th = th9;
                        tg7Var2 = new tg7(th);
                        if (!(tg7Var2 instanceof tg7)) {
                        }
                        zq5Var4.setValue((m87) obj10);
                        zq5Var3.setValue(k87Var);
                        zq5Var5.setValue(n87Var);
                        zq5Var2.setValue(j67Var);
                        zq5Var.setValue(str23);
                        return dj9Var;
                    }
                    if (!(tg7Var2 instanceof tg7)) {
                        obj10 = tg7Var2;
                    }
                    zq5Var4.setValue((m87) obj10);
                    zq5Var3.setValue(k87Var);
                    zq5Var5.setValue(n87Var);
                    zq5Var2.setValue(j67Var);
                    zq5Var.setValue(str23);
                } else if (b == 2) {
                    try {
                        x32.R(obj);
                        objX0 = obj;
                        pc6Var = this;
                        tg7Var3 = (j67) objX0;
                    } catch (Throwable th10) {
                        th = th10;
                        pc6Var = this;
                        tg7Var3 = new tg7(th);
                        Object obj11222 = j67.g;
                        if (tg7Var3 instanceof tg7) {
                        }
                        j67Var2 = (j67) tg7Var3;
                        if (j67Var2.a()) {
                        }
                    }
                    Object obj112222 = j67.g;
                    if (tg7Var3 instanceof tg7) {
                        tg7Var3 = obj112222;
                    }
                    j67Var2 = (j67) tg7Var3;
                    if (j67Var2.a()) {
                        k87Var2 = k87.b;
                        j67Var4 = j67Var2;
                        zq5Var3.setValue(k87Var2);
                        if (j67Var4.a()) {
                        }
                        return jm1Var2;
                    }
                    bq bqVar2 = (bq) pc6Var.r0;
                    Context context2 = (Context) pc6Var.s0;
                    pc6Var.o0 = im1Var2;
                    pc6Var.m0 = j67Var2;
                    pc6Var.j0 = zq5Var3;
                    pc6Var.l0 = (byte) 3;
                    px1 px1Var2 = w32.a;
                    j67Var3 = j67Var2;
                    objX02 = rr5.x0(mw1.Z, new f81((Object) bqVar2, (Object) p97Var, (Object) context2, (Object) j67Var3, (ek1) null, (byte) 14), pc6Var);
                    break;
                } else {
                    if (b == 3) {
                        zq5Var3 = (zq5) this.j0;
                        j67 j67Var6 = (j67) this.m0;
                        x32.R(obj);
                        j67Var3 = j67Var6;
                        pc6Var = this;
                        objX02 = obj;
                        k87Var2 = (k87) objX02;
                        j67Var4 = j67Var3;
                        zq5Var3.setValue(k87Var2);
                        if (j67Var4.a()) {
                            try {
                                w97 w97Var2 = w97.a;
                                pc6Var.o0 = null;
                                pc6Var.m0 = j67Var4;
                                pc6Var.j0 = null;
                                pc6Var.k0 = zq5Var4;
                                pc6Var.l0 = (byte) 4;
                                objA2 = w97Var2.a(context, j67Var4, pc6Var);
                                if (objA2 == jm1Var2) {
                                }
                                tg7Var4 = (m87) objA2;
                            } catch (Throwable th11) {
                                th = th11;
                                tg7Var4 = new tg7(th);
                                if (!(tg7Var4 instanceof tg7)) {
                                }
                                obj10 = (m87) obj10;
                                zq5Var4.setValue(obj10);
                                zq5Var5.setValue(n87.c);
                                zq5Var2.setValue(j67Var4);
                                zq5Var.setValue(str23);
                                if (!j67Var4.a()) {
                                }
                                return dj9Var;
                            }
                            if (!(tg7Var4 instanceof tg7)) {
                            }
                            obj10 = (m87) obj10;
                            zq5Var4.setValue(obj10);
                            zq5Var5.setValue(n87.c);
                            zq5Var2.setValue(j67Var4);
                            zq5Var.setValue(str23);
                            if (!j67Var4.a()) {
                            }
                        } else {
                            zq5Var4.setValue(obj10);
                            zq5Var5.setValue(n87.c);
                            zq5Var2.setValue(j67Var4);
                            zq5Var.setValue(str23);
                            if (!j67Var4.a()) {
                            }
                        }
                        return jm1Var2;
                    }
                    if (b == 4) {
                        zq5Var4 = (zq5) this.k0;
                        j67Var4 = (j67) this.m0;
                        try {
                            x32.R(obj);
                            objA2 = obj;
                            pc6Var = this;
                            tg7Var4 = (m87) objA2;
                        } catch (Throwable th12) {
                            th = th12;
                            pc6Var = this;
                            tg7Var4 = new tg7(th);
                            if (!(tg7Var4 instanceof tg7)) {
                            }
                            obj10 = (m87) obj10;
                            zq5Var4.setValue(obj10);
                            zq5Var5.setValue(n87.c);
                            zq5Var2.setValue(j67Var4);
                            zq5Var.setValue(str23);
                            if (!j67Var4.a()) {
                            }
                            return dj9Var;
                        }
                        if (!(tg7Var4 instanceof tg7)) {
                            obj10 = tg7Var4;
                        }
                        obj10 = (m87) obj10;
                        zq5Var4.setValue(obj10);
                        zq5Var5.setValue(n87.c);
                        zq5Var2.setValue(j67Var4);
                        zq5Var.setValue(str23);
                        if (!j67Var4.a()) {
                            p34 p34Var = s87.a;
                            bq bqVar3 = (bq) pc6Var.r0;
                            pc6Var.o0 = null;
                            pc6Var.m0 = null;
                            pc6Var.j0 = zq5Var5;
                            pc6Var.k0 = null;
                            pc6Var.l0 = (byte) 5;
                            px1 px1Var3 = w32.a;
                            objX03 = rr5.x0(mw1.Z, new r87(j67Var4, context, bqVar3, null), pc6Var);
                            break;
                        }
                    } else {
                        if (b != 5) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zq5Var5 = (zq5) this.j0;
                        x32.R(obj);
                        objX03 = obj;
                        zq5Var5.setValue((n87) objX03);
                    }
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc6(qc6 qc6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.y0 = qc6Var;
    }
}
