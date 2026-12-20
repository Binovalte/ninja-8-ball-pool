.class public Lcom/ninja/engine/oOo00OO$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOo00OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOo0o00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo0o00<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/zm;

.field public final synthetic OooO0OO:Lcom/ninja/engine/oOo00OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OO;Lcom/ninja/engine/zm;Lcom/ninja/engine/oOo0o00;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/zm;",
            "Lcom/ninja/engine/oOo0o00<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOo00OO$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oOo00OO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oOo00OO$OooO0Oo;->OooO0O0:Lcom/ninja/engine/zm;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/oOo00OO$OooO0Oo;->OooO00o:Lcom/ninja/engine/oOo0o00;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oOo00OO;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oOo00OO$OooO0Oo;->OooO00o:Lcom/ninja/engine/oOo0o00;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/ninja/engine/oOo00OO$OooO0Oo;->OooO0O0:Lcom/ninja/engine/zm;

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oOo0o00;->OooOOoo(Lcom/ninja/engine/zm;)V

    .line 9
    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw v1
.end method
