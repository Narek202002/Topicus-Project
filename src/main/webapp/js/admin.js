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
