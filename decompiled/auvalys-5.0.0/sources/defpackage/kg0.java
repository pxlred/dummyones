package defpackage;

import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface kg0 extends c68, WritableByteChannel {
    kg0 Q(String str);

    kg0 V(ci0 ci0Var);

    kg0 W(long j);

    tf0 c();

    @Override // defpackage.c68, java.io.Flushable
    void flush();

    kg0 o();

    kg0 write(byte[] bArr);

    kg0 writeByte(int i);

    kg0 writeInt(int i);

    kg0 writeShort(int i);
}
