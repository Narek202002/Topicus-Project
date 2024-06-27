// Get the modal
var modal = document.getElementById("addHomeworkModal");

// Get the button that opens the modal
var btn = document.getElementById("addHomeworkBtn");

// Get the <span> element that closes the modal
var span = document.getElementsByClassName("close")[0];
const classId = new URLSearchParams(window.location.search).get('classId');

// When the user clicks the button, open the modal
btn.onclick = function() {
    modal.style.display = "block";
}

// When the user clicks on <span> (x), close the modal
span.onclick = function() {
    modal.style.display = "none";
}

// When the user clicks anywhere outside of the modal, close it
window.onclick = function(event) {
    if (event.target == modal) {
        modal.style.display = "none";
    }
}

// document.getElementById("addHomeworkForm").onsubmit = function(event) {
//     event.preventDefault(); // Prevent the form from submitting normally
//
//     // Get form values
//     let dueDate = document.getElementById("dueDate").value;
//     let duration = document.getElementById("duration").value;
//     let description = document.getElementById("description").value;
//
//     // Append the new homework to the table
//     let table = document.getElementById("homeworkBody");
//     let row = table.insertRow(-1);
//     let cell1 = row.insertCell(0);
//     let cell2 = row.insertCell(1);
//     let cell3 = row.insertCell(2);
//     let cell4 = row.insertCell(3);
//
//     cell1.textContent = dueDate;
//     cell2.textContent = duration;
//     cell3.textContent = description;
//     cell4.innerHTML = '<input type="checkbox" name="cuttable">'; // Add this line
//
//     // Clear the form for next input
//     document.getElementById("addHomeworkForm").reset();
//
//     // Close the modal
//     modal.style.display = "none";
// };
// Add event listener for the new add Homework form submission
document.getElementById('addHomeworkForm').addEventListener('submit', function(event) {
    event.preventDefault();
    let dueDate = document.getElementById('dueDate').value;
    let duration = document.getElementById('duration').value;
    let description = document.getElementById('description').value;
    console.log(dueDate, duration, description);
    //Call to API to add the homework to the database
    fetch('http://localhost:8080/somtoday/api/homework/add', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${sessionStorage.getItem('token')}`
        },
        body: JSON.stringify({
            class_id : classId,
            due_date: new Date(dueDate),
            time_indication: duration,
            description: description
        })
    })
    .then(response => {
        if (response.ok) {
            alert("Homework added successfully");
            location.reload()
        } else {
            alert('Homework could not be added');
        }

    }).catch(error => {
        console.error('Error:', error);
    });
});
// Add event listener for the log out button. When clicked, remove the token from the session storage and redirect to the login page
document.getElementById('logout').addEventListener('click', function() {
    sessionStorage.removeItem('token');
    window.location.href = 'http://localhost:8080/somtoday/login.html';
});
