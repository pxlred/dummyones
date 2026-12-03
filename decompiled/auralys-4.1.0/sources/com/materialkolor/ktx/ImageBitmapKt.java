package com.materialkolor.ktx;

import android.graphics.Bitmap;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import com.materialkolor.quantize.QuantizerCelebi;
import com.materialkolor.quantize.QuantizerWu;
import dagger.hilt.EntryPoints;
import io.ktor.http.ContentType;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\u001a-\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001aA\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\r*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0013\u001a\u00020\b*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0014\u001a\u0004\u0018\u00010\b*\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aE\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a5\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c²\u0006\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/materialkolor/quantize/QuantizerCelebi;", "Landroidx/compose/ui/graphics/ImageBitmap;", ContentType.Image.TYPE, "", "maxColors", "", "quantize", "(Lcom/materialkolor/quantize/QuantizerCelebi;Landroidx/compose/ui/graphics/ImageBitmap;I)Ljava/util/Map;", "Landroidx/compose/ui/graphics/Color;", "fallback", "", "filter", "desired", "", "themeColors-XO-JAsU", "(Landroidx/compose/ui/graphics/ImageBitmap;IJZI)Ljava/util/List;", "themeColors", "themeColor-RPmYEkk", "(Landroidx/compose/ui/graphics/ImageBitmap;JZI)J", "themeColor", "themeColorOrNull", "(Landroidx/compose/ui/graphics/ImageBitmap;ZI)Landroidx/compose/ui/graphics/Color;", "rememberThemeColors-8V94_ZQ", "(Landroidx/compose/ui/graphics/ImageBitmap;JIZILandroidx/compose/runtime/Composer;II)Ljava/util/List;", "rememberThemeColors", "rememberThemeColor-sW7UJKQ", "(Landroidx/compose/ui/graphics/ImageBitmap;JZILandroidx/compose/runtime/Composer;II)J", "rememberThemeColor", "MaterialKolor:material-kolor"}, k = 2, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ImageBitmapKt {
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0441, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0448, code lost:
    
        if (r2 >= r5) goto L364;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x044a, code lost:
    
        r3 = (com.materialkolor.quantize.QuantizerWu.Box[]) r15.cubes;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x044e, code lost:
    
        if (r3 == null) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0450, code lost:
    
        r3 = r3[r2];
        r6 = (int[]) r15.weights;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0456, code lost:
    
        if (r6 == null) goto L366;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0458, code lost:
    
        r6 = kotlin.collections.CollectionsKt__IterablesKt.volume(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x045c, code lost:
    
        if (r6 <= 0) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x045e, code lost:
    
        r7 = (int[]) r15.momentsR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0462, code lost:
    
        if (r7 == null) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0464, code lost:
    
        r7 = kotlin.collections.CollectionsKt__IterablesKt.volume(r3, r7) / r6;
        r11 = (int[]) r15.momentsG;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x046d, code lost:
    
        if (r11 == null) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x046f, code lost:
    
        r11 = kotlin.collections.CollectionsKt__IterablesKt.volume(r3, r11) / r6;
        r12 = (int[]) r15.momentsB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0478, code lost:
    
        if (r12 == null) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x047a, code lost:
    
        r1.add(java.lang.Integer.valueOf(((kotlin.collections.CollectionsKt__IterablesKt.volume(r3, r12) / r6) & 255) | ((((r7 & 255) << 16) | (-16777216)) | ((r11 & 255) << 8))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0496, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("momentsB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0499, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x049a, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("momentsG");
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x049d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x049e, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("momentsR");
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x04a1, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04a2, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x04a5, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x04a8, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x04a9, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x04ac, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x04ad, code lost:
    
        r2 = new java.util.LinkedHashMap();
        r3 = r1.size();
        r5 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x04b8, code lost:
    
        if (r5 >= r3) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x04ba, code lost:
    
        r6 = r1.get(r5);
        r5 = r5 + 1;
        r2.put(java.lang.Integer.valueOf(((java.lang.Number) r6).intValue()), java.lang.Integer.valueOf(r37));
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x04d2, code lost:
    
        r1 = r2.keySet();
        r2 = r1.size();
        r3 = new int[r2];
        r1 = r1.iterator();
        r5 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x04e6, code lost:
    
        if (r1.hasNext() == false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x04e8, code lost:
    
        r3[r5] = ((java.lang.Number) r1.next()).intValue();
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x04f8, code lost:
    
        r1 = new kotlin.random.XorWowRandom(272008, r37);
        r5 = new java.util.LinkedHashMap();
        r6 = new double[r4][];
        r7 = new int[r4];
        r8 = 0;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x050e, code lost:
    
        if (r8 >= r4) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0510, code lost:
    
        r11 = r16[r8];
        r12 = (java.lang.Integer) r5.get(java.lang.Integer.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x051c, code lost:
    
        if (r12 != null) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x051e, code lost:
    
        r12 = com.materialkolor.utils.MathUtils.labFromArgb(r11);
        r6[r9] = new double[]{r12[0], r12[1], r12[2]};
        r7[r9] = r11;
        r9 = r9 + 1;
        r5.put(java.lang.Integer.valueOf(r11), 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0547, code lost:
    
        r5.put(java.lang.Integer.valueOf(r11), java.lang.Integer.valueOf(r12.intValue() + 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x055a, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x055d, code lost:
    
        r4 = new int[r9];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0560, code lost:
    
        if (r8 >= r9) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0562, code lost:
    
        r11 = r5.get(java.lang.Integer.valueOf(r7[r8]));
        r11.getClass();
        r4[r8] = ((java.lang.Number) r11).intValue();
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x057a, code lost:
    
        r0 = java.lang.Math.min(r38, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x057e, code lost:
    
        if (r2 != 0) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0581, code lost:
    
        r0 = java.lang.Math.min(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0585, code lost:
    
        r5 = new double[r0][];
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0588, code lost:
    
        if (r7 >= r2) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x058a, code lost:
    
        r8 = com.materialkolor.utils.MathUtils.labFromArgb(r3[r7]);
        r5[r7] = new double[]{r8[0], r8[1], r8[2]};
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x05a8, code lost:
    
        r13 = 0;
        r2 = new int[r9];
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x05ac, code lost:
    
        if (r3 >= r9) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05ae, code lost:
    
        r2[r3] = r1.nextInt(r13, r0);
        r3 = r3 + 1;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x05b8, code lost:
    
        r1 = new int[r0][];
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x05bb, code lost:
    
        if (r3 >= r0) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x05bd, code lost:
    
        r1[r3] = new int[r0];
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x05c4, code lost:
    
        r3 = new com.materialkolor.quantize.QuantizerWsmeans$Distance[r0][];
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x05c7, code lost:
    
        if (r7 >= r0) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x05c9, code lost:
    
        r8 = new com.materialkolor.quantize.QuantizerWsmeans$Distance[r0];
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x05cc, code lost:
    
        if (r11 >= r0) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x05ce, code lost:
    
        r8[r11] = new com.materialkolor.quantize.QuantizerWsmeans$Distance();
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x05d8, code lost:
    
        r3[r7] = r8;
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x05dd, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x05de, code lost:
    
        if (r7 >= r0) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x05e0, code lost:
    
        r3[r7] = new com.materialkolor.quantize.QuantizerWsmeans$Distance[r0];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x05e5, code lost:
    
        if (r8 >= r0) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x05e7, code lost:
    
        r3[r7][r8] = new com.materialkolor.quantize.QuantizerWsmeans$Distance();
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x05f3, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x05f6, code lost:
    
        r7 = new int[r0];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x05fb, code lost:
    
        if (r8 >= 10) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x05fd, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x05fe, code lost:
    
        if (r11 >= r0) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0600, code lost:
    
        r12 = r11 + 1;
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0603, code lost:
    
        if (r13 >= r0) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0605, code lost:
    
        r14 = r5[r11];
        r14.getClass();
        r15 = r5[r13];
        r15.getClass();
        r14 = okio.Okio__OkioKt.distance(r14, r15);
        r10 = r3[r13][r11];
        r10.getClass();
        r10.distance = r14;
        r10 = r3[r13][r11];
        r10.getClass();
        r10.index = r11;
        r10 = r3[r11][r13];
        r10.getClass();
        r10.distance = r14;
        r10 = r3[r11][r13];
        r10.getClass();
        r10.index = r13;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x063b, code lost:
    
        r10 = r3[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x063f, code lost:
    
        if (r10.length <= 1) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0641, code lost:
    
        r13 = new androidx.palette.graphics.ColorCutQuantizer.AnonymousClass1((byte) 5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0648, code lost:
    
        if (r10.length <= 1) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x064a, code lost:
    
        java.util.Arrays.sort(r10, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x064d, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x064e, code lost:
    
        if (r10 >= r0) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0650, code lost:
    
        r13 = r1[r11];
        r13.getClass();
        r14 = r3[r11][r10];
        r14.getClass();
        r13[r10] = r14.index;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0663, code lost:
    
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0666, code lost:
    
        r10 = 0;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0668, code lost:
    
        if (r10 >= r9) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x066a, code lost:
    
        r12 = r6[r10];
        r12.getClass();
        r13 = r2[r10];
        r14 = r5[r13];
        r14.getClass();
        r14 = okio.Okio__OkioKt.distance(r12, r14);
        r16 = r1;
        r18 = r2;
        r19 = r14;
        r1 = 0;
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0682, code lost:
    
        if (r1 >= r0) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0684, code lost:
    
        r22 = r1;
        r1 = r3[r13][r22];
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x068a, code lost:
    
        if (r1 != null) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x068c, code lost:
    
        r23 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0691, code lost:
    
        r23 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x069d, code lost:
    
        if (r1.distance < (4.0d * r14)) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06a0, code lost:
    
        r1 = r5[r22];
        r1.getClass();
        r3 = okio.Okio__OkioKt.distance(r12, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x06ab, code lost:
    
        if (r3 >= r19) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x06ad, code lost:
    
        r19 = r3;
        r2 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06b1, code lost:
    
        r1 = r22 + 1;
        r4 = r21;
        r3 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06b8, code lost:
    
        r23 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x06bd, code lost:
    
        if (r2 == (-1)) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x06d0, code lost:
    
        if (java.lang.Math.abs(java.lang.Math.sqrt(r19) - java.lang.Math.sqrt(r14)) <= 3.0d) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x06d2, code lost:
    
        r11 = r11 + 1;
        r18[r10] = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x06d6, code lost:
    
        r10 = r10 + 1;
        r1 = r16;
        r2 = r18;
        r4 = r21;
        r3 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x06e1, code lost:
    
        r16 = r1;
        r18 = r2;
        r23 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x06e9, code lost:
    
        if (r11 != 0) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x06eb, code lost:
    
        if (r8 == 0) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x06ef, code lost:
    
        r1 = new double[r0];
        r2 = new double[r0];
        r3 = new double[r0];
        r13 = 0;
        java.util.Arrays.fill(r7, 0, r0, 0);
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x06fa, code lost:
    
        if (r4 >= r9) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x06fc, code lost:
    
        r10 = r18[r4];
        r11 = r6[r4];
        r12 = r21[r4];
        r7[r10] = r7[r10] + r12;
        r14 = r1[r10];
        r11.getClass();
        r12 = r12;
        r1[r10] = (r11[r13] * r12) + r14;
        r2[r10] = (r11[1] * r12) + r2[r10];
        r3[r10] = (r11[2] * r12) + r3[r10];
        r4 = r4 + 1;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0731, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0732, code lost:
    
        if (r4 >= r0) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0734, code lost:
    
        r10 = r7[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0736, code lost:
    
        if (r10 != 0) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0738, code lost:
    
        r5[r4] = new double[]{0.0d, 0.0d, 0.0d};
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0741, code lost:
    
        r14 = r10;
        r12 = r1[r4] / r14;
        r19 = r2[r4] / r14;
        r25 = r3[r4] / r14;
        r10 = r5[r4];
        r10.getClass();
        r10[0] = r12;
        r10 = r5[r4];
        r10.getClass();
        r10[1] = r19;
        r10 = r5[r4];
        r10.getClass();
        r10[2] = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0768, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x076b, code lost:
    
        r8 = r8 + 1;
        r1 = r16;
        r2 = r18;
        r4 = r21;
        r3 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0779, code lost:
    
        r1 = new java.util.LinkedHashMap();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x077f, code lost:
    
        if (r6 >= r0) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0781, code lost:
    
        r2 = r7[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0783, code lost:
    
        if (r2 != 0) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x078b, code lost:
    
        r3 = r5[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x078e, code lost:
    
        if (r3 == null) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0790, code lost:
    
        r8 = r3[0];
        r10 = r3[1];
        r8 = (r8 + 16.0d) / 116.0d;
        r3 = r8 - (r3[2] / 200.0d);
        r10 = com.materialkolor.utils.MathUtils.labInvf((r10 / 500.0d) + r8);
        r8 = com.materialkolor.utils.MathUtils.labInvf(r8);
        r3 = com.materialkolor.utils.MathUtils.labInvf(r3);
        r12 = com.materialkolor.utils.MathUtils.WHITE_POINT_D65;
        r3 = java.lang.Integer.valueOf(com.materialkolor.utils.MathUtils.argbFromXyz(r10 * r12[0], r8 * r12[1], r3 * r12[2]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x07d4, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x07da, code lost:
    
        if (r3 == null) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x07e0, code lost:
    
        if (r1.containsKey(r3) == false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x07e3, code lost:
    
        r1.put(r3, java.lang.Integer.valueOf(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x07ea, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x07ed, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x040c A[LOOP:6: B:101:0x028b->B:169:0x040c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0407 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map<Integer, Integer> quantize(QuantizerCelebi quantizerCelebi, ImageBitmap imageBitmap, int i) {
        Bitmap bitmapCopy;
        boolean z;
        String str;
        int[] iArr;
        String str2;
        int i2;
        int i3;
        int i4;
        double dVariance;
        double dVariance2;
        int i5;
        double d;
        quantizerCelebi.getClass();
        imageBitmap.getClass();
        AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) imageBitmap;
        Bitmap bitmap = androidImageBitmap.bitmap;
        int height = bitmap.getHeight() * bitmap.getWidth();
        int[] iArr2 = new int[height];
        int width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Bitmap bitmapAsAndroidBitmap = androidx.compose.ui.graphics.ColorKt.asAndroidBitmap(androidImageBitmap);
        int i6 = 1;
        int i7 = 0;
        if (bitmapAsAndroidBitmap.getConfig() != Bitmap.Config.HARDWARE) {
            bitmapCopy = bitmapAsAndroidBitmap;
            z = false;
        } else {
            bitmapCopy = bitmapAsAndroidBitmap.copy(Bitmap.Config.ARGB_8888, false);
            z = true;
        }
        bitmapCopy.getPixels(iArr2, 0, width, 0, 0, width, height2);
        if (z) {
            bitmapCopy.recycle();
        }
        QuantizerWu quantizerWu = new QuantizerWu();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i8 = 0; i8 < height; i8++) {
            int i9 = iArr2[i8];
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i9));
            linkedHashMap.put(Integer.valueOf(i9), Integer.valueOf(num == null ? 1 : num.intValue() + 1));
        }
        quantizerWu.weights = new int[35937];
        quantizerWu.momentsR = new int[35937];
        quantizerWu.momentsG = new int[35937];
        quantizerWu.momentsB = new int[35937];
        quantizerWu.moments = new double[35937];
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            String str3 = "weights";
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                int iIntValue2 = ((Number) entry.getValue()).intValue();
                int i10 = (iIntValue >> 16) & 255;
                int i11 = (iIntValue >> 8) & 255;
                int i12 = iIntValue & 255;
                int i13 = i7;
                int i14 = i6;
                Iterator it2 = it;
                int index = CollectionsKt__IterablesKt.getIndex((i10 >> 3) + 1, (i11 >> 3) + 1, (i12 >> 3) + 1);
                int[] iArr3 = (int[]) quantizerWu.weights;
                if (iArr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("weights");
                    throw null;
                }
                iArr3[index] = iArr3[index] + iIntValue2;
                int[] iArr4 = (int[]) quantizerWu.momentsR;
                if (iArr4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("momentsR");
                    throw null;
                }
                iArr4[index] = (i10 * iIntValue2) + iArr4[index];
                int[] iArr5 = (int[]) quantizerWu.momentsG;
                if (iArr5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("momentsG");
                    throw null;
                }
                iArr5[index] = (i11 * iIntValue2) + iArr5[index];
                int[] iArr6 = (int[]) quantizerWu.momentsB;
                if (iArr6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("momentsB");
                    throw null;
                }
                iArr6[index] = (i12 * iIntValue2) + iArr6[index];
                double[] dArr = (double[]) quantizerWu.moments;
                if (dArr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moments");
                    throw null;
                }
                dArr[index] = dArr[index] + (((i12 * i12) + (i11 * i11) + (i10 * i10)) * iIntValue2);
                i7 = i13;
                it = it2;
                i6 = i14;
            } else {
                int i15 = i6;
                int i16 = i7;
                int i17 = i15;
                while (true) {
                    int i18 = 33;
                    if (i17 < 33) {
                        int[] iArr7 = new int[33];
                        int[] iArr8 = new int[33];
                        int[] iArr9 = new int[33];
                        int[] iArr10 = new int[33];
                        double[] dArr2 = new double[33];
                        int i19 = i15;
                        while (i19 < i18) {
                            int i20 = i16;
                            int i21 = i20;
                            int i22 = i21;
                            int i23 = i22;
                            double[] dArr3 = dArr2;
                            int i24 = i15;
                            double d2 = 0.0d;
                            while (i24 < i18) {
                                int index2 = CollectionsKt__IterablesKt.getIndex(i17, i19, i24);
                                int[] iArr11 = (int[]) quantizerWu.weights;
                                if (iArr11 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("weights");
                                    throw null;
                                }
                                i20 += iArr11[index2];
                                int[] iArr12 = (int[]) quantizerWu.momentsR;
                                if (iArr12 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("momentsR");
                                    throw null;
                                }
                                i21 += iArr12[index2];
                                int[] iArr13 = (int[]) quantizerWu.momentsG;
                                if (iArr13 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("momentsG");
                                    throw null;
                                }
                                i22 += iArr13[index2];
                                int[] iArr14 = (int[]) quantizerWu.momentsB;
                                if (iArr14 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("momentsB");
                                    throw null;
                                }
                                i23 += iArr14[index2];
                                double[] dArr4 = (double[]) quantizerWu.moments;
                                if (dArr4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("moments");
                                    throw null;
                                }
                                d2 += dArr4[index2];
                                iArr7[i24] = iArr7[i24] + i20;
                                iArr8[i24] = iArr8[i24] + i21;
                                iArr9[i24] = iArr9[i24] + i22;
                                iArr10[i24] = iArr10[i24] + i23;
                                dArr3[i24] = dArr3[i24] + d2;
                                int index3 = CollectionsKt__IterablesKt.getIndex(i17 - 1, i19, i24);
                                int i25 = i17;
                                int[] iArr15 = (int[]) quantizerWu.weights;
                                if (iArr15 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("weights");
                                    throw null;
                                }
                                iArr15[index2] = iArr15[index3] + iArr7[i24];
                                int[] iArr16 = (int[]) quantizerWu.momentsR;
                                if (iArr16 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("momentsR");
                                    throw null;
                                }
                                iArr16[index2] = iArr16[index3] + iArr8[i24];
                                int[] iArr17 = (int[]) quantizerWu.momentsG;
                                if (iArr17 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("momentsG");
                                    throw null;
                                }
                                iArr17[index2] = iArr17[index3] + iArr9[i24];
                                int[] iArr18 = (int[]) quantizerWu.momentsB;
                                if (iArr18 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("momentsB");
                                    throw null;
                                }
                                iArr18[index2] = iArr18[index3] + iArr10[i24];
                                double[] dArr5 = (double[]) quantizerWu.moments;
                                if (dArr5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("moments");
                                    throw null;
                                }
                                dArr5[index2] = dArr5[index3] + dArr3[i24];
                                i24++;
                                i17 = i25;
                                i18 = 33;
                            }
                            i19++;
                            dArr2 = dArr3;
                            i18 = 33;
                        }
                        i17++;
                    } else {
                        quantizerWu.cubes = new QuantizerWu.Box[i];
                        int i26 = i16;
                        while (true) {
                            String str4 = "cubes";
                            if (i26 < i) {
                                QuantizerWu.Box[] boxArr = (QuantizerWu.Box[]) quantizerWu.cubes;
                                if (boxArr == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cubes");
                                    throw null;
                                }
                                boxArr[i26] = new QuantizerWu.Box();
                                i26++;
                            } else {
                                double[] dArr6 = new double[i];
                                QuantizerWu.Box[] boxArr2 = (QuantizerWu.Box[]) quantizerWu.cubes;
                                if (boxArr2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cubes");
                                    throw null;
                                }
                                QuantizerWu.Box box = boxArr2[i16];
                                box.getClass();
                                box.r1 = 32;
                                box.g1 = 32;
                                box.b1 = 32;
                                int i27 = i16;
                                int i28 = i15;
                                while (true) {
                                    if (i28 >= i) {
                                        str = str4;
                                        iArr = iArr2;
                                        str2 = str3;
                                        i2 = i;
                                        break;
                                    }
                                    QuantizerWu.Box[] boxArr3 = (QuantizerWu.Box[]) quantizerWu.cubes;
                                    if (boxArr3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(str4);
                                        throw null;
                                    }
                                    QuantizerWu.Box box2 = boxArr3[i27];
                                    QuantizerWu.Box box3 = boxArr3[i28];
                                    int[] iArr19 = (int[]) quantizerWu.momentsR;
                                    if (iArr19 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("momentsR");
                                        throw null;
                                    }
                                    int iVolume = CollectionsKt__IterablesKt.volume(box2, iArr19);
                                    int[] iArr20 = (int[]) quantizerWu.momentsG;
                                    if (iArr20 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("momentsG");
                                        throw null;
                                    }
                                    int iVolume2 = CollectionsKt__IterablesKt.volume(box2, iArr20);
                                    int[] iArr21 = (int[]) quantizerWu.momentsB;
                                    if (iArr21 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("momentsB");
                                        throw null;
                                    }
                                    int iVolume3 = CollectionsKt__IterablesKt.volume(box2, iArr21);
                                    int[] iArr22 = (int[]) quantizerWu.weights;
                                    if (iArr22 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(str3);
                                        throw null;
                                    }
                                    int iVolume4 = CollectionsKt__IterablesKt.volume(box2, iArr22);
                                    int i29 = box2.r0 + 1;
                                    int i30 = box2.r1;
                                    QuantizerWu.Direction direction = QuantizerWu.Direction.RED;
                                    QuantizerWu.MaximizeResult maximizeResultMaximize = quantizerWu.maximize(box2, direction, i29, i30, iVolume, iVolume2, iVolume3, iVolume4);
                                    double[] dArr7 = dArr6;
                                    int i31 = maximizeResultMaximize.cutLocation;
                                    str = str4;
                                    int i32 = box2.g0 + 1;
                                    int i33 = box2.g1;
                                    QuantizerWu.Direction direction2 = QuantizerWu.Direction.GREEN;
                                    QuantizerWu.MaximizeResult maximizeResultMaximize2 = quantizerWu.maximize(box2, direction2, i32, i33, iVolume, iVolume2, iVolume3, iVolume4);
                                    int i34 = i27;
                                    int i35 = i28;
                                    int i36 = box2.b0 + 1;
                                    int i37 = box2.b1;
                                    QuantizerWu.Direction direction3 = QuantizerWu.Direction.BLUE;
                                    QuantizerWu.MaximizeResult maximizeResultMaximize3 = quantizerWu.maximize(box2, direction3, i36, i37, iVolume, iVolume2, iVolume3, iVolume4);
                                    str2 = str3;
                                    iArr = iArr2;
                                    double d3 = maximizeResultMaximize.maximum;
                                    double d4 = maximizeResultMaximize2.maximum;
                                    double d5 = maximizeResultMaximize3.maximum;
                                    if (d3 < d4 || d3 < d5) {
                                        if (d4 >= d3 && d4 >= d5) {
                                            direction3 = direction2;
                                        }
                                    } else if (i31 < 0) {
                                        dArr7[i34] = 0.0d;
                                        i5 = i35 - 1;
                                        d = dArr7[i16];
                                        if (1 > i5) {
                                            double d6 = d;
                                            int i38 = 1;
                                            int i39 = i16;
                                            while (true) {
                                                double d7 = dArr7[i38];
                                                if (d7 > d6) {
                                                    i39 = i38;
                                                    d6 = d7;
                                                }
                                                if (i38 == i5) {
                                                    break;
                                                }
                                                i38++;
                                            }
                                            i27 = i39;
                                            d = d6;
                                        } else {
                                            i27 = i16;
                                        }
                                        if (d > 0.0d) {
                                            i2 = i5 + 1;
                                            break;
                                        }
                                        i28 = i5 + 1;
                                        iArr2 = iArr;
                                        str3 = str2;
                                        dArr6 = dArr7;
                                        str4 = str;
                                        i15 = 1;
                                    } else {
                                        direction3 = direction;
                                    }
                                    box3.getClass();
                                    box3.r1 = box2.r1;
                                    box3.g1 = box2.g1;
                                    box3.b1 = box2.b1;
                                    int iOrdinal = direction3.ordinal();
                                    if (iOrdinal == 0) {
                                        box2.r1 = i31;
                                        box3.r0 = i31;
                                        i3 = box2.g0;
                                        box3.g0 = i3;
                                        i4 = box2.b0;
                                        box3.b0 = i4;
                                    } else if (iOrdinal == i15) {
                                        i3 = maximizeResultMaximize2.cutLocation;
                                        box2.g1 = i3;
                                        i31 = box2.r0;
                                        box3.r0 = i31;
                                        box3.g0 = i3;
                                        i4 = box2.b0;
                                        box3.b0 = i4;
                                    } else {
                                        if (iOrdinal != 2) {
                                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                                            return null;
                                        }
                                        int i40 = maximizeResultMaximize3.cutLocation;
                                        box2.b1 = i40;
                                        int i41 = box2.r0;
                                        box3.r0 = i41;
                                        i3 = box2.g0;
                                        box3.g0 = i3;
                                        box3.b0 = i40;
                                        i4 = i40;
                                        i31 = i41;
                                    }
                                    box2.vol = (box2.b1 - box2.b0) * (box2.g1 - box2.g0) * (box2.r1 - box2.r0);
                                    box3.vol = (box3.b1 - i4) * (box3.g1 - i3) * (box3.r1 - i31);
                                    QuantizerWu.Box[] boxArr4 = (QuantizerWu.Box[]) quantizerWu.cubes;
                                    if (boxArr4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(str);
                                        throw null;
                                    }
                                    QuantizerWu.Box box4 = boxArr4[i34];
                                    box4.getClass();
                                    if (box4.vol > 1) {
                                        QuantizerWu.Box[] boxArr5 = (QuantizerWu.Box[]) quantizerWu.cubes;
                                        if (boxArr5 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException(str);
                                            throw null;
                                        }
                                        dVariance = quantizerWu.variance(boxArr5[i34]);
                                    } else {
                                        dVariance = 0.0d;
                                    }
                                    dArr7[i34] = dVariance;
                                    QuantizerWu.Box[] boxArr6 = (QuantizerWu.Box[]) quantizerWu.cubes;
                                    if (boxArr6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(str);
                                        throw null;
                                    }
                                    QuantizerWu.Box box5 = boxArr6[i35];
                                    box5.getClass();
                                    if (box5.vol > 1) {
                                        QuantizerWu.Box[] boxArr7 = (QuantizerWu.Box[]) quantizerWu.cubes;
                                        if (boxArr7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException(str);
                                            throw null;
                                        }
                                        dVariance2 = quantizerWu.variance(boxArr7[i35]);
                                    } else {
                                        dVariance2 = 0.0d;
                                    }
                                    dArr7[i35] = dVariance2;
                                    i5 = i35;
                                    d = dArr7[i16];
                                    if (1 > i5) {
                                    }
                                    if (d > 0.0d) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: rememberThemeColor-sW7UJKQ, reason: not valid java name */
    public static final long m974rememberThemeColorsW7UJKQ(ImageBitmap imageBitmap, long j, boolean z, int i, Composer composer, int i2, int i3) {
        imageBitmap.getClass();
        if ((i3 & 2) != 0) {
            j = ((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
        }
        long j2 = j;
        boolean z2 = true;
        boolean z3 = (i3 & 4) != 0 ? true : z;
        if ((i3 & 8) != 0) {
            i = 128;
        }
        int i4 = i;
        GapComposer gapComposer = (GapComposer) composer;
        Object objRememberedValue = gapComposer.rememberedValue();
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (objRememberedValue == neverEqualPolicy) {
            objRememberedValue = Stack.mutableStateOf$default(new Color(j2));
            gapComposer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        Object[] objArr = {imageBitmap, new Color(j2), Boolean.valueOf(z3), Integer.valueOf(i4)};
        boolean z4 = ((((i2 & 14) ^ 6) > 4 && gapComposer.changedInstance(imageBitmap)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && gapComposer.changed(j2)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && gapComposer.changed(z3)) || (i2 & 384) == 256);
        if ((((i2 & 7168) ^ 3072) <= 2048 || !gapComposer.changed(i4)) && (i2 & 3072) != 2048) {
            z2 = false;
        }
        boolean z5 = z2 | z4;
        Object objRememberedValue2 = gapComposer.rememberedValue();
        if (z5 || objRememberedValue2 == neverEqualPolicy) {
            ImageBitmapKt$rememberThemeColor$1$1 imageBitmapKt$rememberThemeColor$1$1 = new ImageBitmapKt$rememberThemeColor$1$1(imageBitmap, j2, z3, i4, mutableState, null);
            gapComposer.updateRememberedValue(imageBitmapKt$rememberThemeColor$1$1);
            objRememberedValue2 = imageBitmapKt$rememberThemeColor$1$1;
        }
        Stack.LaunchedEffect(objArr, (Function2) objRememberedValue2, gapComposer);
        return ((Color) mutableState.getValue()).value;
    }

    /* renamed from: rememberThemeColors-8V94_ZQ, reason: not valid java name */
    public static final List<Color> m975rememberThemeColors8V94_ZQ(ImageBitmap imageBitmap, long j, int i, boolean z, int i2, Composer composer, int i3, int i4) {
        MutableState mutableState;
        imageBitmap.getClass();
        long j2 = (i4 & 2) != 0 ? ((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary : j;
        int i5 = (i4 & 4) != 0 ? 128 : i;
        boolean z2 = true;
        boolean z3 = (i4 & 8) != 0 ? true : z;
        int i6 = (i4 & 16) != 0 ? 4 : i2;
        GapComposer gapComposer = (GapComposer) composer;
        Object objRememberedValue = gapComposer.rememberedValue();
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (objRememberedValue == neverEqualPolicy) {
            objRememberedValue = Stack.mutableStateOf$default(CollectionsKt__IterablesKt.listOf(new Color(j2)));
            gapComposer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState2 = (MutableState) objRememberedValue;
        Object[] objArr = {imageBitmap, new Color(j2), Boolean.valueOf(z3), Integer.valueOf(i5)};
        boolean z4 = ((((i3 & 14) ^ 6) > 4 && gapComposer.changedInstance(imageBitmap)) || (i3 & 6) == 4) | ((((i3 & 896) ^ 384) > 256 && gapComposer.changed(i5)) || (i3 & 384) == 256) | ((((i3 & 112) ^ 48) > 32 && gapComposer.changed(j2)) || (i3 & 48) == 32) | ((((i3 & 7168) ^ 3072) > 2048 && gapComposer.changed(z3)) || (i3 & 3072) == 2048);
        if ((((57344 & i3) ^ 24576) <= 16384 || !gapComposer.changed(i6)) && (i3 & 24576) != 16384) {
            z2 = false;
        }
        boolean z5 = z4 | z2;
        Object objRememberedValue2 = gapComposer.rememberedValue();
        if (z5 || objRememberedValue2 == neverEqualPolicy) {
            int i7 = i6;
            mutableState = mutableState2;
            ImageBitmapKt$rememberThemeColors$1$1 imageBitmapKt$rememberThemeColors$1$1 = new ImageBitmapKt$rememberThemeColors$1$1(imageBitmap, i5, j2, z3, i7, mutableState, null);
            gapComposer.updateRememberedValue(imageBitmapKt$rememberThemeColors$1$1);
            objRememberedValue2 = imageBitmapKt$rememberThemeColors$1$1;
        } else {
            mutableState = mutableState2;
        }
        Stack.LaunchedEffect(objArr, (Function2) objRememberedValue2, gapComposer);
        return (List) mutableState.getValue();
    }

    /* renamed from: themeColor-RPmYEkk, reason: not valid java name */
    public static final long m976themeColorRPmYEkk(ImageBitmap imageBitmap, long j, boolean z, int i) {
        imageBitmap.getClass();
        return ((Color) CollectionsKt.first(m979themeColorsXOJAsU$default(imageBitmap, i, j, z, 0, 8, null))).value;
    }

    /* renamed from: themeColor-RPmYEkk$default, reason: not valid java name */
    public static /* synthetic */ long m977themeColorRPmYEkk$default(ImageBitmap imageBitmap, long j, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            i = 128;
        }
        return m976themeColorRPmYEkk(imageBitmap, j, z, i);
    }

    public static final Color themeColorOrNull(ImageBitmap imageBitmap, boolean z, int i) {
        imageBitmap.getClass();
        if (((Integer) CollectionsKt.firstOrNull((List) EntryPoints.score(quantize(QuantizerCelebi.INSTANCE, imageBitmap, i), 1, null, z))) != null) {
            return new Color(r1.intValue() << 32);
        }
        return null;
    }

    public static /* synthetic */ Color themeColorOrNull$default(ImageBitmap imageBitmap, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            i = 128;
        }
        return themeColorOrNull(imageBitmap, z, i);
    }

    /* renamed from: themeColors-XO-JAsU, reason: not valid java name */
    public static final List<Color> m978themeColorsXOJAsU(ImageBitmap imageBitmap, int i, long j, boolean z, int i2) {
        imageBitmap.getClass();
        ArrayList arrayListScore = EntryPoints.score(quantize(QuantizerCelebi.INSTANCE, imageBitmap, i), i2, Integer.valueOf(androidx.compose.ui.graphics.ColorKt.m498toArgb8_81llA(j)), z);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListScore, 10));
        int size = arrayListScore.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListScore.get(i3);
            i3++;
            arrayList.add(new Color(((Number) obj).intValue() << 32));
        }
        return arrayList;
    }

    /* renamed from: themeColors-XO-JAsU$default, reason: not valid java name */
    public static List m979themeColorsXOJAsU$default(ImageBitmap imageBitmap, int i, long j, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 128;
        }
        if ((i3 & 2) != 0) {
            j = -53332962556510208L;
        }
        if ((i3 & 4) != 0) {
            z = true;
        }
        if ((i3 & 8) != 0) {
            i2 = 4;
        }
        return m978themeColorsXOJAsU(imageBitmap, i, j, z, i2);
    }
}
