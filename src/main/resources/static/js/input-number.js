const inputsNumber = document.querySelectorAll('.input-number');

inputsNumber.forEach(container => {
    const input = container.querySelector('input[type="number"]');
    const minus = container.querySelector('.minus');
    const plus = container.querySelector('.plus');

    if (!input || !minus || !plus || input.readOnly) return;

    if (container.tagName === 'FORM') {
        input.addEventListener('change', () => {
            if (input.value === "" || Number(input.value) < 1) {
                input.value = 1;
            }

            container.requestSubmit();
        });
    }

    minus.addEventListener('click', () => {
        input.stepDown();
        input.dispatchEvent(new Event('change', { bubbles: true }));
    });

    plus.addEventListener('click', () => {
        input.stepUp();
        input.dispatchEvent(new Event('change', { bubbles: true }));
    });
});