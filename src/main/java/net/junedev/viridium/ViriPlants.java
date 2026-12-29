package net.junedev.viridium;

import java.util.function.Function;

import net.junedev.viridium.blocks.sets.WoodBlockSet;
import net.junedev.viridium.blocks.sets.large_tree.AmericanChestnutBlockSet;
import net.junedev.viridium.blocks.sets.large_tree.BurntLeavesTreeBlockSet;
import net.junedev.viridium.blocks.sets.large_tree.DriftwoodBlockSet;
import net.junedev.viridium.blocks.sets.large_tree.LargeTreeBlockSet;
import net.junedev.viridium.blocks.sets.large_tree.PalmTreeBlockSet;
import net.junedev.viridium.blocks.sets.large_tree.RubberTreeBlockSet;
import net.junedev.viridium.blocks.sets.large_tree.WeepingWillowBlockSet;
import net.junedev.viridium.blocks.sets.small_tree.SmallTreeBlockSet;
import net.junedev.viridium.blocks.vanilike.BaseSeedling;
import net.junedev.viridium.items.BaseSeed;
import net.junedev.viridium.plants.PlantCategory;
import net.junedev.viridium.plants.PlantRegistry;
import net.junedev.viridium.plants.PlantType;
import net.junedev.viridium.plants.forms.BushForm;
import net.junedev.viridium.plants.forms.FernForm;
import net.junedev.viridium.plants.forms.FlowerForm;
import net.junedev.viridium.plants.forms.GroundCoverForm;
import net.junedev.viridium.plants.forms.SmallGrassForm;
import net.junedev.viridium.plants.forms.TallPlantForm;
import net.junedev.viridium.plants.forms.WoodSetForm;
import net.minecraft.block.Block;

public final class ViriPlants {

    private ViriPlants() {}

    public static void createAllBlocks() {
        PlantRegistry.createAllBlocks();
    }

    // ===== Bushes =====
    public static final PlantType<Block> ACEROLA = bush("acerola");
    public static final PlantType<Block> AINSELU = bush("ainselu");
    public static final PlantType<Block> ALTHEA = bush("althea");
    public static final PlantType<Block> AMBORELLA = bush("amborella");
    public static final PlantType<Block> BAY_CEDAR = bush("bay_cedar");
    public static final PlantType<Block> BEARS_BREECHES = bush("bears_breeches");
    public static final PlantType<Block> BITTERLEAF = bush("bitterleaf");
    public static final PlantType<Block> BLACKBERRY = bush("blackberry");
    public static final PlantType<Block> BOG_MYRTLE = bush("bog_myrtle");
    public static final PlantType<Block> BUTTERFLY_BUSH = bush("butterfly_bush");
    public static final PlantType<Block> CALIFORNIA_SAGEBRUSH = bush("california_sagebrush");
    public static final PlantType<Block> CAPER = bush("caper");
    public static final PlantType<Block> CASSAVA = bush("cassava");
    public static final PlantType<Block> CHILI_PEPPER = bush("chili_pepper");
    public static final PlantType<Block> COCA = bush("coca");
    public static final PlantType<Block> COCOPLUM = bush("cocoplum");
    public static final PlantType<Block> COFFEE_SENNA = bush("coffee_senna");
    public static final PlantType<Block> COLEUS = bush("coleus");
    public static final PlantType<Block> CORAIL = bush("corail");
    public static final PlantType<Block> CREOSOTE_BUSH = bush("creosote_bush");
    public static final PlantType<Block> CROTON = bush("croton");
    public static final PlantType<Block> DEER_OAK = bush("deer_oak");
    public static final PlantType<Block> DWARF_BIRCH = bush("dwarf_birch");
    public static final PlantType<Block> DWARF_OAK = bush("dwarf_oak");
    public static final PlantType<Block> ELDERBERRY = bush("elderberry");
    public static final PlantType<Block> EUPHRONIA = bush("euphronia");
    public static final PlantType<Block> FALSE_INDIGO = bush("false_indigo");
    public static final PlantType<Block> FOUR_OCLOCK = bush("four_oclock");
    public static final PlantType<Block> GOLDEN_WATTLE = bush("golden_wattle");
    public static final PlantType<Block> GOOSEBERRY = bush("gooseberry");
    public static final PlantType<Block> GORSE = bush("gorse");
    public static final PlantType<Block> GYMPIE_GYMPIE = bush("gympie_gympie");
    public static final PlantType<Block> HAIRY_APPLEBERRY = bush("hairy_appleberry");
    public static final PlantType<Block> HONEYSUCKLE = bush("honeysuckle");
    public static final PlantType<Block> INDIGO = bush("indigo");
    public static final PlantType<Block> JAPANESE_ANDROMEDA = bush("japanese_andromeda");
    public static final PlantType<Block> KINNIKINNICK = bush("kinnikinnick");
    public static final PlantType<Block> KOKI_O_ONO = bush("koki_o_ono");
    public static final PlantType<Block> KUDZU = bush("kudzu");
    public static final PlantType<Block> KUTJERA = bush("kutjera");
    public static final PlantType<Block> MA_O_HAU_HELE = bush("ma_o_hau_hele");
    public static final PlantType<Block> OAKLEAF_HYDRANGEA = bush("oakleaf_hydrangea");
    public static final PlantType<Block> OLDMAN_SALTBUSH = bush("oldman_saltbush");
    public static final PlantType<Block> PASSIONFRUIT = bush("passionfruit");
    public static final PlantType<Block> POINSETTIA = bush("poinsettia");
    public static final PlantType<Block> POISON_HEMLOCK = bush("poison_hemlock");
    public static final PlantType<Block> POMEGRANATE = bush("pomegranate");
    public static final PlantType<Block> PRICKLY_WILD_ROSE = bush("prickly_wild_rose");
    public static final PlantType<Block> QANTU = bush("qantu");
    public static final PlantType<Block> QUANDONG = bush("quandong");
    public static final PlantType<Block> RASPBERRY = bush("raspberry");
    public static final PlantType<Block> REDCURRANT = bush("redcurrant");
    public static final PlantType<Block> RENOSTERBOS = bush("renosterbos");
    public static final PlantType<Block> RHODODENDRON = bush("rhododendron");
    public static final PlantType<Block> ROSE_SHRUB = bush("rose_shrub");
    public static final PlantType<Block> SANDHILL_WATTLE = bush("sandhill_wattle");
    public static final PlantType<Block> SATSUKI_AZALEA = bush("satsuki_azalea");
    public static final PlantType<Block> SHAWIASH = bush("shawiash");
    public static final PlantType<Block> SILVERLEAF_HYDRANGEA = bush("silverleaf_hydrangea");
    public static final PlantType<Block> SOURSOP = bush("soursop");
    public static final PlantType<Block> STAGHORN_SUMAC = bush("staghorn_sumac");
    public static final PlantType<Block> SWEETSOP = bush("sweetsop");
    public static final PlantType<Block> TEA = bush("tea");
    public static final PlantType<Block> TI_PLANT = bush("ti_plant");
    public static final PlantType<Block> TRUE_MYRTLE = bush("true_myrtle");
    public static final PlantType<Block> UMHLONISHWA = bush("umhlonishwa");
    public static final PlantType<Block> VELVET_PHILODENDRON = bush("velvet_philodendron");
    public static final PlantType<Block> WAYFARER = bush("wayfarer");
    public static final PlantType<Block> WEDDING_BUSH = bush("wedding_bush");
    public static final PlantType<Block> WILD_ROSEMARY = bush("wild_rosemary");

