//(a) Problem : useEffect() has no dependency array, so it runs after every render and causes infinite API calls.

// (b),(c) Corrected code:

function UserList() {

    const [users, setUsers] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {

        fetch('/api/users')
            .then(res => res.json())
            .then(data => {

                setUsers(data);
                setLoading(false);
            });

    }, []);

    if (loading) {

        return <p>Loading...</p>;
    }

    return (
        <ul>
            {users.map(u => (
                <li key={u.id}>{u.name}</li>
            ))}
        </ul>
    );
}