package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.FlowchartNode

private val PlateBg = Color(0xFFFAFBFD)
private val PlateBorder = Color(0xFFD5E1EE)
private val PlateInk = Color(0xFF102A43)
private val PlateSubInk = Color(0xFF334E68)
private val MedBlue = Color(0xFF0B57A4)
private val MedTeal = Color(0xFF00798C)
private val MedCrimson = Color(0xFFC62828)
private val MedEmerald = Color(0xFF0E8A5F)
private val MedAmber = Color(0xFFB45309)
private val MedPurple = Color(0xFF6D28D9)

/**
 * Renders crisp, textbook-grade medical vector schematics on a high-contrast scientific plate
 * so every label, Roman numeral, cell morphology, and arrow stays legible in both Light & Dark modes.
 */
@Composable
fun MedicalVectorDiagramPlate(
    visualKey: String,
    fallbackNodes: List<FlowchartNode> = emptyList(),
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = PlateBg,
        border = BorderStroke(1.dp, PlateBorder)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            when (visualKey) {
                "coagulation_cascade" -> CoagulationCascadeDiagram()
                "tca_cycle" -> TcaCycleDiagram()
                "urea_cycle" -> UreaCycleDiagram()
                "lipid_metabolism" -> LipidMetabolismDiagram()
                "bilirubin_pathway" -> BilirubinPathwayDiagram()
                "lft_flowchart" -> LftFlowchartDiagram()
                "kft_flowchart" -> KftFlowchartDiagram()
                "rbc_maturation" -> RbcMaturationDiagram()
                "hemoglobin_structure" -> HemoglobinStructureDiagram()
                "wbc_maturation" -> WbcMaturationDiagram()
                "gram_staining" -> GramStainingDiagram()
                "zn_staining" -> ZnStainingDiagram()
                "bacterial_classification" -> BacterialClassificationDiagram()
                "culture_media" -> CultureMediaPlatesDiagram()
                "ag_ab_reaction" -> AntigenAntibodyCurveDiagram()
                "dna_replication" -> DnaReplicationForkDiagram()
                "lab_equipment" -> LabEquipmentSchematicDiagram()
                else -> GenericFlowSchematic(fallbackNodes)
            }
        }
    }
}

@Composable
private fun PlateHeader(title: String, subtitle: String, accent: Color = MedBlue) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(accent.copy(alpha = 0.10f))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = accent)
        Text(subtitle, style = MaterialTheme.typography.labelSmall, color = PlateSubInk)
    }
}

@Composable
private fun StepBox(
    title: String,
    detail: String = "",
    accent: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(accent.copy(alpha = 0.10f))
            .border(1.2.dp, accent.copy(alpha = 0.55f), RoundedCornerShape(10.dp))
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = PlateInk,
            textAlign = TextAlign.Center
        )
        if (detail.isNotBlank()) {
            Text(
                text = detail,
                style = MaterialTheme.typography.labelSmall,
                color = PlateSubInk,
                textAlign = TextAlign.Center,
                fontSize = 10.sp,
                lineHeight = 13.sp
            )
        }
    }
}

@Composable
private fun DownArrow(tint: Color = PlateSubInk, label: String = "") {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Filled.ArrowDownward, contentDescription = null, tint = tint, modifier = Modifier.size(16.dp))
        if (label.isNotBlank()) {
            Spacer(Modifier.width(4.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = tint, fontWeight = FontWeight.SemiBold, fontSize = 10.sp)
        }
    }
}

