.class public Landroidx/emoji2/text/OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/o00OO0OO;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/emoji2/text/OooO0OO$OooO0o;,
        Landroidx/emoji2/text/OooO0OO$OooOOO0;,
        Landroidx/emoji2/text/OooO0OO$OooO0Oo;,
        Landroidx/emoji2/text/OooO0OO$OooOO0;,
        Landroidx/emoji2/text/OooO0OO$OooO0o0;,
        Landroidx/emoji2/text/OooO0OO$OooO0OO;,
        Landroidx/emoji2/text/OooO0OO$OooO0O0;,
        Landroidx/emoji2/text/OooO0OO$OooO0oo;,
        Landroidx/emoji2/text/OooO0OO$OooO0oO;,
        Landroidx/emoji2/text/OooO0OO$OooOO0O;,
        Landroidx/emoji2/text/OooO0OO$OooO00o;,
        Landroidx/emoji2/text/OooO0OO$OooO;,
        Landroidx/emoji2/text/OooO0OO$OooOO0o;
    }
.end annotation


# static fields
.field public static final OooOOOO:Ljava/lang/String; = "android.support.text.emoji.emojiCompat_metadataVersion"

.field public static final OooOOOo:Ljava/lang/String; = "android.support.text.emoji.emojiCompat_replaceAll"

.field public static final OooOOo:I = 0x0

.field public static final OooOOo0:I = 0x3

.field public static final OooOOoo:I = 0x1

.field public static final OooOo:I = 0x0

.field public static final OooOo0:I = 0x0

.field public static final OooOo00:I = 0x2

.field public static final OooOo0O:I = 0x1

.field public static final OooOo0o:I = 0x2

.field public static final OooOoO:I = 0x0

.field public static final OooOoO0:I = 0x1

.field public static final OooOoOO:I = 0x1

.field public static final OooOoo:I = 0x7fffffff
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation
.end field

.field public static final OooOoo0:I = 0x2

.field public static final OooOooO:Ljava/lang/Object;

.field public static final OooOooo:Ljava/lang/Object;

.field public static volatile Oooo000:Landroidx/emoji2/text/OooO0OO; = null
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "INSTANCE_LOCK"
    .end annotation
.end field

.field public static volatile Oooo00O:Z = false
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "CONFIG_LOCK"
    .end annotation
.end field

.field public static final Oooo00o:Ljava/lang/String; = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK\'s manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message."


# instance fields
.field public final OooO:Z

.field public final OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Ljava/util/Set;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mInitLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/emoji2/text/OooO0OO$OooO0oO;",
            ">;"
        }
    .end annotation
.end field

.field public volatile OooO0OO:I
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "mInitLock"
    .end annotation
.end field

.field public final OooO0Oo:Landroid/os/Handler;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0o:Landroidx/emoji2/text/OooO0OO$OooOO0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0oO:Landroidx/emoji2/text/OooO0OO$OooOOO0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0oo:Z

