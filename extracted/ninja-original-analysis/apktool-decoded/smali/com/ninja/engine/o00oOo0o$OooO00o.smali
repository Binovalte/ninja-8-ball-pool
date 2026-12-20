.class public final Lcom/ninja/engine/o00oOo0o$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00oOo0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00o<",
        "Lcom/ninja/engine/o0OOoO0o;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo00:Lcom/ninja/engine/o00oOo0o$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o00oOo0o$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o00oOo0o$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/o00oOo0o$OooO00o;->OooOo00:Lcom/ninja/engine/o00oOo0o$OooO00o;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final OooO0OO()Lcom/ninja/engine/o0OOoO0o;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lcom/ninja/engine/o0OOoO0o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0OOoO0o;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Error creating BlackBoxLoader: "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    new-instance v0, Lcom/ninja/engine/o0OOoO0o;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/ninja/engine/o0OOoO0o;-><init>()V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-object v0
.end method

.method public bridge synthetic OooOO0O()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00oOo0o$OooO00o;->OooO0OO()Lcom/ninja/engine/o0OOoO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
