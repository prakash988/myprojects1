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
 * Title: {@link BCcExternalBonusExcludedCustomerEO}
 * </p>
 * <p>
 * Description: External bonus car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.08.2021 10:02
 */
@Entity
@Table(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalBonusExcludedCustomerEO extends BCcCommonPersistentEO
		implements BCiExternalSystemExportableDataEO<BCcExternalBonusExcludedCustomerLogEO>, BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE, unique = true)
	private BCcDataId externalBonusExcludedCustomerId;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE)
	private BCcBonusExcludedCustomerEO bonusExcludedCustomer;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalBonusExcludedCustomerLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_EO.EXTERNAL_BONUS_EXCLUDED_CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBonusExcludedCustomerLogEO> externalLogCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getExternalBonusExcludedCustomerId();
	}

	/**
	 * Gets external bonus id.
	 *
	 * @return the external bonus id
	 */
	public BCcDataId getExternalBonusExcludedCustomerId() {
		return externalBonusExcludedCustomerId;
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
	 * @return bonus excluded customer
	 */
	public BCcBonusExcludedCustomerEO getBonusExcludedCustomer() {
		return bonusExcludedCustomer;
	}

	/**
	 * @param aBonusExcludedCustomerEO bonus excluded customer EO
	 */
	public void setBonusExcludedCustomer(BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO) {
		bonusExcludedCustomer = aBonusExcludedCustomerEO;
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
	public BCcExternalBonusExcludedCustomerLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	@Override
	public void setLastExternalExportLog(BCcExternalBonusExcludedCustomerLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	@Override
	public Collection<BCcExternalBonusExcludedCustomerLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
