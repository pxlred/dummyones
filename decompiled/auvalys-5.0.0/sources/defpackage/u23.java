package defpackage;

import android.opengl.GLES20;
import java.nio.Buffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u23 extends t23 {
    public final int j;
    public final int k;
    public final int l;

    /* JADX WARN: Illegal instructions before constructor call */
    public u23(sb2 sb2Var, d08 d08Var, boolean z) {
        String str = sb2Var.a() ? e08.b : e08.a;
        try {
            String strA = d08Var.a();
            if (strA == null || !strA.contains("vTextureCoord") || !strA.contains("sTexture")) {
                throw new IllegalArgumentException("Invalid fragment shader");
            }
            super(str, strA, z);
            this.j = -1;
            this.k = -1;
            this.l = -1;
            a();
            int i = this.a;
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(i, "sTexture");
            this.j = iGlGetUniformLocation;
            v23.e(iGlGetUniformLocation, "sTexture");
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, "aTextureCoord");
            this.l = iGlGetAttribLocation;
            v23.e(iGlGetAttribLocation, "aTextureCoord");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i, "uTexMatrix");
            this.k = iGlGetUniformLocation2;
            v23.e(iGlGetUniformLocation2, "uTexMatrix");
        } catch (Throwable th) {
            if (!(th instanceof IllegalArgumentException)) {
                throw new IllegalArgumentException("Unable retrieve fragment shader source", th);
            }
            throw th;
        }
    }

    @Override // defpackage.t23
    public final void b() {
        super.b();
        GLES20.glUniform1i(this.j, 0);
        GLES20.glEnableVertexAttribArray(this.l);
        v23.b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.l, 2, 5126, false, 0, (Buffer) v23.d);
        v23.b("glVertexAttribPointer");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u23(sb2 sb2Var, s23 s23Var, boolean z) {
        String str = e08.a;
        s23Var.getClass();
        boolean z2 = false;
        if (sb2Var.a()) {
            d6.q("No default sampler shader available for " + s23Var, s23Var != s23.X);
        }
        boolean zA = sb2Var.a();
        if (s23Var == s23.Z && zA) {
            z2 = true;
        }
        this(sb2Var, new d08(zA, z2, z), z);
    }
}
