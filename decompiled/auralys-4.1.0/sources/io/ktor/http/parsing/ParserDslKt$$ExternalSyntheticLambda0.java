package io.ktor.http.parsing;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.ui.screens.settings.DarkMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class ParserDslKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Function1 f$0;

    public /* synthetic */ ParserDslKt$$ExternalSyntheticLambda0(Function1 function1) {
        this.$r8$classId = (byte) 2;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.f$0;
        switch (b) {
            case 0:
                break;
            case 1:
                function1.invoke(Boolean.FALSE);
                break;
            case 2:
                break;
            case 3:
                function1.invoke(-1);
                break;
            case 4:
                function1.invoke(-1);
                break;
            case 5:
                function1.invoke(Boolean.TRUE);
                break;
            case 6:
                function1.invoke(Boolean.FALSE);
                break;
            case 7:
                function1.invoke(Boolean.TRUE);
                break;
            case 8:
                function1.invoke(Boolean.FALSE);
                break;
            case 9:
                function1.invoke("csv");
                break;
            case 10:
                function1.invoke("m3u");
                break;
            case 11:
                function1.invoke("");
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                function1.invoke("");
                break;
            case 13:
                function1.invoke(null);
                break;
            default:
                function1.invoke(DarkMode.AUTO);
                break;
        }
        return unit;
    }

    public /* synthetic */ ParserDslKt$$ExternalSyntheticLambda0(Function1 function1, byte b) {
        this.$r8$classId = b;
        this.f$0 = function1;
    }
}
