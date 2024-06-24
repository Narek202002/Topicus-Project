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
        if (data.role !== 'admin') {
            console.log('Unauthorized user, redirecting to login page');
            window.location.href = 'http://localhost:8080/somtoday/login.html';
        }
    }).catch(error => {
        console.error('Error:', error);
        alert('Error: ' + error.message);
        window.location.href = 'http://localhost:8080/somtoday/login.html'
    });
}

document.getElementById("logout").addEventListener("click", function (event) {
    sessionStorage.removeItem('token');
    window.location.href = 'http://localhost:8080/somtoday/login.html';
});

document.getElementById("createAccountForm").addEventListener("submit", function (event) {
    event.preventDefault();
    let firstName = document.getElementById("firstName").value;
    let lastName = document.getElementById("lastName").value;
    let email = document.getElementById("email").value;
    let password = document.getElementById("password").value;
    let role = document.getElementById("role").value;

    fetch('http://localhost:8080/somtoday/api/auth/register', {
        method: 'POST',
        headers: {
            'AUTHORIZATION': 'Bearer ' + sessionStorage.getItem('token'),
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({firstName: firstName, lastName: lastName, email: email, password: password, role: role})
    }).then(response => {
        if (response.ok) {
            alert('User added successfully');
            return response;
        } else {
            alert('User could not be added');
        }
    });
});

document.getElementById('logout').addEventListener('click', function (event) {
    sessionStorage.removeItem('token');
    window.location.href = 'http://localhost:8080/somtoday/login.html';
});
