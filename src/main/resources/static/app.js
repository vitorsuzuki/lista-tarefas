const API = "http://localhost:8080/listatarefas";
let tarefaEditandoId = null;

// ================= BUSCAR =================
async function buscarTarefa(){
    try{
        const response = await fetch(`${API}/buscarTarefas?nomeTarefa=`);
        const data = await response.json();
        console.log(data);
    } catch (error){
        console.error(error);
    }
}

// ================= CRIAR =================
async function enviarTarefa(){
    console.log("funcionando");

    const titulo = document.getElementById("titulo").value;
    const descricao = document.getElementById("descricao").value;
    const fim = document.getElementById("fim").value;
    const concluida = document.getElementById("concluida").checked;

    if (!fim) {
        alert("Selecione uma data de expiração!");
        return;
    }

    const tarefa = {
        nomeTarefa: titulo,
        descricao: descricao,
        dataExpiracao: fim ? fim + ":00" : null,
        concluida: concluida
    };

    if (tarefaEditandoId !== null) {

        await fetch(`${API}/${tarefaEditandoId}`, {
            method: "PUT",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(tarefa)
        });

        alert("Tarefa atualizada!");

        tarefaEditandoId = null;
        document.querySelector(".adyod").textContent = "Adicionar Tarefa";

    } else {

        await fetch(`${API}/dados`, {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(tarefa)
        });

        alert("Tarefa criada!");
    }
    carregarTarefas();

    document.getElementById("titulo").value = "";
    document.getElementById("descricao").value = "";
    document.getElementById("fim").value = "";
    document.getElementById("concluida").checked = false;
    document.getElementById("titulo-form").textContent = "Nova Tarefa";
}

// ================= LISTAR =================
async function carregarTarefas(){
    const response = await fetch(`${API}/buscarTarefas?nomeTarefa=`);
    const tarefas = await response.json();

    const lista = document.querySelector(".task-list");
    lista.innerHTML = "";

    tarefas.forEach(t => {
        const card = document.createElement("div");
        card.className = "task-card";

        card.innerHTML = `
            <div class="task-header">
                <h2>${t.nomeTarefa}</h2>
                <span>${t.concluida ? "✅" : "❌"}</span>
            </div>

            <p>${t.descricao || ""}</p>

            <div class="task-actions">
                <button class="btn edit" onclick="editar(${t.id})">Editar</button>
                <button class="btn delete" onclick="deletar(${t.id}, '${t.nomeTarefa}')">Excluir</button>
            </div>
        `;

        lista.appendChild(card);
    });
}

// ================= EDITAR =================
async function editar(id) {
    const response = await fetch(`${API}/buscarTarefas?nomeTarefa=`);
    const tarefas = await response.json();

    const tarefa = tarefas.find(t => t.id === id);

    document.getElementById("titulo").value = tarefa.nomeTarefa;
    document.getElementById("titulo-form").textContent = "Editando Tarefa";
    document.getElementById("descricao").value = tarefa.descricao;
    document.getElementById("concluida").checked = tarefa.concluida;

    if(tarefa.dataExpiracao) {
        document.getElementById("fim").value = tarefa.dataExpiracao.slice(0,16);
    }

    tarefaEditandoId = id;

    document.querySelector(".adyod").textContent = "Atualizar Tarefa";
}

// ================= DELETAR =================
async function deletar(id, nome) {
    const confirmar = confirm("Tem certeza que deseja excluir essa tarefa?");

    if (!confirmar) return;

    await fetch(`${API}?id=${id}&nomeTarefa=${nome}`, {
        method: "DELETE"
    });

    mostrarMensagem("Tarefa excluída com sucesso!");
    carregarTarefas();
}

// ================= MENSAGENS =================
function mostrarMensagem(texto) {
    const msg = document.getElementById("mensagem");

    msg.textContent = texto;
    msg.style.display = "block";

    setTimeout(() => {
        msg.style.display = "none";
    }, 3000);
}

// ================= INICIAR =================
carregarTarefas();