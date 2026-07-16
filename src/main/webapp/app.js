function login() {

    let username = document.getElementById("username").value;
    let password = document.getElementById("password").value;

    fetch("LoginServlet", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: "username=" + encodeURIComponent(username) +
              "&password=" + encodeURIComponent(password)
    })
    .then(response => response.text())
    .then(data => {
        document.getElementById("result").innerHTML = data;
    });
}