// 1. COAGULATION CASCADE (100% accurate Roman numerals, Y-shaped Intrinsic/Extrinsic -> Common)
@Composable
private fun CoagulationCascadeDiagram() {
    PlateHeader("COAGULATION CASCADE (SECONDARY HEMOSTASIS)", "Intrinsic (aPTT) + Extrinsic (PT/INR) -> Common Pathway -> Stable Fibrin Clot", MedCrimson)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            StepBox("INTRINSIC PATHWAY", "Assessed by aPTT (Heparin)", MedTeal, Modifier.fillMaxWidth())
            DownArrow(MedTeal)
            StepBox("Factor XII -> XIIa", "Contact Activation (Hageman)", MedTeal, Modifier.fillMaxWidth())
            DownArrow(MedTeal)
            StepBox("Factor XI -> XIa", "Plasma Thromboplastin Antecedent", MedTeal, Modifier.fillMaxWidth())
            DownArrow(MedTeal, "Ca2+ (IV)")
            StepBox("Factor IX -> IXa", "+ Factor VIIIa + PF3 + Ca2+", MedTeal, Modifier.fillMaxWidth())
        }
        Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            StepBox("EXTRINSIC PATHWAY", "Assessed by PT / INR (Warfarin)", MedBlue, Modifier.fillMaxWidth())
            DownArrow(MedBlue)
            StepBox("Tissue Damage", "Exposes Tissue Factor (Factor III)", MedBlue, Modifier.fillMaxWidth())
            DownArrow(MedBlue, "Ca2+ (IV)")
            StepBox("Factor VII -> VIIa", "Tissue Factor + VIIa Complex", MedBlue, Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            StepBox("Vitamin K Factors", "II, VII, IX, X (+ Prot C & S)", MedAmber, Modifier.fillMaxWidth())
        }
    }
    Canvas(modifier = Modifier.fillMaxWidth().height(20.dp)) {
        val leftX = size.width * 0.25f
        val rightX = size.width * 0.75f
        val midX = size.width * 0.5f
        drawLine(MedTeal, Offset(leftX, 0f), Offset(midX, size.height), strokeWidth = 4f, cap = StrokeCap.Round)
        drawLine(MedBlue, Offset(rightX, 0f), Offset(midX, size.height), strokeWidth = 4f, cap = StrokeCap.Round)
    }
    StepBox("COMMON PATHWAY: Factor X -> Xa", "+ Factor Va + PF3 + Ca2+ (Prothrombinase Complex)", MedPurple, Modifier.fillMaxWidth())
    DownArrow(MedPurple)
    StepBox("Prothrombin (Factor II)  ->  Thrombin (Factor IIa)", "Amplifies Factors V, VIII, XI & activates Platelets", MedAmber, Modifier.fillMaxWidth())
    DownArrow(MedCrimson)
    StepBox("Fibrinogen (Factor I)  ->  Fibrin Monomer -> Cross-Linked Clot", "Stabilized by Factor XIIIa (Fibrin Stabilizing Factor)", MedEmerald, Modifier.fillMaxWidth())
}

// 2. TCA CYCLE (Circular Mitochondrial Wheel)
@Composable
private fun TcaCycleDiagram() {
    PlateHeader("KREBS / TCA CYCLE (MITOCHONDRIAL MATRIX)", "1 Acetyl-CoA -> 3 NADH + 1 FADH2 + 1 GTP = 10 ATP | Rate-Limiting: Isocitrate DH", MedBlue)
    StepBox("Pyruvate (3C) --[PDH Complex]--> Acetyl-CoA (2C)", "Needs Thiamine (B1), B2, B3, B5, Lipoate", MedTeal, Modifier.fillMaxWidth())
    DownArrow(MedBlue, "Citrate Synthase")
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            StepBox("Oxaloacetate (4C)", "<- Malate (+1 NADH)", MedPurple, Modifier.fillMaxWidth())
            StepBox("Fumarate (4C)", "<- Succinate (+1 FADH2)", MedEmerald, Modifier.fillMaxWidth())
            StepBox("Succinyl-CoA (4C)", "-> +1 GTP (Substrate)", MedTeal, Modifier.fillMaxWidth())
        }
        Box(modifier = Modifier.size(86.dp), contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.size(82.dp)) {
                drawCircle(
                    color = MedBlue.copy(alpha = 0.25f),
                    style = Stroke(width = 8f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 6f)))
                )
                drawCircle(color = MedBlue.copy(alpha = 0.08f), radius = size.minDimension * 0.36f)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("TCA", fontWeight = FontWeight.ExtraBold, color = MedBlue, fontSize = 14.sp)
                Text("10 ATP", fontWeight = FontWeight.Bold, color = MedCrimson, fontSize = 11.sp)
                Text("2 CO2", color = PlateSubInk, fontSize = 10.sp)
            }
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            StepBox("Citrate (6C)", "-> Isocitrate (Aconitase)", MedBlue, Modifier.fillMaxWidth())
            StepBox("Isocitrate (6C)", "Isocitrate DH (Rate-Limit!)", MedCrimson, Modifier.fillMaxWidth())
            StepBox("Alpha-KG (5C)", "+1 NADH, -CO2", MedAmber, Modifier.fillMaxWidth())
        }
    }
    Text(
        "Note: Succinate Dehydrogenase (Succinate -> Fumarate) is the ONLY membrane-bound TCA enzyme (ETC Complex II).",
        style = MaterialTheme.typography.labelSmall,
        color = PlateSubInk,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

// 3. UREA CYCLE (2-Compartment Mitochondria + Cytosol)
@Composable
private fun UreaCycleDiagram() {
    PlateHeader("UREA CYCLE (LIVER HEPATOCYTE)", "Detoxifies NH3 -> Water-Soluble Urea | 2 Steps Mitochondria + 3 Steps Cytosol", MedPurple)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFFFF7ED))
            .border(1.2.dp, MedAmber, RoundedCornerShape(10.dp))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text("COMPARTMENT 1: MITOCHONDRIA", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MedAmber)
        StepBox("1. NH3 + CO2 + 2 ATP  ->  Carbamoyl Phosphate", "CPS-I (Rate-Limiting; Activated by N-Acetylglutamate)", MedCrimson, Modifier.fillMaxWidth())
        DownArrow(MedAmber)
        StepBox("2. Carbamoyl-P + Ornithine  ->  Citrulline", "Ornithine Transcarbamoylase (OTC)", MedBlue, Modifier.fillMaxWidth())
    }
    DownArrow(MedTeal, "Citrulline exits to Cytosol")
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFF0FDF4))
            .border(1.2.dp, MedEmerald, RoundedCornerShape(10.dp))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text("COMPARTMENT 2: CYTOSOL", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MedEmerald)
        StepBox("3. Citrulline + Aspartate (2nd N)  ->  Argininosuccinate", "ASS (Consumes 1 ATP -> AMP + PPi)", MedTeal, Modifier.fillMaxWidth())
        DownArrow(MedEmerald)
        StepBox("4. Argininosuccinate  ->  Arginine + Fumarate", "ASL (Fumarate links to Krebs / TCA Cycle!)", MedPurple, Modifier.fillMaxWidth())
        DownArrow(MedEmerald)
        StepBox("5. Arginine + H2O  ->  UREA (Kidney) + Ornithine", "Arginase • Ornithine re-enters Mitochondria", MedEmerald, Modifier.fillMaxWidth())
    }
}

