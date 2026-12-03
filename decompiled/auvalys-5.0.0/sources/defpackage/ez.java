package defpackage;

import android.content.Context;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ez implements vr8 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;

    public /* synthetic */ ez(Context context, byte b) {
        this.X = b;
        this.Y = context;
    }

    @Override // defpackage.vr8
    public final Object get() {
        wu1 wu1Var;
        byte b = this.X;
        Context context = this.Y;
        switch (b) {
            case 0:
                return oz.l0(context);
            case 1:
                return new cx1(context, new bw1());
            case 2:
                return new ty1(context);
            case 3:
                jd7 jd7Var = wu1.p;
                synchronized (wu1.class) {
                    wu1Var = wu1.v;
                    if (wu1Var == null) {
                        Context applicationContext = context == null ? null : context.getApplicationContext();
                        HashMap map = new HashMap(8);
                        map.put(0, 1000000L);
                        map.put(2, -9223372036854775807L);
                        map.put(3, -9223372036854775807L);
                        map.put(4, -9223372036854775807L);
                        map.put(5, -9223372036854775807L);
                        map.put(10, -9223372036854775807L);
                        map.put(9, -9223372036854775807L);
                        map.put(7, -9223372036854775807L);
                        wu1Var = new wu1(applicationContext, map);
                        wu1.v = wu1Var;
                    }
                }
                return wu1Var;
            case 4:
                return new nx1(context);
            default:
                return new cx1(context, new bw1());
        }
    }
}
