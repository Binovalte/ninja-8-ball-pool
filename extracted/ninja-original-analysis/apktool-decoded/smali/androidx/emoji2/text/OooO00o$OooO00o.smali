.class public Landroidx/emoji2/text/OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# static fields
.field public static final OooO0O0:Ljava/lang/String; = "emoji2.text.DefaultEmojiConfig"
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public static final OooO0OO:Ljava/lang/String; = "androidx.content.action.LOAD_EMOJI_FONT"
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public static final OooO0Oo:Ljava/lang/String; = "emojicompat-emoji-font"
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Landroidx/emoji2/text/OooO00o$OooO0O0;


# direct methods
.method public constructor <init>(Landroidx/emoji2/text/OooO00o$OooO0O0;)V
    .locals 0
    .param p1    # Landroidx/emoji2/text/OooO00o$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO0o0()Landroidx/emoji2/text/OooO00o$OooO0O0;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO00o:Landroidx/emoji2/text/OooO00o$OooO0O0;

    return-void
.end method

.method public static OooO0o0()Landroidx/emoji2/text/OooO00o$OooO0O0;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    new-instance v0, Landroidx/emoji2/text/OooO00o$OooO0Oo;

    invoke-direct {v0}, Landroidx/emoji2/text/OooO00o$OooO0Oo;-><init>()V

    return-object v0

    :cond_0
    new-instance v0, Landroidx/emoji2/text/OooO00o$OooO0OO;

    invoke-direct {v0}, Landroidx/emoji2/text/OooO00o$OooO0OO;-><init>()V

    return-object v0
.end method


# virtual methods
.method public final OooO00o(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v0, Landroidx/emoji2/text/OooO0o0;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2}, Landroidx/emoji2/text/OooO0o0;-><init>(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final OooO0O0([Landroid/content/pm/Signature;)Ljava/util/List;
    .locals 4
    .param p1    # [Landroid/content/pm/Signature;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroid/content/pm/Signature;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[B>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, p1, v2

    invoke-virtual {v3}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public OooO0OO(Landroid/content/Context;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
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
    invoke-virtual {p0, p1}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/oo00Ooo;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO00o(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;

    move-result-object p1

    return-object p1
.end method

.method public final OooO0Oo(Landroid/content/pm/ProviderInfo;Landroid/content/pm/PackageManager;)Lcom/ninja/engine/oo00Ooo;
    .locals 3
    .param p1    # Landroid/content/pm/ProviderInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/pm/PackageManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/pm/PackageManager$NameNotFoundException;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Landroid/content/pm/ProviderInfo;->authority:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p1, p1, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO00o:Landroidx/emoji2/text/OooO00o$OooO0O0;

    .line 6
    .line 7
    invoke-virtual {v1, p2, p1}, Landroidx/emoji2/text/OooO00o$OooO0O0;->OooO0O0(Landroid/content/pm/PackageManager;Ljava/lang/String;)[Landroid/content/pm/Signature;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p0, p2}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO0O0([Landroid/content/pm/Signature;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    new-instance v1, Lcom/ninja/engine/oo00Ooo;

    .line 16
    .line 17
    const-string v2, "emojicompat-emoji-font"

    .line 18
    .line 19
    invoke-direct {v1, v0, p1, v2, p2}, Lcom/ninja/engine/oo00Ooo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public final OooO0o(Landroid/content/pm/ProviderInfo;)Z
    .locals 1
    .param p1    # Landroid/content/pm/ProviderInfo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    iget-object p1, p1, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    if-eqz p1, :cond_0

    iget p1, p1, Landroid/content/pm/ApplicationInfo;->flags:I

    const/4 v0, 0x1

    and-int/2addr p1, v0

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final OooO0oO(Landroid/content/pm/PackageManager;)Landroid/content/pm/ProviderInfo;
    .locals 3
    .param p1    # Landroid/content/pm/PackageManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO00o:Landroidx/emoji2/text/OooO00o$OooO0O0;

    new-instance v1, Landroid/content/Intent;

    const-string v2, "androidx.content.action.LOAD_EMOJI_FONT"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, v2}, Landroidx/emoji2/text/OooO00o$OooO0O0;->OooO0OO(Landroid/content/pm/PackageManager;Landroid/content/Intent;I)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/pm/ResolveInfo;

    iget-object v1, p0, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO00o:Landroidx/emoji2/text/OooO00o$OooO0O0;

    invoke-virtual {v1, v0}, Landroidx/emoji2/text/OooO00o$OooO0O0;->OooO00o(Landroid/content/pm/ResolveInfo;)Landroid/content/pm/ProviderInfo;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO0o(Landroid/content/pm/ProviderInfo;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/oo00Ooo;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "Package manager required to locate emoji font provider"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO0oO(Landroid/content/pm/PackageManager;)Landroid/content/pm/ProviderInfo;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    :try_start_0
    invoke-virtual {p0, v0, p1}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO0Oo(Landroid/content/pm/ProviderInfo;Landroid/content/pm/PackageManager;)Lcom/ninja/engine/oo00Ooo;

    .line 19
    .line 20
    .line 21
    move-result-object p1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    return-object p1

    .line 23
    :catch_0
    return-object v1
.end method
