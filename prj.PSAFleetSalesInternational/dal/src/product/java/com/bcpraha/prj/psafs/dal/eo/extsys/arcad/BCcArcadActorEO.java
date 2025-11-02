package com.bcpraha.prj.psafs.dal.eo.extsys.arcad;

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
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcArcadActorEO}
 * </p>
 * <p>
 * Description: External arcad actor EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2020 9:49
 */
@Entity
@Table(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.SEQUENCE_NAME)
})
public class BCcArcadActorEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.ARCAD_ACTOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.ARCAD_ACTOR_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.ARCAD_ACTOR_ID_NULLABLE, unique = true)
	private BCcDataId arcadActorId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RRDI_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RRDI_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RRDI_NUMBER_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RRDI_NUMBER_LENGTH)
	private String rrdiNumber;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FRR_BRS_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FRR_BRS_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FRR_BRS_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FRR_BRS_NUMBER_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FRR_BRS_NUMBER_LENGTH)
	private String frrBrsNumber;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.REF_TYPE_ACTEUR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.REF_TYPE_ACTEUR_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.REF_TYPE_ACTEUR_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.REF_TYPE_ACTEUR_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.REF_TYPE_ACTEUR_LENGTH)
	private String refTypeActeur;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.MOT_DIRECTEUR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.MOT_DIRECTEUR_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.MOT_DIRECTEUR_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.MOT_DIRECTEUR_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.MOT_DIRECTEUR_LENGTH)
	private String motDirecteur;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NOM_COMMERCIAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NOM_COMMERCIAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NOM_COMMERCIAL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NOM_COMMERCIAL_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NOM_COMMERCIAL_LENGTH)
	private String nomCommercial;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RAISON_SOCIALE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RAISON_SOCIALE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RAISON_SOCIALE_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RAISON_SOCIALE_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RAISON_SOCIALE_LENGTH)
	private String raisonSociale;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_CRE_AMONT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_CRE_AMONT_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_CRE_AMONT_NULLABLE)
	private Date dateCreAmont;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_RES_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_RES_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_RES_NULLABLE)
	private Date dateRes;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_MARQUE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_MARQUE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_MARQUE_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_MARQUE_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_MARQUE_LENGTH)
	private String codeMarque;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_LENGTH)
	private String codePays;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_I_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_I_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_I_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_I_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_I_LENGTH)
	private String codePaysI;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_APV_NULLABLE)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_APV_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_APV_NULLABLE)
	private boolean indApv;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_PR_NULLABLE)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_PR_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_PR_NULLABLE)
	private boolean indPr;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VN_NULLABLE)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VN_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VN_NULLABLE)
	private boolean indVn;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VO_NULLABLE)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VO_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VO_NULLABLE)
	private boolean indVo;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VL_NULLABLE)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_VL_NULLABLE)
	private boolean indVl;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_APVL_NULLABLE)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_APVL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.IND_APVL_NULLABLE)
	private boolean indApvl;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VN_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VN_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VN_NULLABLE)
	private Date dateDebVn;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VN_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VN_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VN_NULLABLE)
	private Date dateFinVn;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_PR_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_PR_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_PR_NULLABLE)
	private Date dateDebPr;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_PR_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_PR_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_PR_NULLABLE)
	private Date dateFinPr;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_APV_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_APV_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_APV_NULLABLE)
	private Date dateDebApv;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_APV_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_APV_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_APV_NULLABLE)
	private Date dateFinApv;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VO_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VO_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VO_NULLABLE)
	private Date dateDebVo;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VO_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VO_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VO_NULLABLE)
	private Date dateFinVo;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_VL_NULLABLE)
	private Date dateDebVl;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_VL_NULLABLE)
	private Date dateFinVl;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_APVL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_APVL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_DEB_APVL_NULLABLE)
	private Date dateDebApvl;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_APVL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_APVL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_FIN_APVL_NULLABLE)
	private Date dateFinApvl;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VN_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VN_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VN_NULLABLE)
	private Date datePerteVn;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_PR_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_PR_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_PR_NULLABLE)
	private Date datePertePr;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_APV_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_APV_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_APV_NULLABLE)
	private Date datePerteApv;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VO_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VO_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VO_NULLABLE)
	private Date datePerteVo;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_VL_NULLABLE)
	private Date datePerteVl;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_APVL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_APVL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_PERTE_APVL_NULLABLE)
	private Date datePerteApvl;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RUE_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RUE_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RUE_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RUE_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RUE_PRINC_LENGTH)
	private String ruePrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIEU_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIEU_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIEU_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIEU_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIEU_PRINC_LENGTH)
	private String lieuPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_POSTAL_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_POSTAL_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_POSTAL_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_POSTAL_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_POSTAL_PRINC_LENGTH)
	private String codePostalPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.VILLE_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.VILLE_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.VILLE_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.VILLE_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.VILLE_PRINC_LENGTH)
	private String villePrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_PAYS_PRINC_LENGTH)
	private String codePaysPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIB_PAYS_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIB_PAYS_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIB_PAYS_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIB_PAYS_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LIB_PAYS_PRINC_LENGTH)
	private String libPaysPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.PROV_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.PROV_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.PROV_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.PROV_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.PROV_PRINC_LENGTH)
	private String provPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LANGUE_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LANGUE_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LANGUE_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LANGUE_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LANGUE_PRINC_LENGTH)
	private String languePrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RESP_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RESP_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RESP_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RESP_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.RESP_PRINC_LENGTH)
	private String respPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.EMAIL_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.EMAIL_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.EMAIL_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.EMAIL_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.EMAIL_PRINC_LENGTH)
	private String emailPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TEL_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TEL_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TEL_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TEL_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TEL_PRINC_LENGTH)
	private String telPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FAX_PRINC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FAX_PRINC_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FAX_PRINC_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FAX_PRINC_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.FAX_PRINC_LENGTH)
	private String faxPrinc;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NUM_SIREN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NUM_SIREN_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NUM_SIREN_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NUM_SIREN_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.NUM_SIREN_LENGTH)
	private String numSiren;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_FISCAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_FISCAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_FISCAL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_FISCAL_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_FISCAL_LENGTH)
	private String codeFiscal;

	@Nullable(BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TAX_ID_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TAX_ID_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TAX_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TAX_ID_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.TAX_ID_LENGTH)
	private String taxCode;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ACTOR_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcArcadActorEO}
	 */
	public BCcArcadActorEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getArcadActorId();
	}

	/**
	 * Gets arcad actor id.
	 *
	 * @return the externalArcadActorId
	 */
	public BCcDataId getArcadActorId() {
		return arcadActorId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the  market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets rrdi number.
	 *
	 * @return the rrdi number
	 */
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	/**
	 * Sets rrdi number.
	 *
	 * @param aRrdiNumber the  rrdi number
	 */
	public void setRrdiNumber(String aRrdiNumber) {
		rrdiNumber = aRrdiNumber;
	}

	/**
	 * Gets frr brs number.
	 *
	 * @return the frr brs number
	 */
	public String getFrrBrsNumber() {
		return frrBrsNumber;
	}

	/**
	 * Sets frr brs number.
	 *
	 * @param aFrrBrsNumber the  frr brs number
	 */
	public void setFrrBrsNumber(String aFrrBrsNumber) {
		frrBrsNumber = aFrrBrsNumber;
	}

	/**
	 * Gets ref type acteur.
	 *
	 * @return the ref type acteur
	 */
	public String getRefTypeActeur() {
		return refTypeActeur;
	}

	/**
	 * Sets ref type acteur.
	 *
	 * @param aRefTypeActeur the  ref type acteur
	 */
	public void setRefTypeActeur(String aRefTypeActeur) {
		refTypeActeur = aRefTypeActeur;
	}

	/**
	 * Gets mot directeur.
	 *
	 * @return the mot directeur
	 */
	public String getMotDirecteur() {
		return motDirecteur;
	}

	/**
	 * Sets mot directeur.
	 *
	 * @param aMotDirecteur the  mot directeur
	 */
	public void setMotDirecteur(String aMotDirecteur) {
		motDirecteur = aMotDirecteur;
	}

	/**
	 * Gets nom commercial.
	 *
	 * @return the nom commercial
	 */
	public String getNomCommercial() {
		return nomCommercial;
	}

	/**
	 * Sets nom commercial.
	 *
	 * @param aNomCommercial the  nom commercial
	 */
	public void setNomCommercial(String aNomCommercial) {
		nomCommercial = aNomCommercial;
	}

	/**
	 * Gets raison sociale.
	 *
	 * @return the raison sociale
	 */
	public String getRaisonSociale() {
		return raisonSociale;
	}

	/**
	 * Sets raison sociale.
	 *
	 * @param aRaisonSociale the  raison sociale
	 */
	public void setRaisonSociale(String aRaisonSociale) {
		raisonSociale = aRaisonSociale;
	}

	/**
	 * Gets date cre amont.
	 *
	 * @return the date cre amont
	 */
	public Date getDateCreAmont() {
		return dateCreAmont;
	}

	/**
	 * Sets date cre amont.
	 *
	 * @param aDateCreAmont the  date cre amont
	 */
	public void setDateCreAmont(Date aDateCreAmont) {
		dateCreAmont = aDateCreAmont;
	}

	/**
	 * Gets date res.
	 *
	 * @return the date res
	 */
	public Date getDateRes() {
		return dateRes;
	}

	/**
	 * Sets date res.
	 *
	 * @param aDateRes the  date res
	 */
	public void setDateRes(Date aDateRes) {
		dateRes = aDateRes;
	}

	/**
	 * Gets code marque.
	 *
	 * @return the code marque
	 */
	public String getCodeMarque() {
		return codeMarque;
	}

	/**
	 * Sets code marque.
	 *
	 * @param aCodeMarque the  code marque
	 */
	public void setCodeMarque(String aCodeMarque) {
		codeMarque = aCodeMarque;
	}

	/**
	 * Gets code pays.
	 *
	 * @return the code pays
	 */
	public String getCodePays() {
		return codePays;
	}

	/**
	 * Sets code pays.
	 *
	 * @param aCodePays the  code pays
	 */
	public void setCodePays(String aCodePays) {
		codePays = aCodePays;
	}

	/**
	 * Gets code pays i.
	 *
	 * @return the code pays i
	 */
	public String getCodePaysI() {
		return codePaysI;
	}

	/**
	 * Sets code pays i.
	 *
	 * @param aCodePaysI the  code pays i
	 */
	public void setCodePaysI(String aCodePaysI) {
		codePaysI = aCodePaysI;
	}

	/**
	 * Is ind apv boolean.
	 *
	 * @return the boolean
	 */
	public boolean isIndApv() {
		return indApv;
	}

	/**
	 * Sets ind apv.
	 *
	 * @param aIndApv the  ind apv
	 */
	public void setIndApv(boolean aIndApv) {
		indApv = aIndApv;
	}

	/**
	 * Is ind pr boolean.
	 *
	 * @return the boolean
	 */
	public boolean isIndPr() {
		return indPr;
	}

	/**
	 * Sets ind pr.
	 *
	 * @param aIndPr the  ind pr
	 */
	public void setIndPr(boolean aIndPr) {
		indPr = aIndPr;
	}

	/**
	 * Is ind vn boolean.
	 *
	 * @return the boolean
	 */
	public boolean isIndVn() {
		return indVn;
	}

	/**
	 * Sets ind vn.
	 *
	 * @param aIndVn the  ind vn
	 */
	public void setIndVn(boolean aIndVn) {
		indVn = aIndVn;
	}

	/**
	 * Is ind vo boolean.
	 *
	 * @return the boolean
	 */
	public boolean isIndVo() {
		return indVo;
	}

	/**
	 * Sets ind vo.
	 *
	 * @param aIndVo the  ind vo
	 */
	public void setIndVo(boolean aIndVo) {
		indVo = aIndVo;
	}

	/**
	 * Is ind vl boolean.
	 *
	 * @return the boolean
	 */
	public boolean isIndVl() {
		return indVl;
	}

	/**
	 * Sets ind vl.
	 *
	 * @param aIndVl the  ind vl
	 */
	public void setIndVl(boolean aIndVl) {
		indVl = aIndVl;
	}

	/**
	 * Is ind apvl boolean.
	 *
	 * @return the boolean
	 */
	public boolean isIndApvl() {
		return indApvl;
	}

	/**
	 * Sets ind apvl.
	 *
	 * @param aIndApvl the  ind apvl
	 */
	public void setIndApvl(boolean aIndApvl) {
		indApvl = aIndApvl;
	}

	/**
	 * Gets date deb vn.
	 *
	 * @return the date deb vn
	 */
	public Date getDateDebVn() {
		return dateDebVn;
	}

	/**
	 * Sets date deb vn.
	 *
	 * @param aDateDebVn the  date deb vn
	 */
	public void setDateDebVn(Date aDateDebVn) {
		dateDebVn = aDateDebVn;
	}

	/**
	 * Gets date fin vn.
	 *
	 * @return the date fin vn
	 */
	public Date getDateFinVn() {
		return dateFinVn;
	}

	/**
	 * Sets date fin vn.
	 *
	 * @param aDateFinVn the  date fin vn
	 */
	public void setDateFinVn(Date aDateFinVn) {
		dateFinVn = aDateFinVn;
	}

	/**
	 * Gets date deb pr.
	 *
	 * @return the date deb pr
	 */
	public Date getDateDebPr() {
		return dateDebPr;
	}

	/**
	 * Sets date deb pr.
	 *
	 * @param aDateDebPr the  date deb pr
	 */
	public void setDateDebPr(Date aDateDebPr) {
		dateDebPr = aDateDebPr;
	}

	/**
	 * Gets date fin pr.
	 *
	 * @return the date fin pr
	 */
	public Date getDateFinPr() {
		return dateFinPr;
	}

	/**
	 * Sets date fin pr.
	 *
	 * @param aDateFinPr the  date fin pr
	 */
	public void setDateFinPr(Date aDateFinPr) {
		dateFinPr = aDateFinPr;
	}

	/**
	 * Gets date deb apv.
	 *
	 * @return the date deb apv
	 */
	public Date getDateDebApv() {
		return dateDebApv;
	}

	/**
	 * Sets date deb apv.
	 *
	 * @param aDateDebApv the  date deb apv
	 */
	public void setDateDebApv(Date aDateDebApv) {
		dateDebApv = aDateDebApv;
	}

	/**
	 * Gets date fin apv.
	 *
	 * @return the date fin apv
	 */
	public Date getDateFinApv() {
		return dateFinApv;
	}

	/**
	 * Sets date fin apv.
	 *
	 * @param aDateFinApv the  date fin apv
	 */
	public void setDateFinApv(Date aDateFinApv) {
		dateFinApv = aDateFinApv;
	}

	/**
	 * Gets date deb vo.
	 *
	 * @return the date deb vo
	 */
	public Date getDateDebVo() {
		return dateDebVo;
	}

	/**
	 * Sets date deb vo.
	 *
	 * @param aDateDebVo the  date deb vo
	 */
	public void setDateDebVo(Date aDateDebVo) {
		dateDebVo = aDateDebVo;
	}

	/**
	 * Gets date fin vo.
	 *
	 * @return the date fin vo
	 */
	public Date getDateFinVo() {
		return dateFinVo;
	}

	/**
	 * Sets date fin vo.
	 *
	 * @param aDateFinVo the  date fin vo
	 */
	public void setDateFinVo(Date aDateFinVo) {
		dateFinVo = aDateFinVo;
	}

	/**
	 * Gets date deb vl.
	 *
	 * @return the date deb vl
	 */
	public Date getDateDebVl() {
		return dateDebVl;
	}

	/**
	 * Sets date deb vl.
	 *
	 * @param aDateDebVl the  date deb vl
	 */
	public void setDateDebVl(Date aDateDebVl) {
		dateDebVl = aDateDebVl;
	}

	/**
	 * Gets date fin vl.
	 *
	 * @return the date fin vl
	 */
	public Date getDateFinVl() {
		return dateFinVl;
	}

	/**
	 * Sets date fin vl.
	 *
	 * @param aDateFinVl the  date fin vl
	 */
	public void setDateFinVl(Date aDateFinVl) {
		dateFinVl = aDateFinVl;
	}

	/**
	 * Gets date deb apvl.
	 *
	 * @return the date deb apvl
	 */
	public Date getDateDebApvl() {
		return dateDebApvl;
	}

	/**
	 * Sets date deb apvl.
	 *
	 * @param aDateDebApvl the  date deb apvl
	 */
	public void setDateDebApvl(Date aDateDebApvl) {
		dateDebApvl = aDateDebApvl;
	}

	/**
	 * Gets date fin apvl.
	 *
	 * @return the date fin apvl
	 */
	public Date getDateFinApvl() {
		return dateFinApvl;
	}

	/**
	 * Sets date fin apvl.
	 *
	 * @param aDateFinApvl the  date fin apvl
	 */
	public void setDateFinApvl(Date aDateFinApvl) {
		dateFinApvl = aDateFinApvl;
	}

	/**
	 * Gets date perte vn.
	 *
	 * @return the date perte vn
	 */
	public Date getDatePerteVn() {
		return datePerteVn;
	}

	/**
	 * Sets date perte vn.
	 *
	 * @param aDatePerteVn the  date perte vn
	 */
	public void setDatePerteVn(Date aDatePerteVn) {
		datePerteVn = aDatePerteVn;
	}

	/**
	 * Gets date perte pr.
	 *
	 * @return the date perte pr
	 */
	public Date getDatePertePr() {
		return datePertePr;
	}

	/**
	 * Sets date perte pr.
	 *
	 * @param aDatePertePr the  date perte pr
	 */
	public void setDatePertePr(Date aDatePertePr) {
		datePertePr = aDatePertePr;
	}

	/**
	 * Gets date perte apv.
	 *
	 * @return the date perte apv
	 */
	public Date getDatePerteApv() {
		return datePerteApv;
	}

	/**
	 * Sets date perte apv.
	 *
	 * @param aDatePerteApv the  date perte apv
	 */
	public void setDatePerteApv(Date aDatePerteApv) {
		datePerteApv = aDatePerteApv;
	}

	/**
	 * Gets date perte vo.
	 *
	 * @return the date perte vo
	 */
	public Date getDatePerteVo() {
		return datePerteVo;
	}

	/**
	 * Sets date perte vo.
	 *
	 * @param aDatePerteVo the  date perte vo
	 */
	public void setDatePerteVo(Date aDatePerteVo) {
		datePerteVo = aDatePerteVo;
	}

	/**
	 * Gets date perte vl.
	 *
	 * @return the date perte vl
	 */
	public Date getDatePerteVl() {
		return datePerteVl;
	}

	/**
	 * Sets date perte vl.
	 *
	 * @param aDatePerteVl the  date perte vl
	 */
	public void setDatePerteVl(Date aDatePerteVl) {
		datePerteVl = aDatePerteVl;
	}

	/**
	 * Gets date perte apvl.
	 *
	 * @return the date perte apvl
	 */
	public Date getDatePerteApvl() {
		return datePerteApvl;
	}

	/**
	 * Sets date perte apvl.
	 *
	 * @param aDatePerteApvl the  date perte apvl
	 */
	public void setDatePerteApvl(Date aDatePerteApvl) {
		datePerteApvl = aDatePerteApvl;
	}

	/**
	 * Gets rue princ.
	 *
	 * @return the rue princ
	 */
	public String getRuePrinc() {
		return ruePrinc;
	}

	/**
	 * Sets rue princ.
	 *
	 * @param aRuePrinc the  rue princ
	 */
	public void setRuePrinc(String aRuePrinc) {
		ruePrinc = aRuePrinc;
	}

	/**
	 * Gets lieu princ.
	 *
	 * @return the lieu princ
	 */
	public String getLieuPrinc() {
		return lieuPrinc;
	}

	/**
	 * Sets lieu princ.
	 *
	 * @param aLieuPrinc the  lieu princ
	 */
	public void setLieuPrinc(String aLieuPrinc) {
		lieuPrinc = aLieuPrinc;
	}

	/**
	 * Gets code postal princ.
	 *
	 * @return the code postal princ
	 */
	public String getCodePostalPrinc() {
		return codePostalPrinc;
	}

	/**
	 * Sets code postal princ.
	 *
	 * @param aCodePostalPrinc the  code postal princ
	 */
	public void setCodePostalPrinc(String aCodePostalPrinc) {
		codePostalPrinc = aCodePostalPrinc;
	}

	/**
	 * Gets ville princ.
	 *
	 * @return the ville princ
	 */
	public String getVillePrinc() {
		return villePrinc;
	}

	/**
	 * Sets ville princ.
	 *
	 * @param aVillePrinc the  ville princ
	 */
	public void setVillePrinc(String aVillePrinc) {
		villePrinc = aVillePrinc;
	}

	/**
	 * Gets code pays princ.
	 *
	 * @return the code pays princ
	 */
	public String getCodePaysPrinc() {
		return codePaysPrinc;
	}

	/**
	 * Sets code pays princ.
	 *
	 * @param aCodePaysPrinc the  code pays princ
	 */
	public void setCodePaysPrinc(String aCodePaysPrinc) {
		codePaysPrinc = aCodePaysPrinc;
	}

	/**
	 * Gets lib pays princ.
	 *
	 * @return the lib pays princ
	 */
	public String getLibPaysPrinc() {
		return libPaysPrinc;
	}

	/**
	 * Sets lib pays princ.
	 *
	 * @param aLibPaysPrinc the  lib pays princ
	 */
	public void setLibPaysPrinc(String aLibPaysPrinc) {
		libPaysPrinc = aLibPaysPrinc;
	}

	/**
	 * Gets prov princ.
	 *
	 * @return the prov princ
	 */
	public String getProvPrinc() {
		return provPrinc;
	}

	/**
	 * Sets prov princ.
	 *
	 * @param aProvPrinc the  prov princ
	 */
	public void setProvPrinc(String aProvPrinc) {
		provPrinc = aProvPrinc;
	}

	/**
	 * Gets langue princ.
	 *
	 * @return the langue princ
	 */
	public String getLanguePrinc() {
		return languePrinc;
	}

	/**
	 * Sets langue princ.
	 *
	 * @param aLanguePrinc the  langue princ
	 */
	public void setLanguePrinc(String aLanguePrinc) {
		languePrinc = aLanguePrinc;
	}

	/**
	 * Gets resp princ.
	 *
	 * @return the resp princ
	 */
	public String getRespPrinc() {
		return respPrinc;
	}

	/**
	 * Sets resp princ.
	 *
	 * @param aRespPrinc the  resp princ
	 */
	public void setRespPrinc(String aRespPrinc) {
		respPrinc = aRespPrinc;
	}

	/**
	 * Gets email princ.
	 *
	 * @return the email princ
	 */
	public String getEmailPrinc() {
		return emailPrinc;
	}

	/**
	 * Sets email princ.
	 *
	 * @param aEmailPrinc the  email princ
	 */
	public void setEmailPrinc(String aEmailPrinc) {
		emailPrinc = aEmailPrinc;
	}

	/**
	 * Gets tel princ.
	 *
	 * @return the tel princ
	 */
	public String getTelPrinc() {
		return telPrinc;
	}

	/**
	 * Sets tel princ.
	 *
	 * @param aTelPrinc the  tel princ
	 */
	public void setTelPrinc(String aTelPrinc) {
		telPrinc = aTelPrinc;
	}

	/**
	 * Gets fax princ.
	 *
	 * @return the fax princ
	 */
	public String getFaxPrinc() {
		return faxPrinc;
	}

	/**
	 * Sets fax princ.
	 *
	 * @param aFaxPrinc the  fax princ
	 */
	public void setFaxPrinc(String aFaxPrinc) {
		faxPrinc = aFaxPrinc;
	}

	/**
	 * Gets num siren.
	 *
	 * @return the num siren
	 */
	public String getNumSiren() {
		return numSiren;
	}

	/**
	 * Sets num siren.
	 *
	 * @param aNumSiren the  num siren
	 */
	public void setNumSiren(String aNumSiren) {
		numSiren = aNumSiren;
	}

	/**
	 * Gets code fiscal.
	 *
	 * @return the code fiscal
	 */
	public String getCodeFiscal() {
		return codeFiscal;
	}

	/**
	 * Sets code fiscal.
	 *
	 * @param aCodeFiscal the  code fiscal
	 */
	public void setCodeFiscal(String aCodeFiscal) {
		codeFiscal = aCodeFiscal;
	}

	/**
	 * Gets tax code.
	 *
	 * @return the tax code
	 */
	public String getTaxCode() {
		return taxCode;
	}

	/**
	 * Sets tax code.
	 *
	 * @param aTaxCode the  tax code
	 */
	public void setTaxCode(String aTaxCode) {
		taxCode = aTaxCode;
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
	 * @param aLastExternalSystemLog the  last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
