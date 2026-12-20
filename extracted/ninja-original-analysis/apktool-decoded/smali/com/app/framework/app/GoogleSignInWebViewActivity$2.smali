.class Lcom/app/framework/app/GoogleSignInWebViewActivity$2;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/app/GoogleSignInWebViewActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;


# direct methods
.method public constructor <init>(Lcom/app/framework/app/GoogleSignInWebViewActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$2;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/app/framework/app/GoogleSignInWebViewActivity$2;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity$2;->lambda$onPageFinished$0(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$onPageFinished$0(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_0

    const-string v0, "\""

    const-string v1, ""

    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "id_token="

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$2;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-static {v0, p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity;->OooO0OO(Lcom/app/framework/app/GoogleSignInWebViewActivity;Ljava/lang/String;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 2

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    if-eqz p2, :cond_1

    const-string v0, "https://api-project-697261581904.firebaseapp.com/__/auth/handler"

    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_1

    :cond_0
    new-instance p2, Lcom/app/framework/app/OooO00o;

    invoke-direct {p2, p0}, Lcom/app/framework/app/OooO00o;-><init>(Lcom/app/framework/app/GoogleSignInWebViewActivity$2;)V

    const-string v0, "(function(){ return window.location.hash; })()"

    invoke-virtual {p1, v0, p2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    :cond_1
    return-void
.end method

.method public onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 0

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {p3}, Lcom/ninja/engine/oOoo000O;->OooO00o(Landroid/webkit/WebResourceError;)I

    invoke-static {p3}, Lcom/ninja/engine/oOoo000o;->OooO00o(Landroid/webkit/WebResourceError;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 3

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p1

    const/4 p2, 0x0

    if-nez p1, :cond_0

    return p2

    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "https://api-project-697261581904.firebaseapp.com/__/auth/handler"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    return p2

    :cond_2
    :goto_0
    invoke-virtual {p1}, Landroid/net/Uri;->getFragment()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    const-string v0, "id_token="

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object p2, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$2;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-static {p2, p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity;->OooO0OO(Lcom/app/framework/app/GoogleSignInWebViewActivity;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1

    :cond_3
    return p2
.end method
