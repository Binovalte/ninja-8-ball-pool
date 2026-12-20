.class public final Lcom/ninja/engine/oO0oOoO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/G6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO0oOoO0$OooO00o;,
        Lcom/ninja/engine/oO0oOoO0$OooO0O0;,
        Lcom/ninja/engine/oO0oOoO0$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        "Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/G6<",
        "TModel;TData;>;"
    }
.end annotation


# static fields
.field public static final OooO0O0:Ljava/lang/String; = "data:image"

.field public static final OooO0OO:Ljava/lang/String; = ";base64"


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oO0oOoO0$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0oOoO0$OooO00o<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0oOoO0$OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0oOoO0$OooO00o<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oO0oOoO0;->OooO00o:Lcom/ninja/engine/oO0oOoO0$OooO00o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "data:image"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public OooO0O0(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;II",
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
    new-instance p4, Lcom/ninja/engine/oO0oOoO0$OooO0O0;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lcom/ninja/engine/oO0oOoO0;->OooO00o:Lcom/ninja/engine/oO0oOoO0$OooO00o;

    .line 15
    .line 16
    invoke-direct {p4, p1, v0}, Lcom/ninja/engine/oO0oOoO0$OooO0O0;-><init>(Ljava/lang/String;Lcom/ninja/engine/oO0oOoO0$OooO00o;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p2, p3, p4}, Lcom/ninja/engine/G6$OooO00o;-><init>(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oO0oOo0;)V

    .line 20
    .line 21
    .line 22
    return-object p2
.end method
