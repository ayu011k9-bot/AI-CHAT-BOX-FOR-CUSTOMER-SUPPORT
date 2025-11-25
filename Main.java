// =============================
// FULL WORKING AI CHATBOT (1 FILE)
// Java + HTML + JS integrated
// ChatGPT-style UI + dark theme
// Run with:  javac ChatBotApp.java
//            java ChatBotApp
// Then open: http://localhost:4567
// =============================

import static spark.Spark.*;
import spark.*;

public class ChatBotApp {

    public static void main(String[] args) {

        port(4567);

        // Serve UI
        get("/", (req, res) -> {
            res.type("text/html");
            return """
<!DOCTYPE html>
<html>
<head>
    <title>ChatGPT Style Chatbot</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            background: #1e1e1e;
            font-family: Arial;
            color: white;
        }

        #container {
            width: 100%;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: #1e1e1e;
        }

        #chatbox {
            width: 450px;
            height: 600px;
            background: #2b2b2b;
            border-radius: 12px;
            box-shadow: 0 0 15px #000;
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        #messages {
            flex: 1;
            padding: 15px;
            overflow-y: auto;
        }

        .msg {
            margin-bottom: 15px;
            line-height: 1.4em;
        }

        .you {
            color: #4ea1ff;
        }

        .ai {
            color: #00ffae;
        }

        #inputArea {
            display: flex;
            padding: 10px;
            background: #222;
        }

        #input {
            flex: 1;
            padding: 12px;
            border: none;
            border-radius: 6px;
            background: #333;
            color: white;
        }

        #send {
            margin-left: 10px;
            padding: 12px 20px;
            background: #00c896;
            border: none;
            border-radius: 6px;
            color: black;
            font-weight: bold;
            cursor: pointer;
        }

        #send:hover {
            background: #00e6ae;
        }
    </style>
</head>
<body>

<div id="container">
    <div id="chatbox">
        <div id="messages"></div>

        <div id="inputArea">
            <input type="text" id="input" placeholder="Type your message...">
            <button id="send">Send</button>
        </div>
    </div>
</div>

<script>
document.getElementById("send").onclick = sendMsg;
document.getElementById("input").addEventListener("keypress", function(e){
    if(e.key === "Enter") sendMsg();
});

function sendMsg() {
    const inputBox = document.getElementById("input");
    const text = inputBox.value.trim();
    if(!text) return;

    addMessage("You", text);

    fetch("/chat", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ message: text })
    })
    .then(res => res.text())
    .then(reply => {
        addMessage("AI", reply);
    });

    inputBox.value = "";
}

function addMessage(sender, msg) {
    const box = document.getElementById("messages");
    box.innerHTML += `<div class='msg ${sender==="You"?"you":"ai"}'>
                        <b>${sender}:</b> ${msg}
                      </div>`;
    box.scrollTop = box.scrollHeight;
}
</script>

</body>
</html>
""";
        });

        // Chat backend
        post("/chat", (req, res) -> {
            String body = req.body().toLowerCase();
            String reply;

            if (body.contains("hello") || body.contains("hi")) {
                reply = "Hello! How can I help you today?";
            } else if (body.contains("name")) {
                reply = "I am your upgraded ChatGPT-style Java chatbot!";
            } else if (body.contains("how are you")) {
                reply = "I'm doing great — thanks for asking!";
            } else {
                reply = "Hmm... I didn’t understand that. Try something else!";
            }

            return reply;
        });
    }
}