.field public final OooOO0:[I
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooOO0O:Z

.field public final OooOO0o:I

.field public final OooOOO:Landroidx/emoji2/text/OooO0OO$OooO0o;

.field public final OooOOO0:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/emoji2/text/OooO0OO;->OooOooO:Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/emoji2/text/OooO0OO;->OooOooo:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/emoji2/text/OooO0OO$OooO0Oo;)V
    .locals 2
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    const/4 v0, 0x3

    iput v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I

    iget-boolean v0, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0OO:Z

    iput-boolean v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0oo:Z

    iget-boolean v0, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0Oo:Z

    iput-boolean v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO:Z

    iget-object v0, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o0:[I

    iput-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOO0:[I

    iget-boolean v0, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0oO:Z

    iput-boolean v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOO0O:Z

    iget v0, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0oo:I

    iput v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOO0o:I

    iget-object v0, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO00o:Landroidx/emoji2/text/OooO0OO$OooOO0;

    iput-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o:Landroidx/emoji2/text/OooO0OO$OooOO0;

    iget v0, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO:I

    iput v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOOO0:I

    iget-object v0, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooOO0:Landroidx/emoji2/text/OooO0OO$OooO0o;

    iput-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOOO:Landroidx/emoji2/text/OooO0OO$OooO0o;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0Oo:Landroid/os/Handler;

    new-instance v0, Lcom/ninja/engine/o00ooooo;

    invoke-direct {v0}, Lcom/ninja/engine/o00ooooo;-><init>()V

    iput-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0O0:Ljava/util/Set;

    iget-object v1, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0O0:Landroidx/emoji2/text/OooO0OO$OooOOO0;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Landroidx/emoji2/text/OooO0OO$OooO0o0;

    invoke-direct {v1}, Landroidx/emoji2/text/OooO0OO$OooO0o0;-><init>()V

    :goto_0
    iput-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0oO:Landroidx/emoji2/text/OooO0OO$OooOOO0;

    iget-object v1, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o:Ljava/util/Set;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object p1, p1, Landroidx/emoji2/text/OooO0OO$OooO0Oo;->OooO0o:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    :cond_1
    new-instance p1, Landroidx/emoji2/text/OooO0OO$OooO0O0;

    invoke-direct {p1, p0}, Landroidx/emoji2/text/OooO0OO$OooO0O0;-><init>(Landroidx/emoji2/text/OooO0OO;)V

    iput-object p1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooOo0()V

    return-void
.end method

.method public static synthetic OooO00o(Landroidx/emoji2/text/OooO0OO;)Landroidx/emoji2/text/OooO0OO$OooOOO0;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0oO:Landroidx/emoji2/text/OooO0OO$OooOOO0;

    return-object p0
.end method

.method public static synthetic OooO0O0(Landroidx/emoji2/text/OooO0OO;)Landroidx/emoji2/text/OooO0OO$OooO0o;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/emoji2/text/OooO0OO;->OooOOO:Landroidx/emoji2/text/OooO0OO$OooO0o;

    return-object p0
.end method

.method public static OooO0OO()Landroidx/emoji2/text/OooO0OO;
    .locals 4
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Landroidx/emoji2/text/OooO0OO;->OooOooO:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v3, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK\'s manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message."

    invoke-static {v2, v3}, Lcom/ninja/engine/ih;->OooOOOO(ZLjava/lang/String;)V

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public static OooOO0(Landroid/view/inputmethod/InputConnection;Landroid/text/Editable;IIZ)Z
    .locals 0
    .param p0    # Landroid/view/inputmethod/InputConnection;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/text/Editable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/emoji2/text/OooO0Oo;->OooO0o(Landroid/view/inputmethod/InputConnection;Landroid/text/Editable;IIZ)Z

    move-result p0

    return p0
.end method

.method public static OooOO0O(Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
    .locals 0
    .param p0    # Landroid/text/Editable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/KeyEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/emoji2/text/OooO0Oo;->OooO0oO(Landroid/text/Editable;ILandroid/view/KeyEvent;)Z

    move-result p0

    return p0
.end method

.method public static OooOOO(Landroid/content/Context;)Landroidx/emoji2/text/OooO0OO;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    invoke-static {p0, v0}, Landroidx/emoji2/text/OooO0OO;->OooOOOO(Landroid/content/Context;Landroidx/emoji2/text/OooO00o$OooO00o;)Landroidx/emoji2/text/OooO0OO;

    move-result-object p0

    return-object p0
.end method

.method public static OooOOOO(Landroid/content/Context;Landroidx/emoji2/text/OooO00o$OooO00o;)Landroidx/emoji2/text/OooO0OO;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroidx/emoji2/text/OooO00o$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    sget-boolean v0, Landroidx/emoji2/text/OooO0OO;->Oooo00O:Z

    if-eqz v0, :cond_0

    sget-object p0, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    return-object p0

    :cond_0
    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Landroidx/emoji2/text/OooO00o$OooO00o;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Landroidx/emoji2/text/OooO00o$OooO00o;-><init>(Landroidx/emoji2/text/OooO00o$OooO0O0;)V

    :goto_0
    invoke-virtual {p1, p0}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO0OO(Landroid/content/Context;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;

    move-result-object p0

    sget-object p1, Landroidx/emoji2/text/OooO0OO;->OooOooo:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    sget-boolean v0, Landroidx/emoji2/text/OooO0OO;->Oooo00O:Z

    if-nez v0, :cond_3

    if-eqz p0, :cond_2

    invoke-static {p0}, Landroidx/emoji2/text/OooO0OO;->OooOOOo(Landroidx/emoji2/text/OooO0OO$OooO0Oo;)Landroidx/emoji2/text/OooO0OO;

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p0, 0x1

    sput-boolean p0, Landroidx/emoji2/text/OooO0OO;->Oooo00O:Z

    :cond_3
    sget-object p0, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    monitor-exit p1

    return-object p0

    :goto_2
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method public static OooOOOo(Landroidx/emoji2/text/OooO0OO$OooO0Oo;)Landroidx/emoji2/text/OooO0OO;
    .locals 2
    .param p0    # Landroidx/emoji2/text/OooO0OO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    if-nez v0, :cond_1

    sget-object v1, Landroidx/emoji2/text/OooO0OO;->OooOooO:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    sget-object v0, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/emoji2/text/OooO0OO;

    invoke-direct {v0, p0}, Landroidx/emoji2/text/OooO0OO;-><init>(Landroidx/emoji2/text/OooO0OO$OooO0Oo;)V

    sput-object v0, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    goto :goto_2

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_2
    return-object v0
.end method

.method public static OooOOo0()Z
    .locals 1

    .line 1
    sget-object v0, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public static OooOoo(Landroidx/emoji2/text/OooO0OO$OooO0Oo;)Landroidx/emoji2/text/OooO0OO;
    .locals 2
    .param p0    # Landroidx/emoji2/text/OooO0OO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Landroidx/emoji2/text/OooO0OO;->OooOooO:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    new-instance v1, Landroidx/emoji2/text/OooO0OO;

    invoke-direct {v1, p0}, Landroidx/emoji2/text/OooO0OO;-><init>(Landroidx/emoji2/text/OooO0OO$OooO0Oo;)V

    sput-object v1, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method public static OooOooO(Landroidx/emoji2/text/OooO0OO;)Landroidx/emoji2/text/OooO0OO;
    .locals 1
    .param p0    # Landroidx/emoji2/text/OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0o:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/emoji2/text/OooO0OO;->OooOooO:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sput-object p0, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    sget-object p0, Landroidx/emoji2/text/OooO0OO;->Oooo000:Landroidx/emoji2/text/OooO0OO;

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method public static OooOooo(Z)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0o:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/emoji2/text/OooO0OO;->OooOooo:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sput-boolean p0, Landroidx/emoji2/text/OooO0OO;->Oooo00O:Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method


# virtual methods
.method public OooO()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return v0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v0
.end method

.method public OooO0Oo()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooOOoo()Z

    move-result v0

    const-string v1, "Not initialized yet"

    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooOOOO(ZLjava/lang/String;)V

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public OooO0o(Ljava/lang/CharSequence;I)I
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooOOoo()Z

    move-result v0

    const-string v1, "Not initialized yet"

    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooOOOO(ZLjava/lang/String;)V

    const-string v0, "sequence cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0, p1, p2}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO0OO(Ljava/lang/CharSequence;I)I

    move-result p1

    return p1
.end method

.method public OooO0o0(Ljava/lang/CharSequence;I)I
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0, p1, p2}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO0O0(Ljava/lang/CharSequence;I)I

    move-result p1

    return p1
.end method

.method public OooO0oO()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOO0o:I

    return v0
.end method

.method public OooO0oo(Ljava/lang/CharSequence;I)I
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0, p1, p2}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO0Oo(Ljava/lang/CharSequence;I)I

    move-result p1

    return p1
.end method

.method public OooOO0o(Ljava/lang/CharSequence;)Z
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooOOoo()Z

    move-result v0

    const-string v1, "Not initialized yet"

    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooOOOO(ZLjava/lang/String;)V

    const-string v0, "sequence cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0, p1}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO0o0(Ljava/lang/CharSequence;)Z

    move-result p1

    return p1
.end method

.method public OooOOO0(Ljava/lang/CharSequence;I)Z
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooOOoo()Z

    move-result v0

    const-string v1, "Not initialized yet"

    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooOOOO(ZLjava/lang/String;)V

    const-string v0, "sequence cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0, p1, p2}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO0o(Ljava/lang/CharSequence;I)Z

    move-result p1

    return p1
.end method

.method public OooOOo()Z
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOO0O:Z

    return v0
.end method

.method public final OooOOoo()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooO()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public OooOo(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    const/4 v0, 0x0

    if-nez p1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    :goto_0
    invoke-virtual {p0, p1, v0, v1}, Landroidx/emoji2/text/OooO0OO;->OooOoO0(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1
.end method

.method public final OooOo0()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOOO0:I

    if-nez v0, :cond_0

    const/4 v0, 0x0

    iput v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooO()I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO0oO()V

    :cond_1
    return-void

    :goto_1
    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v0
.end method

.method public OooOo00()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/emoji2/text/OooO0OO;->OooOOO0:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v0, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading"

    invoke-static {v2, v0}, Lcom/ninja/engine/ih;->OooOOOO(ZLjava/lang/String;)V

    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooOOoo()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-void

    :cond_2
    :try_start_1
    iput v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO0oO()V

    return-void

    :catchall_0
    move-exception v0

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v0
.end method

.method public OooOo0O(Ljava/lang/Throwable;)V
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    const/4 v1, 0x2

    :try_start_0
    iput v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0O0:Ljava/util/Set;

    invoke-interface {v0, v1}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0O0:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0Oo:Landroid/os/Handler;

    new-instance v2, Landroidx/emoji2/text/OooO0OO$OooO0oo;

    iget v3, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I

    invoke-direct {v2, v0, v3, p1}, Landroidx/emoji2/text/OooO0OO$OooO0oo;-><init>(Ljava/util/Collection;ILjava/lang/Throwable;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw p1
.end method

.method public OooOo0o()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    const/4 v1, 0x1

    :try_start_0
    iput v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0O0:Ljava/util/Set;

    invoke-interface {v0, v1}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0O0:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0Oo:Landroid/os/Handler;

    new-instance v2, Landroidx/emoji2/text/OooO0OO$OooO0oo;

    iget v3, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I

    invoke-direct {v2, v0, v3}, Landroidx/emoji2/text/OooO0OO$OooO0oo;-><init>(Ljava/util/Collection;I)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception v0

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v0
.end method

.method public OooOoO(Ljava/lang/CharSequence;III)Ljava/lang/CharSequence;
    .locals 6
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-virtual/range {v0 .. v5}, Landroidx/emoji2/text/OooO0OO;->OooOoOO(Ljava/lang/CharSequence;IIII)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1
.end method

.method public OooOoO0(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    const v0, 0x7fffffff

    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/emoji2/text/OooO0OO;->OooOoO(Ljava/lang/CharSequence;III)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1
.end method

.method public OooOoOO(Ljava/lang/CharSequence;IIII)Ljava/lang/CharSequence;
    .locals 7
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooOOoo()Z

    move-result v0

    const-string v1, "Not initialized yet"

    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooOOOO(ZLjava/lang/String;)V

    const-string v0, "start cannot be negative"

    invoke-static {p2, v0}, Lcom/ninja/engine/ih;->OooOO0(ILjava/lang/String;)I

    const-string v0, "end cannot be negative"

    invoke-static {p3, v0}, Lcom/ninja/engine/ih;->OooOO0(ILjava/lang/String;)I

    const-string v0, "maxEmojiCount cannot be negative"

    invoke-static {p4, v0}, Lcom/ninja/engine/ih;->OooOO0(ILjava/lang/String;)I

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-gt p2, p3, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v3, "start should be <= than end"

    invoke-static {v2, v3}, Lcom/ninja/engine/ih;->OooO0O0(ZLjava/lang/Object;)V

    if-nez p1, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-gt p2, v2, :cond_2

    const/4 v2, 0x1

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    const-string v3, "start should be < than charSequence length"

    invoke-static {v2, v3}, Lcom/ninja/engine/ih;->OooO0O0(ZLjava/lang/Object;)V

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-gt p3, v2, :cond_3

    const/4 v2, 0x1

    goto :goto_2

    :cond_3
    const/4 v2, 0x0

    :goto_2
    const-string v3, "end should be < than charSequence length"

    invoke-static {v2, v3}, Lcom/ninja/engine/ih;->OooO0O0(ZLjava/lang/Object;)V

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-eqz v2, :cond_7

    if-ne p2, p3, :cond_4

    goto :goto_4

    :cond_4
    if-eq p5, v1, :cond_6

    const/4 v1, 0x2

    if-eq p5, v1, :cond_5

    iget-boolean v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0oo:Z

    move v6, v0

    goto :goto_3

    :cond_5
    const/4 v6, 0x0

    goto :goto_3

    :cond_6
    const/4 v6, 0x1

    :goto_3
    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    move-object v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO0oo(Ljava/lang/CharSequence;IIIZ)Ljava/lang/CharSequence;

    move-result-object p1

    :cond_7
    :goto_4
    return-object p1
.end method

.method public OooOoo0(Landroidx/emoji2/text/OooO0OO$OooO0oO;)V
    .locals 3
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooO0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const-string v0, "initCallback cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    iget v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0O0:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0Oo:Landroid/os/Handler;

    new-instance v1, Landroidx/emoji2/text/OooO0OO$OooO0oo;

    iget v2, p0, Landroidx/emoji2/text/OooO0OO;->OooO0OO:I

    invoke-direct {v1, p1, v2}, Landroidx/emoji2/text/OooO0OO$OooO0oo;-><init>(Landroidx/emoji2/text/OooO0OO$OooO0oO;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    iget-object p1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {p1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-void

    :goto_2
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw p1
.end method

.method public Oooo000(Landroidx/emoji2/text/OooO0OO$OooO0oO;)V
    .locals 1
    .param p1    # Landroidx/emoji2/text/OooO0OO$OooO0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const-string v0, "initCallback cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0O0:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {p1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO00o:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw p1
.end method

.method public Oooo00O(Landroid/view/inputmethod/EditorInfo;)V
    .locals 1
    .param p1    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0OO;->OooOOoo()Z

    move-result v0

    if-eqz v0, :cond_2

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p1, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    if-nez v0, :cond_1

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iput-object v0, p1, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    :cond_1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO;->OooO0o0:Landroidx/emoji2/text/OooO0OO$OooO0OO;

    invoke-virtual {v0, p1}, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO(Landroid/view/inputmethod/EditorInfo;)V

    :cond_2
    :goto_0
    return-void
.end method
