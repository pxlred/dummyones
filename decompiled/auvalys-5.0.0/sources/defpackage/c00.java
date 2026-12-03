package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface c00 {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean c();

    boolean d();

    ByteBuffer e();

    void f(a00 a00Var);

    void g(ByteBuffer byteBuffer);

    zz h(zz zzVar);

    void i();

    void reset();

    default long j(long j) {
        return j;
    }
}
