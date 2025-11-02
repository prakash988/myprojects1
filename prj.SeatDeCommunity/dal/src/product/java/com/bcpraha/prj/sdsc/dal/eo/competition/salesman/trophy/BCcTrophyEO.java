package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyConditionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyConditionModeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcTrophyEO}</p>
 * <p>Description: Trophy EO</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 26.1.2011 22:11:58
 */

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DSC_TROPHY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_TROPHY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_TROPHY_ENTITY.SEQUENCE_NAME)
})
public abstract class BCcTrophyEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_TROPHY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_ID_NULLABLE, unique = true)
	private BCcDataId trophyId;

	@Column(name = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_TYPE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_TYPE_LENGTH)
	@Type(type = BCcTrophyTypeEnumUserType.PATH)
	private BCnTrophyType trophyType;

	@Column(name = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_IMAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_IMAGE_CODE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_IMAGE_CODE_LENGTH)
	private String trophyImageCode;

	@Column(name = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_NAME_NULLABLE, length = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_NAME_LENGTH)
	private String trophyName;

	@Column(name = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_CODE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_CODE_LENGTH)
	private String trophyCode;

	@Column(name = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_CONDITION_MODE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_CONDITION_MODE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_ENTITY.TROPHY_CONDITION_MODE_LENGTH)
	@Type(type = BCcTrophyConditionModeEnumUserType.PATH)
	private BCnTrophyConditionMode trophyConditionMode;

	@OneToMany(mappedBy = BCcgEntityMetadata.TROPHY_STEP_EO.TROPHY, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.TROPHY_STEP_EO.SORT_ORDER)
	private final Collection<BCcTrophyStepEO> trophyStepCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.TROPHY_CONDITION_EO.TROPHY, fetch = FetchType.LAZY)
	private final Collection<BCcTrophyConditionEO> trophyConditionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcTrophyEO}
	 */
	public BCcTrophyEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTrophyId();
	}

	/**
	 * @return the trophyId
	 */
	public BCcDataId getTrophyId() {
		return trophyId;
	}

	/**
	 * @return the trophyType
	 */
	public BCnTrophyType getTrophyType() {
		return trophyType;
	}

	/**
	 * @param aTrophyType the trophyType to set
	 */
	public void setTrophyType(BCnTrophyType aTrophyType) {
		trophyType = aTrophyType;
	}

	/**
	 * @return the trophyImageCode
	 */
	public String getTrophyImageCode() {
		return trophyImageCode;
	}

	/**
	 * @param aTrophyImageCode the trophyImageCode to set
	 */
	public void setTrophyImageCode(String aTrophyImageCode) {
		trophyImageCode = aTrophyImageCode;
	}

	/**
	 * @return the trophyName
	 */
	public String getTrophyName() {
		return trophyName;
	}

	/**
	 * @param aTrophyName the trophyName to set
	 */
	public void setTrophyName(String aTrophyName) {
		trophyName = aTrophyName;
	}

	/**
	 * @return the trophyCode
	 */
	public String getTrophyCode() {
		return trophyCode;
	}

	/**
	 * @param aTrophyCode the trophyCode to set
	 */
	public void setTrophyCode(String aTrophyCode) {
		trophyCode = aTrophyCode;
	}

	/**
	 * @return the trophyConditionMode
	 */
	public BCnTrophyConditionMode getTrophyConditionMode() {
		return trophyConditionMode;
	}

	/**
	 * @param aTrophyConditionMode the trophyConditionMode to set
	 */
	public void setTrophyConditionMode(BCnTrophyConditionMode aTrophyConditionMode) {
		trophyConditionMode = aTrophyConditionMode;
	}

	/**
	 * @return the trophyStepCollection
	 */
	public Collection<BCcTrophyStepEO> getTrophyStepCollection() {
		return trophyStepCollection;
	}

	/**
	 * @return the trophyConditionCollection
	 */
	public Collection<BCcTrophyConditionEO> getTrophyConditionCollection() {
		return trophyConditionCollection;
	}

}
