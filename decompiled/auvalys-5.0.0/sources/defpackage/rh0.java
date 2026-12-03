package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rh0 {
    public final int a;
    public final int b;
    public final ByteBuffer c;

    public rh0(ByteBuffer byteBuffer, int i, int i2) {
        w02.A(byteBuffer.capacity() == (i * i2) * 4);
        this.a = i;
        this.b = i2;
        this.c = byteBuffer;
    }
}
