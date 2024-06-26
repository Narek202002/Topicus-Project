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
var detailModal = document.getElementById("detailsModal");
var calendarModal = document.getElementById('calendarModal');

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

btnCalendar.forEach(button => {
    button.addEventListener('click', function () {
        calendarModal.style.display = "block";
    });
});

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
    if (homeworkItems && homeworkItems.length > 0) {
        tableParent.innerHTML = homeworkItems.map(homework => createHomeworkRow(homework)).join('');
        addEventListenersToDetailsButtons(); // Call the function here after rows are created
    } else {
        tableParent.innerHTML = '<tr><td colspan="5" style="text-align: center;">No homework</td></tr>';
    }
}

function addEventListenersToDetailsButtons() {
    document.querySelectorAll('.button-details').forEach(button => {
        button.addEventListener('click', function () {
            detailModal.style.display = "block";
        });
    });
}


function createHomeworkRow(homework) {
    return `
    <tr id=${homework.id}>
    <td>${homework.class_name}</td>
    <td>${new Date(homework.due_date).toLocaleDateString()}</td>
    <td><span class="status ${homework.status}">${homework.status}</span>
    <input onclick="completeHomework(${homework.id})" type="checkbox" class="status-toggle" name="${homework.status}"></td>
    <td>${homework.time_indication}h</td>
    <td><button class="button-details" onclick='showDetails("${homework.description}")'>Details</button>
                <button class="button-img"><img src="elements.svg" alt="add to calendar" class="calendar-icon"></button>
            </td>`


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
    let modalContent = document.getElementById('detailsContent');
    modalContent.innerHTML = `<h2>Details</h2><p>${details}</p>`; // Check if `details` is correct
    modal.style.display = 'block';
}

btnDetails.forEach(button => {
    button.addEventListener('click', function () {
        detailModal.style.display = "block";
    });
});
