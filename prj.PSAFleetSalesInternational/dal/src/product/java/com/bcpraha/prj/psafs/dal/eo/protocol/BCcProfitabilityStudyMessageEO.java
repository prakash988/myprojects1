package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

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
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcMessageTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcResourceKeyUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyMessageEO}
 * </p>
 * <p>
 * Description: Profitability Study Message EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.09.2021 10:28
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcProfitabilityStudyMessageEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.PROFITABILITY_STUDY_MESSAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.PROFITABILITY_STUDY_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.PROFITABILITY_STUDY_MESSAGE_ID_NULLABLE, unique = true)
	private BCcDataId profitabilityStudyMessageId;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.PROFITABILITY_STUDY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	private BCcProfitabilityStudyEO profitabilityStudy;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_TYPE_NULLABLE)
	@Type(type = BCcMessageTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_TYPE_LENGTH)
	private BCnMessageType messageType;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_CODE_NULLABLE)
	private String messageCode;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.RESOURCE_KEY_NULLABLE)
	@Type(type = BCcResourceKeyUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.RESOURCE_KEY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.RESOURCE_KEY_NULLABLE)
	private BCiResourceKey resourceKey;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.DEFAULT_MESSAGE_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.DEFAULT_MESSAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.DEFAULT_MESSAGE_NULLABLE)
	private String defaultMessage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROFITABILITY_STUDY_MESSAGE_PARAMETER_EO.PROFITABILITY_STUDY_MESSAGE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProfitabilityStudyMessageParameterEO> profitabilityStudyMessageParameterCollection = new ArrayList<>();


	/**
	 * Constructs {@link BCcProfitabilityStudyMessageEO}
	 */
	public BCcProfitabilityStudyMessageEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProfitabilityStudyMessageId();
	}

	/**
	 * @return the profitabilityStudyMessageId
	 */
	public BCcDataId getProfitabilityStudyMessageId() {
		return profitabilityStudyMessageId;
	}

	/**
	 * @return the profitabilityStudy
	 */
	public BCcProfitabilityStudyEO getProfitabilityStudy() {
		return profitabilityStudy;
	}

	/**
	 * @param aProfitabilityStudy the profitabilityStudy
	 */
	public void setProfitabilityStudy(BCcProfitabilityStudyEO aProfitabilityStudy) {
		profitabilityStudy = aProfitabilityStudy;
	}

	/**
	 * @return the messageType
	 */
	public BCnMessageType getMessageType() {
		return messageType;
	}

	/**
	 * @param aMessageType the messageType
	 */
	public void setMessageType(BCnMessageType aMessageType) {
		messageType = aMessageType;
	}

	/**
	 * @return the messageCode
	 */
	public String getMessageCode() {
		return messageCode;
	}

	/**
	 * @param aMessageCode the messageCode
	 */
	public void setMessageCode(String aMessageCode) {
		messageCode = aMessageCode;
	}

	/**
	 * @return the resourceKey
	 */
	public BCiResourceKey getResourceKey() {
		return resourceKey;
	}

	/**
	 * @param aResourceKey the resourceKey
	 */
	public void setResourceKey(BCiResourceKey aResourceKey) {
		resourceKey = aResourceKey;
	}

	/**
	 * @return the defaultMessage
	 */
	public String getDefaultMessage() {
		return defaultMessage;
	}

	/**
	 * @param aDefaultMessage the defaultMessage
	 */
	public void setDefaultMessage(String aDefaultMessage) {
		defaultMessage = aDefaultMessage;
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

	/**
	 * @return the profitabilityStudyMessageParameterCollection
	 */
	public Collection<BCcProfitabilityStudyMessageParameterEO> getProfitabilityStudyMessageParameterCollection() {
		return profitabilityStudyMessageParameterCollection;
	}
}
