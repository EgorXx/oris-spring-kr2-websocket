<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Public Chat History</title>
    <link rel="stylesheet" type="text/css" href="/webjars/bootstrap/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2>Public Chat History</h2>

    <div class="card">
        <div class="card-body" style="height: 500px; overflow-y: scroll;">
            <#list messages as msg>
                <div class="mb-1">
                    <strong>${msg.sender}</strong>
                    <small class="text-muted">${msg.sentAtDateTime}</small>:
                    ${msg.content}
                </div>
            <#else>
                <p class="text-muted">No messages yet.</p>
            </#list>
        </div>
    </div>

    <div class="mt-3">
        <a href="/index" class="btn btn-outline-primary">Back to Home</a>
    </div>
</div>
</body>
</html>
