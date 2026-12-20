.class public Lcom/ninja/engine/JE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/G6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/JE$OooO0OO;,
        Lcom/ninja/engine/JE$OooO00o;,
        Lcom/ninja/engine/JE$OooO0O0;,
        Lcom/ninja/engine/JE$OooO0Oo;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/G6<",
        "Landroid/net/Uri;",
        "TData;>;"
    }
.end annotation


# static fields
.field public static final OooO0O0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/JE$OooO0OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/JE$OooO0OO<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    const-string v1, "content"

    .line 4
    .line 5
    const-string v2, "android.resource"

    .line 6
    .line 7
    const-string v3, "file"

    .line 8
    .line 9
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lcom/ninja/engine/JE;->OooO0O0:Ljava/util/Set;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/JE$OooO0OO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/JE$OooO0OO<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/JE;->OooO00o:Lcom/ninja/engine/JE$OooO0OO;

    .line 5
    .line 6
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
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JE;->OooO0Oo(Landroid/net/Uri;)Z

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
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/JE;->OooO0OO(Landroid/net/Uri;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0OO(Landroid/net/Uri;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;
    .locals 0
    .param p1    # Landroid/net/Uri;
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
            "Landroid/net/Uri;",
            "II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/G6$OooO00o<",
            "TData;>;"
        }
    .end annotation

    .line 1
    new-instance p2, Lcom/ninja/engine/G6$OooO00o;

    .line 2
    .line 3
    new-instance p3, Lcom/ninja/engine/ob;

    .line 4
    .line 5
    invoke-direct {p3, p1}, Lcom/ninja/engine/ob;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p4, p0, Lcom/ninja/engine/JE;->OooO00o:Lcom/ninja/engine/JE$OooO0OO;

    .line 9
    .line 10
    invoke-interface {p4, p1}, Lcom/ninja/engine/JE$OooO0OO;->OooO00o(Landroid/net/Uri;)Lcom/ninja/engine/oO0oOo0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p2, p3, p1}, Lcom/ninja/engine/G6$OooO00o;-><init>(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oO0oOo0;)V

    .line 15
    .line 16
    .line 17
    return-object p2
.end method

.method public OooO0Oo(Landroid/net/Uri;)Z
    .locals 1
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/JE;->OooO0O0:Ljava/util/Set;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
