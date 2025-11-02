package com.bcpraha.prj.psafs.dal.eo.protocol;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolOperationDescriptorMessageParameterEO}
 * </p>
 * <p>
 * Description: Protocol Operation Descriptor Message Parameter EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.06.2023 10:28
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolOperationDescriptorMessageParameterEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ID_NULLABLE, unique = true)
	private BCcDataId protocolOperationDescriptorMessageParameterId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_NULLABLE)
	private BCcProtocolOperationDescriptorMessageEO protocolOperationDescriptorMessage;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.STRING_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.STRING_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.STRING_VALUE_NULLABLE)
	private String stringValue;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.INTEGER_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.INTEGER_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.INTEGER_VALUE_NULLABLE)
	private Integer integerValue;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.DATE_VALUE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.DATE_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.DATE_VALUE_NULLABLE)
	private Date dateValue;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcProtocolOperationDescriptorMessageParameterEO}
	 */
	public BCcProtocolOperationDescriptorMessageParameterEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolOperationDescriptorMessageParameterId();
	}

	/**
	 * Gets protocol operation descriptor message parameter id
	 *
	 * @return protocol operation descriptor message parameter id
	 */
	public BCcDataId getProtocolOperationDescriptorMessageParameterId() {
		return protocolOperationDescriptorMessageParameterId;
	}

	/**
	 * @return the protocol operation descriptor message
	 */
	public BCcProtocolOperationDescriptorMessageEO getProtocolOperationDescriptorMessage() {
		return protocolOperationDescriptorMessage;
	}

	/**
	 * @param aProfitabilityStudyMessage the protocol operation descriptor message
	 */
	public void setProtocolOperationDescriptorMessage(BCcProtocolOperationDescriptorMessageEO aProfitabilityStudyMessage) {
		protocolOperationDescriptorMessage = aProfitabilityStudyMessage;
	}

	/**
	 * @return the stringValue
	 */
	public String getStringValue() {
		return stringValue;
	}

	/**
	 * @param aStringValue the stringValue
	 */
	public void setStringValue(String aStringValue) {
		stringValue = aStringValue;
	}

	/**
	 * @return the integerValue
	 */
	public Integer getIntegerValue() {
		return integerValue;
	}

	/**
	 * @param aIntegerValue the integerValue
	 */
	public void setIntegerValue(Integer aIntegerValue) {
		integerValue = aIntegerValue;
	}

	/**
	 * @return the dateValue
	 */
	public Date getDateValue() {
		return dateValue;
	}

	/**
	 * @param aDateValue the dateValue
	 */
	public void setDateValue(Date aDateValue) {
		dateValue = aDateValue;
	}

	/**
	 * @return sort order
	 */
	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
