const STORAGE_KEYS = {
  USERS: 'crs_users',
  COURSES: 'crs_courses',
  CURRENT_USER: 'crs_current_user'
};

function initSystemData() {
  if (!localStorage.getItem(STORAGE_KEYS.USERS)) {
    const defaultUsers = [
      {
        id: 'ADMIN-01',
        name: 'System Administrator',
        email: 'admin@capital.edu.eg',
        password: 'admin123',
        role: 'admin',
        department: 'Administration'
      },
      {
        id: '2025001',
        name: 'Ahmed Hossam',
        email: 'ahmed@capital.edu.eg',
        password: '123456',
        role: 'student',
        department: 'Computer Science',
        level: 2,
        passedCourses: ['CS101', 'MATH101', 'IT101'],
        registeredCourses: ['CS201', 'DB201'],
        waitlistCourses: [],
        scheduleConfirmed: false,
        notifications: [
          { id: 1, text: 'Welcome to Capital University Course Registration Portal.', date: '2026-11-28' },
          { id: 2, text: 'Registration window is now OPEN (Max credit limit: 18 hours).', date: '2026-11-29' }
        ]
      }
    ];
    localStorage.setItem(STORAGE_KEYS.USERS, JSON.stringify(defaultUsers));
  }

  if (!localStorage.getItem(STORAGE_KEYS.COURSES)) {
    const defaultCourses = [
      {
        code: 'CS201',
        name: 'Data Structures & Algorithms',
        department: 'Computer Science',
        credits: 3,
        instructor: 'Dr. Tarek Mahmoud',
        day: 'Sunday',
        timeSlot: '09:00 - 11:00',
        room: 'Lab B-204',
        capacity: 30,
        enrolled: 22,
        prerequisites: ['CS101'],
        description: 'Covers linked lists, stacks, queues, trees, graphs, and algorithmic complexity analysis.'
      },
      {
        code: 'DB201',
        name: 'Database Systems 1',
        department: 'Information Systems',
        credits: 3,
        instructor: 'Dr. Mona El-Sayed',
        day: 'Monday',
        timeSlot: '11:00 - 13:00',
        room: 'Hall A-102',
        capacity: 35,
        enrolled: 28,
        prerequisites: ['IT101'],
        description: 'Relational database modeling, ERD design, normalization, and SQL Server querying.'
      },
      {
        code: 'SA202',
        name: 'System Analysis & Design',
        department: 'Information Systems',
        credits: 3,
        instructor: 'Dr. Hany Fawzy',
        day: 'Tuesday',
        timeSlot: '09:00 - 11:00',
        room: 'Hall C-301',
        capacity: 25,
        enrolled: 25,
        prerequisites: ['IT101'],
        description: 'SDLC methodologies, SRS documentation, UML diagrams (Use-Case, Class, Sequence, Activity), and DFD.'
      },
      {
        code: 'CS301',
        name: 'Operating Systems',
        department: 'Computer Science',
        credits: 3,
        instructor: 'Dr. Karim Nabil',
        day: 'Sunday',
        timeSlot: '09:00 - 11:00',
        room: 'Lab A-105',
        capacity: 30,
        enrolled: 15,
        prerequisites: ['CS101'],
        description: 'Process management, CPU scheduling, memory management, deadlocks, and file systems.'
      },
      {
        code: 'AI305',
        name: 'Artificial Intelligence Fundamentals',
        department: 'Artificial Intelligence',
        credits: 3,
        instructor: 'Dr. Sara Adel',
        day: 'Wednesday',
        timeSlot: '13:00 - 15:00',
        room: 'AI Lab 1',
        capacity: 20,
        enrolled: 12,
        prerequisites: ['CS201', 'MATH101'],
        description: 'Search algorithms, knowledge representation, machine learning basics, and neural networks.'
      },
      {
        code: 'NET204',
        name: 'Data Communication & Networks',
        department: 'Cybersecurity',
        credits: 3,
        instructor: 'Dr. Omar Sherif',
        day: 'Thursday',
        timeSlot: '10:00 - 12:00',
        room: 'Net Lab 2',
        capacity: 25,
        enrolled: 18,
        prerequisites: [],
        description: 'OSI & TCP/IP models, routing, switching, subnetting, and network security essentials.'
      }
    ];
    localStorage.setItem(STORAGE_KEYS.COURSES, JSON.stringify(defaultCourses));
  }
}

