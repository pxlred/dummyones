package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rc3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public byte j0;
    public long k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc3(a28 a28Var, Application application, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = a28Var;
        this.o0 = application;
        this.k0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((rc3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        switch (b) {
            case 0:
                return new rc3((bq) obj2, ek1Var);
            default:
                rc3 rc3Var = new rc3((a28) this.n0, (Application) obj2, this.k0, ek1Var);
                rc3Var.m0 = obj;
                return rc3Var;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:146|(1:(1:(1:(9:76|155|77|78|130|131|(1:137)|138|139)(2:81|169))(11:82|163|83|84|112|(1:120)(1:121)|122|(2:125|123)|161|126|(1:172)(6:129|130|131|(0)|138|139)))(4:87|153|88|89))(4:92|158|93|(1:170)(1:96))|97|(1:103)(1:104)|105|151|106|107|156|108|(1:171)(8:111|112|(0)(0)|122|(1:123)|161|126|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01e9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01ea, code lost:
    
        r1 = r2;
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01ed, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01ee, code lost:
    
        r2 = r1;
        r4 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022b A[LOOP:1: B:123:0x0225->B:125:0x022b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ff  */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.List] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long j;
        Object objD;
        ge2 ge2Var;
        long j2;
        List list;
        Object objF;
        ge2 ge2Var2;
        ge2 ge2Var3;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        List list2;
        Object objE;
        Object tg7Var;
        Object tg7Var2;
        List list3;
        a28 a28Var;
        Object objX0;
        Object objF2;
        pt9 pt9Var;
        pt9 pt9Var2;
        Object objB;
        ti3 ti3Var;
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        ge2 ge2Var4 = ge2.X;
        Object obj2 = this.o0;
        ge2 ge2Var5 = null;
        switch (b) {
            case 0:
                bq bqVar = (bq) obj2;
                byte b2 = this.j0;
                try {
                    try {
                        try {
                            if (b2 == 0) {
                                x32.R(obj);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                try {
                                    bd3 bd3Var = bd3.a;
                                    this.k0 = jCurrentTimeMillis;
                                    this.j0 = (byte) 1;
                                    objD = bd3Var.d(bqVar, jCurrentTimeMillis, this);
                                    if (objD == jm1Var) {
                                        return jm1Var;
                                    }
                                    j = jCurrentTimeMillis;
                                } catch (Exception e) {
                                    e = e;
                                    j = jCurrentTimeMillis;
                                    fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                                    ge2Var = null;
                                    if (ge2Var == null) {
                                    }
                                    bq bqVar2 = (bq) obj2;
                                    bd3 bd3Var2 = bd3.a;
                                    this.l0 = ge2Var;
                                    this.k0 = j;
                                    this.j0 = (byte) 2;
                                    long j3 = j;
                                    ge2 ge2Var6 = ge2Var;
                                    objF = bd3Var2.f(bqVar2, j3, ge2Var6, this);
                                    if (objF == jm1Var) {
                                    }
                                }
                            } else {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 != 3) {
                                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        arrayList2 = (ArrayList) this.n0;
                                        list2 = (List) this.m0;
                                        try {
                                            x32.R(obj);
                                            objE = obj;
                                            ge2Var5 = (List) objE;
                                        } catch (Exception e2) {
                                            e = e2;
                                            fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                                            if (ge2Var5 != null) {
                                            }
                                            return new jc3(list2, arrayList2, ge2Var4);
                                        }
                                        if (ge2Var5 != null) {
                                            ge2Var4 = ge2Var5;
                                        }
                                        return new jc3(list2, arrayList2, ge2Var4);
                                    }
                                    j2 = this.k0;
                                    list = (List) this.l0;
                                    try {
                                        try {
                                            x32.R(obj);
                                            objF = obj;
                                            ge2Var2 = (List) objF;
                                        } catch (Exception e3) {
                                            e = e3;
                                            fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                                            ge2Var2 = null;
                                            if (ge2Var2 != null) {
                                            }
                                            list.getClass();
                                            List listV1 = i81.v1(list);
                                            Collections.shuffle(listV1);
                                            List listM1 = i81.m1(listV1, 20);
                                            arrayList = new ArrayList(j81.r0(listM1, 10));
                                            it = listM1.iterator();
                                            while (it.hasNext()) {
                                            }
                                            bd3 bd3Var3 = bd3.a;
                                            this.l0 = null;
                                            this.m0 = ge2Var3;
                                            this.n0 = arrayList;
                                            this.k0 = j2;
                                            this.j0 = (byte) 3;
                                            objE = bd3Var3.e(bqVar, j2, this);
                                            if (objE != jm1Var) {
                                            }
                                        }
                                        bd3 bd3Var32 = bd3.a;
                                        this.l0 = null;
                                        this.m0 = ge2Var3;
                                        this.n0 = arrayList;
                                        this.k0 = j2;
                                        this.j0 = (byte) 3;
                                        objE = bd3Var32.e(bqVar, j2, this);
                                    } catch (Exception e4) {
                                        e = e4;
                                        arrayList2 = arrayList;
                                        list2 = ge2Var3;
                                        fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                                        if (ge2Var5 != null) {
                                        }
                                        return new jc3(list2, arrayList2, ge2Var4);
                                    }
                                    ge2Var3 = ge2Var2 != null ? ge2Var4 : ge2Var2;
                                    list.getClass();
                                    List listV12 = i81.v1(list);
                                    Collections.shuffle(listV12);
                                    List listM12 = i81.m1(listV12, 20);
                                    arrayList = new ArrayList(j81.r0(listM12, 10));
                                    it = listM12.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(xk1.k((xb8) it.next()));
                                    }
                                    if (objE != jm1Var) {
                                        return jm1Var;
                                    }
                                    arrayList2 = arrayList;
                                    list2 = ge2Var3;
                                    ge2Var5 = (List) objE;
                                    if (ge2Var5 != null) {
                                    }
                                    return new jc3(list2, arrayList2, ge2Var4);
                                }
                                j = this.k0;
                                try {
                                    x32.R(obj);
                                    objD = obj;
                                } catch (Exception e5) {
                                    e = e5;
                                    fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                                    ge2Var = null;
                                    if (ge2Var == null) {
                                    }
                                    bq bqVar22 = (bq) obj2;
                                    bd3 bd3Var22 = bd3.a;
                                    this.l0 = ge2Var;
                                    this.k0 = j;
                                    this.j0 = (byte) 2;
                                    long j32 = j;
                                    ge2 ge2Var62 = ge2Var;
                                    objF = bd3Var22.f(bqVar22, j32, ge2Var62, this);
                                    if (objF == jm1Var) {
                                    }
                                }
                            }
                            ge2Var = (List) objD;
                            ge2 ge2Var7 = ge2Var == null ? ge2Var4 : ge2Var;
                            bq bqVar222 = (bq) obj2;
                            bd3 bd3Var222 = bd3.a;
                            this.l0 = ge2Var7;
                            this.k0 = j;
                            this.j0 = (byte) 2;
                            long j322 = j;
                            ge2 ge2Var622 = ge2Var7;
                            objF = bd3Var222.f(bqVar222, j322, ge2Var622, this);
                            if (objF == jm1Var) {
                                return jm1Var;
                            }
                            j2 = j322;
                            list = ge2Var622;
                            ge2Var2 = (List) objF;
                            if (ge2Var2 != null) {
                            }
                            list.getClass();
                            List listV122 = i81.v1(list);
                            Collections.shuffle(listV122);
                            List listM122 = i81.m1(listV122, 20);
                            arrayList = new ArrayList(j81.r0(listM122, 10));
                            it = listM122.iterator();
                            while (it.hasNext()) {
                            }
                            bd3 bd3Var322 = bd3.a;
                            this.l0 = null;
                            this.m0 = ge2Var3;
                            this.n0 = arrayList;
                            this.k0 = j2;
                            this.j0 = (byte) 3;
                            objE = bd3Var322.e(bqVar, j2, this);
                            if (objE != jm1Var) {
                            }
                        } catch (CancellationException e6) {
                            throw e6;
                        }
                    } catch (CancellationException e7) {
                        throw e7;
                    }
                } catch (CancellationException e8) {
                    throw e8;
                }
            default:
                a28 a28Var2 = (a28) this.n0;
                im1 im1Var = (im1) this.m0;
                byte b3 = this.j0;
                try {
                    try {
                    } catch (Throwable th) {
                        tg7Var2 = new tg7(th);
                    }
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                if (b3 == 0) {
                    x32.R(obj);
                    Application application = (Application) obj2;
                    vk3 vk3Var = new vk3(application);
                    vk3Var.c = a28Var2.e.d;
                    vk3Var.c(720);
                    bl3.a(vk3Var);
                    yk3 yk3VarA = vk3Var.a();
                    p77 p77VarA = y58.a(application);
                    this.m0 = im1Var;
                    this.j0 = (byte) 1;
                    objB = p77VarA.b(yk3VarA, this);
                    if (objB == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                            objF2 = obj;
                            tg7Var2 = (d18) objF2;
                            if (ug7.a(tg7Var2) != null) {
                                List list4 = a28Var2.e.f;
                                ArrayList arrayList3 = new ArrayList(j81.r0(list4, 10));
                                Iterator it2 = list4.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(new ur9((String) it2.next()));
                                }
                                tg7Var2 = new d18(arrayList3, ge2Var4, ge2Var4);
                            }
                            d18 d18Var = (d18) tg7Var2;
                            a28Var2.i.setValue(d18Var.a);
                            a28Var2.n = d18Var.b;
                            a28Var2.o = d18Var.c;
                            pt9Var = a28Var2.e.g;
                            pt9Var2 = pt9.FOCUS;
                            if (pt9Var == pt9Var2 && d18Var.a()) {
                                a28Var2.k.setValue(pt9Var2);
                            }
                            a28Var2.f.setValue(Boolean.TRUE);
                            return dj9.a;
                        }
                        a28 a28Var3 = (a28) this.l0;
                        x32.R(obj);
                        a28Var = a28Var3;
                        objX0 = obj;
                        list3 = (List) objX0;
                        if (list3 == null) {
                            list3 = ge2Var4;
                        }
                        a28Var.h.setValue(list3);
                        if (!a28Var2.e.f.isEmpty()) {
                            long j4 = this.k0;
                            ww6 ww6Var = d18.d;
                            bq bqVar3 = a28Var2.c;
                            s18 s18Var = a28Var2.e;
                            String str = s18Var.a;
                            List list5 = s18Var.f;
                            this.m0 = null;
                            this.l0 = null;
                            this.j0 = (byte) 3;
                            objF2 = ww6Var.f(bqVar3, str, list5, j4, this);
                            if (objF2 == jm1Var) {
                                return jm1Var;
                            }
                            tg7Var2 = (d18) objF2;
                            if (ug7.a(tg7Var2) != null) {
                            }
                            d18 d18Var2 = (d18) tg7Var2;
                            a28Var2.i.setValue(d18Var2.a);
                            a28Var2.n = d18Var2.b;
                            a28Var2.o = d18Var2.c;
                            pt9Var = a28Var2.e.g;
                            pt9Var2 = pt9.FOCUS;
                            if (pt9Var == pt9Var2) {
                                a28Var2.k.setValue(pt9Var2);
                            }
                        }
                        a28Var2.f.setValue(Boolean.TRUE);
                        return dj9.a;
                    }
                    x32.R(obj);
                    objB = obj;
                }
                lr8 lr8Var = objB instanceof lr8 ? (lr8) objB : null;
                tg7Var = (lr8Var == null || (ti3Var = lr8Var.a) == null) ? null : q42.b0(ti3Var);
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                Bitmap bitmap = (Bitmap) tg7Var;
                a28Var2.g.setValue(bitmap);
                if (bitmap == null) {
                    list3 = null;
                    a28Var = a28Var2;
                    if (list3 == null) {
                    }
                    a28Var.h.setValue(list3);
                    if (!a28Var2.e.f.isEmpty()) {
                    }
                    a28Var2.f.setValue(Boolean.TRUE);
                    return dj9.a;
                }
                px1 px1Var = w32.a;
                qe qeVar = new qe(bitmap, null, (byte) 7);
                this.m0 = im1Var;
                this.l0 = a28Var2;
                this.j0 = (byte) 2;
                objX0 = rr5.x0(px1Var, qeVar, this);
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
                a28Var = a28Var2;
                list3 = (List) objX0;
                if (list3 == null) {
                }
                a28Var.h.setValue(list3);
                if (!a28Var2.e.f.isEmpty()) {
                }
                a28Var2.f.setValue(Boolean.TRUE);
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc3(bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = bqVar;
    }
}
