// Hent videospil fra JSON-filen
async function hentSpil() {
    try {
        const response = await fetch("VideoGame.JSON");

        if (!response.ok) {
            throw new Error("Kunne ikke hente JSON-filen");
        }

        const data = await response.json();

        visIndhold(data.videoGames);

    } catch (error) {
        console.error("Fejl ved indlæsning:", error);
    }
}


// Hjælpefunktion til at oprette HTML-elementer
function tilfoejTekst(foraelder, tag, tekst) {
    const element = document.createElement(tag);
    element.textContent = tekst;
    foraelder.append(element);
    return element;
}


// Vis videospil på hjemmesiden
function visIndhold(spil) {

    // Side 2: vis spil og filtrér på genre
    const liste = document.querySelector("#spil-liste");
    const genrevalg = document.querySelector("#genre");

    if (liste && genrevalg) {

        // Find alle forskellige genrer
        const genrer = [...new Set(spil.flatMap(post => post.genres))];

        // Sorter genrer alfabetisk
        genrer.sort((a, b) => a.localeCompare(b, "da"));

        // Tilføj genrer til dropdown-menuen
        genrer.forEach(genre => {
            genrevalg.add(new Option(genre, genre));
        });


        // Funktion til at vise og filtrere spil
        function visSpil() {

            const valgteSpil = spil.filter(post =>
                !genrevalg.value ||
                post.genres.includes(genrevalg.value)
            );

            // Fjern tidligere viste spil
            liste.replaceChildren();

            // Opret et kort for hvert spil
            for (const post of valgteSpil) {

                const kort = document.createElement("article");

                // Spillets titel
                tilfoejTekst(kort, "h2", post.title);

                // Konsol og model
                tilfoejTekst(
                    kort,
                    "p",
                    `${post.console.consoleName} ${post.console.model}`
                );

                // Spillets genrer
                tilfoejTekst(
                    kort,
                    "p",
                    post.genres.join(", ")
                );

                liste.append(kort);
            }

            // Opdater antal viste spil
            const antal = document.querySelector("#spil-antal");

            if (antal) {
                antal.textContent = `${valgteSpil.length} spil`;
            }
        }

        // Opdater listen, når brugeren vælger en genre
        genrevalg.addEventListener("change", visSpil);

        // Vis alle spil ved indlæsning
        visSpil();
    }


    // Side 3: vis alle spil i en tabel
    const tabel = document.querySelector("#spil-tabel");

    if (tabel) {

        // Dansk datoformat
        const datoformat = new Intl.DateTimeFormat("da-DK", {
            dateStyle: "medium",
            timeZone: "UTC"
        });

        // Fjern eventuelle tidligere rækker
        tabel.replaceChildren();

        // Opret en række for hvert spil
        for (const post of spil) {

            const raekke = tabel.insertRow();

            // Spillets titel
            tilfoejTekst(raekke, "th", post.title).scope = "row";

            // Konsol og model
            tilfoejTekst(
                raekke,
                "td",
                `${post.console.consoleName} ${post.console.model}`
            );

            // Opret dato ud fra JSON-filen
            const dato = new Date(Date.UTC(
                post.myDate.year,
                post.myDate.month - 1,
                post.myDate.day
            ));

            // Vis datoen
            const datocelle = raekke.insertCell();

            tilfoejTekst(
                datocelle,
                "time",
                datoformat.format(dato)
            ).dateTime = dato.toISOString().slice(0, 10);

            // Spilletid
            tilfoejTekst(
                raekke,
                "td",
                `${post.playtime.hours} timer og ${post.playtime.minutes} minutter`
            );

            // Genrer
            tilfoejTekst(
                raekke,
                "td",
                post.genres.join(", ")
            );
        }
    }
}


// Start indlæsning af JSON-data
hentSpil();