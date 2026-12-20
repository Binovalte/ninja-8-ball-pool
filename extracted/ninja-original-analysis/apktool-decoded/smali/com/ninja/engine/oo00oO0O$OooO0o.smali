.class public final Lcom/ninja/engine/oo00oO0O$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo00oO0O$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo00oO0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oo00Ooo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/oo00Ooo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0OO:I

.field public final OooO0Oo:I

.field public final OooO0o0:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo00Ooo;II)V
    .locals 6
    .param p1    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v2, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v3, p2

    move v4, p3

    .line 1
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oo00oO0O$OooO0o;-><init>(Lcom/ninja/engine/oo00Ooo;Lcom/ninja/engine/oo00Ooo;IILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oo00Ooo;Lcom/ninja/engine/oo00Ooo;IILjava/lang/String;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO00o:Lcom/ninja/engine/oo00Ooo;

    iput-object p2, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO0O0:Lcom/ninja/engine/oo00Ooo;

    iput p3, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO0Oo:I

    iput p4, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO0OO:I

    iput-object p5, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO0o0:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oo00Ooo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO0O0:Lcom/ninja/engine/oo00Ooo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0OO()Lcom/ninja/engine/oo00Ooo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO00o:Lcom/ninja/engine/oo00Ooo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO0o0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo00oO0O$OooO0o;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method
