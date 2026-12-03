package androidx.media3.exoplayer.scheduler;

import androidx.media3.exoplayer.scheduler.RequirementsWatcher;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ RequirementsWatcher.NetworkCallback f$0;

    public /* synthetic */ RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda0(RequirementsWatcher.NetworkCallback networkCallback, byte b) {
        this.$r8$classId = b;
        this.f$0 = networkCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.$r8$classId;
        RequirementsWatcher.NetworkCallback networkCallback = this.f$0;
        switch (b) {
            case 0:
                RequirementsWatcher requirementsWatcher = networkCallback.this$0;
                if (requirementsWatcher.networkCallback != null) {
                    requirementsWatcher.checkRequirements();
                    break;
                }
                break;
            default:
                RequirementsWatcher requirementsWatcher2 = networkCallback.this$0;
                if (requirementsWatcher2.networkCallback != null && (requirementsWatcher2.notMetRequirements & 3) != 0) {
                    requirementsWatcher2.checkRequirements();
                    break;
                }
                break;
        }
    }
}
