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
    <div class="class" id="class-${classInstance.class_id}">
        <h2>${classInstance.name}</h2>
        <button id="delete-${classInstance.class_id}" class="delete-class-button" onclick="deleteClass(this.parentNode)">Delete Class</button>
        <ul id="list-${classInstance.class_id}">
            ${createStudentList(classInstance)}
        </ul>
        <form id="add-${classInstance.class_id}">
        <input type="text" id="new-${classInstance.class_id}-student" placeholder="Add new student">
        <button type="button">Add Student</button>
        </form>
    </div>
        
    `
}

function createStudentList(classInstance) {
    return classInstance.students.map(student => {
        return `
        <li>${student.firstName} ${student.lastName}
            <button class="delete-button" onclick="deleteStudent(this.parentNode)">Delete</button>
        </li>
        `
    }).join("\n") || "no data";

}
function createClassesTable() {
    const parent = document.getElementsByClassName('class-list')[0];
    parent.innerHTML = classes.map(classInstance => createClassRow(classInstance)).join("\n") || "no data";
}

function addStudent(subject) {
    var inputId = 'new-' + subject + '-student';
    var listId = subject + '-students';
    var inputElement = document.getElementById(inputId);
    var newListElement = document.createElement('li');
    newListElement.textContent = inputElement.value;
    if (inputElement.value.trim() !== '') {
        var deleteBtn = document.createElement('button');
        deleteBtn.textContent = 'Delete';
        deleteBtn.className = 'delete-button';
        deleteBtn.onclick = deleteStudent;
        newListElement.appendChild(deleteBtn);
        document.getElementById(listId).appendChild(newListElement);
        inputElement.value = ''; // Clear input field after adding
    }
}

function deleteStudent(event) {
    const studentItem = event.target.parentNode;
    studentItem.parentNode.removeChild(studentItem);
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
function submitNewClass() {
    var className = document.getElementById('newClassName').value.trim();
    if (className !== '') {
        createClass(className);
        document.getElementById('addClassModal').style.display = 'none';
        document.getElementById('newClassName').value = ''; // Clear the input for next use
    } else {
        alert('Please enter a valid class name.'); // Consider in-modal feedback instead of alert
    }
}

function createClass(className) {
    var newClassDiv = document.createElement('div');
    newClassDiv.className = 'class';
    var newClassHeader = document.createElement('h2');
    newClassHeader.textContent = className;
    newClassDiv.appendChild(newClassHeader);

    var deleteClassButton = document.createElement('button');
    deleteClassButton.textContent = 'Delete Class';
    deleteClassButton.className = 'delete-class-button';
    deleteClassButton.onclick = function () {
        newClassDiv.parentNode.removeChild(newClassDiv);
    };
    newClassDiv.appendChild(deleteClassButton);

    var newStudentList = document.createElement('ul');
    newStudentList.id = className.toLowerCase().replace(/\s+/g, '-') + '-students';
    newClassDiv.appendChild(newStudentList);

    var newStudentInput = document.createElement('input');
    newStudentInput.type = 'text';
    newStudentInput.placeholder = 'Add new student';
    newClassDiv.appendChild(newStudentInput);

    var addStudentButton = document.createElement('button');
    addStudentButton.textContent = 'Add Student';
    addStudentButton.onclick = function () {
        addStudentToNewClass(newStudentInput, newStudentList);
    };
    newClassDiv.appendChild(addStudentButton);

    document.querySelector('.class-list').appendChild(newClassDiv);
    updateClassVisibility();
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
function deleteClass(classElement) {
    classElement.parentNode.removeChild(classElement);
    updateClassVisibility(); // Call to update after deletion
}

// Logout functionality
document.getElementById('logout').addEventListener('click', function (event) {
    sessionStorage.removeItem('token');
    window.location.href = 'http://localhost:8080/somtoday/login.html';
});