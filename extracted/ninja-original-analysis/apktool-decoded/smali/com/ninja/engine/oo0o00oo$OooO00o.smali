.class public Lcom/ninja/engine/oo0o00oo$OooO00o;
.super Lcom/ninja/engine/ooOOoOO0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo0o00oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/ooOOoOO0<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooOo:J

.field public final OooOo0O:Landroid/os/Handler;

.field public final OooOo0o:I

.field public OooOoO0:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Landroid/os/Handler;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/ooOOoOO0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOo0O:Landroid/os/Handler;

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOo0o:I

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOo:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOoO0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO(Landroid/graphics/Bitmap;Lcom/ninja/engine/hB;)V
    .locals 2
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/hB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Lcom/ninja/engine/hB<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOoO0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOo0O:Landroid/os/Handler;

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    invoke-virtual {p1, p2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOo0O:Landroid/os/Handler;

    .line 11
    .line 12
    iget-wide v0, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOo:J

    .line 13
    .line 14
    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public bridge synthetic OooOO0O(Ljava/lang/Object;Lcom/ninja/engine/hB;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/hB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooO0OO(Landroid/graphics/Bitmap;Lcom/ninja/engine/hB;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo00(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/ninja/engine/oo0o00oo$OooO00o;->OooOoO0:Landroid/graphics/Bitmap;

    .line 3
    .line 4
    return-void
.end method
