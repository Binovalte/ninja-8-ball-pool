.class public Lcom/ninja/engine/o0Oo0O$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/qH$OooO0Oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0Oo0O;->OooOO0O()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0Oo0O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0Oo0O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0Oo0O$OooO00o;->OooO00o:Lcom/ninja/engine/o0Oo0O;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;Lcom/ninja/engine/mJ;Lcom/ninja/engine/qH$OooO0o0;)Lcom/ninja/engine/mJ;
    .locals 5
    .param p2    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/qH$OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget v0, p3, Lcom/ninja/engine/qH$OooO0o0;->OooO0Oo:I

    .line 2
    .line 3
    invoke-virtual {p2}, Lcom/ninja/engine/mJ;->OooOOOO()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/2addr v0, v1

    .line 8
    iput v0, p3, Lcom/ninja/engine/qH$OooO0o0;->OooO0Oo:I

    .line 9
    .line 10
    invoke-static {p1}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p2}, Lcom/ninja/engine/mJ;->OooOOOo()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p2}, Lcom/ninja/engine/mJ;->OooOOo0()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget v3, p3, Lcom/ninja/engine/qH$OooO0o0;->OooO00o:I

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    move v4, v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v4, v0

    .line 34
    :goto_1
    add-int/2addr v3, v4

    .line 35
    iput v3, p3, Lcom/ninja/engine/qH$OooO0o0;->OooO00o:I

    .line 36
    .line 37
    iget v3, p3, Lcom/ninja/engine/qH$OooO0o0;->OooO0OO:I

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move v0, v2

    .line 43
    :goto_2
    add-int/2addr v3, v0

    .line 44
    iput v3, p3, Lcom/ninja/engine/qH$OooO0o0;->OooO0OO:I

    .line 45
    .line 46
    invoke-virtual {p3, p1}, Lcom/ninja/engine/qH$OooO0o0;->OooO00o(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    return-object p2
.end method
