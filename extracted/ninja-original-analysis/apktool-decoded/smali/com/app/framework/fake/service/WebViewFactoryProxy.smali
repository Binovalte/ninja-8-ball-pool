.class public Lcom/app/framework/fake/service/WebViewFactoryProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/WebViewFactoryProxy$GetWebViewProviderClassLoaderWithPackage;,
        Lcom/app/framework/fake/service/WebViewFactoryProxy$GetWebViewProviderClassWithPackage;,
        Lcom/app/framework/fake/service/WebViewFactoryProxy$GetWebViewProviderPackageInfo;,
        Lcom/app/framework/fake/service/WebViewFactoryProxy$GetWebViewProviderClassLoader;,
        Lcom/app/framework/fake/service/WebViewFactoryProxy$GetWebViewPackage;,
        Lcom/app/framework/fake/service/WebViewFactoryProxy$IsWebViewSupported;,
        Lcom/app/framework/fake/service/WebViewFactoryProxy$GetWebViewProviderInfo;,
        Lcom/app/framework/fake/service/WebViewFactoryProxy$GetWebViewProviderPackage;,
        Lcom/app/framework/fake/service/WebViewFactoryProxy$GetWebViewProviderClass;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "WebViewFactoryProxy"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
