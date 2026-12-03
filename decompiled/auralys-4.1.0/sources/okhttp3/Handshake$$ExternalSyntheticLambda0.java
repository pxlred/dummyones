package okhttp3;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.db.entities.SongEntity;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.File;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class Handshake$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ Handshake$$ExternalSyntheticLambda0(Function0 function0, byte b) {
        this.$r8$classId = b;
        this.f$0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        float f = CropImageView.DEFAULT_ASPECT_RATIO;
        Unit unit = Unit.INSTANCE;
        Function0 function0 = this.f$0;
        switch (b) {
            case 0:
                try {
                    break;
                } catch (SSLPeerUnverifiedException unused) {
                    return EmptyList.INSTANCE;
                }
            case 1:
                break;
            case 2:
                function0.invoke();
                break;
            case 3:
                float fFloatValue = ((Number) function0.invoke()).floatValue();
                if (fFloatValue >= CropImageView.DEFAULT_ASPECT_RATIO) {
                    f = fFloatValue;
                }
                break;
            case 4:
                float fFloatValue2 = ((Number) function0.invoke()).floatValue();
                if (fFloatValue2 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                    f = fFloatValue2;
                }
                break;
            case 5:
                function0.invoke();
                break;
            case 6:
                break;
            case 7:
                File file = (File) function0.invoke();
                file.getClass();
                String name = file.getName();
                name.getClass();
                if (!StringsKt.substringAfterLast('.', name, "").equals("preferences_pb")) {
                    PathKt$$ExternalSyntheticBUOutline0.m("File extension for file: ", file, " does not match required extension for Preferences file: preferences_pb");
                    break;
                } else {
                    File absoluteFile = file.getAbsoluteFile();
                    absoluteFile.getClass();
                    break;
                }
            case 8:
                function0.invoke();
                break;
            case 9:
                function0.invoke();
                break;
            case 10:
                function0.invoke();
                break;
            case 11:
                function0.invoke();
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                function0.invoke();
                break;
            case 13:
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                SongEntity songEntity = (SongEntity) function0.invoke();
                break;
            case 17:
                function0.invoke();
                break;
            default:
                function0.invoke();
                break;
        }
        return unit;
    }
}