initSystemData();

function getUsers() {
  return JSON.parse(localStorage.getItem(STORAGE_KEYS.USERS)) || [];
}

function saveUsers(users) {
  localStorage.setItem(STORAGE_KEYS.USERS, JSON.stringify(users));
}

function getCourses() {
  return JSON.parse(localStorage.getItem(STORAGE_KEYS.COURSES)) || [];
}

function saveCourses(courses) {
  localStorage.setItem(STORAGE_KEYS.COURSES, JSON.stringify(courses));
}

function getCurrentUser() {
  const session = JSON.parse(localStorage.getItem(STORAGE_KEYS.CURRENT_USER));
  if (!session) return null;
  const users = getUsers();
  return users.find(u => u.id === session.id) || null;
}

function updateUserRecord(updatedUser) {
  const users = getUsers();
  const idx = users.findIndex(u => u.id === updatedUser.id);
  if (idx !== -1) {
    users[idx] = updatedUser;
    saveUsers(users);
  }
}

function addNotification(studentId, message) {
  const users = getUsers();
  const idx = users.findIndex(u => u.id === studentId);
  if (idx !== -1) {
    if (!users[idx].notifications) users[idx].notifications = [];
    users[idx].notifications.unshift({
      id: Date.now() + Math.random(),
      text: message,
      date: new Date().toISOString().split('T')[0]
    });
    saveUsers(users);
  }
}

function requireAuth(expectedRole = null) {
  const user = getCurrentUser();
  if (!user) {
    window.location.href = 'index.html';
    return null;
  }
  if (expectedRole && user.role !== expectedRole) {
    window.location.href = user.role === 'admin' ? 'admin-courses.html' : 'dashboard.html';
    return null;
  }
  return user;
}

function logout() {
  localStorage.removeItem(STORAGE_KEYS.CURRENT_USER);
  window.location.href = 'index.html';
}

function renderNavbar(activePage) {
  const user = getCurrentUser();
  if (!user) return;
  const nav = document.getElementById('navbar');
  if (!nav) return;

  if (user.role === 'student') {
    nav.innerHTML = `
      <a href="dashboard.html" class="brand">Capital University | CRS</a>
      <div class="nav-links">
        <a href="dashboard.html" class="${activePage === 'dashboard' ? 'active' : ''}">Dashboard</a>
        <a href="courses.html" class="${activePage === 'courses' ? 'active' : ''}">Courses</a>
        <a href="schedule.html" class="${activePage === 'schedule' ? 'active' : ''}">My Schedule</a>
        <a href="profile.html" class="${activePage === 'profile' ? 'active' : ''}">Profile</a>
        <button onclick="logout()" class="btn btn-danger btn-sm">Logout</button>
      </div>
    `;
  } else {
    nav.innerHTML = `
      <a href="admin-courses.html" class="brand">Capital University | Admin Panel</a>
      <div class="nav-links">
        <a href="admin-courses.html" class="${activePage === 'admin-courses' ? 'active' : ''}">Manage Courses</a>
        <a href="admin-students.html" class="${activePage === 'admin-students' ? 'active' : ''}">Manage Students</a>
        <button onclick="logout()" class="btn btn-danger btn-sm">Logout</button>
      </div>
    `;
  }
}

function getStudentCreditHours(student) {
  const courses = getCourses();
  return (student.registeredCourses || []).reduce((total, code) => {
    const c = courses.find(item => item.code === code);
    return total + (c ? Number(c.credits) : 0);
  }, 0);
}

