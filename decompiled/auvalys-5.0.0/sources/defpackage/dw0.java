package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dw0 extends s90 {
    public final SparseArray i = new SparseArray();

    @Override // defpackage.s90
    public final zz a(zz zzVar) throws b00 {
        if (!bi1.l(zzVar)) {
            throw new b00(zzVar);
        }
        ew0 ew0Var = (ew0) this.i.get(zzVar.b);
        if (ew0Var != null) {
            return ew0Var.e ? zz.e : new zz(zzVar.a, ew0Var.b, zzVar.c);
        }
        throw new b00("No mixing matrix for input channel count", zzVar);
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        ew0 ew0Var = (ew0) this.i.get(this.b.b);
        ew0Var.getClass();
        int iRemaining = byteBuffer.remaining() / this.b.d;
        ByteBuffer byteBufferN = n(this.c.d * iRemaining);
        bi1.D(byteBuffer, this.b, byteBufferN, this.c, ew0Var, iRemaining, false);
        byteBufferN.flip();
    }
}
