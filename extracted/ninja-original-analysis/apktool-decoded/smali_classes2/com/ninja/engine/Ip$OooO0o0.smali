.class public final Lcom/ninja/engine/Ip$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Ip;->OooooOo(JLcom/ninja/engine/oo0OO00;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectBuilderImpl\n*L\n1#1,18:1\n648#2,3:19\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/Ip;

.field public final synthetic OooOo00:Lcom/ninja/engine/oo0OO00;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Ip;Lcom/ninja/engine/oo0OO00;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Ip$OooO0o0;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Ip$OooO0o0;->OooOo00:Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ip$OooO0o0;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Ip;->OooOooo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/Ip$OooO0o0;->OooOo00:Lcom/ninja/engine/oo0OO00;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/Ip$OooO0o0;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/ninja/engine/Ip;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lcom/ninja/engine/o0o00oOO;->OooO0Oo(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
