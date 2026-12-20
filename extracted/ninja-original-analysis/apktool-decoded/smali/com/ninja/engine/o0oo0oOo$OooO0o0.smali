.class public Lcom/ninja/engine/o0oo0oOo$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0oo0oOo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# static fields
.field public static final OooO0Oo:F = 3.4028235E38f


# instance fields
.field public OooO00o:F

.field public OooO0O0:F

.field public OooO0OO:F


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(FFF)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO00o:F

    iput p2, p0, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0O0:F

    iput p3, p0, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0OO:F

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/o0oo0oOo$OooO00o;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/o0oo0oOo$OooO0o0;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o0oo0oOo$OooO0o0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o0oo0oOo$OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 4
    iget v0, p1, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO00o:F

    iget v1, p1, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0O0:F

    iget p1, p1, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0OO:F

    invoke-direct {p0, v0, v1, p1}, Lcom/ninja/engine/o0oo0oOo$OooO0o0;-><init>(FFF)V

    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0OO:F

    .line 2
    .line 3
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 4
    .line 5
    .line 6
    cmpl-float v0, v0, v1

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public OooO0O0(FFF)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO00o:F

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0O0:F

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0OO:F

    .line 6
    .line 7
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/o0oo0oOo$OooO0o0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o0oo0oOo$OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p1, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO00o:F

    .line 2
    .line 3
    iget v1, p1, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0O0:F

    .line 4
    .line 5
    iget p1, p1, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0OO:F

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1, p1}, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0O0(FFF)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
