.class public final Lcom/ninja/engine/tI$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/tI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/tI$OooO0OO;

.field public OooO0O0:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/tI$OooO0O0;)Lcom/ninja/engine/tI$OooO0OO;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/tI$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO0O0:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/tI$OooO0O0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/tI$OooO0OO;->OooOOoo:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 4
    .line 5
    return-object p0
.end method

.method public OooO0OO()Lcom/ninja/engine/tI;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/tI;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/tI;-><init>(Lcom/ninja/engine/tI$OooO0O0;Lcom/ninja/engine/tI$OooO00o;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public OooO0Oo()Lcom/ninja/engine/tI$OooO0O0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/tI$OooO0OO;->OooOo0O:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 4
    .line 5
    return-object p0
.end method

.method public OooO0o(Lcom/ninja/engine/tI$OooO0OO;)Lcom/ninja/engine/tI$OooO0O0;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o0()Lcom/ninja/engine/tI$OooO0O0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/tI$OooO0OO;->OooOo0:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 4
    .line 5
    return-object p0
.end method

.method public OooO0oO()Lcom/ninja/engine/tI$OooO0O0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/tI$OooO0OO;->OooOo00:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 4
    .line 5
    return-object p0
.end method

.method public OooO0oo(I)Lcom/ninja/engine/tI$OooO0O0;
    .locals 1

    .line 1
    iput p1, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO0O0:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/tI$OooO0OO;->OooOOoo:Lcom/ninja/engine/tI$OooO0OO;

    .line 6
    .line 7
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/tI$OooO0O0;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const v0, 0x7fffffff

    .line 11
    .line 12
    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    sget-object p1, Lcom/ninja/engine/tI$OooO0OO;->OooOo0O:Lcom/ninja/engine/tI$OooO0OO;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    sget-object p1, Lcom/ninja/engine/tI$OooO0OO;->OooOo00:Lcom/ninja/engine/tI$OooO0OO;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :goto_1
    return-object p0
.end method
