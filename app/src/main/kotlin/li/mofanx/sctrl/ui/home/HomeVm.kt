package li.mofanx.sctrl.ui.home

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import li.mofanx.sctrl.shizuku.shizukuContextFlow
import li.mofanx.sctrl.store.storeFlow
import li.mofanx.sctrl.ui.share.BaseViewModel

class HomeVm : BaseViewModel() {
    val screenOffFlow get() = Companion.screenOffFlow
    val stayAwakeFlow = MutableStateFlow(storeFlow.value.stayAwake)
    val showEditPortDlgFlow = MutableStateFlow(false)
    val showShizukuStateFlow = MutableStateFlow(false)

    companion object {
        /** 全局共享，HttpService 等也可直接读写以同步 UI 状态 */
        val screenOffFlow = MutableStateFlow(false)
    }

    /**
     * 首页 resume 时只同步状态，不主动改变屏幕电源。
     * 亮屏必须通过用户手动电源键或显式调用 UI/API 触发。
     */
    fun onPageResume() {
        viewModelScope.launch(Dispatchers.IO) {
            val ctx = shizukuContextFlow.value
            if (ctx.serviceWrapper == null) return@launch
            screenOffFlow.value = ctx.isKeepingScreenOff()
            // 同步远端保持唤醒状态，避免用户在其他地方修改了设置
            stayAwakeFlow.value = ctx.isStayAwake()
        }
    }
}
