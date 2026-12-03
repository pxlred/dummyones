package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c0 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ MediaPlayer[] b;
    public final /* synthetic */ TextureView c;

    public c0(Context context, MediaPlayer[] mediaPlayerArr, TextureView textureView) {
        this.a = context;
        this.b = mediaPlayerArr;
        this.c = textureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        surfaceTexture.getClass();
        Context context = this.a;
        MediaPlayer[] mediaPlayerArr = this.b;
        final TextureView textureView = this.c;
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(R.raw.dev_banner);
            if (assetFileDescriptorOpenRawResourceFd == null) {
                return;
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(0).setContentType(3).build());
            mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
            assetFileDescriptorOpenRawResourceFd.close();
            mediaPlayer.setSurface(new Surface(surfaceTexture));
            mediaPlayer.setVolume(0.0f, 0.0f);
            mediaPlayer.setLooping(true);
            mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: a0
                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i3, int i4) {
                    oz.b0(textureView, i3, i4);
                }
            });
            mediaPlayer.setOnPreparedListener(new b0());
            mediaPlayer.prepareAsync();
            mediaPlayerArr[0] = mediaPlayer;
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
        MediaPlayer[] mediaPlayerArr = this.b;
        try {
            MediaPlayer mediaPlayer = mediaPlayerArr[0];
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable unused) {
        }
        mediaPlayerArr[0] = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        surfaceTexture.getClass();
        MediaPlayer mediaPlayer = this.b[0];
        if (mediaPlayer != null) {
            try {
                oz.b0(this.c, mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
    }
}
