package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Log;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kd extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.l0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new kd((AuvalysDatabase) this.k0, (md) obj2, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new kd((xs1) obj2, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new kd((uo2) obj2, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new kd((AuvalysDatabase) this.k0, (fk6) obj2, ek1Var, (byte) 3).q(dj9Var);
            case 4:
                return new kd((bq) this.k0, (om6) obj2, ek1Var, (byte) 4).q(dj9Var);
            case 5:
                return new kd((fk6) this.k0, (String) obj2, ek1Var, (byte) 5).q(dj9Var);
            case 6:
                return new kd((Context) this.k0, (ta7) obj2, ek1Var, (byte) 6).q(dj9Var);
            case 7:
                return new kd((Context) this.k0, (in8) obj2, ek1Var, (byte) 7).q(dj9Var);
            default:
                return new kd((am9) obj2, ek1Var, (byte) 8).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c8, code lost:
    
        if (r1 == r2) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01d1, code lost:
    
        if (r4.h(r9, false, r20) == r2) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01d4, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x021b, code lost:
    
        if (r0 == r3) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0288, code lost:
    
        if (r1 != r10) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02d0, code lost:
    
        if (r0 == r3) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0360, code lost:
    
        if (r1 != r3) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x03f6, code lost:
    
        if (r1 != r10) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ae, code lost:
    
        if (r0 != r8) goto L52;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4 A[Catch: CancellationException -> 0x002e, TRY_ENTER, TryCatch #9 {CancellationException -> 0x002e, blocks: (B:10:0x0027, B:52:0x00b2, B:54:0x00d5, B:60:0x00de, B:61:0x00e1, B:49:0x00a4, B:53:0x00b5, B:58:0x00dc), top: B:274:0x001d, inners: #12, #13 }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v56, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Exception {
        Object objV;
        Object objV2;
        Object objA;
        lj8 r67Var;
        Object objG;
        Object qq5Var;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th;
        Object objV3;
        Object objC;
        xb8 xb8Var;
        Object objR;
        Object objC2;
        Object objX0;
        Object objD;
        pz1 pz1Var;
        Object objJ;
        Object objJ2;
        Object objL;
        byte b = 0;
        ?? r4 = "call to 'resume' before 'invoke' with coroutine";
        byte b2 = 1;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                dj9 dj9Var = dj9.a;
                String str = ((md) this.l0).c;
                AuvalysDatabase auvalysDatabase = (AuvalysDatabase) this.k0;
                jm1 jm1Var = jm1.X;
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    a76 a76VarE = auvalysDatabase.E();
                    this.j0 = (byte) 1;
                    objV = sd0.V(this, new y05(str, (byte) 15), a76VarE.a, true, false);
                    if (objV != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b3 == 1) {
                    x32.R(obj);
                    objV = obj;
                } else if (b3 == 2) {
                    x32.R(obj);
                    a76 a76VarE2 = auvalysDatabase.E();
                    this.j0 = (byte) 3;
                    objV2 = sd0.V(this, new y05(str, (byte) 10), a76VarE2.a, false, true);
                    if (objV2 != jm1Var) {
                        objV2 = dj9Var;
                        break;
                    }
                } else {
                    if (b3 == 3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dc dcVar = (dc) objV;
                if (dcVar != null && dcVar.i == null) {
                    a76 a76VarE3 = auvalysDatabase.E();
                    this.j0 = (byte) 2;
                    Object objV4 = sd0.V(this, new y05(str, (byte) 16), a76VarE3.a, false, true);
                    if (objV4 != jm1Var) {
                        objV4 = dj9Var;
                    }
                    if (objV4 != jm1Var) {
                        a76 a76VarE22 = auvalysDatabase.E();
                        this.j0 = (byte) 3;
                        objV2 = sd0.V(this, new y05(str, (byte) 10), a76VarE22.a, false, true);
                        if (objV2 != jm1Var) {
                        }
                    }
                    return jm1Var;
                }
                return dj9Var;
            case 1:
                xs1 xs1Var = (xs1) this.l0;
                jm1 jm1Var2 = jm1.X;
                byte b4 = this.j0;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    n58 n58VarB = xs1Var.b();
                    this.k0 = th;
                    this.j0 = (byte) 2;
                    objA = n58VarB.a();
                    break;
                }
                if (b4 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    objG = xs1Var.g(true, this);
                    if (objG == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = (Throwable) this.k0;
                        x32.R(obj);
                        objA = obj;
                        r67Var = new r67(th, ((Number) objA).intValue());
                        return new g76(r67Var, Boolean.TRUE);
                    }
                    x32.R(obj);
                    objG = obj;
                }
                r67Var = (lj8) objG;
                return new g76(r67Var, Boolean.TRUE);
            case 2:
                uo2 uo2Var = (uo2) this.l0;
                jm1 jm1Var3 = jm1.X;
                byte b5 = this.j0;
                try {
                    try {
                        try {
                        } catch (FileNotFoundException unused) {
                            if (uo2Var.a.exists()) {
                                fileInputStream = new FileInputStream(uo2Var.a);
                                try {
                                    this.k0 = fileInputStream;
                                    this.j0 = (byte) 2;
                                    qq5Var = js5.K(fileInputStream);
                                    if (qq5Var != jm1Var3) {
                                        fileInputStream2 = fileInputStream;
                                    }
                                    return jm1Var3;
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = th;
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        s38.w0(fileInputStream, th);
                                        throw th4;
                                    }
                                }
                            }
                            qq5Var = new qq5(true);
                        }
                        if (b5 == 0) {
                            x32.R(obj);
                            FileInputStream fileInputStream3 = new FileInputStream(uo2Var.a);
                            this.k0 = fileInputStream3;
                            this.j0 = (byte) 1;
                            qq5Var = js5.K(fileInputStream3);
                            r4 = fileInputStream3;
                            break;
                        } else {
                            if (b5 != 1) {
                                if (b5 != 2) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                fileInputStream2 = (FileInputStream) this.k0;
                                try {
                                    x32.R(obj);
                                    qq5Var = obj;
                                    s38.w0(fileInputStream2, null);
                                    return qq5Var;
                                } catch (Throwable th5) {
                                    th = th5;
                                    fileInputStream = fileInputStream2;
                                    th = th;
                                    throw th;
                                }
                            }
                            FileInputStream fileInputStream4 = (FileInputStream) this.k0;
                            x32.R(obj);
                            qq5Var = obj;
                            r4 = fileInputStream4;
                        }
                        s38.w0(r4, null);
                        return qq5Var;
                    } catch (Exception e) {
                        if (e instanceof FileNotFoundException) {
                            throw w22.U(uo2Var.a.getParent(), (FileNotFoundException) e);
                        }
                        throw e;
                    }
                } catch (Throwable th6) {
                    Closeable closeable = r4;
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        s38.w0(closeable, th6);
                        throw th7;
                    }
                }
            case 3:
                dj9 dj9Var2 = dj9.a;
                fk6 fk6Var = (fk6) this.l0;
                AuvalysDatabase auvalysDatabase2 = (AuvalysDatabase) this.k0;
                jm1 jm1Var4 = jm1.X;
                byte b6 = this.j0;
                if (b6 == 0) {
                    x32.R(obj);
                    tj6 tj6VarW = auvalysDatabase2.w();
                    String str2 = fk6Var.a;
                    this.j0 = (byte) 1;
                    if (tj6VarW.b(str2, this) != jm1Var4) {
                    }
                    return jm1Var4;
                }
                if (b6 == 1) {
                    x32.R(obj);
                } else if (b6 == 2) {
                    x32.R(obj);
                    a76 a76VarE4 = auvalysDatabase2.E();
                    String str3 = fk6Var.a;
                    this.j0 = (byte) 3;
                    objV3 = sd0.V(this, new y05(str3, (byte) 12), a76VarE4.a, false, true);
                    if (objV3 != jm1Var4) {
                        objV3 = dj9Var2;
                        break;
                    }
                } else {
                    if (b6 == 3) {
                        x32.R(obj);
                        return dj9Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tj6 tj6VarW2 = auvalysDatabase2.w();
                String str4 = fk6Var.a;
                this.j0 = (byte) 2;
                if (tj6VarW2.d(str4, this) != jm1Var4) {
                    a76 a76VarE42 = auvalysDatabase2.E();
                    String str32 = fk6Var.a;
                    this.j0 = (byte) 3;
                    objV3 = sd0.V(this, new y05(str32, (byte) 12), a76VarE42.a, false, true);
                    if (objV3 != jm1Var4) {
                    }
                }
                return jm1Var4;
            case 4:
                oc9 oc9Var = ((om6) this.l0).a;
                bq bqVar = (bq) this.k0;
                jm1 jm1Var5 = jm1.X;
                byte b7 = this.j0;
                if (b7 == 0) {
                    x32.R(obj);
                    vb8 vb8VarA = bqVar.a().A();
                    String str5 = oc9Var.a;
                    this.j0 = (byte) 1;
                    objC = vb8VarA.c(str5, this);
                    if (objC != jm1Var5) {
                    }
                    return jm1Var5;
                }
                if (b7 != 1) {
                    if (b7 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objR = obj;
                    xb8Var = (xb8) objR;
                    return r55.Y(xb8Var);
                }
                x32.R(obj);
                objC = obj;
                xb8Var = (xb8) objC;
                if (xb8Var == null) {
                    s57 s57Var = s57.C0;
                    this.j0 = (byte) 2;
                    objR = s57Var.R(bqVar, oc9Var, this);
                    break;
                }
                return r55.Y(xb8Var);
            case 5:
                dj9 dj9Var3 = dj9.a;
                jm1 jm1Var6 = jm1.X;
                byte b8 = this.j0;
                if (b8 == 0) {
                    x32.R(obj);
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    if (v2aVar != null) {
                        boolean z = ((fk6) this.k0).f;
                        String str6 = (String) this.l0;
                        if (!z) {
                            this.j0 = (byte) 2;
                            break;
                        } else {
                            this.j0 = (byte) 1;
                            Object objE = v2aVar.e(this, new m2a(v2aVar, str6, ek1Var, b), dj9Var3, "delete playlist");
                            if (objE != jm1Var6) {
                                objE = dj9Var3;
                                break;
                            }
                        }
                    }
                } else {
                    if (b8 != 1 && b8 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var3;
            case 6:
                Context context = (Context) this.k0;
                jm1 jm1Var7 = jm1.X;
                byte b9 = this.j0;
                if (b9 == 0) {
                    x32.R(obj);
                    w97 w97Var = w97.a;
                    ta7 ta7Var = (ta7) this.l0;
                    this.j0 = (byte) 1;
                    objC2 = w97Var.c(context, ta7Var, 1.0f, this);
                    if (objC2 != jm1Var7) {
                    }
                    return jm1Var7;
                }
                if (b9 != 1) {
                    if (b9 == 2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objC2 = obj;
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                kt6 kt6Var = new kt6(context, (Bitmap) objC2, ek1Var, b);
                this.j0 = (byte) 2;
                Object objX02 = rr5.x0(mw1Var, kt6Var, this);
                if (objX02 != jm1Var7) {
                    return objX02;
                }
                return jm1Var7;
            case 7:
                Context context2 = (Context) this.k0;
                jm1 jm1Var8 = jm1.X;
                byte b10 = this.j0;
                if (b10 == 0) {
                    x32.R(obj);
                    px1 px1Var2 = w32.a;
                    qd6 qd6Var = new qd6(context2, (in8) this.l0, ek1Var, (byte) 9);
                    this.j0 = (byte) 1;
                    objX0 = rr5.x0(px1Var2, qd6Var, this);
                    if (objX0 != jm1Var8) {
                    }
                    return jm1Var8;
                }
                if (b10 != 1) {
                    if (b10 == 2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objX0 = obj;
                px1 px1Var3 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                kt6 kt6Var2 = new kt6(context2, (Bitmap) objX0, ek1Var, b2);
                this.j0 = (byte) 2;
                Object objX03 = rr5.x0(mw1Var2, kt6Var2, this);
                if (objX03 != jm1Var8) {
                    return objX03;
                }
                return jm1Var8;
            default:
                nl9 nl9Var = ((am9) this.l0).c;
                jm1 jm1Var9 = jm1.X;
                byte b11 = this.j0;
                try {
                    try {
                        try {
                        } finally {
                        }
                    } catch (CancellationException e2) {
                        if (o32.P(3, "CXCP")) {
                            Log.d("CXCP", "Cannot acquire the CameraGraph.Session", e2);
                        }
                        pz1Var = am9.l;
                    }
                } catch (CancellationException e3) {
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "Cannot acquire the CameraGraph.Session", e3);
                    }
                    objD = am9.l;
                }
                if (b11 == 0) {
                    x32.R(obj);
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "UseCaseCameraRequestControlImpl#cancelFocusAndMeteringAsync");
                    }
                    qo0 qo0VarA = nl9Var.a();
                    this.j0 = (byte) 1;
                    objJ2 = qo0VarA.j(this);
                    if (objJ2 == jm1Var9) {
                    }
                    return jm1Var9;
                }
                if (b11 == 1) {
                    x32.R(obj);
                    objJ2 = obj;
                } else {
                    if (b11 == 2) {
                        AutoCloseable autoCloseable = (AutoCloseable) this.k0;
                        x32.R(obj);
                        objL = obj;
                        r4 = autoCloseable;
                        pz1Var = (pz1) objL;
                        r55.D(r4, null);
                        this.k0 = null;
                        this.j0 = (byte) 3;
                        if (pz1Var.h0(this) != jm1Var9) {
                            qo0 qo0VarA2 = nl9Var.a();
                            this.j0 = (byte) 4;
                            objJ = qo0VarA2.j(this);
                        }
                        return jm1Var9;
                    }
                    if (b11 == 3) {
                        x32.R(obj);
                        qo0 qo0VarA22 = nl9Var.a();
                        this.j0 = (byte) 4;
                        objJ = qo0VarA22.j(this);
                        break;
                    } else {
                        if (b11 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objJ = obj;
                        AutoCloseable autoCloseable2 = (AutoCloseable) objJ;
                        try {
                            MeteringRectangle[] meteringRectangleArr = ko0.a;
                            List listR0 = rt.r0(meteringRectangleArr);
                            List listAsList = Arrays.asList(meteringRectangleArr);
                            listAsList.getClass();
                            List listAsList2 = Arrays.asList(meteringRectangleArr);
                            listAsList2.getClass();
                            objD = vn0.d((to0) autoCloseable2, null, null, null, listR0, listAsList, listAsList2, 287);
                            r55.D(autoCloseable2, null);
                            return objD;
                        } finally {
                        }
                    }
                }
                AutoCloseable autoCloseable3 = (AutoCloseable) objJ2;
                this.k0 = autoCloseable3;
                this.j0 = (byte) 2;
                objL = to0.l((to0) autoCloseable3, 0L, 56);
                r4 = autoCloseable3;
                if (objL == jm1Var9) {
                    return jm1Var9;
                }
                pz1Var = (pz1) objL;
                r55.D(r4, null);
                this.k0 = null;
                this.j0 = (byte) 3;
                if (pz1Var.h0(this) != jm1Var9) {
                }
                return jm1Var9;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(Object obj, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.l0 = obj;
    }
}
