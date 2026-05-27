async function loadUsers() {

    const response = await fetch('/api/users');

    if (!response.ok) {

        document.getElementById("error").innerText =
                "Error loading users";

        return;
    }

    const users = await response.json();

    document.getElementById("user-list").innerHTML =
            users.map(u => `<li>${u.name}</li>`).join('');
}