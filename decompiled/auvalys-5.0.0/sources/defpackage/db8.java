package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class db8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public final /* synthetic */ hb8 j0;
    public final /* synthetic */ Context k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db8(hb8 hb8Var, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = hb8Var;
        this.k0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((db8) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            default:
                return ((db8) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new db8(this.k0, this.j0, ek1Var);
            default:
                return new db8(this.j0, this.k0, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object objD;
        Object tg7Var2;
        Object tg7Var3;
        byte b = this.i0;
        hb8 hb8Var = this.j0;
        Context context = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                fb8 fb8Var = fb8.a;
                File file = new File(new File(context.getFilesDir(), "social"), "identity.json");
                hb8Var.getClass();
                t.A(file, fb8.b.c(ya8.Companion.serializer(), new ya8(hb8Var.a, hb8Var.b, hb8Var.c, hb8Var.d, hb8Var.e, hb8Var.f, hb8Var.g)));
                return dj9.a;
            default:
                x32.R(obj);
                Object obj2 = null;
                if (hb8Var == null) {
                    objD = ge2.X;
                } else {
                    context.getClass();
                    p34 p34Var = z09.a;
                    File file2 = new File(new File(context.getFilesDir(), "temu"), "list.json");
                    try {
                        tg7Var = file2.isFile() ? kp2.A0(file2, cx0.a) : null;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (tg7Var instanceof tg7) {
                        tg7Var = null;
                    }
                    objD = z09.d((String) tg7Var);
                }
                Object obj3 = objD;
                context.getClass();
                p34 p34Var2 = z09.a;
                File file3 = new File(new File(context.getFilesDir(), "temu"), "summary.json");
                try {
                    tg7Var2 = file3.isFile() ? kp2.A0(file3, cx0.a) : null;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                String str = (String) tg7Var2;
                if (str != null && !rp8.e0(str)) {
                    try {
                        p34 p34Var3 = z09.a;
                        np8 np8Var = np8.a;
                        tg7Var3 = (Map) p34Var3.b(y76.j(b39.Companion.serializer()), str);
                    } catch (Throwable th3) {
                        tg7Var3 = new tg7(th3);
                    }
                    if (!(tg7Var3 instanceof tg7)) {
                        obj2 = tg7Var3;
                    }
                }
                Object obj4 = (Map) obj2;
                if (obj4 == null) {
                    obj4 = he2.X;
                }
                return new g76(obj3, obj4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db8(Context context, hb8 hb8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = context;
        this.j0 = hb8Var;
    }
}
