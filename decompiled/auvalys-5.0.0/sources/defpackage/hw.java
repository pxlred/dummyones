package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hw implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;

    public /* synthetic */ hw(wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = wp7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.Y;
        switch (b) {
            case 0:
                im1 im1Var = (im1) obj;
                im1Var.getClass();
                break;
            case 1:
                im1 im1Var2 = (im1) obj;
                im1Var2.getClass();
                break;
            case 2:
                im1 im1Var3 = (im1) obj;
                im1Var3.getClass();
                break;
            case 3:
                String str = (String) obj;
                str.getClass();
                l0 l0Var = wp7Var.e;
                Map mapSingletonMap = Collections.singletonMap("id", str);
                mapSingletonMap.getClass();
                l0Var.b(new kk7("playlist", mapSingletonMap));
                break;
            case 4:
                tk7 tk7Var = (tk7) obj;
                tk7Var.getClass();
                if (wp7Var != null) {
                    wp7Var.e.b(tk7Var);
                    break;
                }
                break;
            default:
                tk7 tk7Var2 = (tk7) obj;
                tk7Var2.getClass();
                if (wp7Var != null) {
                    wp7Var.e.b(tk7Var2);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
