package defpackage;

import ai.onnxruntime.R;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pv extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public Object j0;
    public byte k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;
    public Object p0;
    public Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(bq bqVar, m24 m24Var, wp7 wp7Var, Context context, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.l0 = bqVar;
        this.m0 = m24Var;
        this.n0 = wp7Var;
        this.o0 = context;
        this.p0 = zq5Var;
        this.q0 = zq5Var2;
        this.j0 = zq5Var3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0180, code lost:
    
        if (r0 == r10) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0120 A[PHI: r2
      0x0120: PHI (r2v16 java.lang.Object) = (r2v15 java.lang.Object), (r2v28 java.lang.Object) binds: [B:31:0x011d, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        aj5 aj5Var;
        qz1 qz1VarV;
        Object objG;
        Object obj2;
        aj5 aj5Var2;
        Object objC;
        jb7 jb7Var;
        Object objX0;
        bq bqVar = (bq) this.o0;
        im1 im1Var = (im1) this.j0;
        byte b = this.k0;
        byte b2 = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            aj5Var = new aj5();
            ((h13) this.n0).b(aj5Var);
            qz1VarV = rr5.v(im1Var, null, new ub7(aj5Var, (Context) this.q0, ek1Var, b2), 3);
            qz1 qz1VarV2 = rr5.v(im1Var, w32.a, new d7(aj5Var, bqVar, ek1Var, (byte) 17), 2);
            this.j0 = null;
            this.l0 = aj5Var;
            this.m0 = qz1VarV;
            this.k0 = (byte) 1;
            objG = qz1VarV2.g(this);
            if (objG != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            qz1 qz1Var = (qz1) this.m0;
            aj5Var = (aj5) this.l0;
            x32.R(obj);
            qz1VarV = qz1Var;
            objG = obj;
        } else {
            if (b == 2) {
                x32.R(obj);
                return obj;
            }
            if (b == 3) {
                aj5Var2 = (aj5) this.l0;
                x32.R(obj);
                obj2 = null;
                ((f13) this.p0).a();
                s57 s57Var = s57.Z;
                short[] sArr = aj5Var2.a;
                this.j0 = obj2;
                this.l0 = obj2;
                this.m0 = obj2;
                this.k0 = (byte) 4;
                objC = s57Var.C(bqVar, sArr, 44100, this);
                if (objC != jm1Var) {
                    jb7Var = (jb7) objC;
                    if (jb7Var instanceof hb7) {
                    }
                }
                return jm1Var;
            }
            if (b != 4) {
                if (b != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objX0 = obj;
                return (za7) objX0;
            }
            x32.R(obj);
            objC = obj;
            jb7Var = (jb7) objC;
            if (jb7Var instanceof hb7) {
                if (tt3.o0(jb7Var, ib7.a)) {
                    return null;
                }
                k91.d();
                return null;
            }
            vb7 vb7Var = ((hb7) jb7Var).a;
            this.j0 = null;
            this.l0 = null;
            this.m0 = null;
            this.k0 = (byte) 5;
            String str = vb7Var.a;
            String str2 = vb7Var.b;
            String str3 = vb7Var.c;
            String str4 = vb7Var.e;
            String str5 = vb7Var.f;
            String str6 = vb7Var.i;
            String str7 = vb7Var.h;
            String str8 = vb7Var.g;
            String str9 = vb7Var.m;
            String str10 = vb7Var.k;
            String str11 = vb7Var.l;
            za7 za7Var = new za7(0L, System.currentTimeMillis(), str, str2, str3, vb7Var.d, str4, str5, str8, str7, str6, vb7Var.j, str10, str11, str9);
            px1 px1Var = w32.a;
            objX0 = rr5.x0(mw1.Z, new sb7(za7Var, bqVar, (ek1) null), this);
        }
        jb7 jb7Var2 = (jb7) objG;
        if (jb7Var2 instanceof hb7) {
            qz1VarV.j(null);
            vb7 vb7Var2 = ((hb7) jb7Var2).a;
            this.j0 = null;
            this.l0 = null;
            this.m0 = null;
            this.k0 = (byte) 2;
            String str12 = vb7Var2.a;
            String str13 = vb7Var2.b;
            String str14 = vb7Var2.c;
            String str15 = vb7Var2.e;
            String str16 = vb7Var2.f;
            String str17 = vb7Var2.i;
            String str18 = vb7Var2.h;
            String str19 = vb7Var2.g;
            String str20 = vb7Var2.m;
            String str21 = vb7Var2.k;
            String str22 = vb7Var2.l;
            za7 za7Var2 = new za7(0L, System.currentTimeMillis(), str12, str13, str14, vb7Var2.d, str15, str16, str19, str18, str17, vb7Var2.j, str21, str22, str20);
            px1 px1Var2 = w32.a;
            Object objX02 = rr5.x0(mw1.Z, new sb7(za7Var2, bqVar, (ek1) null), this);
            if (objX02 != jm1Var) {
                return objX02;
            }
        } else {
            obj2 = null;
            this.j0 = null;
            this.l0 = aj5Var;
            this.m0 = null;
            this.k0 = (byte) 3;
            if (qz1VarV.h0(this) != jm1Var) {
                aj5Var2 = aj5Var;
                ((f13) this.p0).a();
                s57 s57Var2 = s57.Z;
                short[] sArr2 = aj5Var2.a;
                this.j0 = obj2;
                this.l0 = obj2;
                this.m0 = obj2;
                this.k0 = (byte) 4;
                objC = s57Var2.C(bqVar, sArr2, 44100, this);
                if (objC != jm1Var) {
                }
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0150, code lost:
    
        if (r0 != r14) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa A[Catch: CancellationException -> 0x003b, all -> 0x011d, Exception -> 0x0162, PHI: r0 r1 r2 r3
      0x00fa: PHI (r0v10 java.lang.String) = (r0v9 java.lang.String), (r0v18 java.lang.String) binds: [B:44:0x00f7, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x00fa: PHI (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v13 java.lang.Object) binds: [B:44:0x00f7, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x00fa: PHI (r2v11 java.util.List) = (r2v10 java.util.List), (r2v16 java.util.List) binds: [B:44:0x00f7, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x00fa: PHI (r3v3 xl6) = (r3v2 xl6), (r3v7 xl6) binds: [B:44:0x00f7, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x003b, Exception -> 0x0162, blocks: (B:9:0x0030, B:55:0x0153, B:18:0x0050, B:46:0x00fa, B:47:0x010b, B:49:0x0111, B:52:0x0120, B:19:0x0058, B:43:0x00cf, B:20:0x005f, B:26:0x0072, B:28:0x0076, B:31:0x0080, B:33:0x008a, B:34:0x008d, B:36:0x00a5, B:38:0x00b6, B:40:0x00bc, B:23:0x0068), top: B:64:0x0020, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111 A[Catch: CancellationException -> 0x003b, all -> 0x011d, Exception -> 0x0162, LOOP:0: B:47:0x010b->B:49:0x0111, LOOP_END, TryCatch #4 {CancellationException -> 0x003b, Exception -> 0x0162, blocks: (B:9:0x0030, B:55:0x0153, B:18:0x0050, B:46:0x00fa, B:47:0x010b, B:49:0x0111, B:52:0x0120, B:19:0x0058, B:43:0x00cf, B:20:0x005f, B:26:0x0072, B:28:0x0076, B:31:0x0080, B:33:0x008a, B:34:0x008d, B:36:0x00a5, B:38:0x00b6, B:40:0x00bc, B:23:0x0068), top: B:64:0x0020, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object t(Object obj) throws Throwable {
        boolean z;
        Object objA;
        Object objT0;
        List list;
        xl6 xl6Var;
        String str;
        Object objV;
        Iterator it;
        Object objD;
        j28 j28Var = (j28) this.o0;
        qh2 qh2Var = (qh2) this.q0;
        m28 m28Var = (m28) this.n0;
        bq bqVar = m28Var.b;
        e86 e86Var = m28Var.e;
        byte b = this.k0;
        dj9 dj9Var = dj9.a;
        int i = 0;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                    if (b == 0) {
                        x32.R(obj);
                        this.k0 = (byte) 1;
                        objA = m28Var.a(this);
                        if (objA == jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (b == 1) {
                        x32.R(obj);
                        objA = obj;
                    } else {
                        if (b == 2) {
                            x32.R(obj);
                            objT0 = obj;
                            list = (List) objT0;
                            xl6Var = xl6.a;
                            str = j28Var.a.b;
                            tj6 tj6VarW = bqVar.a().w();
                            this.l0 = list;
                            this.m0 = xl6Var;
                            this.p0 = str;
                            this.k0 = (byte) 3;
                            objV = sd0.V(this, new vg6((byte) 15), tj6VarW.a, true, false);
                            if (objV == jm1Var) {
                                Iterable iterable = (Iterable) objV;
                                ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
                                it = iterable.iterator();
                                while (it.hasNext()) {
                                }
                                xl6Var.getClass();
                                String strD = xl6.d(str, arrayList);
                                il6 il6Var = il6.a;
                                bq bqVar2 = m28Var.b;
                                String str2 = "shared:" + m28Var.c;
                                this.l0 = null;
                                this.m0 = null;
                                this.p0 = null;
                                this.k0 = (byte) 4;
                                objD = il6.d(bqVar2, strD, false, list, str2, this, 32);
                            }
                            return jm1Var;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                            objD = obj;
                            String str3 = ((sk6) objD).a;
                            e86Var.setValue(str3);
                            qh2Var.b(str3);
                            m28Var.c(false);
                            return dj9Var;
                        }
                        str = (String) this.p0;
                        xl6 xl6Var2 = (xl6) this.m0;
                        list = (List) this.l0;
                        x32.R(obj);
                        xl6Var = xl6Var2;
                        objV = obj;
                        Iterable iterable2 = (Iterable) objV;
                        ArrayList arrayList2 = new ArrayList(j81.r0(iterable2, 10));
                        it = iterable2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((fk6) it.next()).b);
                        }
                        xl6Var.getClass();
                        String strD2 = xl6.d(str, arrayList2);
                        il6 il6Var2 = il6.a;
                        bq bqVar22 = m28Var.b;
                        String str22 = "shared:" + m28Var.c;
                        this.l0 = null;
                        this.m0 = null;
                        this.p0 = null;
                        this.k0 = (byte) 4;
                        objD = il6.d(bqVar22, strD2, false, list, str22, this, 32);
                    }
                    String str4 = (String) objA;
                    if (str4 != null) {
                        e86Var.setValue(str4);
                        qh2Var.b(str4);
                        m28Var.c(false);
                        return dj9Var;
                    }
                    ArrayList arrayList3 = j28Var.b;
                    this.k0 = (byte) 2;
                    if (arrayList3.isEmpty()) {
                        objT0 = ge2.X;
                    } else {
                        vb8 vb8VarA = bqVar.a().A();
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList4 = new ArrayList();
                        int size = arrayList3.size();
                        while (i < size) {
                            Object obj2 = arrayList3.get(i);
                            i++;
                            if (hashSet.add(((oc9) obj2).a)) {
                                arrayList4.add(obj2);
                            }
                        }
                        objT0 = mj7.T0(bqVar.a(), new sv(arrayList4, vb8VarA, null, (byte) 5), this);
                    }
                    if (objT0 != jm1Var) {
                        list = (List) objT0;
                        xl6Var = xl6.a;
                        str = j28Var.a.b;
                        tj6 tj6VarW2 = bqVar.a().w();
                        this.l0 = list;
                        this.m0 = xl6Var;
                        this.p0 = str;
                        this.k0 = (byte) 3;
                        objV = sd0.V(this, new vg6((byte) 15), tj6VarW2.a, true, false);
                        if (objV == jm1Var) {
                        }
                    }
                    return jm1Var;
                } catch (Throwable th) {
                    th = th;
                    z = false;
                    m28Var.c(z);
                    throw th;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                ((l) this.j0).a();
                m28Var.c(false);
                return dj9Var;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
            m28Var.c(z);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d5, code lost:
    
        if (defpackage.iv8.b(r6, r16) != r14) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0110, code lost:
    
        if (defpackage.iv8.b(r0, r16) != r14) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0140, code lost:
    
        if (defpackage.iv8.b(r0, r16) != r14) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object v(Object obj) throws ou8 {
        Object objX0;
        File file;
        Object objX02;
        wh5 wh5Var;
        wh5 wh5Var2;
        File file2;
        vv8 vv8Var = (vv8) this.q0;
        ad7 ad7Var = (ad7) this.p0;
        iv8 iv8Var = (iv8) this.n0;
        im1 im1Var = (im1) this.j0;
        byte b = this.k0;
        byte b2 = 17;
        byte b3 = 5;
        byte b4 = 4;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                    try {
                    } catch (Exception e) {
                        Log.w("AuvalysSync", "safety backup failed: ".concat(e.getClass().getSimpleName()));
                        gv8 gv8Var = new gv8(vv8Var, b4);
                        this.j0 = null;
                        this.l0 = null;
                        this.m0 = null;
                        this.k0 = (byte) 2;
                        iv8Var.getClass();
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
        } catch (Exception e2) {
            Log.w("AuvalysSync", "merge failed: ".concat(e2.getClass().getSimpleName()));
            gv8 gv8Var2 = new gv8(vv8Var, b3);
            this.j0 = null;
            this.l0 = null;
            this.m0 = null;
            this.k0 = (byte) 4;
            iv8Var.getClass();
        }
        if (b == 0) {
            x32.R(obj);
            iv8.f(iv8Var, ad7Var, rv8.j0);
            bq bqVar = iv8Var.a;
            this.j0 = im1Var;
            this.k0 = (byte) 1;
            px1 px1Var = w32.a;
            objX0 = rr5.x0(mw1.Z, new re(bqVar, ek1Var, b2), this);
            if (objX0 == jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
            objX0 = obj;
        } else {
            if (b == 2) {
                x32.R(obj);
                throw new ou8(pu8.l0, null);
            }
            if (b != 3) {
                if (b == 4) {
                    x32.R(obj);
                    throw new ou8(pu8.k0, null);
                }
                if (b != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wh5Var2 = (wh5) this.m0;
                file2 = (File) this.l0;
                try {
                    x32.R(obj);
                } catch (Throwable unused3) {
                }
                iv8Var.c.n(null, new nv8((String) ad7Var.X, wh5Var2, file2));
                return dj9.a;
            }
            File file3 = (File) this.l0;
            x32.R(obj);
            file = file3;
            objX02 = obj;
            wh5Var = (wh5) objX02;
            iv8.f(iv8Var, ad7Var, rv8.l0);
            try {
                w78 w78Var = new w78(vv8Var, wh5Var, (byte) 9);
                this.j0 = null;
                this.l0 = file;
                this.m0 = wh5Var;
                this.k0 = (byte) 5;
            } catch (Throwable unused4) {
            }
        }
        file = (File) objX0;
        iv8.f(iv8Var, ad7Var, rv8.k0);
        qc6 qc6Var = new qc6(iv8Var.a, (byte) 2);
        jv8 jv8Var = (jv8) this.o0;
        this.j0 = im1Var;
        this.l0 = file;
        this.k0 = (byte) 3;
        px1 px1Var2 = w32.a;
        objX02 = rr5.x0(mw1.Z, new o50(qc6Var, jv8Var, ek1Var, b2), this);
        if (objX02 != jm1Var) {
            wh5Var = (wh5) objX02;
            iv8.f(iv8Var, ad7Var, rv8.l0);
            w78 w78Var2 = new w78(vv8Var, wh5Var, (byte) 9);
            this.j0 = null;
            this.l0 = file;
            this.m0 = wh5Var;
            this.k0 = (byte) 5;
        }
        return jm1Var;
        wh5Var2 = wh5Var;
        file2 = file;
        iv8Var.c.n(null, new nv8((String) ad7Var.X, wh5Var2, file2));
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008d, code lost:
    
        if (r6.h(r7, r10) == r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x001c, B:18:0x0050, B:22:0x0061, B:24:0x0069, B:14:0x0034, B:17:0x0047), top: B:31:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008d -> B:8:0x001f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object w(Object obj) {
        ks2 ks2Var;
        zf0 zf0Var;
        ks2 ks2Var2;
        zf0 zf0Var2;
        Object objB;
        ix8 ix8Var = (ix8) this.o0;
        ContentResolver contentResolver = (ContentResolver) this.m0;
        byte b = this.k0;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                ks2Var = (ks2) this.j0;
                contentResolver.registerContentObserver((Uri) this.n0, false, ix8Var);
                zf0Var = new zf0((hg0) this.p0);
                this.j0 = ks2Var;
                this.l0 = zf0Var;
                this.k0 = (byte) 1;
                objB = zf0Var.b(this);
                if (objB != jm1Var) {
                }
            } else if (b == 1) {
                zf0Var2 = (zf0) this.l0;
                ks2Var2 = (ks2) this.j0;
                x32.R(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zf0Var2 = (zf0) this.l0;
                ks2Var2 = (ks2) this.j0;
                x32.R(obj);
                ks2Var = ks2Var2;
                zf0Var = zf0Var2;
                this.j0 = ks2Var;
                this.l0 = zf0Var;
                this.k0 = (byte) 1;
                objB = zf0Var.b(this);
                if (objB != jm1Var) {
                    return jm1Var;
                }
                zf0 zf0Var3 = zf0Var;
                ks2Var2 = ks2Var;
                obj = objB;
                zf0Var2 = zf0Var3;
                if (((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(ix8Var);
                    return dj9.a;
                }
                zf0Var2.c();
                Context context = (Context) this.q0;
                tq5 tq5Var = u0a.a;
                Float f = new Float(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                this.j0 = ks2Var2;
                this.l0 = zf0Var2;
                this.k0 = (byte) 2;
            }
        } catch (Throwable th) {
            contentResolver.unregisterContentObserver(ix8Var);
            throw th;
        }
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((pv) o((ek1) obj2, (ks2) obj)).q(dj9Var);
            default:
                return ((pv) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        switch (b) {
            case 0:
                pv pvVar = new pv((iv) this.m0, (uv) obj2, ek1Var);
                pvVar.j0 = obj;
                return pvVar;
            case 1:
                pv pvVar2 = new pv(obj2, this.p0, this.q0, ek1Var, (byte) 1);
                pvVar2.n0 = obj;
                return pvVar2;
            case 2:
                pv pvVar3 = new pv((Context) this.n0, (bq) obj2, (String) this.q0, ek1Var);
                pvVar3.j0 = obj;
                return pvVar3;
            case 3:
                return new pv((bq) this.l0, (m24) this.m0, (wp7) this.n0, (Context) obj2, (zq5) this.p0, (zq5) this.q0, (zq5) this.j0, ek1Var);
            case 4:
                pv pvVar4 = new pv((zq5) this.m0, (zq5) this.n0, (zq5) obj2, (bq) this.q0, ek1Var);
                pvVar4.j0 = obj;
                return pvVar4;
            case 5:
                pv pvVar5 = new pv(obj2, this.p0, this.q0, ek1Var, (byte) 5);
                pvVar5.n0 = obj;
                return pvVar5;
            case 6:
                pv pvVar6 = new pv(this.n0, obj2, this.p0, this.q0, ek1Var, (byte) 6);
                pvVar6.j0 = obj;
                return pvVar6;
            case 7:
                return new pv((m28) this.n0, (j28) obj2, (qh2) this.q0, (l) this.j0, ek1Var);
            case 8:
                pv pvVar7 = new pv(this.n0, obj2, this.p0, this.q0, ek1Var, (byte) 8);
                pvVar7.j0 = obj;
                return pvVar7;
            case 9:
                pv pvVar8 = new pv((ContentResolver) this.m0, (Uri) this.n0, (ix8) obj2, (hg0) this.p0, (Context) this.q0, ek1Var);
                pvVar8.j0 = obj;
                return pvVar8;
            default:
                pv pvVar9 = new pv(obj2, this.p0, this.q0, ek1Var, (byte) 10);
                pvVar9.j0 = obj;
                return pvVar9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01fb, code lost:
    
        if (r0 == r7) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02db, code lost:
    
        if (r1 == r7) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03dc, code lost:
    
        if (r0 == r7) goto L193;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04d6 A[Catch: all -> 0x043c, TryCatch #10 {all -> 0x043c, blocks: (B:212:0x0437, B:241:0x04cc, B:242:0x04d0, B:244:0x04d6, B:246:0x04e7, B:247:0x04ef, B:217:0x044d, B:237:0x04ae, B:233:0x0492), top: B:297:0x0414, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0521 A[Catch: all -> 0x0462, TRY_LEAVE, TryCatch #0 {all -> 0x0462, blocks: (B:251:0x051b, B:253:0x0521, B:250:0x0516, B:220:0x045e, B:226:0x046c, B:228:0x0472, B:230:0x0482, B:225:0x0468, B:212:0x0437, B:241:0x04cc, B:242:0x04d0, B:244:0x04d6, B:246:0x04e7, B:247:0x04ef, B:217:0x044d, B:237:0x04ae, B:233:0x0492), top: B:297:0x0414, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:353:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v109, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [tg7] */
    /* JADX WARN: Type inference failed for: r3v26, types: [mr5] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Throwable thA;
        iv ivVar;
        uv uvVar;
        String strC;
        a76 a76VarE;
        Object objA;
        String str;
        du duVarA;
        Object tg7Var;
        Throwable thA2;
        l62 l62Var;
        Iterator it;
        Object objP;
        Context context;
        bq bqVar;
        List<m62> list;
        Context context2;
        Object tg7Var2;
        bq bqVar2;
        String str2;
        zg5 zg5Var;
        Object objU;
        Object objE;
        Object objT;
        Object objJ;
        ek1 tg7Var3;
        String str3;
        Object objO1;
        ir5 ir5Var;
        h13 h13Var;
        or5 or5Var;
        kr5 kr5Var;
        ir5 ir5Var2;
        Object objB;
        mr5 mr5Var;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        Throwable thA3;
        Boolean bool;
        gc gcVar;
        AuvalysDatabase auvalysDatabase;
        byte b = this.i0;
        int i = 0;
        Object tg7Var4 = dj9.a;
        Object obj2 = this.o0;
        jm1 jm1Var = jm1.X;
        byte b2 = 1;
        switch (b) {
            case 0:
                byte b3 = this.k0;
                try {
                } catch (Throwable th) {
                    tg7Var4 = new tg7(th);
                }
                if (b3 == 0) {
                    x32.R(obj);
                    ivVar = (iv) this.m0;
                    uvVar = (uv) obj2;
                    strC = xk1.a.c(iv.Companion.serializer(), ivVar);
                    a76VarE = uvVar.b.a().E();
                    String str4 = uvVar.c;
                    this.j0 = null;
                    this.l0 = ivVar;
                    this.n0 = uvVar;
                    this.p0 = strC;
                    this.q0 = a76VarE;
                    this.k0 = (byte) 1;
                    objA = a76VarE.a(str4, this);
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        thA = ug7.a(tg7Var4);
                        if (thA != null) {
                            Log.w("Auvalys", "storing artist page failed", thA);
                        }
                        return new ug7(tg7Var4);
                    }
                    a76VarE = (a76) this.q0;
                    strC = (String) this.p0;
                    uvVar = (uv) this.n0;
                    ivVar = (iv) this.l0;
                    x32.R(obj);
                    objA = obj;
                }
                String str5 = strC;
                du duVar = (du) objA;
                du duVar2 = duVar == null ? new du(uvVar.c) : duVar;
                String str6 = ivVar.f;
                if (str6 != null) {
                    str = str6;
                    duVarA = du.a(duVar2, str, str5, System.currentTimeMillis(), 5);
                    this.j0 = null;
                    this.l0 = null;
                    this.n0 = null;
                    this.p0 = null;
                    this.q0 = null;
                    this.k0 = (byte) 2;
                    if (a76VarE.b(duVarA, this) == jm1Var) {
                        return jm1Var;
                    }
                } else if (duVar != null) {
                    str6 = duVar.b;
                    str = str6;
                    duVarA = du.a(duVar2, str, str5, System.currentTimeMillis(), 5);
                    this.j0 = null;
                    this.l0 = null;
                    this.n0 = null;
                    this.p0 = null;
                    this.q0 = null;
                    this.k0 = (byte) 2;
                    if (a76VarE.b(duVarA, this) == jm1Var) {
                    }
                } else {
                    str = null;
                    duVarA = du.a(duVar2, str, str5, System.currentTimeMillis(), 5);
                    this.j0 = null;
                    this.l0 = null;
                    this.n0 = null;
                    this.p0 = null;
                    this.q0 = null;
                    this.k0 = (byte) 2;
                    if (a76VarE.b(duVarA, this) == jm1Var) {
                    }
                }
                thA = ug7.a(tg7Var4);
                if (thA != null) {
                }
                return new ug7(tg7Var4);
            case 1:
                Context context3 = (Context) this.p0;
                bq bqVar3 = (bq) this.q0;
                List list2 = (List) obj2;
                im1 im1Var = (im1) this.n0;
                byte b4 = this.k0;
                try {
                    try {
                    } catch (Throwable th2) {
                        l62.i.removeAll(i81.x1(list2));
                        throw th2;
                    }
                } catch (Throwable th3) {
                    tg7Var = new tg7(th3);
                }
                if (b4 == 0) {
                    x32.R(obj);
                    it = list2.iterator();
                } else {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            Context context4 = (Context) this.l0;
                            bqVar = (bq) this.j0;
                            x32.R(obj);
                            context = context4;
                            objP = obj;
                            list = (List) objP;
                            AuvalysDatabase auvalysDatabaseA = bqVar.a();
                            f10 f10Var = new f10(bqVar, (ek1) null, list);
                            this.n0 = null;
                            this.j0 = context;
                            this.l0 = null;
                            this.m0 = list;
                            this.k0 = (byte) 3;
                            if (mj7.T0(auvalysDatabaseA, f10Var, this) == jm1Var) {
                                return jm1Var;
                            }
                            context2 = context;
                            while (r0.hasNext()) {
                            }
                            tg7Var = tg7Var4;
                            thA2 = ug7.a(tg7Var);
                            if (thA2 != null) {
                            }
                            l62.i.removeAll(i81.x1(list2));
                            l62Var = l62.a;
                            context3.getClass();
                            this.n0 = null;
                            this.j0 = null;
                            this.l0 = null;
                            this.m0 = null;
                            this.k0 = (byte) 4;
                            if (l62Var.r(context3, bqVar3, this) != jm1Var) {
                            }
                            return jm1Var;
                        }
                        if (b4 != 3) {
                            if (b4 == 4) {
                                x32.R(obj);
                                return tg7Var4;
                            }
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list = (List) this.m0;
                        context2 = (Context) this.j0;
                        x32.R(obj);
                        for (m62 m62Var : list) {
                            l62.c.remove(m62Var.a);
                            String str7 = m62Var.i;
                            if (str7 != null) {
                                new File(str7).delete();
                            }
                            l62 l62Var2 = l62.a;
                            context2.getClass();
                            new File(l62.f(context2), m62Var.a + ".part").delete();
                        }
                        tg7Var = tg7Var4;
                        thA2 = ug7.a(tg7Var);
                        if (thA2 != null) {
                            Log.w("AuvalysDownloads", "removing downloads failed", thA2);
                        }
                        l62.i.removeAll(i81.x1(list2));
                        l62Var = l62.a;
                        context3.getClass();
                        this.n0 = null;
                        this.j0 = null;
                        this.l0 = null;
                        this.m0 = null;
                        this.k0 = (byte) 4;
                        if (l62Var.r(context3, bqVar3, this) != jm1Var) {
                            return tg7Var4;
                        }
                        return jm1Var;
                    }
                    it = (Iterator) this.j0;
                    x32.R(obj);
                }
                while (true) {
                    if (it.hasNext()) {
                        t14 t14Var = (t14) l62.e.get((String) it.next());
                        if (t14Var != null) {
                            this.n0 = im1Var;
                            this.j0 = it;
                            this.l0 = null;
                            this.k0 = (byte) 1;
                            if (y12.L(t14Var, this) == jm1Var) {
                            }
                        }
                    } else {
                        cj cjVar = new cj((Object) bqVar3, ek1Var, (byte) 5);
                        this.n0 = null;
                        this.j0 = bqVar3;
                        this.l0 = context3;
                        this.m0 = null;
                        this.k0 = (byte) 2;
                        objP = n72.p(list2, 500, cjVar, this);
                        if (objP != jm1Var) {
                            context = context3;
                            bqVar = bqVar3;
                        }
                    }
                }
                return jm1Var;
            case 2:
                byte b5 = this.k0;
                try {
                } catch (Throwable th4) {
                    tg7Var2 = new tg7(th4);
                }
                if (b5 == 0) {
                    x32.R(obj);
                    bqVar2 = (bq) obj2;
                    str2 = (String) this.q0;
                    zg5Var = zg5.a;
                    aj0 aj0Var = bqVar2.f;
                    this.j0 = null;
                    this.p0 = str2;
                    this.l0 = bqVar2;
                    this.m0 = zg5Var;
                    this.k0 = (byte) 1;
                    objU = aj0Var.U(str2, this);
                    if (objU == jm1Var) {
                    }
                    return jm1Var;
                }
                if (b5 != 1) {
                    if (b5 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objE = obj;
                    tg7Var2 = (List) objE;
                    boolean z = tg7Var2 instanceof tg7;
                    Handler handler = io5.a;
                    io5.a((Context) this.n0, !z ? R.string.menus_msg_refetched : R.string.menus_msg_refetch_failed, new Object[0], false);
                    return tg7Var4;
                }
                zg5Var = (zg5) this.m0;
                bqVar2 = (bq) this.l0;
                str2 = (String) this.p0;
                x32.R(obj);
                objU = obj;
                this.j0 = null;
                this.p0 = null;
                this.l0 = null;
                this.m0 = null;
                this.k0 = (byte) 2;
                objE = zg5Var.e(bqVar2, str2, (gc) objU, this);
                break;
            case 3:
                l0 l0Var = ((wp7) this.n0).e;
                bq bqVar4 = (bq) this.l0;
                zq5 zq5Var = (zq5) this.j0;
                zq5 zq5Var2 = (zq5) this.p0;
                Context context5 = (Context) obj2;
                zq5 zq5Var3 = (zq5) this.q0;
                byte b6 = this.k0;
                try {
                    try {
                    } finally {
                        zq5Var.setValue(Boolean.FALSE);
                    }
                } catch (va8 e) {
                    gb8 gb8Var = e.X;
                    if (gb8Var == gb8.p0) {
                        zq5Var2.setValue(Boolean.FALSE);
                    } else {
                        zq5Var3.setValue(context5.getString(ua8.b(gb8Var)));
                    }
                }
                if (b6 == 0) {
                    x32.R(obj);
                    u02 u02Var = u02.u0;
                    m24 m24Var = (m24) this.m0;
                    this.k0 = (byte) 1;
                    objT = u02Var.t(bqVar4, m24Var, this);
                    if (objT == jm1Var) {
                    }
                    return jm1Var;
                }
                if (b6 != 1) {
                    if (b6 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objJ = obj;
                    vr4 vr4Var = (vr4) objJ;
                    if (vr4Var instanceof tr4) {
                        zq5Var2.setValue(Boolean.FALSE);
                        l0Var.b(new kk7("live.room"));
                    } else if ((vr4Var instanceof ur4) && tt3.o0(((ur4) vr4Var).a, "not_found")) {
                        zq5Var3.setValue(context5.getString(R.string.temu_err_code));
                    } else if (vr4Var instanceof ur4) {
                        zq5Var3.setValue(context5.getString(a52.S(((ur4) vr4Var).a)));
                    }
                    return tg7Var4;
                }
                x32.R(obj);
                objT = obj;
                l24 l24Var = (l24) objT;
                if (!(l24Var instanceof j24)) {
                    if (l24Var instanceof k24) {
                        zq5Var2.setValue(Boolean.FALSE);
                        String str8 = ((k24) l24Var).a;
                        str8.getClass();
                        Map mapSingletonMap = Collections.singletonMap("join", str8);
                        mapSingletonMap.getClass();
                        l0Var.b(new kk7("temu", mapSingletonMap));
                    } else {
                        if (!tt3.o0(l24Var, i24.a)) {
                            throw new id1();
                        }
                        zq5Var3.setValue(context5.getString(R.string.temu_err_code));
                    }
                    return tg7Var4;
                }
                gs4 gs4Var = gs4.a;
                String str9 = ((j24) l24Var).a;
                this.k0 = (byte) 2;
                objJ = gs4Var.j(bqVar4, str9, this);
                break;
            case 4:
                zq5 zq5Var4 = (zq5) this.n0;
                zq5 zq5Var5 = (zq5) obj2;
                im1 im1Var2 = (im1) this.j0;
                byte b7 = this.k0;
                try {
                } catch (Throwable th5) {
                    tg7Var3 = new tg7(th5);
                }
                if (b7 == 0) {
                    x32.R(obj);
                    String string = rp8.D0((String) ((zq5) this.m0).getValue()).toString();
                    if (string.length() < 2) {
                        zq5Var4.setValue(ge2.X);
                        return tg7Var4;
                    }
                    this.j0 = im1Var2;
                    this.p0 = string;
                    this.k0 = (byte) 1;
                    if (s38.z0(400L, this) != jm1Var) {
                        str3 = string;
                    }
                    return jm1Var;
                }
                if (b7 != 1) {
                    if (b7 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq5Var4 = (zq5) this.l0;
                    x32.R(obj);
                    objO1 = obj;
                    ArrayList arrayList = ((ur7) objO1).b;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        n81.v0(arrayList2, ((m38) obj3).b);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (obj4 instanceof oc9) {
                            arrayList3.add(obj4);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    while (i < size3) {
                        Object obj5 = arrayList3.get(i);
                        i++;
                        if (hashSet.add(((oc9) obj5).a)) {
                            arrayList4.add(obj5);
                        }
                    }
                    tg7Var3 = i81.m1(arrayList4, 20);
                    zq5Var4.setValue((List) (tg7Var3 instanceof tg7 ? null : tg7Var3));
                    return tg7Var4;
                }
                str3 = (String) this.p0;
                x32.R(obj);
                zq5Var5.setValue(Boolean.TRUE);
                aj0 aj0Var2 = ((bq) this.q0).f;
                mr7 mr7Var = mr7.SONGS;
                this.j0 = null;
                this.p0 = null;
                this.l0 = zq5Var4;
                this.k0 = (byte) 2;
                objO1 = aj0Var2.o1(str3, mr7Var, false, this);
                break;
            case 5:
                kr5 kr5Var2 = (kr5) this.p0;
                byte b8 = this.k0;
                try {
                    try {
                        if (b8 == 0) {
                            x32.R(obj);
                            xl1 xl1VarK0 = ((im1) this.n0).H().k0(u02.t0);
                            xl1VarK0.getClass();
                            ir5Var = new ir5((fr5) obj2, (t14) xl1VarK0);
                            kr5Var2.a(ir5Var);
                            or5 or5Var2 = kr5Var2.b;
                            h13Var = (h13) this.q0;
                            this.n0 = ir5Var;
                            this.l0 = or5Var2;
                            this.j0 = h13Var;
                            this.m0 = kr5Var2;
                            this.k0 = (byte) 1;
                            if (or5Var2.d(this) == jm1Var) {
                                return jm1Var;
                            }
                            or5Var = or5Var2;
                        } else {
                            if (b8 != 1) {
                                if (b8 != 2) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                kr5Var = (kr5) this.j0;
                                mr5Var = (mr5) this.l0;
                                ir5Var2 = (ir5) this.n0;
                                try {
                                    x32.R(obj);
                                    objB = obj;
                                    atomicReference2 = kr5Var.a;
                                    while (!atomicReference2.compareAndSet(ir5Var2, null) && atomicReference2.get() == ir5Var2) {
                                    }
                                    mr5Var.j(null);
                                    return objB;
                                } catch (Throwable th6) {
                                    th = th6;
                                    atomicReference = kr5Var.a;
                                    while (!atomicReference.compareAndSet(ir5Var2, null) && atomicReference.get() == ir5Var2) {
                                    }
                                    throw th;
                                }
                            }
                            kr5Var2 = (kr5) this.m0;
                            h13 h13Var2 = (h13) this.j0;
                            ?? r3 = (mr5) this.l0;
                            ir5 ir5Var3 = (ir5) this.n0;
                            x32.R(obj);
                            or5Var = r3;
                            ir5Var = ir5Var3;
                            h13Var = h13Var2;
                        }
                        this.n0 = ir5Var;
                        this.l0 = or5Var;
                        this.j0 = kr5Var;
                        this.m0 = null;
                        this.k0 = (byte) 2;
                        objB = h13Var.b(this);
                        if (objB == jm1Var) {
                            return jm1Var;
                        }
                        ir5Var2 = ir5Var;
                        mr5Var = or5Var;
                        atomicReference2 = kr5Var.a;
                        while (!atomicReference2.compareAndSet(ir5Var2, null)) {
                        }
                        mr5Var.j(null);
                        return objB;
                    } catch (Throwable th7) {
                        th = th7;
                        ir5Var2 = ir5Var;
                        atomicReference = kr5Var.a;
                        while (!atomicReference.compareAndSet(ir5Var2, null)) {
                        }
                        throw th;
                    }
                    kr5Var = kr5Var2;
                } catch (Throwable th8) {
                    "Auvalys".j(null);
                    throw th8;
                }
            case 6:
                return s(obj);
            case 7:
                return t(obj);
            case 8:
                return v(obj);
            case 9:
                return w(obj);
            default:
                byte b9 = this.k0;
                ek1 ek1Var = null;
                try {
                } catch (Throwable th9) {
                    tg7Var4 = new tg7(th9);
                }
                if (b9 == 0) {
                    x32.R(obj);
                    bq bqVar5 = (bq) obj2;
                    gc gcVar2 = (gc) this.p0;
                    bool = (Boolean) this.q0;
                    AuvalysDatabase auvalysDatabaseA2 = bqVar5.a();
                    ArrayList arrayList5 = gcVar2.c;
                    this.j0 = null;
                    this.l0 = gcVar2;
                    this.m0 = bool;
                    this.n0 = auvalysDatabaseA2;
                    this.k0 = (byte) 1;
                    px1 px1Var = w32.a;
                    if (rr5.x0(mw1.Z, new el8(bqVar5, arrayList5, ek1Var, b2), this) == jm1Var) {
                        return jm1Var;
                    }
                    gcVar = gcVar2;
                    auvalysDatabase = auvalysDatabaseA2;
                } else {
                    if (b9 != 1) {
                        if (b9 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        thA3 = ug7.a(tg7Var4);
                        if (thA3 != null) {
                            Log.w("Auvalys", "storing album failed", thA3);
                        }
                        return new ug7(tg7Var4);
                    }
                    AuvalysDatabase auvalysDatabase2 = (AuvalysDatabase) this.n0;
                    bool = (Boolean) this.m0;
                    gc gcVar3 = (gc) this.l0;
                    x32.R(obj);
                    auvalysDatabase = auvalysDatabase2;
                    gcVar = gcVar3;
                }
                sv svVar = new sv(auvalysDatabase, gcVar, bool, ek1Var, (byte) 9);
                this.j0 = null;
                this.l0 = null;
                this.m0 = null;
                this.n0 = null;
                this.k0 = (byte) 2;
                if (mj7.T0(auvalysDatabase, svVar, this) == jm1Var) {
                    return jm1Var;
                }
                thA3 = ug7.a(tg7Var4);
                if (thA3 != null) {
                }
                return new ug7(tg7Var4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(iv ivVar, uv uvVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = ivVar;
        this.o0 = uvVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 4;
        this.m0 = zq5Var;
        this.n0 = zq5Var2;
        this.o0 = zq5Var3;
        this.q0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(m28 m28Var, j28 j28Var, qh2 qh2Var, l lVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 7;
        this.n0 = m28Var;
        this.o0 = j28Var;
        this.q0 = qh2Var;
        this.j0 = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(ContentResolver contentResolver, Uri uri, ix8 ix8Var, hg0 hg0Var, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 9;
        this.m0 = contentResolver;
        this.n0 = uri;
        this.o0 = ix8Var;
        this.p0 = hg0Var;
        this.q0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(Context context, bq bqVar, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.n0 = context;
        this.o0 = bqVar;
        this.q0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.o0 = obj;
        this.p0 = obj2;
        this.q0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv(Object obj, Object obj2, Object obj3, Object obj4, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.n0 = obj;
        this.o0 = obj2;
        this.p0 = obj3;
        this.q0 = obj4;
    }
}
