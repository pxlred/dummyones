package defpackage;

import android.content.Context;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ob8 extends c95 {
    public final td8 b2;
    public final k12 c2;
    public final LinkedHashMap d2;
    public long e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob8(Context context, a95 a95Var, j95 j95Var, boolean z, Handler handler, yk2 yk2Var, o00 o00Var, td8 td8Var, k12 k12Var) {
        super(context, a95Var, j95Var, z, handler, yk2Var, o00Var);
        context.getClass();
        this.b2 = td8Var;
        this.c2 = k12Var;
        this.d2 = new LinkedHashMap();
        this.e2 = Long.MIN_VALUE;
    }

    @Override // defpackage.c95, defpackage.i95
    public final boolean m0(long j, long j2, b95 b95Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, jx2 jx2Var) {
        jx2Var.getClass();
        long j4 = this.B1.c;
        if (j4 != this.e2) {
            this.e2 = j4;
            td8 td8Var = this.b2;
            td8Var.o = (String) this.d2.get(Long.valueOf(j4));
            td8Var.p = true;
        }
        return super.m0(j, j2, b95Var, byteBuffer, i, i2, i3, j3, z, z2, jx2Var);
    }

    @Override // defpackage.c95, defpackage.ha0
    public final void p(boolean z, boolean z2) {
        super.p(z, z2);
        this.e2 = Long.MIN_VALUE;
    }

    @Override // defpackage.i95, defpackage.ha0
    public final void w(jx2[] jx2VarArr, long j, long j2, tf5 tf5Var) {
        super.w(jx2VarArr, j, j2, tf5Var);
        Long lValueOf = Long.valueOf(j2);
        String str = (String) this.c2.a.get(Long.valueOf(tf5Var.d));
        LinkedHashMap linkedHashMap = this.d2;
        linkedHashMap.put(lValueOf, str);
        while (linkedHashMap.size() > 16) {
            Set setKeySet = linkedHashMap.keySet();
            setKeySet.getClass();
            linkedHashMap.remove(i81.I0(setKeySet));
        }
    }
}
