/* script.js - MyPet (simulação desktop)
   - Usa localStorage como "mock backend"
   - Comentários indicam onde integrar API em futuro
*/

/* -------------------------
   Database keys (localStorage)
   ------------------------- */
const DB = {
  usersKey: 'mypet_users_v2',
  sessionKey: 'mypet_session_v2',
  petsKey: 'mypet_pets_v2',
  catalogKey: 'mypet_catalog_v2',
  cartKey: 'mypet_cart_v2',
  agendasKey: 'mypet_agendas_v2',
  vendasKey: 'mypet_vendas_v2'
};

/* -------------------------
   Helpers
   ------------------------- */
const $ = (id) => document.getElementById(id);
const formatMoney = (v) => 'R$' + Number(v).toFixed(2).replace('.', ',');

function save(key, value) { localStorage.setItem(key, JSON.stringify(value)); }
function load(key) { const v = localStorage.getItem(key); return v ? JSON.parse(v) : null; }

/* -------------------------
   Seed initial data (only once)
   ------------------------- */
function ensureData() {
  if (!load(DB.catalogKey)) {
    const sample = [
      { id: 1, type: 'produto', title: 'Ração Premium 5kg', desc: 'Ração completa e saudável', price: 129.90 },
      { id: 2, type: 'produto', title: 'Cama Ortopédica G', desc: 'Conforto para pets idosos', price: 199.90 },
      { id: 3, type: 'produto', title: 'Shampoo Hipoalergênico', desc: 'Cuida de peles sensíveis', price: 29.90 },
      { id: 4, type: 'servico', title: 'Banho e Tosa', desc: 'Banho completo + tosa', price: 79.90 },
      { id: 5, type: 'servico', title: 'Vacinação', desc: 'Vacinas essenciais', price: 0.00 },
      { id: 6, type: 'servico', title: 'Hospedagem 24h', desc: 'Daycare seguro', price: 59.90 }
    ];
    save(DB.catalogKey, sample);
  }
  if (!load(DB.usersKey)) {
    // quick test user
    save(DB.usersKey, [{ id: 1, name: 'Teste', email: 'test@ex.com', phone: '(00)00000-0000', password: '123456' }]);
  }
  if (!load(DB.petsKey)) save(DB.petsKey, []);
  if (!load(DB.cartKey)) save(DB.cartKey, []);
  if (!load(DB.agendasKey)) save(DB.agendasKey, []);
  if (!load(DB.vendasKey)) save(DB.vendasKey, []);
}
ensureData();

/* -------------------------
   Session management & UI helpers
   ------------------------- */
function currentUser() { return load(DB.sessionKey); }
function setSession(user) {
  save(DB.sessionKey, user);
  renderHeader();
  // When logged in, hide create button (nav) and remove login view's "Entrar" availability by navigating to home
  $('btn-create-account').style.display = 'none';
  $('do-login').style.display = 'none'; // Entrar botão dentro da view ficará invisível
}
function clearSession() {
  localStorage.removeItem(DB.sessionKey);
  renderHeader();
  // restore visibility for create/login
  $('btn-create-account').style.display = 'inline-block';
  if ($('do-login')) $('do-login').style.display = 'inline-block';
}

/* Show one view and hide others */
function showView(id) {
  document.querySelectorAll('.view').forEach(v => v.classList.remove('active'));
  const el = $(id);
  if (el) el.classList.add('active');
}

/* Render header (user name, logout button visibility) */
function renderHeader() {
  const user = currentUser();
  $('nav-user').textContent = user ? `Olá, ${user.name}` : 'Não autenticado';
  $('btn-logout').style.display = user ? 'inline-block' : 'none';
  $('btn-create-account').style.display = user ? 'none' : 'inline-block';
}

/* -------------------------
   Auth: create account / login
   ------------------------- */
$('goto-create').onclick = () => { $('create-msg').textContent = ''; showView('view-create'); };
$('goto-login-from-create').onclick = () => showView('view-login');

