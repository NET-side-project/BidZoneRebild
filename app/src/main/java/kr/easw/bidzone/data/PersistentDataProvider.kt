package kr.easw.bidzone.data

import android.content.Context
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import io.sentry.Sentry
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kr.easw.bidzone.data.model.dataStore
import kotlin.reflect.KClass
import kotlin.reflect.KParameter
import kotlin.reflect.KProperty
import kotlin.reflect.full.memberProperties
import kotlin.reflect.jvm.javaType

/**
 * 영속성 데이터 저장고를 통한 데이터 옵저버 제공자.
 *
 * PersistentDataProvider은 데이터의 저장이 아닌, 안정적인 데이터 수신 후 처리를 위해 구성된 클래스입니다.
 * DataStore에 데이터를 임시 보관함으로써, 데이터의 안정적인 수신을 보장합니다.
 *
 * @param T 데이터 클래스의 타입
 */
data class PersistentDataProvider<T : Any>(private val kls: KClass<T>) {
    companion object {
        inline fun <reified T : Any> create() = PersistentDataProvider(T::class)
    }

    private val keys = mutableMapOf<String, ReflectedDataStoreField>()

    init {
        init()
    }

    private fun init() {
        if (kls.constructors.size != 1) {
            throw IllegalArgumentException("Cannot use ${kls.simpleName} as a data store class : it must have exactly one constructor")
        }
        val constructor = kls.constructors.first()
        for (x in constructor.parameters) {
            if (x.kind != KParameter.Kind.VALUE) {
                throw IllegalArgumentException("Cannot use ${kls.simpleName} as a data store class : it must have a constructor with only value parameters")
            }
            keys[x.name!!] = ReflectedDataStoreField(
                key = when (x.type.javaType) {
                    String::class.java -> stringPreferencesKey("${kls.simpleName}_${x.name}")
                    Int::class.java -> intPreferencesKey("${kls.simpleName}_${x.name}")
                    Long::class.java -> longPreferencesKey("${kls.simpleName}_${x.name}")
                    Boolean::class.java -> booleanPreferencesKey("${kls.simpleName}_${x.name}")
                    Float::class.java -> floatPreferencesKey("${kls.simpleName}_${x.name}")
                    else -> throw IllegalArgumentException("Cannot use ${kls.simpleName} as a data store class : Field is not primitive (${x.type})")
                }, kls.memberProperties.find { it.name == x.name!! }!!
            )
        }
    }

    fun fromPreference(preference: Preferences): T {
        println("Mapping ${kls.simpleName} from preference")

        val params = keys.mapValues {
            println("Getting ${it.value.key} as ${preference[it.value.key]}")
            preference[it.value.key]
        }
        println("Keys: ${keys}")
        println("Params: ${params}")
        return kls.constructors.first().call(*params.values.toTypedArray())
    }


    fun toPreference(preference: MutablePreferences, item: T) {
        for (x in keys) {
            println("Setting ${x.value.key} to ${x.value.field.getter.call(item)}")
            preference[x.value.key as Preferences.Key<Any>] = x.value.field.getter.call(item) as Any
        }
    }

    fun erase(preference: MutablePreferences) {
        for (x in keys) {
            preference.remove(x.value.key)
        }
    }

    fun exists(preference: Preferences): Boolean {
        return keys.all {
            preference.contains(it.value.key)
        }
    }

    fun fromPreference(context: Context): LiveData<T?> {
        return context.dataStore.data.map {
            if(!exists(it)) null else fromPreference(it)
        }.catch { exception ->
            Sentry.captureException(exception)
            emit(null) // Emit a default value or handle accordingly
        }.asLiveData()
    }

    suspend fun extractFromPreference(context: Context): T {
        return context.dataStore.data.map { fromPreference(it) }.catch { Sentry.captureException(it) }.first()
    }

    suspend fun toPreference(context: Context, item: T) {
        context.dataStore.edit {
            toPreference(it, item)
        }
    }

    suspend fun exists(context: Context): Boolean {
        return context.dataStore.data.map { exists(it) }.catch { Sentry.captureException(it) }.first()
    }

    suspend fun erase(context: Context) {
        context.dataStore.edit {
            erase(it)
        }
    }

    private data class ReflectedDataStoreField(
        val key: Preferences.Key<out Any>,
        val field: KProperty<*>
    )
}
