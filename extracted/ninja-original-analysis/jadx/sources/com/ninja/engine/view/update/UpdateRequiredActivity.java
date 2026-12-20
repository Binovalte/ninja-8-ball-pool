package com.ninja.engine.view.update;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.ninja.engine.AbstractC0588Gb;
import com.ninja.engine.ActivityC2417o00OOO00;
import com.ninja.engine.C1042Sc;
import com.ninja.engine.C1201Yi;
import com.ninja.engine.C1493di;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C3820oOoO0ooO;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C4989pw;
import com.ninja.engine.C5051qw;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC0839Ob;
import com.ninja.engine.InterfaceC1143Wb;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.oO000000;
import com.ninja.engine.view.update.UpdateRequiredActivity;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010$R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/ninja/engine/view/update/UpdateRequiredActivity;", "Lcom/ninja/engine/o00OOO00;", "<init>", "()V", "Landroid/content/Context;", "newBase", "Lcom/ninja/engine/hE;", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "o0000oO0", "Landroid/widget/Button;", "downloadBtn", "", "rawUrl", "o0000ooO", "(Landroid/widget/Button;Ljava/lang/String;)V", "o0000oOO", "", "percent", "o0000oOo", "(I)V", "o0000o0O", "Ljava/io/File;", "file", "o0000o0o", "(Ljava/io/File;)V", "OoooOOo", "Ljava/io/File;", "downloadedApkFile", "", "OoooOo0", "Z", "awaitingUnknownSourcesPermission", "OoooOoO", "Ljava/lang/String;", "downloadUrl", "OoooOoo", "Landroid/widget/Button;", "Ooooo00", "isDownloading", "Landroid/view/View;", "Ooooo0o", "Landroid/view/View;", "progressContainer", "Lcom/google/android/material/progressindicator/LinearProgressIndicator;", "OooooO0", "Lcom/google/android/material/progressindicator/LinearProgressIndicator;", "progressBar", "Landroid/widget/TextView;", "OooooOO", "Landroid/widget/TextView;", "progressPercent", "OooooOo", "OooO00o", "app_release"}, k = 1, mv = {1, 9, 0})
public final class UpdateRequiredActivity extends ActivityC2417o00OOO00 {

    /* JADX INFO: renamed from: OooooOo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC1993ka
    public static final String Oooooo = "new";

    @InterfaceC1993ka
    public static final String Oooooo0 = "current";

    @InterfaceC1993ka
    public static final String OoooooO = "url";

    /* JADX INFO: renamed from: OoooOOo, reason: from kotlin metadata */
    @InterfaceC0687Ja
    public File downloadedApkFile;

    /* JADX INFO: renamed from: OoooOo0, reason: from kotlin metadata */
    public boolean awaitingUnknownSourcesPermission;

    /* JADX INFO: renamed from: OoooOoO, reason: from kotlin metadata */
    @InterfaceC1993ka
    public String downloadUrl = "";

    /* JADX INFO: renamed from: OoooOoo, reason: from kotlin metadata */
    public Button downloadBtn;

    /* JADX INFO: renamed from: Ooooo00, reason: from kotlin metadata */
    public boolean isDownloading;

    /* JADX INFO: renamed from: Ooooo0o, reason: from kotlin metadata */
    public View progressContainer;

    /* JADX INFO: renamed from: OooooO0, reason: from kotlin metadata */
    public LinearProgressIndicator progressBar;

    /* JADX INFO: renamed from: OooooOO, reason: from kotlin metadata */
    public TextView progressPercent;

