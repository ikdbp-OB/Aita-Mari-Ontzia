document.addEventListener("DOMContentLoaded", function () {

    const chatToggle = document.getElementById("chat-toggle");
    const chatWindow = document.getElementById("chat-window");
    const closeChat = document.getElementById("close-chat");

    const messagesEl = document.getElementById("messages");
    const inputEl = document.getElementById("input");
    const sendBtn = document.getElementById("send");

    chatToggle.addEventListener("click", function () {
        chatWindow.style.display = "flex";
    });

    closeChat.addEventListener("click", function () {
        chatWindow.style.display = "none";
    });

    function appendMessage(text, who = "bot") {
        const div = document.createElement("div");
        div.className = "msg " + who;
        div.textContent = text;
        messagesEl.appendChild(div);
        messagesEl.scrollTop = messagesEl.scrollHeight;
    }

    function botResponse(text) {
        text = text.toLowerCase();

        if (!text) return "No escribiste nada. ¿en qué puedo ayudarte?";
        if (/(hola|buenos días|buenas|hey|hi)/.test(text)) return "¡Hola! Soy tu chat bot para ayudarte en esta travesía. ¿qué quieres probar hoy?";
        if (/(contacto|telefono|llamar|llamada|hablar|correo)/.test(text)) return "Si quieres contactar con alguno de nuestros trabajadores puedes llamar al +34 947 867 987, al correo AitaMari@gmail.com o accediendo a nuestra página de contacto.";
        if (/(donación|donacion|donar|realizar donacion|realizar donación)/.test(text)) return "Quieres realizar una donación perfecto"
        if (/(adiós|hasta luego|chao|nos vemos)/.test(text)) return "Hasta luego 👋. Si quieres seguir probando, escríbeme otra cosa.";
        if (/(cómo estás|como estas|qué tal)/.test(text)) return "Estoy bien, gracias. ¿y tú?";
        if (/(ayuda|qué puedes hacer|que puedes hacer)/.test(text)) return "Puedo responder saludos, despedidas, y buscar palabras clave como 'tiempo' o 'fecha'. También puedo conectarme a una API real más adelante.";
        if (/(hora|qué hora|hora es|tiempo|time|qué hora es)/.test(text)) {
            const now = new Date();
            return "La hora local es: " + now.toLocaleTimeString();
        }
        if (/(fecha|qué día|día es|date|día)/.test(text)) {
            const now = new Date();
            return "Hoy es: " + now.toLocaleDateString();
        }

        // respuesta por defecto con "fallback"
        return "Lo siento, no entendí eso. Prueba: 'hola', 'ayuda', 'hora', 'fecha' o 'adiós'.";
    }

    function send() {
        const text = inputEl.value.trim();
        if (!text) return;

        appendMessage(text, "user");
        inputEl.value = "";

        setTimeout(() => {
            appendMessage(botResponse(text), "bot");
        }, 300);
    }

    sendBtn.addEventListener("click", send);
    inputEl.addEventListener("keydown", function (e) {
        if (e.key === "Enter") send();
    });

});