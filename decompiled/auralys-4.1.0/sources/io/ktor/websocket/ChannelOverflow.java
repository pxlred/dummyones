package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/websocket/ChannelOverflow;", "", "<init>", "(Ljava/lang/String;I)V", "SUSPEND", "CLOSE", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ChannelOverflow {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChannelOverflow[] $VALUES;
    public static final ChannelOverflow SUSPEND = new ChannelOverflow("SUSPEND", 0);
    public static final ChannelOverflow CLOSE = new ChannelOverflow("CLOSE", 1);

    private static final /* synthetic */ ChannelOverflow[] $values() {
        return new ChannelOverflow[]{SUSPEND, CLOSE};
    }

    static {
        ChannelOverflow[] channelOverflowArr$values = $values();
        $VALUES = channelOverflowArr$values;
        $ENTRIES = CollectionsKt__IterablesKt.enumEntries(channelOverflowArr$values);
    }

    private ChannelOverflow(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ChannelOverflow valueOf(String str) {
        return (ChannelOverflow) Enum.valueOf(ChannelOverflow.class, str);
    }

    public static ChannelOverflow[] values() {
        return (ChannelOverflow[]) $VALUES.clone();
    }
}
