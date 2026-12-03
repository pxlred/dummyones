package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lw4 extends vt8 implements h13 {
    public final /* synthetic */ byte i0 = 0;
    public byte j0;
    public List k0;
    public final /* synthetic */ long l0;
    public Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw4(tj6 tj6Var, fk6 fk6Var, List list, bq bqVar, long j, String str, ek1 ek1Var) {
        super(1, ek1Var);
        this.m0 = tj6Var;
        this.n0 = fk6Var;
        this.k0 = list;
        this.o0 = bqVar;
        this.l0 = j;
        this.p0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.p0;
        Object obj3 = this.o0;
        Object obj4 = this.n0;
        switch (b) {
            case 0:
                return new lw4((ArrayList) obj4, (AuvalysDatabase) obj2, this.l0, (ArrayList) obj3, (ek1) obj).q(dj9Var);
            default:
                return new lw4((tj6) this.m0, (fk6) obj4, this.k0, (bq) obj3, this.l0, (String) obj2, (ek1) obj).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x015b, code lost:
    
        if (r6 != r7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015f, code lost:
    
        if (r3 != r7) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3 A[LOOP:0: B:30:0x00ad->B:32:0x00b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0170 A[PHI: r1
      0x0170: PHI (r1v5 java.util.Iterator) = (r1v2 java.util.Iterator), (r1v3 java.util.Iterator), (r1v10 java.util.Iterator) binds: [B:59:0x0163, B:75:0x01ea, B:44:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01dc A[PHI: r0 r1
      0x01dc: PHI (r0v9 java.util.List) = (r0v11 java.util.List), (r0v18 java.util.List) binds: [B:72:0x01d9, B:46:0x00f1] A[DONT_GENERATE, DONT_INLINE]
      0x01dc: PHI (r1v3 java.util.Iterator) = (r1v4 java.util.Iterator), (r1v9 java.util.Iterator) binds: [B:72:0x01d9, B:46:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01ea -> B:60:0x0170). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Iterator it;
        Iterator it2;
        List list;
        l52 l52VarP;
        Object objV;
        il6 il6Var;
        bq bqVar;
        ArrayList arrayList;
        Iterator it3;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.o0;
        Object obj3 = this.p0;
        Object obj4 = this.n0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                AuvalysDatabase auvalysDatabase = (AuvalysDatabase) obj3;
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    it = i81.C0((ArrayList) obj4, 500).iterator();
                    if (it.hasNext()) {
                    }
                } else if (b2 == 1) {
                    it = (Iterator) this.m0;
                    x32.R(obj);
                    if (it.hasNext()) {
                        List list2 = (List) it.next();
                        jv4 jv4VarS = auvalysDatabase.s();
                        Long l = new Long(this.l0);
                        this.m0 = it;
                        this.k0 = null;
                        this.j0 = (byte) 1;
                        jv4VarS.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append("UPDATE local_file SET missingSince = ? WHERE songId IN (");
                        Object objV2 = sd0.V(this, new iv4(fo0.q(list2, sb, ")"), l, list2, (byte) 0), jv4VarS.a, false, true);
                        if (objV2 != jm1Var) {
                            break;
                        }
                        if (it.hasNext()) {
                            it2 = i81.C0((ArrayList) obj2, 500).iterator();
                            if (it2.hasNext()) {
                            }
                        }
                    }
                } else {
                    if (b2 == 2) {
                        list = this.k0;
                        it2 = (Iterator) this.m0;
                        x32.R(obj);
                        vb8 vb8VarA = auvalysDatabase.A();
                        this.m0 = it2;
                        this.k0 = list;
                        this.j0 = (byte) 3;
                        vb8VarA.getClass();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("DELETE FROM song WHERE id IN (");
                        objV = sd0.V(this, new z5(fo0.q(list, sb2, ")"), list, (byte) 17), vb8VarA.a, false, true);
                        if (objV != jm1Var) {
                        }
                        if (objV != jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (b2 == 3) {
                        list = this.k0;
                        it2 = (Iterator) this.m0;
                        x32.R(obj);
                        l52VarP = auvalysDatabase.p();
                        this.m0 = it2;
                        this.k0 = null;
                        this.j0 = (byte) 4;
                        if (l52VarP.c(list, this) != jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (b2 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Iterator it4 = (Iterator) this.m0;
                    x32.R(obj);
                    it2 = it4;
                    if (it2.hasNext()) {
                        list = (List) it2.next();
                        jv4 jv4VarS2 = auvalysDatabase.s();
                        this.m0 = it2;
                        this.k0 = list;
                        this.j0 = (byte) 2;
                        jv4VarS2.getClass();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("DELETE FROM local_file WHERE songId IN (");
                        Object objV3 = sd0.V(this, new z5(fo0.q(list, sb3, ")"), list, (byte) 8), jv4VarS2.a, false, true);
                        if (objV3 != jm1Var) {
                            objV3 = dj9Var;
                        }
                        if (objV3 != jm1Var) {
                            vb8 vb8VarA2 = auvalysDatabase.A();
                            this.m0 = it2;
                            this.k0 = list;
                            this.j0 = (byte) 3;
                            vb8VarA2.getClass();
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append("DELETE FROM song WHERE id IN (");
                            objV = sd0.V(this, new z5(fo0.q(list, sb22, ")"), list, (byte) 17), vb8VarA2.a, false, true);
                            if (objV != jm1Var) {
                                objV = dj9Var;
                            }
                            if (objV != jm1Var) {
                                l52VarP = auvalysDatabase.p();
                                this.m0 = it2;
                                this.k0 = null;
                                this.j0 = (byte) 4;
                                if (l52VarP.c(list, this) != jm1Var) {
                                    if (it2.hasNext()) {
                                        return dj9Var;
                                    }
                                }
                            }
                        }
                        return jm1Var;
                    }
                }
                break;
            default:
                tj6 tj6Var = (tj6) this.m0;
                List list3 = this.k0;
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (tj6Var.l((fk6) obj4, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    il6Var = il6.a;
                    bqVar = (bq) obj2;
                    arrayList = new ArrayList(j81.r0(list3, 10));
                    it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((xb8) it3.next()).a);
                    }
                    this.j0 = (byte) 3;
                    if (il6Var.k(bqVar, arrayList, this.l0, this) != jm1Var) {
                        return dj9Var;
                    }
                    return jm1Var;
                }
                x32.R(obj);
                if (list3.isEmpty()) {
                    return dj9Var;
                }
                String str = (String) obj3;
                ArrayList arrayList2 = new ArrayList(j81.r0(list3, 10));
                int i = 0;
                for (Object obj5 : list3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        r55.l0();
                        throw null;
                    }
                    arrayList2.add(new jm6(i, this.l0, str, ((xb8) obj5).a, null));
                    i = i2;
                }
                this.j0 = (byte) 2;
                if (tj6Var.g(arrayList2, this) != jm1Var) {
                    il6Var = il6.a;
                    bqVar = (bq) obj2;
                    arrayList = new ArrayList(j81.r0(list3, 10));
                    it3 = list3.iterator();
                    while (it3.hasNext()) {
                    }
                    this.j0 = (byte) 3;
                    if (il6Var.k(bqVar, arrayList, this.l0, this) != jm1Var) {
                    }
                }
                return jm1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw4(ArrayList arrayList, AuvalysDatabase auvalysDatabase, long j, ArrayList arrayList2, ek1 ek1Var) {
        super(1, ek1Var);
        this.n0 = arrayList;
        this.p0 = auvalysDatabase;
        this.l0 = j;
        this.o0 = arrayList2;
    }
}
