.class public final Lcom/ninja/engine/o0oOo0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/oooOoo0O;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0oOo0$OooO0OO;,
        Lcom/ninja/engine/o0oOo0$OooO00o;,
        Lcom/ninja/engine/o0oOo0$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0OO:Lcom/ninja/engine/o0oOo0$OooO0OO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/o0oOo0$OooO0O0;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/ninja/engine/o0oOo0$OooO0OO;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/ninja/engine/o0oOo0;->OooO0OO:Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 15
    .line 16
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0oOo0;->OooO00o:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public static final OooO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO00o;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lcom/ninja/engine/o0oOo0$OooO00o;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/ninja/engine/o0oOo0$OooO00o;->OooO00o:Ljava/lang/Throwable;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "Trying to call \'getOrThrow\' on a failed channel result: "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0
.end method

.method public static final synthetic OooO00o()Lcom/ninja/engine/o0oOo0$OooO0OO;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/o0oOo0;->OooO0OO:Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0O0(Ljava/lang/Object;)Lcom/ninja/engine/o0oOo0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0oOo0;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public static OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/ninja/engine/o0oOo0;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/o0oOo0;->OooOOOO()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public static final OooO0o(Ljava/lang/Object;)Ljava/lang/Throwable;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p0, Lcom/ninja/engine/o0oOo0$OooO00o;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p0, v1

    .line 10
    :goto_0
    if-eqz p0, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/o0oOo0$OooO00o;->OooO00o:Ljava/lang/Throwable;

    .line 13
    .line 14
    :cond_1
    return-object v1
.end method

.method public static final OooO0o0(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0oO()V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-void
.end method

.method public static final OooO0oo(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    :goto_0
    return-object p0
.end method

.method public static OooOO0(Ljava/lang/Object;)I
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    :goto_0
    return p0
.end method

.method public static final OooOO0O(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p0, Lcom/ninja/engine/o0oOo0$OooO00o;

    .line 2
    .line 3
    return p0
.end method

.method public static final OooOO0o(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 2
    .line 3
    return p0
.end method

.method public static OooOOO(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/ninja/engine/o0oOo0$OooO00o;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0oOo0$OooO00o;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "Value("

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const/16 p0, 0x29

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :goto_0
    return-object p0
.end method

.method public static final OooOOO0(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 2
    .line 3
    xor-int/lit8 p0, p0, 0x1

    .line 4
    .line 5
    return p0
.end method


# virtual methods
.method public final synthetic OooOOOO()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOo0;->OooO00o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOo0;->OooO00o:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/o0oOo0;->OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOo0;->OooO00o:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/o0oOo0;->OooOO0(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOo0;->OooO00o:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/o0oOo0;->OooOOO(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
