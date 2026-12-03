package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lh9 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final aj0 b;
    public volatile int c = 0;

    public lh9(aj0 aj0Var, int i) {
        this.b = aj0Var;
        this.a = i;
    }

    public final int a(int i) {
        pi5 pi5VarB = b();
        int iA = pi5VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) pi5VarB.h0;
        int i2 = iA + pi5VarB.X;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final pi5 b() {
        ThreadLocal threadLocal = d;
        pi5 pi5Var = (pi5) threadLocal.get();
        if (pi5Var == null) {
            pi5Var = new pi5();
            threadLocal.set(pi5Var);
        }
        qi5 qi5Var = (qi5) this.b.X;
        int iA = qi5Var.a(6);
        if (iA != 0) {
            int i = iA + qi5Var.X;
            int i2 = (this.a * 4) + ((ByteBuffer) qi5Var.h0).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) qi5Var.h0).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) qi5Var.h0;
            pi5Var.h0 = byteBuffer;
            if (byteBuffer != null) {
                pi5Var.X = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                pi5Var.Y = i4;
                pi5Var.Z = ((ByteBuffer) pi5Var.h0).getShort(i4);
                return pi5Var;
            }
            pi5Var.X = 0;
            pi5Var.Y = 0;
            pi5Var.Z = 0;
        }
        return pi5Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        pi5 pi5VarB = b();
        int iA = pi5VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) pi5VarB.h0).getInt(iA + pi5VarB.X) : 0));
        sb.append(", codepoints:");
        pi5 pi5VarB2 = b();
        int iA2 = pi5VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + pi5VarB2.X;
            i = ((ByteBuffer) pi5VarB2.h0).getInt(((ByteBuffer) pi5VarB2.h0).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
