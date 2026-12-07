"use client";

import { useEffect, useState } from "react";

interface Genre {
  code: string;
  libelle: string;
}

interface Realisateur {
  id: number;
  nom: string;
  prenom: string;
  nationalite: string;
  email: string;
  nombreFilmsRealises: number;
}

interface Acteur {
  code: string;
  nom: string;
  prenom: string;
  age: number;
  genre: string;
  nationalite: string;
  adresseMail: string;
  maisonEdition: string;
}

interface RealisateurOscars {
  id: number;
  prenom: string;
  nom: string;
  totalOscars: number;
}

interface Mediatheque {
  id: number;
  nom: string;
}

interface Film {
  id: number;
  titre: string;
  anneeSortie: number;
  longueur: number;
  nationalite: string;
  nombreOscars: number;
  genres: Genre[];
  realisateurs: Realisateur[];
  acteurs: Acteur[];
}

type Raccourci = "tous" | "oscars" | "multi" | null;
type Selects = { mediatheque: string; genre: string; realisateur: string };

const API_URL = "http://localhost:8080/api";
const SELECTS_VIDES: Selects = { mediatheque: "", genre: "", realisateur: "" };

const formatDuree = (minutes: number) => {
  const h = Math.floor(minutes / 60);
  const m = minutes % 60;
  return h > 0 ? `${h} h ${m.toString().padStart(2, "0")}` : `${m} min`;
};

