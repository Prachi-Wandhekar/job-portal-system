function login(event) {

    event.preventDefault();

    let email = document.getElementById("email").value;
    let password = document.getElementById("password").value;

    fetch("http://localhost:8080/api/users/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            email: email,
            password: password
        })
    })
    .then(response => response.text())   // 🔥 CHANGE HERE (NOT json)
    .then(data => {

        console.log("Response:", data);

        // ❌ LOGIN FAIL
        if (data === "invalid") {
            alert("Invalid login");
            return;
        }

        // ✅ SUCCESS
        alert("Login Success → redirecting...");

        // 🔥 REDIRECT BASED ON BACKEND RESPONSE
        window.location.href = data;

    })
    .catch(error => {
        console.log("ERROR:", error);
    });
}