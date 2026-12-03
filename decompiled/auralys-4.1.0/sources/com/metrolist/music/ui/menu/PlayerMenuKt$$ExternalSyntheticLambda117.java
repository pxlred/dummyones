package com.metrolist.music.ui.menu;

import com.metrolist.music.listentogether.ListenTogetherManager;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class PlayerMenuKt$$ExternalSyntheticLambda117 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ ListenTogetherManager f$0;

    public /* synthetic */ PlayerMenuKt$$ExternalSyntheticLambda117(ListenTogetherManager listenTogetherManager, byte b) {
        this.$r8$classId = b;
        this.f$0 = listenTogetherManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        ListenTogetherManager listenTogetherManager = this.f$0;
        switch (b) {
            case 0:
                listenTogetherManager.connect();
                break;
            case 1:
                break;
            case 2:
                listenTogetherManager.disconnect();
                break;
            case 3:
                listenTogetherManager.forceReconnect();
                break;
            case 4:
                listenTogetherManager.connect();
                break;
            case 5:
                listenTogetherManager.disconnect();
                break;
            case 6:
                listenTogetherManager.forceReconnect();
                break;
            case 7:
                listenTogetherManager.leaveRoom();
                break;
            default:
                StateFlowImpl stateFlowImpl = listenTogetherManager.client._logs;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, EmptyList.INSTANCE);
                break;
        }
        return unit;
    }
}
