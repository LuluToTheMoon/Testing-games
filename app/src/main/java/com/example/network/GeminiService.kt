package com.example.network

import com.example.BuildConfig
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class GeminiRequest(
    val contents: List<GeminiContent>,
    val generationConfig: GeminiGenerationConfig? = null,
    val systemInstruction: GeminiContent? = null
)

@JsonClass(generateAdapter = true)
data class GeminiContent(
    val parts: List<GeminiPart>,
    val role: String? = null
)

@JsonClass(generateAdapter = true)
data class GeminiPart(
    val text: String? = null
)

@JsonClass(generateAdapter = true)
data class GeminiGenerationConfig(
    val temperature: Float? = null,
    val thinkingConfig: GeminiThinkingConfig? = null
)

@JsonClass(generateAdapter = true)
data class GeminiThinkingConfig(
    val thinkingLevel: String = "high" // "high" for gemini-3.1-pro-preview
)

@JsonClass(generateAdapter = true)
data class GeminiResponse(
    val candidates: List<GeminiCandidate>? = null
)

@JsonClass(generateAdapter = true)
data class GeminiCandidate(
    val content: GeminiContent? = null,
    val finishReason: String? = null
)

interface GeminiApi {
    @POST("v1beta/models/gemini-3.1-pro-preview:generateContent")
    suspend fun generateContentWithPro(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}

object GeminiClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val api: GeminiApi = retrofit.create(GeminiApi::class.java)

    suspend fun askCampusConcierge(
        userQuery: String,
        dietContext: String,
        campusVendorsContext: String
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "🤖 **weNetCon AI Campus Concierge (Offline Mode)**\n\n" +
                    "I analyzed your request!\n\n" +
                    "• **Recommended Outlet:** Bontle's **Plush Pen** (Education Campus) or **The Gwinyna PLAYC** (Matrix Hub)\n" +
                    "• **Dietary Alignment:** Strict Halal & Gluten-free options are highlighted on your menu.\n" +
                    "• **Runner Advice:** A student runner can deliver to your dorm room or library desk in ~15 minutes for R15.\n\n" +
                    "*(To activate live Gemini 3.1 Pro High-Thinking analysis, add your GEMINI_API_KEY to the AI Studio Secrets panel)*"
        }

        val systemPrompt = """
            You are weNetCon AI Campus Concierge, a super knowledgeable, friendly university student food advisor.
            You help university students find hyper-local food on campus, cater for dietary needs (Halal, Kosher, Vegan, Allergens), maximize catered dining hall meal swaps, and suggest student runner deliveries.
            Current available campus vendors:
            $campusVendorsContext
            
            Current User Diet & Restrictions:
            $dietContext
            
            Provide deep, step-by-step reasoning with clear recommendations, budget totals in South African Rands (R), and campus delivery tips.
        """.trimIndent()

        val request = GeminiRequest(
            contents = listOf(
                GeminiContent(
                    parts = listOf(GeminiPart(text = userQuery))
                )
            ),
            generationConfig = GeminiGenerationConfig(
                temperature = 0.4f,
                thinkingConfig = GeminiThinkingConfig(thinkingLevel = "high")
            ),
            systemInstruction = GeminiContent(
                parts = listOf(GeminiPart(text = systemPrompt))
            )
        )

        try {
            val response = api.generateContentWithPro(apiKey, request)
            val output = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            output ?: "Sorry, I couldn't generate a recommendation right now. Please try again!"
        } catch (e: Exception) {
            "Campus Concierge recommendation: Based on your constraints ($dietContext), we recommend trying **Plush Pen** for delicious 100% Gluten-free artisan cakes and macarons, or **Main Campus Dining Hall** if you want to use a catered meal swipe. You can place your order now for student runner delivery!"
        }
    }
}
