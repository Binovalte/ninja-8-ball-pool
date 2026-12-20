package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.print.pdf.PrintedPdfDocument;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.Eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0551Eh {
    public static final boolean OooO;
    public static final String OooO0oO = "PrintHelper";
    public static final int OooO0oo = 3500;
    public static final boolean OooOO0;
    public static final int OooOO0O = 1;
    public static final int OooOO0o = 2;

    @SuppressLint({"InlinedApi"})
    public static final int OooOOO = 2;

    @SuppressLint({"InlinedApi"})
    public static final int OooOOO0 = 1;
    public static final int OooOOOO = 1;
    public static final int OooOOOo = 2;
    public final Context OooO00o;
    public BitmapFactory.Options OooO0O0 = null;
    public final Object OooO0OO = new Object();
    public int OooO0Oo = 2;
    public int OooO0o0 = 2;
    public int OooO0o = 1;

    /* JADX INFO: renamed from: com.ninja.engine.Eh$OooO00o */
    public class OooO00o extends AsyncTask<Void, Void, Throwable> {
        public final /* synthetic */ CancellationSignal OooO00o;
        public final /* synthetic */ PrintAttributes OooO0O0;
        public final /* synthetic */ Bitmap OooO0OO;
        public final /* synthetic */ PrintAttributes OooO0Oo;
        public final /* synthetic */ ParcelFileDescriptor OooO0o;
        public final /* synthetic */ int OooO0o0;
        public final /* synthetic */ PrintDocumentAdapter.WriteResultCallback OooO0oO;

        public OooO00o(CancellationSignal cancellationSignal, PrintAttributes printAttributes, Bitmap bitmap, PrintAttributes printAttributes2, int i, ParcelFileDescriptor parcelFileDescriptor, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.OooO00o = cancellationSignal;
            this.OooO0O0 = printAttributes;
            this.OooO0OO = bitmap;
            this.OooO0Oo = printAttributes2;
            this.OooO0o0 = i;
            this.OooO0o = parcelFileDescriptor;
            this.OooO0oO = writeResultCallback;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Throwable doInBackground(Void... voidArr) {
            RectF rectF;
            try {
                if (this.OooO00o.isCanceled()) {
                    return null;
                }
                PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(C0551Eh.this.OooO00o, this.OooO0O0);
                Bitmap bitmapOooO00o = C0551Eh.OooO00o(this.OooO0OO, this.OooO0O0.getColorMode());
                if (this.OooO00o.isCanceled()) {
                    return null;
                }
                try {
                    PdfDocument.Page pageStartPage = printedPdfDocument.startPage(1);
                    boolean z = C0551Eh.OooOO0;
                    if (z) {
                        rectF = new RectF(pageStartPage.getInfo().getContentRect());
                    } else {
                        PrintedPdfDocument printedPdfDocument2 = new PrintedPdfDocument(C0551Eh.this.OooO00o, this.OooO0Oo);
                        PdfDocument.Page pageStartPage2 = printedPdfDocument2.startPage(1);
                        RectF rectF2 = new RectF(pageStartPage2.getInfo().getContentRect());
                        printedPdfDocument2.finishPage(pageStartPage2);
                        printedPdfDocument2.close();
                        rectF = rectF2;
                    }
                    Matrix matrixOooO0Oo = C0551Eh.OooO0Oo(bitmapOooO00o.getWidth(), bitmapOooO00o.getHeight(), rectF, this.OooO0o0);
                    if (!z) {
                        matrixOooO0Oo.postTranslate(rectF.left, rectF.top);
                        pageStartPage.getCanvas().clipRect(rectF);
                    }
                    pageStartPage.getCanvas().drawBitmap(bitmapOooO00o, matrixOooO0Oo, null);
                    printedPdfDocument.finishPage(pageStartPage);
                    if (this.OooO00o.isCanceled()) {
                        return null;
                    }
                    printedPdfDocument.writeTo(new FileOutputStream(this.OooO0o.getFileDescriptor()));
                    return null;
                } finally {
                    printedPdfDocument.close();
                    ParcelFileDescriptor parcelFileDescriptor = this.OooO0o;
                    if (parcelFileDescriptor != null) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (bitmapOooO00o != this.OooO0OO) {
                        bitmapOooO00o.recycle();
                    }
                }
            } catch (Throwable th) {
                return th;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Throwable th) {
            if (this.OooO00o.isCanceled()) {
                this.OooO0oO.onWriteCancelled();
            } else if (th == null) {
                this.OooO0oO.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
            } else {
                this.OooO0oO.onWriteFailed(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Eh$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.Eh$OooO0OO */
    @InterfaceC1300am(19)
    public class OooO0OO extends PrintDocumentAdapter {
        public final String OooO00o;
        public final int OooO0O0;
        public final Bitmap OooO0OO;
        public final OooO0O0 OooO0Oo;
        public PrintAttributes OooO0o0;

        public OooO0OO(String str, int i, Bitmap bitmap, OooO0O0 oooO0O0) {
            this.OooO00o = str;
            this.OooO0O0 = i;
            this.OooO0OO = bitmap;
            this.OooO0Oo = oooO0O0;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            OooO0O0 oooO0O0 = this.OooO0Oo;
            if (oooO0O0 != null) {
                oooO0O0.OooO00o();
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.OooO0o0 = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.OooO00o).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            C0551Eh.this.OooOOo(this.OooO0o0, this.OooO0O0, this.OooO0OO, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Eh$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(19)
    public class C0552OooO0Oo extends PrintDocumentAdapter {
        public final String OooO00o;
        public final Uri OooO0O0;
        public final OooO0O0 OooO0OO;
        public final int OooO0Oo;
        public AsyncTask<Uri, Boolean, Bitmap> OooO0o;
        public PrintAttributes OooO0o0;
        public Bitmap OooO0oO = null;

        /* JADX INFO: renamed from: com.ninja.engine.Eh$OooO0Oo$OooO00o */
        public class OooO00o extends AsyncTask<Uri, Boolean, Bitmap> {
            public final /* synthetic */ CancellationSignal OooO00o;
            public final /* synthetic */ PrintAttributes OooO0O0;
            public final /* synthetic */ PrintAttributes OooO0OO;
            public final /* synthetic */ PrintDocumentAdapter.LayoutResultCallback OooO0Oo;

            /* JADX INFO: renamed from: com.ninja.engine.Eh$OooO0Oo$OooO00o$OooO00o, reason: collision with other inner class name */
            public class C0066OooO00o implements CancellationSignal.OnCancelListener {
                public C0066OooO00o() {
                }

                @Override // android.os.CancellationSignal.OnCancelListener
                public void onCancel() {
                    C0552OooO0Oo.this.OooO00o();
                    OooO00o.this.cancel(false);
                }
            }

            public OooO00o(CancellationSignal cancellationSignal, PrintAttributes printAttributes, PrintAttributes printAttributes2, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback) {
                this.OooO00o = cancellationSignal;
                this.OooO0O0 = printAttributes;
                this.OooO0OO = printAttributes2;
                this.OooO0Oo = layoutResultCallback;
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public Bitmap doInBackground(Uri... uriArr) {
                try {
                    C0552OooO0Oo c0552OooO0Oo = C0552OooO0Oo.this;
                    return C0551Eh.this.OooO(c0552OooO0Oo.OooO0O0);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public void onCancelled(Bitmap bitmap) {
                this.OooO0Oo.onLayoutCancelled();
                C0552OooO0Oo.this.OooO0o = null;
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Bitmap bitmap) {
                PrintAttributes.MediaSize mediaSize;
                super.onPostExecute(bitmap);
                if (bitmap != null && (!C0551Eh.OooO || C0551Eh.this.OooO0o == 0)) {
                    synchronized (this) {
                        mediaSize = C0552OooO0Oo.this.OooO0o0.getMediaSize();
                    }
                    if (mediaSize != null && mediaSize.isPortrait() != C0551Eh.OooO0oO(bitmap)) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(90.0f);
                        bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    }
                }
                C0552OooO0Oo.this.OooO0oO = bitmap;
                if (bitmap != null) {
                    this.OooO0Oo.onLayoutFinished(new PrintDocumentInfo.Builder(C0552OooO0Oo.this.OooO00o).setContentType(1).setPageCount(1).build(), true ^ this.OooO0O0.equals(this.OooO0OO));
                } else {
                    this.OooO0Oo.onLayoutFailed(null);
                }
                C0552OooO0Oo.this.OooO0o = null;
            }

            @Override // android.os.AsyncTask
            public void onPreExecute() {
                this.OooO00o.setOnCancelListener(new C0066OooO00o());
            }
        }

        public C0552OooO0Oo(String str, Uri uri, OooO0O0 oooO0O0, int i) {
            this.OooO00o = str;
            this.OooO0O0 = uri;
            this.OooO0OO = oooO0O0;
            this.OooO0Oo = i;
        }

        public void OooO00o() {
            synchronized (C0551Eh.this.OooO0OO) {
                try {
                    BitmapFactory.Options options = C0551Eh.this.OooO0O0;
                    if (options != null) {
                        if (Build.VERSION.SDK_INT < 24) {
                            options.requestCancelDecode();
                        }
                        C0551Eh.this.OooO0O0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            OooO00o();
            AsyncTask<Uri, Boolean, Bitmap> asyncTask = this.OooO0o;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            OooO0O0 oooO0O0 = this.OooO0OO;
            if (oooO0O0 != null) {
                oooO0O0.OooO00o();
            }
            Bitmap bitmap = this.OooO0oO;
            if (bitmap != null) {
                bitmap.recycle();
                this.OooO0oO = null;
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            synchronized (this) {
                this.OooO0o0 = printAttributes2;
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.OooO0oO != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.OooO00o).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.OooO0o = new OooO00o(cancellationSignal, printAttributes2, printAttributes, layoutResultCallback).execute(new Uri[0]);
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            C0551Eh.this.OooOOo(this.OooO0o0, this.OooO0Oo, this.OooO0oO, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        OooO = i > 23;
        OooOO0 = i != 23;
    }

    public C0551Eh(@InterfaceC1485da Context context) {
        this.OooO00o = context;
    }

    public static Bitmap OooO00o(Bitmap bitmap, int i) {
        if (i != 1) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    @InterfaceC1300am(19)
    public static PrintAttributes.Builder OooO0O0(PrintAttributes printAttributes) {
        PrintAttributes.Builder minMargins = new PrintAttributes.Builder().setMediaSize(printAttributes.getMediaSize()).setResolution(printAttributes.getResolution()).setMinMargins(printAttributes.getMinMargins());
        if (printAttributes.getColorMode() != 0) {
            minMargins.setColorMode(printAttributes.getColorMode());
        }
        if (Build.VERSION.SDK_INT >= 23 && printAttributes.getDuplexMode() != 0) {
            minMargins.setDuplexMode(printAttributes.getDuplexMode());
        }
        return minMargins;
    }

    public static Matrix OooO0Oo(int i, int i2, RectF rectF, int i3) {
        Matrix matrix = new Matrix();
        float f = i;
        float fWidth = rectF.width() / f;
        float fMax = i3 == 2 ? Math.max(fWidth, rectF.height() / i2) : Math.min(fWidth, rectF.height() / i2);
        matrix.postScale(fMax, fMax);
        matrix.postTranslate((rectF.width() - (f * fMax)) / 2.0f, (rectF.height() - (i2 * fMax)) / 2.0f);
        return matrix;
    }

    public static boolean OooO0oO(Bitmap bitmap) {
        return bitmap.getWidth() <= bitmap.getHeight();
    }

    public static boolean OooOOo0() {
        return true;
    }

    public Bitmap OooO(Uri uri) throws Throwable {
        BitmapFactory.Options options;
        if (uri == null || this.OooO00o == null) {
            throw new IllegalArgumentException("bad argument to getScaledBitmap");
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        OooO0oo(uri, options2);
        int i = options2.outWidth;
        int i2 = options2.outHeight;
        if (i > 0 && i2 > 0) {
            int iMax = Math.max(i, i2);
            int i3 = 1;
            while (iMax > 3500) {
                iMax >>>= 1;
                i3 <<= 1;
            }
            if (i3 > 0 && Math.min(i, i2) / i3 > 0) {
                synchronized (this.OooO0OO) {
                    options = new BitmapFactory.Options();
                    this.OooO0O0 = options;
                    options.inMutable = true;
                    options.inSampleSize = i3;
                }
                try {
                    Bitmap bitmapOooO0oo = OooO0oo(uri, options);
                    synchronized (this.OooO0OO) {
                        this.OooO0O0 = null;
                    }
                    return bitmapOooO0oo;
                } catch (Throwable th) {
                    synchronized (this.OooO0OO) {
                        this.OooO0O0 = null;
                        throw th;
                    }
                }
            }
        }
        return null;
    }

    public int OooO0OO() {
        return this.OooO0o0;
    }

    public int OooO0o() {
        return this.OooO0Oo;
    }

    public int OooO0o0() {
        int i = this.OooO0o;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final Bitmap OooO0oo(Uri uri, BitmapFactory.Options options) throws Throwable {
        Context context;
        if (uri == null || (context = this.OooO00o) == null) {
            throw new IllegalArgumentException("bad argument to loadBitmap");
        }
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return bitmapDecodeStream;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void OooOO0(@InterfaceC1485da String str, @InterfaceC1485da Bitmap bitmap) {
        OooOO0O(str, bitmap, null);
    }

    public void OooOO0O(@InterfaceC1485da String str, @InterfaceC1485da Bitmap bitmap, @InterfaceC0711Ka OooO0O0 oooO0O0) {
        if (bitmap == null) {
            return;
        }
        ((PrintManager) this.OooO00o.getSystemService("print")).print(str, new OooO0OO(str, this.OooO0Oo, bitmap, oooO0O0), new PrintAttributes.Builder().setMediaSize(OooO0oO(bitmap) ? PrintAttributes.MediaSize.UNKNOWN_PORTRAIT : PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE).setColorMode(this.OooO0o0).build());
    }

    public void OooOO0o(@InterfaceC1485da String str, @InterfaceC1485da Uri uri) throws FileNotFoundException {
        OooOOO0(str, uri, null);
    }

    public void OooOOO(int i) {
        this.OooO0o0 = i;
    }

    public void OooOOO0(@InterfaceC1485da String str, @InterfaceC1485da Uri uri, @InterfaceC0711Ka OooO0O0 oooO0O0) throws FileNotFoundException {
        PrintAttributes.MediaSize mediaSize;
        C0552OooO0Oo c0552OooO0Oo = new C0552OooO0Oo(str, uri, oooO0O0, this.OooO0Oo);
        PrintManager printManager = (PrintManager) this.OooO00o.getSystemService("print");
        PrintAttributes.Builder builder = new PrintAttributes.Builder();
        builder.setColorMode(this.OooO0o0);
        int i = this.OooO0o;
        if (i != 1 && i != 0) {
            if (i == 2) {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_PORTRAIT;
            }
            printManager.print(str, c0552OooO0Oo, builder.build());
        }
        mediaSize = PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
        builder.setMediaSize(mediaSize);
        printManager.print(str, c0552OooO0Oo, builder.build());
    }

    public void OooOOOO(int i) {
        this.OooO0o = i;
    }

    public void OooOOOo(int i) {
        this.OooO0Oo = i;
    }

    @InterfaceC1300am(19)
    public void OooOOo(PrintAttributes printAttributes, int i, Bitmap bitmap, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        new OooO00o(cancellationSignal, OooOO0 ? printAttributes : OooO0O0(printAttributes).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build(), bitmap, printAttributes, i, parcelFileDescriptor, writeResultCallback).execute(new Void[0]);
    }
}
