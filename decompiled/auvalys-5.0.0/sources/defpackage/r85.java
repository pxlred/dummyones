package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r85 extends v85 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ cj4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r85(r81 r81Var, String str, cj4 cj4Var, Bundle bundle) {
        super(str);
        this.e = (byte) 2;
        this.f = cj4Var;
    }

    @Override // defpackage.v85
    public final void a() {
        byte b = this.e;
        cj4 cj4Var = this.f;
        switch (b) {
            case 0:
                ((MediaBrowserService.Result) cj4Var.X).detach();
                break;
            case 1:
                ((MediaBrowserService.Result) cj4Var.X).detach();
                break;
            default:
                ((MediaBrowserService.Result) cj4Var.X).detach();
                break;
        }
    }

    @Override // defpackage.v85
    public final void d(Object obj) {
        byte b = this.e;
        ArrayList arrayList = null;
        cj4 cj4Var = this.f;
        switch (b) {
            case 0:
                List<m85> list = (List) obj;
                if (list != null) {
                    arrayList = new ArrayList(list.size());
                    for (m85 m85Var : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        m85Var.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                }
                cj4Var.M(arrayList);
                break;
            case 1:
                m85 m85Var2 = (m85) obj;
                if (m85Var2 == null) {
                    cj4Var.M(null);
                    break;
                } else {
                    Parcel parcelObtain2 = Parcel.obtain();
                    m85Var2.writeToParcel(parcelObtain2, 0);
                    cj4Var.M(parcelObtain2);
                    break;
                }
            default:
                List<m85> list2 = (List) obj;
                if (list2 == null) {
                    cj4Var.M(null);
                    break;
                } else {
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    for (m85 m85Var3 : list2) {
                        Parcel parcelObtain3 = Parcel.obtain();
                        m85Var3.writeToParcel(parcelObtain3, 0);
                        arrayList2.add(parcelObtain3);
                    }
                    cj4Var.M(arrayList2);
                    break;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r85(String str, cj4 cj4Var, byte b) {
        super(str);
        this.e = b;
        this.f = cj4Var;
    }
}
