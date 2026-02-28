document.getElementById('registerForm').addEventListener('submit', function(e) {
    e.preventDefault()

    const userName = document.getElementById('userName').value
    const email = document.getElementById('email').value
    const password = document.getElementById('password').value

    fetch('http://localhost:8080/api/users', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ userName, email, password })
    })
    .then(response => response.json())
    .then(data => {
        alert('Konto skapat! Logga in nu.')
        window.location.href = 'index.html'
    })
})