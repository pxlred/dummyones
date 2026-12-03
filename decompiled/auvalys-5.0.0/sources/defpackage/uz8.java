package defpackage;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uz8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ long l0;
    public final /* synthetic */ String m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz8(Context context, long j, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.l0 = j;
        this.m0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((uz8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                uz8 uz8Var = new uz8(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
                uz8Var.j0 = obj;
                return uz8Var;
            default:
                uz8 uz8Var2 = new uz8(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
                uz8Var2.j0 = obj;
                return uz8Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        Object tg7Var = dj9.a;
        String str = this.m0;
        long j = this.l0;
        Context context = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                try {
                    y29 y29Var = new y29(str, j);
                    context.getClass();
                    t.A(new File(new File(context.getFilesDir(), "temu"), "upload.json"), z09.a.c(y29.Companion.serializer(), y29Var));
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                return new ug7(tg7Var);
            default:
                x32.R(obj);
                try {
                    y29 y29Var2 = new y29(str, j);
                    context.getClass();
                    t.A(new File(new File(context.getFilesDir(), "temu"), "upload.json"), z09.a.c(y29.Companion.serializer(), y29Var2));
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                return new ug7(tg7Var);
        }
    }
}
