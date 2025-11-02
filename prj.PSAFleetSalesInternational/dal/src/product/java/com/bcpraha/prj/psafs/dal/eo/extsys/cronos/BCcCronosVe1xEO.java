package com.bcpraha.prj.psafs.dal.eo.extsys.cronos;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCronosVe1xEO}
 * </p>
 * <p>
 * Description: CRONOS VE1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.02.2021 9:21
 */
@Entity
@Table(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosVe1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CRONOS_VE1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CRONOS_VE1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CRONOS_VE1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosVe1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAF_LENGTH)
	private String caf;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNULATION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNULATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNULATION_NULLABLE)
	private Date dateAnnulation;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAR_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAR_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CAR_LENGTH)
	private String car;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VIN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VIN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VIN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VIN_LENGTH)
	private String vin;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_LENGTH)
	private String posLog;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_SIMPL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_SIMPL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_SIMPL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_SIMPL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.POS_LOG_SIMPL_LENGTH)
	private String posLogSimpl;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_LENGTH)
	private String titre;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_EC_MODIF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_EC_MODIF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_EC_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_EC_MODIF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TITRE_EC_MODIF_LENGTH)
	private String titreEcModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.REF_LOC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.REF_LOC_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.REF_LOC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.REF_LOC_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.REF_LOC_LENGTH)
	private String refLoc;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NRE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NRE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NRE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NRE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NRE_LENGTH)
	private String nre;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ATTRIBUTS_GESTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ATTRIBUTS_GESTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ATTRIBUTS_GESTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ATTRIBUTS_GESTION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ATTRIBUTS_GESTION_LENGTH)
	private String attributsGestion;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_MOTEUR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_MOTEUR_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_MOTEUR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_MOTEUR_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_MOTEUR_LENGTH)
	private String numMoteur;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.HOMOLOGUE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.HOMOLOGUE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.HOMOLOGUE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.HOMOLOGUE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.HOMOLOGUE_LENGTH)
	private String homologue;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CONTREMARQUE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CONTREMARQUE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CONTREMARQUE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CONTREMARQUE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CONTREMARQUE_LENGTH)
	private String contremarque;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SERVICE_RESP_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SERVICE_RESP_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SERVICE_RESP_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SERVICE_RESP_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SERVICE_RESP_LENGTH)
	private String serviceResp;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PERIODE_IMPUTATION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PERIODE_IMPUTATION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PERIODE_IMPUTATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PERIODE_IMPUTATION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PERIODE_IMPUTATION_LENGTH)
	private String periodeImputation;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.UP_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.UP_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.UP_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.UP_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.UP_LENGTH)
	private String up;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CRISE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CRISE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CRISE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CRISE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CRISE_LENGTH)
	private String crise;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_EXTR_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_EXTR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_EXTR_NULLABLE)
	private Date datePrevExtr;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EXTR_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EXTR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EXTR_NULLABLE)
	private Date dateExtr;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_REP_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_REP_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_REP_NULLABLE)
	private Date datePrevRep;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_REP_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_REP_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_REP_NULLABLE)
	private Date dateRep;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EFER_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EFER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_EFER_NULLABLE)
	private Date dateEfer;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SMON_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SMON_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SMON_NULLABLE)
	private Date dateSmon;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PROD_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PROD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PROD_NULLABLE)
	private Date dateProd;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ANO_CARTER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ANO_CARTER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ANO_CARTER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ANO_CARTER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.ANO_CARTER_LENGTH)
	private String anoCarter;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ECOM_PREV_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ECOM_PREV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ECOM_PREV_NULLABLE)
	private Date dateEcomPrev;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ECOM_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ECOM_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ECOM_NULLABLE)
	private Date dateEcom;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_MAD_PAYS_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_MAD_PAYS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_MAD_PAYS_NULLABLE)
	private Date datePrevMadPays;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MAD_PAYS_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MAD_PAYS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MAD_PAYS_NULLABLE)
	private Date dateMadPays;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.EXP_DIRECTE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.EXP_DIRECTE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.EXP_DIRECTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.EXP_DIRECTE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.EXP_DIRECTE_LENGTH)
	private String expDirecte;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARRIVEE_PARC_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARRIVEE_PARC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARRIVEE_PARC_NULLABLE)
	private Date dateArriveeParc;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_LENGTH)
	private String parc;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_LENGTH)
	private String avarie;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SORTIE_PARC_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SORTIE_PARC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SORTIE_PARC_NULLABLE)
	private Date dateSortieParc;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TRANSPORT_HORS_ZONE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TRANSPORT_HORS_ZONE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TRANSPORT_HORS_ZONE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TRANSPORT_HORS_ZONE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TRANSPORT_HORS_ZONE_LENGTH)
	private String transportHorsZone;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_PREV_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_PREV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_PREV_NULLABLE)
	private Date dateAadPrev;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_T_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_T_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_T_NULLABLE)
	private Date dateAadT;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_PSV_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_PSV_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_PSV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_PSV_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_PSV_LENGTH)
	private String lieuAadTPsv;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_OCCU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_OCCU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_OCCU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_OCCU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_T_OCCU_LENGTH)
	private String lieuAadTOccu;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_T_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_T_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_T_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_T_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_T_LENGTH)
	private String avarieAadT;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_T_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_T_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_T_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_T_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_T_LENGTH)
	private String reserveAadT;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_C_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_C_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_AAD_C_NULLABLE)
	private Date dateAadC;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_PSV_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_PSV_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_PSV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_PSV_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_PSV_LENGTH)
	private String lieuAadCPsv;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_OCCU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_OCCU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_OCCU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_OCCU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LIEU_AAD_C_OCCU_LENGTH)
	private String lieuAadCOccu;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_C_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_C_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_C_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_C_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AVARIE_AAD_C_LENGTH)
	private String avarieAadC;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_C_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_C_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_C_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_C_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.RESERVE_AAD_C_LENGTH)
	private String reserveAadC;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_AGIOS_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_AGIOS_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_AGIOS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_AGIOS_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_AGIOS_LENGTH)
	private String codeAgios;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.SD_LENGTH)
	private String sd;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ENTREE_SD_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ENTREE_SD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ENTREE_SD_NULLABLE)
	private Date dateEntreeSd;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_RESERVE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_RESERVE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_RESERVE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_RESERVE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.CODE_RESERVE_LENGTH)
	private String codeReserve;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MODIF_RESERVE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MODIF_RESERVE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MODIF_RESERVE_NULLABLE)
	private Date dateModifReserve;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DESC_MISE_EN_SD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DESC_MISE_EN_SD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DESC_MISE_EN_SD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DESC_MISE_EN_SD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DESC_MISE_EN_SD_LENGTH)
	private String descMiseEnSd;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.BLC_QUAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.BLC_QUAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.BLC_QUAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.BLC_QUAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.BLC_QUAL_LENGTH)
	private String blcQual;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_DOSSIER_QUAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_DOSSIER_QUAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_DOSSIER_QUAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_DOSSIER_QUAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_DOSSIER_QUAL_LENGTH)
	private String numDossierQual;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_DEBLC_QUAL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_DEBLC_QUAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_DEBLC_QUAL_NULLABLE)
	private Date datePrevDeblcQual;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_DEBLC_QUAL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_DEBLC_QUAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_DEBLC_QUAL_NULLABLE)
	private Date dateDeblcQual;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_OE2_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_OE2_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_OE2_NULLABLE)
	private Date dateOe2;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE1_FIGE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE1_FIGE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE1_FIGE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE1_FIGE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE1_FIGE_LENGTH)
	private String oe1Fige;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE2_FIGE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE2_FIGE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE2_FIGE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE2_FIGE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE2_FIGE_LENGTH)
	private String oe2Fige;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MAD_PDV_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MAD_PDV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MAD_PDV_NULLABLE)
	private Date dateMadPdv;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE2_NON_VN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE2_NON_VN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE2_NON_VN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE2_NON_VN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE2_NON_VN_LENGTH)
	private String indAdOe2NonVn;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_PK_STOCK_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_PK_STOCK_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_PREV_PK_STOCK_NULLABLE)
	private Date datePrevPkStock;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_STOCK_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_STOCK_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_STOCK_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_STOCK_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.PARC_STOCK_LENGTH)
	private String parcStock;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARR_PK_STOCK_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARR_PK_STOCK_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARR_PK_STOCK_NULLABLE)
	private Date dateArrPkStock;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_CALL_OFF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_CALL_OFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_CALL_OFF_NULLABLE)
	private Date dateCallOff;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_CALL_OFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_CALL_OFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_CALL_OFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_CALL_OFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_CALL_OFF_LENGTH)
	private String userCallOff;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE3_FIGE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE3_FIGE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE3_FIGE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE3_FIGE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.OE3_FIGE_LENGTH)
	private String oe3Fige;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MODIF_CALL_OFF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MODIF_CALL_OFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_MODIF_CALL_OFF_NULLABLE)
	private Date dateModifCallOff;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_MODIF_CALL_OFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_MODIF_CALL_OFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_MODIF_CALL_OFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_MODIF_CALL_OFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.USER_MODIF_CALL_OFF_LENGTH)
	private String userModifCallOff;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARRIVEE_SOUH_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARRIVEE_SOUH_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ARRIVEE_SOUH_NULLABLE)
	private Date dateArriveeSouh;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SORTIE_PK_STOCK_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SORTIE_PK_STOCK_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_SORTIE_PK_STOCK_NULLABLE)
	private Date dateSortiePkStock;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_PSV_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_PSV_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_PSV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_PSV_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_PSV_LENGTH)
	private String adLivSouhPsv;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_OCCU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_OCCU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_OCCU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_OCCU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.AD_LIV_SOUH_OCCU_LENGTH)
	private String adLivSouhOccu;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE3_NON_VN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE3_NON_VN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE3_NON_VN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE3_NON_VN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IND_AD_OE3_NON_VN_LENGTH)
	private String indAdOe3NonVn;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_VENTE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_VENTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_VENTE_NULLABLE)
	private Date dateVente;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNUL_VENTE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNUL_VENTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNUL_VENTE_NULLABLE)
	private Date dateAnnulVente;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DDG_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DDG_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DDG_NULLABLE)
	private Date ddg;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_IMMAT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_IMMAT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_IMMAT_NULLABLE)
	private Date dateImmat;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_LENGTH)
	private String numImmat;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_DECLA_REVENTE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_DECLA_REVENTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_DECLA_REVENTE_NULLABLE)
	private Date dateDeclaRevente;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_REVENTE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_REVENTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_REVENTE_NULLABLE)
	private Date dateRevente;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_VO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_VO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_VO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_VO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.NUM_IMMAT_VO_LENGTH)
	private String numImmatVo;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_IMMAT_VO_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_IMMAT_VO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_IMMAT_VO_NULLABLE)
	private Date dateImmatVo;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNUL_REVENTE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNUL_REVENTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.DATE_ANNUL_REVENTE_NULLABLE)
	private Date dateAnnulRevente;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_CAF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_CAF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_CAF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_CAF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_CAF_LENGTH)
	private String statutCaf;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_VIN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_VIN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_VIN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_VIN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.STATUT_VIN_LENGTH)
	private String statutVin;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.INDDEMO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.INDDEMO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.INDDEMO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.INDDEMO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.INDDEMO_LENGTH)
	private String inddemo;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOPVEAD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOPVEAD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOPVEAD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOPVEAD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.TOPVEAD_LENGTH)
	private String topvead;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VE_SALE_REG_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VE_SALE_REG_DATE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VE_SALE_REG_DATE_NULLABLE)
	private Date veSaleRegDate;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VE_SALE_REG_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VE_SALE_REG_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VE_SALE_REG_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VE_SALE_REG_NUMBER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.VE_SALE_REG_NUMBER_LENGTH)
	private String veSaleRegNumber;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.WTY_START_DT_AUTO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.WTY_START_DT_AUTO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.WTY_START_DT_AUTO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.WTY_START_DT_AUTO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.WTY_START_DT_AUTO_LENGTH)
	private String wtyStartDtAuto;

	@Nullable(BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_VE1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosVe1xId();
	}

	/**
	 * Gets cronos ve1x id.
	 *
	 * @return the cronos ve1x id
	 */
	public BCcDataId getCronosVe1xId() {
		return cronosVe1xId;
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
	 * @param aMarketMandant the market mandant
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
	 * @param aTopAppli the top appli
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
	 * @param aDateExtraction the date extraction
	 */
	public void setDateExtraction(Date aDateExtraction) {
		dateExtraction = aDateExtraction;
	}

	/**
	 * Gets caf.
	 *
	 * @return the caf
	 */
	public String getCaf() {
		return caf;
	}

	/**
	 * Sets caf.
	 *
	 * @param aCaf the caf
	 */
	public void setCaf(String aCaf) {
		caf = aCaf;
	}

	/**
	 * Gets date annulation.
	 *
	 * @return the date annulation
	 */
	public Date getDateAnnulation() {
		return dateAnnulation;
	}

	/**
	 * Sets date annulation.
	 *
	 * @param aDateAnnulation the date annulation
	 */
	public void setDateAnnulation(Date aDateAnnulation) {
		dateAnnulation = aDateAnnulation;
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
	 * @param aCar the car
	 */
	public void setCar(String aCar) {
		car = aCar;
	}

	/**
	 * Gets vin.
	 *
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * Sets vin.
	 *
	 * @param aVin the vin
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * Gets pos log.
	 *
	 * @return the pos log
	 */
	public String getPosLog() {
		return posLog;
	}

	/**
	 * Sets pos log.
	 *
	 * @param aPosLog the pos log
	 */
	public void setPosLog(String aPosLog) {
		posLog = aPosLog;
	}

	/**
	 * Gets pos log simpl.
	 *
	 * @return the pos log simpl
	 */
	public String getPosLogSimpl() {
		return posLogSimpl;
	}

	/**
	 * Sets pos log simpl.
	 *
	 * @param aPosLogSimpl the pos log simpl
	 */
	public void setPosLogSimpl(String aPosLogSimpl) {
		posLogSimpl = aPosLogSimpl;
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
	 * @param aTitre the titre
	 */
	public void setTitre(String aTitre) {
		titre = aTitre;
	}

	/**
	 * Gets titre ec modif.
	 *
	 * @return the titre ec modif
	 */
	public String getTitreEcModif() {
		return titreEcModif;
	}

	/**
	 * Sets titre ec modif.
	 *
	 * @param aTitreEcModif the titre ec modif
	 */
	public void setTitreEcModif(String aTitreEcModif) {
		titreEcModif = aTitreEcModif;
	}

	/**
	 * Gets ref loc.
	 *
	 * @return the ref loc
	 */
	public String getRefLoc() {
		return refLoc;
	}

	/**
	 * Sets ref loc.
	 *
	 * @param aRefLoc the ref loc
	 */
	public void setRefLoc(String aRefLoc) {
		refLoc = aRefLoc;
	}

	/**
	 * Gets nre.
	 *
	 * @return the nre
	 */
	public String getNre() {
		return nre;
	}

	/**
	 * Sets nre.
	 *
	 * @param aNre the nre
	 */
	public void setNre(String aNre) {
		nre = aNre;
	}

	/**
	 * Gets attributs gestion.
	 *
	 * @return the attributs gestion
	 */
	public String getAttributsGestion() {
		return attributsGestion;
	}

	/**
	 * Sets attributs gestion.
	 *
	 * @param aAttributsGestion the attributs gestion
	 */
	public void setAttributsGestion(String aAttributsGestion) {
		attributsGestion = aAttributsGestion;
	}

	/**
	 * Gets num moteur.
	 *
	 * @return the num moteur
	 */
	public String getNumMoteur() {
		return numMoteur;
	}

	/**
	 * Sets num moteur.
	 *
	 * @param aNumMoteur the num moteur
	 */
	public void setNumMoteur(String aNumMoteur) {
		numMoteur = aNumMoteur;
	}

	/**
	 * Gets homologue.
	 *
	 * @return the homologue
	 */
	public String getHomologue() {
		return homologue;
	}

	/**
	 * Sets homologue.
	 *
	 * @param aHomologue the homologue
	 */
	public void setHomologue(String aHomologue) {
		homologue = aHomologue;
	}

	/**
	 * Gets contremarque.
	 *
	 * @return the contremarque
	 */
	public String getContremarque() {
		return contremarque;
	}

	/**
	 * Sets contremarque.
	 *
	 * @param aContremarque the contremarque
	 */
	public void setContremarque(String aContremarque) {
		contremarque = aContremarque;
	}

	/**
	 * Gets service resp.
	 *
	 * @return the service resp
	 */
	public String getServiceResp() {
		return serviceResp;
	}

	/**
	 * Sets service resp.
	 *
	 * @param aServiceResp the service resp
	 */
	public void setServiceResp(String aServiceResp) {
		serviceResp = aServiceResp;
	}

	/**
	 * Gets periode imputation.
	 *
	 * @return the periode imputation
	 */
	public String getPeriodeImputation() {
		return periodeImputation;
	}

	/**
	 * Sets periode imputation.
	 *
	 * @param aPeriodeImputation the periode imputation
	 */
	public void setPeriodeImputation(String aPeriodeImputation) {
		periodeImputation = aPeriodeImputation;
	}

	/**
	 * Gets up.
	 *
	 * @return the up
	 */
	public String getUp() {
		return up;
	}

	/**
	 * Sets up.
	 *
	 * @param aUp the up
	 */
	public void setUp(String aUp) {
		up = aUp;
	}

	/**
	 * Gets crise.
	 *
	 * @return the crise
	 */
	public String getCrise() {
		return crise;
	}

	/**
	 * Sets crise.
	 *
	 * @param aCrise the crise
	 */
	public void setCrise(String aCrise) {
		crise = aCrise;
	}

	/**
	 * Gets date prev extr.
	 *
	 * @return the date prev extr
	 */
	public Date getDatePrevExtr() {
		return datePrevExtr;
	}

	/**
	 * Sets date prev extr.
	 *
	 * @param aDatePrevExtr the date prev extr
	 */
	public void setDatePrevExtr(Date aDatePrevExtr) {
		datePrevExtr = aDatePrevExtr;
	}

	/**
	 * Gets date extr.
	 *
	 * @return the date extr
	 */
	public Date getDateExtr() {
		return dateExtr;
	}

	/**
	 * Sets date extr.
	 *
	 * @param aDateExtr the date extr
	 */
	public void setDateExtr(Date aDateExtr) {
		dateExtr = aDateExtr;
	}

	/**
	 * Gets date prev rep.
	 *
	 * @return the date prev rep
	 */
	public Date getDatePrevRep() {
		return datePrevRep;
	}

	/**
	 * Sets date prev rep.
	 *
	 * @param aDatePrevRep the date prev rep
	 */
	public void setDatePrevRep(Date aDatePrevRep) {
		datePrevRep = aDatePrevRep;
	}

	/**
	 * Gets date rep.
	 *
	 * @return the date rep
	 */
	public Date getDateRep() {
		return dateRep;
	}

	/**
	 * Sets date rep.
	 *
	 * @param aDateRep the date rep
	 */
	public void setDateRep(Date aDateRep) {
		dateRep = aDateRep;
	}

	/**
	 * Gets date efer.
	 *
	 * @return the date efer
	 */
	public Date getDateEfer() {
		return dateEfer;
	}

	/**
	 * Sets date efer.
	 *
	 * @param aDateEfer the date efer
	 */
	public void setDateEfer(Date aDateEfer) {
		dateEfer = aDateEfer;
	}

	/**
	 * Gets date smon.
	 *
	 * @return the date smon
	 */
	public Date getDateSmon() {
		return dateSmon;
	}

	/**
	 * Sets date smon.
	 *
	 * @param aDateSmon the date smon
	 */
	public void setDateSmon(Date aDateSmon) {
		dateSmon = aDateSmon;
	}

	/**
	 * Gets date prod.
	 *
	 * @return the date prod
	 */
	public Date getDateProd() {
		return dateProd;
	}

	/**
	 * Sets date prod.
	 *
	 * @param aDateProd the date prod
	 */
	public void setDateProd(Date aDateProd) {
		dateProd = aDateProd;
	}

	/**
	 * Gets ano carter.
	 *
	 * @return the ano carter
	 */
	public String getAnoCarter() {
		return anoCarter;
	}

	/**
	 * Sets ano carter.
	 *
	 * @param aAnoCarter the ano carter
	 */
	public void setAnoCarter(String aAnoCarter) {
		anoCarter = aAnoCarter;
	}

	/**
	 * Gets date ecom prev.
	 *
	 * @return the date ecom prev
	 */
	public Date getDateEcomPrev() {
		return dateEcomPrev;
	}

	/**
	 * Sets date ecom prev.
	 *
	 * @param aDateEcomPrev the date ecom prev
	 */
	public void setDateEcomPrev(Date aDateEcomPrev) {
		dateEcomPrev = aDateEcomPrev;
	}

	/**
	 * Gets date ecom.
	 *
	 * @return the date ecom
	 */
	public Date getDateEcom() {
		return dateEcom;
	}

	/**
	 * Sets date ecom.
	 *
	 * @param aDateEcom the date ecom
	 */
	public void setDateEcom(Date aDateEcom) {
		dateEcom = aDateEcom;
	}

	/**
	 * Gets date prev mad pays.
	 *
	 * @return the date prev mad pays
	 */
	public Date getDatePrevMadPays() {
		return datePrevMadPays;
	}

	/**
	 * Sets date prev mad pays.
	 *
	 * @param aDatePrevMadPays the date prev mad pays
	 */
	public void setDatePrevMadPays(Date aDatePrevMadPays) {
		datePrevMadPays = aDatePrevMadPays;
	}

	/**
	 * Gets date mad pays.
	 *
	 * @return the date mad pays
	 */
	public Date getDateMadPays() {
		return dateMadPays;
	}

	/**
	 * Sets date mad pays.
	 *
	 * @param aDateMadPays the date mad pays
	 */
	public void setDateMadPays(Date aDateMadPays) {
		dateMadPays = aDateMadPays;
	}

	/**
	 * Gets exp directe.
	 *
	 * @return the exp directe
	 */
	public String getExpDirecte() {
		return expDirecte;
	}

	/**
	 * Sets exp directe.
	 *
	 * @param aExpDirecte the exp directe
	 */
	public void setExpDirecte(String aExpDirecte) {
		expDirecte = aExpDirecte;
	}

	/**
	 * Gets date arrivee parc.
	 *
	 * @return the date arrivee parc
	 */
	public Date getDateArriveeParc() {
		return dateArriveeParc;
	}

	/**
	 * Sets date arrivee parc.
	 *
	 * @param aDateArriveeParc the date arrivee parc
	 */
	public void setDateArriveeParc(Date aDateArriveeParc) {
		dateArriveeParc = aDateArriveeParc;
	}

	/**
	 * Gets parc.
	 *
	 * @return the parc
	 */
	public String getParc() {
		return parc;
	}

	/**
	 * Sets parc.
	 *
	 * @param aParc the parc
	 */
	public void setParc(String aParc) {
		parc = aParc;
	}

	/**
	 * Gets avarie.
	 *
	 * @return the avarie
	 */
	public String getAvarie() {
		return avarie;
	}

	/**
	 * Sets avarie.
	 *
	 * @param aAvarie the avarie
	 */
	public void setAvarie(String aAvarie) {
		avarie = aAvarie;
	}

	/**
	 * Gets date sortie parc.
	 *
	 * @return the date sortie parc
	 */
	public Date getDateSortieParc() {
		return dateSortieParc;
	}

	/**
	 * Sets date sortie parc.
	 *
	 * @param aDateSortieParc the date sortie parc
	 */
	public void setDateSortieParc(Date aDateSortieParc) {
		dateSortieParc = aDateSortieParc;
	}

	/**
	 * Gets transport hors zone.
	 *
	 * @return the transport hors zone
	 */
	public String getTransportHorsZone() {
		return transportHorsZone;
	}

	/**
	 * Sets transport hors zone.
	 *
	 * @param aTransportHorsZone the transport hors zone
	 */
	public void setTransportHorsZone(String aTransportHorsZone) {
		transportHorsZone = aTransportHorsZone;
	}

	/**
	 * Gets date aad prev.
	 *
	 * @return the date aad prev
	 */
	public Date getDateAadPrev() {
		return dateAadPrev;
	}

	/**
	 * Sets date aad prev.
	 *
	 * @param aDateAadPrev the date aad prev
	 */
	public void setDateAadPrev(Date aDateAadPrev) {
		dateAadPrev = aDateAadPrev;
	}

	/**
	 * Gets date aad t.
	 *
	 * @return the date aad t
	 */
	public Date getDateAadT() {
		return dateAadT;
	}

	/**
	 * Sets date aad t.
	 *
	 * @param aDateAadT the date aad t
	 */
	public void setDateAadT(Date aDateAadT) {
		dateAadT = aDateAadT;
	}

	/**
	 * Gets lieu aad t psv.
	 *
	 * @return the lieu aad t psv
	 */
	public String getLieuAadTPsv() {
		return lieuAadTPsv;
	}

	/**
	 * Sets lieu aad t psv.
	 *
	 * @param aLieuAadTPsv the lieu aad t psv
	 */
	public void setLieuAadTPsv(String aLieuAadTPsv) {
		lieuAadTPsv = aLieuAadTPsv;
	}

	/**
	 * Gets lieu aad t occu.
	 *
	 * @return the lieu aad t occu
	 */
	public String getLieuAadTOccu() {
		return lieuAadTOccu;
	}

	/**
	 * Sets lieu aad t occu.
	 *
	 * @param aLieuAadTOccu the lieu aad t occu
	 */
	public void setLieuAadTOccu(String aLieuAadTOccu) {
		lieuAadTOccu = aLieuAadTOccu;
	}

	/**
	 * Gets avarie aad t.
	 *
	 * @return the avarie aad t
	 */
	public String getAvarieAadT() {
		return avarieAadT;
	}

	/**
	 * Sets avarie aad t.
	 *
	 * @param aAvarieAadT the avarie aad t
	 */
	public void setAvarieAadT(String aAvarieAadT) {
		avarieAadT = aAvarieAadT;
	}

	/**
	 * Gets reserve aad t.
	 *
	 * @return the reserve aad t
	 */
	public String getReserveAadT() {
		return reserveAadT;
	}

	/**
	 * Sets reserve aad t.
	 *
	 * @param aReserveAadT the reserve aad t
	 */
	public void setReserveAadT(String aReserveAadT) {
		reserveAadT = aReserveAadT;
	}

	/**
	 * Gets date aad c.
	 *
	 * @return the date aad c
	 */
	public Date getDateAadC() {
		return dateAadC;
	}

	/**
	 * Sets date aad c.
	 *
	 * @param aDateAadC the date aad c
	 */
	public void setDateAadC(Date aDateAadC) {
		dateAadC = aDateAadC;
	}

	/**
	 * Gets lieu aad c psv.
	 *
	 * @return the lieu aad c psv
	 */
	public String getLieuAadCPsv() {
		return lieuAadCPsv;
	}

	/**
	 * Sets lieu aad c psv.
	 *
	 * @param aLieuAadCPsv the lieu aad c psv
	 */
	public void setLieuAadCPsv(String aLieuAadCPsv) {
		lieuAadCPsv = aLieuAadCPsv;
	}

	/**
	 * Gets lieu aad c occu.
	 *
	 * @return the lieu aad c occu
	 */
	public String getLieuAadCOccu() {
		return lieuAadCOccu;
	}

	/**
	 * Sets lieu aad c occu.
	 *
	 * @param aLieuAadCOccu the lieu aad c occu
	 */
	public void setLieuAadCOccu(String aLieuAadCOccu) {
		lieuAadCOccu = aLieuAadCOccu;
	}

	/**
	 * Gets avarie aad c.
	 *
	 * @return the avarie aad c
	 */
	public String getAvarieAadC() {
		return avarieAadC;
	}

	/**
	 * Sets avarie aad c.
	 *
	 * @param aAvarieAadC the avarie aad c
	 */
	public void setAvarieAadC(String aAvarieAadC) {
		avarieAadC = aAvarieAadC;
	}

	/**
	 * Gets reserve aad c.
	 *
	 * @return the reserve aad c
	 */
	public String getReserveAadC() {
		return reserveAadC;
	}

	/**
	 * Sets reserve aad c.
	 *
	 * @param aReserveAadC the reserve aad c
	 */
	public void setReserveAadC(String aReserveAadC) {
		reserveAadC = aReserveAadC;
	}

	/**
	 * Gets code agios.
	 *
	 * @return the code agios
	 */
	public String getCodeAgios() {
		return codeAgios;
	}

	/**
	 * Sets code agios.
	 *
	 * @param aCodeAgios the code agios
	 */
	public void setCodeAgios(String aCodeAgios) {
		codeAgios = aCodeAgios;
	}

	/**
	 * Gets sd.
	 *
	 * @return the sd
	 */
	public String getSd() {
		return sd;
	}

	/**
	 * Sets sd.
	 *
	 * @param aSd the sd
	 */
	public void setSd(String aSd) {
		sd = aSd;
	}

	/**
	 * Gets date entree sd.
	 *
	 * @return the date entree sd
	 */
	public Date getDateEntreeSd() {
		return dateEntreeSd;
	}

	/**
	 * Sets date entree sd.
	 *
	 * @param aDateEntreeSd the date entree sd
	 */
	public void setDateEntreeSd(Date aDateEntreeSd) {
		dateEntreeSd = aDateEntreeSd;
	}

	/**
	 * Gets code reserve.
	 *
	 * @return the code reserve
	 */
	public String getCodeReserve() {
		return codeReserve;
	}

	/**
	 * Sets code reserve.
	 *
	 * @param aCodeReserve the code reserve
	 */
	public void setCodeReserve(String aCodeReserve) {
		codeReserve = aCodeReserve;
	}

	/**
	 * Gets date modif reserve.
	 *
	 * @return the date modif reserve
	 */
	public Date getDateModifReserve() {
		return dateModifReserve;
	}

	/**
	 * Sets date modif reserve.
	 *
	 * @param aDateModifReserve the date modif reserve
	 */
	public void setDateModifReserve(Date aDateModifReserve) {
		dateModifReserve = aDateModifReserve;
	}

	/**
	 * Gets desc mise en sd.
	 *
	 * @return the desc mise en sd
	 */
	public String getDescMiseEnSd() {
		return descMiseEnSd;
	}

	/**
	 * Sets desc mise en sd.
	 *
	 * @param aDescMiseEnSd the desc mise en sd
	 */
	public void setDescMiseEnSd(String aDescMiseEnSd) {
		descMiseEnSd = aDescMiseEnSd;
	}

	/**
	 * Gets blc qual.
	 *
	 * @return the blc qual
	 */
	public String getBlcQual() {
		return blcQual;
	}

	/**
	 * Sets blc qual.
	 *
	 * @param aBlcQual the blc qual
	 */
	public void setBlcQual(String aBlcQual) {
		blcQual = aBlcQual;
	}

	/**
	 * Gets num dossier qual.
	 *
	 * @return the num dossier qual
	 */
	public String getNumDossierQual() {
		return numDossierQual;
	}

	/**
	 * Sets num dossier qual.
	 *
	 * @param aNumDossierQual the num dossier qual
	 */
	public void setNumDossierQual(String aNumDossierQual) {
		numDossierQual = aNumDossierQual;
	}

	/**
	 * Gets date prev deblc qual.
	 *
	 * @return the date prev deblc qual
	 */
	public Date getDatePrevDeblcQual() {
		return datePrevDeblcQual;
	}

	/**
	 * Sets date prev deblc qual.
	 *
	 * @param aDatePrevDeblcQual the date prev deblc qual
	 */
	public void setDatePrevDeblcQual(Date aDatePrevDeblcQual) {
		datePrevDeblcQual = aDatePrevDeblcQual;
	}

	/**
	 * Gets date deblc qual.
	 *
	 * @return the date deblc qual
	 */
	public Date getDateDeblcQual() {
		return dateDeblcQual;
	}

	/**
	 * Sets date deblc qual.
	 *
	 * @param aDateDeblcQual the date deblc qual
	 */
	public void setDateDeblcQual(Date aDateDeblcQual) {
		dateDeblcQual = aDateDeblcQual;
	}

	/**
	 * Gets date oe 2.
	 *
	 * @return the date oe 2
	 */
	public Date getDateOe2() {
		return dateOe2;
	}

	/**
	 * Sets date oe 2.
	 *
	 * @param aDateOe2 the date oe 2
	 */
	public void setDateOe2(Date aDateOe2) {
		dateOe2 = aDateOe2;
	}

	/**
	 * Gets oe 1 fige.
	 *
	 * @return the oe 1 fige
	 */
	public String getOe1Fige() {
		return oe1Fige;
	}

	/**
	 * Sets oe 1 fige.
	 *
	 * @param aOe1Fige the oe 1 fige
	 */
	public void setOe1Fige(String aOe1Fige) {
		oe1Fige = aOe1Fige;
	}

	/**
	 * Gets oe 2 fige.
	 *
	 * @return the oe 2 fige
	 */
	public String getOe2Fige() {
		return oe2Fige;
	}

	/**
	 * Sets oe 2 fige.
	 *
	 * @param aOe2Fige the oe 2 fige
	 */
	public void setOe2Fige(String aOe2Fige) {
		oe2Fige = aOe2Fige;
	}

	/**
	 * Gets date mad pdv.
	 *
	 * @return the date mad pdv
	 */
	public Date getDateMadPdv() {
		return dateMadPdv;
	}

	/**
	 * Sets date mad pdv.
	 *
	 * @param aDateMadPdv the date mad pdv
	 */
	public void setDateMadPdv(Date aDateMadPdv) {
		dateMadPdv = aDateMadPdv;
	}

	/**
	 * Gets ind ad oe 2 non vn.
	 *
	 * @return the ind ad oe 2 non vn
	 */
	public String getIndAdOe2NonVn() {
		return indAdOe2NonVn;
	}

	/**
	 * Sets ind ad oe 2 non vn.
	 *
	 * @param aIndAdOe2NonVn the ind ad oe 2 non vn
	 */
	public void setIndAdOe2NonVn(String aIndAdOe2NonVn) {
		indAdOe2NonVn = aIndAdOe2NonVn;
	}

	/**
	 * Gets date prev pk stock.
	 *
	 * @return the date prev pk stock
	 */
	public Date getDatePrevPkStock() {
		return datePrevPkStock;
	}

	/**
	 * Sets date prev pk stock.
	 *
	 * @param aDatePrevPkStock the date prev pk stock
	 */
	public void setDatePrevPkStock(Date aDatePrevPkStock) {
		datePrevPkStock = aDatePrevPkStock;
	}

	/**
	 * Gets parc stock.
	 *
	 * @return the parc stock
	 */
	public String getParcStock() {
		return parcStock;
	}

	/**
	 * Sets parc stock.
	 *
	 * @param aParcStock the parc stock
	 */
	public void setParcStock(String aParcStock) {
		parcStock = aParcStock;
	}

	/**
	 * Gets date arr pk stock.
	 *
	 * @return the date arr pk stock
	 */
	public Date getDateArrPkStock() {
		return dateArrPkStock;
	}

	/**
	 * Sets date arr pk stock.
	 *
	 * @param aDateArrPkStock the date arr pk stock
	 */
	public void setDateArrPkStock(Date aDateArrPkStock) {
		dateArrPkStock = aDateArrPkStock;
	}

	/**
	 * Gets date call off.
	 *
	 * @return the date call off
	 */
	public Date getDateCallOff() {
		return dateCallOff;
	}

	/**
	 * Sets date call off.
	 *
	 * @param aDateCallOff the date call off
	 */
	public void setDateCallOff(Date aDateCallOff) {
		dateCallOff = aDateCallOff;
	}

	/**
	 * Gets user call off.
	 *
	 * @return the user call off
	 */
	public String getUserCallOff() {
		return userCallOff;
	}

	/**
	 * Sets user call off.
	 *
	 * @param aUserCallOff the user call off
	 */
	public void setUserCallOff(String aUserCallOff) {
		userCallOff = aUserCallOff;
	}

	/**
	 * Gets oe 3 fige.
	 *
	 * @return the oe 3 fige
	 */
	public String getOe3Fige() {
		return oe3Fige;
	}

	/**
	 * Sets oe 3 fige.
	 *
	 * @param aOe3Fige the oe 3 fige
	 */
	public void setOe3Fige(String aOe3Fige) {
		oe3Fige = aOe3Fige;
	}

	/**
	 * Gets date modif call off.
	 *
	 * @return the date modif call off
	 */
	public Date getDateModifCallOff() {
		return dateModifCallOff;
	}

	/**
	 * Sets date modif call off.
	 *
	 * @param aDateModifCallOff the date modif call off
	 */
	public void setDateModifCallOff(Date aDateModifCallOff) {
		dateModifCallOff = aDateModifCallOff;
	}

	/**
	 * Gets user modif call off.
	 *
	 * @return the user modif call off
	 */
	public String getUserModifCallOff() {
		return userModifCallOff;
	}

	/**
	 * Sets user modif call off.
	 *
	 * @param aUserModifCallOff the user modif call off
	 */
	public void setUserModifCallOff(String aUserModifCallOff) {
		userModifCallOff = aUserModifCallOff;
	}

	/**
	 * Gets date arrivee souh.
	 *
	 * @return the date arrivee souh
	 */
	public Date getDateArriveeSouh() {
		return dateArriveeSouh;
	}

	/**
	 * Sets date arrivee souh.
	 *
	 * @param aDateArriveeSouh the date arrivee souh
	 */
	public void setDateArriveeSouh(Date aDateArriveeSouh) {
		dateArriveeSouh = aDateArriveeSouh;
	}

	/**
	 * Gets date sortie pk stock.
	 *
	 * @return the date sortie pk stock
	 */
	public Date getDateSortiePkStock() {
		return dateSortiePkStock;
	}

	/**
	 * Sets date sortie pk stock.
	 *
	 * @param aDateSortiePkStock the date sortie pk stock
	 */
	public void setDateSortiePkStock(Date aDateSortiePkStock) {
		dateSortiePkStock = aDateSortiePkStock;
	}

	/**
	 * Gets ad liv souh psv.
	 *
	 * @return the ad liv souh psv
	 */
	public String getAdLivSouhPsv() {
		return adLivSouhPsv;
	}

	/**
	 * Sets ad liv souh psv.
	 *
	 * @param aAdLivSouhPsv the ad liv souh psv
	 */
	public void setAdLivSouhPsv(String aAdLivSouhPsv) {
		adLivSouhPsv = aAdLivSouhPsv;
	}

	/**
	 * Gets ad liv souh occu.
	 *
	 * @return the ad liv souh occu
	 */
	public String getAdLivSouhOccu() {
		return adLivSouhOccu;
	}

	/**
	 * Sets ad liv souh occu.
	 *
	 * @param aAdLivSouhOccu the ad liv souh occu
	 */
	public void setAdLivSouhOccu(String aAdLivSouhOccu) {
		adLivSouhOccu = aAdLivSouhOccu;
	}

	/**
	 * Gets ind ad oe 3 non vn.
	 *
	 * @return the ind ad oe 3 non vn
	 */
	public String getIndAdOe3NonVn() {
		return indAdOe3NonVn;
	}

	/**
	 * Sets ind ad oe 3 non vn.
	 *
	 * @param aIndAdOe3NonVn the ind ad oe 3 non vn
	 */
	public void setIndAdOe3NonVn(String aIndAdOe3NonVn) {
		indAdOe3NonVn = aIndAdOe3NonVn;
	}

	/**
	 * Gets date vente.
	 *
	 * @return the date vente
	 */
	public Date getDateVente() {
		return dateVente;
	}

	/**
	 * Sets date vente.
	 *
	 * @param aDateVente the date vente
	 */
	public void setDateVente(Date aDateVente) {
		dateVente = aDateVente;
	}

	/**
	 * Gets date annul vente.
	 *
	 * @return the date annul vente
	 */
	public Date getDateAnnulVente() {
		return dateAnnulVente;
	}

	/**
	 * Sets date annul vente.
	 *
	 * @param aDateAnnulVente the date annul vente
	 */
	public void setDateAnnulVente(Date aDateAnnulVente) {
		dateAnnulVente = aDateAnnulVente;
	}

	/**
	 * @return the ddg
	 */
	public Date getDdg() {
		return ddg;
	}

	/**
	 * @param aDdg the ddg
	 */
	public void setDdg(Date aDdg) {
		ddg = aDdg;
	}

	/**
	 * Gets date immat.
	 *
	 * @return the date immat
	 */
	public Date getDateImmat() {
		return dateImmat;
	}

	/**
	 * Sets date immat.
	 *
	 * @param aDateImmat the date immat
	 */
	public void setDateImmat(Date aDateImmat) {
		dateImmat = aDateImmat;
	}

	/**
	 * Gets num immat.
	 *
	 * @return the num immat
	 */
	public String getNumImmat() {
		return numImmat;
	}

	/**
	 * Sets num immat.
	 *
	 * @param aNumImmat the num immat
	 */
	public void setNumImmat(String aNumImmat) {
		numImmat = aNumImmat;
	}

	/**
	 * Gets date decla revente.
	 *
	 * @return the date decla revente
	 */
	public Date getDateDeclaRevente() {
		return dateDeclaRevente;
	}

	/**
	 * Sets date decla revente.
	 *
	 * @param aDateDeclaRevente the date decla revente
	 */
	public void setDateDeclaRevente(Date aDateDeclaRevente) {
		dateDeclaRevente = aDateDeclaRevente;
	}

	/**
	 * Gets date revente.
	 *
	 * @return the date revente
	 */
	public Date getDateRevente() {
		return dateRevente;
	}

	/**
	 * Sets date revente.
	 *
	 * @param aDateRevente the date revente
	 */
	public void setDateRevente(Date aDateRevente) {
		dateRevente = aDateRevente;
	}

	/**
	 * Gets num immat vo.
	 *
	 * @return the num immat vo
	 */
	public String getNumImmatVo() {
		return numImmatVo;
	}

	/**
	 * Sets num immat vo.
	 *
	 * @param aNumImmatVo the num immat vo
	 */
	public void setNumImmatVo(String aNumImmatVo) {
		numImmatVo = aNumImmatVo;
	}

	/**
	 * Gets date immat vo.
	 *
	 * @return the date immat vo
	 */
	public Date getDateImmatVo() {
		return dateImmatVo;
	}

	/**
	 * Sets date immat vo.
	 *
	 * @param aDateImmatVo the date immat vo
	 */
	public void setDateImmatVo(Date aDateImmatVo) {
		dateImmatVo = aDateImmatVo;
	}

	/**
	 * Gets date annul revente.
	 *
	 * @return the date annul revente
	 */
	public Date getDateAnnulRevente() {
		return dateAnnulRevente;
	}

	/**
	 * Sets date annul revente.
	 *
	 * @param aDateAnnulRevente the date annul revente
	 */
	public void setDateAnnulRevente(Date aDateAnnulRevente) {
		dateAnnulRevente = aDateAnnulRevente;
	}

	/**
	 * Gets statut caf.
	 *
	 * @return the statut caf
	 */
	public String getStatutCaf() {
		return statutCaf;
	}

	/**
	 * Sets statut caf.
	 *
	 * @param aStatutCaf the statut caf
	 */
	public void setStatutCaf(String aStatutCaf) {
		statutCaf = aStatutCaf;
	}

	/**
	 * Gets statut vin.
	 *
	 * @return the statut vin
	 */
	public String getStatutVin() {
		return statutVin;
	}

	/**
	 * Sets statut vin.
	 *
	 * @param aStatutVin the statut vin
	 */
	public void setStatutVin(String aStatutVin) {
		statutVin = aStatutVin;
	}

	/**
	 * Gets inddemo.
	 *
	 * @return the inddemo
	 */
	public String getInddemo() {
		return inddemo;
	}

	/**
	 * Sets inddemo.
	 *
	 * @param aInddemo the inddemo
	 */
	public void setInddemo(String aInddemo) {
		inddemo = aInddemo;
	}

	/**
	 * Gets topvead.
	 *
	 * @return the topvead
	 */
	public String getTopvead() {
		return topvead;
	}

	/**
	 * Sets topvead.
	 *
	 * @param aTopvead the topvead
	 */
	public void setTopvead(String aTopvead) {
		topvead = aTopvead;
	}

	/**
	 * Gets ve sale reg date.
	 *
	 * @return the ve sale reg date
	 */
	public Date getVeSaleRegDate() {
		return veSaleRegDate;
	}

	/**
	 * Sets ve sale reg date.
	 *
	 * @param aVeSaleRegDate the ve sale reg date
	 */
	public void setVeSaleRegDate(Date aVeSaleRegDate) {
		veSaleRegDate = aVeSaleRegDate;
	}

	/**
	 * Gets ve sale reg number.
	 *
	 * @return the ve sale reg number
	 */
	public String getVeSaleRegNumber() {
		return veSaleRegNumber;
	}

	/**
	 * Sets ve sale reg number.
	 *
	 * @param aVeSaleRegNumber the ve sale reg number
	 */
	public void setVeSaleRegNumber(String aVeSaleRegNumber) {
		veSaleRegNumber = aVeSaleRegNumber;
	}

	/**
	 * Gets wty start dt auto.
	 *
	 * @return the wty start dt auto
	 */
	public String getWtyStartDtAuto() {
		return wtyStartDtAuto;
	}

	/**
	 * Sets wty start dt auto.
	 *
	 * @param aWtyStartDtAuto the wty start dt auto
	 */
	public void setWtyStartDtAuto(String aWtyStartDtAuto) {
		wtyStartDtAuto = aWtyStartDtAuto;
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