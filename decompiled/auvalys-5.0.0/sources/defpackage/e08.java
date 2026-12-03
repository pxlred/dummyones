package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class e08 {
    public static final String a = a(false);
    public static final String b = a(true);
    public static final String c = "uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}";
    public static final String d = "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}";

    public static String a(boolean z) {
        String str = z ? "#version 300 es" : "";
        String str2 = z ? "in" : "attribute";
        String str3 = z ? "out" : "varying";
        StringBuilder sbO = um2.o("\n            ", str, "\n            ", str2, " vec4 aPosition;\n            ");
        um2.v(sbO, str2, " vec4 aTextureCoord;\n            uniform mat4 uTexMatrix;\n            uniform mat4 uTransMatrix;\n            ", str3, " vec2 vTextureCoord;\n            ");
        sbO.append(str3);
        sbO.append(" vec2 vPosition;\n            void main() {\n              gl_Position = uTransMatrix * aPosition;\n              vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n              vPosition = aPosition.xy;\n            }\n        ");
        return rp8.D0(tp8.A(sbO.toString())).toString();
    }
}
