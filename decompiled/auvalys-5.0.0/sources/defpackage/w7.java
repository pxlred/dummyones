package defpackage;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Context k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7(Context context, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 2:
                ((w7) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 3:
                ((w7) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((w7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                w7 w7Var = new w7(this.k0, ek1Var, (byte) 0);
                w7Var.j0 = obj;
                return w7Var;
            case 1:
                w7 w7Var2 = new w7(this.k0, ek1Var, (byte) 1);
                w7Var2.j0 = obj;
                return w7Var2;
            case 2:
                w7 w7Var3 = new w7(this.k0, ek1Var, (byte) 2);
                w7Var3.j0 = obj;
                return w7Var3;
            case 3:
                w7 w7Var4 = new w7(this.k0, ek1Var, (byte) 3);
                w7Var4.j0 = obj;
                return w7Var4;
            case 4:
                w7 w7Var5 = new w7(this.k0, ek1Var, (byte) 4);
                w7Var5.j0 = obj;
                return w7Var5;
            case 5:
                w7 w7Var6 = new w7(this.k0, ek1Var, (byte) 5);
                w7Var6.j0 = obj;
                return w7Var6;
            default:
                w7 w7Var7 = new w7(this.k0, ek1Var, (byte) 6);
                w7Var7.j0 = obj;
                return w7Var7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        Object tg7Var4;
        Object tg7Var5;
        Object tg7Var6;
        List list;
        Object tg7Var7;
        Object tg7Var8;
        st4 st4Var;
        Object tg7Var9;
        Object tg7Var10;
        Object tg7Var11;
        String string = null;
        string = null;
        string = null;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                b8 b8Var = b8.a;
                File file = new File(b8.b(this.k0), "device.json");
                try {
                    tg7Var = file.isFile() ? kp2.A0(file, cx0.a) : null;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                boolean z = tg7Var instanceof tg7;
                Object obj2 = tg7Var;
                if (z) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str != null) {
                    try {
                        tg7Var2 = ((t7) b8.b.b(t7.Companion.serializer(), str)).a;
                    } catch (Throwable th2) {
                        tg7Var2 = new tg7(th2);
                    }
                    boolean z2 = tg7Var2 instanceof tg7;
                    Object obj3 = tg7Var2;
                    if (z2) {
                        obj3 = null;
                    }
                    String str2 = (String) obj3;
                    if (str2 != null && !rp8.e0(str2)) {
                        string = str2;
                    }
                }
                if (string == null) {
                    string = UUID.randomUUID().toString();
                    p34 p34Var = b8.b;
                    w44 w44VarSerializer = t7.Companion.serializer();
                    string.getClass();
                    t.A(file, p34Var.c(w44VarSerializer, new t7(string)));
                }
                b8 b8Var2 = b8.a;
                b8.g = string;
                return string;
            case 1:
                x32.R(obj);
                b8 b8Var3 = b8.a;
                File file2 = new File(b8.b(this.k0), "pending.json");
                try {
                    tg7Var3 = file2.isFile() ? kp2.A0(file2, cx0.a) : null;
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                boolean z3 = tg7Var3 instanceof tg7;
                Object obj4 = tg7Var3;
                if (z3) {
                    obj4 = null;
                }
                String str3 = (String) obj4;
                if (str3 == null) {
                    return null;
                }
                try {
                    tg7Var4 = (wa6) b8.b.b(wa6.Companion.serializer(), str3);
                } catch (Throwable th4) {
                    tg7Var4 = new tg7(th4);
                }
                return (wa6) (tg7Var4 instanceof tg7 ? null : tg7Var4);
            case 2:
                x32.R(obj);
                try {
                    jb.a.a(this.k0);
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 3:
                x32.R(obj);
                sj8 sj8Var = xt4.d;
                xt4 xt4Var = xt4.a;
                Context context = this.k0;
                File file3 = new File(xt4.b(context), "blocked.json");
                try {
                    tg7Var5 = file3.isFile() ? kp2.A0(file3, cx0.a) : null;
                } catch (Throwable th5) {
                    tg7Var5 = new tg7(th5);
                }
                boolean z4 = tg7Var5 instanceof tg7;
                Object obj5 = tg7Var5;
                if (z4) {
                    obj5 = null;
                }
                String str4 = (String) obj5;
                if (str4 != null) {
                    try {
                        p34 p34Var2 = yo4.a;
                        w44 w44VarSerializer2 = pt4.Companion.serializer();
                        w44VarSerializer2.getClass();
                        tg7Var6 = (List) p34Var2.b(new ht(w44VarSerializer2), str4);
                    } catch (Throwable th6) {
                        tg7Var6 = new tg7(th6);
                    }
                    if (tg7Var6 instanceof tg7) {
                        tg7Var6 = null;
                    }
                    list = (List) tg7Var6;
                } else {
                    list = null;
                }
                if (list == null) {
                    list = ge2.X;
                }
                sj8Var.getClass();
                sj8Var.n(null, list);
                sj8 sj8Var2 = xt4.f;
                xt4 xt4Var2 = xt4.a;
                File file4 = new File(xt4.b(context), "state.json");
                try {
                    tg7Var7 = file4.isFile() ? kp2.A0(file4, cx0.a) : null;
                } catch (Throwable th7) {
                    tg7Var7 = new tg7(th7);
                }
                boolean z5 = tg7Var7 instanceof tg7;
                Object obj6 = tg7Var7;
                if (z5) {
                    obj6 = null;
                }
                String str5 = (String) obj6;
                if (str5 != null) {
                    try {
                        tg7Var8 = (st4) yo4.a.b(st4.Companion.serializer(), str5);
                    } catch (Throwable th8) {
                        tg7Var8 = new tg7(th8);
                    }
                    if (tg7Var8 instanceof tg7) {
                        tg7Var8 = null;
                    }
                    st4Var = (st4) tg7Var8;
                    if (st4Var == null) {
                        st4Var = new st4();
                    }
                }
                sj8Var2.getClass();
                sj8Var2.n(null, st4Var);
                return dj9.a;
            case 4:
                x32.R(obj);
                Context context2 = this.k0;
                try {
                    xt4 xt4Var3 = xt4.a;
                    tg7Var9 = Boolean.valueOf(kp2.w0(xt4.b(context2)));
                } catch (Throwable th9) {
                    tg7Var9 = new tg7(th9);
                }
                return new ug7(tg7Var9);
            case 5:
                x32.R(obj);
                try {
                    tg7Var10 = Boolean.valueOf(kp2.w0(new File(this.k0.getFilesDir(), "social")));
                } catch (Throwable th10) {
                    tg7Var10 = new tg7(th10);
                }
                return new ug7(tg7Var10);
            default:
                x32.R(obj);
                Context context3 = this.k0;
                try {
                    qb8 qb8Var = qb8.a;
                    Context applicationContext = context3.getApplicationContext();
                    applicationContext.getClass();
                    tg7Var11 = qb8Var.d(applicationContext);
                } catch (Throwable th11) {
                    tg7Var11 = new tg7(th11);
                }
                return new ug7(tg7Var11);
        }
    }
}
