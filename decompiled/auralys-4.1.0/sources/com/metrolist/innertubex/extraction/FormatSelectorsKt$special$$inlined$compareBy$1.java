package com.metrolist.innertubex.extraction;

import com.metrolist.innertubex.models.response.PlayerResponse;
import java.util.Comparator;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class FormatSelectorsKt$special$$inlined$compareBy$1 implements Comparator {
    public final /* synthetic */ byte $r8$classId;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return Integer.valueOf(((PlayerResponse.StreamingData.Format) obj).bitrate).compareTo(Integer.valueOf(((PlayerResponse.StreamingData.Format) obj2).bitrate));
            default:
                Integer num = ((PlayerResponse.StreamingData.Format) obj).height;
                if (num == null) {
                    num = num;
                }
                Integer num2 = ((PlayerResponse.StreamingData.Format) obj2).height;
                return num.compareTo(num2 != null ? num2 : 0);
        }
    }
}
