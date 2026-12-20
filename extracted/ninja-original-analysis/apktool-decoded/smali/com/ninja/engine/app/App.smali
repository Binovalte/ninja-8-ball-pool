.class public final Lcom/ninja/engine/app/App;
.super Landroid/app/Application;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/app/App$OooO00o;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0003\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/ninja/engine/app/App;",
        "Landroid/app/Application;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "base",
        "Lcom/ninja/engine/hE;",
        "attachBaseContext",
        "(Landroid/content/Context;)V",
        "onCreate",
        "OooOOoo",
        "OooO00o",
        "app_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final OooOOoo:Lcom/ninja/engine/app/App$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static volatile OooOo00:Landroid/content/Context;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StaticFieldLeak"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ninja/engine/app/App$OooO00o;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ninja/engine/app/App$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    sput-object v0, Lcom/ninja/engine/app/App;->OooOOoo:Lcom/ninja/engine/app/App$OooO00o;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method

.method public static final synthetic OooO00o()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/app/App;->OooOo00:Landroid/content/Context;

    return-object v0
.end method

.method public static final OooO0O0()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/app/App;->OooOOoo:Lcom/ninja/engine/app/App$OooO00o;

    invoke-virtual {v0}, Lcom/ninja/engine/app/App$OooO00o;->OooO00o()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public static final OooO0OO(Landroid/content/Context;)Z
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/app/App;->OooOOoo:Lcom/ninja/engine/app/App$OooO00o;

    invoke-virtual {v0, p0}, Lcom/ninja/engine/app/App$OooO00o;->OooO0O0(Landroid/content/Context;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public attachBaseContext(Landroid/content/Context;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    :try_start_0
    invoke-super {p0, p1}, Landroid/app/Application;->attachBaseContext(Landroid/content/Context;)V

    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    sput-object p1, Lcom/ninja/engine/app/App;->OooOo00:Landroid/content/Context;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/BlackBoxCore;->earlyBootstrap(Landroid/content/Context;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error in earlyBootstrap: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_0
    sget-object v0, Lcom/ninja/engine/app/App;->OooOOoo:Lcom/ninja/engine/app/App$OooO00o;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/app/App$OooO00o;->OooO0O0(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    const-string v0, "webview"

    invoke-static {v0}, Lcom/ninja/engine/o0O0OOoo;->OooO00o(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    goto/16 :goto_7

    :cond_0
    :goto_1
    return-void

    :cond_1
    :try_start_3
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->closeCodeInit()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_2

    :catch_2
    move-exception v0

    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error in closeCodeInit: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    :goto_2
    :try_start_5
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lcom/app/framework/BlackBoxCore;->onBeforeMainApplicationAttach(Landroid/app/Application;Landroid/content/Context;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_3

    :catch_3
    move-exception v0

    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error in onBeforeMainApplicationAttach: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    :goto_3
    :try_start_7
    invoke-static {p1}, Lcom/ninja/engine/MainActivity;->OooO00o(Landroid/content/Context;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4

    goto :goto_4

    :catch_4
    move-exception v0

    :try_start_8
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error initializing NativeBridge: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1

    :goto_4
    const/4 v0, 0x1

    :try_start_9
    invoke-static {v0}, Lcom/ninja/engine/MainActivity;->getURL(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v1}, Lcom/ninja/engine/MainActivity;->getApplicationInfo(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "/upload/logcat.php"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/app/framework/BlackBoxCore;->setLogcatUploadUrl(Ljava/lang/String;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_5

    goto :goto_5

    :catch_5
    move-exception v0

    :try_start_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error configuring logcat upload URL: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1

    :goto_5
    :try_start_b
    sget-object v0, Lcom/ninja/engine/o00oOo0o;->OooO00o:Lcom/ninja/engine/o00oOo0o;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00oOo0o;->OooO00o(Landroid/content/Context;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_6

    goto :goto_6

    :catch_6
    move-exception v0

    :try_start_c
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error in doAttachBaseContext: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1

    :goto_6
    :try_start_d
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lcom/app/framework/BlackBoxCore;->onAfterMainApplicationAttach(Landroid/app/Application;Landroid/content/Context;)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_7

    goto :goto_8

    :catch_7
    move-exception v0

    :try_start_e
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error in onAfterMainApplicationAttach: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1

    goto :goto_8

    :goto_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Critical error in attachBaseContext: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p1, :cond_2

    sput-object p1, Lcom/ninja/engine/app/App;->OooOo00:Landroid/content/Context;

    :cond_2
    :goto_8
    return-void
.end method

.method public onCreate()V
    .locals 4

    :try_start_0
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    invoke-static {}, Lcom/ninja/engine/Tc;->OooO0o()Lcom/ninja/engine/Tc$OooO0O0;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/Tc$OooO0O0;->OooO0OO(Z)Lcom/ninja/engine/Tc$OooO0O0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/Tc$OooO0O0;->OooO00o()Lcom/ninja/engine/Tc;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/ninja/engine/Sc;->OooO0oo(Landroid/content/Context;Lcom/ninja/engine/Tc;)V

    sget-object v0, Lcom/ninja/engine/app/App;->OooOOoo:Lcom/ninja/engine/app/App$OooO00o;

    sget-object v1, Lcom/ninja/engine/app/App;->OooOo00:Landroid/content/Context;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v2, 0x0

    const-string v3, "mContext"

    if-nez v1, :cond_0

    :try_start_1
    invoke-static {v3}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v1, v2

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_0
    :goto_0
    invoke-virtual {v0, v1}, Lcom/ninja/engine/app/App$OooO00o;->OooO0O0(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    sget-object v0, Lcom/ninja/engine/o00oOo0o;->OooO00o:Lcom/ninja/engine/o00oOo0o;

    sget-object v1, Lcom/ninja/engine/app/App;->OooOo00:Landroid/content/Context;

    if-nez v1, :cond_2

    invoke-static {v3}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    move-object v2, v1

    :goto_1
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o00oOo0o;->OooO0O0(Landroid/content/Context;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_3

    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error in onCreate: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_3
    return-void
.end method