    // ===== Small Trees =====
    public static final PlantType<SmallTreeBlockSet> ACAI = smallTree("acai");
    public static final PlantType<SmallTreeBlockSet> ALMOND = smallTreeNut("almond");
    public static final PlantType<SmallTreeBlockSet> APRICOT = smallTreeFruit("apricot");
    public static final PlantType<SmallTreeBlockSet> ARAGUANEY = smallTree("araguaney");
    public static final PlantType<SmallTreeBlockSet> ARECA = smallTreeNut("areca");
    public static final PlantType<SmallTreeBlockSet> AUTOGRAPH_TREE = smallTree("autograph_tree");
    public static final PlantType<SmallTreeBlockSet> AVOCADO = smallTreeFruit("avocado");
    public static final PlantType<SmallTreeBlockSet> BAHIA_ROSEWOOD = smallTree("bahia_rosewood");
    // public static final PlantType<SmallTreeBlockSet> BANANA TODO: frondy trees
    public static final PlantType<SmallTreeBlockSet> BLACK_SPRUCE = smallTreeCone("black_spruce");
    public static final PlantType<SmallTreeBlockSet> BLACKTHORN = smallTreeFruit("blackthorn");
    public static final PlantType<SmallTreeBlockSet> BLUE_MAHOE = smallTree("blue_mahoe");
    public static final PlantType<SmallTreeBlockSet> BOX_ELDER = smallTree("box_elder");
    public static final PlantType<SmallTreeBlockSet> BUTTERNUT = smallTreeNut("butternut");
    public static final PlantType<SmallTreeBlockSet> CALLERY_PEAR = smallTree("callery_pear");
    public static final PlantType<SmallTreeBlockSet> CAMELLIA = smallTree("camellia");
    public static final PlantType<SmallTreeBlockSet> CANDELABRA_ALOE = smallTree("candelabra_aloe"); // TODO: add flower
    public static final PlantType<SmallTreeBlockSet> CARAMBOLA = smallTreeFruit("carambola");
    public static final PlantType<SmallTreeBlockSet> CASHEW = smallTreeNut("cashew");
    public static final PlantType<SmallTreeBlockSet> CEIBO = smallTree("ceibo");
    public static final PlantType<SmallTreeBlockSet> CHUNGA = smallTreeFruit("chunga");
    public static final PlantType<SmallTreeBlockSet> CINNAMON = smallTree("cinnamon");
    public static final PlantType<SmallTreeBlockSet> CITRON = smallTreeFruit("citron");
    public static final PlantType<SmallTreeBlockSet> COASTAL_SHEOAK = smallTree("coastal_sheoak");
    public static final PlantType<SmallTreeBlockSet> COMMON_JUNIPER = smallTreeFruit("common_juniper");
    public static final PlantType<SmallTreeBlockSet> CRABAPPLE = smallTreeFruit("crabapple");
    public static final PlantType<SmallTreeBlockSet> CRAPE_MYRTLE = smallTree("crape_myrtle");
    public static final PlantType<SmallTreeBlockSet> DESERT_BLOODWOOD = smallTree("desert_bloodwood");
    public static final PlantType<SmallTreeBlockSet> DIAMOND_LEAF_PITTOSPORUM = smallTree("diamond_leaf_pittosporum");
    // public static final PlantType<SmallTreeBlockSet> ENSETE TODO: frond tree
    public static final PlantType<SmallTreeBlockSet> FLAME_OF_THE_FOREST = smallTree("flame_of_the_forest");
    public static final PlantType<SmallTreeBlockSet> FLOWERING_DOGWOOD = smallTree("flowering_dogwood");
    public static final PlantType<SmallTreeBlockSet> GHAF = smallTree("ghaf");
    public static final PlantType<SmallTreeBlockSet> GIANT_BAMBOO = bambooTree("giant_bamboo", 3, 4, false);
    public static final PlantType<SmallTreeBlockSet> GOLDEN_SHOWER = smallTree("golden_shower");
    public static final PlantType<SmallTreeBlockSet> HAZEL = smallTreeNut("hazel");
    public static final PlantType<SmallTreeBlockSet> HOLLY = smallTreeFruit("holly");
    public static final PlantType<SmallTreeBlockSet> HUASAI = smallTree("huasai"); // TODO fruit blocks
    public static final PlantType<SmallTreeBlockSet> JABUTICABA = smallTreeFruit("jabuticaba");
    public static final PlantType<SmallTreeBlockSet> JACARANDA = smallTree("jacaranda");
    public static final PlantType<SmallTreeBlockSet> JACARE = smallTree("jacare");
    public static final PlantType<SmallTreeBlockSet> JAPANESE_MAPLE = smallTree("japanese_maple");
    public static final PlantType<SmallTreeBlockSet> JOSHUA_TREE = smallTreeFruit("joshua_tree");
    public static final PlantType<SmallTreeBlockSet> JUNEBERRY = smallTreeFruit("juneberry");
    public static final PlantType<SmallTreeBlockSet> KITHUL = smallTree("kithul");
    public static final PlantType<SmallTreeBlockSet> KOAIA = smallTree("koaia");
    public static final PlantType<SmallTreeBlockSet> KOKI_O_KEA = smallTree("koki_o_kea");
    public static final PlantType<SmallTreeBlockSet> KOYAMAKI = smallTreeCone("koyamaki");
    public static final PlantType<SmallTreeBlockSet> KUMQUAT = smallTreeFruit("kumquat");
    public static final PlantType<SmallTreeBlockSet> LAMA = smallTree("lama");
    public static final PlantType<SmallTreeBlockSet> LEMON_MYRTLE = smallTree("lemon_myrtle");
    public static final PlantType<SmallTreeBlockSet> LILAC = smallTree("lilac");
    public static final PlantType<SmallTreeBlockSet> MANCHINEEL = smallTree("manchineel");
    public static final PlantType<SmallTreeBlockSet> MANDARIN = smallTreeFruit("mandarin");
    public static final PlantType<SmallTreeBlockSet> MELINJO = smallTreeNut("melinjo");
    public static final PlantType<SmallTreeBlockSet> MIMOSA = smallTree("mimosa");
    public static final PlantType<SmallTreeBlockSet> MOUNTAIN_SILVERBELL = smallTree("mountain_silverbell");
    public static final PlantType<SmallTreeBlockSet> MULGA = smallTree("mulga");
    // public static final PlantType<SmallTreeBlockSet> NIPA //TODO: frond tree
    public static final PlantType<SmallTreeBlockSet> OIL_PALM = smallTreeFruit("oil_palm");
    public static final PlantType<SmallTreeBlockSet> OLIVE = smallTreeFruit("olive");
    public static final PlantType<SmallTreeBlockSet> OSAGE_ORANGE = smallTreeFruit("osage_orange");
    public static final PlantType<SmallTreeBlockSet> PACIFIC_YEW = smallTree("pacific_yew");
    public static final PlantType<SmallTreeBlockSet> PALO_VERDE = smallTree("palo_verde");
    public static final PlantType<SmallTreeBlockSet> PAPAYA = smallTreeFruit("papaya");
    public static final PlantType<SmallTreeBlockSet> PAPEDA = smallTreeFruit("papeda");
    public static final PlantType<SmallTreeBlockSet> PAPERBARK_MAPLE = smallTree("paperbark_maple");
    public static final PlantType<SmallTreeBlockSet> PAWPAW = smallTreeFruit("pawpaw");
    public static final PlantType<SmallTreeBlockSet> PEACH = smallTreeFruit("peach");
    public static final PlantType<SmallTreeBlockSet> PEAR = smallTreeFruit("pear");
    public static final PlantType<SmallTreeBlockSet> PERSIMMON = smallTreeFruit("persimmon");
    public static final PlantType<SmallTreeBlockSet> PINK_LAPACHO = smallTree("pink_lapacho");
    public static final PlantType<SmallTreeBlockSet> PISTACHIO = smallTreeNut("pistachio");
    // public static final PlantType<SmallTreeBlockSet> PLANTAIN TODO frond trees
    public static final PlantType<SmallTreeBlockSet> PLUM = smallTreeFruit("plum");
    public static final PlantType<SmallTreeBlockSet> POMELO = smallTreeFruit("pomelo");
    public static final PlantType<SmallTreeBlockSet> POSSOMWOOD = smallTree("possomwood");
    public static final PlantType<SmallTreeBlockSet> QUINCE = smallTreeFruit("quince");
    public static final PlantType<SmallTreeBlockSet> QUININE = smallTree("quinine");
    public static final PlantType<SmallTreeBlockSet> QUIVER_TREE = smallTree("quiver_tree");
    public static final PlantType<SmallTreeBlockSet> RED_CINCHONA = smallTree("red_cinchona");
    public static final PlantType<SmallTreeBlockSet> RED_SANDALWOOD = smallTree("red_sandalwood");
    public static final PlantType<SmallTreeBlockSet> REDBUD = smallTree("redbud");
    public static final PlantType<SmallTreeBlockSet> SALAM = smallTree("salam");
    public static final PlantType<SmallTreeBlockSet> SEA_HIBISCUS = smallTree("sea_hibiscus");
    public static final PlantType<SmallTreeBlockSet> SILVERTREE = smallTree("silvertree");
    public static final PlantType<SmallTreeBlockSet> SPIKETHORN_SUFFRUTEX = smallTree("spikethorn_suffrutex");
    public static final PlantType<SmallTreeBlockSet> SUBALPINE_FIR = smallTreeCone("subalpine_fir");
    public static final PlantType<SmallTreeBlockSet> TRAVELLERS_TREE = smallTree("travellers_tree"); // TODO: what
    public static final PlantType<SmallTreeBlockSet> TREE_PRIVET = smallTree("tree_privet");
    public static final PlantType<SmallTreeBlockSet> TREE_RHODODENDRON = smallTree("tree_rhododendron");
    public static final PlantType<SmallTreeBlockSet> UGANDA_GREENHEART = smallTree("uganda_greenheart");
    public static final PlantType<SmallTreeBlockSet> WEEPING_MAPOU = smallTreeFruit("weeping_mapou");
    public static final PlantType<SmallTreeBlockSet> WENGE = smallTree("wenge");
    public static final PlantType<SmallTreeBlockSet> WHAUWHAUPAKU = smallTree("whauwhaupaku");
    public static final PlantType<SmallTreeBlockSet> WHITEBEAM = smallTreeFruit("whitebeam");
    public static final PlantType<SmallTreeBlockSet> WILD_APPLE = smallTreeFruit("wild_apple");
    public static final PlantType<SmallTreeBlockSet> WITCH_HAZEL = smallTree("witch_hazel");
    public static final PlantType<SmallTreeBlockSet> WISTERIA = smallTree("wisteria");
    public static final PlantType<SmallTreeBlockSet> YELLOW_BIRCH = smallTree("yellow_birch");
    public static final PlantType<SmallTreeBlockSet> YOHIMBE = smallTree("yohimbe");

