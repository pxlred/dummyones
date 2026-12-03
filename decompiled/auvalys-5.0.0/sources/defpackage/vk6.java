package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vk6 extends vt8 implements h13 {
    public v2a i0;
    public Iterator j0;
    public String k0;
    public int l0;
    public int m0;
    public byte n0;
    public final /* synthetic */ ArrayList o0;
    public final /* synthetic */ String p0;
    public final /* synthetic */ bq q0;
    public final /* synthetic */ String r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk6(ArrayList arrayList, String str, bq bqVar, String str2, ek1 ek1Var) {
        super(1, ek1Var);
        this.o0 = arrayList;
        this.p0 = str;
        this.q0 = bqVar;
        this.r0 = str2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        bq bqVar = this.q0;
        String str = this.r0;
        return new vk6(this.o0, this.p0, bqVar, str, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ae, code lost:
    
        if (r0 != r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b1, code lost:
    
        if (r14 != r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e A[PHI: r2 r7 r8 r9 r10
      0x007e: PHI (r2v6 int) = (r2v8 int), (r2v8 int), (r2v12 int) binds: [B:29:0x0066, B:31:0x007a, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r7v2 int) = (r7v4 int), (r7v4 int), (r7v7 int) binds: [B:29:0x0066, B:31:0x007a, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r8v1 java.lang.String) = (r8v4 java.lang.String), (r8v4 java.lang.String), (r8v8 java.lang.String) binds: [B:29:0x0066, B:31:0x007a, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r9v2 java.util.Iterator) = (r9v4 java.util.Iterator), (r9v4 java.util.Iterator), (r9v8 java.util.Iterator) binds: [B:29:0x0066, B:31:0x007a, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r10v1 v2a) = (r10v5 v2a), (r10v5 v2a), (r10v9 v2a) binds: [B:29:0x0066, B:31:0x007a, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00b5 -> B:41:0x00b2). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        v2a v2aVar;
        Iterator it;
        int i;
        v2a v2aVar2;
        Iterator it2;
        String str;
        Object tg7Var;
        v2a v2aVar3;
        String str2;
        int i2;
        Object objE;
        Throwable thA;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        byte b = this.n0;
        if (b == 0) {
            x32.R(obj);
            v2aVar = sd0.s;
            if (v2aVar == null || !v2aVar.d()) {
                v2aVar = null;
            }
            if (v2aVar != null) {
                it = this.o0.iterator();
                i = 0;
                v2aVar3 = v2aVar;
                if (!it.hasNext()) {
                }
                return jm1Var;
            }
            return dj9Var;
        }
        if (b == 1) {
            i = this.m0;
            i2 = this.l0;
            str2 = this.k0;
            it = this.j0;
            v2aVar3 = this.i0;
            x32.R(obj);
            int i3 = i;
            i = i2;
            str = str2;
            it2 = it;
            v2aVar2 = v2aVar3;
            il6 il6Var = il6.a;
            il6.j(this.p0);
            String str3 = this.r0;
            List listY = r55.Y(str);
            this.i0 = v2aVar2;
            this.j0 = it2;
            this.k0 = str;
            this.l0 = i;
            this.m0 = i3;
            this.n0 = (byte) 2;
            v2aVar2.getClass();
            objE = v2aVar2.e(this, new k2a(null, v2aVar2, str3, listY), dj9Var, "add to playlist");
            if (objE != jm1Var) {
            }
            v2aVar = v2aVar2;
            it = it2;
            thA = ug7.a(tg7Var);
            if (thA != null) {
            }
            v2aVar3 = v2aVar;
            if (!it.hasNext()) {
            }
            return jm1Var;
        }
        if (b != 2) {
            if (b == 3) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = this.l0;
        str = this.k0;
        it2 = this.j0;
        v2aVar2 = this.i0;
        try {
            x32.R(obj);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        tg7Var = dj9Var;
        v2aVar = v2aVar2;
        it = it2;
        thA = ug7.a(tg7Var);
        if (thA != null) {
            wl1.A("adding ", str, " on YouTube failed", "AuvalysPlaylists", thA);
        }
        v2aVar3 = v2aVar;
        if (!it.hasNext()) {
            i2 = i + 1;
            str2 = (String) it.next();
            if (i > 0) {
                this.i0 = v2aVar3;
                this.j0 = it;
                this.k0 = str2;
                this.l0 = i2;
                this.m0 = i;
                this.n0 = (byte) 1;
                if (s38.z0(500L, this) != jm1Var) {
                    int i32 = i;
                    i = i2;
                    str = str2;
                    it2 = it;
                    v2aVar2 = v2aVar3;
                    il6 il6Var2 = il6.a;
                    il6.j(this.p0);
                    String str32 = this.r0;
                    List listY2 = r55.Y(str);
                    this.i0 = v2aVar2;
                    this.j0 = it2;
                    this.k0 = str;
                    this.l0 = i;
                    this.m0 = i32;
                    this.n0 = (byte) 2;
                    v2aVar2.getClass();
                    objE = v2aVar2.e(this, new k2a(null, v2aVar2, str32, listY2), dj9Var, "add to playlist");
                    if (objE != jm1Var) {
                    }
                }
            }
            v2aVar = v2aVar2;
            it = it2;
            thA = ug7.a(tg7Var);
            if (thA != null) {
            }
            v2aVar3 = v2aVar;
            if (!it.hasNext()) {
                il6 il6Var3 = il6.a;
                bq bqVar = this.q0;
                String str4 = this.p0;
                String str5 = this.r0;
                this.i0 = null;
                this.j0 = null;
                this.k0 = null;
                this.n0 = (byte) 3;
                if (il6Var3.n(bqVar, str4, str5, this) != jm1Var) {
                    return dj9Var;
                }
            }
        }
        return jm1Var;
    }
}
