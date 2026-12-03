package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dl8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public Object j0;
    public byte k0;
    public Object l0;
    public Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl8(Context context, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.l0 = context;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((dl8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                ((dl8) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1.X;
            case 2:
                return ((dl8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((dl8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((dl8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((dl8) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((dl8) o((ek1) obj2, (md9) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                dl8 dl8Var = new dl8((wp7) this.m0, (zq5) this.j0, ek1Var, (byte) 0);
                dl8Var.l0 = obj;
                return dl8Var;
            case 1:
                return new dl8((Context) this.l0, (zq5) this.m0, ek1Var);
            case 2:
                dl8 dl8Var2 = new dl8((t14) this.m0, (v13) this.j0, ek1Var, (byte) 2);
                dl8Var2.l0 = obj;
                return dl8Var2;
            case 3:
                return new dl8(this.j0, ek1Var, (byte) 3);
            case 4:
                return new dl8((k49) this.m0, (e49) this.j0, ek1Var, (byte) 4);
            case 5:
                dl8 dl8Var3 = new dl8(this.j0, ek1Var, (byte) 5);
                dl8Var3.l0 = obj;
                return dl8Var3;
            default:
                dl8 dl8Var4 = new dl8(this.j0, ek1Var, (byte) 6);
                dl8Var4.l0 = obj;
                return dl8Var4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x01ae, code lost:
    
        if (r0.b(r20) == r6) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0256, code lost:
    
        if (r0.a(r20) == r3) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x029d, code lost:
    
        if (r3.l(r2, r20) == r0) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x038e, code lost:
    
        if (r1 == r0) goto L231;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02fb A[PHI: r3 r5
      0x02fb: PHI (r3v15 zq5) = (r3v14 zq5), (r3v18 zq5) binds: [B:205:0x02f8, B:199:0x02bb] A[DONT_GENERATE, DONT_INLINE]
      0x02fb: PHI (r5v6 java.lang.Object) = (r5v5 java.lang.Object), (r5v9 java.lang.Object) binds: [B:205:0x02f8, B:199:0x02bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:208:0x030a -> B:204:0x02e0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x014c -> B:87:0x011f). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object tg7Var;
        Object objV;
        zq5 zq5Var;
        Object objX0;
        im1 im1Var;
        Object objB;
        Context context;
        v19 v19Var;
        Object objA;
        p09 p09Var;
        h13 h13Var;
        im1 im1Var2;
        im1 im1Var3;
        Object objN;
        gd9 gd9Var;
        md9 md9Var;
        Object objB2;
        px5 px5Var;
        ReentrantLock reentrantLock;
        ox5[] ox5VarArr;
        ox5 ox5Var;
        px5 px5Var2;
        ReentrantLock reentrantLock2;
        boolean z = false;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                Object obj2 = jm1.X;
                byte b = this.k0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b == 0) {
                    x32.R(obj);
                    wp7 wp7Var = (wp7) this.m0;
                    zq5 zq5Var2 = (zq5) this.j0;
                    boolean zE0 = rp8.e0((String) zq5Var2.getValue());
                    bq bqVar = wp7Var.a;
                    if (!zE0) {
                        f2a f2aVarG = bqVar.a().G();
                        String string = rp8.D0((String) zq5Var2.getValue()).toString();
                        this.l0 = null;
                        this.k0 = (byte) 2;
                        objV = sd0.V(this, new ub8(string, (byte) 19), f2aVarG.a, true, false);
                        break;
                    } else {
                        f2a f2aVarG2 = bqVar.a().G();
                        this.l0 = null;
                        this.k0 = (byte) 1;
                        objV = sd0.V(this, new xu9((byte) 11), f2aVarG2.a, true, false);
                        if (objV == obj2) {
                            return obj2;
                        }
                    }
                    obj2 = ge2.X;
                    if (!(tg7Var instanceof tg7)) {
                        return tg7Var;
                    }
                    return obj2;
                }
                if (b != 1 && b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objV = obj;
                tg7Var = (List) objV;
                obj2 = ge2.X;
                if (!(tg7Var instanceof tg7)) {
                }
                return obj2;
            case 1:
                Context context2 = (Context) this.l0;
                jm1 jm1Var = jm1.X;
                byte b2 = this.k0;
                if (b2 == 0) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    w7 w7Var = new w7(context2, ek1Var, (byte) 6);
                    this.k0 = (byte) 1;
                    if (rr5.x0(mw1Var, w7Var, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        zq5Var = (zq5) this.j0;
                        x32.R(obj);
                        objX0 = obj;
                        zq5Var.setValue((q68) objX0);
                        this.j0 = null;
                        this.k0 = (byte) 3;
                        if (s38.z0(500L, this) != jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (b2 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                x32.R(obj);
                zq5Var = (zq5) this.m0;
                px1 px1Var2 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                v7 v7Var = new v7(context2, ek1Var, (byte) 12);
                this.j0 = zq5Var;
                this.k0 = (byte) 2;
                objX0 = rr5.x0(mw1Var2, v7Var, this);
                if (objX0 != jm1Var) {
                    zq5Var.setValue((q68) objX0);
                    this.j0 = null;
                    this.k0 = (byte) 3;
                    if (s38.z0(500L, this) != jm1Var) {
                        zq5Var = (zq5) this.m0;
                        px1 px1Var22 = w32.a;
                        mw1 mw1Var22 = mw1.Z;
                        v7 v7Var2 = new v7(context2, ek1Var, (byte) 12);
                        this.j0 = zq5Var;
                        this.k0 = (byte) 2;
                        objX0 = rr5.x0(mw1Var22, v7Var2, this);
                        if (objX0 != jm1Var) {
                        }
                    }
                }
                return jm1Var;
            case 2:
                jm1 jm1Var2 = jm1.X;
                byte b3 = this.k0;
                if (b3 == 0) {
                    x32.R(obj);
                    im1Var = (im1) this.l0;
                    t14 t14Var = (t14) this.m0;
                    this.l0 = im1Var;
                    this.k0 = (byte) 1;
                    if (t14Var.x0(this) != jm1Var2) {
                    }
                    return jm1Var2;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                im1Var = (im1) this.l0;
                x32.R(obj);
                v13 v13Var = (v13) this.j0;
                this.l0 = null;
                this.k0 = (byte) 2;
                break;
            case 3:
                v19 v19Var2 = (v19) this.j0;
                jm1 jm1Var3 = jm1.X;
                byte b4 = this.k0;
                if (b4 == 0) {
                    x32.R(obj);
                    Context context3 = v19Var2.a.a;
                    fb8 fb8Var = fb8.a;
                    this.l0 = context3;
                    this.m0 = v19Var2;
                    this.k0 = (byte) 1;
                    objB = fb8Var.b(context3, this);
                    if (objB != jm1Var3) {
                        context = context3;
                        v19Var = v19Var2;
                    }
                    return jm1Var3;
                }
                if (b4 == 1) {
                    v19 v19Var3 = (v19) this.m0;
                    Context context4 = (Context) this.l0;
                    x32.R(obj);
                    context = context4;
                    v19Var = v19Var3;
                    objB = obj;
                } else if (b4 == 2) {
                    x32.R(obj);
                    objA = obj;
                    p09Var = (p09) objA;
                    if (p09Var != null) {
                        this.l0 = null;
                        this.m0 = null;
                        this.k0 = (byte) 3;
                        if (v19Var2.b(p09Var, this) != jm1Var3) {
                        }
                        return jm1Var3;
                    }
                    this.l0 = null;
                    this.m0 = null;
                    this.k0 = (byte) 4;
                } else if (b4 == 3) {
                    x32.R(obj);
                    this.l0 = null;
                    this.m0 = null;
                    this.k0 = (byte) 4;
                    break;
                } else {
                    if (b4 == 4) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hb8 hb8Var = (hb8) objB;
                v19Var.h.setValue(hb8Var != null ? hb8Var.a : null);
                n29 n29Var = n29.a;
                String str = v19Var2.b;
                this.l0 = null;
                this.m0 = null;
                this.k0 = (byte) 2;
                objA = n29Var.a(context, str, this);
                if (objA != jm1Var3) {
                    p09Var = (p09) objA;
                    if (p09Var != null) {
                    }
                    this.l0 = null;
                    this.m0 = null;
                    this.k0 = (byte) 4;
                }
                return jm1Var3;
            case 4:
                k49 k49Var = (k49) this.m0;
                jm1 jm1Var4 = jm1.X;
                byte b5 = this.k0;
                try {
                } catch (Throwable th2) {
                    h13 h13Var2 = k49Var.w0;
                    if (h13Var2 == null) {
                        throw th2;
                    }
                    this.l0 = th2;
                    this.k0 = (byte) 4;
                    if (h13Var2.b(this) != jm1Var4) {
                        throw th2;
                    }
                }
                if (b5 == 0) {
                    x32.R(obj);
                    h13 h13Var3 = k49Var.v0;
                    if (h13Var3 != null) {
                        this.k0 = (byte) 1;
                        if (h13Var3.b(this) == jm1Var4) {
                        }
                        return jm1Var4;
                    }
                } else {
                    if (b5 != 1) {
                        if (b5 == 2) {
                            x32.R(obj);
                            h13Var = k49Var.w0;
                            if (h13Var != null) {
                                this.k0 = (byte) 3;
                                break;
                            }
                            return dj9.a;
                        }
                        if (b5 == 3) {
                            x32.R(obj);
                            return dj9.a;
                        }
                        if (b5 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th3 = (Throwable) this.l0;
                        x32.R(obj);
                        throw th3;
                    }
                    x32.R(obj);
                }
                e49 e49Var = (e49) this.j0;
                this.k0 = (byte) 2;
                if (e49Var.a(k49Var, this) != jm1Var4) {
                    h13Var = k49Var.w0;
                    if (h13Var != null) {
                    }
                    return dj9.a;
                }
                return jm1Var4;
            case 5:
                gd9 gd9Var2 = (gd9) this.j0;
                jm1 jm1Var5 = jm1.X;
                byte b6 = this.k0;
                try {
                    if (b6 == 0) {
                        x32.R(obj);
                        im1Var2 = (im1) this.l0;
                    } else {
                        if (b6 == 1) {
                            gd9Var = (gd9) this.m0;
                            im1 im1Var4 = (im1) this.l0;
                            x32.R(obj);
                            im1Var3 = im1Var4;
                            objN = obj;
                            this.l0 = im1Var3;
                            this.m0 = null;
                            this.k0 = (byte) 2;
                            if (gd9Var.G((ed9) objN, this) != jm1Var5) {
                                im1Var2 = im1Var3;
                            }
                            return jm1Var5;
                        }
                        if (b6 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        im1Var2 = (im1) this.l0;
                        x32.R(obj);
                    }
                    if (!y12.k0(im1Var2.H())) {
                        gd9Var2.i = null;
                        return dj9.a;
                    }
                    hg0 hg0Var = gd9Var2.h;
                    this.l0 = im1Var2;
                    this.m0 = gd9Var2;
                    this.k0 = (byte) 1;
                    objN = hg0Var.n(this);
                    if (objN == jm1Var5) {
                        return jm1Var5;
                    }
                    im1Var3 = im1Var2;
                    gd9Var = gd9Var2;
                    this.l0 = im1Var3;
                    this.m0 = null;
                    this.k0 = (byte) 2;
                    if (gd9Var.G((ed9) objN, this) != jm1Var5) {
                    }
                    return jm1Var5;
                } catch (Throwable th4) {
                    gd9Var2.i = null;
                    throw th4;
                }
            default:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var6 = jm1.X;
                byte b7 = this.k0;
                if (b7 == 0) {
                    x32.R(obj);
                    md9Var = (md9) this.l0;
                    this.l0 = md9Var;
                    this.k0 = (byte) 1;
                    objB2 = md9Var.b(this);
                    if (objB2 != jm1Var6) {
                    }
                    return jm1Var6;
                }
                if (b7 != 1) {
                    if (b7 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    reentrantLock2 = (ReentrantLock) this.m0;
                    px5Var2 = (px5) this.l0;
                    try {
                        x32.R(obj);
                        px5Var = px5Var2;
                        reentrantLock = reentrantLock2;
                        px5Var.f = false;
                        reentrantLock.unlock();
                        return dj9Var;
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            px5Var2.f = z;
                            throw th;
                        } catch (Throwable th6) {
                            th = th6;
                            reentrantLock = reentrantLock2;
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                }
                md9Var = (md9) this.l0;
                x32.R(obj);
                objB2 = obj;
                if (!((Boolean) objB2).booleanValue()) {
                    ao aoVar = (ao) this.j0;
                    px5Var = (px5) aoVar.h;
                    reentrantLock = px5Var.e;
                    reentrantLock.lock();
                    try {
                        px5Var.f = true;
                        ReentrantLock reentrantLock3 = px5Var.a;
                        reentrantLock3.lock();
                        try {
                            if (px5Var.d) {
                                px5Var.d = false;
                                int length = px5Var.b.length;
                                ox5VarArr = new ox5[length];
                                int i = 0;
                                boolean z2 = false;
                                while (i < length) {
                                    boolean z3 = px5Var.b[i] > 0 ? true : z;
                                    boolean[] zArr = px5Var.c;
                                    if (z3 != zArr[i]) {
                                        zArr[i] = z3;
                                        ox5Var = z3 ? ox5.Y : ox5.Z;
                                        z2 = true;
                                    } else {
                                        ox5Var = ox5.X;
                                    }
                                    ox5VarArr[i] = ox5Var;
                                    i++;
                                    z = false;
                                }
                                if (!z2) {
                                }
                                if (ox5VarArr != null) {
                                }
                                px5Var.f = false;
                                reentrantLock.unlock();
                            } else {
                                ox5VarArr = null;
                                if (ox5VarArr != null) {
                                    try {
                                        if (ox5VarArr.length != 0) {
                                            ld9 ld9Var = ld9.Y;
                                            fg9 fg9Var = new fg9(ox5VarArr, aoVar, md9Var, null);
                                            this.l0 = px5Var;
                                            this.m0 = reentrantLock;
                                            this.k0 = (byte) 2;
                                            if (md9Var.d(ld9Var, fg9Var, this) != jm1Var6) {
                                                px5Var2 = px5Var;
                                                reentrantLock2 = reentrantLock;
                                                px5Var = px5Var2;
                                                reentrantLock = reentrantLock2;
                                            }
                                            return jm1Var6;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        px5Var2 = px5Var;
                                        reentrantLock2 = reentrantLock;
                                        z = false;
                                        px5Var2.f = z;
                                        throw th;
                                    }
                                }
                                px5Var.f = false;
                                reentrantLock.unlock();
                            }
                        } finally {
                            reentrantLock3.unlock();
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dl8(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dl8(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.j0 = obj2;
    }
}
