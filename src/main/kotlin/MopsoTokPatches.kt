package mopsotok

import app.revanced.patcher.patch.Patch
import app.revanced.patcher.patch.PatchContext
import app.revanced.patcher.patch.PatchResult

object MopsoTokPatches : Patch(
    name = "MopsoTok Patches",
    description = "Custom TikTok mod by MopsoTok",
    use = true
) {
    override fun execute(context: PatchContext): PatchResult {
        return PatchResult.Success
    }
}
