let baseUrl = window.location.origin;
window.onload = function () {
    if (sessionStorage.getItem('token') !== null) {
        let token = sessionStorage.getItem('token');
        fetch(`${baseUrl}/somtoday/api/auth/verify`, {
            method: 'GET',
            headers: { 'Authorization': 'Bearer ' + token }
        }).then(response => {
            if (response.ok) {
                return response.json();
            }
        }).then(data => {
            if (data.role === 'student') {
                window.location.href = `${baseUrl}/somtoday/homework.html`;
            }
            if (data.role === 'teacher') {
                window.location.href = `${baseUrl}/somtoday/classes.html`;
            }
            if (data.role === 'admin') {
                window.location.href = `${baseUrl}/somtoday/admin.html`;
            }
        })
    }
}
document.getElementById("LoginForm").addEventListener("submit", function (event) {
    event.preventDefault();
    let role = document.getElementById("role").value; // Get the selected role
    let username = document.getElementById("user").value;
    let password = document.getElementById("pswd").value;
    fetch(`${baseUrl}/somtoday/api/auth/login`, {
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
            window.location.href = `${baseUrl}/somtoday/homework.html`;
        } else if (role === 'teacher') {
            window.location.href = `${baseUrl}/somtoday/classes.html`;
        }
        else if (role === 'admin') {
            window.location.href = `${baseUrl}/somtoday/admin.html`;
        }
    }).catch(error => {
        console.error('Error:', error);
        alert('Login failed: ' + error.message);
    });
});