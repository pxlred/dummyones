package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pj4 extends vt8 implements v13 {
    public final /* synthetic */ rj4 A0;
    public final /* synthetic */ ow9 B0;
    public bx7 i0;
    public oc9[] j0;
    public AtomicInteger k0;
    public h13 l0;
    public AtomicInteger m0;
    public rj4 n0;
    public ow9 o0;
    public int p0;
    public int q0;
    public byte r0;
    public /* synthetic */ Object s0;
    public final /* synthetic */ bx7 t0;
    public final /* synthetic */ oc9[] u0;
    public final /* synthetic */ int v0;
    public final /* synthetic */ AtomicInteger w0;
    public final /* synthetic */ h13 x0;
    public final /* synthetic */ AtomicInteger y0;
    public final /* synthetic */ int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj4(bx7 bx7Var, oc9[] oc9VarArr, int i, AtomicInteger atomicInteger, h13 h13Var, AtomicInteger atomicInteger2, int i2, rj4 rj4Var, ow9 ow9Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.t0 = bx7Var;
        this.u0 = oc9VarArr;
        this.v0 = i;
        this.w0 = atomicInteger;
        this.x0 = h13Var;
        this.y0 = atomicInteger2;
        this.z0 = i2;
        this.A0 = rj4Var;
        this.B0 = ow9Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((pj4) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        pj4 pj4Var = new pj4(this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, ek1Var);
        pj4Var.s0 = obj;
        return pj4Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(1:(1:(1:(5:7|58|8|48|49)(2:12|13))(12:14|56|15|28|29|33|(2:36|(1:38)(1:50))(1:35)|39|(1:41)|44|(3:47|48|49)|46))(1:19))(3:20|(1:23)|46)|53|24|(9:27|28|29|33|(0)(0)|39|(0)|44|(0))|46|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
    
        r4 = r7;
        r7 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5 A[Catch: all -> 0x00e4, TryCatch #1 {all -> 0x00e4, blocks: (B:33:0x00ce, B:39:0x00da, B:41:0x00e0, B:44:0x00e9, B:36:0x00d5, B:50:0x011b, B:32:0x00c7), top: B:55:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0 A[Catch: all -> 0x00e4, TryCatch #1 {all -> 0x00e4, blocks: (B:33:0x00ce, B:39:0x00da, B:41:0x00e0, B:44:0x00e9, B:36:0x00d5, B:50:0x011b, B:32:0x00c7), top: B:55:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        bx7 bx7Var;
        h13 h13Var;
        AtomicInteger atomicInteger;
        rj4 rj4Var;
        ow9 ow9Var;
        AtomicInteger atomicInteger2;
        int i;
        oc9[] oc9VarArr;
        int i2;
        h13 h13Var2;
        AtomicInteger atomicInteger3;
        bx7 bx7Var2;
        AtomicInteger atomicInteger4;
        oc9[] oc9VarArr2;
        Throwable th;
        bx7 bx7Var3;
        Object tg7Var;
        Throwable thA;
        oc9 oc9Var;
        im1 im1Var = (im1) this.s0;
        byte b = this.r0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.s0 = im1Var;
            bx7Var = this.t0;
            this.i0 = bx7Var;
            oc9[] oc9VarArr3 = this.u0;
            this.j0 = oc9VarArr3;
            AtomicInteger atomicInteger5 = this.w0;
            this.k0 = atomicInteger5;
            h13Var = this.x0;
            this.l0 = h13Var;
            atomicInteger = this.y0;
            this.m0 = atomicInteger;
            rj4Var = this.A0;
            this.n0 = rj4Var;
            ow9 ow9Var2 = this.B0;
            this.o0 = ow9Var2;
            int i3 = this.v0;
            this.p0 = i3;
            int i4 = this.z0;
            this.q0 = i4;
            this.r0 = (byte) 1;
            if (bx7Var.a(this) != jm1Var) {
                ow9Var = ow9Var2;
                atomicInteger2 = atomicInteger5;
                i = i3;
                oc9VarArr = oc9VarArr3;
                i2 = i4;
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bx7Var3 = this.i0;
                try {
                    x32.R(obj);
                    bx7Var3.c();
                    return dj9.a;
                } catch (Throwable th2) {
                    th = th2;
                    bx7Var3.c();
                    throw th;
                }
            }
            i2 = this.q0;
            i = this.p0;
            atomicInteger4 = this.m0;
            h13Var2 = this.l0;
            atomicInteger3 = this.k0;
            oc9VarArr2 = this.j0;
            bx7Var2 = this.i0;
            try {
                x32.R(obj);
                bx7 bx7Var4 = bx7Var2;
                tg7Var = (oc9) obj;
                bx7Var = bx7Var4;
            } catch (Throwable th3) {
                oc9VarArr = oc9VarArr2;
                atomicInteger = atomicInteger4;
                th = th3;
                bx7Var = bx7Var2;
                try {
                    tg7Var = new tg7(th);
                    atomicInteger4 = atomicInteger;
                    oc9VarArr2 = oc9VarArr;
                    thA = ug7.a(tg7Var);
                    if (thA != null) {
                    }
                    oc9Var = (oc9) tg7Var;
                    oc9VarArr2[i] = oc9Var;
                    if (oc9Var != null) {
                    }
                    h13Var2.b(new dn3(atomicInteger3.get(), atomicInteger4.incrementAndGet(), i2));
                    this.s0 = null;
                    this.i0 = bx7Var;
                    this.j0 = null;
                    this.k0 = null;
                    this.l0 = null;
                    this.m0 = null;
                    this.n0 = null;
                    this.o0 = null;
                    this.r0 = (byte) 3;
                    if (s38.z0(150L, this) != jm1Var) {
                    }
                    return jm1Var;
                } catch (Throwable th4) {
                    bx7 bx7Var5 = bx7Var;
                    th = th4;
                    bx7Var3 = bx7Var5;
                    bx7Var3.c();
                    throw th;
                }
            }
            thA = ug7.a(tg7Var);
            if (thA != null) {
                if (thA instanceof CancellationException) {
                    throw thA;
                }
                tg7Var = null;
            }
            oc9Var = (oc9) tg7Var;
            oc9VarArr2[i] = oc9Var;
            if (oc9Var != null) {
                atomicInteger3.incrementAndGet();
            }
            h13Var2.b(new dn3(atomicInteger3.get(), atomicInteger4.incrementAndGet(), i2));
            this.s0 = null;
            this.i0 = bx7Var;
            this.j0 = null;
            this.k0 = null;
            this.l0 = null;
            this.m0 = null;
            this.n0 = null;
            this.o0 = null;
            this.r0 = (byte) 3;
            if (s38.z0(150L, this) != jm1Var) {
                bx7Var3 = bx7Var;
                bx7Var3.c();
                return dj9.a;
            }
            return jm1Var;
        }
        i2 = this.q0;
        i = this.p0;
        ow9Var = this.o0;
        rj4 rj4Var2 = this.n0;
        atomicInteger = this.m0;
        h13 h13Var3 = this.l0;
        atomicInteger2 = this.k0;
        oc9VarArr = this.j0;
        bx7 bx7Var6 = this.i0;
        x32.R(obj);
        rj4Var = rj4Var2;
        h13Var = h13Var3;
        bx7Var = bx7Var6;
        tc7 tc7Var = rj4Var.c;
        this.s0 = null;
        this.i0 = bx7Var;
        this.j0 = oc9VarArr;
        this.k0 = atomicInteger2;
        this.l0 = h13Var;
        this.m0 = atomicInteger;
        this.n0 = null;
        this.o0 = null;
        this.p0 = i;
        this.q0 = i2;
        this.r0 = (byte) 2;
        Object objC = tc7Var.C(ow9Var, this);
        if (objC != jm1Var) {
            bx7Var2 = bx7Var;
            obj = objC;
            h13Var2 = h13Var;
            atomicInteger4 = atomicInteger;
            atomicInteger3 = atomicInteger2;
            oc9VarArr2 = oc9VarArr;
            bx7 bx7Var42 = bx7Var2;
            tg7Var = (oc9) obj;
            bx7Var = bx7Var42;
            thA = ug7.a(tg7Var);
            if (thA != null) {
            }
            oc9Var = (oc9) tg7Var;
            oc9VarArr2[i] = oc9Var;
            if (oc9Var != null) {
            }
            h13Var2.b(new dn3(atomicInteger3.get(), atomicInteger4.incrementAndGet(), i2));
            this.s0 = null;
            this.i0 = bx7Var;
            this.j0 = null;
            this.k0 = null;
            this.l0 = null;
            this.m0 = null;
            this.n0 = null;
            this.o0 = null;
            this.r0 = (byte) 3;
            if (s38.z0(150L, this) != jm1Var) {
            }
        }
        return jm1Var;
    }
}