    // ===== Tall Plants =====
    public static final PlantType<Block> AGAVE_AMERICANA_LEAVES = tallPlant("agave_americana_leaves", 2, 30, 1);
    public static final PlantType<Block> WELWITSCHIA_LEAF = tallPlant("welwitschia_leaf", 3, 19, 22);
    public static final PlantType<Block> CORPSE_FLOWER_INFLORESCENCE = tallPlant(
        "corpse_flower_inflorescence",
        2,
        24,
        4);
    public static final PlantType<Block> CORPSE_FLOWER_LEAF = tallPlant("corpse_flower_leaf", 2, 21, 6);
    public static final PlantType<Block> HEMP_LEAF = tallPlant("hemp_leaf", 2, 21, 5);
    public static final PlantType<Block> MONSTERA_LEAF_LARGE = tallPlant("monstera_leaf_large", 2, 13, 9);
    public static final PlantType<Block> ASHWAGANDHA = tallPlant("ashwagandha", 1, 25, 4);
    public static final PlantType<Block> BEAR_GRASS = tallPlant("bear_grass", 2, 14, 9);
    public static final PlantType<Block> BELLADONNA_LILY = tallPlant("belladonna_lily", 2, 15, 8);
    public static final PlantType<Block> BETHROOT = tallPlant("bethroot", 2, 17, 9);
    public static final PlantType<Block> BLACK_SAGE = tallPlant("black_sage", 2, 21, 6);
    public static final PlantType<Block> BLUE_AGAVE = tallPlant("blue_agave", 2, 29, 1);
    public static final PlantType<Block> CALLA_LILY = tallPlant("calla_lily", 1, 18, 6);
    public static final PlantType<Block> CAPE_HEATH = tallPlant("cape_heath", 2, 20, 6);
    public static final PlantType<Block> CATTAIL = tallPlant("cattail", 2, 17, 7);
    public static final PlantType<Block> CATTAIL_TALL = tallPlant("cattail_tall", 2, 13, 10);
    public static final PlantType<Block> CHICORY = tallPlant("chicory", 2, 15, 7);
    public static final PlantType<Block> COGONGRASS = tallPlant("cogongrass", 1, 18, 7);
    public static final PlantType<Block> COGONGRASS_FLOWERING = tallPlant("cogongrass_flowering", 2, 22, 5);
    public static final PlantType<Block> COMMON_REED = tallPlant("common_reed", 2, 17, 7);
    public static final PlantType<Block> CUMANI = tallPlant("cumani", 2, 12, 10);
    public static final PlantType<Block> DELPHINIUM = tallPlant("delphinium", 2, 15, 7);
    public static final PlantType<Block> DOGFENNEL = tallPlant("dogfennel", 2, 13, 7);
    public static final PlantType<Block> DRAGON_LILY = tallPlant("dragon_lily", 2, 22, 6);
    public static final PlantType<Block> ENGLISH_LAVENDER = tallPlant("english_lavender", 2, 16, 8);
    public static final PlantType<Block> FALLING_STARS = tallPlant("falling_stars", 2, 18, 7);
    public static final PlantType<Block> FEZ_ALOE = tallPlant("fez_aloe", 2, 16, 8);
    public static final PlantType<Block> FIREWEED = tallPlant("fireweed", 2, 6, 14);
    public static final PlantType<Block> FOUNTAINGRASS = tallPlant("fountaingrass", 1, 23, 7);
    public static final PlantType<Block> FOUNTAINGRASS_FLOWERING = tallPlant("fountaingrass_flowering", 2, 23, 5);
    public static final PlantType<Block> FOXGLOVE = tallPlant("foxglove", 2, 13, 9);
    public static final PlantType<Block> GARDEN_LUPINE = tallPlant("garden_lupine", 2, 12, 10);
    public static final PlantType<Block> GIANT_AIRPLANT = tallPlant("giant_airplant", 2, 21, 5);
    public static final PlantType<Block> GIANT_GOLDENROD = tallPlant("giant_goldenrod", 2, 14, 9);
    public static final PlantType<Block> GIANT_IRONWEED = tallPlant("giant_ironweed", 2, 11, 10);
    public static final PlantType<Block> GREEN_PITCHER_PLANT = tallPlant("green_pitcher_plant", 2, 8, 12);
    public static final PlantType<Block> HALEAKALA_SILVERSWORD = tallPlant("haleakala_silversword", 1, 20, 6);
    public static final PlantType<Block> HALEAKALA_SILVERSWORD_FLOWERING = tallPlant(
        "haleakala_silversword_flowering",
        3,
        20,
        22);
    public static final PlantType<Block> ILIAU_FLOWER = tallPlant("iliau_flower", 2, 13, 9);
    public static final PlantType<Block> LEMONGRASS = tallPlant("lemongrass", 1, 19, 6);
    public static final PlantType<Block> MEADOW_FESCUE = tallPlant("meadow_fescue", 2, 27, 3);
    public static final PlantType<Block> MONKEYGRASS = tallPlant("monkeygrass", 1, 18, 7);
    public static final PlantType<Block> MUGWORT = tallPlant("mugwort", 2, 16, 8);
    public static final PlantType<Block> MULTIFLORA_ROSE = tallPlant("multiflora_rose", 2, 15, 8);
    public static final PlantType<Block> NEW_ZEALAND_CALCEOLARIA = tallPlant("new_zealand_calceolaria", 2, 18, 7);
    public static final PlantType<Block> OCOTILLO = tallPlant("ocotillo", 4, 64, 1);
    public static final PlantType<Block> OCOTILLO_FLOWERING = tallPlant("ocotillo_flowering", 4, 64, 1);
    public static final PlantType<Block> ORKID_PAYANKE = tallPlant("orkid_payanke", 2, 10, 11);
    public static final PlantType<Block> PAINTED_TRILLIUM = tallPlant("painted_trillium", 2, 16, 7);
    public static final PlantType<Block> PAMPAS_GRASS = tallPlant("pampas_grass", 2, 29, 1);
    public static final PlantType<Block> PAMPAS_GRASS_FLOWERING = tallPlant("pampas_grass_flowering", 3, 29, 17);
    public static final PlantType<Block> PAPYRUS_SEDGE = tallPlant("papyrus_sedge", 3, 32, 16);
    public static final PlantType<Block> PARROT_FEATHER_WATERMILFOIL = tallPlant(
        "parrot_feather_watermilfoil",
        2,
        16,
        8);
    public static final PlantType<Block> PATUJU_FLOWER = tallPlant("patuju_flower", 2, 30, 1);
    public static final PlantType<Block> PURPLE_LOOSESTRIFE = tallPlant("purple_loosestrife", 2, 16, 8);
    public static final PlantType<Block> QUEEN_OF_THE_ANDES_FLOWER = tallPlant("queen_of_the_andes_flower", 4, 18, 23);
    public static final PlantType<Block> QUEEN_OF_THE_ANDES_LEAVES = tallPlant("queen_of_the_andes_leaves", 2, 30, 1);
    public static final PlantType<Block> ROSS_LILY = tallPlant("ross_lily", 1, 20, 6);
    public static final PlantType<Block> ROYAL_HAKEA = tallPlant("royal_hakea", 2, 16, 8);
    public static final PlantType<Block> SAPPHIRE_TOWER = tallPlant("sapphire_tower", 2, 20, 6);
    public static final PlantType<Block> SEA_LAVENDER = tallPlant("sea_lavender", 1, 18, 7);
    public static final PlantType<Block> SILPHIUM = tallPlant("silphium", 2, 25, 4);
    public static final PlantType<Block> SKUNK_CABBAGE = tallPlant("skunk_cabbage", 1, 23, 5);
    public static final PlantType<Block> SKUNK_CABBAGE_FLOWERING = tallPlant("skunk_cabbage_flowering", 2, 23, 5);
    public static final PlantType<Block> SNAPDRAGON = tallPlant("snapdragon", 2, 11, 10);
    public static final PlantType<Block> SPIDER_PLANT = tallPlant("spider_plant", 1, 18, 7);
    public static final PlantType<Block> STARGAZER_LILY = tallPlant("stargazer_lily", 2, 14, 9);
    public static final PlantType<Block> STINGING_NETTLE = tallPlant("stinging_nettle", 2, 12, 10);
    public static final PlantType<Block> SUNFLOWER = tallPlant("sunflower", 2, 8, 12);
    public static final PlantType<Block> SWANLEAF_SAGE = tallPlant("swanleaf_sage", 1, 24, 4);
    public static final PlantType<Block> SWEET_FLAG = tallPlant("sweet_flag", 2, 24, 4);
    public static final PlantType<Block> SWITCHGRASS = tallPlant("switchgrass", 2, 16, 8);
    public static final PlantType<Block> TOQUILLA_PALM = tallPlant("toquilla_palm", 2, 28, 2);
    public static final PlantType<Block> TRIODIA_BASEDOWII = tallPlant("triodia_basedowii", 1, 21, 6);
    public static final PlantType<Block> TRIODIA_PUNGENS = tallPlant("triodia_pungens", 1, 21, 6);
    public static final PlantType<Block> TULE = tallPlant("tule", 3, 28, 18);
    public static final PlantType<Block> VALERIAN = tallPlant("valerian", 2, 13, 9);
    public static final PlantType<Block> WHITE_SNAKEROOT = tallPlant("white_snakeroot", 2, 11, 11);
    public static final PlantType<Block> WOAD = tallPlant("woad", 2, 18, 7);
    public static final PlantType<Block> XATE = tallPlant("xate", 2, 21, 6);
    public static final PlantType<Block> ZANZIBAR_GEM = tallPlant("zanzibar_gem", 2, 19, 7);

