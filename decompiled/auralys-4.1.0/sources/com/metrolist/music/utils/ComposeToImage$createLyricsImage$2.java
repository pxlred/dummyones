package com.metrolist.music.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.palette.graphics.Palette;
import androidx.palette.graphics.Target;
import coil3.Image;
import coil3.ImageLoader$Builder;
import coil3.RealImageLoader;
import coil3.UriKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.request.ImageResult;
import coil3.size.RealSizeResolver;
import coil3.size.SizeKt;
import com.metrolist.music.ui.component.LyricsBackgroundStyle;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ComposeToImage$createLyricsImage$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $artistName;
    public final /* synthetic */ Integer $backgroundColor;
    public final /* synthetic */ LyricsBackgroundStyle $backgroundStyle;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $coverArtUrl;
    public final /* synthetic */ String $lyrics;
    public final /* synthetic */ Layout.Alignment $lyricsAlignment;
    public final /* synthetic */ Integer $secondaryTextColor;
    public final /* synthetic */ String $songTitle;
    public final /* synthetic */ Integer $textColor;
    public float F$0;
    public float F$1;
    public short I$0;
    public short I$1;
    public int I$5;
    public int I$6;
    public int I$7;
    public Bitmap L$0;
    public Canvas L$1;
    public RectF L$2;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeToImage$createLyricsImage$2(Integer num, Integer num2, Integer num3, String str, Context context, LyricsBackgroundStyle lyricsBackgroundStyle, String str2, String str3, String str4, Layout.Alignment alignment, Continuation continuation) {
        super(2, continuation);
        this.$backgroundColor = num;
        this.$textColor = num2;
        this.$secondaryTextColor = num3;
        this.$coverArtUrl = str;
        this.$context = context;
        this.$backgroundStyle = lyricsBackgroundStyle;
        this.$songTitle = str2;
        this.$artistName = str3;
        this.$lyrics = str4;
        this.$lyricsAlignment = alignment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ComposeToImage$createLyricsImage$2(this.$backgroundColor, this.$textColor, this.$secondaryTextColor, this.$coverArtUrl, this.$context, this.$backgroundStyle, this.$songTitle, this.$artistName, this.$lyrics, this.$lyricsAlignment, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposeToImage$createLyricsImage$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03c7 A[EDGE_INSN: B:106:0x03c7->B:77:0x03c7 BREAK  A[LOOP:0: B:71:0x038c->B:76:0x03c4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3 A[Catch: Exception -> 0x00d5, TRY_LEAVE, TryCatch #5 {Exception -> 0x00d5, blocks: (B:20:0x00bb, B:22:0x00c3), top: B:100:0x00bb }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03f1  */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.graphics.Paint, android.graphics.Rect] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        short s;
        Bitmap bitmapCreateBitmap;
        Canvas canvas;
        RectF rectF;
        float f;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        float f2;
        Bitmap bitmap;
        float f3;
        short s2;
        Object objExecute;
        CoroutineSingletons coroutineSingletons;
        short s3;
        Canvas canvas2;
        int iOrdinal;
        Context context;
        float f4;
        Bitmap bitmap2;
        float f5;
        float f6;
        float f7;
        Bitmap bitmap$default;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        Layout.Alignment alignment;
        String str;
        float height;
        Canvas canvas3;
        boolean z = this.label;
        Context context2 = this.$context;
        Bitmap bitmap$default2 = null;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            s = 2160;
            bitmapCreateBitmap = Bitmap.createBitmap(2160, 2160, Bitmap.Config.ARGB_8888);
            canvas = new Canvas(bitmapCreateBitmap);
            rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 2160.0f, 2160.0f);
            Path path = new Path();
            f = 127.05882f;
            path.addRoundRect(rectF, 127.05882f, 127.05882f, Path.Direction.CW);
            canvas.clipPath(path);
            iIntValue = this.$backgroundColor.intValue();
            iIntValue2 = this.$textColor.intValue();
            iIntValue3 = this.$secondaryTextColor.intValue();
            String str2 = this.$coverArtUrl;
            f2 = 6.352941f;
            if (str2 != null) {
                try {
                    RealImageLoader realImageLoaderBuild = new ImageLoader$Builder(context2).build();
                    bitmap = null;
                    try {
                        ImageRequest.Builder builder = new ImageRequest.Builder(context2);
                        builder.data = str2;
                        builder.sizeResolver = new RealSizeResolver(SizeKt.Size(1024, 1024));
                        ImageRequests_androidKt.allowHardware(builder);
                        ImageRequest imageRequestBuild = builder.build();
                        this.L$0 = bitmapCreateBitmap;
                        this.L$1 = canvas;
                        this.L$2 = rectF;
                        this.I$0 = (short) 2160;
                        this.I$1 = (short) 2160;
                        this.F$0 = 6.352941f;
                        this.F$1 = 127.05882f;
                        this.I$5 = iIntValue;
                        this.I$6 = iIntValue2;
                        this.I$7 = iIntValue3;
                        this.label = true;
                        objExecute = realImageLoaderBuild.execute(imageRequestBuild, this);
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    } catch (Exception unused) {
                        f3 = 6.352941f;
                        s2 = 2160;
                        s3 = s;
                        s = s2;
                        bitmap$default2 = bitmap;
                        canvas3 = canvas;
                        f2 = f3;
                        canvas2 = canvas3;
                        Paint paint = new Paint();
                        paint.setAntiAlias(true);
                        iOrdinal = this.$backgroundStyle.ordinal();
                        if (iOrdinal == 0) {
                        }
                        Paint paint2 = new Paint();
                        paint2.setColor(iIntValue2);
                        paint2.setAlpha(22);
                        Paint.Style style = Paint.Style.STROKE;
                        paint2.setStyle(style);
                        f5 = f4 * 1.0f;
                        paint2.setStrokeWidth(f5);
                        paint2.setAntiAlias(true);
                        canvas2.drawRoundRect(rectF, f, f, paint2);
                        float f13 = 28.0f * f4;
                        float f14 = 64.0f * f4;
                        float f15 = 12.0f * f4;
                        float f16 = 3.0f * f4;
                        if (bitmap$default2 != null) {
                        }
                        float f17 = f13 + f6;
                        float f18 = 16.0f * f4;
                        float f19 = f17 + f18;
                        float f20 = s;
                        TextPaint textPaint = new TextPaint();
                        textPaint.setColor(iIntValue2);
                        textPaint.setTextSize(20.0f * f4);
                        Typeface typeface = Typeface.DEFAULT_BOLD;
                        textPaint.setTypeface(typeface);
                        textPaint.setAntiAlias(true);
                        TextPaint textPaint2 = new TextPaint();
                        textPaint2.setColor(iIntValue3);
                        textPaint2.setTextSize(f18);
                        Typeface typeface2 = Typeface.DEFAULT;
                        textPaint2.setTypeface(typeface2);
                        textPaint2.setAntiAlias(true);
                        String str3 = this.$songTitle;
                        int i = (int) ((f20 - f19) - f13);
                        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(str3, 0, str3.length(), textPaint, i);
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout.Builder maxLines = builderObtain.setAlignment(alignment2).setMaxLines(1);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        StaticLayout staticLayoutBuild = maxLines.setEllipsize(truncateAt).build();
                        staticLayoutBuild.getClass();
                        String str4 = this.$artistName;
                        StaticLayout staticLayoutBuild2 = StaticLayout.Builder.obtain(str4, 0, str4.length(), textPaint2, i).setAlignment(alignment2).setMaxLines(1).setEllipsize(truncateAt).build();
                        staticLayoutBuild2.getClass();
                        float f21 = f4 * 2.0f;
                        canvas2.save();
                        canvas2.translate(f19, ((f6 / 2.0f) + f13) - (((staticLayoutBuild2.getHeight() + staticLayoutBuild.getHeight()) + f21) / 2.0f));
                        staticLayoutBuild.draw(canvas2);
                        canvas2.translate(CropImageView.DEFAULT_ASPECT_RATIO, staticLayoutBuild.getHeight() + f21);
                        staticLayoutBuild2.draw(canvas2);
                        canvas2.restore();
                        float f22 = 22.0f * f4;
                        float f23 = (s3 - f13) - f22;
                        Paint paint3 = new Paint();
                        paint3.setColor(iIntValue3);
                        paint3.setAntiAlias(true);
                        float f24 = f13 + f22;
                        float f25 = f23 + f22;
                        canvas2.drawOval(new RectF(f13, f23, f24, f25), paint3);
                        Context context3 = context;
                        Drawable drawable = context3.getDrawable(R.drawable.small_icon);
                        if (drawable != null) {
                        }
                        if (bitmap$default != null) {
                        }
                        String string = context3.getString(R.string.app_name);
                        string.getClass();
                        TextPaint textPaint3 = new TextPaint();
                        textPaint3.setColor(iIntValue3);
                        textPaint3.setTextSize(f4 * 14.0f);
                        textPaint3.setTypeface(typeface);
                        textPaint3.setAntiAlias(true);
                        canvas2.drawText(string, (f4 * 8.0f) + f24, ((f8 / f9) + f23) - ((textPaint3.ascent() + textPaint3.descent()) / f9), textPaint3);
                        float f26 = f17 + f7;
                        f10 = (f23 - f7) - f26;
                        float f27 = f20 - (f13 * f9);
                        TextPaint textPaint4 = new TextPaint();
                        textPaint4.setColor(iIntValue2);
                        textPaint4.setTypeface(Typeface.create(typeface2, 1));
                        textPaint4.setAntiAlias(true);
                        textPaint4.setLetterSpacing(0.005f);
                        f11 = f4 * 50.0f;
                        f12 = 13.0f * f4;
                        while (true) {
                            alignment = this.$lyricsAlignment;
                            str = this.$lyrics;
                            if (f11 <= f12) {
                            }
                            f11 -= f5;
                        }
                        textPaint4.setTextSize(f11);
                        StaticLayout staticLayoutBuild3 = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint4, (int) f27).setAlignment(alignment).setLineSpacing(CropImageView.DEFAULT_ASPECT_RATIO, 1.2f).setIncludePad(false).build();
                        staticLayoutBuild3.getClass();
                        height = staticLayoutBuild3.getHeight();
                        if (height < f10) {
                        }
                        int iSave = canvas2.save();
                        canvas2.translate(f13, f26);
                        staticLayoutBuild3.draw(canvas2);
                        return bitmap2;
                    }
                } catch (Exception unused2) {
                    bitmap = null;
                }
                if (objExecute == coroutineSingletons) {
                    return coroutineSingletons;
                }
                f3 = 6.352941f;
                s2 = 2160;
                canvas = canvas;
                Image image = ((ImageResult) objExecute).getImage();
                bitmap$default2 = image == null ? UriKt.toBitmap$default(image) : bitmap;
                s3 = s;
                s = s2;
                canvas3 = canvas;
                f2 = f3;
                canvas2 = canvas3;
            } else {
                bitmap = null;
                s3 = 2160;
                canvas2 = canvas;
            }
        } else {
            if (!z) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iIntValue3 = this.I$7;
            iIntValue2 = this.I$6;
            iIntValue = this.I$5;
            f = this.F$1;
            f3 = this.F$0;
            s = this.I$1;
            s2 = this.I$0;
            rectF = this.L$2;
            canvas = this.L$1;
            bitmapCreateBitmap = this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                objExecute = obj;
                bitmap = null;
                canvas = canvas;
            } catch (Exception unused3) {
                bitmap = null;
                s3 = s;
                s = s2;
                bitmap$default2 = bitmap;
                canvas3 = canvas;
                f2 = f3;
                canvas2 = canvas3;
                Paint paint4 = new Paint();
                paint4.setAntiAlias(true);
                iOrdinal = this.$backgroundStyle.ordinal();
                if (iOrdinal == 0) {
                }
                Paint paint22 = new Paint();
                paint22.setColor(iIntValue2);
                paint22.setAlpha(22);
                Paint.Style style2 = Paint.Style.STROKE;
                paint22.setStyle(style2);
                f5 = f4 * 1.0f;
                paint22.setStrokeWidth(f5);
                paint22.setAntiAlias(true);
                canvas2.drawRoundRect(rectF, f, f, paint22);
                float f132 = 28.0f * f4;
                float f142 = 64.0f * f4;
                float f152 = 12.0f * f4;
                float f162 = 3.0f * f4;
                if (bitmap$default2 != null) {
                }
                float f172 = f132 + f6;
                float f182 = 16.0f * f4;
                float f192 = f172 + f182;
                float f202 = s;
                TextPaint textPaint5 = new TextPaint();
                textPaint5.setColor(iIntValue2);
                textPaint5.setTextSize(20.0f * f4);
                Typeface typeface3 = Typeface.DEFAULT_BOLD;
                textPaint5.setTypeface(typeface3);
                textPaint5.setAntiAlias(true);
                TextPaint textPaint22 = new TextPaint();
                textPaint22.setColor(iIntValue3);
                textPaint22.setTextSize(f182);
                Typeface typeface22 = Typeface.DEFAULT;
                textPaint22.setTypeface(typeface22);
                textPaint22.setAntiAlias(true);
                String str32 = this.$songTitle;
                int i2 = (int) ((f202 - f192) - f132);
                StaticLayout.Builder builderObtain2 = StaticLayout.Builder.obtain(str32, 0, str32.length(), textPaint5, i2);
                Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout.Builder maxLines2 = builderObtain2.setAlignment(alignment22).setMaxLines(1);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                StaticLayout staticLayoutBuild4 = maxLines2.setEllipsize(truncateAt2).build();
                staticLayoutBuild4.getClass();
                String str42 = this.$artistName;
                StaticLayout staticLayoutBuild22 = StaticLayout.Builder.obtain(str42, 0, str42.length(), textPaint22, i2).setAlignment(alignment22).setMaxLines(1).setEllipsize(truncateAt2).build();
                staticLayoutBuild22.getClass();
                float f212 = f4 * 2.0f;
                canvas2.save();
                canvas2.translate(f192, ((f6 / 2.0f) + f132) - (((staticLayoutBuild22.getHeight() + staticLayoutBuild4.getHeight()) + f212) / 2.0f));
                staticLayoutBuild4.draw(canvas2);
                canvas2.translate(CropImageView.DEFAULT_ASPECT_RATIO, staticLayoutBuild4.getHeight() + f212);
                staticLayoutBuild22.draw(canvas2);
                canvas2.restore();
                float f222 = 22.0f * f4;
                float f232 = (s3 - f132) - f222;
                Paint paint32 = new Paint();
                paint32.setColor(iIntValue3);
                paint32.setAntiAlias(true);
                float f242 = f132 + f222;
                float f252 = f232 + f222;
                canvas2.drawOval(new RectF(f132, f232, f242, f252), paint32);
                Context context32 = context;
                Drawable drawable2 = context32.getDrawable(R.drawable.small_icon);
                if (drawable2 != null) {
                }
                if (bitmap$default != null) {
                }
                String string2 = context32.getString(R.string.app_name);
                string2.getClass();
                TextPaint textPaint32 = new TextPaint();
                textPaint32.setColor(iIntValue3);
                textPaint32.setTextSize(f4 * 14.0f);
                textPaint32.setTypeface(typeface3);
                textPaint32.setAntiAlias(true);
                canvas2.drawText(string2, (f4 * 8.0f) + f242, ((f8 / f9) + f232) - ((textPaint32.ascent() + textPaint32.descent()) / f9), textPaint32);
                float f262 = f172 + f7;
                f10 = (f232 - f7) - f262;
                float f272 = f202 - (f132 * f9);
                TextPaint textPaint42 = new TextPaint();
                textPaint42.setColor(iIntValue2);
                textPaint42.setTypeface(Typeface.create(typeface22, 1));
                textPaint42.setAntiAlias(true);
                textPaint42.setLetterSpacing(0.005f);
                f11 = f4 * 50.0f;
                f12 = 13.0f * f4;
                while (true) {
                    alignment = this.$lyricsAlignment;
                    str = this.$lyrics;
                    if (f11 <= f12) {
                    }
                    f11 -= f5;
                }
                textPaint42.setTextSize(f11);
                StaticLayout staticLayoutBuild32 = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint42, (int) f272).setAlignment(alignment).setLineSpacing(CropImageView.DEFAULT_ASPECT_RATIO, 1.2f).setIncludePad(false).build();
                staticLayoutBuild32.getClass();
                height = staticLayoutBuild32.getHeight();
                if (height < f10) {
                }
                int iSave2 = canvas2.save();
                canvas2.translate(f132, f262);
                staticLayoutBuild32.draw(canvas2);
                return bitmap2;
            }
            try {
                Image image2 = ((ImageResult) objExecute).getImage();
                bitmap$default2 = image2 == null ? UriKt.toBitmap$default(image2) : bitmap;
                s3 = s;
                s = s2;
                canvas3 = canvas;
            } catch (Exception unused4) {
                s3 = s;
                s = s2;
                bitmap$default2 = bitmap;
                canvas3 = canvas;
                f2 = f3;
                canvas2 = canvas3;
                Paint paint42 = new Paint();
                paint42.setAntiAlias(true);
                iOrdinal = this.$backgroundStyle.ordinal();
                if (iOrdinal == 0) {
                }
                Paint paint222 = new Paint();
                paint222.setColor(iIntValue2);
                paint222.setAlpha(22);
                Paint.Style style22 = Paint.Style.STROKE;
                paint222.setStyle(style22);
                f5 = f4 * 1.0f;
                paint222.setStrokeWidth(f5);
                paint222.setAntiAlias(true);
                canvas2.drawRoundRect(rectF, f, f, paint222);
                float f1322 = 28.0f * f4;
                float f1422 = 64.0f * f4;
                float f1522 = 12.0f * f4;
                float f1622 = 3.0f * f4;
                if (bitmap$default2 != null) {
                }
                float f1722 = f1322 + f6;
                float f1822 = 16.0f * f4;
                float f1922 = f1722 + f1822;
                float f2022 = s;
                TextPaint textPaint52 = new TextPaint();
                textPaint52.setColor(iIntValue2);
                textPaint52.setTextSize(20.0f * f4);
                Typeface typeface32 = Typeface.DEFAULT_BOLD;
                textPaint52.setTypeface(typeface32);
                textPaint52.setAntiAlias(true);
                TextPaint textPaint222 = new TextPaint();
                textPaint222.setColor(iIntValue3);
                textPaint222.setTextSize(f1822);
                Typeface typeface222 = Typeface.DEFAULT;
                textPaint222.setTypeface(typeface222);
                textPaint222.setAntiAlias(true);
                String str322 = this.$songTitle;
                int i22 = (int) ((f2022 - f1922) - f1322);
                StaticLayout.Builder builderObtain22 = StaticLayout.Builder.obtain(str322, 0, str322.length(), textPaint52, i22);
                Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout.Builder maxLines22 = builderObtain22.setAlignment(alignment222).setMaxLines(1);
                TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                StaticLayout staticLayoutBuild42 = maxLines22.setEllipsize(truncateAt22).build();
                staticLayoutBuild42.getClass();
                String str422 = this.$artistName;
                StaticLayout staticLayoutBuild222 = StaticLayout.Builder.obtain(str422, 0, str422.length(), textPaint222, i22).setAlignment(alignment222).setMaxLines(1).setEllipsize(truncateAt22).build();
                staticLayoutBuild222.getClass();
                float f2122 = f4 * 2.0f;
                canvas2.save();
                canvas2.translate(f1922, ((f6 / 2.0f) + f1322) - (((staticLayoutBuild222.getHeight() + staticLayoutBuild42.getHeight()) + f2122) / 2.0f));
                staticLayoutBuild42.draw(canvas2);
                canvas2.translate(CropImageView.DEFAULT_ASPECT_RATIO, staticLayoutBuild42.getHeight() + f2122);
                staticLayoutBuild222.draw(canvas2);
                canvas2.restore();
                float f2222 = 22.0f * f4;
                float f2322 = (s3 - f1322) - f2222;
                Paint paint322 = new Paint();
                paint322.setColor(iIntValue3);
                paint322.setAntiAlias(true);
                float f2422 = f1322 + f2222;
                float f2522 = f2322 + f2222;
                canvas2.drawOval(new RectF(f1322, f2322, f2422, f2522), paint322);
                Context context322 = context;
                Drawable drawable22 = context322.getDrawable(R.drawable.small_icon);
                if (drawable22 != null) {
                }
                if (bitmap$default != null) {
                }
                String string22 = context322.getString(R.string.app_name);
                string22.getClass();
                TextPaint textPaint322 = new TextPaint();
                textPaint322.setColor(iIntValue3);
                textPaint322.setTextSize(f4 * 14.0f);
                textPaint322.setTypeface(typeface32);
                textPaint322.setAntiAlias(true);
                canvas2.drawText(string22, (f4 * 8.0f) + f2422, ((f8 / f9) + f2322) - ((textPaint322.ascent() + textPaint322.descent()) / f9), textPaint322);
                float f2622 = f1722 + f7;
                f10 = (f2322 - f7) - f2622;
                float f2722 = f2022 - (f1322 * f9);
                TextPaint textPaint422 = new TextPaint();
                textPaint422.setColor(iIntValue2);
                textPaint422.setTypeface(Typeface.create(typeface222, 1));
                textPaint422.setAntiAlias(true);
                textPaint422.setLetterSpacing(0.005f);
                f11 = f4 * 50.0f;
                f12 = 13.0f * f4;
                while (true) {
                    alignment = this.$lyricsAlignment;
                    str = this.$lyrics;
                    if (f11 <= f12) {
                    }
                    f11 -= f5;
                }
                textPaint422.setTextSize(f11);
                StaticLayout staticLayoutBuild322 = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint422, (int) f2722).setAlignment(alignment).setLineSpacing(CropImageView.DEFAULT_ASPECT_RATIO, 1.2f).setIncludePad(false).build();
                staticLayoutBuild322.getClass();
                height = staticLayoutBuild322.getHeight();
                if (height < f10) {
                }
                int iSave22 = canvas2.save();
                canvas2.translate(f1322, f2622);
                staticLayoutBuild322.draw(canvas2);
                return bitmap2;
            }
            f2 = f3;
            canvas2 = canvas3;
        }
        Paint paint422 = new Paint();
        paint422.setAntiAlias(true);
        iOrdinal = this.$backgroundStyle.ordinal();
        if (iOrdinal == 0) {
            if (iOrdinal == 1) {
                f4 = f2;
                paint422.setColor(-16777216);
                canvas2.drawRect(rectF, paint422);
                if (bitmap$default2 != null) {
                    try {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap$default2, s / 10, s3 / 10, true);
                        bitmapCreateScaledBitmap.getClass();
                        Bitmap bitmapFastBlur = UtilsKt.fastBlur(bitmapCreateScaledBitmap);
                        if (bitmapFastBlur != null) {
                            bitmap2 = bitmapCreateBitmap;
                            context = context2;
                            try {
                                RectF rectF2 = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, s, s3);
                                ?? r2 = bitmap;
                                canvas2.drawBitmap(bitmapFastBlur, (Rect) r2, rectF2, (Paint) r2);
                                Paint paint5 = new Paint();
                                paint5.setColor(1291845632);
                                canvas2.drawRect(rectF2, paint5);
                            } catch (Exception unused5) {
                                paint422.setColor(iIntValue);
                                canvas2.drawRect(rectF, paint422);
                                Paint paint2222 = new Paint();
                                paint2222.setColor(iIntValue2);
                                paint2222.setAlpha(22);
                                Paint.Style style222 = Paint.Style.STROKE;
                                paint2222.setStyle(style222);
                                f5 = f4 * 1.0f;
                                paint2222.setStrokeWidth(f5);
                                paint2222.setAntiAlias(true);
                                canvas2.drawRoundRect(rectF, f, f, paint2222);
                                float f13222 = 28.0f * f4;
                                float f14222 = 64.0f * f4;
                                float f15222 = 12.0f * f4;
                                float f16222 = 3.0f * f4;
                                if (bitmap$default2 != null) {
                                }
                                float f17222 = f13222 + f6;
                                float f18222 = 16.0f * f4;
                                float f19222 = f17222 + f18222;
                                float f20222 = s;
                                TextPaint textPaint522 = new TextPaint();
                                textPaint522.setColor(iIntValue2);
                                textPaint522.setTextSize(20.0f * f4);
                                Typeface typeface322 = Typeface.DEFAULT_BOLD;
                                textPaint522.setTypeface(typeface322);
                                textPaint522.setAntiAlias(true);
                                TextPaint textPaint2222 = new TextPaint();
                                textPaint2222.setColor(iIntValue3);
                                textPaint2222.setTextSize(f18222);
                                Typeface typeface2222 = Typeface.DEFAULT;
                                textPaint2222.setTypeface(typeface2222);
                                textPaint2222.setAntiAlias(true);
                                String str3222 = this.$songTitle;
                                int i222 = (int) ((f20222 - f19222) - f13222);
                                StaticLayout.Builder builderObtain222 = StaticLayout.Builder.obtain(str3222, 0, str3222.length(), textPaint522, i222);
                                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                                StaticLayout.Builder maxLines222 = builderObtain222.setAlignment(alignment2222).setMaxLines(1);
                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                StaticLayout staticLayoutBuild422 = maxLines222.setEllipsize(truncateAt222).build();
                                staticLayoutBuild422.getClass();
                                String str4222 = this.$artistName;
                                StaticLayout staticLayoutBuild2222 = StaticLayout.Builder.obtain(str4222, 0, str4222.length(), textPaint2222, i222).setAlignment(alignment2222).setMaxLines(1).setEllipsize(truncateAt222).build();
                                staticLayoutBuild2222.getClass();
                                float f21222 = f4 * 2.0f;
                                canvas2.save();
                                canvas2.translate(f19222, ((f6 / 2.0f) + f13222) - (((staticLayoutBuild2222.getHeight() + staticLayoutBuild422.getHeight()) + f21222) / 2.0f));
                                staticLayoutBuild422.draw(canvas2);
                                canvas2.translate(CropImageView.DEFAULT_ASPECT_RATIO, staticLayoutBuild422.getHeight() + f21222);
                                staticLayoutBuild2222.draw(canvas2);
                                canvas2.restore();
                                float f22222 = 22.0f * f4;
                                float f23222 = (s3 - f13222) - f22222;
                                Paint paint3222 = new Paint();
                                paint3222.setColor(iIntValue3);
                                paint3222.setAntiAlias(true);
                                float f24222 = f13222 + f22222;
                                float f25222 = f23222 + f22222;
                                canvas2.drawOval(new RectF(f13222, f23222, f24222, f25222), paint3222);
                                Context context3222 = context;
                                Drawable drawable222 = context3222.getDrawable(R.drawable.small_icon);
                                if (drawable222 != null) {
                                }
                                if (bitmap$default != null) {
                                }
                                String string222 = context3222.getString(R.string.app_name);
                                string222.getClass();
                                TextPaint textPaint3222 = new TextPaint();
                                textPaint3222.setColor(iIntValue3);
                                textPaint3222.setTextSize(f4 * 14.0f);
                                textPaint3222.setTypeface(typeface322);
                                textPaint3222.setAntiAlias(true);
                                canvas2.drawText(string222, (f4 * 8.0f) + f24222, ((f8 / f9) + f23222) - ((textPaint3222.ascent() + textPaint3222.descent()) / f9), textPaint3222);
                                float f26222 = f17222 + f7;
                                f10 = (f23222 - f7) - f26222;
                                float f27222 = f20222 - (f13222 * f9);
                                TextPaint textPaint4222 = new TextPaint();
                                textPaint4222.setColor(iIntValue2);
                                textPaint4222.setTypeface(Typeface.create(typeface2222, 1));
                                textPaint4222.setAntiAlias(true);
                                textPaint4222.setLetterSpacing(0.005f);
                                f11 = f4 * 50.0f;
                                f12 = 13.0f * f4;
                                while (true) {
                                    alignment = this.$lyricsAlignment;
                                    str = this.$lyrics;
                                    if (f11 <= f12) {
                                    }
                                    f11 -= f5;
                                }
                                textPaint4222.setTextSize(f11);
                                StaticLayout staticLayoutBuild3222 = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint4222, (int) f27222).setAlignment(alignment).setLineSpacing(CropImageView.DEFAULT_ASPECT_RATIO, 1.2f).setIncludePad(false).build();
                                staticLayoutBuild3222.getClass();
                                height = staticLayoutBuild3222.getHeight();
                                if (height < f10) {
                                }
                                int iSave222 = canvas2.save();
                                canvas2.translate(f13222, f26222);
                                staticLayoutBuild3222.draw(canvas2);
                                return bitmap2;
                            }
                        }
                    } catch (Exception unused6) {
                        context = context2;
                        bitmap2 = bitmapCreateBitmap;
                    }
                } else {
                    context = context2;
                    bitmap2 = bitmapCreateBitmap;
                    paint422.setColor(iIntValue);
                    canvas2.drawRect(rectF, paint422);
                }
            } else {
                if (iOrdinal != 2) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return bitmap;
                }
                if (bitmap$default2 != null) {
                    Palette paletteGenerate = new Palette.Builder(bitmap$default2).generate();
                    f4 = f2;
                    paint422.setShader(new LinearGradient(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, s, s3, new int[]{paletteGenerate.getColorForTarget(Target.VIBRANT, iIntValue), paletteGenerate.getColorForTarget(Target.DARK_VIBRANT, iIntValue)}, (float[]) null, Shader.TileMode.CLAMP));
                    canvas2.drawRect(rectF, paint422);
                } else {
                    f4 = f2;
                    paint422.setColor(iIntValue);
                    canvas2.drawRect(rectF, paint422);
                }
            }
            context = context2;
            bitmap2 = bitmapCreateBitmap;
        } else {
            context = context2;
            f4 = f2;
            bitmap2 = bitmapCreateBitmap;
            paint422.setColor(iIntValue);
            canvas2.drawRect(rectF, paint422);
        }
        Paint paint22222 = new Paint();
        paint22222.setColor(iIntValue2);
        paint22222.setAlpha(22);
        Paint.Style style2222 = Paint.Style.STROKE;
        paint22222.setStyle(style2222);
        f5 = f4 * 1.0f;
        paint22222.setStrokeWidth(f5);
        paint22222.setAntiAlias(true);
        canvas2.drawRoundRect(rectF, f, f, paint22222);
        float f132222 = 28.0f * f4;
        float f142222 = 64.0f * f4;
        float f152222 = 12.0f * f4;
        float f162222 = 3.0f * f4;
        if (bitmap$default2 != null) {
            float f28 = f132222 + f142222;
            RectF rectF3 = new RectF(f132222, f132222, f28, f28);
            Path path2 = new Path();
            f6 = f142222;
            path2.addRoundRect(rectF3, f162222, f162222, Path.Direction.CW);
            Paint paint6 = new Paint();
            paint6.setColor(iIntValue2);
            f7 = f152222;
            paint6.setAlpha(40);
            paint6.setStyle(style2222);
            paint6.setStrokeWidth(f5);
            paint6.setAntiAlias(true);
            int iSave3 = canvas2.save();
            canvas2.clipPath(path2);
            try {
                canvas2.drawBitmap(bitmap$default2, (Rect) null, rectF3, (Paint) null);
                canvas2.restoreToCount(iSave3);
                canvas2.drawRoundRect(rectF3, f162222, f162222, paint6);
            } finally {
            }
        } else {
            f6 = f142222;
            f7 = f152222;
        }
        float f172222 = f132222 + f6;
        float f182222 = 16.0f * f4;
        float f192222 = f172222 + f182222;
        float f202222 = s;
        TextPaint textPaint5222 = new TextPaint();
        textPaint5222.setColor(iIntValue2);
        textPaint5222.setTextSize(20.0f * f4);
        Typeface typeface3222 = Typeface.DEFAULT_BOLD;
        textPaint5222.setTypeface(typeface3222);
        textPaint5222.setAntiAlias(true);
        TextPaint textPaint22222 = new TextPaint();
        textPaint22222.setColor(iIntValue3);
        textPaint22222.setTextSize(f182222);
        Typeface typeface22222 = Typeface.DEFAULT;
        textPaint22222.setTypeface(typeface22222);
        textPaint22222.setAntiAlias(true);
        String str32222 = this.$songTitle;
        int i2222 = (int) ((f202222 - f192222) - f132222);
        StaticLayout.Builder builderObtain2222 = StaticLayout.Builder.obtain(str32222, 0, str32222.length(), textPaint5222, i2222);
        Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
        StaticLayout.Builder maxLines2222 = builderObtain2222.setAlignment(alignment22222).setMaxLines(1);
        TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
        StaticLayout staticLayoutBuild4222 = maxLines2222.setEllipsize(truncateAt2222).build();
        staticLayoutBuild4222.getClass();
        String str42222 = this.$artistName;
        StaticLayout staticLayoutBuild22222 = StaticLayout.Builder.obtain(str42222, 0, str42222.length(), textPaint22222, i2222).setAlignment(alignment22222).setMaxLines(1).setEllipsize(truncateAt2222).build();
        staticLayoutBuild22222.getClass();
        float f212222 = f4 * 2.0f;
        canvas2.save();
        canvas2.translate(f192222, ((f6 / 2.0f) + f132222) - (((staticLayoutBuild22222.getHeight() + staticLayoutBuild4222.getHeight()) + f212222) / 2.0f));
        staticLayoutBuild4222.draw(canvas2);
        canvas2.translate(CropImageView.DEFAULT_ASPECT_RATIO, staticLayoutBuild4222.getHeight() + f212222);
        staticLayoutBuild22222.draw(canvas2);
        canvas2.restore();
        float f222222 = 22.0f * f4;
        float f232222 = (s3 - f132222) - f222222;
        Paint paint32222 = new Paint();
        paint32222.setColor(iIntValue3);
        paint32222.setAntiAlias(true);
        float f242222 = f132222 + f222222;
        float f252222 = f232222 + f222222;
        canvas2.drawOval(new RectF(f132222, f232222, f242222, f252222), paint32222);
        Context context32222 = context;
        Drawable drawable2222 = context32222.getDrawable(R.drawable.small_icon);
        bitmap$default = drawable2222 != null ? MathKt.toBitmap$default(drawable2222, 7) : null;
        if (bitmap$default != null) {
            Paint paint7 = new Paint();
            f9 = 2.0f;
            paint7.setColorFilter(new PorterDuffColorFilter(iIntValue, PorterDuff.Mode.SRC_IN));
            paint7.setAntiAlias(true);
            float f29 = (f222222 - f182222) / 2.0f;
            f8 = f222222;
            canvas2.drawBitmap(bitmap$default, (Rect) null, new RectF(f132222 + f29, f232222 + f29, f242222 - f29, f252222 - f29), paint7);
        } else {
            f8 = f222222;
            f9 = 2.0f;
        }
        String string2222 = context32222.getString(R.string.app_name);
        string2222.getClass();
        TextPaint textPaint32222 = new TextPaint();
        textPaint32222.setColor(iIntValue3);
        textPaint32222.setTextSize(f4 * 14.0f);
        textPaint32222.setTypeface(typeface3222);
        textPaint32222.setAntiAlias(true);
        canvas2.drawText(string2222, (f4 * 8.0f) + f242222, ((f8 / f9) + f232222) - ((textPaint32222.ascent() + textPaint32222.descent()) / f9), textPaint32222);
        float f262222 = f172222 + f7;
        f10 = (f232222 - f7) - f262222;
        float f272222 = f202222 - (f132222 * f9);
        TextPaint textPaint42222 = new TextPaint();
        textPaint42222.setColor(iIntValue2);
        textPaint42222.setTypeface(Typeface.create(typeface22222, 1));
        textPaint42222.setAntiAlias(true);
        textPaint42222.setLetterSpacing(0.005f);
        f11 = f4 * 50.0f;
        f12 = 13.0f * f4;
        while (true) {
            alignment = this.$lyricsAlignment;
            str = this.$lyrics;
            if (f11 <= f12) {
                break;
            }
            textPaint42222.setTextSize(f11);
            StaticLayout.Builder.obtain(str, 0, str.length(), textPaint42222, (int) f272222).setAlignment(alignment).setLineSpacing(CropImageView.DEFAULT_ASPECT_RATIO, 1.2f).setIncludePad(false).build().getClass();
            if (r4.getHeight() <= f10) {
                break;
            }
            f11 -= f5;
        }
        textPaint42222.setTextSize(f11);
        StaticLayout staticLayoutBuild32222 = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint42222, (int) f272222).setAlignment(alignment).setLineSpacing(CropImageView.DEFAULT_ASPECT_RATIO, 1.2f).setIncludePad(false).build();
        staticLayoutBuild32222.getClass();
        height = staticLayoutBuild32222.getHeight();
        if (height < f10) {
            f262222 += (f10 - height) / f9;
        }
        int iSave2222 = canvas2.save();
        canvas2.translate(f132222, f262222);
        try {
            staticLayoutBuild32222.draw(canvas2);
            return bitmap2;
        } finally {
        }
    }
}
