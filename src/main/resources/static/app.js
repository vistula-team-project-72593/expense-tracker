const monthEl = document.getElementById("month");
const form = document.getElementById("form");
let chart;

monthEl.value = new Date().toISOString().slice(0, 7);
document.getElementById("date").value = new Date().toISOString().slice(0, 10);

async function loadCategories() {
  const cats = await (await fetch("/api/categories")).json();
  document.getElementById("category").innerHTML = cats
    .map(c => `<option value="${c.id}">${c.name} (${c.type})</option>`)
    .join("");
}

async function load() {
  const month = monthEl.value;
  const txs = await (await fetch("/api/transactions?month=" + month)).json();
  document.getElementById("rows").innerHTML = txs.map(t => `
    <tr>
      <td>${t.date}</td>
      <td>${t.category.name}</td>
      <td>${t.description || ""}</td>
      <td class="${t.category.type.toLowerCase()}">${t.amount}</td>
      <td><button onclick="removeTx(${t.id})">Delete</button></td>
    </tr>`).join("");

  const r = await (await fetch("/api/reports/monthly?month=" + month)).json();
  document.getElementById("income").textContent = r.income;
  document.getElementById("expense").textContent = r.expense;
  document.getElementById("balance").textContent = r.balance;
  drawChart(r.expenseByCategory);
}

function drawChart(data) {
  if (chart) chart.destroy();
  chart = new Chart(document.getElementById("chart"), {
    type: "pie",
    data: { labels: Object.keys(data), datasets: [{ data: Object.values(data) }] }
  });
}

async function removeTx(id) {
  await fetch("/api/transactions/" + id, { method: "DELETE" });
  load();
}

form.addEventListener("submit", async e => {
  e.preventDefault();
  await fetch("/api/transactions", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      amount: document.getElementById("amount").value,
      description: document.getElementById("description").value,
      date: document.getElementById("date").value,
      category: { id: Number(document.getElementById("category").value) }
    })
  });
  form.reset();
  document.getElementById("date").value = new Date().toISOString().slice(0, 10);
  load();
});

monthEl.addEventListener("change", load);

loadCategories().then(load);