    // ===== Ferns =====
    public static final PlantType<Block> ADDERS_TONGUE = flower("adders_tongue");
    public static final PlantType<Block> AUTUMN_FERN_FROND = fern("autumn_fern_frond", 8);
    public static final PlantType<Block> BIRDS_NEST_FERN = fern("birds_nest_fern", 16);
    public static final PlantType<Block> BRACKEN_FROND = fern("bracken_frond", 16, 40);
    public static final PlantType<Block> CHRISTMAS_FERN = fern("christmas_fern", 16, 40);
    public static final PlantType<Block> CINNAMON_FERN_FROND = fern("cinnamon_fern_frond", 16, 30, 0.0D, 5);
    public static final PlantType<Block> DEER_FERN_FROND = fern("deer_fern_frond", 8);
    public static final PlantType<Block> FAN_FERN_FROND = fern("fan_fern_frond", 8);
    public static final PlantType<Block> GHOST_FERN = fern("ghost_fern", 8);
    public static final PlantType<Block> HARTS_TONGUE_FERN_FROND = fern("harts_tongue_fern_frond", 8);
    public static final PlantType<Block> HORSETAIL = tallPlant("horsetail", 2, 16, 8);
    public static final PlantType<Block> LADY_FERN_FIDDLEHEAD = flower("lady_fern_fiddlehead");
    public static final PlantType<Block> LADY_FERN_FROND = fern("lady_fern_frond", 8);
    public static final PlantType<Block> LICORICE_FERN_FROND = fern("licorice_fern_frond", 8);
    public static final PlantType<Block> MOONWORT = flower("moonwort");
    public static final PlantType<Block> MT_KAALA_CYANEA_FROND = fern("mt_kaala_cyanea_frond", 16, 40);
    public static final PlantType<Block> NORFOLK_TREE_FERN_FROND = fern("norfolk_tree_fern_frond", 64, 15, 0.1D);
    public static final PlantType<Block> OEM_FROND = fern("oem_frond", 32, -20, 0.2D);
    public static final PlantType<Block> OSTRICH_FERN = fern("ostrich_fern", 32, 60);
    public static final PlantType<Block> POISON_ROCK_FERN = fern("poison_rock_fern", 8, 75);
    public static final PlantType<Block> QUEEN_SAGO_FROND = fern("queen_sago_frond", 32, 33, 0.1D);
    public static final PlantType<Block> SILVER_FERN_FROND = fern("silver_fern_frond", 16, 40, 0.2D, 6);
    public static final PlantType<Block> SILVER_FERN_KORU = flower("silver_fern_koru");
    public static final PlantType<Block> SPREADING_WOOD_FERN_FROND = fern("spreading_wood_fern_frond", 16);
    public static final PlantType<Block> SWORD_FERN = fern("sword_fern", 8);
    public static final PlantType<Block> ULUHE = fern("uluhe", 8);
    public static final PlantType<Block> WESTERN_SWORDFERN = fern("western_swordfern", 16);
    public static final PlantType<Block> WHISK_FERN_FROND = fern("whisk_fern_frond", 8);