    /* JADX INFO: renamed from: com.ninja.engine.view.update.UpdateRequiredActivity$OooO00o, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @InterfaceC4832oooo000O
        public final void OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "currentVersion");
            C4897ooooo0.OooOOOo(str2, "newVersion");
            C4897ooooo0.OooOOOo(str3, "url");
            Intent intentAddFlags = new Intent(context, (Class<?>) UpdateRequiredActivity.class).putExtra(UpdateRequiredActivity.Oooooo0, str).putExtra(UpdateRequiredActivity.Oooooo, str2).putExtra("url", str3).addFlags(335544320);
            C4897ooooo0.OooOOOO(intentAddFlags, "addFlags(...)");
            context.startActivity(intentAddFlags);
        }

        public /* synthetic */ Companion(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public static final class OooO0O0 extends AbstractC0588Gb {
        public OooO0O0() {
            super(true);
        }

        @Override // com.ninja.engine.AbstractC0588Gb
        public void OooO0Oo() {
        }
    }

    public static final class OooO0OO implements InterfaceC0839Ob {
        public final /* synthetic */ File OooO0O0;
        public final /* synthetic */ Button OooO0OO;

        public OooO0OO(File file, Button button) {
            this.OooO0O0 = file;
            this.OooO0OO = button;
        }

        public static final void OooO0o(UpdateRequiredActivity updateRequiredActivity, Button button) {
            C4897ooooo0.OooOOOo(updateRequiredActivity, "this$0");
            C4897ooooo0.OooOOOo(button, "$downloadBtn");
            updateRequiredActivity.isDownloading = false;
            updateRequiredActivity.o0000o0O();
            button.setText(C1201Yi.OooOO0.OooOoo0);
            button.setClickable(true);
            button.setEnabled(true);
        }

        public static final void OooO0o0(UpdateRequiredActivity updateRequiredActivity, File file, Button button) {
            C4897ooooo0.OooOOOo(updateRequiredActivity, "this$0");
            C4897ooooo0.OooOOOo(file, "$file");
            C4897ooooo0.OooOOOo(button, "$downloadBtn");
            try {
                try {
                    updateRequiredActivity.downloadedApkFile = file;
                    updateRequiredActivity.isDownloading = false;
                    updateRequiredActivity.o0000o0O();
                    if (updateRequiredActivity.getPackageManager().canRequestPackageInstalls()) {
                        updateRequiredActivity.o0000o0o(file);
                    } else {
                        updateRequiredActivity.awaitingUnknownSourcesPermission = true;
                        updateRequiredActivity.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + updateRequiredActivity.getPackageName())));
                    }
                } catch (Exception unused) {
                    updateRequiredActivity.isDownloading = false;
                    updateRequiredActivity.o0000o0O();
                    Toast.makeText(updateRequiredActivity, updateRequiredActivity.getString(C1201Yi.OooOO0.o0000OoO), 0).show();
                }
            } finally {
                button.setClickable(true);
                button.setEnabled(true);
                updateRequiredActivity.o0000oOO();
            }
        }

        @Override // com.ninja.engine.InterfaceC0839Ob
        public void OooO00o(@InterfaceC0687Ja C3820oOoO0ooO c3820oOoO0ooO) {
            final UpdateRequiredActivity updateRequiredActivity = UpdateRequiredActivity.this;
            final Button button = this.OooO0OO;
            updateRequiredActivity.runOnUiThread(new Runnable() { // from class: com.ninja.engine.FE
                @Override // java.lang.Runnable
                public final void run() {
                    UpdateRequiredActivity.OooO0OO.OooO0o(updateRequiredActivity, button);
                }
            });
        }

        @Override // com.ninja.engine.InterfaceC0839Ob
        public void OooO0O0() {
            final UpdateRequiredActivity updateRequiredActivity = UpdateRequiredActivity.this;
            final File file = this.OooO0O0;
            final Button button = this.OooO0OO;
            updateRequiredActivity.runOnUiThread(new Runnable() { // from class: com.ninja.engine.GE
                @Override // java.lang.Runnable
                public final void run() {
                    UpdateRequiredActivity.OooO0OO.OooO0o0(updateRequiredActivity, file, button);
                }
            });
        }
    }

    public static final void o000(UpdateRequiredActivity updateRequiredActivity) {
        C4897ooooo0.OooOOOo(updateRequiredActivity, "this$0");
        updateRequiredActivity.o0000oOO();
    }

    public static final void o0000o(UpdateRequiredActivity updateRequiredActivity, View view) {
        C4897ooooo0.OooOOOo(updateRequiredActivity, "this$0");
        updateRequiredActivity.o0000oO0();
    }

    @InterfaceC4832oooo000O
    public static final void o0000oo0(@InterfaceC1993ka Context context, @InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        INSTANCE.OooO00o(context, str, str2, str3);
    }

    public static final void o000O000(Button button, final UpdateRequiredActivity updateRequiredActivity, final C1493di c1493di) {
        C4897ooooo0.OooOOOo(button, "$downloadBtn");
        C4897ooooo0.OooOOOo(updateRequiredActivity, "this$0");
        button.post(new Runnable() { // from class: com.ninja.engine.CE
            @Override // java.lang.Runnable
            public final void run() {
                UpdateRequiredActivity.o000OoO(c1493di, updateRequiredActivity);
            }
        });
    }

    public static final void o000OoO(C1493di c1493di, UpdateRequiredActivity updateRequiredActivity) {
        int i;
        C4897ooooo0.OooOOOo(updateRequiredActivity, "this$0");
        long j = c1493di.OooOo00;
        if (j <= 0) {
            i = 0;
        } else {
            long j2 = (c1493di.OooOOoo * 100) / j;
            long j3 = j2 >= 0 ? j2 : 0L;
            i = (int) (j3 <= 100 ? j3 : 100L);
        }
        updateRequiredActivity.o0000oOo(i);
    }

    @Override // com.ninja.engine.ActivityC2417o00OOO00, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(@InterfaceC1993ka Context newBase) {
        C4897ooooo0.OooOOOo(newBase, "newBase");
        super.attachBaseContext(oO000000.OooO00o(newBase));
    }

    public final void o0000o0O() {
        View view = this.progressContainer;
        TextView textView = null;
        if (view == null) {
            C4897ooooo0.OoooO0O("progressContainer");
            view = null;
        }
        view.setVisibility(8);
        LinearProgressIndicator linearProgressIndicator = this.progressBar;
        if (linearProgressIndicator == null) {
            C4897ooooo0.OoooO0O("progressBar");
            linearProgressIndicator = null;
        }
        linearProgressIndicator.setProgress(0);
        TextView textView2 = this.progressPercent;
        if (textView2 == null) {
            C4897ooooo0.OoooO0O("progressPercent");
        } else {
            textView = textView2;
        }
        textView.setText("0%");
    }

    public final void o0000o0o(File file) {
        try {
            Intent data = new Intent("android.intent.action.INSTALL_PACKAGE").addFlags(1).addFlags(67108864).putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true).setData(FileProvider.OooO0oo(this, getPackageName() + ".provider", file));
            C4897ooooo0.OooOOOO(data, "setData(...)");
            startActivity(data);
        } catch (Exception unused) {
            Toast.makeText(this, getString(C1201Yi.OooOO0.o0000OoO), 0).show();
        }
    }

    public final void o0000oO0() {
        File file = this.downloadedApkFile;
        if (file == null || !file.exists() || file.length() <= 0) {
            if (this.isDownloading) {
                return;
            }
            Button button = this.downloadBtn;
            if (button == null) {
                C4897ooooo0.OoooO0O("downloadBtn");
                button = null;
            }
            o0000ooO(button, this.downloadUrl);
            return;
        }
        if (getPackageManager().canRequestPackageInstalls()) {
            o0000o0o(file);
            return;
        }
        this.awaitingUnknownSourcesPermission = true;
        startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + getPackageName())));
    }

    public final void o0000oOO() {
        int i;
        File file = this.downloadedApkFile;
        Button button = null;
        if (file == null || !file.exists() || file.length() <= 0) {
            Button button2 = this.downloadBtn;
            if (button2 == null) {
                C4897ooooo0.OoooO0O("downloadBtn");
            } else {
                button = button2;
            }
            i = C1201Yi.OooOO0.o000O;
        } else {
            Button button3 = this.downloadBtn;
            if (button3 == null) {
                C4897ooooo0.OoooO0O("downloadBtn");
            } else {
                button = button3;
            }
            i = C1201Yi.OooOO0.o0OoO0o;
        }
        button.setText(i);
    }

    public final void o0000oOo(int percent) {
        View view = this.progressContainer;
        TextView textView = null;
        if (view == null) {
            C4897ooooo0.OoooO0O("progressContainer");
            view = null;
        }
        view.setVisibility(0);
        LinearProgressIndicator linearProgressIndicator = this.progressBar;
        if (linearProgressIndicator == null) {
            C4897ooooo0.OoooO0O("progressBar");
            linearProgressIndicator = null;
        }
        linearProgressIndicator.setIndeterminate(false);
        LinearProgressIndicator linearProgressIndicator2 = this.progressBar;
        if (linearProgressIndicator2 == null) {
            C4897ooooo0.OoooO0O("progressBar");
            linearProgressIndicator2 = null;
        }
        linearProgressIndicator2.setProgress(percent);
        TextView textView2 = this.progressPercent;
        if (textView2 == null) {
            C4897ooooo0.OoooO0O("progressPercent");
        } else {
            textView = textView2;
        }
        textView.setText(percent + "%");
    }

    public final void o0000ooO(final Button downloadBtn, String rawUrl) {
        String strGuessFileName;
        String str = "update.apk";
        String string = C5051qw.o00oOoo0(rawUrl).toString();
        if (string.length() == 0 || (!C4989pw.o000oooo(string, "http://", false, 2, null) && !C4989pw.o000oooo(string, "https://", false, 2, null))) {
            Toast.makeText(this, getString(C1201Yi.OooOO0.Oooooo), 0).show();
            return;
        }
        try {
            this.isDownloading = true;
            downloadBtn.setClickable(false);
            downloadBtn.setEnabled(false);
            o0000oOo(0);
            try {
                strGuessFileName = URLUtil.guessFileName(string, null, null);
            } catch (Exception unused) {
                strGuessFileName = "update.apk";
            }
            C4897ooooo0.OooOOO0(strGuessFileName);
            if (!C4989pw.o000Oooo(strGuessFileName)) {
                str = strGuessFileName;
            }
            File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            if (externalFilesDir == null) {
                throw new IllegalStateException("External files dir is null");
            }
            File file = new File(externalFilesDir, "update");
            if (!file.exists() && !file.mkdirs()) {
                throw new IllegalStateException("Failed to create download dir");
            }
            File file2 = new File(file, str);
            if (!file2.exists() || file2.length() <= 0) {
                C1042Sc.OooO0o0(string, file.getAbsolutePath(), str).OooO0o().Oooo0oo(new InterfaceC1143Wb() { // from class: com.ninja.engine.EE
                    @Override // com.ninja.engine.InterfaceC1143Wb
                    public final void OooO00o(C1493di c1493di) {
                        UpdateRequiredActivity.o000O000(downloadBtn, this, c1493di);
                    }
                }).OoooOo0(new OooO0OO(file2, downloadBtn));
                return;
            }
            this.downloadedApkFile = file2;
            runOnUiThread(new Runnable() { // from class: com.ninja.engine.DE
                @Override // java.lang.Runnable
                public final void run() {
                    UpdateRequiredActivity.o000(this.OooOOoo);
                }
            });
            this.isDownloading = false;
        } catch (Exception unused2) {
            this.isDownloading = false;
            o0000o0O();
            Toast.makeText(this, getString(C1201Yi.OooOO0.o0000OoO), 0).show();
            downloadBtn.setClickable(true);
            downloadBtn.setEnabled(true);
        }
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, androidx.activity.ComponentActivity, com.ninja.engine.ActivityC3211oO00OoO0, android.app.Activity
    public void onCreate(@InterfaceC0687Ja Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OooO0o0().OooO0oo(this, new OooO0O0());
        setFinishOnTouchOutside(false);
        setContentView(C1201Yi.C1204OooO0oO.OooOO0o);
        String stringExtra = getIntent().getStringExtra(Oooooo0);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra(Oooooo);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = getIntent().getStringExtra("url");
        this.downloadUrl = stringExtra3 != null ? stringExtra3 : "";
        ((TextView) findViewById(C1201Yi.OooO0o.o000O0oO)).setText("v" + stringExtra);
        ((TextView) findViewById(C1201Yi.OooO0o.o000O)).setText("v" + stringExtra2);
        View viewFindViewById = findViewById(C1201Yi.OooO0o.o0OoO0o);
        C4897ooooo0.OooOOOO(viewFindViewById, "findViewById(...)");
        this.progressContainer = viewFindViewById;
        View viewFindViewById2 = findViewById(C1201Yi.OooO0o.o000OO00);
        C4897ooooo0.OooOOOO(viewFindViewById2, "findViewById(...)");
        this.progressBar = (LinearProgressIndicator) viewFindViewById2;
        View viewFindViewById3 = findViewById(C1201Yi.OooO0o.o000OO0o);
        C4897ooooo0.OooOOOO(viewFindViewById3, "findViewById(...)");
        this.progressPercent = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C1201Yi.OooO0o.o000O0oo);
        C4897ooooo0.OooOOOO(viewFindViewById4, "findViewById(...)");
        Button button = (Button) viewFindViewById4;
        this.downloadBtn = button;
        if (button == null) {
            C4897ooooo0.OoooO0O("downloadBtn");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.BE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateRequiredActivity.o0000o(this.OooOOoo, view);
            }
        });
        o0000oOO();
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.awaitingUnknownSourcesPermission && getPackageManager().canRequestPackageInstalls()) {
            this.awaitingUnknownSourcesPermission = false;
            File file = this.downloadedApkFile;
            if (file != null && file.exists() && file.length() > 0) {
                o0000o0o(file);
            }
        }
        o0000oOO();
    }
}
