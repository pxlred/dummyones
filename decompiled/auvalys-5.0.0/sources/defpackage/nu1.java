package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nu1 {
    public long a;
    public final zz b;
    public final ew0 c;
    public final /* synthetic */ ou1 d;

    public nu1(ou1 ou1Var, zz zzVar, ew0 ew0Var, long j) {
        this.d = ou1Var;
        this.b = zzVar;
        this.a = j;
        this.c = ew0Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        w02.A(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
