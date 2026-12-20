.class public Lcom/ninja/engine/Au$OooO00o;
.super Lcom/ninja/engine/Au;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Au;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public OooO0oO:Ljava/lang/String;

.field public OooO0oo:J


# direct methods
.method public constructor <init>(Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Au;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Au$OooO00o;->OooO0oO:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/ninja/engine/Au$OooO00o;->OooO0oo:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0oo(Lcom/ninja/engine/kC;F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Au$OooO00o;->OooO0oO:Ljava/lang/String;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lcom/ninja/engine/kC;->OooO0o0(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Au;->OooO00o(F)F

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-interface {p1, v0, p2}, Lcom/ninja/engine/kC;->OooO0O0(IF)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method
