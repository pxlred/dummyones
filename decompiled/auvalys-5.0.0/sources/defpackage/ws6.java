package defpackage;

import ai.onnxruntime.R;
import android.graphics.Bitmap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ws6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ it6 k0;
    public final /* synthetic */ String l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ws6(it6 it6Var, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = it6Var;
        this.l0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ws6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.l0;
        it6 it6Var = this.k0;
        switch (b) {
            case 0:
                return new ws6(it6Var, str, ek1Var, (byte) 0);
            default:
                return new ws6(it6Var, str, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Type inference failed for: r10v12, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.graphics.Bitmap] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ek1 ek1Var;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        it6 it6Var = this.k0;
        String str = this.l0;
        byte b2 = 1;
        ek1 ek1Var2 = null;
        switch (b) {
            case 0:
                HashMap map = it6Var.S;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    ?? r10 = (Bitmap) map.get(str);
                    ek1Var = r10;
                    if (r10 == 0) {
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        ts6 ts6Var = new ts6(it6Var, str, ek1Var2, b2);
                        this.j0 = true;
                        obj = rr5.x0(mw1Var, ts6Var, this);
                        if (obj == jm1Var) {
                            break;
                        }
                    }
                    ek1Var2 = ek1Var;
                    if (ek1Var2 == null) {
                        String string = UUID.randomUUID().toString();
                        string.getClass();
                        String strA0 = rp8.A0(10, string);
                        it6Var.i(new gd3(strA0, str, (byte) 3));
                        it6Var.i0(new iu7(strA0));
                        break;
                    } else {
                        it6Var.E.i(new Integer(R.string.poster_msg_sticker_unreadable));
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ?? r102 = (Bitmap) obj;
                if (r102 != 0) {
                    map.put(str, r102);
                    it6Var.T.put(str, r102.extractAlpha());
                    ek1Var = r102;
                    ek1Var2 = ek1Var;
                }
                if (ek1Var2 == null) {
                }
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    ts6 ts6Var2 = new ts6(it6Var, str, ek1Var2, (byte) 2);
                    this.j0 = true;
                    if (rr5.x0(mw1Var2, ts6Var2, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                it6Var.s.remove(str);
                it6Var.N();
                List list = it6Var.s().j;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (tt3.o0(((dm8) it.next()).c, str)) {
                            it6Var.i(new sj6(str, (byte) 16));
                            break;
                        }
                    }
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
