/******************************
 * MyPet Simulador - app.js
 * Simulação com localStorage
 ******************************/
const DB = {
  usersKey: 'mypet_users_v1',
  sessionKey: 'mypet_session_v1',
  petsKey: 'mypet_pets_v1',
  catalogKey: 'mypet_catalog_v1',
  cartKey: 'mypet_cart_v1',
  agendasKey: 'mypet_agendas_v1',
  vendasKey: 'mypet_vendas_v1',
};

// Helpers
const $ = (id)=>document.getElementById(id);
const formatMoney = (v)=> 'R$' + Number(v).toFixed(2).replace('.',',');

function save(key, value){ localStorage.setItem(key, JSON.stringify(value)); }
function load(key){ const v = localStorage.getItem(key); return v?JSON.parse(v):null; }

// Initialize sample data if empty
function ensureData(){
  if(!load(DB.catalogKey)){
    const sample = [
      { id:1, type:'produto', title:'Ração Premium 5kg', desc:'Ração completa e saudável', price:129.90 },
      { id:2, type:'produto', title:'Cama Ortopédica G', desc:'Conforto especial para pets idosos', price:199.90 },
      { id:3, type:'produto', title:'Shampoo Hipoalergênico', desc:'Protege peles sensíveis', price:29.90 },
      { id:4, type:'servico', title:'Banho e Tosa', desc:'Pacote completo para seu pet', price:79.90 },
      { id:5, type:'servico', title:'Vacinação', desc:'Aplicação de vacinas essenciais', price:0.00 },
      { id:6, type:'servico', title:'Hospedagem 24h', desc:'Daycare divertido e seguro', price:59.90 },
    ];
    save(DB.catalogKey, sample);
  }
  if(!load(DB.usersKey)){
    // Usuário de teste: email test@ex.com senha 123456
    save(DB.usersKey, [{ id:1, name:'Test User', email:'test@ex.com', phone:'(00)00000-0000', password:'123456' }]);
  }
  if(!load(DB.petsKey)) save(DB.petsKey, []);
  if(!load(DB.cartKey)) save(DB.cartKey, []);
  if(!load(DB.agendasKey)) save(DB.agendasKey, []);
  if(!load(DB.vendasKey)) save(DB.vendasKey, []);
}
ensureData();

// Sessão
function currentUser(){ return load(DB.sessionKey); }
function setSession(user){ save(DB.sessionKey, user); renderHeader(); }
function clearSession(){ localStorage.removeItem(DB.sessionKey); renderHeader(); }

// UI
function showView(id){
  document.querySelectorAll('.view').forEach(v=>v.classList.remove('active'));
  $(id).classList.add('active');
}
function renderHeader(){
  const user = currentUser();
  $('nav-user').textContent = user ? `Olá, ${user.name}` : 'Não autenticado';
  $('btn-logout').style.display = user ? 'inline-block' : 'none';
  $('btn-create-account').style.display = user ? 'none' : 'inline-block';
  $('btn-home').style.display = user ? 'inline-block' : 'none';
}

// LOGIN & CRIAR CONTA
$('goto-create').onclick = ()=>{ $('create-msg').textContent=''; showView('view-create'); }
$('goto-login-from-create').onclick = ()=>{ showView('view-login'); }

$('do-create').onclick = ()=>{
  const name = $('create-name').value.trim();
  const email = $('create-email').value.trim();
  const phone = $('create-phone').value.trim();
  const pass = $('create-pass').value;
  const pass2 = $('create-pass2').value;

  if(!name.match(/^[A-Za-zÀ-ÿ\s]+$/)){ $('create-msg').textContent='Nome inválido.'; return; }
  if(!email.includes('@')){ $('create-msg').textContent='E-mail inválido.'; return; }
  if(pass.length < 6){ $('create-msg').textContent='Senha muito curta.'; return; }
  if(pass !== pass2){ $('create-msg').textContent='Confirmação não confere.'; return; }

  const users = load(DB.usersKey);
  if(users.find(u=>u.email===email)){ $('create-msg').textContent='E-mail já cadastrado.'; return; }
  const id = (users.length?users[users.length-1].id:0)+1;
  users.push({ id, name, email, phone, password:pass });
  save(DB.usersKey, users);
  $('create-msg').textContent = 'Conta criada com sucesso! Faça login.';
  setTimeout(()=>{ showView('view-login'); }, 800);
};