    // ===== Flowers =====
    public static final PlantType<Block> AFRICAN_LILY = flower("african_lily");
    public static final PlantType<Block> AFRICAN_STAR_GRASS = flower("african_star_grass");
    public static final PlantType<Block> AFRICAN_VIOLET = flower("african_violet");
    public static final PlantType<Block> AIRPLANE_PLANT = flower("airplane_plant");
    public static final PlantType<Block> AKIOHALA = flower("akiohala");
    public static final PlantType<Block> ALLIGATOR_FLAG = flower("alligator_flag");
    public static final PlantType<Block> ALOE_VERA = flower("aloe_vera");
    public static final PlantType<Block> ALSTROEMERIA = flower("alstroemeria");
    public static final PlantType<Block> ALUMROOT = flower("alumroot");
    public static final PlantType<Block> AMAZON_ZEBRA_PLANT = flower("amazon_zebra_plant");
    public static final PlantType<Block> AMBRETTE = flower("ambrette");
    public static final PlantType<Block> AMETHYST_BLADDERWORT = flower("amethyst_bladderwort");
    public static final PlantType<Block> ANISE_HYSSOP = flower("anise_hyssop");
    public static final PlantType<Block> ARGENTINE_SALTROOT = flower("argentine_saltroot");
    public static final PlantType<Block> ASIAN_BLEEDING_HEART = flower("asian_bleeding_heart");
    public static final PlantType<Block> ASTER = flower("aster");
    public static final PlantType<Block> AURICULA = flower("auricula");
    public static final PlantType<Block> AUTUMN_CROCUS = flower("autumn_crocus");
    public static final PlantType<Block> AZURE_BLUET = flower("azure_bluet");
    public static final PlantType<Block> BEACH_MACARTHURIA = flower("beach_macarthuria");
    public static final PlantType<Block> BEEBALM = flower("beebalm");
    public static final PlantType<Block> BIRD_OF_PARADISE = flower("bird_of_paradise");
    public static final PlantType<Block> BLACK_EYED_SUSAN = flower("black_eyed_susan");
    public static final PlantType<Block> BLACK_HELLEBORE = flower("black_hellebore");
    public static final PlantType<Block> BLACK_IRIS = flower("black_iris");
    public static final PlantType<Block> BLOOD_LILY = flower("blood_lily");
    public static final PlantType<Block> BLUEBONNET = flower("bluebonnet");
    public static final PlantType<Block> BLUETHREAD = flower("bluethread");
    public static final PlantType<Block> BLUE_GINGER = flower("blue_ginger");
    public static final PlantType<Block> BOG_ROSEMARY = flower("bog_rosemary");
    public static final PlantType<Block> BUTTERFLY_MILKWEED = flower("butterfly_milkweed");
    public static final PlantType<Block> CALIFORNIA_POPPY = flower("california_poppy");
    public static final PlantType<Block> CAPE_SUNDEW = flower("cape_sundew");
    public static final PlantType<Block> CARNATION = flower("carnation");
    public static final PlantType<Block> CAROLINA_CRANESBILL = flower("carolina_cranesbill");
    public static final PlantType<Block> CAROLINA_LILY = flower("carolina_lily");
    public static final PlantType<Block> CATNIP = flower("catnip");
    public static final PlantType<Block> CELADINE_POPPY = flower("celadine_poppy");
    public static final PlantType<Block> CHAMOMILE = flower("chamomile");
    public static final PlantType<Block> CHECKERED_VANDA = flower("checkered_vanda");
    public static final PlantType<Block> CHOCOLATE_COSMOS = flower("chocolate_cosmos");
    public static final PlantType<Block> CHRYSANTHEMUM = flower("chrysanthemum");
    public static final PlantType<Block> COMMON_DAISY = flower("common_daisy");
    public static final PlantType<Block> COMMON_PEONY = flower("common_peony");
    public static final PlantType<Block> COONTAIL = flower("coontail");
    public static final PlantType<Block> CORALBELLS = flower("coralbells");
    public static final PlantType<Block> CORN_POPPY = flower("corn_poppy");
    public static final PlantType<Block> CORNFLOWER = flower("cornflower");
    public static final PlantType<Block> COTTON_HEADED_SNOW_LOTUS = flower("cotton_headed_snow_lotus");
    public static final PlantType<Block> COW_PARSLEY = flower("cow_parsley");
    public static final PlantType<Block> COYOTE_MINT = flower("coyote_mint");
    public static final PlantType<Block> CREEPING_THISTLE = flower("creeping_thistle");
    public static final PlantType<Block> CUTLEAF_ANEMONE = flower("cutleaf_anemone");
    public static final PlantType<Block> DAHLIA = flower("dahlia");
    public static final PlantType<Block> DUCKSALAD = flower("ducksalad");
    public static final PlantType<Block> DWARF_LARKSPUR = flower("dwarf_larkspur");
    public static final PlantType<Block> EDELWEISS = flower("edelweiss");
    public static final PlantType<Block> FALSE_ORCHID = flower("false_orchid");
    public static final PlantType<Block> FALSE_RUE_ANEMONE = flower("false_rue_anemone");
    public static final PlantType<Block> FAWN_LILY = flower("fawn_lily");
    public static final PlantType<Block> FEVERFEW = flower("feverfew");
    public static final PlantType<Block> FIREWHEEL = flower("firewheel");
    public static final PlantType<Block> FLAME_LILY = flower("flame_lily");
    public static final PlantType<Block> FLAMINGO_FLOWER = flower("flamingo_flower");
    public static final PlantType<Block> FORGET_ME_NOT = flower("forget_me_not");
    public static final PlantType<Block> GARDEN_NASTURTIUM = flower("garden_nasturtium");
    public static final PlantType<Block> GERANIUM = flower("geranium");
    public static final PlantType<Block> GLADIOLUS_ITALICUS = flower("gladiolus_italicus");
    public static final PlantType<Block> GOLDEN_DWARF_HELICONIA = flower("golden_dwarf_heliconia");
    public static final PlantType<Block> GRAPE_HYACINTH = flower("grape_hyacinth");
    public static final PlantType<Block> GREENSWORD = flower("greensword");
    public static final PlantType<Block> HEATHER = flower("heather");
    public static final PlantType<Block> HEDGEHOG_CONEFLOWER = flower("hedgehog_coneflower");
    public static final PlantType<Block> HENBANE_BELL = flower("henbane_bell");
    public static final PlantType<Block> ICELAND_POPPY = flower("iceland_poppy");
    public static final PlantType<Block> JAPANESE_SPIREA = flower("japanese_spirea");
    public static final PlantType<Block> KAMCHATKA_CHOCOLATE_LILY = flower("kamchatka_chocolate_lily");
    public static final PlantType<Block> KANGAROO_PAW = flower("kangaroo_paw");
    public static final PlantType<Block> KING_PROTEA = flower("king_protea");
    public static final PlantType<Block> KOKI_O_KE_OKE_O = flower("koki_o_ke_oke_o");
    public static final PlantType<Block> KOKI_O_ULA = flower("koki_o_ula");
    public static final PlantType<Block> LABDANUM = flower("labdanum");
    public static final PlantType<Block> LABRADOR_TEA = flower("labrador_tea");
    public static final PlantType<Block> LADY_TULIP = flower("lady_tulip");
    public static final PlantType<Block> LEMON_DAYLILY = flower("lemon_daylily");
    public static final PlantType<Block> LENTEN_ROSE = flower("lenten_rose");
    public static final PlantType<Block> LILY_OF_THE_VALLEY = flower("lily_of_the_valley");
    public static final PlantType<Block> LINNAEA = flower("linnaea");
    public static final PlantType<Block> MADDER = flower("madder");
    public static final PlantType<Block> MANDRAKE = flower("mandrake");
    public static final PlantType<Block> MARIGOLD = flower("marigold");
    public static final PlantType<Block> MARSH_SAMPHIRE = flower("marsh_samphire");
    public static final PlantType<Block> MEADOW_BUTTERCUP = flower("meadow_buttercup");
    public static final PlantType<Block> MEADS_MILKWEED = flower("meads_milkweed");
    public static final PlantType<Block> MYCELIUM_LILY = flower("mycelium_lily");
    public static final PlantType<Block> NOOG = flower("noog");
    public static final PlantType<Block> ORANGE_DAYLILY = flower("orange_daylily");
    public static final PlantType<Block> ORIENTAL_POPPY = flower("oriental_poppy");
    public static final PlantType<Block> OXEYE_DAISY = flower("oxeye_daisy");
    public static final PlantType<Block> PAPERWHITE = flower("paperwhite");
    public static final PlantType<Block> PASQUEFLOWER = flower("pasqueflower");
    public static final PlantType<Block> PATCHOULI = flower("patchouli");
    public static final PlantType<Block> PEACE_LILY = flower("peace_lily");
    public static final PlantType<Block> PETUNIA = flower("petunia");
    public static final PlantType<Block> PINK_ROCKROSE = flower("pink_rockrose");
    public static final PlantType<Block> POPPY_ANEMONE = flower("poppy_anemone");
    public static final PlantType<Block> PORTUGUSE_SUNDEW = flower("portuguese_sundew");
    public static final PlantType<Block> PRICKLY_ELEPHANTS_FOOT = flower("prickly_elephants_foot");
    public static final PlantType<Block> PRIMROSE = flower("primrose");
    public static final PlantType<Block> PUA_MAKA_NUI = flower("pua_maka_nui");
    public static final PlantType<Block> PURPLE_HEART = flower("purple_heart");
    public static final PlantType<Block> PURPLE_MORNING_GLORY = flower("purple_morning_glory");
    public static final PlantType<Block> QUINCHAMALI = flower("quinchamali");
    public static final PlantType<Block> RAUPOTARANGA = flower("raupotaranga");
    public static final PlantType<Block> RED_CAMPION = flower("red_campion");
    public static final PlantType<Block> ROCKY_MOUNTAIN_COLUMBINE = flower("rocky_mountain_columbine");
    public static final PlantType<Block> SACRED_DATURA = flower("sacred_datura");
    public static final PlantType<Block> SANDABAHAR = flower("sandabahar");
    public static final PlantType<Block> SAND_FRITILLARY = flower("sand_fritillary");
    public static final PlantType<Block> SCARLET_GLOBEMALLOW = flower("scarlet_globemallow");
    public static final PlantType<Block> SCARLET_STAR = flower("scarlet_star");
    public static final PlantType<Block> SEA_MARIGOLD = flower("sea_marigold");
    public static final PlantType<Block> SEA_SPURGE = flower("sea_spurge");
    public static final PlantType<Block> SILVER_SPURFLOWER = flower("silver_spurflower");
    public static final PlantType<Block> SPEAR_THISTLE = flower("spear_thistle");
    public static final PlantType<Block> SPONGEPLANT = flower("spongeplant");
    public static final PlantType<Block> STRINGY_STONECROP = flower("stringy_stonecrop");
    public static final PlantType<Block> SULPHUR_COSMOS = flower("sulphur_cosmos");
    public static final PlantType<Block> SWAMP_SUNFLOWER = flower("swamp_sunflower");
    public static final PlantType<Block> SWATI_HAWORTHIA = flower("swati_haworthia");
    public static final PlantType<Block> SWEET_BOBBEJAANTJIE = flower("sweet_bobbejaantjie");
    public static final PlantType<Block> TACCA_CHANTRIERI = flower("tacca_chantrieri");
    public static final PlantType<Block> THALE_CRESS = flower("thale_cress");
    public static final PlantType<Block> TRAILING_ARBUTUS = flower("trailing_arbutus");
    public static final PlantType<Block> TRITOMEA = flower("tritomea");
    public static final PlantType<Block> TUNDRA_ASTER = flower("tundra_aster");
    public static final PlantType<Block> TURKS_CAP_LILY = flower("turks_cap_lily");
    public static final PlantType<Block> VAMPIRE_ORCHID = flower("vampire_orchid");
    public static final PlantType<Block> VARILEAF_CINQUEFOIL = flower("varileaf_cinquefoil");
    public static final PlantType<Block> VEINED_SUN_ORCHID = flower("veined_sun_orchid");
    public static final PlantType<Block> VENUS_FLYTRAP_CLOSED = flower("venus_flytrap_closed");
    public static final PlantType<Block> VENUS_FLYTRAP_OPEN = flower("venus_flytrap_open");
    public static final PlantType<Block> VIRGINIA_BLUEBELLS = flower("virginia_bluebells");
    public static final PlantType<Block> WATER_CANNA = flower("water_canna");
    public static final PlantType<Block> WATER_FLAG = flower("water_flag");
    public static final PlantType<Block> WELSH_POPPY = flower("welsh_poppy");
    public static final PlantType<Block> WHITE_LUPIN = flower("white_lupin");
    public static final PlantType<Block> WISHBONE_FLOWER = flower("wishbone_flower");
    public static final PlantType<Block> WOODLAND_TULIP = flower("woodland_tulip");
    public static final PlantType<Block> WOOD_LILY = flower("wood_lily");
    public static final PlantType<Block> WOOD_SORREL = flower("wood_sorrel");
    public static final PlantType<Block> YARROW = flower("yarrow");
    public static final PlantType<Block> YELLOW_BUTTONS = flower("yellow_buttons");
    public static final PlantType<Block> YELLOW_STAR_OF_BETHLEHEM = flower("yellow_star_of_bethlehem");
    public static final PlantType<Block> YERBA_MANSA = flower("yerba_mansa");
    public static final PlantType<Block> ZINNIA = flower("zinnia");

