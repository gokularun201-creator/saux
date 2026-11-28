package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.net.ProxyFailure;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StopRules.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¨\u0006\u0007"}, d2 = {"userReason", "", "e", "Lcom/wangzan101/mika/core/model/ModelError;", "chainErrorTag", "quoted", "detail", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StopRulesKt {

    /* JADX INFO: compiled from: StopRules.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProxyFailure.values().length];
            try {
                iArr[ProxyFailure.Unreachable.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProxyFailure.AuthFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String userReason(ModelError e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ModelError.Auth) {
            return "模型服务拒绝了请求:API Key 无效或没有权限。请在设置里检查 API Key 是否填写正确、是否有权使用该模型。";
        }
        if (e instanceof ModelError.IllegalHeader) {
            return "API Key 含有无法使用的字符。请在设置 › 模型里只粘贴密钥本身，不要带说明文字、换行或表情。";
        }
        if (e instanceof ModelError.QuotaExceeded) {
            return "模型账户额度已用完,请检查服务商账户的余额或套餐。";
        }
        if (e instanceof ModelError.TaskBudgetExceeded) {
            return "已达到本任务 " + ((ModelError.TaskBudgetExceeded) e).getLimit() + " Token 的预算上限,任务没有完成。";
        }
        if (e instanceof ModelError.DailyBudgetExceeded) {
            ModelError.DailyBudgetExceeded dailyBudgetExceeded = (ModelError.DailyBudgetExceeded) e;
            return "服务商「" + dailyBudgetExceeded.getProviderName() + "」已达到今天 " + dailyBudgetExceeded.getLimit() + " Token 的预算上限,任务没有完成。本地日期变更后会自动恢复。";
        }
        if (e instanceof ModelError.ProactiveBudgetExceeded) {
            return "主动能力已达到今天的预算上限。本地日期变更后会自动恢复。";
        }
        String str = "";
        if (e instanceof ModelError.ModelNotFound) {
            ModelError.ModelNotFound modelNotFound = (ModelError.ModelNotFound) e;
            String str2 = modelNotFound.getModel().length() == 0 ? "请到设置 › 模型检查模型名和 Base URL 是否正确。" : "去设置 › 模型,检查模型名(要填完整的模型 ID,比如 Gemini 的模型名类似 gemini-flash-latest)或改用对应的预设。";
            if (modelNotFound.getDetail().length() > 0) {
                if (modelNotFound.getModel().length() != 0) {
                    str = "调用模型「" + modelNotFound.getModel() + "」时";
                }
                return str + "服务端回复：" + quoted(modelNotFound.getDetail()) + "。可能是模型名不对，或者服务那边暂时不可用。" + str2;
            }
            if (modelNotFound.getModel().length() == 0) {
                return "找不到该模型,".concat(str2);
            }
            return "模型「" + modelNotFound.getModel() + "」在这个服务商那里不存在。" + str2;
        }
        if (e instanceof ModelError.ModelNotAvailable) {
            String model = ((ModelError.ModelNotAvailable) e).getModel();
            return "模型「" + ((Object) (model.length() != 0 ? model : "当前模型")) + "」这个账号没开通或没权限用。去设置 › 模型换一个模型，或到服务商后台开通。";
        }
        if (e instanceof ModelError.ToolsUnsupported) {
            String model2 = ((ModelError.ToolsUnsupported) e).getModel();
            return "模型「" + ((Object) (model2.length() != 0 ? model2 : "当前模型")) + "」不支持调用工具,Mika 干活要靠工具。去设置 › 模型换一个会调用工具的模型。";
        }
        if (e instanceof ModelError.ContextTooLong) {
            return "对话内容超出了模型的上下文长度,请换用上下文更长的模型,或把任务拆小一些。";
        }
        if (e instanceof ModelError.ContentRefused) {
            return "模型拒绝处理该内容,请调整任务描述或换一个模型。";
        }
        if (e instanceof ModelError.ReasoningEffortRejected) {
            return "模型不接受所选的思考强度。服务端回复：" + quoted(((ModelError.ReasoningEffortRejected) e).getDetail()) + "。请到设置 › 模型,把思考强度改为默认或服务端支持的档位。";
        }
        if (e instanceof ModelError.ServiceTierRejected) {
            ModelError.ServiceTierRejected serviceTierRejected = (ModelError.ServiceTierRejected) e;
            return "OpenAI 不接受所选的响应速度。" + (StringsKt.isBlank(serviceTierRejected.getDetail()) ? "" : "服务端回复：" + quoted(serviceTierRejected.getDetail()) + "。") + "请到设置 › 模型 › 服务商，打开该模型，将响应速度改为默认或其他可用档位。";
        }
        if (e instanceof ModelError.RateLimited) {
            return "模型服务限流,重试后仍然请求太频繁。请稍后再试,或检查账户的调用频率限制。";
        }
        if (e instanceof ModelError.Network) {
            return "连接模型服务失败,重试后仍然不通。请检查网络和 Base URL。";
        }
        if (e instanceof ModelError.Proxy) {
            int i = WhenMappings.$EnumSwitchMapping$0[((ModelError.Proxy) e).getFailure().ordinal()];
            if (i == 1) {
                return "连不上网络代理,或代理没有转发这个请求,重试后仍然不通。请检查代理是否开着、设置 › 网络代理 里的地址和端口是否正确;不需要代理时把它清空。";
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return "网络代理拒绝了账号或密码(HTTP 407)。请在设置 › 网络代理 里检查代理地址中的用户名和密码。";
        }
        if (e instanceof ModelError.Server) {
            return "模型服务出错(HTTP " + ((ModelError.Server) e).getStatus() + "),请稍后再试。";
        }
        if (e instanceof ModelError.StreamCut) {
            return "模型的回复还没传完,连接就在上游被断开了,重试后仍然如此。常见原因是网络不稳,或中转服务、网关的空闲超时太短(模型长时间思考时容易碰上)。请稍后再试。";
        }
        if (e instanceof ModelError.BadResponse) {
            return e.getMessage() + "。请检查 Base URL 和接口类型是否匹配。";
        }
        if (e instanceof ModelError.ChatGptLimitReached) {
            return "ChatGPT 额度用完了,稍后再试。用量可以在 ChatGPT 设置 › 用量(chatgpt.com/settings/usage)查看;Plus 每 5 小时的额度和其他用 ChatGPT 登录的 App 共用。也可以先换一个模型。";
        }
        if (e instanceof ModelError.ChatGptNotEligible) {
            ModelError.ChatGptNotEligible chatGptNotEligible = (ModelError.ChatGptNotEligible) e;
            return "这个账号不能在其他 App 里用 ChatGPT 额度(需要 Plus 或 Pro,并且所在地区和账号设置允许)。" + (chatGptNotEligible.getDetail().length() != 0 ? "服务端说明:" + quoted(chatGptNotEligible.getDetail()) + "。" : "") + "可以换一个模型。";
        }
        if (e instanceof ModelError.SignInExpired) {
            ModelError.SignInExpired signInExpired = (ModelError.SignInExpired) e;
            return signInExpired.getAccount() + " 登录已失效,请在设置 › 模型里重新用 " + signInExpired.getAccount() + " 登录。";
        }
        if (e instanceof ModelError.AccountPlanNotAllowed) {
            ModelError.AccountPlanNotAllowed accountPlanNotAllowed = (ModelError.AccountPlanNotAllowed) e;
            return "你的 " + accountPlanNotAllowed.getAccount() + " 订阅档位不能用这个接口(HTTP 403)。" + (accountPlanNotAllowed.getDetail().length() != 0 ? "服务端说明:" + quoted(accountPlanNotAllowed.getDetail()) + "。" : "") + "可以改用 " + accountPlanNotAllowed.getAccount() + " 的 API Key,或在设置 › 模型里换一个模型。";
        }
        if (e instanceof ModelError.ChainFailed) {
            ModelError.ChainFailed chainFailed = (ModelError.ChainFailed) e;
            return userReason(chainFailed.getPrimary()) + "本任务把整条备援链都试过了，全部失败：" + CollectionsKt.joinToString$default(chainFailed.getEntries(), "；", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.StopRulesKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopRulesKt.userReason$lambda$2((Pair) obj);
                }
            }, 30, null) + "。";
        }
        if (e instanceof ModelError.GroupUnavailable) {
            ModelError.GroupUnavailable groupUnavailable = (ModelError.GroupUnavailable) e;
            return "模型组「" + groupUnavailable.getGroup() + "」没有可用的模型" + (groupUnavailable.getDetail().length() != 0 ? "(" + groupUnavailable.getDetail() + ")" : "") + "。请到设置 › 模型检查组成员是否启用、能力是否符合,或稍后再试。";
        }
        if (!(e instanceof ModelError.GroupExhausted)) {
            throw new NoWhenBranchMatchedException();
        }
        ModelError.GroupExhausted groupExhausted = (ModelError.GroupExhausted) e;
        return "模型组「" + groupExhausted.getGroup() + "」的模型都达到限额了" + (groupExhausted.getDetail().length() != 0 ? "(" + groupExhausted.getDetail() + ")" : "") + "。请稍后再试或调整组设置。";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence userReason$lambda$2(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String str = (String) pair.component1();
        ModelError modelError = (ModelError) pair.component2();
        String strChainErrorTag = chainErrorTag(modelError);
        String message = modelError.getMessage();
        if (message == null) {
            message = "";
        }
        String str2 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(message));
        return "「" + str + "」" + strChainErrorTag + "：" + StringsKt.take(str2 != null ? str2 : "", 80);
    }

    private static final String chainErrorTag(ModelError modelError) {
        if (modelError instanceof ModelError.Server) {
            return " HTTP " + ((ModelError.Server) modelError).getStatus();
        }
        if (modelError instanceof ModelError.RateLimited) {
            return " HTTP 429";
        }
        if (modelError instanceof ModelError.Auth) {
            return StringUtils.SPACE + RetryPolicy.INSTANCE.label(modelError);
        }
        return StringUtils.SPACE + RetryPolicy.INSTANCE.label(modelError);
    }

    private static final String quoted(String str) {
        if (StringsKt.endsWith$default(str, "..", false, 2, (Object) null)) {
            return str;
        }
        return (StringsKt.endsWith$default(str, ".", false, 2, (Object) null) || StringsKt.endsWith$default(str, "。", false, 2, (Object) null)) ? StringsKt.dropLast(str, 1) : str;
    }
}