$('do-create').onclick = () => {
  const name = $('create-name').value.trim();
  const email = $('create-email').value.trim();
  const phone = $('create-phone').value.trim();
  const pass = $('create-pass').value;
  const pass2 = $('create-pass2').value;

  if (!name.match(/^[A-Za-zÀ-ÿ\s]+$/)) { $('create-msg').textContent = 'Nome inválido.'; return; }
  if (!email.includes('@')) { $('create-msg').textContent = 'E-mail inválido.'; return; }
  if (pass.length < 6) { $('create-msg').textContent = 'Senha muito curta.'; return; }
  if (pass !== pass2) { $('create-msg').textContent = 'Confirmação não confere.'; return; }

  const users = load(DB.usersKey) || [];
  if (users.find(u => u.email === email)) { $('create-msg').textContent = 'E-mail já cadastrado.'; return; }
  const id = (users.length ? users[users.length - 1].id : 0) + 1;
  users.push({ id, name, email, phone, password: pass });
  save(DB.usersKey, users);
  $('create-msg').textContent = 'Conta criada com sucesso! Faça login.';
  // Optionally: auto-login after create. We'll require explicit login to match docs.
  setTimeout(() => showView('view-login'), 800);
};

$('do-login').onclick = () => {
  const email = $('login-email').value.trim();
  const pass = $('login-pass').value;
  const users = load(DB.usersKey) || [];
  const u = users.find(x => x.email === email && x.password === pass);
  if (u) {
    setSession(u);
    $('login-msg').textContent = 'Autenticado! Redirecionando...';
    loadHome();
    showView('view-home');
  } else {
    $('login-msg').textContent = 'Usuário ou senha incorretos.';
  }
};

$('btn-logout').onclick = () => {
  clearSession();
  showView('view-login');
};

/* -------------------------
   Catalog rendering & actions
   ------------------------- */
function renderCatalog(filter = 'all', search = '') {
  const catalog = (load(DB.catalogKey) || []).filter(i => filter === 'all' ? true : i.type === filter);
  const q = (search || '').toLowerCase().trim();
  const filtered = catalog.filter(i => !q || (i.title + ' ' + i.desc).toLowerCase().includes(q));
  const dom = filtered.map(p => {
    return `
      <div class="product">
        <div class="thumb"> <!-- imagem/ilustração: sugerido 360×160 -->
          Imagem (360×160)
        </div>
        <div style="font-weight:700">${p.title}</div>
        <div class="muted small">${p.desc}</div>
        <div style="margin-top:auto; display:flex; justify-content:space-between; align-items:center;">
          <div style="font-weight:800">${formatMoney(p.price)}</div>
          <div style="display:flex; gap:8px;">
            <button onclick="viewDetails(${p.id})">Detalhes</button>
            <button class="primary" onclick="addToCart(${p.id})">Adicionar</button>
          </div>
        </div>
      </div>
    `;
  }).join('');
  $('catalog').innerHTML = dom || '<div class="muted">Nenhum item encontrado.</div>';
}

/* search/filter hooks */
$('filter-type').onchange = () => renderCatalog($('filter-type').value, $('search').value);
$('search').oninput = () => renderCatalog($('filter-type').value, $('search').value);

/* View details */
function viewDetails(id) {
  const item = (load(DB.catalogKey) || []).find(x => x.id === id);
  if (!item) return;
  const html = `
    <div style="display:flex; gap:18px;">
      <div style="flex:1;">
        <div style="height:260px; border-radius:10px; background: linear-gradient(180deg,#fff,#fff8e6); display:flex; align-items:center; justify-content:center;">
          Imagem (420×260)
        </div>
      </div>
      <div style="flex:1;">
        <h3>${item.title}</h3>
        <p class="muted">${item.desc}</p>
        <p style="font-weight:800; margin-top:12px;">${formatMoney(item.price)}</p>
        <div style="margin-top:20px;">
          <button class="primary" onclick="addToCart(${item.id})">Adicionar ao carrinho</button>
        </div>
      </div>
    </div>
  `;
  $('details-area').innerHTML = html;
  showView('view-details');
}