// 4. LIPID METABOLISM
@Composable
private fun LipidMetabolismDiagram() {
    PlateHeader("LIPID METABOLISM & LIPOPROTEIN TRANSPORT", "Carnitine Beta-Oxidation + Cholesterol/Ketones + Lipoprotein Cascade", MedTeal)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            StepBox("Fatty Acyl-CoA", "Cytosol Activation", MedBlue, Modifier.fillMaxWidth())
            DownArrow(MedCrimson, "CPT-I Shuttle")
            StepBox("Beta-Oxidation", "Mitochondria -> Acetyl-CoA\n(1 Palmitate = 106 ATP)", MedTeal, Modifier.fillMaxWidth())
            DownArrow(MedAmber)
            StepBox("Ketones / Cholesterol", "HMG-CoA Reductase\n(Inhibited by Statins)", MedAmber, Modifier.fillMaxWidth())
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            StepBox("Chylomicrons", "Exogenous TG (ApoB-48)", MedPurple, Modifier.fillMaxWidth())
            DownArrow(MedPurple, "LPL + ApoC-II")
            StepBox("VLDL -> IDL -> LDL", "Endogenous TG -> Cholesterol\n(ApoB-100 = Bad)", MedCrimson, Modifier.fillMaxWidth())
            DownArrow(MedEmerald, "LCAT + ApoA-I")
            StepBox("HDL (Good)", "Reverse Cholesterol Transport\nto Liver", MedEmerald, Modifier.fillMaxWidth())
        }
    }
}

// 5. BILIRUBIN METABOLISM
@Composable
private fun BilirubinPathwayDiagram() {
    PlateHeader("BILIRUBIN METABOLISM (HEME TO EXCRETION)", "Van den Bergh: Indirect (Unconjugated) vs Direct (Conjugated)", MedAmber)
    StepBox("1. Senescent RBC (120d) -> Heme -> Biliverdin", "Spleen / RES (Heme Oxygenase)", MedCrimson, Modifier.fillMaxWidth())
    DownArrow(MedAmber, "Biliverdin Reductase")
    StepBox("2. Unconjugated Bilirubin + Serum Albumin", "INDIRECT • Water-Insoluble • Cannot filter into Urine", MedAmber, Modifier.fillMaxWidth())
    DownArrow(MedBlue, "Liver: UDP-GT Enzyme")
    StepBox("3. Bilirubin Diglucuronide (Conjugated)", "DIRECT • Water-Soluble • Excreted in Bile", MedBlue, Modifier.fillMaxWidth())
    DownArrow(MedTeal, "Gut Bacteria")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        StepBox("Stercobilin (80%)", "Brown Stool Pigment\n(Absent = Clay Stool)", MedEmerald, Modifier.weight(1f))
        StepBox("Urobilinogen (20%)", "Enterohepatic Cycle &\nUrine Urobilin (Yellow)", MedPurple, Modifier.weight(1f))
    }
}

