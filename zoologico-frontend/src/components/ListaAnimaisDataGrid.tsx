import { useEffect, useState } from "react";
import tigre from "../assets/tigre-branco.jpg";

interface Animal {
  id: number;
  nome: string;
  especie: string;
  idade: number;
  habitatId: string;
  cuidadorId: number;
  imagem?: string;
}

interface AnimalDto {
  nome: string;
  especie: string;
  idade?: number;
  habitatId?: string;
  cuidadorId?: number;
  imagem?: string;
}

export default function LandingPageAnimais() {
  const [animais, setAnimais] = useState<Animal[]>([]);
  const [filtro, setFiltro] = useState("");
  const [status, setStatus] = useState("Todas");
  const [novoNome, setNovoNome] = useState("");
  const [novaEspecie, setNovaEspecie] = useState("Leão");

  const buscarAnimais = async () => {
    try {
      let url = "http://localhost:8080/animal?";
      if (filtro) url += `nome=${encodeURIComponent(filtro)}&`;
      if (status !== "Todas") url += `especie=${encodeURIComponent(status)}&`;
      const res = await fetch(url);
      if (!res.ok) throw new Error("Erro ao buscar animais");
      const data: Animal[] = await res.json();
      const animaisComImagem = data.map(a => ({ ...a, imagem: tigre }));
      setAnimais(animaisComImagem);
    } catch (err: unknown) {
      if (err instanceof Error) console.error(err.message);
      else console.error("Erro desconhecido");
    }
  };

  useEffect(() => {
    buscarAnimais();
  }, []);

  const criarAnimal = async () => {
    if (!novoNome) return;
    try {
      const dto: AnimalDto = {
        nome: novoNome,
        especie: novaEspecie,
        idade: 0,
        habitatId: "Habitat A",
        cuidadorId: 1,
        imagem: tigre,
      };
      const res = await fetch("http://localhost:8080/animal", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(dto),
      });
      if (!res.ok) throw new Error("Erro ao criar animal");
      setNovoNome("");
      buscarAnimais();
    } catch (err: unknown) {
      if (err instanceof Error) console.error(err.message);
      else console.error("Erro desconhecido");
    }
  };

  return (
    <div
      className="relative min-h-screen w-full bg-cover bg-center flex flex-col"
      style={{ backgroundImage: `url(${tigre})` }}
    >
      {/* overlay escuro */}
      <div className="absolute inset-0 bg-black bg-opacity-50"></div>

      {/* Conteúdo principal */}
      <div className="relative z-10 flex-1 flex flex-col justify-center px-4 py-16 space-y-12 max-w-6xl mx-auto">

        {/* Hero */}
        <header className="flex flex-col items-center justify-center text-center space-y-4">
          <h1 className="text-5xl font-bold text-white drop-shadow-lg">Bem-vindo ao Zoológico Virtual</h1>
          <p className="text-lg text-gray-200 max-w-xl drop-shadow">
            Explore, busque e adicione animais de forma interativa!
          </p>
        </header>

        {/* Busca */}
        <section className="bg-white rounded-xl p-6 text-gray-800 shadow-lg">
          <h2 className="text-2xl font-semibold mb-4 text-purple-800">Buscar Animais</h2>
          <div className="flex flex-col md:flex-row gap-4 items-center">
            <input
              type="text"
              placeholder="Digite o nome"
              className="flex-1 border border-gray-300 rounded px-3 py-2 w-full md:w-auto"
              value={filtro}
              onChange={(e) => setFiltro(e.target.value)}
              onKeyDown={(e) => { if(e.key === "Enter") buscarAnimais(); }}
            />
            <select
              className="border border-gray-300 rounded px-3 py-2 w-full md:w-auto"
              value={status}
              onChange={(e) => setStatus(e.target.value)}
            >
              <option>Todas</option>
              <option>Leão</option>
              <option>Elefante</option>
              <option>Tigre</option>
              <option>Girafa</option>
            </select>
            <button
              className="bg-purple-700 text-white px-6 py-2 rounded hover:bg-purple-800 transition-colors w-full md:w-auto"
              onClick={buscarAnimais}
            >
              Buscar
            </button>
          </div>
        </section>

        {/* Lista de animais */}
        <section className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          {animais.length === 0 ? (
            <p className="text-center col-span-full text-gray-200">Nenhum animal encontrado.</p>
          ) : (
            animais.map((animal) => (
              <div
                key={animal.id}
                className="bg-white text-gray-800 rounded-xl shadow-lg overflow-hidden transform hover:-translate-y-1 hover:scale-105 hover:shadow-xl transition-all duration-300"
              >
                <img src={animal.imagem} alt={animal.nome} className="w-full h-48 object-cover"/>
                <div className="p-6">
                  <h3 className="font-bold text-xl">{animal.nome}</h3>
                  <p className="text-gray-600">{animal.especie}</p>
                  <p className="text-gray-500 text-sm">Habitat: {animal.habitatId}</p>
                  <p className="text-gray-500 text-sm">Cuidador ID: {animal.cuidadorId}</p>
                </div>
              </div>
            ))
          )}
        </section>

        {/* Formulário de criação */}
        <section className="bg-white rounded-xl p-6 shadow-lg text-gray-800 space-y-4">
          <h2 className="text-2xl font-semibold text-purple-800">Adicionar Novo Animal</h2>
          <div className="flex flex-col md:flex-row gap-4 items-center">
            <input
              type="text"
              placeholder="Nome do animal"
              className="flex-1 border border-gray-300 rounded px-3 py-2 w-full md:w-auto"
              value={novoNome}
              onChange={(e) => setNovoNome(e.target.value)}
            />
            <select
              className="border border-gray-300 rounded px-3 py-2 w-full md:w-auto"
              value={novaEspecie}
              onChange={(e) => setNovaEspecie(e.target.value)}
            >
              <option>Leão</option>
              <option>Elefante</option>
              <option>Tigre</option>
              <option>Girafa</option>
            </select>
            <button
              className="bg-purple-700 text-white px-6 py-2 rounded hover:bg-purple-800 transition-colors w-full md:w-auto"
              onClick={criarAnimal}
            >
              Criar
            </button>
          </div>
        </section>

      </div>

      {/* Footer */}
      <footer className="text-center py-6 text-gray-300 relative z-10">
        © 2025 Zoológico Virtual. Todos os direitos reservados.
      </footer>
    </div>
  );
}
