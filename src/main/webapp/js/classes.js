let classes = {};
window.onload = function () {
    let token = sessionStorage.getItem('token');
    fetch('http://localhost:8080/somtoday/api/auth/verify', {
        method: 'GET',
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

fetch('http://localhost:8080/somtoday/api/classes', {
    method: 'GET',
    headers: {
        'Authorization': 'Bearer ' + sessionStorage.getItem('token')
    }
}).then(response => response.json()).then(data => {
    classes = data;
    createClassesTable();
}).catch(error => {
    console.error('Error:', error);

});

function createClassRow(classInstance) {
    return `
    <div class="class" id="class-${classInstance.id}">
        <h2>${classInstance.name}</h2>
        <button onclick="navigateToHomework(${classInstance.id})" class="homework-button-${classInstance.id}">Homework</button>
        <button onclick="navigateToLessons(${classInstance.id})" class="lessons-button-${classInstance.id}">Lessons</button>
        <button id="delete-${classInstance.id}" class="delete-class-button" onclick="deleteClass(${classInstance.id}, this.parentNode)">Delete Class</button>
        <ul id="list-${classInstance.id}">
            ${createStudentList(classInstance)}
        </ul>
        <form id="add-${classInstance.id}">
        <input type="text" id="new-${classInstance.id}-student" placeholder="Add new student">
        <button type="button" onclick="addStudent(${classInstance.id})">Add Student</button>
        </form>
    </div>
        
    `
}
function navigateToLessons(classId) {
    window.location.href = 'lessons.html?classId=' + classId;
}

function navigateToHomework(classId) {
    window.location.href = 'teacher-homework.html?classId=' + classId;
}

function createStudentList(classInstance) {
    if (!classInstance.students) {
        return 'no data';
    } else {
        return classInstance.students.map(student => {
            return `
        <li>${student.firstName} ${student.lastName}
            <button class="delete-button" onclick="deleteStudent(${classInstance.id}, ${student.id})">Delete</button>
        </li>
        `
        }).join("\n") || "no data";
    }

}

function createClassesTable() {
    const parent = document.getElementsByClassName('class-list')[0];
    parent.innerHTML = classes.map(classInstance => createClassRow(classInstance)).join("\n") || "no data";
}

function addStudent(id) {
    const studentName = document.getElementById('new-' + id + '-student').value;
    const firstName = studentName.split(' ')[0];
    const lastName = studentName.split(' ')[1];
    fetch('http://localhost:8080/somtoday/api/classes/' + id + '/students', {
        method: 'POST',
        headers: {
            Authorization: 'Bearer ' + sessionStorage.getItem('token'),
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({firstName: firstName, lastName: lastName})
        }).then(response => {
            if (response.ok) {
                return response.json();
            } else {
                alert('Student could not be added');
            }
        }).then(data => {
            location.reload();
    });
}

function deleteStudent(classId, studentId) {
    fetch('http://localhost:8080/somtoday/api/classes/' + classId + '/students/' + studentId, {
        method: 'DELETE',
        headers: {
            Authorization: 'Bearer ' + sessionStorage.getItem('token')
        },
    }).then(response => {
        if (response.ok) {
            location.reload();
            return response;
        } else {
            alert('Student could not be deleted');
        }
    });
}

// Open the add class modal
function addClass() {
    document.getElementById('addClassModal').style.display = 'block';
    document.getElementsByClassName('close')[0].onclick = function () {
        document.getElementById('addClassModal').style.display = 'none';
    }
    window.onclick = function (event) {
        if (event.target == document.getElementById('addClassModal')) {
            document.getElementById('addClassModal').style.display = 'none';
        }
    }
}

// Handle the submission of the new class name
// function submitNewClass() {
//     var className = document.getElementById('newClassName').value.trim();
//     if (className !== '') {
//         createClass(className);
//         document.getElementById('addClassModal').style.display = 'none';
//         document.getElementById('newClassName').value = ''; // Clear the input for next use
//     } else {
//         alert('Please enter a valid class name.'); // Consider in-modal feedback instead of alert
//     }
// }

function createClass(className) {
    fetch('http://localhost:8080/somtoday/api/classes', {
        method: 'POST',
        headers: {
            'Authorization': 'Bearer ' + sessionStorage.getItem('token'),
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({name: className})
    }).then(response => {
        if (response.ok) {
            return response.json();
        } else {
            alert('Class could not be added');
        }
    }).then(data => {
        classes.push(data);
        createClassesTable();
    })
}

function addStudentToNewClass(inputElement, listElement) {
    if (inputElement.value.trim() !== '') {
        var newListElement = document.createElement('li');
        newListElement.textContent = inputElement.value;
        var deleteBtn = document.createElement('button');
        deleteBtn.textContent = 'Delete';
        deleteBtn.className = 'delete-button';
        deleteBtn.onclick = deleteStudent;
        newListElement.appendChild(deleteBtn);
        listElement.appendChild(newListElement);
        inputElement.value = ''; // Clear input field after adding
    }
}

// Show message if no classes exist or hide message if classes exist
function updateClassVisibility() {
    var classes = document.querySelectorAll('.class');
    var msg = document.getElementById('noClassesMsg');
    if (classes.length > 0) {
        msg.style.display = 'none'; // Hide message if classes exist
    } else {
        msg.style.display = 'block'; // Show message if no classes exist
    }
}

// Update visibility of classes on page load
document.addEventListener('DOMContentLoaded', function () {
    updateClassVisibility();
});

// Delete class functionality
function deleteClass(id, classElement) {
    fetch('http://localhost:8080/somtoday/api/classes/' + id, {
        method: 'DELETE',
        headers: {
            'Authorization': 'Bearer ' + sessionStorage.getItem('token')
        }
    }).then(response => {
        if (response.ok) {
            return response;
        } else {
            alert('Class could not be deleted');
        }
    }).then(data => {
        const index = classes.findIndex(classInstance => classInstance.id === id);
        if (index !== -1) {
            classes.splice(index, 1);
        }
        classElement.remove();
        createClassesTable() // Call to update after deletion
    })

}

// Logout functionality
document.getElementById('logout').addEventListener('click', function (event) {
    sessionStorage.removeItem('token');
    window.location.href = 'http://localhost:8080/somtoday/login.html';
});

document.getElementById('newClassForm').addEventListener('submit', function (event) {
    event.preventDefault();
    createClass(document.getElementById('newClassName').value);
})

