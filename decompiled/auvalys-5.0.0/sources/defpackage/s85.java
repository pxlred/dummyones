package defpackage;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.view.View;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s85 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public s85(View view, hz9 hz9Var, ka4 ka4Var, ValueAnimator valueAnimator) {
        this.X = (byte) 3;
        this.Z = view;
        this.Y = hz9Var;
        this.h0 = ka4Var;
        this.i0 = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b;
        byte b2 = this.X;
        byte b3 = 0;
        Object obj = this.i0;
        Object obj2 = this.h0;
        Object obj3 = this.Y;
        Object obj4 = this.Z;
        switch (b2) {
            case 0:
                r81 r81Var = (r81) obj;
                int i4 = 0;
                while (true) {
                    ot otVar = ((oc5) r81Var.h0).i0;
                    if (i4 >= otVar.Z) {
                        return;
                    }
                    q85 q85Var = (q85) otVar.h(i4);
                    if (q85Var.d.equals((te5) obj4)) {
                        String str = (String) obj3;
                        Bundle bundle = (Bundle) obj2;
                        List<h76> list = (List) q85Var.f.get(str);
                        if (list != null) {
                            for (h76 h76Var : list) {
                                Bundle bundle2 = (Bundle) h76Var.b;
                                int i5 = bundle.getInt("android.media.browse.extra.PAGE", -1);
                                int i6 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE", -1);
                                int i7 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                                int i8 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                                int i9 = Integer.MAX_VALUE;
                                if (i5 == -1 || i7 == -1) {
                                    i = Integer.MAX_VALUE;
                                    i2 = 0;
                                } else {
                                    i2 = i5 * i7;
                                    i = (i7 + i2) - 1;
                                }
                                if (i6 == -1 || i8 == -1) {
                                    i3 = 0;
                                } else {
                                    i3 = i6 * i8;
                                    i9 = (i8 + i3) - 1;
                                }
                                if (i >= i3 && i9 >= i2) {
                                    ((oc5) r81Var.h0).f(str, q85Var, (Bundle) h76Var.b, bundle);
                                }
                            }
                        }
                    }
                    i4++;
                }
                break;
            case 1:
                String str2 = (String) obj3;
                cj4 cj4Var = (cj4) obj;
                q85 q85Var2 = (q85) ((oc5) cj4Var.X).i0.get(((Messenger) ((cj4) obj4).X).getBinder());
                if (q85Var2 == null) {
                    fo0.z("removeSubscription for callback that isn't registered id=", str2, "MBServiceCompat");
                    return;
                }
                HashMap map = q85Var2.f;
                oc5 oc5Var = (oc5) cj4Var.X;
                IBinder iBinder = (IBinder) obj2;
                try {
                    if (iBinder == null) {
                        b = map.remove(str2) != null ? (byte) 1 : (byte) 0;
                    } else {
                        List list2 = (List) map.get(str2);
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (iBinder == ((h76) it.next()).a) {
                                    it.remove();
                                    b3 = 1;
                                }
                            }
                            if (list2.isEmpty()) {
                                map.remove(str2);
                            }
                        }
                        oc5Var.j0 = q85Var2;
                        oc5Var.e(str2);
                        oc5Var.j0 = null;
                        b = b3;
                    }
                    if (b == 0) {
                        r55.p0("MBServiceCompat", "removeSubscription called for " + str2 + " which is not subscribed");
                        return;
                    }
                    return;
                } finally {
                    oc5Var.j0 = q85Var2;
                    oc5Var.e(str2);
                    oc5Var.j0 = null;
                }
            case 2:
                String str3 = (String) obj3;
                cj4 cj4Var2 = (cj4) obj;
                q85 q85Var3 = (q85) ((oc5) cj4Var2.X).i0.get(((Messenger) ((cj4) obj4).X).getBinder());
                if (q85Var3 == null) {
                    fo0.z("getMediaItem for callback that isn't registered id=", str3, "MBServiceCompat");
                    return;
                }
                oc5 oc5Var2 = (oc5) cj4Var2.X;
                p85 p85Var = new p85(str3, (ch7) obj2, b3);
                oc5Var2.j0 = q85Var3;
                oc5Var2.d(str3, p85Var);
                oc5Var2.j0 = null;
                if (p85Var.b()) {
                    return;
                }
                qi0.p(u06.m("onLoadItem must call detach() or sendResult() before returning for id=", str3));
                return;
            default:
                dz9.i((View) obj4, (hz9) obj3, (ka4) obj2);
                ((ValueAnimator) obj).start();
                return;
        }
    }

    public /* synthetic */ s85(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.X = b;
        this.i0 = obj;
        this.Z = obj2;
        this.Y = str;
        this.h0 = obj3;
    }
}
