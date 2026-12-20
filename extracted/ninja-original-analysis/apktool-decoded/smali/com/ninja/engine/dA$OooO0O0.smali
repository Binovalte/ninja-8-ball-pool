.class public Lcom/ninja/engine/dA$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/dA;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:Ljava/util/TimeZone;

.field public OooO0o0:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0OO:I

    .line 6
    .line 7
    const-string v1, "UTC"

    .line 8
    .line 9
    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0Oo:Ljava/util/TimeZone;

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0o0:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/dA;
    .locals 8

    .line 1
    new-instance v7, Lcom/ninja/engine/dA;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO00o:I

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0O0:I

    .line 6
    .line 7
    iget v3, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0OO:I

    .line 8
    .line 9
    iget-object v4, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0Oo:Ljava/util/TimeZone;

    .line 10
    .line 11
    iget-boolean v5, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0o0:Z

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    move-object v0, v7

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/dA;-><init>(IIILjava/util/TimeZone;ZLcom/ninja/engine/dA$OooO00o;)V

    .line 16
    .line 17
    .line 18
    return-object v7
.end method

.method public OooO0O0(I)Lcom/ninja/engine/dA$OooO0O0;
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0O0:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0OO(I)Lcom/ninja/engine/dA$OooO0O0;
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO00o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/dA$OooO0O0;
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0OO:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o(Ljava/util/TimeZone;)Lcom/ninja/engine/dA$OooO0O0;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0Oo:Ljava/util/TimeZone;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o0()Lcom/ninja/engine/dA$OooO0O0;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/dA$OooO0O0;->OooO0o0:Z

    .line 3
    .line 4
    return-object p0
.end method
