package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Parcelable;
import android.service.media.MediaBrowserService;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t85 extends MediaBrowserService {
    public final /* synthetic */ r81 X;
    public final /* synthetic */ r81 Y;

    public t85(r81 r81Var, oc5 oc5Var) {
        this.Y = r81Var;
        this.X = r81Var;
        attachBaseContext(oc5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020a  */
    @Override // android.service.media.MediaBrowserService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
        Bundle bundle2;
        ya4 ya4Var;
        ya4 ya4Var2;
        ya4 ya4Var3;
        md5 md5VarA;
        de4 de4Var;
        Bundle bundle3;
        Bundle bundleK = ao9.k(bundle);
        r81 r81Var = this.X;
        oc5 oc5Var = (oc5) r81Var.h0;
        Bundle bundle4 = bundleK == null ? null : new Bundle(bundleK);
        int i2 = -1;
        if (bundle4 == null || bundle4.getInt("extra_client_version", 0) == 0) {
            bundle2 = null;
        } else {
            bundle4.remove("extra_client_version");
            r81Var.Y = new Messenger(oc5Var.k0);
            Bundle bundle5 = new Bundle();
            bundle5.putInt("extra_service_version", 2);
            bundle5.putBinder("extra_messenger", ((Messenger) r81Var.Y).getBinder());
            wd5 wd5Var = oc5Var.l0;
            if (wd5Var != null) {
                oh3 oh3VarA = wd5Var.a();
                bundle5.putBinder("extra_session_binder", oh3VarA == null ? null : oh3VarA.asBinder());
            } else {
                ((ArrayList) r81Var.Z).add(bundle5);
            }
            i2 = bundle4.getInt("extra_calling_pid", -1);
            bundle4.remove("extra_calling_pid");
            bundle2 = bundle5;
        }
        q85 q85Var = new q85(oc5Var, str, i2, i, null);
        oc5Var.j0 = q85Var;
        tc5 tc5Var = oc5Var.p0;
        aj0 aj0Var = oc5Var.o0;
        r81 r81Var2 = oc5Var.X;
        r81Var2.getClass();
        te5 te5VarU = r81Var2.u();
        Bundle bundle6 = bundle4 != null ? bundle4 : Bundle.EMPTY;
        boolean zF = oc5Var.m0.F(te5VarU);
        nc5 nc5Var = new nc5(oc5Var, te5VarU);
        qm3 qm3Var = lc4.a;
        bundle6.getInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0);
        md5 md5Var = new md5(te5VarU, 0, 0, zF, nc5Var, bundle6);
        AtomicReference atomicReference = new AtomicReference();
        ug1 ug1Var = new ug1();
        ao9.P(oc5Var.n0.l, new qm0((Object) oc5Var, (Object) atomicReference, (Object) md5Var, (Object) ug1Var, (byte) 10));
        try {
            ug1Var.a();
            kd5 kd5Var = (kd5) atomicReference.get();
            kd5Var.getClass();
            aj0Var.M(te5VarU, md5Var, kd5Var.a, kd5Var.b);
            ya4Var = kg5.a;
        } catch (InterruptedException e) {
            r55.N("MSSLegacyStub", "Couldn't get a result from onConnect", e);
            ya4Var = null;
        }
        if (ya4Var != null && (md5VarA = oc5Var.a()) != null && aj0Var.K0(md5VarA, 50000)) {
            hc5 hc5VarH = lc4.h(tc5Var.f, bundle4);
            AtomicReference atomicReference2 = new AtomicReference();
            ug1 ug1Var2 = new ug1();
            ao9.P(tc5Var.l, new dh1((Object) oc5Var, (Object) atomicReference2, (Object) md5VarA, (Object) hc5VarH, (Object) ug1Var2, (byte) 2));
            try {
                ug1Var2.a();
                de4Var = (de4) ((tk4) atomicReference2.get()).get();
                w02.F("LibraryResult must not be null", de4Var);
            } catch (InterruptedException | CancellationException | ExecutionException e2) {
                r55.N("MLSLegacyStub", "Couldn't get a result from onGetLibraryRoot", e2);
                de4Var = null;
            }
            if (de4Var != null) {
                Object obj = de4Var.c;
                if (de4Var.a != 0 || obj == null) {
                    ya4Var2 = (de4Var == null || de4Var.a == 0) ? kg5.a : null;
                } else {
                    hc5 hc5Var = de4Var.e;
                    if (hc5Var != null) {
                        Bundle bundle7 = hc5Var.a;
                        bundle3 = new Bundle(bundle7);
                        if (bundle7.containsKey("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY")) {
                            boolean z = bundle7.getBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", false);
                            bundle3.remove("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY");
                            bundle3.putInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", z ? 1 : 3);
                        }
                        bundle3.putBoolean("android.service.media.extra.RECENT", hc5Var.b);
                        bundle3.putBoolean("android.service.media.extra.OFFLINE", hc5Var.c);
                        bundle3.putBoolean("android.service.media.extra.SUGGESTED", hc5Var.d);
                    } else {
                        bundle3 = new Bundle();
                    }
                    bundle3.putBoolean("android.media.browse.SEARCH_SUPPORTED", aj0Var.K0(md5VarA, 50005));
                    fm3 fm3Var = tc5Var.r;
                    if (!fm3Var.isEmpty()) {
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        for (int i3 = 0; i3 < fm3Var.size(); i3++) {
                            ib1 ib1Var = (ib1) fm3Var.get(i3);
                            ey7 ey7Var = ib1Var.a;
                            if (ey7Var != null && ey7Var.a == 0) {
                                Bundle bundle8 = new Bundle();
                                ey7 ey7Var2 = ib1Var.a;
                                Bundle bundle9 = ib1Var.g;
                                if (ey7Var2 != null) {
                                    bundle8.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ID", ey7Var2.b);
                                }
                                bundle8.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_LABEL", ib1Var.f.toString());
                                Uri uri = ib1Var.e;
                                if (uri != null) {
                                    bundle8.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ICON_URI", uri.toString());
                                }
                                if (!bundle9.isEmpty()) {
                                    bundle8.putBundle("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_EXTRAS", bundle9);
                                }
                                arrayList.add(bundle8);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            bundle3.putParcelableArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ROOT_LIST", arrayList);
                        }
                    }
                    ya4Var2 = new ya4(((fc5) obj).a, bundle3);
                }
            }
        }
        oc5Var.j0 = null;
        if (ya4Var2 == null) {
            ya4Var3 = null;
        } else {
            if (((Messenger) r81Var.Y) != null) {
                oc5Var.h0.add(q85Var);
            }
            Bundle bundle10 = (Bundle) ya4Var2.Y;
            if (bundle2 == null) {
                bundle2 = bundle10;
            } else if (bundle10 != null) {
                bundle2.putAll(bundle10);
            }
            ya4Var3 = new ya4((String) ya4Var2.X, bundle2);
        }
        if (ya4Var3 == null) {
            return null;
        }
        return new MediaBrowserService.BrowserRoot((String) ya4Var3.X, (Bundle) ya4Var3.Y);
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
        Bundle bundleK = ao9.k(bundle);
        r81 r81Var = this.Y;
        oc5 oc5Var = (oc5) r81Var.i0;
        q85 q85Var = oc5Var.Z;
        r85 r85Var = new r85(r81Var, str, new cj4(result), bundleK);
        oc5Var.j0 = q85Var;
        oc5Var.c(str, r85Var, bundleK);
        oc5Var.j0 = null;
        oc5Var.j0 = null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadItem(String str, MediaBrowserService.Result result) {
        r85 r85Var = new r85(str, new cj4(result), (byte) 1);
        oc5 oc5Var = (oc5) this.X.h0;
        oc5Var.j0 = oc5Var.Z;
        oc5Var.d(str, r85Var);
        oc5Var.j0 = null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result) {
        r85 r85Var = new r85(str, new cj4(result), (byte) 0);
        oc5 oc5Var = (oc5) this.X.h0;
        oc5Var.j0 = oc5Var.Z;
        oc5Var.c(str, r85Var, null);
        oc5Var.j0 = null;
    }
}
