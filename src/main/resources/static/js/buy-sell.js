document.addEventListener("DOMContentLoaded", () => {
    const options = document.querySelectorAll(".option[data-section]");
    const tabs = document.querySelectorAll(".tab");

    function selectTab(selectedTab) {
        options.forEach(option => {
            option.classList.toggle(
                "active",
                option.dataset.section === selectedTab
            );
        });

        tabs.forEach(tab => {
            tab.classList.toggle("hide", tab.id !== selectedTab);
        });
    }

    options.forEach(option => {
        option.addEventListener("click", () => {
            selectTab(option.dataset.section);
        });
    });

    const params = new URLSearchParams(window.location.search);
    const initialTab = params.get("tab");

    selectTab(
        document.getElementById(initialTab) ? initialTab : "kart"
    );
});