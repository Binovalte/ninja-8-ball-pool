.class public final Landroidx/emoji2/text/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/emoji2/text/OooO00o$OooO00o;,
        Landroidx/emoji2/text/OooO00o$OooO0O0;,
        Landroidx/emoji2/text/OooO00o$OooO0Oo;,
        Landroidx/emoji2/text/OooO00o$OooO0OO;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static OooO00o(Landroid/content/Context;)Landroidx/emoji2/text/OooO0o0;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    new-instance v0, Landroidx/emoji2/text/OooO00o$OooO00o;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/emoji2/text/OooO00o$OooO00o;-><init>(Landroidx/emoji2/text/OooO00o$OooO0O0;)V

    invoke-virtual {v0, p0}, Landroidx/emoji2/text/OooO00o$OooO00o;->OooO0OO(Landroid/content/Context;)Landroidx/emoji2/text/OooO0OO$OooO0Oo;

    move-result-object p0

    check-cast p0, Landroidx/emoji2/text/OooO0o0;

    return-object p0
.end method
