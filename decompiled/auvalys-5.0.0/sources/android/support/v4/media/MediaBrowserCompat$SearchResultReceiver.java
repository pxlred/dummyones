package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import defpackage.ch7;
import defpackage.yd5;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
class MediaBrowserCompat$SearchResultReceiver extends ch7 {
    @Override // defpackage.ch7
    public final void a(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = yd5.P(bundle);
        }
        if (i != 0 || bundle == null || !bundle.containsKey("search_results")) {
            throw null;
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
        parcelableArray.getClass();
        ArrayList arrayList = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            arrayList.add((MediaBrowserCompat$MediaItem) parcelable);
        }
        throw null;
    }
}
