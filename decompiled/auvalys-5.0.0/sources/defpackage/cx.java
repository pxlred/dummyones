package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cx implements go2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ cx(byte b) {
        this.a = b;
    }

    @Override // defpackage.go2
    public final ho2 a(Object obj, j26 j26Var, p77 p77Var) {
        byte b = 0;
        byte b2 = 1;
        byte b3 = 2;
        switch (this.a) {
            case 0:
                el9 el9Var = (el9) obj;
                Bitmap.Config[] configArr = fo9.a;
                if (tt3.o0(el9Var.c, "file") && tt3.o0(i81.L0(ym8.o(el9Var)), "android_asset")) {
                    return new dx(el9Var, j26Var, b);
                }
                return null;
            case 1:
                return new ic0((Bitmap) obj);
            case 2:
                return new jh0((byte[]) obj, j26Var, b);
            case 3:
                return new jh0((ByteBuffer) obj, j26Var, b2);
            case 4:
                el9 el9Var2 = (el9) obj;
                if (tt3.o0(el9Var2.c, "content")) {
                    return new dx(el9Var2, j26Var, b2);
                }
                return null;
            case 5:
                el9 el9Var3 = (el9) obj;
                if (tt3.o0(el9Var3.c, "data")) {
                    return new dx(el9Var3, j26Var, b3);
                }
                return null;
            case 6:
                return new jh0((Drawable) obj, j26Var, b3);
            case 7:
                el9 el9Var4 = (el9) obj;
                String str = el9Var4.c;
                if ((str != null && !str.equals("file")) || el9Var4.e == null) {
                    return null;
                }
                Bitmap.Config[] configArr2 = fo9.a;
                if (tt3.o0(el9Var4.c, "file") && tt3.o0(i81.L0(ym8.o(el9Var4)), "android_asset")) {
                    return null;
                }
                return new dx(el9Var4, j26Var, (byte) 3);
            case 8:
                el9 el9Var5 = (el9) obj;
                if (tt3.o0(el9Var5.c, "jar:file")) {
                    return new dx(el9Var5, j26Var, (byte) 4);
                }
                return null;
            default:
                el9 el9Var6 = (el9) obj;
                if (tt3.o0(el9Var6.c, "android.resource")) {
                    return new dx(el9Var6, j26Var, (byte) 5);
                }
                return null;
        }
    }
}
