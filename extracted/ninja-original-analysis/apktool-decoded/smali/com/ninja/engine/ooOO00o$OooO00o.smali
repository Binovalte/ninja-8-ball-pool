.class public Lcom/ninja/engine/ooOO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/H6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ooOO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/H6<",
        "Lcom/ninja/engine/oo0o0oo0;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/F6;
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
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/F6;

    .line 5
    .line 6
    const-wide/16 v1, 0x1f4

    .line 7
    .line 8
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/F6;-><init>(J)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/ooOO00o$OooO00o;->OooO00o:Lcom/ninja/engine/F6;

    .line 12
    .line 13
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
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/B7;",
            ")",
            "Lcom/ninja/engine/G6<",
            "Lcom/ninja/engine/oo0o0oo0;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/ooOO00o;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ooOO00o$OooO00o;->OooO00o:Lcom/ninja/engine/F6;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lcom/ninja/engine/ooOO00o;-><init>(Lcom/ninja/engine/F6;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
