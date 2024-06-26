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
// Show the Add Lesson modal
function showAddLessonModal() {
    document.getElementById('addLessonModal').style.display = 'block';
}

// Close modal general function
function closeModal(modalId) {
    document.getElementById(modalId).style.display = 'none';
}

// Add a new lesson to the table
function addLesson() {
    const date = document.getElementById('lessonDate').value;
    const time = document.getElementById('lessonTime').value;
    const homework = document.getElementById('lessonHomework').value; // Can be empty

    if (date && time) {  // Check if date and time are provided
        const table = document.getElementById('lessonsTable').getElementsByTagName('tbody')[0];
        const newRow = table.insertRow(table.rows.length);
        const cell1 = newRow.insertCell(0);
        const cell2 = newRow.insertCell(1);

        cell1.textContent = `${date} at ${time}`;
        cell2.textContent = homework || 'No homework assigned'; // Display 'No homework assigned' if empty

        closeModal('addLessonModal'); // Close the modal after adding
        // Clear the input fields
        document.getElementById('lessonDate').value = '';
        document.getElementById('lessonTime').value = '';
        document.getElementById('lessonHomework').value = '';
    } else {
        alert("Please fill in both the date and time fields.");
    }
}


// Add event listeners for modal close behavior
window.onclick = function(event) {
    if (event.target.className === 'modal') {
        event.target.style.display = 'none';
    }
}
