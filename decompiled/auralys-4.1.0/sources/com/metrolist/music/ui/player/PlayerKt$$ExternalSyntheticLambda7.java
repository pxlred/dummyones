package com.metrolist.music.ui.player;

import android.webkit.WebView;
import androidx.compose.runtime.MutableState;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.constants.LibraryViewType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class PlayerKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ PlayerKt$$ExternalSyntheticLambda7(MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (b) {
            case 0:
                break;
            case 1:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 2:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 3:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 4:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 5:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 6:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 7:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 8:
                break;
            case 9:
                WebView webView = (WebView) mutableState.getValue();
                if (webView != null) {
                    webView.goBack();
                    break;
                }
                break;
            case 10:
                mutableState.setValue(null);
                break;
            case 11:
                mutableState.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 13:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 14:
                mutableState.setValue(null);
                break;
            case 15:
                mutableState.setValue(null);
                break;
            case 16:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 17:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 18:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 19:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 20:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 21:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 22:
                mutableState.setValue(((LibraryViewType) mutableState.getValue()).toggle());
                break;
            case 23:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 24:
                mutableState.setValue(((LibraryViewType) mutableState.getValue()).toggle());
                break;
            case 25:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 26:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 27:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 28:
                mutableState.setValue(Boolean.TRUE);
                break;
            default:
                mutableState.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }
}
