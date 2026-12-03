package defpackage;

import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jk implements h13 {
    public static final jk Y = new jk(0);
    public static final jk Z = new jk(1);
    public static final jk h0 = new jk(2);
    public static final jk i0 = new jk(3);
    public static final jk j0 = new jk(4);
    public static final jk k0 = new jk(5);
    public static final jk l0 = new jk(6);
    public static final jk m0 = new jk(7);
    public static final jk n0 = new jk(8);
    public static final jk o0 = new jk(9);
    public static final jk p0 = new jk(10);
    public static final jk q0 = new jk(11);
    public static final jk r0 = new jk(12);
    public final /* synthetic */ byte X;

    public /* synthetic */ jk(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return dj9Var;
            case 1:
                long jB = p81.b(((p81) obj).a, l91.x);
                return new vo(p81.d(jB), p81.h(jB), p81.g(jB), p81.e(jB));
            case 2:
                float[] fArr = ((l75) obj).a;
                return dj9Var;
            case 3:
                float[] fArr2 = ((l75) obj).a;
                return dj9Var;
            case 4:
                return Boolean.valueOf(obj instanceof oc9);
            case 5:
                ((Number) obj).intValue();
                return null;
            case 6:
                ((Number) obj).intValue();
                return null;
            case 7:
                ((Number) obj).intValue();
                return null;
            case 8:
                return Boolean.valueOf(obj instanceof oc9);
            case 9:
                if (tt3.o0(obj, Boolean.FALSE)) {
                    return new p81(k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u));
                }
                obj.getClass();
                return new p81(((Integer) obj).intValue() << 32);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                Throwable th = (Throwable) obj;
                if (th != null && !(th instanceof CancellationException) && o32.P(6, "CXCP")) {
                    Log.e("CXCP", "Surface setup error!", th);
                }
                return dj9Var;
            default:
                return null;
        }
    }
}
