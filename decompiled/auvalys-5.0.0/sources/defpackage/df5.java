package defpackage;

import ai.onnxruntime.OrtProviderOptions;
import ai.onnxruntime.providers.OrtCUDAProviderOptions;
import ai.onnxruntime.providers.OrtTensorRTProviderOptions;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class df5 implements ui1, pf5, li3, gn2, p20, OrtProviderOptions.OrtProviderSupplier, j95, e23, d43 {
    public final /* synthetic */ byte X;

    public /* synthetic */ df5(String str, hc5 hc5Var) {
        this.X = (byte) 2;
    }

    public static /* synthetic */ void b() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void d(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void j(String str, int i, Object obj, long j) {
        throw new IllegalArgumentException(str + i + obj + j);
    }

    public static /* synthetic */ void k(String str, int i, Object obj, Object obj2) {
        throw new IllegalStateException(str + i + obj + obj2);
    }

    public static /* synthetic */ void l(String str, Object obj) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void p(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void q(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void r(String str, Object obj) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void s(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void t(String str, Object obj) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void u(String str, Object obj) {
        throw new IllegalArgumentException(str + obj);
    }

    @Override // defpackage.d43, defpackage.yq9
    public void a(vq9 vq9Var) {
        r55.N("QueuingGlShaderProgram", "Exception caught by default QueuingGlShaderProgram errorListener.", vq9Var);
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        jj6 jj6Var = (jj6) obj;
        switch (this.X) {
            case 0:
                jj6Var.c();
                break;
            default:
                jj6Var.t();
                break;
        }
    }

    @Override // defpackage.e23
    public Object apply(Object obj) {
        return yv6.b;
    }

    @Override // defpackage.p20
    public void c(sk7 sk7Var, kg7 kg7Var) {
        kg7Var.getClass();
    }

    @Override // ai.onnxruntime.OrtProviderOptions.OrtProviderSupplier
    public long create() {
        switch (this.X) {
            case 16:
                return OrtCUDAProviderOptions.lambda$new$0();
            default:
                return OrtTensorRTProviderOptions.lambda$new$0();
        }
    }

    @Override // defpackage.j95
    public List e(String str, boolean z, boolean z2) {
        byte b = 8;
        switch (this.X) {
            case 24:
                str.getClass();
                List listE = o95.e(str, z, z2);
                listE.getClass();
                return x32.c ? i81.k1(listE, new sg5(b)) : listE;
            default:
                str.getClass();
                List listE2 = o95.e(str, z, z2);
                listE2.getClass();
                if (x32.c) {
                    listE2 = i81.k1(listE2, new sg5(b));
                }
                return (str.hashCode() == 1504619009 && str.equals("audio/flac")) ? i81.k1(listE2, new sg5((byte) 7)) : listE2;
        }
    }

    @Override // defpackage.gn2
    public dn2[] f() {
        switch (this.X) {
            case 6:
                return new dn2[]{new yn5(hr8.J, 16)};
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new dn2[]{new ly5()};
            default:
                return new dn2[]{new f07()};
        }
    }

    @Override // defpackage.li3
    public boolean g(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        switch (this.X) {
            case 2:
                return tc5Var.v(md5Var);
            default:
                gg6 gg6Var = tc5Var.e;
                tc5Var.C(md5Var);
                gg6Var.getClass();
                return new tl3(new uy7(-6));
        }
    }

    public /* synthetic */ df5(Object obj, byte b) {
        this.X = b;
    }

    public /* synthetic */ df5(byte b) {
        this.X = b;
    }
}
