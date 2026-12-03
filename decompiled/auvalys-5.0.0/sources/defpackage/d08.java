package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d08 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;

    public d08(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final String a() {
        String strA;
        boolean z = this.a;
        boolean z2 = this.b;
        boolean z3 = z || z2;
        String str = z3 ? "outColor" : "gl_FragColor";
        String str2 = z3 ? "texture" : "texture2D";
        boolean z4 = this.c;
        String str3 = z4 ? "uniform float uCornerRadiusRatio;\nuniform float uAspectRatio;\nuniform float uBorderWidth;\nuniform vec4 uBorderColor;" : "";
        if (z4) {
            strA = tp8.A("\n            vec2 abs_pos = abs(vPosition);\n            float cornerDist = 0.0;\n            if (uCornerRadiusRatio > 0.0) {\n                // Calculate corner radius in NDC space\n                vec2 rxry = vec2(uCornerRadiusRatio);\n                if (uAspectRatio > 1.0) {\n                    rxry.x /= uAspectRatio;\n                } else {\n                    rxry.y *= uAspectRatio;\n                }\n\n                // Calculate distance to the corner\n                vec2 dist = max(abs_pos - (1.0 - rxry), 0.0);\n                cornerDist = length(dist / rxry);\n\n                // 1. Clip the outer edge\n                if (cornerDist > 1.0) {\n                    discard;\n                    return;\n                }\n           }\n           // 2. Draw the border\n           if (uBorderWidth > 0.0) {\n                // Straight edges border check\n                vec2 bt = vec2(uBorderWidth);\n                if (uAspectRatio > 1.0) {\n                     bt.x /= uAspectRatio;\n                } else {\n                     bt.y *= uAspectRatio;\n                }\n                bool isStraightBorder = (abs_pos.x > (1.0 - bt.x)) || (abs_pos.y > (1.0 - bt.y));\n                // Curved corner border check\n                bool isCurvedBorder = false;\n                if (uCornerRadiusRatio > 0.0) {\n                     float borderThreshold = max(1.0 - (uBorderWidth / uCornerRadiusRatio), 0.0);\n                     isCurvedBorder = cornerDist > borderThreshold;\n                }\n                if (isStraightBorder || isCurvedBorder) {\n                     " + str + " = uBorderColor;\n                     return;\n                }\n           }\n        ");
        } else {
            strA = "";
        }
        if (z2) {
            return rp8.D0(tp8.A(" \n                #version 300 es\n                #extension GL_EXT_YUV_target : require\n                precision mediump float;\n                uniform __samplerExternal2DY2YEXT sTexture;\n                uniform float uAlphaScale;\n                " + str3 + "\n                in vec2 vTextureCoord;\n                in vec2 vPosition;\n                out vec4 outColor;\n\n                vec3 yuvToRgb(vec3 yuv) {\n                  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n                  const mat3 yuvToRgbColorMat = mat3(\n                    1.1689f, 1.1689f, 1.1689f,\n                    0.0000f, -0.1881f, 2.1502f,\n                    1.6853f, -0.6530f, 0.0000f\n                  );\n                  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n                }\n\n                void main() {\n                  " + strA + "\n                  vec3 srcYuv = texture(sTexture, vTextureCoord).xyz;\n                  vec3 srcRgb = yuvToRgb(srcYuv);\n                  outColor = vec4(srcRgb, uAlphaScale);\n                }\n            ")).toString();
        }
        String str4 = z3 ? "#version 300 es" : "";
        String str5 = z3 ? "#extension GL_OES_EGL_image_external_essl3 : require" : "#extension GL_OES_EGL_image_external : require";
        String str6 = z3 ? "in" : "varying";
        String str7 = z3 ? "out vec4 outColor;" : "";
        StringBuilder sbO = um2.o("\n            ", str4, "\n            ", str5, "\n            precision mediump float;\n            uniform samplerExternalOES sTexture;\n            uniform float uAlphaScale;\n            ");
        um2.v(sbO, str3, "\n            ", str6, " vec2 vTextureCoord;\n            ");
        um2.v(sbO, str6, " vec2 vPosition;\n            ", str7, "\n            void main() {\n                ");
        um2.v(sbO, strA, "\n                vec4 src = ", str2, "(sTexture, vTextureCoord);\n                ");
        sbO.append(str);
        sbO.append(" = vec4(src.rgb, src.a * uAlphaScale);\n            }\n        ");
        return rp8.D0(tp8.A(sbO.toString())).toString();
    }
}
