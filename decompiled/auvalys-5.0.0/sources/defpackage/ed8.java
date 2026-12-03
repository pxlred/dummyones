package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ed8 extends vt8 implements v13 {
    public v2a i0;
    public v2a j0;
    public Iterator k0;
    public xb8 l0;
    public boolean m0;
    public byte n0;
    public /* synthetic */ Object o0;
    public final /* synthetic */ ArrayList p0;
    public final /* synthetic */ boolean q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed8(ArrayList arrayList, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = arrayList;
        this.q0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ed8) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ed8 ed8Var = new ed8(this.p0, this.q0, ek1Var);
        ed8Var.o0 = obj;
        return ed8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c7, code lost:
    
        if (r9.f(r15, false, r14) == r3) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b0 A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x001c, B:51:0x00b0, B:53:0x00b4, B:14:0x0036), top: B:63:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00db  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00b2 -> B:58:0x00d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00c7 -> B:58:0x00d3). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        v2a v2aVar;
        v2a v2aVar2;
        Iterator it;
        xb8 xb8Var;
        boolean z;
        Iterator it2;
        v2a v2aVar3;
        v2a v2aVar4;
        Throwable thA;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) this.o0;
        jm1 jm1Var = jm1.X;
        byte b = this.n0;
        ek1 ek1Var = null;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (b == 0) {
            x32.R(obj);
            v2a v2aVar5 = sd0.s;
            if (v2aVar5 == null || !v2aVar5.d()) {
                v2aVar5 = null;
            }
            if (v2aVar5 == null) {
                v2aVar5 = null;
            }
            v2a v2aVar6 = sd0.s;
            if (v2aVar6 == null || !v2aVar6.d()) {
                v2aVar6 = null;
            }
            if (v2aVar6 != null) {
                v2aVar4 = v2aVar5;
                v2aVar3 = v2aVar6;
                it2 = this.p0.iterator();
                if (it2.hasNext()) {
                }
            }
            return dj9Var;
        }
        if (b == 1) {
            z = this.m0;
            xb8Var = this.l0;
            it = this.k0;
            v2aVar2 = this.j0;
            v2aVar = this.i0;
            x32.R(obj);
            if (!z) {
            }
            tg7Var = dj9Var;
            it2 = it;
            v2aVar3 = v2aVar2;
            v2aVar4 = v2aVar;
            thA = ug7.a(tg7Var);
            if (thA != null) {
            }
            if (it2.hasNext()) {
            }
            return dj9Var;
        }
        if (b != 2) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        xb8Var = this.l0;
        it = this.k0;
        v2aVar2 = this.j0;
        v2aVar = this.i0;
        x32.R(obj);
        tg7Var = dj9Var;
        it2 = it;
        v2aVar3 = v2aVar2;
        v2aVar4 = v2aVar;
        thA = ug7.a(tg7Var);
        if (thA != null) {
            wl1.A("library change of ", xb8Var.a, " on YouTube failed", "AuvalysLibrary", thA);
        }
        if (it2.hasNext()) {
            xb8 xb8Var2 = (xb8) it2.next();
            boolean z2 = this.q0;
            if (v2aVar4 != null) {
                try {
                } catch (Throwable th2) {
                    it = it2;
                    v2aVar = v2aVar4;
                    v2aVar2 = v2aVar3;
                    xb8Var = xb8Var2;
                    tg7Var = new tg7(th2);
                }
                String str = xb8Var2.a;
                this.o0 = im1Var;
                this.i0 = v2aVar4;
                this.j0 = v2aVar3;
                this.k0 = it2;
                this.l0 = xb8Var2;
                this.m0 = z2;
                this.n0 = (byte) 1;
                Object objE = v2aVar4.e(this, new q2a((byte) 1, ek1Var, v2aVar4, str, z2), dj9Var, "library");
                if (objE != jm1Var) {
                    objE = dj9Var;
                }
                if (objE != jm1Var) {
                    it = it2;
                    v2aVar = v2aVar4;
                    z = z2;
                    v2aVar2 = v2aVar3;
                    xb8Var = xb8Var2;
                    if (!z) {
                        if (xb8Var.k != null) {
                            String str2 = xb8Var.a;
                            this.o0 = im1Var;
                            this.i0 = v2aVar;
                            this.j0 = v2aVar2;
                            this.k0 = it;
                            this.l0 = xb8Var;
                            this.n0 = (byte) 2;
                        }
                    }
                    tg7Var = dj9Var;
                    it2 = it;
                    v2aVar3 = v2aVar2;
                    v2aVar4 = v2aVar;
                    thA = ug7.a(tg7Var);
                    if (thA != null) {
                    }
                    if (it2.hasNext()) {
                    }
                }
            } else {
                it = it2;
                v2aVar = v2aVar4;
                v2aVar2 = v2aVar3;
                xb8Var = xb8Var2;
                if (!z2) {
                }
                tg7Var = dj9Var;
                it2 = it;
                v2aVar3 = v2aVar2;
                v2aVar4 = v2aVar;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                if (it2.hasNext()) {
                }
            }
            return jm1Var;
        }
        return dj9Var;
    }
}