$('back-to-catalog').onclick = () => showView('view-home');

/* -------------------------
   Cart (carrinho)
   ------------------------- */
function addToCart(id) {
  const cart = load(DB.cartKey) || [];
  const item = (load(DB.catalogKey) || []).find(x => x.id === id);
  if (!item) return;
  const found = cart.find(c => c.id === id);
  if (found) found.qty++;
  else cart.push({ ...item, qty: 1 });
  save(DB.cartKey, cart);
  renderCart();
  // small feedback
  alert(`${item.title} adicionado ao carrinho.`);
}

function renderCart() {
  const cart = load(DB.cartKey) || [];
  let total = 0;
  const html = cart.map(c => {
    total += c.price * c.qty;
    return `<div class="list-item"><div>${c.title} <span class="small">x${c.qty}</span></div><div>${formatMoney(c.price * c.qty)}</div></div>`;
  }).join('');
  $('cart-items').innerHTML = html || '<div class="muted">Carrinho vazio.</div>';
  $('cart-total').textContent = formatMoney(total);
  const count = cart.reduce((s, i) => s + (i.qty || 0), 0);
  $('cart-count').style.display = count ? 'inline-block' : 'none';
  $('cart-count').textContent = count;
}

$('open-cart').onclick = () => { renderCart(); showView('view-cart'); };
$('btn-cart').onclick = () => { renderCart(); showView('view-cart'); };
$('btn-continue-shop').onclick = () => showView('view-home');

/* -------------------------
   Checkout
   ------------------------- */
function renderCheckout() {
  const cart = load(DB.cartKey) || [];
  $('checkout-review').innerHTML = cart.map(c => `<div class="list-item"><div>${c.title} x${c.qty}</div><div>${formatMoney(c.price * c.qty)}</div></div>`).join('');
}

$('btn-checkout').onclick = () => { renderCheckout(); showView('view-checkout'); };
$('cancel-checkout').onclick = () => showView('view-cart');

$('pay-method').onchange = () => {
  $('card-fields').style.display = $('pay-method').value === 'cartao' ? 'block' : 'none';
};

$('confirm-purchase').onclick = () => {
  const cart = load(DB.cartKey) || [];
  if (!cart.length) { $('checkout-msg').textContent = 'Carrinho vazio.'; return; }
  // Simula sucesso de pagamento
  $('checkout-msg').textContent = 'Compra realizada com sucesso! Obrigado 🐾';
  // TODO: API INTEGRATION: enviar dados do pedido para endpoint /orders
  save(DB.cartKey, []);
  renderCart();
  setTimeout(() => showView('view-home'), 1200);
};

/* -------------------------
   Pets
   ------------------------- */
function renderPets() {
  const pets = load(DB.petsKey) || [];
  $('pets-list').innerHTML = pets.map(p => `<div class="list-item"><div><strong>${p.nome}</strong> <div class="small muted">${p.raca} • ${p.idade} anos</div></div><div></div></div>`).join('') || '<div class="muted">Nenhum pet cadastrado.</div>';
  $('service-pet').innerHTML = pets.map(p => `<option value="${p.id}">${p.nome}</option>`).join('');
  $('mini-pets') && ($('mini-pets').innerHTML = pets.map(p => `<div class="list-item small">${p.nome}</div>`).join(''));
}

$('btn-pets').onclick = () => { renderPets(); showView('view-pets'); };
$('btn-pets-quick').onclick = () => { renderPets(); showView('view-pets'); };

$('save-pet').onclick = () => {
  const nome = $('pet-name').value.trim();
  const idade = $('pet-age').value.trim();
  const raca = $('pet-raca').value.trim();
  const porte = $('pet-porte').value;
  const sexo = $('pet-sexo').value;
  if (!nome || !idade || !raca) { alert('Preencha nome, idade e raça do pet.'); return; }
  const pets = load(DB.petsKey) || [];
  const id = (pets.length ? pets[pets.length - 1].id : 0) + 1;
  pets.push({ id, nome, idade, raca, porte, sexo });
  save(DB.petsKey, pets);
  $('pet-name').value = ''; $('pet-age').value = ''; $('pet-raca').value = '';
  renderPets();
};

