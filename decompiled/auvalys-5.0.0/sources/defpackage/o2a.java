package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o2a extends vt8 implements h13 {
    public Iterator i0;
    public String j0;
    public int k0;
    public byte l0;
    public final /* synthetic */ v2a m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ List o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2a(ek1 ek1Var, v2a v2aVar, String str, List list) {
        super(1, ek1Var);
        this.m0 = v2aVar;
        this.n0 = str;
        this.o0 = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        return new o2a((ek1) obj, this.m0, this.n0, this.o0).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (r6.b(r2, r17) == r15) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
    
        if (r5 != r15) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f5, code lost:
    
        if (defpackage.uv8.b(r3, r17) == r15) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0055, code lost:
    
        if (r4 == null) goto L62;
     */
    /* JADX WARN: Path cross not found for [B:30:0x0084, B:33:0x0096], limit reached: 62 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00d6 -> B:28:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00f5 -> B:18:0x0055). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Iterator it;
        String str;
        Iterator it2;
        String str2;
        String str3;
        Object objA;
        int i;
        Object objPrevious;
        byte b = this.l0;
        String str4 = this.n0;
        v2a v2aVar = this.m0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.l0 = (byte) 1;
            Map map = v2a.c;
        } else if (b == 1) {
            x32.R(obj);
        } else {
            if (b != 2) {
                if (b == 3) {
                    i = this.k0;
                    str2 = this.j0;
                    it2 = this.i0;
                    x32.R(obj);
                    objA = obj;
                    List list = ((qk6) objA).b;
                    ListIterator listIterator = list.listIterator(list.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                        if (tt3.o0(((oc9) objPrevious).a, str2)) {
                            break;
                        }
                    }
                    oc9 oc9Var = (oc9) objPrevious;
                    str = oc9Var != null ? oc9Var.i : null;
                    if (str == null) {
                        i++;
                        if (i >= 3) {
                        }
                        return jm1Var;
                    }
                    String str5 = str2;
                    it = it2;
                    str3 = str;
                    if (str3 != null) {
                    }
                    while (it.hasNext()) {
                    }
                    return dj9.a;
                }
                if (b != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = this.i0;
                x32.R(obj);
                while (it.hasNext()) {
                    g76 g76Var = (g76) it.next();
                    String str6 = (String) g76Var.X;
                    str2 = (String) g76Var.Y;
                    if (!xk1.c(str2)) {
                        if (str6.length() <= 0) {
                            str6 = null;
                        }
                        if (str6 == null) {
                            String str7 = str6;
                            it2 = it;
                            i = 0;
                            str = str7;
                            if (i >= 3) {
                                String str52 = str2;
                                it = it2;
                                str3 = str;
                                if (str3 != null) {
                                    ip2 ip2Var = new ip2((byte) 2, null, v2aVar, this.n0, str52, str3);
                                    this.i0 = it;
                                    this.j0 = null;
                                    this.l0 = (byte) 4;
                                }
                                while (it.hasNext()) {
                                }
                            } else {
                                if (i > 0) {
                                    this.i0 = it2;
                                    this.j0 = str2;
                                    this.k0 = i;
                                    this.l0 = (byte) 2;
                                    if (s38.z0(2000L, this) != jm1Var) {
                                    }
                                }
                                bq bqVar = v2aVar.a;
                                this.i0 = it2;
                                this.j0 = str2;
                                this.k0 = i;
                                this.l0 = (byte) 3;
                                objA = uv8.a(bqVar, str4, 100, this);
                            }
                            return jm1Var;
                        }
                    }
                }
                return dj9.a;
            }
            i = this.k0;
            str2 = this.j0;
            it2 = this.i0;
            x32.R(obj);
            bq bqVar2 = v2aVar.a;
            this.i0 = it2;
            this.j0 = str2;
            this.k0 = i;
            this.l0 = (byte) 3;
            objA = uv8.a(bqVar2, str4, 100, this);
        }
        it = this.o0.iterator();
        while (it.hasNext()) {
        }
        return dj9.a;
    }
}
