package com.metrolist.music.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.content.res.ResourcesCompat;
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
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SongShareCard$create$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $artist;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $coverUrl;
    public final /* synthetic */ String $title;
    public /* synthetic */ Object L$0;
    public Bitmap L$1;
    public Canvas L$2;
    public Ref$ObjectRef L$3;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SongShareCard$create$2(String str, Context context, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.$coverUrl = str;
        this.$context = context;
        this.$title = str2;
        this.$artist = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SongShareCard$create$2 songShareCard$create$2 = new SongShareCard$create$2(this.$coverUrl, this.$context, this.$title, this.$artist, continuation);
        songShareCard$create$2.L$0 = obj;
        return songShareCard$create$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SongShareCard$create$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmapCreateBitmap;
        Canvas canvas;
        Ref$ObjectRef ref$ObjectRef;
        Object objExecute;
        Ref$ObjectRef ref$ObjectRef2;
        Bitmap bitmap;
        Object failure;
        Object obj2;
        int i;
        float f;
        int iSave;
        Drawable drawable;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        boolean z = this.label;
        Context context = this.$context;
        try {
            try {
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    bitmapCreateBitmap = Bitmap.createBitmap(1620, 2025, Bitmap.Config.ARGB_8888);
                    canvas = new Canvas(bitmapCreateBitmap);
                    canvas.scale(1.5f, 1.5f);
                    ref$ObjectRef = new Ref$ObjectRef();
                    String str = this.$coverUrl;
                    if (str != null) {
                        try {
                            RealImageLoader realImageLoaderBuild = new ImageLoader$Builder(context).build();
                            ImageRequest.Builder builder = new ImageRequest.Builder(context);
                            builder.data = str;
                            builder.sizeResolver = new RealSizeResolver(SizeKt.Size(1024, 1024));
                            ImageRequests_androidKt.allowHardware(builder);
                            ImageRequest imageRequestBuild = builder.build();
                            this.L$0 = coroutineScope;
                            this.L$1 = bitmapCreateBitmap;
                            this.L$2 = canvas;
                            this.L$3 = ref$ObjectRef;
                            this.label = true;
                            objExecute = realImageLoaderBuild.execute(imageRequestBuild, this);
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objExecute == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } catch (Exception unused) {
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef = ref$ObjectRef2;
                            bitmap = (Bitmap) ref$ObjectRef.element;
                            int iIntValue = -1144221;
                            if (bitmap != null) {
                            }
                            RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1080.0f, 1350.0f);
                            Paint paint = new Paint(3);
                            paint.setColor(-15987954);
                            canvas.drawRect(rectF, paint);
                            obj2 = ref$ObjectRef.element;
                            if (obj2 != null) {
                            }
                            int iArgb = Color.argb(150, Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            paint.setShader(new RadialGradient(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1188.0f, iArgb, 0, tileMode));
                            canvas.drawRect(rectF, paint);
                            paint.setShader(new RadialGradient(1080.0f, 1282.5f, 1080.0f, Color.argb(90, Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)), 0, tileMode));
                            canvas.drawRect(rectF, paint);
                            paint.setShader(null);
                            RectF rectF2 = new RectF(80.0f, 110.0f, 1000.0f, 1200.0f);
                            Paint.Style style = Paint.Style.FILL;
                            paint.setStyle(style);
                            paint.setColor(452984831);
                            canvas.drawRoundRect(rectF2, 84.0f, 84.0f, paint);
                            paint.setShader(new LinearGradient(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, new int[]{-1711276033, 234881023, 1509949439}, new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 0.55f, 1.0f}, tileMode));
                            Paint.Style style2 = Paint.Style.STROKE;
                            paint.setStyle(style2);
                            paint.setStrokeWidth(2.5f);
                            canvas.drawRoundRect(rectF2, 84.0f, 84.0f, paint);
                            paint.setShader(null);
                            paint.setStyle(style);
                            float fWidth = rectF2.width() - 200.0f;
                            float f2 = rectF2.left + 100.0f;
                            float f3 = rectF2.top + 60.0f;
                            RectF rectF3 = new RectF(f2, f3, f2 + fWidth, fWidth + f3);
                            Paint paint2 = new Paint(1);
                            paint2.setColor(-16777216);
                            paint2.setShadowLayer(60.0f, CropImageView.DEFAULT_ASPECT_RATIO, 30.0f, -1728053248);
                            canvas.drawRoundRect(rectF3, 56.0f, 56.0f, paint2);
                            if (ref$ObjectRef.element == null) {
                            }
                            paint.setColor(1090519039);
                            paint.setStyle(style2);
                            paint.setStrokeWidth(2.0f);
                            canvas.drawRoundRect(rectF3, f, f, paint);
                            paint.setStyle(style);
                            Typeface font = ResourcesCompat.getFont(context, R.font.dm_sans);
                            if (font != null) {
                            }
                            if (font != null) {
                            }
                            float f4 = rectF2.left + 100.0f;
                            int iWidth = (int) (rectF2.width() - 200.0f);
                            TextPaint textPaint = new TextPaint(1);
                            textPaint.setColor(-1);
                            textPaint.setTextSize(58.0f);
                            textPaint.setTypeface(typefaceCreate);
                            String str2 = this.$title;
                            StaticLayout.Builder maxLines = StaticLayout.Builder.obtain(str2, 0, str2.length(), textPaint, iWidth).setMaxLines(i);
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            StaticLayout staticLayoutBuild = maxLines.setEllipsize(truncateAt).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
                            staticLayoutBuild.getClass();
                            float f5 = rectF3.bottom + 56.0f;
                            iSave = canvas.save();
                            canvas.translate(f4, f5);
                            staticLayoutBuild.draw(canvas);
                            canvas.restoreToCount(iSave);
                            TextPaint textPaint2 = new TextPaint(1);
                            textPaint2.setColor(-855638017);
                            textPaint2.setTextSize(40.0f);
                            textPaint2.setTypeface(typefaceCreate);
                            String str3 = this.$artist;
                            StaticLayout staticLayoutBuild2 = StaticLayout.Builder.obtain(str3, 0, str3.length(), textPaint2, iWidth).setMaxLines(1).setEllipsize(truncateAt).build();
                            staticLayoutBuild2.getClass();
                            float height = rectF3.bottom + 56.0f + staticLayoutBuild.getHeight() + 12.0f;
                            iSave = canvas.save();
                            canvas.translate(f4, height);
                            staticLayoutBuild2.draw(canvas);
                            canvas.restoreToCount(iSave);
                            drawable = context.getDrawable(R.drawable.app_logo);
                            if (drawable != null) {
                            }
                            TextPaint textPaint3 = new TextPaint(1);
                            textPaint3.setColor(-1);
                            textPaint3.setTextSize(50.0f);
                            textPaint3.setTypeface(typefaceCreate);
                            canvas.drawText("Auralys", 186.0f, 1295.0f, textPaint3);
                            return bitmapCreateBitmap;
                        }
                    }
                    bitmap = (Bitmap) ref$ObjectRef.element;
                    int iIntValue2 = -1144221;
                    if (bitmap != null) {
                        try {
                            Palette.Builder builder2 = new Palette.Builder(bitmap);
                            builder2.mMaxColors = (byte) 12;
                            Palette paletteGenerate = builder2.generate();
                            Palette.Swatch swatch = paletteGenerate.mDominantSwatch;
                            failure = new Integer(paletteGenerate.getColorForTarget(Target.VIBRANT, swatch != null ? swatch.mRgb : -1144221));
                        } catch (Throwable th) {
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        Integer num = (Integer) failure;
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        }
                    }
                    RectF rectF4 = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1080.0f, 1350.0f);
                    Paint paint3 = new Paint(3);
                    paint3.setColor(-15987954);
                    canvas.drawRect(rectF4, paint3);
                    obj2 = ref$ObjectRef.element;
                    if (obj2 != null) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap((Bitmap) obj2, 24, 24, true);
                        bitmapCreateScaledBitmap.getClass();
                        canvas.drawBitmap(bitmapCreateScaledBitmap, (Rect) null, rectF4, paint3);
                        paint3.setColor(-1728053248);
                        canvas.drawRect(rectF4, paint3);
                    }
                    int iArgb2 = Color.argb(150, Color.red(iIntValue2), Color.green(iIntValue2), Color.blue(iIntValue2));
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    paint3.setShader(new RadialGradient(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1188.0f, iArgb2, 0, tileMode2));
                    canvas.drawRect(rectF4, paint3);
                    paint3.setShader(new RadialGradient(1080.0f, 1282.5f, 1080.0f, Color.argb(90, Color.red(iIntValue2), Color.green(iIntValue2), Color.blue(iIntValue2)), 0, tileMode2));
                    canvas.drawRect(rectF4, paint3);
                    paint3.setShader(null);
                    RectF rectF22 = new RectF(80.0f, 110.0f, 1000.0f, 1200.0f);
                    Paint.Style style3 = Paint.Style.FILL;
                    paint3.setStyle(style3);
                    paint3.setColor(452984831);
                    canvas.drawRoundRect(rectF22, 84.0f, 84.0f, paint3);
                    paint3.setShader(new LinearGradient(rectF22.left, rectF22.top, rectF22.right, rectF22.bottom, new int[]{-1711276033, 234881023, 1509949439}, new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 0.55f, 1.0f}, tileMode2));
                    Paint.Style style22 = Paint.Style.STROKE;
                    paint3.setStyle(style22);
                    paint3.setStrokeWidth(2.5f);
                    canvas.drawRoundRect(rectF22, 84.0f, 84.0f, paint3);
                    paint3.setShader(null);
                    paint3.setStyle(style3);
                    float fWidth2 = rectF22.width() - 200.0f;
                    float f22 = rectF22.left + 100.0f;
                    float f32 = rectF22.top + 60.0f;
                    RectF rectF32 = new RectF(f22, f32, f22 + fWidth2, fWidth2 + f32);
                    Paint paint22 = new Paint(1);
                    paint22.setColor(-16777216);
                    paint22.setShadowLayer(60.0f, CropImageView.DEFAULT_ASPECT_RATIO, 30.0f, -1728053248);
                    canvas.drawRoundRect(rectF32, 56.0f, 56.0f, paint22);
                    if (ref$ObjectRef.element == null) {
                        Path path = new Path();
                        path.addRoundRect(rectF32, 56.0f, 56.0f, Path.Direction.CW);
                        iSave = canvas.save();
                        canvas.clipPath(path);
                        try {
                            int iMin = Math.min(((Bitmap) ref$ObjectRef.element).getWidth(), ((Bitmap) ref$ObjectRef.element).getHeight());
                            i = 2;
                            canvas.drawBitmap((Bitmap) ref$ObjectRef.element, new Rect((((Bitmap) ref$ObjectRef.element).getWidth() - iMin) / 2, (((Bitmap) ref$ObjectRef.element).getHeight() - iMin) / 2, (((Bitmap) ref$ObjectRef.element).getWidth() + iMin) / 2, (((Bitmap) ref$ObjectRef.element).getHeight() + iMin) / 2), rectF32, paint3);
                            canvas.restoreToCount(iSave);
                            f = 56.0f;
                        } finally {
                        }
                    } else {
                        i = 2;
                        paint3.setColor(Color.argb(200, Color.red(iIntValue2), Color.green(iIntValue2), Color.blue(iIntValue2)));
                        f = 56.0f;
                        canvas.drawRoundRect(rectF32, 56.0f, 56.0f, paint3);
                    }
                    paint3.setColor(1090519039);
                    paint3.setStyle(style22);
                    paint3.setStrokeWidth(2.0f);
                    canvas.drawRoundRect(rectF32, f, f, paint3);
                    paint3.setStyle(style3);
                    Typeface font2 = ResourcesCompat.getFont(context, R.font.dm_sans);
                    Typeface typefaceCreate = (font2 != null || Build.VERSION.SDK_INT < 28) ? Typeface.DEFAULT_BOLD : Typeface.create(font2, 700, false);
                    Typeface typefaceCreate2 = (font2 != null || Build.VERSION.SDK_INT < 28) ? Typeface.DEFAULT : Typeface.create(font2, 450, false);
                    float f42 = rectF22.left + 100.0f;
                    int iWidth2 = (int) (rectF22.width() - 200.0f);
                    TextPaint textPaint4 = new TextPaint(1);
                    textPaint4.setColor(-1);
                    textPaint4.setTextSize(58.0f);
                    textPaint4.setTypeface(typefaceCreate);
                    String str22 = this.$title;
                    StaticLayout.Builder maxLines2 = StaticLayout.Builder.obtain(str22, 0, str22.length(), textPaint4, iWidth2).setMaxLines(i);
                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                    StaticLayout staticLayoutBuild3 = maxLines2.setEllipsize(truncateAt2).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
                    staticLayoutBuild3.getClass();
                    float f52 = rectF32.bottom + 56.0f;
                    iSave = canvas.save();
                    canvas.translate(f42, f52);
                    staticLayoutBuild3.draw(canvas);
                    canvas.restoreToCount(iSave);
                    TextPaint textPaint22 = new TextPaint(1);
                    textPaint22.setColor(-855638017);
                    textPaint22.setTextSize(40.0f);
                    textPaint22.setTypeface(typefaceCreate2);
                    String str32 = this.$artist;
                    StaticLayout staticLayoutBuild22 = StaticLayout.Builder.obtain(str32, 0, str32.length(), textPaint22, iWidth2).setMaxLines(1).setEllipsize(truncateAt2).build();
                    staticLayoutBuild22.getClass();
                    float height2 = rectF32.bottom + 56.0f + staticLayoutBuild3.getHeight() + 12.0f;
                    iSave = canvas.save();
                    canvas.translate(f42, height2);
                    staticLayoutBuild22.draw(canvas);
                    canvas.restoreToCount(iSave);
                    drawable = context.getDrawable(R.drawable.app_logo);
                    if (drawable != null) {
                        canvas.drawBitmap(MathKt.toBitmap$default(drawable, 4), (Rect) null, new RectF(80.0f, 1236.0f, 164.0f, 1320.0f), paint3);
                    }
                    TextPaint textPaint32 = new TextPaint(1);
                    textPaint32.setColor(-1);
                    textPaint32.setTextSize(50.0f);
                    textPaint32.setTypeface(typefaceCreate);
                    canvas.drawText("Auralys", 186.0f, 1295.0f, textPaint32);
                    return bitmapCreateBitmap;
                }
                if (!z) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef2 = this.L$3;
                canvas = this.L$2;
                bitmapCreateBitmap = this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    ref$ObjectRef = ref$ObjectRef2;
                    objExecute = obj;
                } catch (Exception unused2) {
                    ref$ObjectRef = ref$ObjectRef2;
                    bitmap = (Bitmap) ref$ObjectRef.element;
                    int iIntValue22 = -1144221;
                    if (bitmap != null) {
                    }
                    RectF rectF42 = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1080.0f, 1350.0f);
                    Paint paint32 = new Paint(3);
                    paint32.setColor(-15987954);
                    canvas.drawRect(rectF42, paint32);
                    obj2 = ref$ObjectRef.element;
                    if (obj2 != null) {
                    }
                    int iArgb22 = Color.argb(150, Color.red(iIntValue22), Color.green(iIntValue22), Color.blue(iIntValue22));
                    Shader.TileMode tileMode22 = Shader.TileMode.CLAMP;
                    paint32.setShader(new RadialGradient(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1188.0f, iArgb22, 0, tileMode22));
                    canvas.drawRect(rectF42, paint32);
                    paint32.setShader(new RadialGradient(1080.0f, 1282.5f, 1080.0f, Color.argb(90, Color.red(iIntValue22), Color.green(iIntValue22), Color.blue(iIntValue22)), 0, tileMode22));
                    canvas.drawRect(rectF42, paint32);
                    paint32.setShader(null);
                    RectF rectF222 = new RectF(80.0f, 110.0f, 1000.0f, 1200.0f);
                    Paint.Style style32 = Paint.Style.FILL;
                    paint32.setStyle(style32);
                    paint32.setColor(452984831);
                    canvas.drawRoundRect(rectF222, 84.0f, 84.0f, paint32);
                    paint32.setShader(new LinearGradient(rectF222.left, rectF222.top, rectF222.right, rectF222.bottom, new int[]{-1711276033, 234881023, 1509949439}, new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 0.55f, 1.0f}, tileMode22));
                    Paint.Style style222 = Paint.Style.STROKE;
                    paint32.setStyle(style222);
                    paint32.setStrokeWidth(2.5f);
                    canvas.drawRoundRect(rectF222, 84.0f, 84.0f, paint32);
                    paint32.setShader(null);
                    paint32.setStyle(style32);
                    float fWidth22 = rectF222.width() - 200.0f;
                    float f222 = rectF222.left + 100.0f;
                    float f322 = rectF222.top + 60.0f;
                    RectF rectF322 = new RectF(f222, f322, f222 + fWidth22, fWidth22 + f322);
                    Paint paint222 = new Paint(1);
                    paint222.setColor(-16777216);
                    paint222.setShadowLayer(60.0f, CropImageView.DEFAULT_ASPECT_RATIO, 30.0f, -1728053248);
                    canvas.drawRoundRect(rectF322, 56.0f, 56.0f, paint222);
                    if (ref$ObjectRef.element == null) {
                    }
                    paint32.setColor(1090519039);
                    paint32.setStyle(style222);
                    paint32.setStrokeWidth(2.0f);
                    canvas.drawRoundRect(rectF322, f, f, paint32);
                    paint32.setStyle(style32);
                    Typeface font22 = ResourcesCompat.getFont(context, R.font.dm_sans);
                    if (font22 != null) {
                    }
                    if (font22 != null) {
                    }
                    float f422 = rectF222.left + 100.0f;
                    int iWidth22 = (int) (rectF222.width() - 200.0f);
                    TextPaint textPaint42 = new TextPaint(1);
                    textPaint42.setColor(-1);
                    textPaint42.setTextSize(58.0f);
                    textPaint42.setTypeface(typefaceCreate);
                    String str222 = this.$title;
                    StaticLayout.Builder maxLines22 = StaticLayout.Builder.obtain(str222, 0, str222.length(), textPaint42, iWidth22).setMaxLines(i);
                    TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                    StaticLayout staticLayoutBuild32 = maxLines22.setEllipsize(truncateAt22).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
                    staticLayoutBuild32.getClass();
                    float f522 = rectF322.bottom + 56.0f;
                    iSave = canvas.save();
                    canvas.translate(f422, f522);
                    staticLayoutBuild32.draw(canvas);
                    canvas.restoreToCount(iSave);
                    TextPaint textPaint222 = new TextPaint(1);
                    textPaint222.setColor(-855638017);
                    textPaint222.setTextSize(40.0f);
                    textPaint222.setTypeface(typefaceCreate2);
                    String str322 = this.$artist;
                    StaticLayout staticLayoutBuild222 = StaticLayout.Builder.obtain(str322, 0, str322.length(), textPaint222, iWidth22).setMaxLines(1).setEllipsize(truncateAt22).build();
                    staticLayoutBuild222.getClass();
                    float height22 = rectF322.bottom + 56.0f + staticLayoutBuild32.getHeight() + 12.0f;
                    iSave = canvas.save();
                    canvas.translate(f422, height22);
                    staticLayoutBuild222.draw(canvas);
                    canvas.restoreToCount(iSave);
                    drawable = context.getDrawable(R.drawable.app_logo);
                    if (drawable != null) {
                    }
                    TextPaint textPaint322 = new TextPaint(1);
                    textPaint322.setColor(-1);
                    textPaint322.setTextSize(50.0f);
                    textPaint322.setTypeface(typefaceCreate);
                    canvas.drawText("Auralys", 186.0f, 1295.0f, textPaint322);
                    return bitmapCreateBitmap;
                }
                staticLayoutBuild222.draw(canvas);
                canvas.restoreToCount(iSave);
                drawable = context.getDrawable(R.drawable.app_logo);
                if (drawable != null) {
                }
                TextPaint textPaint3222 = new TextPaint(1);
                textPaint3222.setColor(-1);
                textPaint3222.setTextSize(50.0f);
                textPaint3222.setTypeface(typefaceCreate);
                canvas.drawText("Auralys", 186.0f, 1295.0f, textPaint3222);
                return bitmapCreateBitmap;
            } finally {
            }
            staticLayoutBuild32.draw(canvas);
            canvas.restoreToCount(iSave);
            TextPaint textPaint2222 = new TextPaint(1);
            textPaint2222.setColor(-855638017);
            textPaint2222.setTextSize(40.0f);
            textPaint2222.setTypeface(typefaceCreate2);
            String str3222 = this.$artist;
            StaticLayout staticLayoutBuild2222 = StaticLayout.Builder.obtain(str3222, 0, str3222.length(), textPaint2222, iWidth22).setMaxLines(1).setEllipsize(truncateAt22).build();
            staticLayoutBuild2222.getClass();
            float height222 = rectF322.bottom + 56.0f + staticLayoutBuild32.getHeight() + 12.0f;
            iSave = canvas.save();
            canvas.translate(f422, height222);
        } finally {
        }
        Image image = ((ImageResult) objExecute).getImage();
        ref$ObjectRef.element = image != null ? UriKt.toBitmap$default(image) : null;
        bitmap = (Bitmap) ref$ObjectRef.element;
        int iIntValue222 = -1144221;
        if (bitmap != null) {
        }
        RectF rectF422 = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1080.0f, 1350.0f);
        Paint paint322 = new Paint(3);
        paint322.setColor(-15987954);
        canvas.drawRect(rectF422, paint322);
        obj2 = ref$ObjectRef.element;
        if (obj2 != null) {
        }
        int iArgb222 = Color.argb(150, Color.red(iIntValue222), Color.green(iIntValue222), Color.blue(iIntValue222));
        Shader.TileMode tileMode222 = Shader.TileMode.CLAMP;
        paint322.setShader(new RadialGradient(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1188.0f, iArgb222, 0, tileMode222));
        canvas.drawRect(rectF422, paint322);
        paint322.setShader(new RadialGradient(1080.0f, 1282.5f, 1080.0f, Color.argb(90, Color.red(iIntValue222), Color.green(iIntValue222), Color.blue(iIntValue222)), 0, tileMode222));
        canvas.drawRect(rectF422, paint322);
        paint322.setShader(null);
        RectF rectF2222 = new RectF(80.0f, 110.0f, 1000.0f, 1200.0f);
        Paint.Style style322 = Paint.Style.FILL;
        paint322.setStyle(style322);
        paint322.setColor(452984831);
        canvas.drawRoundRect(rectF2222, 84.0f, 84.0f, paint322);
        paint322.setShader(new LinearGradient(rectF2222.left, rectF2222.top, rectF2222.right, rectF2222.bottom, new int[]{-1711276033, 234881023, 1509949439}, new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 0.55f, 1.0f}, tileMode222));
        Paint.Style style2222 = Paint.Style.STROKE;
        paint322.setStyle(style2222);
        paint322.setStrokeWidth(2.5f);
        canvas.drawRoundRect(rectF2222, 84.0f, 84.0f, paint322);
        paint322.setShader(null);
        paint322.setStyle(style322);
        float fWidth222 = rectF2222.width() - 200.0f;
        float f2222 = rectF2222.left + 100.0f;
        float f3222 = rectF2222.top + 60.0f;
        RectF rectF3222 = new RectF(f2222, f3222, f2222 + fWidth222, fWidth222 + f3222);
        Paint paint2222 = new Paint(1);
        paint2222.setColor(-16777216);
        paint2222.setShadowLayer(60.0f, CropImageView.DEFAULT_ASPECT_RATIO, 30.0f, -1728053248);
        canvas.drawRoundRect(rectF3222, 56.0f, 56.0f, paint2222);
        if (ref$ObjectRef.element == null) {
        }
        paint322.setColor(1090519039);
        paint322.setStyle(style2222);
        paint322.setStrokeWidth(2.0f);
        canvas.drawRoundRect(rectF3222, f, f, paint322);
        paint322.setStyle(style322);
        Typeface font222 = ResourcesCompat.getFont(context, R.font.dm_sans);
        if (font222 != null) {
        }
        if (font222 != null) {
        }
        float f4222 = rectF2222.left + 100.0f;
        int iWidth222 = (int) (rectF2222.width() - 200.0f);
        TextPaint textPaint422 = new TextPaint(1);
        textPaint422.setColor(-1);
        textPaint422.setTextSize(58.0f);
        textPaint422.setTypeface(typefaceCreate);
        String str2222 = this.$title;
        StaticLayout.Builder maxLines222 = StaticLayout.Builder.obtain(str2222, 0, str2222.length(), textPaint422, iWidth222).setMaxLines(i);
        TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
        StaticLayout staticLayoutBuild322 = maxLines222.setEllipsize(truncateAt222).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
        staticLayoutBuild322.getClass();
        float f5222 = rectF3222.bottom + 56.0f;
        iSave = canvas.save();
        canvas.translate(f4222, f5222);
    }
}