$('do-login').onclick = ()=>{
  const email = $('login-email').value.trim();
  const pass = $('login-pass').value;
  const users = load(DB.usersKey);
  const u = users.find(x=>x.email===email && x.password===pass);
  if(u){ setSession(u); $('login-msg').textContent='Autenticado!'; loadHome(); showView('view-home'); }
  else $('login-msg').textContent='Usuário ou senha incorretos.';
};
$('btn-logout').onclick = ()=>{ clearSession(); showView('view-login'); }

// CATALOGO
function renderCatalog(filter='all', search=''){
  const catalog = load(DB.catalogKey).filter(i=> filter==='all'?true : i.type===filter );
  const q = search.toLowerCase().trim();
  const filtered = catalog.filter(i => !q || (i.title + ' ' + i.desc).toLowerCase().includes(q));
  $('catalog').innerHTML = filtered.map(p=>{
    return `
      <div class="product">
        <div style="height:120px;background:#fafafa;border-radius:12px;display:flex;align-items:center;justify-content:center;color:var(--muted);font-size:13px;">
          ${p.type.toUpperCase()}
        </div>
        <div style="font-weight:700">${p.title}</div>
        <div class="small">${p.desc}</div>
        <div class="flex space-between" style="margin-top:auto;">
          <div style="font-weight:700">${formatMoney(p.price)}</div>
          <div>
            <button onclick="viewDetails(${p.id})">Detalhes</button>
            <button class="primary" onclick="addToCart(${p.id})">+</button>
          </div>
        </div>
      </div>
    `;
  }).join('') || '<div class="muted">Nenhum item encontrado.</div>';
}
$('filter-type').onchange = ()=> renderCatalog($('filter-type').value, $('search').value);
$('search').oninput = ()=> renderCatalog($('filter-type').value, $('search').value);

// DETALHES
function viewDetails(id){
  const item = load(DB.catalogKey).find(x=>x.id===id);
  if(!item) return;
  $('details-area').innerHTML = `
    <h3>${item.title}</h3>
    <p>${item.desc}</p>
    <p><strong>${formatMoney(item.price)}</strong></p>
    <button class="primary" onclick="addToCart(${item.id})">Adicionar ao carrinho</button>
  `;
  showView('view-details');
}
$('back-to-catalog').onclick = ()=> showView('view-home');

// CARRINHO
function addToCart(id){
  const cart = load(DB.cartKey);
  const item = load(DB.catalogKey).find(x=>x.id===id);
  if(!item) return;
  const found = cart.find(c=>c.id===id);
  if(found) found.qty++;
  else cart.push({ ...item, qty:1 });
  save(DB.cartKey, cart);
  renderCart();
}
function renderCart(){
  const cart = load(DB.cartKey);
  let total = 0;
  $('cart-items').innerHTML = cart.map(c=>{
    total += c.price * c.qty;
    return `<div class="list-item">
      <div>${c.title} <span class="small">x${c.qty}</span></div>
      <div>${formatMoney(c.price * c.qty)}</div>
    </div>`;
  }).join('') || '<div class="muted">Carrinho vazio.</div>';
  $('cart-total').textContent = formatMoney(total);
  $('cart-count').style.display = cart.length ? 'inline-block' : 'none';
  $('cart-count').textContent = cart.reduce((a,b)=>a+b.qty,0);
}
$('btn-cart').onclick = ()=>{ renderCart(); showView('view-cart'); }
$('open-cart').onclick = ()=>{ renderCart(); showView('view-cart'); }
$('btn-continue-shop').onclick = ()=> showView('view-home');
$('btn-checkout').onclick = ()=>{ renderCheckout(); showView('view-checkout'); }

