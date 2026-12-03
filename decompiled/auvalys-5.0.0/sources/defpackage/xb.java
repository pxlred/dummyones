package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xb extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public int k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public Object p0;
    public /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(int i, zq5 zq5Var, um umVar, zq5 zq5Var2, im1 im1Var, um umVar2, um umVar3, um umVar4, um umVar5, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = i;
        this.l0 = zq5Var;
        this.m0 = umVar;
        this.n0 = zq5Var2;
        this.o0 = im1Var;
        this.p0 = umVar2;
        this.q0 = umVar3;
        this.r0 = umVar4;
        this.s0 = umVar5;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((xb) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.s0;
        Object obj3 = this.r0;
        switch (b) {
            case 0:
                xb xbVar = new xb((bq) obj3, ek1Var, (List) obj2);
                xbVar.q0 = obj;
                return xbVar;
            default:
                return new xb(this.k0, (zq5) this.l0, (um) this.m0, (zq5) this.n0, (im1) this.o0, (um) this.p0, (um) this.q0, (um) obj3, (um) obj2, ek1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00d7 -> B:34:0x00d8). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Map linkedHashMap;
        tj6 tj6Var;
        Iterator it;
        int i;
        Object tg7Var;
        Object objE;
        byte b = this.i0;
        Object obj2 = this.s0;
        Object obj3 = this.r0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                im1 im1Var = (im1) this.q0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    tj6 tj6VarW = ((bq) obj3).a().w();
                    List list = (List) obj2;
                    int iG0 = r65.g0(j81.r0(list, 10));
                    if (iG0 < 16) {
                        iG0 = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iG0);
                    tj6Var = tj6VarW;
                    it = list.iterator();
                    i = iG0;
                    if (it.hasNext()) {
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = this.k0;
                    String str = (String) this.p0;
                    linkedHashMap = (Map) this.n0;
                    it = (Iterator) this.o0;
                    Map map = (Map) this.m0;
                    tj6Var = (tj6) this.l0;
                    try {
                        x32.R(obj);
                        objE = obj;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    tg7Var = new Integer(((List) objE).size());
                    Object num = new Integer(0);
                    if (tg7Var instanceof tg7) {
                        tg7Var = num;
                    }
                    linkedHashMap.put(str, tg7Var);
                    linkedHashMap = map;
                    if (it.hasNext()) {
                        str = ((fk6) it.next()).a;
                        try {
                        } catch (Throwable th2) {
                            map = linkedHashMap;
                            tg7Var = new tg7(th2);
                        }
                        this.q0 = im1Var;
                        this.l0 = tj6Var;
                        this.m0 = linkedHashMap;
                        this.o0 = it;
                        this.n0 = linkedHashMap;
                        this.p0 = str;
                        this.k0 = i;
                        this.j0 = true;
                        objE = tj6Var.e(str, this);
                        if (objE == jm1Var) {
                            return jm1Var;
                        }
                        map = linkedHashMap;
                        tg7Var = new Integer(((List) objE).size());
                        Object num2 = new Integer(0);
                        if (tg7Var instanceof tg7) {
                        }
                        linkedHashMap.put(str, tg7Var);
                        linkedHashMap = map;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                    }
                }
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    int i2 = this.k0;
                    this.j0 = true;
                    if (ot5.d((zq5) this.l0, (um) this.m0, (zq5) this.n0, (im1) this.o0, (um) this.p0, (um) this.q0, (um) obj3, (um) obj2, i2, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(bq bqVar, ek1 ek1Var, List list) {
        super(2, ek1Var);
        this.r0 = bqVar;
        this.s0 = list;
    }
}