// 6. LFT FLOWCHART
@Composable
private fun LftFlowchartDiagram() {
    PlateHeader("LIVER FUNCTION TEST (LFT) DIAGNOSTIC FLOWCHART", "Distinguishing Hepatocellular Injury vs Cholestatic / Obstructive Jaundice", MedBlue)
    StepBox("Abnormal LFT Screening Panel", "Bilirubin (T/D/I), ALT, AST, ALP, GGT, Total Protein, Albumin, PT", MedBlue, Modifier.fillMaxWidth())
    DownArrow(PlateSubInk)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            StepBox("Hepatocellular Pattern", "ALT & AST >>> ALP", MedCrimson, Modifier.fillMaxWidth())
            StepBox("ALT > AST", "Acute Viral Hepatitis\n(More liver-specific)", MedCrimson, Modifier.fillMaxWidth())
            StepBox("AST : ALT > 2 : 1", "Alcoholic Liver Disease\n(Mitochondrial AST)", MedAmber, Modifier.fillMaxWidth())
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            StepBox("Cholestatic Pattern", "ALP & Direct Bili >>> ALT", MedTeal, Modifier.fillMaxWidth())
            StepBox("GGT Elevated", "Confirms Hepatobiliary\nObstruction / Gallstone", MedTeal, Modifier.fillMaxWidth())
            StepBox("GGT Normal", "Bone ALP Source\n(Paget's, Rickets, Growth)", MedPurple, Modifier.fillMaxWidth())
        }
    }
    StepBox("Synthetic Function Reserve: Low Albumin (<3.5 g/dL) + Prolonged PT = Chronic Liver Failure", "", MedEmerald, Modifier.fillMaxWidth())
}

// 7. KFT FLOWCHART
@Composable
private fun KftFlowchartDiagram() {
    PlateHeader("KIDNEY FUNCTION TEST (KFT) & NEPHRON FLOWCHART", "Glomerular Filtration (GFR / Creatinine) & Azotemia Differentiation", MedTeal)
    StepBox("1. Glomerular Filtration (Normal GFR ~125 mL/min)", "Inulin = Gold Standard | Creatinine Clearance = (U x V) / P", MedBlue, Modifier.fillMaxWidth())
    DownArrow(MedTeal)
    StepBox("2. Serum Creatinine (0.6-1.2 mg/dL) & Urea (15-40 mg/dL)", "Jaffe's Alkaline Picrate (520 nm) | Rises after >50% GFR lost", MedTeal, Modifier.fillMaxWidth())
    DownArrow(MedAmber, "Check BUN : Creatinine Ratio")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        StepBox("Prerenal Azotemia", "BUN:Cr > 20:1\nDehydration / Shock", MedAmber, Modifier.weight(1f))
        StepBox("Intrinsic Renal", "BUN:Cr 10-15:1\nATN / Glomerulonephritis", MedCrimson, Modifier.weight(1f))
        StepBox("Early Diabetic Screen", "Microalbuminuria\n30-300 mg/24h", MedEmerald, Modifier.weight(1f))
    }
}

