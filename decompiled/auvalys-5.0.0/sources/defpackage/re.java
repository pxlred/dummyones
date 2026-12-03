package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.textclassifier.TextClassifier;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.core.db.AuvalysDatabase_Impl;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class re extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ Object k0;
    public Object l0;
    public Object m0;
    public Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(rm1 rm1Var, um umVar, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 13;
        this.l0 = rm1Var;
        this.k0 = umVar;
        this.m0 = zq5Var;
        this.n0 = zq5Var2;
    }

    private final Object A(Object obj) throws Throwable {
        ry7 ry7Var;
        Throwable th;
        ry7 ry7Var2;
        v13 v13Var;
        AtomicReference atomicReference = (AtomicReference) this.l0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
            try {
                if (b == 0) {
                    x32.R(obj);
                    im1 im1Var = (im1) this.m0;
                    ry7Var = new ry7(y12.Z(im1Var.H()), ((h13) this.n0).b(im1Var));
                    ry7 ry7Var3 = (ry7) atomicReference.getAndSet(ry7Var);
                    if (ry7Var3 != null) {
                        t14 t14Var = ry7Var3.a;
                        this.m0 = ry7Var;
                        this.j0 = (byte) 1;
                        if (y12.L(t14Var, this) != jm1Var) {
                        }
                        return jm1Var;
                    }
                } else {
                    if (b != 1) {
                        if (b != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ry7Var2 = (ry7) this.m0;
                        try {
                            x32.R(obj);
                            while (!atomicReference.compareAndSet(ry7Var2, null) && atomicReference.get() == ry7Var2) {
                            }
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            while (!atomicReference.compareAndSet(ry7Var2, null) && atomicReference.get() == ry7Var2) {
                            }
                            throw th;
                        }
                    }
                    ry7Var = (ry7) this.m0;
                    x32.R(obj);
                }
                Object obj2 = ry7Var.b;
                this.m0 = ry7Var;
                this.j0 = (byte) 2;
                obj = v13Var.l(obj2, this);
                if (obj != jm1Var) {
                    ry7Var2 = ry7Var;
                    while (!atomicReference.compareAndSet(ry7Var2, null)) {
                    }
                    return obj;
                }
                return jm1Var;
            } catch (Throwable th3) {
                th = th3;
                ry7Var2 = ry7Var;
                while (!atomicReference.compareAndSet(ry7Var2, null)) {
                }
                throw th;
            }
            v13Var = (v13) this.k0;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ae, code lost:
    
        if (defpackage.rr5.x0((defpackage.zl1) r5, r6, r24) != r3) goto L67;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object B(Object obj) throws Throwable {
        ks2 ks2Var;
        long j;
        boolean z;
        Object objQ;
        int[] iArr = (int[]) this.l0;
        ao aoVar = (ao) this.n0;
        jm1 jm1Var = jm1.X;
        byte b = this.j0;
        ek1 ek1Var = null;
        if (b == 0) {
            x32.R(obj);
            ks2Var = (ks2) this.m0;
            px5 px5Var = (px5) aoVar.h;
            ReentrantLock reentrantLock = px5Var.a;
            reentrantLock.lock();
            try {
                boolean z2 = false;
                for (int i : iArr) {
                    long[] jArr = px5Var.b;
                    long j2 = jArr[i];
                    jArr[i] = j2 + 1;
                    if (j2 == 0) {
                        px5Var.d = true;
                        z2 = true;
                    }
                }
                j = 1;
                if (!z2 && !px5Var.d) {
                    if (!px5Var.f) {
                        z = false;
                    }
                    reentrantLock.unlock();
                    if (z) {
                    }
                    ad7 ad7Var = new ad7();
                    ys1 ys1Var = (ys1) aoVar.i;
                    aw0 aw0Var = new aw0(ad7Var, ks2Var, (String[]) this.k0, iArr);
                    this.m0 = null;
                    this.j0 = (byte) 3;
                    ys1Var.a(aw0Var, this);
                    return jm1Var;
                }
                z = true;
                reentrantLock.unlock();
                if (z) {
                    AuvalysDatabase_Impl auvalysDatabase_Impl = (AuvalysDatabase_Impl) aoVar.b;
                    this.m0 = ks2Var;
                    this.j0 = (byte) 1;
                    objQ = sd0.Q(auvalysDatabase_Impl, false, this);
                    if (objQ != jm1Var) {
                        c07 c07Var = new c07((Object) aoVar, ek1Var, (byte) 12);
                        this.m0 = ks2Var;
                        this.j0 = (byte) 2;
                    }
                    return jm1Var;
                }
                ad7 ad7Var2 = new ad7();
                ys1 ys1Var2 = (ys1) aoVar.i;
                aw0 aw0Var2 = new aw0(ad7Var2, ks2Var, (String[]) this.k0, iArr);
                this.m0 = null;
                this.j0 = (byte) 3;
                ys1Var2.a(aw0Var2, this);
                return jm1Var;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (b == 1) {
            ks2Var = (ks2) this.m0;
            x32.R(obj);
            objQ = obj;
            j = 1;
            c07 c07Var2 = new c07((Object) aoVar, ek1Var, (byte) 12);
            this.m0 = ks2Var;
            this.j0 = (byte) 2;
        } else if (b == 2) {
            ks2Var = (ks2) this.m0;
            x32.R(obj);
            j = 1;
            try {
                ad7 ad7Var22 = new ad7();
                ys1 ys1Var22 = (ys1) aoVar.i;
                aw0 aw0Var22 = new aw0(ad7Var22, ks2Var, (String[]) this.k0, iArr);
                this.m0 = null;
                this.j0 = (byte) 3;
                ys1Var22.a(aw0Var22, this);
                return jm1Var;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (b != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                x32.R(obj);
                throw new id1();
            } catch (Throwable th3) {
                th = th3;
                j = 1;
            }
        }
        px5 px5Var2 = (px5) aoVar.h;
        iArr.getClass();
        ReentrantLock reentrantLock2 = px5Var2.a;
        reentrantLock2.lock();
        try {
            boolean z3 = false;
            for (int i2 : iArr) {
                long[] jArr2 = px5Var2.b;
                long j3 = jArr2[i2];
                jArr2[i2] = j3 - j;
                if (j3 == j) {
                    px5Var2.d = true;
                    z3 = true;
                }
            }
            if (!z3 && !px5Var2.d) {
                boolean z4 = px5Var2.f;
            }
            reentrantLock2.unlock();
            throw th;
        } catch (Throwable th4) {
            reentrantLock2.unlock();
            throw th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (((defpackage.pz1) r7).h0(r6) == r3) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object E(Object obj) {
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            am9 am9Var = (am9) this.m0;
            tl9 tl9Var = (tl9) this.n0;
            Map map = (Map) this.l0;
            vg1 vg1Var = (vg1) this.k0;
            this.j0 = (byte) 1;
            ed1 ed1Var = am9.l;
            obj = am9Var.l(tl9Var, map, vg1Var, this);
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
        x32.R(obj);
        this.j0 = (byte) 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (defpackage.um.b(r6, r7, r8, null, null, r13, 12) != r5) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object F(Object obj) {
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            Float f = (Float) this.n0;
            if (f != null) {
                um umVar = (um) this.l0;
                this.j0 = (byte) 1;
                if (umVar.g(this, f) != jm1Var) {
                }
                return jm1Var;
            }
        } else if (b == 1) {
            x32.R(obj);
        } else {
            if (b != 2) {
                if (b == 3) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            um umVar2 = (um) this.l0;
            ((th6) this.k0).getClass();
            Float f2 = new Float(((kx8) yf6.l.X.getValue()).a);
            zg9 zg9VarH0 = rw.h0(200, 0, im5.a, 2);
            this.j0 = (byte) 3;
        }
        ((zq5) this.m0).setValue(null);
        this.j0 = (byte) 2;
        if (s38.z0(280L, this) != jm1Var) {
            um umVar22 = (um) this.l0;
            ((th6) this.k0).getClass();
            Float f22 = new Float(((kx8) yf6.l.X.getValue()).a);
            zg9 zg9VarH02 = rw.h0(200, 0, im5.a, 2);
            this.j0 = (byte) 3;
        }
        return jm1Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|(1:109)|(1:(1:(1:(16:7|107|8|9|113|72|73|80|(1:82)(1:83)|84|86|(4:88|(2:91|89)|118|92)(3:93|(1:95)(2:96|(1:98))|99)|100|61|102|103)(2:12|13))(8:14|15|51|(4:54|(2:56|120)(1:121)|57|52)|119|58|59|(8:48|(2:50|70)|51|(1:52)|119|58|59|(4:60|61|102|103)(0))(0)))(2:24|25))(3:26|27|(2:29|70))|30|31|110|32|33|(5:35|117|36|(2:38|123)(1:124)|39)|122|42|(1:44)(1:45)|46|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        r18 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013a, code lost:
    
        if (r5.equals("SE") != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013c, code lost:
    
        r0 = r7.a().A();
        r20.l0 = null;
        r20.m0 = r4;
        r20.n0 = null;
        r20.j0 = 3;
        r0 = defpackage.sd0.V(r20, new defpackage.tb8(10), r0.a, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015d, code lost:
    
        if (r0 != r10) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0160, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0167, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0169, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017d, code lost:
    
        r11 = r18;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd A[Catch: all -> 0x0061, CancellationException -> 0x006c, Exception -> 0x00c2, TryCatch #3 {CancellationException -> 0x006c, blocks: (B:15:0x0055, B:51:0x00f1, B:52:0x0104, B:54:0x010a, B:56:0x0119, B:58:0x011e, B:48:0x00dd, B:24:0x006f, B:30:0x0086, B:32:0x009c, B:36:0x00a7, B:38:0x00ba, B:42:0x00c4, B:46:0x00d3, B:27:0x0078), top: B:109:0x0024, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010a A[Catch: all -> 0x0061, CancellationException -> 0x006c, Exception -> 0x00c2, TryCatch #3 {CancellationException -> 0x006c, blocks: (B:15:0x0055, B:51:0x00f1, B:52:0x0104, B:54:0x010a, B:56:0x0119, B:58:0x011e, B:48:0x00dd, B:24:0x006f, B:30:0x0086, B:32:0x009c, B:36:0x00a7, B:38:0x00ba, B:42:0x00c4, B:46:0x00d3, B:27:0x0078), top: B:109:0x0024, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0136 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #1 {all -> 0x0061, blocks: (B:80:0x0172, B:84:0x017a, B:86:0x017f, B:88:0x0185, B:89:0x0197, B:91:0x019d, B:92:0x01ab, B:100:0x01d2, B:93:0x01af, B:95:0x01b5, B:99:0x01cd, B:96:0x01bf, B:98:0x01c5, B:79:0x016b, B:15:0x0055, B:51:0x00f1, B:52:0x0104, B:54:0x010a, B:56:0x0119, B:58:0x011e, B:48:0x00dd, B:64:0x012e, B:66:0x0136, B:104:0x01dc, B:24:0x006f, B:30:0x0086, B:32:0x009c, B:36:0x00a7, B:38:0x00ba, B:42:0x00c4, B:46:0x00d3, B:27:0x0078), top: B:109:0x0024, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0185 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:80:0x0172, B:84:0x017a, B:86:0x017f, B:88:0x0185, B:89:0x0197, B:91:0x019d, B:92:0x01ab, B:100:0x01d2, B:93:0x01af, B:95:0x01b5, B:99:0x01cd, B:96:0x01bf, B:98:0x01c5, B:79:0x016b, B:15:0x0055, B:51:0x00f1, B:52:0x0104, B:54:0x010a, B:56:0x0119, B:58:0x011e, B:48:0x00dd, B:64:0x012e, B:66:0x0136, B:104:0x01dc, B:24:0x006f, B:30:0x0086, B:32:0x009c, B:36:0x00a7, B:38:0x00ba, B:42:0x00c4, B:46:0x00d3, B:27:0x0078), top: B:109:0x0024, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01af A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:80:0x0172, B:84:0x017a, B:86:0x017f, B:88:0x0185, B:89:0x0197, B:91:0x019d, B:92:0x01ab, B:100:0x01d2, B:93:0x01af, B:95:0x01b5, B:99:0x01cd, B:96:0x01bf, B:98:0x01c5, B:79:0x016b, B:15:0x0055, B:51:0x00f1, B:52:0x0104, B:54:0x010a, B:56:0x0119, B:58:0x011e, B:48:0x00dd, B:64:0x012e, B:66:0x0136, B:104:0x01dc, B:24:0x006f, B:30:0x0086, B:32:0x009c, B:36:0x00a7, B:38:0x00ba, B:42:0x00c4, B:46:0x00d3, B:27:0x0078), top: B:109:0x0024, inners: #3 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00ee -> B:51:0x00f1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        e86 e86Var;
        ge2 ge2Var;
        Exception exc;
        Object objV;
        ge2 ge2Var2;
        Object tg7Var;
        Boolean bool;
        String message;
        Object objW0;
        String str;
        HashSet hashSet;
        j06 j06Var = (j06) this.k0;
        e86 e86Var2 = j06Var.f;
        e86 e86Var3 = j06Var.d;
        String str2 = j06Var.c;
        e86 e86Var4 = j06Var.g;
        bq bqVar = j06Var.b;
        r98 r98Var = j06Var.h;
        im1 im1Var = (im1) this.l0;
        byte b = this.j0;
        ge2 ge2Var3 = ge2.X;
        Object obj2 = null;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                } catch (Throwable th) {
                    e86Var4.setValue(Boolean.FALSE);
                    throw th;
                }
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Exception e2) {
            e = e2;
            e86Var = e86Var3;
        }
        if (b == 0) {
            x32.R(obj);
            aj0 aj0Var = bqVar.f;
            this.l0 = im1Var;
            this.j0 = (byte) 1;
            objW0 = aj0Var.W0(str2, this);
            if (objW0 == jm1Var) {
                return jm1Var;
            }
        } else if (b == 1) {
            x32.R(obj);
            objW0 = obj;
        } else {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Exception exc2 = (Exception) this.m0;
                try {
                    x32.R(obj);
                    objV = obj;
                    ge2Var = ge2Var3;
                } catch (Throwable th2) {
                    th = th2;
                    ge2Var = ge2Var3;
                    tg7Var = new tg7(th);
                    exc = exc2;
                    ge2Var2 = (List) (tg7Var instanceof tg7 ? ge2Var : tg7Var);
                    if (ge2Var2.isEmpty()) {
                    }
                    bool = Boolean.FALSE;
                    e86Var2.setValue(bool);
                    e86Var4.setValue(bool);
                    return dj9.a;
                }
                try {
                    tg7Var = (List) objV;
                } catch (Throwable th3) {
                    th = th3;
                    tg7Var = new tg7(th);
                    exc = exc2;
                    ge2Var2 = (List) (tg7Var instanceof tg7 ? ge2Var : tg7Var);
                    if (ge2Var2.isEmpty()) {
                    }
                    bool = Boolean.FALSE;
                    e86Var2.setValue(bool);
                    e86Var4.setValue(bool);
                    return dj9.a;
                }
                exc = exc2;
                ge2Var2 = (List) (tg7Var instanceof tg7 ? ge2Var : tg7Var);
                if (ge2Var2.isEmpty()) {
                    r98Var.clear();
                    ArrayList arrayList = new ArrayList(j81.r0(ge2Var2, 10));
                    Iterator<E> it = ge2Var2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(n72.d0((xb8) it.next()));
                    }
                    n81.v0(r98Var, arrayList);
                } else {
                    if (str2.equals("SE")) {
                        message = bqVar.a.getString(R.string.playlists_no_saved_episodes);
                    } else {
                        message = exc.getMessage();
                        if (message == null) {
                            message = exc.getClass().getSimpleName();
                        }
                    }
                    j06Var.e.setValue(message);
                }
                bool = Boolean.FALSE;
                e86Var2.setValue(bool);
                e86Var4.setValue(bool);
                return dj9.a;
            }
            hashSet = (HashSet) this.n0;
            x32.R(obj);
            e86Var = e86Var3;
            ge2Var = ge2Var3;
            Object objY0 = obj;
            g76 g76Var = (g76) objY0;
            List list = (List) g76Var.X;
            str = (String) g76Var.Y;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                if (hashSet.add(((oc9) obj3).a)) {
                    arrayList2.add(obj3);
                }
            }
            n81.v0(r98Var, arrayList2);
            obj2 = null;
            if (str != null) {
                aj0 aj0Var2 = bqVar.f;
                this.l0 = im1Var;
                this.m0 = obj2;
                this.n0 = hashSet;
                this.j0 = (byte) 2;
                objY0 = aj0Var2.Y0(str, this);
                if (objY0 == jm1Var) {
                    return jm1Var;
                }
                g76 g76Var2 = (g76) objY0;
                List list2 = (List) g76Var2.X;
                str = (String) g76Var2.Y;
                ArrayList arrayList22 = new ArrayList();
                while (r11.hasNext()) {
                }
                n81.v0(r98Var, arrayList22);
                obj2 = null;
                if (str != null) {
                    bool = Boolean.FALSE;
                    e86Var4.setValue(bool);
                    return dj9.a;
                }
            }
        }
        pk6 pk6Var = (pk6) objW0;
        e86Var3.setValue(pk6Var);
        r98Var.clear();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = pk6Var.d;
        ArrayList arrayList4 = new ArrayList();
        e86Var = e86Var3;
        int size = arrayList3.size();
        ge2Var = ge2Var3;
        int i = 0;
        while (i < size) {
            int i2 = size;
            try {
                Object obj4 = arrayList3.get(i);
                int i3 = i + 1;
                if (hashSet2.add(((oc9) obj4).a)) {
                    arrayList4.add(obj4);
                }
                size = i2;
                i = i3;
            } catch (Exception e3) {
                e = e3;
                exc = e;
                if (((pk6) e86Var.getValue()) == null) {
                }
                bool = Boolean.FALSE;
                e86Var2.setValue(bool);
                e86Var4.setValue(bool);
                return dj9.a;
            }
        }
        n81.v0(r98Var, arrayList4);
        e86Var2.setValue(Boolean.FALSE);
        str = pk6Var.e;
        e86Var4.setValue(Boolean.valueOf(str != null));
        hashSet = hashSet2;
        if (str != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r9 == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object t(Object obj) {
        Object tg7Var;
        fw6 fw6Var = (fw6) this.n0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (b == 0) {
            x32.R(obj);
            this.n0 = fw6Var;
            this.j0 = (byte) 1;
            if (s38.z0(2200L, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fw6Var = (fw6) this.m0;
            x32.R(obj);
            tg7Var = new ti((Bitmap) obj);
            fw6Var.setValue(tg7Var instanceof tg7 ? null : tg7Var);
            return dj9.a;
        }
        x32.R(obj);
        Context context = (Context) this.k0;
        ta7 ta7Var = (ta7) this.l0;
        w97 w97Var = w97.a;
        this.n0 = null;
        this.m0 = fw6Var;
        this.j0 = (byte) 2;
        obj = w97Var.c(context, ta7Var, 0.5f, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0085, code lost:
    
        if (r1 == r12) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object v(Object obj) {
        Object objB;
        vf vfVar;
        Object objV;
        String str = (String) this.l0;
        byte b = this.j0;
        int i = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            rh7 rh7Var = (rh7) this.n0;
            String str2 = (String) this.l0;
            ml0 ml0Var = (ml0) this.k0;
            this.j0 = (byte) 1;
            objB = rh7Var.b(str2, ml0Var, new mc7((byte) 4), new ed1(), this);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vfVar = (vf) this.m0;
            x32.R(obj);
            objV = obj;
            qq0 qq0Var = (qq0) objV;
            if (qq0Var instanceof vq0) {
                Log.i("CXCP", vo0.b(str).concat(" opened successfully."));
                return new t70(((vq0) qq0Var).a, vfVar);
            }
            Log.e("CXCP", "Failed to open " + vo0.b(str) + "!");
            return new t70(null, null);
        }
        x32.R(obj);
        objB = obj;
        vfVar = ((w06) objB).a;
        if (vfVar == null) {
            Log.e("CXCP", "Failed to open " + vo0.b(str) + "!");
            return new t70(null, null);
        }
        sj8 sj8Var = vfVar.v;
        i9 i9Var = new i9(i, ek1Var, (byte) 9);
        this.m0 = vfVar;
        this.j0 = (byte) 2;
        objV = y12.V(sj8Var, i9Var, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x007d, code lost:
    
        if (r1.l(r10, r11) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0080, code lost:
    
        r11 = r8;
        r1 = r9;
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0094, code lost:
    
        if (r12.U(r1, r10, r11) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0096, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object w(Object obj) throws IOException {
        File file;
        File file2;
        File file3;
        jm1 jm1Var = jm1.X;
        byte b = this.j0;
        if (b == 0) {
            x32.R(obj);
            s57 s57Var = s57.p0;
            Context context = ((bq) this.k0).a;
            context.getClass();
            File file4 = new File(context.getFilesDir(), "sync-backups");
            file4.mkdirs();
            String strN = u06.n("before-sync-", new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date()), ".zip");
            File file5 = new File(file4, strN);
            File file6 = new File(file4, strN.concat(".part"));
            file6.delete();
            u52 u52Var = hl8.b;
            if (u52Var != null) {
                this.m0 = file4;
                this.n0 = file5;
                this.l0 = file6;
                this.j0 = (byte) 1;
            } else {
                bq bqVar = (bq) this.k0;
                this.m0 = file4;
                this.n0 = file5;
                this.l0 = file6;
                this.j0 = (byte) 2;
            }
        } else {
            if (b != 1 && b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file3 = (File) this.l0;
            file2 = (File) this.n0;
            file = (File) this.m0;
            x32.R(obj);
        }
        if (!file3.isFile() || file3.length() <= 0) {
            qi0.p("empty backup");
            return null;
        }
        if (file2.exists()) {
            file2.delete();
        }
        if (!file3.renameTo(file2)) {
            kp2.v0(file3, file2, 4);
            file3.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file7 : fileArrListFiles) {
            String name = file7.getName();
            name.getClass();
            if (zp8.F(name, ".part", false)) {
                arrayList.add(file7);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            ((File) obj2).delete();
        }
        ArrayList arrayList2 = new ArrayList();
        for (File file8 : fileArrListFiles) {
            String name2 = file8.getName();
            name2.getClass();
            if (zp8.N(name2, "before-sync-", false)) {
                String name3 = file8.getName();
                name3.getClass();
                if (zp8.F(name3, ".zip", false)) {
                    arrayList2.add(file8);
                }
            }
        }
        Iterator it = i81.F0(i81.k1(arrayList2, new sg5((byte) 27)), 3).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        return file2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cd, code lost:
    
        if (r0 != r11) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object y(Object obj) {
        Object objU;
        List listM1;
        List list;
        Object objH;
        Object tg7Var;
        nr8 nr8Var;
        Object objZ1;
        List list2;
        nr8 nr8Var2;
        String str = (String) this.k0;
        tr7 tr7Var = (tr7) this.l0;
        aj0 aj0Var = tr7Var.d;
        im1 im1Var = (im1) this.n0;
        byte b = this.j0;
        dj9 dj9Var = dj9.a;
        ge2 ge2Var = ge2.X;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                lr7 lr7VarZ = tr7Var.b.a().z();
                lr7VarZ.getClass();
                lt2 lt2VarR = t32.r(lr7VarZ.a, new String[]{"search_query"}, new vo7((byte) 21));
                this.n0 = im1Var;
                this.j0 = (byte) 1;
                objU = y12.U(lt2VarR, this);
                if (objU != jm1Var) {
                }
                return jm1Var;
            }
            if (b == 1) {
                x32.R(obj);
                objU = obj;
            } else {
                if (b == 2) {
                    list = (List) this.m0;
                    try {
                        x32.R(obj);
                        objH = obj;
                        tg7Var = (sp5) objH;
                    } catch (Throwable th) {
                        th = th;
                        tg7Var = new tg7(th);
                        List list3 = list;
                        if (tg7Var instanceof tg7) {
                        }
                        mr8 mr8Var = new mr8(list3, ge2Var, ge2Var, (sp5) tg7Var, true);
                        pr7 pr7Var = tr7.p;
                        tr7Var.k(mr8Var);
                        return dj9Var;
                    }
                    List list32 = list;
                    if (tg7Var instanceof tg7) {
                        tg7Var = null;
                    }
                    mr8 mr8Var2 = new mr8(list32, ge2Var, ge2Var, (sp5) tg7Var, true);
                    pr7 pr7Var2 = tr7.p;
                    tr7Var.k(mr8Var2);
                    return dj9Var;
                }
                if (b != 3) {
                    if (b != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list2 = (List) this.m0;
                    try {
                        x32.R(obj);
                        listM1 = list2;
                        nr8Var = null;
                        objZ1 = obj;
                        nr8Var2 = (nr8) objZ1;
                    } catch (Exception unused) {
                        nr8Var = null;
                        listM1 = list2;
                        nr8Var2 = nr8Var;
                        if (nr8Var2 != null) {
                        }
                    }
                    if (nr8Var2 != null) {
                        return dj9Var;
                    }
                    ArrayList arrayList = new ArrayList(j81.r0(listM1, 10));
                    Iterator it = listM1.iterator();
                    while (it.hasNext()) {
                        String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        arrayList.add(lowerCase);
                    }
                    Set setX1 = i81.x1(arrayList);
                    aj0Var.getClass();
                    bj1 bj1Var = new bj1(((Boolean) aj0Var.T0(ij1.c)).booleanValue(), ((Boolean) aj0Var.T0(ij1.d)).booleanValue(), ((Boolean) aj0Var.T0(ij1.g)).booleanValue());
                    boolean zBooleanValue = ((Boolean) aj0Var.T0(ij1.e)).booleanValue();
                    ArrayList arrayList2 = nr8Var2.b;
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        sp5 sp5Var = (sp5) obj2;
                        if (bj1Var.b(sp5Var)) {
                            if (zBooleanValue) {
                                pr7 pr7Var3 = tr7.p;
                                if (!pr7.d(sp5Var)) {
                                }
                            }
                            arrayList3.add(obj2);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        pr7 pr7Var4 = tr7.p;
                        if (hashSet.add(pr7.c((sp5) obj3))) {
                            arrayList4.add(obj3);
                        }
                    }
                    ArrayList arrayList5 = nr8Var2.a;
                    ArrayList arrayList6 = new ArrayList();
                    int size3 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj4 = arrayList5.get(i3);
                        i3++;
                        String lowerCase2 = ((String) obj4).toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (!setX1.contains(lowerCase2)) {
                            arrayList6.add(obj4);
                        }
                    }
                    tr7Var.k(new mr8(listM1, arrayList6, arrayList4, 24));
                    return dj9Var;
                }
                listM1 = (List) this.m0;
                x32.R(obj);
                try {
                    aj0 aj0Var2 = tr7Var.c;
                    String string = rp8.D0(str).toString();
                    nr8Var = null;
                } catch (Exception unused2) {
                    nr8Var = null;
                    list2 = listM1;
                    listM1 = list2;
                    nr8Var2 = nr8Var;
                    if (nr8Var2 != null) {
                    }
                }
                try {
                    this.n0 = null;
                    this.m0 = listM1;
                    this.j0 = (byte) 4;
                    objZ1 = aj0Var2.z1(string, this);
                } catch (Exception unused3) {
                    list2 = listM1;
                    listM1 = list2;
                    nr8Var2 = nr8Var;
                    if (nr8Var2 != null) {
                    }
                }
            }
            Iterable iterable = (Iterable) objU;
            ArrayList arrayList7 = new ArrayList(j81.r0(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList7.add(((wr7) it2.next()).a);
            }
            if (rp8.e0(str)) {
                mr8 mr8Var3 = new mr8(arrayList7, ge2Var, ge2Var, 24);
                pr7 pr7Var5 = tr7.p;
                tr7Var.k(mr8Var3);
                return dj9Var;
            }
            ArrayList arrayList8 = new ArrayList();
            int size4 = arrayList7.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj5 = arrayList7.get(i4);
                i4++;
                String str2 = (String) obj5;
                if (zp8.N(str2, rp8.D0(str).toString(), true) && !str2.equalsIgnoreCase(rp8.D0(str).toString())) {
                    arrayList8.add(obj5);
                }
            }
            listM1 = i81.m1(arrayList8, 3);
            gd7 gd7Var = a5a.a;
            bk4 bk4VarB = a5a.b(rp8.D0(str).toString(), true);
            if (bk4VarB != null) {
                mr8 mr8Var4 = new mr8(listM1, ge2Var, ge2Var, 8);
                pr7 pr7Var6 = tr7.p;
                tr7Var.k(mr8Var4);
                try {
                    this.n0 = null;
                    this.m0 = listM1;
                    this.j0 = (byte) 2;
                    objH = tr7Var.h(bk4VarB, this);
                } catch (Throwable th2) {
                    th = th2;
                    list = listM1;
                    tg7Var = new tg7(th);
                    List list322 = list;
                    if (tg7Var instanceof tg7) {
                    }
                    mr8 mr8Var22 = new mr8(list322, ge2Var, ge2Var, (sp5) tg7Var, true);
                    pr7 pr7Var22 = tr7.p;
                    tr7Var.k(mr8Var22);
                    return dj9Var;
                }
                if (objH != jm1Var) {
                    list = listM1;
                    tg7Var = (sp5) objH;
                    List list3222 = list;
                    if (tg7Var instanceof tg7) {
                    }
                    mr8 mr8Var222 = new mr8(list3222, ge2Var, ge2Var, (sp5) tg7Var, true);
                    pr7 pr7Var222 = tr7.p;
                    tr7Var.k(mr8Var222);
                    return dj9Var;
                }
            } else {
                List list4 = tr7Var.d().b;
                if (!tt3.o0(tr7Var.d().a, listM1)) {
                    list4 = null;
                }
                if (list4 == null) {
                    list4 = ge2Var;
                }
                List list5 = tr7Var.d().c;
                if (!tt3.o0(tr7Var.d().a, listM1)) {
                    list5 = null;
                }
                if (list5 == null) {
                    list5 = ge2Var;
                }
                tr7Var.k(new mr8(listM1, list4, list5, 24));
                if (((qs7) aj0Var.T0(vr7.a)) == qs7.Y || !((Boolean) xh1.b.getValue()).booleanValue()) {
                    tr7Var.k(new mr8(listM1, ge2Var, ge2Var, 24));
                    return dj9Var;
                }
                this.n0 = null;
                this.m0 = listM1;
                this.j0 = (byte) 3;
                if (s38.z0(300L, this) != jm1Var) {
                    aj0 aj0Var22 = tr7Var.c;
                    String string2 = rp8.D0(str).toString();
                    nr8Var = null;
                    this.n0 = null;
                    this.m0 = listM1;
                    this.j0 = (byte) 4;
                    objZ1 = aj0Var22.z1(string2, this);
                }
            }
            return jm1Var;
        } catch (CancellationException e) {
            throw e;
        }
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 9:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((re) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 15:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                ((re) o((ek1) obj2, (ks2) obj)).q(dj9Var);
                return jm1Var;
            case 21:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 22:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((re) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                return new re((Uri) this.l0, (Context) obj2, (zq5) this.n0, ek1Var);
            case 1:
                return new re((Context) obj2, (Uri) this.l0, (bq) this.m0, (r4) this.n0, ek1Var);
            case 2:
                return new re((Context) obj2, (bq) this.m0, (Uri) this.l0, (th6) this.n0, ek1Var);
            case 3:
                re reVar = new re(this.l0, obj2, ek1Var, (byte) 3);
                reVar.n0 = obj;
                return reVar;
            case 4:
                re reVar2 = new re(obj2, ek1Var, (byte) 4);
                reVar2.l0 = obj;
                return reVar2;
            case 5:
                return new re((i88) this.n0, (Context) obj2, (Uri) this.l0, ek1Var);
            case 6:
                return new re(this.m0, this.n0, this.l0, this.k0, ek1Var, (byte) 6);
            case 7:
                return new re(this.n0, this.l0, obj2, ek1Var, (byte) 7);
            case 8:
                re reVar3 = new re((zq5) this.m0, (wp3) obj2, ek1Var);
                reVar3.l0 = obj;
                return reVar3;
            case 9:
                return new re(this.n0, this.l0, obj2, (zq5) this.m0, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                re reVar4 = new re(this.n0, this.l0, obj2, ek1Var, (byte) 10);
                reVar4.m0 = obj;
                return reVar4;
            case DictionaryEntry.READING /* 11 */:
                re reVar5 = new re(obj2, ek1Var, (byte) 11);
                reVar5.l0 = obj;
                return reVar5;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new re(this.l0, obj2, ek1Var, (byte) 12);
            case 13:
                return new re((rm1) this.l0, (um) obj2, (zq5) this.m0, (zq5) this.n0, ek1Var);
            case 14:
                re reVar6 = new re((Context) obj2, (ta7) this.l0, ek1Var);
                reVar6.n0 = obj;
                return reVar6;
            case 15:
                return new re(this.l0, obj2, ek1Var, (byte) 15);
            case 16:
                return new re(this.n0, this.l0, obj2, ek1Var, (byte) 16);
            case 17:
                return new re(obj2, ek1Var, (byte) 17);
            case 18:
                re reVar7 = new re(this.l0, obj2, ek1Var, (byte) 18);
                reVar7.n0 = obj;
                return reVar7;
            case 19:
                re reVar8 = new re(this.n0, this.l0, obj2, ek1Var, (byte) 19);
                reVar8.m0 = obj;
                return reVar8;
            case 20:
                re reVar9 = new re(this.n0, this.l0, obj2, ek1Var, (byte) 20);
                reVar9.m0 = obj;
                return reVar9;
            case 21:
                return new re(this.m0, this.n0, this.l0, obj2, ek1Var, (byte) 21);
            case 22:
                return new re(this.n0, this.l0, obj2, (zq5) this.m0, ek1Var, (byte) 22);
            default:
                return new re(this.m0, this.n0, this.l0, obj2, ek1Var, (byte) 23);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:399|504|(1:(1:(3:403|404|457)(2:410|562))(2:411|412))(11:413|414|415|511|416|417|514|418|(1:420)|425|563)|421|422|517|423) */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02d2, code lost:
    
        if (r3.g(r0, false, r26) == r2) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x033b, code lost:
    
        if (defpackage.kz7.y0(r0, r2, r9, r26) == r1) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x034f, code lost:
    
        if (r3.N(r0, r4, r9, r26) == r1) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x046a, code lost:
    
        if (r0 == r2) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
    
        if (r2 == r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0562, code lost:
    
        if (r15.a(r0, r26) == r1) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0585, code lost:
    
        if (r15.a(r0, r26) != r1) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x05ac, code lost:
    
        if (defpackage.k02.p(r2, r14, r26) == r1) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x05f3, code lost:
    
        if (defpackage.i88.b(r1, (java.lang.String) r2, r26) == r0) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x06df, code lost:
    
        if (r0.C1(r26) != r2) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0754, code lost:
    
        if (r4.q(r0) == r3) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x07e0, code lost:
    
        if (r0.o(r2, r4, r3, r13, r26) == r6) goto L425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x07e5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x07e7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x07f1, code lost:
    
        android.util.Log.e("AuvalysBackup", "restore failed", r0);
        r0 = defpackage.io5.a;
        defpackage.io5.a(r7, ai.onnxruntime.R.string.backup_restore_failed, new java.lang.Object[0], true);
        r0 = defpackage.c90.a;
        defpackage.c90.b(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x08bc, code lost:
    
        if (defpackage.rr5.x0(r2, r17, r26) == r1) goto L470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01af, code lost:
    
        if (defpackage.um.b(r0, r3, r2, null, null, r26, 12) == r14) goto L96;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:208:0x038f, B:215:0x03c3], limit reached: 533 */
    /* JADX WARN: Path cross not found for [B:215:0x03c3, B:208:0x038f], limit reached: 533 */
    /* JADX WARN: Path cross not found for [B:367:0x06c4, B:363:0x06b3], limit reached: 533 */
    /* JADX WARN: Path cross not found for [B:369:0x06c8, B:342:0x0659], limit reached: 533 */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x062a A[PHI: r3 r9
      0x062a: PHI (r3v28 ad7) = (r3v20 ad7), (r3v35 ad7) binds: [B:335:0x0627, B:359:0x06aa] A[DONT_GENERATE, DONT_INLINE]
      0x062a: PHI (r9v10 im1) = (r9v7 im1), (r9v12 im1) binds: [B:335:0x0627, B:359:0x06aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x06b3 A[Catch: CancellationException -> 0x06c2, TryCatch #1 {CancellationException -> 0x06c2, blocks: (B:361:0x06ad, B:363:0x06b3, B:367:0x06c4, B:369:0x06c8), top: B:498:0x06ad }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06c4 A[Catch: CancellationException -> 0x06c2, TryCatch #1 {CancellationException -> 0x06c2, blocks: (B:361:0x06ad, B:363:0x06b3, B:367:0x06c4, B:369:0x06c8), top: B:498:0x06ad }] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:544:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object, ks2, xq5] */
    /* JADX WARN: Type inference failed for: r13v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v27, types: [ge2] */
    /* JADX WARN: Type inference failed for: r13v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, js2] */
    /* JADX WARN: Type inference failed for: r1v31, types: [yi8] */
    /* JADX WARN: Type inference failed for: r1v71, types: [vt8] */
    /* JADX WARN: Type inference failed for: r2v104, types: [v13] */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v21, types: [int] */
    /* JADX WARN: Type inference failed for: r9v22, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x03c1 -> B:208:0x038f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:216:0x03dd -> B:208:0x038f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:364:0x06bf -> B:342:0x0659). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:368:0x06c6 -> B:342:0x0659). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:370:0x06d2 -> B:342:0x0659). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:373:0x06df -> B:341:0x0658). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:375:0x06e3 -> B:342:0x0659). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object objX0;
        Object objX02;
        zq5 zq5Var;
        Object objX03;
        Context context;
        Uri uri;
        bq bqVar;
        og7 og7Var;
        int i;
        Object objX04;
        jm1 jm1Var;
        m41 m41Var;
        im1 im1Var;
        ad7 ad7Var;
        im1 im1Var2;
        ad7 ad7Var2;
        Object objN;
        ad7 ad7Var3;
        im1 im1Var3;
        im1 im1Var4;
        Object obj2;
        yb ybVar;
        y72 y72Var;
        Object obj3;
        i88 i88Var;
        Object objK;
        Object objN2;
        gc gcVar;
        Object next;
        Object objH0;
        int size;
        int i2;
        int size2;
        String str;
        List list;
        List list2;
        m38 m38Var;
        im1 im1Var5;
        xc7 xc7Var;
        Object objC;
        ue6 ue6Var;
        mr5 mr5Var;
        TextClassifier textClassifier;
        Object objX;
        mr5 mr5Var2;
        Throwable th;
        Object objX2;
        mr5 mr5Var3;
        v13 v13Var;
        mr5 mr5Var4;
        Object objM1;
        Object objX3;
        byte b = 8;
        byte b2 = 5;
        ?? r9 = 0;
        byte b3 = 1;
        byte b4 = 2;
        ?? r13 = 0;
        Object tg7Var = null;
        r13 = 0;
        r13 = 0;
        switch (this.i0) {
            case 0:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var2 = jm1.X;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    Uri uri2 = (Uri) this.l0;
                    if (uri2 != null) {
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        m0 m0Var = new m0((Context) this.k0, uri2, (ek1) null, b4);
                        this.j0 = (byte) 1;
                        objX0 = rr5.x0(mw1Var, m0Var, this);
                        if (objX0 != jm1Var2) {
                        }
                        return jm1Var2;
                    }
                    return dj9Var;
                }
                if (b5 != 1) {
                    if (b5 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq5Var = (zq5) this.m0;
                    x32.R(obj);
                    objX02 = obj;
                    zq5Var.setValue((ee) objX02);
                    return dj9Var;
                }
                x32.R(obj);
                objX0 = obj;
                Bitmap bitmap = (Bitmap) objX0;
                if (bitmap != null) {
                    zq5 zq5Var2 = (zq5) this.n0;
                    px1 px1Var2 = w32.a;
                    qe qeVar = new qe(bitmap, null, r9);
                    this.m0 = zq5Var2;
                    this.j0 = (byte) 2;
                    objX02 = rr5.x0(px1Var2, qeVar, this);
                    if (objX02 != jm1Var2) {
                        zq5Var = zq5Var2;
                        zq5Var.setValue((ee) objX02);
                    }
                    return jm1Var2;
                }
                return dj9Var;
            case 1:
                Uri uri3 = (Uri) this.l0;
                jm1 jm1Var3 = jm1.X;
                byte b6 = this.j0;
                if (b6 == 0) {
                    x32.R(obj);
                    px1 px1Var3 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    u10 u10Var = new u10((Context) this.k0, uri3, null, b3);
                    this.j0 = (byte) 1;
                    objX03 = rr5.x0(mw1Var2, u10Var, this);
                    if (objX03 != jm1Var3) {
                    }
                    return jm1Var3;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objX03 = obj;
                u80 u80Var = (u80) objX03;
                px1 px1Var4 = w32.a;
                q83 q83Var = q55.a;
                l5 l5Var = new l5(u80Var, (Context) this.k0, (bq) this.m0, uri3, (r4) this.n0, null, (byte) 1);
                this.j0 = (byte) 2;
                break;
            case 2:
                b90 b90Var = b90.X;
                dj9 dj9Var2 = dj9.a;
                Uri uri4 = (Uri) this.l0;
                bq bqVar2 = (bq) this.m0;
                Context context2 = (Context) this.k0;
                jm1 jm1Var4 = jm1.X;
                byte b7 = this.j0;
                try {
                    try {
                        try {
                        } catch (Exception e) {
                            e = e;
                            context = context2;
                            break;
                        }
                    } catch (pg7 e2) {
                        e = e2;
                        context = context2;
                        uri = uri4;
                    }
                    if (b7 == 0) {
                        x32.R(obj);
                        this.j0 = (byte) 1;
                        px1 px1Var5 = w32.a;
                        try {
                            uri = uri4;
                        } catch (pg7 e3) {
                            e = e3;
                            uri = uri4;
                            context = context2;
                            bqVar = bqVar2;
                            og7Var = e.X;
                            if (og7Var == og7.j0) {
                                e86 e86Var = c90.a;
                                c90.b(b90Var);
                                v10.d(context, bqVar, uri);
                            } else {
                                Handler handler = io5.a;
                                int iOrdinal = og7Var.ordinal();
                                if (iOrdinal == 0) {
                                    i = R.string.backup_restore_invalid;
                                } else if (iOrdinal == 1) {
                                    i = R.string.backup_restore_unreadable;
                                } else if (iOrdinal == 2) {
                                    i = R.string.backup_restore_newer;
                                } else if (iOrdinal == 3) {
                                    i = R.string.backup_restore_older;
                                } else if (iOrdinal == 4) {
                                    i = R.string.backup_restore_different;
                                } else {
                                    if (iOrdinal != 5) {
                                        k91.d();
                                        return null;
                                    }
                                    i = R.string.migrate_not_old;
                                }
                                io5.a(context, i, new Object[0], true);
                                e86 e86Var2 = c90.a;
                                c90.b(b90Var);
                            }
                            return dj9Var2;
                        }
                        try {
                            objX04 = rr5.x0(mw1.Z, new ht6(context2, uri4, bqVar2, null, (byte) 5), this);
                            if (objX04 == jm1Var4) {
                                jm1Var = jm1Var4;
                            }
                            return jm1Var;
                        } catch (pg7 e4) {
                            e = e4;
                            context = context2;
                            bqVar = bqVar2;
                            og7Var = e.X;
                            if (og7Var == og7.j0) {
                            }
                            return dj9Var2;
                        }
                    }
                    if (b7 != 1) {
                        if (b7 == 2) {
                            x32.R(obj);
                            return dj9Var2;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX04 = obj;
                    uri = uri4;
                    xi8 xi8Var = (xi8) objX04;
                    e86 e86Var3 = c90.a;
                    c90.b(b90.h0);
                    s57 s57Var = s57.j0;
                    Context context3 = (Context) this.k0;
                    bq bqVar3 = (bq) this.m0;
                    th6 th6Var = (th6) this.n0;
                    this.j0 = (byte) 2;
                    jm1Var = jm1Var4;
                    context = context2;
                    bqVar = bqVar2;
                    break;
                } catch (CancellationException e5) {
                    throw e5;
                }
            case 3:
                dj9 dj9Var3 = dj9.a;
                ka0 ka0Var = (ka0) this.l0;
                im1 im1Var6 = (im1) this.n0;
                jm1 jm1Var5 = jm1.X;
                byte b8 = this.j0;
                if (b8 == 0) {
                    x32.R(obj);
                    yi8 yi8Var = ka0Var.c;
                    if (yi8Var != null) {
                        yi8Var.i(new ak2("Surface replaced", b4));
                        this.n0 = im1Var6;
                        this.m0 = yi8Var;
                        this.j0 = (byte) 1;
                        if (yi8Var.x0(this) != jm1Var5) {
                        }
                        return jm1Var5;
                    }
                } else {
                    if (b8 != 1) {
                        if (b8 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        return dj9Var3;
                    }
                    x32.R(obj);
                }
                if (r55.X(im1Var6) && (m41Var = ka0Var.b) != null) {
                    kv9 kv9Var = (kv9) this.k0;
                    this.n0 = null;
                    this.m0 = null;
                    this.j0 = (byte) 2;
                    m41 m41Var2 = new m41((fv9) m41Var.l0, (zq5) m41Var.m0, this, b4);
                    m41Var2.k0 = kv9Var;
                    break;
                }
                return dj9Var3;
            case 4:
                t82 t82Var = (t82) this.k0;
                jm1 jm1Var6 = jm1.X;
                switch (this.j0) {
                    case 0:
                        x32.R(obj);
                        im1Var = (im1) this.l0;
                        im1Var4 = im1Var;
                        if (r55.X(im1Var4)) {
                            ad7Var = new ad7();
                            hg0 hg0Var = t82Var.y0;
                            if (hg0Var != null) {
                                this.l0 = im1Var4;
                                this.m0 = ad7Var;
                                this.n0 = ad7Var;
                                this.j0 = (byte) 1;
                                objN = hg0Var.n(this);
                                if (objN != jm1Var6) {
                                    im1Var2 = im1Var4;
                                    ad7Var2 = ad7Var;
                                    y72Var = (y72) objN;
                                    ad7Var.X = y72Var;
                                    obj3 = ad7Var2.X;
                                    if (obj3 instanceof w72) {
                                        this.l0 = im1Var2;
                                        this.m0 = ad7Var2;
                                        this.n0 = null;
                                        this.j0 = (byte) 2;
                                        if (t82Var.D1((w72) obj3, this) != jm1Var6) {
                                            ad7Var3 = ad7Var2;
                                            im1Var3 = im1Var2;
                                            ybVar = new yb(ad7Var3, t82Var, (ek1) r13, b);
                                            this.l0 = im1Var3;
                                            this.m0 = ad7Var3;
                                            this.j0 = (byte) 3;
                                            if (t82Var.v1(ybVar, this) != jm1Var6) {
                                                im1Var4 = im1Var3;
                                                try {
                                                } catch (CancellationException unused) {
                                                    im1Var = im1Var4;
                                                    this.l0 = im1Var;
                                                    this.m0 = null;
                                                    this.j0 = (byte) 6;
                                                    break;
                                                }
                                                obj2 = ad7Var3.X;
                                                if (obj2 instanceof x72) {
                                                    this.l0 = im1Var4;
                                                    this.m0 = null;
                                                    this.j0 = (byte) 4;
                                                    if (t82Var.E1((x72) obj2, this) != jm1Var6) {
                                                        if (r55.X(im1Var4)) {
                                                        }
                                                    }
                                                } else {
                                                    if (obj2 instanceof u72) {
                                                        this.l0 = im1Var4;
                                                        this.m0 = null;
                                                        this.j0 = (byte) 5;
                                                        if (t82Var.C1(this) != jm1Var6) {
                                                        }
                                                    }
                                                    if (r55.X(im1Var4)) {
                                                        return dj9.a;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        im1Var4 = im1Var2;
                                        if (r55.X(im1Var4)) {
                                        }
                                    }
                                }
                                return jm1Var6;
                            }
                            im1Var2 = im1Var4;
                            y72Var = null;
                            ad7Var2 = ad7Var;
                            ad7Var.X = y72Var;
                            obj3 = ad7Var2.X;
                            if (obj3 instanceof w72) {
                            }
                        }
                    case 1:
                        ad7Var = (ad7) this.n0;
                        ad7 ad7Var4 = (ad7) this.m0;
                        im1 im1Var7 = (im1) this.l0;
                        x32.R(obj);
                        im1Var2 = im1Var7;
                        ad7Var2 = ad7Var4;
                        objN = obj;
                        y72Var = (y72) objN;
                        ad7Var.X = y72Var;
                        obj3 = ad7Var2.X;
                        if (obj3 instanceof w72) {
                        }
                        break;
                    case 2:
                        ad7Var3 = (ad7) this.m0;
                        im1Var3 = (im1) this.l0;
                        x32.R(obj);
                        ybVar = new yb(ad7Var3, t82Var, (ek1) r13, b);
                        this.l0 = im1Var3;
                        this.m0 = ad7Var3;
                        this.j0 = (byte) 3;
                        if (t82Var.v1(ybVar, this) != jm1Var6) {
                        }
                        return jm1Var6;
                    case 3:
                        ad7Var3 = (ad7) this.m0;
                        im1Var3 = (im1) this.l0;
                        try {
                            x32.R(obj);
                        } catch (CancellationException unused2) {
                            im1Var = im1Var3;
                            this.l0 = im1Var;
                            this.m0 = null;
                            this.j0 = (byte) 6;
                            break;
                        }
                        im1Var4 = im1Var3;
                        obj2 = ad7Var3.X;
                        if (obj2 instanceof x72) {
                        }
                        break;
                    case 4:
                        im1Var = (im1) this.l0;
                        try {
                            x32.R(obj);
                        } catch (CancellationException unused3) {
                            this.l0 = im1Var;
                            this.m0 = null;
                            this.j0 = (byte) 6;
                            break;
                        }
                        im1Var4 = im1Var;
                        if (r55.X(im1Var4)) {
                        }
                        break;
                    case 5:
                        im1Var = (im1) this.l0;
                        x32.R(obj);
                        im1Var4 = im1Var;
                        if (r55.X(im1Var4)) {
                        }
                        break;
                    case 6:
                        im1Var = (im1) this.l0;
                        x32.R(obj);
                        im1Var4 = im1Var;
                        if (r55.X(im1Var4)) {
                        }
                        break;
                    default:
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            case 5:
                jm1 jm1Var7 = jm1.X;
                byte b9 = this.j0;
                if (b9 == 0) {
                    x32.R(obj);
                    i88Var = (i88) this.n0;
                    Context context4 = (Context) this.k0;
                    Uri uri5 = (Uri) this.l0;
                    this.m0 = i88Var;
                    this.j0 = (byte) 1;
                    objK = mi2.k(context4, uri5, this);
                    if (objK != jm1Var7) {
                    }
                    return jm1Var7;
                }
                if (b9 != 1) {
                    if (b9 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i88Var = (i88) this.m0;
                x32.R(obj);
                objK = obj;
                this.m0 = null;
                this.j0 = (byte) 2;
                break;
            case 6:
                ?? r15 = (js2) this.n0;
                ?? r0 = (xq5) this.l0;
                jm1 jm1Var8 = jm1.X;
                byte b10 = this.j0;
                if (b10 != 0) {
                    if (b10 != 1) {
                        if (b10 == 2) {
                            x32.R(obj);
                            this.j0 = (byte) 3;
                            break;
                        } else if (b10 != 3 && b10 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    x32.R(obj);
                    return dj9.a;
                }
                x32.R(obj);
                x28 x28Var = (x28) this.m0;
                if (x28Var != w28.a) {
                    ek1 ek1Var = null;
                    if (x28Var != w28.b) {
                        js2 js2VarF = l80.F(x28Var.a(((m3) r0).k()));
                        yb ybVar2 = new yb((Object) r15, (Object) r0, this.k0, ek1Var, (byte) 13);
                        this.j0 = (byte) 4;
                        break;
                    } else {
                        zq8 zq8VarK = ((m3) r0).k();
                        ht2 ht2Var = new ht2(2, null);
                        this.j0 = (byte) 2;
                        if (y12.V(zq8VarK, ht2Var, this) != jm1Var8) {
                            this.j0 = (byte) 3;
                        }
                    }
                    return jm1Var8;
                }
                this.j0 = (byte) 1;
                break;
            case 7:
                r81 r81Var = (r81) this.n0;
                bc bcVar = (bc) this.l0;
                jm1 jm1Var9 = jm1.X;
                byte b11 = this.j0;
                if (b11 == 0) {
                    x32.R(obj);
                    ll llVar = new ll((bq) this.k0, bcVar, r13, b2);
                    this.j0 = (byte) 1;
                    objN2 = r81Var.n(llVar, this);
                    if (objN2 != jm1Var9) {
                    }
                    return jm1Var9;
                }
                if (b11 != 1) {
                    if (b11 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gc gcVar2 = (gc) this.m0;
                    x32.R(obj);
                    gcVar = gcVar2;
                    objH0 = obj;
                    lu luVar = (lu) objH0;
                    if (luVar != null && (m38Var = (m38) i81.S0(luVar.c)) != null) {
                        r13 = m38Var.b;
                    }
                    if (r13 == 0) {
                        r13 = ge2.X;
                    }
                    List list3 = gcVar.g;
                    bc bcVar2 = gcVar.a;
                    ArrayList arrayList = new ArrayList(r13.size() + list3.size());
                    arrayList.addAll(gcVar.g);
                    arrayList.addAll(r13);
                    ?? arrayList2 = new ArrayList();
                    size = arrayList.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        sp5 sp5Var = (sp5) obj4;
                        if (!(sp5Var instanceof bc) || !tt3.o0(((bc) sp5Var).a, bcVar.a)) {
                            arrayList2.add(obj4);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    size2 = arrayList2.size();
                    while (r9 < size2) {
                        Object obj5 = arrayList2.get(r9);
                        r9++;
                        if (hashSet.add(q42.H((sp5) obj5))) {
                            arrayList3.add(obj5);
                        }
                    }
                    List listV1 = i81.v1(arrayList3);
                    Collections.shuffle(listV1);
                    List listM1 = i81.m1(listV1, 10);
                    str = bcVar2.b;
                    if (rp8.e0(str)) {
                        str = bcVar.b;
                    }
                    list = bcVar2.e;
                    if (list.isEmpty()) {
                        list = bcVar.e;
                    }
                    list2 = bcVar2.c;
                    if (list2.isEmpty()) {
                        list2 = bcVar.c;
                    }
                    return new hm5(u06.m("more:album:", bcVar.a), bc.b(bcVar2, str, list2, list, 233), listM1);
                }
                x32.R(obj);
                objN2 = obj;
                gcVar = (gc) objN2;
                if (gcVar == null) {
                    return null;
                }
                List list4 = gcVar.a.c;
                if (list4.isEmpty()) {
                    list4 = bcVar.c;
                }
                Iterator it = list4.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        String str2 = ((fv) next).b;
                        if (str2 == null || !zp8.N(str2, "UC", false)) {
                        }
                    } else {
                        next = null;
                    }
                }
                fv fvVar = (fv) next;
                String str3 = fvVar != null ? fvVar.b : null;
                if (str3 != null) {
                    pz1 pz1VarI = r81Var.i(str3);
                    this.m0 = gcVar;
                    this.j0 = (byte) 2;
                    objH0 = pz1VarI.h0(this);
                    break;
                }
                if (r13 == 0) {
                }
                List list32 = gcVar.g;
                bc bcVar22 = gcVar.a;
                ArrayList arrayList4 = new ArrayList(r13.size() + list32.size());
                arrayList4.addAll(gcVar.g);
                arrayList4.addAll(r13);
                ?? arrayList22 = new ArrayList();
                size = arrayList4.size();
                i2 = 0;
                while (i2 < size) {
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList32 = new ArrayList();
                size2 = arrayList22.size();
                while (r9 < size2) {
                }
                List listV12 = i81.v1(arrayList32);
                Collections.shuffle(listV12);
                List listM12 = i81.m1(listV12, 10);
                str = bcVar22.b;
                if (rp8.e0(str)) {
                }
                list = bcVar22.e;
                if (list.isEmpty()) {
                }
                list2 = bcVar22.c;
                if (list2.isEmpty()) {
                }
                return new hm5(u06.m("more:album:", bcVar.a), bc.b(bcVar22, str, list2, list, 233), listM12);
            case 8:
                jm1 jm1Var10 = jm1.X;
                byte b12 = this.j0;
                if (b12 == 0) {
                    x32.R(obj);
                    im1Var5 = (im1) this.l0;
                    xc7Var = new xc7();
                    xc7Var.X = 1.0f;
                } else if (b12 == 1) {
                    xc7 xc7Var2 = (xc7) this.n0;
                    im1 im1Var8 = (im1) this.l0;
                    x32.R(obj);
                    xc7Var = xc7Var2;
                    im1Var5 = im1Var8;
                    if (xc7Var.X == 0.0f) {
                        m6 m6VarO = m52.O(new il1(im1Var5, (byte) 12));
                        vp3 vp3Var = new vp3(2, null);
                        this.l0 = im1Var5;
                        this.n0 = xc7Var;
                        this.j0 = (byte) 2;
                        if (y12.V(m6VarO, vp3Var, this) != jm1Var10) {
                        }
                        return jm1Var10;
                    }
                } else {
                    if (b12 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xc7 xc7Var3 = (xc7) this.n0;
                    im1 im1Var9 = (im1) this.l0;
                    x32.R(obj);
                    xc7Var = xc7Var3;
                    im1Var5 = im1Var9;
                }
                kb kbVar = new kb((zq5) this.m0, (wp3) this.k0, xc7Var, im1Var5);
                this.l0 = im1Var5;
                this.n0 = xc7Var;
                this.j0 = (byte) 1;
                if (z().k0(u02.r0) != null) {
                    df5.b();
                    return null;
                }
                if (a52.H(z()).o0(this, kbVar) != jm1Var10) {
                    if (xc7Var.X == 0.0f) {
                    }
                    kb kbVar2 = new kb((zq5) this.m0, (wp3) this.k0, xc7Var, im1Var5);
                    this.l0 = im1Var5;
                    this.n0 = xc7Var;
                    this.j0 = (byte) 1;
                    if (z().k0(u02.r0) != null) {
                    }
                }
                return jm1Var10;
            case 9:
                bq bqVar4 = (bq) this.l0;
                jm1 jm1Var11 = jm1.X;
                byte b13 = this.j0;
                if (b13 == 0) {
                    x32.R(obj);
                    oc9 oc9Var = (oc9) this.k0;
                    zq5 zq5Var3 = (zq5) this.m0;
                    this.j0 = (byte) 1;
                    objC = kz7.C(bqVar4, oc9Var, zq5Var3, this);
                    if (objC != jm1Var11) {
                    }
                    return jm1Var11;
                }
                if (b13 != 1) {
                    if (b13 == 2 || b13 == 3) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objC = obj;
                xb8 xb8Var = (xb8) objC;
                if (!xb8Var.s) {
                    s57 s57Var2 = s57.C0;
                    List listY = r55.Y(xb8Var);
                    boolean z = xb8Var.k == null;
                    this.j0 = (byte) 3;
                    break;
                } else {
                    wp7 wp7Var = (wp7) this.n0;
                    boolean z2 = xb8Var.l == null;
                    this.j0 = (byte) 2;
                    break;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                dj9 dj9Var4 = dj9.a;
                im1 im1Var10 = (im1) this.m0;
                jm1 jm1Var12 = jm1.X;
                byte b14 = this.j0;
                try {
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                if (b14 == 0) {
                    x32.R(obj);
                    vm6 vm6VarX = ((bq) this.n0).a().x();
                    String str4 = ((wm6) this.l0).a;
                    this.m0 = im1Var10;
                    this.j0 = (byte) 1;
                    Object objV = sd0.V(this, new sj6(str4, (byte) 7), vm6VarX.a, false, true);
                    if (objV != jm1Var12) {
                        objV = dj9Var4;
                    }
                    if (objV != jm1Var12) {
                    }
                    return jm1Var12;
                }
                if (b14 != 1) {
                    if (b14 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    tg7Var = dj9Var4;
                    Context context5 = (Context) this.k0;
                    if (ug7.a(tg7Var) != null) {
                        Handler handler2 = io5.a;
                        io5.a(context5, R.string.menus_msg_account_failed, new Object[0], false);
                    }
                    return dj9Var4;
                }
                x32.R(obj);
                wm6 wm6Var = (wm6) this.l0;
                v2a v2aVar = sd0.s;
                if (v2aVar == null || !v2aVar.d()) {
                    v2aVar = null;
                }
                if (v2aVar == null) {
                    v2aVar = null;
                }
                if (v2aVar != null) {
                    String str5 = wm6Var.a;
                    this.m0 = null;
                    this.j0 = (byte) 2;
                    break;
                }
                Context context52 = (Context) this.k0;
                if (ug7.a(tg7Var) != null) {
                }
                return dj9Var4;
            case DictionaryEntry.READING /* 11 */:
                return s(obj);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                xa2 xa2Var = xa2.MILLISECONDS;
                jm1 jm1Var13 = jm1.X;
                byte b15 = this.j0;
                try {
                    if (b15 == 0) {
                        x32.R(obj);
                        ue6Var = (ue6) this.l0;
                        mr5Var = ue6Var.e;
                        this.m0 = mr5Var;
                        this.n0 = ue6Var;
                        this.j0 = (byte) 1;
                        if (mr5Var.d(this) != jm1Var13) {
                        }
                        return jm1Var13;
                    }
                    if (b15 != 1) {
                        if (b15 != 2) {
                            if (b15 == 3) {
                                x32.R(obj);
                                return obj;
                            }
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mr5Var2 = (mr5) this.m0;
                        try {
                            x32.R(obj);
                            mr5Var = mr5Var2;
                            objX = obj;
                            textClassifier = (TextClassifier) objX;
                            mr5Var.j(null);
                            ww1 ww1Var = ta2.Y;
                            long jC0 = o32.c0(200L, xa2Var);
                            vs4 vs4Var = new vs4(textClassifier, (v13) this.k0, r13, (byte) 13);
                            this.m0 = null;
                            this.n0 = null;
                            this.j0 = (byte) 3;
                            objX2 = c0a.x(s38.c1(jC0), vs4Var, this);
                            if (objX2 != jm1Var13) {
                                return objX2;
                            }
                            return jm1Var13;
                        } catch (Throwable th3) {
                            th = th3;
                            mr5Var2.j(null);
                            throw th;
                        }
                    }
                    ue6Var = (ue6) this.n0;
                    mr5Var = (mr5) this.m0;
                    x32.R(obj);
                    textClassifier = ue6Var.f;
                    if (textClassifier == null || textClassifier.isDestroyed()) {
                        ww1 ww1Var2 = ta2.Y;
                        long jC02 = o32.c0(300L, xa2Var);
                        hr hrVar = new hr((Object) ue6Var, (ek1) r13, (byte) 14);
                        this.m0 = mr5Var;
                        this.n0 = null;
                        this.j0 = (byte) 2;
                        objX = c0a.x(s38.c1(jC02), hrVar, this);
                        if (objX == jm1Var13) {
                        }
                        textClassifier = (TextClassifier) objX;
                        mr5Var.j(null);
                        ww1 ww1Var3 = ta2.Y;
                        long jC03 = o32.c0(200L, xa2Var);
                        vs4 vs4Var2 = new vs4(textClassifier, (v13) this.k0, r13, (byte) 13);
                        this.m0 = null;
                        this.n0 = null;
                        this.j0 = (byte) 3;
                        objX2 = c0a.x(s38.c1(jC03), vs4Var2, this);
                        if (objX2 != jm1Var13) {
                        }
                    } else {
                        mr5Var.j(null);
                        ww1 ww1Var32 = ta2.Y;
                        long jC032 = o32.c0(200L, xa2Var);
                        vs4 vs4Var22 = new vs4(textClassifier, (v13) this.k0, r13, (byte) 13);
                        this.m0 = null;
                        this.n0 = null;
                        this.j0 = (byte) 3;
                        objX2 = c0a.x(s38.c1(jC032), vs4Var22, this);
                        if (objX2 != jm1Var13) {
                        }
                    }
                    return jm1Var13;
                } catch (Throwable th4) {
                    th = th4;
                    mr5Var2 = mr5Var;
                    mr5Var2.j(null);
                    throw th;
                }
            case 13:
                dj9 dj9Var5 = dj9.a;
                zq5 zq5Var4 = (zq5) this.n0;
                rm1 rm1Var = (rm1) this.l0;
                zq5 zq5Var5 = (zq5) this.m0;
                jm1 jm1Var14 = jm1.X;
                byte b16 = this.j0;
                if (b16 == 0) {
                    x32.R(obj);
                    if (rm1Var != null) {
                        rb2 rb2Var = o47.a;
                        if (rm1Var != ((rm1) zq5Var5.getValue())) {
                            zq5Var4.setValue((rm1) zq5Var5.getValue());
                            zq5Var5.setValue(rm1Var);
                            um umVar = (um) this.k0;
                            Float f = new Float(0.0f);
                            this.j0 = (byte) 1;
                            if (umVar.g(this, f) != jm1Var14) {
                            }
                            return jm1Var14;
                        }
                    }
                    return dj9Var5;
                }
                if (b16 != 1) {
                    if (b16 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    rb2 rb2Var2 = o47.a;
                    zq5Var4.setValue(null);
                    return dj9Var5;
                }
                x32.R(obj);
                um umVar2 = (um) this.k0;
                Float f2 = new Float(1.0f);
                zg9 zg9VarH0 = rw.h0(450, 0, null, 6);
                this.j0 = (byte) 2;
                break;
            case 14:
                return t(obj);
            case 15:
                jm1 jm1Var15 = jm1.X;
                byte b17 = this.j0;
                try {
                    if (b17 == 0) {
                        x32.R(obj);
                        or5 or5Var = (or5) this.l0;
                        ?? r2 = (v13) this.k0;
                        this.m0 = or5Var;
                        this.n0 = (vt8) r2;
                        this.j0 = (byte) 1;
                        if (or5Var.d(this) != jm1Var15) {
                            mr5Var3 = or5Var;
                            v13Var = r2;
                        }
                        return jm1Var15;
                    }
                    if (b17 != 1) {
                        if (b17 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mr5Var4 = (mr5) this.m0;
                        try {
                            x32.R(obj);
                            mr5Var4.j(null);
                            return dj9.a;
                        } catch (Throwable th5) {
                            th = th5;
                            mr5Var4.j(null);
                            throw th;
                        }
                    }
                    v13Var = (v13) ((vt8) this.n0);
                    mr5Var3 = (mr5) this.m0;
                    x32.R(obj);
                    eu6 eu6Var = new eu6(v13Var, r13, b4);
                    this.m0 = mr5Var3;
                    this.n0 = null;
                    this.j0 = (byte) 2;
                    if (r55.G(eu6Var, this) != jm1Var15) {
                        mr5Var4 = mr5Var3;
                        mr5Var4.j(null);
                        return dj9.a;
                    }
                    return jm1Var15;
                } catch (Throwable th6) {
                    th = th6;
                    mr5Var4 = mr5Var3;
                    mr5Var4.j(null);
                    throw th;
                }
            case 16:
                return v(obj);
            case 17:
                return w(obj);
            case 18:
                return y(obj);
            case 19:
                return A(obj);
            case 20:
                return B(obj);
            case 21:
                return E(obj);
            case 22:
                return F(obj);
            default:
                Context context6 = (Context) this.k0;
                wp7 wp7Var2 = (wp7) this.l0;
                bk4 bk4Var = (bk4) this.n0;
                aj0 aj0Var = (aj0) this.m0;
                jm1 jm1Var16 = jm1.X;
                byte b18 = this.j0;
                try {
                } catch (CancellationException e6) {
                    throw e6;
                } catch (Exception e7) {
                    x32.Q(context6, x32.K(context6, e7));
                }
                if (b18 == 0) {
                    x32.R(obj);
                    String str6 = ((xj4) bk4Var).a;
                    this.j0 = (byte) 1;
                    objM1 = aj0Var.m1(str6, this);
                    if (objM1 == jm1Var16) {
                    }
                    return jm1Var16;
                }
                if (b18 != 1) {
                    if (b18 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX3 = obj;
                    yt ytVar = (yt) objX3;
                    if (ytVar != null) {
                        wp7Var2.e.b(new jk7(ytVar.a));
                    } else {
                        x32.P(context6, R.string.start_link_unknown, new Object[0]);
                    }
                    return dj9.a;
                }
                x32.R(obj);
                objM1 = obj;
                kj4 kj4Var = (kj4) objM1;
                String str7 = kj4Var != null ? kj4Var.a : null;
                if (str7 == null) {
                    String str8 = ((xj4) bk4Var).a;
                    xl9 xl9Var = new xl9(aj0Var, rp8.m0(rp8.v0('/', str8, str8), "@"), r13, b);
                    this.j0 = (byte) 2;
                    objX3 = c0a.x(4000L, xl9Var, this);
                    break;
                } else {
                    l0 l0Var = wp7Var2.e;
                    gd7 gd7Var = a5a.a;
                    l0Var.b(a5a.c(str7));
                    return dj9.a;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(zq5 zq5Var, wp3 wp3Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 8;
        this.m0 = zq5Var;
        this.k0 = wp3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(i88 i88Var, Context context, Uri uri, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 5;
        this.n0 = i88Var;
        this.k0 = context;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(Context context, bq bqVar, Uri uri, th6 th6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.k0 = context;
        this.m0 = bqVar;
        this.l0 = uri;
        this.n0 = th6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(Context context, ta7 ta7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 14;
        this.k0 = context;
        this.l0 = ta7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(Context context, Uri uri, bq bqVar, r4 r4Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.k0 = context;
        this.l0 = uri;
        this.m0 = bqVar;
        this.n0 = r4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(Uri uri, Context context, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.l0 = uri;
        this.k0 = context;
        this.n0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ re(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ re(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ re(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.n0 = obj;
        this.l0 = obj2;
        this.k0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ re(Object obj, Object obj2, Object obj3, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.n0 = obj;
        this.l0 = obj2;
        this.k0 = obj3;
        this.m0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ re(Object obj, Object obj2, Object obj3, Object obj4, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.n0 = obj2;
        this.l0 = obj3;
        this.k0 = obj4;
    }
}
