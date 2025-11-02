package com.bcpraha.prj.psafs.dal.eo.bonus;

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
 * Title: {@link BCcExternalBonusExcludedCustomerLogEO}
 * </p>
 * <p>
 * Description: External bonus excluded customer log EO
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
@Table(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalBonusExcludedCustomerLogEO extends BCcCommonPersistentEO implements BCiExternalSystemDataLogEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalBonusExcludedCustomerLogId;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE)
	private BCcExternalBonusExcludedCustomerEO externalBonusExcludedCustomer;

	@Override
	protected Object getBusinessKey() {
		return getExternalBonusExcludedCustomerLogId();
	}

	/**
	 * Gets external bonus log id.
	 *
	 * @return the external bonus log id
	 */
	public BCcDataId getExternalBonusExcludedCustomerLogId() {
		return externalBonusExcludedCustomerLogId;
	}

	@Override
	public BCcExternalSystemLogEO getExternalSystemLog() {
		return externalSystemLog;
	}

	/**
	 * Sets external system log.
	 *
	 * @param aExternalSystemLog the external system log
	 */
	public void setExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		externalSystemLog = aExternalSystemLog;
	}

	/**
	 * Gets external bonus.
	 *
	 * @return the external bonus
	 */
	public BCcExternalBonusExcludedCustomerEO getExternalBonusExcludedCustomer() {
		return externalBonusExcludedCustomer;
	}

	/**
	 * Sets external bonus.
	 *
	 * @param aExternalBonusExcludedCustomerEO the external bonus
	 */
	public void setExternalBonusExcludedCustomer(BCcExternalBonusExcludedCustomerEO aExternalBonusExcludedCustomerEO) {
		externalBonusExcludedCustomer = aExternalBonusExcludedCustomerEO;
	}
}
