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
 * Title: {@link BCcExternalCustomerEO}
 * </p>
 * <p>
 * Description: External customer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 158 $
 * @date 1.2.2013 19:29:58
 */
@Entity
@Table(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCustomerEO extends BCcCommonPersistentEO implements BCiExternalSystemExportableDataEO<BCcExternalCustomerLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_ID_NULLABLE, unique = true)
	private BCcDataId externalCustomerId;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalCustomerLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CUSTOMER_LOG_EO.EXTERNAL_CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCustomerLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcExternalCustomerEO}
	 */
	public BCcExternalCustomerEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCustomerId();
	}

	/**
	 * @return the externalCustomerId
	 */
	public BCcDataId getExternalCustomerId() {
		return externalCustomerId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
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
	public BCcExternalCustomerLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	/**
	 * @param aLastExternalExportLog the lastExternalExportLog
	 */
	public void setLastExternalExportLog(BCcExternalCustomerLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	/**
	 * @return the externalCustomerLogCollection
	 */
	public Collection<BCcExternalCustomerLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
