package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jh0 implements ho2 {
    public final /* synthetic */ byte a;
    public final j26 b;
    public final Object c;

    public /* synthetic */ jh0(Object obj, j26 j26Var, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j26Var;
    }

    @Override // defpackage.ho2
    public final Object a(we2 we2Var) {
        byte b = this.a;
        zr1 zr1Var = zr1.Y;
        Object obj = this.c;
        j26 j26Var = this.b;
        switch (b) {
            case 0:
                tf0 tf0Var = new tf0();
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                tf0Var.g0(bArr.length, bArr);
                return new ee8(new ge8(tf0Var, j26Var.f, null), null, zr1Var);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                return new ee8(new ge8(new a77(new qh0(byteBuffer)), j26Var.f, new uh0(byteBuffer)), null, zr1Var);
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = fo9.a;
                boolean z = bitmapDrawable instanceof VectorDrawable;
                if (z) {
                    bitmapDrawable = new BitmapDrawable(j26Var.a.getResources(), w22.q(bitmapDrawable, bl3.b(j26Var), j26Var.b, j26Var.c, (e68) y12.X(j26Var, al3.b), j26Var.d == nt6.Y));
                }
                return new yj3(q42.l(bitmapDrawable), z, zr1Var);
        }
    }
}
