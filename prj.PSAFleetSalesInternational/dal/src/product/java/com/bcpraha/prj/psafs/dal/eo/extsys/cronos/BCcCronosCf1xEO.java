package com.bcpraha.prj.psafs.dal.eo.extsys.cronos;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCronosCf1xEO}
 * </p>
 * <p>
 * Description: CRONOS CF1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 17:40
 */
@Entity
@Table(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosCf1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CRONOS_CF1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CRONOS_CF1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CRONOS_CF1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosCf1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CCF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CCF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CCF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CCF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CCF_LENGTH)
	private String ccf;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_LENGTH)
	private String type;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CAR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CAR_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CAR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CAR_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CAR_LENGTH)
	private String car;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_CREATION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_CREATION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_CREATION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_CREATION_LENGTH)
	private String userCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CREATION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CREATION_NULLABLE)
	private Date dateCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_LENGTH)
	private String userModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_MODIF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_MODIF_NULLABLE)
	private Date dateModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_SERVI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_SERVI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_SERVI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_SERVI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.USER_MODIF_SERVI_LENGTH)
	private String userModifServi;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_MODIF_SERVI_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_MODIF_SERVI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_MODIF_SERVI_NULLABLE)
	private Date dateModifServi;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANNUL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANNUL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANNUL_NULLABLE)
	private Date dateAnnul;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MOTIF_ANNUL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MOTIF_ANNUL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MOTIF_ANNUL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MOTIF_ANNUL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MOTIF_ANNUL_LENGTH)
	private String motifAnnul;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.BDC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.BDC_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.BDC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.BDC_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.BDC_LENGTH)
	private String bdc;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_DOSSIER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_DOSSIER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_DOSSIER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_DOSSIER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_DOSSIER_LENGTH)
	private String numDossier;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PSV_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PSV_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PSV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PSV_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PSV_LENGTH)
	private String psv;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.APPORTEUR_AFFAIRES_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.APPORTEUR_AFFAIRES_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.APPORTEUR_AFFAIRES_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.APPORTEUR_AFFAIRES_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.APPORTEUR_AFFAIRES_LENGTH)
	private String apporteurAffaires;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CODE_VENDEUR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CODE_VENDEUR_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CODE_VENDEUR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CODE_VENDEUR_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CODE_VENDEUR_LENGTH)
	private String codeVendeur;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CANAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CANAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CANAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CANAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CANAL_LENGTH)
	private String canal;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_CANAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_CANAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_CANAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_CANAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_CANAL_LENGTH)
	private String ssCanal;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_SS_CANAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_SS_CANAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_SS_CANAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_SS_CANAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.SS_SS_CANAL_LENGTH)
	private String ssSsCanal;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_LIV_ANNONCEE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_LIV_ANNONCEE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_LIV_ANNONCEE_NULLABLE)
	private Date dateLivAnnoncee;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.IND_FLAG_TOT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.IND_FLAG_TOT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.IND_FLAG_TOT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.IND_FLAG_TOT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.IND_FLAG_TOT_LENGTH)
	private String indFlagTot;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ORIGINE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ORIGINE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ORIGINE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ORIGINE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ORIGINE_LENGTH)
	private String origine;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.OBSERVATIONS_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.OBSERVATIONS_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.OBSERVATIONS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.OBSERVATIONS_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.OBSERVATIONS_LENGTH)
	private String observations;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_CLIENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_CLIENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_CLIENT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_CLIENT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPE_CLIENT_LENGTH)
	private String typeClient;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FILLER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FILLER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FILLER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FILLER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FILLER_LENGTH)
	private String filler;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_AFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_AFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_AFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_AFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_AFF_LENGTH)
	private String numAff;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LIGNE_AFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LIGNE_AFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LIGNE_AFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LIGNE_AFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LIGNE_AFF_LENGTH)
	private String numLigneAff;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.INSTRUCTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.INSTRUCTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.INSTRUCTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.INSTRUCTION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.INSTRUCTION_LENGTH)
	private String instruction;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_CONTRAT_FIN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_CONTRAT_FIN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_CONTRAT_FIN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_CONTRAT_FIN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_CONTRAT_FIN_LENGTH)
	private String numContratFin;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CONTRAT_FIN_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CONTRAT_FIN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CONTRAT_FIN_NULLABLE)
	private Date dateContratFin;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODE_PAIEMENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODE_PAIEMENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODE_PAIEMENT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODE_PAIEMENT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODE_PAIEMENT_LENGTH)
	private String modePaiement;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CREATION_BDC_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CREATION_BDC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_CREATION_BDC_NULLABLE)
	private Date dateCreationBdc;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SYS_RDS_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SYS_RDS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SYS_RDS_NULLABLE)
	private Date dateAnnSysRds;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_BDC_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_BDC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_BDC_NULLABLE)
	private Date dateAnnSaisieBdc;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SYS_CCF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SYS_CCF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SYS_CCF_NULLABLE)
	private Date dateAnnSysCcf;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_CCF1_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_CCF1_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_CCF1_NULLABLE)
	private Date dateAnnSaisieCcf1;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_CCF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_CCF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SAISIE_CCF_NULLABLE)
	private Date dateAnnSaisieCcf;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TITRE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TITRE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TITRE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TITRE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TITRE_LENGTH)
	private String titre;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SERVI3_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SERVI3_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.DATE_ANN_SERVI3_NULLABLE)
	private Date dateAnnServi3;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO1_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO1_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO1_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO1_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO1_LENGTH)
	private String promo1;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO2_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO2_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO2_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO2_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.PROMO2_LENGTH)
	private String promo2;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FLOTTE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FLOTTE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FLOTTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FLOTTE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.FLOTTE_LENGTH)
	private String flotte;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REMISE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REMISE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REMISE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REMISE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REMISE_LENGTH)
	private String remise;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ANCIEN_VHL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ANCIEN_VHL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ANCIEN_VHL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ANCIEN_VHL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.ANCIEN_VHL_LENGTH)
	private String ancienVhl;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REPRISE_ANCIEN_VHL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REPRISE_ANCIEN_VHL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REPRISE_ANCIEN_VHL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REPRISE_ANCIEN_VHL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.REPRISE_ANCIEN_VHL_LENGTH)
	private String repriseAncienVhl;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.VIN_REPRIS_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.VIN_REPRIS_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.VIN_REPRIS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.VIN_REPRIS_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.VIN_REPRIS_LENGTH)
	private String vinRepris;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MARQUE_REPRIS_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MARQUE_REPRIS_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MARQUE_REPRIS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MARQUE_REPRIS_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MARQUE_REPRIS_LENGTH)
	private String marqueRepris;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODELE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODELE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODELE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODELE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.MODELE_LENGTH)
	private String modele;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.AM_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.AM_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.AM_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.AM_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.AM_LENGTH)
	private String am;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPUTIL_CCF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPUTIL_CCF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPUTIL_CCF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPUTIL_CCF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.TYPUTIL_CCF_LENGTH)
	private String typutilCcf;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LOT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LOT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LOT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LOT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.NUM_LOT_LENGTH)
	private String numLot;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CCF_VS_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CCF_VS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CCF_VS_NULLABLE)
	private Boolean ccfVs;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_OCVS_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_OCVS_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_OCVS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_OCVS_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_OCVS_LENGTH)
	private String coVsOcvs;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_PARK_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_PARK_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_PARK_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_PARK_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_PARK_LENGTH)
	private String coVsPark;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_MANAGER_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_MANAGER_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_MANAGER_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_MANAGER_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_MANAGER_CODE_LENGTH)
	private String coVsManagerCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_CENTRE_ANIM_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_CENTRE_ANIM_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_CENTRE_ANIM_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_CENTRE_ANIM_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_CENTRE_ANIM_LENGTH)
	private String coVsCentreAnim;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_USE_MODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_USE_MODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_USE_MODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_USE_MODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_VS_USE_MODE_LENGTH)
	private String coVsUseMode;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.INDICATEUR_VCG_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.INDICATEUR_VCG_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.INDICATEUR_VCG_NULLABLE)
	private Boolean indicateurVcg;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_FUNDED_BATTERY_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_FUNDED_BATTERY_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_FUNDED_BATTERY_NULLABLE)
	private Boolean coFundedBattery;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_RENTER_CUST_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_RENTER_CUST_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_RENTER_CUST_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_RENTER_CUST_TYPE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_RENTER_CUST_TYPE_LENGTH)
	private String coRenterCustType;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_TRN_CODIGO_OUT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_TRN_CODIGO_OUT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_TRN_CODIGO_OUT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_TRN_CODIGO_OUT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_TRN_CODIGO_OUT_LENGTH)
	private String coTrnCodigoOut;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_C1ST_ID_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_C1ST_ID_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_C1ST_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_C1ST_ID_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_C1ST_ID_LENGTH)
	private String coCliC1StId;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_OXC_AVANTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_OXC_AVANTAGE_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_OXC_AVANTAGE_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_OXC_AVANTAGE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_OXC_AVANTAGE_NULLABLE)
	private BigDecimal coOxcAvantage;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOHT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOHT_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOHT_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOHT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOHT_NULLABLE)
	private BigDecimal coPaiPrixcataloht;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOTTC_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOTTC_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOTTC_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOTTC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXCATALOTTC_NULLABLE)
	private BigDecimal coPaiPrixcatalottc;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETHT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETHT_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETHT_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETHT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETHT_NULLABLE)
	private BigDecimal coPaiPrixnetht;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETTTC_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETTTC_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETTTC_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETTTC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_PAI_PRIXNETTTC_NULLABLE)
	private BigDecimal coPaiPrixnetttc;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_GLOB_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_GLOB_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_GLOB_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_GLOB_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_GLOB_NULLABLE)
	private BigDecimal coCdcRemPorGlob;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_B2B_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_B2B_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_B2B_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_B2B_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_REM_POR_B2B_NULLABLE)
	private BigDecimal coCdcRemPorB2B;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_B2B_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_B2B_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_B2B_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_B2B_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_B2B_NULLABLE)
	private BigDecimal coCdcMontHtB2B;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_B2B_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_B2B_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_B2B_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_B2B_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_B2B_NULLABLE)
	private BigDecimal coCdcMontTtcB2B;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_GLOB_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_GLOB_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_GLOB_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_GLOB_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_HT_GLOB_NULLABLE)
	private BigDecimal coCdcMontHtGlob;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_GLOB_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_GLOB_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_GLOB_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_GLOB_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_MONT_TTC_GLOB_NULLABLE)
	private BigDecimal coCdcMontTtcGlob;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_PROTO_ID_PRT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_PROTO_ID_PRT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_PROTO_ID_PRT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_PROTO_ID_PRT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_PROTO_ID_PRT_LENGTH)
	private String coCdcProtoIdPrt;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_OXC_TYPEACQUIS_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_OXC_TYPEACQUIS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_OXC_TYPEACQUIS_NULLABLE)
	private Integer coOxcTypeacquis;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_SFI_CODSOCFINAN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_SFI_CODSOCFINAN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_SFI_CODSOCFINAN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_SFI_CODSOCFINAN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_SFI_CODSOCFINAN_LENGTH)
	private String coSfiCodsocfinan;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_NUMERO_RA_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_NUMERO_RA_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_NUMERO_RA_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_NUMERO_RA_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CLI_NUMERO_RA_LENGTH)
	private String coCliNumeroRa;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_COMMDE_LEASER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_COMMDE_LEASER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_COMMDE_LEASER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_COMMDE_LEASER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_COMMDE_LEASER_LENGTH)
	private String coCdcCommdeLeaser;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_CONTREMARQUE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_CONTREMARQUE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_CONTREMARQUE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_CONTREMARQUE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CO_CDC_CONTREMARQUE_LENGTH)
	private String coCdcContremarque;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosCf1xId();
	}

	/**
	 * Gets cronos cf 1 x id.
	 *
	 * @return the cronos cf 1 x id
	 */
	public BCcDataId getCronosCf1xId() {
		return cronosCf1xId;
	}

	/**
	 * Gets market mandant.
	 *
	 * @return the market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the a market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets top appli.
	 *
	 * @return the top appli
	 */
	public String getTopAppli() {
		return topAppli;
	}

	/**
	 * Sets top appli.
	 *
	 * @param aTopAppli the a top appli
	 */
	public void setTopAppli(String aTopAppli) {
		topAppli = aTopAppli;
	}

	/**
	 * Gets date extraction.
	 *
	 * @return the date extraction
	 */
	public Date getDateExtraction() {
		return dateExtraction;
	}

	/**
	 * Sets date extraction.
	 *
	 * @param aDateExtraction the a date extraction
	 */
	public void setDateExtraction(Date aDateExtraction) {
		dateExtraction = aDateExtraction;
	}

	/**
	 * Gets ccf.
	 *
	 * @return the ccf
	 */
	public String getCcf() {
		return ccf;
	}

	/**
	 * Sets ccf.
	 *
	 * @param aCcf the a ccf
	 */
	public void setCcf(String aCcf) {
		ccf = aCcf;
	}

	/**
	 * Gets type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets type.
	 *
	 * @param aType the a type
	 */
	public void setType(String aType) {
		type = aType;
	}

	/**
	 * Gets car.
	 *
	 * @return the car
	 */
	public String getCar() {
		return car;
	}

	/**
	 * Sets car.
	 *
	 * @param aCar the a car
	 */
	public void setCar(String aCar) {
		car = aCar;
	}

	/**
	 * Gets user creation.
	 *
	 * @return the user creation
	 */
	public String getUserCreation() {
		return userCreation;
	}

	/**
	 * Sets user creation.
	 *
	 * @param aUserCreation the a user creation
	 */
	public void setUserCreation(String aUserCreation) {
		userCreation = aUserCreation;
	}

	/**
	 * Gets date creation.
	 *
	 * @return the date creation
	 */
	public Date getDateCreation() {
		return dateCreation;
	}

	/**
	 * Sets date creation.
	 *
	 * @param aDateCreation the a date creation
	 */
	public void setDateCreation(Date aDateCreation) {
		dateCreation = aDateCreation;
	}

	/**
	 * Gets user modif.
	 *
	 * @return the user modif
	 */
	public String getUserModif() {
		return userModif;
	}

	/**
	 * Sets user modif.
	 *
	 * @param aUserModif the a user modif
	 */
	public void setUserModif(String aUserModif) {
		userModif = aUserModif;
	}

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	public Date getDateModif() {
		return dateModif;
	}

	/**
	 * Sets date modif.
	 *
	 * @param aDateModif the a date modif
	 */
	public void setDateModif(Date aDateModif) {
		dateModif = aDateModif;
	}

	/**
	 * Gets user modif servi.
	 *
	 * @return the user modif servi
	 */
	public String getUserModifServi() {
		return userModifServi;
	}

	/**
	 * Sets user modif servi.
	 *
	 * @param aUserModifServi the a user modif servi
	 */
	public void setUserModifServi(String aUserModifServi) {
		userModifServi = aUserModifServi;
	}

	/**
	 * Gets date modif servi.
	 *
	 * @return the date modif servi
	 */
	public Date getDateModifServi() {
		return dateModifServi;
	}

	/**
	 * Sets date modif servi.
	 *
	 * @param aDateModifServi the a date modif servi
	 */
	public void setDateModifServi(Date aDateModifServi) {
		dateModifServi = aDateModifServi;
	}

	/**
	 * Gets date annul.
	 *
	 * @return the date annul
	 */
	public Date getDateAnnul() {
		return dateAnnul;
	}

	/**
	 * Sets date annul.
	 *
	 * @param aDateAnnul the a date annul
	 */
	public void setDateAnnul(Date aDateAnnul) {
		dateAnnul = aDateAnnul;
	}

	/**
	 * Gets motif annul.
	 *
	 * @return the motif annul
	 */
	public String getMotifAnnul() {
		return motifAnnul;
	}

	/**
	 * Sets motif annul.
	 *
	 * @param aMotifAnnul the a motif annul
	 */
	public void setMotifAnnul(String aMotifAnnul) {
		motifAnnul = aMotifAnnul;
	}

	/**
	 * Gets bdc.
	 *
	 * @return the bdc
	 */
	public String getBdc() {
		return bdc;
	}

	/**
	 * Sets bdc.
	 *
	 * @param aBdc the a bdc
	 */
	public void setBdc(String aBdc) {
		bdc = aBdc;
	}

	/**
	 * Gets num dossier.
	 *
	 * @return the num dossier
	 */
	public String getNumDossier() {
		return numDossier;
	}

	/**
	 * Sets num dossier.
	 *
	 * @param aNumDossier the a num dossier
	 */
	public void setNumDossier(String aNumDossier) {
		numDossier = aNumDossier;
	}

	/**
	 * Gets psv.
	 *
	 * @return the psv
	 */
	public String getPsv() {
		return psv;
	}

	/**
	 * Sets psv.
	 *
	 * @param aPsv the a psv
	 */
	public void setPsv(String aPsv) {
		psv = aPsv;
	}

	/**
	 * Gets apporteur affaires.
	 *
	 * @return the apporteur affaires
	 */
	public String getApporteurAffaires() {
		return apporteurAffaires;
	}

	/**
	 * Sets apporteur affaires.
	 *
	 * @param aApporteurAffaires the a apporteur affaires
	 */
	public void setApporteurAffaires(String aApporteurAffaires) {
		apporteurAffaires = aApporteurAffaires;
	}

	/**
	 * Gets code vendeur.
	 *
	 * @return the code vendeur
	 */
	public String getCodeVendeur() {
		return codeVendeur;
	}

	/**
	 * Sets code vendeur.
	 *
	 * @param aCodeVendeur the a code vendeur
	 */
	public void setCodeVendeur(String aCodeVendeur) {
		codeVendeur = aCodeVendeur;
	}

	/**
	 * Gets canal.
	 *
	 * @return the canal
	 */
	public String getCanal() {
		return canal;
	}

	/**
	 * Sets canal.
	 *
	 * @param aCanal the a canal
	 */
	public void setCanal(String aCanal) {
		canal = aCanal;
	}

	/**
	 * Gets ss canal.
	 *
	 * @return the ss canal
	 */
	public String getSsCanal() {
		return ssCanal;
	}

	/**
	 * Sets ss canal.
	 *
	 * @param aSsCanal the a ss canal
	 */
	public void setSsCanal(String aSsCanal) {
		ssCanal = aSsCanal;
	}

	/**
	 * Gets ss ss canal.
	 *
	 * @return the ss ss canal
	 */
	public String getSsSsCanal() {
		return ssSsCanal;
	}

	/**
	 * Sets ss ss canal.
	 *
	 * @param aSsSsCanal the a ss ss canal
	 */
	public void setSsSsCanal(String aSsSsCanal) {
		ssSsCanal = aSsSsCanal;
	}

	/**
	 * Gets date liv annoncee.
	 *
	 * @return the date liv annoncee
	 */
	public Date getDateLivAnnoncee() {
		return dateLivAnnoncee;
	}

	/**
	 * Sets date liv annoncee.
	 *
	 * @param aDateLivAnnoncee the a date liv annoncee
	 */
	public void setDateLivAnnoncee(Date aDateLivAnnoncee) {
		dateLivAnnoncee = aDateLivAnnoncee;
	}

	/**
	 * Gets ind flag tot.
	 *
	 * @return the ind flag tot
	 */
	public String getIndFlagTot() {
		return indFlagTot;
	}

	/**
	 * Sets ind flag tot.
	 *
	 * @param aIndFlagTot the a ind flag tot
	 */
	public void setIndFlagTot(String aIndFlagTot) {
		indFlagTot = aIndFlagTot;
	}

	/**
	 * Gets origine.
	 *
	 * @return the origine
	 */
	public String getOrigine() {
		return origine;
	}

	/**
	 * Sets origine.
	 *
	 * @param aOrigine the a origine
	 */
	public void setOrigine(String aOrigine) {
		origine = aOrigine;
	}

	/**
	 * Gets observations.
	 *
	 * @return the observations
	 */
	public String getObservations() {
		return observations;
	}

	/**
	 * Sets observations.
	 *
	 * @param aObservations the a observations
	 */
	public void setObservations(String aObservations) {
		observations = aObservations;
	}

	/**
	 * Gets type client.
	 *
	 * @return the type client
	 */
	public String getTypeClient() {
		return typeClient;
	}

	/**
	 * Sets type client.
	 *
	 * @param aTypeClient the a type client
	 */
	public void setTypeClient(String aTypeClient) {
		typeClient = aTypeClient;
	}

	/**
	 * Gets filler.
	 *
	 * @return the filler
	 */
	public String getFiller() {
		return filler;
	}

	/**
	 * Sets filler.
	 *
	 * @param aFiller the a filler
	 */
	public void setFiller(String aFiller) {
		filler = aFiller;
	}

	/**
	 * Gets num aff.
	 *
	 * @return the num aff
	 */
	public String getNumAff() {
		return numAff;
	}

	/**
	 * Sets num aff.
	 *
	 * @param aNumAff the a num aff
	 */
	public void setNumAff(String aNumAff) {
		numAff = aNumAff;
	}

	/**
	 * Gets num ligne aff.
	 *
	 * @return the num ligne aff
	 */
	public String getNumLigneAff() {
		return numLigneAff;
	}

	/**
	 * Sets num ligne aff.
	 *
	 * @param aNumLigneAff the a num ligne aff
	 */
	public void setNumLigneAff(String aNumLigneAff) {
		numLigneAff = aNumLigneAff;
	}

	/**
	 * Gets instruction.
	 *
	 * @return the instruction
	 */
	public String getInstruction() {
		return instruction;
	}

	/**
	 * Sets instruction.
	 *
	 * @param aInstruction the a instruction
	 */
	public void setInstruction(String aInstruction) {
		instruction = aInstruction;
	}

	/**
	 * Gets num contrat fin.
	 *
	 * @return the num contrat fin
	 */
	public String getNumContratFin() {
		return numContratFin;
	}

	/**
	 * Sets num contrat fin.
	 *
	 * @param aNumContratFin the a num contrat fin
	 */
	public void setNumContratFin(String aNumContratFin) {
		numContratFin = aNumContratFin;
	}

	/**
	 * Gets date contrat fin.
	 *
	 * @return the date contrat fin
	 */
	public Date getDateContratFin() {
		return dateContratFin;
	}

	/**
	 * Sets date contrat fin.
	 *
	 * @param aDateContratFin the a date contrat fin
	 */
	public void setDateContratFin(Date aDateContratFin) {
		dateContratFin = aDateContratFin;
	}

	/**
	 * Gets mode paiement.
	 *
	 * @return the mode paiement
	 */
	public String getModePaiement() {
		return modePaiement;
	}

	/**
	 * Sets mode paiement.
	 *
	 * @param aModePaiement the a mode paiement
	 */
	public void setModePaiement(String aModePaiement) {
		modePaiement = aModePaiement;
	}

	/**
	 * Gets date creation bdc.
	 *
	 * @return the date creation bdc
	 */
	public Date getDateCreationBdc() {
		return dateCreationBdc;
	}

	/**
	 * Sets date creation bdc.
	 *
	 * @param aDateCreationBdc the a date creation bdc
	 */
	public void setDateCreationBdc(Date aDateCreationBdc) {
		dateCreationBdc = aDateCreationBdc;
	}

	/**
	 * Gets date ann sys rds.
	 *
	 * @return the date ann sys rds
	 */
	public Date getDateAnnSysRds() {
		return dateAnnSysRds;
	}

	/**
	 * Sets date ann sys rds.
	 *
	 * @param aDateAnnSysRds the a date ann sys rds
	 */
	public void setDateAnnSysRds(Date aDateAnnSysRds) {
		dateAnnSysRds = aDateAnnSysRds;
	}

	/**
	 * Gets date ann saisie bdc.
	 *
	 * @return the date ann saisie bdc
	 */
	public Date getDateAnnSaisieBdc() {
		return dateAnnSaisieBdc;
	}

	/**
	 * Sets date ann saisie bdc.
	 *
	 * @param aDateAnnSaisieBdc the a date ann saisie bdc
	 */
	public void setDateAnnSaisieBdc(Date aDateAnnSaisieBdc) {
		dateAnnSaisieBdc = aDateAnnSaisieBdc;
	}

	/**
	 * Gets date ann sys ccf.
	 *
	 * @return the date ann sys ccf
	 */
	public Date getDateAnnSysCcf() {
		return dateAnnSysCcf;
	}

	/**
	 * Sets date ann sys ccf.
	 *
	 * @param aDateAnnSysCcf the a date ann sys ccf
	 */
	public void setDateAnnSysCcf(Date aDateAnnSysCcf) {
		dateAnnSysCcf = aDateAnnSysCcf;
	}

	/**
	 * Gets date ann saisie ccf 1.
	 *
	 * @return the date ann saisie ccf 1
	 */
	public Date getDateAnnSaisieCcf1() {
		return dateAnnSaisieCcf1;
	}

	/**
	 * Sets date ann saisie ccf 1.
	 *
	 * @param aDateAnnSaisieCcf1 the a date ann saisie ccf 1
	 */
	public void setDateAnnSaisieCcf1(Date aDateAnnSaisieCcf1) {
		dateAnnSaisieCcf1 = aDateAnnSaisieCcf1;
	}

	/**
	 * Gets date ann saisie ccf.
	 *
	 * @return the date ann saisie ccf
	 */
	public Date getDateAnnSaisieCcf() {
		return dateAnnSaisieCcf;
	}

	/**
	 * Sets date ann saisie ccf.
	 *
	 * @param aDateAnnSaisieCcf the a date ann saisie ccf
	 */
	public void setDateAnnSaisieCcf(Date aDateAnnSaisieCcf) {
		dateAnnSaisieCcf = aDateAnnSaisieCcf;
	}

	/**
	 * Gets titre.
	 *
	 * @return the titre
	 */
	public String getTitre() {
		return titre;
	}

	/**
	 * Sets titre.
	 *
	 * @param aTitre the a titre
	 */
	public void setTitre(String aTitre) {
		titre = aTitre;
	}

	/**
	 * Gets date ann servi 3.
	 *
	 * @return the date ann servi 3
	 */
	public Date getDateAnnServi3() {
		return dateAnnServi3;
	}

	/**
	 * Sets date ann servi 3.
	 *
	 * @param aDateAnnServi3 the a date ann servi 3
	 */
	public void setDateAnnServi3(Date aDateAnnServi3) {
		dateAnnServi3 = aDateAnnServi3;
	}

	/**
	 * Gets promo 1.
	 *
	 * @return the promo 1
	 */
	public String getPromo1() {
		return promo1;
	}

	/**
	 * Sets promo 1.
	 *
	 * @param aPromo1 the a promo 1
	 */
	public void setPromo1(String aPromo1) {
		promo1 = aPromo1;
	}

	/**
	 * Gets promo 2.
	 *
	 * @return the promo 2
	 */
	public String getPromo2() {
		return promo2;
	}

	/**
	 * Sets promo 2.
	 *
	 * @param aPromo2 the a promo 2
	 */
	public void setPromo2(String aPromo2) {
		promo2 = aPromo2;
	}

	/**
	 * Gets flotte.
	 *
	 * @return the flotte
	 */
	public String getFlotte() {
		return flotte;
	}

	/**
	 * Sets flotte.
	 *
	 * @param aFlotte the a flotte
	 */
	public void setFlotte(String aFlotte) {
		flotte = aFlotte;
	}

	/**
	 * Gets remise.
	 *
	 * @return the remise
	 */
	public String getRemise() {
		return remise;
	}

	/**
	 * Sets remise.
	 *
	 * @param aRemise the a remise
	 */
	public void setRemise(String aRemise) {
		remise = aRemise;
	}

	/**
	 * Gets ancien vhl.
	 *
	 * @return the ancien vhl
	 */
	public String getAncienVhl() {
		return ancienVhl;
	}

	/**
	 * Sets ancien vhl.
	 *
	 * @param aAncienVhl the a ancien vhl
	 */
	public void setAncienVhl(String aAncienVhl) {
		ancienVhl = aAncienVhl;
	}

	/**
	 * Gets reprise ancien vhl.
	 *
	 * @return the reprise ancien vhl
	 */
	public String getRepriseAncienVhl() {
		return repriseAncienVhl;
	}

	/**
	 * Sets reprise ancien vhl.
	 *
	 * @param aRepriseAncienVhl the a reprise ancien vhl
	 */
	public void setRepriseAncienVhl(String aRepriseAncienVhl) {
		repriseAncienVhl = aRepriseAncienVhl;
	}

	/**
	 * Gets vin repris.
	 *
	 * @return the vin repris
	 */
	public String getVinRepris() {
		return vinRepris;
	}

	/**
	 * Sets vin repris.
	 *
	 * @param aVinRepris the a vin repris
	 */
	public void setVinRepris(String aVinRepris) {
		vinRepris = aVinRepris;
	}

	/**
	 * Gets marque repris.
	 *
	 * @return the marque repris
	 */
	public String getMarqueRepris() {
		return marqueRepris;
	}

	/**
	 * Sets marque repris.
	 *
	 * @param aMarqueRepris the a marque repris
	 */
	public void setMarqueRepris(String aMarqueRepris) {
		marqueRepris = aMarqueRepris;
	}

	/**
	 * Gets modele.
	 *
	 * @return the modele
	 */
	public String getModele() {
		return modele;
	}

	/**
	 * Sets modele.
	 *
	 * @param aModele the a modele
	 */
	public void setModele(String aModele) {
		modele = aModele;
	}

	/**
	 * Gets am.
	 *
	 * @return the am
	 */
	public String getAm() {
		return am;
	}

	/**
	 * Sets am.
	 *
	 * @param aAm the a am
	 */
	public void setAm(String aAm) {
		am = aAm;
	}

	/**
	 * Gets typutil ccf.
	 *
	 * @return the typutil ccf
	 */
	public String getTyputilCcf() {
		return typutilCcf;
	}

	/**
	 * Sets typutil ccf.
	 *
	 * @param aTyputilCcf the a typutil ccf
	 */
	public void setTyputilCcf(String aTyputilCcf) {
		typutilCcf = aTyputilCcf;
	}

	/**
	 * Gets num lot.
	 *
	 * @return the num lot
	 */
	public String getNumLot() {
		return numLot;
	}

	/**
	 * Sets num lot.
	 *
	 * @param aNumLot the a num lot
	 */
	public void setNumLot(String aNumLot) {
		numLot = aNumLot;
	}

	/**
	 * Gets ccf vs.
	 *
	 * @return the ccf vs
	 */
	public Boolean getCcfVs() {
		return ccfVs;
	}

	/**
	 * Sets ccf vs.
	 *
	 * @param aCcfVs the a ccf vs
	 */
	public void setCcfVs(Boolean aCcfVs) {
		ccfVs = aCcfVs;
	}

	/**
	 * Gets co vs ocvs.
	 *
	 * @return the co vs ocvs
	 */
	public String getCoVsOcvs() {
		return coVsOcvs;
	}

	/**
	 * Sets co vs ocvs.
	 *
	 * @param aCoVsOcvs the a co vs ocvs
	 */
	public void setCoVsOcvs(String aCoVsOcvs) {
		coVsOcvs = aCoVsOcvs;
	}

	/**
	 * Gets co vs park.
	 *
	 * @return the co vs park
	 */
	public String getCoVsPark() {
		return coVsPark;
	}

	/**
	 * Sets co vs park.
	 *
	 * @param aCoVsPark the a co vs park
	 */
	public void setCoVsPark(String aCoVsPark) {
		coVsPark = aCoVsPark;
	}

	/**
	 * Gets co vs manager code.
	 *
	 * @return the co vs manager code
	 */
	public String getCoVsManagerCode() {
		return coVsManagerCode;
	}

	/**
	 * Sets co vs manager code.
	 *
	 * @param aCoVsManagerCode the a co vs manager code
	 */
	public void setCoVsManagerCode(String aCoVsManagerCode) {
		coVsManagerCode = aCoVsManagerCode;
	}

	/**
	 * Gets co vs centre anim.
	 *
	 * @return the co vs centre anim
	 */
	public String getCoVsCentreAnim() {
		return coVsCentreAnim;
	}

	/**
	 * Sets co vs centre anim.
	 *
	 * @param aCoVsCentreAnim the a co vs centre anim
	 */
	public void setCoVsCentreAnim(String aCoVsCentreAnim) {
		coVsCentreAnim = aCoVsCentreAnim;
	}

	/**
	 * Gets co vs use mode.
	 *
	 * @return the co vs use mode
	 */
	public String getCoVsUseMode() {
		return coVsUseMode;
	}

	/**
	 * Sets co vs use mode.
	 *
	 * @param aCoVsUseMode the a co vs use mode
	 */
	public void setCoVsUseMode(String aCoVsUseMode) {
		coVsUseMode = aCoVsUseMode;
	}

	/**
	 * Gets indicateur vcg.
	 *
	 * @return the indicateur vcg
	 */
	public Boolean getIndicateurVcg() {
		return indicateurVcg;
	}

	/**
	 * Sets indicateur vcg.
	 *
	 * @param aIndicateurVcg the a indicateur vcg
	 */
	public void setIndicateurVcg(Boolean aIndicateurVcg) {
		indicateurVcg = aIndicateurVcg;
	}

	/**
	 * Gets co funded battery.
	 *
	 * @return the co funded battery
	 */
	public Boolean getCoFundedBattery() {
		return coFundedBattery;
	}

	/**
	 * Sets co funded battery.
	 *
	 * @param aCoFundedBattery the a co funded battery
	 */
	public void setCoFundedBattery(Boolean aCoFundedBattery) {
		coFundedBattery = aCoFundedBattery;
	}

	/**
	 * Gets co renter cust type.
	 *
	 * @return the co renter cust type
	 */
	public String getCoRenterCustType() {
		return coRenterCustType;
	}

	/**
	 * Sets co renter cust type.
	 *
	 * @param aCoRenterCustType the a co renter cust type
	 */
	public void setCoRenterCustType(String aCoRenterCustType) {
		coRenterCustType = aCoRenterCustType;
	}

	/**
	 * Gets co trn codigo out.
	 *
	 * @return the co trn codigo out
	 */
	public String getCoTrnCodigoOut() {
		return coTrnCodigoOut;
	}

	/**
	 * Sets co trn codigo out.
	 *
	 * @param aCoTrnCodigoOut the a co trn codigo out
	 */
	public void setCoTrnCodigoOut(String aCoTrnCodigoOut) {
		coTrnCodigoOut = aCoTrnCodigoOut;
	}

	/**
	 * Gets co cli c 1 st id.
	 *
	 * @return the co cli c 1 st id
	 */
	public String getCoCliC1StId() {
		return coCliC1StId;
	}

	/**
	 * Sets co cli c 1 st id.
	 *
	 * @param aCoCliC1StId the a co cli c 1 st id
	 */
	public void setCoCliC1StId(String aCoCliC1StId) {
		coCliC1StId = aCoCliC1StId;
	}

	/**
	 * Gets co oxc avantage.
	 *
	 * @return the co oxc avantage
	 */
	public BigDecimal getCoOxcAvantage() {
		return coOxcAvantage;
	}

	/**
	 * Sets co oxc avantage.
	 *
	 * @param aCoOxcAvantage the a co oxc avantage
	 */
	public void setCoOxcAvantage(BigDecimal aCoOxcAvantage) {
		coOxcAvantage = aCoOxcAvantage;
	}

	/**
	 * Gets co pai prixcataloht.
	 *
	 * @return the co pai prixcataloht
	 */
	public BigDecimal getCoPaiPrixcataloht() {
		return coPaiPrixcataloht;
	}

	/**
	 * Sets co pai prixcataloht.
	 *
	 * @param aCoPaiPrixcataloht the a co pai prixcataloht
	 */
	public void setCoPaiPrixcataloht(BigDecimal aCoPaiPrixcataloht) {
		coPaiPrixcataloht = aCoPaiPrixcataloht;
	}

	/**
	 * Gets co pai prixcatalottc.
	 *
	 * @return the co pai prixcatalottc
	 */
	public BigDecimal getCoPaiPrixcatalottc() {
		return coPaiPrixcatalottc;
	}

	/**
	 * Sets co pai prixcatalottc.
	 *
	 * @param aCoPaiPrixcatalottc the a co pai prixcatalottc
	 */
	public void setCoPaiPrixcatalottc(BigDecimal aCoPaiPrixcatalottc) {
		coPaiPrixcatalottc = aCoPaiPrixcatalottc;
	}

	/**
	 * Gets co pai prixnetht.
	 *
	 * @return the co pai prixnetht
	 */
	public BigDecimal getCoPaiPrixnetht() {
		return coPaiPrixnetht;
	}

	/**
	 * Sets co pai prixnetht.
	 *
	 * @param aCoPaiPrixnetht the a co pai prixnetht
	 */
	public void setCoPaiPrixnetht(BigDecimal aCoPaiPrixnetht) {
		coPaiPrixnetht = aCoPaiPrixnetht;
	}

	/**
	 * Gets co pai prixnetttc.
	 *
	 * @return the co pai prixnetttc
	 */
	public BigDecimal getCoPaiPrixnetttc() {
		return coPaiPrixnetttc;
	}

	/**
	 * Sets co pai prixnetttc.
	 *
	 * @param aCoPaiPrixnetttc the a co pai prixnetttc
	 */
	public void setCoPaiPrixnetttc(BigDecimal aCoPaiPrixnetttc) {
		coPaiPrixnetttc = aCoPaiPrixnetttc;
	}

	/**
	 * Gets co cdc rem por glob.
	 *
	 * @return the co cdc rem por glob
	 */
	public BigDecimal getCoCdcRemPorGlob() {
		return coCdcRemPorGlob;
	}

	/**
	 * Sets co cdc rem por glob.
	 *
	 * @param aCoCdcRemPorGlob the a co cdc rem por glob
	 */
	public void setCoCdcRemPorGlob(BigDecimal aCoCdcRemPorGlob) {
		coCdcRemPorGlob = aCoCdcRemPorGlob;
	}

	/**
	 * Gets co cdc rem por b 2 b.
	 *
	 * @return the co cdc rem por b 2 b
	 */
	public BigDecimal getCoCdcRemPorB2B() {
		return coCdcRemPorB2B;
	}

	/**
	 * Sets co cdc rem por b 2 b.
	 *
	 * @param aCoCdcRemPorB2B the a co cdc rem por b 2 b
	 */
	public void setCoCdcRemPorB2B(BigDecimal aCoCdcRemPorB2B) {
		coCdcRemPorB2B = aCoCdcRemPorB2B;
	}

	/**
	 * Gets co cdc mont ht b 2 b.
	 *
	 * @return the co cdc mont ht b 2 b
	 */
	public BigDecimal getCoCdcMontHtB2B() {
		return coCdcMontHtB2B;
	}

	/**
	 * Sets co cdc mont ht b 2 b.
	 *
	 * @param aCoCdcMontHtB2B the a co cdc mont ht b 2 b
	 */
	public void setCoCdcMontHtB2B(BigDecimal aCoCdcMontHtB2B) {
		coCdcMontHtB2B = aCoCdcMontHtB2B;
	}

	/**
	 * Gets co cdc mont ttc b 2 b.
	 *
	 * @return the co cdc mont ttc b 2 b
	 */
	public BigDecimal getCoCdcMontTtcB2B() {
		return coCdcMontTtcB2B;
	}

	/**
	 * Sets co cdc mont ttc b 2 b.
	 *
	 * @param aCoCdcMontTtcB2B the a co cdc mont ttc b 2 b
	 */
	public void setCoCdcMontTtcB2B(BigDecimal aCoCdcMontTtcB2B) {
		coCdcMontTtcB2B = aCoCdcMontTtcB2B;
	}

	/**
	 * Gets co cdc mont ht glob.
	 *
	 * @return the co cdc mont ht glob
	 */
	public BigDecimal getCoCdcMontHtGlob() {
		return coCdcMontHtGlob;
	}

	/**
	 * Sets co cdc mont ht glob.
	 *
	 * @param aCoCdcMontHtGlob the a co cdc mont ht glob
	 */
	public void setCoCdcMontHtGlob(BigDecimal aCoCdcMontHtGlob) {
		coCdcMontHtGlob = aCoCdcMontHtGlob;
	}

	/**
	 * Gets co cdc mont ttc glob.
	 *
	 * @return the co cdc mont ttc glob
	 */
	public BigDecimal getCoCdcMontTtcGlob() {
		return coCdcMontTtcGlob;
	}

	/**
	 * Sets co cdc mont ttc glob.
	 *
	 * @param aCoCdcMontTtcGlob the a co cdc mont ttc glob
	 */
	public void setCoCdcMontTtcGlob(BigDecimal aCoCdcMontTtcGlob) {
		coCdcMontTtcGlob = aCoCdcMontTtcGlob;
	}

	/**
	 * Gets co cdc proto id prt.
	 *
	 * @return the co cdc proto id prt
	 */
	public String getCoCdcProtoIdPrt() {
		return coCdcProtoIdPrt;
	}

	/**
	 * Sets co cdc proto id prt.
	 *
	 * @param aCoCdcProtoIdPrt the a co cdc proto id prt
	 */
	public void setCoCdcProtoIdPrt(String aCoCdcProtoIdPrt) {
		coCdcProtoIdPrt = aCoCdcProtoIdPrt;
	}

	/**
	 * Gets co oxc typeacquis.
	 *
	 * @return the co oxc typeacquis
	 */
	public Integer getCoOxcTypeacquis() {
		return coOxcTypeacquis;
	}

	/**
	 * Sets co oxc typeacquis.
	 *
	 * @param aCoOxcTypeacquis the a co oxc typeacquis
	 */
	public void setCoOxcTypeacquis(Integer aCoOxcTypeacquis) {
		coOxcTypeacquis = aCoOxcTypeacquis;
	}

	/**
	 * Gets co sfi codsocfinan.
	 *
	 * @return the co sfi codsocfinan
	 */
	public String getCoSfiCodsocfinan() {
		return coSfiCodsocfinan;
	}

	/**
	 * Sets co sfi codsocfinan.
	 *
	 * @param aCoSfiCodsocfinan the a co sfi codsocfinan
	 */
	public void setCoSfiCodsocfinan(String aCoSfiCodsocfinan) {
		coSfiCodsocfinan = aCoSfiCodsocfinan;
	}

	/**
	 * Gets co cli numero ra.
	 *
	 * @return the co cli numero ra
	 */
	public String getCoCliNumeroRa() {
		return coCliNumeroRa;
	}

	/**
	 * Sets co cli numero ra.
	 *
	 * @param aCoCliNumeroRa the a co cli numero ra
	 */
	public void setCoCliNumeroRa(String aCoCliNumeroRa) {
		coCliNumeroRa = aCoCliNumeroRa;
	}

	/**
	 * Gets co cdc commde leaser.
	 *
	 * @return the co cdc commde leaser
	 */
	public String getCoCdcCommdeLeaser() {
		return coCdcCommdeLeaser;
	}

	/**
	 * Sets co cdc commde leaser.
	 *
	 * @param aCoCdcCommdeLeaser the a co cdc commde leaser
	 */
	public void setCoCdcCommdeLeaser(String aCoCdcCommdeLeaser) {
		coCdcCommdeLeaser = aCoCdcCommdeLeaser;
	}

	/**
	 * Gets co cdc contremarque.
	 *
	 * @return the co cdc contremarque
	 */
	public String getCoCdcContremarque() {
		return coCdcContremarque;
	}

	/**
	 * Sets co cdc contremarque.
	 *
	 * @param aCoCdcContremarque the a co cdc contremarque
	 */
	public void setCoCdcContremarque(String aCoCdcContremarque) {
		coCdcContremarque = aCoCdcContremarque;
	}

	/**
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the a deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets last external system log.
	 *
	 * @return the last external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * Sets last external system log.
	 *
	 * @param aLastExternalSystemLog the last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
