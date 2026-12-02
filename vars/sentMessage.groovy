def call(String status, String note = '') {
    def message = status == 'success'
        ? "✅ *Success\\!* Your task has completed\\."
        : '❌ *Failed\\!* Your task has failed\\.'

    if (note) {
        def escaped = note.replaceAll(
    /([_*\[\]()~`>#+\-=|{}.!\\])/,
    /\\$1/)
        message += "\n\n📦 *Note:* The Project is :\n*${escaped}* Project"
    }
    withCredentials([usernamePassword(credentialsId: 'TG_BOT', passwordVariable: 'Token', usernameVariable: 'ID')]) {
        withEnv(["MESSAGE=${message}"]) {
            sh '''
                PAYLOAD=$(jq -n --arg chat_id "$ID" --arg text "$MESSAGE" \
                    '{chat_id: $chat_id, text: $text, parse_mode: "MarkdownV2"}')

                curl --fail --silent --show-error \
                    "https://api.telegram.org/bot${Token}/sendMessage" \
                    -H "Content-Type: application/json" \
                    -d "$PAYLOAD"
            '''
        }
    }
}
