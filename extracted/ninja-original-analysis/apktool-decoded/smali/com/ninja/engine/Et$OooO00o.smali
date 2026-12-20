.class public final Lcom/ninja/engine/Et$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/vg;


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Et;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/Et$OooO0O0;

.field public OooO0O0:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Et$OooO0O0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Et$OooO00o;->OooO00o:Lcom/ninja/engine/Et$OooO0O0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Et$OooO00o;->OooO00o:Lcom/ninja/engine/Et$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0ooO;->OooO0OO(Lcom/ninja/engine/vg;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Et$OooO00o;->OooO0O0:I

    .line 2
    .line 3
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/Et$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/ninja/engine/Et$OooO00o;

    .line 7
    .line 8
    iget v0, p0, Lcom/ninja/engine/Et$OooO00o;->OooO0O0:I

    .line 9
    .line 10
    iget p1, p1, Lcom/ninja/engine/Et$OooO00o;->OooO0O0:I

    .line 11
    .line 12
    if-ne v0, p1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Et$OooO00o;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Et$OooO00o;->OooO0O0:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Et;->OooO0oO(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
