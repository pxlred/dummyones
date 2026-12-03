package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uc3 extends vt8 implements v13 {
    public id3 i0;
    public pz1 j0;
    public pz1 k0;
    public Object l0;
    public List m0;
    public List n0;
    public boolean o0;
    public byte p0;
    public /* synthetic */ Object q0;
    public final /* synthetic */ bq r0;
    public final /* synthetic */ List s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc3(bq bqVar, ek1 ek1Var, List list) {
        super(2, ek1Var);
        this.r0 = bqVar;
        this.s0 = list;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((uc3) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        uc3 uc3Var = new uc3(this.r0, ek1Var, this.s0);
        uc3Var.q0 = obj;
        return uc3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(1:97)|(1:(1:(1:(1:(10:8|73|(3:75|(1:77)|(1:80))|81|(4:84|(3:104|86|107)(1:106)|105|82)|103|87|(1:90)|91|92)(2:9|10))(12:11|53|(1:55)|56|(4:59|(1:110)(2:62|109)|63|57)|108|64|(3:66|(3:112|68|115)(1:114)|113)|111|69|(10:72|73|(0)|81|(1:82)|103|87|(0)|91|92)|71))(12:12|101|13|14|38|(2:41|39)|116|43|(1:49)|50|(10:53|(0)|56|(1:57)|108|64|(0)|111|69|(0))|71))(3:17|18|19))(3:22|23|(2:25|71))|26|(2:29|27)|117|(1:33)|99|34|(8:37|38|(1:39)|116|43|(0)|50|(0))|71|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0148, code lost:
    
        r15 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x014a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011f A[Catch: Exception -> 0x0056, CancellationException -> 0x029c, LOOP:3: B:39:0x0119->B:41:0x011f, LOOP_END, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x029c, blocks: (B:13:0x004f, B:38:0x0108, B:39:0x0119, B:41:0x011f, B:34:0x00e6), top: B:97:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017b A[PHI: r0 r2 r3 r4 r6
      0x017b: PHI (r0v16 boolean) = (r0v12 boolean), (r0v38 boolean) binds: [B:51:0x0177, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x017b: PHI (r2v8 java.util.List) = (r2v6 java.util.List), (r2v29 java.util.List) binds: [B:51:0x0177, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x017b: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v12 java.lang.Object) binds: [B:51:0x0177, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x017b: PHI (r4v2 pz1) = (r4v1 pz1), (r4v6 pz1) binds: [B:51:0x0177, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x017b: PHI (r6v12 ??) = (r6v9 ??), (r6v23 ??) binds: [B:51:0x0177, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0244  */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18, types: [pz1] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [pz1] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17, types: [pz1] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [pz1] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [pz1] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ?? arrayList;
        List list;
        Object objV;
        ?? arrayList2;
        boolean z;
        pz1 pz1Var;
        List list2;
        Object objH0;
        Iterator it;
        List<nj6> list3;
        ArrayList arrayList3;
        int size;
        int i;
        Object objH02;
        List list4;
        List list5;
        id3 id3VarD;
        Object objV2;
        im1 im1Var = (im1) this.q0;
        ?? r2 = this.p0;
        ?? r7 = 4;
        ?? r9 = 2;
        ge2 ge2Var = ge2.X;
        jm1 jm1Var = jm1.X;
        try {
            try {
            } catch (CancellationException e) {
                throw e;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            fo0.B("home: ", e3.getClass().getSimpleName(), ": ", e3.getMessage(), "Auvalys");
            arrayList = null;
        }
        if (r2 == 0) {
            x32.R(obj);
            bq bqVar = this.r0;
            aj0 aj0Var = bqVar.f;
            id3VarD = bqVar.a().D();
            boolean zC = ((wq3) aj0Var.X).c();
            qz1 qz1VarV = rr5.v(im1Var, null, new tc3(zC, aj0Var, null, (byte) 1), 3);
            qz1 qz1VarV2 = rr5.v(im1Var, null, new tc3(zC, aj0Var, null, (byte) 0), 3);
            this.q0 = null;
            this.i0 = id3VarD;
            this.j0 = qz1VarV;
            this.k0 = qz1VarV2;
            this.o0 = zC;
            this.p0 = (byte) 1;
            objV2 = sd0.V(this, new sc3((byte) 5), id3VarD.a, true, false);
            r2 = zC;
            r7 = qz1VarV2;
            r9 = qz1VarV;
            if (objV2 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (r2 != 1) {
                if (r2 == 2) {
                    r2 = this.o0;
                    list = (List) this.l0;
                    r7 = this.k0;
                    r9 = this.j0;
                    try {
                        x32.R(obj);
                        objV = obj;
                        r2 = r2;
                        r7 = r7;
                        r9 = r9;
                        Iterable iterable = (Iterable) objV;
                        arrayList2 = new ArrayList(j81.r0(iterable, 10));
                        it = iterable.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(oc9.b(xk1.k((xb8) it.next()), null, null, null, null, null, null, null, null, 130047));
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                        arrayList2 = null;
                        z = r2;
                        pz1Var = r7;
                        list2 = list;
                        if (arrayList2 == null) {
                        }
                        this.q0 = null;
                        this.i0 = null;
                        this.j0 = null;
                        this.k0 = pz1Var;
                        this.l0 = null;
                        this.m0 = arrayList2;
                        this.n0 = list2;
                        this.o0 = z;
                        this.p0 = (byte) 3;
                        objH0 = r9.h0(this);
                        if (objH0 != jm1Var) {
                        }
                        return jm1Var;
                    }
                    z = r2;
                    pz1Var = r7;
                    list2 = list;
                    if (arrayList2 == null) {
                        arrayList2 = ge2Var;
                    }
                    this.q0 = null;
                    this.i0 = null;
                    this.j0 = null;
                    this.k0 = pz1Var;
                    this.l0 = null;
                    this.m0 = arrayList2;
                    this.n0 = list2;
                    this.o0 = z;
                    this.p0 = (byte) 3;
                    objH0 = r9.h0(this);
                    if (objH0 != jm1Var) {
                        list3 = (List) objH0;
                        if (list3 == null) {
                        }
                        ArrayList arrayList4 = new ArrayList(j81.r0(list3, 10));
                        while (r3.hasNext()) {
                        }
                        ArrayList arrayListB1 = i81.b1(list2, arrayList4);
                        HashSet hashSet = new HashSet();
                        arrayList3 = new ArrayList();
                        size = arrayListB1.size();
                        i = 0;
                        while (i < size) {
                        }
                        this.q0 = null;
                        this.i0 = null;
                        this.j0 = null;
                        this.k0 = null;
                        this.l0 = null;
                        this.m0 = arrayList2;
                        this.n0 = arrayList3;
                        this.o0 = z;
                        this.p0 = (byte) 4;
                        objH02 = pz1Var.h0(this);
                        if (objH02 != jm1Var) {
                        }
                    }
                    return jm1Var;
                }
                if (r2 != 3) {
                    if (r2 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r0 = this.n0;
                    list4 = this.m0;
                    x32.R(obj);
                    arrayList3 = r0;
                    objH02 = obj;
                    list5 = (List) objH02;
                    if (list5 != null) {
                        List list6 = list5.isEmpty() ? null : list5;
                        if (list6 != null) {
                            list4 = list6;
                        }
                    }
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj2 : list4) {
                        if (hashSet2.add(((oc9) obj2).a)) {
                            arrayList5.add(obj2);
                        }
                    }
                    ge2 ge2VarI0 = ge2Var;
                    if (arrayList3.isEmpty()) {
                        ge2VarI0 = nx7.i0(nx7.h0(new v42((byte) 0, new sc3((byte) 2), new tp2(new ee9(new tp2(new tp2(new rr2(new tt(this.s0, (byte) 1), new ah2((byte) 29), rx7.l0), true, jk.j0), true, new sc3((byte) 0)), new sc3((byte) 1)), false, new fs7((byte) 15))), 10));
                    }
                    return new xm6(arrayList5, arrayList3, ge2VarI0);
                }
                z = this.o0;
                list2 = this.n0;
                List list7 = this.m0;
                pz1Var = this.k0;
                x32.R(obj);
                arrayList2 = list7;
                objH0 = obj;
                list3 = (List) objH0;
                if (list3 == null) {
                    list3 = ge2Var;
                }
                ArrayList arrayList42 = new ArrayList(j81.r0(list3, 10));
                for (nj6 nj6VarB : list3) {
                    if (!nj6VarB.f) {
                        nj6VarB = nj6.b(nj6VarB, null, null, null, null, null, 95);
                    }
                    arrayList42.add(nj6VarB);
                }
                ArrayList arrayListB12 = i81.b1(list2, arrayList42);
                HashSet hashSet3 = new HashSet();
                arrayList3 = new ArrayList();
                size = arrayListB12.size();
                i = 0;
                while (i < size) {
                    Object obj3 = arrayListB12.get(i);
                    i++;
                    if (hashSet3.add(rp8.m0(rp8.m0(((nj6) obj3).a, "VL"), "MPSP"))) {
                        arrayList3.add(obj3);
                    }
                }
                this.q0 = null;
                this.i0 = null;
                this.j0 = null;
                this.k0 = null;
                this.l0 = null;
                this.m0 = arrayList2;
                this.n0 = arrayList3;
                this.o0 = z;
                this.p0 = (byte) 4;
                objH02 = pz1Var.h0(this);
                if (objH02 != jm1Var) {
                    list4 = arrayList2;
                    list5 = (List) objH02;
                    if (list5 != null) {
                    }
                    HashSet hashSet22 = new HashSet();
                    ArrayList arrayList52 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    ge2 ge2VarI02 = ge2Var;
                    if (arrayList3.isEmpty()) {
                    }
                    return new xm6(arrayList52, arrayList3, ge2VarI02);
                }
                return jm1Var;
            }
            boolean z2 = this.o0;
            pz1 pz1Var2 = this.k0;
            pz1 pz1Var3 = this.j0;
            id3VarD = this.i0;
            x32.R(obj);
            objV2 = obj;
            r2 = z2;
            r7 = pz1Var2;
            r9 = pz1Var3;
        }
        Iterable iterable2 = (Iterable) objV2;
        arrayList = new ArrayList(j81.r0(iterable2, 10));
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            arrayList.add(xk1.i((wm6) it2.next()));
        }
        if (arrayList == null) {
            arrayList = ge2Var;
        }
        this.q0 = null;
        this.i0 = null;
        this.j0 = r9;
        this.k0 = r7;
        this.l0 = arrayList;
        this.o0 = r2;
        this.p0 = (byte) 2;
        objV = sd0.V(this, new sc3((byte) 12), id3VarD.a, true, false);
        if (objV != jm1Var) {
            list = arrayList;
            r2 = r2;
            r7 = r7;
            r9 = r9;
            Iterable iterable3 = (Iterable) objV;
            arrayList2 = new ArrayList(j81.r0(iterable3, 10));
            it = iterable3.iterator();
            while (it.hasNext()) {
            }
            z = r2;
            pz1Var = r7;
            list2 = list;
            if (arrayList2 == null) {
            }
            this.q0 = null;
            this.i0 = null;
            this.j0 = null;
            this.k0 = pz1Var;
            this.l0 = null;
            this.m0 = arrayList2;
            this.n0 = list2;
            this.o0 = z;
            this.p0 = (byte) 3;
            objH0 = r9.h0(this);
            if (objH0 != jm1Var) {
            }
        }
        return jm1Var;
    }
}
