const API_BASE = "";

function $(id){ return document.getElementById(id); }

function setActiveNav(){
  const path = window.location.pathname.split("/").pop();
  document.querySelectorAll("[data-nav]").forEach(a=>{
    if(a.getAttribute("href") === path) a.classList.add("active");
  });
}

function toast(msg, type=""){
  const t = $("toast");
  if(!t) return alert(msg);
  t.className = "toast show " + type;
  t.innerHTML = `<div style="display:flex;gap:10px;align-items:flex-start;">
      <div style="margin-top:2px;">
        ${type==="ok" ? "✅" : type==="err" ? "⚠️" : "ℹ️"}
      </div>
      <div>
        <div style="font-weight:700;margin-bottom:2px;">${type==="ok"?"Success":type==="err"?"Error":"Info"}</div>
        <div class="small">${msg}</div>
      </div>
    </div>`;
  clearTimeout(window.__toastTimer);
  window.__toastTimer = setTimeout(()=> t.classList.remove("show"), 2800);
}

function saveSession(user){
  localStorage.setItem("hr_user", JSON.stringify({
    userId: user.userId,
    username: user.username,
    fullName: user.fullName,
    role: user.role
  }));
}

function getSession(){
  const raw = localStorage.getItem("hr_user");
  return raw ? JSON.parse(raw) : null;
}

async function api(path, method="GET", body=null){
  const opts = { method, headers: { "Content-Type":"application/json" } };
  if(body) opts.body = JSON.stringify(body);
  const res = await fetch(API_BASE + path, opts);

  let data = {};
  try{ data = await res.json(); }catch(e){}

  if(!res.ok){
    throw new Error(data.message || "Request failed");
  }
  return data;
}

async function logout(){
  try{ await api("/api/auth/logout", "POST"); }catch(e){}
  localStorage.removeItem("hr_user");
  window.location.href = "login.html";
}

async function requireServerSession(){
  // if you implemented sessions in Phase 8
  try{
    const me = await api("/api/auth/me", "GET");
    if(!me){ window.location.href = "login.html"; }
    return me;
  }catch(e){
    window.location.href = "login.html";
  }
}

function showUserBadge(user){
  const el = $("userBadge");
  if(el){
    const name = user.fullName || user.username;
    el.textContent = `${name} • ${user.role || "USER"}`;
  }
}

function setLoading(btn, loading){
  if(!btn) return;
  btn.disabled = loading;
  const s = btn.querySelector(".spinner");
  if(loading){
    if(!s){
      btn.insertAdjacentHTML("afterbegin", `<span class="spinner"></span>`);
    }
  }else{
    if(s) s.remove();
  }
}

async function loadRooms(selectEl){
  const rooms = await api("/api/rooms", "GET");
  selectEl.innerHTML = `<option value="">-- Select Room --</option>`;
  rooms.forEach(r=>{
    const opt = document.createElement("option");
    opt.value = r.roomId;
    opt.textContent = `${r.roomNumber} • ${r.roomType} • Rs.${r.pricePerNight}`;
    selectEl.appendChild(opt);
  });
}
