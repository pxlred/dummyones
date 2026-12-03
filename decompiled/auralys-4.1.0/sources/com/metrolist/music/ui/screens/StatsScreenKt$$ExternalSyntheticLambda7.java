package com.metrolist.music.ui.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.text.input.TextFieldValue;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.constants.AlbumFilter;
import com.metrolist.music.constants.ArtistFilter;
import com.metrolist.music.constants.LibraryFilter;
import com.metrolist.music.constants.PodcastFilter;
import com.metrolist.music.constants.SongFilter;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.EventWithSong;
import com.metrolist.music.db.entities.Playlist;
import java.time.LocalDateTime;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatsScreenKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ StatsScreenKt$$ExternalSyntheticLambda7(MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (b) {
            case 0:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                localDateTime.getClass();
                EventWithSong eventWithSong = (EventWithSong) mutableState.getValue();
                break;
            case 1:
                AlbumFilter albumFilter = (AlbumFilter) obj;
                albumFilter.getClass();
                mutableState.setValue(albumFilter);
                break;
            case 2:
                ArtistFilter artistFilter = (ArtistFilter) obj;
                artistFilter.getClass();
                mutableState.setValue(artistFilter);
                break;
            case 3:
                PodcastFilter podcastFilter = (PodcastFilter) obj;
                podcastFilter.getClass();
                mutableState.setValue(podcastFilter);
                break;
            case 4:
                LibraryFilter libraryFilter = (LibraryFilter) obj;
                libraryFilter.getClass();
                if (((LibraryFilter) mutableState.getValue()) == libraryFilter) {
                    libraryFilter = LibraryFilter.LIBRARY;
                }
                mutableState.setValue(libraryFilter);
                break;
            case 5:
                SongFilter songFilter = (SongFilter) obj;
                songFilter.getClass();
                mutableState.setValue(songFilter);
                break;
            case 6:
                TextFieldValue textFieldValue = (TextFieldValue) obj;
                textFieldValue.getClass();
                mutableState.setValue(textFieldValue);
                break;
            case 7:
                TextFieldValue textFieldValue2 = (TextFieldValue) obj;
                textFieldValue2.getClass();
                mutableState.setValue(textFieldValue2);
                break;
            case 8:
                TextFieldValue textFieldValue3 = (TextFieldValue) obj;
                textFieldValue3.getClass();
                mutableState.setValue(textFieldValue3);
                break;
            case 9:
                MusicDatabase musicDatabase = (MusicDatabase) obj;
                musicDatabase.getClass();
                Playlist playlist = (Playlist) mutableState.getValue();
                if (playlist != null) {
                    musicDatabase.$$delegate_0.delete(playlist.playlist);
                    break;
                }
                break;
            case 10:
                MusicDatabase musicDatabase2 = (MusicDatabase) obj;
                musicDatabase2.getClass();
                Playlist playlist2 = (Playlist) mutableState.getValue();
                if (playlist2 != null && (str = playlist2.playlist.id) != null) {
                    musicDatabase2.$$delegate_0.clearPlaylist(str);
                    break;
                }
                break;
            case 11:
                TextFieldValue textFieldValue4 = (TextFieldValue) obj;
                textFieldValue4.getClass();
                mutableState.setValue(textFieldValue4);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                TextFieldValue textFieldValue5 = (TextFieldValue) obj;
                textFieldValue5.getClass();
                mutableState.setValue(textFieldValue5);
                break;
            case 13:
                TextFieldValue textFieldValue6 = (TextFieldValue) obj;
                textFieldValue6.getClass();
                mutableState.setValue(textFieldValue6);
                break;
            case 14:
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                if (focusStateImpl.isFocused()) {
                    mutableState.setValue(Boolean.TRUE);
                    break;
                }
                break;
            case 15:
                TextFieldValue textFieldValue7 = (TextFieldValue) obj;
                textFieldValue7.getClass();
                mutableState.setValue(textFieldValue7);
                break;
            case 16:
                TextFieldValue textFieldValue8 = (TextFieldValue) obj;
                textFieldValue8.getClass();
                mutableState.setValue(textFieldValue8);
                break;
            case 17:
                TextFieldValue textFieldValue9 = (TextFieldValue) obj;
                textFieldValue9.getClass();
                mutableState.setValue(textFieldValue9);
                break;
            case 18:
                TextFieldValue textFieldValue10 = (TextFieldValue) obj;
                textFieldValue10.getClass();
                mutableState.setValue(textFieldValue10);
                break;
            case 19:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                mutableState.setValue(bool);
                break;
            case 20:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                mutableState.setValue(bool2);
                break;
            case 21:
                String str2 = (String) obj;
                str2.getClass();
                mutableState.setValue(str2);
                break;
            case 22:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                mutableState.setValue(bool3);
                break;
            case 23:
                String str3 = (String) obj;
                str3.getClass();
                mutableState.setValue(str3);
                break;
            case 24:
                String str4 = (String) obj;
                str4.getClass();
                mutableState.setValue(str4);
                break;
            case 25:
                ((Boolean) obj).getClass();
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 26:
                String str5 = (String) obj;
                str5.getClass();
                mutableState.setValue(str5);
                break;
            case 27:
                ((Boolean) obj).getClass();
                mutableState.setValue(Boolean.TRUE);
                break;
            case 28:
                String str6 = (String) obj;
                str6.getClass();
                mutableState.setValue(str6);
                break;
            default:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                mutableState.setValue(bool4);
                break;
        }
        return unit;
    }
}