function registerCourseForStudent(courseCode) {
  const student = getCurrentUser();
  const courses = getCourses();
  const courseIdx = courses.findIndex(c => c.code === courseCode);
  if (courseIdx === -1) return { ok: false, msg: 'Course not found.' };

  const course = courses[courseIdx];

  if ((student.registeredCourses || []).includes(courseCode)) {
    return { ok: false, msg: `You are already registered in ${course.code}.` };
  }

  if ((student.passedCourses || []).includes(courseCode)) {
    return { ok: false, msg: `You have already passed ${course.code}.` };
  }

  const missingPrereqs = (course.prerequisites || []).filter(
    pre => !(student.passedCourses || []).includes(pre)
  );
  if (missingPrereqs.length > 0) {
    addNotification(student.id, `Registration rejected for ${course.code}: Missing prerequisite(s) [${missingPrereqs.join(', ')}].`);
    return { ok: false, msg: `Prerequisite check failed! Required: ${missingPrereqs.join(', ')}` };
  }

  const conflictCourse = (student.registeredCourses || [])
    .map(code => courses.find(c => c.code === code))
    .find(c => c && c.day === course.day && c.timeSlot === course.timeSlot);

  if (conflictCourse) {
    addNotification(student.id, `Registration rejected for ${course.code}: Schedule conflict with ${conflictCourse.code} (${conflictCourse.day} ${conflictCourse.timeSlot}).`);
    return { ok: false, msg: `Time Conflict! Overlaps with ${conflictCourse.code} (${conflictCourse.day} ${conflictCourse.timeSlot}).` };
  }

  const currentCredits = getStudentCreditHours(student);
  if (currentCredits + Number(course.credits) > 18) {
    addNotification(student.id, `Registration rejected for ${course.code}: Exceeds maximum 18 credit hours limit.`);
    return { ok: false, msg: `Credit Limit Exceeded! Current: ${currentCredits} hrs. Max allowed: 18 hrs.` };
  }

  if (Number(course.enrolled) >= Number(course.capacity)) {
    return {
      ok: false,
      full: true,
      msg: `${course.code} is currently FULL (${course.enrolled}/${course.capacity}). Would you like to join the waitlist?`
    };
  }

  student.registeredCourses.push(courseCode);
  student.waitlistCourses = (student.waitlistCourses || []).filter(c => c !== courseCode);
  student.scheduleConfirmed = false;
  courses[courseIdx].enrolled = Number(courses[courseIdx].enrolled) + 1;

  saveCourses(courses);
  updateUserRecord(student);
  addNotification(student.id, `Registration confirmed for ${course.code} - ${course.name}.`);

  return { ok: true, msg: `Successfully registered in ${course.code}!` };
}

function joinWaitlistForStudent(courseCode) {
  const student = getCurrentUser();
  if (!student.waitlistCourses) student.waitlistCourses = [];
  if (student.waitlistCourses.includes(courseCode)) {
    return { ok: false, msg: `You are already on the waitlist for ${courseCode}.` };
  }
  student.waitlistCourses.push(courseCode);
  updateUserRecord(student);
  addNotification(student.id, `Added to waitlist for ${courseCode}. You will be auto-enrolled if a seat opens.`);
  return { ok: true, msg: `Joined waitlist for ${courseCode}!` };
}

function dropCourseForStudent(courseCode) {
  const student = getCurrentUser();
  const courses = getCourses();
  const courseIdx = courses.findIndex(c => c.code === courseCode);
  if (courseIdx === -1) return;

  student.registeredCourses = (student.registeredCourses || []).filter(c => c !== courseCode);
  student.scheduleConfirmed = false;
  courses[courseIdx].enrolled = Math.max(0, Number(courses[courseIdx].enrolled) - 1);

  updateUserRecord(student);
  addNotification(student.id, `Dropped course ${courseCode}.`);

  const allUsers = getUsers();
  const waitlistedStudent = allUsers.find(
    u => u.role === 'student' && (u.waitlistCourses || []).includes(courseCode)
  );

  if (waitlistedStudent && courses[courseIdx].enrolled < courses[courseIdx].capacity) {
    const currentWaitCredits = getStudentCreditHours(waitlistedStudent);
    if (currentWaitCredits + Number(courses[courseIdx].credits) <= 18) {
      waitlistedStudent.waitlistCourses = waitlistedStudent.waitlistCourses.filter(c => c !== courseCode);
      waitlistedStudent.registeredCourses.push(courseCode);
      waitlistedStudent.scheduleConfirmed = false;
      courses[courseIdx].enrolled += 1;
      saveUsers(allUsers);
      addNotification(waitlistedStudent.id, `Seat opened in ${courseCode}! You have been automatically enrolled from the waitlist.`);
    }
  }

  saveCourses(courses);
}