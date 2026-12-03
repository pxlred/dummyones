package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z20 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public int j0;
    public byte k0;
    public Object l0;
    public Object m0;
    public /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z20(int i, bq bqVar, aj0 aj0Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.j0 = i;
        this.o0 = bqVar;
        this.p0 = aj0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((z20) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((z20) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((z20) o((ek1) obj2, (ks2) obj)).q(dj9Var);
            default:
                return ((z20) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.p0;
        Object obj3 = this.o0;
        switch (b) {
            case 0:
                return new z20((ArrayList) this.n0, (a30) obj3, (ck) obj2, ek1Var);
            case 1:
                z20 z20Var = new z20(obj3, obj2, ek1Var, (byte) 1);
                z20Var.n0 = obj;
                return z20Var;
            case 2:
                z20 z20Var2 = new z20(obj3, obj2, ek1Var, (byte) 2);
                z20Var2.n0 = obj;
                return z20Var2;
            default:
                z20 z20Var3 = new z20(this.j0, (bq) obj3, (aj0) obj2, ek1Var);
                z20Var3.n0 = obj;
                return z20Var3;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:154|155|156|200|179|(2:207|181)|184|185|205|186|187|188|165|(9:167|203|168|169|210|170|(5:173|213|174|175|176)|178|246)(2:195|196)) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:167|203|168|169|210|170|(5:173|213|174|175|176)|178|246) */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x045b, code lost:
    
        if (r10 != r9) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04c6, code lost:
    
        r20 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0240, code lost:
    
        if (r15.h(r2, r28) != r9) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:207:0x0474, B:184:0x0481], limit reached: 232 */
    /* JADX WARN: Removed duplicated region for block: B:127:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0175  */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:177:0x045b -> B:200:0x0460). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:189:0x04bd -> B:188:0x04b9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0240 -> B:62:0x0141). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Iterator it;
        int i;
        dj9 dj9Var;
        int i2;
        Object objX0;
        s20 s20Var;
        Object objX02;
        id3 id3VarD;
        Boolean boolValueOf;
        Object objV;
        int i3;
        List list;
        Object objY;
        int size;
        int i4;
        int size2;
        int i5;
        yc7 yc7Var;
        ks2 ks2Var;
        int i6;
        yc7 yc7Var2;
        int i7;
        Object objK;
        ei8 ei8Var;
        yc7 yc7Var3;
        ei8 ei8Var2;
        Object objK2;
        Integer num;
        bq bqVar;
        aj0 aj0Var;
        du6 du6Var;
        Long l;
        bq bqVar2;
        Object objQ1;
        byte b = this.i0;
        dj9 dj9Var2 = dj9.a;
        Object obj2 = this.p0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.o0;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                a30 a30Var = (a30) obj3;
                byte b2 = this.k0;
                try {
                    if (b2 != 0) {
                        try {
                        } catch (Exception unused) {
                            i = b2;
                            dj9Var = dj9Var2;
                            dj9Var2 = dj9Var;
                            if (it.hasNext()) {
                            }
                        }
                        if (b2 != 1) {
                            if (b2 != 2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = this.j0;
                            s20Var = (s20) this.m0;
                            it = (Iterator) this.l0;
                            x32.R(obj);
                            objX02 = obj;
                            try {
                            } catch (Exception unused2) {
                                dj9Var = dj9Var2;
                            }
                            x76 x76Var = (x76) objX02;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(x76Var.c);
                            linkedHashMap.put("source", s20Var.d);
                            String str = s20Var.e;
                            if (str != null) {
                                try {
                                } catch (Exception unused3) {
                                    i = i2;
                                    dj9Var = dj9Var2;
                                }
                            }
                            linkedHashMap.put("path", s20Var.a);
                            p34 p34Var = kh2.a;
                            dj9Var = dj9Var2;
                            kh2.b(s20Var.b + " (" + s20Var.d + ")", x76Var.a, x76Var.b, "autoeq", linkedHashMap);
                            i = i2 + 1;
                            dj9Var2 = dj9Var;
                            if (it.hasNext()) {
                                a30Var.k.setValue(Boolean.FALSE);
                                ((ck) obj2).b(new Integer(i));
                                return dj9Var2;
                            }
                            s20 s20Var2 = (s20) it.next();
                            try {
                            } catch (Exception unused4) {
                                dj9Var = dj9Var2;
                                dj9Var2 = dj9Var;
                                if (it.hasNext()) {
                                }
                            }
                            w20 w20Var = a30Var.b;
                            this.l0 = it;
                            this.m0 = s20Var2;
                            this.j0 = i;
                            byte b3 = 1;
                            this.k0 = (byte) 1;
                            px1 px1Var = w32.a;
                            objX0 = rr5.x0(mw1.Z, new as(w20Var, s20Var2, ek1Var, b3), this);
                            if (objX0 != jm1Var) {
                                int i8 = i;
                                s20Var = s20Var2;
                                i2 = i8;
                                try {
                                } catch (Exception unused5) {
                                    dj9Var = dj9Var2;
                                    i = i2;
                                    dj9Var2 = dj9Var;
                                    if (it.hasNext()) {
                                    }
                                }
                                String str2 = (String) objX0;
                                px1 px1Var2 = w32.a;
                                y20 y20Var = new y20(str2, null, (byte) 0);
                                this.l0 = it;
                                this.m0 = s20Var;
                                this.j0 = i2;
                                this.k0 = (byte) 2;
                                objX02 = rr5.x0(px1Var2, y20Var, this);
                                break;
                            }
                            return jm1Var;
                        }
                        i2 = this.j0;
                        s20Var = (s20) this.m0;
                        it = (Iterator) this.l0;
                        x32.R(obj);
                        objX0 = obj;
                        String str22 = (String) objX0;
                        px1 px1Var22 = w32.a;
                        y20 y20Var2 = new y20(str22, null, (byte) 0);
                        this.l0 = it;
                        this.m0 = s20Var;
                        this.j0 = i2;
                        this.k0 = (byte) 2;
                        objX02 = rr5.x0(px1Var22, y20Var2, this);
                    } else {
                        x32.R(obj);
                        it = ((ArrayList) this.n0).iterator();
                        i = 0;
                        if (it.hasNext()) {
                        }
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            case 1:
                bq bqVar3 = (bq) obj3;
                im1 im1Var = (im1) this.n0;
                byte b4 = this.k0;
                if (b4 == 0) {
                    x32.R(obj);
                    id3VarD = bqVar3.a().D();
                    try {
                        aj0 aj0Var2 = bqVar3.e;
                        aj0Var2.getClass();
                        ((Boolean) aj0Var2.T0(ij1.c)).booleanValue();
                        boolean zBooleanValue = ((Boolean) aj0Var2.T0(ij1.d)).booleanValue();
                        ((Boolean) aj0Var2.T0(ij1.g)).booleanValue();
                        boolValueOf = Boolean.valueOf(zBooleanValue);
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception e3) {
                        fo0.B("home: ", e3.getClass().getSimpleName(), ": ", e3.getMessage(), "Auvalys");
                        boolValueOf = null;
                    }
                    ?? BooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : 0;
                    this.n0 = im1Var;
                    this.l0 = id3VarD;
                    this.j0 = BooleanValue;
                    this.k0 = (byte) 1;
                    objV = sd0.V(this, new sc3((byte) 6), id3VarD.a, true, false);
                    i3 = BooleanValue;
                    if (objV == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        List list2 = (List) this.m0;
                        x32.R(obj);
                        list = list2;
                        objY = obj;
                        ArrayList arrayListH0 = i81.H0((Iterable) objY);
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        size = arrayListH0.size();
                        i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayListH0.get(i4);
                            i4++;
                            if (hashSet.add(((kz2) obj4).a.a)) {
                                arrayList.add(obj4);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        size2 = arrayList.size();
                        i5 = 0;
                        while (i5 < size2) {
                            Object obj5 = arrayList.get(i5);
                            i5++;
                            kz2 kz2Var = (kz2) obj5;
                            if (list == null || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    if (tt3.o0(((xb8) it2.next()).a, kz2Var.a.a)) {
                                        break;
                                    }
                                }
                            }
                            arrayList2.add(obj5);
                        }
                        List listV1 = i81.v1(arrayList2);
                        Collections.shuffle(listV1);
                        return listV1;
                    }
                    int i9 = this.j0;
                    id3VarD = (id3) this.l0;
                    x32.R(obj);
                    objV = obj;
                    i3 = i9;
                }
                id3 id3Var = id3VarD;
                list = (List) objV;
                r81 r81Var = (r81) obj2;
                bq bqVar4 = (bq) obj3;
                ArrayList arrayList3 = new ArrayList(j81.r0(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(rr5.v(im1Var, null, new oc3(r81Var, (xb8) it3.next(), bqVar4, id3Var, i3 != 0, null), 3));
                }
                this.n0 = null;
                this.l0 = null;
                this.m0 = list;
                this.j0 = i3;
                this.k0 = (byte) 2;
                objY = oz.Y(arrayList3, this);
                if (objY == jm1Var) {
                    return jm1Var;
                }
                ArrayList arrayListH02 = i81.H0((Iterable) objY);
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                size = arrayListH02.size();
                i4 = 0;
                while (i4 < size) {
                }
                ArrayList arrayList22 = new ArrayList();
                size2 = arrayList4.size();
                i5 = 0;
                while (i5 < size2) {
                }
                List listV12 = i81.v1(arrayList22);
                Collections.shuffle(listV12);
                return listV12;
            case 2:
                String str3 = (String) obj3;
                ks2 ks2Var2 = (ks2) this.n0;
                byte b5 = this.k0;
                if (b5 == 0) {
                    x32.R(obj);
                    yc7Var = new yc7();
                    ks2Var = ks2Var2;
                    i6 = 0;
                    if (i6 < 50) {
                    }
                } else if (b5 == 1) {
                    i7 = this.j0;
                    yc7Var2 = (yc7) this.l0;
                    x32.R(obj);
                    ks2Var = ks2Var2;
                    objK2 = obj;
                    ei8Var = (ei8) objK2;
                    yc7Var3 = yc7Var2;
                    ei8Var2 = ei8Var;
                    this.n0 = ks2Var;
                    this.l0 = yc7Var3;
                    this.m0 = ei8Var2;
                    this.j0 = i7;
                    this.k0 = (byte) 3;
                } else {
                    if (b5 != 2) {
                        if (b5 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i7 = this.j0;
                        ei8Var2 = (ei8) this.m0;
                        yc7Var3 = (yc7) this.l0;
                        x32.R(obj);
                        ks2Var = ks2Var2;
                        int i10 = i7;
                        yc7Var = yc7Var3;
                        int i11 = yc7Var.X;
                        int i12 = ei8Var2.g;
                        int i13 = i11 + i12;
                        yc7Var.X = i13;
                        if (i12 == 0 || ((num = ei8Var2.d) != null && i13 >= num.intValue())) {
                            return dj9Var2;
                        }
                        i6 = i10 + 1;
                        if (i6 < 50) {
                            return dj9Var2;
                        }
                        ig8 ig8Var = (ig8) obj2;
                        if (str3.equals("spotify:collection:tracks")) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            c44 c44VarA = i34.a(new Integer(yc7Var.X));
                            c44VarA.getClass();
                            c44 c44VarA2 = i34.a(new Integer(100));
                            c44VarA2.getClass();
                            x34 x34Var = new x34(linkedHashMap2);
                            tb8 tb8Var = new tb8((byte) 29);
                            this.n0 = ks2Var;
                            this.l0 = yc7Var;
                            this.m0 = null;
                            this.j0 = i6;
                            this.k0 = (byte) 1;
                            yc7 yc7Var4 = yc7Var;
                            int i14 = i6;
                            objK2 = ig8.k(ig8Var, "fetchLibraryTracks", x34Var, tb8Var, this, 12);
                            if (objK2 != jm1Var) {
                                yc7Var2 = yc7Var4;
                                i7 = i14;
                                ei8Var = (ei8) objK2;
                                yc7Var3 = yc7Var2;
                                ei8Var2 = ei8Var;
                                this.n0 = ks2Var;
                                this.l0 = yc7Var3;
                                this.m0 = ei8Var2;
                                this.j0 = i7;
                                this.k0 = (byte) 3;
                                break;
                            }
                        } else {
                            int i15 = i6;
                            yc7 yc7Var5 = yc7Var;
                            y34 y34Var = new y34();
                            s22.b0(y34Var, "uri", str3);
                            s22.a0(y34Var, "offset", new Integer(yc7Var5.X));
                            s22.a0(y34Var, "limit", new Integer(100));
                            Boolean bool = Boolean.FALSE;
                            s22.Z(y34Var, "enableWatchFeedEntrypoint", bool);
                            s22.Z(y34Var, "includeEpisodeContentRatingsV2", bool);
                            x34 x34VarA = y34Var.a();
                            hg8 hg8Var = new hg8((byte) 0);
                            this.n0 = ks2Var;
                            this.l0 = yc7Var5;
                            this.m0 = null;
                            this.j0 = i15;
                            this.k0 = (byte) 2;
                            objK = ig8.k(ig8Var, "fetchPlaylist", x34VarA, hg8Var, this, 12);
                            if (objK != jm1Var) {
                                yc7Var2 = yc7Var5;
                                i7 = i15;
                                ei8Var = (ei8) objK;
                                yc7Var3 = yc7Var2;
                                ei8Var2 = ei8Var;
                                this.n0 = ks2Var;
                                this.l0 = yc7Var3;
                                this.m0 = ei8Var2;
                                this.j0 = i7;
                                this.k0 = (byte) 3;
                            }
                        }
                        return jm1Var;
                    }
                    i7 = this.j0;
                    yc7Var2 = (yc7) this.l0;
                    x32.R(obj);
                    ks2Var = ks2Var2;
                    objK = obj;
                    ei8Var = (ei8) objK;
                    yc7Var3 = yc7Var2;
                    ei8Var2 = ei8Var;
                    this.n0 = ks2Var;
                    this.l0 = yc7Var3;
                    this.m0 = ei8Var2;
                    this.j0 = i7;
                    this.k0 = (byte) 3;
                }
                break;
            default:
                byte b6 = this.k0;
                try {
                    if (b6 == 0) {
                        x32.R(obj);
                        bqVar = (bq) obj3;
                        aj0 aj0Var3 = (aj0) obj2;
                        if (this.j0 == 1) {
                            f2a f2aVarG = bqVar.a().G();
                            this.n0 = null;
                            this.l0 = bqVar;
                            this.m0 = aj0Var3;
                            this.k0 = (byte) 1;
                            Object objV2 = sd0.V(this, new xu9((byte) 13), f2aVarG.a, false, true);
                            if (objV2 != jm1Var) {
                                objV2 = dj9Var2;
                            }
                            if (objV2 != jm1Var) {
                                aj0Var = aj0Var3;
                            }
                        } else {
                            lr7 lr7VarZ = bqVar.a().z();
                            this.n0 = null;
                            this.l0 = null;
                            this.k0 = (byte) 5;
                            Object objV3 = sd0.V(this, new vo7((byte) 22), lr7VarZ.a, false, true);
                            if (objV3 != jm1Var) {
                                objV3 = dj9Var2;
                            }
                            if (objV3 != jm1Var) {
                                return dj9Var2;
                            }
                        }
                    }
                    if (b6 == 1) {
                        aj0Var = (aj0) this.m0;
                        bqVar = (bq) this.l0;
                        x32.R(obj);
                    } else {
                        if (b6 != 2) {
                            if (b6 != 3) {
                                if (b6 != 4 && b6 != 5) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                x32.R(obj);
                                return dj9Var2;
                            }
                            bqVar2 = (bq) this.l0;
                            x32.R(obj);
                            cn8 cn8Var = cn8.a;
                            this.n0 = null;
                            this.l0 = null;
                            this.m0 = null;
                            this.k0 = (byte) 4;
                            objQ1 = bqVar2.e.q1(i2a.e, le2.X, this);
                            if (objQ1 == jm1Var) {
                                objQ1 = dj9Var2;
                            }
                            return objQ1 != jm1Var ? jm1Var : dj9Var2;
                        }
                        aj0Var = (aj0) this.m0;
                        bqVar = (bq) this.l0;
                        x32.R(obj);
                        du6Var = i2a.d;
                        l = new Long(Math.floorDiv(System.currentTimeMillis() + TimeZone.getDefault().getOffset(r10), 86400000L));
                        this.n0 = null;
                        this.l0 = bqVar;
                        this.m0 = null;
                        this.k0 = (byte) 3;
                        if (aj0Var.q1(du6Var, l, this) == jm1Var) {
                            bqVar2 = bqVar;
                            cn8 cn8Var2 = cn8.a;
                            this.n0 = null;
                            this.l0 = null;
                            this.m0 = null;
                            this.k0 = (byte) 4;
                            objQ1 = bqVar2.e.q1(i2a.e, le2.X, this);
                            if (objQ1 == jm1Var) {
                            }
                            if (objQ1 != jm1Var) {
                            }
                        }
                    }
                    f2a f2aVarG2 = bqVar.a().G();
                    this.n0 = null;
                    this.l0 = bqVar;
                    this.m0 = aj0Var;
                    this.k0 = (byte) 2;
                    Object objV4 = sd0.V(this, new xu9((byte) 12), f2aVarG2.a, false, true);
                    if (objV4 != jm1Var) {
                        objV4 = dj9Var2;
                    }
                    if (objV4 != jm1Var) {
                        du6Var = i2a.d;
                        l = new Long(Math.floorDiv(System.currentTimeMillis() + TimeZone.getDefault().getOffset(r10), 86400000L));
                        this.n0 = null;
                        this.l0 = bqVar;
                        this.m0 = null;
                        this.k0 = (byte) 3;
                        if (aj0Var.q1(du6Var, l, this) == jm1Var) {
                        }
                    }
                } catch (Throwable unused6) {
                    return dj9Var2;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z20(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.o0 = obj;
        this.p0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z20(ArrayList arrayList, a30 a30Var, ck ckVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.n0 = arrayList;
        this.o0 = a30Var;
        this.p0 = ckVar;
    }
}
