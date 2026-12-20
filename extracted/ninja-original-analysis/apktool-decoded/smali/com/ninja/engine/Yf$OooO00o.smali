.class public final Lcom/ninja/engine/Yf$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Yf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;
    .annotation build Lcom/ninja/engine/ka;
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
    sget-object v0, Lcom/ninja/engine/o000Oooo$OooOO0$OooO0O0;->OooO00o:Lcom/ninja/engine/o000Oooo$OooOO0$OooO0O0;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/Yf$OooO00o;->OooO00o:Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final OooO00o()Lcom/ninja/engine/Yf;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Yf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Yf;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/Yf$OooO00o;->OooO00o:Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Yf;->OooO0O0(Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final OooO0O0(Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;)Lcom/ninja/engine/Yf$OooO00o;
    .locals 1
    .param p1    # Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "mediaType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/Yf$OooO00o;->OooO00o:Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;

    .line 7
    .line 8
    return-object p0
.end method
