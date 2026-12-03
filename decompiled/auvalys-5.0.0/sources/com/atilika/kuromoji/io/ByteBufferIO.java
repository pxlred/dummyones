package com.atilika.kuromoji.io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ByteBufferIO {
    public static ByteBuffer read(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(inputStream));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(dataInputStream.readInt());
        Channels.newChannel(dataInputStream).read(byteBufferAllocate);
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }

    public static void write(OutputStream outputStream, ByteBuffer byteBuffer) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(outputStream));
        dataOutputStream.writeInt(byteBuffer.position());
        byteBuffer.flip();
        Channels.newChannel(dataOutputStream).write(byteBuffer);
        dataOutputStream.flush();
    }
}
