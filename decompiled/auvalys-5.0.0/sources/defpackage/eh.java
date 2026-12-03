package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Path;
import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.util.LongSparseArray;
import android.view.DisplayCutout;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import android.widget.EdgeEffect;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class eh {
    public static EdgeEffect a(Context context) {
        try {
            return new EdgeEffect(context, null);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public static void b(gh ghVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        sa saVar;
        qw7 qw7Var;
        h13 h13Var;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponseL = hb.l(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseL != null && (value = viewTranslationResponseL.getValue("android:text")) != null && (text = value.getText()) != null && (saVar = (sa) ghVar.c().b((int) jKeyAt)) != null && (qw7Var = saVar.a) != null) {
                Object objG = qw7Var.d.X.g(kw7.l);
                if (objG == null) {
                    objG = null;
                }
                u3 u3Var = (u3) objG;
                if (u3Var != null && (h13Var = (h13) u3Var.b) != null) {
                }
            }
        }
    }

    public static n30 c(EncoderProfiles encoderProfiles) {
        int defaultDurationSeconds = encoderProfiles.getDefaultDurationSeconds();
        int recommendedFileFormat = encoderProfiles.getRecommendedFileFormat();
        List<EncoderProfiles.AudioProfile> audioProfiles = encoderProfiles.getAudioProfiles();
        ArrayList arrayList = new ArrayList();
        for (EncoderProfiles.AudioProfile audioProfile : audioProfiles) {
            arrayList.add(new m30(audioProfile.getCodec(), audioProfile.getMediaType(), audioProfile.getBitrate(), audioProfile.getSampleRate(), audioProfile.getChannels(), audioProfile.getProfile()));
        }
        List<EncoderProfiles.VideoProfile> videoProfiles = encoderProfiles.getVideoProfiles();
        ArrayList arrayList2 = new ArrayList();
        for (EncoderProfiles.VideoProfile videoProfile : videoProfiles) {
            arrayList2.add(new o30(videoProfile.getCodec(), videoProfile.getMediaType(), videoProfile.getBitrate(), videoProfile.getFrameRate(), videoProfile.getWidth(), videoProfile.getHeight(), videoProfile.getProfile(), 8, 0, 0));
        }
        return n30.a(defaultDurationSeconds, recommendedFileFormat, arrayList, arrayList2);
    }

    public static EncoderProfiles d(int i, String str) {
        return CamcorderProfile.getAll(str, i);
    }

    public static Path e(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    public static float f(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static void g(gh ghVar, long[] jArr, Consumer consumer) {
        qw7 qw7Var;
        for (long j : jArr) {
            sa saVar = (sa) ghVar.c().b((int) j);
            if (saVar != null && (qw7Var = saVar.a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(ghVar.X.getAutofillId(), qw7Var.f);
                Object objG = qw7Var.d.X.g(tw7.D);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new cp(sk4.a(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static float h(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }

    public static void i(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void j(Notification.Builder builder, int i) {
        builder.setForegroundServiceBehavior(i);
    }
}