// 8. RBC MATURATION (Canvas cell progression)
@Composable
private fun RbcMaturationDiagram() {
    PlateHeader("RBC MATURATION (ERYTHROPOIESIS • ~7 DAYS)", "Cell Shrinks (20 -> 7.2 um) | Blue RNA -> Pink Hb | Nucleus Extruded at Stage 4", MedCrimson)
    val stages = listOf(
        Triple("1. Pronormoblast", "20 um • Deep Blue", Color(0xFF1D4ED8)),
        Triple("2. Basophilic", "15 um • Blue", Color(0xFF2563EB)),
        Triple("3. Polychromatic", "12 um • 1st Hb!", Color(0xFF7C3AED)),
        Triple("4. Orthochromatic", "9 um • Pyknotic", Color(0xFFDB2777)),
        Triple("5. Reticulocyte", "8 um • RNA Net", Color(0xFFE11D48)),
        Triple("6. Mature RBC", "7.2 um • Biconcave", Color(0xFFEF4444))
    )
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        stages.take(3).forEachIndexed { idx, (name, sub, cytoColor) ->
            CellStageBadge(name, sub, cytoColor, nucleusFraction = 0.72f - idx * 0.10f, radiusDp = 24 - idx * 3, isRetic = false, isMatureRbc = false, modifier = Modifier.weight(1f))
        }
    }
    DownArrow(MedCrimson, "Nucleus Expelled (Orthochromatic -> Reticulocyte)")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        stages.drop(3).forEachIndexed { idx, (name, sub, cytoColor) ->
            CellStageBadge(
                name = name,
                sub = sub,
                cytoColor = cytoColor,
                nucleusFraction = if (idx == 0) 0.36f else 0f,
                radiusDp = 18 - idx * 2,
                isRetic = idx == 1,
                isMatureRbc = idx == 2,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun CellStageBadge(
    name: String,
    sub: String,
    cytoColor: Color,
    nucleusFraction: Float,
    radiusDp: Int,
    isRetic: Boolean,
    isMatureRbc: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(2.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Canvas(modifier = Modifier.size(54.dp)) {
            val r = (radiusDp.toFloat() / 26f) * (size.minDimension * 0.45f)
            drawCircle(color = cytoColor.copy(alpha = 0.25f), radius = r)
            drawCircle(color = cytoColor, radius = r, style = Stroke(width = 3.5f))
            if (nucleusFraction > 0f) {
                drawCircle(color = Color(0xFF4C1D95), radius = r * nucleusFraction)
            } else if (isRetic) {
                drawLine(Color(0xFF1E3A8A), Offset(center.x - r * 0.45f, center.y - r * 0.2f), Offset(center.x + r * 0.4f, center.y + r * 0.25f), 2.5f)
                drawLine(Color(0xFF1E3A8A), Offset(center.x - r * 0.2f, center.y + r * 0.4f), Offset(center.x + r * 0.35f, center.y - r * 0.3f), 2.5f)
            } else if (isMatureRbc) {
                drawCircle(color = PlateBg.copy(alpha = 0.85f), radius = r * 0.38f)
            }
        }
        Text(name, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = PlateInk, textAlign = TextAlign.Center, fontSize = 10.sp)
        Text(sub, style = MaterialTheme.typography.labelSmall, color = PlateSubInk, textAlign = TextAlign.Center, fontSize = 9.sp)
    }
}

// 9. HEMOGLOBIN STRUCTURE
@Composable
private fun HemoglobinStructureDiagram() {
    PlateHeader("HEMOGLOBIN A (HbA = alpha2-beta2) TETRAMER", "4 Globin Chains + 4 Protoporphyrin IX Heme Rings + 4 Ferrous (Fe2+) -> Binds 4 O2", MedCrimson)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        SubunitCard("Alpha-1 Chain", "141 AA • Chr 16", MedBlue, Modifier.weight(1f))
        SubunitCard("Beta-1 Chain", "146 AA • Chr 11", MedTeal, Modifier.weight(1f))
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        SubunitCard("Beta-2 Chain", "146 AA • Chr 11", MedTeal, Modifier.weight(1f))
        SubunitCard("Alpha-2 Chain", "141 AA • Chr 16", MedBlue, Modifier.weight(1f))
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        StepBox("HbA (97%)", "alpha2-beta2", MedBlue, Modifier.weight(1f))
        StepBox("HbA2 (2.5%)", "alpha2-delta2", MedPurple, Modifier.weight(1f))
        StepBox("HbF (<1%)", "alpha2-gamma2", MedEmerald, Modifier.weight(1f))
    }
}

@Composable
private fun SubunitCard(title: String, detail: String, color: Color, modifier: Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.10f))
            .border(1.2.dp, color.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(MedCrimson.copy(alpha = 0.16f))
                .border(1.5.dp, MedCrimson, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("Fe2+", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = MedCrimson)
        }
        Column {
            Text(title, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = PlateInk)
            Text("$detail • Heme+O2", style = MaterialTheme.typography.labelSmall, color = PlateSubInk, fontSize = 9.sp)
        }
    }
}

// 10. WBC MATURATION (Granulopoiesis)
@Composable
private fun WbcMaturationDiagram() {
    PlateHeader("WBC MATURATION (GRANULOPOIESIS • 6 STAGES)", "Mitotic Pool (1-3) -> Non-Dividing Maturation Pool (4-6)", MedPurple)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        StepBox("1. Myeloblast", "Nucleoli, NO granules", MedBlue, Modifier.weight(1f))
        StepBox("2. Promyelocyte", "Primary (MPO+) granules", MedBlue, Modifier.weight(1f))
        StepBox("3. Myelocyte", "Specific granules\nLAST MITOSIS!", MedCrimson, Modifier.weight(1f))
    }
    DownArrow(MedPurple, "Maturation Pool (No Cell Division)")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        StepBox("4. Metamyelocyte", "Kidney-bean nucleus", MedTeal, Modifier.weight(1f))
        StepBox("5. Band (Stab)", "Horseshoe nucleus\n(Left Shift = Sepsis)", MedAmber, Modifier.weight(1f))
        StepBox("6. Segmented", "2-5 lobes Neutrophil\n(>5 = B12 Def.)", MedEmerald, Modifier.weight(1f))
    }
}

