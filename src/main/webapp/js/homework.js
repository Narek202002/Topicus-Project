let homeworkItems = {};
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
        if (data.role !== 'student') {
            console.log('Unauthorized user, redirecting to login page');
            window.location.href = 'http://localhost:8080/somtoday/login.html';
        }
    }).catch(error => {
        console.error('Error:', error);
        alert('Error: ' + error.message);
        window.location.href = 'http://localhost:8080/somtoday/login.html'
    });
}

fetch('http://localhost:8080/somtoday/api/homework', {
    method: 'GET',
    headers: {
        'Authorization': 'Bearer ' + sessionStorage.getItem('token')
    }
}).then(response => response.json()).then(data => {
    homeworkItems = data;
    createHomeworkTable();
}).catch(error => {
    console.error('Error:', error);
});
document.addEventListener('DOMContentLoaded', function () {
    checkCheckboxes();
    sortAndFilterTable();
});

function checkCheckboxes() {
    const rows = document.querySelectorAll('.content tbody tr');
    rows.forEach(row => {
        const status = row.querySelector('.status').textContent.trim();
        const checkbox = row.querySelector('.status-toggle');
        if (status.toLowerCase() === 'done') {
            checkbox.checked = true;
        }
    });
}

document.getElementById('filter').addEventListener('change', sortAndFilterTable);

function sortAndFilterTable() {
    var value = document.getElementById('filter').value;
    var rows = document.querySelectorAll('.content tbody tr');
    var tableRows = Array.from(rows);

    // Sort rows by date
    tableRows.sort(function (a, b) {
        var dateA = a.cells[1].textContent.trim().split('-');
        var dateB = b.cells[1].textContent.trim().split('-');
        dateA = new Date(dateA[2], dateA[1] - 1, dateA[0]);
        dateB = new Date(dateB[2], dateB[1] - 1, dateB[0]);
        return dateA - dateB;
    });

    // Apply sorting
    const tbody = document.querySelector('.content tbody');
    tbody.innerHTML = '';
    tableRows.forEach(row => tbody.appendChild(row)); // Append sorted rows

    // Filter by showing/hiding rows instead of removing them
    if (value === 'all') {
        tableRows.forEach(row => row.style.display = ''); // Show all rows
    } else {
        const isComplete = value === 'complete';
        tableRows.forEach(row => {
            const status = row.querySelector('.status').textContent.trim().toLowerCase();
            if ((isComplete && status === 'done') || (!isComplete && status !== 'done')) {
                row.style.display = ''; // Show row
            } else {
                row.style.display = 'none'; // Hide row
            }
        });
    }
}


document.querySelectorAll('.status-toggle').forEach(checkbox => {
    checkbox.addEventListener('change', function () {
        var statusSpan = this.closest('tr').querySelector('.status');

        if (this.checked) {
            statusSpan.textContent = 'Done';
            statusSpan.classList.remove('pending', 'overdue');
            statusSpan.classList.add('done');
        } else {
            statusSpan.textContent = 'Pending';
            statusSpan.classList.remove('done');
            statusSpan.classList.add('pending');
        }
    });
});

// Retrieve modals
const detailModal = document.getElementById("detailsModal");
const calendarModal = document.getElementById('calendarModal');
const cutModal = document.getElementById('cutModal');
// Retrieve close buttons
var spans = document.querySelectorAll(".close"); // Using a general class for all close buttons

// Event listeners for modal close buttons
spans.forEach(span => {
    span.onclick = function () {
        span.closest('.modal').style.display = "none";
    }
});

// Retrieve action buttons
var btnDetails = document.querySelectorAll('.button-details');
var btnCalendar = document.querySelectorAll('.button-img');

// Add event listeners for modal open buttons
btnDetails.forEach(button => {
    button.addEventListener('click', function () {
        detailModal.style.display = "block";
    });
});

// btnCalendar.forEach(button => {
//     button.addEventListener('click', function () {
//         calendarModal.style.display = "block";
//     });
// });

function addToCalendar(id, studentHomeworkId) {
    calendarModal.style.display = "block";
    document.getElementById('calendarForm').addEventListener('submit', function (event) {
        event.preventDefault(); // Prevent the default form submission
        let day = document.getElementById('calendarDay').value;
        let time = document.getElementById('calendarTime').value;
        fetch(`http://localhost:8080/somtoday/api/homework/calendar`, {
            method: 'PUT',
            headers: {
                Authorization: 'Bearer ' + sessionStorage.getItem('token'),
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                studentHomeworkId: studentHomeworkId,
                id: id,
                date: day,
                time: time + ":00"
            })
        }).then(response => {
            if (response.ok) {
                document.getElementById('calendarModal').style.display = "none";
                alert('Homework added to Calendar!');
                return response.json();
            } else {
                alert('Something went wrong. Please try again.')
            }

        })
        console.log('Day:', day, 'Time:', time);// For debugging: log to console or send to server
        // Close the modal after submission
        document.getElementById('calendarModal').style.display = "none";

    });

}

