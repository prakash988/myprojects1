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
 * Title: {@link BCcCronosTi1xEO}
 * </p>
 * <p>
 * Description: CRONOS TI1X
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
@Table(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosTi1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.CRONOS_TI1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.CRONOS_TI1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.CRONOS_TI1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosTi1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.ID_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.ID_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.ID_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.ID_LENGTH)
	private String id;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.VERSION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.VERSION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.VERSION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.VERSION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.VERSION_LENGTH)
	private String version;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_EXT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_EXT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_EXT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_EXT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_EXT_LENGTH)
	private String habExt;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_INT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_INT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_INT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_INT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.HAB_INT_LENGTH)
	private String habInt;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.OPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.OPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.OPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.OPTION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.OPTION_LENGTH)
	private String option;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.GROUPANTE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.GROUPANTE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.GROUPANTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.GROUPANTE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.GROUPANTE_LENGTH)
	private String groupante;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_CONFID_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_CONFID_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_CONFID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_CONFID_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_CONFID_LENGTH)
	private String indConfid;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_RESEAU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_RESEAU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_RESEAU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_RESEAU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_RESEAU_LENGTH)
	private String indVisiReseau;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_GV_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_GV_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_GV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_GV_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_GV_LENGTH)
	private String indGv;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_SSL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_SSL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_SSL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_SSL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_SSL_LENGTH)
	private String indSsl;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VPVU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VPVU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VPVU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VPVU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VPVU_LENGTH)
	private String indVpvu;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_ETRANGER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_ETRANGER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_ETRANGER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_ETRANGER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_ETRANGER_LENGTH)
	private String indEtranger;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_MODIF_RESEAU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_MODIF_RESEAU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_MODIF_RESEAU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_MODIF_RESEAU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_MODIF_RESEAU_LENGTH)
	private String indModifReseau;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_FLOTTE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_FLOTTE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_FLOTTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_FLOTTE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IND_VISI_FLOTTE_LENGTH)
	private String indVisiFlotte;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.STATUT_TIT_GROUPANTE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.STATUT_TIT_GROUPANTE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.STATUT_TIT_GROUPANTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.STATUT_TIT_GROUPANTE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.STATUT_TIT_GROUPANTE_LENGTH)
	private String statutTitGroupante;

	@Nullable(BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_TI1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosTi1xId();
	}

	/**
	 * Gets cronos ti1x id.
	 *
	 * @return the cronos ti1x id
	 */
	public BCcDataId getCronosTi1xId() {
		return cronosTi1xId;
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
	 * Gets id.
	 *
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * Sets id.
	 *
	 * @param aId the id
	 */
	public void setId(String aId) {
		id = aId;
	}

	/**
	 * Gets version.
	 *
	 * @return the version
	 */
	public String getVersion() {
		return version;
	}

	/**
	 * Sets version.
	 *
	 * @param aVersion the version
	 */
	public void setVersion(String aVersion) {
		version = aVersion;
	}

	/**
	 * Gets hab ext.
	 *
	 * @return the hab ext
	 */
	public String getHabExt() {
		return habExt;
	}

	/**
	 * Sets hab ext.
	 *
	 * @param aHabExt the hab ext
	 */
	public void setHabExt(String aHabExt) {
		habExt = aHabExt;
	}

	/**
	 * Gets hab int.
	 *
	 * @return the hab int
	 */
	public String getHabInt() {
		return habInt;
	}

	/**
	 * Sets hab int.
	 *
	 * @param aHabInt the hab int
	 */
	public void setHabInt(String aHabInt) {
		habInt = aHabInt;
	}

	/**
	 * Gets option.
	 *
	 * @return the option
	 */
	public String getOption() {
		return option;
	}

	/**
	 * Sets option.
	 *
	 * @param aOption the option
	 */
	public void setOption(String aOption) {
		option = aOption;
	}

	/**
	 * Gets groupante.
	 *
	 * @return the groupante
	 */
	public String getGroupante() {
		return groupante;
	}

	/**
	 * Sets groupante.
	 *
	 * @param aGroupante the groupante
	 */
	public void setGroupante(String aGroupante) {
		groupante = aGroupante;
	}

	/**
	 * Gets ind confid.
	 *
	 * @return the ind confid
	 */
	public String getIndConfid() {
		return indConfid;
	}

	/**
	 * Sets ind confid.
	 *
	 * @param aIndConfid the ind confid
	 */
	public void setIndConfid(String aIndConfid) {
		indConfid = aIndConfid;
	}

	/**
	 * Gets ind visi reseau.
	 *
	 * @return the ind visi reseau
	 */
	public String getIndVisiReseau() {
		return indVisiReseau;
	}

	/**
	 * Sets ind visi reseau.
	 *
	 * @param aIndVisiReseau the ind visi reseau
	 */
	public void setIndVisiReseau(String aIndVisiReseau) {
		indVisiReseau = aIndVisiReseau;
	}

	/**
	 * Gets ind gv.
	 *
	 * @return the ind gv
	 */
	public String getIndGv() {
		return indGv;
	}

	/**
	 * Sets ind gv.
	 *
	 * @param aIndGv the ind gv
	 */
	public void setIndGv(String aIndGv) {
		indGv = aIndGv;
	}

	/**
	 * Gets ind ssl.
	 *
	 * @return the ind ssl
	 */
	public String getIndSsl() {
		return indSsl;
	}

	/**
	 * Sets ind ssl.
	 *
	 * @param aIndSsl the ind ssl
	 */
	public void setIndSsl(String aIndSsl) {
		indSsl = aIndSsl;
	}

	/**
	 * Gets ind vpvu.
	 *
	 * @return the ind vpvu
	 */
	public String getIndVpvu() {
		return indVpvu;
	}

	/**
	 * Sets ind vpvu.
	 *
	 * @param aIndVpvu the ind vpvu
	 */
	public void setIndVpvu(String aIndVpvu) {
		indVpvu = aIndVpvu;
	}

	/**
	 * Gets ind etranger.
	 *
	 * @return the ind etranger
	 */
	public String getIndEtranger() {
		return indEtranger;
	}

	/**
	 * Sets ind etranger.
	 *
	 * @param aIndEtranger the ind etranger
	 */
	public void setIndEtranger(String aIndEtranger) {
		indEtranger = aIndEtranger;
	}

	/**
	 * Gets ind modif reseau.
	 *
	 * @return the ind modif reseau
	 */
	public String getIndModifReseau() {
		return indModifReseau;
	}

	/**
	 * Sets ind modif reseau.
	 *
	 * @param aIndModifReseau the ind modif reseau
	 */
	public void setIndModifReseau(String aIndModifReseau) {
		indModifReseau = aIndModifReseau;
	}

	/**
	 * Gets ind visi flotte.
	 *
	 * @return the ind visi flotte
	 */
	public String getIndVisiFlotte() {
		return indVisiFlotte;
	}

	/**
	 * Sets ind visi flotte.
	 *
	 * @param aIndVisiFlotte the ind visi flotte
	 */
	public void setIndVisiFlotte(String aIndVisiFlotte) {
		indVisiFlotte = aIndVisiFlotte;
	}

	/**
	 * Gets statut tit groupante.
	 *
	 * @return the statut tit groupante
	 */
	public String getStatutTitGroupante() {
		return statutTitGroupante;
	}

	/**
	 * Sets statut tit groupante.
	 *
	 * @param aStatutTitGroupante the st|tatut tit groupante
	 */
	public void setStatutTitGroupante(String aStatutTitGroupante) {
		statutTitGroupante = aStatutTitGroupante;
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