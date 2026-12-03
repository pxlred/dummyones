package defpackage;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.Buffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t23 {
    public final int a;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public final boolean i;

    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t23(String str, String str2, boolean z) throws Throwable {
        int iK;
        int iK2;
        int iGlCreateProgram;
        this.i = z;
        try {
            iK = v23.k(35633, str);
            try {
                iK2 = v23.k(35632, str2);
                try {
                    iGlCreateProgram = GLES20.glCreateProgram();
                    try {
                        v23.b("glCreateProgram");
                        GLES20.glAttachShader(iGlCreateProgram, iK);
                        v23.b("glAttachShader");
                        GLES20.glAttachShader(iGlCreateProgram, iK2);
                        v23.b("glAttachShader");
                        GLES20.glLinkProgram(iGlCreateProgram);
                        int[] iArr = new int[1];
                        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                        if (iArr[0] == 1) {
                            this.a = iGlCreateProgram;
                            a();
                        } else {
                            throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        }
                    } catch (IllegalArgumentException e) {
                        e = e;
                        if (iK != -1) {
                            GLES20.glDeleteShader(iK);
                        }
                        if (iK2 != -1) {
                            GLES20.glDeleteShader(iK2);
                        }
                        if (iGlCreateProgram != -1) {
                            GLES20.glDeleteProgram(iGlCreateProgram);
                        }
                        throw e;
                    } catch (IllegalStateException e2) {
                        e = e2;
                        if (iK != -1) {
                        }
                        if (iK2 != -1) {
                        }
                        if (iGlCreateProgram != -1) {
                        }
                        throw e;
                    }
                } catch (IllegalArgumentException | IllegalStateException e3) {
                    e = e3;
                    iGlCreateProgram = -1;
                }
            } catch (IllegalArgumentException | IllegalStateException e4) {
                e = e4;
                iK2 = -1;
                iGlCreateProgram = iK2;
                if (iK != -1) {
                }
                if (iK2 != -1) {
                }
                if (iGlCreateProgram != -1) {
                }
                throw e;
            }
        } catch (IllegalArgumentException | IllegalStateException e5) {
            e = e5;
            iK = -1;
            iK2 = -1;
        }
    }

    public final void a() {
        int i = this.a;
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, "aPosition");
        this.h = iGlGetAttribLocation;
        v23.e(iGlGetAttribLocation, "aPosition");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i, "uTransMatrix");
        this.b = iGlGetUniformLocation;
        v23.e(iGlGetUniformLocation, "uTransMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i, "uAlphaScale");
        this.c = iGlGetUniformLocation2;
        v23.e(iGlGetUniformLocation2, "uAlphaScale");
        if (this.i) {
            int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(i, "uCornerRadiusRatio");
            this.d = iGlGetUniformLocation3;
            v23.e(iGlGetUniformLocation3, "uCornerRadiusRatio");
            int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(i, "uAspectRatio");
            this.e = iGlGetUniformLocation4;
            v23.e(iGlGetUniformLocation4, "uAspectRatio");
            int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(i, "uBorderWidth");
            this.f = iGlGetUniformLocation5;
            v23.e(iGlGetUniformLocation5, "uBorderWidth");
            int iGlGetUniformLocation6 = GLES20.glGetUniformLocation(i, "uBorderColor");
            this.g = iGlGetUniformLocation6;
            v23.e(iGlGetUniformLocation6, "uBorderColor");
        }
    }

    public void b() {
        GLES20.glUseProgram(this.a);
        v23.b("glUseProgram");
        GLES20.glEnableVertexAttribArray(this.h);
        v23.b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.h, 2, 5126, false, 0, (Buffer) v23.c);
        v23.b("glVertexAttribPointer");
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        GLES20.glUniformMatrix4fv(this.b, 1, false, fArr, 0);
        v23.b("glUniformMatrix4fv");
        GLES20.glUniform1f(this.c, 1.0f);
        v23.b("glUniform1f");
        boolean z = this.i;
        if (z) {
            if (z) {
                GLES20.glUniform1f(this.d, 0.0f);
                v23.b("glUniform1f");
                GLES20.glUniform1f(this.e, 1.0f);
                v23.b("glUniform1f");
            }
            float[] fArr2 = {1.0f, 1.0f, 1.0f, 1.0f};
            if (z) {
                GLES20.glUniform1f(this.f, 0.0f);
                v23.b("glUniform1f");
                GLES20.glUniform4fv(this.g, 1, fArr2, 0);
                v23.b("glUniform4fv");
            }
        }
    }
}
