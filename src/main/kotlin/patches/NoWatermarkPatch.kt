package mopsotok.patches

import app.revanced.patcher.patch.Patch
import app.revanced.patcher.patch.PatchContext
import app.revanced.patcher.patch.PatchResult

object NoWatermarkPatch : Patch(
    name = "No Watermark",
    description = "Download videos without watermark"
) {
    override fun execute(context: PatchContext): PatchResult {
        // TODO: найти метод, добавляющий watermark=1 в URL, и заменить на 0
        return PatchResult.Success
    }
}
