package defpackage;

import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fl6 extends vt8 implements h13 {
    public final /* synthetic */ byte i0 = 2;
    public Iterator j0;
    public byte k0;
    public final /* synthetic */ Serializable l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl6(ArrayList arrayList, f6 f6Var, x2a x2aVar, HashSet hashSet, ek1 ek1Var) {
        super(1, ek1Var);
        this.n0 = arrayList;
        this.o0 = f6Var;
        this.p0 = x2aVar;
        this.l0 = hashSet;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Serializable serializable = this.l0;
        Object obj2 = this.p0;
        switch (b) {
            case 0:
                return new fl6((tj6) obj2, (String) serializable, (List) this.n0, (ek1) obj).q(dj9Var);
            case 1:
                return new fl6((ArrayList) this.o0, (String) serializable, (String) obj2, (ek1) obj).q(dj9Var);
            default:
                return new fl6((ArrayList) this.n0, (f6) this.o0, (x2a) obj2, (HashSet) serializable, (ek1) obj).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0225, code lost:
    
        if (r3 != r7) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x027b, code lost:
    
        if (r2 == r9) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x033c, code lost:
    
        if (r0 != r9) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x00dd, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0229, code lost:
    
        if (r0 != r7) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0340, code lost:
    
        if (r6 != r9) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:?, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fc, code lost:
    
        if (r2 == r0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d4, code lost:
    
        if (r10 == r7) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x022b -> B:106:0x0230). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x02cd -> B:116:0x0263). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:135:0x02d5 -> B:116:0x0263). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x0315 -> B:161:0x0340). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:154:0x0317 -> B:161:0x0340). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0152 -> B:45:0x0105). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01df -> B:96:0x01f7). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object objE;
        List list;
        Iterator it;
        Map map;
        List list2;
        int i;
        Iterator it2;
        v2a v2aVar;
        v2a v2aVar2;
        Iterator it3;
        jm6 jm6Var;
        Object tg7Var;
        String str;
        jm6 jm6Var2;
        Object objH;
        Iterator it4;
        Object objV;
        Iterator it5;
        bc bcVar;
        dc dcVar;
        dc dcVarA;
        Object objV2;
        Iterator it6;
        Iterator it7;
        String str2;
        Object objV3;
        byte b = 0;
        Throwable th = null;
        switch (this.i0) {
            case 0:
                dj9 dj9Var = dj9.a;
                String str3 = (String) this.l0;
                tj6 tj6Var = (tj6) this.p0;
                jm1 jm1Var = jm1.X;
                byte b2 = this.k0;
                if (b2 == 0) {
                    x32.R(obj);
                    this.k0 = (byte) 1;
                    objE = tj6Var.e(str3, this);
                    break;
                } else if (b2 == 1) {
                    x32.R(obj);
                    objE = obj;
                } else {
                    if (b2 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = this.j0;
                    map = (Map) this.o0;
                    list = (List) this.m0;
                    x32.R(obj);
                    Throwable th2 = th;
                    th = th2;
                    if (!it.hasNext()) {
                        jm6 jm6Var3 = (jm6) it.next();
                        String str4 = jm6Var3.d;
                        String str5 = jm6Var3.c;
                        if (str4 != null || (list2 = (List) map.get(str5)) == null) {
                            Throwable th22 = th;
                        } else {
                            if (list == null || !list.isEmpty()) {
                                Iterator it8 = list.iterator();
                                int i2 = 0;
                                while (it8.hasNext()) {
                                    Throwable th3 = th;
                                    if (tt3.o0(((jm6) it8.next()).c, str5) && (i2 = i2 + 1) < 0) {
                                        r55.k0();
                                        throw th3;
                                    }
                                    th = th3;
                                }
                                th22 = th;
                                i = i2;
                            } else {
                                th22 = th;
                                i = 0;
                            }
                            if (list2.size() == 1 && i == 1) {
                                int i3 = jm6Var3.b;
                                String str6 = (String) ((g76) list2.get(0)).Y;
                                this.m0 = list;
                                this.o0 = map;
                                this.j0 = it;
                                this.k0 = (byte) 2;
                                Object objV4 = sd0.V(this, new c6((byte) 1, i3, str6, str3), tj6Var.a, false, true);
                                if (objV4 != jm1Var) {
                                    break;
                                }
                                if (!it.hasNext()) {
                                    return dj9Var;
                                }
                            }
                        }
                        th = th22;
                        if (!it.hasNext()) {
                        }
                    }
                }
                List list3 = (List) objE;
                List list4 = (List) this.n0;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : list4) {
                    String str7 = (String) ((g76) obj2).X;
                    Object arrayList = linkedHashMap.get(str7);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(str7, arrayList);
                    }
                    ((List) arrayList).add(obj2);
                }
                list = list3;
                it = list3.iterator();
                map = linkedHashMap;
                if (!it.hasNext()) {
                }
                break;
            case 1:
                dj9 dj9Var2 = dj9.a;
                jm1 jm1Var2 = jm1.X;
                byte b3 = this.k0;
                if (b3 == 0) {
                    x32.R(obj);
                    v2a v2aVar3 = sd0.s;
                    if (v2aVar3 == null || !v2aVar3.d()) {
                        v2aVar3 = null;
                    }
                    if (v2aVar3 != null) {
                        it2 = ((ArrayList) this.o0).iterator();
                        v2aVar = v2aVar3;
                        if (it2.hasNext()) {
                        }
                    }
                    return dj9Var2;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jm6Var = (jm6) this.n0;
                    it3 = this.j0;
                    v2aVar2 = (v2a) this.m0;
                    try {
                        x32.R(obj);
                    } catch (Throwable th4) {
                        tg7Var = new tg7(th4);
                    }
                    tg7Var = dj9Var2;
                    Throwable thA = ug7.a(tg7Var);
                    if (thA != null) {
                        wl1.A("removing ", jm6Var.c, " on YouTube failed", "AuvalysPlaylists", thA);
                    }
                    it2 = it3;
                    v2aVar = v2aVar2;
                    if (it2.hasNext()) {
                        jm6Var2 = (jm6) it2.next();
                        il6 il6Var = il6.a;
                        il6.j((String) this.l0);
                        str = jm6Var2.d;
                        if (str == null) {
                            String str8 = (String) this.p0;
                            String str9 = jm6Var2.c;
                            this.m0 = v2aVar;
                            this.j0 = it2;
                            this.n0 = jm6Var2;
                            this.k0 = (byte) 1;
                            objH = il6Var.h(str8, str9, this);
                            break;
                        } else {
                            v2aVar2 = v2aVar;
                            it3 = it2;
                            jm6Var = jm6Var2;
                            if (str != null) {
                                Log.w("AuvalysPlaylists", "entry of " + jm6Var.c + " not found on YouTube; not removed there");
                                it2 = it3;
                                v2aVar = v2aVar2;
                                if (it2.hasNext()) {
                                }
                            } else {
                                il6 il6Var2 = il6.a;
                                String str10 = (String) this.p0;
                                List listY = r55.Y(new g76(str, jm6Var.c));
                                this.m0 = v2aVar2;
                                this.j0 = it3;
                                this.n0 = jm6Var;
                                this.k0 = (byte) 2;
                                v2aVar2.getClass();
                                Object objE2 = v2aVar2.e(this, new o2a(null, v2aVar2, str10, listY), dj9Var2, "remove from playlist");
                                if (objE2 != jm1Var2) {
                                    break;
                                }
                                Throwable thA2 = ug7.a(tg7Var);
                                if (thA2 != null) {
                                }
                                it2 = it3;
                                v2aVar = v2aVar2;
                                if (it2.hasNext()) {
                                }
                            }
                        }
                        return jm1Var2;
                    }
                    return dj9Var2;
                }
                jm6Var2 = (jm6) this.n0;
                it2 = this.j0;
                v2aVar = (v2a) this.m0;
                x32.R(obj);
                objH = obj;
                str = (String) objH;
                v2aVar2 = v2aVar;
                it3 = it2;
                jm6Var = jm6Var2;
                if (str != null) {
                }
                break;
            default:
                jm1 jm1Var3 = jm1.X;
                dj9 dj9Var3 = dj9.a;
                f6 f6Var = (f6) this.o0;
                byte b4 = this.k0;
                byte b5 = 4;
                if (b4 == 0) {
                    x32.R(obj);
                    it4 = ((ArrayList) this.n0).iterator();
                    if (!it4.hasNext()) {
                    }
                    return jm1Var3;
                }
                if (b4 == 1) {
                    bcVar = (bc) this.m0;
                    it5 = this.j0;
                    x32.R(obj);
                    objV = obj;
                    dcVar = (dc) objV;
                    dcVarA = dc.a(xk1.f(bcVar, dcVar), null, null, null, null, null, null, null, null, dcVar == null ? dcVar.j : System.currentTimeMillis(), 1535);
                    if (dcVarA.equals(dcVar)) {
                    }
                    if (!it4.hasNext()) {
                    }
                    return jm1Var3;
                }
                if (b4 == 2) {
                    it4 = this.j0;
                    x32.R(obj);
                    if (!it4.hasNext()) {
                        bc bcVar2 = (bc) it4.next();
                        String str11 = bcVar2.a;
                        this.j0 = it4;
                        this.m0 = bcVar2;
                        this.k0 = (byte) 1;
                        objV = sd0.V(this, new w5(str11, (byte) 7), f6Var.a, true, false);
                        if (objV != jm1Var3) {
                            it5 = it4;
                            bcVar = bcVar2;
                            dcVar = (dc) objV;
                            dcVarA = dc.a(xk1.f(bcVar, dcVar), null, null, null, null, null, null, null, null, dcVar == null ? dcVar.j : System.currentTimeMillis(), 1535);
                            if (dcVarA.equals(dcVar)) {
                                this.j0 = it5;
                                this.m0 = null;
                                this.k0 = (byte) 2;
                                Object objV5 = sd0.V(this, new y(f6Var, dcVarA, (byte) 8), f6Var.a, false, true);
                                if (objV5 != jm1Var3) {
                                    objV5 = dj9Var3;
                                }
                                if (objV5 != jm1Var3) {
                                    it4 = it5;
                                }
                            }
                            if (!it4.hasNext()) {
                                if (((x2a) this.p0).b) {
                                    this.j0 = null;
                                    this.m0 = null;
                                    this.k0 = (byte) 3;
                                    objV2 = sd0.V(this, new i3((byte) 22), f6Var.a, true, false);
                                    break;
                                }
                                return dj9Var3;
                            }
                        }
                    }
                    return jm1Var3;
                }
                if (b4 == 3) {
                    x32.R(obj);
                    objV2 = obj;
                    it6 = ((List) objV2).iterator();
                    while (it6.hasNext()) {
                    }
                    return dj9Var3;
                }
                if (b4 == 4) {
                    str2 = (String) this.m0;
                    it7 = this.j0;
                    x32.R(obj);
                    this.j0 = it7;
                    this.m0 = null;
                    this.k0 = (byte) 5;
                    objV3 = sd0.V(this, new w5(str2, b5), f6Var.a, false, true);
                    if (objV3 != jm1Var3) {
                    }
                    if (objV3 != jm1Var3) {
                    }
                    return jm1Var3;
                }
                if (b4 != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it6 = this.j0;
                x32.R(obj);
                while (it6.hasNext()) {
                    String str12 = (String) it6.next();
                    if (!((HashSet) this.l0).contains(str12)) {
                        this.j0 = it6;
                        this.m0 = str12;
                        this.k0 = (byte) 4;
                        Object objV6 = sd0.V(this, new w5(str12, b), f6Var.a, false, true);
                        if (objV6 != jm1Var3) {
                            objV6 = dj9Var3;
                        }
                        if (objV6 != jm1Var3) {
                            it7 = it6;
                            str2 = str12;
                            this.j0 = it7;
                            this.m0 = null;
                            this.k0 = (byte) 5;
                            objV3 = sd0.V(this, new w5(str2, b5), f6Var.a, false, true);
                            if (objV3 != jm1Var3) {
                                objV3 = dj9Var3;
                            }
                            if (objV3 != jm1Var3) {
                                it6 = it7;
                                while (it6.hasNext()) {
                                }
                            }
                        }
                        return jm1Var3;
                    }
                }
                return dj9Var3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl6(tj6 tj6Var, String str, List list, ek1 ek1Var) {
        super(1, ek1Var);
        this.p0 = tj6Var;
        this.l0 = str;
        this.n0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl6(ArrayList arrayList, String str, String str2, ek1 ek1Var) {
        super(1, ek1Var);
        this.o0 = arrayList;
        this.l0 = str;
        this.p0 = str2;
    }
}
