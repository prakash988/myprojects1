package com.bcpraha.prj.sdsc.dal.eo.participation;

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
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcCompetitionGroupTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.participation.BCcAgreementTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcAgreementEO}
 * </p>
 * <p>
 * Description: Agreement EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1106 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSC_AGREEMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcAgreementEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSC_AGREEMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_ID_NULLABLE, unique = true)
	private BCcDataId agreementId;

	@Nullable(BCcgMetadata.LSC_AGREEMENT_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSC_AGREEMENT_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LSC_AGREEMENT_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@Nullable(BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_CODE_NULLABLE, length = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_CODE_LENGTH)
	private String agreementCode;

	@Nullable(BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_TYPE_NULLABLE)
	@Type(type = BCcAgreementTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_TYPE_NULLABLE, length = BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_TYPE_LENGTH)
	private BCnAgreementType agreementType;

	@Nullable(BCcgMetadata.LSC_AGREEMENT_ENTITY.COMPETITION_GROUP_TYPE_NULLABLE)
	@Type(type = BCcCompetitionGroupTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.COMPETITION_GROUP_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSC_AGREEMENT_ENTITY.COMPETITION_GROUP_TYPE_NULLABLE, length = BCcgMetadata.LSC_AGREEMENT_ENTITY.COMPETITION_GROUP_TYPE_LENGTH)
	private BCnCompetitionGroupType competitionGroupType;

	@Nullable(BCcgMetadata.LSC_AGREEMENT_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSC_AGREEMENT_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.LSC_AGREEMENT_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	private BCcSystemMessageEO systemMessage;

	@Nullable(BCcgMetadata.LSC_AGREEMENT_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LSC_AGREEMENT_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LSC_AGREEMENT_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	/**
	 * Constructs {@link BCcAgreementEO}
	 */
	public BCcAgreementEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getAgreementId();
	}

	/**
	 * @return the agreementId
	 */
	public BCcDataId getAgreementId() {
		return agreementId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @return the agreementCode
	 */
	public String getAgreementCode() {
		return agreementCode;
	}

	/**
	 * @return agreement type
	 */
	public BCnAgreementType getAgreementType() {
		return agreementType;
	}

	/**
	 * @return the competitionGroupType
	 */
	public BCnCompetitionGroupType getCompetitionGroupType() {
		return competitionGroupType;
	}

	/**
	 * @return the systemMessage
	 */
	public BCcSystemMessageEO getSystemMessage() {
		return systemMessage;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

}
