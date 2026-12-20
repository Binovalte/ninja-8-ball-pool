.class public final enum Landroidx/lifecycle/OooO0oo$OooO00o;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooO0oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;,
        Landroidx/lifecycle/OooO0oo$OooO00o$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/lifecycle/OooO0oo$OooO00o;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/lifecycle/OooO0oo$OooO00o;

.field public static final Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final enum ON_ANY:Landroidx/lifecycle/OooO0oo$OooO00o;

.field public static final enum ON_CREATE:Landroidx/lifecycle/OooO0oo$OooO00o;

.field public static final enum ON_DESTROY:Landroidx/lifecycle/OooO0oo$OooO00o;

.field public static final enum ON_PAUSE:Landroidx/lifecycle/OooO0oo$OooO00o;

.field public static final enum ON_RESUME:Landroidx/lifecycle/OooO0oo$OooO00o;

.field public static final enum ON_START:Landroidx/lifecycle/OooO0oo$OooO00o;

.field public static final enum ON_STOP:Landroidx/lifecycle/OooO0oo$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO00o;

    const-string v1, "ON_CREATE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO00o;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_CREATE:Landroidx/lifecycle/OooO0oo$OooO00o;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO00o;

    const-string v1, "ON_START"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO00o;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_START:Landroidx/lifecycle/OooO0oo$OooO00o;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO00o;

    const-string v1, "ON_RESUME"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO00o;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_RESUME:Landroidx/lifecycle/OooO0oo$OooO00o;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO00o;

    const-string v1, "ON_PAUSE"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO00o;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_PAUSE:Landroidx/lifecycle/OooO0oo$OooO00o;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO00o;

    const-string v1, "ON_STOP"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO00o;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_STOP:Landroidx/lifecycle/OooO0oo$OooO00o;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO00o;

    const-string v1, "ON_DESTROY"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO00o;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_DESTROY:Landroidx/lifecycle/OooO0oo$OooO00o;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO00o;

    const-string v1, "ON_ANY"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO00o;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_ANY:Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-static {}, Landroidx/lifecycle/OooO0oo$OooO00o;->OooO0OO()[Landroidx/lifecycle/OooO0oo$OooO00o;

    move-result-object v0

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->$VALUES:[Landroidx/lifecycle/OooO0oo$OooO00o;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static final synthetic OooO0OO()[Landroidx/lifecycle/OooO0oo$OooO00o;
    .locals 3

    .line 1
    const/4 v0, 0x7

    new-array v0, v0, [Landroidx/lifecycle/OooO0oo$OooO00o;

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_CREATE:Landroidx/lifecycle/OooO0oo$OooO00o;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_START:Landroidx/lifecycle/OooO0oo$OooO00o;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_RESUME:Landroidx/lifecycle/OooO0oo$OooO00o;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_PAUSE:Landroidx/lifecycle/OooO0oo$OooO00o;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_STOP:Landroidx/lifecycle/OooO0oo$OooO00o;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_DESTROY:Landroidx/lifecycle/OooO0oo$OooO00o;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_ANY:Landroidx/lifecycle/OooO0oo$OooO00o;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static final OooO0Oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;
    .locals 1
    .param p0    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;->OooO00o(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;

    move-result-object p0

    return-object p0
.end method

.method public static final OooO0o0(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;
    .locals 1
    .param p0    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;->OooO0O0(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;

    move-result-object p0

    return-object p0
.end method

.method public static final OooO0oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;
    .locals 1
    .param p0    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;->OooO0OO(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;

    move-result-object p0

    return-object p0
.end method

.method public static final OooOO0(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;
    .locals 1
    .param p0    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;->OooO0Oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/lifecycle/OooO0oo$OooO00o;
    .locals 1

    const-class v0, Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Landroidx/lifecycle/OooO0oo$OooO00o;

    return-object p0
.end method

.method public static values()[Landroidx/lifecycle/OooO0oo$OooO00o;
    .locals 1

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->$VALUES:[Landroidx/lifecycle/OooO0oo$OooO00o;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroidx/lifecycle/OooO0oo$OooO00o;

    return-object v0
.end method


# virtual methods
.method public final OooO0o()Landroidx/lifecycle/OooO0oo$OooO0O0;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o$OooO0O0;->OooO00o:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " has no target state"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-object v0

    :pswitch_1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-object v0

    :pswitch_2
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-object v0

    :pswitch_3
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
