package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vj2 {
    public static final byte[] A;
    public static final byte[] B;
    public static final byte[] C;
    public static final byte[] D;
    public static final String[] E;
    public static final int[] F;
    public static final byte[] G;
    public static final sj2 H;
    public static final sj2[][] I;
    public static final sj2[] J;
    public static final HashMap[] K;
    public static final HashMap[] L;
    public static final Set M;
    public static final HashMap N;
    public static final Charset O;
    public static final byte[] P;
    public static final byte[] Q;
    public static final boolean o = Log.isLoggable("ExifInterface", 3);
    public static final int[] p;
    public static final int[] q;
    public static final byte[] r;
    public static final byte[] s;
    public static final byte[] t;
    public static final byte[] u;
    public static final byte[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;
    public final String a;
    public final FileDescriptor b;
    public final AssetManager.AssetInputStream c;
    public int d;
    public final boolean e;
    public final HashMap[] f;
    public final HashSet g;
    public ByteOrder h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public int m;
    public rj2 n;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        p = new int[]{8, 8, 8};
        q = new int[]{8};
        r = new byte[]{-1, -40, -1};
        s = new byte[]{102, 116, 121, 112};
        t = new byte[]{109, 105, 102, 49};
        u = new byte[]{104, 101, 105, 99};
        v = new byte[]{97, 118, 105, 102};
        w = new byte[]{97, 118, 105, 115};
        x = new byte[]{79, 76, 89, 77, 80, 0};
        y = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        z = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        A = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        B = new byte[]{82, 73, 70, 70};
        C = new byte[]{87, 69, 66, 80};
        D = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        E = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        F = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        G = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        sj2[] sj2VarArr = {new sj2("NewSubfileType", 254, 4), new sj2("SubfileType", 255, 4), new sj2(256, 3, 4, "ImageWidth"), new sj2(257, 3, 4, "ImageLength"), new sj2("BitsPerSample", 258, 3), new sj2("Compression", 259, 3), new sj2("PhotometricInterpretation", 262, 3), new sj2("ImageDescription", 270, 2), new sj2("Make", 271, 2), new sj2("Model", 272, 2), new sj2(273, 3, 4, "StripOffsets"), new sj2("Orientation", 274, 3), new sj2("SamplesPerPixel", 277, 3), new sj2(278, 3, 4, "RowsPerStrip"), new sj2(279, 3, 4, "StripByteCounts"), new sj2("XResolution", 282, 5), new sj2("YResolution", 283, 5), new sj2("PlanarConfiguration", 284, 3), new sj2("ResolutionUnit", 296, 3), new sj2("TransferFunction", 301, 3), new sj2("Software", 305, 2), new sj2("DateTime", 306, 2), new sj2("Artist", 315, 2), new sj2("WhitePoint", 318, 5), new sj2("PrimaryChromaticities", 319, 5), new sj2("SubIFDPointer", 330, 4), new sj2("JPEGInterchangeFormat", 513, 4), new sj2("JPEGInterchangeFormatLength", 514, 4), new sj2("YCbCrCoefficients", 529, 5), new sj2("YCbCrSubSampling", 530, 3), new sj2("YCbCrPositioning", 531, 3), new sj2("ReferenceBlackWhite", 532, 5), new sj2("Copyright", 33432, 2), new sj2("ExifIFDPointer", 34665, 4), new sj2("GPSInfoIFDPointer", 34853, 4), new sj2("SensorTopBorder", 4, 4), new sj2("SensorLeftBorder", 5, 4), new sj2("SensorBottomBorder", 6, 4), new sj2("SensorRightBorder", 7, 4), new sj2("ISO", 23, 3), new sj2("JpgFromRaw", 46, 7), new sj2("Xmp", 700, 1)};
        sj2[] sj2VarArr2 = {new sj2("ExposureTime", 33434, 5), new sj2("FNumber", 33437, 5), new sj2("ExposureProgram", 34850, 3), new sj2("SpectralSensitivity", 34852, 2), new sj2("PhotographicSensitivity", 34855, 3), new sj2("OECF", 34856, 7), new sj2("SensitivityType", 34864, 3), new sj2("StandardOutputSensitivity", 34865, 4), new sj2("RecommendedExposureIndex", 34866, 4), new sj2("ISOSpeed", 34867, 4), new sj2("ISOSpeedLatitudeyyy", 34868, 4), new sj2("ISOSpeedLatitudezzz", 34869, 4), new sj2("ExifVersion", 36864, 2), new sj2("DateTimeOriginal", 36867, 2), new sj2("DateTimeDigitized", 36868, 2), new sj2("OffsetTime", 36880, 2), new sj2("OffsetTimeOriginal", 36881, 2), new sj2("OffsetTimeDigitized", 36882, 2), new sj2("ComponentsConfiguration", 37121, 7), new sj2("CompressedBitsPerPixel", 37122, 5), new sj2("ShutterSpeedValue", 37377, 10), new sj2("ApertureValue", 37378, 5), new sj2("BrightnessValue", 37379, 10), new sj2("ExposureBiasValue", 37380, 10), new sj2("MaxApertureValue", 37381, 5), new sj2("SubjectDistance", 37382, 5), new sj2("MeteringMode", 37383, 3), new sj2("LightSource", 37384, 3), new sj2("Flash", 37385, 3), new sj2("FocalLength", 37386, 5), new sj2("SubjectArea", 37396, 3), new sj2("MakerNote", 37500, 7), new sj2("UserComment", 37510, 7), new sj2("SubSecTime", 37520, 2), new sj2("SubSecTimeOriginal", 37521, 2), new sj2("SubSecTimeDigitized", 37522, 2), new sj2("FlashpixVersion", 40960, 7), new sj2("ColorSpace", 40961, 3), new sj2(40962, 3, 4, "PixelXDimension"), new sj2(40963, 3, 4, "PixelYDimension"), new sj2("RelatedSoundFile", 40964, 2), new sj2("InteroperabilityIFDPointer", 40965, 4), new sj2("FlashEnergy", 41483, 5), new sj2("SpatialFrequencyResponse", 41484, 7), new sj2("FocalPlaneXResolution", 41486, 5), new sj2("FocalPlaneYResolution", 41487, 5), new sj2("FocalPlaneResolutionUnit", 41488, 3), new sj2("SubjectLocation", 41492, 3), new sj2("ExposureIndex", 41493, 5), new sj2("SensingMethod", 41495, 3), new sj2("FileSource", 41728, 7), new sj2("SceneType", 41729, 7), new sj2("CFAPattern", 41730, 7), new sj2("CustomRendered", 41985, 3), new sj2("ExposureMode", 41986, 3), new sj2("WhiteBalance", 41987, 3), new sj2("DigitalZoomRatio", 41988, 5), new sj2("FocalLengthIn35mmFilm", 41989, 3), new sj2("SceneCaptureType", 41990, 3), new sj2("GainControl", 41991, 3), new sj2("Contrast", 41992, 3), new sj2("Saturation", 41993, 3), new sj2("Sharpness", 41994, 3), new sj2("DeviceSettingDescription", 41995, 7), new sj2("SubjectDistanceRange", 41996, 3), new sj2("ImageUniqueID", 42016, 2), new sj2("CameraOwnerName", 42032, 2), new sj2("BodySerialNumber", 42033, 2), new sj2("LensSpecification", 42034, 5), new sj2("LensMake", 42035, 2), new sj2("LensModel", 42036, 2), new sj2("Gamma", 42240, 5), new sj2("DNGVersion", 50706, 1), new sj2(50720, 3, 4, "DefaultCropSize")};
        sj2[] sj2VarArr3 = {new sj2("GPSVersionID", 0, 1), new sj2("GPSLatitudeRef", 1, 2), new sj2(2, 5, 10, "GPSLatitude"), new sj2("GPSLongitudeRef", 3, 2), new sj2(4, 5, 10, "GPSLongitude"), new sj2("GPSAltitudeRef", 5, 1), new sj2("GPSAltitude", 6, 5), new sj2("GPSTimeStamp", 7, 5), new sj2("GPSSatellites", 8, 2), new sj2("GPSStatus", 9, 2), new sj2("GPSMeasureMode", 10, 2), new sj2("GPSDOP", 11, 5), new sj2("GPSSpeedRef", 12, 2), new sj2("GPSSpeed", 13, 5), new sj2("GPSTrackRef", 14, 2), new sj2("GPSTrack", 15, 5), new sj2("GPSImgDirectionRef", 16, 2), new sj2("GPSImgDirection", 17, 5), new sj2("GPSMapDatum", 18, 2), new sj2("GPSDestLatitudeRef", 19, 2), new sj2("GPSDestLatitude", 20, 5), new sj2("GPSDestLongitudeRef", 21, 2), new sj2("GPSDestLongitude", 22, 5), new sj2("GPSDestBearingRef", 23, 2), new sj2("GPSDestBearing", 24, 5), new sj2("GPSDestDistanceRef", 25, 2), new sj2("GPSDestDistance", 26, 5), new sj2("GPSProcessingMethod", 27, 7), new sj2("GPSAreaInformation", 28, 7), new sj2("GPSDateStamp", 29, 2), new sj2("GPSDifferential", 30, 3), new sj2("GPSHPositioningError", 31, 5)};
        sj2[] sj2VarArr4 = {new sj2("InteroperabilityIndex", 1, 2)};
        sj2[] sj2VarArr5 = {new sj2("NewSubfileType", 254, 4), new sj2("SubfileType", 255, 4), new sj2(256, 3, 4, "ThumbnailImageWidth"), new sj2(257, 3, 4, "ThumbnailImageLength"), new sj2("BitsPerSample", 258, 3), new sj2("Compression", 259, 3), new sj2("PhotometricInterpretation", 262, 3), new sj2("ImageDescription", 270, 2), new sj2("Make", 271, 2), new sj2("Model", 272, 2), new sj2(273, 3, 4, "StripOffsets"), new sj2("ThumbnailOrientation", 274, 3), new sj2("SamplesPerPixel", 277, 3), new sj2(278, 3, 4, "RowsPerStrip"), new sj2(279, 3, 4, "StripByteCounts"), new sj2("XResolution", 282, 5), new sj2("YResolution", 283, 5), new sj2("PlanarConfiguration", 284, 3), new sj2("ResolutionUnit", 296, 3), new sj2("TransferFunction", 301, 3), new sj2("Software", 305, 2), new sj2("DateTime", 306, 2), new sj2("Artist", 315, 2), new sj2("WhitePoint", 318, 5), new sj2("PrimaryChromaticities", 319, 5), new sj2("SubIFDPointer", 330, 4), new sj2("JPEGInterchangeFormat", 513, 4), new sj2("JPEGInterchangeFormatLength", 514, 4), new sj2("YCbCrCoefficients", 529, 5), new sj2("YCbCrSubSampling", 530, 3), new sj2("YCbCrPositioning", 531, 3), new sj2("ReferenceBlackWhite", 532, 5), new sj2("Copyright", 33432, 2), new sj2("ExifIFDPointer", 34665, 4), new sj2("GPSInfoIFDPointer", 34853, 4), new sj2("DNGVersion", 50706, 1), new sj2(50720, 3, 4, "DefaultCropSize")};
        H = new sj2("StripOffsets", 273, 3);
        I = new sj2[][]{sj2VarArr, sj2VarArr2, sj2VarArr3, sj2VarArr4, sj2VarArr5, sj2VarArr, new sj2[]{new sj2("ThumbnailImage", 256, 7), new sj2("CameraSettingsIFDPointer", 8224, 4), new sj2("ImageProcessingIFDPointer", 8256, 4)}, new sj2[]{new sj2("PreviewImageStart", 257, 4), new sj2("PreviewImageLength", 258, 4)}, new sj2[]{new sj2("AspectFrame", 4371, 3)}, new sj2[]{new sj2("ColorSpace", 55, 3)}};
        J = new sj2[]{new sj2("SubIFDPointer", 330, 4), new sj2("ExifIFDPointer", 34665, 4), new sj2("GPSInfoIFDPointer", 34853, 4), new sj2("InteroperabilityIFDPointer", 40965, 4), new sj2("CameraSettingsIFDPointer", 8224, 1), new sj2("ImageProcessingIFDPointer", 8256, 1)};
        K = new HashMap[10];
        L = new HashMap[10];
        M = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        N = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        O = charsetForName;
        P = "Exif\u0000\u0000".getBytes(charsetForName);
        Q = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            sj2[][] sj2VarArr6 = I;
            if (i >= sj2VarArr6.length) {
                HashMap map = N;
                sj2[] sj2VarArr7 = J;
                map.put(Integer.valueOf(sj2VarArr7[0].a), 5);
                map.put(Integer.valueOf(sj2VarArr7[1].a), 1);
                map.put(Integer.valueOf(sj2VarArr7[2].a), 2);
                map.put(Integer.valueOf(sj2VarArr7[3].a), 3);
                map.put(Integer.valueOf(sj2VarArr7[4].a), 7);
                map.put(Integer.valueOf(sj2VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            K[i] = new HashMap();
            L[i] = new HashMap();
            for (sj2 sj2Var : sj2VarArr6[i]) {
                K[i].put(Integer.valueOf(sj2Var.a), sj2Var);
                L[i].put(sj2Var.b, sj2Var);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00f7 A[Catch: all -> 0x0064, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0064, blocks: (B:14:0x0055, B:16:0x0058, B:24:0x006f, B:25:0x007d, B:31:0x008f, B:33:0x0096, B:51:0x00c7, B:38:0x00a6, B:45:0x00b4, B:48:0x00bc, B:49:0x00c0, B:50:0x00c4, B:52:0x00d1, B:54:0x00da, B:56:0x00e0, B:58:0x00e6, B:60:0x00ec, B:65:0x00f7), top: B:75:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vj2(InputStream inputStream) throws IOException, ErrnoException {
        sj2[][] sj2VarArr = I;
        this.f = new HashMap[sj2VarArr.length];
        this.g = new HashSet(sj2VarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        this.a = null;
        this.e = false;
        boolean z2 = inputStream instanceof AssetManager.AssetInputStream;
        boolean z3 = o;
        if (z2) {
            this.c = (AssetManager.AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.c = null;
                this.b = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z3) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
            }
        } else {
            this.c = null;
            this.b = null;
        }
        boolean z4 = this.e;
        for (int i = 0; i < sj2VarArr.length; i++) {
            try {
                try {
                    this.f[i] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z3) {
                        r();
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                if (z3) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z3) {
                    return;
                }
                r();
            } catch (UnsupportedOperationException e2) {
                e = e2;
                if (z3) {
                }
                a();
                if (!z3) {
                }
                r();
            }
        }
        if (!z4) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = g(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.d;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            qj2 qj2Var = new qj2(inputStream);
            int i3 = this.d;
            if (i3 == 4) {
                f(qj2Var, 0, 0);
            } else if (i3 == 13) {
                i(qj2Var);
            } else if (i3 == 9) {
                j(qj2Var);
            } else if (i3 == 14) {
                n(qj2Var);
            }
        } else {
            uj2 uj2Var = new uj2(inputStream);
            if (!z4) {
                int i4 = this.d;
                if (i4 == 12 || i4 == 15) {
                    e(uj2Var, i4);
                } else if (i4 == 7) {
                    h(uj2Var);
                } else if (i4 == 10) {
                    l(uj2Var);
                } else {
                    k(uj2Var);
                }
            } else if (!m(uj2Var)) {
                a();
                if (!z3) {
                    return;
                }
                r();
            }
            uj2Var.q(this.j);
            w(uj2Var);
        }
        a();
        if (!z3) {
            return;
        }
        r();
    }

    public static ByteOrder s(qj2 qj2Var) throws IOException {
        short s2 = qj2Var.readShort();
        boolean z2 = o;
        if (s2 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 != 19789) {
            ju1.r("Invalid byte order: ", Integer.toHexString(s2));
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.f;
        if (strB != null && b("DateTime") == null) {
            mapArr[0].put("DateTime", rj2.a(strB));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", rj2.b(0L, this.h));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", rj2.b(0L, this.h));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", rj2.b(0L, this.h));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", rj2.b(0L, this.h));
        }
    }

    public final String b(String str) {
        if (str == null) {
            w57.e("tag shouldn't be null");
            return null;
        }
        rj2 rj2VarD = d(str);
        if (rj2VarD != null) {
            int i = rj2VarD.a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                tj2[] tj2VarArr = (tj2[]) rj2VarD.h(this.h);
                if (tj2VarArr == null || tj2VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(tj2VarArr));
                    return null;
                }
                tj2 tj2Var = tj2VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (tj2Var.a / tj2Var.b));
                tj2 tj2Var2 = tj2VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (tj2Var2.a / tj2Var2.b));
                tj2 tj2Var3 = tj2VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (tj2Var3.a / tj2Var3.b)));
            }
            boolean zContains = M.contains(str);
            ByteOrder byteOrder = this.h;
            if (!zContains) {
                return rj2VarD.g(byteOrder);
            }
            try {
                return Double.toString(rj2VarD.e(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int c(int i, String str) {
        rj2 rj2VarD = d(str);
        if (rj2VarD != null) {
            try {
                return rj2VarD.f(this.h);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public final rj2 d(String str) {
        rj2 rj2Var;
        int i;
        rj2 rj2Var2;
        if (str == null) {
            w57.e("tag shouldn't be null");
            return null;
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (o) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.d) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (rj2Var2 = this.n) != null)) {
            return rj2Var2;
        }
        for (int i2 = 0; i2 < I.length; i2++) {
            rj2 rj2Var3 = (rj2) this.f[i2].get(str);
            if (rj2Var3 != null) {
                return rj2Var3;
            }
        }
        if (!"Xmp".equals(str) || (rj2Var = this.n) == null) {
            return null;
        }
        return rj2Var;
    }

    public final void e(uj2 uj2Var, int i) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28) {
            w57.p("Reading EXIF from HEIC files is supported from SDK 28 and above");
            return;
        }
        if (i == 15 && i2 < 31) {
            w57.p("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new pj2(uj2Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", rj2.d(Integer.parseInt(strExtractMetadata), this.h));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", rj2.d(Integer.parseInt(strExtractMetadata3), this.h));
                }
                if (strExtractMetadata2 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata2);
                    mapArr[0].put("Orientation", rj2.d(i3 != 90 ? i3 != 180 ? i3 != 270 ? 1 : 8 : 3 : 6, this.h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata4);
                    int i5 = Integer.parseInt(strExtractMetadata5);
                    if (i5 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    uj2Var.q(i4);
                    byte[] bArr = new byte[6];
                    uj2Var.readFully(bArr);
                    int i6 = i4 + 6;
                    int i7 = i5 - 6;
                    if (!Arrays.equals(bArr, P)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i7];
                    uj2Var.readFully(bArr2);
                    this.j = i6;
                    t(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i8 = Integer.parseInt(strExtractMetadata8);
                    int i9 = Integer.parseInt(strExtractMetadata9);
                    long j = i8;
                    uj2Var.q(j);
                    byte[] bArr3 = new byte[i9];
                    uj2Var.readFully(bArr3);
                    this.n = new rj2(j, bArr3, 1, i9);
                }
                if (o) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } finally {
            }
        } catch (RuntimeException e) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0159, code lost:
    
        r20.Z = r19.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015d, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a4. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00a7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014b A[LOOP:0: B:10:0x0033->B:56:0x014b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0151 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(qj2 qj2Var, int i, int i2) throws Throwable {
        boolean z2 = o;
        if (z2) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + qj2Var);
        }
        qj2Var.Z = ByteOrder.BIG_ENDIAN;
        byte b = qj2Var.readByte();
        if (b != -1) {
            ju1.r("Invalid marker: ", Integer.toHexString(b & 255));
            return;
        }
        if (qj2Var.readByte() != -40) {
            ju1.r("Invalid marker: ", Integer.toHexString(b & 255));
            return;
        }
        int i3 = 2;
        while (true) {
            byte b2 = qj2Var.readByte();
            if (b2 != -1) {
                ju1.r("Invalid marker:", Integer.toHexString(b2 & 255));
                return;
            }
            while (true) {
                int i4 = i3 + 1;
                byte b3 = qj2Var.readByte();
                if (b3 != -1) {
                    if (z2) {
                        Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(b3 & 255));
                    }
                    if (b3 != -39 && b3 != -38) {
                        int unsignedShort = qj2Var.readUnsignedShort();
                        int i5 = unsignedShort - 2;
                        int i6 = i3 + 4;
                        if (z2) {
                            Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(b3 & 255) + " (length: " + unsignedShort + ")");
                        }
                        if (i5 < 0) {
                            ju1.q("Invalid length");
                            return;
                        }
                        if (b3 != -31) {
                            HashMap[] mapArr = this.f;
                            if (b3 != -2) {
                                switch (b3) {
                                    default:
                                        switch (b3) {
                                            default:
                                                switch (b3) {
                                                    default:
                                                        switch (b3) {
                                                        }
                                                    case -55:
                                                    case -54:
                                                    case -53:
                                                        qj2Var.d(1);
                                                        mapArr[i2].put(i2 != 4 ? "ImageLength" : "ThumbnailImageLength", rj2.b(qj2Var.readUnsignedShort(), this.h));
                                                        mapArr[i2].put(i2 != 4 ? "ImageWidth" : "ThumbnailImageWidth", rj2.b(qj2Var.readUnsignedShort(), this.h));
                                                        i5 = unsignedShort - 7;
                                                        break;
                                                }
                                            case -59:
                                            case -58:
                                            case -57:
                                                break;
                                        }
                                    case -64:
                                    case -63:
                                    case -62:
                                    case -61:
                                        break;
                                }
                                if (i5 >= 0) {
                                    ju1.q("Invalid length");
                                    return;
                                } else {
                                    qj2Var.d(i5);
                                    i3 = i6 + i5;
                                }
                            } else {
                                byte[] bArr = new byte[i5];
                                qj2Var.readFully(bArr);
                                if (b("UserComment") == null) {
                                    mapArr[1].put("UserComment", rj2.a(new String(bArr, O)));
                                }
                            }
                        } else {
                            byte[] bArr2 = new byte[i5];
                            qj2Var.readFully(bArr2);
                            int i7 = i6 + i5;
                            byte[] bArr3 = P;
                            if (a52.d0(bArr2, bArr3)) {
                                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, i5);
                                this.j = i + i6 + bArr3.length;
                                t(i2, bArrCopyOfRange);
                                w(new qj2(bArrCopyOfRange));
                            } else {
                                byte[] bArr4 = Q;
                                if (a52.d0(bArr2, bArr4)) {
                                    int length = i6 + bArr4.length;
                                    byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, i5);
                                    this.n = new rj2(length, bArrCopyOfRange2, 1, bArrCopyOfRange2.length);
                                }
                            }
                            i6 = i7;
                        }
                        i5 = 0;
                        if (i5 >= 0) {
                        }
                    }
                } else {
                    i3 = i4;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0165 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        qj2 qj2Var;
        int i2;
        qj2 qj2Var2;
        int i3;
        int i4;
        long j;
        byte[] bArr;
        long j2;
        bufferedInputStream.mark(5000);
        byte[] bArr2 = new byte[5000];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr3 = r;
            if (i5 >= bArr3.length) {
                return 4;
            }
            if (bArr2[i5] != bArr3[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    if (bArr2[i6] != bytes[i6]) {
                        qj2 qj2Var3 = null;
                        try {
                            qj2Var = new qj2(bArr2);
                            try {
                                try {
                                    j = qj2Var.readInt();
                                    bArr = new byte[4];
                                    qj2Var.readFully(bArr);
                                } catch (Exception e) {
                                    e = e;
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                qj2Var3 = qj2Var;
                                if (qj2Var3 != null) {
                                    qj2Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            i = 0;
                            qj2Var = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (qj2Var3 != null) {
                            }
                            throw th;
                        }
                        if (Arrays.equals(bArr, s)) {
                            if (j == 1) {
                                j = qj2Var.readLong();
                                j2 = 16;
                                if (j < 16) {
                                }
                                qj2Var.close();
                                i = 0;
                                i2 = 0;
                            } else {
                                j2 = 8;
                            }
                            if (j > 5000) {
                                j = 5000;
                            }
                            long j3 = j - j2;
                            if (j3 < 8) {
                                qj2Var.close();
                                i = 0;
                                i2 = 0;
                            } else {
                                byte[] bArr4 = new byte[4];
                                boolean z2 = false;
                                boolean z3 = false;
                                boolean z4 = false;
                                for (long j4 = 0; j4 < j3 / 4; j4++) {
                                    try {
                                        qj2Var.readFully(bArr4);
                                        if (j4 != 1) {
                                            i = 0;
                                            try {
                                                if (Arrays.equals(bArr4, t)) {
                                                    z2 = true;
                                                } else if (Arrays.equals(bArr4, u)) {
                                                    z3 = true;
                                                } else if (Arrays.equals(bArr4, v) || Arrays.equals(bArr4, w)) {
                                                    z4 = true;
                                                }
                                                if (z2) {
                                                    if (z3) {
                                                        qj2Var.close();
                                                        i2 = 12;
                                                        break;
                                                    }
                                                    if (z4) {
                                                        qj2Var.close();
                                                        i2 = 15;
                                                        break;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                if (o) {
                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                }
                                                if (qj2Var != null) {
                                                    qj2Var.close();
                                                }
                                                i2 = i;
                                                if (i2 == 0) {
                                                }
                                            }
                                        }
                                    } catch (EOFException unused) {
                                        i = 0;
                                    }
                                }
                                i = 0;
                                qj2Var.close();
                                i2 = i;
                            }
                        } else {
                            qj2Var.close();
                            i = 0;
                            i2 = 0;
                        }
                        if (i2 == 0) {
                            return i2;
                        }
                        try {
                            qj2Var2 = new qj2(bArr2);
                            try {
                                ByteOrder byteOrderS = s(qj2Var2);
                                this.h = byteOrderS;
                                qj2Var2.Z = byteOrderS;
                                short s2 = qj2Var2.readShort();
                                i3 = (s2 == 20306 || s2 == 21330) ? 1 : i;
                                qj2Var2.close();
                            } catch (Exception unused2) {
                                if (qj2Var2 != null) {
                                    qj2Var2.close();
                                }
                                i3 = i;
                                if (i3 == 0) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                qj2Var3 = qj2Var2;
                                if (qj2Var3 != null) {
                                    qj2Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            qj2Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 == 0) {
                            return 7;
                        }
                        try {
                            qj2 qj2Var4 = new qj2(bArr2);
                            try {
                                ByteOrder byteOrderS2 = s(qj2Var4);
                                this.h = byteOrderS2;
                                qj2Var4.Z = byteOrderS2;
                                i4 = qj2Var4.readShort() != 85 ? i : 1;
                                qj2Var4.close();
                            } catch (Exception unused4) {
                                qj2Var3 = qj2Var4;
                                if (qj2Var3 != null) {
                                    qj2Var3.close();
                                }
                                i4 = i;
                                if (i4 == 0) {
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                qj2Var3 = qj2Var4;
                                if (qj2Var3 != null) {
                                    qj2Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 == 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = z;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr2[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = B;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = C;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr2[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr2[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void h(uj2 uj2Var) throws Throwable {
        int i;
        int i2;
        k(uj2Var);
        HashMap[] mapArr = this.f;
        rj2 rj2Var = (rj2) mapArr[1].get("MakerNote");
        if (rj2Var != null) {
            uj2 uj2Var2 = new uj2(rj2Var.d);
            uj2Var2.Z = this.h;
            byte[] bArr = x;
            byte[] bArr2 = new byte[bArr.length];
            uj2Var2.readFully(bArr2);
            uj2Var2.q(0L);
            byte[] bArr3 = y;
            byte[] bArr4 = new byte[bArr3.length];
            uj2Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                uj2Var2.q(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                uj2Var2.q(12L);
            }
            u(uj2Var2, 6);
            rj2 rj2Var2 = (rj2) mapArr[7].get("PreviewImageStart");
            rj2 rj2Var3 = (rj2) mapArr[7].get("PreviewImageLength");
            if (rj2Var2 != null && rj2Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", rj2Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", rj2Var3);
            }
            rj2 rj2Var4 = (rj2) mapArr[8].get("AspectFrame");
            if (rj2Var4 != null) {
                int[] iArr = (int[]) rj2Var4.h(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                rj2 rj2VarD = rj2.d(i5, this.h);
                rj2 rj2VarD2 = rj2.d(i6, this.h);
                mapArr[0].put("ImageWidth", rj2VarD);
                mapArr[0].put("ImageLength", rj2VarD2);
            }
        }
    }

    public final void i(qj2 qj2Var) throws Throwable {
        if (o) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + qj2Var);
        }
        qj2Var.Z = ByteOrder.BIG_ENDIAN;
        int i = qj2Var.Y;
        qj2Var.d(z.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                return;
            }
            try {
                int i2 = qj2Var.readInt();
                int i3 = qj2Var.readInt();
                int i4 = qj2Var.Y;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    return;
                }
                if (i3 == 1700284774 && !z2) {
                    this.j = i6;
                    byte[] bArr = new byte[i2];
                    qj2Var.readFully(bArr);
                    int i7 = qj2Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    t(0, bArr);
                    z();
                    w(new qj2(bArr));
                    z2 = true;
                } else if (i3 == 1767135348 && !z3) {
                    byte[] bArr2 = A;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        qj2Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = qj2Var.Y - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            qj2Var.readFully(bArr4);
                            this.n = new rj2(i8, bArr4, 1, i9);
                            z3 = true;
                        }
                    }
                }
                qj2Var.d(i5 - qj2Var.Y);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    public final void j(qj2 qj2Var) throws Throwable {
        boolean z2 = o;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + qj2Var);
        }
        qj2Var.d(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        qj2Var.readFully(bArr);
        qj2Var.readFully(bArr2);
        qj2Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        qj2Var.d(i - qj2Var.Y);
        qj2Var.readFully(bArr4);
        f(new qj2(bArr4), i, 5);
        qj2Var.d(i3 - qj2Var.Y);
        qj2Var.Z = ByteOrder.BIG_ENDIAN;
        int i4 = qj2Var.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = qj2Var.readUnsignedShort();
            int unsignedShort2 = qj2Var.readUnsignedShort();
            if (unsignedShort == H.a) {
                short s2 = qj2Var.readShort();
                short s3 = qj2Var.readShort();
                rj2 rj2VarD = rj2.d(s2, this.h);
                rj2 rj2VarD2 = rj2.d(s3, this.h);
                HashMap[] mapArr = this.f;
                mapArr[0].put("ImageLength", rj2VarD);
                mapArr[0].put("ImageWidth", rj2VarD2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            qj2Var.d(unsignedShort2);
        }
    }

    public final void k(uj2 uj2Var) throws Throwable {
        q(uj2Var);
        u(uj2Var, 0);
        y(uj2Var, 0);
        y(uj2Var, 5);
        y(uj2Var, 4);
        z();
        if (this.d == 8) {
            HashMap[] mapArr = this.f;
            rj2 rj2Var = (rj2) mapArr[1].get("MakerNote");
            if (rj2Var != null) {
                uj2 uj2Var2 = new uj2(rj2Var.d);
                uj2Var2.Z = this.h;
                uj2Var2.d(6);
                u(uj2Var2, 9);
                rj2 rj2Var2 = (rj2) mapArr[9].get("ColorSpace");
                if (rj2Var2 != null) {
                    mapArr[1].put("ColorSpace", rj2Var2);
                }
            }
        }
    }

    public final void l(uj2 uj2Var) throws Throwable {
        if (o) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + uj2Var);
        }
        k(uj2Var);
        HashMap[] mapArr = this.f;
        rj2 rj2Var = (rj2) mapArr[0].get("JpgFromRaw");
        if (rj2Var != null) {
            f(new qj2(rj2Var.d), (int) rj2Var.c, 5);
        }
        rj2 rj2Var2 = (rj2) mapArr[0].get("ISO");
        rj2 rj2Var3 = (rj2) mapArr[1].get("PhotographicSensitivity");
        if (rj2Var2 == null || rj2Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", rj2Var2);
    }

    public final boolean m(uj2 uj2Var) throws IOException {
        byte[] bArr = P;
        byte[] bArr2 = new byte[bArr.length];
        uj2Var.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        while (true) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i2 = uj2Var.X.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
                this.j = bArr.length;
                t(0, bArrCopyOf2);
                return true;
            }
            i += i2;
            uj2Var.Y += i2;
        }
    }

    public final void n(qj2 qj2Var) throws Throwable {
        if (o) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + qj2Var);
        }
        qj2Var.Z = ByteOrder.LITTLE_ENDIAN;
        qj2Var.d(B.length);
        int i = qj2Var.readInt() + 8;
        byte[] bArr = C;
        qj2Var.d(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                qj2Var.readFully(bArr2);
                int i2 = qj2Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(D, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    qj2Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = P;
                    if (a52.d0(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.j = i3;
                    t(0, bArrCopyOfRange);
                    w(new qj2(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                qj2Var.d(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void o(qj2 qj2Var, HashMap map) throws Throwable {
        rj2 rj2Var = (rj2) map.get("JPEGInterchangeFormat");
        rj2 rj2Var2 = (rj2) map.get("JPEGInterchangeFormatLength");
        if (rj2Var == null || rj2Var2 == null) {
            return;
        }
        int iF = rj2Var.f(this.h);
        int iF2 = rj2Var2.f(this.h);
        if (this.d == 7) {
            iF += this.k;
        }
        if (iF > 0 && iF2 > 0 && this.a == null && this.c == null && this.b == null) {
            qj2Var.d(iF);
            qj2Var.readFully(new byte[iF2]);
        }
        if (o) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iF + ", length: " + iF2);
        }
    }

    public final boolean p(HashMap map) {
        rj2 rj2Var = (rj2) map.get("ImageLength");
        rj2 rj2Var2 = (rj2) map.get("ImageWidth");
        if (rj2Var == null || rj2Var2 == null) {
            return false;
        }
        return rj2Var.f(this.h) <= 512 && rj2Var2.f(this.h) <= 512;
    }

    public final void q(uj2 uj2Var) throws IOException {
        ByteOrder byteOrderS = s(uj2Var);
        this.h = byteOrderS;
        uj2Var.Z = byteOrderS;
        int unsignedShort = uj2Var.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            ju1.r("Invalid start code: ", Integer.toHexString(unsignedShort));
            return;
        }
        int i2 = uj2Var.readInt();
        if (i2 < 8) {
            ju1.q(u06.k(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            uj2Var.d(i3);
        }
    }

    public final void r() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbN = um2.n("The size of tag group[", i, "]: ");
            sbN.append(mapArr[i].size());
            Log.d("ExifInterface", sbN.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                rj2 rj2Var = (rj2) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + rj2Var.toString() + ", tagValue: '" + rj2Var.g(this.h) + "'");
            }
            i++;
        }
    }

    public final void t(int i, byte[] bArr) throws IOException {
        uj2 uj2Var = new uj2(bArr);
        q(uj2Var);
        u(uj2Var, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(uj2 uj2Var, int i) throws IOException {
        HashMap[] mapArr;
        HashSet hashSet;
        boolean z2;
        short s2;
        HashMap[] mapArr2;
        long j;
        long j2;
        boolean z3;
        int i2;
        long j3;
        int i3;
        sj2 sj2Var;
        HashSet hashSet2;
        int unsignedShort;
        long j4;
        int i4 = i;
        int i5 = uj2Var.Y;
        int i6 = uj2Var.i0;
        Integer numValueOf = Integer.valueOf(i5);
        HashSet hashSet3 = this.g;
        hashSet3.add(numValueOf);
        short s3 = uj2Var.readShort();
        boolean z4 = o;
        if (z4) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s3));
        }
        if (s3 <= 0) {
            return;
        }
        short s4 = 0;
        while (true) {
            mapArr = this.f;
            if (s4 >= s3) {
                break;
            }
            int unsignedShort2 = uj2Var.readUnsignedShort();
            int unsignedShort3 = uj2Var.readUnsignedShort();
            int i7 = uj2Var.readInt();
            long j5 = uj2Var.Y + 4;
            short s5 = s3;
            sj2 sj2Var2 = (sj2) K[i4].get(Integer.valueOf(unsignedShort2));
            if (z4) {
                z2 = z4;
                s2 = s4;
                mapArr2 = mapArr;
                hashSet = hashSet3;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i4), Integer.valueOf(unsignedShort2), sj2Var2 != null ? sj2Var2.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i7)));
            } else {
                hashSet = hashSet3;
                z2 = z4;
                s2 = s4;
                mapArr2 = mapArr;
            }
            if (sj2Var2 != null) {
                if (unsignedShort3 > 0) {
                    if (unsignedShort3 < F.length) {
                        byte b = sj2Var2.c;
                        if (b == 7 || unsignedShort3 == 7 || b == unsignedShort3 || (i2 = sj2Var2.d) == unsignedShort3 || (((b == 4 || i2 == 4) && unsignedShort3 == 3) || (((b == 9 || i2 == 9) && unsignedShort3 == 8) || ((b == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = b;
                            }
                            j = j5;
                            j2 = i7 * r7[unsignedShort3];
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z2) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i7);
                                }
                                z3 = false;
                                if (z3) {
                                    uj2Var.q(j);
                                    hashSet2 = hashSet;
                                } else {
                                    long j6 = j;
                                    if (j2 > 4) {
                                        int i8 = uj2Var.readInt();
                                        if (z2) {
                                            i3 = unsignedShort2;
                                            Log.d("ExifInterface", "seek to data offset: " + i8);
                                        } else {
                                            i3 = unsignedShort2;
                                        }
                                        if (this.d != 7) {
                                            sj2Var = sj2Var2;
                                            j3 = j6;
                                            uj2Var.q(i8);
                                        } else {
                                            if ("MakerNote".equals(sj2Var2.b)) {
                                                this.k = i8;
                                            } else {
                                                if (i4 == 6 && "ThumbnailImage".equals(sj2Var2.b)) {
                                                    this.l = i8;
                                                    this.m = i7;
                                                    rj2 rj2VarD = rj2.d(6, this.h);
                                                    j3 = j6;
                                                    rj2 rj2VarB = rj2.b(this.l, this.h);
                                                    sj2Var = sj2Var2;
                                                    rj2 rj2VarB2 = rj2.b(this.m, this.h);
                                                    mapArr2[4].put("Compression", rj2VarD);
                                                    mapArr2[4].put("JPEGInterchangeFormat", rj2VarB);
                                                    mapArr2[4].put("JPEGInterchangeFormatLength", rj2VarB2);
                                                }
                                                uj2Var.q(i8);
                                            }
                                            sj2Var = sj2Var2;
                                            j3 = j6;
                                            uj2Var.q(i8);
                                        }
                                    } else {
                                        j3 = j6;
                                        i3 = unsignedShort2;
                                        sj2Var = sj2Var2;
                                    }
                                    Integer num = (Integer) N.get(Integer.valueOf(i3));
                                    if (z2) {
                                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                                    }
                                    if (num != null) {
                                        if (unsignedShort3 != 3) {
                                            if (unsignedShort3 == 4) {
                                                j4 = uj2Var.readInt() & 4294967295L;
                                            } else if (unsignedShort3 == 8) {
                                                unsignedShort = uj2Var.readShort();
                                            } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                                                unsignedShort = uj2Var.readInt();
                                            } else {
                                                j4 = -1;
                                            }
                                            if (z2) {
                                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j4), sj2Var.b));
                                            }
                                            if (j4 > 0 || (i6 != -1 && j4 >= i6)) {
                                                hashSet2 = hashSet;
                                                if (z2) {
                                                    String strI = um2.i("Skip jump into the IFD since its offset is invalid: ", j4);
                                                    if (i6 != -1) {
                                                        strI = strI + " (total length: " + i6 + ")";
                                                    }
                                                    Log.d("ExifInterface", strI);
                                                }
                                            } else {
                                                hashSet2 = hashSet;
                                                if (!hashSet2.contains(Integer.valueOf((int) j4))) {
                                                    uj2Var.q(j4);
                                                    u(uj2Var, num.intValue());
                                                } else if (z2) {
                                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j4 + ")");
                                                }
                                            }
                                            uj2Var.q(j3);
                                        } else {
                                            unsignedShort = uj2Var.readUnsignedShort();
                                        }
                                        j4 = unsignedShort;
                                        if (z2) {
                                        }
                                        if (j4 > 0) {
                                            hashSet2 = hashSet;
                                            if (z2) {
                                            }
                                            uj2Var.q(j3);
                                        }
                                    } else {
                                        hashSet2 = hashSet;
                                        long j7 = j3;
                                        int i9 = uj2Var.Y + this.j;
                                        byte[] bArr = new byte[(int) j2];
                                        uj2Var.readFully(bArr);
                                        rj2 rj2Var = new rj2(i9, bArr, unsignedShort3, i7);
                                        HashMap map = mapArr2[i];
                                        String str = sj2Var.b;
                                        map.put(str, rj2Var);
                                        if ("DNGVersion".equals(str)) {
                                            this.d = 3;
                                        }
                                        if ((("Make".equals(str) || "Model".equals(str)) && rj2Var.g(this.h).contains("PENTAX")) || ("Compression".equals(str) && rj2Var.f(this.h) == 65535)) {
                                            this.d = 8;
                                        }
                                        if (uj2Var.Y != j7) {
                                            uj2Var.q(j7);
                                        }
                                    }
                                }
                                s4 = (short) (s2 + 1);
                                i4 = i;
                                hashSet3 = hashSet2;
                                s3 = s5;
                                z4 = z2;
                            } else {
                                z3 = true;
                                if (z3) {
                                }
                                s4 = (short) (s2 + 1);
                                i4 = i;
                                hashSet3 = hashSet2;
                                s3 = s5;
                                z4 = z2;
                            }
                        } else if (z2) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + E[unsignedShort3] + ") is unexpected for tag: " + sj2Var2.b);
                        }
                    }
                }
                j = j5;
                if (z2) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j2 = 0;
                z3 = false;
                if (z3) {
                }
                s4 = (short) (s2 + 1);
                i4 = i;
                hashSet3 = hashSet2;
                s3 = s5;
                z4 = z2;
            } else if (z2) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = j5;
            j2 = 0;
            z3 = false;
            if (z3) {
            }
            s4 = (short) (s2 + 1);
            i4 = i;
            hashSet3 = hashSet2;
            s3 = s5;
            z4 = z2;
        }
        HashSet hashSet4 = hashSet3;
        boolean z5 = z4;
        int i10 = uj2Var.readInt();
        if (z5) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i10)));
        }
        long j8 = i10;
        if (j8 <= 0) {
            if (z5) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i10);
                return;
            }
            return;
        }
        if (hashSet4.contains(Integer.valueOf(i10))) {
            if (z5) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i10);
                return;
            }
            return;
        }
        uj2Var.q(j8);
        if (mapArr[4].isEmpty()) {
            u(uj2Var, 4);
        } else if (mapArr[5].isEmpty()) {
            u(uj2Var, 5);
        }
    }

    public final void v(String str, int i, String str2) {
        HashMap[] mapArr = this.f;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (rj2) map.get(str));
        mapArr[i].remove(str);
    }

    public final void w(qj2 qj2Var) throws Throwable {
        rj2 rj2Var;
        int iF;
        HashMap map = this.f[4];
        rj2 rj2Var2 = (rj2) map.get("Compression");
        if (rj2Var2 == null) {
            o(qj2Var, map);
            return;
        }
        int iF2 = rj2Var2.f(this.h);
        if (iF2 != 1) {
            if (iF2 == 6) {
                o(qj2Var, map);
                return;
            } else if (iF2 != 7) {
                return;
            }
        }
        rj2 rj2Var3 = (rj2) map.get("BitsPerSample");
        if (rj2Var3 != null) {
            int[] iArr = (int[]) rj2Var3.h(this.h);
            int[] iArr2 = p;
            if (Arrays.equals(iArr2, iArr) || (this.d == 3 && (rj2Var = (rj2) map.get("PhotometricInterpretation")) != null && (((iF = rj2Var.f(this.h)) == 1 && Arrays.equals(iArr, q)) || (iF == 6 && Arrays.equals(iArr, iArr2))))) {
                rj2 rj2Var4 = (rj2) map.get("StripOffsets");
                rj2 rj2Var5 = (rj2) map.get("StripByteCounts");
                if (rj2Var4 == null || rj2Var5 == null) {
                    return;
                }
                long[] jArrS = a52.s(rj2Var4.h(this.h));
                long[] jArrS2 = a52.s(rj2Var5.h(this.h));
                if (jArrS == null || jArrS.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrS2 == null || jArrS2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrS.length != jArrS2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrS2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.i = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrS.length; i3++) {
                    int i4 = (int) jArrS[i3];
                    int i5 = (int) jArrS2[i3];
                    if (i3 < jArrS.length - 1 && i4 + i5 != jArrS[i3 + 1]) {
                        this.i = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        qj2Var.d(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            qj2Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.i) {
                    long j3 = jArrS[0];
                    return;
                }
                return;
            }
        }
        if (o) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void x(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.f;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = o;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        rj2 rj2Var = (rj2) mapArr[i].get("ImageLength");
        rj2 rj2Var2 = (rj2) mapArr[i].get("ImageWidth");
        rj2 rj2Var3 = (rj2) mapArr[i2].get("ImageLength");
        rj2 rj2Var4 = (rj2) mapArr[i2].get("ImageWidth");
        if (rj2Var == null || rj2Var2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (rj2Var3 == null || rj2Var4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iF = rj2Var.f(this.h);
        int iF2 = rj2Var2.f(this.h);
        int iF3 = rj2Var3.f(this.h);
        int iF4 = rj2Var4.f(this.h);
        if (iF >= iF3 || iF2 >= iF4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void y(uj2 uj2Var, int i) throws Throwable {
        rj2 rj2VarD;
        rj2 rj2VarD2;
        HashMap[] mapArr = this.f;
        rj2 rj2Var = (rj2) mapArr[i].get("DefaultCropSize");
        rj2 rj2Var2 = (rj2) mapArr[i].get("SensorTopBorder");
        rj2 rj2Var3 = (rj2) mapArr[i].get("SensorLeftBorder");
        rj2 rj2Var4 = (rj2) mapArr[i].get("SensorBottomBorder");
        rj2 rj2Var5 = (rj2) mapArr[i].get("SensorRightBorder");
        if (rj2Var != null) {
            int i2 = rj2Var.a;
            ByteOrder byteOrder = this.h;
            if (i2 == 5) {
                tj2[] tj2VarArr = (tj2[]) rj2Var.h(byteOrder);
                if (tj2VarArr == null || tj2VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(tj2VarArr));
                    return;
                } else {
                    rj2VarD = rj2.c(new tj2[]{tj2VarArr[0]}, this.h);
                    rj2VarD2 = rj2.c(new tj2[]{tj2VarArr[1]}, this.h);
                }
            } else {
                int[] iArr = (int[]) rj2Var.h(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                rj2VarD = rj2.d(iArr[0], this.h);
                rj2VarD2 = rj2.d(iArr[1], this.h);
            }
            mapArr[i].put("ImageWidth", rj2VarD);
            mapArr[i].put("ImageLength", rj2VarD2);
            return;
        }
        if (rj2Var2 != null && rj2Var3 != null && rj2Var4 != null && rj2Var5 != null) {
            int iF = rj2Var2.f(this.h);
            int iF2 = rj2Var4.f(this.h);
            int iF3 = rj2Var5.f(this.h);
            int iF4 = rj2Var3.f(this.h);
            if (iF2 <= iF || iF3 <= iF4) {
                return;
            }
            rj2 rj2VarD3 = rj2.d(iF2 - iF, this.h);
            rj2 rj2VarD4 = rj2.d(iF3 - iF4, this.h);
            mapArr[i].put("ImageLength", rj2VarD3);
            mapArr[i].put("ImageWidth", rj2VarD4);
            return;
        }
        rj2 rj2Var6 = (rj2) mapArr[i].get("ImageLength");
        rj2 rj2Var7 = (rj2) mapArr[i].get("ImageWidth");
        if (rj2Var6 == null || rj2Var7 == null) {
            rj2 rj2Var8 = (rj2) mapArr[i].get("JPEGInterchangeFormat");
            rj2 rj2Var9 = (rj2) mapArr[i].get("JPEGInterchangeFormatLength");
            if (rj2Var8 == null || rj2Var9 == null) {
                return;
            }
            int iF5 = rj2Var8.f(this.h);
            int iF6 = rj2Var8.f(this.h);
            uj2Var.q(iF5);
            byte[] bArr = new byte[iF6];
            uj2Var.readFully(bArr);
            f(new qj2(bArr), iF5, i);
        }
    }

    public final void z() throws Throwable {
        x(0, 5);
        x(0, 4);
        x(5, 4);
        HashMap[] mapArr = this.f;
        rj2 rj2Var = (rj2) mapArr[1].get("PixelXDimension");
        rj2 rj2Var2 = (rj2) mapArr[1].get("PixelYDimension");
        if (rj2Var != null && rj2Var2 != null) {
            mapArr[0].put("ImageWidth", rj2Var);
            mapArr[0].put("ImageLength", rj2Var2);
        }
        if (mapArr[4].isEmpty() && p(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!p(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        v("ThumbnailOrientation", 0, "Orientation");
        v("ThumbnailImageLength", 0, "ImageLength");
        v("ThumbnailImageWidth", 0, "ImageWidth");
        v("ThumbnailOrientation", 5, "Orientation");
        v("ThumbnailImageLength", 5, "ImageLength");
        v("ThumbnailImageWidth", 5, "ImageWidth");
        v("Orientation", 4, "ThumbnailOrientation");
        v("ImageLength", 4, "ThumbnailImageLength");
        v("ImageWidth", 4, "ThumbnailImageWidth");
    }
}
