.class public final Lcom/ninja/engine/oO0oOoO0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/H6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0oOoO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/H6<",
        "TModel;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oO0oOoO0$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0oOoO0$OooO00o<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/oO0oOoO0$OooO0OO$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO0oOoO0$OooO0OO$OooO00o;-><init>(Lcom/ninja/engine/oO0oOoO0$OooO0OO;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oO0oOoO0$OooO0OO;->OooO00o:Lcom/ninja/engine/oO0oOoO0$OooO00o;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO0Oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/B7;)Lcom/ninja/engine/G6;
    .locals 1
    .param p1    # Lcom/ninja/engine/B7;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/B7;",
            ")",
            "Lcom/ninja/engine/G6<",
            "TModel;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/oO0oOoO0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oO0oOoO0$OooO0OO;->OooO00o:Lcom/ninja/engine/oO0oOoO0$OooO00o;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lcom/ninja/engine/oO0oOoO0;-><init>(Lcom/ninja/engine/oO0oOoO0$OooO00o;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
