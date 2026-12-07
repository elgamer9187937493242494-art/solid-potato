const inputsText = document.querySelectorAll('.input-text');

inputsText.forEach(i => {
    i.addEventListener('input',() => {
        i.style.height = "auto";
        i.style.height = i.scrollHeight + "px";
    })
});

