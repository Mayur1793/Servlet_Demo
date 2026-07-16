window.onload=function(){

    loadEmployees();

}

function loadEmployees(){

fetch("viewEmployee")

.then(response=>response.json())

.then(data=>{

let table="";

data.forEach((emp, i)=>{

table+=`

<tr>

<td>${i+1}</td>

<td>${emp.emp_name}</td>

<td>${emp.email}</td>

<td>${emp.mobile}</td>

<td>${emp.department}</td>

<td>${emp.salary}</td>
<td>

     <i class="fa-solid fa-pen-to-square edit-icon"
        onclick="editEmployee(${emp.emp_id})"></i>

     <i class="fa-solid fa-trash delete-icon"
        onclick="deleteEmployee(${emp.emp_id})"></i>

 </td>

</tr>

`;

});

document.getElementById("employeeTable").innerHTML=table;

})

.catch(error=>{

showError("Unable to load employees");

});

}

window.onload = function () {

    loadEmployees();

	const modal = document.getElementById("popup");
	const frame = document.getElementById("popupFrame");

	document.getElementById("openPopup").onclick = function () {

	    frame.src = "addEmployee.jsp";

	    modal.style.display = "block";
	};

    document.querySelector(".close").onclick = function () {
        modal.style.display = "none";
		frame.src = ""; 
		loadEmployees();
    };

    window.onclick = function (e) {
        if (e.target == modal) {
            modal.style.display = "none";
			frame.src = ""; 
			loadEmployees();
        }
    };
};

function editEmployee(empId) {

    const modal = document.getElementById("popup");
    const frame = document.getElementById("popupFrame");

    frame.src = "editEmployee.jsp?id=" + empId;

    modal.style.display = "block";
}

function deleteEmployee(id) {

    if (!confirm("Are you sure you want to delete this employee?")) {
        return;
    }

    fetch("deleteEmployee?id=" + id, {

        method: "GET"

    })
    .then(response => response.text())
    .then(data => {

        if (data.trim() === "Success") {

            showSuccess("Employee Deleted Successfully");

            loadEmployees();

        } else {

            showError("Unable to delete employee");

        }

    })
    .catch(error => {

        showError("Server Error");

    });

}