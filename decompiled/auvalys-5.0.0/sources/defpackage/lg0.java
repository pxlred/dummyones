package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface lg0 extends zd8, ReadableByteChannel {
    InputStream A0();

    void B0(tf0 tf0Var, long j);

    String D(long j);

    long J(kg0 kg0Var);

    String U(Charset charset);

    boolean Z(long j);

    tf0 c();

    String d0();

    ci0 m(long j);

    a77 peek();

    byte[] r();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j);

    int v(i26 i26Var);

    void v0(long j);

    long y0();

    String z();
}
