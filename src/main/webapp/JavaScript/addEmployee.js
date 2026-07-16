window.onload = function () {

    document.getElementById("employeeForm")
    .addEventListener("submit", addEmployee);

}

function addEmployee(event) {

    event.preventDefault();
	let id = document.getElementById("emp_id").value;
    let name = document.getElementById("emp_name").value;
    let email = document.getElementById("email").value;
	let mobile = document.getElementById("mobile").value;
    let department = document.getElementById("department").value;
    let salary = document.getElementById("salary").value;

    fetch("addEmployee", {

        method: "POST",

        headers: {

            "Content-Type":"application/x-www-form-urlencoded"

        },

        body:
		"emp_id=" + encodeURIComponent(id)
        + "&emp_name=" + encodeURIComponent(name)
        + "&email=" + encodeURIComponent(email)
		+ "&mobile=" + encodeURIComponent(mobile)
        + "&department=" + encodeURIComponent(department)
        + "&salary=" + encodeURIComponent(salary)

    })

    .then(response => response.text())

    .then(data => {
		const json = JSON.parse(data);
		console.log("json", json);
			            if (json.status === "success") {

            
			showSuccess("Employee Added Successfully");

            document.getElementById("employeeForm").reset();

        }

        else{

            showError("Employee Not Added");

        }

    });

}