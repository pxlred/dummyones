package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bw8 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public int j0;
    public Iterator k0;
    public oc9 l0;
    public byte m0;
    public final /* synthetic */ List n0;
    public final /* synthetic */ f6 o0;
    public final /* synthetic */ long p0;
    public final /* synthetic */ HashSet q0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw8(List list, f6 f6Var, long j, Object obj, HashSet hashSet, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.n0 = list;
        this.o0 = f6Var;
        this.p0 = j;
        this.r0 = obj;
        this.q0 = hashSet;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.r0;
        switch (b) {
            case 0:
                qk6 qk6Var = (qk6) obj2;
                HashSet hashSet = this.q0;
                return new bw8(this.n0, this.o0, this.p0, qk6Var, hashSet, (ek1) obj, (byte) 0).q(dj9Var);
            default:
                x2a x2aVar = (x2a) obj2;
                HashSet hashSet2 = this.q0;
                return new bw8(this.n0, this.o0, this.p0, x2aVar, hashSet2, (ek1) obj, (byte) 1).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x00e7, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010d, code lost:
    
        if (r1 == r12) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0251, code lost:
    
        if (r1 == r9) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0231  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x026e -> B:107:0x0298). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0222 -> B:92:0x0227). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x022a -> B:69:0x01a3). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Iterator it;
        int i;
        Object objC;
        Iterator it2;
        oc9 oc9Var;
        int i2;
        zc8 zc8Var;
        Long l;
        Long l2;
        String str;
        zc8 zc8VarA;
        jm1 jm1Var;
        Object objV;
        Iterator it3;
        int i3;
        Iterator it4;
        int i4;
        Iterator it5;
        oc9 oc9Var2;
        Object objC2;
        int i5;
        zc8 zc8Var2;
        Long l3;
        oc9 oc9Var3;
        String str2;
        zc8 zc8VarA2;
        Object objV2;
        Iterator it6;
        int i6;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        HashSet hashSet = this.q0;
        Object obj2 = this.r0;
        long j = this.p0;
        List list = this.n0;
        jm1 jm1Var2 = jm1.X;
        byte b2 = 1;
        f6 f6Var = this.o0;
        switch (b) {
            case 0:
                byte b3 = this.m0;
                if (b3 == 0) {
                    x32.R(obj);
                    it = list.iterator();
                    i = 0;
                    if (!it.hasNext()) {
                    }
                    return jm1Var;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            int i7 = this.j0;
                            x32.R(obj);
                            i = i7;
                            jm1Var = jm1Var2;
                            objV = obj;
                            it3 = ((List) objV).iterator();
                            i3 = i;
                            while (it3.hasNext()) {
                            }
                            return dj9Var;
                        }
                        if (b3 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i3 = this.j0;
                        it3 = this.k0;
                        x32.R(obj);
                        jm1Var = jm1Var2;
                        while (it3.hasNext()) {
                            zc8 zc8Var3 = (zc8) it3.next();
                            if (hashSet.contains(zc8Var3.a)) {
                                while (it3.hasNext()) {
                                }
                            } else {
                                zc8 zc8VarA3 = zc8.a(zc8Var3, null, null, null, null, false, null, null, 319);
                                this.k0 = it3;
                                this.l0 = null;
                                this.j0 = i3;
                                this.m0 = (byte) 4;
                                if (f6Var.f(zc8VarA3, this) == jm1Var) {
                                    return jm1Var;
                                }
                            }
                        }
                        return dj9Var;
                    }
                    int i8 = this.j0;
                    Iterator it7 = this.k0;
                    x32.R(obj);
                    i = i8;
                    it = it7;
                    jm1Var = jm1Var2;
                    jm1Var2 = jm1Var;
                    if (!it.hasNext()) {
                        oc9Var = (oc9) it.next();
                        String str3 = oc9Var.a;
                        this.k0 = it;
                        this.l0 = oc9Var;
                        this.j0 = i;
                        this.m0 = (byte) 1;
                        objC = f6Var.c(str3, this);
                        if (objC == jm1Var2) {
                            jm1Var = jm1Var2;
                        } else {
                            int i9 = i;
                            it2 = it;
                            i2 = i9;
                            zc8Var = (zc8) objC;
                            if (zc8Var != null) {
                                zc8Var = new zc8(oc9Var.a, 510);
                            }
                            l = zc8Var.g;
                            jm1 jm1Var3 = jm1Var2;
                            if (l != null) {
                                Long l4 = new Long(j - (i2 * 1000));
                                i2++;
                                l2 = l4;
                            } else {
                                l2 = l;
                            }
                            str = oc9Var.i;
                            if (str == null) {
                                str = zc8Var.h;
                            }
                            zc8VarA = zc8.a(zc8Var, null, null, null, null, true, l2, str, 287);
                            if (zc8VarA.equals(zc8Var)) {
                                this.k0 = it2;
                                this.l0 = null;
                                this.j0 = i2;
                                this.m0 = (byte) 2;
                                jm1Var = jm1Var3;
                                if (f6Var.f(zc8VarA, this) != jm1Var) {
                                    Iterator it8 = it2;
                                    i = i2;
                                    it = it8;
                                    jm1Var2 = jm1Var;
                                    if (!it.hasNext()) {
                                        jm1Var = jm1Var2;
                                        if (!((qk6) obj2).c) {
                                            return dj9Var;
                                        }
                                        this.k0 = null;
                                        this.l0 = null;
                                        this.j0 = i;
                                        this.m0 = (byte) 3;
                                        objV = sd0.V(this, new i3((byte) 24), f6Var.a, true, false);
                                        break;
                                    }
                                }
                            } else {
                                Iterator it9 = it2;
                                i = i2;
                                it = it9;
                                jm1Var2 = jm1Var3;
                                if (!it.hasNext()) {
                                }
                            }
                        }
                    }
                    return jm1Var;
                }
                i2 = this.j0;
                oc9Var = this.l0;
                it2 = this.k0;
                x32.R(obj);
                objC = obj;
                zc8Var = (zc8) objC;
                if (zc8Var != null) {
                }
                l = zc8Var.g;
                jm1 jm1Var32 = jm1Var2;
                if (l != null) {
                }
                str = oc9Var.i;
                if (str == null) {
                }
                zc8VarA = zc8.a(zc8Var, null, null, null, null, true, l2, str, 287);
                if (zc8VarA.equals(zc8Var)) {
                }
            default:
                byte b4 = this.m0;
                if (b4 == 0) {
                    x32.R(obj);
                    it4 = list.iterator();
                    i4 = 0;
                    if (!it4.hasNext()) {
                    }
                    return jm1Var2;
                }
                if (b4 == 1) {
                    i5 = this.j0;
                    oc9Var2 = this.l0;
                    it5 = this.k0;
                    x32.R(obj);
                    objC2 = obj;
                    zc8Var2 = (zc8) objC2;
                    if (zc8Var2 == null) {
                    }
                    l3 = zc8Var2.c;
                    if (l3 != null) {
                    }
                    Long l5 = l3;
                    str2 = oc9Var3.q;
                    if (str2 == null) {
                    }
                    zc8VarA2 = zc8.a(zc8Var2, str2, l5, null, null, false, null, null, 505);
                    if (zc8VarA2.equals(zc8Var2)) {
                    }
                    b2 = 1;
                    if (!it4.hasNext()) {
                    }
                    return jm1Var2;
                }
                if (b4 != 2) {
                    if (b4 == 3) {
                        int i10 = this.j0;
                        x32.R(obj);
                        i4 = i10;
                        objV2 = obj;
                        it6 = ((List) objV2).iterator();
                        i6 = i4;
                        while (it6.hasNext()) {
                        }
                        return dj9Var;
                    }
                    if (b4 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6 = this.j0;
                    it6 = this.k0;
                    x32.R(obj);
                    while (it6.hasNext()) {
                        zc8 zc8Var4 = (zc8) it6.next();
                        if (!hashSet.contains(zc8Var4.a)) {
                            zc8 zc8VarA4 = zc8.a(zc8Var4, null, null, null, null, false, null, null, 505);
                            this.k0 = it6;
                            this.l0 = null;
                            this.j0 = i6;
                            this.m0 = (byte) 4;
                            if (f6Var.f(zc8VarA4, this) == jm1Var2) {
                                return jm1Var2;
                            }
                        }
                    }
                    return dj9Var;
                }
                int i11 = this.j0;
                Iterator it10 = this.k0;
                x32.R(obj);
                i4 = i11;
                it4 = it10;
                b2 = 1;
                if (!it4.hasNext()) {
                    oc9 oc9Var4 = (oc9) it4.next();
                    String str4 = oc9Var4.a;
                    this.k0 = it4;
                    this.l0 = oc9Var4;
                    this.j0 = i4;
                    this.m0 = b2;
                    objC2 = f6Var.c(str4, this);
                    if (objC2 != jm1Var2) {
                        it5 = it4;
                        i5 = i4;
                        oc9Var2 = oc9Var4;
                        zc8Var2 = (zc8) objC2;
                        if (zc8Var2 == null) {
                            zc8Var2 = new zc8(oc9Var2.a, 510);
                        }
                        l3 = zc8Var2.c;
                        if (l3 != null) {
                            oc9 oc9Var5 = oc9Var2;
                            l3 = new Long(j - (i5 * 1000));
                            i4 = i5 + 1;
                            oc9Var3 = oc9Var5;
                        } else {
                            oc9 oc9Var6 = oc9Var2;
                            i4 = i5;
                            oc9Var3 = oc9Var6;
                        }
                        Long l52 = l3;
                        str2 = oc9Var3.q;
                        if (str2 == null) {
                            str2 = zc8Var2.b;
                        }
                        zc8VarA2 = zc8.a(zc8Var2, str2, l52, null, null, false, null, null, 505);
                        if (zc8VarA2.equals(zc8Var2)) {
                            this.k0 = it5;
                            this.l0 = null;
                            this.j0 = i4;
                            this.m0 = (byte) 2;
                            if (f6Var.f(zc8VarA2, this) != jm1Var2) {
                                it4 = it5;
                            }
                        }
                        b2 = 1;
                        if (!it4.hasNext()) {
                            if (!((x2a) obj2).b) {
                                return dj9Var;
                            }
                            this.k0 = null;
                            this.l0 = null;
                            this.j0 = i4;
                            this.m0 = (byte) 3;
                            objV2 = sd0.V(this, new i3((byte) 20), f6Var.a, true, false);
                            break;
                        }
                    }
                }
                return jm1Var2;
        }
    }
}
