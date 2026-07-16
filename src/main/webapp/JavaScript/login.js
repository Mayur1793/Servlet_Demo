document.addEventListener("DOMContentLoaded", function () {

	    const form = document.getElementById("loginForm");

	    form.addEventListener("submit", function (e) {

	        e.preventDefault();

	        const formData = new FormData(form);

	        fetch("login", {
	            method: "POST",
	            body: new URLSearchParams(formData)
	        })
	        .then(response => response.text())
	        .then(data => {

	            console.log("Response:", data);
				const json = JSON.parse(data);
	            if (json.status === "success") {

	                window.location.href = "viewEmployee.jsp";
					showSuccess("Login Successfully");

	            } else {
					showError("Invalid Username or Password"); 
	            }

	        })
	        .catch(error => {
	            console.error(error);
	        });

	    });

	});