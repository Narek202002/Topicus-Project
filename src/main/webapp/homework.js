document.getElementById('filter').addEventListener('change', function() {
    var value = this.value;
    var rows = document.querySelectorAll('.content tbody tr');
    var tableRows = Array.from(rows); // Convert NodeList to Array for sorting

    // Always sort rows by date first
    tableRows.sort(function(a, b) {
        var dateA = a.cells[1].textContent.split('-');
        var dateB = b.cells[1].textContent.split('-');
        // Adjust these indices based on your date format DD-MM-YYYY
        dateA = new Date(dateA[0], dateA[1] - 1, dateA[2]);
        dateB = new Date(dateB[0], dateB[1] - 1, dateB[2]);
        return dateA - dateB;
    });

    // Apply filtering based on the selected status
    if (value !== 'all') {
        const isComplete = value === 'complete';
        tableRows = tableRows.filter(row => {
            const status = row.querySelector('.status').textContent.trim().toLowerCase();
            return (isComplete && status === 'done') || (!isComplete && status !== 'done');
        });
    }

    // Clear existing rows and re-append sorted and potentially filtered rows
    const tbody = document.querySelector('.content tbody');
    tbody.innerHTML = '';
    tableRows.forEach(row => {
        tbody.appendChild(row);
    });
});




document.querySelectorAll('button').forEach(button => {
    if (button.textContent.trim() === 'Details') {
        button.addEventListener('click', () => {
            alert('More details here!');
        });
    }
});