    // ===== Small Grasses =====
    public static final PlantType<Block> BERGBAMBOES = smallGrass("bergbamboes");
    public static final PlantType<Block> CATTAIL_RUSHES = smallGrass("cattail_rushes");
    public static final PlantType<Block> DAFFODIL_FLOWERING = smallGrass("daffodil_flowering");
    public static final PlantType<Block> DAFFODIL_GRASS = smallGrass("daffodil_grass");
    public static final PlantType<Block> DANDELION_FLOWERING = smallGrass("dandelion_flowering");
    public static final PlantType<Block> DANDELION_LEAVES = smallGrass("dandelion_leaves");
    public static final PlantType<Block> DANDELION_SEEDING = smallGrass("dandelion_seeding");
    public static final PlantType<Block> DOG_VIOLET = smallGrass("dog_violet");
    public static final PlantType<Block> DUNEGRASS = smallGrass("dunegrass");
    public static final PlantType<Block> DWARF_FURZE = smallGrass("dwarf_furze");
    public static final PlantType<Block> DWARF_FURZE_FLOWERING = smallGrass("dwarf_furze_flowering");
    public static final PlantType<Block> FRESHWATER_EELGRASS = smallGrass("freshwater_eelgrass");
    public static final PlantType<Block> GOOSE_GRASS = smallGrass("goose_grass");
    public static final PlantType<Block> HATPINS = smallGrass("hatpins");
    public static final PlantType<Block> HATPINS_FLOWERING = smallGrass("hatpins_flowering");
    public static final PlantType<Block> KANGAROO_GRASS = smallGrass("kangaroo_grass");
    public static final PlantType<Block> JUNEGRASS = smallGrass("junegrass");
    public static final PlantType<Block> LIRIOPE_FLOWERING = smallGrass("liriope_flowering");
    public static final PlantType<Block> LIRIOPE_GRASS = smallGrass("liriope_grass");
    public static final PlantType<Block> MANYSPIKE_FLATSEDGE = smallGrass("manyspike_flatsedge");
    public static final PlantType<Block> MITCHELL_GRASS = smallGrass("mitchell_grass");
    public static final PlantType<Block> NATIVE_MILLET = smallGrass("native_millet");
    public static final PlantType<Block> NEEDLELEAF_SEDGE = smallGrass("needleleaf_sedge");
    public static final PlantType<Block> RADDIA_GRASS = smallGrass("raddia_grass");
    public static final PlantType<Block> RESURRECTION_PLANT = smallGrass("resurrection_plant");
    public static final PlantType<Block> RUSSIAN_WILDRYE = smallGrass("russian_wildrye");
    public static final PlantType<Block> SALTWATER_EELGRASS = smallGrass("saltwater_eelgrass");
    public static final PlantType<Block> SANDSPUR = smallGrass("sandspur");
    public static final PlantType<Block> SIBERIAN_SQUALL_FLOWERING = smallGrass("siberian_squall_flowering");
    public static final PlantType<Block> SIBERIAN_SQUALL_GRASS = smallGrass("siberian_squall_grass");
    public static final PlantType<Block> SPEARMINT = smallGrass("spearmint");
    public static final PlantType<Block> STRAWBERRY_SPIDERHEAD = smallGrass("strawberry_spiderhead");
    public static final PlantType<Block> SWAMP_CANEGRASS = smallGrass("swamp_canegrass");
    public static final PlantType<Block> TAILGRASS = smallGrass("tailgrass");

    // ===== Ground Cover =====
    // clover_patch keeps its historical registry name "clover_patch_top".
    public static final PlantType<Block> AUTUMN_LEAF_PILE = groundCover("autumn_leaf_pile");
    public static final PlantType<Block> CLOVER_PATCH = groundCover("clover_patch_top");
    public static final PlantType<Block> DEAD_LEAF_PILE = groundCover("dead_leaf_pile");
    public static final PlantType<Block> LEAF_PILE = groundCover("leaf_pile");
    public static final PlantType<Block> PINESTRAW = groundCover("pinestraw");
    public static final PlantType<Block> SNORKELWORT = groundCover("snorkelwort");

