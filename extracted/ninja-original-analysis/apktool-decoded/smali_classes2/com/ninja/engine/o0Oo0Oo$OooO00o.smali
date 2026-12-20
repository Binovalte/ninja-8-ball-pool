.class public Lcom/ninja/engine/o0Oo0Oo$OooO00o;
.super Ljava/io/OutputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0Oo0Oo;->o000OO()Ljava/io/OutputStream;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o0Oo0Oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0Oo0Oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0Oo0Oo$OooO00o;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public close()V
    .locals 0

    .line 1
    return-void
.end method

.method public flush()V
    .locals 0

    .line 1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo$OooO00o;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ".outputStream()"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public write(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo$OooO00o;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    int-to-byte p1, p1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    return-void
.end method

.method public write([BII)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo$OooO00o;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o0000OoO([BII)Lcom/ninja/engine/o0Oo0Oo;

    return-void
.end method
