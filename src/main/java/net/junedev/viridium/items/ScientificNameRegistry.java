package net.junedev.viridium.items;

import java.util.HashMap;
import java.util.Map;

public final class ScientificNameRegistry {

    private static final Map<String, String> SCIENTIFIC_NAMES = new HashMap<>();

    public static void preInit() {
        // Large Trees
        register("viridium:ohia_lehua", "Metrosideros polymorpha");
        register("viridium:ahuehuete", "Taxodium mucronatum");
        register("viridium:red_alder", "Alnus rubra");
        register("viridium:amaranth", "Peltogyne purpurea");
        register("viridium:american_chestnut", "Castanea dentata");
        register("viridium:american_sycamore", "Platanus occidentalis");
        register("viridium:angelim", "Dinizia excelsa");
        register("viridium:apple", "Malus domestica");
        register("viridium:arcane_willow", "Salix arcana");
        register("viridium:argentide_oak", "Quercus argentifolia");
        register("viridium:ash", "Fraxinus excelsior");
        register("viridium:bald_cypress", "Taxodium distichum");
        register("viridium:balsa", "Ochroma pyramidale");
        register("viridium:balsam_poplar", "Populus balsamifera");
        register("viridium:banyan", "Ficus benghalensis");
        register("viridium:baobab", "Adansonia grandidieri");
        register("viridium:black_locust", "Robinia pseudoacacia");
        register("viridium:black_oak", "Quercus velutina");
        register("viridium:black_pine", "Pinus nigra");
        register("viridium:boab", "Adansonia gregorii");
        register("viridium:brasil_nut", "Bertholletia excelsa");
        register("viridium:brasilwood", "Paubrasilia echinata");
        register("viridium:bristlecone_pine", "Pinus longaeva");
        register("viridium:bur_oak", "Quercus macrocarpa");
        register("viridium:cacao", "Theobroma cacao");
        register("viridium:candlenut", "Aleurites moluccanus");
        register("viridium:chinese_whitewood", "Liriodendron chinense");
        register("viridium:coast_redwood", "Sequoia sempervirens");
        register("viridium:cocobolo", "Dalbergia retusa");
        register("viridium:coconut_palm", "Cocos nucifera");
        register("viridium:coolibah", "Eucalyptus coolabah");
        register("viridium:cork_tree", "Quercus suber");
        register("viridium:daihurian_larch", "Larix gmelinii");
        register("viridium:date_palm", "Phoenix dactylifera");
        register("viridium:dawn_sequoia", "Metasequoia glyptostroboides");
        register("viridium:durian", "Durio zibethinus");

        // Small Trees
        register("viridium:acai_palm", "Euterpe oleracea");
        register("viridium:almond", "Prunus amygdalus");
        register("viridium:apricot", "Prunus armeniaca");
        register("viridium:araguaney", "Handroanthus chrysanthus");
        register("viridium:areca_palm", "Areca catechu");
        register("viridium:autograph_tree", "Clusia rosea");
        register("viridium:avocado", "Persea americana");
        register("viridium:bahia_rosewood", "Dalbergia nigra");
        register("viridium:banana", "Musa acuminata");
        register("viridium:black_spruce", "Picea mariana");
        register("viridium:blackthorn", "Prunus spinosa");
        register("viridium:blue_mahoe", "Hibiscus elatus");
        register("viridium:butternut", "Juglans cinerea");
        register("viridium:callery_pear", "Pyrus calleryana");
        register("viridium:camellia", "Camellia japonica");
        register("viridium:candelabra_aloe", "Aloe arborescens");
        register("viridium:carambola", "Averrhoa carambola");
        register("viridium:cashew", "Anacarduim occidentale");
        register("viridium:chunga", "Astrocaryum standleyanum");
        register("viridium:cinnamon", "Cinnamomum burmanii");
        register("viridium:citron", "Citrus medica");
        register("viridium:coastal_she_oak", "Casuarina equisetifolia");
        register("viridium:common_juniper", "Juniperus communis");
        register("viridium:crape_myrtle", "Lagerstroemia indica");
        register("viridium:cyclamin_cherry", "Prunus cyclamina");
        register("viridium:dibetou", "Lovoa trichilloides");
        register("viridium:douglas_fir", "Pseudotsuga menziesii");
        register("viridium:dragons_blood", "Dracaena cinnabari");

        // Bushes
        register("viridium:acerola", "Malpighia emarginata");
        register("viridium:ainselu", "Rubus ellipticus");
        register("viridium:althea", "Hibiscus syriacus");
        register("viridium:amborella", "Amborella trichopoda");
        register("viridium:bears_breeches", "Acanthus mollis");
        register("viridium:bitterleaf", "Vernonia amygdalina");
        register("viridium:blackberry", "Rubus allegheniensis");
        register("viridium:bog_myrtle", "Myrica gale");
        register("viridium:box_elder", "Acer negundo");
        register("viridium:butterfly_bush", "Buddleja davidii");
        register("viridium:california_sagebrush", "Artemisia californica");
        register("viridium:canadian_yew", "Taxus canadensis");
        register("viridium:cassava", "Manihot esculenta");
        register("viridium:coleus", "Coleus scutellarioides");
        register("viridium:creosote_bush", "Larrea tridentata");
        register("viridium:croton", "Codiaeum variegatum");
        register("viridium:deer_oak", "Quercus sadleriana");
        register("viridium:desert_bloodwood", "Corymbia opaca");
        register("viridium:diamond_leaf_pittosporum", "Auranticarpia rhombifolia");
        register("viridium:dwarf_birch", "Betula nana");
        register("viridium:dwarf_oak", "Quercus intricata");

        // Flowers
        register("viridium:african_lily", "Agapanthus africanus");
        register("viridium:african_star_grass", "Hypoxis hemerocallidea");
        register("viridium:african_violets", "Streptocarpus ionathus");
        register("viridium:airplane_plant", "Crassula perfoliata");
        register("viridium:akiohala", "Hibiscus furcellatus");
        register("viridium:alligator_flag", "Thalia geniculata");
        register("viridium:aloe_vera", "Aloe vera");
        register("viridium:alstroemeria", "Alstroemeria pelegrina");
        register("viridium:alula", "Brighamia insignis");
        register("viridium:alumroot", "Heuchera elgans");
        register("viridium:ambrette", "Abelmoschus moschatus");
        register("viridium:anise_hyssop", "Agastache foeniculum");
        register("viridium:argentine_saltroot", "Halophytum ameghinoi");
        register("viridium:ashwagandha", "Withania somnifera");
        register("viridium:asian_bleeding_heart", "Lamprocapnos spectabilis");
        register("viridium:aster", "Aster amellus");
        register("viridium:auricula", "Primula auricula");
        register("viridium:australian_sundew", "Drosera falconeri");
        register("viridium:autumn_crocus", "Colchicum autumnale");
        register("viridium:azure_bluet", "Houstonia caerulea");
        register("viridium:beach_macarthuria", "Macarthuria australis");
        register("viridium:beebalm", "Monarda fistulosa");
        register("viridium:belladonna_lily", "Amaryllis belladonna");
        register("viridium:bethroot", "Trillium erectum");
        register("viridium:bird_of_paradise", "Strelitzia reginae");
        register("viridium:tacca_chantrieri", "Tacca chantrieri");
        register("viridium:black_hellebore", "Helleborus niger");
        register("viridium:black_iris", "Iris chrysographis");
        register("viridium:black_sage", "Salvia mellifera");
        register("viridium:blood_lily", "Haemanthus coccineus");
        register("viridium:blue_agave", "Agave tequilana");
        register("viridium:blue_ginger", "Dichorisandra thrysiflora");
        register("viridium:blueberry", "Vaccinium myrtilloides");
        register("viridium:bluebonnet", "Lupinus texensis");
        register("viridium:bluethread", "Burmannia disticha");
        register("viridium:bog_rosemary", "Andromeda polifolia");
        register("viridium:bolivian_waterlily", "Victoria boliviana");
        register("viridium:butterfly_milkweed", "Asclepias tuberosa");
        register("viridium:cabbage", "Brassica oleracea");
        register("viridium:calla_lily", "Zantedischia aethiopica");
        register("viridium:cape_heath", "Erica capensis");
        register("viridium:cape_sundew", "Drosera capensis");
        register("viridium:carnation", "Dianthus caryophyllus");
        register("viridium:carolina_cranesbill", "Geraium carolianum");
        register("viridium:carolina_lily", "Lilium michauxii");
        register("viridium:carrot", "Daucus carota");
        register("viridium:catnip", "Nepeta cataria");
        register("viridium:celadine_poppy", "Stylophorum diphyllum");
        register("viridium:agave_americana", "Agave americana");
        register("viridium:chamomile", "Matricaria chamomila");
        register("viridium:checkered_vanda", "Vanda tessellata");
        register("viridium:chicory", "Cichorium intybis");
        register("viridium:chocolate_cosmos", "Cosmos atrosanguineus");
        register("viridium:christmas_cactus", "Schlumbergera russelliana");
        register("viridium:chrysanthemum", "Chrysanthemum indicum");
        register("viridium:colorado_columbine", "Aquilegia coerulea");
        register("viridium:common_peony", "Paeonia officinalis");
        register("viridium:coralbells", "Heuchera sanguinea");
        register("viridium:corn_poppy", "Papaver rhoeas");
        register("viridium:cornflower", "Centaurea cyanus");
        register("viridium:corpse_flower", "Amorphophallus titanum");
        register("viridium:cotton", "Gossypium hirsutum");
        register("viridium:cotton_headed_snow_lotus", "Sassurea laniceps");
        register("viridium:cow_parsley", "Anthriscus sylvestris");
        register("viridium:coyote_mint", "Monardella odoratissima");
        register("viridium:creeping_thistle", "Cirsium arvense");
        register("viridium:cumani", "Costus spicatus");
        register("viridium:cutleaf_anemone", "Anemone multifida");
        register("viridium:daffodil", "Narcissus poeticus");
        register("viridium:dahlia", "Dahlia pinnata");
        register("viridium:dandelion", "Taraxacum officinale");
        register("viridium:deerfoot", "Carphephorus odoratissimus");
        register("viridium:delphinium", "Delphinium elatum");
        register("viridium:dog_violet", "Viola reichenbachiana");
        register("viridium:dogfennel", "Eupatorium capillifolium");
        register("viridium:dragon_lily", "Dracunculus vulgaris");
        register("viridium:duckweed", "Spirodela polyrhiza");
        register("viridium:dunegrass", "Swallenia alexandrae");
        register("viridium:dwarf_furze", "Ulex galli");
        register("viridium:dwarf_larkspur", "Delphinium tricome");

        // Grasses
        register("viridium:african_rice", "Oryza glaberrima");
        register("viridium:alpine_timothy", "Phleum alpinum");
        register("viridium:asian_rice", "Oryza sativa");
        register("viridium:barley", "Hordeum vulgare");
        register("viridium:bear_grass", "Xerophyllum tenax");
        register("viridium:bergbamboes", "Elegia capensis");
        register("viridium:bermuda_grass", "Cynodon dactylom");
        register("viridium:triodia_pungens", "Triodia pungens");
        register("viridium:bluegrass", "Poa pratensis");
        register("viridium:cattail", "Typha latifolia");
        register("viridium:cogongrass", "Imperata cylindrica");
        register("viridium:common_reed", "Phragmites australis");
        register("viridium:coontail", "Ceratophyllum demersum");
        register("viridium:cordgrass", "Sporobolus michauxianus");
        register("viridium:crimson_fountaingrass", "Cenchrus setaceus");

        // Ferns
        register("viridium:autumn_fern", "Dryopteris erythrosora");
        register("viridium:birds_nest_fern", "Asplenium nidus");
        register("viridium:bracken", "Pteridium aquilinum");
        register("viridium:christmas_fern", "Polystichum acristichoides");
        register("viridium:cinnamon_fern", "Osmundastrum cinnamoeum");
        register("viridium:deer_fern", "Struthiopteris spicant");

        // Vines
        register("viridium:arctic_willow", "Salix arctica");
        register("viridium:brasilian_jasmine", "Mandevilla sanderi");
        register("viridium:chestnut_vine", "Tetrastigma leucostaphylum");
        register("viridium:climbing_fig", "Ficus pumila");
        register("viridium:common_ivy", "Hedera helix");
        register("viridium:cranberry", "Vaccinium oxycoccos");
        register("viridium:creeping_juniper", "Juniperus horizontalis");

        // Shrooms
        register("viridium:aborted_entoloma", "Entoloma abortivum");
        register("viridium:common_morel", "Morella esculenta");
        register("viridium:death_cap", "Amanita phalloides");

        // Fauna
        register("viridium:acorn_barnacle", "Semibalanus balanoides");
        register("viridium:blue_rice_coral", "Montipella flabellata");
        register("viridium:bubble_coral", "Plerogyra sinulosa");
    }

    private static void register(String id, String name) {
        SCIENTIFIC_NAMES.put(id, name);
    }

    public static String getScientificName(String id) {
        return SCIENTIFIC_NAMES.getOrDefault(id, "Tonto Quien Lo Lea");
    }
}
