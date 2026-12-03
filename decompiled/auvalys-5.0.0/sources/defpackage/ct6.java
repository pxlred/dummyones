package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ct6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Bitmap j0;
    public final /* synthetic */ mr6 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ct6(Bitmap bitmap, mr6 mr6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = bitmap;
        this.k0 = mr6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws IOException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((ct6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((ct6) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        mr6 mr6Var = this.k0;
        Bitmap bitmap = this.j0;
        switch (b) {
            case 0:
                return new ct6(bitmap, mr6Var, ek1Var, (byte) 0);
            default:
                return new ct6(bitmap, mr6Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        byte[] bArrArray;
        byte[] bArrArray2;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        mr6 mr6Var = this.k0;
        int i = 0;
        Bitmap bitmap = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getHeight() * bitmap.getRowBytes());
                bitmap.copyPixelsToBuffer(byteBufferAllocate);
                if (bitmap.getRowBytes() == bitmap.getWidth()) {
                    bArrArray = byteBufferAllocate.array();
                } else {
                    byte[] bArr = new byte[bitmap.getHeight() * bitmap.getWidth()];
                    int height = bitmap.getHeight();
                    while (i < height) {
                        System.arraycopy(byteBufferAllocate.array(), bitmap.getRowBytes() * i, bArr, bitmap.getWidth() * i, bitmap.getWidth());
                        i++;
                    }
                    bArrArray = bArr;
                }
                File fileB = mr6Var.b();
                int width = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                bArrArray.getClass();
                rr5.z0(fileB, new hm8(bArrArray, width, height2));
                break;
            default:
                x32.R(obj);
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bitmap.getHeight() * bitmap.getRowBytes());
                bitmap.copyPixelsToBuffer(byteBufferAllocate2);
                if (bitmap.getRowBytes() == bitmap.getWidth()) {
                    bArrArray2 = byteBufferAllocate2.array();
                } else {
                    byte[] bArr2 = new byte[bitmap.getHeight() * bitmap.getWidth()];
                    int height3 = bitmap.getHeight();
                    while (i < height3) {
                        System.arraycopy(byteBufferAllocate2.array(), bitmap.getRowBytes() * i, bArr2, bitmap.getWidth() * i, bitmap.getWidth());
                        i++;
                    }
                    bArrArray2 = bArr2;
                }
                File fileB2 = mr6Var.b();
                int width2 = bitmap.getWidth();
                int height4 = bitmap.getHeight();
                bArrArray2.getClass();
                rr5.z0(fileB2, new hm8(bArrArray2, width2, height4));
                break;
        }
        return dj9Var;
    }
}