// CHECKOUT
function renderCheckout(){
  const cart = load(DB.cartKey);
  $('checkout-review').innerHTML = cart.map(c=> `<div class="list-item"><div>${c.title} x${c.qty}</div><div>${formatMoney(c.price*c.qty)}</div></div>` ).join('');
}
$('pay-method').onchange = ()=>{ $('card-fields').style.display = $('pay-method').value==='cartao' ? 'block' : 'none'; }
$('confirm-purchase').onclick = ()=>{
  const cart = load(DB.cartKey);
  if(!cart.length){ $('checkout-msg').textContent='Carrinho vazio.'; return; }
  $('checkout-msg').textContent='Compra realizada com sucesso! 🐾';
  save(DB.cartKey, []); renderCart();
  setTimeout(()=> showView('view-home'), 1000);
};

// PETS
function renderPets(){
  const pets = load(DB.petsKey);
  $('pets-list').innerHTML = pets.map(p=> `<div class="list-item">${p.nome} - ${p.raca}, ${p.idade} anos</div>`).join('') || '<div class="muted">Nenhum pet cadastrado.</div>';
  $('mini-pets').innerHTML = pets.map(p=> `<div class="list-item small">${p.nome}</div>`).join('');
  const select = $('service-pet');
  select.innerHTML = pets.map(p=> `<option value="${p.id}">${p.nome}</option>`).join('');
}
$('btn-pets').onclick = ()=>{ renderPets(); showView('view-pets'); }
$('btn-add-pet').onclick = ()=>{ renderPets(); showView('view-pets'); }
$('save-pet').onclick = ()=>{
  const nome=$('pet-name').value, idade=$('pet-age').value, raca=$('pet-raca').value;
  const porte=$('pet-porte').value, sexo=$('pet-sexo').value;
  if(!nome || !idade || !raca){ alert('Preencha todos os campos do Pet'); return; }
  const pets=load(DB.petsKey);
  const id=(pets.length?pets[pets.length-1].id:0)+1;
  pets.push({id,nome,idade,raca,porte,sexo});
  save(DB.petsKey,pets);
  renderPets();
};

// AGENDA
function renderAgenda(){
  const agendas = load(DB.agendasKey);
  $('agenda-list').innerHTML = agendas.map(a=> `<div class="list-item">${a.pet} - ${a.servico} em ${a.data} ${a.hora}</div>`).join('') || '<div class="muted">Nenhum agendamento.</div>';
  $('last-agendas').innerHTML = $('agenda-list').innerHTML;
}
function loadServices(){
  const catalog=load(DB.catalogKey).filter(c=>c.type==='servico');
  $('service-select').innerHTML = catalog.map(s=> `<option value="${s.id}">${s.title}</option>`).join('');
}
$('open-agenda').onclick = ()=>{ renderPets(); loadServices(); renderAgenda(); showView('view-agenda'); }
$('save-agenda').onclick = ()=>{
  const pets=load(DB.petsKey); if(!pets.length){ $('agenda-msg').textContent='Cadastre um pet primeiro.'; return; }
  const petId=$('service-pet').value, servId=$('service-select').value, data=$('service-date').value, hora=$('service-time').value;
  if(!petId||!servId||!data||!hora){ $('agenda-msg').textContent='Preencha todos os campos.'; return; }
  const pet=pets.find(p=>p.id==petId); const serv=load(DB.catalogKey).find(s=>s.id==servId);
  const agendas=load(DB.agendasKey); agendas.push({pet:pet.nome, servico:serv.title, data, hora});
  save(DB.agendasKey,agendas);
  $('agenda-msg').textContent='Agendamento realizado com sucesso!';
  renderAgenda();
};
$('back-home-from-agenda').onclick = ()=> showView('view-home');

// HOME
function loadHome(){ renderCatalog(); renderPets(); renderCart(); renderAgenda(); }

// Inicializa
renderHeader();
if(currentUser()){ loadHome(); showView('view-home'); }
