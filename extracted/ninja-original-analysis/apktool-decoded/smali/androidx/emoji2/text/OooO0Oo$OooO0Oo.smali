.class public Landroidx/emoji2/text/OooO0Oo$OooO0Oo;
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
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/emoji2/text/OooO0Oo$OooO0OO<",
        "Landroidx/emoji2/text/OooO0Oo$OooO0Oo;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO0O0:I

    iput v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO0OO:I

    iput p1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO00o:I

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO0OO()Landroidx/emoji2/text/OooO0Oo$OooO0Oo;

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
    iget p1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO00o:I

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    if-gt p2, p1, :cond_0

    .line 5
    .line 6
    if-ge p1, p3, :cond_0

    .line 7
    .line 8
    iput p2, p0, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO0O0:I

    .line 9
    .line 10
    iput p3, p0, Landroidx/emoji2/text/OooO0Oo$OooO0Oo;->OooO0OO:I

    .line 11
    .line 12
    return p4

    .line 13
    :cond_0
    if-gt p3, p1, :cond_1

    .line 14
    .line 15
    const/4 p4, 0x1

    .line 16
    :cond_1
    return p4
.end method

.method public OooO0OO()Landroidx/emoji2/text/OooO0Oo$OooO0Oo;
    .locals 0

    .line 1
    return-object p0
.end method
