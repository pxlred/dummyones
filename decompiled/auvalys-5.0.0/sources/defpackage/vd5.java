package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vd5 implements Parcelable {
    public static final Parcelable.Creator<vd5> CREATOR = new m9((byte) 11);
    public final pb5 X;
    public final long Y;
    public MediaSession.QueueItem Z;

    public vd5(MediaSession.QueueItem queueItem, pb5 pb5Var, long j) {
        if (j == -1) {
            qi0.n("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.X = pb5Var;
        this.Y = j;
        this.Z = queueItem;
    }

    public static ArrayList a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) it.next();
            arrayList.add(new vd5(queueItem, pb5.a(queueItem.getDescription()), queueItem.getQueueId()));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.X);
        sb.append(", Id=");
        return u06.q(sb, this.Y, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.X.writeToParcel(parcel, i);
        parcel.writeLong(this.Y);
    }

    public vd5(Parcel parcel) {
        this.X = pb5.CREATOR.createFromParcel(parcel);
        this.Y = parcel.readLong();
    }
}
