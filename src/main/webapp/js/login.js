document.getElementById("LoginForm").addEventListener("submit", function (event) {
    event.preventDefault();
    let username = document.getElementById("user").value;
    let password = document.getElementById("pswd").value;

    fetch('http://localhost:8080/topicus5/api/auth/login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({email: username, password: password})
    }).then(response => {
        if (response.ok) {
            console.log('Login successful!');
            //window.location.href = 'src/main/webapp/login.html';

        } else {
            alert('Login failed')
        }
    }).catch(error => {
        console.error('Error:', error);
        alert('Login failed: ' + error.message);
    });
});