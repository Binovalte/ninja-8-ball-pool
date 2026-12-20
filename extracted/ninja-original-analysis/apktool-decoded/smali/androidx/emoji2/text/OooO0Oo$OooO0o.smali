.class public final Landroidx/emoji2/text/OooO0Oo$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/OooO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o"
.end annotation


# static fields
.field public static final OooO:I = 0x1

.field public static final OooOO0:I = 0x2


# instance fields
.field public OooO00o:I

.field public final OooO0O0:Landroidx/emoji2/text/OooO0o$OooO00o;

.field public OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

.field public OooO0Oo:Landroidx/emoji2/text/OooO0o$OooO00o;

.field public OooO0o:I

.field public OooO0o0:I

.field public final OooO0oO:Z

.field public final OooO0oo:[I


# direct methods
.method public constructor <init>(Landroidx/emoji2/text/OooO0o$OooO00o;Z[I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO00o:I

    iput-object p1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0O0:Landroidx/emoji2/text/OooO0o$OooO00o;

    iput-object p1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    iput-boolean p2, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oO:Z

    iput-object p3, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oo:[I

    return-void
.end method

.method public static OooO0Oo(I)Z
    .locals 1

    .line 1
    const v0, 0xfe0f

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static OooO0o(I)Z
    .locals 1

    .line 1
    const v0, 0xfe0e

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method


# virtual methods
.method public OooO00o(I)I
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    invoke-virtual {v0, p1}, Landroidx/emoji2/text/OooO0o$OooO00o;->OooO00o(I)Landroidx/emoji2/text/OooO0o$OooO00o;

    move-result-object v0

    iget v1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO00o:I

    const/4 v2, 0x1

    const/4 v3, 0x2

    if-eq v1, v3, :cond_2

    if-nez v0, :cond_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oO()I

    move-result v3

    goto :goto_1

    :cond_1
    iput v3, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO00o:I

    iput-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    iput v2, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o:I

    goto :goto_1

    :cond_2
    if-eqz v0, :cond_3

    iput-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    iget v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o:I

    add-int/2addr v0, v2

    iput v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o:I

    goto :goto_1

    :cond_3
    invoke-static {p1}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o(I)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_0

    :cond_4
    invoke-static {p1}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0Oo(I)Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_1

    :cond_5
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0o$OooO00o;->OooO0O0()Lcom/ninja/engine/DC;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o:I

    const/4 v3, 0x3

    if-ne v0, v2, :cond_6

    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oo()Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_6
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    iput-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0Oo:Landroidx/emoji2/text/OooO0o$OooO00o;

    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oO()I

    :goto_1
    iput p1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o0:I

    return v3
.end method

.method public OooO0O0()Lcom/ninja/engine/DC;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0o$OooO00o;->OooO0O0()Lcom/ninja/engine/DC;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/DC;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0Oo:Landroidx/emoji2/text/OooO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0o$OooO00o;->OooO0O0()Lcom/ninja/engine/DC;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0o0()Z
    .locals 2

    .line 1
    iget v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO00o:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0o$OooO00o;->OooO0O0()Lcom/ninja/engine/DC;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o:I

    const/4 v1, 0x1

    if-gt v0, v1, :cond_1

    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oo()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :cond_1
    :goto_0
    return v1
.end method

.method public final OooO0oO()I
    .locals 2

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO00o:I

    iget-object v1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0O0:Landroidx/emoji2/text/OooO0o$OooO00o;

    iput-object v1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    const/4 v1, 0x0

    iput v1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o:I

    return v0
.end method

.method public final OooO0oo()Z
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0o$OooO00o;->OooO0O0()Lcom/ninja/engine/DC;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/DC;->OooOO0o()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0o0:I

    invoke-static {v0}, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0Oo(I)Z

    move-result v0

    if-eqz v0, :cond_1

    return v1

    :cond_1
    iget-boolean v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oO:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oo:[I

    if-nez v0, :cond_2

    return v1

    :cond_2
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0o$OooO00o;->OooO0O0()Lcom/ninja/engine/DC;

    move-result-object v0

    invoke-virtual {v0, v2}, Lcom/ninja/engine/DC;->OooO0O0(I)I

    move-result v0

    iget-object v3, p0, Landroidx/emoji2/text/OooO0Oo$OooO0o;->OooO0oo:[I

    invoke-static {v3, v0}, Ljava/util/Arrays;->binarySearch([II)I

    move-result v0

    if-gez v0, :cond_3

    return v1

    :cond_3
    return v2
.end method
