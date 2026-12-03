package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o5a extends vt8 implements h13 {
    public ArrayList i0;
    public Iterator j0;
    public oc9 k0;
    public xb8 l0;
    public Iterator m0;
    public byte n0;
    public final /* synthetic */ List o0;
    public final /* synthetic */ AuvalysDatabase p0;
    public final /* synthetic */ bq q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5a(List list, AuvalysDatabase auvalysDatabase, bq bqVar, ek1 ek1Var) {
        super(1, ek1Var);
        this.o0 = list;
        this.p0 = auvalysDatabase;
        this.q0 = bqVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        AuvalysDatabase auvalysDatabase = this.p0;
        bq bqVar = this.q0;
        return new o5a(this.o0, auvalysDatabase, bqVar, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0107, code lost:
    
        r6 = defpackage.i81.Q0(r10.c, ",", null, null, new defpackage.nj1((byte) 5), 30);
     */
    /* JADX WARN: Path cross not found for [B:35:0x00ec, B:38:0x00f3], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:38:0x00f3, B:45:0x0122], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:48:0x0129, B:52:0x0131], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:54:0x0136, B:58:0x013e], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:67:0x0159, B:71:0x0161], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:74:0x0169, B:78:0x0171], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:81:0x0177, B:85:0x017f], limit reached: 122 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d3  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        xb8 xb8VarA;
        oc9 oc9Var;
        n69 n69Var;
        Iterator it2;
        ArrayList arrayList3;
        Iterator it3;
        oc9 oc9Var2;
        xb8 xb8Var;
        Object objC;
        xb8 xb8Var2;
        xb8 xb8Var3;
        String str;
        String strC;
        List list;
        Iterator it4;
        ad adVar;
        Integer num;
        String strB;
        byte b = this.n0;
        AuvalysDatabase auvalysDatabase = this.p0;
        byte b2 = 1;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            List list2 = this.o0;
            arrayList = new ArrayList(list2.size());
            it = list2.iterator();
            while (it.hasNext()) {
            }
            return arrayList;
        }
        if (b != 1) {
            if (b == 2) {
                xb8Var = this.l0;
                oc9Var2 = this.k0;
                it3 = this.j0;
                arrayList3 = this.i0;
                x32.R(obj);
                xb8VarA = xb8Var;
                oc9Var = oc9Var2;
                it = it3;
                arrayList2 = arrayList3;
                arrayList2.add(xb8VarA);
                n69Var = n69.t0;
                this.i0 = arrayList2;
                this.j0 = it;
                this.k0 = oc9Var;
                this.l0 = null;
                this.n0 = (byte) 3;
                if (n69Var.C(this.q0, oc9Var, this) != jm1Var) {
                }
                return jm1Var;
            }
            if (b == 3) {
                oc9 oc9Var3 = this.k0;
                it = this.j0;
                arrayList2 = this.i0;
                x32.R(obj);
                it2 = oc9Var3.c.iterator();
            } else {
                if (b != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it2 = this.m0;
                it = this.j0;
                arrayList2 = this.i0;
                x32.R(obj);
            }
            while (it2.hasNext()) {
                fv fvVar = (fv) it2.next();
                String str2 = fvVar.b;
                if (str2 != null && (zp8.N(str2, "UC", false) || zp8.N(str2, "FEmusic_library_privately_owned_artist", false))) {
                    a76 a76VarE = auvalysDatabase.E();
                    bu buVar = new bu(str2, fvVar.a, null, false, null, 0L, false, 124);
                    this.i0 = arrayList2;
                    this.j0 = it;
                    this.k0 = null;
                    this.l0 = null;
                    this.m0 = it2;
                    this.n0 = (byte) 4;
                    Object objV = sd0.V(this, new ac4(a76VarE, buVar, (byte) 29), a76VarE.a, false, true);
                    if (objV != jm1Var) {
                        objV = dj9.a;
                    }
                    if (objV == jm1Var) {
                        break;
                    }
                }
            }
            arrayList = arrayList2;
            b2 = 1;
            while (it.hasNext()) {
                oc9 oc9Var4 = (oc9) it.next();
                if (!xk1.c(oc9Var4.a)) {
                    vb8 vb8VarA = auvalysDatabase.A();
                    String str3 = oc9Var4.a;
                    this.i0 = arrayList;
                    this.j0 = it;
                    this.k0 = oc9Var4;
                    this.l0 = null;
                    this.m0 = null;
                    this.n0 = b2;
                    objC = vb8VarA.c(str3, this);
                    if (objC != jm1Var) {
                        it3 = it;
                        oc9Var2 = oc9Var4;
                        xb8Var2 = (xb8) objC;
                        p34 p34Var = xk1.a;
                        oc9Var2.getClass();
                        xb8Var3 = xb8Var2 != null ? new xb8(oc9Var2.a, oc9Var2.b, oc9Var2.c(), null, null, null, null, null, false, false, null, null, null, false, false, false, 524280) : xb8Var2;
                        str = oc9Var2.b;
                        if (str.length() == 0) {
                            str = xb8Var3.b;
                        }
                        String str4 = str;
                        strC = oc9Var2.c();
                        if (strC.length() == 0) {
                            strC = xb8Var3.c;
                        }
                        String str5 = strC;
                        list = oc9Var2.c;
                        if (list != null || !list.isEmpty()) {
                            it4 = list.iterator();
                            while (it4.hasNext()) {
                                if (((fv) it4.next()).b != null) {
                                    break;
                                }
                            }
                        }
                        String strQ0 = xb8Var3.d;
                        String str6 = strQ0;
                        adVar = oc9Var2.d;
                        if (adVar != null || (str = adVar.b) == null) {
                            String str7 = xb8Var3.e;
                        }
                        String str8 = str7;
                        if (adVar != null || (str = adVar.a) == null) {
                            String str9 = xb8Var3.f;
                        }
                        String str10 = str9;
                        num = oc9Var2.e;
                        if (num == null) {
                            num = xb8Var3.g;
                        }
                        Integer num2 = num;
                        strB = xk1.b(oc9Var2.f);
                        if (strB == null) {
                            strB = xb8Var3.h;
                        }
                        xb8VarA = xb8.a(xb8Var3, str4, str5, str6, str8, str10, num2, strB, !oc9Var2.g || xb8Var3.i, oc9Var2.h, null, null, null, false, (xb8Var3.r && oc9Var2.q == null) ? false : true, !xb8Var3.s || oc9Var2.k, 130049);
                        if (xb8VarA.equals(xb8Var2)) {
                            vb8 vb8VarA2 = auvalysDatabase.A();
                            this.i0 = arrayList;
                            this.j0 = it3;
                            this.k0 = oc9Var2;
                            this.l0 = xb8VarA;
                            this.n0 = (byte) 2;
                            if (vb8VarA2.j(xb8VarA, this) != jm1Var) {
                                arrayList3 = arrayList;
                                xb8Var = xb8VarA;
                                xb8VarA = xb8Var;
                                oc9Var = oc9Var2;
                                it = it3;
                                arrayList2 = arrayList3;
                                arrayList2.add(xb8VarA);
                                n69Var = n69.t0;
                                this.i0 = arrayList2;
                                this.j0 = it;
                                this.k0 = oc9Var;
                                this.l0 = null;
                                this.n0 = (byte) 3;
                                if (n69Var.C(this.q0, oc9Var, this) != jm1Var) {
                                    it2 = oc9Var.c.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    arrayList = arrayList2;
                                    b2 = 1;
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                        } else {
                            Iterator it5 = it3;
                            arrayList2 = arrayList;
                            oc9Var = oc9Var2;
                            it = it5;
                            arrayList2.add(xb8VarA);
                            n69Var = n69.t0;
                            this.i0 = arrayList2;
                            this.j0 = it;
                            this.k0 = oc9Var;
                            this.l0 = null;
                            this.n0 = (byte) 3;
                            if (n69Var.C(this.q0, oc9Var, this) != jm1Var) {
                            }
                        }
                    }
                    return jm1Var;
                }
            }
            return arrayList;
        }
        oc9 oc9Var5 = this.k0;
        Iterator it6 = this.j0;
        ArrayList arrayList4 = this.i0;
        x32.R(obj);
        oc9Var2 = oc9Var5;
        arrayList = arrayList4;
        it3 = it6;
        objC = obj;
        xb8Var2 = (xb8) objC;
        p34 p34Var2 = xk1.a;
        oc9Var2.getClass();
        if (xb8Var2 != null) {
        }
        str = oc9Var2.b;
        if (str.length() == 0) {
        }
        String str42 = str;
        strC = oc9Var2.c();
        if (strC.length() == 0) {
        }
        String str52 = strC;
        list = oc9Var2.c;
        if (list != null) {
        }
        it4 = list.iterator();
        while (it4.hasNext()) {
        }
        String strQ02 = xb8Var3.d;
        String str62 = strQ02;
        adVar = oc9Var2.d;
        if (adVar != null) {
        }
        String str72 = xb8Var3.e;
        String str82 = str72;
        if (adVar != null) {
        }
        String str92 = xb8Var3.f;
        String str102 = str92;
        num = oc9Var2.e;
        if (num == null) {
        }
        Integer num22 = num;
        strB = xk1.b(oc9Var2.f);
        if (strB == null) {
        }
        if (oc9Var2.g) {
        }
        if (xb8Var3.s) {
        }
        xb8VarA = xb8.a(xb8Var3, str42, str52, str62, str82, str102, num22, strB, !oc9Var2.g || xb8Var3.i, oc9Var2.h, null, null, null, false, (xb8Var3.r && oc9Var2.q == null) ? false : true, !xb8Var3.s || oc9Var2.k, 130049);
        if (xb8VarA.equals(xb8Var2)) {
        }
    }
}
