.class public Lcom/ninja/engine/kE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/G6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/kE$OooO0O0;,
        Lcom/ninja/engine/kE$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/G6<",
        "TModel;TModel;>;"
    }
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/kE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/kE<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/kE;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/kE;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/kE;->OooO00o:Lcom/ninja/engine/kE;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0OO()Lcom/ninja/engine/kE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/kE<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/kE;->OooO00o:Lcom/ninja/engine/kE;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;)Z
    .locals 0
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
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public OooO0O0(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;
    .locals 0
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
            "TModel;>;"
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
    new-instance p4, Lcom/ninja/engine/kE$OooO0O0;

    .line 9
    .line 10
    invoke-direct {p4, p1}, Lcom/ninja/engine/kE$OooO0O0;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p2, p3, p4}, Lcom/ninja/engine/G6$OooO00o;-><init>(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oO0oOo0;)V

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
