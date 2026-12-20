.class public Lcom/ninja/engine/o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:I
    .annotation build Lcom/ninja/engine/ww;
    .end annotation
.end field

.field public final OooO0O0:I
    .annotation build Lcom/ninja/engine/ww;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o$OooO0O0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/ninja/engine/o$OooO0O0;->OooO00o(Lcom/ninja/engine/o$OooO0O0;)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/o;->OooO00o:I

    invoke-static {p1}, Lcom/ninja/engine/o$OooO0O0;->OooO0O0(Lcom/ninja/engine/o$OooO0O0;)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/o;->OooO0O0:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/o$OooO0O0;Lcom/ninja/engine/o$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/o;-><init>(Lcom/ninja/engine/o$OooO0O0;)V

    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0O0()I
    .locals 1
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method
