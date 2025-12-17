import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class ChampionDTO(
    val champName: String,
    val blueEssence: Int,
    val RP: Int,
    val HP: Int,
    val hpGainPerLvL: Int,

    @SerialName("HPR")
    val hpr: Double,

    val hpRegenGainPerLvL: Double,
    val resource: String,
    val mp: Int,
    val mpGainPerLvL: Int,


    val mpRegen: Double,

    val mpRegenGainPerLvL: Double,
    val moveSpeed: Int,
    val attDamage: Int,
    val attDamageGainPerLvL: Double,
    val attSpeed: Double,
    val attSpeedGainPerLvL: Double,
    val range: Int,
    val armor: Int,
    val armorGainPerLvL: Double,
    val magicArmor: Int,
    val magicArmorGainPerLvL: Double,
    val releaseDate: String,
    val Attributes: String
)