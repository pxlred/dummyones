package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.webkit.WebView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v20 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public Object k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public Object p0;
    public Object q0;
    public Object r0;
    public final /* synthetic */ Object s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v20(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.n0 = obj2;
        this.o0 = obj3;
        this.p0 = obj4;
        this.q0 = obj5;
        this.r0 = zq5Var;
        this.s0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((v20) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.s0;
        switch (b) {
            case 0:
                v20 v20Var = new v20((w20) obj2, (h13) this.m0, ek1Var);
                v20Var.r0 = obj;
                return v20Var;
            case 1:
                return new v20((k35) this.m0, (fc5) this.n0, (bq) this.o0, (zq5) this.p0, (zq5) this.q0, (zq5) this.r0, (zq5) obj2, ek1Var, (byte) 1);
            case 2:
                v20 v20Var2 = new v20((fr5) this.o0, (kr5) this.p0, (v13) this.q0, this.s0, ek1Var);
                v20Var2.n0 = obj;
                return v20Var2;
            case 3:
                return new v20((bq) this.m0, (pu0) this.n0, (t5) this.o0, (Context) this.p0, (wp7) this.q0, (zq5) this.r0, (zq5) obj2, ek1Var, (byte) 3);
            default:
                v20 v20Var3 = new v20((bq) this.p0, (xb8) this.q0, (xb8) obj2, ek1Var);
                v20Var3.r0 = obj;
                return v20Var3;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:241|(1:305)|242|243|309|244|245|296|246|(3:249|301|250)|248|337) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:241|305|242|243|309|244|245|296|246|(3:249|301|250)|248|337) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:162|294|(1:(2:165|(7:167|308|168|169|189|193|194)(2:170|333))(1:171))(4:172|(0)|187|334)|175|(2:178|176)|321|179|(3:181|(3:323|183|326)(1:325)|324)|322|184|311|185|(4:188|189|193|194)|187|334) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:214|(3:290|215|216)|284|227|228|(8:288|230|231|282|232|(4:235|236|301|250)|248|337)(12:241|305|242|243|309|244|245|296|246|(3:249|301|250)|248|337)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:288)|230|231|282|232|(4:235|236|301|250)|248|337) */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x04a3, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x05cf, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05d0, code lost:
    
        r11 = r12;
        r12 = r13;
        r13 = r14;
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0614, code lost:
    
        if (r11.isEmpty() == false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x061e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x061f, code lost:
    
        r11 = r12;
        r12 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0623, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x062a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x062b, code lost:
    
        r15 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0632, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013c, code lost:
    
        if (r0 != r2) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:241:0x05da, B:288:0x0599], limit reached: 321 */
    /* JADX WARN: Path cross not found for [B:288:0x0599, B:241:0x05da], limit reached: 321 */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0599 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r3v16, types: [byte, mr5] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:249:0x060c -> B:301:0x0610). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:265:0x062f -> B:253:0x0618). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Exception {
        Object obj2;
        zc7 zc7Var;
        h13 h13Var;
        ArrayList arrayList;
        Iterator it;
        Object objB;
        zc7 zc7Var2;
        h13 h13Var2;
        ArrayList arrayList2;
        Exception exc;
        String str;
        String str2;
        ek1 ek1Var;
        Iterator it2;
        ArrayList arrayList3;
        Object objH;
        zq5 zq5Var;
        zq5 zq5Var2;
        Object objY;
        Object obj3;
        ir5 ir5Var;
        Object obj4;
        kr5 kr5Var;
        v13 v13Var;
        mr5 mr5Var;
        kr5 kr5Var2;
        ir5 ir5Var2;
        Object objL;
        mr5 mr5Var2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        wq3 wq3Var;
        String str3;
        Object objX0;
        g7 g7Var;
        Object tg7Var;
        bq bqVar;
        xb8 xb8Var;
        xb8 xb8Var2;
        f2a f2aVar;
        xb8 xb8Var3;
        bq bqVar2;
        Object objV;
        bq bqVar3;
        Object objX;
        ?? it3 = "call to 'resume' before 'invoke' with coroutine";
        byte b = 1;
        ek1 ek1Var2 = null;
        strK = null;
        String strK = null;
        ek1Var2 = null;
        ek1Var2 = null;
        switch (this.i0) {
            case 0:
                dj9 dj9Var = dj9.a;
                w20 w20Var = (w20) this.s0;
                File file = w20Var.b;
                File file2 = w20Var.c;
                im1 im1Var = (im1) this.r0;
                jm1 jm1Var = jm1.X;
                byte b2 = this.j0;
                try {
                } catch (Exception e) {
                    e = e;
                    obj2 = ek1Var2;
                    it = it3;
                }
                if (b2 == 0) {
                    x32.R(obj);
                    zc7 zc7Var3 = new zc7();
                    y yVar = new y(zc7Var3, (h13) this.m0, (byte) 28);
                    arrayList = new ArrayList();
                    it3 = w20.f.iterator();
                    h13Var = yVar;
                    zc7Var = zc7Var3;
                    e = null;
                    if (it3.hasNext()) {
                        String str4 = (String) it3.next();
                        arrayList.clear();
                        this.r0 = im1Var;
                        this.k0 = zc7Var;
                        this.l0 = h13Var;
                        this.n0 = arrayList;
                        this.o0 = e;
                        this.p0 = it3;
                        this.q0 = str4;
                        this.j0 = b;
                        List list = w20.f;
                        objB = w20Var.b(str4, this);
                        if (objB != jm1Var) {
                            ArrayList arrayList4 = arrayList;
                            exc = e;
                            str = str4;
                            zc7Var2 = zc7Var;
                            h13Var2 = h13Var;
                            arrayList2 = arrayList4;
                            it = it3;
                            str2 = (String) objB;
                            if (str2 == null) {
                            }
                        }
                        return jm1Var;
                    }
                    arrayList3 = arrayList;
                    if (!arrayList3.isEmpty()) {
                        if (e != null) {
                            throw e;
                        }
                        throw new IOException("empty AutoEQ index");
                    }
                    file.mkdirs();
                    File file3 = new File(file, "index.txt.tmp");
                    kp2.B0(file3, i81.Q0(arrayList3, "\n", null, null, null, 62), cx0.a);
                    if (!file3.renameTo(file2)) {
                        file2.delete();
                        file3.renameTo(file2);
                    }
                    try {
                        kp2.B0(w20Var.d, String.valueOf(zc7Var.X), cx0.a);
                    } catch (Throwable unused) {
                    }
                    return new t20(arrayList3);
                }
                if (b2 == 1) {
                    str = (String) this.q0;
                    Iterator it4 = (Iterator) this.p0;
                    exc = (Exception) this.o0;
                    arrayList2 = (ArrayList) this.n0;
                    h13Var2 = (h13) this.l0;
                    zc7Var2 = (zc7) this.k0;
                    try {
                        x32.R(obj);
                        objB = obj;
                        it = it4;
                    } catch (Exception e2) {
                        e = e2;
                        obj2 = null;
                        arrayList = arrayList2;
                        h13Var = h13Var2;
                        zc7Var = zc7Var2;
                        it = it4;
                        it2 = it;
                        ek1Var = obj2;
                        if (e instanceof CancellationException) {
                        }
                        ek1Var2 = ek1Var;
                        b = 1;
                        it3 = it2;
                        if (it3.hasNext()) {
                        }
                        arrayList3 = arrayList;
                        if (!arrayList3.isEmpty()) {
                        }
                    }
                    str2 = (String) objB;
                    if (str2 == null) {
                        try {
                        } catch (Exception e3) {
                            e = e3;
                            break;
                        }
                        List list2 = w20.f;
                        String str5 = "https://api.github.com/repos/jaakkopasanen/AutoEq/git/trees/" + str2 + "?recursive=1";
                        sh shVar = new sh(arrayList2, (byte) 3);
                        this.r0 = im1Var;
                        this.k0 = zc7Var2;
                        this.l0 = h13Var2;
                        this.n0 = arrayList2;
                        this.o0 = exc;
                        this.p0 = it;
                        this.q0 = null;
                        this.j0 = (byte) 2;
                        w20Var.c(str5, h13Var2, shVar, this);
                        if (dj9Var != jm1Var) {
                            e = exc;
                            arrayList = arrayList2;
                            h13Var = h13Var2;
                            zc7Var = zc7Var2;
                            obj2 = null;
                            it2 = it;
                            ek1Var = obj2;
                        }
                        return jm1Var;
                    }
                    try {
                    } catch (Exception e4) {
                        e = e4;
                        obj2 = null;
                        break;
                    }
                    List list3 = w20.f;
                    String str6 = "https://api.github.com/repos/jaakkopasanen/AutoEq/git/trees/" + str + "?recursive=1";
                    sh shVar2 = new sh(arrayList2, (byte) 4);
                    this.r0 = im1Var;
                    this.k0 = zc7Var2;
                    this.l0 = h13Var2;
                    this.n0 = arrayList2;
                    this.o0 = exc;
                    this.p0 = it;
                    obj2 = null;
                    this.q0 = null;
                    this.j0 = (byte) 3;
                    w20Var.c(str6, h13Var2, shVar2, this);
                    if (dj9Var != jm1Var) {
                        e = exc;
                        arrayList = arrayList2;
                        h13Var = h13Var2;
                        zc7Var = zc7Var2;
                        it2 = it;
                        ek1Var = obj2;
                    }
                    return jm1Var;
                }
                if (b2 == 2) {
                    it = (Iterator) this.p0;
                    e = (Exception) this.o0;
                    arrayList = (ArrayList) this.n0;
                    h13Var = (h13) this.l0;
                    zc7Var = (zc7) this.k0;
                    x32.R(obj);
                    obj2 = null;
                } else {
                    if (b2 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) this.p0;
                    e = (Exception) this.o0;
                    arrayList = (ArrayList) this.n0;
                    h13Var = (h13) this.l0;
                    zc7Var = (zc7) this.k0;
                    x32.R(obj);
                    obj2 = null;
                }
                try {
                } catch (Exception e5) {
                    e = e5;
                    it2 = it;
                    ek1Var = obj2;
                    if (e instanceof CancellationException) {
                    }
                    ek1Var2 = ek1Var;
                    b = 1;
                    it3 = it2;
                    if (it3.hasNext()) {
                    }
                    arrayList3 = arrayList;
                    if (!arrayList3.isEmpty()) {
                    }
                }
                it2 = it;
                ek1Var = obj2;
                break;
                break;
            case 1:
                k35 k35Var = (k35) this.m0;
                jm1 jm1Var2 = jm1.X;
                byte b3 = this.j0;
                try {
                    if (b3 == 0) {
                        x32.R(obj);
                        fc5 fc5Var = (fc5) this.n0;
                        this.j0 = (byte) 1;
                        objH = k35Var.h(fc5Var, this);
                        if (objH != jm1Var2) {
                        }
                        return jm1Var2;
                    }
                    if (b3 != 1) {
                        if (b3 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zq5 zq5Var3 = (zq5) this.l0;
                        zq5Var2 = (zq5) this.k0;
                        try {
                            x32.R(obj);
                            zq5Var = zq5Var3;
                            objY = obj;
                            obj3 = (List) objY;
                        } catch (Exception unused2) {
                            obj3 = ge2.X;
                            zq5Var = zq5Var2;
                            zq5Var.setValue(obj3);
                            ((zq5) this.s0).setValue(Boolean.FALSE);
                            return dj9.a;
                        }
                        zq5Var.setValue(obj3);
                        ((zq5) this.s0).setValue(Boolean.FALSE);
                        return dj9.a;
                    }
                    x32.R(obj);
                    objH = obj;
                    yc8 yc8Var = (yc8) objH;
                    String string = rp8.D0((String) ((zq5) this.p0).getValue()).toString();
                    List listS0 = rp8.s0((String) ((zq5) this.q0).getValue(), new String[]{", "}, 6);
                    ArrayList arrayList5 = new ArrayList(j81.r0(listS0, 10));
                    Iterator it5 = listS0.iterator();
                    while (it5.hasNext()) {
                        um2.u((String) it5.next(), arrayList5);
                    }
                    ArrayList arrayList6 = new ArrayList();
                    int size = arrayList5.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList5.get(i);
                        i++;
                        if (((String) obj5).length() > 0) {
                            arrayList6.add(obj5);
                        }
                    }
                    String str7 = yc8Var.c;
                    Integer num = yc8Var.d;
                    String str8 = yc8Var.e;
                    boolean z = yc8Var.f;
                    string.getClass();
                    yc8 yc8Var2 = new yc8(string, arrayList6, str7, num, str8, z);
                    zq5Var = (zq5) this.r0;
                    lu1 lu1Var = k35Var.b;
                    du6 du6Var = p25.a;
                    fq2 fq2VarA = p25.a(((bq) this.o0).e);
                    this.k0 = zq5Var;
                    this.l0 = zq5Var;
                    this.j0 = (byte) 2;
                    objY = lu1Var.y(yc8Var2, fq2VarA, this);
                    if (objY != jm1Var2) {
                        zq5Var2 = zq5Var;
                        obj3 = (List) objY;
                        zq5Var.setValue(obj3);
                        ((zq5) this.s0).setValue(Boolean.FALSE);
                        return dj9.a;
                    }
                    return jm1Var2;
                } catch (CancellationException e6) {
                    throw e6;
                }
            case 2:
                kr5 kr5Var3 = (kr5) this.p0;
                jm1 jm1Var3 = jm1.X;
                ?? r3 = this.j0;
                try {
                    try {
                        if (r3 == 0) {
                            x32.R(obj);
                            im1 im1Var2 = (im1) this.n0;
                            fr5 fr5Var = (fr5) this.o0;
                            xl1 xl1VarK0 = im1Var2.H().k0(u02.t0);
                            xl1VarK0.getClass();
                            ir5Var = new ir5(fr5Var, (t14) xl1VarK0);
                            kr5Var3.a(ir5Var);
                            or5 or5Var = kr5Var3.b;
                            v13 v13Var2 = (v13) this.q0;
                            obj4 = this.s0;
                            this.n0 = ir5Var;
                            this.k0 = or5Var;
                            this.r0 = v13Var2;
                            this.l0 = obj4;
                            this.m0 = kr5Var3;
                            this.j0 = (byte) 1;
                            if (or5Var.d(this) != jm1Var3) {
                                kr5Var = kr5Var3;
                                v13Var = v13Var2;
                                mr5Var = or5Var;
                            }
                            return jm1Var3;
                        }
                        if (r3 != 1) {
                            if (r3 != 2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kr5Var2 = (kr5) this.r0;
                            mr5Var2 = (mr5) this.k0;
                            ir5Var2 = (ir5) this.n0;
                            try {
                                x32.R(obj);
                                objL = obj;
                                atomicReference2 = kr5Var2.a;
                                while (!atomicReference2.compareAndSet(ir5Var2, null) && atomicReference2.get() == ir5Var2) {
                                }
                                mr5Var2.j(null);
                                return objL;
                            } catch (Throwable th) {
                                th = th;
                                atomicReference = kr5Var2.a;
                                while (!atomicReference.compareAndSet(ir5Var2, null)) {
                                }
                                throw th;
                            }
                        }
                        kr5 kr5Var4 = (kr5) this.m0;
                        Object obj6 = this.l0;
                        v13 v13Var3 = (v13) this.r0;
                        mr5Var = (mr5) this.k0;
                        ir5 ir5Var3 = (ir5) this.n0;
                        x32.R(obj);
                        kr5Var = kr5Var4;
                        v13Var = v13Var3;
                        ir5Var = ir5Var3;
                        obj4 = obj6;
                        this.n0 = ir5Var;
                        this.k0 = mr5Var;
                        this.r0 = kr5Var;
                        this.l0 = null;
                        this.m0 = null;
                        this.j0 = (byte) 2;
                        objL = v13Var.l(obj4, this);
                        if (objL != jm1Var3) {
                            kr5Var2 = kr5Var;
                            ir5Var2 = ir5Var;
                            mr5Var2 = mr5Var;
                            atomicReference2 = kr5Var2.a;
                            while (!atomicReference2.compareAndSet(ir5Var2, null)) {
                            }
                            mr5Var2.j(null);
                            return objL;
                        }
                        return jm1Var3;
                    } catch (Throwable th2) {
                        th = th2;
                        kr5Var2 = kr5Var;
                        ir5Var2 = ir5Var;
                        atomicReference = kr5Var2.a;
                        while (!atomicReference.compareAndSet(ir5Var2, null) && atomicReference.get() == ir5Var2) {
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    r3.j(null);
                    throw th3;
                }
            case 3:
                jm1 jm1Var4 = jm1.X;
                byte b4 = this.j0;
                try {
                } catch (Exception e7) {
                    j5a j5aVar = (j5a) k5a.b.getValue();
                    bq bqVar4 = (bq) this.m0;
                    ((wq3) bqVar4.f.X).d = j5aVar != null ? j5aVar.a : null;
                    ((wq3) bqVar4.f.X).g = j5aVar != null ? j5aVar.d : 0;
                    ((wq3) bqVar4.f.X).h = j5aVar != null ? j5aVar.c : null;
                    zq5 zq5Var4 = (zq5) this.s0;
                    String message = e7.getMessage();
                    if (message == null) {
                        strK = x32.K((Context) this.p0, e7);
                        zq5Var4.setValue(new h48(strK));
                    } else {
                        if (!rp8.e0(message) && !(e7 instanceof IOException)) {
                            strK = message;
                        }
                        if (strK == null) {
                        }
                        zq5Var4.setValue(new h48(strK));
                    }
                }
                if (b4 == 0) {
                    x32.R(obj);
                    wq3Var = (wq3) ((bq) this.m0).f.X;
                    wq3Var.d = ((pu0) this.n0).a;
                    wq3Var.g = ((pu0) this.n0).d;
                    t5 t5Var = (t5) this.o0;
                    if (t5Var == null || (str3 = t5Var.h) == null) {
                        str3 = ((pu0) this.n0).c;
                    }
                    wq3Var.h = str3;
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    i6 i6Var = new i6((bq) this.m0, ek1Var2, (byte) 29);
                    this.k0 = wq3Var;
                    this.j0 = (byte) 1;
                    objX0 = rr5.x0(mw1Var, i6Var, this);
                    if (objX0 == jm1Var4) {
                    }
                    return jm1Var4;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    g7Var = (g7) this.l0;
                    x32.R(obj);
                    g8 g8Var = g8.a;
                    g8.a((bq) this.m0, true);
                    bq bqVar5 = (bq) this.m0;
                    rr5.Y(bqVar5.b, null, null, new i6(bqVar5, ek1Var2, (byte) 28), 3);
                    Context context = (Context) this.p0;
                    String string2 = context.getString(R.string.account_signed_in_as, g7Var.a);
                    string2.getClass();
                    x32.Q(context, string2);
                    ((wp7) this.q0).f.a();
                    return dj9.a;
                }
                wq3Var = (wq3) this.k0;
                x32.R(obj);
                objX0 = obj;
                g7 g7Var2 = (g7) objX0;
                if (g7Var2 == null) {
                    String string3 = ((Context) this.p0).getString(R.string.account_no_account);
                    string3.getClass();
                    throw new IllegalStateException(string3.toString());
                }
                p34 p34Var = k5a.a;
                Context context2 = (Context) this.p0;
                bq bqVar6 = (bq) this.m0;
                pu0 pu0Var = (pu0) this.n0;
                String str9 = pu0Var.a;
                String str10 = pu0Var.b;
                String str11 = wq3Var.h;
                int i2 = ((pu0) this.n0).d;
                String str12 = g7Var2.a;
                String str13 = g7Var2.b;
                String str14 = g7Var2.c;
                ArrayList arrayList7 = g7Var2.d;
                p34 p34Var2 = xk1.a;
                e99 e99VarJ0 = o42.j0(120, arrayList7);
                k5a.d(context2, bqVar6, new j5a(i2, str9, str10, str11, str12, str13, str14, e99VarJ0 != null ? o42.q0(e99VarJ0, 240) : null));
                WebView webView = (WebView) ((zq5) this.r0).getValue();
                if (webView != null) {
                    webView.clearHistory();
                    webView.clearCache(true);
                    webView.clearFormData();
                }
                aj0 aj0Var = ((bq) this.m0).e;
                du6 du6Var2 = l7.d;
                Boolean bool = Boolean.TRUE;
                this.k0 = null;
                this.l0 = g7Var2;
                this.j0 = (byte) 2;
                if (aj0Var.q1(du6Var2, bool, this) != jm1Var4) {
                    g7Var = g7Var2;
                    g8 g8Var2 = g8.a;
                    g8.a((bq) this.m0, true);
                    bq bqVar52 = (bq) this.m0;
                    rr5.Y(bqVar52.b, null, null, new i6(bqVar52, ek1Var2, (byte) 28), 3);
                    Context context3 = (Context) this.p0;
                    String string22 = context3.getString(R.string.account_signed_in_as, g7Var.a);
                    string22.getClass();
                    x32.Q(context3, string22);
                    ((wp7) this.q0).f.a();
                    return dj9.a;
                }
                return jm1Var4;
            default:
                Object obj7 = dj9.a;
                Object obj8 = jm1.X;
                byte b5 = this.j0;
                try {
                } catch (Throwable th4) {
                    tg7Var = new tg7(th4);
                }
                if (b5 == 0) {
                    x32.R(obj);
                    bqVar = (bq) this.p0;
                    xb8 xb8Var4 = (xb8) this.q0;
                    xb8Var = (xb8) this.s0;
                    f2a f2aVarG = bqVar.a().G();
                    String str15 = xb8Var4.a;
                    String str16 = xb8Var.a;
                    this.r0 = null;
                    this.k0 = bqVar;
                    this.l0 = xb8Var4;
                    this.m0 = xb8Var;
                    this.n0 = null;
                    this.o0 = f2aVarG;
                    this.j0 = (byte) 1;
                    Object objV2 = sd0.V(this, new gd3(str16, str15, (byte) 5), f2aVarG.a, false, true);
                    if (objV2 != obj8) {
                        objV2 = obj7;
                    }
                    if (objV2 == obj8) {
                        return obj8;
                    }
                    xb8Var2 = xb8Var4;
                    f2aVar = f2aVarG;
                } else if (b5 == 1) {
                    f2aVar = (f2a) this.o0;
                    xb8Var = (xb8) this.m0;
                    xb8Var2 = (xb8) this.l0;
                    bqVar = (bq) this.k0;
                    x32.R(obj);
                } else if (b5 == 2) {
                    f2aVar = (f2a) this.n0;
                    xb8Var3 = (xb8) this.l0;
                    bqVar2 = (bq) this.k0;
                    x32.R(obj);
                    String str17 = xb8Var3.a;
                    this.r0 = null;
                    this.k0 = bqVar2;
                    this.l0 = null;
                    this.m0 = null;
                    this.n0 = null;
                    this.j0 = (byte) 3;
                    objV = sd0.V(this, new ub8(str17, (byte) 21), f2aVar.a, false, true);
                    if (objV == obj8) {
                        obj7 = objV;
                    }
                    if (obj7 != obj8) {
                        return obj8;
                    }
                    bqVar3 = bqVar2;
                    s57 s57Var = s57.E0;
                    this.r0 = null;
                    this.k0 = null;
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = (byte) 4;
                    objX = s57Var.x(bqVar3, true, this);
                } else if (b5 == 3) {
                    bqVar3 = (bq) this.k0;
                    x32.R(obj);
                    s57 s57Var2 = s57.E0;
                    this.r0 = null;
                    this.k0 = null;
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = (byte) 4;
                    objX = s57Var2.x(bqVar3, true, this);
                    break;
                } else {
                    if (b5 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX = ((ug7) obj).X;
                    tg7Var = new ug7(objX);
                    return new ug7(tg7Var);
                }
                String str18 = xb8Var.a;
                long j = xb8Var2.n;
                int i3 = xb8Var2.m;
                Long l = xb8Var2.o;
                long jLongValue = l != null ? l.longValue() : 0L;
                this.r0 = null;
                this.k0 = bqVar;
                this.l0 = xb8Var2;
                this.m0 = null;
                this.n0 = f2aVar;
                this.o0 = null;
                this.j0 = (byte) 2;
                Object objV3 = sd0.V(this, new v5(j, i3, jLongValue, str18, (byte) 2), f2aVar.a, false, true);
                if (objV3 != obj8) {
                    objV3 = obj7;
                }
                if (objV3 == obj8) {
                    return obj8;
                }
                xb8Var3 = xb8Var2;
                bqVar2 = bqVar;
                String str172 = xb8Var3.a;
                this.r0 = null;
                this.k0 = bqVar2;
                this.l0 = null;
                this.m0 = null;
                this.n0 = null;
                this.j0 = (byte) 3;
                objV = sd0.V(this, new ub8(str172, (byte) 21), f2aVar.a, false, true);
                if (objV == obj8) {
                }
                if (obj7 != obj8) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(w20 w20Var, h13 h13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.s0 = w20Var;
        this.m0 = h13Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(fr5 fr5Var, kr5 kr5Var, v13 v13Var, Object obj, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.o0 = fr5Var;
        this.p0 = kr5Var;
        this.q0 = v13Var;
        this.s0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(bq bqVar, xb8 xb8Var, xb8 xb8Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 4;
        this.p0 = bqVar;
        this.q0 = xb8Var;
        this.s0 = xb8Var2;
    }
}
