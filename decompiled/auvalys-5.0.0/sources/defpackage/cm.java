package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cm {
    public final /* synthetic */ byte a;

    public /* synthetic */ cm(byte b) {
        this.a = b;
    }

    public final el9 a(Object obj, j26 j26Var) {
        switch (this.a) {
            case 0:
                return ym8.z(((Uri) obj).toString());
            case 1:
                return ym8.e(((File) obj).getPath());
            case 2:
                return ym8.e(((v86) obj).X.q());
            case 3:
                int iIntValue = ((Number) obj).intValue();
                Context context = j26Var.a;
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) != null) {
                        return ym8.z("android.resource://" + context.getPackageName() + "/" + iIntValue);
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            default:
                return ym8.z((String) obj);
        }
    }
}
