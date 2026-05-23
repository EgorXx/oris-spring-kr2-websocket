<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Messages</title>
    <link rel="stylesheet" type="text/css" href="/webjars/bootstrap/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2>My Messages</h2>

    <#list messages as msg>
        <div class="card mb-2">
            <div class="card-body d-flex justify-content-between align-items-center">
                <div>
                    <small class="text-muted">${msg.sentAtDateTime}</small>
                    <p class="mb-0">${msg.content}</p>
                </div>
                <form action="/chat/${msg.id}/delete" method="post" style="display:inline;">
                    <button type="submit" class="btn btn-danger btn-sm">Delete</button>
                </form>
            </div>
        </div>
    <#else>
        <p class="text-muted">You have no messages yet.</p>
    </#list>

    <div class="mt-3">
        <a href="/chat" class="btn btn-primary">Back to Chat</a>
    </div>
</div>
</body>
</html>
