package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d29 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ ArrayList l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d29(Context context, ArrayList arrayList, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.l0 = arrayList;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((d29) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ArrayList arrayList = this.l0;
        Context context = this.k0;
        switch (b) {
            case 0:
                d29 d29Var = new d29(context, arrayList, ek1Var, (byte) 0);
                d29Var.j0 = obj;
                return d29Var;
            default:
                d29 d29Var2 = new d29(context, arrayList, ek1Var, (byte) 1);
                d29Var2.j0 = obj;
                return d29Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        Object tg7Var = dj9.a;
        ArrayList arrayList = this.l0;
        Context context = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                try {
                    context.getClass();
                    t.A(new File(new File(context.getFilesDir(), "temu"), "list.json"), z09.a.c(y09.Companion.serializer(), new y09(arrayList)));
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                return new ug7(tg7Var);
            default:
                x32.R(obj);
                try {
                    context.getClass();
                    t.A(new File(new File(context.getFilesDir(), "temu"), "list.json"), z09.a.c(y09.Companion.serializer(), new y09(arrayList)));
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                return new ug7(tg7Var);
        }
    }
}
