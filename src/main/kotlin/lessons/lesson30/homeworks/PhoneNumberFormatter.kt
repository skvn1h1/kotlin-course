package lessons.lesson30.homeworks

class PhoneNumberFormatter {

    /**
     * Приводит номер телефона РФ к формату +7 (XXX) XXX-XX-XX.
     * @throws IllegalArgumentException если номер невалидный
     */
    fun formatPhoneNumber(phoneNumber: String): String {
        var digits = phoneNumber.replace("\\D".toRegex(), "")

        if (digits.length != 10 && digits.length != 11) {
            throw IllegalArgumentException("Номер телефона должен содержать 10 или 11 цифр")
        }

        if (digits.length == 11) {
            if (digits[0] != '7' && digits[0] != '8') {
                throw IllegalArgumentException("Невалидный номер телефона: должен начинаться с 7 или 8")
            }
            digits = digits.substring(1)
        }

        val operatorCode = digits.substring(0, 3)
        val firstPart = digits.substring(3, 6)
        val secondPart = digits.substring(6, 8)
        val thirdPart = digits.substring(8, 10)

        return "+7 ($operatorCode) $firstPart-$secondPart-$thirdPart"
    }
}
