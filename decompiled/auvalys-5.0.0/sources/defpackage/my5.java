package defpackage;

import android.graphics.Bitmap;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class my5 implements je0, ps, wo9 {
    public static final byte[] i0 = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
    public static final byte[] j0 = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    public final /* synthetic */ byte X;
    public int Y;
    public int Z;
    public Object h0;

    public my5(vn5 vn5Var, jx2 jx2Var) {
        this.X = (byte) 1;
        i86 i86Var = vn5Var.Z;
        this.h0 = i86Var;
        i86Var.N(12);
        int iE = i86Var.E();
        if ("audio/raw".equals(jx2Var.o)) {
            int iR = ao9.r(jx2Var.I) * jx2Var.G;
            if (iE % iR != 0) {
                r55.p0("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iR + ", stsz sample size: " + iE);
                iE = iR;
            }
        }
        this.Y = iE == 0 ? -1 : iE;
        this.Z = i86Var.E();
    }

    public static void s(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        byteBuffer.put(ut8.h(i2));
    }

    @Override // defpackage.uo9
    public wo A(long j, wo woVar, wo woVar2, wo woVar3) {
        return ((aj0) this.h0).A(j, woVar, woVar2, woVar3);
    }

    @Override // defpackage.ps
    public void a(int i, Object obj) {
        ((ps) this.h0).a(i + (this.Z == 0 ? this.Y : 0), obj);
    }

    @Override // defpackage.ps
    public void d(Object obj) {
        this.Z++;
        ((ps) this.h0).d(obj);
    }

    @Override // defpackage.ps
    public void e() {
        ((ps) this.h0).e();
    }

    @Override // defpackage.ps
    public void f(int i, int i2, int i3) {
        int i4 = this.Z == 0 ? this.Y : 0;
        ((ps) this.h0).f(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.ps
    public void g(int i, int i2) {
        ((ps) this.h0).g(i + (this.Z == 0 ? this.Y : 0), i2);
    }

    @Override // defpackage.je0
    public int h() {
        return this.Y;
    }

    @Override // defpackage.ps
    public void i() {
        if (this.Z <= 0) {
            pf1.a("OffsetApplier up called with no corresponding down");
        }
        this.Z--;
        ((ps) this.h0).i();
    }

    @Override // defpackage.ps
    public void j(int i, Object obj) {
        ((ps) this.h0).j(i + (this.Z == 0 ? this.Y : 0), obj);
    }

    @Override // defpackage.uo9
    public wo k(long j, wo woVar, wo woVar2, wo woVar3) {
        return ((aj0) this.h0).k(j, woVar, woVar2, woVar3);
    }

    @Override // defpackage.ps
    public Object m() {
        return ((ps) this.h0).m();
    }

    @Override // defpackage.ps
    public void n(v13 v13Var, Object obj) {
        ((ps) this.h0).n(v13Var, obj);
    }

    @Override // defpackage.je0
    public int o() {
        return this.Z;
    }

    @Override // defpackage.je0
    public int p() {
        int i = this.Y;
        return i == -1 ? ((i86) this.h0).E() : i;
    }

    public byte q(int i, int i2) {
        return ((byte[][]) this.h0)[i2][i];
    }

    public void r(int i, int i2, int i3) {
        ((byte[][]) this.h0)[i2][i] = (byte) i3;
    }

    public String toString() {
        switch (this.X) {
            case 2:
                int i = this.Y;
                int i2 = this.Z;
                StringBuilder sb = new StringBuilder((i * 2 * i2) + 2);
                for (int i3 = 0; i3 < i2; i3++) {
                    byte[] bArr = ((byte[][]) this.h0)[i3];
                    for (int i4 = 0; i4 < i; i4++) {
                        byte b = bArr[i4];
                        if (b == 0) {
                            sb.append(" 0");
                        } else if (b != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.wo9
    public int x() {
        return this.Z;
    }

    @Override // defpackage.wo9
    public int z() {
        return this.Y;
    }

    public my5(int i, int i2, byte b) {
        this.X = b;
        switch (b) {
            case 4:
                this.h0 = null;
                this.Y = i;
                int i3 = i2 & 7;
                this.Z = i3 == 0 ? 8 : i3;
                break;
            default:
                this.h0 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
                this.Y = i;
                this.Z = i2;
                break;
        }
    }

    public my5(fc5 fc5Var, int i, int i2) {
        this.X = (byte) 7;
        this.h0 = fc5Var;
        this.Y = i;
        this.Z = i2;
    }

    public my5(Bitmap bitmap, int i, int i2) {
        this.X = (byte) 6;
        bitmap.getClass();
        this.h0 = bitmap;
        this.Y = i;
        this.Z = i2;
    }

    public my5(byte b) {
        this.X = b;
        switch (b) {
            case 4:
                this.h0 = new my5[256];
                this.Y = 0;
                this.Z = 0;
                break;
        }
    }

    public my5(ps psVar, int i) {
        this.X = (byte) 5;
        this.h0 = psVar;
        this.Y = i;
    }

    public my5(int i, int i2, dc2 dc2Var) {
        this.X = (byte) 9;
        this.Y = i;
        this.Z = i2;
        this.h0 = new aj0(new hs2(i, i2, dc2Var));
    }

    public /* synthetic */ my5(byte b, int i, int i2, Object obj) {
        this.X = b;
        this.Y = i;
        this.Z = i2;
        this.h0 = obj;
    }
}
