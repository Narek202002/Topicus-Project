let lessons = {};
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
const classId = new URLSearchParams(window.location.search).get('classId');
// Fetch lessons from the server
fetch('http://localhost:8080/somtoday/api/lessons/' + classId, {
    method: 'GET',
    headers: {
        'Authorization': 'Bearer ' + sessionStorage.getItem('token')
    }
}).then(response => {
    if (response.ok) {
        return response.json();
    } else {
        console.log('Error fetching lessons');
    }
}).then(data => {
    lessons = data;
    createLessonTable();
})
// Show the Add Lesson modal
function showAddLessonModal() {
    document.getElementById('addLessonModal').style.display = 'block';
}

// Close modal general function
function closeModal(modalId) {
    document.getElementById(modalId).style.display = 'none';
}

function createLessonTable() {
const table = document.getElementById('lessonBody');
table.innerHTML = lessons.map(lesson => createLessonRow(lesson)).join('\n') || 'No lessons found';
}

function createLessonRow(lesson) {
    return `
    <tr>
    <td>${new Date(lesson.date).toLocaleDateString()}</td>
    <td>${lesson.start_time}</td>
    <td>${lesson.duration}</td>
    <td><button class="delete" onclick="deleteLesson(${lesson.id})">Delete</button></td>
    </tr>
    `
}

// Add a new lesson to the table
function addLesson() {

}

document.getElementById('addLesson').addEventListener('submit', function (event) {
    event.preventDefault();
    const date = document.getElementById('lessonDate').value;
    const time = document.getElementById('lessonTime').value;
    const duration = document.getElementById('lessonDuration').value;

    if (date && time && duration) {
        fetch('http://localhost:8080/somtoday/api/lessons', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                Authorization: 'Bearer ' + sessionStorage.getItem('token')
            }, body : JSON.stringify(({class_id : classId, date : date, start_time : time + ":00", duration : duration}))
        }).then(response => {
            if (response.ok) {
                return response.json();
            } else {
                alert('Lesson could not be added');
            }
        }).then(data => {
            lessons.add(data);
            location.reload();
        })
        const table = document.getElementById('lessonsTable').getElementsByTagName('tbody')[0];
        const newRow = table.insertRow(table.rows.length);
        const cell1 = newRow.insertCell(0);
        const cell2 = newRow.insertCell(1);
        const cell3 = newRow.insertCell(2);

        cell1.textContent = `${date}`;
        cell2.textContent = `${time}`;
        cell3.textContent = `${duration}`;

        closeModal('addLessonModal'); // Close the modal after adding
        // Clear the input fields
        document.getElementById('lessonDate').value = '';
        document.getElementById('lessonTime').value = '';
        document.getElementById('lessonHomework').value = '';
    } else {
        alert("Please fill in both the date and time fields.");
    }
})


// Add event listeners for modal close behavior
window.onclick = function(event) {
    if (event.target.className === 'modal') {
        event.target.style.display = 'none';
    }
}
document.getElementById('logout').addEventListener('click', function (event) {
    sessionStorage.removeItem('token');
    window.location.href = 'http://localhost:8080/somtoday/login.html';
});

function deleteLesson(lessonId) {
    fetch('http://localhost:8080/somtoday/api/lessons/' + lessonId, {
        method: 'DELETE',
        headers: {
            Authorization: 'Bearer ' + sessionStorage.getItem('token')
        }}).then(response => {
            if (response.ok) {
                location.reload();
                return response;
            } else {
                alert('Lesson could not be deleted');
            }
        });
    }