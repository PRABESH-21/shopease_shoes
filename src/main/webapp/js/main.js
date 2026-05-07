document.addEventListener("DOMContentLoaded", function () {
    const quantityInputs = document.querySelectorAll('input[type="number"]');

    quantityInputs.forEach(function (input) {
        input.addEventListener("change", function () {
            if (parseInt(input.value) < 1 || isNaN(parseInt(input.value))) {
                input.value = 1;
            }
        });
    });

    const deleteLinks = document.querySelectorAll('a[href*="deleteProduct"]');

    deleteLinks.forEach(function (link) {
        link.addEventListener("click", function (event) {
            const confirmed = confirm("Are you sure you want to delete this product?");
            if (!confirmed) {
                event.preventDefault();
            }
        });
    });
});
function togglePassword() {
    const input = document.getElementById("password");
    const icon = document.querySelector(".toggle-password");

    if (input.type === "password") {
        input.type = "text";
        icon.textContent = "🙈"; // change icon
    } else {
        input.type = "password";
        icon.textContent = "👁";
    }
}