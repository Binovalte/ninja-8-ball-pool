.class public Lcom/ninja/engine/ooOO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/G6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ooOO00o$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/G6<",
        "Lcom/ninja/engine/oo0o0oo0;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO0O0:Lcom/ninja/engine/uc;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/uc<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/F6;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/F6<",
            "Lcom/ninja/engine/oo0o0oo0;",
            "Lcom/ninja/engine/oo0o0oo0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x9c4

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lcom/ninja/engine/uc;->OooO0oO(Ljava/lang/String;Ljava/lang/Object;)Lcom/ninja/engine/uc;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/ninja/engine/ooOO00o;->OooO0O0:Lcom/ninja/engine/uc;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/ninja/engine/ooOO00o;-><init>(Lcom/ninja/engine/F6;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/F6;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/F6;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/F6<",
            "Lcom/ninja/engine/oo0o0oo0;",
            "Lcom/ninja/engine/oo0o0oo0;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooOO00o;->OooO00o:Lcom/ninja/engine/F6;

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o(Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/oo0o0oo0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooOO00o;->OooO0Oo(Lcom/ninja/engine/oo0o0oo0;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/oo0o0oo0;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/ooOO00o;->OooO0OO(Lcom/ninja/engine/oo0o0oo0;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0OO(Lcom/ninja/engine/oo0o0oo0;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0o0oo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0o0oo0;",
            "II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/G6$OooO00o<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/ooOO00o;->OooO00o:Lcom/ninja/engine/F6;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    invoke-virtual {p2, p1, p3, p3}, Lcom/ninja/engine/F6;->OooO0O0(Ljava/lang/Object;II)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Lcom/ninja/engine/oo0o0oo0;

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    iget-object p2, p0, Lcom/ninja/engine/ooOO00o;->OooO00o:Lcom/ninja/engine/F6;

    .line 15
    .line 16
    invoke-virtual {p2, p1, p3, p3, p1}, Lcom/ninja/engine/F6;->OooO0OO(Ljava/lang/Object;IILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p1, p2

    .line 21
    :cond_1
    :goto_0
    sget-object p2, Lcom/ninja/engine/ooOO00o;->OooO0O0:Lcom/ninja/engine/uc;

    .line 22
    .line 23
    invoke-virtual {p4, p2}, Lcom/ninja/engine/Bc;->OooO0OO(Lcom/ninja/engine/uc;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    new-instance p3, Lcom/ninja/engine/G6$OooO00o;

    .line 34
    .line 35
    new-instance p4, Lcom/ninja/engine/ooOO0;

    .line 36
    .line 37
    invoke-direct {p4, p1, p2}, Lcom/ninja/engine/ooOO0;-><init>(Lcom/ninja/engine/oo0o0oo0;I)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p3, p1, p4}, Lcom/ninja/engine/G6$OooO00o;-><init>(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oO0oOo0;)V

    .line 41
    .line 42
    .line 43
    return-object p3
.end method

.method public OooO0Oo(Lcom/ninja/engine/oo0o0oo0;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0o0oo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
