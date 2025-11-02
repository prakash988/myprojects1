package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCustomerLeaserEO}
 * </p>
 * <p>
 * Description: External customer leaser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.12.2020 16:31
 */
@Entity
@Table(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCustomerLeaserEO extends BCcCommonPersistentEO
		implements BCiExternalSystemExportableDataEO<BCcExternalCustomerLeaserLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_CUSTOMER_LEASER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_CUSTOMER_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_CUSTOMER_LEASER_ID_NULLABLE, unique = true)
	private BCcDataId externalCustomerLeaserId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.CUSTOMER_LEASER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.CUSTOMER_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.CUSTOMER_LEASER_ID_NULLABLE)
	private BCcCustomerLeaserEO customerLeaser;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalCustomerLeaserLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CUSTOMER_LEASER_LOG_EO.EXTERNAL_CUSTOMER_LEASER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCustomerLeaserLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * Constructs {@link com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserEO}
	 */
	public BCcExternalCustomerLeaserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCustomerLeaserId();
	}

	/**
	 * @return the externalCustomerLeaserId
	 */
	public BCcDataId getExternalCustomerLeaserId() {
		return externalCustomerLeaserId;
	}

	/**
	 * @return the customerLeaser
	 */
	public BCcCustomerLeaserEO getCustomerLeaser() {
		return customerLeaser;
	}

	/**
	 * @param aCustomerLeaser the customerLeaser to set
	 */
	public void setCustomerLeaser(BCcCustomerLeaserEO aCustomerLeaser) {
		customerLeaser = aCustomerLeaser;
	}

	/**
	 * @return the externalSystem
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * @param aExternalSystem the externalSystem to set
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the externalDataIdent
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * @param aExternalDataIdent the externalDataIdent
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * @return the externalDataChangedAt
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * @param aExternalDataChangedAt the externalDataChangedAt
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

	/**
	 * @return the exportRequired
	 */
	public boolean isExportRequired() {
		return isExportRequired;
	}

	/**
	 * @param aExportRequired the exportRequired
	 */
	public void setExportRequired(boolean aExportRequired) {
		isExportRequired = aExportRequired;
	}

	/**
	 * @return the lastExternalExportLog
	 */
	public BCcExternalCustomerLeaserLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	/**
	 * @param aLastExternalExportLog the lastExternalExportLog
	 */
	public void setLastExternalExportLog(BCcExternalCustomerLeaserLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	/**
	 * @return the externalLogCollection
	 */
	public Collection<BCcExternalCustomerLeaserLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
