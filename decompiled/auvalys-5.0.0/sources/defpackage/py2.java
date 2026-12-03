package defpackage;

import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class py2 implements Closeable {
    public final DataOutputStream X;
    public long Y;
    public final ArrayList Z;
    public final ArrayList h0;
    public final ArrayList i0;
    public boolean j0;

    public py2(File file) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file), 65536));
        this.X = dataOutputStream;
        this.Z = new ArrayList();
        this.h0 = new ArrayList();
        this.i0 = new ArrayList();
        dataOutputStream.write(st3.j);
        this.Y = 5L;
    }

    public static void d(py2 py2Var, long j, byte[] bArr) throws IOException {
        int length = bArr.length;
        ArrayList arrayList = py2Var.Z;
        if (py2Var.j0) {
            qi0.p("closed");
            return;
        }
        if (!arrayList.isEmpty() && j < ((Number) i81.R0(arrayList)).longValue()) {
            qi0.n("times must not go backwards");
            return;
        }
        py2Var.X.write(bArr, 0, length);
        arrayList.add(Long.valueOf(j));
        py2Var.h0.add(Long.valueOf(py2Var.Y));
        py2Var.i0.add(Integer.valueOf(length));
        py2Var.Y += length;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.j0) {
            return;
        }
        this.j0 = true;
        long j = this.Y;
        ArrayList arrayList = this.Z;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate((arrayList.size() * 20) + 16).order(ByteOrder.LITTLE_ENDIAN);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            obj.getClass();
            byteBufferOrder.putLong(((Number) obj).longValue());
            Object obj2 = this.h0.get(i);
            obj2.getClass();
            byteBufferOrder.putLong(((Number) obj2).longValue());
            Object obj3 = this.i0.get(i);
            obj3.getClass();
            byteBufferOrder.putInt(((Number) obj3).intValue());
        }
        byteBufferOrder.putLong(j);
        byteBufferOrder.putInt(arrayList.size());
        byteBufferOrder.put(st3.k);
        byte[] bArrArray = byteBufferOrder.array();
        int iPosition = byteBufferOrder.position();
        DataOutputStream dataOutputStream = this.X;
        dataOutputStream.write(bArrArray, 0, iPosition);
        dataOutputStream.close();
    }
}