// 11. GRAM STAINING (Color transition strip)
@Composable
private fun GramStainingDiagram() {
    PlateHeader("GRAM STAINING COLOR TRANSITION FLOWCHART", "Thick Peptidoglycan (Gram+ Purple) vs Thin Peptidoglycan + LPS (Gram- Pink)", MedPurple)
    val rows = listOf(
        Triple("1. Crystal Violet (1m)", Color(0xFF6D28D9), Color(0xFF6D28D9)),
        Triple("2. Gram's Iodine (1m)", Color(0xFF5B21B6), Color(0xFF5B21B6)),
        Triple("3. Acetone / Alcohol (15s)", Color(0xFF6D28D9), Color(0xFFE2E8F0)),
        Triple("4. Safranin Counterstain (30s)", Color(0xFF6D28D9), Color(0xFFEC4899))
    )
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("Reagent Step", modifier = Modifier.weight(1.7f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = PlateInk)
        Text("Gram+ Cocci", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MedPurple, textAlign = TextAlign.Center)
        Text("Gram- Rods", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MedCrimson, textAlign = TextAlign.Center)
    }
    rows.forEach { (step, posCol, negCol) ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White)
                .border(0.8.dp, PlateBorder, RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(step, modifier = Modifier.weight(1.7f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold, color = PlateInk)
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    repeat(3) {
                        Box(modifier = Modifier.size(11.dp).clip(CircleShape).background(posCol))
                    }
                }
            }
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(2) {
                        Box(
                            modifier = Modifier
                                .width(16.dp)
                                .height(7.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(negCol)
                                .border(0.7.dp, PlateSubInk.copy(alpha = 0.4f), RoundedCornerShape(4.dp))
                        )
                    }
                }
            }
        }
    }
}

// 12. ZIEHL-NEELSEN AFB STAINING
@Composable
private fun ZnStainingDiagram() {
    PlateHeader("ZIEHL-NEELSEN (ZN) ACID-FAST STAINING FLOWCHART", "Detects Mycolic Acid Wall: Pink/Red Beaded AFB Rods on Blue Background", MedCrimson)
    StepBox("Step 1: 1% Carbol Fuchsin + Gentle Heat (5 min)", "Steam softens waxy Mycolic Acid -> All bacteria stain RED", MedCrimson, Modifier.fillMaxWidth())
    DownArrow(MedAmber)
    StepBox("Step 2: Acid Decolorizer (2-3 min)", "M. tuberculosis: 20% H2SO4 | M. leprae: 5% H2SO4 | Nocardia: 1% H2SO4", MedAmber, Modifier.fillMaxWidth())
    DownArrow(MedBlue)
    StepBox("Step 3: 0.1% Methylene Blue Counterstain (1-2 min)", "Background cells & non-AFB turn BLUE; AFB stays BRIGHT PINK/RED", MedBlue, Modifier.fillMaxWidth())
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFDBEAFE))
            .border(1.2.dp, MedBlue, RoundedCornerShape(10.dp))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text("100x Oil Immersion View", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MedBlue)
            Text("Curved pink/red beaded rods (AFB) against Methylene Blue background", style = MaterialTheme.typography.labelSmall, color = PlateInk)
        }
        Canvas(modifier = Modifier.size(64.dp, 38.dp)) {
            drawLine(Color(0xFFE11D48), Offset(8f, 12f), Offset(32f, 20f), strokeWidth = 5f, cap = StrokeCap.Round)
            drawLine(Color(0xFFE11D48), Offset(28f, 30f), Offset(54f, 14f), strokeWidth = 5f, cap = StrokeCap.Round)
            drawCircle(Color(0xFF1D4ED8).copy(alpha = 0.45f), radius = 7f, center = Offset(14f, 28f))
            drawCircle(Color(0xFF1D4ED8).copy(alpha = 0.45f), radius = 6f, center = Offset(50f, 30f))
        }
    }
}

// 13. BACTERIAL CLASSIFICATION TREE
@Composable
private fun BacterialClassificationDiagram() {
    PlateHeader("BACTERIAL CLASSIFICATION BENCH TREE", "Gram Stain -> Shape (Cocci vs Bacilli) -> Rapid Biochemical Split", MedBlue)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            StepBox("GRAM-POSITIVE (Purple)", "Thick Peptidoglycan", MedPurple, Modifier.fillMaxWidth())
            StepBox("Cocci", "Catalase+: Staph (Coag+ S. aureus)\nCatalase-: Streptococcus", MedPurple, Modifier.fillMaxWidth())
            StepBox("Bacilli", "Spore: Bacillus, Clostridium\nNon-Spore: Corynebacterium", MedBlue, Modifier.fillMaxWidth())
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            StepBox("GRAM-NEGATIVE (Pink)", "Thin Wall + Outer LPS", MedCrimson, Modifier.fillMaxWidth())
            StepBox("Diplococci (Kidney)", "Neisseria gonorrhoeae (Glu+)\nN. meningitidis (Glu+ Mal+)", MedAmber, Modifier.fillMaxWidth())
            StepBox("Bacilli (MacConkey)", "Pink LF: E. coli, Klebsiella\nPale NLF: Salmonella, Shigella, Pseudo", MedTeal, Modifier.fillMaxWidth())
        }
    }
}

