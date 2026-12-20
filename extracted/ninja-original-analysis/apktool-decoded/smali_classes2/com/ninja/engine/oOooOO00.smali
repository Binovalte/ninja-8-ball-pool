.class public final Lcom/ninja/engine/oOooOO00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOooOO00$OooO00o;,
        Lcom/ninja/engine/oOooOO00$OooO0O0;,
        Lcom/ninja/engine/oOooOO00$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "Ljava/io/File;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/io/File;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/oOooOOO0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/io/File;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/io/File;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0o:I

.field public final OooO0o0:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/io/File;",
            "Ljava/io/IOException;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;)V
    .locals 10
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOooOOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "start"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "direction"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v8, 0x20

    const/4 v9, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v9}, Lcom/ninja/engine/oOooOO00;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;IILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 2
    sget-object p2, Lcom/ninja/engine/oOooOOO0;->OooOOoo:Lcom/ninja/engine/oOooOOO0;

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oOooOO00;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Lcom/ninja/engine/oOooOOO0;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/io/File;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/io/File;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/io/File;",
            "-",
            "Ljava/io/IOException;",
            "Lcom/ninja/engine/hE;",
            ">;I)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOooOO00;->OooO00o:Ljava/io/File;

    iput-object p2, p0, Lcom/ninja/engine/oOooOO00;->OooO0O0:Lcom/ninja/engine/oOooOOO0;

    iput-object p3, p0, Lcom/ninja/engine/oOooOO00;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    iput-object p4, p0, Lcom/ninja/engine/oOooOO00;->OooO0Oo:Lcom/ninja/engine/oo0OO00;

    iput-object p5, p0, Lcom/ninja/engine/oOooOO00;->OooO0o0:Lcom/ninja/engine/oo0OO0oo;

    iput p6, p0, Lcom/ninja/engine/oOooOO00;->OooO0o:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;IILcom/ninja/engine/oOO000oo;)V
    .locals 7

    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_0

    .line 4
    sget-object p2, Lcom/ninja/engine/oOooOOO0;->OooOOoo:Lcom/ninja/engine/oOooOOO0;

    :cond_0
    move-object v2, p2

    and-int/lit8 p2, p7, 0x20

    if-eqz p2, :cond_1

    const p6, 0x7fffffff

    const v6, 0x7fffffff

    goto :goto_0

    :cond_1
    move v6, p6

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/oOooOO00;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;I)V

    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/oOooOO00;)Lcom/ninja/engine/oOooOOO0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOooOO00;->OooO0O0:Lcom/ninja/engine/oOooOOO0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/oOooOO00;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/oOooOO00;->OooO0o:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic OooO0o(Lcom/ninja/engine/oOooOO00;)Lcom/ninja/engine/oo0OO0oo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOooOO00;->OooO0o0:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/oOooOO00;)Lcom/ninja/engine/oo0OO00;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOooOO00;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0oO(Lcom/ninja/engine/oOooOO00;)Lcom/ninja/engine/oo0OO00;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOooOO00;->OooO0Oo:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0oo(Lcom/ninja/engine/oOooOO00;)Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOooOO00;->OooO00o:Ljava/io/File;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final OooO(I)Lcom/ninja/engine/oOooOO00;
    .locals 8
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    new-instance v7, Lcom/ninja/engine/oOooOO00;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/oOooOO00;->OooO00o:Ljava/io/File;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/oOooOO00;->OooO0O0:Lcom/ninja/engine/oOooOOO0;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/ninja/engine/oOooOO00;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/ninja/engine/oOooOO00;->OooO0Oo:Lcom/ninja/engine/oo0OO00;

    .line 12
    .line 13
    iget-object v5, p0, Lcom/ninja/engine/oOooOO00;->OooO0o0:Lcom/ninja/engine/oo0OO0oo;

    .line 14
    .line 15
    move-object v0, v7

    .line 16
    move v6, p1

    .line 17
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/oOooOO00;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;I)V

    .line 18
    .line 19
    .line 20
    return-object v7

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "depth must be positive, but was "

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/16 p1, 0x2e

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0
.end method

.method public final OooOO0(Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oOooOO00;
    .locals 8
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/io/File;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lcom/ninja/engine/oOooOO00;"
        }
    .end annotation

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oOooOO00;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/oOooOO00;->OooO00o:Ljava/io/File;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/ninja/engine/oOooOO00;->OooO0O0:Lcom/ninja/engine/oOooOOO0;

    .line 11
    .line 12
    iget-object v5, p0, Lcom/ninja/engine/oOooOO00;->OooO0Oo:Lcom/ninja/engine/oo0OO00;

    .line 13
    .line 14
    iget-object v6, p0, Lcom/ninja/engine/oOooOO00;->OooO0o0:Lcom/ninja/engine/oo0OO0oo;

    .line 15
    .line 16
    iget v7, p0, Lcom/ninja/engine/oOooOO00;->OooO0o:I

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    move-object v4, p1

    .line 20
    invoke-direct/range {v1 .. v7}, Lcom/ninja/engine/oOooOO00;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;I)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final OooOO0O(Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oOooOO00;
    .locals 8
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/io/File;",
            "-",
            "Ljava/io/IOException;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Lcom/ninja/engine/oOooOO00;"
        }
    .end annotation

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oOooOO00;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/oOooOO00;->OooO00o:Ljava/io/File;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/ninja/engine/oOooOO00;->OooO0O0:Lcom/ninja/engine/oOooOOO0;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/ninja/engine/oOooOO00;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    .line 13
    .line 14
    iget-object v5, p0, Lcom/ninja/engine/oOooOO00;->OooO0Oo:Lcom/ninja/engine/oo0OO00;

    .line 15
    .line 16
    iget v7, p0, Lcom/ninja/engine/oOooOO00;->OooO0o:I

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    move-object v6, p1

    .line 20
    invoke-direct/range {v1 .. v7}, Lcom/ninja/engine/oOooOO00;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;I)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final OooOO0o(Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oOooOO00;
    .locals 8
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/io/File;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Lcom/ninja/engine/oOooOO00;"
        }
    .end annotation

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oOooOO00;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/oOooOO00;->OooO00o:Ljava/io/File;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/ninja/engine/oOooOO00;->OooO0O0:Lcom/ninja/engine/oOooOOO0;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/ninja/engine/oOooOO00;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    .line 13
    .line 14
    iget-object v6, p0, Lcom/ninja/engine/oOooOO00;->OooO0o0:Lcom/ninja/engine/oo0OO0oo;

    .line 15
    .line 16
    iget v7, p0, Lcom/ninja/engine/oOooOO00;->OooO0o:I

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    move-object v5, p1

    .line 20
    invoke-direct/range {v1 .. v7}, Lcom/ninja/engine/oOooOO00;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;I)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOooOO00$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOooOO00$OooO0O0;-><init>(Lcom/ninja/engine/oOooOO00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
