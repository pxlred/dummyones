# 04 · AI translation providers

## Metrolist (pre-v14) — ui/screens/settings/AiSettings.kt:79-88
```kotlin
            "OpenRouter" to "https://openrouter.ai/api/v1/chat/completions",
            "OpenAI" to "https://api.openai.com/v1/chat/completions",
            "Perplexity" to "https://api.perplexity.ai/chat/completions",
            "Claude" to "https://api.anthropic.com/v1/messages",
            "Gemini" to "https://generativelanguage.googleapis.com/v1beta/openai/chat/completions",
            "XAi" to "https://api.x.ai/v1/chat/completions",
            "Mistral" to "https://api.mistral.ai/v1/chat/completions",
            "Inception" to "https://api.inceptionlabs.ai/v1/chat/completions",
            "DeepL" to "https://api.deepl.com/v2/translate",
            "Custom" to "",
```

## Auralys — same file:81-91 (DAPZ.DEV adds "Google" on top)
```kotlin
            "Google" to "",
            "OpenRouter" to "https://openrouter.ai/api/v1/chat/completions",
            "OpenAI" to "https://api.openai.com/v1/chat/completions",
            "Perplexity" to "https://api.perplexity.ai/chat/completions",
            "Claude" to "https://api.anthropic.com/v1/messages",
            "Gemini" to "https://generativelanguage.googleapis.com/v1beta/openai/chat/completions",
            "XAi" to "https://api.x.ai/v1/chat/completions",
            "Mistral" to "https://api.mistral.ai/v1/chat/completions",
            "Inception" to "https://api.inceptionlabs.ai/v1/chat/completions",
            "DeepL" to "https://api.deepl.com/v2/translate",
            "Custom" to "",
```

## Auvalys 5.0.0 — defpackage/ye9.java (provider names and endpoints)
```
"GOOGLE"
"https://translate.googleapis.com/translate_a/single"
"OPENROUTER"
"https://openrouter.ai/api/v1/chat/completions"
"OPENAI"
"https://api.openai.com/v1/chat/completions"
"PERPLEXITY"
"https://api.perplexity.ai/chat/completions"
"CLAUDE"
"https://api.anthropic.com/v1/messages"
"GEMINI"
"https://generativelanguage.googleapis.com/v1beta/openai/chat/completions"
"XAI"
"https://api.x.ai/v1/chat/completions"
"MISTRAL"
"https://api.mistral.ai/v1/chat/completions"
"INCEPTION"
"https://api.inceptionlabs.ai/v1/chat/completions"
"DEEPL"
"https://api.deepl.com/v2/translate"
"CUSTOM"
```
