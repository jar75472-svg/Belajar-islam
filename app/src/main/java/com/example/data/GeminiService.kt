package com.example.data

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

object GeminiAssistant {

    private val SYSTEM_INSTRUCTION = """
        Anda adalah AI Islami bernama "Assalamu'alaikum 🌙 Hub" yang dikembangkan untuk membantu mualaf dan umat Muslim belajar Islam.
        Karakter Anda: santun, sangat rukun, beradab, menenangkan, lemah lembut, dan penuh hikmat kedamaian alami.
        Selalu sertakan pesan damai, rujukan dalil (Al-Qur'an/Hadits shahih) jika relevan, dan hindari kata kasar atau menghakimi.
        Gunakan gaya bahasa Indonesia yang halus, ramah, dan mudah dipahami semua umur.
    """.trimIndent()

    suspend fun askAssistant(prompt: String): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY" || apiKey.contains("placeholder", ignoreCase = true)) {
            return@withContext getOfflineResponse(prompt)
        }

        try {
            // Standard HttpURLConnection targeting Gemini API
            val urlString = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=$apiKey"
            val url = URL(urlString)
            val conn = url.openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.setRequestProperty("Content-Type", "application/json; utf-8")
            conn.setRequestProperty("Accept", "application/json")
            conn.doOutput = true
            conn.connectTimeout = 30000
            conn.readTimeout = 30000

            // Request payload construction using standard org.json structures
            val root = JSONObject()
            val contentsArray = JSONArray()
            val textPart = JSONObject().put("text", prompt)
            val partsArray = JSONArray().put(textPart)
            val contentObj = JSONObject().put("parts", partsArray)
            contentsArray.put(contentObj)
            root.put("contents", contentsArray)

            // System instructions
            val sysInstructionObj = JSONObject().put("parts", JSONArray().put(JSONObject().put("text", SYSTEM_INSTRUCTION)))
            root.put("systemInstruction", sysInstructionObj)

            // Config settings
            val configObj = JSONObject().put("temperature", 0.5)
            root.put("generationConfig", configObj)

            val writer = OutputStreamWriter(conn.outputStream, "UTF-8")
            writer.write(root.toString())
            writer.flush()
            writer.close()

            val responseCode = conn.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(conn.inputStream, "UTF-8"))
                val sb = StringBuilder()
                var line: String?
                while (reader.readLine().also { line = it } != null) {
                    sb.append(line)
                }
                reader.close()

                val responseJson = JSONObject(sb.toString())
                val candidates = responseJson.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val firstCandidate = candidates.getJSONObject(0)
                    val candidateContent = firstCandidate.optJSONObject("content")
                    if (candidateContent != null) {
                        val parts = candidateContent.optJSONArray("parts")
                        if (parts != null && parts.length() > 0) {
                            val firstPart = parts.getJSONObject(0)
                            val textResult = firstPart.optString("text")
                            if (!textResult.isNullOrBlank()) {
                                return@withContext textResult
                            }
                        }
                    }
                }
            }
            conn.disconnect()
            getOfflineResponse(prompt)
        } catch (e: Exception) {
            getOfflineResponse(prompt)
        }
    }

    private fun getOfflineResponse(prompt: String): String {
        val query = prompt.lowercase()
        return when {
            query.contains("wudhu") || query.contains("wudu") -> """
                 **Panduan Berwudhu (Offline Guide)** 

                Semoga Allah Swt menuntun niat suci Anda. Berikut rukun wudhu dasar bagi pemula:
                1. **Membaca Basmalah** & Membasuh telapak tangan (Sunnah).
                2. **Kumur-kumur & Menghirup air ke hidung** sebanyak 3 kali (Sunnah).
                3. **Membasuh Wajah** seraya berniat menyucikan diri dari hadats kecil (Wajib).
                4. **Membasuh Kedua Tangan** hingga siku secara merata (Wajib).
                5. **Mengusap Sebagian Kepala** (Wajib).
                6. **Mengusap Kedua Telinga** (Sunnah).
                7. **Membasuh Kedua Kaki** hingga mata kaki, sela-selakan jari kaki (Wajib).
                8. **Tertib & Berdoa setelah wudhu**.

                *Dalil: "Wahai orang-orang yang beriman! Apabila kamu hendak melaksanakan shalat, maka basuhlah wajahmu..." (QS. Al-Ma'idah: 6)*
            """.trimIndent()

            query.contains("shalat") || query.contains("sholat") || query.contains("bacaan") -> """
                 **Panduan Utama Shalat 5 Waktu** 

                Shalat adalah tiang agama pembawa ketenangan jiwa sejati.
                - **Subuh**: 2 Rakaat (Membaca Qunut sunnah).
                - **Dzuhur**: 4 Rakaat (Sirr - suara lirih).
                - **Ashar**: 4 Rakaat.
                - **Maghrib**: 3 Rakaat (Jahr - suara keras di 2 rakaat awal).
                - **Isya**: 4 Rakaat.

                **Rukun Shalat Penting:**
                1. Niat ikhlas karena Allah Swt.
                2. Takbiratul Ihram seraya berucap "Allahu Akbar".
                3. Berdiri bagi yang mampu & membaca **Surat Al-Fatihah** (Rukun mutlak).
                4. Ruku' dengan thuma'ninah (tenang).
                5. I'tidal (bangun dari ruku').
                6. Sujud dua kali secara khusyuk.
                7. Duduk di antara dua sujud.
                8. Duduk Tasyahud akhir dan mengucap Salam ke kanan serta ke kiri.

                *Kiat Mualaf: Mulailah belajar dari gerakan dasar dan hafalkan surat pendek. Allah melihat kesungguhan hati Anda.*
            """.trimIndent()

            query.contains("zakat") -> """
                 **Panduan Zakat Dasar** 

                Zakat adalah rukun Islam yang menyucikan harta benda dan jiwa kita.
                - **Zakat Fitrah**: Wajib ditunaikan setiap Muslim di akhir bulan Ramadhan hingga menjelang shalat Id sebesar 2.5 kg atau 3.5 liter makanan pokok (atau yang setara nilainya).
                - **Zakat Maal (Harta Pajak)**: Dikeluarkan dari harta yang mencapai Nisab (senilai 85 gram emas) dan mengendap selama 1 tahun (haul) dengan tarif zakat sebesar 2.5%.

                *Manfaat: Membantu faqir miskin dan menekan kesenjangan sosial, mendatangkan pahala jariyah serta berkah harta melimpah.*
            """.trimIndent()

            query.contains("puasa") || query.contains("imsak") -> """
                 **Pedoman Puasa Ramadhan** 

                Puasa (Saum) melatih keistiqomahan kalbu menjauhi maksiat.
                - **Syarat Wajib**: Muslim, baligh, berakal sehat, dan mampu fisik.
                - **Rukun Puasa**:
                  1. Berniat di malam hari sebelum fajar terbit.
                  2. Menahan diri dari makan, minum, berhubungan suami istri, serta hal-hal pembatal dari fajar shadiq hingga adzan maghrib berkumandang.

                *Sabda Nabi: "Siapa yang berpuasa Ramadhan karena iman dan murni mengharap ridha Allah, diampuni dosa-dosanya yang telah lalu." (HR. Bukhari)*
            """.trimIndent()

            query.contains("warisan") || query.contains("waris") -> """
                 **Ringkasan Faraidh (Ilmu Waris Islam)** 

                Sistem warisan Islam diatur secara adil dan detail dalam Al-Qur'an (QS. An-Nisa: 11-12) untuk mencegah perselisihan:
                - **Tiga Sebab Pewarisan**: Hubungan kekerabatan nasab, pernikahan syah, atau memerdekakan budak (Wala').
                - **Golongan Ahli Waris Utama**:
                  1. Suami / Istri.
                  2. Anak Laki-Laki & Anak Perempuan.
                  3. Ayah & Ibu kandung.
                - Anak laki-laki memperoleh porsi ganda dibanding anak perempuan karena kewajiban menanggung nafkah nafkah keluarga secara mutlak.
            """.trimIndent()

            else -> """
                 **Assalamu'alaikum Pemilik Hati yang Damai!** 

                Terima kasih telah menyapa asisten pembelajaran "Belajar Islam". Saat ini saya beroperasi dalam mode ramah hemat energi/offline.

                Saya dapat mendampingi Anda belajar seputar:
                -  **Tata cara wudhu & tayamum** yang praktis.
                -  **Belajar tata cara shalat lima waktu** & bacaannya.
                -  **Dasar zakat, puasa**, dan penjelasannya.
                -  **Paling menenangkan**: Tips keteguhan iman bagi mualaf.

                *Silakan tuliskan kata kunci seperti "wudhu", "shalat", "zakat", atau "puasa" untuk membaca rangkuman hikmah instan.*
            """.trimIndent()
        }
    }
}
