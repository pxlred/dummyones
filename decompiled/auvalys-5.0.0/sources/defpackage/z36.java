package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z36 extends aa0 {
    public final c43 h;
    public final jn7 i;
    public final fm3 j;
    public final int[] k;
    public final SparseArray l;
    public final SparseIntArray m;

    public z36(Context context, boolean z, fm3 fm3Var) throws vq9 {
        super(z, 1);
        int[] iArr = null;
        int i = 15;
        if (z) {
            int[] iArr2 = new int[fm3Var.size()];
            for (int i2 = 0; i2 < fm3Var.size(); i2++) {
                yr9 yr9Var = (yr9) fm3Var.get(i2);
                if (yr9Var == null) {
                    throw new IllegalArgumentException(yr9Var + " is not supported on HDR content.");
                }
                w02.L(Build.VERSION.SDK_INT >= 34);
                iArr2[i2] = 1;
                i -= 2;
                if (i < 0) {
                    qi0.n("Too many HDR overlays in the same OverlayShaderProgram instance.");
                    throw null;
                }
            }
            this.k = iArr2;
            iArr = iArr2;
        } else {
            this.k = null;
            w02.z("OverlayShaderProgram does not support more than 15 SDR overlays in the same instance.", fm3Var.size() <= 15);
        }
        this.j = fm3Var;
        this.i = new jn7();
        this.l = new SparseArray();
        this.m = new SparseIntArray();
        try {
            c43 c43Var = new c43(l(fm3Var.size()), k(context, fm3Var.size(), iArr));
            this.h = c43Var;
            c43Var.d(k75.U());
        } catch (IOException | k43 e) {
            throw new vq9(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String k(Context context, int i, int[] iArr) {
        String str;
        StringBuilder sb = new StringBuilder("#version 100\nprecision mediump float;\nuniform sampler2D uVideoTexSampler0;\nvarying vec2 vVideoTexSamplingCoord0;\n\n");
        sb.append(ao9.I(R.raw.insert_overlay_fragment_shader_methods, context));
        if (iArr != null) {
            sb.append(ao9.I(R.raw.insert_ultra_hdr, context));
        }
        for (int i2 = 1; i2 <= i; i2++) {
            Locale locale = Locale.US;
            sb.append("uniform sampler2D uOverlayTexSampler" + i2 + ";\n");
            sb.append("uniform float uOverlayAlphaScale" + i2 + ";\n");
            sb.append("varying vec2 vOverlayTexSamplingCoord" + i2 + ";\n");
            sb.append("\n");
            if (iArr != null) {
                int i3 = iArr[i2 - 1];
                if (i3 == 1) {
                    sb.append("// Uniforms for applying the gainmap to the base.\n");
                    sb.append("uniform sampler2D uGainmapTexSampler" + i2 + ";\n");
                    sb.append("uniform int uGainmapIsAlpha" + i2 + ";\n");
                    sb.append("uniform int uNoGamma" + i2 + ";\n");
                    sb.append("uniform int uSingleChannel" + i2 + ";\n");
                    sb.append("uniform vec4 uLogRatioMin" + i2 + ";\n");
                    sb.append("uniform vec4 uLogRatioMax" + i2 + ";\n");
                    sb.append("uniform vec4 uEpsilonSdr" + i2 + ";\n");
                    sb.append("uniform vec4 uEpsilonHdr" + i2 + ";\n");
                    sb.append("uniform vec4 uGainmapGamma" + i2 + ";\n");
                    sb.append("uniform float uDisplayRatioHdr" + i2 + ";\n");
                    sb.append("uniform float uDisplayRatioSdr" + i2 + ";\n");
                    sb.append("\n");
                } else if (i3 == 2) {
                    sb.append("uniform mat4 uLuminanceMatrix" + i2 + ";\n");
                }
            }
        }
        sb.append("void main() {\n vec4 videoColor = vec4(texture2D(uVideoTexSampler0, vVideoTexSamplingCoord0));\n vec4 fragColor = videoColor;\n");
        for (int i4 = 1; i4 <= i; i4++) {
            sb.append("        vec4 electricalOverlayColor% = getClampToBorderOverlayColor(\n      uOverlayTexSampler%, vOverlayTexSamplingCoord%, uOverlayAlphaScale%);\n".replace("%", Integer.toString(i4)));
            if (iArr == null) {
                str = "electricalOverlayColor";
            } else {
                int i5 = iArr[i4 - 1];
                if (i5 == 1) {
                    sb.append("        vec4 gainmap% = texture2D(uGainmapTexSampler%, vOverlayTexSamplingCoord%);\n  vec3 opticalBt709Color% = applyGainmap(\n      srgbEotf(electricalOverlayColor%), gainmap%, uGainmapIsAlpha%, uNoGamma%,\n      uSingleChannel%, uLogRatioMin%, uLogRatioMax%, uEpsilonSdr%, uEpsilonHdr%,\n      uGainmapGamma%, uDisplayRatioHdr%, uDisplayRatioSdr%);\n  vec4 opticalBt2020OverlayColor% =\n      vec4(scaleHdrLuminance(bt709ToBt2020(opticalBt709Color%)),           electricalOverlayColor%.a);".replace("%", Integer.toString(i4)));
                    str = "opticalBt2020OverlayColor";
                } else if (i5 == 2) {
                    sb.append("vec4 opticalOverlayColor% = uLuminanceMatrix% * srgbEotf(electricalOverlayColor%);\n".replace("%", Integer.toString(i4)));
                    str = "opticalOverlayColor";
                }
            }
            Locale locale2 = Locale.US;
            sb.append("  fragColor = getMixColor(fragColor, " + str + i4 + ");\n");
        }
        sb.append("  gl_FragColor = fragColor;\n}\n");
        return sb.toString();
    }

    public static String l(int i) {
        StringBuilder sb = new StringBuilder("#version 100\nattribute vec4 aFramePosition;\nvarying vec2 vVideoTexSamplingCoord0;\n");
        for (int i2 = 1; i2 <= i; i2++) {
            String str = ao9.a;
            Locale locale = Locale.US;
            sb.append("uniform mat4 uTransformationMatrix" + i2 + ";\n");
            sb.append("uniform mat4 uVertexTransformationMatrix" + i2 + ";\n");
            sb.append("varying vec2 vOverlayTexSamplingCoord" + i2 + ";\n");
        }
        sb.append("vec2 getTexSamplingCoord(vec2 ndcPosition){\n  return vec2(ndcPosition.x * 0.5 + 0.5, ndcPosition.y * 0.5 + 0.5);\n}\nvoid main() {\n  gl_Position = aFramePosition;\n  vVideoTexSamplingCoord0 = getTexSamplingCoord(aFramePosition.xy);\n");
        for (int i3 = 1; i3 <= i; i3++) {
            sb.append("      vec4 aOverlayPosition% =\n  uVertexTransformationMatrix% * uTransformationMatrix% * aFramePosition;\nvOverlayTexSamplingCoord% = getTexSamplingCoord(aOverlayPosition%.xy);".replace("%", Integer.toString(i3)));
        }
        sb.append("}\n");
        return sb.toString();
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void a() throws vq9 {
        int i;
        fm3 fm3Var = this.j;
        super.a();
        try {
            this.h.c();
            for (int i2 = 0; i2 < fm3Var.size(); i2++) {
                yr9 yr9Var = (yr9) fm3Var.get(i2);
                yr9Var.d = null;
                int i3 = yr9Var.b;
                if (i3 != -1) {
                    try {
                        k75.F(i3);
                    } catch (k43 e) {
                        throw new vq9(e);
                    }
                }
                yr9Var.b = -1;
                Bitmap bitmap = yr9Var.e;
                if (bitmap != null) {
                    bitmap.recycle();
                    yr9Var.e = null;
                }
                int[] iArr = this.k;
                if (iArr != null && iArr[i2] == 1 && (i = this.m.get(i2, -1)) != -1) {
                    k75.F(i);
                }
            }
        } catch (k43 e2) {
            throw new vq9(e2);
        }
    }

    @Override // defpackage.aa0
    public final d68 f(int i, int i2) {
        d68 d68Var = new d68(i, i2);
        this.i.k = d68Var;
        xt2 xt2VarListIterator = this.j.listIterator(0);
        while (xt2VarListIterator.hasNext()) {
            yr9 yr9Var = (yr9) xt2VarListIterator.next();
            yr9Var.getClass();
            int i3 = d68Var.a;
            int i4 = d68Var.b;
            yr9Var.g = i3;
            yr9Var.h = i4;
        }
        return d68Var;
    }

    @Override // defpackage.aa0
    public final void i(int i, long j) throws vq9 {
        SparseIntArray sparseIntArray = this.m;
        SparseArray sparseArray = this.l;
        fm3 fm3Var = this.j;
        c43 c43Var = this.h;
        try {
            c43Var.i();
            for (int i2 = 1; i2 <= fm3Var.size(); i2++) {
                int i3 = i2 - 1;
                yr9 yr9Var = (yr9) fm3Var.get(i3);
                int[] iArr = this.k;
                if (iArr != null) {
                    int i4 = iArr[i3];
                    if (i4 == 1) {
                        w02.A(Objects.nonNull(yr9Var));
                        Bitmap bitmapA = yr9Var.a(j);
                        w02.A(bitmapA.hasGainmap());
                        Gainmap gainmap = bitmapA.getGainmap();
                        gainmap.getClass();
                        Gainmap gainmapG = zi.g(gainmap);
                        Gainmap gainmapF = x83.f(sparseArray.get(i2));
                        if (gainmapF == null || !e32.j(gainmapF, gainmapG)) {
                            sparseArray.put(i2, gainmapG);
                            if (sparseIntArray.get(i2, -1) == -1) {
                                Bitmap gainmapContents = gainmapG.getGainmapContents();
                                int iN = k75.N();
                                k75.r0(iN, gainmapContents);
                                sparseIntArray.put(i2, iN);
                            } else {
                                k75.r0(sparseIntArray.get(i2), gainmapG.getGainmapContents());
                            }
                            c43Var.h(sparseIntArray.get(i2), fm3Var.size() + i2, "uGainmapTexSampler" + i2);
                            e32.I(c43Var, x83.f(sparseArray.get(i2)), i2);
                        }
                    } else if (i4 == 2) {
                        float[] fArrW = k75.w();
                        yr9Var.getClass();
                        Matrix.scaleM(fArrW, 0, 1.0f, 1.0f, 1.0f);
                        String str = ao9.a;
                        Locale locale = Locale.US;
                        c43Var.f("uLuminanceMatrix" + i2, fArrW);
                    }
                }
                String str2 = ao9.a;
                Locale locale2 = Locale.US;
                String str3 = "uOverlayTexSampler" + i2;
                Bitmap bitmapA2 = yr9Var.a(j);
                int generationId = bitmapA2.getGenerationId();
                if (bitmapA2 != yr9Var.d || generationId != yr9Var.c) {
                    yr9Var.d = bitmapA2;
                    yr9Var.c = generationId;
                    try {
                        int iN2 = yr9Var.b;
                        if (iN2 == -1) {
                            iN2 = k75.N();
                            yr9Var.b = iN2;
                        }
                        k75.r0(iN2, bitmapA2);
                    } catch (k43 e) {
                        throw new vq9(e);
                    }
                }
                c43Var.h(yr9Var.b, i2, str3);
                c43Var.f("uVertexTransformationMatrix" + i2, yr9Var.a);
                jm8 jm8Var = new jm8((byte) 12);
                Bitmap bitmap = yr9Var.d;
                bitmap.getClass();
                int width = bitmap.getWidth();
                Bitmap bitmap2 = yr9Var.d;
                bitmap2.getClass();
                c43Var.f("uTransformationMatrix" + i2, this.i.f(new d68(width, bitmap2.getHeight()), jm8Var));
                c43Var.e("uOverlayAlphaScale" + i2, 1.0f);
            }
            c43Var.h(i, 0, "uVideoTexSampler0");
            c43Var.b();
            GLES20.glDrawArrays(5, 0, 4);
            k75.r();
        } catch (k43 e2) {
            throw new vq9(e2, j);
        }
    }
}
