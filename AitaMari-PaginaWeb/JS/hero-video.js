// Load YouTube IFrame API
const tag = document.createElement('script');
tag.src = "https://www.youtube.com/iframe_api";
document.head.appendChild(tag);

let reproductor;
let estaSilenciado = true;

const START_TIME = 37;
const END_TIME = 113;

// Called automatically by YouTube API
function onYouTubeIframeAPIReady() {
    reproductor = new YT.Player('reproductor-youtube', {
        videoId: 'N0tvR52DNJo',
        playerVars: {
            autoplay: 1,
            controls: 0,
            start: START_TIME,
            mute: 1,
            modestbranding: 1,
            playsinline: 1
        },
        events: {
            onReady: onPlayerReady
        }
    });
}

function onPlayerReady(event) {
    event.target.playVideo();

    setInterval(() => {
        if (!reproductor || !reproductor.getCurrentTime) return;

        const currentTime = reproductor.getCurrentTime();
        if (currentTime >= END_TIME) {
            reproductor.seekTo(START_TIME);
        }
    }, 500);
}

// Sound toggle (used by HTML button)
function alternarSonido() {
    if (!reproductor) return;

    const icon = document.querySelector("#boton-activar-sonido i");

    if (estaSilenciado) {
        reproductor.unMute();
        icon.className = "bi bi-volume-up-fill";
    } else {
        reproductor.mute();
        icon.className = "bi bi-volume-mute-fill";
    }

    estaSilenciado = !estaSilenciado;
}
