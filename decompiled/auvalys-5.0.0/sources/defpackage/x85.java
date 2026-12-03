package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x85 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ cj4 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ Bundle h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ cj4 j0;

    public x85(cj4 cj4Var, cj4 cj4Var2, String str, IBinder iBinder, Bundle bundle) {
        this.X = (byte) 2;
        this.j0 = cj4Var;
        this.Y = cj4Var2;
        this.Z = str;
        this.i0 = iBinder;
        this.h0 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        String str = this.Z;
        Object obj = this.i0;
        cj4 cj4Var = this.j0;
        cj4 cj4Var2 = this.Y;
        switch (b) {
            case 0:
                q85 q85Var = (q85) ((oc5) cj4Var.X).i0.get(((Messenger) cj4Var2.X).getBinder());
                if (q85Var == null) {
                    r55.p0("MBServiceCompat", "search for callback that isn't registered query=" + str);
                    return;
                }
                oc5 oc5Var = (oc5) cj4Var.X;
                String str2 = this.Z;
                p85 p85Var = new p85(str2, (ch7) obj, (byte) 1);
                oc5Var.j0 = q85Var;
                md5 md5VarA = oc5Var.a();
                if (md5VarA == null) {
                    p85Var.f(null);
                } else if (TextUtils.isEmpty(str2)) {
                    r55.p0("MLSLegacyStub", "Ignoring empty query from " + md5VarA);
                    p85Var.f(null);
                } else if (md5VarA.d instanceof nc5) {
                    p85Var.a();
                    ao9.P(oc5Var.p0.l, new qm0(oc5Var, md5VarA, p85Var, str2, this.h0));
                }
                oc5Var.j0 = null;
                if (p85Var.b()) {
                    return;
                }
                qi0.p(u06.m("onSearch must call detach() or sendResult() before returning for query=", str2));
                return;
            case 1:
                q85 q85Var2 = (q85) ((oc5) cj4Var.X).i0.get(((Messenger) cj4Var2.X).getBinder());
                Bundle bundle = this.h0;
                if (q85Var2 == null) {
                    r55.p0("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
                    return;
                }
                oc5 oc5Var2 = (oc5) cj4Var.X;
                String str3 = this.Z;
                p85 p85Var2 = new p85(str3, (ch7) obj, (byte) 2);
                oc5Var2.j0 = q85Var2;
                Bundle bundle2 = bundle == null ? Bundle.EMPTY : bundle;
                md5 md5VarA2 = oc5Var2.a();
                if (md5VarA2 == null) {
                    p85Var2.e();
                } else {
                    p85Var2.a();
                    ao9.P(oc5Var2.p0.l, new dh1(oc5Var2, str3, md5VarA2, p85Var2, bundle2, (byte) 3));
                }
                oc5Var2.j0 = null;
                if (p85Var2.b()) {
                    return;
                }
                throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str3 + " extras=" + bundle);
            default:
                q85 q85Var3 = (q85) ((oc5) cj4Var.X).i0.get(((Messenger) cj4Var2.X).getBinder());
                String str4 = this.Z;
                if (q85Var3 == null) {
                    fo0.z("addSubscription for callback that isn't registered id=", str4, "MBServiceCompat");
                    return;
                }
                HashMap map = q85Var3.f;
                oc5 oc5Var3 = (oc5) cj4Var.X;
                IBinder iBinder = (IBinder) obj;
                List arrayList = (List) map.get(str4);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    Bundle bundle3 = this.h0;
                    if (!zHasNext) {
                        arrayList.add(new h76(iBinder, bundle3));
                        map.put(str4, arrayList);
                        oc5Var3.f(str4, q85Var3, bundle3, null);
                        oc5Var3.j0 = q85Var3;
                        md5 md5VarA3 = oc5Var3.a();
                        if (md5VarA3 != null) {
                            if (TextUtils.isEmpty(str4)) {
                                r55.p0("MLSLegacyStub", "onSubscribe(): Ignoring empty id from " + md5VarA3);
                            } else {
                                ao9.P(oc5Var3.p0.l, new qm0((Object) oc5Var3, (Object) md5VarA3, (Object) bundle3, (Object) str4, (byte) 4));
                            }
                        }
                        oc5Var3.j0 = null;
                        return;
                    }
                    h76 h76Var = (h76) it.next();
                    if (iBinder == h76Var.a) {
                        Bundle bundle4 = (Bundle) h76Var.b;
                        if (bundle3 == bundle4) {
                            return;
                        }
                        if (bundle3 == null) {
                            bundle4.getClass();
                            if (bundle4.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle4.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                return;
                            }
                        } else if (bundle4 == null) {
                            if (bundle3.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle3.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                return;
                            }
                        } else if (bundle3.getInt("android.media.browse.extra.PAGE", -1) == bundle4.getInt("android.media.browse.extra.PAGE", -1) && bundle3.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle4.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ x85(cj4 cj4Var, cj4 cj4Var2, String str, Bundle bundle, ch7 ch7Var, byte b) {
        this.X = b;
        this.j0 = cj4Var;
        this.Y = cj4Var2;
        this.Z = str;
        this.h0 = bundle;
        this.i0 = ch7Var;
    }
}
