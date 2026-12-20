.class public Landroidx/emoji2/text/OooO0Oo$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/emoji2/text/OooO0Oo$OooO0OO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/OooO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/emoji2/text/OooO0Oo$OooO0OO<",
        "Landroidx/emoji2/text/OooO0Oo$OooO0o0;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o0;->OooO00o:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0Oo$OooO0o0;->OooO0OO()Landroidx/emoji2/text/OooO0Oo$OooO0o0;

    move-result-object v0

    return-object v0
.end method

.method public OooO0O0(Ljava/lang/CharSequence;IILcom/ninja/engine/DC;)Z
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-interface {p1, p2, p3}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o0;->OooO00o:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, p2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 p2, 0x1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p4, p2}, Lcom/ninja/engine/DC;->OooOOOO(Z)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_0
    return p2
.end method

.method public OooO0OO()Landroidx/emoji2/text/OooO0Oo$OooO0o0;
    .locals 0

    .line 1
    return-object p0
.end method