    // ===== Large Trees =====
    // Driftwood has no living tree, so it is plain wood placed in the original registration order.
    public static final PlantType<LargeTreeBlockSet> AHUEHUETE = largeTree("ahuehuete");
    public static final PlantType<LargeTreeBlockSet> AMARANTH = largeTree("amaranth");
    public static final PlantType<AmericanChestnutBlockSet> AMERICAN_CHESTNUT = largeTree(
        "american_chestnut",
        AmericanChestnutBlockSet::new);
    public static final PlantType<LargeTreeBlockSet> AMERICAN_SYCAMORE = largeTree("american_sycamore");
    public static final PlantType<LargeTreeBlockSet> ANGELIM = largeTree("angelim");
    public static final PlantType<LargeTreeBlockSet> ARCANE_WILLOW = largeTree("arcane_willow");
    public static final PlantType<LargeTreeBlockSet> ARGENTIDE_OAK = largeTreeAcorn("argentide_oak");
    public static final PlantType<LargeTreeBlockSet> ASH = largeTree("ash");
    public static final PlantType<LargeTreeBlockSet> BALD_CYPRESS = largeTree("bald_cypress");
    public static final PlantType<LargeTreeBlockSet> BALSA = largeTree("balsa");
    public static final PlantType<LargeTreeBlockSet> BALSAM_POPLAR = largeTree("balsam_poplar");
    public static final PlantType<LargeTreeBlockSet> BANYAN = largeTreeFruit("banyan");
    public static final PlantType<LargeTreeBlockSet> BAOBAB = largeTree("baobab");
    public static final PlantType<LargeTreeBlockSet> BEECH = largeTree("beech");
    public static final PlantType<LargeTreeBlockSet> BHESA = largeTree("bhesa");
    public static final PlantType<LargeTreeBlockSet> BITTERBARK = largeTreeFruit("bitterbark");
    public static final PlantType<LargeTreeBlockSet> BLACK_LOCUST = largeTree("black_locust");
    public static final PlantType<LargeTreeBlockSet> BLACK_OAK = largeTreeAcorn("black_oak");
    public static final PlantType<LargeTreeBlockSet> BLACK_PINE = largeTreeCone("black_pine");
    public static final PlantType<LargeTreeBlockSet> BOAB = largeTree("boab");
    public static final PlantType<LargeTreeBlockSet> BRASIL_NUT = largeTreeNut("brasil_nut");
    public static final PlantType<LargeTreeBlockSet> BRASILWOOD = largeTree("brasilwood");
    public static final PlantType<LargeTreeBlockSet> BRISTLECONE_PINE = largeTreeCone("bristlecone_pine");
    public static final PlantType<LargeTreeBlockSet> BUR_OAK = largeTreeAcorn("bur_oak");
    public static final PlantType<LargeTreeBlockSet> CACAO = largeTree("cacao"); // TODO: Unique "fruit"
    public static final PlantType<LargeTreeBlockSet> CANDLENUT = largeTreeFruit("candlenut");
    public static final PlantType<LargeTreeBlockSet> CHINESE_WHITEWOOD = largeTree("chinese_whitewood");
    public static final PlantType<BurntLeavesTreeBlockSet> COAST_REDWOOD = largeTree(
        "coast_redwood",
        BurntLeavesTreeBlockSet::new);
    public static final PlantType<LargeTreeBlockSet> COCOBOLO = largeTree("cocobolo");
    public static final PlantType<LargeTreeBlockSet> COCONUT_PALM = largeTreeFruit("coconut_palm");
    public static final PlantType<LargeTreeBlockSet> COOLIBAH = largeTree("coolibah");
    public static final PlantType<LargeTreeBlockSet> CORK = largeTreeAcorn("cork");
    public static final PlantType<LargeTreeBlockSet> DAHURIAN_LARCH = largeTreeCone("dahurian_larch");
    public static final PlantType<LargeTreeBlockSet> DATE_PALM = largeTreeFruit("date_palm");
    public static final PlantType<LargeTreeBlockSet> DAWN_REDWOOD = largeTreeCone("dawn_redwood");
    public static final PlantType<LargeTreeBlockSet> DOUGLAS_FIR = largeTreeCone("douglas_fir");
    public static final PlantType<LargeTreeBlockSet> DRAGONS_BLOOD = largeTree("dragons_blood");
    public static final PlantType<DriftwoodBlockSet> DRIFTWOOD = wood("driftwood", DriftwoodBlockSet::new);
    public static final PlantType<LargeTreeBlockSet> EBONY = largeTree("ebony");
    public static final PlantType<LargeTreeBlockSet> ELGON_TEAK = largeTree("elgon_teak");
    public static final PlantType<LargeTreeBlockSet> GIANT_EUCALYPTUS = largeTree("giant_eucalyptus");
    public static final PlantType<BurntLeavesTreeBlockSet> GIANT_SEQUOIA = largeTree(
        "giant_sequoia",
        BurntLeavesTreeBlockSet::new);
    public static final PlantType<LargeTreeBlockSet> GINKGO = largeTreeCone("ginkgo");
    public static final PlantType<LargeTreeBlockSet> GOMORTEGA = largeTree("gomortega");
    public static final PlantType<LargeTreeBlockSet> GRAND_FIR = largeTreeCone("grand_fir");
    public static final PlantType<LargeTreeBlockSet> HAWTHORN = largeTree("hawthorn");
    public static final PlantType<LargeTreeBlockSet> ISICALABI = largeTreeFruit("isicalabi");
    public static final PlantType<LargeTreeBlockSet> JACKFRUIT = largeTreeFruit("jackfruit");
    public static final PlantType<LargeTreeBlockSet> JAMBOLAN = largeTreeFruit("jambolan");
    public static final PlantType<LargeTreeBlockSet> KANKAN = largeTree("kankan");
    public static final PlantType<LargeTreeBlockSet> KAPOK = largeTree("kapok");
    public static final PlantType<LargeTreeBlockSet> KAURI = largeTreeCone("kauri");
    public static final PlantType<LargeTreeBlockSet> KHARSU = largeTreeAcorn("kharsu");
    public static final PlantType<LargeTreeBlockSet> KOA = largeTree("koa");
    public static final PlantType<LargeTreeBlockSet> KOREAN_PINE = largeTreeCone("korean_pine");
    public static final PlantType<LargeTreeBlockSet> LAWAL = largeTreeCone("lawal");
    public static final PlantType<LargeTreeBlockSet> LOBLOLLY_PINE = largeTreeCone("loblolly_pine");
    public static final PlantType<LargeTreeBlockSet> LODGEPOLE_PINE = largeTreeCone("lodgepole_pine");
    public static final PlantType<LargeTreeBlockSet> LOGWOOD = largeTree("logwood");
    public static final PlantType<LargeTreeBlockSet> MACEDONIAN_PINE = largeTreeCone("macedonian_pine");
    public static final PlantType<LargeTreeBlockSet> MAHOGANY = largeTree("mahogany");
    public static final PlantType<LargeTreeBlockSet> MANGO = largeTreeFruit("mango");
    public static final PlantType<LargeTreeBlockSet> MAYA_NUT = largeTreeNut("maya_nut");
    public static final PlantType<LargeTreeBlockSet> MEDITERRANEAN_CYPRESS = largeTreeCone("mediterranean_cypress");
    public static final PlantType<LargeTreeBlockSet> MONKEY_PUZZLE = largeTreeCone("monkey_puzzle");
    public static final PlantType<LargeTreeBlockSet> MONTEREY_CYPRESS = largeTreeCone("monterey_cypress");
    public static final PlantType<LargeTreeBlockSet> NAZARENO = largeTree("nazareno");
    public static final PlantType<LargeTreeBlockSet> NEEM = largeTree("neem");
    public static final PlantType<LargeTreeBlockSet> NIAULI = largeTree("niauli");
    public static final PlantType<LargeTreeBlockSet> NICHTWOOD = largeTree("nichtwood");
    public static final PlantType<LargeTreeBlockSet> NOBLE_FIR = largeTreeCone("noble_fir");
    public static final PlantType<LargeTreeBlockSet> OHIA_LEHUA = largeTree("ohia_lehua");
    public static final PlantType<LargeTreeBlockSet> PADAUK = largeTree("padauk");
    public static final PlantType<LargeTreeBlockSet> PAPER_BIRCH = largeTree("paper_birch");
    public static final PlantType<LargeTreeBlockSet> PEDUNCULATE_OAK = largeTreeAcorn("pedunculate_oak");
    public static final PlantType<LargeTreeBlockSet> PIMPLEBARK = largeTree("pimplebark");
    public static final PlantType<LargeTreeBlockSet> PINK_IVORY = largeTreeFruit("pink_ivory");
    public static final PlantType<LargeTreeBlockSet> QUAKING_ASPEN = largeTree("quaking_aspen");
    public static final PlantType<LargeTreeBlockSet> QUINDIO_WAX_PALM = largeTree("quindio_wax_palm");
    public static final PlantType<LargeTreeBlockSet> RAINBOW_EUCALYPTUS = largeTree("rainbow_eucalyptus");
    public static final PlantType<LargeTreeBlockSet> RED_ALDER = largeTreeCone("red_alder");
    public static final PlantType<LargeTreeBlockSet> RED_GUM = largeTree("red_gum");
    public static final PlantType<LargeTreeBlockSet> RED_MAPLE = largeTree("red_maple");
    public static final PlantType<LargeTreeBlockSet> RED_SPRUCE = largeTreeCone("red_spruce");
    public static final PlantType<LargeTreeBlockSet> ROWAN = largeTreeFruit("rowan");
    public static final PlantType<PalmTreeBlockSet> ROYAL_PALM = largeTree("royal_palm", PalmTreeBlockSet::new);
    public static final PlantType<RubberTreeBlockSet> RUBBER = largeTree("rubber", RubberTreeBlockSet::new);
    public static final PlantType<LargeTreeBlockSet> RUBBER_FIG = largeTree("rubber_fig", RubberTreeBlockSet::new);
    public static final PlantType<LargeTreeBlockSet> SCOTS_PINE = largeTreeCone("scots_pine");
    public static final PlantType<LargeTreeBlockSet> SEELIE = largeTree("seelie");
    public static final PlantType<LargeTreeBlockSet> SIBERIAN_LARCH = largeTreeCone("siberian_larch");
    public static final PlantType<LargeTreeBlockSet> SIERRA_JUNIPER = largeTreeFruit("sierra_juniper");
    public static final PlantType<LargeTreeBlockSet> SITKA_SPRUCE = largeTreeCone("sitka_spruce");
    public static final PlantType<LargeTreeBlockSet> SOAPBARK = largeTree("soapbark");
    public static final PlantType<LargeTreeBlockSet> SOUTHERN_MAGNOLIA = largeTree("southern_magnolia");
    public static final PlantType<LargeTreeBlockSet> STAR_PINE = largeTreeCone("star_pine");
    public static final PlantType<LargeTreeBlockSet> SWEET_CHERRY = largeTree("sweet_cherry");
    public static final PlantType<LargeTreeBlockSet> SWEETGUM = largeTree("sweetgum");
    public static final PlantType<LargeTreeBlockSet> SWEETBAY_MAGNOLIA = largeTree("sweetbay_magnolia");
    public static final PlantType<LargeTreeBlockSet> TAMARACK = largeTreeCone("tamarack");
    public static final PlantType<LargeTreeBlockSet> TEAK = largeTree("teak");
    public static final PlantType<LargeTreeBlockSet> TEOCOTE = largeTreeCone("teocote");
    public static final PlantType<LargeTreeBlockSet> TIMBALI = largeTree("timbali");
    public static final PlantType<LargeTreeBlockSet> TREE_OF_HEAVEN = largeTree("tree_of_heaven");
    public static final PlantType<LargeTreeBlockSet> TUALANG = largeTree("tualang");
    public static final PlantType<LargeTreeBlockSet> TULIPTREE = largeTree("tuliptree");
    public static final PlantType<LargeTreeBlockSet> TURKISH_PINE = largeTreeCone("turkish_pine");
    public static final PlantType<LargeTreeBlockSet> UMBRELLA_TREE = largeTree("umbrella_tree");
    public static final PlantType<LargeTreeBlockSet> WALNUT = largeTreeNut("walnut");
    public static final PlantType<LargeTreeBlockSet> WATERBOOM = largeTree("waterboom");
    public static final PlantType<WeepingWillowBlockSet> WEEPING_WILLOW = largeTree(
        "weeping_willow",
        WeepingWillowBlockSet::new);
    public static final PlantType<LargeTreeBlockSet> WHITE_POPLAR = largeTree("white_poplar");
    public static final PlantType<LargeTreeBlockSet> YEW = largeTree("yew");
    public static final PlantType<LargeTreeBlockSet> ZEBRANO = largeTree("zebrano");
    public static final PlantType<LargeTreeBlockSet> ZELKOVA = largeTree("zelkova");

