<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chat</title>
    <script type="text/javascript" src="/webjars/jquery/jquery.min.js"></script>
    <script type="text/javascript" src="/webjars/sockjs-client/sockjs.min.js"></script>
    <script type="text/javascript" src="/webjars/stomp-websocket/stomp.min.js"></script>
    <link rel="stylesheet" type="text/css" href="/webjars/bootstrap/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2>Chat</h2>
    <p>Logged in as: <strong>${username}</strong></p>

    <div class="row mb-3">
        <div class="col-md-8">
            <div class="card">
                <div class="card-body" id="message-area" style="height: 400px; overflow-y: scroll;">
                    <#list messages as msg>
                        <div class="mb-1">
                            <strong>${msg.sender}</strong>
                            <small class="text-muted">${msg.sentAtTime}</small>:
                            ${msg.content}
                        </div>
                    </#list>
                </div>
            </div>
        </div>
    </div>

    <div class="row">
        <div class="col-md-8">
            <div class="input-group mb-3">
                <input type="text" id="message-input" class="form-control" placeholder="Type your message...">
                <button id="send-btn" class="btn btn-primary">Send</button>
            </div>
            <button id="connect-btn" class="btn btn-success">Connect</button>
            <button id="disconnect-btn" class="btn btn-danger" disabled>Disconnect</button>
            <span id="connection-status" class="ms-2 text-muted">Disconnected</span>
        </div>
    </div>

    <div class="mt-3">
        <a href="/chat/my" class="btn btn-outline-secondary">My Messages</a>
        <a href="/chat/public" class="btn btn-outline-info">Public History</a>
    </div>
</div>

<script type="text/javascript" src="/js/chat.js"></script>
</body>
</html>
