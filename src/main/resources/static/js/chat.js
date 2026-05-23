var stompClient = null;

function setConnected(connected) {
    $('#connect-btn').prop('disabled', connected);
    $('#disconnect-btn').prop('disabled', !connected);
    if (connected) {
        $('#connection-status').text('Connected').removeClass('text-muted').addClass('text-success');
    } else {
        $('#connection-status').text('Disconnected').removeClass('text-success').addClass('text-muted');
    }
}

function connect() {
    var socket = new SockJS('/ws');
    stompClient = Stomp.over(socket);
    stompClient.connect({}, function (frame) {
        setConnected(true);
        stompClient.subscribe('/topic/messages', function (message) {
            var msg = JSON.parse(message.body);
            showMessage(msg);
        });
    }, function (error) {
        console.error('STOMP connection error:', error);
    });
}

function disconnect() {
    if (stompClient != null) {
        stompClient.disconnect();
    }
    setConnected(false);
}

function sendMessage() {
    var content = $('#message-input').val().trim();
    if (!content) return;

    stompClient.send('/app/send', {}, JSON.stringify({content: content}));
    $('#message-input').val('');
}

function showMessage(msg) {
    var time = msg.sentAtTime || '';
    $('#message-area').append(
        '<div class="mb-1"><strong>' + msg.sender + '</strong> ' +
        '<small class="text-muted">' + time + '</small>: ' +
        msg.content + '</div>'
    );
    var area = $('#message-area');
    area.scrollTop(area[0].scrollHeight);
}

$(function () {
    $('#connect-btn').click(function () { connect(); });
    $('#disconnect-btn').click(function () { disconnect(); });
    $('#send-btn').click(function () { sendMessage(); });
    $('#message-input').keypress(function (e) {
        if (e.which === 13) { sendMessage(); }
    });
});
