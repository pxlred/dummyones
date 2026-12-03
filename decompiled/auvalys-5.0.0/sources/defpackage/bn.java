package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bn extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public Object k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(bq bqVar, fc5 fc5Var, Context context, zq5 zq5Var, b86 b86Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 16;
        this.m0 = bqVar;
        this.n0 = fc5Var;
        this.o0 = context;
        this.k0 = zq5Var;
        this.p0 = b86Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        if (r11 == r9) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object A(Object obj) {
        ad7 ad7Var;
        zu5 zu5Var;
        ad7 ad7Var2 = (ad7) this.o0;
        ad7 ad7Var3 = (ad7) this.m0;
        yu5 yu5Var = (yu5) this.n0;
        bv5 bv5Var = (bv5) this.l0;
        byte b = this.j0;
        zr1 zr1Var = zr1.h0;
        String strA = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            j77 j77Var = (j77) ad7Var3.X;
            bv5 bv5Var2 = (bv5) ad7Var2.X;
            this.l0 = bv5Var;
            this.k0 = ad7Var3;
            this.j0 = (byte) 1;
            obj = yu5Var.j(j77Var, bv5Var2, bv5Var, this);
            if (obj != jm1Var) {
                ad7Var = ad7Var3;
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            tf0 tf0Var = (tf0) obj;
            if (tf0Var.Y > 0) {
                return new ee8(new ge8(tf0Var, yu5Var.c(), null), yu5.d(yu5Var.a, bv5Var.d.a()), zr1Var);
            }
            return null;
        }
        ad7Var = (ad7) this.k0;
        x32.R(obj);
        ad7Var.X = obj;
        yu5Var.getClass();
        yu5.f(bv5Var);
        Object obj2 = ad7Var3.X;
        if (obj2 != null) {
            ad7Var2.X = yu5Var.i((j77) obj2);
            Object obj3 = ad7Var3.X;
            obj3.getClass();
            qo2 qo2VarG = yu5Var.g((j77) obj3);
            String str = yu5Var.a;
            bv5 bv5Var3 = (bv5) ad7Var2.X;
            if (bv5Var3 != null && (zu5Var = bv5Var3.d) != null) {
                strA = zu5Var.a();
            }
            return new ee8(qo2VarG, yu5.d(str, strA), zr1Var);
        }
        je8 je8Var = bv5Var.e;
        if (je8Var == null) {
            qi0.p("body == null");
            return null;
        }
        this.l0 = bv5Var;
        this.k0 = null;
        this.j0 = (byte) 2;
        obj = op8.q(je8Var, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0118, code lost:
    
        if (r0 != r14) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3 A[PHI: r1 r4
      0x00e3: PHI (r1v15 l56) = (r1v14 l56), (r1v23 l56) binds: [B:39:0x00e0, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r4v4 zf2) = (r4v3 zf2), (r4v16 zf2) binds: [B:39:0x00e0, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object B(Object obj) {
        zf2 zf2Var;
        l56 l56Var;
        um umVar;
        Float f;
        um umVar2;
        Float f2;
        Object objG;
        zt5 zt5Var = (zt5) this.p0;
        zf2 zf2Var2 = (zf2) this.o0;
        d66 d66Var = (d66) this.n0;
        byte b = this.j0;
        l56 l56Var2 = l56.X;
        l56 l56Var3 = l56.Z;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                zf2Var = d66Var.f;
                if (zf2Var != zf2Var2) {
                    d66Var.f = zf2Var2;
                    if (((Boolean) zt5Var.g.getValue()).booleanValue() || !((Boolean) ((zq5) this.k0).getValue()).booleanValue()) {
                        l56Var = l56.h0;
                        umVar = d66Var.c;
                        f = new Float(0.0f);
                        this.l0 = zf2Var;
                        this.m0 = l56Var;
                        this.j0 = (byte) 1;
                        if (umVar.g(this, f) != jm1Var) {
                        }
                        return jm1Var;
                    }
                    e86 e86Var = hb6.a;
                    if (hb6.a().e) {
                        l56Var = ((Boolean) zt5Var.f.getValue()).booleanValue() ? l56.Y : l56Var3;
                    }
                    umVar = d66Var.c;
                    f = new Float(0.0f);
                    this.l0 = zf2Var;
                    this.m0 = l56Var;
                    this.j0 = (byte) 1;
                    if (umVar.g(this, f) != jm1Var) {
                    }
                    return jm1Var;
                }
                return dj9Var;
            }
            if (b == 1) {
                l56Var = (l56) this.m0;
                zf2Var = (zf2) this.l0;
                x32.R(obj);
            } else {
                if (b == 2) {
                    l56Var = (l56) this.m0;
                    zf2Var = (zf2) this.l0;
                    x32.R(obj);
                    umVar2 = d66Var.e;
                    f2 = new Float(0.0f);
                    this.l0 = zf2Var;
                    this.m0 = l56Var;
                    this.j0 = (byte) 3;
                    if (umVar2.g(this, f2) != jm1Var) {
                        d66Var.getClass();
                        l56Var.getClass();
                        d66Var.b.setValue(l56Var);
                        d66Var.a.setValue(l56Var != l56Var3 ? r55.Z(zf2Var2, zf2Var) : r55.Z(zf2Var, zf2Var2));
                        as asVar = new as(l56Var, d66Var, ek1Var, (byte) 23);
                        this.l0 = null;
                        this.m0 = null;
                        this.j0 = (byte) 4;
                        objG = r55.G(asVar, this);
                    }
                    return jm1Var;
                }
                if (b != 3) {
                    if (b != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objG = obj;
                    return dj9Var;
                }
                l56Var = (l56) this.m0;
                zf2Var = (zf2) this.l0;
                x32.R(obj);
                d66Var.getClass();
                l56Var.getClass();
                d66Var.b.setValue(l56Var);
                d66Var.a.setValue(l56Var != l56Var3 ? r55.Z(zf2Var2, zf2Var) : r55.Z(zf2Var, zf2Var2));
                as asVar2 = new as(l56Var, d66Var, ek1Var, (byte) 23);
                this.l0 = null;
                this.m0 = null;
                this.j0 = (byte) 4;
                objG = r55.G(asVar2, this);
            }
            um umVar3 = d66Var.d;
            Float f3 = new Float(0.0f);
            this.l0 = zf2Var;
            this.m0 = l56Var;
            this.j0 = (byte) 2;
            if (umVar3.g(this, f3) != jm1Var) {
                umVar2 = d66Var.e;
                f2 = new Float(0.0f);
                this.l0 = zf2Var;
                this.m0 = l56Var;
                this.j0 = (byte) 3;
                if (umVar2.g(this, f2) != jm1Var) {
                }
            }
            return jm1Var;
        } finally {
            if (d66Var.f == zf2Var2) {
                d66Var.a.setValue(r55.Y(zf2Var2));
                d66Var.b.setValue(l56Var2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cc, code lost:
    
        if (r1.j(r7, r25) == r5) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object E(Object obj) {
        xb8 xb8VarA;
        vb8 vb8VarA;
        Object objC;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            mf6 mf6Var = (mf6) this.o0;
            fc5 fc5Var = (fc5) this.n0;
            xb8VarA = (xb8) this.p0;
            vb8VarA = mf6Var.b.a().A();
            String str = fc5Var.a;
            str.getClass();
            this.m0 = null;
            this.k0 = xb8VarA;
            this.l0 = vb8VarA;
            this.j0 = (byte) 1;
            objC = vb8VarA.c(str, this);
            if (objC == jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            return dj9.a;
        }
        vb8VarA = (vb8) this.l0;
        xb8 xb8Var = (xb8) this.k0;
        x32.R(obj);
        xb8VarA = xb8Var;
        objC = obj;
        xb8 xb8Var2 = (xb8) objC;
        if (xb8Var2 != null) {
            String str2 = xb8VarA.b;
            if (str2.length() == 0) {
                str2 = xb8Var2.b;
            }
            String str3 = str2;
            String str4 = xb8VarA.c;
            if (str4.length() == 0) {
                str4 = xb8Var2.c;
            }
            String str5 = str4;
            String str6 = xb8VarA.d;
            if (str6.length() == 0) {
                str6 = xb8Var2.d;
            }
            String str7 = str6;
            String str8 = xb8VarA.e;
            if (str8 == null) {
                str8 = xb8Var2.e;
            }
            String str9 = str8;
            String str10 = xb8VarA.f;
            if (str10 == null) {
                str10 = xb8Var2.f;
            }
            String str11 = str10;
            Integer num = xb8VarA.g;
            if (num == null) {
                num = xb8Var2.g;
            }
            Integer num2 = num;
            String str12 = xb8VarA.h;
            if (str12 == null) {
                str12 = xb8Var2.h;
            }
            xb8VarA = xb8.a(xb8Var2, str3, str5, str7, str9, str11, num2, str12, false, false, null, null, null, false, false, false, 524033);
        }
        this.m0 = null;
        this.k0 = null;
        this.l0 = null;
        this.j0 = (byte) 2;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:53:0x00cd, B:56:0x00e1], limit reached: 73 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:31:0x0097, B:33:0x00a0, B:40:0x00ad, B:42:0x00b1, B:47:0x00bc, B:49:0x00c0, B:51:0x00c9, B:53:0x00cd, B:57:0x00e3, B:59:0x00e7, B:61:0x00f0), top: B:68:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ee  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0118 -> B:17:0x005a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final java.lang.Object F(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn.F(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0182, code lost:
    
        if (r3.U(r4, r17) == r12) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0185, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x018e, code lost:
    
        if (r3.T(r2, r17) == r12) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098 A[PHI: r2 r4
      0x0098: PHI (r2v7 mr6) = (r2v5 mr6), (r2v9 mr6) binds: [B:16:0x0094, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r4v6 java.lang.Object) = (r4v5 java.lang.Object), (r4v9 java.lang.Object) binds: [B:16:0x0094, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b0 A[PHI: r2 r4
      0x00b0: PHI (r2v10 mr6) = (r2v7 mr6), (r2v13 mr6) binds: [B:19:0x00ac, B:9:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x00b0: PHI (r4v10 java.lang.Object) = (r4v8 java.lang.Object), (r4v17 java.lang.Object) binds: [B:19:0x00ac, B:9:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object H(Object obj) {
        Object objX0;
        mr6 mr6Var;
        Object objX02;
        Object objX03;
        ArrayList arrayList;
        Object objX04;
        mr6 mr6Var2;
        ArrayList arrayList2;
        fp6 fp6Var;
        Object objX1;
        fp6 fp6Var2;
        mr6 mr6Var3;
        cs6 cs6Var;
        it6 it6Var = (it6) this.n0;
        e86 e86Var = it6Var.f;
        e86 e86Var2 = it6Var.d;
        byte b = this.j0;
        byte b2 = 6;
        byte b3 = 7;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                x32.R(obj);
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                ht6 ht6Var = new ht6(it6Var, (String) this.o0, (List) this.p0, ek1Var, (byte) 0);
                this.j0 = (byte) 1;
                objX0 = rr5.x0(mw1Var, ht6Var, this);
                if (objX0 != jm1Var) {
                    mr6Var = (mr6) objX0;
                    it6Var.c = mr6Var;
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    ns6 ns6Var = new ns6(mr6Var, ek1Var, b3);
                    this.k0 = mr6Var;
                    this.j0 = (byte) 2;
                    objX02 = rr5.x0(mw1Var2, ns6Var, this);
                    if (objX02 != jm1Var) {
                        this.k0 = mr6Var;
                        this.j0 = (byte) 3;
                        px1 px1Var3 = w32.a;
                        objX03 = rr5.x0(mw1.Z, new ss6(it6Var, (List) objX02, null), this);
                        if (objX03 != jm1Var) {
                            HashSet hashSet = new HashSet();
                            arrayList = new ArrayList();
                            for (Object obj2 : (Iterable) objX03) {
                                if (hashSet.add(((tr6) obj2).a)) {
                                    arrayList.add(obj2);
                                }
                            }
                            it6Var.e.setValue(arrayList);
                            it6Var.N();
                            if (!arrayList.isEmpty()) {
                                e86Var2.setValue(wr6.Y);
                                return dj9Var;
                            }
                            mw1 mw1Var3 = mw1.Z;
                            ns6 ns6Var2 = new ns6(mr6Var, ek1Var, b2);
                            this.k0 = mr6Var;
                            this.l0 = arrayList;
                            this.j0 = (byte) 4;
                            objX04 = rr5.x0(mw1Var3, ns6Var2, this);
                            if (objX04 != jm1Var) {
                                mr6Var2 = mr6Var;
                                arrayList2 = arrayList;
                                fp6Var = (fp6) objX04;
                                if (fp6Var != null) {
                                    List list = fp6Var.b;
                                    if (!list.isEmpty()) {
                                        ArrayList arrayList3 = new ArrayList(j81.r0(list, 10));
                                        Iterator it = list.iterator();
                                        while (it.hasNext()) {
                                            arrayList3.add(((tr6) it.next()).a);
                                        }
                                        it6Var.G = arrayList3;
                                        ArrayList arrayList4 = new ArrayList(j81.r0(list, 10));
                                        Iterator it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            arrayList4.add(((tr6) it2.next()).a);
                                        }
                                        e86Var.setValue(i81.x1(arrayList4));
                                        it6Var.c0(fp6Var);
                                        this.k0 = mr6Var2;
                                        this.l0 = null;
                                        this.m0 = fp6Var;
                                        this.j0 = (byte) 5;
                                        if (it6Var.D(list, this) != jm1Var) {
                                            fp6Var2 = fp6Var;
                                            mr6Var3 = mr6Var2;
                                            cs6Var = fp6Var2.n;
                                            this.k0 = null;
                                            this.l0 = null;
                                            this.m0 = fp6Var2;
                                            if (cs6Var == null) {
                                                this.j0 = (byte) 6;
                                                break;
                                            } else {
                                                this.j0 = (byte) 7;
                                                break;
                                            }
                                            it6Var.E(fp6Var);
                                            e86Var2.setValue(wr6.h0);
                                            it6Var.R();
                                            return dj9Var;
                                        }
                                    }
                                }
                                if (arrayList2.size() > 5) {
                                    ArrayList arrayList5 = new ArrayList(j81.r0(arrayList2, 10));
                                    int size = arrayList2.size();
                                    int i = 0;
                                    while (i < size) {
                                        Object obj3 = arrayList2.get(i);
                                        i++;
                                        arrayList5.add(((tr6) obj3).a);
                                    }
                                    objX1 = i81.x1(arrayList5);
                                } else {
                                    objX1 = le2.X;
                                }
                                e86Var.setValue(objX1);
                                e86Var2.setValue(wr6.Z);
                                return dj9Var;
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                x32.R(obj);
                objX0 = obj;
                mr6Var = (mr6) objX0;
                it6Var.c = mr6Var;
                px1 px1Var22 = w32.a;
                mw1 mw1Var22 = mw1.Z;
                ns6 ns6Var3 = new ns6(mr6Var, ek1Var, b3);
                this.k0 = mr6Var;
                this.j0 = (byte) 2;
                objX02 = rr5.x0(mw1Var22, ns6Var3, this);
                if (objX02 != jm1Var) {
                }
                return jm1Var;
            case 2:
                mr6Var = (mr6) this.k0;
                x32.R(obj);
                objX02 = obj;
                this.k0 = mr6Var;
                this.j0 = (byte) 3;
                px1 px1Var32 = w32.a;
                objX03 = rr5.x0(mw1.Z, new ss6(it6Var, (List) objX02, null), this);
                if (objX03 != jm1Var) {
                }
                return jm1Var;
            case 3:
                mr6Var = (mr6) this.k0;
                x32.R(obj);
                objX03 = obj;
                HashSet hashSet2 = new HashSet();
                arrayList = new ArrayList();
                while (r4.hasNext()) {
                }
                it6Var.e.setValue(arrayList);
                it6Var.N();
                if (!arrayList.isEmpty()) {
                }
                break;
            case 4:
                arrayList2 = (ArrayList) this.l0;
                mr6 mr6Var4 = (mr6) this.k0;
                x32.R(obj);
                mr6Var2 = mr6Var4;
                objX04 = obj;
                fp6Var = (fp6) objX04;
                if (fp6Var != null) {
                }
                if (arrayList2.size() > 5) {
                }
                e86Var.setValue(objX1);
                e86Var2.setValue(wr6.Z);
                return dj9Var;
            case 5:
                fp6Var2 = (fp6) this.m0;
                mr6Var3 = (mr6) this.k0;
                x32.R(obj);
                cs6Var = fp6Var2.n;
                this.k0 = null;
                this.l0 = null;
                this.m0 = fp6Var2;
                if (cs6Var == null) {
                }
                it6Var.E(fp6Var);
                e86Var2.setValue(wr6.h0);
                it6Var.R();
                return dj9Var;
            case 6:
            case 7:
                fp6 fp6Var3 = (fp6) this.m0;
                x32.R(obj);
                it6Var.E(fp6Var3);
                e86Var2.setValue(wr6.h0);
                it6Var.R();
                return dj9Var;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object I(Object obj) {
        vc7 vc7Var;
        mr5 mr5Var;
        lm8 lm8Var;
        nm8 nm8Var = (nm8) this.o0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            vc7Var = new vc7();
            vc7Var.X = true;
            ul9 ul9Var = nm8Var.h0;
            if (ul9Var != null && !tt3.o0((ul9) this.p0, ul9Var)) {
                this.k0 = vc7Var;
                this.l0 = null;
                this.m0 = ul9Var;
                this.n0 = nm8Var;
                this.j0 = (byte) 1;
                nm8Var.a(null, ul9Var, this);
                return jm1Var;
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lm8 lm8Var2 = (lm8) this.n0;
                nm8 nm8Var2 = (nm8) this.m0;
                mr5Var = (mr5) this.l0;
                x32.R(obj);
                lm8Var = lm8Var2;
                nm8Var = nm8Var2;
                try {
                    nm8Var.i0.add(lm8Var);
                    mr5Var.j(null);
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "StillCaptureRequestControl: failed to submit " + ((Object) null) + ", will be retried with a future UseCaseCamera");
                    }
                    return dj9.a;
                } catch (Throwable th) {
                    mr5Var.j(null);
                    throw th;
                }
            }
            nm8 nm8Var3 = (nm8) this.n0;
            ul9 ul9Var2 = (ul9) this.m0;
            lm8 lm8Var3 = (lm8) this.l0;
            vc7Var = (vc7) this.k0;
            x32.R(obj);
            pz1 pz1Var = (pz1) obj;
            nm8Var3.getClass();
            ((g24) pz1Var).n0(new zu7(nm8Var3, pz1Var, lm8Var3, ul9Var2));
            vc7Var.X = false;
        }
        if (vc7Var.X) {
            or5 or5Var = nm8Var.Z;
            this.k0 = null;
            this.l0 = or5Var;
            this.m0 = nm8Var;
            this.n0 = null;
            this.j0 = (byte) 2;
            if (or5Var.d(this) == jm1Var) {
                return jm1Var;
            }
            mr5Var = or5Var;
            lm8Var = null;
            nm8Var.i0.add(lm8Var);
            mr5Var.j(null);
            if (o32.P(3, "CXCP")) {
            }
        }
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b A[Catch: all -> 0x0039, LOOP:0: B:30:0x0083->B:32:0x008b, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:9:0x0026, B:30:0x0083, B:32:0x008b), top: B:39:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object J(Object obj) {
        ul9 ul9Var;
        mr5 mr5Var;
        nm8 nm8Var;
        nm8 nm8Var2 = (nm8) this.p0;
        byte b = this.j0;
        dj9 dj9Var = dj9.a;
        lm8 lm8Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            ul9Var = nm8Var2.h0;
            if (ul9Var != null) {
                this.k0 = ul9Var;
                this.j0 = (byte) 1;
                obj = ul9Var.b(this);
                if (obj != jm1Var) {
                }
                return jm1Var;
            }
            return dj9Var;
        }
        if (b != 1) {
            if (b == 2) {
                nm8Var2 = (nm8) this.m0;
                mr5Var = (mr5) this.l0;
                x32.R(obj);
                nm8Var = nm8Var2;
                while (!nm8Var.i0.isEmpty()) {
                }
                return dj9Var;
            }
            if (b != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nm8 nm8Var3 = (nm8) this.o0;
            ul9 ul9Var2 = (ul9) this.n0;
            nm8Var = (nm8) this.m0;
            mr5Var = (mr5) this.l0;
            try {
                x32.R(obj);
                pz1 pz1Var = (pz1) obj;
                nm8Var3.getClass();
                ((g24) pz1Var).n0(new zu7(nm8Var3, pz1Var, lm8Var, ul9Var2));
                while (!nm8Var.i0.isEmpty()) {
                }
                return dj9Var;
            } finally {
                mr5Var.j(null);
            }
        }
        ul9Var = (ul9) this.k0;
        x32.R(obj);
        if (((Boolean) obj).booleanValue()) {
            or5 or5Var = nm8Var2.Z;
            this.k0 = ul9Var;
            this.l0 = or5Var;
            this.m0 = nm8Var2;
            this.j0 = (byte) 2;
            if (or5Var.d(this) != jm1Var) {
                mr5Var = or5Var;
                nm8Var = nm8Var2;
                while (!nm8Var.i0.isEmpty()) {
                }
                return dj9Var;
            }
            return jm1Var;
        }
        return dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x00e7, code lost:
    
        if (r7 != null) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:51:0x00e7, B:70:0x0165], limit reached: 103 */
    /* JADX WARN: Path cross not found for [B:58:0x0134, B:62:0x014d], limit reached: 103 */
    /* JADX WARN: Path cross not found for [B:64:0x0158, B:67:0x0161], limit reached: 103 */
    /* JADX WARN: Path cross not found for [B:67:0x0161, B:68:0x0162], limit reached: 103 */
    /* JADX WARN: Path cross not found for [B:78:0x0192, B:51:0x00e7], limit reached: 103 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x017e -> B:51:0x00e7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x018e -> B:51:0x00e7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x01e7 -> B:51:0x00e7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        boolean z;
        rb8 rb8Var;
        yi8 yi8Var;
        fc5 fc5Var;
        boolean z2;
        int i;
        im1 im1Var = (im1) this.k0;
        jm1 jm1Var = jm1.X;
        byte b = this.j0;
        byte b2 = 3;
        int i2 = 2;
        fc5 fc5Var2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (b == 0) {
            x32.R(obj);
            vz0 vz0Var = vz0.a;
            x32.d = !vz0.b((bq) this.l0);
            Context context = (Context) this.m0;
            bq bqVar = (bq) this.l0;
            String str = ((fc5) this.n0).a;
            str.getClass();
            long jH = ((th6) this.o0).j.h();
            gs0 gs0Var = new gs0((byte) 17);
            synchronized (vz0Var) {
                rb8 rb8VarE = vz0.e(context, str);
                if (tt3.o0(vz0.f, str) && (yi8Var = vz0.e) != null && yi8Var.d()) {
                    vz0.g = true;
                    z = true;
                } else {
                    String str2 = vz0.f;
                    if (str2 != null) {
                        z = true;
                        vn vnVar = vz0.c;
                        synchronized (vnVar) {
                            rb8Var = (rb8) vnVar.get(str2);
                        }
                    } else {
                        z = true;
                        rb8Var = null;
                    }
                    yi8 yi8Var2 = vz0.e;
                    if (yi8Var2 != null) {
                        yi8Var2.j(null);
                    }
                    vz0.e = null;
                    if (rb8Var != null) {
                        sj8 sj8Var = rb8Var.d;
                        if ((sj8Var.getValue() instanceof e11) || (sj8Var.getValue() instanceof f11)) {
                            sj8Var.n(null, b11.a);
                        }
                    }
                    vz0.f = str;
                    vz0.g = z;
                    vz0.e = rr5.Y(vz0.b, null, null, new uz0(context, bqVar, rb8VarE, jH, gs0Var, (ek1) null), 3);
                }
            }
            sj8 sj8Var2 = ((rb8) this.p0).d;
            i9 i9Var = new i9(i2, objArr == true ? 1 : 0, b2);
            this.k0 = im1Var;
            this.j0 = z ? (byte) 1 : (byte) 0;
            if (y12.V(sj8Var2, i9Var, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
        } else if (b == 2) {
            x32.R(obj);
            vz0 vz0Var2 = vz0.a;
            x32.d = !vz0.b((bq) this.l0);
            th6 th6Var = (th6) this.o0;
            String str3 = ((fc5) this.n0).a;
            str3.getClass();
            List listD = th6Var.d();
            List list = (List) th6Var.o.getValue();
            b86 b86Var = th6Var.l;
            int iIndexOf = list.indexOf(Integer.valueOf(b86Var.h()));
            fc5Var = (fc5) i81.M0((iIndexOf >= 0 || (i = iIndexOf + 1) >= list.size()) ? b86Var.h() + 1 : ((Number) list.get(i)).intValue(), listD);
            if (fc5Var != null || tt3.o0(fc5Var.a, str3)) {
            }
            if (0 != 0) {
                Context context2 = (Context) this.m0;
                String str4 = fc5Var2.a;
                str4.getClass();
                rb8 rb8VarE2 = vz0.e(context2, str4);
                ty0 ty0Var = (ty0) rb8VarE2.b.getValue();
                if ((ty0Var == null || ty0Var.a != 3) && tt3.o0(rb8VarE2.d.getValue(), b11.a)) {
                    Context context3 = (Context) this.m0;
                    bq bqVar2 = (bq) this.l0;
                    String str5 = (objArr3 == true ? 1 : 0).a;
                    str5.getClass();
                    Long l = (objArr2 == true ? 1 : 0).d.h;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    synchronized (vz0Var2) {
                    }
                    yi8 yi8Var3 = vz0.e;
                    if (yi8Var3 != null) {
                        z2 = true;
                        if (yi8Var3.d()) {
                        }
                        this.k0 = im1Var;
                        this.j0 = (byte) 3;
                        if (s38.z0(6000L, this) != jm1Var) {
                        }
                        return jm1Var;
                    }
                    z2 = true;
                    rb8 rb8VarE3 = vz0.e(context3, str5);
                    vz0.f = str5;
                    vz0.g = false;
                    vz0.e = rr5.Y(vz0.b, null, null, new sz0(context3, bqVar2, rb8VarE3, jLongValue, (ek1) null), 3);
                    this.k0 = im1Var;
                    this.j0 = (byte) 3;
                    if (s38.z0(6000L, this) != jm1Var) {
                    }
                    return jm1Var;
                }
            }
        } else {
            if (b != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        if (!r55.X(im1Var)) {
            this.k0 = im1Var;
            this.j0 = (byte) 2;
            if (s38.z0(4000L, this) != jm1Var) {
                vz0 vz0Var22 = vz0.a;
                x32.d = !vz0.b((bq) this.l0);
                th6 th6Var2 = (th6) this.o0;
                String str32 = ((fc5) this.n0).a;
                str32.getClass();
                List listD2 = th6Var2.d();
                List list2 = (List) th6Var2.o.getValue();
                b86 b86Var2 = th6Var2.l;
                int iIndexOf2 = list2.indexOf(Integer.valueOf(b86Var2.h()));
                fc5Var = (fc5) i81.M0((iIndexOf2 >= 0 || (i = iIndexOf2 + 1) >= list2.size()) ? b86Var2.h() + 1 : ((Number) list2.get(i)).intValue(), listD2);
                if (fc5Var != null) {
                }
                if (0 != 0) {
                }
                if (!r55.X(im1Var)) {
                    return dj9.a;
                }
            }
            return jm1Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (defpackage.kz7.y0(r0, r8, r3, r7) == r4) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object t(Object obj) {
        wp7 wp7Var;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            wp7Var = (wp7) this.m0;
            bq bqVar = (bq) this.o0;
            oc9 oc9Var = (oc9) this.p0;
            zq5 zq5Var = (zq5) this.k0;
            this.l0 = wp7Var;
            this.j0 = (byte) 1;
            obj = kz7.C(bqVar, oc9Var, zq5Var, this);
            if (obj != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wp7Var = (wp7) this.l0;
        x32.R(obj);
        xb8 xb8Var = (xb8) obj;
        boolean z = ((xb8) this.n0).l == null;
        this.l0 = null;
        this.j0 = (byte) 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object v(Object obj) {
        Object tg7Var;
        zq5 zq5Var;
        zq5 zq5Var2;
        ti3 ti3Var;
        byte b = this.j0;
        List list = null;
        boolean z = false;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (b == 0) {
            x32.R(obj);
            Context context = (Context) this.n0;
            wc5 wc5Var = (wc5) this.o0;
            vk3 vk3Var = new vk3(context);
            vk3Var.c = wc5Var.n;
            vk3Var.c(720);
            bl3.a(vk3Var);
            yk3 yk3VarA = vk3Var.a();
            p77 p77VarA = y58.a(context);
            this.m0 = null;
            this.j0 = (byte) 1;
            obj = p77VarA.b(yk3VarA, this);
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zq5Var2 = (zq5) this.k0;
                x32.R(obj);
                list = (List) obj;
                zq5Var = zq5Var2;
                if (list == null) {
                    list = ge2.X;
                }
                zq5Var.setValue(list);
                return dj9.a;
            }
            x32.R(obj);
        }
        lr8 lr8Var = obj instanceof lr8 ? (lr8) obj : null;
        tg7Var = (lr8Var == null || (ti3Var = lr8Var.a) == null) ? null : q42.b0(ti3Var);
        boolean z2 = tg7Var instanceof tg7;
        Object obj2 = tg7Var;
        if (z2) {
            obj2 = null;
        }
        Bitmap bitmap = (Bitmap) obj2;
        ((zq5) this.l0).setValue(bitmap);
        zq5Var = (zq5) this.p0;
        if (bitmap != null) {
            px1 px1Var = w32.a;
            qe qeVar = new qe(bitmap, z ? 1 : 0, (byte) 3);
            this.m0 = null;
            this.k0 = zq5Var;
            this.j0 = (byte) 2;
            obj = rr5.x0(px1Var, qeVar, this);
            if (obj != jm1Var) {
                zq5Var2 = zq5Var;
                list = (List) obj;
                zq5Var = zq5Var2;
            }
            return jm1Var;
        }
        if (list == null) {
        }
        zq5Var.setValue(list);
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object w(Object obj) {
        Object tg7Var;
        zq5 zq5Var;
        zq5 zq5Var2;
        Long l;
        Object tg7Var2;
        m62 m62Var;
        String str = ((xb8) this.o0).a;
        bq bqVar = (bq) this.n0;
        im1 im1Var = (im1) this.m0;
        byte b = this.j0;
        Long l2 = null;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (b == 0) {
            x32.R(obj);
            kx2 kx2VarQ = bqVar.a().q();
            this.m0 = im1Var;
            this.j0 = (byte) 1;
            obj = kx2VarQ.a(str, this);
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zq5Var2 = (zq5) this.k0;
                try {
                    x32.R(obj);
                    tg7Var2 = (m62) obj;
                } catch (Throwable th2) {
                    th = th2;
                    tg7Var2 = new tg7(th);
                    zq5Var = zq5Var2;
                    if (tg7Var2 instanceof tg7) {
                    }
                    m62Var = (m62) tg7Var2;
                    if (m62Var != null) {
                    }
                    zq5Var.setValue(l2);
                    return dj9.a;
                }
                zq5Var = zq5Var2;
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                m62Var = (m62) tg7Var2;
                if (m62Var != null) {
                    Long l3 = new Long(m62Var.d);
                    if (l3.longValue() > 0) {
                        l2 = l3;
                    }
                }
                zq5Var.setValue(l2);
                return dj9.a;
            }
            x32.R(obj);
        }
        tg7Var = (lx2) obj;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        lx2 lx2Var = (lx2) tg7Var;
        ((zq5) this.l0).setValue(lx2Var);
        zq5Var = (zq5) this.p0;
        if (lx2Var != null && (l = lx2Var.f) != null) {
            l2 = l;
            zq5Var.setValue(l2);
            return dj9.a;
        }
        try {
            l52 l52VarP = bqVar.a().p();
            this.m0 = null;
            this.k0 = zq5Var;
            this.j0 = (byte) 2;
            obj = l52VarP.d(str, this);
        } catch (Throwable th3) {
            th = th3;
            zq5Var2 = zq5Var;
            tg7Var2 = new tg7(th);
            zq5Var = zq5Var2;
            if (tg7Var2 instanceof tg7) {
            }
            m62Var = (m62) tg7Var2;
            if (m62Var != null) {
            }
            zq5Var.setValue(l2);
            return dj9.a;
        }
        if (obj != jm1Var) {
            zq5Var2 = zq5Var;
            tg7Var2 = (m62) obj;
            zq5Var = zq5Var2;
            if (tg7Var2 instanceof tg7) {
            }
            m62Var = (m62) tg7Var2;
            if (m62Var != null) {
            }
            zq5Var.setValue(l2);
            return dj9.a;
        }
        return jm1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte, mr5] */
    /* JADX WARN: Type inference failed for: r3v3, types: [mr5] */
    private final Object y(Object obj) {
        jr5 jr5Var;
        or5 or5Var;
        h13 h13Var;
        Throwable th;
        jr5 jr5Var2;
        mr5 mr5Var;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        lr5 lr5Var = (lr5) this.o0;
        ?? r1 = this.j0;
        byte b = 1;
        jm1 jm1Var = jm1.X;
        try {
            try {
                if (r1 == 0) {
                    x32.R(obj);
                    xl1 xl1VarK0 = ((im1) this.n0).H().k0(u02.t0);
                    xl1VarK0.getClass();
                    jr5Var = new jr5((t14) xl1VarK0);
                    AtomicReference atomicReference3 = lr5Var.a;
                    while (true) {
                        jr5 jr5Var3 = (jr5) atomicReference3.get();
                        if (jr5Var3 != null) {
                            gr5 gr5Var = gr5.X;
                            if (gr5Var.compareTo(gr5Var) < 0) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        while (!atomicReference3.compareAndSet(jr5Var3, jr5Var)) {
                            if (atomicReference3.get() != jr5Var3) {
                                break;
                            }
                        }
                        if (jr5Var3 != null) {
                            jr5Var3.a.j(new ak2("Mutation interrupted", b));
                        }
                        or5Var = lr5Var.b;
                        h13Var = (h13) this.p0;
                        this.n0 = jr5Var;
                        this.k0 = or5Var;
                        this.l0 = h13Var;
                        this.m0 = lr5Var;
                        this.j0 = (byte) 1;
                        if (or5Var.d(this) != jm1Var) {
                        }
                    }
                    return jm1Var;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lr5Var = (lr5) this.l0;
                    mr5Var = (mr5) this.k0;
                    jr5Var2 = (jr5) this.n0;
                    try {
                        x32.R(obj);
                        atomicReference2 = lr5Var.a;
                        while (!atomicReference2.compareAndSet(jr5Var2, null) && atomicReference2.get() == jr5Var2) {
                        }
                        mr5Var.j(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = lr5Var.a;
                        while (!atomicReference.compareAndSet(jr5Var2, null) && atomicReference.get() == jr5Var2) {
                        }
                        throw th;
                    }
                }
                lr5Var = (lr5) this.m0;
                h13 h13Var2 = (h13) this.l0;
                ?? r3 = (mr5) this.k0;
                jr5 jr5Var4 = (jr5) this.n0;
                x32.R(obj);
                h13Var = h13Var2;
                jr5Var = jr5Var4;
                or5Var = r3;
                this.n0 = jr5Var;
                this.k0 = or5Var;
                this.l0 = lr5Var;
                this.m0 = null;
                this.j0 = (byte) 2;
                Object objB = h13Var.b(this);
                if (objB != jm1Var) {
                    or5 or5Var2 = or5Var;
                    obj = objB;
                    jr5Var2 = jr5Var;
                    mr5Var = or5Var2;
                    atomicReference2 = lr5Var.a;
                    while (!atomicReference2.compareAndSet(jr5Var2, null)) {
                    }
                    mr5Var.j(null);
                    return obj;
                }
                return jm1Var;
            } catch (Throwable th3) {
                th = th3;
                jr5Var2 = jr5Var;
                atomicReference = lr5Var.a;
                while (!atomicReference.compareAndSet(jr5Var2, null)) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            r1.j(null);
            throw th4;
        }
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((bn) o((ek1) obj2, (bv5) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((bn) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.p0;
        switch (b) {
            case 0:
                return new bn((fj6) this.m0, (fc5) this.n0, (pj8) this.o0, (pj8) obj2, (zq5) this.l0, ek1Var);
            case 1:
                return new bn(this.o0, obj2, ek1Var, (byte) 1);
            case 2:
                return new bn((ot8) this.l0, (nt8) this.m0, (ev9) this.n0, (yi8) this.o0, (t14) obj2, ek1Var, (byte) 2);
            case 3:
                bn bnVar = new bn((bq) this.l0, (Context) this.m0, (fc5) this.n0, (th6) this.o0, (rb8) obj2, ek1Var, (byte) 3);
                bnVar.k0 = obj;
                return bnVar;
            case 4:
                bn bnVar2 = new bn(this.n0, this.o0, obj2, ek1Var, (byte) 4);
                bnVar2.m0 = obj;
                return bnVar2;
            case 5:
                return new bn((wp7) this.m0, (xb8) this.n0, (bq) this.o0, (oc9) obj2, (zq5) this.k0, ek1Var);
            case 6:
                bn bnVar3 = new bn(this.n0, this.o0, (zq5) this.l0, (zq5) obj2, ek1Var, (byte) 6);
                bnVar3.m0 = obj;
                return bnVar3;
            case 7:
                bn bnVar4 = new bn(this.n0, this.o0, (zq5) this.l0, (zq5) obj2, ek1Var, (byte) 7);
                bnVar4.m0 = obj;
                return bnVar4;
            case 8:
                bn bnVar5 = new bn(this.o0, obj2, ek1Var, (byte) 8);
                bnVar5.n0 = obj;
                return bnVar5;
            case 9:
                bn bnVar6 = new bn((ad7) this.m0, (yu5) this.n0, (ad7) this.o0, (av5) obj2, ek1Var);
                bnVar6.l0 = obj;
                return bnVar6;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new bn((d66) this.n0, (zf2) this.o0, (zt5) obj2, (zq5) this.k0, ek1Var);
            case DictionaryEntry.READING /* 11 */:
                bn bnVar7 = new bn((mf6) this.o0, (fc5) this.n0, (xb8) obj2, ek1Var);
                bnVar7.m0 = obj;
                return bnVar7;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                bn bnVar8 = new bn(this.o0, obj2, ek1Var, (byte) 12);
                bnVar8.m0 = obj;
                return bnVar8;
            case 13:
                return new bn(this.n0, this.o0, obj2, ek1Var, (byte) 13);
            case 14:
                return new bn((nm8) this.o0, (ul9) obj2, (lm8) null, ek1Var);
            case 15:
                return new bn((nm8) obj2, ek1Var);
            default:
                return new bn((bq) this.m0, (fc5) this.n0, (Context) this.o0, (zq5) this.k0, (b86) obj2, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ec, code lost:
    
        if (defpackage.mj7.T0(r2, r12, r19) == r0) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0463, code lost:
    
        if (r0.c(r2, r1, r3, r4, r19) != r9) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f8, code lost:
    
        if (defpackage.s38.z0(r0, r19) == r15) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0353 A[Catch: Exception -> 0x02f0, g6 -> 0x02f3, CancellationException -> 0x04f5, TryCatch #6 {g6 -> 0x02f3, CancellationException -> 0x04f5, Exception -> 0x02f0, blocks: (B:161:0x02ea, B:169:0x0307, B:240:0x043b, B:173:0x0313, B:209:0x03c7, B:225:0x0405, B:227:0x040c, B:216:0x03e5, B:219:0x03ee, B:220:0x03f4, B:223:0x03fd, B:174:0x0318, B:202:0x039d, B:177:0x0321, B:185:0x0342, B:187:0x034b, B:189:0x0353, B:192:0x0359, B:194:0x0366, B:196:0x0376, B:197:0x0381, B:199:0x0389, B:203:0x03ad, B:205:0x03b1, B:228:0x0411, B:231:0x0417, B:235:0x041f, B:237:0x0424, B:236:0x0422, B:243:0x0468, B:244:0x046d, B:180:0x032a, B:182:0x032e), top: B:311:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0359 A[Catch: Exception -> 0x02f0, g6 -> 0x02f3, CancellationException -> 0x04f5, TryCatch #6 {g6 -> 0x02f3, CancellationException -> 0x04f5, Exception -> 0x02f0, blocks: (B:161:0x02ea, B:169:0x0307, B:240:0x043b, B:173:0x0313, B:209:0x03c7, B:225:0x0405, B:227:0x040c, B:216:0x03e5, B:219:0x03ee, B:220:0x03f4, B:223:0x03fd, B:174:0x0318, B:202:0x039d, B:177:0x0321, B:185:0x0342, B:187:0x034b, B:189:0x0353, B:192:0x0359, B:194:0x0366, B:196:0x0376, B:197:0x0381, B:199:0x0389, B:203:0x03ad, B:205:0x03b1, B:228:0x0411, B:231:0x0417, B:235:0x041f, B:237:0x0424, B:236:0x0422, B:243:0x0468, B:244:0x046d, B:180:0x032a, B:182:0x032e), top: B:311:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0376 A[Catch: Exception -> 0x02f0, g6 -> 0x02f3, CancellationException -> 0x04f5, TryCatch #6 {g6 -> 0x02f3, CancellationException -> 0x04f5, Exception -> 0x02f0, blocks: (B:161:0x02ea, B:169:0x0307, B:240:0x043b, B:173:0x0313, B:209:0x03c7, B:225:0x0405, B:227:0x040c, B:216:0x03e5, B:219:0x03ee, B:220:0x03f4, B:223:0x03fd, B:174:0x0318, B:202:0x039d, B:177:0x0321, B:185:0x0342, B:187:0x034b, B:189:0x0353, B:192:0x0359, B:194:0x0366, B:196:0x0376, B:197:0x0381, B:199:0x0389, B:203:0x03ad, B:205:0x03b1, B:228:0x0411, B:231:0x0417, B:235:0x041f, B:237:0x0424, B:236:0x0422, B:243:0x0468, B:244:0x046d, B:180:0x032a, B:182:0x032e), top: B:311:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0381 A[Catch: Exception -> 0x02f0, g6 -> 0x02f3, CancellationException -> 0x04f5, TryCatch #6 {g6 -> 0x02f3, CancellationException -> 0x04f5, Exception -> 0x02f0, blocks: (B:161:0x02ea, B:169:0x0307, B:240:0x043b, B:173:0x0313, B:209:0x03c7, B:225:0x0405, B:227:0x040c, B:216:0x03e5, B:219:0x03ee, B:220:0x03f4, B:223:0x03fd, B:174:0x0318, B:202:0x039d, B:177:0x0321, B:185:0x0342, B:187:0x034b, B:189:0x0353, B:192:0x0359, B:194:0x0366, B:196:0x0376, B:197:0x0381, B:199:0x0389, B:203:0x03ad, B:205:0x03b1, B:228:0x0411, B:231:0x0417, B:235:0x041f, B:237:0x0424, B:236:0x0422, B:243:0x0468, B:244:0x046d, B:180:0x032a, B:182:0x032e), top: B:311:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03fd A[Catch: Exception -> 0x02f0, g6 -> 0x02f3, CancellationException -> 0x04f5, TryCatch #6 {g6 -> 0x02f3, CancellationException -> 0x04f5, Exception -> 0x02f0, blocks: (B:161:0x02ea, B:169:0x0307, B:240:0x043b, B:173:0x0313, B:209:0x03c7, B:225:0x0405, B:227:0x040c, B:216:0x03e5, B:219:0x03ee, B:220:0x03f4, B:223:0x03fd, B:174:0x0318, B:202:0x039d, B:177:0x0321, B:185:0x0342, B:187:0x034b, B:189:0x0353, B:192:0x0359, B:194:0x0366, B:196:0x0376, B:197:0x0381, B:199:0x0389, B:203:0x03ad, B:205:0x03b1, B:228:0x0411, B:231:0x0417, B:235:0x041f, B:237:0x0424, B:236:0x0422, B:243:0x0468, B:244:0x046d, B:180:0x032a, B:182:0x032e), top: B:311:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x054e A[PHI: r3 r13
      0x054e: PHI (r3v3 boolean) = (r3v1 boolean), (r3v7 boolean) binds: [B:292:0x054b, B:283:0x0515] A[DONT_GENERATE, DONT_INLINE]
      0x054e: PHI (r13v3 boolean) = (r13v1 boolean), (r13v4 boolean) binds: [B:292:0x054b, B:283:0x0515] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9 A[Catch: all -> 0x0053, CancellationException -> 0x0056, TryCatch #3 {all -> 0x0053, blocks: (B:16:0x004c, B:37:0x00a5, B:39:0x00a9, B:40:0x00ad, B:21:0x0059, B:27:0x007b, B:29:0x007f, B:34:0x0090, B:24:0x006f), top: B:309:0x002d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad A[Catch: all -> 0x0053, CancellationException -> 0x0056, TRY_LEAVE, TryCatch #3 {all -> 0x0053, blocks: (B:16:0x004c, B:37:0x00a5, B:39:0x00a9, B:40:0x00ad, B:21:0x0059, B:27:0x007b, B:29:0x007f, B:34:0x0090, B:24:0x006f), top: B:309:0x002d, outer: #1 }] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        boolean z;
        boolean z2;
        ao aoVar;
        Object objB;
        zq5 zq5Var;
        wa6 wa6Var;
        wa6 wa6Var2;
        Object objD;
        wa6 wa6Var3;
        Long l;
        n20 n20VarC;
        String str;
        f50 f50Var;
        n20 n20Var;
        int iHashCode;
        Integer num;
        Object objO;
        c40 c40Var;
        t14 t14Var;
        byte b;
        c40 c40Var2;
        Object tg7Var;
        Object objD2;
        bq bqVar;
        String str2;
        String str3;
        boolean z3;
        Object objB2;
        rt9 rt9Var;
        Object objC1;
        g76 g76Var;
        int i = 2;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    fj6 fj6Var = (fj6) this.m0;
                    if (fj6Var != null) {
                        z = false;
                        m6 m6VarO = m52.O(new an(fj6Var, (byte) 0));
                        z2 = true;
                        b7 b7Var = new b7(i, ek1Var, 1 == true ? 1 : 0);
                        this.j0 = (byte) 1;
                        if (y12.V(m6VarO, b7Var, this) != jm1Var) {
                        }
                        return jm1Var;
                    }
                    this.j0 = (byte) 2;
                    if (s38.z0(600L, this) != jm1Var) {
                        zq5 zq5Var2 = (zq5) this.l0;
                        ot0 ot0Var = ot0.a;
                        aoVar = ot0.b;
                        if (aoVar != null) {
                        }
                    }
                    return jm1Var;
                }
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zq5Var = (zq5) this.k0;
                        x32.R(obj);
                        objB = obj;
                        zq5Var.setValue((File) objB);
                        return dj9.a;
                    }
                    x32.R(obj);
                    z2 = true;
                    z = false;
                    zq5 zq5Var22 = (zq5) this.l0;
                    ot0 ot0Var2 = ot0.a;
                    aoVar = ot0.b;
                    if (aoVar != null) {
                        qi0.p("canvas not started");
                        return null;
                    }
                    fc5 fc5Var = (fc5) this.n0;
                    if (!((Boolean) ((pj8) this.o0).getValue()).booleanValue() || !((Boolean) ((pj8) this.p0).getValue()).booleanValue()) {
                        z2 = z;
                    }
                    this.k0 = zq5Var22;
                    this.j0 = (byte) 3;
                    objB = aoVar.b(fc5Var, z2, this);
                    if (objB != jm1Var) {
                        zq5Var = zq5Var22;
                        zq5Var.setValue((File) objB);
                        return dj9.a;
                    }
                    return jm1Var;
                }
                x32.R(obj);
                z2 = true;
                z = false;
                this.j0 = (byte) 2;
                if (s38.z0(600L, this) != jm1Var) {
                }
                return jm1Var;
            case 1:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var2 = jm1.X;
                byte b3 = this.j0;
                int i2 = R.string.account_auvalys_sign_in_expired;
                try {
                } catch (g6 e) {
                    m7 m7Var = e.X;
                    if (m7Var == m7.o0) {
                        p50 p50Var = p50.a;
                        bq bqVar2 = (bq) this.o0;
                        sj8 sj8Var = p50.e;
                        Boolean bool = Boolean.TRUE;
                        sj8Var.getClass();
                        sj8Var.n(null, bool);
                        p50.b(bqVar2, Integer.valueOf(R.string.account_auvalys_unavailable));
                    } else {
                        p50 p50Var2 = p50.a;
                        bq bqVar3 = (bq) this.o0;
                        m7Var.getClass();
                        int iOrdinal = m7Var.ordinal();
                        if (iOrdinal == 0) {
                            i2 = R.string.social_err_offline;
                        } else if (iOrdinal == 1) {
                            i2 = R.string.account_auvalys_unreachable;
                        } else if (iOrdinal != 6) {
                            i2 = iOrdinal != 8 ? iOrdinal != 13 ? iOrdinal != 10 ? iOrdinal != 11 ? R.string.account_auvalys_sign_in_failed : R.string.account_auvalys_server_error : R.string.account_auvalys_unavailable : R.string.seal_short : R.string.account_auvalys_busy;
                        }
                        p50.b(bqVar3, new Integer(i2));
                    }
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e3) {
                    Log.w("AuvalysAccount", "sign-in failed: ".concat(e3.getClass().getSimpleName()));
                    p50 p50Var3 = p50.a;
                    p50.b((bq) this.o0, new Integer(R.string.account_auvalys_sign_in_failed));
                }
                if (b3 == 0) {
                    x32.R(obj);
                    wa6Var = p50.g;
                    if (wa6Var != null) {
                        wa6Var2 = wa6Var;
                        Base64.Encoder encoder = o20.a;
                        i20 i20Var = (i20) this.p0;
                        String str4 = wa6Var == null ? wa6Var.a : null;
                        if (wa6Var == null) {
                            wa6Var3 = wa6Var2;
                            l = new Long(wa6Var.c);
                        } else {
                            wa6Var3 = wa6Var2;
                            l = null;
                        }
                        n20VarC = o20.c(i20Var, str4, l, System.currentTimeMillis());
                        if (n20VarC.equals(k20.a)) {
                            if (n20VarC.equals(j20.a)) {
                                p50 p50Var4 = p50.a;
                                bq bqVar4 = (bq) this.o0;
                                this.k0 = null;
                                this.l0 = null;
                                this.j0 = (byte) 2;
                                if (p50Var4.a(bqVar4, this) == jm1Var2) {
                                }
                                p50 p50Var5 = p50.a;
                                p50.b((bq) this.o0, new Integer(R.string.account_auvalys_sign_in_expired));
                            } else if (n20VarC instanceof m20) {
                                p50 p50Var6 = p50.a;
                                bq bqVar5 = (bq) this.o0;
                                this.k0 = null;
                                this.l0 = n20VarC;
                                this.j0 = (byte) 3;
                                if (p50Var6.a(bqVar5, this) != jm1Var2) {
                                    n20Var = n20VarC;
                                    p50 p50Var7 = p50.a;
                                    bq bqVar6 = (bq) this.o0;
                                    String str5 = ((m20) n20Var).a;
                                    iHashCode = str5.hashCode();
                                    if (iHashCode == -444618026) {
                                    }
                                    p50.b(bqVar6, num);
                                }
                            } else {
                                if (!(n20VarC instanceof l20)) {
                                    throw new id1();
                                }
                                if (wa6Var != null && (str = wa6Var.b) != null) {
                                    f50Var = wa6Var3 != null ? p50.b : f50.Z;
                                    p50 p50Var8 = p50.a;
                                    bq bqVar7 = (bq) this.o0;
                                    this.k0 = null;
                                    this.l0 = n20VarC;
                                    this.m0 = str;
                                    this.n0 = f50Var;
                                    this.j0 = (byte) 4;
                                    if (p50Var8.a(bqVar7, this) != jm1Var2) {
                                        f50 f50Var2 = f50Var;
                                        String str6 = str;
                                        sj8 sj8Var2 = p50.c;
                                        j50 j50Var = j50.a;
                                        sj8Var2.getClass();
                                        sj8Var2.n(null, j50Var);
                                        p50 p50Var9 = p50.a;
                                        bq bqVar8 = (bq) this.o0;
                                        String str7 = ((l20) n20VarC).a;
                                        this.k0 = null;
                                        this.l0 = null;
                                        this.m0 = null;
                                        this.n0 = null;
                                        this.j0 = (byte) 5;
                                    }
                                }
                            }
                            return jm1Var2;
                        }
                        tt3.q0(Log.w("AuvalysAccount", "sign-in link that is not the answer of the started sign-in ignored"));
                        return dj9Var;
                    }
                    b8 b8Var = b8.a;
                    Context context = ((bq) this.o0).a;
                    this.k0 = wa6Var;
                    this.j0 = (byte) 1;
                    objD = b8.d(context, this);
                    if (objD == jm1Var2) {
                        return jm1Var2;
                    }
                } else if (b3 == 1) {
                    wa6Var = (wa6) this.k0;
                    x32.R(obj);
                    objD = obj;
                } else {
                    if (b3 == 2) {
                        x32.R(obj);
                        p50 p50Var52 = p50.a;
                        p50.b((bq) this.o0, new Integer(R.string.account_auvalys_sign_in_expired));
                        return dj9Var;
                    }
                    if (b3 == 3) {
                        n20Var = (n20) this.l0;
                        x32.R(obj);
                        p50 p50Var72 = p50.a;
                        bq bqVar62 = (bq) this.o0;
                        String str52 = ((m20) n20Var).a;
                        iHashCode = str52.hashCode();
                        if (iHashCode == -444618026) {
                            if (iHashCode != 476588369) {
                                if (iHashCode == 1729671978 && str52.equals("not_configured")) {
                                    num = new Integer(R.string.account_auvalys_unavailable);
                                }
                            } else if (str52.equals("cancelled")) {
                            }
                        } else {
                            num = !str52.equals("access_denied") ? new Integer(R.string.account_auvalys_sign_in_failed) : null;
                        }
                        p50.b(bqVar62, num);
                        return dj9Var;
                    }
                    if (b3 == 4) {
                        f50Var = (f50) this.n0;
                        str = (String) this.m0;
                        n20 n20Var2 = (n20) this.l0;
                        x32.R(obj);
                        n20VarC = n20Var2;
                        f50 f50Var22 = f50Var;
                        String str62 = str;
                        sj8 sj8Var22 = p50.c;
                        j50 j50Var2 = j50.a;
                        sj8Var22.getClass();
                        sj8Var22.n(null, j50Var2);
                        p50 p50Var92 = p50.a;
                        bq bqVar82 = (bq) this.o0;
                        String str72 = ((l20) n20VarC).a;
                        this.k0 = null;
                        this.l0 = null;
                        this.m0 = null;
                        this.n0 = null;
                        this.j0 = (byte) 5;
                        break;
                    } else {
                        if (b3 == 5) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                wa6 wa6Var4 = (wa6) objD;
                wa6Var2 = wa6Var;
                wa6Var = wa6Var4;
                Base64.Encoder encoder2 = o20.a;
                i20 i20Var2 = (i20) this.p0;
                if (wa6Var == null) {
                }
                if (wa6Var == null) {
                }
                n20VarC = o20.c(i20Var2, str4, l, System.currentTimeMillis());
                if (n20VarC.equals(k20.a)) {
                }
                return dj9Var;
            case 2:
                nt8 nt8Var = (nt8) this.m0;
                jm1 jm1Var3 = jm1.X;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    ot8 ot8Var = (ot8) this.l0;
                    Surface surface = ((ev9) this.n0).Y;
                    this.j0 = (byte) 1;
                    ot8Var.getClass();
                    dt0 dt0Var = new dt0(1, a52.N(this));
                    dt0Var.q();
                    nt8Var.a(surface, a32.i0, new ic2(dt0Var, (byte) 3));
                    dt0Var.s(jk.p0);
                    objO = dt0Var.o();
                    if (objO != jm1Var3) {
                    }
                    return jm1Var3;
                }
                if (b4 == 1) {
                    x32.R(obj);
                    objO = obj;
                } else {
                    if (b4 != 2) {
                        if (b4 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c40Var2 = (c40) this.k0;
                        x32.R(obj);
                        b = 3;
                        c40Var = c40Var2;
                        if (c40Var.a != b) {
                            return dj9.a;
                        }
                        nt8Var.c();
                        return Boolean.valueOf(nt8Var.i.a(null));
                    }
                    c40Var = (c40) this.k0;
                    x32.R(obj);
                    t14Var = (t14) this.p0;
                    if (t14Var == null) {
                        this.k0 = c40Var;
                        b = 3;
                        this.j0 = (byte) 3;
                        if (y12.L(t14Var, this) != jm1Var3) {
                            c40Var2 = c40Var;
                            c40Var = c40Var2;
                            if (c40Var.a != b) {
                            }
                        }
                        return jm1Var3;
                    }
                    b = 3;
                    if (c40Var.a != b) {
                    }
                }
                c40Var = (c40) objO;
                yi8 yi8Var = (yi8) this.o0;
                this.k0 = c40Var;
                this.j0 = (byte) 2;
                if (y12.L(yi8Var, this) != jm1Var3) {
                    t14Var = (t14) this.p0;
                    if (t14Var == null) {
                    }
                }
                return jm1Var3;
            case 3:
                return s(obj);
            case 4:
                Context context2 = (Context) this.o0;
                dj9 dj9Var2 = dj9.a;
                bq bqVar9 = (bq) this.p0;
                String str8 = (String) this.n0;
                jm1 jm1Var4 = jm1.X;
                byte b5 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b5 == 0) {
                    x32.R(obj);
                    l52 l52VarP = bqVar9.a().p();
                    this.m0 = null;
                    this.k0 = bqVar9;
                    this.l0 = str8;
                    this.j0 = (byte) 1;
                    objD2 = l52VarP.d(str8, this);
                    if (objD2 == jm1Var4) {
                        return jm1Var4;
                    }
                    bqVar = bqVar9;
                    str2 = str8;
                } else {
                    if (b5 != 1) {
                        if (b5 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        tg7Var = dj9Var2;
                        Throwable thA = ug7.a(tg7Var);
                        if (thA != null) {
                            wl1.A("dropping damaged download ", str8, " failed", "AuvalysDownloads", thA);
                        }
                        if (l62.g.add(str8)) {
                            Handler handler = io5.a;
                            context2.getClass();
                            io5.a(context2, R.string.downloads_msg_damaged, new Object[0], false);
                            l62 l62Var = l62.a;
                            l62.g(context2, bqVar9, r55.Y(str8));
                        }
                        return dj9Var2;
                    }
                    String str9 = (String) this.l0;
                    bq bqVar10 = (bq) this.k0;
                    x32.R(obj);
                    bqVar = bqVar10;
                    str2 = str9;
                    objD2 = obj;
                }
                m62 m62Var = (m62) objD2;
                if (m62Var != null && (str3 = m62Var.i) != null) {
                    new File(str3).delete();
                }
                AuvalysDatabase auvalysDatabaseA = bqVar.a();
                f62 f62Var = new f62(bqVar, str2, ek1Var, (byte) 0);
                this.m0 = null;
                this.k0 = null;
                this.l0 = null;
                this.j0 = (byte) 2;
                break;
            case 5:
                return t(obj);
            case 6:
                return v(obj);
            case 7:
                return w(obj);
            case 8:
                return y(obj);
            case 9:
                return A(obj);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return B(obj);
            case DictionaryEntry.READING /* 11 */:
                return E(obj);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return F(obj);
            case 13:
                return H(obj);
            case 14:
                return I(obj);
            case 15:
                return J(obj);
            default:
                dj9 dj9Var3 = dj9.a;
                bq bqVar11 = (bq) this.m0;
                b86 b86Var = (b86) this.p0;
                Context context3 = (Context) this.o0;
                zq5 zq5Var3 = (zq5) this.k0;
                fc5 fc5Var2 = (fc5) this.n0;
                jm1 jm1Var5 = jm1.X;
                byte b6 = this.j0;
                try {
                    try {
                        try {
                        } catch (Throwable th2) {
                            if (((ot9) zq5Var3.getValue()) == null) {
                                ms9.c(false);
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Log.w("AuvalysVideo", "video stream of " + fc5Var2.a + " failed", th3);
                        if (b86Var.h() < 2) {
                            long j = b86Var.h() == 0 ? 1000L : 3000L;
                            this.l0 = null;
                            this.j0 = (byte) 3;
                            break;
                        } else {
                            z3 = false;
                            s38.k0(fc5Var2, context3, false);
                        }
                    }
                    if (b6 == 0) {
                        x32.R(obj);
                        ms9.c(true);
                        sj8 sj8Var3 = rt0.a;
                        Boolean bool2 = Boolean.TRUE;
                        sj8Var3.getClass();
                        sj8Var3.n(null, bool2);
                        pq9 pq9Var = pq9.a;
                        this.j0 = (byte) 1;
                        objB2 = pq9Var.b(bqVar11, fc5Var2, this);
                        if (objB2 == jm1Var5) {
                        }
                        return jm1Var5;
                    }
                    if (b6 != 1) {
                        if (b6 == 2) {
                            rt9 rt9Var2 = (rt9) this.l0;
                            x32.R(obj);
                            rt9Var = rt9Var2;
                            objC1 = obj;
                            g76Var = (g76) objC1;
                            if (g76Var != null) {
                                s38.k0(fc5Var2, context3, true);
                            } else {
                                zq5Var3.setValue(new ot9(((sq9) g76Var.X).e, (String) g76Var.Y, rt9Var));
                            }
                            if (((ot9) zq5Var3.getValue()) == null) {
                                ms9.c(false);
                            }
                            return dj9Var3;
                        }
                        if (b6 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        int iH = b86Var.h();
                        b86Var.i(iH + 1);
                        tt3.q0(iH);
                        z3 = false;
                        if (((ot9) zq5Var3.getValue()) == null) {
                            ms9.c(z3);
                        }
                        return dj9Var3;
                    }
                    x32.R(obj);
                    objB2 = obj;
                    rt9Var = (rt9) objB2;
                    if (rt9Var == null) {
                        s38.k0(fc5Var2, context3, true);
                        if (((ot9) zq5Var3.getValue()) == null) {
                        }
                        return dj9Var3;
                    }
                    aj0 aj0Var = bqVar11.f;
                    String str10 = rt9Var.a;
                    pq9 pq9Var2 = pq9.a;
                    int iD = pq9.d(bqVar11, context3);
                    this.l0 = rt9Var;
                    this.j0 = (byte) 2;
                    objC1 = aj0Var.C1(str10, iD, this);
                    if (objC1 == jm1Var5) {
                        return jm1Var5;
                    }
                    g76Var = (g76) objC1;
                    if (g76Var != null) {
                    }
                    if (((ot9) zq5Var3.getValue()) == null) {
                    }
                    return dj9Var3;
                } catch (CancellationException e4) {
                    throw e4;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(d66 d66Var, zf2 zf2Var, zt5 zt5Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 10;
        this.n0 = d66Var;
        this.o0 = zf2Var;
        this.p0 = zt5Var;
        this.k0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(mf6 mf6Var, fc5 fc5Var, xb8 xb8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 11;
        this.o0 = mf6Var;
        this.n0 = fc5Var;
        this.p0 = xb8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(fj6 fj6Var, fc5 fc5Var, pj8 pj8Var, pj8 pj8Var2, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = fj6Var;
        this.n0 = fc5Var;
        this.o0 = pj8Var;
        this.p0 = pj8Var2;
        this.l0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(ad7 ad7Var, yu5 yu5Var, ad7 ad7Var2, av5 av5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 9;
        this.m0 = ad7Var;
        this.n0 = yu5Var;
        this.o0 = ad7Var2;
        this.p0 = av5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(wp7 wp7Var, xb8 xb8Var, bq bqVar, oc9 oc9Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 5;
        this.m0 = wp7Var;
        this.n0 = xb8Var;
        this.o0 = bqVar;
        this.p0 = oc9Var;
        this.k0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(nm8 nm8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 15;
        this.p0 = nm8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(nm8 nm8Var, ul9 ul9Var, lm8 lm8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 14;
        this.o0 = nm8Var;
        this.p0 = ul9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bn(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.o0 = obj;
        this.p0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bn(Object obj, Object obj2, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.n0 = obj;
        this.o0 = obj2;
        this.l0 = zq5Var;
        this.p0 = zq5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bn(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.n0 = obj;
        this.o0 = obj2;
        this.p0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
        this.n0 = obj3;
        this.o0 = obj4;
        this.p0 = obj5;
    }
}
