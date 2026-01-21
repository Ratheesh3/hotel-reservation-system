// Change only if your backend runs on a different port/domain.
const API_BASE = ""; // same origin because Spring serves static

function $(id){ return document.getElementById(id); }

function setMsg(el, text, type){
  if(!el) return;
  el.className = "msg" + (type ? " " + type : "");
  el.textContent = text;
  el.style.display = "block";
}

function clearMsg(el){
  if(!el) return;
  el.style.display = "none";
  el.textContent = "";
  el.className = "msg";
}

function saveSession(user){
  localStorage.setItem("hr_user", JSON.stringify({
    userId: user.userId,
    username: user.username,
    fullName: user.fullName,
    role: user.roleName
  }));
}


function getSession(){
  const raw = localStorage.getItem("hr_user");
  return raw ? JSON.parse(raw) : null;
}

function requireLogin(){
  const u = getSession();
  if(!u){
    window.location.href = "login.html";
  }
  return u;
}

function logout(){
  localStorage.removeItem("hr_user");
  window.location.href = "login.html";
}

async function api(path, method="GET", body=null){
  const opts = { method, headers: { "Content-Type":"application/json" } };
  if(body) opts.body = JSON.stringify(body);

  const res = await fetch(API_BASE + path, opts);
  const data = await res.json().catch(() => ({}));

  if(!res.ok){
    // GlobalExceptionHandler returns {message, timestamp}
    throw new Error(data.message || "Request failed");
  }
  return data;
}

async function loadRoomsToSelect(selectEl){
  // If you already have a /api/rooms endpoint, use it.
  // If not, we can temporarily hardcode room IDs OR you can add /api/rooms in Phase 6.
  // For now, we’ll use /api/rooms (recommended). If you don’t have it, tell me and I’ll give that controller quickly.
  const rooms = await api("/api/rooms", "GET");
  selectEl.innerHTML = `<option value="">-- Select Room --</option>`;
  rooms.forEach(r=>{
    const opt = document.createElement("option");
    opt.value = r.roomId;
    opt.textContent = `${r.roomNumber} | ${r.roomType} | Rs.${r.pricePerNight} | ${r.availabilityStatus}`;
    selectEl.appendChild(opt);
  });
}
