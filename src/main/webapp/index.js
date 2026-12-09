const form = document.getElementById("shortener-form");
const statusText = document.getElementById("status");

form.addEventListener("submit", async function (event) {
    event.preventDefault();
    statusText.textContent = "Wird gespeichert …";

    const formData = new FormData(form);
    const endpoint = new URL(form.action);
    endpoint.searchParams.set("url", formData.get("url"));
    endpoint.searchParams.set("name", formData.get("name") ?? "");

    try {
        const response = await fetch(endpoint, { method: "POST" });

        if (response.ok) {
            statusText.textContent = "Kurzlink wurde erstellt.";
        } else {
            statusText.textContent = "Speichern fehlgeschlagen (HTTP " + response.status + ").";
        }
    } catch (error) {
        statusText.textContent = "Server konnte nicht erreicht werden.";
        console.error(error);
    }
});