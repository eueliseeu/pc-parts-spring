const API_URL = "/api/parts";

const form = document.getElementById("part-form");
const nameInput = document.getElementById("part-name");
const categoryInput = document.getElementById("part-category");
const priceInput = document.getElementById("part-price");
const list = document.getElementById("part-list");

function formatMoney(value) {
  return value.toLocaleString("pt-br", { style: "currency", currency: "BRL" });
}

async function fetchParts() {
  const response = await fetch(API_URL);
  const parts = await response.json();
  renderParts(parts);
  fetchSummary();
}

async function fetchSummary() {
  const response = await fetch(`${API_URL}/summary`);
  const summary = await response.json();
  document.getElementById("summary-total").textContent = formatMoney(
    summary.total,
  );
  document.getElementById("summary-spent").textContent = formatMoney(
    summary.spent,
  );
  document.getElementById("summary-remaining").textContent = formatMoney(
    summary.remaining,
  );
}

function renderParts(parts) {
  list.innerHTML = "";

  if (parts.length === 0) {
    list.innerHTML =
      '<li class="empty" style="justify-content:center; border-bottom:none;">Nenhuma peça adicionada ainda.</li>';
    return;
  }

  parts.forEach((part) => {
    const li = document.createElement("li");
    li.className = part.purchased ? "purchased" : "";

    const checkbox = document.createElement("input");
    checkbox.type = "checkbox";
    checkbox.checked = part.purchased;
    checkbox.title = "Marcar como comprada";
    checkbox.addEventListener("change", () => togglePurchased(part));

    const info = document.createElement("div");
    info.className = "info";

    const name = document.createElement("div");
    name.className = "name";
    name.textContent = part.name;

    const meta = document.createElement("div");
    meta.className = "meta";
    meta.textContent = part.category || "Sem categoria";

    info.appendChild(name);
    info.appendChild(meta);

    const price = document.createElement("div");
    price.className = "price";
    price.textContent = formatMoney(part.price);

    const deleteBtn = document.createElement("button");
    deleteBtn.className = "delete-btn";
    deleteBtn.textContent = "✕";
    deleteBtn.addEventListener("click", () => deletePart(part.id));

    li.appendChild(checkbox);
    li.appendChild(info);
    li.appendChild(price);
    li.appendChild(deleteBtn);
    list.appendChild(li);
  });
}

async function addPart(name, category, price) {
  await fetch(API_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ name, category, price }),
  });
  fetchParts();
}

async function togglePurchased(part) {
  await fetch(`${API_URL}/${part.id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      name: part.name,
      category: part.category,
      price: part.price,
      purchased: !part.purchased,
    }),
  });
  fetchParts();
}

async function deletePart(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  fetchParts();
}

form.addEventListener("submit", (event) => {
  event.preventDefault();
  const name = nameInput.value.trim();
  const category = categoryInput.value.trim();
  const price = parseFloat(priceInput.value);

  if (name === "" || isNaN(price)) return;

  addPart(name, category, price);
  nameInput.value = "";
  categoryInput.value = "";
  priceInput.value = "";
  nameInput.focus();
});

fetchParts();
