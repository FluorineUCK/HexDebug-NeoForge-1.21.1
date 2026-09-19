package gay.`object`.hexdebug.splicing

/** Finalizes only a successful holder write: charge media, then dirty and synchronize the owning table. */
internal inline fun finishSuccessfulWrite(
    successfulWrite: Boolean,
    consumeMedia: () -> Unit,
    markChanged: () -> Unit,
) {
    if (!successfulWrite) return
    consumeMedia()
    markChanged()
}
