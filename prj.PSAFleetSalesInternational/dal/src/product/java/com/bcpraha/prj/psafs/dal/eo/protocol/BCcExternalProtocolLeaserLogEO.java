package com.bcpraha.prj.psafs.dal.eo.protocol;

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
 * Title: {@link BCcExternalProtocolLeaserLogEO}
 * </p>
 * <p>
 * Description: External protocol leaser log EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 10:09
 */
@Entity
@Table(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalProtocolLeaserLogEO extends BCcCommonPersistentEO implements BCiExternalSystemDataLogEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_PROTOCOL_LEASER_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_PROTOCOL_LEASER_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_PROTOCOL_LEASER_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalProtocolLeaserLogId;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_PROTOCOL_LEASER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_PROTOCOL_LEASER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_PROTOCOL_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_PROTOCOL_LEASER_ID_NULLABLE)
	private BCcExternalProtocolLeaserEO externalProtocolLeaser;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	/**
	 * {@link com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserLogEO}
	 */
	public BCcExternalProtocolLeaserLogEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalProtocolLeaserLogId();
	}

	/**
	 * @return the externalProtocolLeaserLogId
	 */
	public BCcDataId getExternalProtocolLeaserLogId() {
		return externalProtocolLeaserLogId;
	}

	/**
	 * @return the externalProtocolLeaser
	 */
	public BCcExternalProtocolLeaserEO getExternalProtocolLeaser() {
		return externalProtocolLeaser;
	}

	/**
	 * @param aExternalProtocolLeaser the externalProtocolLeaser
	 */
	public void setExternalProtocolLeaser(BCcExternalProtocolLeaserEO aExternalProtocolLeaser) {
		externalProtocolLeaser = aExternalProtocolLeaser;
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
