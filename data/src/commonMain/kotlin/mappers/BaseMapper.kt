package mappers

abstract class BaseMapper<T, R> {
    abstract fun map(item: T): R
}