package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCustomTrophyEO}</p>
 * <p>Description: Custom trophy EO</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 26.1.2011 22:23:23
 */
@Entity
@Table(name = BCcgMetadata.DSC_CUSTOM_TROPHY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_CUSTOM_TROPHY_ENTITY.TROPHY_ID_FIELD_NAME)
public class BCcCustomTrophyEO extends BCcTrophyEO {

	@Column(name = BCcgMetadata.DSC_CUSTOM_TROPHY_ENTITY.CUSTOM_TROPHY_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_CUSTOM_TROPHY_ENTITY.CUSTOM_TROPHY_CODE_NULLABLE, length = BCcgMetadata.DSC_CUSTOM_TROPHY_ENTITY.CUSTOM_TROPHY_CODE_LENGTH)
	private String customTrophyCode;

	/**
	 * @return the customTrophyCode
	 */
	public String getCustomTrophyCode() {
		return customTrophyCode;
	}

	/**
	 * @param aCustomTrophyCode the customTrophyCode to set
	 */
	public void setCustomTrophyCode(String aCustomTrophyCode) {
		customTrophyCode = aCustomTrophyCode;
	}

}
