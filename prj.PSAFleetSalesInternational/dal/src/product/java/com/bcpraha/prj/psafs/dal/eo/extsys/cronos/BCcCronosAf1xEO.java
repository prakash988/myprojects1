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
 * Title: {@link BCcCronosAf1xEO}
 * </p>
 * <p>
 * Description: CRONOS AF1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 15:52
 */
@Entity
@Table(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosAf1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CRONOS_AF1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CRONOS_AF1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CRONOS_AF1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosAf1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NUM_AFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NUM_AFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NUM_AFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NUM_AFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NUM_AFF_LENGTH)
	private String numAff;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_BDC_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_BDC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_BDC_NULLABLE)
	private Date dateBdc;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_CLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_CLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_CLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_CLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_CLI_LENGTH)
	private String refCli;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_INT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_INT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_INT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_INT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.REF_INT_LENGTH)
	private String refInt;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.VIP_TAXI_AMB_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.VIP_TAXI_AMB_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.VIP_TAXI_AMB_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.VIP_TAXI_AMB_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.VIP_TAXI_AMB_LENGTH)
	private String vipTaxiAmb;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CLIENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CLIENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CLIENT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CLIENT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CLIENT_LENGTH)
	private String client;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_PROTO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_PROTO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_PROTO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_PROTO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_PROTO_LENGTH)
	private String codeProto;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.URL_PROTO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.URL_PROTO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.URL_PROTO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.URL_PROTO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.URL_PROTO_LENGTH)
	private String urlProto;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CANAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CANAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CANAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CANAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CANAL_LENGTH)
	private String canal;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_CANAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_CANAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_CANAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_CANAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_CANAL_LENGTH)
	private String ssCanal;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_SS_CANAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_SS_CANAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_SS_CANAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_SS_CANAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.SS_SS_CANAL_LENGTH)
	private String ssSsCanal;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_CREATION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_CREATION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_CREATION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_CREATION_LENGTH)
	private String userCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_CREATION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_CREATION_NULLABLE)
	private Date dateCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_MODIF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_MODIF_NULLABLE)
	private Date dateModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_MODIF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_MODIF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_MODIF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_MODIF_LENGTH)
	private String userModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_ANNULATION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_ANNULATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_ANNULATION_NULLABLE)
	private Date dateAnnulation;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_ANNULATION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_ANNULATION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_ANNULATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_ANNULATION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.USER_ANNULATION_LENGTH)
	private String userAnnulation;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_LIV_SOUH_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_LIV_SOUH_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_LIV_SOUH_NULLABLE)
	private Date dateLivSouh;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CONTACT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CONTACT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CONTACT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CONTACT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CONTACT_LENGTH)
	private String contact;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.MODE_ACQ_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.MODE_ACQ_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.MODE_ACQ_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.MODE_ACQ_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.MODE_ACQ_LENGTH)
	private String modeAcq;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TYPE_SERVI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TYPE_SERVI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TYPE_SERVI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TYPE_SERVI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.TYPE_SERVI_LENGTH)
	private String typeServi;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_LIV_ANN_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_LIV_ANN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.DATE_LIV_ANN_NULLABLE)
	private Date dateLivAnn;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.AFF_FAC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.AFF_FAC_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.AFF_FAC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.AFF_FAC_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.AFF_FAC_LENGTH)
	private String affFac;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_PRINC_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_PRINC_LENGTH)
	private String eotpRemisePrinc;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_EXCEP_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_EXCEP_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_EXCEP_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_EXCEP_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.EOTP_REMISE_EXCEP_LENGTH)
	private String eotpRemiseExcep;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO1_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO1_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO1_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO1_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO1_LENGTH)
	private String opePromo1;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO2_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO2_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO2_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO2_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OPE_PROMO2_LENGTH)
	private String opePromo2;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_PF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_PF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_PF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_PF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_PF_LENGTH)
	private String commentairePf;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_CLIENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_CLIENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_CLIENT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_CLIENT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_CLIENT_LENGTH)
	private String commentaireClient;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_DISTRI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_DISTRI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_DISTRI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_DISTRI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.COMMENTAIRE_DISTRI_LENGTH)
	private String commentaireDistri;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NB_VHL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NB_VHL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NB_VHL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NB_VHL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.NB_VHL_LENGTH)
	private String nbVhl;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_FLOTTE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_FLOTTE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_FLOTTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_FLOTTE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.CODE_FLOTTE_LENGTH)
	private String codeFlotte;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.STATUT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.STATUT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.STATUT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.STATUT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.STATUT_LENGTH)
	private String statut;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PSV_SOUSCRIP_PROTO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PSV_SOUSCRIP_PROTO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PSV_SOUSCRIP_PROTO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PSV_SOUSCRIP_PROTO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PSV_SOUSCRIP_PROTO_LENGTH)
	private String psvSouscripProto;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.RD_LABEL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.RD_LABEL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.RD_LABEL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.RD_LABEL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.RD_LABEL_LENGTH)
	private String rdLabel;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_PROJECT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_PROJECT_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_PROJECT_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_PROJECT_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_PROJECT_CODE_LENGTH)
	private String odAdmProjectCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_OFFER_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_OFFER_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_OFFER_IDENT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_OFFER_IDENT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_ADM_OFFER_IDENT_LENGTH)
	private String odAdmOfferIdent;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_LEASER_EN_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_LEASER_EN_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_LEASER_EN_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_LEASER_EN_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.OD_LEASER_EN_CODE_LENGTH)
	private String odLeaserEnCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PT_BUYBACK_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PT_BUYBACK_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PT_BUYBACK_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PT_BUYBACK_TYPE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.PT_BUYBACK_TYPE_LENGTH)
	private String ptBuybackType;

	@Nullable(BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_AF1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosAf1xId();
	}

	/**
	 * Gets id
	 *
	 * @return the cronos id
	 */
	public BCcDataId getCronosAf1xId() {
		return cronosAf1xId;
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
	 * @param aNumAff the num aff
	 */
	public void setNumAff(String aNumAff) {
		numAff = aNumAff;
	}

	/**
	 * Gets date bdc.
	 *
	 * @return the date bdc
	 */
	public Date getDateBdc() {
		return dateBdc;
	}

	/**
	 * Sets date bdc.
	 *
	 * @param aDateBdc the date bdc
	 */
	public void setDateBdc(Date aDateBdc) {
		dateBdc = aDateBdc;
	}

	/**
	 * Gets ref cli.
	 *
	 * @return the ref cli
	 */
	public String getRefCli() {
		return refCli;
	}

	/**
	 * Sets ref cli.
	 *
	 * @param aRefCli the ref cli
	 */
	public void setRefCli(String aRefCli) {
		refCli = aRefCli;
	}

	/**
	 * Gets ref int.
	 *
	 * @return the ref int
	 */
	public String getRefInt() {
		return refInt;
	}

	/**
	 * Sets ref int.
	 *
	 * @param aRefInt the ref int
	 */
	public void setRefInt(String aRefInt) {
		refInt = aRefInt;
	}

	/**
	 * Gets vip taxi amb.
	 *
	 * @return the vip taxi amb
	 */
	public String getVipTaxiAmb() {
		return vipTaxiAmb;
	}

	/**
	 * Sets vip taxi amb.
	 *
	 * @param aVipTaxiAmb the vip taxi amb
	 */
	public void setVipTaxiAmb(String aVipTaxiAmb) {
		vipTaxiAmb = aVipTaxiAmb;
	}

	/**
	 * Gets client.
	 *
	 * @return the client
	 */
	public String getClient() {
		return client;
	}

	/**
	 * Sets client.
	 *
	 * @param aClient the client
	 */
	public void setClient(String aClient) {
		client = aClient;
	}

	/**
	 * Gets code proto.
	 *
	 * @return the code proto
	 */
	public String getCodeProto() {
		return codeProto;
	}

	/**
	 * Sets code proto.
	 *
	 * @param aCodeProto the code proto
	 */
	public void setCodeProto(String aCodeProto) {
		codeProto = aCodeProto;
	}

	/**
	 * Gets url proto.
	 *
	 * @return the url proto
	 */
	public String getUrlProto() {
		return urlProto;
	}

	/**
	 * Sets url proto.
	 *
	 * @param aUrlProto the url proto
	 */
	public void setUrlProto(String aUrlProto) {
		urlProto = aUrlProto;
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
	 * @param aCanal the canal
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
	 * @param aSsCanal the ss canal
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
	 * @param aSsSsCanal the ss ss canal
	 */
	public void setSsSsCanal(String aSsSsCanal) {
		ssSsCanal = aSsSsCanal;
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
	 * @param aUserCreation the user creation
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
	 * @param aDateCreation the date creation
	 */
	public void setDateCreation(Date aDateCreation) {
		dateCreation = aDateCreation;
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
	 * @param aDateModif the date modif
	 */
	public void setDateModif(Date aDateModif) {
		dateModif = aDateModif;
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
	 * @param aUserModif the user modif
	 */
	public void setUserModif(String aUserModif) {
		userModif = aUserModif;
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
	 * Gets user annulation.
	 *
	 * @return the user annulation
	 */
	public String getUserAnnulation() {
		return userAnnulation;
	}

	/**
	 * Sets user annulation.
	 *
	 * @param aUserAnnulation the user annulation
	 */
	public void setUserAnnulation(String aUserAnnulation) {
		userAnnulation = aUserAnnulation;
	}

	/**
	 * Gets date liv souh.
	 *
	 * @return the date liv souh
	 */
	public Date getDateLivSouh() {
		return dateLivSouh;
	}

	/**
	 * Sets date liv souh.
	 *
	 * @param aDateLivSouh the date liv souh
	 */
	public void setDateLivSouh(Date aDateLivSouh) {
		dateLivSouh = aDateLivSouh;
	}

	/**
	 * Gets contact.
	 *
	 * @return the contact
	 */
	public String getContact() {
		return contact;
	}

	/**
	 * Sets contact.
	 *
	 * @param aContact the contact
	 */
	public void setContact(String aContact) {
		contact = aContact;
	}

	/**
	 * Gets mode acq.
	 *
	 * @return the mode acq
	 */
	public String getModeAcq() {
		return modeAcq;
	}

	/**
	 * Sets mode acq.
	 *
	 * @param aModeAcq the mode acq
	 */
	public void setModeAcq(String aModeAcq) {
		modeAcq = aModeAcq;
	}

	/**
	 * Gets type servi.
	 *
	 * @return the type servi
	 */
	public String getTypeServi() {
		return typeServi;
	}

	/**
	 * Sets type servi.
	 *
	 * @param aTypeServi the type servi
	 */
	public void setTypeServi(String aTypeServi) {
		typeServi = aTypeServi;
	}

	/**
	 * Gets date liv ann.
	 *
	 * @return the date liv ann
	 */
	public Date getDateLivAnn() {
		return dateLivAnn;
	}

	/**
	 * Sets date liv ann.
	 *
	 * @param aDateLivAnn the date liv ann
	 */
	public void setDateLivAnn(Date aDateLivAnn) {
		dateLivAnn = aDateLivAnn;
	}

	/**
	 * Gets aff fac.
	 *
	 * @return the aff fac
	 */
	public String getAffFac() {
		return affFac;
	}

	/**
	 * Sets aff fac.
	 *
	 * @param aAffFac the aff fac
	 */
	public void setAffFac(String aAffFac) {
		affFac = aAffFac;
	}

	/**
	 * Gets eotp remise princ.
	 *
	 * @return the eotp remise princ
	 */
	public String getEotpRemisePrinc() {
		return eotpRemisePrinc;
	}

	/**
	 * Sets eotp remise princ.
	 *
	 * @param aEotpRemisePrinc the eotp remise princ
	 */
	public void setEotpRemisePrinc(String aEotpRemisePrinc) {
		eotpRemisePrinc = aEotpRemisePrinc;
	}

	/**
	 * Gets eotp remise excep.
	 *
	 * @return the eotp remise excep
	 */
	public String getEotpRemiseExcep() {
		return eotpRemiseExcep;
	}

	/**
	 * Sets eotp remise excep.
	 *
	 * @param aEotpRemiseExcep the eotp remise excep
	 */
	public void setEotpRemiseExcep(String aEotpRemiseExcep) {
		eotpRemiseExcep = aEotpRemiseExcep;
	}

	/**
	 * Gets ope promo 1.
	 *
	 * @return the ope promo 1
	 */
	public String getOpePromo1() {
		return opePromo1;
	}

	/**
	 * Sets ope promo 1.
	 *
	 * @param aOpePromo1 the ope promo 1
	 */
	public void setOpePromo1(String aOpePromo1) {
		opePromo1 = aOpePromo1;
	}

	/**
	 * Gets ope promo 2.
	 *
	 * @return the ope promo 2
	 */
	public String getOpePromo2() {
		return opePromo2;
	}

	/**
	 * Sets ope promo 2.
	 *
	 * @param aOpePromo2 the ope promo 2
	 */
	public void setOpePromo2(String aOpePromo2) {
		opePromo2 = aOpePromo2;
	}

	/**
	 * Gets commentaire pf.
	 *
	 * @return the commentaire pf
	 */
	public String getCommentairePf() {
		return commentairePf;
	}

	/**
	 * Sets commentaire pf.
	 *
	 * @param aCommentairePf the commentaire pf
	 */
	public void setCommentairePf(String aCommentairePf) {
		commentairePf = aCommentairePf;
	}

	/**
	 * Gets commentaire client.
	 *
	 * @return the commentaire client
	 */
	public String getCommentaireClient() {
		return commentaireClient;
	}

	/**
	 * Sets commentaire client.
	 *
	 * @param aCommentaireClient the commentaire client
	 */
	public void setCommentaireClient(String aCommentaireClient) {
		commentaireClient = aCommentaireClient;
	}

	/**
	 * Gets commentaire distri.
	 *
	 * @return the commentaire distri
	 */
	public String getCommentaireDistri() {
		return commentaireDistri;
	}

	/**
	 * Sets commentaire distri.
	 *
	 * @param aCommentaireDistri the commentaire distri
	 */
	public void setCommentaireDistri(String aCommentaireDistri) {
		commentaireDistri = aCommentaireDistri;
	}

	/**
	 * Gets nb vhl.
	 *
	 * @return the nb vhl
	 */
	public String getNbVhl() {
		return nbVhl;
	}

	/**
	 * Sets nb vhl.
	 *
	 * @param aNbVhl the nb vhl
	 */
	public void setNbVhl(String aNbVhl) {
		nbVhl = aNbVhl;
	}

	/**
	 * Gets code flotte.
	 *
	 * @return the code flotte
	 */
	public String getCodeFlotte() {
		return codeFlotte;
	}

	/**
	 * Sets code flotte.
	 *
	 * @param aCodeFlotte the code flotte
	 */
	public void setCodeFlotte(String aCodeFlotte) {
		codeFlotte = aCodeFlotte;
	}

	/**
	 * Gets statut.
	 *
	 * @return the statut
	 */
	public String getStatut() {
		return statut;
	}

	/**
	 * Sets statut.
	 *
	 * @param aStatut the statut
	 */
	public void setStatut(String aStatut) {
		statut = aStatut;
	}

	/**
	 * Gets psv souscrip proto.
	 *
	 * @return the psv souscrip proto
	 */
	public String getPsvSouscripProto() {
		return psvSouscripProto;
	}

	/**
	 * Sets psv souscrip proto.
	 *
	 * @param aPsvSouscripProto the psv souscrip proto
	 */
	public void setPsvSouscripProto(String aPsvSouscripProto) {
		psvSouscripProto = aPsvSouscripProto;
	}

	/**
	 * Gets rd label.
	 *
	 * @return the rd label
	 */
	public String getRdLabel() {
		return rdLabel;
	}

	/**
	 * Sets rd label.
	 *
	 * @param aRdLabel the rd label
	 */
	public void setRdLabel(String aRdLabel) {
		rdLabel = aRdLabel;
	}

	/**
	 * Gets od adm project code.
	 *
	 * @return the od adm project code
	 */
	public String getOdAdmProjectCode() {
		return odAdmProjectCode;
	}

	/**
	 * Sets od adm project code.
	 *
	 * @param aOdAdmProjectCode the od adm project code
	 */
	public void setOdAdmProjectCode(String aOdAdmProjectCode) {
		odAdmProjectCode = aOdAdmProjectCode;
	}

	/**
	 * Gets od adm offer ident.
	 *
	 * @return the od adm offer ident
	 */
	public String getOdAdmOfferIdent() {
		return odAdmOfferIdent;
	}

	/**
	 * Sets od adm offer ident.
	 *
	 * @param aOdAdmOfferIdent the od adm offer ident
	 */
	public void setOdAdmOfferIdent(String aOdAdmOfferIdent) {
		odAdmOfferIdent = aOdAdmOfferIdent;
	}

	/**
	 * Gets od leaser en code.
	 *
	 * @return the od leaser en code
	 */
	public String getOdLeaserEnCode() {
		return odLeaserEnCode;
	}

	/**
	 * Sets od leaser en code.
	 *
	 * @param aOdLeaserEnCode the od leaser en code
	 */
	public void setOdLeaserEnCode(String aOdLeaserEnCode) {
		odLeaserEnCode = aOdLeaserEnCode;
	}

	/**
	 * Gets pt buyback type.
	 *
	 * @return the pt buyback type
	 */
	public String getPtBuybackType() {
		return ptBuybackType;
	}

	/**
	 * Sets pt buyback type.
	 *
	 * @param aPtBuybackType the pt buyback type
	 */
	public void setPtBuybackType(String aPtBuybackType) {
		ptBuybackType = aPtBuybackType;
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
