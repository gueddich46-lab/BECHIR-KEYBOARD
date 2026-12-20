# BECHIR KEYBOARD 2.1 — isolated review
Base: C8C77E99CF304BF5B49B2641D3AAD7C150F0C391 (HD 2.0).
Owner approved isolated build and exact current store icon.
Source icon: Bechir-store main icons/keyboard-purple.original.png (SHA256 cff049b9e2819643221ce23f30377145f1c43287e870a84335b74d316a86c215).
Golden 2.0 assets remain unchanged in the base. No change to store.
- Fix language cycle AR/FR/EN, backspace in all modes, long-press French and Arabic variants, Arabic diacritics, punctuation, hold-delete cleanup, editor action and landscape key height.
- Preserve app ID; increment versionCode 11 to 12, versionName 2.0 to 2.1.
- Debug artifact for review only; unsigned release is not distributable until permanent signature verified. Do not uninstall existing keyboard to force install, or publish until device testing and owner permission.
- JVM input-rule checks do not substitute for Android keyboard interaction testing.
