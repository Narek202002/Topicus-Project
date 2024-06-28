// Get the modal
let homeworkItems = {};
var modal = document.getElementById("addHomeworkModal");

// Get the button that opens the modal
var btn = document.getElementById("addHomeworkBtn");

// Get the <span> element that closes the modal
var span = document.getElementsByClassName("close")[0];
const classId = new URLSearchParams(window.location.search).get('classId');

// Verify the user is a teacher
window.onload = function () {
    let token = sessionStorage.getItem('token');
    fetch('http://localhost:8080/somtoday/api/auth/verify', {
        method : 'GET',
        headers: {
            'Authorization': 'Bearer ' + token
        }
    }).then(response => {
        if (response.ok) {
            return response.json();
        } else {
            console.log('Unauthorized user, redirecting to login page');
            window.location.href = 'http://localhost:8080/somtoday/login.html';
        }
    }).then(data => {
        if (data.role !== 'teacher') {
            console.log('Unauthorized user, redirecting to login page');
            window.location.href = 'http://localhost:8080/somtoday/login.html';
        }
    }).catch(error => {
        console.error('Error:', error);
        alert('Error: ' + error.message);
        window.location.href = 'http://localhost:8080/somtoday/login.html'
    });
}

// Fetch homework items from the server
fetch('http://localhost:8080/somtoday/api/homework/' + classId, {
    method: 'GET',
    headers: {
        'Authorization': 'Bearer ' + sessionStorage.getItem('token')
    }
    }).then(response => {
        if (response.ok) {
            return response.json();
        } else {
            console.log('Error fetching homework items');
        }
    }).then(data => {
        homeworkItems = data;
        createHomeworkTable();
    })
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

function createHomeworkTable() {
    const table = document.getElementById('homeworkBody');
    table.innerHTML = homeworkItems.map(homework => createHomeworkRow(homework)).join('\n') || 'No homework found';
}

function createHomeworkRow(homework) {
    return `
    <tr id=${homework.id}>
        <td>${new Date(homework.due_date).toLocaleDateString()}</td>
        <td>${homework.time_indication}h</td>
        <td>${homework.description}</td>
        <td><button class="delete" onclick="deleteHomework(${homework.id})">Delete</button></td>
    </tr>
    `;
}

function deleteHomework(id) {
    fetch(`http://localhost:8080/somtoday/api/homework/${id}`, {
        method: 'DELETE',
        headers: {
            'Authorization': 'Bearer ' + sessionStorage.getItem('token')
        }
    }).then(response => {
        if (response.ok) {
            alert('Homework deleted successfully');
            location.reload();
        } else {
            alert('Homework could not be deleted');
        }
    }).catch(error => {
        console.error('Error:', error);
    });
}
// Add event listener for the new add Homework form submission
document.getElementById('addHomeworkForm').addEventListener('submit', function(event) {
    event.preventDefault();
    let dueDate = document.getElementById('dueDate').value;
    let duration = document.getElementById('duration').value;
    let description = document.getElementById('description').value;
    let is_cuttable = document.getElementById('cuttable').checked;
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
            description: description,
            is_cuttable: is_cuttable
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
