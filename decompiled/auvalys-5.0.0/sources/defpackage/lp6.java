package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import com.auvalys.music.feature.poster.PosterActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lp6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ wp7 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp6(wp7 wp7Var, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = wp7Var;
        this.j0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((lp6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((lp6) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        wp7 wp7Var = this.k0;
        Context context = this.j0;
        switch (b) {
            case 0:
                return new lp6(wp7Var, context, ek1Var);
            default:
                return new lp6(context, wp7Var, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.k0;
        Context context = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                String str = (String) wp7Var.d.get("songs");
                if (str == null) {
                    str = "";
                }
                int i = 0;
                List listR0 = rp8.r0(str, new char[]{','});
                ArrayList arrayList = new ArrayList(j81.r0(listR0, 10));
                Iterator it = listR0.iterator();
                while (it.hasNext()) {
                    um2.u((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                context.getClass();
                if (!arrayList2.isEmpty()) {
                    try {
                        int i2 = PosterActivity.A0;
                        Intent intentPutStringArrayListExtra = new Intent(context, (Class<?>) PosterActivity.class).putStringArrayListExtra("songs", new ArrayList<>(i81.m1(i81.s1(i81.w1(arrayList2)), 600)));
                        intentPutStringArrayListExtra.getClass();
                        context.startActivity(intentPutStringArrayListExtra);
                    } catch (Throwable unused) {
                    }
                }
                wp7Var.f.a();
                break;
            default:
                x32.R(obj);
                if (!n72.f) {
                    n72.f = true;
                    try {
                        s38.X0(context, r55.Z(f72.S(context, "search", "com.auvalys.music.action.SEARCH", R.string.start_shortcut_search), f72.S(context, "library", "com.auvalys.music.action.LIBRARY", R.string.start_shortcut_library)));
                    } catch (Throwable unused2) {
                    }
                    rr5.Y(wp7Var.a.b, null, null, new d7((Object) wp7Var, (ek1) null, (byte) 20), 3);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp6(Context context, wp7 wp7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = context;
        this.k0 = wp7Var;
    }
}
