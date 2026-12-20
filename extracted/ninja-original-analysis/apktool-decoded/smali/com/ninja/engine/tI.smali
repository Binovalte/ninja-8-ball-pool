.class public final Lcom/ninja/engine/tI;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/tI$OooO0O0;,
        Lcom/ninja/engine/tI$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooO0OO:Lcom/ninja/engine/tI;

.field public static final OooO0Oo:Lcom/ninja/engine/tI;

.field public static final OooO0o0:Lcom/ninja/engine/tI;


# instance fields
.field public OooO00o:Lcom/ninja/engine/tI$OooO0OO;

.field public OooO0O0:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/tI$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/tI$OooO0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/tI$OooO0O0;->OooO()Lcom/ninja/engine/tI$OooO0O0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/tI$OooO0O0;->OooO0OO()Lcom/ninja/engine/tI;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/ninja/engine/tI;->OooO0OO:Lcom/ninja/engine/tI;

    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/tI$OooO0O0;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/ninja/engine/tI$OooO0O0;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/ninja/engine/tI$OooO0O0;->OooO0o0()Lcom/ninja/engine/tI$OooO0O0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/ninja/engine/tI$OooO0O0;->OooO0OO()Lcom/ninja/engine/tI;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lcom/ninja/engine/tI;->OooO0Oo:Lcom/ninja/engine/tI;

    .line 30
    .line 31
    new-instance v0, Lcom/ninja/engine/tI$OooO0O0;

    .line 32
    .line 33
    invoke-direct {v0}, Lcom/ninja/engine/tI$OooO0O0;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/ninja/engine/tI$OooO0O0;->OooO0Oo()Lcom/ninja/engine/tI$OooO0O0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/ninja/engine/tI$OooO0O0;->OooO0OO()Lcom/ninja/engine/tI;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, Lcom/ninja/engine/tI;->OooO0o0:Lcom/ninja/engine/tI;

    .line 45
    .line 46
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/tI$OooO0O0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/ninja/engine/tI$OooO0O0;->OooO00o(Lcom/ninja/engine/tI$OooO0O0;)Lcom/ninja/engine/tI$OooO0OO;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/tI;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    invoke-static {p1}, Lcom/ninja/engine/tI$OooO0O0;->OooO0O0(Lcom/ninja/engine/tI$OooO0O0;)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/tI;->OooO0O0:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/tI$OooO0O0;Lcom/ninja/engine/tI$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/tI;-><init>(Lcom/ninja/engine/tI$OooO0O0;)V

    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tI;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/tI$OooO0OO;->OooOo0O:Lcom/ninja/engine/tI$OooO0OO;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooO0O0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tI;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/tI$OooO0OO;->OooOo0:Lcom/ninja/engine/tI$OooO0OO;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooO0OO()Lcom/ninja/engine/tI$OooO0OO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tI;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/tI;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tI;->OooO00o:Lcom/ninja/engine/tI$OooO0OO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/tI$OooO0OO;->OooOOoo:Lcom/ninja/engine/tI$OooO0OO;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method
