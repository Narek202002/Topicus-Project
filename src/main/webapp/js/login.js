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
        body: JSON.stringify({email: username, password: password})
    }).then(response => {
        if (response.ok) {
            return response.json();
        } else {
            alert('Login failed')
        }
    }).then(data => {
        sessionStorage.setItem('token', data.token);
        window.location.href = 'http://localhost:8080/somtoday/';
    }).catch(error => {
        console.error('Error:', error);
        alert('Login failed: ' + error.message);
    });
});