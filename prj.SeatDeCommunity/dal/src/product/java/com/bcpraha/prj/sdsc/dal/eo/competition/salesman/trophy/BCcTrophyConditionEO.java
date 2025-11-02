package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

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
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyConditionType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyConditionTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcTrophyConditionEO}</p>
 * <p>Description: Trophy condition EO</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 26.1.2011 22:11:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.SEQUENCE_NAME)
})
public class BCcTrophyConditionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_CONDITION_ID_NULLABLE, unique = true)
	private BCcDataId trophyConditionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_ID_NULLABLE)
	private BCcTrophyEO trophy;

	@Type(type = BCcTrophyConditionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_CONDITION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_CONDITION_TYPE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.TROPHY_CONDITION_TYPE_LENGTH)
	private BCnTrophyConditionType trophyConditionType;

	@Column(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.STRING_VALUE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.STRING_VALUE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.STRING_VALUE_LENGTH)
	private String stringValue;

	@Column(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.INTEGER_VALUE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.INTEGER_VALUE_NULLABLE)
	private Integer integerValue;

	@Column(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.LOGICAL_VALUE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.LOGICAL_VALUE_NULLABLE)
	private Boolean logicalValue;

	@Column(name = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_CONDITION_ENTITY.ALLOWED_NULLABLE)
	private boolean allowed;

	/**
	 * Constructs {@link BCcTrophyConditionEO}
	 */
	public BCcTrophyConditionEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTrophyConditionId();
	}

	/**
	 * @return the trophyConditionId
	 */
	public BCcDataId getTrophyConditionId() {
		return trophyConditionId;
	}

	/**
	 * @return the trophy
	 */
	public BCcTrophyEO getTrophy() {
		return trophy;
	}

	/**
	 * @param aTrophy the trophy to set
	 */
	public void setTrophy(BCcTrophyEO aTrophy) {
		trophy = aTrophy;
	}

	/**
	 * @return the trophy identifier
	 */
	public BCcDataId getTrophyId() {
		if (trophy == null) {
			return null;
		}
		else {
			return trophy.getTrophyId();
		}

	}

	/**
	 * @return the trophyConditionType
	 */
	public BCnTrophyConditionType getTrophyConditionType() {
		return trophyConditionType;
	}

	/**
	 * @param aTrophyConditionType the trophyConditionType to set
	 */
	public void setTrophyConditionType(BCnTrophyConditionType aTrophyConditionType) {
		trophyConditionType = aTrophyConditionType;
	}

	/**
	 * @return the stringValue
	 */
	public String getStringValue() {
		return stringValue;
	}

	/**
	 * @param aStringValue the stringValue to set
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
	 * @param aIntegerValue the integerValue to set
	 */
	public void setIntegerValue(Integer aIntegerValue) {
		integerValue = aIntegerValue;
	}

	/**
	 * @return the logicalValue
	 */
	public Boolean getLogicalValue() {
		return logicalValue;
	}

	/**
	 * @param aLogicalValue the logicalValue to set
	 */
	public void setLogicalValue(Boolean aLogicalValue) {
		logicalValue = aLogicalValue;
	}

	/**
	 * @return the allowed
	 */
	public boolean isAllowed() {
		return allowed;
	}

	/**
	 * @param aAllowed the allowed to set
	 */
	public void setAllowed(boolean aAllowed) {
		allowed = aAllowed;
	}

}
