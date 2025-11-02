package com.bcpraha.prj.psafs.dal.eo.customer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCustomerLogEO}
 * </p>
 * <p>
 * Description: External customer log
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 10:07
 */
@Entity
@Table(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCustomerLogEO extends BCcCommonPersistentEO implements BCiExternalSystemDataLogEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_CUSTOMER_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_CUSTOMER_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_CUSTOMER_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalCustomerLogId;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_CUSTOMER_ID_NULLABLE)
	private BCcExternalCustomerEO externalCustomer;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	/**
	 * {@link BCcExternalCustomerLogEO}
	 */
	public BCcExternalCustomerLogEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCustomerLogId();
	}

	/**
	 * @return the externalCustomerLogId
	 */
	public BCcDataId getExternalCustomerLogId() {
		return externalCustomerLogId;
	}

	/**
	 * @return the externalCustomer
	 */
	public BCcExternalCustomerEO getExternalCustomer() {
		return externalCustomer;
	}

	/**
	 * @param aExternalCustomer the externalCustomer
	 */
	public void setExternalCustomer(BCcExternalCustomerEO aExternalCustomer) {
		externalCustomer = aExternalCustomer;
	}

	/**
	 * @return the externalSystemLog
	 */
	public BCcExternalSystemLogEO getExternalSystemLog() {
		return externalSystemLog;
	}

	/**
	 * @param aExternalSystemLog the externalSystemLog
	 */
	public void setExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		externalSystemLog = aExternalSystemLog;
	}
}
