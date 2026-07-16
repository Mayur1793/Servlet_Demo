window.onload=function(){

    let id=new URLSearchParams(window.location.search).get("id");

    loadEmployee(id);

    document.getElementById("editEmployeeForm")
            .addEventListener("submit",updateEmployee);

}

function loadEmployee(id){

fetch("getEmployee?id="+id)

.then(response=>response.json())

.then(emp=>{

document.getElementById("emp_id").value=emp.emp_id;
document.getElementById("emp_name").value=emp.emp_name;
document.getElementById("email").value=emp.email;
document.getElementById("mobile").value=emp.mobile;
document.getElementById("department").value=emp.department;
document.getElementById("salary").value=emp.salary;

});

}

function updateEmployee(event){

event.preventDefault();

let body=

"emp_id="+document.getElementById("emp_id").value
+"&emp_name="+encodeURIComponent(document.getElementById("emp_name").value)
+"&email="+encodeURIComponent(document.getElementById("email").value)
+"&mobile="+encodeURIComponent(document.getElementById("mobile").value)
+"&department="+encodeURIComponent(document.getElementById("department").value)
+"&salary="+encodeURIComponent(document.getElementById("salary").value);

fetch("updateEmployee",{

method:"POST",

headers:{
"Content-Type":"application/x-www-form-urlencoded"
},

body:body

})

.then(response=>response.json())

.then(data=>{

if(data.status=="success"){

showSuccess(data.message);

setTimeout(()=>{

parent.document.querySelector(".close").click();

},800);

}
else{

showError(data.message);

}

});

}