// 14. CULTURE MEDIA PETRI PLATES ATLAS
@Composable
private fun CultureMediaPlatesDiagram() {
    PlateHeader("CULTURE MEDIA IDENTIFICATION ATLAS", "Color-Coded Agar Plates & Key Diagnostic Reactions", MedEmerald)
    val plates = listOf(
        Triple("Blood Agar", "Alpha Green | Beta Clear", Color(0xFFB91C1C)),
        Triple("Chocolate Agar", "X & V Factors (H. flu)", Color(0xFF78350F)),
        Triple("MacConkey Agar", "Pink LF vs Pale NLF", Color(0xFFBE185D)),
        Triple("CLED Agar", "Urine (Stops Swarming)", Color(0xFF0D9488)),
        Triple("TCBS Agar", "Yellow Vibrio Colonies", Color(0xFF15803D)),
        Triple("LJ Medium", "Buff M. tb on Green", Color(0xFF047857))
    )
    plates.chunked(3).forEach { rowItems ->
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            rowItems.forEach { (title, sub, agarColor) ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color.White)
                        .border(0.8.dp, PlateBorder, RoundedCornerShape(10.dp))
                        .padding(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Canvas(modifier = Modifier.size(44.dp)) {
                        drawCircle(color = agarColor, radius = size.minDimension * 0.44f)
                        drawCircle(color = Color.White.copy(alpha = 0.6f), radius = size.minDimension * 0.46f, style = Stroke(width = 2.5f))
                        val colonyColor = when (title) {
                            "TCBS Agar" -> Color(0xFFFACC15)
                            "MacConkey Agar" -> Color(0xFFF9A8D4)
                            "Blood Agar" -> Color(0xFFFDE68A)
                            "LJ Medium" -> Color(0xFFF5F5DC)
                            else -> Color(0xFFF8FAFC)
                        }
                        drawCircle(colonyColor, radius = 3.5f, center = Offset(center.x - 8f, center.y - 4f))
                        drawCircle(colonyColor, radius = 4f, center = Offset(center.x + 6f, center.y + 5f))
                        drawCircle(colonyColor, radius = 3f, center = Offset(center.x + 2f, center.y - 9f))
                    }
                    Spacer(Modifier.height(3.dp))
                    Text(title, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = PlateInk, textAlign = TextAlign.Center, fontSize = 10.sp)
                    Text(sub, style = MaterialTheme.typography.labelSmall, color = PlateSubInk, textAlign = TextAlign.Center, fontSize = 8.5.sp, lineHeight = 11.sp)
                }
            }
        }
    }
}

// 15. ANTIGEN-ANTIBODY PRECIPITIN CURVE (PROZONE / EQUIVALENCE / POSTZONE)
@Composable
private fun AntigenAntibodyCurveDiagram() {
    PlateHeader("MARRACK'S LATTICE & PRECIPITIN ZONE CURVE", "Prozone (Ab Excess) -> Zone of Equivalence (Peak) -> Postzone (Ag Excess)", MedBlue)
    Canvas(modifier = Modifier.fillMaxWidth().height(128.dp).padding(horizontal = 8.dp, vertical = 4.dp)) {
        val w = size.width
        val h = size.height
        val padL = 22f
        val padB = 22f
        val plotW = w - padL - 12f
        val plotH = h - padB - 10f

        // Shaded vertical zones
        drawRect(MedCrimson.copy(alpha = 0.12f), Offset(padL, 10f), Size(plotW * 0.30f, plotH))
        drawRect(MedEmerald.copy(alpha = 0.16f), Offset(padL + plotW * 0.30f, 10f), Size(plotW * 0.36f, plotH))
        drawRect(MedAmber.copy(alpha = 0.12f), Offset(padL + plotW * 0.66f, 10f), Size(plotW * 0.34f, plotH))

        // Axes
        drawLine(PlateInk, Offset(padL, 10f), Offset(padL, 10f + plotH), strokeWidth = 3f)
        drawLine(PlateInk, Offset(padL, 10f + plotH), Offset(w - 12f, 10f + plotH), strokeWidth = 3f)

        // Bell Curve
        val curve = Path().apply {
            moveTo(padL, 10f + plotH)
            cubicTo(
                padL + plotW * 0.28f, 10f + plotH * 0.92f,
                padL + plotW * 0.34f, 16f,
                padL + plotW * 0.48f, 16f
            )
            cubicTo(
                padL + plotW * 0.62f, 16f,
                padL + plotW * 0.72f, 10f + plotH * 0.85f,
                padL + plotW, 10f + plotH - 4f
            )
        }
        drawPath(curve, color = MedBlue, style = Stroke(width = 5f, cap = StrokeCap.Round))
        drawCircle(MedEmerald, radius = 7f, center = Offset(padL + plotW * 0.48f, 16f))
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        StepBox("PROZONE", "Antibody Excess\nFalse Negative!", MedCrimson, Modifier.weight(1f))
        StepBox("EQUIVALENCE", "Optimal Lattice\nPeak Precipitate", MedEmerald, Modifier.weight(1f))
        StepBox("POSTZONE", "Antigen Excess\nSoluble Complex", MedAmber, Modifier.weight(1f))
    }
}

