package kr.easw.bidgaza.data.requests

import arrow.core.None
import arrow.core.Option
import arrow.core.toOption
import kotlinx.serialization.Serializable
import kr.easw.estrader.common.annotations.Hashed

@Serializable
class RegisterRequest(
    val userId: String,
    @Hashed val password: String,
    val userName: String,
//    val residentNumber: String,
    val phoneNumber: String,
    val address: String? = null,
    val corporationRegistrationNumber: String? = null,
    val memberType: String,
    val preferredType: String? = null,
//    val region: String
) : Request<GenericSuccessResponse> {
    companion object {
        val idValidator = Validator().withRangeRestriction(8..32, "ID는 최소 8자, 최대 32자여야 합니다.")
            .withPatternWhitelist(Regex("[a-zA-Z0-9_]"), "ID는 영문, 숫자, 언더바만 사용할 수 있습니다.")

        val passwordValidator = Validator().withRangeRestriction(8..32, "비밀번호는 최소 8자, 최대 32자여야 합니다.")
            .withPatternWhitelist(Regex("[a-zA-Z0-9_@!?\\-+]"), "비밀번호는 영문, 숫자, 언더바와 일부 특수문자만 사용할 수 있습니다.")
            .withRuleProvider({ it.count("_@!?-+".toList()) != 0 }, "비밀번호는 [_@!?-+] 중 하나 이상을 포함해야 합니다.")

        val nameValidator = Validator().withRangeRestriction(2..32, "이름은 최소 2자, 최대 32자여야 합니다.")
            .withPatternWhitelist(Regex("[가-힣a-zA-Z0-9_]"), "이름은 한글, 영문, 숫자, 언더바만 사용할 수 있습니다.")

        val phoneNumberValidator =
            Validator().withPatternMatchRule(Regex("[0-9]{3}[0-9]{3,4}[0-9]{4}"), "전화번호는 010-1234-5678 형식이어야 합니다.")

        val addressValidator = Validator().withRangeRestriction(10..128, "주소는 최소 10자, 최대 128자여야 합니다.")

        val corporationRegistrationNumberValidator =
            Validator().withPatternMatchRule(Regex("[0-9]{3}[0-9]{2}[0-9]{5}"), "사업자등록번호는 3자리-2자리-5자리 형식이어야 합니다.")

        val preferredTypeValidator = Validator().withRangeRestriction(2..32, "선호 매물은 최소 2자, 최대 32자여야 합니다.")
            .withPatternWhitelist(Regex("[가-힣a-zA-Z0-9_]"), "선호 매물은 한글, 영문, 숫자, 언더바만 사용할 수 있습니다.")

//        val regionValidator = Validator().withRangeRestriction(2..32, "지역은 최소 2자, 최대 32자여야 합니다.")
//            .withPatternWhitelist(Regex("[가-힣a-zA-Z0-9_]"), "지역은 한글, 영문, 숫자, 언더바만 사용할 수 있습니다.")
    }

    fun validate(userType: String): List<String> {
        val commonViolations = listOf(
            idValidator.validate(userId).violations(),
            passwordValidator.validate(password).violations(),
            nameValidator.validate(userName).violations(),
            phoneNumberValidator.validate(phoneNumber).violations()
        ).flatten()

        val traderViolations = if (userType == "TRADER") {
            listOf(
                addressValidator.validate(address ?: "").violations(),
                corporationRegistrationNumberValidator.validate(corporationRegistrationNumber ?: "").violations(),
                preferredTypeValidator.validate(preferredType ?: "").violations()
            ).flatten()
        } else {
            emptyList()
        }

        return commonViolations + traderViolations
    }

    fun validateWithoutHashed(): List<String> {
        return listOf(
            idValidator.validate(userId).violations(),
            nameValidator.validate(userName).violations(),
            phoneNumberValidator.validate(phoneNumber).violations(),
//            addressValidator.validate(address).violations(),
//            corporationRegistrationNumberValidator.validate(corporationRegistrationNumber).violations(),
//            regionValidator.validate(region).violations()
        ).flatten()
    }


    data class Validator(val exclude: List<Char> = emptyList()) {
        private val rules = mutableListOf<(Result) -> Option<String>>()

        fun buildWithoutExcluded(string: String): String {
            return string.filter { it !in exclude }
        }

        fun withRule(rule: (Result) -> Option<String>): Validator {
            rules.add(rule)
            return this
        }

        fun withRuleProvider(provider: (Result) -> Boolean, message: String): Validator {
            rules.add { result ->
                if (!provider(result)) message.toOption()
                else None
            }
            return this
        }

        fun withWhitelist(whitelist: List<Char>, text: String): Validator {
            return withRule { result ->
                if (result.countWithout(whitelist) > 0) text.toOption()
                else None
            }
        }

        fun withBlacklist(blacklist: List<Char>, text: String): Validator {
            return withRule { result ->
                if (result.count(blacklist) > 0) text.toOption()
                else None
            }
        }

        fun withPatternWhitelist(pattern: Regex, text: String): Validator {
            return withRule { result ->
                if (result.text.replace(pattern, "").isNotEmpty()) text.toOption()
                else None
            }
        }

        fun withPatternMatchRule(pattern: Regex, text: String): Validator {
            return withRule { result ->
                if (!pattern.matches(result.text)) text.toOption()
                else None
            }
        }

        fun withPatternBlacklist(pattern: Regex, text: String): Validator {
            return withRule { result ->
                if (result.text.replace(pattern, "").length != result.text.length) text.toOption()
                else None
            }
        }

        fun withRangeRestriction(range: IntRange, text: String): Validator {
            return withRule { result ->
                if (result.text.length !in range) text.toOption()
                else None
            }
        }

        fun validate(data: String): Result {
            return Result(data)
        }

        inner class Result(val text: String) {
            private val counts =
                buildWithoutExcluded(text).groupBy { it to 1 }.mapValues { it.value.count() }.mapKeys { it.key.first }

            fun countWithout(char: List<Char>): Int {
                return counts.values.sum() - count(char)
            }

            fun count(char: List<Char>): Int {
                return char.sumOf { counts.getOrElse(it) { 0 } }
            }

            fun violations(): List<String> {
                return rules.map { it(this) }.mapNotNull { it.getOrNull() }
            }
        }
    }
}