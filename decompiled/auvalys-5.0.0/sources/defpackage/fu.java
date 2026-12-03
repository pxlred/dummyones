package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.function.BiFunction;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fu implements BiFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ fu(byte b) {
        this.a = b;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return (Float) hu.l0.l(obj, obj2);
            case 1:
                return (Float) ju.l0.l(obj, obj2);
            case 2:
                return (Float) gu.l0.l(obj, obj2);
            case 3:
                return (Float) e64.l0.l(obj, obj2);
            case 4:
                return (Float) f64.l0.l(obj, obj2);
            case 5:
                return (Float) g64.l0.l(obj, obj2);
            case 6:
                return (Float) h64.l0.l(obj, obj2);
            case 7:
                return (Float) i64.l0.l(obj, obj2);
            case 8:
                return (Float) j64.l0.l(obj, obj2);
            case 9:
                return (Integer) vk5.l0.l(obj, obj2);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return (Integer) wk5.l0.l(obj, obj2);
            case DictionaryEntry.READING /* 11 */:
                return (Float) xk5.l0.l(obj, obj2);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return (Float) yk5.l0.l(obj, obj2);
            case 13:
                return (Float) zk5.l0.l(obj, obj2);
            case 14:
                return (Integer) jw6.l0.l(obj, obj2);
            case 15:
                return (Double) kw6.l0.l(obj, obj2);
            case 16:
                return (Integer) hw6.l0.l(obj, obj2);
            case 17:
                return (Double) iw6.l0.l(obj, obj2);
            default:
                return (Integer) ck9.l0.l(obj, obj2);
        }
    }
}
