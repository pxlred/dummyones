package defpackage;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zg6 implements Parcelable {
    public static final Parcelable.Creator<zg6> CREATOR = new m9((byte) 20);
    public final int X;
    public final long Y;
    public final long Z;
    public final float h0;
    public final long i0;
    public final int j0;
    public final CharSequence k0;
    public final long l0;
    public final List m0;
    public final long n0;
    public final Bundle o0;
    public PlaybackState p0;

    public zg6(Parcel parcel) {
        this.X = parcel.readInt();
        this.Y = parcel.readLong();
        this.h0 = parcel.readFloat();
        this.l0 = parcel.readLong();
        this.Z = parcel.readLong();
        this.i0 = parcel.readLong();
        this.k0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        List listCreateTypedArrayList = parcel.createTypedArrayList(yg6.CREATOR);
        if (listCreateTypedArrayList == null) {
            xt2 xt2Var = fm3.Y;
            listCreateTypedArrayList = jd7.i0;
        }
        this.m0 = listCreateTypedArrayList;
        this.n0 = parcel.readLong();
        this.o0 = parcel.readBundle(xd5.class.getClassLoader());
        this.j0 = parcel.readInt();
    }

    public static zg6 a(PlaybackState playbackState) {
        ArrayList arrayList = null;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> customActions = playbackState.getCustomActions();
        if (customActions != null) {
            arrayList = new ArrayList(customActions.size());
            for (PlaybackState.CustomAction customAction : customActions) {
                if (customAction != null) {
                    yg6 yg6Var = new yg6(customAction.getAction(), customAction.getName(), customAction.getIcon(), ao9.k(customAction.getExtras()));
                    yg6Var.i0 = customAction;
                    arrayList.add(yg6Var);
                }
            }
        }
        zg6 zg6Var = new zg6(playbackState.getState(), playbackState.getPosition(), playbackState.getBufferedPosition(), playbackState.getPlaybackSpeed(), playbackState.getActions(), 0, playbackState.getErrorMessage(), playbackState.getLastPositionUpdateTime(), arrayList, playbackState.getActiveQueueItemId(), ao9.k(playbackState.getExtras()));
        zg6Var.p0 = playbackState;
        return zg6Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.X);
        sb.append(", position=");
        sb.append(this.Y);
        sb.append(", buffered position=");
        sb.append(this.Z);
        sb.append(", speed=");
        sb.append(this.h0);
        sb.append(", updated=");
        sb.append(this.l0);
        sb.append(", actions=");
        sb.append(this.i0);
        sb.append(", error code=");
        sb.append(this.j0);
        sb.append(", error message=");
        sb.append(this.k0);
        sb.append(", custom actions=");
        sb.append(this.m0);
        sb.append(", active item id=");
        return u06.q(sb, this.n0, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.X);
        parcel.writeLong(this.Y);
        parcel.writeFloat(this.h0);
        parcel.writeLong(this.l0);
        parcel.writeLong(this.Z);
        parcel.writeLong(this.i0);
        TextUtils.writeToParcel(this.k0, parcel, i);
        parcel.writeTypedList(this.m0);
        parcel.writeLong(this.n0);
        parcel.writeBundle(this.o0);
        parcel.writeInt(this.j0);
    }

    public zg6(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, ArrayList arrayList, long j5, Bundle bundle) {
        List arrayList2;
        this.X = i;
        this.Y = j;
        this.Z = j2;
        this.h0 = f;
        this.i0 = j3;
        this.j0 = i2;
        this.k0 = charSequence;
        this.l0 = j4;
        if (arrayList == null) {
            xt2 xt2Var = fm3.Y;
            arrayList2 = jd7.i0;
        } else {
            arrayList2 = new ArrayList(arrayList);
        }
        this.m0 = arrayList2;
        this.n0 = j5;
        this.o0 = bundle;
    }
}
