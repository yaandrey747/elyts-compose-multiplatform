package shared

actual fun randomUUID(): String {
    return platform.Foundation.NSUUID.UUID().toString()
}