// 16. DNA REPLICATION FORK
@Composable
private fun DnaReplicationForkDiagram() {
    PlateHeader("SEMICONSERVATIVE DNA REPLICATION FORK (S-PHASE)", "Helicase Unwinds | Leading (Continuous 5'->3') | Lagging (Okazaki + Ligase)", MedPurple)
    Canvas(modifier = Modifier.fillMaxWidth().height(92.dp)) {
        val w = size.width
        val h = size.height
        val forkX = w * 0.42f
        val midY = h * 0.5f

        // Double helix left of fork
        drawLine(MedBlue, Offset(12f, midY - 6f), Offset(forkX, midY - 6f), strokeWidth = 5f)
        drawLine(MedBlue, Offset(12f, midY + 6f), Offset(forkX, midY + 6f), strokeWidth = 5f)

        // Helicase triangle at fork
        drawCircle(MedAmber, radius = 14f, center = Offset(forkX, midY))

        // Upper template + Leading strand (continuous)
        drawLine(MedBlue, Offset(forkX, midY - 6f), Offset(w - 16f, 14f), strokeWidth = 4.5f)
        drawLine(MedEmerald, Offset(w - 20f, 24f), Offset(forkX + 18f, midY - 12f), strokeWidth = 4.5f, cap = StrokeCap.Round)

        // Lower template + Lagging strand (Okazaki fragments dashed)
        drawLine(MedBlue, Offset(forkX, midY + 6f), Offset(w - 16f, h - 14f), strokeWidth = 4.5f)
        drawLine(
            MedCrimson,
            Offset(forkX + 18f, midY + 14f),
            Offset(w - 20f, h - 24f),
            strokeWidth = 4.5f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(22f, 12f))
        )
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        StepBox("Helicase", "Unwinds dsDNA\n(+ Topoisomerase)", MedAmber, Modifier.weight(1f))
        StepBox("Leading Strand", "Continuous 5'->3'\nDNA Pol III / Delta", MedEmerald, Modifier.weight(1f))
        StepBox("Lagging Strand", "Okazaki Fragments\nSealed by DNA Ligase", MedCrimson, Modifier.weight(1f))
    }
}

// 17. LAB EQUIPMENT SCHEMATIC
@Composable
private fun LabEquipmentSchematicDiagram() {
    PlateHeader("SPECTROPHOTOMETER LIGHT PATH & CENTRIFUGE RCF", "Beer-Lambert Law (A = e x c x l) & RCF = 1.118 x 10^-5 x r x RPM^2", MedBlue)
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        StepBox("Lamp", "W / D2", MedAmber, Modifier.weight(1f))
        Icon(Icons.Filled.ArrowForward, contentDescription = null, tint = PlateSubInk, modifier = Modifier.size(14.dp))
        StepBox("Prism", "Monochrom.", MedPurple, Modifier.weight(1.1f))
        Icon(Icons.Filled.ArrowForward, contentDescription = null, tint = PlateSubInk, modifier = Modifier.size(14.dp))
        StepBox("Cuvette", "Quartz UV", MedTeal, Modifier.weight(1.1f))
        Icon(Icons.Filled.ArrowForward, contentDescription = null, tint = PlateSubInk, modifier = Modifier.size(14.dp))
        StepBox("Detector", "Readout A", MedEmerald, Modifier.weight(1f))
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        StepBox("Centrifuge Balancing", "Always balance equal tubes\ndiametrically opposite (180 deg)", MedTeal, Modifier.weight(1f))
        StepBox("Autoclave vs Oven", "Autoclave: 121 C / 15 psi / 15m\nHot Air Oven: 160 C / 2 hr", MedBlue, Modifier.weight(1f))
    }
}

@Composable
private fun GenericFlowSchematic(nodes: List<FlowchartNode>) {
    nodes.forEachIndexed { idx, node ->
        StepBox(node.title, node.subtitle, Color(node.accentHex), Modifier.fillMaxWidth())
        if (idx < nodes.lastIndex) {
            DownArrow(Color(node.accentHex))
        }
    }
}
