.class public abstract Lcom/ninja/engine/oOoooOO0$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoooOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO0o"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/Mk;

.field public OooO0O0:I

.field public OooO0OO:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Mk;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 7
    .line 8
    iput p3, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0OO:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract OooO00o(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
