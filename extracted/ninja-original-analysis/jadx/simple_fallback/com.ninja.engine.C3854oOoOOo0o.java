package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3854oOoOOo0o {
    public static final String OooOo = "ImageWidth";
    public static final String OooOo0O = "ExifInterface";
    public static final boolean OooOo0o = false;
    public static final String OooOoO = "BitsPerSample";
    public static final String OooOoO0 = "ImageLength";
    public static final String OooOoOO = "Compression";
    public static final String OooOoo = "Orientation";
    public static final String OooOoo0 = "PhotometricInterpretation";
    public static final String OooOooO = "SamplesPerPixel";
    public static final String OooOooo = "PlanarConfiguration";
    public static final String Oooo = "TransferFunction";
    public static final String Oooo0 = "YResolution";
    public static final String Oooo000 = "YCbCrSubSampling";
    public static final String Oooo00O = "YCbCrPositioning";
    public static final String Oooo00o = "XResolution";
    public static final String Oooo0O0 = "ResolutionUnit";
    public static final String Oooo0OO = "StripOffsets";
    public static final String Oooo0o = "StripByteCounts";
    public static final String Oooo0o0 = "RowsPerStrip";
    public static final String Oooo0oO = "JPEGInterchangeFormat";
    public static final String Oooo0oo = "JPEGInterchangeFormatLength";
    public static final String OoooO = "ReferenceBlackWhite";
    public static final String OoooO0 = "PrimaryChromaticities";
    public static final String OoooO00 = "WhitePoint";
    public static final String OoooO0O = "YCbCrCoefficients";
    public static final String OoooOO0 = "DateTime";
    public static final String OoooOOO = "Make";
    public static final String OoooOOo = "Model";
    public static final String OoooOo0 = "Software";
    public static final String OoooOoO = "Artist";
    public static final String OoooOoo = "Copyright";
    public static final String Ooooo00 = "ExifVersion";
    public static final String Ooooo0o = "FlashpixVersion";
    public static final String OooooO0 = "ColorSpace";
    public static final String OooooOO = "Gamma";
    public static final String OooooOo = "PixelXDimension";
    public static final String Oooooo = "ComponentsConfiguration";
    public static final String Oooooo0 = "PixelYDimension";
    public static final String OoooooO = "CompressedBitsPerPixel";
    public static final String Ooooooo = "MakerNote";
    public static SimpleDateFormat o0 = null;
    public static final String o00 = "Xmp";
    public static final String o000 = "DeviceSettingDescription";
    public static final String o0000 = "Flash";
    public static final String o00000 = "ISOSpeedLatitudezzz";
    public static final String o000000 = "RecommendedExposureIndex";
    public static final String o000000O = "ISOSpeed";
    public static final String o000000o = "ISOSpeedLatitudeyyy";
    public static final String o00000O = "ApertureValue";
    public static final String o00000O0 = "ShutterSpeedValue";
    public static final String o00000OO = "BrightnessValue";
    public static final String o00000Oo = "ExposureBiasValue";
    public static final String o00000o0 = "MaxApertureValue";
    public static final String o00000oO = "MeteringMode";
    public static final String o00000oo = "LightSource";
    public static final String o0000O = "FocalPlaneResolutionUnit";
    public static final String o0000O0 = "SpatialFrequencyResponse";
    public static final String o0000O00 = "SubjectArea";
    public static final String o0000O0O = "FocalPlaneXResolution";
    public static final String o0000OO = "ExposureIndex";
    public static final String o0000OO0 = "SubjectLocation";
    public static final String o0000OOO = "SensingMethod";
    public static final String o0000OOo = "FileSource";
    public static final String o0000Oo = "CFAPattern";
    public static final String o0000Oo0 = "SceneType";
    public static final String o0000OoO = "CustomRendered";
    public static final String o0000Ooo = "SubjectDistance";
    public static final String o0000o = "FocalLengthIn35mmFilm";
    public static final String o0000o0 = "ExposureMode";
    public static final String o0000o0O = "WhiteBalance";
    public static final String o0000o0o = "DigitalZoomRatio";
    public static final String o0000oO = "FlashEnergy";
    public static final String o0000oO0 = "SceneCaptureType";
    public static final String o0000oOO = "GainControl";
    public static final String o0000oOo = "Contrast";
    public static final String o0000oo = "FocalLength";
    public static final String o0000oo0 = "Saturation";
    public static final String o0000ooO = "Sharpness";
    public static final String o000O = "GPSAltitude";
    public static final String o000O0 = "LensSerialNumber";
    public static final String o000O00 = "LensMake";
    public static final String o000O000 = "SubjectDistanceRange";
    public static final String o000O00O = "LensModel";
    public static final String o000O0O = "BodySerialNumber";
    public static final String o000O0O0 = "GPSLatitude";
    public static final String o000O0Oo = "GPSVersionID";

    @Deprecated
    public static final String o000O0o = "CameraOwnerName";
    public static final String o000O0o0 = "GPSLongitudeRef";
    public static final String o000O0oO = "GPSLongitude";
    public static final String o000O0oo = "GPSAltitudeRef";
    public static final String o000OO = "FocalPlaneYResolution";
    public static final String o000OO00 = "GPSTimeStamp";
    public static final String o000OO0O = "GPSLatitudeRef";
    public static final String o000OO0o = "GPSStatus";
    public static final String o000OOO = "GPSMeasureMode";
    public static final String o000OOo = "StandardOutputSensitivity";
    public static final String o000OOo0 = "GPSDOP";
    public static final String o000OOoO = "GPSSpeedRef";
    public static final String o000Oo = "GPSImgDirectionRef";
    public static final String o000Oo0 = "LensSpecification";
    public static final String o000Oo00 = "GPSSpeed";
    public static final String o000Oo0O = "GPSTrackRef";
    public static final String o000Oo0o = "GPSTrack";
    public static final String o000OoO = "ImageUniqueID";
    public static final String o000OoOO = "GPSImgDirection";
    public static final String o000OoOo = "GPSMapDatum";
    public static final String o000Ooo = "CameraOwnerName";
    public static final String o000Ooo0 = "GPSDestLatitudeRef";
    public static final String o000OooO = "GPSDestLatitude";
    public static final String o000Oooo = "GPSDestLongitudeRef";
    public static final String o000o00 = "GPSDestBearingRef";
    public static final String o000o000 = "GPSDestLongitude";
    public static final String o000o00O = "GPSDestBearing";
    public static final String o000o00o = "GPSDestDistanceRef";
    public static final String o000o0O = "GPSAreaInformation";
    public static final String o000o0O0 = "GPSProcessingMethod";
    public static final String o000o0OO = "GPSDateStamp";
    public static final String o000o0Oo = "GPSDifferential";
    public static final String o000o0o = "InteroperabilityIndex";
    public static final String o000o0o0 = "GPSHPositioningError";
    public static final String o000o0oO = "ThumbnailImageLength";
    public static final String o000o0oo = "ThumbnailImageWidth";
    public static final String o000oOoO = "ImageDescription";

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.OooOOoo})
    public static final String o000oOoo = "ThumbnailOrientation";
    public static final String o000oo = "PreviewImageLength";
    public static final String o000oo0 = "DefaultCropSize";
    public static final String o000oo00 = "DNGVersion";
    public static final String o000oo0O = "ThumbnailImage";
    public static final String o000oo0o = "PreviewImageStart";
    public static final String o000ooO = "SensorBottomBorder";
    public static final String o000ooO0 = "AspectFrame";
    public static final String o000ooOO = "SensorLeftBorder";
    public static final String o000ooo = "SensorTopBorder";
    public static final String o000ooo0 = "SensorRightBorder";
    public static final String o000oooO = "ISO";
    public static final String o000oooo = "JpgFromRaw";
    public static final short o00O = 4;
    public static final int o00O0 = 5;
    public static final String o00O00 = "SubIFDPointer";
    public static final String o00O000 = "GPSInfoIFDPointer";
    public static final String o00O0000 = "NewSubfileType";
    public static final String o00O000o = "InteroperabilityIFDPointer";
    public static final String o00O00O = "CameraSettingsIFDPointer";
    public static final int o00O00OO = 512;
    public static final int o00O00Oo = 0;
    public static final int o00O00o = 2;
    public static final int o00O00o0 = 1;
    public static final int o00O00oO = 3;
    public static final String o00O0O = "DateTimeOriginal";
    public static final int o00O0O0 = 7;
    public static final int o00O0O00 = 6;
    public static final int o00O0O0O = 8;
    public static final List<Integer> o00O0O0o = null;
    public static final short o00O0OO = 2;
    public static final List<Integer> o00O0OO0 = null;
    public static final short o00O0OOO = 1;
    public static final short o00O0OOo = 2;
    public static final int o00O0Oo = 1;
    public static final short o00O0Oo0 = 2;
    public static final int o00O0OoO = 65535;
    public static final short o00O0Ooo = 0;
    public static final short o00O0o = 6;
    public static final short o00O0o0 = 3;
    public static final short o00O0o00 = 1;
    public static final short o00O0o0O = 4;
    public static final short o00O0o0o = 5;
    public static final short o00O0oO = 7;
    public static final short o00O0oOO = 8;
    public static final short o00O0oOo = 0;
    public static final short o00O0oo = 2;
    public static final short o00O0oo0 = 1;
    public static final short o00O0ooo = 3;
    public static final short o00OO = 1;
    public static final short o00OO0 = 0;
    public static final short o00OO000 = 5;
    public static final short o00OO00O = 6;
    public static final short o00OO00o = 7;
    public static final short o00OO0O = 2;
    public static final short o00OO0O0 = 1;
    public static final short o00OO0OO = 3;
    public static final short o00OO0o = 5;
    public static final short o00OO0o0 = 4;
    public static final short o00OO0oO = 6;
    public static final short o00OO0oo = 255;
    public static final short o00OOO = 10;
    public static final short o00OOO0 = 3;
    public static final short o00OOO00 = 2;
    public static final short o00OOO0O = 4;
    public static final short o00OOOO = 12;
    public static final short o00OOOO0 = 11;
    public static final short o00OOOOo = 13;
    public static final short o00OOOo = 16;
    public static final short o00OOOo0 = 15;
    public static final short o00OOOoO = 17;
    public static final short o00OOoo = 18;
    public static final short o00OOooO = 19;
    public static final short o00OOooo = 20;
    public static final short o00Oo = 64;
    public static final String o00Oo0 = "DateTimeDigitized";
    public static final short o00Oo00 = 23;
    public static final short o00Oo000 = 22;
    public static final short o00Oo00o = 24;
    public static final short o00Oo0O = 1;
    public static final short o00Oo0O0 = 255;
    public static final short o00Oo0Oo = 4;
    public static final short o00Oo0o = 8;
    public static final short o00Oo0o0 = 6;
    public static final short o00Oo0oO = 16;
    public static final short o00Oo0oo = 24;
    public static final short o00OoO = 4;
    public static final short o00OoO0 = 2;
    public static final short o00OoO00 = 1;
    public static final short o00OoO0o = 3;
    public static final short o00OoOO = 7;
    public static final short o00OoOO0 = 5;
    public static final short o00OoOOO = 8;
    public static final short o00OoOOo = 0;
    public static final short o00OoOo = 2;
    public static final short o00OoOo0 = 1;
    public static final short o00OoOoO = 21;
    public static final short o00OoOoo = 3;
    public static final String o00Ooo = "OffsetTime";
    public static final short o00Ooo0 = 0;
    public static final short o00Ooo00 = 1;
    public static final short o00Ooo0O = 1;
    public static final short o00Ooo0o = 0;
    public static final short o00OooO = 2;
    public static final short o00OooO0 = 1;

    @Deprecated
    public static final int o00OooOO = 0;

    @Deprecated
    public static final int o00OooOo = 1;
    public static final short o00OoooO = 1;
    public static final short o00Ooooo = 0;
    public static final String o00o = "M";
    public static final short o00o0 = 0;
    public static final short o00o00 = 2;
    public static final short o00o000 = 2;
    public static final short o00o0000 = 1;
    public static final short o00o000O = 3;
    public static final short o00o000o = 0;
    public static final short o00o00O0 = 3;
    public static final short o00o00Oo = 4;
    public static final short o00o00o = 1;
    public static final short o00o00o0 = 0;
    public static final short o00o00oO = 2;
    public static final short o00o00oo = 0;
    public static final String o00o0O = "OffsetTimeOriginal";
    public static final short o00o0O0 = 0;
    public static final short o00o0O00 = 0;
    public static final short o00o0O0O = 1;
    public static final short o00o0OO = 0;
    public static final short o00o0OO0 = 2;
    public static final short o00o0OOO = 1;
    public static final short o00o0OOo = 2;
    public static final String o00o0Oo = "N";
    public static final short o00o0Oo0 = 3;
    public static final String o00o0OoO = "S";
    public static final String o00o0Ooo = "E";
    public static final String o00o0o = "A";
    public static final String o00o0o00 = "W";
    public static final short o00o0o0O = 0;
    public static final short o00o0o0o = 1;
    public static final String o00o0oO = "2";
    public static final String o00o0oO0 = "V";
    public static final String o00o0oOO = "3";
    public static final String o00o0oOo = "K";
    public static final String o00o0oo = "N";
    public static final String o00o0oo0 = "M";
    public static final String o00o0ooo = "T";
    public static final int o00oO0 = 1;
    public static final String o00oO000 = "M";
    public static final String o00oO00O = "N";
    public static final short o00oO00o = 0;
    public static final String o00oO0O = "SubSecTimeDigitized";
    public static final int o00oO0O0 = 2;
    public static final String o00oO0o = "SubSecTimeOriginal";
    public static final int o00oOO = 8;
    public static final int o00oOOO0 = 32773;
    public static final int o00oOOOO = 34892;
    public static final int[] o00oOOOo = null;
    public static final short o00oOOo = 2;
    public static final int[] o00oOOo0 = null;
    public static final int[] o00oOOoO = null;
    public static final short o00oOo = 1;
    public static final int o00oOo00 = 0;
    public static final int o00oOo0O = 2;
    public static final int o00oOo0o = 6;
    public static final int o00oOoO = 1;
    public static final int o00oOoO0 = 0;
    public static final int o00oOoOO = 0;
    public static final int o00oOoOo = 1;
    public static final String o00oOoo = "ExifIFDPointer";
    public static final int o00oOoo0 = 5000;
    public static final int o00oOooO = 1;
    public static final byte[] o00oOooo = null;
    public static final int o00oo = 12;
    public static final int o00oo0 = 84;
    public static final String o00oo000 = "K";
    public static final String o00oo00O = "FUJIFILMCCD-RAW";
    public static final byte[] o00oo0O = null;
    public static final byte[] o00oo0O0 = null;
    public static final byte[] o00oo0OO = null;
    public static final short o00oo0Oo = 20306;
    public static final byte[] o00oo0o = null;
    public static final short o00oo0o0 = 21330;
    public static final byte[] o00oo0oO = null;
    public static final byte[] o00ooO = null;
    public static final String o00ooO0 = "PENTAX";
    public static final short o00ooO00 = 85;
    public static final int o00ooO0O = 6;
    public static final byte[] o00ooO0o = null;
    public static final byte[] o00ooOO = null;
    public static final byte[] o00ooOO0 = null;
    public static final int o00ooOOo = 4;
    public static final byte[] o00ooOo = null;
    public static final int o00ooOo0 = 4;
    public static final byte[] o00ooOoO = null;
    public static final int o00ooOoo = 4;
    public static final String o00ooo = "OffsetTimeDigitized";
    public static final byte[] o00ooo0 = null;
    public static final byte[] o00ooo00 = null;
    public static final byte o00ooo0O = 47;
    public static final byte[] o00ooo0o = null;
    public static final byte[] o00oooO = null;
    public static final byte[] o00oooOO = null;
    public static final byte[] o00oooOo = null;
    public static final int o00oooo = 10;
    public static final byte[] o00oooo0 = null;
    public static final int o00ooooO = 4;
    public static final int o00ooooo = 4;
    public static final int o0O00 = 8;
    public static final byte o0O000 = 42;
    public static SimpleDateFormat o0O00000 = null;
    public static final short o0O0000O = 18761;
    public static final short o0O0000o = 19789;
    public static final int o0O000O = 8;
    public static final int o0O000Oo = 2;
    public static final int o0O000o = 5;
    public static final int o0O000o0 = 4;
    public static final int o0O000oo = 7;
    public static final int o0O00O = 12;
    public static final int o0O00O0 = 9;
    public static final int o0O00O0o = 11;
    public static final int o0O00OO = 13;
    public static final int o0O00OOO = 8192;
    public static final String[] o0O00Oo = null;
    public static final byte[] o0O00OoO = null;
    public static final OooO0o[] o0O00Ooo = null;
    public static final OooO0o[] o0O00o = null;
    public static final short o0O00o0 = 0;
    public static final OooO0o[] o0O00o00 = null;
    public static final OooO0o[] o0O00o0O = null;
    public static final OooO0o[] o0O00o0o = null;
    public static final OooO0o o0O00oO0 = null;
    public static final String o0O0O00 = "SensitivityType";
    public static final OooO0o[] o0O0O0O = null;
    public static final OooO0o[] o0O0O0Oo = null;
    public static final int o0O0O0o = 1;
    public static final int o0O0O0o0 = 0;
    public static final int o0O0O0oO = 2;
    public static final int o0O0O0oo = 3;
    public static final int o0O0OO = 7;
    public static final int o0O0OO0 = 5;
    public static final int o0O0OO0O = 6;
    public static final int o0O0OOO = 9;
    public static final int o0O0OOO0 = 8;
    public static final OooO0o[][] o0O0OOOo = null;
    public static final OooO0o[] o0O0OOo = null;
    public static final HashMap<Integer, OooO0o>[] o0O0OOoO = null;
    public static final HashMap<String, OooO0o>[] o0O0OOoo = null;
    public static final byte[] o0O0Oo = null;
    public static final HashMap<Integer, Integer> o0O0Oo0 = null;
    public static final Charset o0O0Oo0O = null;
    public static final byte[] o0O0Oo0o = null;
    public static final byte o0O0OoO = -63;
    public static final byte o0O0OoO0 = -40;
    public static final byte o0O0OoOo = -62;
    public static final byte o0O0Ooo = -59;
    public static final byte o0O0Ooo0 = -61;
    public static final byte o0O0OooO = -58;
    public static final byte o0O0Oooo = -1;
    public static final int o0O0o = 8;
    public static final byte o0O0o0 = -51;
    public static final byte o0O0o00 = -55;
    public static final byte o0O0o000 = -57;
    public static final byte o0O0o00O = -54;
    public static final byte o0O0o00o = -53;
    public static final byte o0O0o0O = -50;
    public static final byte o0O0o0OO = -49;
    public static final byte o0O0o0Oo = -38;
    public static final byte o0O0o0o = -2;
    public static final byte o0O0o0o0 = -31;
    public static final int o0O0o0oO = 0;
    public static final int o0O0o0oo = 1;
    public static final int o0O0oO = 7;
    public static final int o0O0oO0 = 4;
    public static final int o0O0oO0O = 5;
    public static final int o0O0oO0o = 6;
    public static final int o0O0oOO = 9;
    public static final int o0O0oOO0 = 8;
    public static final int o0O0oOOO = 11;
    public static final int o0O0oOo = 14;
    public static final int o0O0oOo0 = 12;
    public static final Pattern o0O0oOoO = null;
    public static final Pattern o0O0oOoo = null;
    public static final Pattern o0O0oo = null;
    public static final Pattern o0O0oo0 = null;
    public static final int o0O0oo00 = 10;
    public static final int o0O0oo0O = 2;
    public static final OooO0o[] o0O0oo0o = null;
    public static final String o0O0ooO = "SubfileType";
    public static final int o0O0ooO0 = 19;
    public static final String o0OO00O = "PhotographicSensitivity";
    public static final String o0OOO0o = "SpectralSensitivity";

    @Deprecated
    public static final String o0Oo0oo = "ISOSpeedRatings";
    public static final int o0OoO00O = 10;
    public static final String o0OoO0o = "GPSSatellites";
    public static final String o0OoOo0 = "UserComment";
    public static final int o0OoOoOO = 3;
    public static final int o0OoOoOo = 1;
    public static final HashSet<String> o0OooO0 = null;
    public static final short o0o0Oo = 9;
    public static final OooO0o[] o0oO0O0o = null;
    public static final int[] o0oO0Ooo = null;
    public static final short o0oOO = 32;
    public static final int o0oOOo = 6;
    public static final byte o0oOo0O0 = -39;
    public static final int o0ooO = 4;
    public static final int o0ooOO = 7;
    public static final String o0ooOO0 = "ExposureTime";
    public static final String o0ooOOo = "FNumber";
    public static final String o0ooOoO = "ExposureProgram";
    public static final int o0ooOoOO = 6;
    public static final String oOO00O = "ImageProcessingIFDPointer";
    public static final short oOooo0o = 14;
    public static final String oo000o = "SubSecTime";
    public static final int oo00o = 4;
    public static final short oo00oO = 1;
    public static final short oo0O = 0;
    public static final byte oo0OOoo = -64;
    public static final short oo0o0O0 = 1;
    public static final String oo0o0Oo = "OECF";
    public static final short oo0oOO0 = 3;
    public static final int oo0oOOo = 13;
    public static final String ooOO = "RelatedSoundFile";
    public static final int oooOO0 = 3;
    public static final String oooo00o = "GPSDestDistance";
    public boolean OooO;
    public String OooO00o;
    public FileDescriptor OooO0O0;
    public AssetManager.AssetInputStream OooO0OO;
    public int OooO0Oo;
    public final HashMap<String, C3855OooO0Oo>[] OooO0o;
    public boolean OooO0o0;
    public Set<Integer> OooO0oO;
    public ByteOrder OooO0oo;
    public boolean OooOO0;
    public boolean OooOO0O;
    public int OooOO0o;
    public byte[] OooOOO;
    public int OooOOO0;
    public int OooOOOO;
    public int OooOOOo;
    public int OooOOo;
    public int OooOOo0;
    public int OooOOoo;
    public boolean OooOo0;
    public boolean OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO */
    public static class OooO extends OooO0O0 {
        public OooO(InputStream r2) throws IOException {
            super(r2);
            if (r2.markSupported() == false) goto L7;
            this.OooOOoo.mark(Integer.MAX_VALUE);
            return;
        L7:
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }

        public void OooO0o0(long r5) throws IOException {
            int r0 = this.OooOo0;
            if (r0 <= r5) goto L5;
            this.OooOo0 = 0;
            this.OooOOoo.reset();
        L6:
            OooO0Oo((int) r5);
            return;
        L5:
            r5 = r5 - ((long) r0);
            goto L6
        }

        public OooO(byte[] r2) throws IOException {
            super(r2);
            this.OooOOoo.mark(Integer.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO00o */
    public class OooO00o extends MediaDataSource {
        public long OooOOoo;
        public final /* synthetic */ C3854oOoOOo0o OooOo0;
        public final /* synthetic */ OooO OooOo00;

        public OooO00o(C3854oOoOOo0o r1, OooO r2) {
            this.OooOo0 = r1;
            this.OooOo00 = r2;
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long r7, byte[] r9, int r10, int r11) throws IOException {
            if (r11 != 0) goto L6;
            return 0;
        L6:
            if (r7 >= 0) goto L26;
            return -1;
        L26:
            long r3 = this.OooOOoo;     // Catch: IOException -> L25
            if (r3 == r7) goto L17;
            if (r3 >= 0) goto L13;
        L15:
            this.OooOo00.OooO0o0(r7);     // Catch: IOException -> L25
            this.OooOOoo = r7;     // Catch: IOException -> L25
            goto L17
        L13:
            if (r7 < (r3 + ((long) this.OooOo00.available()))) goto L15;
            return -1;
        L17:
            if (r11 <= this.OooOo00.available()) goto L19;
            r11 = this.OooOo00.available();     // Catch: IOException -> L25
        L19:
            int r8 = this.OooOo00.read(r9, r10, r11);     // Catch: IOException -> L25
            if (r8 < 0) goto L23;
            this.OooOOoo += (long) r8;     // Catch: IOException -> L25
            return r8;
        L23:
            this.OooOOoo = -1;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0O0 */
    public static class OooO0O0 extends InputStream implements DataInput {
        public static final ByteOrder OooOo = null;
        public static final ByteOrder OooOo0o = null;
        public final DataInputStream OooOOoo;
        public int OooOo0;
        public ByteOrder OooOo00;
        public byte[] OooOo0O;

        static {
            OooOo0o = ByteOrder.LITTLE_ENDIAN;
            OooOo = ByteOrder.BIG_ENDIAN;
        }

        public OooO0O0(InputStream r2) throws IOException {
            this(r2, ByteOrder.BIG_ENDIAN);
        }

        public int OooO00o() {
            return this.OooOo0;
        }

        public long OooO0O0() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        public void OooO0OO(ByteOrder r1) {
            this.OooOo00 = r1;
        }

        public void OooO0Oo(int r7) throws IOException {
            int r1 = 0;
        L3:
            if (r1 >= r7) goto L15;
            int r3 = r7 - r1;
            int r2 = (int) this.OooOOoo.skip(r3);
            if (r2 > 0) goto L14;
            if (this.OooOo0O != null) goto L9;
            this.OooOo0O = new byte[8192];
        L9:
            r2 = this.OooOOoo.read(this.OooOo0O, 0, Math.min(8192, r3));
            if (r2 != (-1)) goto L14;
            throw new EOFException("Reached EOF while skipping " + r7 + " bytes.");
        L14:
            r1 = r1 + r2;
            goto L3
        L15:
            this.OooOo0 += r1;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.OooOOoo.available();
        }

        @Override // java.io.InputStream
        public void mark(int r2) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.OooOo0++;
            return this.OooOOoo.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.OooOo0++;
            return this.OooOOoo.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.OooOo0++;
            int r0 = this.OooOOoo.read();
            if (r0 < 0) goto L7;
            return (byte) r0;
        L7:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.OooOo0 += 2;
            return this.OooOOoo.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] r3) throws IOException {
            this.OooOo0 += r3.length;
            this.OooOOoo.readFully(r3);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.OooOo0 += 4;
            int r0 = this.OooOOoo.read();
            int r1 = this.OooOOoo.read();
            int r2 = this.OooOOoo.read();
            int r3 = this.OooOOoo.read();
            if ((((r0 | r1) | r2) | r3) < 0) goto L15;
            ByteOrder r4 = this.OooOo00;
            if (r4 != OooOo0o) goto L9;
            return (((r3 << 24) + (r2 << 16)) + (r1 << 8)) + r0;
        L9:
            if (r4 != OooOo) goto L13;
            return (((r0 << 24) + (r1 << 16)) + (r2 << 8)) + r3;
        L13:
            throw new IOException("Invalid byte order: " + this.OooOo00);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.OooOo0 += 8;
            int r1 = this.OooOOoo.read();
            int r3 = this.OooOOoo.read();
            int r4 = this.OooOOoo.read();
            int r5 = this.OooOOoo.read();
            int r6 = this.OooOOoo.read();
            int r7 = this.OooOOoo.read();
            int r8 = this.OooOOoo.read();
            int r9 = this.OooOOoo.read();
            if ((((((((r1 | r3) | r4) | r5) | r6) | r7) | r8) | r9) < 0) goto L15;
            ByteOrder r10 = this.OooOo00;
            if (r10 != OooOo0o) goto L9;
            return (((((((((long) r9) << 56) + (((long) r8) << 48)) + (((long) r7) << 40)) + (((long) r6) << 32)) + (((long) r5) << 24)) + (((long) r4) << 16)) + (((long) r3) << 8)) + ((long) r1);
        L9:
            if (r10 != OooOo) goto L13;
            return (((((((((long) r1) << 56) + (((long) r3) << 48)) + (((long) r4) << 40)) + (((long) r5) << 32)) + (((long) r6) << 24)) + (((long) r7) << 16)) + (((long) r8) << 8)) + ((long) r9);
        L13:
            throw new IOException("Invalid byte order: " + this.OooOo00);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.OooOo0 += 2;
            int r0 = this.OooOOoo.read();
            int r1 = this.OooOOoo.read();
            if ((r0 | r1) < 0) goto L15;
            ByteOrder r2 = this.OooOo00;
            if (r2 != OooOo0o) goto L9;
            return (short) ((r1 << 8) + r0);
        L9:
            if (r2 != OooOo) goto L13;
            return (short) ((r0 << 8) + r1);
        L13:
            throw new IOException("Invalid byte order: " + this.OooOo00);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.OooOo0 += 2;
            return this.OooOOoo.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.OooOo0++;
            return this.OooOOoo.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.OooOo0 += 2;
            int r0 = this.OooOOoo.read();
            int r1 = this.OooOOoo.read();
            if ((r0 | r1) < 0) goto L15;
            ByteOrder r2 = this.OooOo00;
            if (r2 != OooOo0o) goto L9;
            return (r1 << 8) + r0;
        L9:
            if (r2 != OooOo) goto L13;
            return (r0 << 8) + r1;
        L13:
            throw new IOException("Invalid byte order: " + this.OooOo00);
        L15:
            throw new EOFException();
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int r2) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public OooO0O0(InputStream r2, ByteOrder r3) throws IOException {
            this.OooOo00 = ByteOrder.BIG_ENDIAN;
            DataInputStream r0 = new DataInputStream(r2);
            this.OooOOoo = r0;
            r0.mark(0);
            this.OooOo0 = 0;
            this.OooOo00 = r3;
        }

        @Override // java.io.InputStream
        public int read(byte[] r2, int r3, int r4) throws IOException {
            int r5 = this.OooOOoo.read(r2, r3, r4);
            this.OooOo0 += r5;
            return r5;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] r2, int r3, int r4) throws IOException {
            this.OooOo0 += r4;
            this.OooOOoo.readFully(r2, r3, r4);
        }

        public OooO0O0(byte[] r2) throws IOException {
            this(new ByteArrayInputStream(r2), ByteOrder.BIG_ENDIAN);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0OO */
    public static class OooO0OO extends FilterOutputStream {
        public final OutputStream OooOOoo;
        public ByteOrder OooOo00;

        public OooO0OO(OutputStream r1, ByteOrder r2) {
            super(r1);
            this.OooOOoo = r1;
            this.OooOo00 = r2;
        }

        public void OooO00o(ByteOrder r1) {
            this.OooOo00 = r1;
        }

        public void OooO0O0(int r2) throws IOException {
            this.OooOOoo.write(r2);
        }

        public void OooO0OO(int r3) throws IOException {
            ByteOrder r0 = this.OooOo00;
            if (r0 != ByteOrder.LITTLE_ENDIAN) goto L7;
            this.OooOOoo.write(r3 & 255);
            this.OooOOoo.write((r3 >>> 8) & 255);
            this.OooOOoo.write((r3 >>> 16) & 255);
            OutputStream r1 = this.OooOOoo;
            r3 = r3 >>> 24;
        L5:
            r1.write(r3 & 255);
            return;
        L7:
            if (r0 != ByteOrder.BIG_ENDIAN) goto L10;
            this.OooOOoo.write((r3 >>> 24) & 255);
            this.OooOOoo.write((r3 >>> 16) & 255);
            this.OooOOoo.write((r3 >>> 8) & 255);
            r1 = this.OooOOoo;
            goto L5
        }

        public void OooO0Oo(short r3) throws IOException {
            ByteOrder r0 = this.OooOo00;
            if (r0 != ByteOrder.LITTLE_ENDIAN) goto L7;
            this.OooOOoo.write(r3 & 255);
            OutputStream r1 = this.OooOOoo;
            int r4 = r3 >>> 8;
        L5:
            r1.write(r4 & 255);
            return;
        L7:
            if (r0 != ByteOrder.BIG_ENDIAN) goto L10;
            this.OooOOoo.write((r3 >>> 8) & 255);
            r1 = this.OooOOoo;
            r4 = r3;
            goto L5
        }

        public void OooO0o0(long r1) throws IOException {
            OooO0OO((int) r1);
        }

        public void OooO0oo(int r1) throws IOException {
            OooO0Oo((short) r1);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] r2) throws IOException {
            this.OooOOoo.write(r2);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] r2, int r3, int r4) throws IOException {
            this.OooOOoo.write(r2, r3, r4);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0Oo, reason: case insensitive filesystem */
    public static class C3855OooO0Oo {
        public static final long OooO0o0 = -1;
        public final int OooO00o;
        public final int OooO0O0;
        public final long OooO0OO;
        public final byte[] OooO0Oo;

        public C3855OooO0Oo(int r1, int r2, long r3, byte[] r5) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
            this.OooO0OO = r3;
            this.OooO0Oo = r5;
        }

        public static C3855OooO0Oo OooO(long r2, ByteOrder r4) {
            return OooOO0(new long[]{r2}, r4);
        }

        public static C3855OooO0Oo OooO00o(String r5) {
            if (r5.length() == 1) goto L5;
        L10:
            byte[] r6 = r5.getBytes(C3854oOoOOo0o.o0O0Oo0O);
            return new C3855OooO0Oo(1, r6.length, r6);
        L5:
            if (r5.charAt(0) < '0') goto L10;
            if (r5.charAt(0) > '1') goto L10;
            return new C3855OooO0Oo(1, 1, new byte[]{(byte) (r5.charAt(0) - '0')});
        }

        public static C3855OooO0Oo OooO0O0(double r2, ByteOrder r4) {
            return OooO0OO(new double[]{r2}, r4);
        }

        public static C3855OooO0Oo OooO0OO(double[] r5, ByteOrder r6) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[12] * r5.length]);
            r0.order(r6);
            int r7 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r7) goto L6;
            r0.putDouble(r5[r2]);
            r2 = r2 + 1;
            goto L3
        L6:
            return new C3855OooO0Oo(12, r5.length, r0.array());
        }

        public static C3855OooO0Oo OooO0Oo(int r0, ByteOrder r1) {
            return OooO0o0(new int[]{r0}, r1);
        }

        public static C3855OooO0Oo OooO0o(C3858OooO0oo r2, ByteOrder r3) {
            return OooO0oO(new C3858OooO0oo[]{r2}, r3);
        }

        public static C3855OooO0Oo OooO0o0(int[] r4, ByteOrder r5) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[9] * r4.length]);
            r0.order(r5);
            int r6 = r4.length;
            int r2 = 0;
        L3:
            if (r2 >= r6) goto L6;
            r0.putInt(r4[r2]);
            r2 = r2 + 1;
            goto L3
        L6:
            return new C3855OooO0Oo(9, r4.length, r0.array());
        }

        public static C3855OooO0Oo OooO0oO(C3858OooO0oo[] r6, ByteOrder r7) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[10] * r6.length]);
            r0.order(r7);
            int r8 = r6.length;
            int r2 = 0;
        L3:
            if (r2 >= r8) goto L6;
            C3858OooO0oo r3 = r6[r2];
            r0.putInt((int) r3.OooO00o);
            r0.putInt((int) r3.OooO0O0);
            r2 = r2 + 1;
            goto L3
        L6:
            return new C3855OooO0Oo(10, r6.length, r0.array());
        }

        public static C3855OooO0Oo OooO0oo(String r3) {
            byte[] r4 = (r3 + 0).getBytes(C3854oOoOOo0o.o0O0Oo0O);
            return new C3855OooO0Oo(2, r4.length, r4);
        }

        public static C3855OooO0Oo OooOO0(long[] r5, ByteOrder r6) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[4] * r5.length]);
            r0.order(r6);
            int r7 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r7) goto L6;
            r0.putInt((int) r5[r2]);
            r2 = r2 + 1;
            goto L3
        L6:
            return new C3855OooO0Oo(4, r5.length, r0.array());
        }

        public static C3855OooO0Oo OooOO0O(C3858OooO0oo r2, ByteOrder r3) {
            return OooOO0o(new C3858OooO0oo[]{r2}, r3);
        }

        public static C3855OooO0Oo OooOO0o(C3858OooO0oo[] r6, ByteOrder r7) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[5] * r6.length]);
            r0.order(r7);
            int r8 = r6.length;
            int r2 = 0;
        L3:
            if (r2 >= r8) goto L6;
            C3858OooO0oo r3 = r6[r2];
            r0.putInt((int) r3.OooO00o);
            r0.putInt((int) r3.OooO0O0);
            r2 = r2 + 1;
            goto L3
        L6:
            return new C3855OooO0Oo(5, r6.length, r0.array());
        }

        public static C3855OooO0Oo OooOOO(int[] r4, ByteOrder r5) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[3] * r4.length]);
            r0.order(r5);
            int r6 = r4.length;
            int r2 = 0;
        L3:
            if (r2 >= r6) goto L6;
            r0.putShort((short) r4[r2]);
            r2 = r2 + 1;
            goto L3
        L6:
            return new C3855OooO0Oo(3, r4.length, r0.array());
        }

        public static C3855OooO0Oo OooOOO0(int r0, ByteOrder r1) {
            return OooOOO(new int[]{r0}, r1);
        }

        public double OooOOOO(ByteOrder r5) {
            Object r6 = OooOOo(r5);
            if (r6 == null) goto L43;
            if ((r6 instanceof String) == false) goto L9;
            return Double.parseDouble((String) r6);
        L9:
            if ((r6 instanceof long[]) == false) goto L17;
            long[] r7 = (long[]) r6;
            if (r7.length != 1) goto L15;
            return r7[0];
        L15:
            throw new NumberFormatException("There are more than one component");
        L17:
            if ((r6 instanceof int[]) == false) goto L25;
            int[] r8 = (int[]) r6;
            if (r8.length != 1) goto L23;
            return r8[0];
        L23:
            throw new NumberFormatException("There are more than one component");
        L25:
            if ((r6 instanceof double[]) == false) goto L33;
            double[] r9 = (double[]) r6;
            if (r9.length != 1) goto L31;
            return r9[0];
        L31:
            throw new NumberFormatException("There are more than one component");
        L33:
            if ((r6 instanceof C3858OooO0oo[]) == false) goto L41;
            C3858OooO0oo[] r10 = (C3858OooO0oo[]) r6;
            if (r10.length != 1) goto L39;
            return r10[0].OooO00o();
        L39:
            throw new NumberFormatException("There are more than one component");
        L41:
            throw new NumberFormatException("Couldn't find a double value");
        L43:
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        public int OooOOOo(ByteOrder r5) {
            Object r6 = OooOOo(r5);
            if (r6 == null) goto L27;
            if ((r6 instanceof String) == false) goto L9;
            return Integer.parseInt((String) r6);
        L9:
            if ((r6 instanceof long[]) == false) goto L17;
            long[] r7 = (long[]) r6;
            if (r7.length != 1) goto L15;
            return (int) r7[0];
        L15:
            throw new NumberFormatException("There are more than one component");
        L17:
            if ((r6 instanceof int[]) == false) goto L25;
            int[] r8 = (int[]) r6;
            if (r8.length != 1) goto L23;
            return r8[0];
        L23:
            throw new NumberFormatException("There are more than one component");
        L25:
            throw new NumberFormatException("Couldn't find a integer value");
        L27:
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        public Object OooOOo(ByteOrder r10) {
            int r0 = 0;
            OooO0O0 r2 = null;
            OooO0O0 r3 = new OooO0O0(this.OooO0Oo);     // Catch: Throwable -> L102 IOException -> L104
            r3.OooO0OO(r10);     // Catch: Throwable -> L13 IOException -> L15
            switch(this.OooO00o) {
                case 1: goto L91;
                case 2: goto L68;
                case 3: goto L60;
                case 4: goto L53;
                case 5: goto L46;
                case 6: goto L91;
                case 7: goto L68;
                case 8: goto L39;
                case 9: goto L32;
                case 10: goto L25;
                case 11: goto L18;
                case 12: goto L8;
                default: goto L129;
            };
        L8:
            double[] r11 = new double[this.OooO0O0];     // Catch: Throwable -> L13 IOException -> L15
        L10:
            if (r0 >= this.OooO0O0) goto L135;
            r11[r0] = r3.readDouble();     // Catch: Throwable -> L13 IOException -> L15
            r0 = r0 + 1;
            goto L10
        L135:
            r3.close();     // Catch: IOException -> L111
        L17:
            return r11;
        L18:
            double[] r12 = new double[this.OooO0O0];     // Catch: Throwable -> L13 IOException -> L15
        L20:
            if (r0 >= this.OooO0O0) goto L145;
            r12[r0] = r3.readFloat();     // Catch: Throwable -> L13 IOException -> L15
            r0 = r0 + 1;
            goto L20
        L145:
            r3.close();     // Catch: IOException -> L112
        L24:
            return r12;
        L25:
            C3858OooO0oo[] r13 = new C3858OooO0oo[this.OooO0O0];     // Catch: Throwable -> L13 IOException -> L15
        L27:
            if (r0 >= this.OooO0O0) goto L149;
            r13[r0] = new C3858OooO0oo(r3.readInt(), r3.readInt());     // Catch: Throwable -> L13 IOException -> L15
            r0 = r0 + 1;
            goto L27
        L149:
            r3.close();     // Catch: IOException -> L113
        L31:
            return r13;
        L32:
            int[] r14 = new int[this.OooO0O0];     // Catch: Throwable -> L13 IOException -> L15
        L34:
            if (r0 >= this.OooO0O0) goto L127;
            r14[r0] = r3.readInt();     // Catch: Throwable -> L13 IOException -> L15
            r0 = r0 + 1;
            goto L34
        L127:
            r3.close();     // Catch: IOException -> L114
        L38:
            return r14;
        L39:
            int[] r15 = new int[this.OooO0O0];     // Catch: Throwable -> L13 IOException -> L15
        L41:
            if (r0 >= this.OooO0O0) goto L139;
            r15[r0] = r3.readShort();     // Catch: Throwable -> L13 IOException -> L15
            r0 = r0 + 1;
            goto L41
        L139:
            r3.close();     // Catch: IOException -> L115
        L45:
            return r15;
        L46:
            C3858OooO0oo[] r16 = new C3858OooO0oo[this.OooO0O0];     // Catch: Throwable -> L13 IOException -> L15
        L48:
            if (r0 >= this.OooO0O0) goto L143;
            r16[r0] = new C3858OooO0oo(r3.OooO0O0(), r3.OooO0O0());     // Catch: Throwable -> L13 IOException -> L15
            r0 = r0 + 1;
            goto L48
        L143:
            r3.close();     // Catch: IOException -> L116
        L52:
            return r16;
        L53:
            long[] r17 = new long[this.OooO0O0];     // Catch: Throwable -> L13 IOException -> L15
        L55:
            if (r0 >= this.OooO0O0) goto L151;
            r17[r0] = r3.OooO0O0();     // Catch: Throwable -> L13 IOException -> L15
            r0 = r0 + 1;
            goto L55
        L151:
            r3.close();     // Catch: IOException -> L117
        L59:
            return r17;
        L60:
            int[] r18 = new int[this.OooO0O0];     // Catch: Throwable -> L13 IOException -> L15
        L62:
            if (r0 >= this.OooO0O0) goto L131;
            r18[r0] = r3.readUnsignedShort();     // Catch: Throwable -> L13 IOException -> L15
            r0 = r0 + 1;
            goto L62
        L131:
            r3.close();     // Catch: IOException -> L118
        L66:
            return r18;
        L91:
            byte[] r19 = this.OooO0Oo;     // Catch: Throwable -> L13 IOException -> L15
            if (r19.length != 1) goto L99;
            byte r4 = r19[0];     // Catch: Throwable -> L13 IOException -> L15
            if (r4 < 0) goto L99;
            if (r4 > 1) goto L99;
            String r110 = new String(new char[]{(char) (r4 + 48)});     // Catch: Throwable -> L13 IOException -> L15
            r3.close();     // Catch: IOException -> L120
        L98:
            return r110;
        L99:
            String r1 = new String(r19, C3854oOoOOo0o.o0O0Oo0O);     // Catch: Throwable -> L13 IOException -> L15
            r3.close();     // Catch: IOException -> L121
        L101:
            return r1;
        L129:
            r3.close();     // Catch: IOException -> L122
        L7:
            return null;
        L68:
            if (this.OooO0O0 < C3854oOoOOo0o.o0O00OoO.length) goto L77;
            int r111 = 0;
        L70:
            byte[] r5 = C3854oOoOOo0o.o0O00OoO;     // Catch: Throwable -> L13 IOException -> L15
            if (r111 >= r5.length) goto L76;
            if (this.OooO0Oo[r111] != r5[r111]) goto L77;
            r111 = r111 + 1;     // Catch: Throwable -> L13 IOException -> L15
            goto L70
        L76:
            r0 = r5.length;     // Catch: Throwable -> L13 IOException -> L15
        L77:
            StringBuilder r112 = new StringBuilder();     // Catch: Throwable -> L13 IOException -> L15
        L79:
            if (r0 >= this.OooO0O0) goto L88;
            byte r6 = this.OooO0Oo[r0];     // Catch: Throwable -> L13 IOException -> L15
            if (r6 == 0) goto L88;
            if (r6 < 32) goto L86;
            r112.append((char) r6);     // Catch: Throwable -> L13 IOException -> L15
        L87:
            r0 = r0 + 1;     // Catch: Throwable -> L13 IOException -> L15
            goto L79
        L86:
            r112.append('?');     // Catch: Throwable -> L13 IOException -> L15
        L88:
            String r113 = r112.toString();     // Catch: Throwable -> L13 IOException -> L15
            r3.close();     // Catch: IOException -> L119
        L90:
            return r113;
        L13:
            th = th;
            r2 = r3;
        L105:
            if (r2 != null) goto L147;
        L107:
            throw th;
        L147:
            r2.close();     // Catch: IOException -> L123
        L108:
            if (r3 != null) goto L141;
        L110:
            return null;
        L141:
            r3.close();     // Catch: IOException -> L124
            goto L110
        L104:
            r3 = null;
        L102:
            th = th;
            goto L105
        }

        public String OooOOo0(ByteOrder r8) {
            Object r9 = OooOOo(r8);
            if (r9 != null) goto L6;
            return null;
        L6:
            if ((r9 instanceof String) == true) goto L8;
            StringBuilder r1 = new StringBuilder();
            int r4 = 0;
            if ((r9 instanceof long[]) == false) goto L20;
            long[] r10 = (long[]) r9;
        L13:
            if (r4 >= r10.length) goto L18;
            r1.append(r10[r4]);
            r4 = r4 + 1;
            if (r4 == r10.length) goto L13;
            r1.append(",");
            goto L13
        L18:
            return r1.toString();
        L20:
            if ((r9 instanceof int[]) == false) goto L30;
            int[] r11 = (int[]) r9;
        L23:
            if (r4 >= r11.length) goto L28;
            r1.append(r11[r4]);
            r4 = r4 + 1;
            if (r4 == r11.length) goto L23;
            r1.append(",");
            goto L23
        L28:
            return r1.toString();
        L30:
            if ((r9 instanceof double[]) == false) goto L40;
            double[] r12 = (double[]) r9;
        L33:
            if (r4 >= r12.length) goto L38;
            r1.append(r12[r4]);
            r4 = r4 + 1;
            if (r4 == r12.length) goto L33;
            r1.append(",");
            goto L33
        L38:
            return r1.toString();
        L40:
            if ((r9 instanceof C3858OooO0oo[]) == false) goto L49;
            C3858OooO0oo[] r13 = (C3858OooO0oo[]) r9;
        L43:
            if (r4 >= r13.length) goto L48;
            r1.append(r13[r4].OooO00o);
            r1.append('/');
            r1.append(r13[r4].OooO0O0);
            r4 = r4 + 1;
            if (r4 == r13.length) goto L43;
            r1.append(",");
            goto L43
        L48:
            return r1.toString();
        L49:
            return null;
        L8:
            return (String) r9;
        }

        public int OooOOoo() {
            return C3854oOoOOo0o.o0oO0Ooo[this.OooO00o] * this.OooO0O0;
        }

        public String toString() {
            return C5333v7.OooO0OO + C3854oOoOOo0o.o0O00Oo[this.OooO00o] + ", data length:" + this.OooO0Oo.length + C5333v7.OooO0Oo;
        }

        public C3855OooO0Oo(int r7, int r8, byte[] r9) {
            this(r7, r8, -1, r9);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0o */
    public static class OooO0o {
        public final int OooO00o;
        public final String OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;

        public OooO0o(String r1, int r2, int r3) {
            this.OooO0O0 = r1;
            this.OooO00o = r2;
            this.OooO0OO = r3;
            this.OooO0Oo = -1;
        }

        public boolean OooO00o(int r5) {
            int r0 = this.OooO0OO;
            if (r0 == 7) goto L30;
            if (r5 == 7) goto L30;
            if (r0 == r5) goto L30;
            int r2 = this.OooO0Oo;
            if (r2 == r5) goto L30;
            if (r0 == 4) goto L14;
            if (r2 == 4) goto L14;
        L17:
            if (r0 == 9) goto L20;
            if (r2 == 9) goto L20;
        L23:
            if (r0 == 12) goto L26;
            if (r2 == 12) goto L26;
            return false;
        L26:
            if (r5 != 11) goto L31;
            return true;
        L31:
            return false;
        L20:
            if (r5 != 8) goto L23;
            return true;
        L14:
            if (r5 != 3) goto L17;
            return true;
        L30:
            return true;
        }

        public OooO0o(String r1, int r2, int r3, int r4) {
            this.OooO0O0 = r1;
            this.OooO00o = r2;
            this.OooO0OO = r3;
            this.OooO0Oo = r4;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.OooOOoo})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC3856OooO0o0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.OooOOoo})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC3857OooO0oO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0oo, reason: case insensitive filesystem */
    public static class C3858OooO0oo {
        public final long OooO00o;
        public final long OooO0O0;

        public C3858OooO0oo(double r3) {
            this((long) (r3 * 10000.0d), 10000);
        }

        public double OooO00o() {
            return this.OooO00o / this.OooO0O0;
        }

        public String toString() {
            return this.OooO00o + "/" + this.OooO0O0;
        }

        public C3858OooO0oo(long r4, long r6) {
            if (r6 != 0) goto L6;
            this.OooO00o = 0;
            this.OooO0O0 = 1;
            return;
        L6:
            this.OooO00o = r4;
            this.OooO0O0 = r6;
        }
    }

    static {
        OooOo0o = Log.isLoggable(OooOo0O, 3);
        o00O0O0o = Arrays.asList(new Integer[]{1, 6, 3, 8});
        o00O0OO0 = Arrays.asList(new Integer[]{2, 7, 4, 5});
        o00oOOOo = new int[]{8, 8, 8};
        o00oOOo0 = new int[]{4};
        o00oOOoO = new int[]{8};
        o00oOooo = new byte[]{-1, o0O0OoO0, -1};
        o00oo0OO = new byte[]{102, 116, 121, 112};
        o00oo0O0 = new byte[]{109, 105, 102, 49};
        o00oo0O = new byte[]{104, 101, 105, 99};
        o00oo0o = new byte[]{79, 76, 89, 77, 80, 0};
        o00oo0oO = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        o00ooO0o = new byte[]{-119, 80, 78, 71, Xv.OooOo, 10, 26, 10};
        o00ooO = new byte[]{101, 88, 73, 102};
        o00ooOO0 = new byte[]{73, 72, 68, 82};
        o00ooOO = new byte[]{73, 69, 78, 68};
        o00ooOo = new byte[]{82, 73, 70, 70};
        o00ooOoO = new byte[]{87, 69, 66, 80};
        o00ooo00 = new byte[]{69, 88, 73, 70};
        o00ooo0 = new byte[]{-99, 1, o0O000};
        o00ooo0o = "VP8X".getBytes(Charset.defaultCharset());
        o00oooO = "VP8L".getBytes(Charset.defaultCharset());
        o00oooOO = "VP8 ".getBytes(Charset.defaultCharset());
        o00oooOo = "ANIM".getBytes(Charset.defaultCharset());
        o00oooo0 = "ANMF".getBytes(Charset.defaultCharset());
        o0O00Oo = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        o0oO0Ooo = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        o0O00OoO = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        OooO0o[] r7 = {new OooO0o(o00O0000, C4315oo0o0O0o.OooOO0o, 4), new OooO0o(o0O0ooO, 255, 4), new OooO0o(OooOo, 256, 3, 4), new OooO0o(OooOoO0, 257, 3, 4), new OooO0o(OooOoO, 258, 3), new OooO0o(OooOoOO, 259, 3), new OooO0o(OooOoo0, 262, 3), new OooO0o(o000oOoO, C2788o0Oo0O00.OooOoOO, 2), new OooO0o(OoooOOO, 271, 2), new OooO0o(OoooOOo, 272, 2), new OooO0o(Oooo0OO, 273, 3, 4), new OooO0o(OooOoo, C3475oOO00Oo0.OooOOO, 3), new OooO0o(OooOooO, 277, 3), new OooO0o(Oooo0o0, 278, 3, 4), new OooO0o(Oooo0o, 279, 3, 4), new OooO0o(Oooo00o, 282, 5), new OooO0o(Oooo0, 283, 5), new OooO0o(OooOooo, 284, 3), new OooO0o(Oooo0O0, 296, 3), new OooO0o(Oooo, 301, 3), new OooO0o(OoooOo0, 305, 2), new OooO0o(OoooOO0, 306, 2), new OooO0o(OoooOoO, 315, 2), new OooO0o(OoooO00, InterfaceC1967kC.OooO00o.OooOOoo, 5), new OooO0o(OoooO0, 319, 5), new OooO0o(o00O00, 330, 4), new OooO0o(Oooo0oO, C4638ooOoO0o.OooOO0, 4), new OooO0o(Oooo0oo, 514, 4), new OooO0o(OoooO0O, 529, 5), new OooO0o(Oooo000, 530, 3), new OooO0o(Oooo00O, 531, 3), new OooO0o(OoooO, 532, 5), new OooO0o(OoooOoo, 33432, 2), new OooO0o(o00oOoo, 34665, 4), new OooO0o(o00O000, 34853, 4), new OooO0o(o000ooo, 4, 4), new OooO0o(o000ooOO, 5, 4), new OooO0o(o000ooO, 6, 4), new OooO0o(o000ooo0, 7, 4), new OooO0o(o000oooO, 23, 3), new OooO0o(o000oooo, 46, 7), new OooO0o(o00, InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0, 1)};
        o0O00Ooo = r7;
        OooO0o[] r1 = {new OooO0o(o0ooOO0, 33434, 5), new OooO0o(o0ooOOo, 33437, 5), new OooO0o(o0ooOoO, 34850, 3), new OooO0o(o0OOO0o, 34852, 2), new OooO0o(o0OO00O, 34855, 3), new OooO0o(oo0o0Oo, 34856, 7), new OooO0o(o0O0O00, 34864, 3), new OooO0o(o000OOo, 34865, 4), new OooO0o(o000000, 34866, 4), new OooO0o(o000000O, 34867, 4), new OooO0o(o000000o, 34868, 4), new OooO0o(o00000, 34869, 4), new OooO0o(Ooooo00, 36864, 2), new OooO0o(o00O0O, 36867, 2), new OooO0o(o00Oo0, 36868, 2), new OooO0o(o00Ooo, 36880, 2), new OooO0o(o00o0O, 36881, 2), new OooO0o(o00ooo, 36882, 2), new OooO0o(Oooooo, 37121, 7), new OooO0o(OoooooO, 37122, 5), new OooO0o(o00000O0, 37377, 10), new OooO0o(o00000O, 37378, 5), new OooO0o(o00000OO, 37379, 10), new OooO0o(o00000Oo, 37380, 10), new OooO0o(o00000o0, 37381, 5), new OooO0o(o0000Ooo, 37382, 5), new OooO0o(o00000oO, 37383, 3), new OooO0o(o00000oo, 37384, 3), new OooO0o(o0000, 37385, 3), new OooO0o(o0000oo, 37386, 5), new OooO0o(o0000O00, 37396, 3), new OooO0o(Ooooooo, 37500, 7), new OooO0o(o0OoOo0, 37510, 7), new OooO0o(oo000o, 37520, 2), new OooO0o(o00oO0o, 37521, 2), new OooO0o(o00oO0O, 37522, 2), new OooO0o(Ooooo0o, 40960, 7), new OooO0o(OooooO0, 40961, 3), new OooO0o(OooooOo, 40962, 3, 4), new OooO0o(Oooooo0, 40963, 3, 4), new OooO0o(ooOO, 40964, 2), new OooO0o(o00O000o, 40965, 4), new OooO0o(o0000oO, 41483, 5), new OooO0o(o0000O0, 41484, 7), new OooO0o(o0000O0O, 41486, 5), new OooO0o(o000OO, 41487, 5), new OooO0o(o0000O, 41488, 3), new OooO0o(o0000OO0, 41492, 3), new OooO0o(o0000OO, 41493, 5), new OooO0o(o0000OOO, 41495, 3), new OooO0o(o0000OOo, 41728, 7), new OooO0o(o0000Oo0, 41729, 7), new OooO0o(o0000Oo, 41730, 7), new OooO0o(o0000OoO, 41985, 3), new OooO0o(o0000o0, 41986, 3), new OooO0o(o0000o0O, 41987, 3), new OooO0o(o0000o0o, 41988, 5), new OooO0o(o0000o, 41989, 3), new OooO0o(o0000oO0, 41990, 3), new OooO0o(o0000oOO, 41991, 3), new OooO0o(o0000oOo, 41992, 3), new OooO0o(o0000oo0, 41993, 3), new OooO0o(o0000ooO, 41994, 3), new OooO0o(o000, 41995, 7), new OooO0o(o000O000, 41996, 3), new OooO0o(o000OoO, 42016, 2), new OooO0o("CameraOwnerName", 42032, 2), new OooO0o(o000O0O, 42033, 2), new OooO0o(o000Oo0, 42034, 5), new OooO0o(o000O00, 42035, 2), new OooO0o(o000O00O, 42036, 2), new OooO0o(OooooOO, 42240, 5), new OooO0o(o000oo00, 50706, 1), new OooO0o(o000oo0, 50720, 3, 4)};
        o0O00o00 = r1;
        OooO0o[] r2 = {new OooO0o(o000O0Oo, 0, 1), new OooO0o(o000OO0O, 1, 2), new OooO0o(o000O0O0, 2, 5, 10), new OooO0o(o000O0o0, 3, 2), new OooO0o(o000O0oO, 4, 5, 10), new OooO0o(o000O0oo, 5, 1), new OooO0o(o000O, 6, 5), new OooO0o(o000OO00, 7, 5), new OooO0o(o0OoO0o, 8, 2), new OooO0o(o000OO0o, 9, 2), new OooO0o(o000OOO, 10, 2), new OooO0o(o000OOo0, 11, 5), new OooO0o(o000OOoO, 12, 2), new OooO0o(o000Oo00, 13, 5), new OooO0o(o000Oo0O, 14, 2), new OooO0o(o000Oo0o, 15, 5), new OooO0o(o000Oo, 16, 2), new OooO0o(o000OoOO, 17, 5), new OooO0o(o000OoOo, 18, 2), new OooO0o(o000Ooo0, 19, 2), new OooO0o(o000OooO, 20, 5), new OooO0o(o000Oooo, 21, 2), new OooO0o(o000o000, 22, 5), new OooO0o(o000o00, 23, 2), new OooO0o(o000o00O, 24, 5), new OooO0o(o000o00o, 25, 2), new OooO0o(oooo00o, 26, 5), new OooO0o(o000o0O0, 27, 7), new OooO0o(o000o0O, 28, 7), new OooO0o(o000o0OO, 29, 2), new OooO0o(o000o0Oo, 30, 3), new OooO0o(o000o0o0, 31, 5)};
        o0O00o0O = r2;
        OooO0o[] r3 = {new OooO0o(o000o0o, 1, 2)};
        o0O00o0o = r3;
        OooO0o[] r14 = {new OooO0o(o00O0000, C4315oo0o0O0o.OooOO0o, 4), new OooO0o(o0O0ooO, 255, 4), new OooO0o(o000o0oo, 256, 3, 4), new OooO0o(o000o0oO, 257, 3, 4), new OooO0o(OooOoO, 258, 3), new OooO0o(OooOoOO, 259, 3), new OooO0o(OooOoo0, 262, 3), new OooO0o(o000oOoO, C2788o0Oo0O00.OooOoOO, 2), new OooO0o(OoooOOO, 271, 2), new OooO0o(OoooOOo, 272, 2), new OooO0o(Oooo0OO, 273, 3, 4), new OooO0o(o000oOoo, C3475oOO00Oo0.OooOOO, 3), new OooO0o(OooOooO, 277, 3), new OooO0o(Oooo0o0, 278, 3, 4), new OooO0o(Oooo0o, 279, 3, 4), new OooO0o(Oooo00o, 282, 5), new OooO0o(Oooo0, 283, 5), new OooO0o(OooOooo, 284, 3), new OooO0o(Oooo0O0, 296, 3), new OooO0o(Oooo, 301, 3), new OooO0o(OoooOo0, 305, 2), new OooO0o(OoooOO0, 306, 2), new OooO0o(OoooOoO, 315, 2), new OooO0o(OoooO00, InterfaceC1967kC.OooO00o.OooOOoo, 5), new OooO0o(OoooO0, 319, 5), new OooO0o(o00O00, 330, 4), new OooO0o(Oooo0oO, C4638ooOoO0o.OooOO0, 4), new OooO0o(Oooo0oo, 514, 4), new OooO0o(OoooO0O, 529, 5), new OooO0o(Oooo000, 530, 3), new OooO0o(Oooo00O, 531, 3), new OooO0o(OoooO, 532, 5), new OooO0o(OoooOoo, 33432, 2), new OooO0o(o00oOoo, 34665, 4), new OooO0o(o00O000, 34853, 4), new OooO0o(o000oo00, 50706, 1), new OooO0o(o000oo0, 50720, 3, 4)};
        o0O00o = r14;
        o0O00oO0 = new OooO0o(Oooo0OO, 273, 3);
        OooO0o[] r5 = {new OooO0o(o000oo0O, 256, 7), new OooO0o(o00O00O, 8224, 4), new OooO0o(oOO00O, 8256, 4)};
        o0O0O0O = r5;
        OooO0o[] r4 = {new OooO0o(o000oo0o, 257, 4), new OooO0o(o000oo, 258, 4)};
        o0oO0O0o = r4;
        OooO0o[] r6 = {new OooO0o(o000ooO0, 4371, 3)};
        o0O0oo0o = r6;
        OooO0o[] r8 = {new OooO0o(OooooO0, 55, 3)};
        o0O0O0Oo = r8;
        OooO0o[][] r9 = {r7, r1, r2, r3, r14, r7, r5, r4, r6, r8};
        o0O0OOOo = r9;
        o0O0OOo = new OooO0o[]{new OooO0o(o00O00, 330, 4), new OooO0o(o00oOoo, 34665, 4), new OooO0o(o00O000, 34853, 4), new OooO0o(o00O000o, 40965, 4), new OooO0o(o00O00O, 8224, 1), new OooO0o(oOO00O, 8256, 1)};
        o0O0OOoO = new HashMap[r9.length];
        o0O0OOoo = new HashMap[r9.length];
        o0OooO0 = new HashSet(Arrays.asList(new String[]{o0ooOOo, o0000o0o, o0ooOO0, o0000Ooo, o000OO00}));
        o0O0Oo0 = new HashMap();
        Charset r0 = Charset.forName("US-ASCII");
        o0O0Oo0O = r0;
        o0O0Oo0o = C3475oOO00Oo0.OooO0oo.getBytes(r0);
        o0O0Oo = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(r0);
        Locale r10 = Locale.US;
        SimpleDateFormat r11 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", r10);
        o0 = r11;
        r11.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat r12 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", r10);
        o0O00000 = r12;
        r12.setTimeZone(TimeZone.getTimeZone("UTC"));
        int r15 = 0;
    L3:
        OooO0o[][] r13 = o0O0OOOo;
        if (r15 >= r13.length) goto L9;
        o0O0OOoO[r15] = new HashMap();
        o0O0OOoo[r15] = new HashMap();
        OooO0o[] r16 = r13[r15];
        int r17 = r16.length;
        int r18 = 0;
    L6:
        if (r18 >= r17) goto L8;
        OooO0o r19 = r16[r18];
        o0O0OOoO[r15].put(Integer.valueOf(r19.OooO00o), r19);
        o0O0OOoo[r15].put(r19.OooO0O0, r19);
        r18 = r18 + 1;
        goto L6
    L8:
        r15 = r15 + 1;
        goto L3
    L9:
        HashMap<Integer, Integer> r20 = o0O0Oo0;
        OooO0o[] r21 = o0O0OOo;
        r20.put(Integer.valueOf(r21[0].OooO00o), 5);
        r20.put(Integer.valueOf(r21[1].OooO00o), 1);
        r20.put(Integer.valueOf(r21[2].OooO00o), 2);
        r20.put(Integer.valueOf(r21[3].OooO00o), 3);
        r20.put(Integer.valueOf(r21[4].OooO00o), 7);
        r20.put(Integer.valueOf(r21[5].OooO00o), 8);
        o0O0oOoO = Pattern.compile(".*[1-9].*");
        o0O0oOoo = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        o0O0oo0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        o0O0oo = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    }

    public C3854oOoOOo0o(@InterfaceC1485da File r3) throws IOException {
        OooO0o[][] r0 = o0O0OOOo;
        this.OooO0o = new HashMap[r0.length];
        this.OooO0oO = new HashSet(r0.length);
        this.OooO0oo = ByteOrder.BIG_ENDIAN;
        if (r3 == null) goto L7;
        Oooo0oo(r3.getAbsolutePath());
        return;
    L7:
        throw new NullPointerException("file cannot be null");
    }

    public static double OooO0OO(String r11, String r12) {
        String[] r13 = r11.split(",", -1);     // Catch: Throwable -> L18
        String[] r3 = r13[0].split("/", -1);     // Catch: Throwable -> L18
        double r4 = Double.parseDouble(r3[0].trim()) / Double.parseDouble(r3[1].trim());     // Catch: Throwable -> L18
        String[] r5 = r13[1].split("/", -1);     // Catch: Throwable -> L18
        double r7 = Double.parseDouble(r5[0].trim()) / Double.parseDouble(r5[1].trim());     // Catch: Throwable -> L18
        String[] r14 = r13[2].split("/", -1);     // Catch: Throwable -> L18
        double r6 = (r4 + (r7 / 60.0d)) + ((Double.parseDouble(r14[0].trim()) / Double.parseDouble(r14[1].trim())) / 3600.0d);     // Catch: Throwable -> L18
        if (r12.equals(o00o0OoO) == true) goto L17;
        if (r12.equals(o00o0o00) == true) goto L17;
        if (r12.equals("N") == false) goto L11;
    L15:
        return r6;
    L11:
        if (r12.equals(o00o0Ooo) == true) goto L15;
        throw new IllegalArgumentException();     // Catch: Throwable -> L18
    L17:
        return -r6;
    L19:
        throw new IllegalArgumentException();
    }

    public static boolean Oooo(BufferedInputStream r4) throws IOException {
        byte[] r0 = o0O0Oo0o;
        r4.mark(r0.length);
        byte[] r1 = new byte[r0.length];
        r4.read(r1);
        r4.reset();
        int r2 = 0;
    L3:
        byte[] r3 = o0O0Oo0o;
        if (r2 >= r3.length) goto L9;
        if (r1[r2] != r3[r2]) goto L7;
        r2 = r2 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    public static Pair<Integer, Integer> Oooo0O0(String r10) {
        int r3 = 1;
        if (r10.contains(",") == false) goto L35;
        String[] r11 = r10.split(",", -1);
        Pair<Integer, Integer> r0 = Oooo0O0(r11[0]);
        if (((Integer) r0.first).intValue() != 2) goto L8;
        return r0;
    L8:
        if (r3 >= r11.length) goto L33;
        Pair<Integer, Integer> r1 = Oooo0O0(r11[r3]);
        if (((Integer) r1.first).equals(r0.first) == false) goto L12;
    L15:
        int r2 = ((Integer) r0.first).intValue();
    L17:
        if (((Integer) r0.second).intValue() != (-1)) goto L19;
    L23:
        int r4 = -1;
    L24:
        if (r2 != (-1)) goto L28;
        if (r4 != (-1)) goto L28;
        return new Pair(2, -1);
    L28:
        if (r2 != (-1)) goto L30;
        r0 = new Pair(Integer.valueOf(r4), -1);
    L32:
        r3 = r3 + 1;
        goto L8
    L30:
        if (r4 != (-1)) goto L32;
        r0 = new Pair(Integer.valueOf(r2), -1);
        goto L32
    L19:
        if (((Integer) r1.first).equals(r0.second) == false) goto L21;
    L22:
        r4 = ((Integer) r0.second).intValue();
        goto L24
    L21:
        if (((Integer) r1.second).equals(r0.second) == false) goto L23;
    L12:
        if (((Integer) r1.second).equals(r0.first) == true) goto L15;
        r2 = -1;
        goto L17
    L33:
        return r0;
    L35:
        if (r10.contains("/") == false) goto L73;
        String[] r12 = r10.split("/", -1);
        if (r12.length != 2) goto L55;
        long r5 = (long) Double.parseDouble(r12[0]);     // Catch: NumberFormatException -> L71
        long r6 = (long) Double.parseDouble(r12[1]);     // Catch: NumberFormatException -> L71
        if (r5 < 0) goto L53;
        if (r6 < 0) goto L53;
        if (r5 > 2147483647L) goto L51;
        if (r6 > 2147483647L) goto L51;
        return new Pair(10, 5);
    L51:
        return new Pair(5, -1);
    L53:
        return new Pair(10, -1);
    L55:
        return new Pair(2, -1);
    L73:
        long r7 = Long.parseLong(r10);     // Catch: NumberFormatException -> L67
        if (r7 >= 0) goto L59;
    L62:
        if (r7 >= 0) goto L66;
        return new Pair(9, -1);
    L66:
        return new Pair(4, -1);
    L59:
        if (r7 > 65535) goto L62;
        return new Pair(3, 4);
    L67:
        Double.parseDouble(r10);     // Catch: NumberFormatException -> L69
        return new Pair(12, -1);
    L70:
        return new Pair(2, -1);
    }

    public static boolean OoooO0O(byte[] r4) throws IOException {
        int r1 = 0;
    L3:
        byte[] r2 = o00oOooo;
        if (r1 >= r2.length) goto L9;
        if (r4[r1] != r2[r1]) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    public static boolean OoooOOo(FileDescriptor r3) {
        C3859oOoOOoO0.OooO00o.OooO0OO(r3, 0, OsConstants.SEEK_CUR);     // Catch: Exception -> L5
        return true;
    L5:
        return false;
    }

    public static boolean OoooOoO(int r1) {
        if (r1 != 4) goto L5;
        return true;
    L5:
        if (r1 != 13) goto L7;
        return true;
    L7:
        if (r1 == 14) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean OoooOoo(@InterfaceC1485da String r4) {
        if (r4 == null) goto L70;
        String r5 = r4.toLowerCase(Locale.ROOT);
        r5.hashCode();
        byte r3 = -1;
        switch(r5.hashCode()) {
            case -1875291391: goto L63;
            case -1635437028: goto L59;
            case -1594371159: goto L55;
            case -1487464693: goto L51;
            case -1487464690: goto L47;
            case -1487394660: goto L43;
            case -1487018032: goto L39;
            case -1423313290: goto L35;
            case -985160897: goto L31;
            case -879258763: goto L27;
            case -332763809: goto L23;
            case 1378106698: goto L19;
            case 2099152104: goto L15;
            case 2099152524: goto L11;
            case 2111234748: goto L7;
            default: goto L66;
        };
    L66:
        switch(r3) {
            case 0: goto L68;
            case 1: goto L68;
            case 2: goto L68;
            case 3: goto L68;
            case 4: goto L68;
            case 5: goto L68;
            case 6: goto L68;
            case 7: goto L68;
            case 8: goto L68;
            case 9: goto L68;
            case 10: goto L68;
            case 11: goto L68;
            case 12: goto L68;
            case 13: goto L68;
            case 14: goto L68;
            default: goto L67;
        };
    L67:
        return false;
    L68:
        return true;
    L7:
        if (r5.equals("image/x-canon-cr2") == false) goto L66;
        r3 = 14;
        goto L66
    L11:
        if (r5.equals("image/x-nikon-nrw") == false) goto L66;
        r3 = Xv.OooOo;
        goto L66
    L15:
        if (r5.equals("image/x-nikon-nef") == false) goto L66;
        r3 = 12;
        goto L66
    L19:
        if (r5.equals("image/x-olympus-orf") == false) goto L66;
        r3 = 11;
        goto L66
    L23:
        if (r5.equals("image/x-pentax-pef") == false) goto L66;
        r3 = 10;
        goto L66
    L27:
        if (r5.equals("image/png") == false) goto L66;
        r3 = 9;
        goto L66
    L31:
        if (r5.equals("image/x-panasonic-rw2") == false) goto L66;
        r3 = 8;
        goto L66
    L35:
        if (r5.equals("image/x-adobe-dng") == false) goto L66;
        r3 = 7;
        goto L66
    L39:
        if (r5.equals("image/webp") == false) goto L66;
        r3 = 6;
        goto L66
    L43:
        if (r5.equals("image/jpeg") == false) goto L66;
        r3 = 5;
        goto L66
    L47:
        if (r5.equals("image/heif") == false) goto L66;
        r3 = 4;
        goto L66
    L51:
        if (r5.equals("image/heic") == false) goto L66;
        r3 = 3;
        goto L66
    L55:
        if (r5.equals("image/x-sony-arw") == false) goto L66;
        r3 = 2;
        goto L66
    L59:
        if (r5.equals("image/x-samsung-srw") == false) goto L66;
        r3 = 1;
        goto L66
    L63:
        if (r5.equals("image/x-fuji-raf") == false) goto L66;
        r3 = 0;
        goto L66
    L70:
        throw new NullPointerException("mimeType shouldn't be null");
    }

    public static Long OooooOo(@InterfaceC0711Ka String r10, @InterfaceC0711Ka String r11, @InterfaceC0711Ka String r12) {
        if (r10 != null) goto L5;
    L33:
        return null;
    L5:
        if (o0O0oOoO.matcher(r10).matches() == false) goto L33;
        ParsePosition r1 = new ParsePosition(0);
        Date r3 = o0.parse(r10, r1);     // Catch: IllegalArgumentException -> L34
        if (r3 != null) goto L13;
        r3 = o0O00000.parse(r10, r1);     // Catch: IllegalArgumentException -> L34
        if (r3 != null) goto L13;
        return null;
    L13:
        long r4 = r3.getTime();     // Catch: IllegalArgumentException -> L34
        if (r12 == null) goto L29;
        int r13 = 1;
        String r2 = r12.substring(0, 1);     // Catch: IllegalArgumentException -> L34
        int r5 = Integer.parseInt(r12.substring(1, 3));     // Catch: IllegalArgumentException -> L34
        int r6 = Integer.parseInt(r12.substring(4, 6));     // Catch: IllegalArgumentException -> L34
        if (C2676o0O0oo00.Oooo0o.equals(r2) == true) goto L21;
        if ("-".equals(r2) == false) goto L29;
    L21:
        if (":".equals(r12.substring(3, 4)) == false) goto L29;
        if (r5 > 14) goto L29;
        int r7 = ((r5 * 60) + r6) * 60000;     // Catch: IllegalArgumentException -> L34
        if ("-".equals(r2) == true) goto L28;
        r13 = -1;
    L28:
        r4 = r4 + ((long) (r7 * r13));     // Catch: IllegalArgumentException -> L34
    L29:
        if (r11 == null) goto L31;
        r4 = r4 + C3859oOoOOoO0.OooO0oO(r11);     // Catch: IllegalArgumentException -> L34
    L31:
        return Long.valueOf(r4);
    }

    public static boolean oo0o0Oo(int r1) {
        if (r1 != 4) goto L5;
        return false;
    L5:
        if (r1 != 9) goto L7;
        return false;
    L7:
        if (r1 != 13) goto L9;
        return false;
    L9:
        if (r1 == 14) goto L17;
        return true;
    L17:
        return false;
    }

    @InterfaceC0711Ka
    public String OooO(@InterfaceC1485da String r10) {
        if (r10 == null) goto L31;
        C3855OooO0Oo r4 = OooOOo0(r10);
        if (r4 != null) goto L7;
    L29:
        return null;
    L7:
        if (o0OooO0.contains(r10) == true) goto L11;
        return r4.OooOOo0(this.OooO0oo);
    L11:
        if (r10.equals(o000OO00) == false) goto L33;
        int r11 = r4.OooO00o;
        if (r11 != 5) goto L15;
    L18:
        C3858OooO0oo[] r12 = (C3858OooO0oo[]) r4.OooOOo(this.OooO0oo);
        if (r12 != null) goto L21;
    L25:
        StringBuilder r0 = new StringBuilder();
        r0.append("Invalid GPS Timestamp array. array=");
        r0.append(Arrays.toString(r12));
        return null;
    L21:
        if (r12.length != 3) goto L25;
        C3858OooO0oo r5 = r12[0];
        Integer r6 = Integer.valueOf((int) (r5.OooO00o / r5.OooO0O0));
        C3858OooO0oo r7 = r12[1];
        Integer r8 = Integer.valueOf((int) (r7.OooO00o / r7.OooO0O0));
        C3858OooO0oo r13 = r12[2];
        return String.format("%02d:%02d:%02d", new Object[]{r6, r8, Integer.valueOf((int) (r13.OooO00o / r13.OooO0O0))});
    L15:
        if (r11 == 10) goto L18;
        StringBuilder r14 = new StringBuilder();
        r14.append("GPS Timestamp format is not rational. format=");
        r14.append(r4.OooO00o);
        return null;
    L33:
        return Double.toString(r4.OooOOOO(this.OooO0oo));
    L31:
        throw new NullPointerException("tag shouldn't be null");
    }

    public final void OooO00o() {
        String r0 = OooO(o00O0O);
        if (r0 == null) goto L8;
        if (OooO(OoooOO0) != null) goto L8;
        this.OooO0o[0].put(OoooOO0, C3855OooO0Oo.OooO0oo(r0));
    L8:
        if (OooO(OooOo) != null) goto L11;
        this.OooO0o[0].put(OooOo, C3855OooO0Oo.OooO(0, this.OooO0oo));
    L11:
        if (OooO(OooOoO0) != null) goto L14;
        this.OooO0o[0].put(OooOoO0, C3855OooO0Oo.OooO(0, this.OooO0oo));
    L14:
        if (OooO(OooOoo) != null) goto L17;
        this.OooO0o[0].put(OooOoo, C3855OooO0Oo.OooO(0, this.OooO0oo));
    L17:
        if (OooO(o00000oo) != null) goto L20;
        this.OooO0o[1].put(o00000oo, C3855OooO0Oo.OooO(0, this.OooO0oo));
        return;
    }

    public final String OooO0O0(double r9) {
        long r0 = (long) r9;
        double r10 = r9 - r0;
        long r4 = (long) (r10 * 60.0d);
        return r0 + "/1," + r4 + "/1," + Math.round(((r10 - (r4 / 60.0d)) * 3600.0d) * 1.0E7d) + "/10000000";
    }

    public final void OooO0Oo(OooO0O0 r4, OooO0OO r5, byte[] r6, byte[] r7) throws IOException {
    L2:
        byte[] r1 = new byte[4];
        if (r4.read(r1) != 4) goto L4;
        OooO0o0(r4, r5, r1);
        if (Arrays.equals(r1, r6) == true) goto L15;
        if (r7 == null) goto L2;
        if (Arrays.equals(r1, r7) == false) goto L2;
        return;
    L15:
        return;
    L4:
        StringBuilder r8 = new StringBuilder();
        r8.append("Encountered invalid length while copying WebP chunks up tochunk type ");
        Charset r2 = o0O0Oo0O;
        r8.append(new String(r6, r2));
        if (r7 != null) goto L7;
        String r9 = "";
    L8:
        r8.append(r9);
        throw new IOException(r8.toString());
    L7:
        r9 = " or " + new String(r7, r2);
        goto L8
    }

    public void OooO0o() {
        int r1 = 1;
        switch(OooOO0o(OooOoo, 1)) {
            case 1: goto L11;
            case 2: goto L12;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            case 8: goto L5;
            default: goto L4;
        };
    L4:
        r1 = 0;
        goto L12
    L5:
        r1 = 7;
        goto L12
    L6:
        r1 = 8;
        goto L12
    L7:
        r1 = 5;
        goto L12
    L8:
        r1 = 6;
        goto L12
    L9:
        r1 = 3;
        goto L12
    L10:
        r1 = 4;
        goto L12
    L11:
        r1 = 2;
    L12:
        o0ooOOo(OooOoo, Integer.toString(r1));
    }

    public final void OooO0o0(OooO0O0 r3, OooO0OO r4, byte[] r5) throws IOException {
        int r0 = r3.readInt();
        r4.write(r5);
        r4.OooO0OO(r0);
        if ((r0 % 2) != 1) goto L5;
        r0 = r0 + 1;
    L5:
        C3859oOoOOoO0.OooO0o(r3, r4, r0);
    }

    public void OooO0oO() {
        int r1 = 1;
        switch(OooOO0o(OooOoo, 1)) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L12;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            case 8: goto L5;
            default: goto L4;
        };
    L4:
        r1 = 0;
        goto L12
    L5:
        r1 = 5;
        goto L12
    L6:
        r1 = 6;
        goto L12
    L7:
        r1 = 7;
        goto L12
    L8:
        r1 = 8;
        goto L12
    L9:
        r1 = 2;
        goto L12
    L10:
        r1 = 3;
        goto L12
    L11:
        r1 = 4;
    L12:
        o0ooOOo(OooOoo, Integer.toString(r1));
    }

    public double OooO0oo(double r8) {
        double r0 = OooOO0O(o000O, -1.0d);
        int r3 = -1;
        int r2 = OooOO0o(o000O0oo, -1);
        if (r0 < 0.0d) goto L11;
        if (r2 < 0) goto L11;
        if (r2 == 1) goto L10;
        r3 = 1;
    L10:
        return r0 * ((double) r3);
    L11:
        return r8;
    }

    @InterfaceC0711Ka
    public byte[] OooOO0(@InterfaceC1485da String r2) {
        if (r2 == null) goto L10;
        C3855OooO0Oo r3 = OooOOo0(r2);
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.OooO0Oo;
    L10:
        throw new NullPointerException("tag shouldn't be null");
    }

    public double OooOO0O(@InterfaceC1485da String r2, double r3) {
        if (r2 == null) goto L10;
        C3855OooO0Oo r4 = OooOOo0(r2);
        if (r4 != null) goto L11;
        return r3;
    L11:
        return r4.OooOOOO(this.OooO0oo);
    L8:
        return r3;
    L10:
        throw new NullPointerException("tag shouldn't be null");
    }

    public int OooOO0o(@InterfaceC1485da String r2, int r3) {
        if (r2 == null) goto L10;
        C3855OooO0Oo r4 = OooOOo0(r2);
        if (r4 != null) goto L11;
        return r3;
    L11:
        return r4.OooOOOo(this.OooO0oo);
    L8:
        return r3;
    L10:
        throw new NullPointerException("tag shouldn't be null");
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.OooOOoo})
    @InterfaceC0711Ka
    public Long OooOOO() {
        return OooooOo(OooO(OoooOO0), OooO(oo000o), OooO(o00Ooo));
    }

    @InterfaceC0711Ka
    public long[] OooOOO0(@InterfaceC1485da String r6) {
        if (r6 == null) goto L14;
        if (this.OooOo00 == true) goto L12;
        C3855OooO0Oo r7 = OooOOo0(r6);
        if (r7 != null) goto L8;
        return null;
    L8:
        return new long[]{r7.OooO0OO, r7.OooO0Oo.length};
    L12:
        throw new IllegalStateException("The underlying file has been modified since being parsed");
    L14:
        throw new NullPointerException("tag shouldn't be null");
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.OooOOoo})
    @InterfaceC0711Ka
    public Long OooOOOO() {
        return OooooOo(OooO(o00Oo0), OooO(o00oO0O), OooO(o00ooo));
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.OooOOoo})
    @InterfaceC0711Ka
    public Long OooOOOo() {
        return OooooOo(OooO(o00O0O), OooO(o00oO0o), OooO(o00o0O));
    }

    @InterfaceC0711Ka
    @SuppressLint({"AutoBoxing"})
    public Long OooOOo() {
        String r0 = OooO(o000o0OO);
        String r1 = OooO(o000OO00);
        if (r0 == null) goto L18;
        if (r1 == null) goto L18;
        Pattern r3 = o0O0oOoO;
        if (r3.matcher(r0).matches() == false) goto L8;
    L10:
        String r2 = r0 + ' ' + r1;
        ParsePosition r4 = new ParsePosition(0);
        Date r5 = o0.parse(r2, r4);     // Catch: IllegalArgumentException -> L19
        if (r5 != null) goto L16;
        r5 = o0O00000.parse(r2, r4);     // Catch: IllegalArgumentException -> L19
        if (r5 != null) goto L16;
        return null;
    L16:
        return Long.valueOf(r5.getTime());
    L8:
        if (r3.matcher(r1).matches() == true) goto L10;
    L18:
        return null;
    }

    @InterfaceC0711Ka
    public final C3855OooO0Oo OooOOo0(@InterfaceC1485da String r3) {
        if (r3 == null) goto L16;
        if (o0Oo0oo.equals(r3) == false) goto L6;
        r3 = o0OO00O;
    L6:
        int r0 = 0;
    L8:
        if (r0 >= o0O0OOOo.length) goto L13;
        C3855OooO0Oo r1 = this.OooO0o[r0].get(r3);
        if (r1 != null) goto L11;
        r0 = r0 + 1;
        goto L8
    L11:
        return r1;
    L13:
        return null;
    L16:
        throw new NullPointerException("tag shouldn't be null");
    }

    public final void OooOOoo(OooO r13) throws IOException {
        if (Build.VERSION.SDK_INT < 28) goto L61;
        MediaMetadataRetriever r1 = new MediaMetadataRetriever();
        C3859oOoOOoO0.OooO0O0.OooO00o(r1, new OooO00o(this, r13));     // Catch: Throwable -> L8 RuntimeException -> L56
        String r2 = r1.extractMetadata(33);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r3 = r1.extractMetadata(34);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r4 = r1.extractMetadata(26);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r5 = r1.extractMetadata(17);     // Catch: Throwable -> L8 RuntimeException -> L56
        if ("yes".equals(r4) == false) goto L11;
        String r0 = r1.extractMetadata(29);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r6 = r1.extractMetadata(30);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r7 = r1.extractMetadata(31);     // Catch: Throwable -> L8 RuntimeException -> L56
    L15:
        if (r0 == null) goto L17;
        this.OooO0o[0].put(OooOo, C3855OooO0Oo.OooOOO0(Integer.parseInt(r0), this.OooO0oo));     // Catch: Throwable -> L8 RuntimeException -> L56
    L17:
        if (r6 == null) goto L20;
        this.OooO0o[0].put(OooOoO0, C3855OooO0Oo.OooOOO0(Integer.parseInt(r6), this.OooO0oo));     // Catch: Throwable -> L8 RuntimeException -> L56
    L20:
        if (r7 == null) goto L32;
        int r8 = Integer.parseInt(r7);     // Catch: Throwable -> L8 RuntimeException -> L56
        if (r8 != 90) goto L24;
        int r9 = 6;
    L31:
        this.OooO0o[0].put(OooOoo, C3855OooO0Oo.OooOOO0(r9, this.OooO0oo));     // Catch: Throwable -> L8 RuntimeException -> L56
        goto L32
    L24:
        if (r8 != 180) goto L26;
        r9 = 3;
        goto L31
    L26:
        if (r8 == 270) goto L28;
        r9 = 1;
        goto L31
    L28:
        r9 = 8;
    L32:
        if (r2 == null) goto L52;
        if (r3 == null) goto L52;
        int r10 = Integer.parseInt(r2);     // Catch: Throwable -> L8 RuntimeException -> L56
        int r11 = Integer.parseInt(r3);     // Catch: Throwable -> L8 RuntimeException -> L56
        if (r11 <= 6) goto L50;
        r13.OooO0o0(r10);     // Catch: Throwable -> L8 RuntimeException -> L56
        byte[] r12 = new byte[6];     // Catch: Throwable -> L8 RuntimeException -> L56
        if (r13.read(r12) != 6) goto L48;
        int r14 = r10 + 6;     // Catch: Throwable -> L8 RuntimeException -> L56
        int r15 = r11 - 6;     // Catch: Throwable -> L8 RuntimeException -> L56
        if (Arrays.equals(r12, o0O0Oo0o) == false) goto L46;
        byte[] r16 = new byte[r15];     // Catch: Throwable -> L8 RuntimeException -> L56
        if (r13.read(r16) != r15) goto L44;
        this.OooOOOo = r14;     // Catch: Throwable -> L8 RuntimeException -> L56
        Ooooooo(r16, 0);     // Catch: Throwable -> L8 RuntimeException -> L56
        goto L52
    L44:
        throw new IOException("Can't read exif");     // Catch: Throwable -> L8 RuntimeException -> L56
    L46:
        throw new IOException("Invalid identifier");     // Catch: Throwable -> L8 RuntimeException -> L56
    L48:
        throw new IOException("Can't read identifier");     // Catch: Throwable -> L8 RuntimeException -> L56
    L50:
        throw new IOException("Invalid exif length");     // Catch: Throwable -> L8 RuntimeException -> L56
    L52:
        if (OooOo0o == false) goto L54;
        StringBuilder r17 = new StringBuilder();     // Catch: Throwable -> L8 RuntimeException -> L56
        r17.append("Heif meta: ");     // Catch: Throwable -> L8 RuntimeException -> L56
        r17.append(r0);     // Catch: Throwable -> L8 RuntimeException -> L56
        r17.append("x");     // Catch: Throwable -> L8 RuntimeException -> L56
        r17.append(r6);     // Catch: Throwable -> L8 RuntimeException -> L56
        r17.append(", rotation ");     // Catch: Throwable -> L8 RuntimeException -> L56
        r17.append(r7);     // Catch: Throwable -> L8 RuntimeException -> L56
    L54:
        r1.release();
        return;
    L11:
        if ("yes".equals(r5) == false) goto L13;
        r0 = r1.extractMetadata(18);     // Catch: Throwable -> L8 RuntimeException -> L56
        r6 = r1.extractMetadata(19);     // Catch: Throwable -> L8 RuntimeException -> L56
        r7 = r1.extractMetadata(24);     // Catch: Throwable -> L8 RuntimeException -> L56
        goto L15
    L13:
        r0 = null;
        r6 = null;
        r7 = null;
        goto L15
    L57:
        throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r1.release();
        throw th;
    L61:
        throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
    }

    public final void OooOo(OooO r6) throws IOException {
        OooOoOO(r6);
        C3855OooO0Oo r7 = this.OooO0o[1].get(Ooooooo);
        if (r7 == null) goto L32;
        OooO r1 = new OooO(r7.OooO0Oo);
        r1.OooO0OO(this.OooO0oo);
        byte[] r8 = o00oo0o;
        byte[] r2 = new byte[r8.length];
        r1.readFully(r2);
        r1.OooO0o0(0);
        byte[] r3 = o00oo0oO;
        byte[] r4 = new byte[r3.length];
        r1.readFully(r4);
        if (Arrays.equals(r2, r8) == false) goto L9;
        long r5 = 8;
    L7:
        r1.OooO0o0(r5);
    L11:
        o0OoOo0(r1, 6);
        C3855OooO0Oo r9 = this.OooO0o[7].get(o000oo0o);
        C3855OooO0Oo r10 = this.OooO0o[7].get(o000oo);
        if (r9 == null) goto L15;
        if (r10 == null) goto L15;
        this.OooO0o[5].put(Oooo0oO, r9);
        this.OooO0o[5].put(Oooo0oo, r10);
    L15:
        C3855OooO0Oo r11 = this.OooO0o[8].get(o000ooO0);
        if (r11 == null) goto L33;
        int[] r12 = (int[]) r11.OooOOo(this.OooO0oo);
        if (r12 != null) goto L20;
    L30:
        StringBuilder r0 = new StringBuilder();
        r0.append("Invalid aspect frame values. frame=");
        r0.append(Arrays.toString(r12));
        return;
    L20:
        if (r12.length != 4) goto L30;
        int r13 = r12[2];
        int r14 = r12[0];
        if (r13 <= r14) goto L34;
        int r15 = r12[3];
        int r16 = r12[1];
        if (r15 <= r16) goto L35;
        int r17 = (r13 - r14) + 1;
        int r18 = (r15 - r16) + 1;
        if (r17 >= r18) goto L29;
        int r19 = r17 + r18;
        r18 = r19 - r18;
        r17 = r19 - r18;
    L29:
        C3855OooO0Oo r20 = C3855OooO0Oo.OooOOO0(r17, this.OooO0oo);
        C3855OooO0Oo r21 = C3855OooO0Oo.OooOOO0(r18, this.OooO0oo);
        this.OooO0o[0].put(OooOo, r20);
        this.OooO0o[0].put(OooOoO0, r21);
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L9:
        if (Arrays.equals(r4, r3) == false) goto L11;
        r5 = 12;
        goto L7
    }

    @Deprecated
    public boolean OooOo0(float[] r5) {
        double[] r0 = OooOo0O();
        if (r0 != null) goto L5;
        return false;
    L5:
        r5[0] = (float) r0[0];
        r5[1] = (float) r0[1];
        return true;
    }

    public final void OooOo00(OooO0O0 r20, int r21, int r22) throws IOException {
        if (OooOo0o == false) goto L5;
        StringBuilder r3 = new StringBuilder();
        r3.append("getJpegAttributes starting with: ");
        r3.append(r20);
    L5:
        r20.OooO0OO(ByteOrder.BIG_ENDIAN);
        byte r4 = r20.readByte();
        if (r4 != (-1)) goto L73;
        if (r20.readByte() != (-40)) goto L71;
        int r5 = 2;
    L10:
        byte r6 = r20.readByte();
        if (r6 != (-1)) goto L69;
        byte r7 = r20.readByte();
        boolean r8 = OooOo0o;
        if (r8 == false) goto L16;
        StringBuilder r9 = new StringBuilder();
        r9.append("Found JPEG segment indicator: ");
        r9.append(Integer.toHexString(r7 & 255));
    L16:
        if (r7 == (-39)) goto L66;
        if (r7 == (-38)) goto L66;
        int r10 = r20.readUnsignedShort();
        int r11 = r10 - 2;
        int r12 = r5 + 4;
        if (r8 == false) goto L24;
        StringBuilder r13 = new StringBuilder();
        r13.append("JPEG segment: ");
        r13.append(Integer.toHexString(r7 & 255));
        r13.append(" (length: ");
        r13.append(r10);
        r13.append(C5333v7.OooO0Oo);
    L24:
        if (r11 < 0) goto L65;
        if (r7 != (-31)) goto L28;
        byte[] r14 = new byte[r11];
        r20.readFully(r14);
        int r15 = r12 + r11;
        byte[] r16 = o0O0Oo0o;
        if (C3859oOoOOoO0.OooO0oo(r14, r16) == false) goto L54;
        byte[] r17 = Arrays.copyOfRange(r14, r16.length, r11);
        this.OooOOOo = (r21 + r12) + r16.length;
        Ooooooo(r17, r22);
        o0OO00O(new OooO0O0(r17));
    L59:
        r12 = r15;
    L48:
        r11 = 0;
    L60:
        if (r11 < 0) goto L63;
        r20.OooO0Oo(r11);
        r5 = r12 + r11;
        goto L10
    L63:
        throw new IOException("Invalid length");
    L54:
        byte[] r18 = o0O0Oo;
        if (C3859oOoOOoO0.OooO0oo(r14, r18) == false) goto L59;
        int r19 = r12 + r18.length;
        byte[] r23 = Arrays.copyOfRange(r14, r18.length, r11);
        if (OooO(o00) != null) goto L59;
        this.OooO0o[0].put(o00, new C3855OooO0Oo(1, r23.length, r19, r23));
        this.OooOo0 = true;
        goto L59
    L28:
        if (r7 == (-2)) goto L43;
        switch(r7) {
            case -64: goto L34;
            case -63: goto L34;
            case -62: goto L34;
            case -61: goto L34;
            default: goto L30;
        };
    L30:
        switch(r7) {
            case -59: goto L34;
            case -58: goto L34;
            case -57: goto L34;
            default: goto L31;
        };
    L31:
        switch(r7) {
            case -55: goto L34;
            case -54: goto L34;
            case -53: goto L34;
            default: goto L32;
        };
    L32:
        switch(r7) {
            case -51: goto L34;
            case -50: goto L34;
            case -49: goto L34;
            default: goto L60;
        };
    L34:
        r20.OooO0Oo(1);
        HashMap<String, C3855OooO0Oo> r24 = this.OooO0o[r22];
        if (r22 == 4) goto L37;
        String r25 = OooOoO0;
    L38:
        r24.put(r25, C3855OooO0Oo.OooO(r20.readUnsignedShort(), this.OooO0oo));
        HashMap<String, C3855OooO0Oo> r26 = this.OooO0o[r22];
        if (r22 == 4) goto L41;
        String r27 = OooOo;
    L42:
        r26.put(r27, C3855OooO0Oo.OooO(r20.readUnsignedShort(), this.OooO0oo));
        r11 = r10 - 7;
        goto L60
    L41:
        r27 = o000o0oo;
        goto L42
    L37:
        r25 = o000o0oO;
        goto L38
    L43:
        byte[] r28 = new byte[r11];
        if (r20.read(r28) != r11) goto L50;
        if (OooO(o0OoOo0) != null) goto L48;
        this.OooO0o[1].put(o0OoOo0, C3855OooO0Oo.OooO0oo(new String(r28, o0O0Oo0O)));
        goto L48
    L50:
        throw new IOException("Invalid exif");
    L65:
        throw new IOException("Invalid length");
    L66:
        r20.OooO0OO(this.OooO0oo);
        return;
    L69:
        throw new IOException("Invalid marker:" + Integer.toHexString(r6 & 255));
    L71:
        throw new IOException("Invalid marker: " + Integer.toHexString(r4 & 255));
    L73:
        throw new IOException("Invalid marker: " + Integer.toHexString(r4 & 255));
    }

    @InterfaceC0711Ka
    public double[] OooOo0O() {
        String r3 = OooO(o000O0O0);
        String r4 = OooO(o000OO0O);
        String r5 = OooO(o000O0oO);
        String r6 = OooO(o000O0o0);
        if (r3 == null) goto L14;
        if (r4 == null) goto L15;
        if (r5 == null) goto L16;
        if (r6 == null) goto L17;
        return new double[]{OooO0OO(r3, r4), OooO0OO(r5, r6)};
    L9:
        StringBuilder r7 = new StringBuilder();
        r7.append("Latitude/longitude values are not parsable. ");
        r7.append(String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", new Object[]{r3, r4, r5, r6}));
        return null;
    L17:
        return null;
    L16:
        return null;
    L15:
        return null;
    L14:
        return null;
    }

    public final int OooOo0o(BufferedInputStream r2) throws IOException {
        r2.mark(5000);
        byte[] r0 = new byte[5000];
        r2.read(r0);
        r2.reset();
        if (OoooO0O(r0) == false) goto L7;
        return 4;
    L7:
        if (o000oOoO(r0) == false) goto L11;
        return 9;
    L11:
        if (OoooO0(r0) == false) goto L15;
        return 12;
    L15:
        if (OoooO(r0) == false) goto L19;
        return 7;
    L19:
        if (OoooOOO(r0) == false) goto L23;
        return 10;
    L23:
        if (OoooOO0(r0) == false) goto L27;
        return 13;
    L27:
        if (OooooO0(r0) == false) goto L30;
        return 14;
    L30:
        return 0;
    }

    public final void OooOoO(OooO0O0 r7) throws IOException {
        boolean r0 = OooOo0o;
        if (r0 == false) goto L5;
        StringBuilder r1 = new StringBuilder();
        r1.append("getRafAttributes starting with: ");
        r1.append(r7);
    L5:
        r7.OooO0Oo(84);
        byte[] r2 = new byte[4];
        byte[] r3 = new byte[4];
        byte[] r4 = new byte[4];
        r7.read(r2);
        r7.read(r3);
        r7.read(r4);
        int r5 = ByteBuffer.wrap(r2).getInt();
        int r6 = ByteBuffer.wrap(r3).getInt();
        int r8 = ByteBuffer.wrap(r4).getInt();
        byte[] r9 = new byte[r6];
        r7.OooO0Oo(r5 - r7.OooO00o());
        r7.read(r9);
        OooOo00(new OooO0O0(r9), r5, 5);
        r7.OooO0Oo(r8 - r7.OooO00o());
        r7.OooO0OO(ByteOrder.BIG_ENDIAN);
        int r10 = r7.readInt();
        if (r0 == false) goto L8;
        StringBuilder r11 = new StringBuilder();
        r11.append("numberOfDirectoryEntry: ");
        r11.append(r10);
    L8:
        int r12 = 0;
    L9:
        if (r12 >= r10) goto L17;
        int r13 = r7.readUnsignedShort();
        int r14 = r7.readUnsignedShort();
        if (r13 == o0O00oO0.OooO00o) goto L12;
        r7.OooO0Oo(r14);
        r12 = r12 + 1;
        goto L9
    L12:
        short r15 = r7.readShort();
        short r16 = r7.readShort();
        C3855OooO0Oo r17 = C3855OooO0Oo.OooOOO0(r15, this.OooO0oo);
        C3855OooO0Oo r18 = C3855OooO0Oo.OooOOO0(r16, this.OooO0oo);
        this.OooO0o[0].put(OooOoO0, r17);
        this.OooO0o[0].put(OooOo, r18);
        if (OooOo0o == false) goto L20;
        StringBuilder r19 = new StringBuilder();
        r19.append("Updated to length: ");
        r19.append(r15);
        r19.append(", width: ");
        r19.append(r16);
        return;
    L20:
        return;
    }

    public final void OooOoO0(OooO0O0 r6) throws IOException {
        if (OooOo0o == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("getPngAttributes starting with: ");
        r0.append(r6);
    L5:
        r6.OooO0OO(ByteOrder.BIG_ENDIAN);
        byte[] r1 = o00ooO0o;
        r6.OooO0Oo(r1.length);
        int r2 = r1.length;
    L35:
        int r3 = r6.readInt();     // Catch: EOFException -> L33
        byte[] r4 = new byte[4];     // Catch: EOFException -> L33
        if (r6.read(r4) != 4) goto L32;
        int r5 = r2 + 8;     // Catch: EOFException -> L33
        if (r5 != 16) goto L16;
        if (Arrays.equals(r4, o00ooOO0) == true) goto L16;
        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");     // Catch: EOFException -> L33
    L16:
        if (Arrays.equals(r4, o00ooOO) == true) goto L40;
        if (Arrays.equals(r4, o00ooO) == true) goto L20;
        int r7 = r3 + 4;     // Catch: EOFException -> L33
        r6.OooO0Oo(r7);     // Catch: EOFException -> L33
        r2 = r5 + r7;     // Catch: EOFException -> L33
        goto L35
    L20:
        byte[] r8 = new byte[r3];     // Catch: EOFException -> L33
        if (r6.read(r8) != r3) goto L29;
        int r9 = r6.readInt();     // Catch: EOFException -> L33
        CRC32 r10 = new CRC32();     // Catch: EOFException -> L33
        r10.update(r4);     // Catch: EOFException -> L33
        r10.update(r8);     // Catch: EOFException -> L33
        if (((int) r10.getValue()) != r9) goto L27;
        this.OooOOOo = r5;     // Catch: EOFException -> L33
        Ooooooo(r8, 0);     // Catch: EOFException -> L33
        o000000();     // Catch: EOFException -> L33
        o0OO00O(new OooO0O0(r8));     // Catch: EOFException -> L33
        return;
    L27:
        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + r9 + ", calculated CRC value: " + r10.getValue());     // Catch: EOFException -> L33
    L29:
        throw new IOException("Failed to read given length for given PNG chunk type: " + C3859oOoOOoO0.OooO00o(r4));     // Catch: EOFException -> L33
    L40:
        return;
    L32:
        throw new IOException("Encountered invalid length while parsing PNG chunktype");     // Catch: EOFException -> L33
    L34:
        throw new IOException("Encountered corrupt PNG file.");
    }

    public final void OooOoOO(OooO r4) throws IOException {
        Oooooo0(r4);
        o0OoOo0(r4, 0);
        o000OOo(r4, 0);
        o000OOo(r4, 5);
        o000OOo(r4, 4);
        o000000();
        if (this.OooO0Oo != 8) goto L10;
        C3855OooO0Oo r5 = this.OooO0o[1].get(Ooooooo);
        if (r5 == null) goto L11;
        OooO r1 = new OooO(r5.OooO0Oo);
        r1.OooO0OO(this.OooO0oo);
        r1.OooO0Oo(6);
        o0OoOo0(r1, 9);
        C3855OooO0Oo r6 = this.OooO0o[9].get(OooooO0);
        if (r6 == null) goto L12;
        this.OooO0o[1].put(OooooO0, r6);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void OooOoo(OooO r5) throws IOException {
        if (OooOo0o == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("getRw2Attributes starting with: ");
        r0.append(r5);
    L5:
        OooOoOO(r5);
        C3855OooO0Oo r6 = this.OooO0o[0].get(o000oooo);
        if (r6 == null) goto L8;
        OooOo00(new OooO0O0(r6.OooO0Oo), (int) r6.OooO0OO, 5);
    L8:
        C3855OooO0Oo r7 = this.OooO0o[0].get(o000oooO);
        C3855OooO0Oo r1 = this.OooO0o[1].get(o0OO00O);
        if (r7 == null) goto L13;
        if (r1 != null) goto L14;
        this.OooO0o[1].put(o0OO00O, r7);
        return;
    L14:
        return;
    }

    public int OooOoo0() {
        switch(OooOO0o(OooOoo, 1)) {
            case 3: goto L10;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L8;
            default: goto L4;
        };
    L4:
        return 0;
    L6:
        return 90;
    L8:
        return C2788o0Oo0O00.OooOoOO;
    L10:
        return 180;
    }

    public final void OooOooO(OooO r3) throws IOException {
        byte[] r0 = o0O0Oo0o;
        r3.OooO0Oo(r0.length);
        byte[] r1 = new byte[r3.available()];
        r3.readFully(r1);
        this.OooOOOo = r0.length;
        Ooooooo(r1, 0);
    }

    @InterfaceC0711Ka
    public byte[] OooOooo() {
        int r0 = this.OooOOOO;
        if (r0 == 6) goto L10;
        if (r0 == 7) goto L10;
        return null;
    L10:
        return Oooo00O();
    }

    public final void Oooo0(OooO0O0 r6) throws IOException {
        if (OooOo0o == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("getWebpAttributes starting with: ");
        r0.append(r6);
    L5:
        r6.OooO0OO(ByteOrder.LITTLE_ENDIAN);
        r6.OooO0Oo(o00ooOo.length);
        int r1 = r6.readInt() + 8;
        byte[] r2 = o00ooOoO;
        r6.OooO0Oo(r2.length);
        int r3 = r2.length + 8;
    L30:
        byte[] r4 = new byte[4];     // Catch: EOFException -> L28
        if (r6.read(r4) != 4) goto L27;
        int r5 = r6.readInt();     // Catch: EOFException -> L28
        int r7 = r3 + 8;     // Catch: EOFException -> L28
        if (Arrays.equals(o00ooo00, r4) == true) goto L11;
        if ((r5 % 2) != 1) goto L19;
        r5 = r5 + 1;     // Catch: EOFException -> L28
    L19:
        r3 = r7 + r5;     // Catch: EOFException -> L28
        if (r3 == r1) goto L35;
        if (r3 > r1) goto L25;
        r6.OooO0Oo(r5);     // Catch: EOFException -> L28
        goto L30
    L25:
        throw new IOException("Encountered WebP file with invalid chunk size");     // Catch: EOFException -> L28
    L35:
        return;
    L11:
        byte[] r8 = new byte[r5];     // Catch: EOFException -> L28
        if (r6.read(r8) != r5) goto L15;
        this.OooOOOo = r7;     // Catch: EOFException -> L28
        Ooooooo(r8, 0);     // Catch: EOFException -> L28
        o0OO00O(new OooO0O0(r8));     // Catch: EOFException -> L28
        return;
    L15:
        throw new IOException("Failed to read given length for given PNG chunk type: " + C3859oOoOOoO0.OooO00o(r4));     // Catch: EOFException -> L28
    L27:
        throw new IOException("Encountered invalid length while parsing WebP chunktype");     // Catch: EOFException -> L28
    L29:
        throw new IOException("Encountered corrupt WebP file.");
    }

    @InterfaceC0711Ka
    public Bitmap Oooo000() {
        if (this.OooO == true) goto L6;
        return null;
    L6:
        if (this.OooOOO != null) goto L8;
        this.OooOOO = Oooo00O();
    L8:
        int r0 = this.OooOOOO;
        int r3 = 0;
        if (r0 == 6) goto L25;
        if (r0 == 7) goto L25;
        if (r0 != 1) goto L23;
        int r1 = this.OooOOO.length / 3;
        int[] r2 = new int[r1];
    L16:
        if (r3 >= r1) goto L18;
        byte[] r4 = this.OooOOO;
        int r5 = r3 * 3;
        r2[r3] = ((r4[r5] << 16) + (r4[r5 + 1] << 8)) + r4[r5 + 2];
        r3 = r3 + 1;
        goto L16
    L18:
        C3855OooO0Oo r6 = this.OooO0o[4].get(o000o0oO);
        C3855OooO0Oo r7 = this.OooO0o[4].get(o000o0oo);
        if (r6 == null) goto L23;
        if (r7 == null) goto L23;
        int r8 = r6.OooOOOo(this.OooO0oo);
        return Bitmap.createBitmap(r2, r7.OooOOOo(this.OooO0oo), r8, Bitmap.Config.ARGB_8888);
    L23:
        return null;
    L25:
        return BitmapFactory.decodeByteArray(this.OooOOO, 0, this.OooOOO0);
    }

    @InterfaceC0711Ka
    public byte[] Oooo00O() {
        InputStream r1 = null;
        if (this.OooO == true) goto L5;
        return null;
    L5:
        byte[] r0 = this.OooOOO;
        if (r0 == null) goto L60;
        return r0;
    L60:
        InputStream r2 = this.OooO0OO;     // Catch: Throwable -> L22 Exception -> L24
        if (r2 == null) goto L20;
    L16:
        FileDescriptor r3 = null;
    L53:
        C3859oOoOOoO0.OooO0OO(r2);
        if (r3 == null) goto L56;
        C3859oOoOOoO0.OooO0O0(r3);
    L56:
        return null;
    L14:
        th = move-exception;
        r1 = r2;
        Throwable r4 = th;
        r3 = null;
    L49:
        C3859oOoOOoO0.OooO0OO(r1);
        if (r3 == null) goto L63;
        C3859oOoOOoO0.OooO0O0(r3);
        throw r4;
    L63:
        throw r4;
    L11:
        if (r2.markSupported() == false) goto L17;
        r2.reset();     // Catch: Throwable -> L14 Exception -> L16
    L13:
        r3 = null;
    L57:
    L38:
        th = move-exception;
        Throwable r9 = th;
        r1 = r2;
    L40:
        r4 = r9;
        goto L49
    L30:
        if (r2.skip(this.OooOO0o + this.OooOOOo) != (this.OooOO0o + this.OooOOOo)) goto L45;
        byte[] r5 = new byte[this.OooOOO0];     // Catch: Throwable -> L38 Exception -> L41
        if (r2.read(r5) != this.OooOOO0) goto L43;
        this.OooOOO = r5;     // Catch: Throwable -> L38 Exception -> L41
        C3859oOoOOoO0.OooO0OO(r2);
        if (r3 == null) goto L37;
        C3859oOoOOoO0.OooO0O0(r3);
    L37:
        return r5;
    L43:
        throw new IOException("Corrupted image");     // Catch: Throwable -> L38 Exception -> L41
    L45:
        throw new IOException("Corrupted image");     // Catch: Throwable -> L38 Exception -> L41
    L17:
        C3859oOoOOoO0.OooO0OO(r2);
        return null;
    L20:
        if (this.OooO00o == null) goto L25;
        r2 = new FileInputStream(this.OooO00o);     // Catch: Throwable -> L22 Exception -> L24
        goto L13
    L25:
        FileDescriptor r6 = C3859oOoOOoO0.OooO00o.OooO0O0(this.OooO0O0);     // Catch: Throwable -> L22 Exception -> L24
        C3859oOoOOoO0.OooO00o.OooO0OO(r6, 0, OsConstants.SEEK_SET);     // Catch: Throwable -> L46 Exception -> L48
        r3 = r6;
        r2 = new FileInputStream(r6);     // Catch: Throwable -> L46 Exception -> L48
        goto L57
    L48:
        r3 = r6;
        r2 = null;
    L46:
        th = move-exception;
        r9 = th;
        r3 = r6;
    L24:
        r2 = null;
        r3 = null;
    L22:
        th = move-exception;
        r4 = th;
        r3 = null;
        goto L49
    }

    @InterfaceC0711Ka
    public long[] Oooo00o() {
        if (this.OooOo00 == true) goto L15;
        if (this.OooO == true) goto L7;
        return null;
    L7:
        if (this.OooOO0 == false) goto L12;
        if (this.OooOO0O == true) goto L12;
        return null;
    L12:
        return new long[]{this.OooOO0o + this.OooOOOo, this.OooOOO0};
    L15:
        throw new IllegalStateException("The underlying file has been modified since being parsed");
    }

    public final void Oooo0OO(OooO0O0 r5, HashMap r6) throws IOException {
        C3855OooO0Oo r0 = (C3855OooO0Oo) r6.get(Oooo0oO);
        C3855OooO0Oo r7 = (C3855OooO0Oo) r6.get(Oooo0oo);
        if (r0 == null) goto L22;
        if (r7 == null) goto L23;
        int r1 = r0.OooOOOo(this.OooO0oo);
        int r8 = r7.OooOOOo(this.OooO0oo);
        if (this.OooO0Oo != 7) goto L8;
        r1 = r1 + this.OooOOo0;
    L8:
        if (r1 <= 0) goto L19;
        if (r8 <= 0) goto L19;
        this.OooO = true;
        if (this.OooO00o == null) goto L13;
    L17:
        this.OooOO0o = r1;
        this.OooOOO0 = r8;
        goto L19
    L13:
        if (this.OooO0OO != null) goto L17;
        if (this.OooO0O0 != null) goto L17;
        byte[] r2 = new byte[r8];
        r5.skip(r1);
        r5.read(r2);
        this.OooOOO = r2;
    L19:
        if (OooOo0o == false) goto L24;
        StringBuilder r9 = new StringBuilder();
        r9.append("Setting thumbnail attributes with offset: ");
        r9.append(r1);
        r9.append(", length: ");
        r9.append(r8);
        return;
    L24:
        return;
    L23:
        return;
    }

    public boolean Oooo0o(@InterfaceC1485da String r1) {
        if (OooOOo0(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void Oooo0o0(OooO0O0 r19, HashMap r20) throws IOException {
        C3855OooO0Oo r3 = (C3855OooO0Oo) r20.get(Oooo0OO);
        C3855OooO0Oo r2 = (C3855OooO0Oo) r20.get(Oooo0o);
        if (r3 == null) goto L49;
        if (r2 == null) goto L50;
        long[] r4 = C3859oOoOOoO0.OooO0Oo(r3.OooOOo(this.OooO0oo));
        long[] r5 = C3859oOoOOoO0.OooO0Oo(r2.OooOOo(this.OooO0oo));
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.length == 0) goto L54;
        if (r5 != null) goto L12;
        return;
    L12:
        if (r5.length != 0) goto L15;
        return;
    L15:
        if (r4.length == r5.length) goto L17;
        return;
    L17:
        int r6 = r5.length;
        long r7 = 0;
        int r8 = 0;
    L18:
        if (r8 >= r6) goto L20;
        r7 = r7 + r5[r8];
        r8 = r8 + 1;
        goto L18
    L20:
        int r9 = (int) r7;
        byte[] r10 = new byte[r9];
        int r11 = 1;
        this.OooOO0O = true;
        this.OooOO0 = true;
        this.OooO = true;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
    L22:
        if (r12 >= r4.length) goto L40;
        int r15 = (int) r4[r12];
        int r16 = (int) r5[r12];
        if (r12 < (r4.length - r11)) goto L26;
    L28:
        int r17 = r15 - r13;
        if (r17 < 0) goto L30;
        long r18 = r17;
        if (r19.skip(r18) != r18) goto L33;
        int r21 = r13 + r17;
        byte[] r110 = new byte[r16];
        if (r19.read(r110) != r16) goto L38;
        r13 = r21 + r16;
        System.arraycopy(r110, 0, r10, r14, r16);
        r14 = r14 + r16;
        r12 = r12 + 1;
        r11 = 1;
        goto L22
    L38:
        StringBuilder r1 = new StringBuilder();
        r1.append("Failed to read ");
        r1.append(r16);
    L34:
        r1.append(" bytes.");
        return;
    L33:
        r1 = new StringBuilder();
        r1.append("Failed to skip ");
        r1.append(r17);
        goto L34
    L30:
        return;
    L26:
        if ((r15 + r16) == r4[r12 + 1]) goto L28;
        this.OooOO0O = false;
        goto L28
    L40:
        this.OooOOO = r10;
        if (this.OooOO0O == false) goto L53;
        this.OooOO0o = (int) r4[0];
        this.OooOOO0 = r9;
        return;
    L53:
        return;
    L54:
        return;
    L50:
        return;
    }

    public boolean Oooo0oO() {
        return this.OooO;
    }

    public final void Oooo0oo(String r3) throws IOException {
        if (r3 == null) goto L18;
        FileInputStream r0 = null;
        this.OooO0OO = null;
        this.OooO00o = r3;
        FileInputStream r1 = new FileInputStream(r3);     // Catch: Throwable -> L14
    L8:
        th = th;
        r0 = r1;
    L15:
        C3859oOoOOoO0.OooO0OO(r0);
        throw th;
    L6:
        if (OoooOOo(r1.getFD()) == false) goto L10;
        this.OooO0O0 = r1.getFD();     // Catch: Throwable -> L8
    L11:
        OooooOO(r1);     // Catch: Throwable -> L8
        C3859oOoOOoO0.OooO0OO(r1);
        return;
    L10:
        this.OooO0O0 = null;     // Catch: Throwable -> L8
    L14:
        th = th;
        goto L15
    L18:
        throw new NullPointerException("filename cannot be null");
    }

    public final boolean OoooO(byte[] r4) throws IOException {
        boolean r0 = false;
        OooO0O0 r1 = null;
        OooO0O0 r2 = new OooO0O0(r4);     // Catch: Throwable -> L15 Exception -> L17
        ByteOrder r5 = OoooooO(r2);     // Catch: Throwable -> L12 Exception -> L14
        this.OooO0oo = r5;     // Catch: Throwable -> L12 Exception -> L14
        r2.OooO0OO(r5);     // Catch: Throwable -> L12 Exception -> L14
        short r6 = r2.readShort();     // Catch: Throwable -> L12 Exception -> L14
    L6:
        if (r6 != 20306) goto L8;
    L9:
        r0 = true;
    L10:
        r2.close();
        return r0;
    L8:
        if (r6 != 21330) goto L10;
    L14:
        r1 = r2;
    L12:
        th = th;
        r1 = r2;
    L18:
        if (r1 == null) goto L20;
        r1.close();
    L20:
        throw th;
    L15:
        th = th;
    L21:
        if (r1 == null) goto L23;
        r1.close();
    L23:
        return false;
    }

    public final boolean OoooO0(byte[] r15) throws IOException {
        OooO0O0 r1 = null;
        OooO0O0 r2 = new OooO0O0(r15);     // Catch: Throwable -> L49 Exception -> L51
        goto L55
    L60:
        long r3 = r2.readInt();     // Catch: Throwable -> L15 Exception -> L17
        byte[] r5 = new byte[4];     // Catch: Throwable -> L15 Exception -> L17
        r2.read(r5);     // Catch: Throwable -> L15 Exception -> L17
        if (Arrays.equals(r5, o00oo0OO) == true) goto L9;
        r2.close();
        return false;
    L9:
        if (r3 != 1) goto L18;
        r3 = r2.readLong();     // Catch: Throwable -> L15 Exception -> L17
        long r9 = 16;
        if (r3 >= 16) goto L20;
        r2.close();
        return false;
    L20:
        if (r3 > r15.length) goto L22;
    L23:
        long r4 = r3 - r9;
        if (r4 >= 8) goto L27;
        r2.close();
        return false;
    L27:
        byte[] r16 = new byte[4];     // Catch: Throwable -> L15 Exception -> L17
        long r6 = 0;
        boolean r10 = false;
        boolean r11 = false;
    L28:
        if (r6 >= (r4 / 4)) goto L48;
        if (r2.read(r16) != 4) goto L32;
        if (r6 == 1) goto L47;
        if (Arrays.equals(r16, o00oo0O0) == false) goto L41;
        r10 = true;
    L43:
        if (r10 == false) goto L47;
        if (r11 == false) goto L47;
        r2.close();
        return true;
    L41:
        if (Arrays.equals(r16, o00oo0O) == false) goto L43;
        r11 = true;
    L47:
        r6 = r6 + 1;
        goto L28
    L32:
        r2.close();
        return false;
    L48:
        r2.close();
    L57:
        return false;
    L22:
        r3 = r15.length;     // Catch: Throwable -> L15 Exception -> L17
        goto L23
    L18:
        r9 = 8;
    L17:
        r1 = r2;
    L15:
        th = th;
        r1 = r2;
    L52:
        if (r1 == null) goto L54;
        r1.close();
    L54:
        throw th;
    L49:
        th = th;
    L55:
        if (r1 == null) goto L57;
        r1.close();
        goto L57
    }

    public boolean OoooO00() {
        int r0 = OooOO0o(OooOoo, 1);
        if (r0 != 2) goto L5;
    L12:
        return true;
    L5:
        if (r0 == 7) goto L12;
        if (r0 == 4) goto L12;
        if (r0 == 5) goto L12;
        return false;
    }

    public final boolean OoooOO0(byte[] r5) throws IOException {
        int r1 = 0;
    L3:
        byte[] r2 = o00ooO0o;
        if (r1 >= r2.length) goto L9;
        if (r5[r1] != r2[r1]) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    public final boolean OoooOOO(byte[] r4) throws IOException {
        boolean r0 = false;
        OooO0O0 r1 = null;
        OooO0O0 r2 = new OooO0O0(r4);     // Catch: Throwable -> L13 Exception -> L15
        ByteOrder r5 = OoooooO(r2);     // Catch: Throwable -> L10 Exception -> L12
        this.OooO0oo = r5;     // Catch: Throwable -> L10 Exception -> L12
        r2.OooO0OO(r5);     // Catch: Throwable -> L10 Exception -> L12
    L6:
        if (r2.readShort() != 85) goto L8;
        r0 = true;
    L8:
        r2.close();
        return r0;
    L12:
        r1 = r2;
    L10:
        th = th;
        r1 = r2;
    L16:
        if (r1 == null) goto L18;
        r1.close();
    L18:
        throw th;
    L13:
        th = th;
    L19:
        if (r1 == null) goto L21;
        r1.close();
    L21:
        return false;
    }

    public final boolean OoooOo0(HashMap r6) throws IOException {
        C3855OooO0Oo r0 = (C3855OooO0Oo) r6.get(OooOoO);
        if (r0 == null) goto L20;
        int[] r1 = (int[]) r0.OooOOo(this.OooO0oo);
        int[] r2 = o00oOOOo;
        if (Arrays.equals(r2, r1) == false) goto L8;
        return true;
    L8:
        if (this.OooO0Oo != 3) goto L22;
        C3855OooO0Oo r7 = (C3855OooO0Oo) r6.get(OooOoo0);
        if (r7 == null) goto L23;
        int r8 = r7.OooOOOo(this.OooO0oo);
        if (r8 != 1) goto L16;
        if (Arrays.equals(r1, o00oOOoO) == false) goto L16;
    L19:
        return true;
    L16:
        if (r8 == 6) goto L18;
        return false;
    L18:
        if (Arrays.equals(r1, r2) == true) goto L19;
        return false;
    L23:
        return false;
    L22:
        return false;
    L20:
        return false;
    }

    public final boolean Ooooo00(HashMap r3) throws IOException {
        C3855OooO0Oo r0 = (C3855OooO0Oo) r3.get(OooOoO0);
        C3855OooO0Oo r4 = (C3855OooO0Oo) r3.get(OooOo);
        if (r0 == null) goto L10;
        if (r4 == null) goto L12;
        int r1 = r0.OooOOOo(this.OooO0oo);
        int r5 = r4.OooOOOo(this.OooO0oo);
        if (r1 > 512) goto L13;
        if (r5 > 512) goto L14;
        return true;
    L14:
        return false;
    L13:
        return false;
    L12:
        return false;
    L10:
        return false;
    }

    public boolean Ooooo0o() {
        if (this.OooO == true) goto L5;
        return false;
    L5:
        int r0 = this.OooOOOO;
        if (r0 != 6) goto L8;
        return true;
    L8:
        if (r0 == 7) goto L13;
        return false;
    L13:
        return true;
    }

    public final boolean OooooO0(byte[] r5) throws IOException {
        int r1 = 0;
    L3:
        byte[] r2 = o00ooOo;
        if (r1 >= r2.length) goto L9;
        if (r5[r1] != r2[r1]) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return false;
    L9:
        int r3 = 0;
    L10:
        byte[] r4 = o00ooOoO;
        if (r3 >= r4.length) goto L16;
        if (r5[(o00ooOo.length + r3) + 4] != r4[r3]) goto L14;
        r3 = r3 + 1;
        goto L10
    L14:
        return false;
    L16:
        return true;
    }

    public final void OooooOO(@InterfaceC1485da InputStream r5) {
        if (r5 == null) goto L53;
        int r1 = 0;
    L54:
    L7:
        th = move-exception;
        OooO00o();
        if (OooOo0o == false) goto L51;
        Oooooo();
    L51:
        throw th;
    L43:
        boolean r6 = OooOo0o;     // Catch: Throwable -> L7
        OooO00o();
        if (r6 == false) goto L57;
    L42:
        Oooooo();
        return;
    L57:
        return;
    L5:
        if (r1 >= o0O0OOOo.length) goto L10;
        this.OooO0o[r1] = new HashMap();     // Catch: Throwable -> L7 Throwable -> L43
        r1 = r1 + 1;     // Catch: Throwable -> L7 Throwable -> L43
        goto L54
    L10:
        if (this.OooO0o0 == true) goto L13;
        BufferedInputStream r2 = new BufferedInputStream(r5, 5000);     // Catch: Throwable -> L7 Throwable -> L43
        this.OooO0Oo = OooOo0o(r2);     // Catch: Throwable -> L7 Throwable -> L43
        r5 = r2;
    L13:
        if (oo0o0Oo(this.OooO0Oo) == false) goto L28;
        OooO r0 = new OooO(r5);     // Catch: Throwable -> L7 Throwable -> L43
        if (this.OooO0o0 == false) goto L17;
        OooOooO(r0);     // Catch: Throwable -> L7 Throwable -> L43
    L27:
        r0.OooO0o0(this.OooOOOo);     // Catch: Throwable -> L7 Throwable -> L43
        o0OO00O(r0);     // Catch: Throwable -> L7 Throwable -> L43
    L40:
        OooO00o();
        if (OooOo0o == true) goto L42;
        return;
    L17:
        int r7 = this.OooO0Oo;     // Catch: Throwable -> L7 Throwable -> L43
        if (r7 != 12) goto L21;
        OooOOoo(r0);     // Catch: Throwable -> L7 Throwable -> L43
        goto L27
    L21:
        if (r7 != 7) goto L24;
        OooOo(r0);     // Catch: Throwable -> L7 Throwable -> L43
        goto L27
    L24:
        if (r7 != 10) goto L26;
        OooOoo(r0);     // Catch: Throwable -> L7 Throwable -> L43
        goto L27
    L26:
        OooOoOO(r0);     // Catch: Throwable -> L7 Throwable -> L43
        goto L27
    L28:
        OooO0O0 r3 = new OooO0O0(r5);     // Catch: Throwable -> L7 Throwable -> L43
        int r8 = this.OooO0Oo;     // Catch: Throwable -> L7 Throwable -> L43
        if (r8 != 4) goto L32;
        OooOo00(r3, 0, 0);     // Catch: Throwable -> L7 Throwable -> L43
        goto L40
    L32:
        if (r8 != 13) goto L35;
        OooOoO0(r3);     // Catch: Throwable -> L7 Throwable -> L43
        goto L40
    L35:
        if (r8 != 9) goto L38;
        OooOoO(r3);     // Catch: Throwable -> L7 Throwable -> L43
        goto L40
    L38:
        if (r8 != 14) goto L40;
        Oooo0(r3);     // Catch: Throwable -> L7 Throwable -> L43
        goto L40
    L53:
        throw new NullPointerException("inputstream shouldn't be null");
    }

    public final void Oooooo() {
        int r0 = 0;
    L4:
        if (r0 >= this.OooO0o.length) goto L10;
        StringBuilder r1 = new StringBuilder();
        r1.append("The size of tag group[");
        r1.append(r0);
        r1.append("]: ");
        r1.append(this.OooO0o[r0].size());
        Iterator<Map.Entry<String, C3855OooO0Oo>> r2 = this.OooO0o[r0].entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        Map.Entry<String, C3855OooO0Oo> r3 = r2.next();
        C3855OooO0Oo r4 = r3.getValue();
        StringBuilder r5 = new StringBuilder();
        r5.append("tagName: ");
        r5.append(r3.getKey());
        r5.append(", tagType: ");
        r5.append(r4.toString());
        r5.append(", tagValue: '");
        r5.append(r4.OooOOo0(this.OooO0oo));
        r5.append("'");
        goto L7
    L9:
        r0 = r0 + 1;
        goto L4
    }

    public final void Oooooo0(OooO0O0 r4) throws IOException {
        ByteOrder r0 = OoooooO(r4);
        this.OooO0oo = r0;
        r4.OooO0OO(r0);
        int r1 = r4.readUnsignedShort();
        int r2 = this.OooO0Oo;
        if (r2 != 7) goto L5;
    L11:
        int r3 = r4.readInt();
        if (r3 < 8) goto L18;
        int r5 = r3 - 8;
        if (r5 <= 0) goto L19;
        r4.OooO0Oo(r5);
        return;
    L19:
        return;
    L18:
        throw new IOException("Invalid first Ifd offset: " + r3);
    L5:
        if (r2 == 10) goto L11;
        if (r1 == 42) goto L11;
        throw new IOException("Invalid start code: " + Integer.toHexString(r1));
    }

    public final ByteOrder OoooooO(OooO0O0 r4) throws IOException {
        short r5 = r4.readShort();
        if (r5 == 18761) goto L11;
        if (r5 != 19789) goto L9;
        return ByteOrder.BIG_ENDIAN;
    L9:
        throw new IOException("Invalid byte order: " + Integer.toHexString(r5));
    L11:
        return ByteOrder.LITTLE_ENDIAN;
    }

    public final void Ooooooo(byte[] r2, int r3) throws IOException {
        OooO r0 = new OooO(r2);
        Oooooo0(r0);
        o0OoOo0(r0, r3);
    }

    public final void o000000() throws IOException {
        o0O0O00(0, 5);
        o0O0O00(0, 4);
        o0O0O00(5, 4);
        C3855OooO0Oo r3 = this.OooO0o[1].get(OooooOo);
        C3855OooO0Oo r4 = this.OooO0o[1].get(Oooooo0);
        if (r3 == null) goto L7;
        if (r4 == null) goto L7;
        this.OooO0o[0].put(OooOo, r3);
        this.OooO0o[0].put(OooOoO0, r4);
    L7:
        if (this.OooO0o[4].isEmpty() == true) goto L9;
    L11:
        Ooooo00(this.OooO0o[4]);
        o00O0O(0, o000oOoo, OooOoo);
        o00O0O(0, o000o0oO, OooOoO0);
        o00O0O(0, o000o0oo, OooOo);
        o00O0O(5, o000oOoo, OooOoo);
        o00O0O(5, o000o0oO, OooOoO0);
        o00O0O(5, o000o0oo, OooOo);
        o00O0O(4, OooOoo, o000oOoo);
        o00O0O(4, OooOoO0, o000o0oO);
        o00O0O(4, OooOo, o000o0oo);
        return;
    L9:
        if (Ooooo00(this.OooO0o[5]) == false) goto L11;
        HashMap<String, C3855OooO0Oo>[] r5 = this.OooO0o;
        r5[4] = r5[5];
        r5[5] = new HashMap();
        goto L11
    }

    public final int o000000O(OooO0OO r19) throws IOException {
        OooO0o[][] r7 = o0O0OOOo;
        int[] r8 = new int[r7.length];
        int[] r9 = new int[r7.length];
        OooO0o[] r10 = o0O0OOo;
        int r11 = r10.length;
        int r12 = 0;
    L3:
        if (r12 >= r11) goto L6;
        ooOO(r10[r12].OooO0O0);
        r12 = r12 + 1;
        goto L3
    L6:
        if (this.OooO == true) goto L8;
    L11:
        int r13 = 0;
    L13:
        if (r13 >= o0O0OOOo.length) goto L22;
        Object[] r15 = this.OooO0o[r13].entrySet().toArray();
        int r2 = r15.length;
        int r3 = 0;
    L15:
        if (r3 >= r2) goto L20;
        Map.Entry r16 = (Map.Entry) r15[r3];
        if (r16.getValue() != null) goto L19;
        this.OooO0o[r13].remove(r16.getKey());
    L19:
        r3 = r3 + 1;
        goto L15
    L20:
        r13 = r13 + 1;
        goto L13
    L22:
        if (this.OooO0o[1].isEmpty() == true) goto L25;
        this.OooO0o[0].put(o0O0OOo[1].OooO0O0, C3855OooO0Oo.OooO(0, this.OooO0oo));
    L25:
        if (this.OooO0o[2].isEmpty() == true) goto L28;
        this.OooO0o[0].put(o0O0OOo[2].OooO0O0, C3855OooO0Oo.OooO(0, this.OooO0oo));
    L28:
        if (this.OooO0o[3].isEmpty() == true) goto L31;
        this.OooO0o[1].put(o0O0OOo[3].OooO0O0, C3855OooO0Oo.OooO(0, this.OooO0oo));
    L31:
        if (this.OooO == true) goto L33;
    L36:
        int r4 = 0;
    L38:
        if (r4 >= o0O0OOOo.length) goto L46;
        Iterator<Map.Entry<String, C3855OooO0Oo>> r5 = this.OooO0o[r4].entrySet().iterator();
        int r6 = 0;
    L41:
        if (r5.hasNext() == false) goto L45;
        int r14 = r5.next().getValue().OooOOoo();
        if (r14 <= 4) goto L41;
        r6 = r6 + r14;
        goto L41
    L45:
        r9[r4] = r9[r4] + r6;
        r4 = r4 + 1;
        goto L38
    L46:
        int r17 = 0;
        int r18 = 8;
    L48:
        if (r17 >= o0O0OOOo.length) goto L54;
        if (this.OooO0o[r17].isEmpty() == true) goto L52;
        r8[r17] = r18;
        r18 = r18 + (((this.OooO0o[r17].size() * 12) + 6) + r9[r17]);
    L52:
        r17 = r17 + 1;
        goto L48
    L54:
        if (this.OooO == false) goto L61;
        if (this.OooOO0 == false) goto L58;
        this.OooO0o[4].put(Oooo0OO, C3855OooO0Oo.OooOOO0(r18, this.OooO0oo));
    L59:
        this.OooOO0o = r18;
        r18 = r18 + this.OooOOO0;
        goto L61
    L58:
        this.OooO0o[4].put(Oooo0oO, C3855OooO0Oo.OooO(r18, this.OooO0oo));
    L61:
        if (this.OooO0Oo != 4) goto L64;
        r18 = r18 + 8;
    L64:
        if (OooOo0o == false) goto L70;
        int r20 = 0;
    L67:
        if (r20 >= o0O0OOOo.length) goto L70;
        String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", new Object[]{Integer.valueOf(r20), Integer.valueOf(r8[r20]), Integer.valueOf(this.OooO0o[r20].size()), Integer.valueOf(r9[r20]), Integer.valueOf(r18)});
        r20 = r20 + 1;
    L70:
        if (this.OooO0o[1].isEmpty() == true) goto L73;
        this.OooO0o[0].put(o0O0OOo[1].OooO0O0, C3855OooO0Oo.OooO(r8[1], this.OooO0oo));
    L73:
        if (this.OooO0o[2].isEmpty() == true) goto L76;
        this.OooO0o[0].put(o0O0OOo[2].OooO0O0, C3855OooO0Oo.OooO(r8[2], this.OooO0oo));
    L76:
        if (this.OooO0o[3].isEmpty() == true) goto L78;
        this.OooO0o[1].put(o0O0OOo[3].OooO0O0, C3855OooO0Oo.OooO(r8[3], this.OooO0oo));
    L78:
        int r21 = this.OooO0Oo;
        if (r21 != 4) goto L81;
        r19.OooO0oo(r18);
        r19.write(o0O0Oo0o);
    L88:
        if (this.OooO0oo != ByteOrder.BIG_ENDIAN) goto L90;
        short r22 = o0O0000o;
    L91:
        r19.OooO0Oo(r22);
        r19.OooO00o(this.OooO0oo);
        r19.OooO0oo(42);
        r19.OooO0o0(8);
        int r23 = 0;
    L93:
        if (r23 >= o0O0OOOo.length) goto L122;
        if (this.OooO0o[r23].isEmpty() == true) goto L120;
        r19.OooO0oo(this.OooO0o[r23].size());
        int r24 = ((r8[r23] + 2) + (this.OooO0o[r23].size() * 12)) + 4;
        Iterator<Map.Entry<String, C3855OooO0Oo>> r25 = this.OooO0o[r23].entrySet().iterator();
    L98:
        if (r25.hasNext() == false) goto L107;
        Map.Entry<String, C3855OooO0Oo> r26 = r25.next();
        int r110 = o0O0OOoo[r23].get(r26.getKey()).OooO00o;
        C3855OooO0Oo r27 = r26.getValue();
        int r111 = r27.OooOOoo();
        r19.OooO0oo(r110);
        r19.OooO0oo(r27.OooO00o);
        r19.OooO0OO(r27.OooO0O0);
        if (r111 > 4) goto L101;
        r19.write(r27.OooO0Oo);
        if (r111 >= 4) goto L98;
    L104:
        if (r111 >= 4) goto L98;
        r19.OooO0O0(0);
        r111 = r111 + 1;
        goto L104
    L101:
        r19.OooO0o0(r24);
        r24 = r24 + r111;
        goto L98
    L107:
        if (r23 == 0) goto L109;
    L111:
        r19.OooO0o0(0);
    L112:
        Iterator<Map.Entry<String, C3855OooO0Oo>> r28 = this.OooO0o[r23].entrySet().iterator();
    L114:
        if (r28.hasNext() == false) goto L120;
        byte[] r29 = r28.next().getValue().OooO0Oo;
        if (r29.length <= 4) goto L114;
        r19.write(r29, 0, r29.length);
        goto L114
    L109:
        if (this.OooO0o[4].isEmpty() == true) goto L111;
        r19.OooO0o0(r8[4]);
    L120:
        r23 = r23 + 1;
        goto L93
    L122:
        if (this.OooO == false) goto L125;
        r19.write(Oooo00O());
    L125:
        if (this.OooO0Oo == 14) goto L127;
    L129:
        r19.OooO00o(ByteOrder.BIG_ENDIAN);
        return r18;
    L127:
        if ((r18 % 2) != 1) goto L129;
        r19.OooO0O0(0);
        goto L129
    L90:
        r22 = o0O0000O;
        goto L91
    L81:
        if (r21 == 13) goto L85;
        if (r21 != 14) goto L88;
        r19.write(o00ooo00);
        r19.OooO0OO(r18);
        goto L88
    L85:
        r19.OooO0OO(r18);
        r19.write(o00ooO);
        goto L88
    L33:
        if (this.OooOO0 == false) goto L35;
        this.OooO0o[4].put(Oooo0OO, C3855OooO0Oo.OooOOO0(0, this.OooO0oo));
        this.OooO0o[4].put(Oooo0o, C3855OooO0Oo.OooOOO0(this.OooOOO0, this.OooO0oo));
        goto L36
    L35:
        this.OooO0o[4].put(Oooo0oO, C3855OooO0Oo.OooO(0, this.OooO0oo));
        this.OooO0o[4].put(Oooo0oo, C3855OooO0Oo.OooO(this.OooOOO0, this.OooO0oo));
        goto L36
    L8:
        if (this.OooOO0 == false) goto L10;
        ooOO(Oooo0OO);
        ooOO(Oooo0o);
        goto L11
    L10:
        ooOO(Oooo0oO);
        ooOO(Oooo0oo);
        goto L11
    }

    public final void o000OOo(OooO r9, int r10) throws IOException {
        C3855OooO0Oo r0 = this.OooO0o[r10].get(o000oo0);
        C3855OooO0Oo r1 = this.OooO0o[r10].get(o000ooo);
        C3855OooO0Oo r2 = this.OooO0o[r10].get(o000ooOO);
        C3855OooO0Oo r3 = this.OooO0o[r10].get(o000ooO);
        C3855OooO0Oo r4 = this.OooO0o[r10].get(o000ooo0);
        if (r0 != null) goto L5;
        if (r1 == null) goto L31;
        if (r2 == null) goto L31;
        if (r3 == null) goto L31;
        if (r4 == null) goto L31;
        int r11 = r1.OooOOOo(this.OooO0oo);
        int r5 = r3.OooOOOo(this.OooO0oo);
        int r6 = r4.OooOOOo(this.OooO0oo);
        int r7 = r2.OooOOOo(this.OooO0oo);
        if (r5 <= r11) goto L34;
        if (r6 <= r7) goto L35;
        C3855OooO0Oo r12 = C3855OooO0Oo.OooOOO0(r5 - r11, this.OooO0oo);
        C3855OooO0Oo r8 = C3855OooO0Oo.OooOOO0(r6 - r7, this.OooO0oo);
        this.OooO0o[r10].put(OooOoO0, r12);
        this.OooO0o[r10].put(OooOo, r8);
        return;
    L35:
        return;
    L34:
        return;
    L31:
        o00Ooo(r9, r10);
        return;
    L5:
        if (r0.OooO00o != 5) goto L15;
        C3858OooO0oo[] r13 = (C3858OooO0oo[]) r0.OooOOo(this.OooO0oo);
        if (r13 != null) goto L9;
    L12:
        StringBuilder r14 = new StringBuilder();
        r14.append("Invalid crop size values. cropSize=");
        String r15 = Arrays.toString(r13);
    L13:
        r14.append(r15);
        return;
    L9:
        if (r13.length != 2) goto L12;
        C3855OooO0Oo r16 = C3855OooO0Oo.OooOO0O(r13[0], this.OooO0oo);
        C3855OooO0Oo r17 = C3855OooO0Oo.OooOO0O(r13[1], this.OooO0oo);
    L21:
        this.OooO0o[r10].put(OooOo, r16);
        this.OooO0o[r10].put(OooOoO0, r17);
        return;
    L15:
        int[] r18 = (int[]) r0.OooOOo(this.OooO0oo);
        if (r18 != null) goto L18;
    L22:
        r14 = new StringBuilder();
        r14.append("Invalid crop size values. cropSize=");
        r15 = Arrays.toString(r18);
        goto L13
    L18:
        if (r18.length != 2) goto L22;
        r16 = C3855OooO0Oo.OooOOO0(r18[0], this.OooO0oo);
        r17 = C3855OooO0Oo.OooOOO0(r18[1], this.OooO0oo);
        goto L21
    }

    public final boolean o000oOoO(byte[] r6) throws IOException {
        byte[] r0 = o00oo00O.getBytes(Charset.defaultCharset());
        int r2 = 0;
    L4:
        if (r2 >= r0.length) goto L9;
        if (r6[r2] != r0[r2]) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    public final void o00O0O(int r3, String r4, String r5) {
        if (this.OooO0o[r3].isEmpty() == false) goto L5;
        return;
    L5:
        if (this.OooO0o[r3].get(r4) == null) goto L9;
        HashMap<String, C3855OooO0Oo> r0 = this.OooO0o[r3];
        r0.put(r5, r0.get(r4));
        this.OooO0o[r3].remove(r4);
        return;
    }

    public void o00Oo0() {
        o0ooOOo(OooOoo, Integer.toString(1));
    }

    public final void o00Ooo(OooO r5, int r6) throws IOException {
        C3855OooO0Oo r0 = this.OooO0o[r6].get(OooOoO0);
        C3855OooO0Oo r1 = this.OooO0o[r6].get(OooOo);
        if (r0 == null) goto L5;
        if (r1 == null) goto L5;
        return;
    L5:
        C3855OooO0Oo r2 = this.OooO0o[r6].get(Oooo0oO);
        C3855OooO0Oo r3 = this.OooO0o[r6].get(Oooo0oo);
        if (r2 == null) goto L11;
        if (r3 == null) goto L12;
        int r4 = r2.OooOOOo(this.OooO0oo);
        int r7 = r2.OooOOOo(this.OooO0oo);
        r5.OooO0o0(r4);
        byte[] r8 = new byte[r7];
        r5.read(r8);
        OooOo00(new OooO0O0(r8), r4, r6);
        return;
    L12:
        return;
    }

    public void o00o0O(int r7) {
        if ((r7 % 90) != 0) goto L18;
        int r0 = OooOO0o(OooOoo, 1);
        List<Integer> r2 = o00O0O0o;
        int r4 = 0;
        if (r2.contains(Integer.valueOf(r0)) == false) goto L10;
        int r1 = (r2.indexOf(Integer.valueOf(r0)) + (r7 / 90)) % 4;
        if (r1 >= 0) goto L9;
    L8:
        r4 = 4;
    L9:
        r4 = r2.get(r1 + r4).intValue();
    L15:
        o0ooOOo(OooOoo, Integer.toString(r4));
        return;
    L10:
        r2 = o00O0OO0;
        if (r2.contains(Integer.valueOf(r0)) == false) goto L15;
        r1 = (r2.indexOf(Integer.valueOf(r0)) + (r7 / 90)) % 4;
        if (r1 >= 0) goto L9;
    L18:
        throw new IllegalArgumentException("degree should be a multiple of 90");
    }

    public final void o00oO0O(InputStream r20, OutputStream r21) throws IOException {
        if (OooOo0o == false) goto L5;
        StringBuilder r3 = new StringBuilder();
        r3.append("saveWebpAttributes starting with (inputStream: ");
        r3.append(r20);
        r3.append(", outputStream: ");
        r3.append(r21);
        r3.append(C5333v7.OooO0Oo);
    L5:
        ByteOrder r4 = ByteOrder.LITTLE_ENDIAN;
        OooO0O0 r5 = new OooO0O0(r20, r4);
        OooO0OO r6 = new OooO0OO(r21, r4);
        byte[] r2 = o00ooOo;
        C3859oOoOOoO0.OooO0o(r5, r6, r2.length);
        byte[] r7 = o00ooOoO;
        r5.OooO0Oo(r7.length + 4);
        ByteArrayOutputStream r8 = null;
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();     // Catch: Throwable -> L82 Exception -> L84
        OooO0OO r10 = new OooO0OO(r9, r4);     // Catch: Throwable -> L14 Exception -> L16
        int r11 = this.OooOOOo;     // Catch: Throwable -> L14 Exception -> L16
        if (r11 == 0) goto L18;
        C3859oOoOOoO0.OooO0o(r5, r10, (r11 - ((r2.length + 4) + r7.length)) - 8);     // Catch: Throwable -> L14 Exception -> L16
        r5.OooO0Oo(4);     // Catch: Throwable -> L14 Exception -> L16
        int r0 = r5.readInt();     // Catch: Throwable -> L14 Exception -> L16
        if ((r0 % 2) == 0) goto L12;
        r0 = r0 + 1;     // Catch: Throwable -> L14 Exception -> L16
    L12:
        r5.OooO0Oo(r0);     // Catch: Throwable -> L14 Exception -> L16
    L13:
        o000000O(r10);     // Catch: Throwable -> L14 Exception -> L16
    L77:
        C3859oOoOOoO0.OooO0o0(r5, r10);     // Catch: Throwable -> L14 Exception -> L16
        int r1 = r9.size();     // Catch: Throwable -> L14 Exception -> L16
        byte[] r12 = o00ooOoO;     // Catch: Throwable -> L14 Exception -> L16
        r6.OooO0OO(r1 + r12.length);     // Catch: Throwable -> L14 Exception -> L16
        r6.write(r12);     // Catch: Throwable -> L14 Exception -> L16
        r9.writeTo(r6);     // Catch: Throwable -> L14 Exception -> L16
        C3859oOoOOoO0.OooO0OO(r9);
        return;
    L18:
        byte[] r13 = new byte[4];     // Catch: Throwable -> L14 Exception -> L16
        if (r5.read(r13) != 4) goto L81;
        byte[] r14 = o00ooo0o;     // Catch: Throwable -> L14 Exception -> L16
        boolean r15 = false;
        boolean r16 = true;
        if (Arrays.equals(r13, r14) == false) goto L37;
        int r17 = r5.readInt();     // Catch: Throwable -> L14 Exception -> L16
        if ((r17 % 2) != 1) goto L25;
        int r18 = r17 + 1;     // Catch: Throwable -> L14 Exception -> L16
    L26:
        byte[] r19 = new byte[r18];     // Catch: Throwable -> L14 Exception -> L16
        r5.read(r19);     // Catch: Throwable -> L14 Exception -> L16
        byte r110 = (byte) (8 | r19[0]);     // Catch: Throwable -> L14 Exception -> L16
        r19[0] = r110;     // Catch: Throwable -> L14 Exception -> L16
        if (((r110 >> 1) & 1) != 1) goto L29;
        r15 = true;
    L29:
        r10.write(r14);     // Catch: Throwable -> L14 Exception -> L16
        r10.OooO0OO(r17);     // Catch: Throwable -> L14 Exception -> L16
        r10.write(r19);     // Catch: Throwable -> L14 Exception -> L16
        if (r15 == false) goto L36;
        OooO0Oo(r5, r10, o00oooOo, null);     // Catch: Throwable -> L14 Exception -> L16
    L32:
        byte[] r22 = new byte[4];     // Catch: Throwable -> L14 Exception -> L16
        r20.read(r22);     // Catch: Throwable -> L14 Exception -> L16
        if (Arrays.equals(r22, o00oooo0) == false) goto L13;
        OooO0o0(r5, r10, r22);     // Catch: Throwable -> L14 Exception -> L16
        goto L32
    L36:
        OooO0Oo(r5, r10, o00oooOO, o00oooO);     // Catch: Throwable -> L14 Exception -> L16
        goto L13
    L25:
        r18 = r17;
        goto L26
    L37:
        byte[] r23 = o00oooOO;     // Catch: Throwable -> L14 Exception -> L16
        if (Arrays.equals(r13, r23) == false) goto L40;
    L41:
        int r24 = r5.readInt();     // Catch: Throwable -> L14 Exception -> L16
        if ((r24 % 2) != 1) goto L44;
        int r25 = r24 + 1;     // Catch: Throwable -> L14 Exception -> L16
    L45:
        byte[] r111 = new byte[3];     // Catch: Throwable -> L14 Exception -> L16
        if (Arrays.equals(r13, r23) == false) goto L55;
        r5.read(r111);     // Catch: Throwable -> L14 Exception -> L16
        byte[] r112 = new byte[3];     // Catch: Throwable -> L14 Exception -> L16
        if (r5.read(r112) != 3) goto L53;
        if (Arrays.equals(o00ooo0, r112) == false) goto L53;
        int r113 = r5.readInt();     // Catch: Throwable -> L14 Exception -> L16
        r25 = r25 - 10;     // Catch: Throwable -> L14 Exception -> L16
        int r114 = (r113 << 2) >> 18;     // Catch: Throwable -> L14 Exception -> L16
        int r115 = (r113 << 18) >> 18;     // Catch: Throwable -> L14 Exception -> L16
        r16 = false;
    L66:
        r10.write(r14);     // Catch: Throwable -> L14 Exception -> L16
        r10.OooO0OO(10);     // Catch: Throwable -> L14 Exception -> L16
        byte[] r26 = new byte[10];     // Catch: Throwable -> L14 Exception -> L16
        if (r16 == false) goto L69;
        r26[0] = (byte) (r26[0] | 16);     // Catch: Throwable -> L14 Exception -> L16
    L69:
        r26[0] = (byte) (r26[0] | 8);     // Catch: Throwable -> L14 Exception -> L16
        int r116 = r115 - 1;     // Catch: Throwable -> L14 Exception -> L16
        int r117 = r114 - 1;     // Catch: Throwable -> L14 Exception -> L16
        r26[4] = (byte) r116;     // Catch: Throwable -> L14 Exception -> L16
        r26[5] = (byte) (r116 >> 8);     // Catch: Throwable -> L14 Exception -> L16
        r26[6] = (byte) (r116 >> 16);     // Catch: Throwable -> L14 Exception -> L16
        r26[7] = (byte) r117;     // Catch: Throwable -> L14 Exception -> L16
        r26[8] = (byte) (r117 >> 8);     // Catch: Throwable -> L14 Exception -> L16
        r26[9] = (byte) (r117 >> 16);     // Catch: Throwable -> L14 Exception -> L16
        r10.write(r26);     // Catch: Throwable -> L14 Exception -> L16
        r10.write(r13);     // Catch: Throwable -> L14 Exception -> L16
        r10.OooO0OO(r24);     // Catch: Throwable -> L14 Exception -> L16
        if (Arrays.equals(r13, r23) == false) goto L74;
        r10.write(r111);     // Catch: Throwable -> L14 Exception -> L16
        r10.write(o00ooo0);     // Catch: Throwable -> L14 Exception -> L16
    L72:
        r10.OooO0OO(r113);     // Catch: Throwable -> L14 Exception -> L16
    L76:
        C3859oOoOOoO0.OooO0o(r5, r10, r25);     // Catch: Throwable -> L14 Exception -> L16
        goto L13
    L74:
        if (Arrays.equals(r13, o00oooO) == false) goto L76;
        r10.write(47);     // Catch: Throwable -> L14 Exception -> L16
    L53:
        throw new IOException("Encountered error while checking VP8 signature");     // Catch: Throwable -> L14 Exception -> L16
    L55:
        if (Arrays.equals(r13, o00oooO) == true) goto L57;
        r113 = 0;
        r16 = false;
        r115 = 0;
        r114 = 0;
        goto L66
    L57:
        if (r5.readByte() != 47) goto L64;
        r113 = r5.readInt();     // Catch: Throwable -> L14 Exception -> L16
        r115 = (r113 & 16383) + 1;     // Catch: Throwable -> L14 Exception -> L16
        r114 = ((r113 & 268419072) >>> 14) + 1;     // Catch: Throwable -> L14 Exception -> L16
        if ((r113 & 268435456) != 0) goto L62;
        r16 = false;
    L62:
        r25 = r25 - 5;     // Catch: Throwable -> L14 Exception -> L16
        goto L66
    L64:
        throw new IOException("Encountered error while checking VP8L signature");     // Catch: Throwable -> L14 Exception -> L16
    L44:
        r25 = r24;
        goto L45
    L40:
        if (Arrays.equals(r13, o00oooO) == false) goto L77;
    L81:
        throw new IOException("Encountered invalid length while parsing WebP chunk type");     // Catch: Throwable -> L14 Exception -> L16
    L16:
        e = e;
        r8 = r9;
    L86:
        throw new IOException("Failed to save WebP file", e);     // Catch: Throwable -> L82
    L14:
        th = th;
        r8 = r9;
    L87:
        C3859oOoOOoO0.OooO0OO(r8);
        throw th;
    L84:
        e = e;
    L82:
        th = th;
        goto L87
    }

    public final void o00oO0o(InputStream r6, OutputStream r7) throws IOException {
        if (OooOo0o == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("savePngAttributes starting with (inputStream: ");
        r0.append(r6);
        r0.append(", outputStream: ");
        r0.append(r7);
        r0.append(C5333v7.OooO0Oo);
    L5:
        OooO0O0 r1 = new OooO0O0(r6);
        ByteOrder r2 = ByteOrder.BIG_ENDIAN;
        OooO0OO r8 = new OooO0OO(r7, r2);
        byte[] r9 = o00ooO0o;
        C3859oOoOOoO0.OooO0o(r1, r8, r9.length);
        int r3 = this.OooOOOo;
        if (r3 != 0) goto L8;
        int r10 = r1.readInt();
        r8.OooO0OO(r10);
        C3859oOoOOoO0.OooO0o(r1, r8, r10 + 8);
    L9:
        ByteArrayOutputStream r11 = null;
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: Throwable -> L16
        OooO0OO r12 = new OooO0OO(r4, r2);     // Catch: Throwable -> L14
        o000000O(r12);     // Catch: Throwable -> L14
        byte[] r13 = ((ByteArrayOutputStream) r12.OooOOoo).toByteArray();     // Catch: Throwable -> L14
        r8.write(r13);     // Catch: Throwable -> L14
        CRC32 r5 = new CRC32();     // Catch: Throwable -> L14
        r5.update(r13, 4, r13.length - 4);     // Catch: Throwable -> L14
        r8.OooO0OO((int) r5.getValue());     // Catch: Throwable -> L14
        C3859oOoOOoO0.OooO0OO(r4);
        C3859oOoOOoO0.OooO0o0(r1, r8);
        return;
    L14:
        th = th;
        r11 = r4;
    L17:
        C3859oOoOOoO0.OooO0OO(r11);
        throw th;
    L16:
        th = th;
        goto L17
    L8:
        C3859oOoOOoO0.OooO0o(r1, r8, (r3 - r9.length) - 8);
        r1.OooO0Oo(r1.readInt() + 8);
        goto L9
    }

    public void o00ooo() throws IOException {
        if (OoooOoO(this.OooO0Oo) == false) goto L108;
        if (this.OooO0O0 != null) goto L12;
        if (this.OooO00o != null) goto L12;
        throw new IOException("ExifInterface does not support saving attributes for the current input.");
    L12:
        if (this.OooO == true) goto L14;
    L20:
        this.OooOo00 = true;
        this.OooOOO = OooOooo();
        InputStream r1 = null;
        File r2 = File.createTempFile("temp", "tmp");     // Catch: Throwable -> L24 Exception -> L26
        if (this.OooO00o == null) goto L28;
        FileInputStream r3 = new FileInputStream(this.OooO00o);     // Catch: Throwable -> L24 Exception -> L26
    L125:
        FileOutputStream r6 = new FileOutputStream(r2);     // Catch: Throwable -> L98 Exception -> L100
    L127:
        C3859oOoOOoO0.OooO0o0(r3, r6);     // Catch: Throwable -> L94 Exception -> L96
        C3859oOoOOoO0.OooO0OO(r3);
        C3859oOoOOoO0.OooO0OO(r6);
        FileInputStream r7 = new FileInputStream(r2);     // Catch: Throwable -> L36 Exception -> L65
    L38:
        e = e;
        FileOutputStream r9 = null;
        r1 = r7;
    L40:
        Exception r8 = e;
        FileOutputStream r10 = r9;
    L129:
        InputStream r11 = new FileInputStream(r2);     // Catch: Throwable -> L80 Exception -> L82
    L74:
        Exception e = e;
    L118:
    L86:
        th = move-exception;
        th = th;
        r1 = r11;
    L88:
        C3859oOoOOoO0.OooO0OO(r1);     // Catch: Throwable -> L47
        C3859oOoOOoO0.OooO0OO(r10);     // Catch: Throwable -> L47
        throw th;     // Catch: Throwable -> L47
    L85:
        throw new IOException("Failed to save new file. Original file is stored in " + r2.getAbsolutePath(), e);     // Catch: Throwable -> L86
    L72:
        th = th;
        r1 = r11;
        goto L88
    L69:
        if (this.OooO00o != null) goto L76;
        C3859oOoOOoO0.OooO00o.OooO0OO(this.OooO0O0, 0, OsConstants.SEEK_SET);     // Catch: Throwable -> L72 Exception -> L74
        FileOutputStream r4 = new FileOutputStream(this.OooO0O0);     // Catch: Throwable -> L72 Exception -> L74
    L71:
        r10 = r4;
        C3859oOoOOoO0.OooO0o0(r11, r10);     // Catch: Throwable -> L72 Exception -> L74
        C3859oOoOOoO0.OooO0OO(r11);     // Catch: Throwable -> L47
        C3859oOoOOoO0.OooO0OO(r10);     // Catch: Throwable -> L47
        throw new IOException("Failed to save new file", r8);     // Catch: Throwable -> L47
    L76:
        r4 = new FileOutputStream(this.OooO00o);     // Catch: Throwable -> L72 Exception -> L74
        goto L71
    L82:
        e = move-exception;
        r11 = r1;
        e = e;
    L80:
        th = th;
        goto L88
    L34:
        if (this.OooO00o == null) goto L41;
        r10 = new FileOutputStream(this.OooO00o);     // Catch: Throwable -> L36 Exception -> L38
    L115:
        BufferedInputStream r12 = new BufferedInputStream(r7);     // Catch: Throwable -> L36 Exception -> L63
    L122:
        BufferedOutputStream r13 = new BufferedOutputStream(r10);     // Catch: Throwable -> L59 Exception -> L61
        int r14 = this.OooO0Oo;     // Catch: Throwable -> L47 Exception -> L49
        if (r14 != 4) goto L52;
        oo000o(r12, r13);     // Catch: Throwable -> L47 Exception -> L49
    L57:
        C3859oOoOOoO0.OooO0OO(r12);
        C3859oOoOOoO0.OooO0OO(r13);
        r2.delete();
        this.OooOOO = null;
        return;
    L52:
        if (r14 != 13) goto L55;
        o00oO0o(r12, r13);     // Catch: Throwable -> L47 Exception -> L49
        goto L57
    L55:
        if (r14 != 14) goto L57;
        o00oO0O(r12, r13);     // Catch: Throwable -> L47 Exception -> L49
    L49:
        e = move-exception;
        r8 = e;
        r1 = r7;
        goto L129
    L61:
        e = move-exception;
        r1 = r7;
        r8 = e;
    L59:
        th = th;
    L48:
        r1 = r12;
    L90:
        C3859oOoOOoO0.OooO0OO(r1);
        C3859oOoOOoO0.OooO0OO(0);
        if (0 != 0) goto L93;
        r2.delete();
    L93:
        throw th;
    L63:
        e = move-exception;
        r1 = r7;
        r8 = e;
        goto L129
    L41:
        C3859oOoOOoO0.OooO00o.OooO0OO(this.OooO0O0, 0, OsConstants.SEEK_SET);     // Catch: Throwable -> L36 Exception -> L38
        r10 = new FileOutputStream(this.OooO0O0);     // Catch: Throwable -> L36 Exception -> L38
    L36:
        th = th;
    L65:
        e = e;
        r9 = null;
    L47:
        th = th;
        goto L48
    L96:
        e = e;
    L97:
        r1 = r3;
    L111:
    L104:
        th = th;
    L105:
        C3859oOoOOoO0.OooO0OO(r1);
        C3859oOoOOoO0.OooO0OO(r6);
        throw th;
    L103:
        throw new IOException("Failed to copy original file to temp file", e);     // Catch: Throwable -> L104
    L94:
        th = th;
    L95:
        r1 = r3;
    L100:
        e = e;
        r6 = null;
    L98:
        th = th;
        r6 = null;
        goto L95
    L28:
        C3859oOoOOoO0.OooO00o.OooO0OO(this.OooO0O0, 0, OsConstants.SEEK_SET);     // Catch: Throwable -> L24 Exception -> L26
        r3 = new FileInputStream(this.OooO0O0);     // Catch: Throwable -> L24 Exception -> L26
    L26:
        e = e;
        r6 = null;
    L24:
        th = th;
        r6 = null;
        goto L105
    L14:
        if (this.OooOO0 == false) goto L20;
        if (this.OooOO0O == true) goto L20;
        throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
    L108:
        throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
    }

    public final void o0O0O00(int r6, int r7) throws IOException {
        if (this.OooO0o[r6].isEmpty() == false) goto L5;
        return;
    L5:
        if (this.OooO0o[r7].isEmpty() == true) goto L24;
        C3855OooO0Oo r0 = this.OooO0o[r6].get(OooOoO0);
        C3855OooO0Oo r2 = this.OooO0o[r6].get(OooOo);
        C3855OooO0Oo r1 = this.OooO0o[r7].get(OooOoO0);
        C3855OooO0Oo r3 = this.OooO0o[r7].get(OooOo);
        if (r0 == null) goto L20;
        if (r2 == null) goto L25;
        if (r1 == null) goto L21;
        if (r3 == null) goto L26;
        int r4 = r0.OooOOOo(this.OooO0oo);
        int r5 = r2.OooOOOo(this.OooO0oo);
        int r8 = r1.OooOOOo(this.OooO0oo);
        int r9 = r3.OooOOOo(this.OooO0oo);
        if (r4 >= r8) goto L22;
        if (r5 >= r9) goto L23;
        HashMap<String, C3855OooO0Oo>[] r10 = this.OooO0o;
        HashMap<String, C3855OooO0Oo> r11 = r10[r6];
        r10[r6] = r10[r7];
        r10[r7] = r11;
        return;
    L23:
        return;
    L22:
        return;
    L26:
        return;
    L21:
        return;
    L25:
        return;
    L20:
        return;
    }

    public final void o0OO00O(OooO0O0 r5) throws IOException {
        HashMap<String, C3855OooO0Oo> r0 = this.OooO0o[4];
        C3855OooO0Oo r1 = r0.get(OooOoOO);
        if (r1 == null) goto L13;
        int r2 = r1.OooOOOo(this.OooO0oo);
        this.OooOOOO = r2;
        if (r2 == 1) goto L11;
        if (r2 != 6) goto L8;
    L14:
        Oooo0OO(r5, r0);
        return;
    L8:
        if (r2 == 7) goto L11;
        return;
    L11:
        if (OoooOo0(r0) == false) goto L16;
        Oooo0o0(r5, r0);
        return;
    L16:
        return;
    L13:
        this.OooOOOO = 6;
        goto L14
    }

    public void o0OOO0o(Location r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        o0ooOOo(o000o0O0, r6.getProvider());
        o0Oo0oo(r6.getLatitude(), r6.getLongitude());
        o0ooOO0(r6.getAltitude());
        o0ooOOo(o000OOoO, "K");
        o0ooOOo(o000Oo00, new C3858OooO0oo((r6.getSpeed() * TimeUnit.HOURS.toSeconds(1)) / 1000.0f).toString());
        String[] r7 = o0.format(new Date(r6.getTime())).split("\\s+", -1);
        o0ooOOo(o000o0OO, r7[0]);
        o0ooOOo(o000OO00, r7[1]);
    }

    public void o0Oo0oo(double r5, double r7) {
        if (r5 < (-90.0d)) goto L27;
        if (r5 > 90.0d) goto L27;
        if (Double.isNaN(r5) == true) goto L27;
        if (r7 < (-180.0d)) goto L25;
        if (r7 > 180.0d) goto L25;
        if (Double.isNaN(r7) == true) goto L25;
        if (r5 < 0.0d) goto L17;
        String r2 = "N";
    L18:
        o0ooOOo(o000OO0O, r2);
        o0ooOOo(o000O0O0, OooO0O0(Math.abs(r5)));
        if (r7 < 0.0d) goto L21;
        String r6 = o00o0Ooo;
    L22:
        o0ooOOo(o000O0o0, r6);
        o0ooOOo(o000O0oO, OooO0O0(Math.abs(r7)));
        return;
    L21:
        r6 = o00o0o00;
        goto L22
    L17:
        r2 = o00o0OoO;
    L25:
        throw new IllegalArgumentException("Longitude value " + r7 + " is not valid.");
    L27:
        throw new IllegalArgumentException("Latitude value " + r5 + " is not valid.");
    }

    public final void o0OoOo0(OooO r29, int r30) throws IOException {
        int r5 = 5;
        char r7 = 0;
        char r8 = 1;
        this.OooO0oO.add(Integer.valueOf(r29.OooOo0));
        short r9 = r29.readShort();
        if (OooOo0o == false) goto L5;
        StringBuilder r10 = new StringBuilder();
        r10.append("numberOfDirectoryEntry: ");
        r10.append(r9);
    L5:
        if (r9 > 0) goto L7;
        return;
    L7:
        short r11 = 0;
    L8:
        if (r11 >= r9) goto L119;
        int r13 = r29.readUnsignedShort();
        int r14 = r29.readUnsignedShort();
        int r15 = r29.readInt();
        long r12 = ((long) r29.OooO00o()) + 4;
        OooO0o r3 = o0O0OOoO[r30].get(Integer.valueOf(r13));
        boolean r6 = OooOo0o;
        if (r6 == false) goto L18;
        Integer r20 = Integer.valueOf(r30);
        Integer r21 = Integer.valueOf(r13);
        if (r3 == null) goto L14;
        String r4 = r3.OooO0O0;
    L15:
        Integer r22 = Integer.valueOf(r14);
        Integer r23 = Integer.valueOf(r15);
        Object[] r16 = new Object[r5];
        r16[r7] = r20;
        r16[r8] = r21;
        r16[2] = r4;
        r16[3] = r22;
        r16[4] = r23;
        String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", r16);
        goto L18
    L14:
        r4 = null;
    L18:
        if (r3 != null) goto L21;
        if (r6 == false) goto L42;
        StringBuilder r17 = new StringBuilder();
        r17.append("Skip the tag entry since tag number is not defined: ");
        r17.append(r13);
    L42:
        long r18 = 0;
    L39:
        boolean r19 = false;
    L43:
        if (r19 == true) goto L46;
        r29.OooO0o0(r12);
        r11 = r11;
    L118:
        r11 = (short) (r11 + 1);
        r9 = r9;
        r5 = 5;
        r7 = 0;
        r8 = 1;
        goto L8
    L46:
        if (r18 <= 4) goto L63;
        int r24 = r29.readInt();
        if (r6 == false) goto L52;
        StringBuilder r25 = new StringBuilder();
        r25.append("seek to data offset: ");
        r25.append(r24);
    L52:
        if (this.OooO0Oo != 7) goto L62;
        if (Ooooooo.equals(r3.OooO0O0) == false) goto L58;
        this.OooOOo0 = r24;
        goto L62
    L58:
        if (r30 != 6) goto L62;
        if (o000oo0O.equals(r3.OooO0O0) == false) goto L62;
        this.OooOOo = r24;
        this.OooOOoo = r15;
        C3855OooO0Oo r26 = C3855OooO0Oo.OooOOO0(6, this.OooO0oo);
        C3855OooO0Oo r110 = C3855OooO0Oo.OooO(this.OooOOo, this.OooO0oo);
        C3855OooO0Oo r111 = C3855OooO0Oo.OooO(this.OooOOoo, this.OooO0oo);
        this.OooO0o[4].put(OooOoOO, r26);
        this.OooO0o[4].put(Oooo0oO, r110);
        this.OooO0o[4].put(Oooo0oo, r111);
    L62:
        r29.OooO0o0(r24);
    L64:
        Integer r27 = o0O0Oo0.get(Integer.valueOf(r13));
        if (r6 == false) goto L68;
        StringBuilder r28 = new StringBuilder();
        r28.append("nextIfdType: ");
        r28.append(r27);
        r28.append(" byteCount: ");
        r28.append(r18);
    L68:
        if (r27 != null) goto L70;
        long r112 = r12;
        int r31 = r29.OooO00o() + this.OooOOOo;
        byte[] r32 = new byte[(int) r18];
        r29.readFully(r32);
        C3855OooO0Oo r33 = new C3855OooO0Oo(r14, r15, r31, r32);
        this.OooO0o[r30].put(r3.OooO0O0, r33);
        if (o000oo00.equals(r3.OooO0O0) == false) goto L104;
        this.OooO0Oo = 3;
    L104:
        if (OoooOOO.equals(r3.OooO0O0) == true) goto L108;
        if (OoooOOo.equals(r3.OooO0O0) == true) goto L108;
    L110:
        if (OooOoOO.equals(r3.OooO0O0) == false) goto L115;
        if (r33.OooOOOo(this.OooO0oo) != 65535) goto L115;
    L113:
        this.OooO0Oo = 8;
    L115:
        if (r29.OooO00o() == r112) goto L118;
        r29.OooO0o0(r112);
    L108:
        if (r33.OooOOo0(this.OooO0oo).contains(o00ooO0) == true) goto L113;
    L70:
        if (r14 != 3) goto L72;
        int r34 = r29.readUnsignedShort();
    L80:
        long r35 = r34;
    L84:
        if (r6 == false) goto L89;
        String.format("Offset: %d, tagName: %s", new Object[]{Long.valueOf(r35), r3.OooO0O0});
    L89:
        if (r35 > 0) goto L91;
        if (r6 == false) goto L98;
        StringBuilder r36 = new StringBuilder();
        r36.append("Skip jump into the IFD since its offset is invalid: ");
        r36.append(r35);
    L98:
        r29.OooO0o0(r12);
        goto L118
    L91:
        if (this.OooO0oO.contains(Integer.valueOf((int) r35)) == true) goto L94;
        r29.OooO0o0(r35);
        o0OoOo0(r29, r27.intValue());
        goto L98
    L94:
        if (r6 == false) goto L98;
        StringBuilder r37 = new StringBuilder();
        r37.append("Skip jump into the IFD since it has already been read: IfdType ");
        r37.append(r27);
        r37.append(" (at ");
        r37.append(r35);
        r37.append(C5333v7.OooO0Oo);
        goto L98
    L72:
        if (r14 == 4) goto L82;
        if (r14 != 8) goto L75;
        r34 = r29.readShort();
        goto L80
    L75:
        if (r14 != 9) goto L77;
    L79:
        r34 = r29.readInt();
        goto L80
    L77:
        if (r14 == 13) goto L79;
        r35 = -1;
        goto L84
    L82:
        r35 = r29.OooO0O0();
        goto L84
    L63:
        r11 = r11;
        r12 = r12;
        r15 = r15;
        goto L64
    L21:
        if (r14 <= 0) goto L40;
        int[] r38 = o0oO0Ooo;
        if (r14 >= r38.length) goto L40;
        if (r3.OooO00o(r14) == true) goto L29;
        if (r6 == false) goto L42;
        StringBuilder r39 = new StringBuilder();
        r39.append("Skip the tag entry since data format (");
        r39.append(o0O00Oo[r14]);
        r39.append(") is unexpected for tag: ");
        r39.append(r3.OooO0O0);
        goto L42
    L29:
        if (r14 != 7) goto L31;
        r14 = r3.OooO0OO;
    L31:
        r18 = ((long) r38[r14]) * ((long) r15);
        if (r18 >= 0) goto L34;
    L37:
        if (r6 == false) goto L39;
        StringBuilder r40 = new StringBuilder();
        r40.append("Skip the tag entry since the number of components is invalid: ");
        r40.append(r15);
        goto L39
    L34:
        if (r18 > 2147483647L) goto L37;
        r19 = true;
    L40:
        if (r6 == false) goto L42;
        StringBuilder r41 = new StringBuilder();
        r41.append("Skip the tag entry since data format is invalid: ");
        r41.append(r14);
        goto L42
    L119:
        int r2 = r29.readInt();
        boolean r42 = OooOo0o;
        if (r42 == false) goto L122;
        String.format("nextIfdOffset: %d", new Object[]{Integer.valueOf(r2)});
    L122:
        long r43 = r2;
        if (r43 > 0) goto L125;
        if (r42 == false) goto L145;
        StringBuilder r1 = new StringBuilder();
        String r44 = "Stop reading file since a wrong offset may cause an infinite loop: ";
    L134:
        r1.append(r44);
        r1.append(r2);
        return;
    L145:
        return;
    L125:
        if (this.OooO0oO.contains(Integer.valueOf(r2)) == true) goto L132;
        r29.OooO0o0(r43);
        int r45 = 4;
        if (this.OooO0o[4].isEmpty() == false) goto L129;
    L128:
        o0OoOo0(r29, r45);
        return;
    L129:
        r45 = 5;
        if (this.OooO0o[5].isEmpty() == true) goto L128;
        return;
    L132:
        if (r42 == false) goto L143;
        r1 = new StringBuilder();
        r44 = "Stop reading file since re-reading an IFD may cause an infinite loop: ";
        goto L134
    }

    public void o0ooOO0(double r4) {
        if (r4 < 0.0d) goto L5;
        String r0 = C1956k9.o0000Ooo;
    L6:
        o0ooOOo(o000O, new C3858OooO0oo(Math.abs(r4)).toString());
        o0ooOOo(o000O0oo, r0);
        return;
    L5:
        r0 = C3545oOO0ooOO.Oooo0OO;
        goto L6
    }

    public void o0ooOOo(@InterfaceC1485da String r17, @InterfaceC0711Ka String r18) {
        String r1 = r17;
        String r2 = r18;
        if (r1 == null) goto L122;
        if (OoooOO0.equals(r1) == false) goto L7;
    L10:
        if (r2 == null) goto L22;
        boolean r3 = o0O0oo0.matcher(r2).find();
        boolean r6 = o0O0oo.matcher(r2).find();
        if (r18.length() != 19) goto L18;
        if (r3 == true) goto L16;
        if (r6 == false) goto L18;
    L16:
        if (r6 == false) goto L22;
        r2 = r2.replaceAll("-", ":");
    L18:
        StringBuilder r4 = new StringBuilder();
    L19:
        r4.append("Invalid value for ");
        r4.append(r1);
        r4.append(" : ");
        r4.append(r2);
        return;
    L22:
        if (o0Oo0oo.equals(r1) == false) goto L24;
        r1 = o0OO00O;
    L24:
        int r5 = 2;
        int r7 = 1;
        if (r2 != null) goto L27;
    L37:
        char r8 = 0;
        int r9 = 0;
    L39:
        if (r9 >= o0O0OOOo.length) goto L120;
        if (r9 == 4) goto L43;
    L45:
        OooO0o r10 = o0O0OOoo[r9].get(r1);
        if (r10 == null) goto L119;
        if (r2 != null) goto L49;
        this.OooO0o[r9].remove(r1);
        goto L119
    L49:
        Pair<Integer, Integer> r11 = Oooo0O0(r2);
        if (r10.OooO0OO != ((Integer) r11.first).intValue()) goto L52;
    L79:
        int r12 = r10.OooO0OO;
    L81:
        switch(r12) {
            case 1: goto L118;
            case 2: goto L117;
            case 3: goto L112;
            case 4: goto L107;
            case 5: goto L101;
            case 6: goto L83;
            case 7: goto L117;
            case 8: goto L83;
            case 9: goto L96;
            case 10: goto L90;
            case 11: goto L83;
            case 12: goto L85;
            default: goto L83;
        };
    L85:
        String[] r13 = r2.split(",", -1);
        double[] r14 = new double[r13.length];
        int r15 = 0;
    L87:
        if (r15 >= r13.length) goto L89;
        r14[r15] = Double.parseDouble(r13[r15]);
        r15 = r15 + 1;
        goto L87
    L89:
        this.OooO0o[r9].put(r1, C3855OooO0Oo.OooO0OO(r14, this.OooO0oo));
        goto L119
    L90:
        String[] r16 = r2.split(",", -1);
        C3858OooO0oo[] r19 = new C3858OooO0oo[r16.length];
        int r110 = 0;
    L92:
        if (r110 >= r16.length) goto L94;
        String[] r111 = r16[r110].split("/", -1);
        r19[r110] = new C3858OooO0oo((long) Double.parseDouble(r111[r8]), (long) Double.parseDouble(r111[r7]));
        r110 = r110 + 1;
        r16 = r16;
        r7 = 1;
        goto L92
    L94:
        HashMap<String, C3855OooO0Oo> r20 = this.OooO0o[r9];
        C3855OooO0Oo r21 = C3855OooO0Oo.OooO0oO(r19, this.OooO0oo);
    L95:
        r20.put(r1, r21);
        goto L119
    L96:
        String[] r22 = r2.split(",", -1);
        int[] r23 = new int[r22.length];
        int r24 = 0;
    L98:
        if (r24 >= r22.length) goto L100;
        r23[r24] = Integer.parseInt(r22[r24]);
        r24 = r24 + 1;
        goto L98
    L100:
        r20 = this.OooO0o[r9];
        r21 = C3855OooO0Oo.OooO0o0(r23, this.OooO0oo);
        goto L95
    L101:
        String[] r25 = r2.split(",", -1);
        C3858OooO0oo[] r26 = new C3858OooO0oo[r25.length];
        int r27 = 0;
    L103:
        if (r27 >= r25.length) goto L105;
        String[] r112 = r25[r27].split("/", -1);
        r26[r27] = new C3858OooO0oo((long) Double.parseDouble(r112[r8]), (long) Double.parseDouble(r112[1]));
        r27 = r27 + 1;
        r8 = 0;
        goto L103
    L105:
        HashMap<String, C3855OooO0Oo> r28 = this.OooO0o[r9];
        C3855OooO0Oo r29 = C3855OooO0Oo.OooOO0o(r26, this.OooO0oo);
    L106:
        r28.put(r1, r29);
        goto L119
    L107:
        String[] r30 = r2.split(",", -1);
        long[] r31 = new long[r30.length];
        int r32 = 0;
    L109:
        if (r32 >= r30.length) goto L111;
        r31[r32] = Long.parseLong(r30[r32]);
        r32 = r32 + 1;
        goto L109
    L111:
        r28 = this.OooO0o[r9];
        r29 = C3855OooO0Oo.OooOO0(r31, this.OooO0oo);
        goto L106
    L112:
        String[] r33 = r2.split(",", -1);
        int[] r34 = new int[r33.length];
        int r35 = 0;
    L114:
        if (r35 >= r33.length) goto L116;
        r34[r35] = Integer.parseInt(r33[r35]);
        r35 = r35 + 1;
        goto L114
    L116:
        r28 = this.OooO0o[r9];
        r29 = C3855OooO0Oo.OooOOO(r34, this.OooO0oo);
        goto L106
    L117:
        r28 = this.OooO0o[r9];
        r29 = C3855OooO0Oo.OooO0oo(r2);
        goto L106
    L118:
        r28 = this.OooO0o[r9];
        r29 = C3855OooO0Oo.OooO00o(r2);
        goto L106
    L83:
        if (OooOo0o == false) goto L119;
        StringBuilder r36 = new StringBuilder();
        r36.append("Data format isn't one of expected formats: ");
        r36.append(r12);
        goto L119
    L52:
        if (r10.OooO0OO == ((Integer) r11.second).intValue()) goto L79;
        int r37 = r10.OooO0Oo;
        if (r37 != (-1)) goto L57;
    L61:
        int r38 = r10.OooO0OO;
        if (r38 != r7) goto L64;
    L78:
        r12 = r38;
        goto L81
    L64:
        if (r38 == 7) goto L78;
        if (r38 == r5) goto L78;
        if (OooOo0o == false) goto L119;
        StringBuilder r39 = new StringBuilder();
        r39.append("Given tag (");
        r39.append(r1);
        r39.append(") value didn't match with one of expected formats: ");
        String[] r113 = o0O00Oo;
        r39.append(r113[r10.OooO0OO]);
        String r114 = "";
        if (r10.OooO0Oo != (-1)) goto L72;
        String r40 = "";
    L73:
        r39.append(r40);
        r39.append(" (guess: ");
        r39.append(r113[((Integer) r11.first).intValue()]);
        if (((Integer) r11.second).intValue() == (-1)) goto L77;
        r114 = ", " + r113[((Integer) r11.second).intValue()];
    L77:
        r39.append(r114);
        r39.append(C5333v7.OooO0Oo);
        goto L119
    L72:
        r40 = ", " + r113[r10.OooO0Oo];
        goto L73
    L57:
        if (r37 != ((Integer) r11.first).intValue()) goto L59;
    L60:
        r12 = r10.OooO0Oo;
        goto L81
    L59:
        if (r10.OooO0Oo != ((Integer) r11.second).intValue()) goto L61;
    L119:
        r9 = r9 + 1;
        r5 = 2;
        r8 = 0;
        r7 = 1;
        goto L39
    L43:
        if (this.OooO == true) goto L45;
    L120:
        return;
    L27:
        if (o0OooO0.contains(r1) == false) goto L37;
        if (r1.equals(o000OO00) == false) goto L123;
        Matcher r41 = o0O0oOoo.matcher(r2);
        if (r41.find() == true) goto L33;
        r4 = new StringBuilder();
        goto L19
    L33:
        r2 = Integer.parseInt(r41.group(1)) + "/1," + Integer.parseInt(r41.group(2)) + "/1," + Integer.parseInt(r41.group(3)) + "/1";
        goto L37
    L123:
        r2 = new C3858OooO0oo(Double.parseDouble(r2)).toString();     // Catch: NumberFormatException -> L36
    L36:
        r4 = new StringBuilder();
        goto L19
    L7:
        if (o00O0O.equals(r1) == true) goto L10;
        if (o00Oo0.equals(r1) == false) goto L22;
    L122:
        throw new NullPointerException("tag shouldn't be null");
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.OooOOoo})
    public void o0ooOoO(@InterfaceC1485da Long r6) {
        if (r6 == null) goto L14;
        if (r6.longValue() < 0) goto L12;
        String r0 = Long.toString(r6.longValue() % 1000);
        int r1 = r0.length();
    L7:
        if (r1 >= 3) goto L9;
        r0 = C1956k9.o0000Ooo + r0;
        r1 = r1 + 1;
        goto L7
    L9:
        o0ooOOo(OoooOO0, o0.format(new Date(r6.longValue())));
        o0ooOOo(oo000o, r0);
        return;
    L12:
        throw new IllegalArgumentException("Timestamp should a positive value.");
    L14:
        throw new NullPointerException("Timestamp should not be null.");
    }

    public final void oo000o(InputStream r13, OutputStream r14) throws IOException {
        if (OooOo0o == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("saveJpegAttributes starting with (inputStream: ");
        r0.append(r13);
        r0.append(", outputStream: ");
        r0.append(r14);
        r0.append(C5333v7.OooO0Oo);
    L5:
        OooO0O0 r1 = new OooO0O0(r13);
        OooO0OO r15 = new OooO0OO(r14, ByteOrder.BIG_ENDIAN);
        if (r1.readByte() != (-1)) goto L62;
        r15.OooO0O0(-1);
        if (r1.readByte() != (-40)) goto L60;
        r15.OooO0O0(-40);
        if (OooO(o00) != null) goto L12;
    L14:
        C3855OooO0Oo r3 = null;
    L15:
        r15.OooO0O0(-1);
        r15.OooO0O0(-31);
        o000000O(r15);
        if (r3 == null) goto L18;
        this.OooO0o[0].put(o00, r3);
    L18:
        byte[] r4 = new byte[4096];
    L20:
        if (r1.readByte() != (-1)) goto L58;
        byte r6 = r1.readByte();
        if (r6 == (-39)) goto L55;
        if (r6 == (-38)) goto L55;
        if (r6 != (-31)) goto L27;
        int r8 = r1.readUnsignedShort();
        int r9 = r8 - 2;
        if (r9 < 0) goto L54;
        byte[] r10 = new byte[6];
        if (r9 < 6) goto L46;
        if (r1.read(r10) != 6) goto L45;
        if (Arrays.equals(r10, o0O0Oo0o) == false) goto L46;
        r1.OooO0Oo(r8 - 8);
        goto L20
    L45:
        throw new IOException("Invalid exif");
    L46:
        r15.OooO0O0(-1);
        r15.OooO0O0(r6);
        r15.OooO0oo(r8);
        if (r9 < 6) goto L49;
        r9 = r8 - 8;
        r15.write(r10);
    L49:
        if (r9 <= 0) goto L20;
        int r7 = r1.read(r4, 0, Math.min(r9, 4096));
        if (r7 < 0) goto L20;
        r15.write(r4, 0, r7);
        r9 = r9 - r7;
        goto L49
    L54:
        throw new IOException("Invalid length");
    L27:
        r15.OooO0O0(-1);
        r15.OooO0O0(r6);
        int r11 = r1.readUnsignedShort();
        r15.OooO0oo(r11);
        int r12 = r11 - 2;
        if (r12 < 0) goto L34;
    L29:
        if (r12 <= 0) goto L20;
        int r16 = r1.read(r4, 0, Math.min(r12, 4096));
        if (r16 < 0) goto L20;
        r15.write(r4, 0, r16);
        r12 = r12 - r16;
        goto L29
    L34:
        throw new IOException("Invalid length");
    L55:
        r15.OooO0O0(-1);
        r15.OooO0O0(r6);
        C3859oOoOOoO0.OooO0o0(r1, r15);
        return;
    L58:
        throw new IOException("Invalid marker");
    L12:
        if (this.OooOo0 == false) goto L14;
        r3 = this.OooO0o[0].remove(o00);
        goto L15
    L60:
        throw new IOException("Invalid marker");
    L62:
        throw new IOException("Invalid marker");
    }

    public final void ooOO(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= o0O0OOOo.length) goto L6;
        this.OooO0o[r0].remove(r3);
        r0 = r0 + 1;
        goto L4
    }

    public C3854oOoOOo0o(@InterfaceC1485da FileDescriptor r5) throws IOException {
        OooO0o[][] r0 = o0O0OOOo;
        this.OooO0o = new HashMap[r0.length];
        this.OooO0oO = new HashSet(r0.length);
        this.OooO0oo = ByteOrder.BIG_ENDIAN;
        if (r5 == null) goto L28;
        this.OooO0OO = null;
        this.OooO00o = null;
        if (OoooOOo(r5) == false) goto L12;
        this.OooO0O0 = r5;
        r5 = C3859oOoOOoO0.OooO00o.OooO0O0(r5);     // Catch: Exception -> L9
        boolean r1 = true;
    L33:
        FileInputStream r2 = new FileInputStream(r5);     // Catch: Throwable -> L21
        OooooOO(r2);     // Catch: Throwable -> L19
        C3859oOoOOoO0.OooO0OO(r2);
        if (r1 == false) goto L35;
        C3859oOoOOoO0.OooO0O0(r5);
        return;
    L35:
        return;
    L19:
        Throwable th = th;
    L23:
        C3859oOoOOoO0.OooO0OO(r2);
        if (r1 == false) goto L26;
        C3859oOoOOoO0.OooO0O0(r5);
    L26:
        throw th;
    L21:
        th = move-exception;
        r2 = null;
        th = th;
    L9:
        e = move-exception;
        throw new IOException("Failed to duplicate file descriptor", e);
    L12:
        this.OooO0O0 = null;
        r1 = false;
        goto L33
    L28:
        throw new NullPointerException("fileDescriptor cannot be null");
    }

    public C3854oOoOOo0o(@InterfaceC1485da InputStream r2) throws IOException {
        this(r2, 0);
    }

    public C3854oOoOOo0o(@InterfaceC1485da InputStream r4, int r5) throws IOException {
        OooO0o[][] r0 = o0O0OOOo;
        this.OooO0o = new HashMap[r0.length];
        this.OooO0oO = new HashSet(r0.length);
        this.OooO0oo = ByteOrder.BIG_ENDIAN;
        if (r4 == null) goto L23;
        this.OooO00o = null;
        if (r5 != 1) goto L11;
        BufferedInputStream r6 = new BufferedInputStream(r4, o0O0Oo0o.length);
        if (Oooo(r6) == true) goto L9;
        return;
    L9:
        this.OooO0o0 = true;
        this.OooO0OO = null;
        this.OooO0O0 = null;
        r4 = r6;
    L20:
        OooooOO(r4);
        return;
    L11:
        if ((r4 instanceof AssetManager.AssetInputStream) == false) goto L15;
        this.OooO0OO = (AssetManager.AssetInputStream) r4;
    L13:
        this.OooO0O0 = null;
        goto L20
    L15:
        if ((r4 instanceof FileInputStream) == false) goto L19;
        FileInputStream r7 = (FileInputStream) r4;
        if (OoooOOo(r7.getFD()) == false) goto L19;
        this.OooO0OO = null;
        this.OooO0O0 = r7.getFD();
    L19:
        this.OooO0OO = null;
        goto L13
    L23:
        throw new NullPointerException("inputStream cannot be null");
    }

    public C3854oOoOOo0o(@InterfaceC1485da String r3) throws IOException {
        OooO0o[][] r0 = o0O0OOOo;
        this.OooO0o = new HashMap[r0.length];
        this.OooO0oO = new HashSet(r0.length);
        this.OooO0oo = ByteOrder.BIG_ENDIAN;
        if (r3 == null) goto L7;
        Oooo0oo(r3);
        return;
    L7:
        throw new NullPointerException("filename cannot be null");
    }
}
