package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k2a extends vt8 implements h13 {
    public ArrayList i0;
    public Iterator j0;
    public String k0;
    public Map l0;
    public Iterator m0;
    public fk6 n0;
    public Iterator o0;
    public int p0;
    public int q0;
    public byte r0;
    public final /* synthetic */ List s0;
    public final /* synthetic */ v2a t0;
    public final /* synthetic */ String u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2a(ek1 ek1Var, v2a v2aVar, String str, List list) {
        super(1, ek1Var);
        this.s0 = list;
        this.t0 = v2aVar;
        this.u0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        return new k2a((ek1) obj, this.t0, this.u0, this.s0).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b6, code lost:
    
        if (r2.b(r3, r17) == r11) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019d, code lost:
    
        if (r1 != r11) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0226, code lost:
    
        if (r9 != r11) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0229, code lost:
    
        if (r5 != r11) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:30:0x00d0, B:33:0x00e7], limit reached: 90 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0175 A[LOOP:1: B:55:0x0173->B:56:0x0175, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022b  */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String, java.util.ArrayList, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String, java.util.ArrayList, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0106 -> B:26:0x00c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01f0 -> B:79:0x0229). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01fa -> B:79:0x0229). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ArrayList arrayList;
        Iterator it;
        int i;
        int i2;
        String str;
        j2a j2aVar;
        Object objA;
        int iG0;
        LinkedHashMap linkedHashMap;
        int size;
        int i3;
        Object objB;
        Iterator it2;
        fk6 fk6Var;
        Iterator it3;
        ?? r6;
        String str2;
        v2a v2aVar = this.t0;
        bq bqVar = v2aVar.a;
        byte b = this.r0;
        dj9 dj9Var = dj9.a;
        String str3 = this.u0;
        ?? r5 = 0;
        r5 = 0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                x32.R(obj);
                arrayList = new ArrayList();
                for (Object obj2 : this.s0) {
                    if (!xk1.c((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.i0 = arrayList;
                    this.r0 = (byte) 1;
                    Map map = v2a.c;
                    break;
                }
                return dj9Var;
            case 1:
                arrayList = this.i0;
                x32.R(obj);
                it = arrayList.iterator();
                i = 0;
                if (it.hasNext()) {
                    i2 = i + 1;
                    str = (String) it.next();
                    if (i > 0) {
                        this.i0 = null;
                        this.j0 = it;
                        this.k0 = str;
                        this.p0 = i2;
                        this.q0 = i;
                        this.r0 = (byte) 2;
                        if (s38.z0(500L, this) != jm1Var) {
                        }
                    }
                    int i4 = i;
                    Iterator it4 = it;
                    int i5 = i2;
                    j2aVar = new j2a(v2aVar, str3, str, null, (byte) 0);
                    this.i0 = null;
                    this.j0 = it4;
                    this.k0 = null;
                    this.p0 = i5;
                    this.q0 = i4;
                    this.r0 = (byte) 3;
                    if (uv8.b(j2aVar, this) != jm1Var) {
                        i = i5;
                        it = it4;
                        if (it.hasNext()) {
                            this.i0 = null;
                            this.j0 = null;
                            this.k0 = null;
                            this.r0 = (byte) 4;
                            objA = uv8.a(bqVar, str3, 100, this);
                            if (objA != jm1Var) {
                                qk6 qk6Var = (qk6) objA;
                                Map mapQ = m52.q(new gv0(qk6Var.b));
                                List list = qk6Var.b;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj3 : list) {
                                    oc9 oc9Var = (oc9) obj3;
                                    Integer num = (Integer) mapQ.get(oc9Var.a);
                                    if (num != null && num.intValue() == 1 && oc9Var.i != null) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                iG0 = r65.g0(j81.r0(arrayList2, 10));
                                if (iG0 < 16) {
                                    iG0 = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iG0);
                                size = arrayList2.size();
                                i3 = 0;
                                while (i3 < size) {
                                    Object obj4 = arrayList2.get(i3);
                                    i3++;
                                    oc9 oc9Var2 = (oc9) obj4;
                                    String str4 = oc9Var2.a;
                                    String str5 = oc9Var2.i;
                                    str5.getClass();
                                    linkedHashMap.put(str4, str5);
                                }
                                Map map2 = v2a.c;
                                f6 f6VarC = v2aVar.c();
                                this.i0 = null;
                                this.j0 = null;
                                this.k0 = null;
                                this.l0 = linkedHashMap;
                                this.r0 = (byte) 5;
                                objB = f6VarC.b(str3, this);
                                break;
                            }
                        }
                    }
                }
                return jm1Var;
            case 2:
                i = this.q0;
                i2 = this.p0;
                str = this.k0;
                it = this.j0;
                x32.R(obj);
                int i42 = i;
                Iterator it42 = it;
                int i52 = i2;
                j2aVar = new j2a(v2aVar, str3, str, null, (byte) 0);
                this.i0 = null;
                this.j0 = it42;
                this.k0 = null;
                this.p0 = i52;
                this.q0 = i42;
                this.r0 = (byte) 3;
                if (uv8.b(j2aVar, this) != jm1Var) {
                }
                return jm1Var;
            case 3:
                i = this.p0;
                Iterator it5 = this.j0;
                x32.R(obj);
                it = it5;
                if (it.hasNext()) {
                }
                return jm1Var;
            case 4:
                x32.R(obj);
                objA = obj;
                qk6 qk6Var2 = (qk6) objA;
                Map mapQ2 = m52.q(new gv0(qk6Var2.b));
                List list2 = qk6Var2.b;
                ArrayList arrayList22 = new ArrayList();
                while (r1.hasNext()) {
                }
                iG0 = r65.g0(j81.r0(arrayList22, 10));
                if (iG0 < 16) {
                }
                linkedHashMap = new LinkedHashMap(iG0);
                size = arrayList22.size();
                i3 = 0;
                while (i3 < size) {
                }
                Map map22 = v2a.c;
                f6 f6VarC2 = v2aVar.c();
                this.i0 = null;
                this.j0 = null;
                this.k0 = null;
                this.l0 = linkedHashMap;
                this.r0 = (byte) 5;
                objB = f6VarC2.b(str3, this);
                break;
            case 5:
                ?? r1 = this.l0;
                x32.R(obj);
                linkedHashMap = r1;
                objB = obj;
                it2 = ((List) objB).iterator();
                if (it2.hasNext()) {
                    fk6 fk6Var2 = (fk6) it2.next();
                    tj6 tj6VarW = bqVar.a().w();
                    String str6 = fk6Var2.a;
                    this.i0 = r5;
                    this.j0 = r5;
                    this.k0 = r5;
                    this.l0 = linkedHashMap;
                    this.m0 = it2;
                    this.n0 = fk6Var2;
                    this.o0 = r5;
                    this.r0 = (byte) 6;
                    Object objE = tj6VarW.e(str6, this);
                    if (objE != jm1Var) {
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        fk6Var = fk6Var2;
                        it3 = ((List) objE).iterator();
                        r6 = linkedHashMap2;
                        if (it3.hasNext()) {
                            jm6 jm6Var = (jm6) it3.next();
                            if (jm6Var.d == null && (str2 = (String) r6.get(jm6Var.c)) != null) {
                                Map map3 = v2a.c;
                                f6 f6VarC3 = v2aVar.c();
                                String str7 = fk6Var.a;
                                int i6 = jm6Var.b;
                                this.i0 = r5;
                                this.j0 = r5;
                                this.k0 = r5;
                                this.l0 = r6;
                                this.m0 = it2;
                                this.n0 = fk6Var;
                                this.o0 = it3;
                                this.r0 = (byte) 7;
                                Object objV = sd0.V(this, new c6((byte) 0, i6, str2, str7), f6VarC3.a, false, true);
                                if (objV != jm1Var) {
                                    break;
                                }
                                if (it3.hasNext()) {
                                    linkedHashMap = r6;
                                    r5 = r5;
                                    if (it2.hasNext()) {
                                    }
                                }
                            }
                            r5 = 0;
                            if (it3.hasNext()) {
                            }
                        }
                    }
                    return jm1Var;
                }
                return dj9Var;
            case 6:
                fk6 fk6Var3 = this.n0;
                it2 = this.m0;
                Map map4 = this.l0;
                x32.R(obj);
                fk6Var = fk6Var3;
                it3 = ((List) obj).iterator();
                r6 = map4;
                if (it3.hasNext()) {
                }
                break;
            case 7:
                it3 = this.o0;
                fk6 fk6Var4 = this.n0;
                Iterator it6 = this.m0;
                r6 = this.l0;
                x32.R(obj);
                fk6Var = fk6Var4;
                it2 = it6;
                r5 = 0;
                if (it3.hasNext()) {
                }
                break;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
