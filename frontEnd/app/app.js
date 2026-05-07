function saveStudent() {

    let name = document.getElementById("name").value;

    let email = document.getElementById("email").value;

    let fatherName = document.getElementById("fatherName").value;

    let phone = document.getElementById("phone").value;

    if(name == "" || email == "" || fatherName == "" || phone == ""){

        alert("Please Fill All Fields");

        return;
    }

    fetch("http://localhost:8080/save", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({

            name: name,
            email: email,
            fatherName: fatherName,
            phone: phone

        })

    })

    .then(response => response.json())

    .then(data => {

        alert("Student Saved Successfully ✅");

        loadStudents();

        clearFields();

    });

}

function loadStudents() {

    fetch("http://localhost:8080/students")

    .then(response => response.json())

    .then(data => {

        let list = document.getElementById("studentList");

        list.innerHTML = "";

        data.forEach(student => {

            let li = document.createElement("li");

            li.innerHTML =
            "Name : " + student.name +
            "<br>Email : " + student.email +
            "<br>Father Name : " + student.fatherName +
            "<br>Phone : " + student.phone;

            list.appendChild(li);

        });

    });

}

function clearFields(){

    document.getElementById("name").value = "";

    document.getElementById("email").value = "";

    document.getElementById("fatherName").value = "";

    document.getElementById("phone").value = "";

}

loadStudents();