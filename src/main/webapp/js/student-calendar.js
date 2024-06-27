let calendarHomework = {};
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
        if (data.role !== 'student') {
            console.log('Unauthorized user, redirecting to login page');
            window.location.href = 'http://localhost:8080/somtoday/login.html';
        }
    }).catch(error => {
        console.error('Error:', error);
        alert('Error: ' + error.message);
        window.location.href = 'http://localhost:8080/somtoday/login.html'
    });
}
document.addEventListener('DOMContentLoaded', function() {
    const monthNames = ["January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"];
    const daysContainer = document.getElementById('days');
    const currentMonthYear = document.getElementById('current-month-year');
    const prevWeekButton = document.getElementById('prev-week');
    const nextWeekButton = document.getElementById('next-week');
    const todayButton = document.getElementById('today');

    let date = new Date();
    let currentWeekStart = getWeekStart(date);

    const events = {}; // Object to store events

    function renderWeek(weekStart) {
        daysContainer.innerHTML = '';
        const weekDates = [];

        for (let i = 0; i < 7; i++) {
            const dayDate = new Date(weekStart);
            dayDate.setDate(weekStart.getDate() + i);
            weekDates.push(dayDate);
        }

        const timeColumn = document.createElement('div');
        timeColumn.classList.add('time-column');

        for (let hour = 7; hour <= 23; hour++) {
            const timeSlot = document.createElement('div');
            timeSlot.classList.add('time-slot');
            timeSlot.textContent = `${String(hour).padStart(2, '0')}:00`;
            timeColumn.appendChild(timeSlot);
        }
        // Adding the 00:00 slot
        const timeSlotMidnight = document.createElement('div');
        timeSlotMidnight.classList.add('time-slot');
        timeSlotMidnight.textContent = '00:00';
        timeColumn.appendChild(timeSlotMidnight);

        daysContainer.appendChild(timeColumn);

        weekDates.forEach(dayDate => {
            const dayColumn = document.createElement('div');
            dayColumn.classList.add('day-column');

            const dateDiv = document.createElement('div');
            dateDiv.classList.add('date');
            dateDiv.textContent = dayDate.getDate();
            dayColumn.appendChild(dateDiv);

            if (dayDate.toDateString() === new Date().toDateString()) {
                dayColumn.classList.add('today');
            }

            for (let hour = 8; hour <= 23; hour++) {
                const timeSlot = document.createElement('div');
                timeSlot.classList.add('time-slot');
                let eventTimeKey = `${dayDate.toDateString()} ${String(hour).padStart(2, '0')}:00`;

                for (let i = 0; i < 24; i++) {
                    const checkEventTimeKey = `${dayDate.toDateString()} ${String(i).padStart(2, '0')}:00`;
                    if (events[checkEventTimeKey] && hour >= i && hour < i + events[checkEventTimeKey].duration) {
                        eventTimeKey = checkEventTimeKey;
                        break;
                    }
                }
                if (events[eventTimeKey]) {
                    const event = document.createElement('div');
                    event.classList.add('event');
                    event.textContent = events[eventTimeKey].text;
                    event.style.top = '10px';
                    event.style.height = `${events[eventTimeKey].duration * 40}px`;
                    event.style.backgroundColor = events[eventTimeKey].color;

                    const tooltip = document.createElement('div');
                    tooltip.classList.add('tooltip');
                    tooltip.textContent = events[eventTimeKey].details;
                    event.appendChild(tooltip);

                    timeSlot.appendChild(event);
                }

                dayColumn.appendChild(timeSlot);
            }

            // Adding the 00:00 slot
            const timeSlotMidnight = document.createElement('div');
            timeSlotMidnight.classList.add('time-slot');
            const eventTimeKeyMidnight = `${dayDate.toDateString()} 00:00:00`;

            if (events[eventTimeKeyMidnight]) {
                const event = document.createElement('div');
                event.classList.add('event');
                event.textContent = events[eventTimeKeyMidnight].text;
                event.style.top = '10px';
                event.style.height = '40px';

                const tooltip = document.createElement('div');
                tooltip.classList.add('tooltip');
                tooltip.textContent = events[eventTimeKeyMidnight].details;
                event.appendChild(tooltip);

                timeSlotMidnight.appendChild(event);
            }

            dayColumn.appendChild(timeSlotMidnight);

            daysContainer.appendChild(dayColumn);
        });

        currentMonthYear.innerHTML = `${monthNames[weekStart.getMonth()]} ${weekStart.getFullYear()}`;
    }

    function getWeekStart(d) {
        const day = d.getDay();
        const diff = d.getDate() - day + (day === 0 ? -6 : 1); // adjust when day is Sunday
        return new Date(d.setDate(diff));
    }

    prevWeekButton.addEventListener('click', function() {
        currentWeekStart.setDate(currentWeekStart.getDate() - 7);
        renderWeek(currentWeekStart);
    });

    nextWeekButton.addEventListener('click', function() {
        currentWeekStart.setDate(currentWeekStart.getDate() + 7);
        renderWeek(currentWeekStart);
    });

    todayButton.addEventListener('click', function() {
        date = new Date();
        currentWeekStart = getWeekStart(date);
        renderWeek(currentWeekStart);
    });

    // Function to add an event
    function addEvent(date, hour, duration, text, details, color) {
        const eventTimeKey = `${date.toDateString()} ${String(hour).padStart(2, '0')}:00`;
        events[eventTimeKey] = {text, details, duration, color};
        renderWeek(currentWeekStart);
    }

    // Example usage: add an event
    fetch('http://localhost:8080/somtoday/api/lessons/student', {
        method: 'GET',
        headers: {
            'Authorization': 'Bearer ' + sessionStorage.getItem('token')
        }
    }).then(response => {
        if (response.ok) {
            return response.json();
        } else {
            console.log("no lessons")
        }
    }).then(data => {
        lessons = data;
        if (lessons) {
        lessons.forEach(lesson => {
            addEvent(new Date(lesson.date), parseInt(lesson.start_time.split(":")[0])+1, lesson.duration, lesson.className, "", "#4f94d4");
        })}
        fetch('http://localhost:8080/somtoday/api/homework/calendar', {
            method: 'GET',
            headers: {
                Authorization: 'Bearer ' + sessionStorage.getItem('token')
            }
        }).then(response => {
                if (response.ok) {
                    return response.json();
                } else {
                    console.log("no homework")
                }
            }).then(data => {
                calendarHomework = data;
                calendarHomework.forEach(homework => {
                    addEvent(new Date(homework.date), parseInt(homework.time.split(":")[0])+1, homework.time_indication, homework.className, homework.description, "#68de7c");
                });
            renderWeek(currentWeekStart);
            }).catch(error => {
                console.error('Error:', error);
            });
        }
    ).catch(error => {
        console.error('Error:', error);
    });
document.getElementById('logout').addEventListener('click', function() {
    sessionStorage.removeItem('token');
    window.location.href = 'http://localhost:8080/somtoday/login.html';
})});
