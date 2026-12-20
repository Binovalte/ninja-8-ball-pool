.class public Lcom/ninja/engine/oOooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/G6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOooO0Oo$OooO0Oo;,
        Lcom/ninja/engine/oOooO0Oo$OooO0OO;,
        Lcom/ninja/engine/oOooO0Oo$OooO0O0;,
        Lcom/ninja/engine/oOooO0Oo$OooO0o0;,
        Lcom/ninja/engine/oOooO0Oo$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/G6<",
        "Ljava/io/File;",
        "TData;>;"
    }
.end annotation


# static fields
.field public static final OooO0O0:Ljava/lang/String; = "FileLoader"


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOooO0Oo$OooO0Oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOooO0Oo$OooO0Oo<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOooO0Oo$OooO0Oo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOooO0Oo$OooO0Oo<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOooO0Oo;->OooO00o:Lcom/ninja/engine/oOooO0Oo$OooO0Oo;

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
    check-cast p1, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOooO0Oo;->OooO0Oo(Ljava/io/File;)Z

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
    check-cast p1, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/oOooO0Oo;->OooO0OO(Ljava/io/File;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0OO(Ljava/io/File;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;
    .locals 1
    .param p1    # Ljava/io/File;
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
            "Ljava/io/File;",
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
    new-instance p4, Lcom/ninja/engine/oOooO0Oo$OooO0OO;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oOooO0Oo;->OooO00o:Lcom/ninja/engine/oOooO0Oo$OooO0Oo;

    .line 11
    .line 12
    invoke-direct {p4, p1, v0}, Lcom/ninja/engine/oOooO0Oo$OooO0OO;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooO0Oo$OooO0Oo;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p2, p3, p4}, Lcom/ninja/engine/G6$OooO00o;-><init>(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oO0oOo0;)V

    .line 16
    .line 17
    .line 18
    return-object p2
.end method

.method public OooO0Oo(Ljava/io/File;)Z
    .locals 0
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
