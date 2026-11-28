package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: StopSummary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/agent/StopPhrases;", "", "<init>", "()V", "forLanguage", "Lcom/wangzan101/mika/core/agent/StopPhrase;", "tag", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopPhrases {
    public static final StopPhrases INSTANCE = new StopPhrases();

    private StopPhrases() {
    }

    public final StopPhrase forLanguage(String tag) {
        String lowerCase;
        String string;
        if (tag == null || (string = StringsKt.trim((CharSequence) tag).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (StringsKt.startsWith$default(lowerCase, "zh-hant", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "zh-tw", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "zh-hk", false, 2, (Object) null)) {
            return new StopPhrase(true, "已經停下，還沒開始操作。", "已經停下。停止前：", "去過：", "看過：", "做過：", "已確認進度：", "對外發出了", "步沒成功", "停下時正在寫：", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$0((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$1((String) obj);
                }
            }, "例:\n已經停下。停止前:\n- 打開了設定，看完了「網路和網際網路」「藍牙」兩頁:網路頁有 WLAN、行動網路、熱點，藍牙頁有配對新設備、已連線的設備。\n- 「顯示」「聲音」兩頁還沒看。");
        }
        if (StringsKt.startsWith$default(lowerCase, "zh", false, 2, (Object) null) || lowerCase.length() == 0 || Intrinsics.areEqual(lowerCase, "system")) {
            return new StopPhrase(true, "已经停下,还没开始操作。", "已经停下,停止前做了这些:", "去过:", "看过:", "做过:", "已确认进度:", "对外发出了", "步没成功", "停下时正在写:", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$2((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$3((String) obj);
                }
            }, "例:\n已经停下。停止前:\n- 打开了设置,看完了「网络和互联网」「蓝牙」两页:网络页有 WLAN、移动网络、热点,蓝牙页有配对新设备、已连接的设备。\n- 「显示」「声音」两页还没看。");
        }
        if (StringsKt.startsWith$default(lowerCase, "ja", false, 2, (Object) null)) {
            return new StopPhrase(false, "停止しました。操作はまだ開始されていません。", "停止しました。停止前:", "アクセス先: ", "確認内容: ", "実行操作: ", "確認済み進捗: ", "外部送信回数: ", "件のステップが失敗", "停止時の入力内容: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$4((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$5((String) obj);
                }
            }, "例:\n停止しました。停止前:\n- 設定を開き、「ネットワークとインターネット」「Bluetooth」を確認しました。\n- 「ディスプレイ」「音」はまだ確認していません。");
        }
        if (StringsKt.startsWith$default(lowerCase, "ko", false, 2, (Object) null)) {
            return new StopPhrase(false, "중지됨. 아직 작업을 시작하지 않았습니다.", "중지됨. 중지 전:", "방문함: ", "확인함: ", "수행 작업: ", "확인된 진행 상황: ", "외부 전송: ", "개 단계 실패", "중지 시 작성 중: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$6((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$7((String) obj);
                }
            }, "예:\n중지됨. 중지 전:\n- 설정을 열고 '네트워크 및 인터넷', '블루투스'를 확인했습니다.\n- '디스플레이'와 '소리'는 아직 확인하지 않았습니다.");
        }
        if (StringsKt.startsWith$default(lowerCase, "es", false, 2, (Object) null)) {
            return new StopPhrase(false, "Detenida antes de iniciar acciones.", "Detenida. Antes de detener:", "Visitado: ", "Observado: ", "Acciones: ", "Progreso confirmado: ", "Enviado externamente: ", "paso(s) fallidos", "Escribiendo al detener: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$8((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$9((String) obj);
                }
            }, "Ejemplo:\nDetenida. Antes de detener:\n- Se abrió Ajustes y se revisó Redes e Internet y Bluetooth.\n- Pantalla y Sonido aún no se han revisado.");
        }
        if (StringsKt.startsWith$default(lowerCase, "pt", false, 2, (Object) null)) {
            return new StopPhrase(false, "Parado antes de iniciar ações.", "Parado. Antes de parar:", "Visitado: ", "Observado: ", "Ações: ", "Progresso confirmado: ", "Enviado externamente: ", "etapa(s) com falha", "Digitando ao parar: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$10((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$11((String) obj);
                }
            }, "Exemplo:\nParado. Antes de parar:\n- Abriu Configurações e verificou Rede e internet e Bluetooth.\n- Tela e Som ainda não foram verificados.");
        }
        if (StringsKt.startsWith$default(lowerCase, "ru", false, 2, (Object) null)) {
            return new StopPhrase(false, "Остановлено до начала действий.", "Остановлено. До остановки:", "Посещено: ", "Просмотрено: ", "Действия: ", "Подтвержденный прогресс: ", "Отправлено наружу: ", "шагов не удалось", "В процессе ввода при остановке: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$12((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$13((String) obj);
                }
            }, "Пример:\nОстановлено. До остановки:\n- Открыты настройки, проверены разделы «Сеть и интернет» и «Bluetooth».\n- Разделы «Экран» и «Звук» еще не проверялись.");
        }
        if (StringsKt.startsWith$default(lowerCase, ArchiveStreamFactory.AR, false, 2, (Object) null)) {
            return new StopPhrase(false, "تم الإيقاف قبل بدء أي إجراء.", "تم الإيقاف. قبل التوقف:", "تمت زيارة: ", "تمت مشاهدة: ", "الإجراءات: ", "التقدم المؤكد: ", "تم الإرسال خارجياً: ", "خطوة لم تنجح", "كانت قيد الكتابة عند التوقف: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$14((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$15((String) obj);
                }
            }, "مثال:\nتم الإيقاف. قبل التوقف:\n- تم فتح الإعدادات والتحقق من الشبكة والإنترنت والبلوتوث.\n- لم يتم التحقق من الشاشة والصوت بعد.");
        }
        if (StringsKt.startsWith$default(lowerCase, "fa", false, 2, (Object) null)) {
            return new StopPhrase(false, "قبل از شروع هر اقدامی متوقف شد.", "متوقف شد. قبل از توقف:", "بازدید شد: ", "مشاهده شد: ", "اقدامات: ", "پیشرفت تأییدشده: ", "ارسال به بیرون: ", "مرحله ناموفق بود", "در حال نوشتن هنگام توقف: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$16((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$17((String) obj);
                }
            }, "مثال:\nمتوقف شد. قبل از توقف:\n- تنظیمات باز شد و «شبکه و اینترنت» و «بلوتوث» بررسی شد.\n- «نمایشگر» و «صدا» هنوز بررسی نشده\u200cاند.");
        }
        if (StringsKt.startsWith$default(lowerCase, "tr", false, 2, (Object) null)) {
            return new StopPhrase(false, "İşlemlere başlamadan önce durduruldu.", "Durduruldu. Durdurulmadan önce:", "Ziyaret edildi: ", "Gözlemlendi: ", "İşlemler: ", "Onaylanan ilerleme: ", "Dışarıya gönderildi: ", "adım başarısız oldu", "Durdurulduğunda yazılıyordu: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$18((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$19((String) obj);
                }
            }, "Örnek:\nDurduruldu. Durdurulmadan önce:\n- Ayarlar açıldı, Ağ ve internet ile Bluetooth kontrol edildi.\n- Ekran ve Ses henüz kontrol edilmedi.");
        }
        if (StringsKt.startsWith$default(lowerCase, "id", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "in", false, 2, (Object) null)) {
            return new StopPhrase(false, "Dihentikan sebelum memulai tindakan apa pun.", "Dihentikan. Sebelum berhenti:", "Dikunjungi: ", "Dilihat: ", "Tindakan: ", "Kemajuan terkonfirmasi: ", "Terkirim ke luar: ", "langkah gagal", "Sedang diketik saat berhenti: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$20((String) obj);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopPhrases.forLanguage$lambda$21((String) obj);
                }
            }, "Contoh:\nDihentikan. Sebelum berhenti:\n- Membuka Setelan dan memeriksa Jaringan & internet serta Bluetooth.\n- Tampilan dan Suara belum diperiksa.");
        }
        return new StopPhrase(false, "Stopped before starting any actions.", "Stopped. Actions before stop:", "Visited: ", "Observed: ", "Actions: ", "Confirmed progress: ", "Sent externally: ", "step(s) failed", "Drafting when stopped: ", new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StopPhrases.forLanguage$lambda$22((String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.agent.StopPhrases$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StopPhrases.forLanguage$lambda$23((String) obj);
            }
        }, "Example:\nStopped. Before stopping:\n- Opened Settings and checked Network & internet and Bluetooth.\n- Display and Sound have not been checked yet.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "「" + it + "」已確認達到驗收條件，但任務沒有正常收尾。";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "「" + it + "」還沒做完的部分沒有接著做。";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "「" + it + "」已确认达到验收条件,但任务没有正常收尾。";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "「" + it + "」还没做完的部分没有接着做。";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "「" + it + "」は完了条件を満たしましたが、正常終了前に停止されました。";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "「" + it + "」の残りの操作は継続されませんでした。";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” 기준을 충족했으나 정상 종료 전 중지되었습니다.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” 미완료 부분은 계속 진행되지 않았습니다.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” cumplió los criterios de aceptación, pero se detuvo antes de finalizar.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "Las partes pendientes de “" + it + "” no se continuaron.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” atingiu os critérios de aceitação, mas foi interrompido antes do término normal.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "As partes pendentes de “" + it + "” não foram continuadas.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$12(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "«" + it + "» соответствует критериям приемки, но было остановлено до штатного завершения.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$13(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "Незавершенные части «" + it + "» не продолжались.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$14(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "استوفت \"" + it + "\" معايير القبول ولكن تم الإيقاف قبل الإنهاء الطبيعي.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$15(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "الأجزاء غير المكتملة من \"" + it + "\" لم تتم متابعتها.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$16(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "«" + it + "» معیارهای پذیرش را برآورده کرد اما پیش از پایان عادی متوقف شد.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$17(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "بخش\u200cهای ناتمام «" + it + "» ادامه نیافت.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$18(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” kabul kriterlerini karşıladı ancak normal bitişten önce durduruldu.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$19(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” için tamamlanmayan kısımlar devam ettirilmedi.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$20(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” telah memenuhi kriteria penerimaan, tetapi dihentikan sebelum selesai normal.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$21(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "Bagian dari “" + it + "” yang belum selesai tidak dilanjutkan.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$22(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” reached acceptance criteria, but was stopped before normal finish.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forLanguage$lambda$23(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "“" + it + "” incomplete parts were not continued.";
    }
}
