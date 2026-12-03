package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p85 extends v85 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ch7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p85(Object obj, ch7 ch7Var, byte b) {
        super(obj);
        this.e = b;
        this.f = ch7Var;
    }

    @Override // defpackage.v85
    public void c() {
        switch (this.e) {
            case 2:
                zh3 zh3Var = this.f.X;
                if (zh3Var != null) {
                    try {
                        zh3Var.G0(-1, null);
                        break;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                break;
            default:
                super.c();
                break;
        }
    }

    @Override // defpackage.v85
    public final void d(Object obj) {
        byte b = this.e;
        ch7 ch7Var = this.f;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putParcelable("media_item", o32.v((m85) obj, MediaBrowserCompat$MediaItem.CREATOR));
                zh3 zh3Var = ch7Var.X;
                if (zh3Var != null) {
                    try {
                        zh3Var.G0(0, bundle);
                        break;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                break;
            case 1:
                List list = (List) obj;
                try {
                    if (list == null) {
                        zh3 zh3Var2 = ch7Var.X;
                        if (zh3Var2 != null) {
                            zh3Var2.G0(-1, null);
                        }
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArray("search_results", (Parcelable[]) o32.w(list, MediaBrowserCompat$MediaItem.CREATOR).toArray(new MediaBrowserCompat$MediaItem[0]));
                        zh3 zh3Var3 = ch7Var.X;
                        if (zh3Var3 != null) {
                            zh3Var3.G0(0, bundle2);
                        }
                    }
                    break;
                } catch (RemoteException unused2) {
                    return;
                }
                break;
            default:
                Bundle bundle3 = (Bundle) obj;
                zh3 zh3Var4 = ch7Var.X;
                if (zh3Var4 != null) {
                    try {
                        zh3Var4.G0(0, bundle3);
                        break;
                    } catch (RemoteException unused3) {
                        return;
                    }
                }
                break;
        }
    }
}