/* -------------------------
   Agenda
   ------------------------- */
function loadServices() {
  const catalog = (load(DB.catalogKey) || []).filter(c => c.type === 'servico');
  $('service-select').innerHTML = catalog.map(s => `<option value="${s.id}">${s.title}</option>`).join('');
}

function renderAgenda() {
  const agendas = load(DB.agendasKey) || [];
  $('agenda-list').innerHTML = agendas.map(a => `<div class="list-item">${a.pet} - ${a.servico} <div class="small muted">${a.data} ${a.hora}</div></div>`).join('') || '<div class="muted">Nenhum agendamento.</div>';
  $('last-agendas').innerHTML = $('agenda-list').innerHTML;
}

$('open-agenda').onclick = () => { renderPets(); loadServices(); renderAgenda(); showView('view-agenda'); };

$('save-agenda').onclick = () => {
  const pets = load(DB.petsKey) || [];
  if (!pets.length) { $('agenda-msg').textContent = 'Cadastre um pet primeiro.'; return; }
  const petId = $('service-pet').value;
  const servId = $('service-select').value;
  const data = $('service-date').value;
  const hora = $('service-time').value;
  if (!petId || !servId || !data || !hora) { $('agenda-msg').textContent = 'Preencha todos os campos.'; return; }
  const pet = pets.find(p => p.id == petId);
  const serv = (load(DB.catalogKey) || []).find(s => s.id == servId);
  const agendas = load(DB.agendasKey) || [];
  agendas.push({ pet: pet.nome, servico: serv.title, data, hora });
  save(DB.agendasKey, agendas);
  $('agenda-msg').textContent = 'Agendamento realizado com sucesso!';
  renderAgenda();
};

$('back-home-from-agenda').onclick = () => showView('view-home');

/* -------------------------
   Home loader
   ------------------------- */
function loadHome() {
  renderCatalog();
  renderPets();
  renderCart();
  renderAgenda();
  loadServices();
}

/* -------------------------
   Wire up buttons that show views
   ------------------------- */
$('btn-home').onclick = () => { loadHome(); showView('view-home'); };
$('btn-create-account').onclick = () => { $('create-msg').textContent = ''; showView('view-create'); };

$('btn-logout').onclick = () => { clearSession(); showView('view-login'); };

/* -------------------------
   Initial render
   ------------------------- */
renderHeader();
if (currentUser()) {
  loadHome();
  showView('view-home');
} else {
  showView('view-login');
}
renderCatalog();
renderPets();
renderCart();
renderAgenda();

/* -------------------------
   NOTES / Integration points
   -------------------------
   - Where to add product images:
     Replace the .thumb and image placeholders with <img src="..."> tags.
     Suggested sizes:
       - Catalog thumbnail: 360×160 px
       - Details top image: 420×260 px
       - Left illustration on login: 420×320 px

   - Where to integrate API:
     * Authentication:
        - On 'do-login' and 'do-create' replace localStorage operations with fetch POST to /api/auth/login and /api/auth/register.
     * Catalog:
        - On renderCatalog/loadServices, replace load(DB.catalogKey) with fetch GET /api/catalog.
     * Cart / Orders:
        - On 'confirm-purchase' POST order data to /api/orders (send cart, user, address).
     * Pets / Agenda:
        - Replace save/load on DB.petsKey and DB.agendasKey with REST calls like /api/pets and /api/agenda.
     * Use the TODO markers in code to find easiest replacement points.

   - Security note:
     This is a mock client-side simulation. When integrating a real API:
       * Never store plain-text passwords in localStorage.
       * Use HTTPS, token-based auth (JWT / cookies) and server-side validation.
*/
