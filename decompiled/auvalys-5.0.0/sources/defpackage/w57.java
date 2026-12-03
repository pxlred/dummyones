package defpackage;

import java.io.IOException;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w57 implements e52, ui1, gn2 {
    public final /* synthetic */ byte X;

    public /* synthetic */ w57(byte b) {
        this.X = b;
    }

    public static /* synthetic */ void a() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void b(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void d(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void e(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void g(String str, Object obj) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6) {
        throw new IllegalArgumentException((str + obj + obj2 + i + obj3 + obj4 + obj5 + obj6 + ((Object) ".")).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void l(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void m() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void n(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void o(String str, Object obj) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    public static /* synthetic */ void p(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void q(String str, Object obj) throws IOException {
        throw new IOException(str + obj);
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        ((gn7) obj).b.a();
    }

    @Override // defpackage.gn2
    public dn2[] f() {
        switch (this.X) {
            case 14:
                ta9 ta9Var = new ta9(0L);
                xt2 xt2Var = fm3.Y;
                return new dn2[]{new ng9(1, hr8.J, ta9Var, new gv0(jd7.i0))};
            default:
                return new dn2[]{new sw9()};
        }
    }

    @Override // defpackage.e52
    public double c(double d) {
        return d;
    }
}
