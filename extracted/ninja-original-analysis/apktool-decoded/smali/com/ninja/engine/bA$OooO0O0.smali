.class public Lcom/ninja/engine/bA$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map$Entry;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/bA;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Map$Entry<",
        "Ljava/lang/String;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Ljava/lang/String;

.field public final synthetic OooOo0:Lcom/ninja/engine/bA;

.field public final OooOo00:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bA;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/bA$OooO0O0;->OooOo0:Lcom/ninja/engine/bA;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/ninja/engine/bA$OooO0O0;->OooOOoo:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/bA$OooO0O0;->OooOo00:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/bA;Ljava/lang/String;Ljava/lang/Object;Lcom/ninja/engine/bA$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/bA$OooO0O0;-><init>(Lcom/ninja/engine/bA;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bA$OooO0O0;->OooOOoo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getKey()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/bA$OooO0O0;->OooO00o()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bA$OooO0O0;->OooOo00:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "TOML entry values cannot be changed."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
