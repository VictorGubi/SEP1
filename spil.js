const spil = [
  { titel: "Crash Bandicoot", konsol: "PlayStation", dato: "2025-02-03", timer: 8, genrer: ["Platformspil"] },
  { titel: "Final Fantasy VII", konsol: "PlayStation", dato: "2025-02-08", timer: 34, genrer: ["Rollespil", "Eventyr"] },
  { titel: "Halo 3", konsol: "Xbox 360", dato: "2025-02-12", timer: 12, genrer: ["Action", "Skydespil"] },
  { titel: "Forza Motorsport 4", konsol: "Xbox 360", dato: "2025-02-15", timer: 5, genrer: ["Racerspil", "Simulation"] },
  { titel: "Mario Kart Wii", konsol: "Nintendo Wii", dato: "2025-02-19", timer: 21, genrer: ["Racerspil"] },
  { titel: "Super Mario Galaxy", konsol: "Nintendo Wii", dato: "2025-02-22", timer: 6, genrer: ["Platformspil", "Eventyr"] }
];

function tilfoejTekst(foraelder, tag, tekst) {
  const element = document.createElement(tag);
  element.textContent = tekst;
  foraelder.append(element);
  return element;
}

// Side 2: vis spil og filtrér på genre.
const liste = document.querySelector("#spil-liste");
const genrevalg = document.querySelector("#genre");

if (liste && genrevalg) {
  const genrer = [...new Set(spil.flatMap(post => post.genrer))];
  genrer.sort((a, b) => a.localeCompare(b, "da"));
  genrer.forEach(genre => genrevalg.add(new Option(genre, genre)));

  function visSpil() {
    const valgteSpil = spil.filter(post =>
      !genrevalg.value || post.genrer.includes(genrevalg.value)
    );

    liste.replaceChildren();
    for (const post of valgteSpil) {
      const kort = document.createElement("article");
      tilfoejTekst(kort, "h2", post.titel);
      tilfoejTekst(kort, "p", post.konsol);
      tilfoejTekst(kort, "p", post.genrer.join(", "));
      liste.append(kort);
    }

    document.querySelector("#spil-antal").textContent = `${valgteSpil.length} spil`;
  }

  genrevalg.addEventListener("change", visSpil);
  visSpil();
}

// Side 3: vis alle spil uden søgning eller filtrering.
const tabel = document.querySelector("#spil-tabel");

if (tabel) {
  const datoformat = new Intl.DateTimeFormat("da-DK", {
    dateStyle: "medium",
    timeZone: "UTC"
  });

  for (const post of spil) {
    const raekke = tabel.insertRow();
    tilfoejTekst(raekke, "th", post.titel).scope = "row";
    tilfoejTekst(raekke, "td", post.konsol);
    const datocelle = raekke.insertCell();
    tilfoejTekst(datocelle, "time", datoformat.format(new Date(post.dato))).dateTime = post.dato;
    tilfoejTekst(raekke, "td", `${post.timer} ${post.timer === 1 ? "time" : "timer"}`);
    tilfoejTekst(raekke, "td", post.genrer.join(", "));
  }
}
