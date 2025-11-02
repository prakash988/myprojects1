package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyComparisonType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyComparisonTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcComparativeTrophyEO}</p>
 * <p>Description: Comparative trophy EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 20.2.2013 17:44:23
 */
@Entity
@Table(name = BCcgMetadata.DSC_COMPARATIVE_TROPHY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_COMPARATIVE_TROPHY_ENTITY.TROPHY_ID_FIELD_NAME)
public class BCcComparativeTrophyEO extends BCcTrophyEO {

	@Type(type = BCcTrophyComparisonTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_COMPARATIVE_TROPHY_ENTITY.TROPHY_COMPARISON_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPARATIVE_TROPHY_ENTITY.TROPHY_COMPARISON_TYPE_NULLABLE, length = BCcgMetadata.DSC_COMPARATIVE_TROPHY_ENTITY.TROPHY_COMPARISON_TYPE_LENGTH)
	private BCnTrophyComparisonType trophyComparisonType;

	/**
	 * @return the trophyComparisonType
	 */
	public BCnTrophyComparisonType getTrophyComparisonType() {
		return trophyComparisonType;
	}

	/**
	 * @param aTrophyComparisonType the trophyComparisonType to set
	 */
	public void setTrophyComparisonType(BCnTrophyComparisonType aTrophyComparisonType) {
		trophyComparisonType = aTrophyComparisonType;
	}

}
