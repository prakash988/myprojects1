package com.bcpraha.prj.psafs.dal.eo.bonus;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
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
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalBonusEO}
 * </p>
 * <p>
 * Description: External bonus EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 10:39
 */
@Entity
@Table(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalBonusEO extends BCcCommonPersistentEO
		implements BCiExternalSystemExportableDataEO<BCcExternalBonusLogEO>, BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_BONUS_ID_NULLABLE, unique = true)
	private BCcDataId externalBonusId;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalBonusLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BONUS_LOG_EO.EXTERNAL_BONUS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBonusLogEO> externalLogCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getExternalBonusId();
	}

	/**
	 * Gets external bonus id.
	 *
	 * @return the external bonus id
	 */
	public BCcDataId getExternalBonusId() {
		return externalBonusId;
	}

	@Override
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	@Override
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * Gets bonus.
	 *
	 * @return the bonus
	 */
	public BCcBonusEO getBonus() {
		return bonus;
	}

	/**
	 * Sets bonus.
	 *
	 * @param aBonus the bonus
	 */
	public void setBonus(BCcBonusEO aBonus) {
		bonus = aBonus;
	}

	@Override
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
	 * Gets external data ident.
	 *
	 * @return the external data ident
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * Sets external data ident.
	 *
	 * @param aExternalDataIdent the external data ident
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * Gets external data changed at.
	 *
	 * @return the external data changed at
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * Sets external data changed at.
	 *
	 * @param aExternalDataChangedAt the external data changed at
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

	@Override
	public boolean isExportRequired() {
		return isExportRequired;
	}

	@Override
	public void setExportRequired(boolean aExportRequired) {
		isExportRequired = aExportRequired;
	}

	@Override
	public BCcExternalBonusLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	@Override
	public void setLastExternalExportLog(BCcExternalBonusLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	@Override
	public Collection<BCcExternalBonusLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