function removeFromCalendar(studentHomeworkId) {
    fetch(`http://localhost:8080/somtoday/api/homework/calendar/${studentHomeworkId}`, {
        method: 'DELETE',
        headers: {
            Authorization: 'Bearer ' + sessionStorage.getItem('token')
        }
    }).then(response => {
        if (response.ok) {
            alert('Homework removed from Calendar!');
            location.reload();
            return response.json();
        } else {
            alert('Something went wrong. Please try again.')
        }
    }).catch(
        error => {
            console.error('Error:', error);
        }
    )
}

// Close modals by clicking outside
window.onclick = function (event) {
    if (event.target.classList.contains('modal')) {
        event.target.style.display = "none";
    }
}

document.getElementById('logout').addEventListener('click', function () {
    sessionStorage.removeItem('token');
    window.location.href = 'http://localhost:8080/somtoday/login.html';
});

function createHomeworkTable() {
    const tableParent = document.getElementById('homeworkBody');
    tableParent.innerHTML = homeworkItems.map(homework => createHomeworkRow(homework)).join("\n")
        || "no data";
}

function createHomeworkRow(homework) {
    return `
    <tr id=${homework.id}>
        <td>${homework.class_name}</td>
        <td>${homework.description}</td>
        <td>${new Date(homework.due_date).toLocaleDateString()}</td>
        <td>${homework.time_indication}h</td>
        <td><span class="status ${homework.status}">${homework.status}</span>
            ${displayCheckbox(homework.status, homework.studentHomeworkId)}
            </td>
        <td>
            ${CalendarButton(homework.id, homework.addedToCalendar, homework.studentHomeworkId)}
            
            ${cutButton(homework.is_cuttable, homework.id, homework.time_indication)}
        </td>
    </tr>`;
}
function CalendarButton(id, addedToCalendar, studentHomeworkId) {
    if (addedToCalendar) {
        return `<button onclick="removeFromCalendar(${studentHomeworkId})" class="calendar-button">Remove from Calendar</button>`;
    } else {
        return `<button onclick="addToCalendar(${id}, ${studentHomeworkId})" >Add to Calendar</button>`;
    }
}
function displayCheckbox(status, studentHomeworkId) {
    if (status.toLowerCase() === 'done') {
        return ``;
    } else {
        return `<input type="checkbox" onclick="completeHomework(${studentHomeworkId})" class="status-toggle" name="${status}">`
    }
}

function cutButton(isCuttable, id, time_indication) {
    console.log(isCuttable)
    if (isCuttable) {
        return `<button onclick="cutHomework(${id}, ${time_indication})" class="cut-button">Cut</button>`;
    } else {
        return ``;
    }
}

function completeHomework(id) {
    fetch(`http://localhost:8080/somtoday/api/homework/${id}`, {
        method: 'PUT',
        headers: {
            'Authorization': 'Bearer ' + sessionStorage.getItem('token'),
            'Content-Type': 'application/json'
        }
    }).catch(error => {
        console.error('Error:', error);
    }).then(() => {
        location.reload();
    });
}

function showDetails(details) {
    let modal = document.getElementById('detailsModal');
    let detailsText = document.getElementById('detailsText');
    detailsText.innerHTML = details; // Update the text inside the modal
    modal.style.display = 'block'; // Display the modal
}

document.querySelectorAll('.close').forEach(span => {
    span.addEventListener('click', function () {
        this.closest('.modal').style.display = "none";
    });
});

window.onclick = function (event) {
    if (event.target.classList.contains('modal')) {
        event.target.style.display = "none";
    }
}

// Cut homework
function cutHomework(HomeworkId, time_indication) {
    cutModal.style.display = "block";
    document.getElementById('cutForm').addEventListener('submit', function (event) {
        event.preventDefault();
        let partitions = parseInt(document.getElementById('cutSelect').value);
        if (partitions > time_indication) {
            alert('The number of partitions must be at least 2 and greater than the time indication of the homework. Please try again.');
            return;
        }
        fetch(`http://localhost:8080/somtoday/api/homework/split`, {
            method: 'POST',
            headers: {
                Authorization: 'Bearer ' + sessionStorage.getItem('token'),
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                id: HomeworkId,
                partitions: partitions
            })
        }).then(response => {
            if (response.ok) {
                alert('Homework cut successfully!');
                location.reload();
                return response.json();
            } else {
                alert('Something went wrong. Please try again.')
            }
        }).catch(
            error => {
                console.error('Error:', error);
            }
        )
    });
}