    // ===== Helpers =====
    private static PlantType<Block> bush(String registryName) {
        return PlantRegistry.register(registryName, new BushForm());
    }

    private static PlantType<Block> flower(String registryName) {
        return PlantRegistry.register(registryName, new FlowerForm());
    }

    private static PlantType<Block> smallGrass(String registryName) {
        return PlantRegistry.register(registryName, new SmallGrassForm());
    }

    private static PlantType<Block> fern(String registryName, int halfSize) {
        return fern(registryName, halfSize, 45);
    }

    private static PlantType<Block> fern(String registryName, int halfSize, double openingAngle) {
        return fern(registryName, halfSize, openingAngle, 0.0);
    }

    private static PlantType<Block> fern(String registryName, int halfSize, double openingAngle, double minimumRadius) {
        return fern(registryName, halfSize, openingAngle, 0.0, 4);
    }

    private static PlantType<Block> fern(String registryName, int halfSize, double openingAngle, double minimumRadius,
        int leaveCount) {
        return PlantRegistry.register(registryName, new FernForm(halfSize, openingAngle, minimumRadius, leaveCount));
    }

    private static PlantType<Block> tallPlant(String registryName, int verticalBlockSize, int pixelWidth,
        int textureX) {
        return PlantRegistry.register(registryName, new TallPlantForm(verticalBlockSize, pixelWidth, textureX));
    }

    private static PlantType<Block> groundCover(String registryName) {
        return PlantRegistry.register(registryName, new GroundCoverForm());
    }

    private static PlantType<SmallTreeBlockSet> smallTree(String registryName) {
        return woodSet(registryName, PlantCategory.SMALL_TREE, SmallTreeBlockSet::new);
    }

    private static PlantType<SmallTreeBlockSet> smallTreeAcorn(String registryName) {
        return woodSet(registryName, PlantCategory.SMALL_TREE, SmallTreeBlockSet::acornBlockSet);
    }

    private static PlantType<SmallTreeBlockSet> smallTreeCone(String registryName) {
        return woodSet(registryName, PlantCategory.SMALL_TREE, SmallTreeBlockSet::coneBlockSet);
    }

    private static PlantType<SmallTreeBlockSet> smallTreeFruit(String registryName) {
        return woodSet(registryName, PlantCategory.SMALL_TREE, SmallTreeBlockSet::fruitBlockSet);
    }

    private static PlantType<SmallTreeBlockSet> smallTreeNut(String registryName) {
        return woodSet(registryName, PlantCategory.SMALL_TREE, SmallTreeBlockSet::nutBlockSet);
    }

    private static PlantType<SmallTreeBlockSet> bambooTree(String registryName, int halfWidth, int faceHalfWidth,
        boolean doSidesConnect) {
        return woodSet(
            registryName,
            PlantCategory.SMALL_TREE,
            name -> new SmallTreeBlockSet(
                name,
                halfWidth,
                faceHalfWidth,
                doSidesConnect,
                "_seed",
                BaseSeedling::new,
                BaseSeed::new));
    }

    private static PlantType<LargeTreeBlockSet> largeTree(String registryName) {
        return largeTree(registryName, LargeTreeBlockSet::genericBlockSet);
    }

    private static PlantType<LargeTreeBlockSet> largeTreeAcorn(String registryName) {
        return largeTree(registryName, LargeTreeBlockSet::acornBlockSet);
    }

    private static PlantType<LargeTreeBlockSet> largeTreeCone(String registryName) {
        return largeTree(registryName, LargeTreeBlockSet::coneBlockSet);
    }

    private static PlantType<LargeTreeBlockSet> largeTreeFruit(String registryName) {
        return largeTree(registryName, LargeTreeBlockSet::fruitBlockSet);
    }

    private static PlantType<LargeTreeBlockSet> largeTreeNut(String registryName) {
        return largeTree(registryName, LargeTreeBlockSet::nutBlockSet);
    }

    private static <S extends LargeTreeBlockSet> PlantType<S> largeTree(String registryName,
        Function<String, S> blockSetFactory) {
        return woodSet(registryName, PlantCategory.LARGE_TREE, blockSetFactory);
    }

    private static <S extends WoodBlockSet> PlantType<S> wood(String registryName,
        Function<String, S> blockSetFactory) {
        return woodSet(registryName, PlantCategory.WOOD, blockSetFactory);
    }

    private static <S extends WoodBlockSet> PlantType<S> woodSet(String registryName, PlantCategory category,
        Function<String, S> blockSetFactory) {
        return PlantRegistry.register(registryName, new WoodSetForm<>(category, blockSetFactory));
    }
}