export default function MediathequePage() {
  const [films, setFilms] = useState<Film[]>([]);
  const [mediatheques, setMediatheques] = useState<Mediatheque[]>([]);
  const [genres, setGenres] = useState<Genre[]>([]);
  const [realisateurs, setRealisateurs] = useState<Realisateur[]>([]);
  const [topRealisateurs, setTopRealisateurs] = useState<RealisateurOscars[]>([]);

  const [filtreActif, setFiltreActif] = useState("Tous les films");
  const [raccourci, setRaccourci] = useState<Raccourci>("tous");
  const [selects, setSelects] = useState<Selects>(SELECTS_VIDES);

  const [chargement, setChargement] = useState(true);
  const [erreur, setErreur] = useState<string | null>(null);

  const [selectedFilmActeurs, setSelectedFilmActeurs] = useState<{
    titre: string;
    acteurs: Acteur[];
  } | null>(null);

  const fetchFilms = async (url: string, label: string) => {
    setChargement(true);
    setErreur(null);
    try {
      const res = await fetch(url);
      if (!res.ok) throw new Error(`Erreur HTTP : ${res.status}`);
      setFilms(await res.json());
      setFiltreActif(label);
    } catch (error) {
      console.error("Impossible de contacter le backend Spring Boot :", error);
      setErreur("Impossible de charger les films.");
    } finally {
      setChargement(false);
    }
  };

  const fetchActeursFilm = async (titre: string) => {
    try {
      const res = await fetch(`${API_URL}/films/${encodeURIComponent(titre)}/acteurs`);
      if (!res.ok) throw new Error(`Erreur HTTP : ${res.status}`);
      setSelectedFilmActeurs({ titre, acteurs: await res.json() });
    } catch (error) {
      console.error("Erreur lors de la récupération des acteurs :", error);
    }
  };

  const choisirRaccourci = (r: Exclude<Raccourci, null>) => {
    setRaccourci(r);
    setSelects(SELECTS_VIDES);
    if (r === "tous") fetchFilms(`${API_URL}/films`, "Tous les films");
    if (r === "oscars") fetchFilms(`${API_URL}/films/oscars`, "Les plus oscarisés");
    if (r === "multi") fetchFilms(`${API_URL}/films/multi-realisateurs`, "Films à plusieurs réalisateurs");
  };

  const choisirSelect = (champ: keyof Selects, valeur: string, chemin: string, prefixe: string) => {
    if (!valeur) return choisirRaccourci("tous");
    setRaccourci(null);
    setSelects({ ...SELECTS_VIDES, [champ]: valeur });
    fetchFilms(`${API_URL}/films/${chemin}/${encodeURIComponent(valeur)}`, `${prefixe} · ${valeur}`);
  };

  useEffect(() => {
    const loadInitialData = async () => {
      try {
        const [filmsRes, medRes, genresRes, realRes, topRealRes] = await Promise.all([
          fetch(`${API_URL}/films`),
          fetch(`${API_URL}/mediatheques`),
          fetch(`${API_URL}/genres`),
          fetch(`${API_URL}/realisateurs`),
          fetch(`${API_URL}/realisateurs/top`),
        ]);

        setFilms(await filmsRes.json());
        setMediatheques(await medRes.json());
        setGenres(await genresRes.json());
        setRealisateurs(await realRes.json());
        setTopRealisateurs(await topRealRes.json());
      } catch (error) {
        console.error("Erreur lors du chargement initial :", error);
        setErreur("Impossible de contacter l'API.");
      } finally {
        setChargement(false);
      }
    };

    loadInitialData();
  }, []);

  useEffect(() => {
    if (!selectedFilmActeurs) return;
    const onKey = (e: KeyboardEvent) => e.key === "Escape" && setSelectedFilmActeurs(null);
    window.addEventListener("keydown", onKey);
    return () => window.removeEventListener("keydown", onKey);
  }, [selectedFilmActeurs]);

  const raccourcis: { id: Exclude<Raccourci, null>; label: string }[] = [
    { id: "tous", label: "Tous" },
    { id: "oscars", label: "Plus oscarisés" },
    { id: "multi", label: "Multi-réalisateurs" },
  ];

  const selectClass =
    "w-full appearance-none rounded-lg border border-zinc-800 bg-zinc-900 px-3 py-2.5 pr-9 text-sm text-zinc-200 " +
    "transition-colors hover:border-zinc-700 focus:border-zinc-500 focus:outline-none";

  return (
    <main className="min-h-screen bg-zinc-950 text-zinc-100">
      {/* En-tête */}
      <header className="border-b border-zinc-900">
        <div className="mx-auto flex max-w-6xl flex-col gap-6 px-6 py-10 md:flex-row md:items-end md:justify-between">
          <div>
            <p className="text-xs font-medium uppercase tracking-[0.2em] text-zinc-500">Médiathèques</p>
            <h1 className="mt-2 text-4xl font-semibold tracking-tight text-white">Catalogue des films</h1>
            <p className="mt-2 text-sm text-zinc-400">TP Spring Boot JPA &amp; Next.js</p>
          </div>

          {topRealisateurs.length > 0 && (
            <div className="rounded-xl border border-zinc-800 bg-zinc-900/60 px-5 py-4">
              <p className="text-xs text-zinc-500">Réalisateur le plus oscarisé</p>
              {topRealisateurs.map((r) => (
                <p key={r.id} className="mt-1 text-sm text-zinc-100">
                  <span className="font-medium">
                    {r.prenom} {r.nom}
                  </span>
                  <span className="text-zinc-500"> · {r.totalOscars} Oscar{r.totalOscars > 1 ? "s" : ""}</span>
                </p>
              ))}
            </div>
          )}
        </div>
      </header>

      <div className="mx-auto max-w-6xl space-y-10 px-6 py-10">
        {/* Filtres */}
        <section className="flex flex-col gap-5 lg:flex-row lg:items-end lg:justify-between">
          <div className="inline-flex w-fit rounded-lg border border-zinc-800 bg-zinc-900 p-1">
            {raccourcis.map((r) => (
              <button
                key={r.id}
                onClick={() => choisirRaccourci(r.id)}
                aria-pressed={raccourci === r.id}
                className={`rounded-md px-4 py-1.5 text-sm font-medium transition-colors ${
                  raccourci === r.id ? "bg-zinc-100 text-zinc-900" : "text-zinc-400 hover:text-zinc-100"
                }`}
              >
                {r.label}
              </button>
            ))}
          </div>

          <div className="grid grid-cols-1 gap-3 sm:grid-cols-3 lg:w-[38rem]">
            {[
              {
                champ: "mediatheque" as const,
                label: "Médiathèque",
                chemin: "mediatheque",
                options: mediatheques.map((m) => ({ key: m.id, value: m.nom, text: m.nom })),
              },
              {
                champ: "genre" as const,
                label: "Genre",
                chemin: "genre",
                options: genres.map((g) => ({ key: g.code, value: g.libelle, text: g.libelle })),
              },
              {
                champ: "realisateur" as const,
                label: "Réalisateur",
                chemin: "realisateur",
                options: realisateurs.map((r) => ({ key: r.id, value: r.nom, text: `${r.prenom} ${r.nom}` })),
              },
            ].map((f) => (
              <label key={f.champ} className="block">
                <span className="mb-1.5 block text-xs text-zinc-500">{f.label}</span>
                <span className="relative block">
                  <select
                    value={selects[f.champ]}
                    onChange={(e) => choisirSelect(f.champ, e.target.value, f.chemin, f.label)}
                    className={`${selectClass} ${selects[f.champ] ? "border-zinc-500" : ""}`}
                  >
                    <option value="">Tous</option>
                    {f.options.map((o) => (
                      <option key={o.key} value={o.value}>
                        {o.text}
                      </option>
                    ))}
                  </select>
                  <svg
                    className="pointer-events-none absolute right-3 top-1/2 h-4 w-4 -translate-y-1/2 text-zinc-500"
                    viewBox="0 0 20 20"
                    fill="currentColor"
                    aria-hidden
                  >
                    <path d="M5.5 7.5 10 12l4.5-4.5" stroke="currentColor" strokeWidth="1.5" fill="none" />
                  </svg>
                </span>
              </label>
            ))}
          </div>
        </section>

        {/* Liste des films */}
        <section className="space-y-5">
          <div className="flex items-baseline justify-between border-b border-zinc-900 pb-3">
            <h2 className="text-lg font-medium text-white">{filtreActif}</h2>
            <span className="text-sm tabular-nums text-zinc-500">
              {chargement ? "Chargement…" : `${films.length} film${films.length > 1 ? "s" : ""}`}
            </span>
          </div>

          {erreur ? (
            <div className="rounded-xl border border-red-900/60 bg-red-950/30 px-5 py-4 text-sm text-red-300">
              {erreur}
            </div>
          ) : chargement ? (
            <div className="grid grid-cols-1 gap-4 md:grid-cols-2 lg:grid-cols-3">
              {Array.from({ length: 6 }).map((_, i) => (
                <div key={i} className="h-52 animate-pulse rounded-xl border border-zinc-900 bg-zinc-900/50" />
              ))}
            </div>
          ) : films.length === 0 ? (
            <div className="rounded-xl border border-dashed border-zinc-800 px-5 py-16 text-center">
              <p className="text-sm text-zinc-400">Aucun film ne correspond à ce filtre.</p>
              <button
                onClick={() => choisirRaccourci("tous")}
                className="mt-3 text-sm font-medium text-zinc-100 underline-offset-4 hover:underline"
              >
                Voir tous les films
              </button>
            </div>
          ) : (
            <div className="grid grid-cols-1 gap-4 md:grid-cols-2 lg:grid-cols-3">
              {films.map((film) => (
                <article
                  key={film.id}
                  className="group flex flex-col rounded-xl border border-zinc-900 bg-zinc-900/40 p-5 transition-colors hover:border-zinc-800 hover:bg-zinc-900/70"
                >
                  <div className="flex items-start justify-between gap-3">
                    <h3 className="text-base font-semibold leading-snug text-white">{film.titre}</h3>
                    {film.nombreOscars > 0 && (
                      <span className="shrink-0 rounded-full bg-amber-400/10 px-2 py-0.5 text-xs font-medium tabular-nums text-amber-300 ring-1 ring-inset ring-amber-400/20">
                        {film.nombreOscars} Oscar{film.nombreOscars > 1 ? "s" : ""}
                      </span>
                    )}
                  </div>

                  <p className="mt-1.5 text-xs tabular-nums text-zinc-500">
                    {film.anneeSortie} · {formatDuree(film.longueur)} · {film.nationalite}
                  </p>

                  {film.genres?.length > 0 && (
                    <div className="mt-4 flex flex-wrap gap-1.5">
                      {film.genres.map((g) => (
                        <span key={g.code} className="rounded-md bg-zinc-800/70 px-2 py-0.5 text-xs text-zinc-300">
                          {g.libelle}
                        </span>
                      ))}
                    </div>
                  )}

                  <p className="mt-4 text-sm text-zinc-400">
                    <span className="text-zinc-600">De </span>
                    {film.realisateurs?.map((r) => `${r.prenom} ${r.nom}`).join(", ") || "—"}
                  </p>

                  <div className="min-h-5 flex-1" />

                  <button
                    onClick={() => fetchActeursFilm(film.titre)}
                    className="flex items-center justify-between border-t border-zinc-800/70 pt-4 text-sm text-zinc-400 transition-colors hover:text-white"
                  >
                    <span>Casting · {film.acteurs?.length || 0} acteur{(film.acteurs?.length || 0) > 1 ? "s" : ""}</span>
                    <span aria-hidden className="transition-transform group-hover:translate-x-0.5">
                      →
                    </span>
                  </button>
                </article>
              ))}
            </div>
          )}
        </section>
      </div>

      {selectedFilmActeurs && (
        <div
          className="fixed inset-0 z-50 flex items-end justify-center bg-black/70 p-4 backdrop-blur-sm sm:items-center"
          onClick={() => setSelectedFilmActeurs(null)}
        >
          <div
            role="dialog"
            aria-modal="true"
            aria-labelledby="casting-titre"
            onClick={(e) => e.stopPropagation()}
            className="max-h-[80vh] w-full max-w-lg overflow-hidden rounded-2xl border border-zinc-800 bg-zinc-950 shadow-2xl"
          >
            <div className="flex items-start justify-between gap-4 border-b border-zinc-900 px-6 py-5">
              <div>
                <p className="text-xs text-zinc-500">Casting</p>
                <h2 id="casting-titre" className="mt-0.5 text-lg font-semibold text-white">
                  {selectedFilmActeurs.titre}
                </h2>
              </div>
              <button
                onClick={() => setSelectedFilmActeurs(null)}
                aria-label="Fermer"
                className="rounded-md p-1.5 text-zinc-500 transition-colors hover:bg-zinc-900 hover:text-white"
              >
                <svg className="h-4 w-4" viewBox="0 0 20 20" aria-hidden>
                  <path d="M5 5l10 10M15 5L5 15" stroke="currentColor" strokeWidth="1.75" strokeLinecap="round" />
                </svg>
              </button>
            </div>

            {selectedFilmActeurs.acteurs.length === 0 ? (
              <p className="px-6 py-10 text-center text-sm text-zinc-500">Aucun acteur renseigné pour ce film.</p>
            ) : (
              <ul className="max-h-[60vh] divide-y divide-zinc-900 overflow-y-auto">
                {selectedFilmActeurs.acteurs.map((acteur) => (
                  <li key={acteur.code} className="flex items-center gap-4 px-6 py-3.5">
                    <span className="flex h-9 w-9 shrink-0 items-center justify-center rounded-full bg-zinc-800 text-xs font-medium text-zinc-300">
                      {acteur.prenom?.[0]}
                      {acteur.nom?.[0]}
                    </span>
                    <div className="min-w-0">
                      <p className="truncate text-sm font-medium text-zinc-100">
                        {acteur.prenom} {acteur.nom}
                      </p>
                      <p className="truncate text-xs text-zinc-500">
                        {acteur.nationalite} · {acteur.age} ans · {acteur.maisonEdition}
                      </p>
                    </div>
                  </li>
                ))}
              </ul>
            )}
          </div>
        </div>
      )}
    </main>
  );
}
