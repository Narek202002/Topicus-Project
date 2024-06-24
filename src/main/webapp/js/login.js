window.onload = function () {
    if (sessionStorage.getItem('token') !== null) {
        let token = sessionStorage.getItem('token');
        fetch('http://localhost:8080/somtoday/api/auth/verify', {
            method: 'GET',
            headers: { 'Authorization': 'Bearer ' + token }
        }).then(response => {
            if (response.ok) {
                return response.json();
            }
        }).then(data => {
            if (data.role === 'student') {
                window.location.href = 'http://localhost:8080/somtoday/homework.html';
            }
            if (data.role === 'teacher') {
                window.location.href = 'http://localhost:8080/somtoday/classes.html';
            }
            if (data.role === 'admin') {
                window.location.href = 'http://localhost:8080/somtoday/admin.html';
            }
        })
    }
}
document.getElementById("LoginForm").addEventListener("submit", function (event) {
    event.preventDefault();
    let role = document.getElementById("role").value; // Get the selected role
    let username = document.getElementById("user").value;
    let password = document.getElementById("pswd").value;
    fetch('http://localhost:8080/somtoday/api/auth/login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({email: username, password: password, role : role})
    }).then(response => {
        if (response.ok) {
            return response.json();
        } else {
            alert('Login failed')
        }
    }).then(data => {
        sessionStorage.setItem('token', data.token);
        if (role === 'student') {
            window.location.href = 'http://localhost:8080/somtoday/homework.html';
        } else if (role === 'teacher') {
            window.location.href = 'http://localhost:8080/somtoday/classes.html';
        }
        else if (role === 'admin') {
            window.location.href = 'http://localhost:8080/somtoday/admin.html';
        }
    }).catch(error => {
        console.error('Error:', error);
        alert('Login failed: ' + error.message);
    });
});