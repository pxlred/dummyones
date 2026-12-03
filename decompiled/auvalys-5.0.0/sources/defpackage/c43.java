package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import android.os.Build;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c43 {
    public final int a;
    public final a43[] b;
    public final b43[] c;
    public final HashMap d;
    public final HashMap e;
    public boolean f;

    public c43(String str, String str2) throws k43 {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.a = iGlCreateProgram;
        k75.r();
        a(iGlCreateProgram, 35633, str);
        a(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        k75.s("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(iGlCreateProgram);
        this.d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.b = new a43[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            int i2 = this.a;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i2, 35722, iArr3, 0);
            int i3 = iArr3[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i2, i, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    break;
                }
                if (bArr[i4] == 0) {
                    i3 = i4;
                    break;
                }
                i4++;
            }
            String str3 = new String(bArr, 0, i3);
            a43 a43Var = new a43(str3, GLES20.glGetAttribLocation(i2, str3));
            this.b[i] = a43Var;
            this.d.put(str3, a43Var);
        }
        this.e = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.c = new b43[iArr4[0]];
        for (int i5 = 0; i5 < iArr4[0]; i5++) {
            int i6 = this.a;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i6, 35719, iArr5, 0);
            int[] iArr6 = new int[1];
            int i7 = iArr5[0];
            byte[] bArr2 = new byte[i7];
            GLES20.glGetActiveUniform(i6, i5, i7, new int[1], 0, new int[1], 0, iArr6, 0, bArr2, 0);
            int i8 = 0;
            while (true) {
                if (i8 >= i7) {
                    break;
                }
                if (bArr2[i8] == 0) {
                    i7 = i8;
                    break;
                }
                i8++;
            }
            String str4 = new String(bArr2, 0, i7);
            b43 b43Var = new b43(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            this.c[i5] = b43Var;
            this.e.put(str4, b43Var);
        }
        k75.r();
    }

    public static void a(int i, int i2, String str) throws k43 {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        k75.s(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        k75.r();
    }

    public final void b() {
        for (a43 a43Var : this.b) {
            FloatBuffer floatBuffer = a43Var.b;
            w02.F("call setBuffer before bind", floatBuffer);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(a43Var.a, (int) a43Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(a43Var.a);
            k75.r();
        }
        for (b43 b43Var : this.c) {
            boolean z = this.f;
            int[] iArr = b43Var.d;
            float[] fArr = b43Var.c;
            int i = b43Var.a;
            int i2 = b43Var.b;
            if (i2 == 5124) {
                GLES20.glUniform1iv(i, 1, iArr, 0);
                k75.r();
            } else if (i2 == 5126) {
                GLES20.glUniform1fv(i, 1, fArr, 0);
                k75.r();
            } else if (i2 == 35678 || i2 == 35815 || i2 == 36198) {
                if (b43Var.e == 0) {
                    qi0.p("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture(b43Var.f + 33984);
                k75.r();
                k75.p(i2 == 35678 ? 3553 : 36197, b43Var.e, (i2 == 35678 || !z) ? 9729 : 9728);
                if (i2 == 35678) {
                    if (b43Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        k75.r();
                    }
                    GLES20.glTexParameteri(3553, 10241, b43Var.g);
                    k75.r();
                }
                GLES20.glUniform1i(i, b43Var.f);
                k75.r();
            } else {
                switch (i2) {
                    case 35664:
                        GLES20.glUniform2fv(i, 1, fArr, 0);
                        k75.r();
                        break;
                    case 35665:
                        GLES20.glUniform3fv(i, 1, fArr, 0);
                        k75.r();
                        break;
                    case 35666:
                        GLES20.glUniform4fv(i, 1, fArr, 0);
                        k75.r();
                        break;
                    case 35667:
                        GLES20.glUniform2iv(i, 1, iArr, 0);
                        k75.r();
                        break;
                    case 35668:
                        GLES20.glUniform3iv(i, 1, iArr, 0);
                        k75.r();
                        break;
                    case 35669:
                        GLES20.glUniform4iv(i, 1, iArr, 0);
                        k75.r();
                        break;
                    default:
                        switch (i2) {
                            case 35675:
                                GLES20.glUniformMatrix3fv(i, 1, false, fArr, 0);
                                k75.r();
                                break;
                            case 35676:
                                GLES20.glUniformMatrix4fv(i, 1, false, fArr, 0);
                                k75.r();
                                break;
                            default:
                                qi0.p(u06.k(i2, "Unexpected uniform type: "));
                                return;
                        }
                }
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        k75.r();
    }

    public final void d(float[] fArr) {
        a43 a43Var = (a43) this.d.get("aFramePosition");
        a43Var.getClass();
        a43Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        a43Var.c = (byte) 4;
    }

    public final void e(String str, float f) {
        b43 b43Var = (b43) this.e.get(str);
        b43Var.getClass();
        b43Var.c[0] = f;
    }

    public final void f(String str, float[] fArr) {
        b43 b43Var = (b43) this.e.get(str);
        b43Var.getClass();
        System.arraycopy(fArr, 0, b43Var.c, 0, fArr.length);
    }

    public final void g(int i, String str) {
        b43 b43Var = (b43) this.e.get(str);
        b43Var.getClass();
        b43Var.d[0] = i;
    }

    public final void h(int i, int i2, String str) {
        b43 b43Var = (b43) this.e.get(str);
        b43Var.getClass();
        b43Var.e = i;
        b43Var.f = i2;
    }

    public final void i() {
        GLES20.glUseProgram(this.a);
        k75.r();
    }

    public c43(Context context, int i, int i2) {
        this(ao9.I(i, context), ao9.I(i2, context));
    }
}
