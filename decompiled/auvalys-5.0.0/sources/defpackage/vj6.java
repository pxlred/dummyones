package defpackage;

import android.media.MediaCodec;
import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vj6 implements Comparator {
    public final /* synthetic */ byte X;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.X) {
            case 0:
                vj6 vj6Var = j39.c;
                String str = ((fk6) obj).b;
                String str2 = ((fk6) obj2).b;
                vj6Var.getClass();
                return j39.a.compare(str, str2);
            case 1:
                return ((Number) xw7.b.l(obj, obj2)).intValue();
            case 2:
                return ((k78) obj).a - ((k78) obj2).a;
            case 3:
                return Float.compare(((k78) obj).c, ((k78) obj2).c);
            case 4:
                s78 s78Var = (s78) obj;
                s78 s78Var2 = (s78) obj2;
                return ad1.a.b(s78Var.a, s78Var2.a).b(s78Var.b, s78Var2.b).a(s78Var.c, s78Var2.c).f();
            case 5:
                vj6 vj6Var2 = j39.c;
                String str3 = ((xb8) obj).b;
                String str4 = ((xb8) obj2).b;
                vj6Var2.getClass();
                return j39.a.compare(str3, str4);
            case 6:
                vj6 vj6Var3 = j39.c;
                String str5 = ((xb8) obj).c;
                String str6 = ((xb8) obj2).c;
                vj6Var3.getClass();
                return j39.a.compare(str5, str6);
            case 7:
                x30 x30Var = (x30) obj2;
                Class cls = ((x30) obj).a.j;
                int i = 0;
                int i2 = cls == MediaCodec.class ? 2 : (cls == lv6.class || cls == eo8.class) ? 0 : 1;
                Class cls2 = x30Var.a.j;
                if (cls2 == MediaCodec.class) {
                    i = 2;
                } else if (cls2 != lv6.class && cls2 != eo8.class) {
                    i = 1;
                }
                return i2 - i;
            case 8:
                return j39.a.compare((String) obj, (String) obj2);
            case 9:
                return Integer.compare(((kx9) obj).a.b, ((kx9) obj2).a.b);
            default:
                return Long.compare(((jx9) obj).b, ((jx9) obj2).b);
        }
    }

    public /* synthetic */ vj6(byte b) {
        this.X = b;
    }
}
