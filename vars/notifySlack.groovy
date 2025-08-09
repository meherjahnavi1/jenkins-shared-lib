def call(String msg, String channel = '#ci') {
  // requires Jenkins "Slack Notification" plugin & global creds
  slackSend(channel: channel, message: msg)
}