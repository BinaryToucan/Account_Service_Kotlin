package account.helpers.сonverter

import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component
import java.time.YearMonth
import java.time.format.DateTimeFormatter

@Component
class StringToYearMonthConverter : Converter<String, YearMonth> {

    private val formatter = DateTimeFormatter.ofPattern("MM-yyyy")

    override fun convert(source: String): YearMonth {
        return YearMonth.parse(source, formatter)
    }
}