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
 * Title: {@link BCcExternalCustomerLeaserLogEO}
 * </p>
 * <p>
 * Description: External customer leaser log EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.12.2020 16:38
 */
@Entity
@Table(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCustomerLeaserLogEO extends BCcCommonPersistentEO implements BCiExternalSystemDataLogEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_CUSTOMER_LEASER_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_CUSTOMER_LEASER_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_CUSTOMER_LEASER_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalCustomerLeaserLogId;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_CUSTOMER_LEASER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_CUSTOMER_LEASER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_CUSTOMER_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_CUSTOMER_LEASER_ID_NULLABLE)
	private BCcExternalCustomerLeaserEO externalCustomerLeaser;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	/**
	 * {@link com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserLogEO}
	 */
	public BCcExternalCustomerLeaserLogEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCustomerLeaserLogId();
	}

	/**
	 * @return the externalCustomerLeaserLogId
	 */
	public BCcDataId getExternalCustomerLeaserLogId() {
		return externalCustomerLeaserLogId;
	}

	/**
	 * @return the externalCustomerLeaser
	 */
	public BCcExternalCustomerLeaserEO getExternalCustomerLeaser() {
		return externalCustomerLeaser;
	}

	/**
	 * @param aExternalCustomerLeaser the externalCustomerLeaser
	 */
	public void setExternalCustomerLeaser(BCcExternalCustomerLeaserEO aExternalCustomerLeaser) {
		externalCustomerLeaser = aExternalCustomerLeaser;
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
