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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionCcbTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCcbEO}
 * </p>
 * <p>
 * Description: Protocol base condition CCB
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2023 9:32
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionCcbEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.PROTOCOL_BASE_CONDITION_CCB_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.PROTOCOL_BASE_CONDITION_CCB_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.PROTOCOL_BASE_CONDITION_CCB_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionCcbId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_TYPE_NULLABLE)
	@Type(type = BCcProtocolBaseConditionCcbTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_TYPE_LENGTH)
	private BCnProtocolBaseConditionCcbType ccbType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_CODE_LENGTH)
	private String ccbCode;

	/**
	 * {@link BCcProtocolBaseConditionCcbEO}
	 */
	public BCcProtocolBaseConditionCcbEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionCcbId();
	}

	/**
	 * Gets protocol base condition ccb id.
	 *
	 * @return the protocol base condition ccb id
	 */
	public BCcDataId getProtocolBaseConditionCcbId() {
		return protocolBaseConditionCcbId;
	}

	/**
	 * Gets protocol base condition.
	 *
	 * @return the protocol base condition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * Sets protocol base condition.
	 *
	 * @param aProtocolBaseCondition the protocol base condition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * Sets protocol base condition ccb id.
	 *
	 * @param aProtocolBaseConditionCcbId the protocol base condition ccb id
	 */
	public void setProtocolBaseConditionCcbId(BCcDataId aProtocolBaseConditionCcbId) {
		protocolBaseConditionCcbId = aProtocolBaseConditionCcbId;
	}

	/**
	 *
	 * @return ccb type
	 */
	public BCnProtocolBaseConditionCcbType getCcbType() {
		return ccbType;
	}

	/**
	 *
	 * @param aCcbType ccb type
	 */
	public void setCcbType(BCnProtocolBaseConditionCcbType aCcbType) {
		ccbType = aCcbType;
	}

	/**
	 * Gets ccb code.
	 *
	 * @return the ccb code
	 */
	public String getCcbCode() {
		return ccbCode;
	}

	/**
	 * Sets ccb code.
	 *
	 * @param aCcbCode the ccb code
	 */
	public void setCcbCode(String aCcbCode) {
		ccbCode = aCcbCode;
	}
}
