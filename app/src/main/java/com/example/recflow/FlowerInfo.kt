package com.example.recflow

data class FlowerInfo(
    val commonName: String,
    val scientificName: String,
    val growingSeason: String,
    val growingArea: String,
    val description: String = ""
)

object FlowerDatabase {
    private val flowerDetails = mapOf(
        "alpine sea holly" to FlowerInfo(
            commonName = "Alpine Sea Holly",
            scientificName = "Eryngium alpinum",
            growingSeason = "Summer (June-August)",
            growingArea = "Alpine regions, Europe"
        ),
        "anthurium" to FlowerInfo(
            commonName = "Anthurium",
            scientificName = "Anthurium andraeanum",
            growingSeason = "Year-round in tropical climates",
            growingArea = "Tropical rainforests, Central America"
        ),
        "artichoke" to FlowerInfo(
            commonName = "Artichoke",
            scientificName = "Cynara cardunculus",
            growingSeason = "Spring to early summer",
            growingArea = "Mediterranean region"
        ),
        "azalea" to FlowerInfo(
            commonName = "Azalea",
            scientificName = "Rhododendron spp.",
            growingSeason = "Spring (April-May)",
            growingArea = "Asia, North America, temperate regions"
        ),
        "ball moss" to FlowerInfo(
            commonName = "Ball Moss",
            scientificName = "Tillandsia recurvata",
            growingSeason = "Spring to fall",
            growingArea = "Southern United States, Central America"
        ),
        "balloon flower" to FlowerInfo(
            commonName = "Balloon Flower",
            scientificName = "Platycodon grandiflorus",
            growingSeason = "Summer (July-September)",
            growingArea = "East Asia, Korea, China"
        ),
        "barbeton daisy" to FlowerInfo(
            commonName = "Barberton Daisy",
            scientificName = "Gerbera jamesonii",
            growingSeason = "Spring to fall",
            growingArea = "South Africa, tropical regions"
        ),
        "bearded iris" to FlowerInfo(
            commonName = "Bearded Iris",
            scientificName = "Iris germanica",
            growingSeason = "Late spring to early summer",
            growingArea = "Mediterranean, temperate regions worldwide"
        ),
        "bee balm" to FlowerInfo(
            commonName = "Bee Balm",
            scientificName = "Monarda didyma",
            growingSeason = "Summer (July-August)",
            growingArea = "Eastern North America"
        ),
        "bird of paradise" to FlowerInfo(
            commonName = "Bird of Paradise",
            scientificName = "Strelitzia reginae",
            growingSeason = "Year-round in warm climates",
            growingArea = "South Africa, tropical regions"
        ),
        "black-eyed susan" to FlowerInfo(
            commonName = "Black-eyed Susan",
            scientificName = "Rudbeckia hirta",
            growingSeason = "Summer to fall",
            growingArea = "North America, prairie regions"
        ),
        "blackberry lily" to FlowerInfo(
            commonName = "Blackberry Lily",
            scientificName = "Iris domestica",
            growingSeason = "Summer (July-August)",
            growingArea = "Asia, Eastern United States"
        ),
        "blanket flower" to FlowerInfo(
            commonName = "Blanket Flower",
            scientificName = "Gaillardia pulchella",
            growingSeason = "Spring to fall",
            growingArea = "North America, Great Plains"
        ),
        "bolero deep blue" to FlowerInfo(
            commonName = "Bolero Deep Blue",
            scientificName = "Heliotropium arborescens",
            growingSeason = "Spring to fall",
            growingArea = "Peru, cultivated worldwide"
        ),
        "bougainvillea" to FlowerInfo(
            commonName = "Bougainvillea",
            scientificName = "Bougainvillea spectabilis",
            growingSeason = "Year-round in warm climates",
            growingArea = "South America, tropical regions"
        ),
        "bromelia" to FlowerInfo(
            commonName = "Bromelia",
            scientificName = "Bromelia balansae",
            growingSeason = "Year-round in tropical climates",
            growingArea = "Central and South America"
        ),
        "buttercup" to FlowerInfo(
            commonName = "Buttercup",
            scientificName = "Ranunculus acris",
            growingSeason = "Spring to early summer",
            growingArea = "Europe, North America, temperate regions"
        ),
        "california poppy" to FlowerInfo(
            commonName = "California Poppy",
            scientificName = "Eschscholzia californica",
            growingSeason = "Spring to fall",
            growingArea = "California, Western United States"
        ),
        "camellia" to FlowerInfo(
            commonName = "Camellia",
            scientificName = "Camellia japonica",
            growingSeason = "Winter to early spring",
            growingArea = "East Asia, China, Japan"
        ),
        "canna lily" to FlowerInfo(
            commonName = "Canna Lily",
            scientificName = "Canna indica",
            growingSeason = "Summer to fall",
            growingArea = "Tropical Americas, cultivated worldwide"
        ),
        "canterbury bells" to FlowerInfo(
            commonName = "Canterbury Bells",
            scientificName = "Campanula medium",
            growingSeason = "Late spring to early summer",
            growingArea = "Southern Europe, Mediterranean"
        ),
        "cape flower" to FlowerInfo(
            commonName = "Cape Flower",
            scientificName = "Phygelius capensis",
            growingSeason = "Summer to fall",
            growingArea = "South Africa, Cape region"
        ),
        "carnation" to FlowerInfo(
            commonName = "Carnation",
            scientificName = "Dianthus caryophyllus",
            growingSeason = "Spring to fall",
            growingArea = "Mediterranean, cultivated worldwide"
        ),
        "cautleya spicata" to FlowerInfo(
            commonName = "Cautleya Spicata",
            scientificName = "Cautleya spicata",
            growingSeason = "Late summer to fall",
            growingArea = "Himalayas, Nepal, India"
        ),
        "clematis" to FlowerInfo(
            commonName = "Clematis",
            scientificName = "Clematis montana",
            growingSeason = "Spring to summer",
            growingArea = "Asia, Europe, North America"
        ),
        "colts foot" to FlowerInfo(
            commonName = "Coltsfoot",
            scientificName = "Tussilago farfara",
            growingSeason = "Early spring",
            growingArea = "Europe, Asia, North Africa"
        ),
        "columbine" to FlowerInfo(
            commonName = "Columbine",
            scientificName = "Aquilegia vulgaris",
            growingSeason = "Late spring to early summer",
            growingArea = "Northern Hemisphere, mountainous regions"
        ),
        "common dandelion" to FlowerInfo(
            commonName = "Common Dandelion",
            scientificName = "Taraxacum officinale",
            growingSeason = "Spring to fall",
            growingArea = "Worldwide, temperate regions"
        ),
        "corn poppy" to FlowerInfo(
            commonName = "Corn Poppy",
            scientificName = "Papaver rhoeas",
            growingSeason = "Spring to early summer",
            growingArea = "Europe, Asia, North Africa"
        ),
        "cyclamen" to FlowerInfo(
            commonName = "Cyclamen",
            scientificName = "Cyclamen persicum",
            growingSeason = "Fall to spring",
            growingArea = "Mediterranean, Europe, Asia"
        ),
        "daffodil" to FlowerInfo(
            commonName = "Daffodil",
            scientificName = "Narcissus pseudonarcissus",
            growingSeason = "Early spring (February-April)",
            growingArea = "Europe, North Africa, Mediterranean"
        ),
        "desert-rose" to FlowerInfo(
            commonName = "Desert Rose",
            scientificName = "Adenium obesum",
            growingSeason = "Year-round in warm climates",
            growingArea = "Africa, Arabian Peninsula"
        ),
        "english marigold" to FlowerInfo(
            commonName = "English Marigold",
            scientificName = "Calendula officinalis",
            growingSeason = "Spring to fall",
            growingArea = "Mediterranean, Europe"
        ),
        "fire lily" to FlowerInfo(
            commonName = "Fire Lily",
            scientificName = "Lilium bulbiferum",
            growingSeason = "Summer (June-July)",
            growingArea = "Europe, mountainous regions"
        ),
        "foxglove" to FlowerInfo(
            commonName = "Foxglove",
            scientificName = "Digitalis purpurea",
            growingSeason = "Late spring to early summer",
            growingArea = "Europe, Western Asia"
        ),
        "frangipani" to FlowerInfo(
            commonName = "Frangipani",
            scientificName = "Plumeria rubra",
            growingSeason = "Year-round in tropical climates",
            growingArea = "Central America, Caribbean"
        ),
        "fritillary" to FlowerInfo(
            commonName = "Fritillary",
            scientificName = "Fritillaria meleagris",
            growingSeason = "Early spring",
            growingArea = "Europe, Asia"
        ),
        "garden phlox" to FlowerInfo(
            commonName = "Garden Phlox",
            scientificName = "Phlox paniculata",
            growingSeason = "Summer (July-September)",
            growingArea = "Eastern North America"
        ),
        "gaura" to FlowerInfo(
            commonName = "Gaura",
            scientificName = "Gaura lindheimeri",
            growingSeason = "Spring to fall",
            growingArea = "Southern United States, Texas"
        ),
        "gazania" to FlowerInfo(
            commonName = "Gazania",
            scientificName = "Gazania rigens",
            growingSeason = "Spring to fall",
            growingArea = "South Africa"
        ),
        "geranium" to FlowerInfo(
            commonName = "Geranium",
            scientificName = "Pelargonium zonale",
            growingSeason = "Spring to fall",
            growingArea = "South Africa, cultivated worldwide"
        ),
        "giant white arum lily" to FlowerInfo(
            commonName = "Giant White Arum Lily",
            scientificName = "Zantedeschia aethiopica",
            growingSeason = "Spring to summer",
            growingArea = "South Africa"
        ),
        "globe thistle" to FlowerInfo(
            commonName = "Globe Thistle",
            scientificName = "Echinops ritro",
            growingSeason = "Summer (July-August)",
            growingArea = "Europe, Asia"
        ),
        "globe-flower" to FlowerInfo(
            commonName = "Globe Flower",
            scientificName = "Trollius europaeus",
            growingSeason = "Late spring to early summer",
            growingArea = "Europe, mountainous regions"
        ),
        "grape hyacinth" to FlowerInfo(
            commonName = "Grape Hyacinth",
            scientificName = "Muscari armeniacum",
            growingSeason = "Early spring",
            growingArea = "Mediterranean, Europe, Asia"
        ),
        "great masterwort" to FlowerInfo(
            commonName = "Great Masterwort",
            scientificName = "Astrantia major",
            growingSeason = "Summer (June-August)",
            growingArea = "Europe, mountainous regions"
        ),
        "hard-leaved pocket orchid" to FlowerInfo(
            commonName = "Hard-leaved Pocket Orchid",
            scientificName = "Calypso bulbosa",
            growingSeason = "Spring to early summer",
            growingArea = "Northern regions, boreal forests"
        ),
        "hibiscus" to FlowerInfo(
            commonName = "Hibiscus",
            scientificName = "Hibiscus rosa-sinensis",
            growingSeason = "Year-round in warm climates",
            growingArea = "Tropical Asia, cultivated worldwide"
        ),
        "hippeastrum" to FlowerInfo(
            commonName = "Hippeastrum",
            scientificName = "Hippeastrum hybridum",
            growingSeason = "Winter to spring",
            growingArea = "South America, cultivated worldwide"
        ),
        "japanese anemone" to FlowerInfo(
            commonName = "Japanese Anemone",
            scientificName = "Anemone hupehensis",
            growingSeason = "Late summer to fall",
            growingArea = "East Asia, China, Japan"
        ),
        "king protea" to FlowerInfo(
            commonName = "King Protea",
            scientificName = "Protea cynaroides",
            growingSeason = "Winter to spring",
            growingArea = "South Africa, Cape region"
        ),
        "lenten rose" to FlowerInfo(
            commonName = "Lenten Rose",
            scientificName = "Helleborus orientalis",
            growingSeason = "Late winter to early spring",
            growingArea = "Europe, Asia Minor"
        ),
        "lotus" to FlowerInfo(
            commonName = "Lotus",
            scientificName = "Nelumbo nucifera",
            growingSeason = "Summer (June-August)",
            growingArea = "Asia, aquatic environments"
        ),
        "love in the mist" to FlowerInfo(
            commonName = "Love in the Mist",
            scientificName = "Nigella damascena",
            growingSeason = "Spring to early summer",
            growingArea = "Mediterranean, Europe"
        ),
        "magnolia" to FlowerInfo(
            commonName = "Magnolia",
            scientificName = "Magnolia grandiflora",
            growingSeason = "Spring to early summer",
            growingArea = "Southeastern United States, Asia"
        ),
        "mallow" to FlowerInfo(
            commonName = "Mallow",
            scientificName = "Malva sylvestris",
            growingSeason = "Spring to fall",
            growingArea = "Europe, Asia, North Africa"
        ),
        "marigold" to FlowerInfo(
            commonName = "Marigold",
            scientificName = "Tagetes patula",
            growingSeason = "Spring to fall",
            growingArea = "Mexico, Central America, cultivated worldwide"
        ),
        "mexican aster" to FlowerInfo(
            commonName = "Mexican Aster",
            scientificName = "Cosmos bipinnatus",
            growingSeason = "Summer to fall",
            growingArea = "Mexico, Central America"
        ),
        "mexican petunia" to FlowerInfo(
            commonName = "Mexican Petunia",
            scientificName = "Ruellia simplex",
            growingSeason = "Spring to fall",
            growingArea = "Mexico, Central America"
        ),
        "monkshood" to FlowerInfo(
            commonName = "Monkshood",
            scientificName = "Aconitum napellus",
            growingSeason = "Late summer to early fall",
            growingArea = "Europe, mountainous regions"
        ),
        "moon orchid" to FlowerInfo(
            commonName = "Moon Orchid",
            scientificName = "Phalaenopsis amabilis",
            growingSeason = "Year-round in tropical climates",
            growingArea = "Southeast Asia, tropical regions"
        ),
        "morning glory" to FlowerInfo(
            commonName = "Morning Glory",
            scientificName = "Ipomoea purpurea",
            growingSeason = "Summer to fall",
            growingArea = "Tropical Americas"
        ),
        "orange dahlia" to FlowerInfo(
            commonName = "Orange Dahlia",
            scientificName = "Dahlia pinnata",
            growingSeason = "Summer to fall",
            growingArea = "Mexico, Central America"
        ),
        "osteospermum" to FlowerInfo(
            commonName = "Osteospermum",
            scientificName = "Osteospermum ecklonis",
            growingSeason = "Spring to fall",
            growingArea = "South Africa"
        ),
        "oxeye daisy" to FlowerInfo(
            commonName = "Oxeye Daisy",
            scientificName = "Leucanthemum vulgare",
            growingSeason = "Late spring to early summer",
            growingArea = "Europe, naturalized worldwide"
        ),
        "passion flower" to FlowerInfo(
            commonName = "Passion Flower",
            scientificName = "Passiflora caerulea",
            growingSeason = "Summer to fall",
            growingArea = "South America, tropical regions"
        ),
        "pelargonium" to FlowerInfo(
            commonName = "Pelargonium",
            scientificName = "Pelargonium peltatum",
            growingSeason = "Spring to fall",
            growingArea = "South Africa"
        ),
        "peruvian lily" to FlowerInfo(
            commonName = "Peruvian Lily",
            scientificName = "Alstroemeria aurea",
            growingSeason = "Summer (June-August)",
            growingArea = "South America, Andes"
        ),
        "petunia" to FlowerInfo(
            commonName = "Petunia",
            scientificName = "Petunia hybrida",
            growingSeason = "Spring to fall",
            growingArea = "South America, cultivated worldwide"
        ),
        "pincushion flower" to FlowerInfo(
            commonName = "Pincushion Flower",
            scientificName = "Scabiosa atropurpurea",
            growingSeason = "Summer to fall",
            growingArea = "Mediterranean, Europe"
        ),
        "pink primrose" to FlowerInfo(
            commonName = "Pink Primrose",
            scientificName = "Primula rosea",
            growingSeason = "Early spring",
            growingArea = "Himalayas, mountainous regions"
        ),
        "pink-yellow dahlia" to FlowerInfo(
            commonName = "Pink-Yellow Dahlia",
            scientificName = "Dahlia variabilis",
            growingSeason = "Summer to fall",
            growingArea = "Mexico, Central America"
        ),
        "poinsettia" to FlowerInfo(
            commonName = "Poinsettia",
            scientificName = "Euphorbia pulcherrima",
            growingSeason = "Winter (December-February)",
            growingArea = "Mexico, Central America"
        ),
        "primula" to FlowerInfo(
            commonName = "Primula",
            scientificName = "Primula vulgaris",
            growingSeason = "Early spring",
            growingArea = "Europe, Asia"
        ),
        "prince of wales feathers" to FlowerInfo(
            commonName = "Prince of Wales Feathers",
            scientificName = "Celosia argentea",
            growingSeason = "Summer to fall",
            growingArea = "Tropical Africa, Asia"
        ),
        "purple coneflower" to FlowerInfo(
            commonName = "Purple Coneflower",
            scientificName = "Echinacea purpurea",
            growingSeason = "Summer (July-September)",
            growingArea = "Eastern North America"
        ),
        "red ginger" to FlowerInfo(
            commonName = "Red Ginger",
            scientificName = "Alpinia purpurata",
            growingSeason = "Year-round in tropical climates",
            growingArea = "Pacific Islands, tropical regions"
        ),
        "rose" to FlowerInfo(
            commonName = "Rose",
            scientificName = "Rosa gallica",
            growingSeason = "Spring to fall",
            growingArea = "Temperate regions worldwide"
        ),
        "ruby-lipped cattleya" to FlowerInfo(
            commonName = "Ruby-lipped Cattleya",
            scientificName = "Cattleya labiata",
            growingSeason = "Fall to winter",
            growingArea = "South America, tropical regions"
        ),
        "siam tulip" to FlowerInfo(
            commonName = "Siam Tulip",
            scientificName = "Curcuma alismatifolia",
            growingSeason = "Summer to fall",
            growingArea = "Southeast Asia, Thailand"
        ),
        "silverbush" to FlowerInfo(
            commonName = "Silverbush",
            scientificName = "Convolvulus cneorum",
            growingSeason = "Spring to summer",
            growingArea = "Mediterranean, Europe"
        ),
        "snapdragon" to FlowerInfo(
            commonName = "Snapdragon",
            scientificName = "Antirrhinum majus",
            growingSeason = "Spring to fall",
            growingArea = "Mediterranean, Europe"
        ),
        "spear thistle" to FlowerInfo(
            commonName = "Spear Thistle",
            scientificName = "Cirsium vulgare",
            growingSeason = "Summer (July-September)",
            growingArea = "Europe, Asia, naturalized worldwide"
        ),
        "spring crocus" to FlowerInfo(
            commonName = "Spring Crocus",
            scientificName = "Crocus vernus",
            growingSeason = "Early spring (March-April)",
            growingArea = "Europe, mountainous regions"
        ),
        "stemless gentian" to FlowerInfo(
            commonName = "Stemless Gentian",
            scientificName = "Gentiana acaulis",
            growingSeason = "Late spring to early summer",
            growingArea = "European Alps, mountainous regions"
        ),
        "sunflower" to FlowerInfo(
            commonName = "Sunflower",
            scientificName = "Helianthus annuus",
            growingSeason = "Summer (June-September)",
            growingArea = "North America, grown worldwide"
        ),
        "sweet pea" to FlowerInfo(
            commonName = "Sweet Pea",
            scientificName = "Lathyrus odoratus",
            growingSeason = "Spring to early summer",
            growingArea = "Mediterranean, Europe"
        ),
        "sweet william" to FlowerInfo(
            commonName = "Sweet William",
            scientificName = "Dianthus barbatus",
            growingSeason = "Late spring to early summer",
            growingArea = "Europe, Asia"
        ),
        "sword lily" to FlowerInfo(
            commonName = "Sword Lily",
            scientificName = "Gladiolus communis",
            growingSeason = "Summer (June-August)",
            growingArea = "Mediterranean, Europe, Africa"
        ),
        "thorn apple" to FlowerInfo(
            commonName = "Thorn Apple",
            scientificName = "Datura stramonium",
            growingSeason = "Summer to fall",
            growingArea = "Central America, naturalized worldwide"
        ),
        "tiger lily" to FlowerInfo(
            commonName = "Tiger Lily",
            scientificName = "Lilium lancifolium",
            growingSeason = "Summer (July-August)",
            growingArea = "East Asia, China, Korea"
        ),
        "toad lily" to FlowerInfo(
            commonName = "Toad Lily",
            scientificName = "Tricyrtis hirta",
            growingSeason = "Late summer to fall",
            growingArea = "East Asia, Japan"
        ),
        "tree mallow" to FlowerInfo(
            commonName = "Tree Mallow",
            scientificName = "Malva arborea",
            growingSeason = "Summer (June-September)",
            growingArea = "Mediterranean, Europe"
        ),
        "tree poppy" to FlowerInfo(
            commonName = "Tree Poppy",
            scientificName = "Romneya coulteri",
            growingSeason = "Summer (July-September)",
            growingArea = "California, Southwestern United States"
        ),
        "trumpet creeper" to FlowerInfo(
            commonName = "Trumpet Creeper",
            scientificName = "Campsis radicans",
            growingSeason = "Summer (June-September)",
            growingArea = "Southeastern United States"
        ),
        "tulip" to FlowerInfo(
            commonName = "Tulip",
            scientificName = "Tulipa gesneriana",
            growingSeason = "Spring (March-May)",
            growingArea = "Central Asia, Netherlands, temperate regions"
        ),
        "wallflower" to FlowerInfo(
            commonName = "Wallflower",
            scientificName = "Erysimum cheiri",
            growingSeason = "Spring to early summer",
            growingArea = "Europe, Mediterranean"
        ),
        "water lily" to FlowerInfo(
            commonName = "Water Lily",
            scientificName = "Nymphaea alba",
            growingSeason = "Summer (June-September)",
            growingArea = "Europe, Asia, aquatic environments"
        ),
        "watercress" to FlowerInfo(
            commonName = "Watercress",
            scientificName = "Nasturtium officinale",
            growingSeason = "Spring to fall",
            growingArea = "Europe, Asia, aquatic environments"
        ),
        "wild pansy" to FlowerInfo(
            commonName = "Wild Pansy",
            scientificName = "Viola tricolor",
            growingSeason = "Spring to fall",
            growingArea = "Europe, temperate regions"
        ),
        "windflower" to FlowerInfo(
            commonName = "Windflower",
            scientificName = "Anemone coronaria",
            growingSeason = "Spring (March-May)",
            growingArea = "Mediterranean, Europe"
        ),
        "yellow iris" to FlowerInfo(
            commonName = "Yellow Iris",
            scientificName = "Iris pseudacorus",
            growingSeason = "Late spring to early summer",
            growingArea = "Europe, Asia, wetland areas"
        )
    )

    fun getFlowerInfo(flowerName: String): FlowerInfo? {
        return flowerDetails[flowerName.lowercase()]
    }

    fun getAllFlowers(): List<FlowerInfo> {
        return flowerDetails.values.toList()
    }

    fun getFlowersByGrowingSeason(season: String): List<FlowerInfo> {
        return flowerDetails.values.filter {
            it.growingSeason.contains(season, ignoreCase = true)
        }
    }

    fun getFlowersByRegion(region: String): List<FlowerInfo> {
        return flowerDetails.values.filter {
            it.growingArea.contains(region, ignoreCase = true)
        }
    }
}
