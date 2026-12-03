package com.metrolist.music.constants;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AddToPlaylistPosition {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ AddToPlaylistPosition[] $VALUES;
    public static final AddToPlaylistPosition BEGINNING;
    public final boolean prepend;

    static {
        AddToPlaylistPosition addToPlaylistPosition = new AddToPlaylistPosition("BEGINNING", 0, true);
        BEGINNING = addToPlaylistPosition;
        AddToPlaylistPosition[] addToPlaylistPositionArr = {addToPlaylistPosition, new AddToPlaylistPosition("END", 1, false)};
        $VALUES = addToPlaylistPositionArr;
        $ENTRIES = new EnumEntriesList(addToPlaylistPositionArr);
    }

    public AddToPlaylistPosition(String str, int i, boolean z) {
        this.prepend = z;
    }

    public static AddToPlaylistPosition valueOf(String str) {
        return (AddToPlaylistPosition) Enum.valueOf(AddToPlaylistPosition.class, str);
    }

    public static AddToPlaylistPosition[] values() {
        return (AddToPlaylistPosition[]) $VALUES.clone();
    }
}
