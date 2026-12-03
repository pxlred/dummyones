package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface b95 {
    void A(ArrayList arrayList);

    void B(t95 t95Var, Handler handler);

    void D(ArrayList arrayList);

    void a();

    MediaFormat d();

    void f(Bundle bundle);

    void flush();

    void g(int i, eq1 eq1Var, long j, int i2);

    void h(int i, int i2, int i3, long j);

    void j(int i);

    default boolean k(cj4 cj4Var) {
        return false;
    }

    default void l(vp2 vp2Var) throws p32 {
        vp2Var.run();
    }

    void n();

    void o(int i, long j);

    int p();

    int r(MediaCodec.BufferInfo bufferInfo);

    void t(int i);

    ByteBuffer v(int i);

    void w(Surface surface);

    ByteBuffer x(int i);
}
