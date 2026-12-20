.class public Lcom/ninja/engine/Bv$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOOOO$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Bv;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/fl;

.field public final OooO0O0:Lcom/ninja/engine/oOoOOo0O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/fl;Lcom/ninja/engine/oOoOOo0O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Bv$OooO00o;->OooO00o:Lcom/ninja/engine/fl;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Bv$OooO00o;->OooO0O0:Lcom/ninja/engine/oOoOOo0O;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bv$OooO00o;->OooO00o:Lcom/ninja/engine/fl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/fl;->OooO0O0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/o0OOOo0;Landroid/graphics/Bitmap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bv$OooO00o;->OooO0O0:Lcom/ninja/engine/oOoOOo0O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOoOOo0O;->OooO0O0()Ljava/io/IOException;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-interface {p1, p2}, Lcom/ninja/engine/o0OOOo0;->OooO0Oo(Landroid/graphics/Bitmap;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    throw v0

    .line 15
    :cond_1
    return-void
.end method
