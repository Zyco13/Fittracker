document.getElementById('loginForm').addEventListener('submit', function(e) {
    e.preventDefault()

    const userName = document.getElementById('username').value
    const password = document.getElementById('password').value

    fetch('http://localhost:8080/api/users/login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ userName, password })
    })
    .then(response => {
        if (response.ok) {
            return response.json()
        } else {
            alert('Fel användarnamn eller lösenord')
        }
    })
    .then(user => {
        if (user) {
            localStorage.setItem('userId', user.id)
            localStorage.setItem('userName', user.userName)
            window.location.href = 'dashboard.html'
        }
    })
})