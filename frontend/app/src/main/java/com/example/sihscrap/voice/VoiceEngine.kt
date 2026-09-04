package com.example.sihscrap.voice

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class VoiceEngine(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech = TextToSpeech(context, this)

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val locale = Locale("hi", "IN")
            if (tts.isLanguageAvailable(locale) >= TextToSpeech.LANG_AVAILABLE) {
                tts.language = locale
            }
        }
    }

    fun speak(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    fun normalizeNumbers(text: String): String {
        val numberMap = mapOf(
            "paav" to "0.25", "paon" to "0.25",
            "ardha" to "0.5", "aadha" to "0.5",
            "paun" to "0.75",
            "sava" to "1.25",
            "dedh" to "1.5",
            "don" to "2", "do" to "2",
            "adhich" to "2.5", "dhai" to "2.5",
            "teen" to "3",
            "char" to "4", "chaar" to "4",
            "paach" to "5", "paanch" to "5",
            "saha" to "6",
            "saat" to "7",
            "aath" to "8",
            "nau" to "9",
            "daha" to "10", "das" to "10",
            "vis" to "20", "bees" to "20",
            "pannas" to "50", "pachas" to "50",
            "shambhar" to "100", "sau" to "100"
        )
        var result = text.lowercase()
        for ((word, num) in numberMap) {
            result = result.replace(Regex("\\b$word\\b"), num)
        }
        return result
    }

    fun recognizeSlang(text: String): List<String> {
        val slangs = listOf("lokhand", "loha", "taamba", "peetal", "patra", "bhangar", "raddi", "kabaad", "batli")
        val found = mutableListOf<String>()
        val words = text.lowercase().split(" ")
        for (word in words) {
            if (slangs.contains(word)) {
                found.add(word)
            }
        }
        return found
    }

    fun extractIntent(text: String): String {
        val t = text.lowercase()
        return when {
            t.contains("price") || t.contains("bhav") || t.contains("rate") || t.contains("mulya") -> "price_inquiry"
            t.contains("pickup") || t.contains("pathva") || t.contains("bhejo") -> "pickup_request"
            t.contains("weight") || t.contains("kilo") || t.contains("wajan") -> "weight_query"
            else -> "unknown"
        }
    }
}
